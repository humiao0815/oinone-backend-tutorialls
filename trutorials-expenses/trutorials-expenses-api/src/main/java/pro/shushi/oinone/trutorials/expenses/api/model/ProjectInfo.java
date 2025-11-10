package pro.shushi.oinone.trutorials.expenses.api.model;

import pro.shushi.oinone.trutorials.expenses.api.enums.ProjectVisibliltyEnum;
import pro.shushi.pamirs.boot.base.ux.annotation.field.UxWidget;
import pro.shushi.pamirs.boot.base.ux.annotation.view.UxForm;
import pro.shushi.pamirs.boot.base.ux.annotation.view.UxTableSearch;
import pro.shushi.pamirs.business.api.enumeration.BusinessPartnerTypeEnum;
import pro.shushi.pamirs.business.api.model.PamirsPartner;
import pro.shushi.pamirs.core.common.enmu.DataStatusEnum;
import pro.shushi.pamirs.meta.annotation.Field;
import pro.shushi.pamirs.meta.annotation.Function;
import pro.shushi.pamirs.meta.annotation.Model;
import pro.shushi.pamirs.meta.annotation.Prop;
import pro.shushi.pamirs.meta.annotation.validation.Validation;
import pro.shushi.pamirs.meta.base.IdModel;
import pro.shushi.pamirs.meta.enmu.DateFormatEnum;
import pro.shushi.pamirs.meta.enmu.DateTypeEnum;
import pro.shushi.pamirs.meta.enmu.FunctionOpenEnum;
import pro.shushi.pamirs.meta.enmu.FunctionTypeEnum;
import pro.shushi.pamirs.user.api.model.PamirsUser;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

@Model.model(ProjectInfo.MODEL_MODEL)
@Model(displayName = "项目信息")
@Model.Advanced(ordering = "name asc")
public class ProjectInfo extends IdModel {
    public static final String MODEL_MODEL="expenses.ProjectInfo";
//  可搜索
    @UxTableSearch.FieldWidget(@UxWidget())
    @Field.String
    @UxForm.FieldWidget(@UxWidget(readonly = "true",hint = "为空时自动生成"))
//  编码生成器规则
    @Field.Sequence(sequence = "SEQ",prefix = "P",size = 5,step = 1,initial = 10000)
    @Field(displayName = "项目编码",unique = true)
    private String code;

    @UxTableSearch.FieldWidget(@UxWidget())
    @Field(displayName = "项目名称",required = true)
    private String name;

    @Field.Text
    @Field(displayName = "项目描述")
    private String remark;

    @Field(displayName = "开始时间")
    @Field.Date(type = DateTypeEnum.DATE,format = DateFormatEnum.DATE)
    private Date startDate;

    @UxTableSearch.FieldWidget(@UxWidget())
    @Field(displayName = "所属年份",required = true)
    @Field.Date(type = DateTypeEnum.YEAR,format = DateFormatEnum.YEAR)
    private Date projectYear;

    @Field.Integer
    @Field(displayName = "人员投入规模",defaultValue = "1")
    private Integer staffSize;

    @Field.Float(D = 2)
    @Field(displayName = "人均预算")
    private BigDecimal budgetPerCapita;

    @Field.Float(D = 2)
    @Validation(ruleWithTips = {
            @Validation.Rule(value="budgetAmount>=0&&budgetAmount<100000",error = "项目预算大于等于0且小于100000")
    })
    @Field(displayName = "项目预算")
    @UxForm.FieldWidget(@UxWidget(config = {@Prop(name="compute",value = "activeRecord.staffSize*activeRecord.budgetPerCapita")}))
    private BigDecimal budgetAmount;

    @Field.Enum
    @UxForm.FieldWidget(@UxWidget(config = {
            @Prop(name="constructFun",value="onProjectVisibilityChange"),
            @Prop(name="constructSubmitType",value = "ALL")
    }))
    @Field(displayName = "项目可见性")
    private ProjectVisibliltyEnum projectVisibility;

    @UxTableSearch.FieldWidget(@UxWidget())
    @Field.Boolean
    @Field(displayName = "是否为重点项目")
    private Boolean isKeyProject;

    @Field.many2one
    @Field(displayName = "项目发起人")
    @Field.Relation(relationFields = {"userId"},referenceFields = {"id"})
    private PamirsUser user;

    @Field.Integer
    @Field(displayName = "项目发起人Id",invisible = true)
    private Long userId;

    @Field.many2one
    @Field(displayName = "项目类型")
    @Field.Relation(relationFields = {"projectTypeId"},referenceFields = {"id"})
    private ProjectType projectType;

    @Field.Integer
    @Field(displayName = "项目类型Id",invisible = true)
    private Long projectTypeId;

    @Field.Enum
    @Field(displayName = "伙伴类型")
    @UxForm.FieldWidget(@UxWidget(config = {@Prop(name = "clearFields",value = "partners")}))
    private BusinessPartnerTypeEnum partnerType;

    @Field(displayName = "外部关联方")
    @Field.many2many(relationFields = {"projectInfoId"},referenceFields = {"partnerId"},throughClass =ProjectInfoRelPartner.class)
    @Field.Relation(domain = "partnerType == ${activeRecord.partnerType}")
    @UxForm.FieldWidget(@UxWidget(widget = "Select"))
// @Field.Relation(domain = "partnerType == ${rootRecord.partnerType}")
    private List<PamirsPartner> partners;

    @Field.one2many
    @Field(displayName = "报销单")
    @Field.Relation(relationFields = {"id"},referenceFields = {"projectInfoId"})
    private List<ExpenseBill> expenseBills;

    @Field.Enum
    @Field(displayName = "状态",defaultValue = "DRAFT")
    private DataStatusEnum status;

    @Field.Float(D = 2)
    @Field(displayName = "已报销金额")
    private BigDecimal reimbursedAmount;

    @Function(openLevel = {FunctionOpenEnum.API})
    @Function.Advanced(displayName = "项目可见性变更联动",type = FunctionTypeEnum.QUERY)
    public ProjectInfo onProjectVisibilityChange(ProjectInfo data) {
        if(ProjectVisibliltyEnum.PUBLIC.equals(data.getProjectVisibility()) || ProjectVisibliltyEnum.PRIVATE.equals(data.getProjectVisibility())){
            data.setStaffSize(1);
        }else{
            data.setStaffSize(null);
        }
        return data;
    }

}
