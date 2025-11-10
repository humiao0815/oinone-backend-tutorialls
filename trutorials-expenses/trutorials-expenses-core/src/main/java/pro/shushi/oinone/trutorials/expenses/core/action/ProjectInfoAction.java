package pro.shushi.oinone.trutorials.expenses.core.action;


import org.apache.commons.collections4.CollectionUtils;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import pro.shushi.oinone.trutorials.expenses.api.model.ExpenseBill;
import pro.shushi.oinone.trutorials.expenses.api.model.ProjectInfo;
import pro.shushi.pamirs.core.common.enmu.DataStatusEnum;
import pro.shushi.pamirs.meta.annotation.Action;
import pro.shushi.pamirs.meta.annotation.Function;
import pro.shushi.pamirs.meta.annotation.Model;
import pro.shushi.pamirs.meta.annotation.fun.extern.Slf4j;
import pro.shushi.pamirs.meta.common.exception.PamirsException;
import pro.shushi.pamirs.meta.constant.ExpConstants;
import pro.shushi.pamirs.meta.constant.FunctionConstants;
import pro.shushi.pamirs.meta.enmu.ActionContextTypeEnum;
import pro.shushi.pamirs.meta.enmu.FunctionTypeEnum;
import pro.shushi.pamirs.meta.enmu.ViewTypeEnum;
import pro.shushi.pamirs.resource.api.enmu.ExpEnumerate;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Model.model(ProjectInfo.MODEL_MODEL)
@Component
@Slf4j
public class ProjectInfoAction {
//    只在编辑时（id存在时）出现
    @Action.Advanced(invisible = ExpConstants.idValueNotExist)
    @Action(displayName = "作废",bindingType = ViewTypeEnum.FORM)
    public ProjectInfo cancel(ProjectInfo data){
        data=data.queryById();
        if(DataStatusEnum.ENABLED.equals(data.getStatus())){
            throw PamirsException.construct(ExpEnumerate.SYSTEM_ERROR).appendMsg("已批准的项目不能再作废").errThrow();
        }
        data.setStatus(DataStatusEnum.DISABLED);
        data.updateById();
        return data;
    }

    @Action.Advanced(invisible = ExpConstants.idValueNotExist)
    @Action(displayName = "通过",bindingType = ViewTypeEnum.FORM)
    public ProjectInfo accept(ProjectInfo data){
        data=data.queryById();
        if(DataStatusEnum.DISABLED.equals(data.getStatus())){
            throw PamirsException.construct(ExpEnumerate.SYSTEM_ERROR).appendMsg("已作废的项目不能执行批准").errThrow();
        }
        data.setStatus(DataStatusEnum.ENABLED);
        data.updateById();
        return data;
    }

    @Action(displayName = "批量操作",label = "批量操作",contextType = ActionContextTypeEnum.SINGLE_AND_BATCH)
    public List<ProjectInfo> actinBatch(List<ProjectInfo> data){
        return data;
    }

    @Transactional(rollbackFor = Throwable.class)
    @Action.Advanced(name = FunctionConstants.delete, type = FunctionTypeEnum.DELETE, managed = true, priority = 66)
    @Action(displayName = "删除", label = "删除", contextType = ActionContextTypeEnum.SINGLE_AND_BATCH)
    @Function(name = FunctionConstants.delete)
    @Function.fun(FunctionConstants.deleteWithFieldBatch)
    public List<ProjectInfo> delete(List<ProjectInfo> dataList) {
        if (CollectionUtils.isEmpty(dataList)) {
            return dataList;
        }
        dataList.forEach(data->{
            data=data.queryById();
            if(DataStatusEnum.ENABLED.equals(data.getStatus())){
                throw PamirsException.construct(ExpEnumerate.SYSTEM_ERROR).appendMsg("状态是「已启动」禁止删除该项目").errThrow();
            }
        });
        return dataList;
    }

    @Transactional(rollbackFor = {Throwable.class})
    @Action.Advanced(name = FunctionConstants.create, type = {FunctionTypeEnum.CREATE}, managed = true, invisible = ExpConstants.idValueExist, check = true)
    @Action( displayName = "创建", label = "确定", summary = "添加", bindingType = {ViewTypeEnum.FORM})
    @Function(name = FunctionConstants.create)
    @Function.fun(FunctionConstants.create)
    public ProjectInfo create(ProjectInfo data) {
        BigDecimal totalBillAmount = new BigDecimal("0.0");
        List<ExpenseBill> expenseBills = data.getExpenseBills();
        if(CollectionUtils.isEmpty(expenseBills)){
            for (ExpenseBill bill:expenseBills){
                totalBillAmount=totalBillAmount.add(Optional.ofNullable(bill.getAmount()).orElse(new BigDecimal("0.0")));
            }
        }
        BigDecimal budgetAmount =Optional.ofNullable(data.getBudgetAmount()).orElse( new BigDecimal("0.0"));
        if(totalBillAmount.compareTo(budgetAmount)> 0){
            throw PamirsException.construct(ExpEnumerate.SYSTEM_ERROR).appendMsg("「报销单总金额」不能大于「项目预算」").errThrow();
        }
        data.construct();
        data.create();
        data.fieldSave(ProjectInfo::getPartners);
        data.fieldSave(ProjectInfo::getExpenseBills);
        return data;
    }

}
