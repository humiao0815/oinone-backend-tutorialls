package pro.shushi.oinone.trutorials.ce.expenses.core.extpoint;

import pro.shushi.oinone.trutorials.ce.expenses.api.extpoint.ProjectTypeExtpoint;
import pro.shushi.oinone.trutorials.expenses.api.model.ProjectType;
import pro.shushi.pamirs.meta.annotation.Ext;
import pro.shushi.pamirs.meta.annotation.ExtPoint;
import pro.shushi.pamirs.meta.api.session.PamirsSession;

@Ext(ProjectType.class)
public class ProjectTypeExtpointImpl implements ProjectTypeExtpoint {
    @Override
    @ExtPoint.Implement(displayName = "ProjectType的create函数前置扩展点实现",
    expression = "context.requestFromModule==\"ce_expenses\"")
    public ProjectType createBefore(ProjectType data) {
        PamirsSession.getMessageHub().info("ProjectType的create函数前置扩展点实现");
        return data;
    }
}
