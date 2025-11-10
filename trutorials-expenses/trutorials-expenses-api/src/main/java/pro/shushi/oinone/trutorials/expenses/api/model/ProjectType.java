package pro.shushi.oinone.trutorials.expenses.api.model;

import pro.shushi.pamirs.boot.base.ux.annotation.field.UxWidget;
import pro.shushi.pamirs.boot.base.ux.annotation.view.UxTableSearch;
import pro.shushi.pamirs.meta.annotation.Field;
import pro.shushi.pamirs.meta.annotation.Model;
import pro.shushi.pamirs.meta.base.IdModel;

import java.util.List;

@Model.model(ProjectType.MODULE_MODEL)
@Model(displayName = "项目类型")
@Model.Advanced(ordering = "name ASC")
public class ProjectType extends IdModel {
    public  static final String MODULE_MODEL = "expenses.ProjectType";

    @UxTableSearch.FieldWidget(@UxWidget())
    @Field(displayName = "名称",required = true)
    private String name;

    @Field.one2many
    @Field(displayName = "项目列表")
    @Field.Relation(relationFields = {"id"},referenceFields = {"projectTypeId"})
    private List<ProjectInfo> projects;
}
