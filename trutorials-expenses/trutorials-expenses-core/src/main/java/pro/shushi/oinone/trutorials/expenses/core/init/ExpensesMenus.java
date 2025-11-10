package pro.shushi.oinone.trutorials.expenses.core.init;

import pro.shushi.oinone.trutorials.expenses.api.model.ProjectInfo;
import pro.shushi.oinone.trutorials.expenses.api.model.ProjectType;
import pro.shushi.oinone.trutorials.expenses.api.model.TestModel;
import pro.shushi.pamirs.boot.base.constants.ViewActionConstants;
import pro.shushi.pamirs.boot.base.ux.annotation.action.UxRoute;
import pro.shushi.pamirs.boot.base.ux.annotation.navigator.UxMenu;
import pro.shushi.pamirs.boot.base.ux.annotation.navigator.UxMenus;

@UxMenus public class ExpensesMenus implements ViewActionConstants {
    @UxMenu("基本数据")
    class ExpensesBaseMenu {
        @UxMenu("测试菜单") @UxRoute(TestModel.MODEL_MODEL) class TestModelMenu { }
        @UxMenu("项目管理") @UxRoute(ProjectInfo.MODEL_MODEL) class ProjectInfoMenu { }
        @UxMenu("项目类型") @UxRoute(ProjectType.MODULE_MODEL) class ProjectTypeMenu { }
    }
}