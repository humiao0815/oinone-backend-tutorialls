package pro.shushi.oinone.trutorials.expenses.api.enums;

import pro.shushi.pamirs.meta.annotation.Dict;
import pro.shushi.pamirs.meta.common.enmu.IEnum;

@Dict(dictionary = ProjectVisibliltyEnum.dictionary,displayName = "项目可见性")
public enum ProjectVisibliltyEnum implements IEnum<String> {
    PUBLIC("public","公开项目","公开项目"),
    PRIVATE("private","私有项目","私有项目");
    public static final String dictionary="expenses.ProjectVisibliltyEnum";
    private final String value;
    private final String displayName;
    private final String help;

    private ProjectVisibliltyEnum(String value,String displayName,String help) {
        this.value=value;
        this.displayName=displayName;
        this.help=help;
    }
    public String getValue() {return value;}
    public String getDisplayName() {return displayName;}
    public String getHelp() {return help;}
}

