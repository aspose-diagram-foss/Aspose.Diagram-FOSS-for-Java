package org.aspose.diagram;

/**
 * Mapper for Group class (Vsdx).
 */
class GroupMapperVsdx extends VsdxMapper {

    // Private fields
    private Group m_Group;

    // Public Constructors
    GroupMapperVsdx(Group group, VsdxXmlHelper xmlHelper) {
        super(group.getNode(), xmlHelper);
        this.m_Group = group;
    }

    void loadChildElements(String value) {
        switch (value) {
            case DGConst.GroupConst.SELECT_MODE:
                loadSelectMode();
                break;
            case DGConst.GroupConst.DISPLAY_MODE:
                loadDisplayMode();
                break;
            case DGConst.GroupConst.IS_DROP_TARGET:
                loadIsDropTarget();
                break;
            case DGConst.GroupConst.IS_SNAP_TARGET:
                loadIsSnapTarget();
                break;
            case DGConst.GroupConst.IS_TEXT_EDIT_TARGET:
                loadIsTextEditTarget();
                break;
            case DGConst.GroupConst.DONT_MOVE_CHILDREN:
                loadDontMoveChildren();
                break;
            default:
                // No action for other values
                break;
        }
    }

    // Private methods – Load section
    void loadSelectMode() {
        loadValue(this.m_Group.getSelectMode().getUfe());
        this.m_Group.getSelectMode().setValue(
                (int) getXmlHelperR().readAttributeInt(VsdxConst.V, ShareConst.INT_DEFAULT));
    }

    void loadDisplayMode() {
        loadValue(this.m_Group.getDisplayMode().getUfe());
        this.m_Group.getDisplayMode().setValue(
                (int) getXmlHelperR().readAttributeInt(VsdxConst.V, ShareConst.INT_DEFAULT));
    }

    void loadIsDropTarget() {
        loadValue(this.m_Group.getIsDropTarget());
    }

    void loadIsSnapTarget() {
        loadValue(this.m_Group.getIsSnapTarget());
    }

    void loadIsTextEditTarget() {
        loadValue(this.m_Group.getIsTextEditTarget());
    }

    void loadDontMoveChildren() {
        loadValue(this.m_Group.getDontMoveChildren());
    }
}
