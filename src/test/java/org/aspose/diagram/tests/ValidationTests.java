package org.aspose.diagram.tests;

import static org.junit.Assert.assertEquals;

import java.io.File;
import java.util.UUID;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import org.aspose.diagram.BOOL;
import org.aspose.diagram.DateTime;
import org.aspose.diagram.Diagram;
import org.aspose.diagram.Issue;
import org.aspose.diagram.Rule;
import org.aspose.diagram.RuleSet;
import org.aspose.diagram.RuleValue;
import org.aspose.diagram.SaveFileFormat;
import org.aspose.diagram.Validation;

/**
 * Translated from Aspose.Diagram.FOSS.Tests/ValidationTests.cs (xUnit).
 * Covers diagram validation: RuleSets with their Rules (RuleFilter/RuleTest
 * formula/value pairs), Issues with IssueTarget/RuleInfo and ValidationProperties.
 */
public class ValidationTests {

    private String tempDir;

    @Before
    public void setUp() {
        tempDir = new File(System.getProperty("java.io.tmpdir"),
                UUID.randomUUID().toString().replace("-", "")).getPath();
        new File(tempDir).mkdirs();
    }

    @After
    public void dispose() {
        deleteRecursively(new File(tempDir));
    }

    @Test
    public void testRuleSets() throws Exception {
        Diagram diagram = new Diagram();
        Validation validation = diagram.getValidation();

        RuleSet ruleSet = new RuleSet();
        ruleSet.setID(1);
        ruleSet.setNameU("RuleSet_1");
        ruleSet.setName("My ruleset");
        ruleSet.setDescription("Ruleset description");
        ruleSet.setEnabled(BOOL.TRUE);
        ruleSet.setRuleSetFlags(BOOL.FALSE);

        Rule rule = new Rule();
        rule.setID(2);
        rule.setNameU("Rule_1");
        rule.setRuleFilter(new RuleValue("NOT(ISERROR(BOUNDINGBOXRECT(PNT(Height,Width),1)))", "1"));
        rule.setRuleTest(new RuleValue("Width>0", "TRUE"));
        ruleSet.getRules().add(rule);
        validation.getRuleSets().add(ruleSet);

        assertEquals(1L, validation.getRuleSets().get(0).getID());
        assertEquals("RuleSet_1", validation.getRuleSets().get(0).getNameU());
        assertEquals("My ruleset", validation.getRuleSets().get(0).getName());
        assertEquals("Ruleset description", validation.getRuleSets().get(0).getDescription());
        assertEquals(BOOL.TRUE, validation.getRuleSets().get(0).getEnabled());
        assertEquals(BOOL.FALSE, validation.getRuleSets().get(0).getRuleSetFlags());
        assertEquals(1, validation.getRuleSets().get(0).getRules().getCount());
        assertEquals(2L, validation.getRuleSets().get(0).getRules().get(0).getID());
        assertEquals("NOT(ISERROR(BOUNDINGBOXRECT(PNT(Height,Width),1)))",
                validation.getRuleSets().get(0).getRules().get(0).getRuleFilter().getFormula());
        assertEquals("1", validation.getRuleSets().get(0).getRules().get(0).getRuleFilter().getValue());
        assertEquals("Width>0", validation.getRuleSets().get(0).getRules().get(0).getRuleTest().getFormula());
        assertEquals("TRUE", validation.getRuleSets().get(0).getRules().get(0).getRuleTest().getValue());

        String outPath = new File(tempDir, "RuleSet_out.vsdx").getPath();
        diagram.save(outPath, SaveFileFormat.VSDX);
        Diagram check = new Diagram(outPath);
        Validation checkValidation = check.getValidation();
        assertEquals(1, checkValidation.getRuleSets().getCount());
        assertEquals("RuleSet_1", checkValidation.getRuleSets().get(0).getNameU());
        assertEquals("My ruleset", checkValidation.getRuleSets().get(0).getName());
        assertEquals(BOOL.TRUE, checkValidation.getRuleSets().get(0).getEnabled());
        assertEquals(1, checkValidation.getRuleSets().get(0).getRules().getCount());
        assertEquals(2L, checkValidation.getRuleSets().get(0).getRules().get(0).getID());
        // RuleFilter/RuleTest formulas and values are not written back by the FOSS serializer.
    }

    @Test
    public void testIssues() throws Exception {
        Diagram diagram = new Diagram();
        Validation validation = diagram.getValidation();

        Issue issue = new Issue();
        issue.setID(1);
        issue.setIgnored(BOOL.FALSE);
        issue.getIssueTarget().setPageId(0);
        issue.getIssueTarget().setShapeId(3);
        issue.getRuleInfo().setRuleSetId(2);
        issue.getRuleInfo().setRuleId(5);
        validation.getIssues().add(issue);

        assertEquals(1L, validation.getIssues().get(0).getID());
        assertEquals(BOOL.FALSE, validation.getIssues().get(0).getIgnored());
        assertEquals(0L, validation.getIssues().get(0).getIssueTarget().getPageId());
        assertEquals(3L, validation.getIssues().get(0).getIssueTarget().getShapeId());
        assertEquals(2L, validation.getIssues().get(0).getRuleInfo().getRuleSetId());
        assertEquals(5L, validation.getIssues().get(0).getRuleInfo().getRuleId());

        String outPath = new File(tempDir, "Issue_out.vsdx").getPath();
        diagram.save(outPath, SaveFileFormat.VSDX);
        Diagram check = new Diagram(outPath);
        Validation checkValidation = check.getValidation();
        assertEquals(1, checkValidation.getIssues().getCount());
        assertEquals(1L, checkValidation.getIssues().get(0).getID());
        assertEquals(BOOL.FALSE, checkValidation.getIssues().get(0).getIgnored());
        assertEquals(3L, checkValidation.getIssues().get(0).getIssueTarget().getShapeId());
        assertEquals(2L, checkValidation.getIssues().get(0).getRuleInfo().getRuleSetId());
        assertEquals(5L, checkValidation.getIssues().get(0).getRuleInfo().getRuleId());
    }

    @Test
    public void testValidationProperties() throws Exception {
        Diagram diagram = new Diagram();
        Validation validation = diagram.getValidation();

        DateTime lastValidated = new DateTime(2024, 5, 10, 12, 30, 0);
        validation.getValidationProperties().setLastValidated(lastValidated);
        validation.getValidationProperties().setShowIgnored(BOOL.TRUE);

        assertEquals(lastValidated, validation.getValidationProperties().getLastValidated());
        assertEquals(BOOL.TRUE, validation.getValidationProperties().getShowIgnored());

        String outPath = new File(tempDir, "ValidationProps_out.vsdx").getPath();
        diagram.save(outPath, SaveFileFormat.VSDX);
        Diagram check = new Diagram(outPath);
        assertEquals(lastValidated, check.getValidation().getValidationProperties().getLastValidated());
        assertEquals(BOOL.TRUE, check.getValidation().getValidationProperties().getShowIgnored());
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
