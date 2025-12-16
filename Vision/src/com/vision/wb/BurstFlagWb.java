package com.vision.wb;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

import org.apache.log4j.Logger;

import com.vision.dao.AbstractDao;
import com.vision.dao.BurstFlagDao;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.DeepCopy;
import com.vision.util.ValidationUtil;
import com.vision.vb.BurstFlagVb;
import com.vision.vb.CommonVb;
import com.vision.vb.PromptIdsVb;
import com.vision.vb.PromptTreeVb;

public class BurstFlagWb extends AbstractDynaWorkerBean<BurstFlagVb>{
	private BurstFlagDao burstFlagDao;
	public BurstFlagDao getBurstFlagDao() {
		return burstFlagDao;
	}

	public void setBurstFlagDao(BurstFlagDao burstFlagDao) {
		this.burstFlagDao = burstFlagDao;
	}

	public static Logger logger = Logger.getLogger(BurstFlagWb.class);
	
	public ArrayList getPageLoadValues(){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(1);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(7);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(1203);
			arrListLocal.add(collTemp);
			collTemp = getCommonDao().findVerificationRequiredAndStaticDelete("RS_BURST_ID");
			arrListLocal.add(collTemp);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}

	@Override
	protected AbstractDao<BurstFlagVb> getScreenDao() {
		return burstFlagDao;
	}

	@Override
	protected void setAtNtValues(BurstFlagVb object) {
		object.setRsbstatusNt(1);
		object.setRecordIndicatorNt(7);
		object.setEmailstatusAt(1203);
	}

	@Override
	protected void setVerifReqDeleteType(BurstFlagVb vObject) {
		/*ArrayList<CommonVb> lCommVbList =(ArrayList<CommonVb>) getCommonDao().findVerificationRequiredAndStaticDelete("RS_BURST_ID");
		vObject.setStaticDelete(lCommVbList.get(0).isStaticDelete());
		vObject.setVerificationRequired(lCommVbList.get(0).isVerificationRequired());*/
		vObject.setStaticDelete(true);
		vObject.setVerificationRequired(false);
		
	}

	public ExceptionCode getQueryForPrompts(BurstFlagVb vObject){
		List<PromptIdsVb> prompts = null;
		ExceptionCode exceptionCode = null;
		try{
			List<List<PromptTreeVb>> promptData = new ArrayList<List<PromptTreeVb>>(0);
			if(ValidationUtil.isValid(vObject.getPromptvalue1())){
				prompts = new ArrayList<PromptIdsVb>();
				prompts.addAll(getPromptData(vObject.getPromptvalue1(), promptData, vObject.getPromptdesc1()));
			}
			if(ValidationUtil.isValid(vObject.getPromptvalue2())){
				if(prompts == null){
					prompts = new ArrayList<PromptIdsVb>();
				}
				prompts.addAll(getPromptData(vObject.getPromptvalue2(), promptData, vObject.getPromptdesc2()));
			}
			if(ValidationUtil.isValid(vObject.getPromptvalue3())){
				if(prompts == null){
					prompts = new ArrayList<PromptIdsVb>();
				}
				List<PromptIdsVb> lPrompts = getPromptData(vObject.getPromptvalue3(), promptData, vObject.getPromptdesc3());
				prompts.addAll(lPrompts);
			}
			if(ValidationUtil.isValid(vObject.getPromptvalue4())){
				if(prompts == null){
					prompts = new ArrayList<PromptIdsVb>();
				}
				prompts.addAll(getPromptData(vObject.getPromptvalue4(), promptData, vObject.getPromptdesc4()));
			}
			if(ValidationUtil.isValid(vObject.getPromptvalue5())){
				if(prompts == null){
					prompts = new ArrayList<PromptIdsVb>();
				}
				prompts.addAll(getPromptData(vObject.getPromptvalue5(), promptData, vObject.getPromptdesc5()));
			}
			if(ValidationUtil.isValid(vObject.getPromptvalue6())){
				if(prompts == null){
					prompts = new ArrayList<PromptIdsVb>();
				}
				prompts.addAll(getPromptData(vObject.getPromptvalue6(), promptData, vObject.getPromptdesc6()));
			}
			exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceName(), Constants.SUCCESSFUL_OPERATION, "Query", "");
			exceptionCode.setRequest(prompts);
			exceptionCode.setOtherInfo(vObject);
			exceptionCode.setResponse(promptData);
		}catch(RuntimeCustomException rex){
			logger.error("Insert Exception " + rex.getCode().getErrorMsg());
			exceptionCode = rex.getCode();
			return exceptionCode;
		}
		return exceptionCode;
	}

	private List<PromptIdsVb> getPromptData(String promptId, List<List<PromptTreeVb>> promptData, String promptLabel){
			List<PromptIdsVb> prompts = null;
			prompts = getBurstFlagDao().getQueryForPrompts(promptId);
			if(prompts != null && !prompts.isEmpty()){
				for(PromptIdsVb prompt: prompts){
					if(ValidationUtil.isValid(promptLabel)){
						prompt.setPromptString(promptLabel);
					}				
					List<PromptTreeVb> promptTree = null;
//					if(ValidationUtil.isValid(prompt.getDependentPromptId()))break;
					if("TREE".equalsIgnoreCase(prompt.getPromptType()) && ValidationUtil.isValid(prompt.getScheduleScript())){
						promptTree = getBurstFlagDao().getTreePromptData(prompt);
						promptTree = createPraentChildRelations(promptTree, prompt.getFilterStr());
					}else if("TREE".equalsIgnoreCase(prompt.getPromptType()) && !ValidationUtil.isValid(prompt.getScheduleScript())){
						promptTree = getBurstFlagDao().getTreePromptData(prompt);
						promptTree = createPraentChildRelations(promptTree, prompt.getFilterStr());
					}else if("COMBO".equalsIgnoreCase(prompt.getPromptType()) && ValidationUtil.isValid(prompt.getScheduleScript())){
						promptTree = getBurstFlagDao().getBusrtComboPromptData(prompt, null);
					}else if("COMBO".equalsIgnoreCase(prompt.getPromptType()) && !ValidationUtil.isValid(prompt.getScheduleScript())){
						promptTree = getBurstFlagDao().getComboPromptData(prompt, null);
					}else if("LABEL".equalsIgnoreCase(prompt.getPromptType()) && ValidationUtil.isValid(prompt.getScheduleScript())){
						promptTree = getBurstFlagDao().getBusrtComboPromptData(prompt, null);
						if(promptTree != null && !promptTree.isEmpty()){
							prompt.setSelectedValue1(promptTree.get(0));
						}
					}else if("LABEL".equalsIgnoreCase(prompt.getPromptType()) && !ValidationUtil.isValid(prompt.getScheduleScript())){
						promptTree = getBurstFlagDao().getComboPromptData(prompt, null);
						if(promptTree != null && !promptTree.isEmpty()){
							prompt.setSelectedValue1(promptTree.get(0));
						}
					}
					promptData.add(promptTree);
				}
			}
			return prompts;
		}
		
	private List<PromptTreeVb> createPraentChildRelations(List<PromptTreeVb> promptTreeList, String filterString) {
		DeepCopy<PromptTreeVb> deepCopy = new DeepCopy<PromptTreeVb>();
		List<PromptTreeVb> lResult = new ArrayList<PromptTreeVb>(0);
		List<PromptTreeVb> promptTreeListCopy = new CopyOnWriteArrayList<PromptTreeVb>(deepCopy.copyCollection(promptTreeList));
		//Top Roots are added.
		for(PromptTreeVb promptVb:promptTreeListCopy){
			if(promptVb.getField1().equalsIgnoreCase(promptVb.getField3())){
				lResult.add(promptVb);
				promptTreeListCopy.remove(promptVb);
			}
		}
		//For each top node add all child's and to that child's add sub child's recursively.
		for(PromptTreeVb promptVb:lResult){
			addChilds(promptVb,promptTreeListCopy);
		}
		//Get the sub tree from the filter string if filter string is not null.
		if(ValidationUtil.isValid(filterString)){
			lResult = getSubTreeFrom(filterString, lResult);
		}
		//set the empty lists to null. this is required for UI to display the leaf nodes properly.
		nullifyEmptyList(lResult);
		return lResult;
	}	
	
	private void addChilds(PromptTreeVb vObject, List<PromptTreeVb> promptTreeListCopy) {
		for(PromptTreeVb promptTreeVb:promptTreeListCopy){
			if(vObject.getField1().equalsIgnoreCase(promptTreeVb.getField3())){
				if(vObject.getChildren() == null){
					vObject.setChildren(new ArrayList<PromptTreeVb>(0));
				}
				vObject.getChildren().add(promptTreeVb);
				addChilds(promptTreeVb, promptTreeListCopy);
			}
		}
	}

	private List<PromptTreeVb> getSubTreeFrom(String filterString, List<PromptTreeVb> result) {
		List<PromptTreeVb> lResult = new ArrayList<PromptTreeVb>(0);
		for(PromptTreeVb promptTreeVb:result){
			if(promptTreeVb.getField1().equalsIgnoreCase(filterString)){
				lResult.add(promptTreeVb);
				return lResult;
			}else if(promptTreeVb.getChildren() != null){
				lResult = getSubTreeFrom(filterString, promptTreeVb.getChildren());
				if(lResult != null && !lResult.isEmpty()) return lResult;
			}
		}
		return lResult;
	}
	private void nullifyEmptyList(List<PromptTreeVb> lResult){
		for(PromptTreeVb promptTreeVb:lResult){
			if(promptTreeVb.getChildren() != null){
				nullifyEmptyList(promptTreeVb.getChildren());
			}
			if(promptTreeVb.getChildren() != null && promptTreeVb.getChildren().isEmpty()){
				promptTreeVb.setChildren(null);
			}
		}
	}	
    
}
