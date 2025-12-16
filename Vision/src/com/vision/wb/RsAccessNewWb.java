package com.vision.wb;

import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;
import java.util.concurrent.CopyOnWriteArrayList;

import org.apache.log4j.Logger;

import com.vision.authentication.SessionContextHolder;
import com.vision.dao.AbstractDao;
import com.vision.dao.RsAccessNewDao;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.DeepCopy;
import com.vision.util.ValidationUtil;
import com.vision.vb.AlphaSubTabVb;
import com.vision.vb.CommonVb;
import com.vision.vb.NumSubTabVb;
import com.vision.vb.ReportsWriterVb;
import com.vision.vb.RsAccessNewVb;
import com.vision.vb.ReviewResultVb;

public class RsAccessNewWb extends AbstractWorkerBean<RsAccessNewVb>{
	private RsAccessNewDao rsAccessNewDao;
	 
	public RsAccessNewDao getRsAccessNewDao() {
		return rsAccessNewDao;
	}
	public void setRsAccessNewDao(RsAccessNewDao rsAccessNewDao){
		this.rsAccessNewDao = rsAccessNewDao;
	}
	public static Logger logger = Logger.getLogger(RsAccessNewWb.class);
	
	public ArrayList getPageLoadValues(){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(1); //status
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(7);  //record Indicator
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(1208); // Report/Category
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(1); //user Group
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(2); //user Profile
			arrListLocal.add(collTemp);
			collTemp = getCommonDao().findVerificationRequiredAndStaticDelete("RS_ACCESS_NEW");
			arrListLocal.add(collTemp);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}		
	@Override
	protected AbstractDao<RsAccessNewVb> getScreenDao() {
		return rsAccessNewDao;
	}
	private String getReportDescription(List<RsAccessNewVb> alphaSubTabs, String alphaSubTab){
		for(RsAccessNewVb alphaSubTabVb:alphaSubTabs){
			if(alphaSubTabVb.getReportId().equalsIgnoreCase(alphaSubTab)) return alphaSubTabVb.getReportIdDesc();
		}
		return "Invalid";
	}
	@Override
	protected void setAtNtValues(RsAccessNewVb vObject) {
		vObject.setRaStatusNt(1);
		vObject.setRecordIndicatorNt(7);
		vObject.setUserGroupAt(1);
		vObject.setUserProfileAt(2);	
		vObject.setRsTypeAt(1208);
	}
	@Override
	protected void setVerifReqDeleteType(RsAccessNewVb vObject) {
		ArrayList<CommonVb> lCommVbList =(ArrayList<CommonVb>) getCommonDao().findVerificationRequiredAndStaticDelete("RS_ACCESS_NEW");
		vObject.setStaticDelete(lCommVbList.get(0).isStaticDelete());
		vObject.setVerificationRequired(lCommVbList.get(0).isVerificationRequired());		
	}	
	
	public ArrayList getRSAccessNewFolder(String userGroup, String userProfile){
		try{
			List<ReportsWriterVb> promptTree = null;
			List<ReportsWriterVb> lResult = new ArrayList<ReportsWriterVb>(0);
			promptTree = getRsAccessNewDao().getRSAccessFolderStructure(userGroup,userProfile);				
			lResult = createPraentChildReportsTree(promptTree, null);
			return (ArrayList) lResult;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	@Override
	public ExceptionCode getQueryResults(RsAccessNewVb vObject){
		int intStatus = 1;
		setVerifReqDeleteType(vObject);
		List<RsAccessNewVb> collTemp = getScreenDao().getQueryResults(vObject,intStatus);
		if (collTemp.size() == 0){
			intStatus = 0;
			collTemp = getScreenDao().getQueryResults(vObject,intStatus);
		}
		if(collTemp.size() == 0){
			ExceptionCode exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceDesc(), 16, "Query", "");
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}else{
			doSetDesctiptionsAfterQuery(((ArrayList<RsAccessNewVb>)collTemp).get(0));
			ExceptionCode exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceDesc(), 1, "Query", "");
			getScreenDao().fetchMakerVerifierNames(((ArrayList<RsAccessNewVb>)collTemp).get(0));
			((ArrayList<RsAccessNewVb>)collTemp).get(0).setVerificationRequired(vObject.isVerificationRequired());
			((ArrayList<RsAccessNewVb>)collTemp).get(0).setStaticDelete(vObject.isStaticDelete());
			exceptionCode.setRequest(((ArrayList<RsAccessNewVb>)collTemp));
			return exceptionCode;
		}
	}
	
	public List<ReportsWriterVb> createPraentChildReportsTree(List<ReportsWriterVb> promptTreeList, String filterString) {
		DeepCopy<ReportsWriterVb> deepCopy = new DeepCopy<ReportsWriterVb>();
		List<ReportsWriterVb> lResult = new ArrayList<ReportsWriterVb>(0);
		List<ReportsWriterVb> promptTreeListCopy = new CopyOnWriteArrayList<ReportsWriterVb>(deepCopy.copyCollection(promptTreeList));
		//Top Roots are added.
		for(ReportsWriterVb promptVb:promptTreeListCopy){
			if(promptVb.getReportCategory().equalsIgnoreCase(promptVb.getSubCategory())){
				lResult.add(promptVb);
				promptTreeListCopy.remove(promptVb);
			}
		}
		//For each top node add all child's and to that child's add sub child's recursively.
		for(ReportsWriterVb promptVb:lResult){
			addChildsReportSuite(promptVb,promptTreeListCopy);
		}
		nullifyEmptyListReport(lResult);
		return lResult;
	}
	

	private void addChildsReportSuite(ReportsWriterVb vObject, List<ReportsWriterVb> promptTreeListCopy) {
		for(ReportsWriterVb promptTreeVb:promptTreeListCopy){
			if(!ValidationUtil.isValid(promptTreeVb.getReportCategory()) || vObject == null || !ValidationUtil.isValid(vObject.getSubCategory()))
				continue;
			if(vObject.getSubCategory().equalsIgnoreCase(promptTreeVb.getReportCategory())){
				if(vObject.getChildren() == null){
					vObject.setChildren(new ArrayList<ReportsWriterVb>(0));
				}
				vObject.getChildren().add(promptTreeVb);
				addChildsReportSuite(promptTreeVb, promptTreeListCopy);
			}
		}
	}
	
	private void nullifyEmptyListReport(List<ReportsWriterVb> lResult){
		for(ReportsWriterVb promptTreeVb:lResult){
			if(promptTreeVb.getChildren() != null){
				nullifyEmptyListReport(promptTreeVb.getChildren());
			}
			if(promptTreeVb.getChildren() != null && promptTreeVb.getChildren().isEmpty()){
				promptTreeVb.setChildren(null);
			}
		}
	}
}	
