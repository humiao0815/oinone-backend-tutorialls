package pro.shushi.oinone.trutorials.account.core.init;

import pro.shushi.oinone.trutorials.account.api.model.AccountVoucher;
import pro.shushi.pamirs.boot.base.constants.ViewActionConstants;
import pro.shushi.pamirs.boot.base.ux.annotation.action.UxRoute;
import pro.shushi.pamirs.boot.base.ux.annotation.navigator.UxMenu;
import pro.shushi.pamirs.boot.base.ux.annotation.navigator.UxMenus;

@UxMenus
public class AccountMenus implements ViewActionConstants {
    @UxMenu("凭证管理") @UxRoute(AccountVoucher.MODEL_MODEL) class AccountModelMenu { }
}
