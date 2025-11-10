package pro.shushi.oinone.trutorials.expenses.api.model;


import pro.shushi.pamirs.boot.base.ux.annotation.field.UxWidget;
import pro.shushi.pamirs.boot.base.ux.annotation.view.UxDetail;
import pro.shushi.pamirs.boot.base.ux.annotation.view.UxForm;
import pro.shushi.pamirs.boot.base.ux.annotation.view.UxTable;
import pro.shushi.pamirs.core.common.enmu.DataStatusEnum;
import pro.shushi.pamirs.meta.annotation.Field;
import pro.shushi.pamirs.meta.annotation.Model;
import pro.shushi.pamirs.meta.base.IdModel;
import pro.shushi.pamirs.meta.enmu.NullableBoolEnum;

import java.math.BigDecimal;
import java.util.List;


@Model.model(ExpenseBill.MODEL_MODEL)
@Model(displayName = "报销单")
@Model.Advanced(ordering = "amount DESC")
public class ExpenseBill extends IdModel {
    public static final String MODEL_MODEL="expenses.ExpenseBill";

    @Field.String
    @Field.Sequence(sequence = "SEQ",prefix = "BX",size = 5,step = 1,initial = 10000)
    @Field(displayName = "报销单号",invisible = true)
    private String code;

    @Field.String
    @Field(displayName = "费用项",required = true)
    private String item;

    @Field.String
    @Field(displayName = "事由",required = true)
    private String reason;

    @Field.Money
    @Field(displayName = "报销金额",required = true)
    private BigDecimal amount;

    @Field.Enum
    @Field(displayName = "状态",defaultValue = "DRAFT")
    private DataStatusEnum status;

    @UxForm.FieldWidget(@UxWidget(widget = "Upload"))
    @UxTable.FieldWidget(@UxWidget(widget="Upload"))
    @UxDetail.FieldWidget(@UxWidget(widget = "Upload"))
    @Field.Text
    @Field(displayName = "附件（电子发票）",serialize = Field.serialize.COMMA,store = NullableBoolEnum.TRUE, multi = true)
    private List<String> attachment;

    @Field.Integer
    @Field(displayName = "项目Id",invisible = true)
    private Long projectInfoId;
}
