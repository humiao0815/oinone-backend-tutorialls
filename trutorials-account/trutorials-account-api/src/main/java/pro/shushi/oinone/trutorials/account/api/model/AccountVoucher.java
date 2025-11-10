package pro.shushi.oinone.trutorials.account.api.model;

import pro.shushi.oinone.trutorials.account.api.enums.DebitOrCreditEnum;
import pro.shushi.pamirs.meta.annotation.Field;
import pro.shushi.pamirs.meta.annotation.Model;
import pro.shushi.pamirs.meta.base.IdModel;

import java.math.BigDecimal;


@Model.model(AccountVoucher.MODEL_MODEL)
@Model(displayName = "凭证")
public class AccountVoucher extends IdModel {
    public static final String MODEL_MODEL = "account.Voucher";

    @Field(displayName = "摘要")
    private String summary;

    @Field(displayName = "科目")
    private String subject;

    @Field(displayName = "借贷方向")
    private DebitOrCreditEnum  debitOrCredit;

    @Field.Float(D = 2)
    @Field(displayName = "金额")
    private BigDecimal amount;
}
