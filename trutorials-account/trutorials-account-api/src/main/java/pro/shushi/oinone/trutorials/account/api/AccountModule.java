package pro.shushi.oinone.trutorials.account.api;

import org.springframework.stereotype.Component;
import pro.shushi.oinone.trutorials.expenses.api.ExpensesModule;
import pro.shushi.pamirs.meta.annotation.Module;
import pro.shushi.pamirs.meta.base.PamirsModule;
import pro.shushi.pamirs.meta.common.constants.ModuleConstants;

@Component
@Module(
        name = AccountModule.MODULE_NAME,
        displayName = "会计",
        upstreams = ExpensesModule.MODULE_MODULE,
        version = "1.0.0",
        priority = 1,
        dependencies = {ModuleConstants.MODULE_BASE}
)
@Module.module(AccountModule.MODULE_MODULE)
@Module.Advanced(selfBuilt = true, application = true)
public class AccountModule implements PamirsModule {

    public static final String MODULE_MODULE = "account";

    public static final String MODULE_NAME = "account";

    @Override
    public String[] packagePrefix() {
        return new String[]{
                "pro.shushi.oinone.trutorials.account"
        };
    }
}