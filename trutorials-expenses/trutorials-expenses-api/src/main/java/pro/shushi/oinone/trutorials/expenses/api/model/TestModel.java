package pro.shushi.oinone.trutorials.expenses.api.model;
import pro.shushi.oinone.trutorials.expenses.api.enums.TestEnum;
import pro.shushi.pamirs.boot.base.ux.annotation.field.UxWidget;
import pro.shushi.pamirs.boot.base.ux.annotation.view.UxForm;
import pro.shushi.pamirs.business.api.enumeration.BusinessPartnerTypeEnum;
import pro.shushi.pamirs.business.api.model.PamirsPartner;
import pro.shushi.pamirs.meta.annotation.Field;
import pro.shushi.pamirs.meta.annotation.Model;
import pro.shushi.pamirs.meta.annotation.Prop;
import pro.shushi.pamirs.meta.base.IdModel;
import pro.shushi.pamirs.meta.enmu.DateFormatEnum;
import pro.shushi.pamirs.meta.enmu.DateTypeEnum;
import pro.shushi.pamirs.user.api.model.PamirsUser;

import java.util.Date;
import java.util.List;

@Model.model(TestModel.MODEL_MODEL)
@Model
public class TestModel extends IdModel {
    public static final String MODEL_MODEL="expenses.TestModel";

    @Field.String
    @Field(displayName="名称")
    public String name;

    @Field.Enum
    @Field(displayName = "测试枚举")
    public TestEnum testEnum;

    @Field.String
    @Field(displayName = "编码")
    public String code;

    @Field(displayName = "创建时间")
    @Field.Date(type = DateTypeEnum.DATE,format = DateFormatEnum.DATE)
    private Date crateDate;

    @Field(displayName = "更新时间")
    @Field.Date(type = DateTypeEnum.DATE,format = DateFormatEnum.DATE)
    private Date writeDate;

    @Field(displayName = "日期字段",required = true)
    @Field.Date(type = DateTypeEnum.DATE,format = DateFormatEnum.DATE)
    public Date date;

    @Field.many2one
    @Field(displayName = "用户")
    @Field.Relation(relationFields = {"userId"},referenceFields = {"id"})
    private PamirsUser user;

    @Field.Integer
    @Field(displayName = "用户Id")
    private Long userId;

//    @Field(displayName = "合作伙伴列表")
//    @Field.many2many(relationFields = {"testModelId"},referenceFields = {"partnerId"},throughClass =TestModelRelPartner.class)
//    private List<PamirsPartner> partners;


    @Field.Enum
    @Field(displayName = "伙伴类型")
    @UxForm.FieldWidget(@UxWidget(config = {@Prop(name = "clearFields",value = "partners")}))
    private BusinessPartnerTypeEnum partnerType;

    @Field(displayName = "合作伙伴列表")
    @Field.many2many(relationFields = {"testModelId"},referenceFields = {"partnerId"},throughClass =TestModelRelPartner.class)
    @Field.Relation(domain = "partnerType == ${activeRecord.partnerType}")
    @UxForm.FieldWidget(@UxWidget(widget = "Select"))
//    @Field.Relation(domain = "partnerType == ${rootRecord.partnerType}")
    private List<PamirsPartner> partners;

    @Field.Integer
    @Field(displayName = "X1")
    private Integer X1;
    @Field.Integer
    @Field(displayName = "X2")
    private Integer X2;

    @Field.Integer
//    @UxForm.FieldWidget(@UxWidget(config = {@Prop(name="compute" ,value = "activeRecord.X1 * activeRecord.X2")}))
    @Field(displayName = "乘积")
    private Integer Y;
}