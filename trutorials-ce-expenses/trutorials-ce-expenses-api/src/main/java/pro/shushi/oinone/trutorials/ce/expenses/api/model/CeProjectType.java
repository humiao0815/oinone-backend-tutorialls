package pro.shushi.oinone.trutorials.ce.expenses.api.model;

import pro.shushi.oinone.trutorials.expenses.api.model.ProjectType;
import pro.shushi.pamirs.meta.annotation.Field;
import pro.shushi.pamirs.meta.annotation.Model;

@Model.model(CeProjectType.MODEL_MODEL)
@Model(displayName = "项目类型扩展")
public class CeProjectType extends ProjectType {
    public static final String MODEL_MODEL  = "ce.expenses.CeProjectType";
    @Field.Text
    @Field(displayName = "类型描述",required = true)
    private String description;
}
