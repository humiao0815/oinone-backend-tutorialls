package pro.shushi.oinone.trutorials.ce.expenses.api.extpoint;

import pro.shushi.oinone.trutorials.expenses.api.model.ProjectType;
import pro.shushi.pamirs.meta.annotation.Ext;
import pro.shushi.pamirs.meta.annotation.ExtPoint;

@Ext(ProjectType.class)
public interface ProjectTypeExtpoint {
    @ExtPoint(displayName = "ProjectType的create函数前置扩展点")
    public ProjectType createBefore(ProjectType data);
}
