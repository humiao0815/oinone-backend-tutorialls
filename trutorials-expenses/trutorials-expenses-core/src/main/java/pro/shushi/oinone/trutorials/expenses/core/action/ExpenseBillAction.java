package pro.shushi.oinone.trutorials.expenses.core.action;

import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import pro.shushi.oinone.trutorials.expenses.api.model.ExpenseBill;
import pro.shushi.oinone.trutorials.expenses.api.model.ProjectInfo;
import pro.shushi.pamirs.core.common.enmu.DataStatusEnum;
import pro.shushi.pamirs.meta.annotation.Action;
import pro.shushi.pamirs.meta.annotation.Model;
import pro.shushi.pamirs.meta.common.exception.PamirsException;
import pro.shushi.pamirs.meta.constant.ExpConstants;
import pro.shushi.pamirs.meta.enmu.ViewTypeEnum;
import pro.shushi.pamirs.resource.api.enmu.ExpEnumerate;

import java.math.BigDecimal;
import java.util.Optional;

@Model.model(ExpenseBill.MODEL_MODEL)
@Component
public class ExpenseBillAction {
    @Action.Advanced(invisible = ExpConstants.idValueNotExist)
    @Action(displayName = "拒绝",bindingType = {ViewTypeEnum.FORM,ViewTypeEnum.TABLE})
    public ExpenseBill cancel (ExpenseBill data){
        if(DataStatusEnum.ENABLED.equals(data.getStatus())
        || DataStatusEnum.DISABLED.equals(data.getStatus())){
            throw PamirsException.construct(ExpEnumerate.SYSTEM_ERROR).appendMsg("已接受或拒绝的报销单也不能再拒绝").errThrow();
        }
        data.setStatus(DataStatusEnum.DISABLED);
        data.updateById();
        return data;
    }

    @Transactional
    @Action.Advanced(invisible = ExpConstants.idValueNotExist)
    @Action(displayName = "接受",bindingType = {ViewTypeEnum.FORM,ViewTypeEnum.TABLE})
    public ExpenseBill accept (ExpenseBill data){
        if(DataStatusEnum.ENABLED.equals(data.getStatus())
                || DataStatusEnum.DISABLED.equals(data.getStatus())){
            throw PamirsException.construct(ExpEnumerate.SYSTEM_ERROR).appendMsg("已接受或拒绝的报销单也不能再接受").errThrow();
        }
        data.setStatus(DataStatusEnum.ENABLED);
        data.updateById();
        ProjectInfo projectInfo=new ProjectInfo().setId(data.getProjectInfoId()).queryById();
        projectInfo.setReimbursedAmount(Optional.ofNullable(projectInfo.getReimbursedAmount()).orElse(new BigDecimal("0.0")).add(data.getAmount()));
        projectInfo.updateById();
        return data;
    }

}
