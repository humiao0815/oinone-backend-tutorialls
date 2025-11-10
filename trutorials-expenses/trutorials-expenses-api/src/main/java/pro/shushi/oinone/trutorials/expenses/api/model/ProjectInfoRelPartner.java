package pro.shushi.oinone.trutorials.expenses.api.model;


import pro.shushi.pamirs.meta.annotation.Field;
import pro.shushi.pamirs.meta.annotation.Model;
import pro.shushi.pamirs.meta.base.BaseRelation;

@Model.model(ProjectInfoRelPartner.MODEL_MODEL)
@Model(displayName = "项目与合作伙伴关联表")
public class ProjectInfoRelPartner extends BaseRelation {
    public static final String MODEL_MODEL = "expenses.ProjectInfoRelPartner";

    @Field(displayName = "项目信息Id")
    private Long projectInfoId;

    @Field(displayName = "合作伙伴Id")
    private Long partnerID;
}
