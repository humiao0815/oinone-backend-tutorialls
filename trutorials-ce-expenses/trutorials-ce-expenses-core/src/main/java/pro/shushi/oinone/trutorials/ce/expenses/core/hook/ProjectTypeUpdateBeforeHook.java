package pro.shushi.oinone.trutorials.ce.expenses.core.hook;

import org.springframework.stereotype.Component;
import pro.shushi.oinone.trutorials.ce.expenses.api.model.CeProjectType;
import pro.shushi.pamirs.meta.annotation.Hook;
import pro.shushi.pamirs.meta.api.core.faas.HookBefore;
import pro.shushi.pamirs.meta.api.dto.fun.Function;
import pro.shushi.pamirs.meta.api.session.PamirsSession;

@Component
public class ProjectTypeUpdateBeforeHook implements HookBefore {
    @Override
    @Hook(model={CeProjectType.MODEL_MODEL},fun={"update"},priority = 1)
    public Object run(Function function, Object... args) {
        System.out.println("更新数据");
        PamirsSession.getMessageHub().info("CeProjectType的update函数BeforeHook");
        return args;
    }
}
