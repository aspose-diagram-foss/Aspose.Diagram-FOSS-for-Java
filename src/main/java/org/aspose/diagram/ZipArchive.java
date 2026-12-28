package org.aspose.diagram;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import java.util.zip.ZipOutputStream;

/**
 * Compatibility class for System.IO.Compression.ZipArchive.
 * Supports ZipArchiveMode.READ (whole archive loaded into memory) and
 * ZipArchiveMode.CREATE (entries written to a ZipOutputStream over the
 * underlying Stream).
 */
class ZipArchive implements AutoCloseable {

    private final Stream stream;
    private final int mode;
    private final boolean leaveOpen;
    private final Map<String, byte[]> entries = new LinkedHashMap<>();
    private final ZipOutputStream zos;
    private boolean disposed;

    public ZipArchive(Stream stream, int mode) {
        this(stream, mode, false);
    }

    public ZipArchive(Stream stream, int mode, boolean leaveOpen) {
        this.stream = stream;
        this.mode = mode;
        this.leaveOpen = leaveOpen;
        if (mode == ZipArchiveMode.CREATE) {
            this.zos = new ZipOutputStream(new StreamOutputStream(stream));
        } else {
            this.zos = null;
            loadEntries();
        }
    }

    private void loadEntries() {
        byte[] data = stream.toArray();
        try (ZipInputStream zis = new ZipInputStream(new ByteArrayInputStream(data))) {
            ZipEntry e;
            while ((e = zis.getNextEntry()) != null) {
                ByteArrayOutputStream baos = new ByteArrayOutputStream();
                byte[] buf = new byte[4096];
                int r;
                while ((r = zis.read(buf)) != -1) {
                    baos.write(buf, 0, r);
                }
                entries.put(e.getName(), baos.toByteArray());
            }
        } catch (IOException ex) {
            throw new RuntimeException(ex);
        }
    }

    public ZipArchiveEntry getEntry(String name) {
        byte[] data = entries.get(name);
        return data == null ? null : new ZipArchiveEntry(name, data);
    }

    public List<ZipArchiveEntry> getEntries() {
        List<ZipArchiveEntry> result = new ArrayList<>(entries.size());
        for (Map.Entry<String, byte[]> e : entries.entrySet()) {
            result.add(new ZipArchiveEntry(e.getKey(), e.getValue()));
        }
        return result;
    }

    /** java.util.zip.ZipFile-compatible enumeration used by ExpWholeImpl. */
    public Enumeration<ZipEntry> entries() {
        final Iterator<String> it = entries.keySet().iterator();
        return new Enumeration<ZipEntry>() {
            @Override
            public boolean hasMoreElements() {
                return it.hasNext();
            }

            @Override
            public ZipEntry nextElement() {
                String name = it.next();
                ZipEntry e = new ZipEntry(name);
                e.setSize(entries.get(name).length);
                return e;
            }
        };
    }

    public InputStream getInputStream(ZipEntry entry) {
        byte[] data = entries.get(entry.getName());
        return new ByteArrayInputStream(data != null ? data : new byte[0]);
    }

    /** Starts a new entry in the archive (CREATE mode). */
    public ZipArchiveEntry createEntry(String entryName, int compressionLevel) {
        ZipEntry e = new ZipEntry(entryName);
        try {
            zos.putNextEntry(e);
        } catch (IOException ex) {
            throw new RuntimeException(ex);
        }
        return new ZipArchiveEntry(zos);
    }

    public ZipArchiveEntry CreateEntry(String entryName, int compressionLevel) {
        return createEntry(entryName, compressionLevel);
    }

    public void Dispose() {
        if (disposed) {
            return;
        }
        disposed = true;
        if (zos != null) {
            try {
                zos.finish();
                zos.flush();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
        if (!leaveOpen) {
            stream.close();
        }
    }

    public void dispose() {
        Dispose();
    }

    @Override
    public void close() {
        Dispose();
    }

    /** OutputStream view over a Stream. */
    static class StreamOutputStream extends OutputStream {
        private final Stream s;

        StreamOutputStream(Stream s) {
            this.s = s;
        }

        @Override
        public void write(int b) {
            s.write(b);
        }

        @Override
        public void write(byte[] b, int off, int len) {
            s.write(b, off, len);
        }
    }
}
