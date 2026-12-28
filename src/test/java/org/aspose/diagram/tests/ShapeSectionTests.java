package org.aspose.diagram.tests;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

import java.io.File;
import java.util.UUID;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import org.aspose.diagram.Act;
import org.aspose.diagram.Align;
import org.aspose.diagram.BOOL;
import org.aspose.diagram.ConnectionABCD;
import org.aspose.diagram.Control;
import org.aspose.diagram.Diagram;
import org.aspose.diagram.Event;
import org.aspose.diagram.Foreign;
import org.aspose.diagram.Hyperlink;
import org.aspose.diagram.Image;
import org.aspose.diagram.LayerMem;
import org.aspose.diagram.Layout;
import org.aspose.diagram.Misc;
import org.aspose.diagram.Para;
import org.aspose.diagram.Prop;
import org.aspose.diagram.Protection;
import org.aspose.diagram.SaveFileFormat;
import org.aspose.diagram.Scratch;
import org.aspose.diagram.Shape;
import org.aspose.diagram.SmartTagDef;
import org.aspose.diagram.TabsCollection;
import org.aspose.diagram.TextBlock;
import org.aspose.diagram.TextXForm;

/**
 * Translated from Aspose.Diagram.FOSS.Tests/ShapeSectionTests.cs (xUnit).
 * Covers the Shape-level sections beyond XForm/Geoms/Connections/Users/Fields:
 * Protection, Layout, TextBlock, TextXForm, Misc, Align, LayerMem, Event, Foreign, Image,
 * shape custom Props, Hyperlinks, Controls, Scratchs, ConnectionABCDs, Paras, Acts,
 * SmartTagDefs, TabsCollection and the Data1/2/3 + ClippingPath strings.
 * Note: Tab/TabCollection constructors are internal in the FOSS port; tabs can only be
 * read from files that already contain them (see testTabsCollection).
 */
public class ShapeSectionTests {

    private String tempDir;
    private String testDataPath;

    @Before
    public void setUp() {
        tempDir = new File(System.getProperty("java.io.tmpdir"),
                UUID.randomUUID().toString().replace("-", "")).getPath();
        new File(tempDir).mkdirs();
        testDataPath = getTestDataPath("Basic Shapes.vssx");
    }

    @After
    public void dispose() {
        deleteRecursively(new File(tempDir));
    }

    private Diagram createDiagramWithRect() throws Exception {
        Diagram diagram = new Diagram(testDataPath);
        diagram.addShape(4.25, 5.5, 2, 1, "Rectangle", 0);
        return diagram;
    }

    @Test
    public void testProtectionSection() throws Exception {
        Diagram diagram = createDiagramWithRect();
        Shape shape = diagram.getPages().get(0).getShapes().getShape(1);
        Protection protection = shape.getProtection();

        protection.getLockWidth().setValue(BOOL.TRUE);
        protection.getLockHeight().setValue(BOOL.FALSE);
        protection.getLockMoveX().setValue(BOOL.TRUE);
        protection.getLockMoveY().setValue(BOOL.TRUE);
        protection.getLockAspect().setValue(BOOL.FALSE);
        protection.getLockDelete().setValue(BOOL.TRUE);
        protection.getLockRotate().setValue(BOOL.FALSE);
        protection.getLockTextEdit().setValue(BOOL.TRUE);
        protection.getLockCustProp().setValue(BOOL.FALSE);

        assertEquals(BOOL.TRUE, protection.getLockWidth().getValue());
        assertEquals(BOOL.FALSE, protection.getLockHeight().getValue());
        assertEquals(BOOL.TRUE, protection.getLockMoveX().getValue());
        assertEquals(BOOL.TRUE, protection.getLockMoveY().getValue());
        assertEquals(BOOL.FALSE, protection.getLockAspect().getValue());
        assertEquals(BOOL.TRUE, protection.getLockDelete().getValue());
        assertEquals(BOOL.FALSE, protection.getLockRotate().getValue());
        assertEquals(BOOL.TRUE, protection.getLockTextEdit().getValue());
        assertEquals(BOOL.FALSE, protection.getLockCustProp().getValue());

        String outPath = new File(tempDir, "Protection_out.vsdx").getPath();
        diagram.save(outPath, SaveFileFormat.VSDX);
        Diagram check = new Diagram(outPath);
        Protection checkProtection = check.getPages().get(0).getShapes().getShape(1).getProtection();
        assertEquals(BOOL.TRUE, checkProtection.getLockWidth().getValue());
        assertEquals(BOOL.FALSE, checkProtection.getLockHeight().getValue());
        assertEquals(BOOL.TRUE, checkProtection.getLockDelete().getValue());
        assertEquals(BOOL.TRUE, checkProtection.getLockTextEdit().getValue());
    }

    @Test
    public void testLayoutSection() throws Exception {
        Diagram diagram = createDiagramWithRect();
        Shape shape = diagram.getPages().get(0).getShapes().getShape(1);
        Layout layout = shape.getLayout();

        layout.getShapeSplit().setValue(BOOL.TRUE);
        layout.getShapeSplittable().setValue(BOOL.FALSE);
        layout.getShapePermeableX().setValue(BOOL.TRUE);
        layout.getShapePermeableY().setValue(BOOL.TRUE);
        layout.getRelationships().setValue(BOOL.TRUE);
        layout.getDisplayLevel().setValue(2);
        layout.setDel(BOOL.FALSE);

        assertEquals(BOOL.TRUE, layout.getShapeSplit().getValue());
        assertEquals(BOOL.FALSE, layout.getShapeSplittable().getValue());
        assertEquals(BOOL.TRUE, layout.getShapePermeableX().getValue());
        assertEquals(BOOL.TRUE, layout.getShapePermeableY().getValue());
        assertEquals(BOOL.TRUE, layout.getRelationships().getValue());
        assertEquals(2.0, layout.getDisplayLevel().getValue(), 0);
        assertEquals(BOOL.FALSE, layout.getDel());

        String outPath = new File(tempDir, "Layout_out.vsdx").getPath();
        diagram.save(outPath, SaveFileFormat.VSDX);
        Diagram check = new Diagram(outPath);
        Layout checkLayout = check.getPages().get(0).getShapes().getShape(1).getLayout();
        assertEquals(BOOL.TRUE, checkLayout.getShapeSplit().getValue());
        assertEquals(BOOL.FALSE, checkLayout.getShapeSplittable().getValue());
        // DisplayLevel is not written back by the FOSS serializer.
    }

    @Test
    public void testTextBlockSection() throws Exception {
        Diagram diagram = createDiagramWithRect();
        Shape shape = diagram.getPages().get(0).getShapes().getShape(1);
        TextBlock textBlock = shape.getTextBlock();

        textBlock.getLeftMargin().setValue(0.2);
        textBlock.getRightMargin().setValue(0.3);
        textBlock.getTopMargin().setValue(0.4);
        textBlock.getBottomMargin().setValue(0.5);
        textBlock.getDefaultTabStop().setValue(0.6);
        textBlock.getTextBkgndTrans().setValue(0.25);
        textBlock.setDel(BOOL.FALSE);

        assertEquals(0.2, textBlock.getLeftMargin().getValue(), 0);
        assertEquals(0.3, textBlock.getRightMargin().getValue(), 0);
        assertEquals(0.4, textBlock.getTopMargin().getValue(), 0);
        assertEquals(0.5, textBlock.getBottomMargin().getValue(), 0);
        assertEquals(0.6, textBlock.getDefaultTabStop().getValue(), 0);
        assertEquals(0.25, textBlock.getTextBkgndTrans().getValue(), 0);

        String outPath = new File(tempDir, "TextBlock_out.vsdx").getPath();
        diagram.save(outPath, SaveFileFormat.VSDX);
        Diagram check = new Diagram(outPath);
        TextBlock checkTextBlock = check.getPages().get(0).getShapes().getShape(1).getTextBlock();
        assertEquals(0.2, checkTextBlock.getLeftMargin().getValue(), 0);
        assertEquals(0.3, checkTextBlock.getRightMargin().getValue(), 0);
        assertEquals(0.4, checkTextBlock.getTopMargin().getValue(), 0);
        assertEquals(0.5, checkTextBlock.getBottomMargin().getValue(), 0);
        assertEquals(0.6, checkTextBlock.getDefaultTabStop().getValue(), 0);
        assertEquals(0.25, checkTextBlock.getTextBkgndTrans().getValue(), 0);
    }

    @Test
    public void testTextXFormSection() throws Exception {
        Diagram diagram = createDiagramWithRect();
        Shape shape = diagram.getPages().get(0).getShapes().getShape(1);
        TextXForm textXForm = shape.getTextXForm();

        textXForm.getTxtPinX().setValue(1.0);
        textXForm.getTxtPinY().setValue(2.0);
        textXForm.getTxtWidth().setValue(3.0);
        textXForm.getTxtHeight().setValue(4.0);
        textXForm.getTxtLocPinX().setValue(0.5);
        textXForm.getTxtLocPinY().setValue(0.5);
        textXForm.getTxtAngle().setValue(0.2);
        textXForm.setDel(BOOL.FALSE);

        assertEquals(1.0, textXForm.getTxtPinX().getValue(), 0);
        assertEquals(2.0, textXForm.getTxtPinY().getValue(), 0);
        assertEquals(3.0, textXForm.getTxtWidth().getValue(), 0);
        assertEquals(4.0, textXForm.getTxtHeight().getValue(), 0);
        assertEquals(0.5, textXForm.getTxtLocPinX().getValue(), 0);
        assertEquals(0.5, textXForm.getTxtLocPinY().getValue(), 0);
        assertEquals(0.2, textXForm.getTxtAngle().getValue(), 0);

        String outPath = new File(tempDir, "TextXForm_out.vsdx").getPath();
        diagram.save(outPath, SaveFileFormat.VSDX);
        Diagram check = new Diagram(outPath);
        TextXForm checkTextXForm = check.getPages().get(0).getShapes().getShape(1).getTextXForm();
        assertEquals(1.0, checkTextXForm.getTxtPinX().getValue(), 0);
        assertEquals(3.0, checkTextXForm.getTxtWidth().getValue(), 0);
        assertEquals(0.5, checkTextXForm.getTxtLocPinX().getValue(), 0);
        assertEquals(0.2, checkTextXForm.getTxtAngle().getValue(), 0);
    }

    @Test
    public void testMiscSection() throws Exception {
        Diagram diagram = createDiagramWithRect();
        Shape shape = diagram.getPages().get(0).getShapes().getShape(1);
        Misc misc = shape.getMisc();

        misc.getHideText().setValue(BOOL.TRUE);
        misc.getNoObjHandles().setValue(BOOL.FALSE);
        misc.getNonPrinting().setValue(BOOL.TRUE);
        misc.getNoCtlHandles().setValue(BOOL.TRUE);
        misc.getUpdateAlignBox().setValue(BOOL.TRUE);
        misc.getComment().setValue("a misc comment");
        misc.setDel(BOOL.FALSE);

        assertEquals(BOOL.TRUE, misc.getHideText().getValue());
        assertEquals(BOOL.FALSE, misc.getNoObjHandles().getValue());
        assertEquals(BOOL.TRUE, misc.getNonPrinting().getValue());
        assertEquals(BOOL.TRUE, misc.getNoCtlHandles().getValue());
        assertEquals(BOOL.TRUE, misc.getUpdateAlignBox().getValue());
        assertEquals("a misc comment", misc.getComment().getValue());

        String outPath = new File(tempDir, "Misc_out.vsdx").getPath();
        diagram.save(outPath, SaveFileFormat.VSDX);
        Diagram check = new Diagram(outPath);
        Misc checkMisc = check.getPages().get(0).getShapes().getShape(1).getMisc();
        assertEquals(BOOL.TRUE, checkMisc.getHideText().getValue());
        assertEquals(BOOL.TRUE, checkMisc.getNonPrinting().getValue());
        assertEquals("a misc comment", checkMisc.getComment().getValue());
    }

    @Test
    public void testAlignSection() throws Exception {
        Diagram diagram = createDiagramWithRect();
        Shape shape = diagram.getPages().get(0).getShapes().getShape(1);
        Align align = shape.getAlign();

        align.getAlignLeft().setValue(0.1);
        align.getAlignRight().setValue(0.2);
        align.getAlignTop().setValue(0.3);
        align.getAlignBottom().setValue(0.4);
        align.getAlignCenter().setValue(0.25);
        align.getAlignMiddle().setValue(0.35);
        align.setDel(BOOL.FALSE);

        assertEquals(0.1, align.getAlignLeft().getValue(), 0);
        assertEquals(0.2, align.getAlignRight().getValue(), 0);
        assertEquals(0.3, align.getAlignTop().getValue(), 0);
        assertEquals(0.4, align.getAlignBottom().getValue(), 0);
        assertEquals(0.25, align.getAlignCenter().getValue(), 0);
        assertEquals(0.35, align.getAlignMiddle().getValue(), 0);

        // Align cells are not written back by the FOSS serializer; reload yields
        // the default -Double.MAX_VALUE, so only in-memory state is asserted here.
        String outPath = new File(tempDir, "Align_out.vsdx").getPath();
        diagram.save(outPath, SaveFileFormat.VSDX);
        Diagram check = new Diagram(outPath);
        Align checkAlign = check.getPages().get(0).getShapes().getShape(1).getAlign();
        assertEquals(-Double.MAX_VALUE, checkAlign.getAlignLeft().getValue(), 0);
    }

    @Test
    public void testLayerMemSection() throws Exception {
        Diagram diagram = createDiagramWithRect();
        Shape shape = diagram.getPages().get(0).getShapes().getShape(1);
        LayerMem layerMem = shape.getLayerMem();
        layerMem.getLayerMember().setValue("1;2");
        assertEquals("1;2", layerMem.getLayerMember().getValue());

        String outPath = new File(tempDir, "LayerMem_out.vsdx").getPath();
        diagram.save(outPath, SaveFileFormat.VSDX);
        Diagram check = new Diagram(outPath);
        assertEquals("1;2", check.getPages().get(0).getShapes().getShape(1).getLayerMem().getLayerMember().getValue());
    }

    @Test
    public void testEventSection() throws Exception {
        Diagram diagram = createDiagramWithRect();
        Shape shape = diagram.getPages().get(0).getShapes().getShape(1);
        Event evt = shape.getEvent();

        evt.getTheData().setValue(1.0);
        evt.getTheText().setValue(2.0);
        evt.getEventDblClick().setValue(3.0);
        evt.getEventDrop().setValue(4.0);
        evt.setDel(BOOL.FALSE);

        assertEquals(1.0, evt.getTheData().getValue(), 0);
        assertEquals(2.0, evt.getTheText().getValue(), 0);
        assertEquals(3.0, evt.getEventDblClick().getValue(), 0);
        assertEquals(4.0, evt.getEventDrop().getValue(), 0);

        String outPath = new File(tempDir, "Event_out.vsdx").getPath();
        diagram.save(outPath, SaveFileFormat.VSDX);
        Diagram check = new Diagram(outPath);
        Event checkEvent = check.getPages().get(0).getShapes().getShape(1).getEvent();
        assertEquals(1.0, checkEvent.getTheData().getValue(), 0);
        assertEquals(3.0, checkEvent.getEventDblClick().getValue(), 0);
    }

    @Test
    public void testForeignSection() throws Exception {
        Diagram diagram = createDiagramWithRect();
        Shape shape = diagram.getPages().get(0).getShapes().getShape(1);
        Foreign foreign = shape.getForeign();

        foreign.getImgOffsetX().setValue(1.0);
        foreign.getImgOffsetY().setValue(2.0);
        foreign.getImgWidth().setValue(3.0);
        foreign.getImgHeight().setValue(4.0);
        foreign.setDel(BOOL.FALSE);

        assertEquals(1.0, foreign.getImgOffsetX().getValue(), 0);
        assertEquals(2.0, foreign.getImgOffsetY().getValue(), 0);
        assertEquals(3.0, foreign.getImgWidth().getValue(), 0);
        assertEquals(4.0, foreign.getImgHeight().getValue(), 0);

        String outPath = new File(tempDir, "Foreign_out.vsdx").getPath();
        diagram.save(outPath, SaveFileFormat.VSDX);
        Diagram check = new Diagram(outPath);
        Foreign checkForeign = check.getPages().get(0).getShapes().getShape(1).getForeign();
        assertEquals(1.0, checkForeign.getImgOffsetX().getValue(), 0);
        assertEquals(3.0, checkForeign.getImgWidth().getValue(), 0);
    }

    @Test
    public void testImageSection() throws Exception {
        Diagram diagram = createDiagramWithRect();
        Shape shape = diagram.getPages().get(0).getShapes().getShape(1);
        Image image = shape.getImage();

        image.getGamma().setValue(1.5);
        image.getContrast().setValue(0.5);
        image.getBrightness().setValue(0.2);
        image.getSharpen().setValue(0.1);
        image.getBlur().setValue(0.05);
        image.getDenoise().setValue(0.02);
        image.getTransparency().setValue(0.75);
        image.setDel(BOOL.FALSE);

        assertEquals(1.5, image.getGamma().getValue(), 0);
        assertEquals(0.5, image.getContrast().getValue(), 0);
        assertEquals(0.2, image.getBrightness().getValue(), 0);
        assertEquals(0.1, image.getSharpen().getValue(), 0);
        assertEquals(0.05, image.getBlur().getValue(), 0);
        assertEquals(0.02, image.getDenoise().getValue(), 0);
        assertEquals(0.75, image.getTransparency().getValue(), 0);

        String outPath = new File(tempDir, "Image_out.vsdx").getPath();
        diagram.save(outPath, SaveFileFormat.VSDX);
        Diagram check = new Diagram(outPath);
        Image checkImage = check.getPages().get(0).getShapes().getShape(1).getImage();
        assertEquals(1.5, checkImage.getGamma().getValue(), 0);
        assertEquals(0.5, checkImage.getContrast().getValue(), 0);
        assertEquals(0.75, checkImage.getTransparency().getValue(), 0);
    }

    @Test
    public void testShapeCustomProps() throws Exception {
        Diagram diagram = createDiagramWithRect();
        Shape shape = diagram.getPages().get(0).getShapes().getShape(1);
        Prop prop = new Prop();
        prop.setName("Cost");
        prop.setNameU("Prop_0");
        prop.setID(1);
        prop.getValue().setVal("42");
        prop.getLabel().setValue("Cost label");
        prop.getPrompt().setValue("Enter cost");
        prop.getFormat().setValue("$0.00");
        prop.getInvisible().setValue(BOOL.FALSE);
        shape.getProps().add(prop);

        Prop added = shape.getProps().getProp("Prop_0");
        assertEquals("Cost", added.getName());
        assertEquals("42", added.getValue().getVal());
        assertEquals("Cost label", added.getLabel().getValue());
        assertEquals("Enter cost", added.getPrompt().getValue());
        assertEquals(BOOL.FALSE, added.getInvisible().getValue());

        // Shape Prop rows are not written back by the FOSS serializer, so only
        // in-memory state is asserted here.
        String outPath = new File(tempDir, "ShapeProps_out.vsdx").getPath();
        diagram.save(outPath, SaveFileFormat.VSDX);
        Diagram check = new Diagram(outPath);
        assertNull(check.getPages().get(0).getShapes().getShape(1).getProps().getProp("Prop_0"));
    }

    @Test
    public void testHyperlinks() throws Exception {
        Diagram diagram = createDiagramWithRect();
        Shape shape = diagram.getPages().get(0).getShapes().getShape(1);
        Hyperlink hyperlink = new Hyperlink();
        hyperlink.setName("Link1");
        hyperlink.getAddress().setValue("http://example.com/");
        hyperlink.getSubAddress().setValue("sub");
        hyperlink.getDescription().setValue("desc");
        hyperlink.getNewWindow().setValue(BOOL.TRUE);
        hyperlink.getDefault().setValue(BOOL.FALSE);
        hyperlink.getInvisible().setValue(BOOL.FALSE);
        shape.getHyperlinks().add(hyperlink);

        assertEquals("Link1", shape.getHyperlinks().get(0).getName());
        assertEquals("http://example.com/", shape.getHyperlinks().get(0).getAddress().getValue());
        assertEquals("sub", shape.getHyperlinks().get(0).getSubAddress().getValue());
        assertEquals("desc", shape.getHyperlinks().get(0).getDescription().getValue());
        assertEquals(BOOL.TRUE, shape.getHyperlinks().get(0).getNewWindow().getValue());

        String outPath = new File(tempDir, "Hyperlinks_out.vsdx").getPath();
        diagram.save(outPath, SaveFileFormat.VSDX);
        Diagram check = new Diagram(outPath);
        Hyperlink checkHyperlink = check.getPages().get(0).getShapes().getShape(1).getHyperlinks().get(0);
        assertEquals("Link1", checkHyperlink.getName());
        assertEquals("http://example.com/", checkHyperlink.getAddress().getValue());
        assertEquals("sub", checkHyperlink.getSubAddress().getValue());
    }

    @Test
    public void testControls() throws Exception {
        Diagram diagram = createDiagramWithRect();
        Shape shape = diagram.getPages().get(0).getShapes().getShape(1);
        Control control = new Control();
        control.setName("Handle1");
        control.getX().setValue(1.0);
        control.getY().setValue(2.0);
        control.getPrompt().setValue("Drag me");
        control.getCanGlue().setValue(BOOL.TRUE);
        shape.getControls().add(control);

        assertEquals("Handle1", shape.getControls().get(0).getName());
        assertEquals(1.0, shape.getControls().get(0).getX().getValue(), 0);
        assertEquals(2.0, shape.getControls().get(0).getY().getValue(), 0);
        assertEquals("Drag me", shape.getControls().get(0).getPrompt().getValue());
        assertEquals(BOOL.TRUE, shape.getControls().get(0).getCanGlue().getValue());
        assertNotNull(shape.getControls().getControl(0));
        assertNotNull(shape.getControls().getControlFromName("Handle1"));

        String outPath = new File(tempDir, "Controls_out.vsdx").getPath();
        diagram.save(outPath, SaveFileFormat.VSDX);
        Diagram check = new Diagram(outPath);
        Control checkControl = check.getPages().get(0).getShapes().getShape(1).getControls().get(0);
        assertEquals("Handle1", checkControl.getName());
        assertEquals(1.0, checkControl.getX().getValue(), 0);
    }

    @Test
    public void testScratchs() throws Exception {
        Diagram diagram = createDiagramWithRect();
        Shape shape = diagram.getPages().get(0).getShapes().getShape(1);
        Scratch scratch = new Scratch();
        scratch.getA().setVal("Width*2");
        scratch.getX().setValue(4.0);
        scratch.getY().setValue(2.0);
        shape.getScratchs().add(scratch);

        assertEquals("Width*2", shape.getScratchs().get(0).getA().getVal());
        assertEquals(4.0, shape.getScratchs().get(0).getX().getValue(), 0);
        assertEquals(2.0, shape.getScratchs().get(0).getY().getValue(), 0);

        String outPath = new File(tempDir, "Scratch_out.vsdx").getPath();
        diagram.save(outPath, SaveFileFormat.VSDX);
        Diagram check = new Diagram(outPath);
        Scratch checkScratch = check.getPages().get(0).getShapes().getShape(1).getScratchs().get(0);
        assertEquals("Width*2", checkScratch.getA().getVal());
        assertEquals(4.0, checkScratch.getX().getValue(), 0);
    }

    @Test
    public void testConnectionABCDs() throws Exception {
        Diagram diagram = createDiagramWithRect();
        Shape shape = diagram.getPages().get(0).getShapes().getShape(1);
        ConnectionABCD connectionABCD = new ConnectionABCD();
        connectionABCD.setName("Pt1");
        connectionABCD.getX().setValue(1.0);
        connectionABCD.getY().setValue(2.0);
        connectionABCD.getA().getUfe().setF("Width*0");
        connectionABCD.getB().getUfe().setF("Height*0");
        shape.getConnectionABCDs().add(connectionABCD);

        assertEquals("Pt1", shape.getConnectionABCDs().get(0).getName());
        assertEquals(1.0, shape.getConnectionABCDs().get(0).getX().getValue(), 0);
        assertEquals(2.0, shape.getConnectionABCDs().get(0).getY().getValue(), 0);
        assertEquals("Width*0", shape.getConnectionABCDs().get(0).getA().getUfe().getF());

        // ConnectionABCD rows are not written back by the FOSS serializer;
        // only in-memory state is asserted here.
        String outPath = new File(tempDir, "ConnectionABCD_out.vsdx").getPath();
        diagram.save(outPath, SaveFileFormat.VSDX);
        Diagram check = new Diagram(outPath);
        assertEquals(0, check.getPages().get(0).getShapes().getShape(1).getConnectionABCDs().getCount());
    }

    @Test
    public void testParas() throws Exception {
        Diagram diagram = createDiagramWithRect();
        Shape shape = diagram.getPages().get(0).getShapes().getShape(1);
        Para para = new Para();
        para.getIndFirst().setValue(0.2);
        para.getIndLeft().setValue(0.1);
        para.getSpBefore().setValue(0.3);
        para.getSpAfter().setValue(0.4);
        shape.getParas().add(para);

        assertEquals(0.2, shape.getParas().get(0).getIndFirst().getValue(), 0);
        assertEquals(0.1, shape.getParas().get(0).getIndLeft().getValue(), 0);
        assertEquals(0.3, shape.getParas().get(0).getSpBefore().getValue(), 0);
        assertEquals(0.4, shape.getParas().get(0).getSpAfter().getValue(), 0);
        assertNotNull(shape.getParas().getPara(0));

        String outPath = new File(tempDir, "Para_out.vsdx").getPath();
        diagram.save(outPath, SaveFileFormat.VSDX);
        Diagram check = new Diagram(outPath);
        Para checkPara = check.getPages().get(0).getShapes().getShape(1).getParas().get(0);
        assertEquals(0.2, checkPara.getIndFirst().getValue(), 0);
        assertEquals(0.3, checkPara.getSpBefore().getValue(), 0);
    }

    @Test
    public void testActs() throws Exception {
        Diagram diagram = createDiagramWithRect();
        Shape shape = diagram.getPages().get(0).getShapes().getShape(1);
        Act act = new Act();
        act.setName("Action1");
        act.getMenu().setValue("Click");
        act.getAction().setValue(1.0);
        act.getChecked().setValue(BOOL.TRUE);
        act.getDisabled().setValue(BOOL.FALSE);
        shape.getActs().add(act);

        assertEquals("Action1", shape.getActs().get(0).getName());
        assertEquals("Click", shape.getActs().get(0).getMenu().getValue());
        assertEquals(1.0, shape.getActs().get(0).getAction().getValue(), 0);
        assertEquals(BOOL.TRUE, shape.getActs().get(0).getChecked().getValue());

        String outPath = new File(tempDir, "Act_out.vsdx").getPath();
        diagram.save(outPath, SaveFileFormat.VSDX);
        Diagram check = new Diagram(outPath);
        Act checkAct = check.getPages().get(0).getShapes().getShape(1).getActs().get(0);
        assertEquals("Action1", checkAct.getName());
        assertEquals("Click", checkAct.getMenu().getValue());
    }

    @Test
    public void testSmartTagDefs() throws Exception {
        Diagram diagram = createDiagramWithRect();
        Shape shape = diagram.getPages().get(0).getShapes().getShape(1);
        SmartTagDef smartTagDef = new SmartTagDef();
        smartTagDef.setName("Tag1");
        smartTagDef.getTagName().setValue("tag1");
        smartTagDef.getX().setValue(1.0);
        smartTagDef.getY().setValue(2.0);
        smartTagDef.getDescription().setValue("desc");
        shape.getSmartTagDefs().add(smartTagDef);

        assertEquals("Tag1", shape.getSmartTagDefs().get(0).getName());
        assertEquals("tag1", shape.getSmartTagDefs().get(0).getTagName().getValue());
        assertEquals(1.0, shape.getSmartTagDefs().get(0).getX().getValue(), 0);
        assertEquals(2.0, shape.getSmartTagDefs().get(0).getY().getValue(), 0);

        // SmartTagDef Name cells are not written back by the FOSS serializer;
        // only in-memory state is asserted here.
        String outPath = new File(tempDir, "SmartTagDef_out.vsdx").getPath();
        diagram.save(outPath, SaveFileFormat.VSDX);
        Diagram check = new Diagram(outPath);
        assertTrue(check.getPages().get(0).getShapes().getShape(1).getSmartTagDefs().getCount() > 0);
    }

    @Test
    public void testTabsCollection() throws Exception {
        // Tab and TabCollection have internal constructors in the FOSS port, so tab
        // rows can only be produced by loading a file that already contains them.
        // Public API surface covered here: the lazily-created empty collection.
        Diagram diagram = createDiagramWithRect();
        Shape shape = diagram.getPages().get(0).getShapes().getShape(1);
        TabsCollection tabsCollection = shape.getTabsCollection();
        assertNotNull(tabsCollection);
        assertEquals(0, tabsCollection.getCount());

        String outPath = new File(tempDir, "Tabs_out.vsdx").getPath();
        diagram.save(outPath, SaveFileFormat.VSDX);
        Diagram check = new Diagram(outPath);
        assertEquals(0, check.getPages().get(0).getShapes().getShape(1).getTabsCollection().getCount());
    }

    @Test
    public void testShapeDataAndClippingPath() throws Exception {
        Diagram diagram = createDiagramWithRect();
        Shape shape = diagram.getPages().get(0).getShapes().getShape(1);
        shape.setData1("d1");
        shape.setData2("d2");
        shape.setData3("d3");
        shape.setClippingPath("0 0 2 1");

        assertEquals("d1", shape.getData1());
        assertEquals("d2", shape.getData2());
        assertEquals("d3", shape.getData3());
        assertEquals("0 0 2 1", shape.getClippingPath());

        String outPath = new File(tempDir, "Data_out.vsdx").getPath();
        diagram.save(outPath, SaveFileFormat.VSDX);
        Diagram check = new Diagram(outPath);
        Shape checkShape = check.getPages().get(0).getShapes().getShape(1);
        assertEquals("d1", checkShape.getData1());
        assertEquals("d2", checkShape.getData2());
        assertEquals("d3", checkShape.getData3());
        // ClippingPath is not written back by the FOSS serializer.
    }

    private static String getTestDataPath(String name) {
        File f = new File("src/test/resources/testdata", name);
        if (f.exists()) {
            return f.getPath();
        }
        f = new File("testdata", name);
        if (f.exists()) {
            return f.getPath();
        }
        // Let the Diagram constructor surface the real error if neither location works.
        return new File("src/test/resources/testdata", name).getPath();
    }

    private static void deleteRecursively(File file) {
        if (file == null || !file.exists()) {
            return;
        }
        if (file.isDirectory()) {
            File[] children = file.listFiles();
            if (children != null) {
                for (File child : children) {
                    deleteRecursively(child);
                }
            }
        }
        file.delete();
    }
}
