package org.aspose.diagram;

class ExpTheme {
    private Theme _theme = null;

    ExpTheme(Theme theme) {
        this._theme = theme;
    }

    void write(XmlTextWriter writer) {
        ZipArchive zf = this._theme.getKeepZip();
        if (this._theme.m_KeepFn == null) {
            return;
        }

        Stream s;
        if (zf != null) {
            ZipArchiveEntry en = zf.getEntry(this._theme.m_KeepFn);
            if (en == null) {
                return;
            }
            s = en.open();
        } else {
            s = PalSystem.fetchResourceStream(this._theme.m_KeepFn);
        }

        StreamReader reader = new StreamReader(s);
        String text = reader.readToEnd();
        s.close();

        writer.setEncodeMSChar(true);

        writer.writeRaw(text);
        writer.flush();
    }
}
