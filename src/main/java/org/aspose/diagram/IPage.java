package org.aspose.diagram;

/**
 * This interface is used for unit test to create Mock object of Page.
 */
interface IPage {
    Page getAssociatedPage();
    void setAssociatedPage(Page associatedPage);

    int getBackground();
    void setBackground(int background);

    Page getBackPage();
    void setBackPage(Page backPage);

    ConnectCollection getConnects();

    int getID();
    void setID(int id);

    String getName();
    void setName(String name);

    String getNameU();
    void setNameU(String nameU);

    PageSheet getPageSheet();

    int getReviewerID();
    void setReviewerID(int reviewerID);

    ShapeCollection getShapes();

    double getViewCenterX();
    void setViewCenterX(double viewCenterX);

    double getViewCenterY();
    void setViewCenterY(double viewCenterY);

    double getViewScale();
    void setViewScale(double viewScale);
}
