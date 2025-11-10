package pro.shushi.oinone.trutorials.account.api.enums

import pro.shushi.pamirs.meta.annotation.Dict
import pro.shushi.pamirs.meta.common.enmu.IEnum

@Dict(dictionary= DebitOrCreditEnum.dictionary , displayName="借贷方向")
public enum DebitOrCreditEnum implements IEnum<String> {
    DEBIT("Debit","借方","借方"),
    CREDIT("Credit","贷方","贷方")
    public static final String dictionary="account.DebitOrCreditEnum";

    private final String value;
    private final String displayName;
    private final String help;

    DebitOrCreditEnum(String value,String displayName,String help){
        this.value=value;
        this.displayName=displayName;
        this.help=help;
    }

    String getDisplayName() {
        return displayName
    }

    String getValue() {
        return value
    }

    String getHelp() {
        return help
    }
}