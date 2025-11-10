package pro.shushi.oinone.trutorials.expenses.account.api;

import org.springframework.stereotype.Component;
import pro.shushi.oinone.trutorials.account.api.AccountModule;
import pro.shushi.oinone.trutorials.expenses.api.ExpensesModule;
import pro.shushi.pamirs.meta.annotation.Module;
import pro.shushi.pamirs.meta.base.PamirsModule;
import pro.shushi.pamirs.meta.common.constants.ModuleConstants;

@Component
@Module(
        name=ExpensesAccountModule.MODULE_NAME,
        displayName = "费用会计链接模块",
        version = "1.0.0",
        priority = 1,
        dependencies = {ModuleConstants.MODULE_BASE,
                AccountModule.MODULE_MODULE,
                ExpensesModule.MODULE_MODULE
        }
)
@Module.module(ExpensesAccountModule.MODULE_MODULE)
@Module.Advanced(selfBuilt = true,application = false)
public class ExpensesAccountModule implements PamirsModule {
    public static final String MODULE_MODULE="expenses_account";
    public static final String MODULE_NAME="expensesAccount";
    @Override
    public String[] packagePrefix(){
        return new String[]{"pro.shushi.oinone.trutorials.link"};
    }
}
