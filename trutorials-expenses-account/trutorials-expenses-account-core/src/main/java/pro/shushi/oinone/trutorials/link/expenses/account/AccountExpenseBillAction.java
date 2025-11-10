package pro.shushi.oinone.trutorials.link.expenses.account;


import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import pro.shushi.oinone.trutorials.account.api.enums.DebitOrCreditEnum;
import pro.shushi.oinone.trutorials.account.api.model.AccountVoucher;
import pro.shushi.oinone.trutorials.expenses.api.model.ExpenseBill;
import pro.shushi.oinone.trutorials.expenses.api.model.ProjectInfo;
import pro.shushi.pamirs.core.common.enmu.DataStatusEnum;
import pro.shushi.pamirs.meta.annotation.Action;
import pro.shushi.pamirs.meta.annotation.Model;
import pro.shushi.pamirs.meta.api.session.PamirsSession;
import pro.shushi.pamirs.meta.common.exception.PamirsException;
import pro.shushi.pamirs.meta.constant.ExpConstants;
import pro.shushi.pamirs.meta.enmu.ViewTypeEnum;
import pro.shushi.pamirs.resource.api.enmu.ExpEnumerate;

import java.math.BigDecimal;
import java.util.Optional;

@Model.model(ExpenseBill.MODEL_MODEL)
@Component
public class AccountExpenseBillAction {
    @Transactional
    @Action.Advanced(invisible = ExpConstants.idValueNotExist)
    @Action(displayName = "接受" ,bindingType = ViewTypeEnum.FORM)
    public ExpenseBill accept(ExpenseBill data){
        if(DataStatusEnum.ENABLED.equals(data.getStatus())
        || DataStatusEnum.DISABLED.equals(data.getStatus())){
            throw PamirsException.construct(ExpEnumerate.SYSTEM_ERROR).appendMsg("已接受或拒绝的报销单不能执行接受").errThrow();
        }
        data.setStatus(DataStatusEnum.ENABLED);
        data.updateById();

        ProjectInfo projectInfo=new ProjectInfo().setId(data.getProjectInfoId()).queryById();
        projectInfo.setReimbursedAmount(Optional.ofNullable(projectInfo.getReimbursedAmount()).orElse(new BigDecimal("0.0")).add(data.getAmount()));
        projectInfo.updateById();

        // 生成凭证管理
        AccountVoucher accountVoucher=new AccountVoucher();
        accountVoucher.setSummary(data.getItem()+"."+data.getReason());
        accountVoucher.setSubject("1000");
        accountVoucher.setDebitOrCredit(DebitOrCreditEnum.CREDIT);
        accountVoucher.setAmount(data.getAmount());
        accountVoucher.create();

        PamirsSession.getMessageHub().success("生成凭证成功！");
        return data;
    }
}
