package pro.shushi.oinone.trutorials.ce.expenses.core.init;

import pro.shushi.oinone.trutorials.ce.expenses.api.model.CeProjectType;
import pro.shushi.pamirs.boot.base.constants.ViewActionConstants;
import pro.shushi.pamirs.boot.base.ux.annotation.action.UxRoute;
import pro.shushi.pamirs.boot.base.ux.annotation.navigator.UxMenu;
import pro.shushi.pamirs.boot.base.ux.annotation.navigator.UxMenus;

@UxMenus public class CeExpensesMenus implements ViewActionConstants {
    @UxMenu("扩展菜单")
    class ExpensesCeMenu{
        @UxMenu("新项目类型") @UxRoute(CeProjectType.MODEL_MODEL)  class CeProjectTypeMenu{}
    }
}
