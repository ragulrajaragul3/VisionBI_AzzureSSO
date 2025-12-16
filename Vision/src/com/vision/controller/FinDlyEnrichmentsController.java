package com.vision.controller;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.lang.Validate;
import org.springframework.web.bind.ServletRequestDataBinder;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.multiaction.MultiActionController;

import com.vision.exception.ExceptionCode;
import com.vision.util.CommonUtils;
import com.vision.util.ValidationUtil;
import com.vision.vb.FinDlyEnrichmentsVb;
import com.vision.vb.PoolCodesVb;
import com.vision.wb.FinDlyEnrichmentsWb;

public class FinDlyEnrichmentsController extends MultiActionController{
	private FinDlyEnrichmentsWb  finDlyEnrichmentsWb;

	public FinDlyEnrichmentsWb getFinDlyEnrichmentsWb() {
		return finDlyEnrichmentsWb;
	}

	public void setFinDlyEnrichmentsWb(FinDlyEnrichmentsWb finDlyEnrichmentsWb) {
		this.finDlyEnrichmentsWb = finDlyEnrichmentsWb;
	}
	List<FinDlyEnrichmentsVb> finDlyEnrichmentslist = new ArrayList<FinDlyEnrichmentsVb>();
	public ModelAndView redirect(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("FinDlyEnrichments");
			ArrayList arrayList = getFinDlyEnrichmentsWb().getPageLoadValues();
			session.setAttribute("pageLoadValues", arrayList);			
			
			if(request.getParameter("selectedMenuGroup") != null)
				session.setAttribute("selectedMenuGroup", request.getParameter("selectedMenuGroup"));
			
			if(request.getParameter("selectedChildMenu") != null)
				session.setAttribute("selectedChildMenu", request.getParameter("selectedChildMenu"));
			
			if(request.getParameter("selectedScreenName") != null)
				session.setAttribute("selectedScreenName", request.getParameter("selectedScreenName"));
			request.getSession().removeAttribute("QueryPopupResult");
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView save(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		String query ="QueryResults";
		try{
			modelAndView = new ModelAndView("FinDlyEnrichmentAdj");
			ArrayList<FinDlyEnrichmentsVb> finDlyEnrichmentPostings = new ArrayList<FinDlyEnrichmentsVb>();
			FinDlyEnrichmentsVb finDlyEnrichmentsVb=new FinDlyEnrichmentsVb();
			ServletRequestDataBinder binder = createBinder(request, finDlyEnrichmentsVb);	
			binder.bind(request);
			ServletRequestDataBinder binder1 = createBinder(request, finDlyEnrichmentPostings);
			binder1.bind(request);
			//finDlyEnrichmentsVb.setProfitCenter(finDlyEnrichmentsVb.getProfitCenter());
		    finDlyEnrichmentPostings=getPostingCount(request,finDlyEnrichmentsVb);
		    FinDlyEnrichmentsVb tmpVb = finDlyEnrichmentPostings.get(0); 
		    int count=finDlyEnrichmentPostings.size();
			for(int i = 0; i<count; i++){
				finDlyEnrichmentPostings.get(i).setAcid(finDlyEnrichmentsVb.getAcid());
			}
			tmpVb.setMaxEnrichSeq(finDlyEnrichmentsVb.getMaxEnrichSeq());
			ExceptionCode exceptionCode = getFinDlyEnrichmentsWb().saveRecords(tmpVb,finDlyEnrichmentPostings);
			exceptionCode.setActionType("Save");
			ExceptionCode exceptionCodeTmp = getFinDlyEnrichmentsWb().getQueryForAdj(finDlyEnrichmentsVb);
			
			request.getSession().setAttribute("QueryPopupResult","");
			if(request.getSession().getAttribute("QueryPopupResult")!=null)
				request.getSession().setAttribute("QueryPopupResult", request.getSession().getAttribute("QueryPopupResult"));
			arrListLocal.add(query);
			arrListLocal.add(exceptionCodeTmp);
			exceptionCodeTmp.setActionType(exceptionCode.getActionType());
			exceptionCodeTmp.setErrorMsg(exceptionCode.getErrorMsg());
			exceptionCodeTmp.setErrorCode(exceptionCode.getErrorCode());
			if(exceptionCodeTmp.getErrorCode()!=1){
				exceptionCodeTmp.setResponse(finDlyEnrichmentPostings);
			}
			modelAndView.addObject("ExceptionCode", exceptionCodeTmp);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
	public ModelAndView saveall(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		String query ="QueryResults";
		try{
			modelAndView = new ModelAndView("FinDlyEnrichmentAdj");
			ArrayList<FinDlyEnrichmentsVb> finDlyEnrichmentPostings = new ArrayList<FinDlyEnrichmentsVb>();
			FinDlyEnrichmentsVb finDlyEnrichmentsVb=new FinDlyEnrichmentsVb();
			ServletRequestDataBinder binder = createBinder(request, finDlyEnrichmentsVb);
			binder.bind(request);
			ServletRequestDataBinder binder1 = createBinder(request, finDlyEnrichmentPostings);
			binder1.bind(request);
			finDlyEnrichmentPostings=getPostingCount(request,finDlyEnrichmentsVb);
			int count=finDlyEnrichmentPostings.size();
			for(int i = 0; i<count; i++){
				finDlyEnrichmentPostings.get(i).setAcid(finDlyEnrichmentsVb.getAcid());
			}
			ExceptionCode exceptionCode = getFinDlyEnrichmentsWb().saveRecords(finDlyEnrichmentsVb,finDlyEnrichmentPostings);
			exceptionCode.setActionType("Saveall");
			ExceptionCode exceptionCodeTmp = getFinDlyEnrichmentsWb().getQueryForAdj(finDlyEnrichmentsVb);
			request.getSession().setAttribute("QueryPopupResult","");
			if(request.getSession().getAttribute("QueryPopupResult")!=null)
				request.getSession().setAttribute("QueryPopupResult", request.getSession().getAttribute("QueryPopupResult"));
			arrListLocal.add(query);
			arrListLocal.add(exceptionCodeTmp);
			
			exceptionCodeTmp.setActionType(exceptionCode.getActionType());
			exceptionCodeTmp.setErrorMsg(exceptionCode.getErrorMsg());
			exceptionCodeTmp.setErrorCode(exceptionCode.getErrorCode());
			if(exceptionCodeTmp.getErrorCode()!=1){
				exceptionCodeTmp.setResponse(finDlyEnrichmentPostings);
			}
			modelAndView.addObject("ExceptionCode", exceptionCodeTmp);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView delete(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = null;
		String query ="QueryResults";
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			modelAndView = new ModelAndView("FinDlyEnrichmentAdj");
			ArrayList<FinDlyEnrichmentsVb> finDlyEnrichmentPostings = new ArrayList<FinDlyEnrichmentsVb>();
			FinDlyEnrichmentsVb finDlyEnrichmentsVb=new FinDlyEnrichmentsVb();
			FinDlyEnrichmentsVb vObjAdj=new FinDlyEnrichmentsVb();
			ServletRequestDataBinder binder = createBinder(request, finDlyEnrichmentsVb);
			binder.bind(request);
			ServletRequestDataBinder binder1 = createBinder(request, vObjAdj);
			binder1.bind(request);
			finDlyEnrichmentPostings=getPostingCount(request,finDlyEnrichmentsVb);
			int maxEnrichSeq = Integer.parseInt(request.getParameter("maxEnrichSeq"));
			finDlyEnrichmentsVb.setMaxEnrichSeq(maxEnrichSeq);
			if(request.getParameter("txtAcidValue") != null)
				finDlyEnrichmentsVb.setAcid(request.getParameter("txtAcidValue"));
			FinDlyEnrichmentsVb tmpVb = finDlyEnrichmentPostings.get(Integer.parseInt(request.getParameter("currentRecord")));
			if(!tmpVb.isNewRecord()){
				exceptionCode = getFinDlyEnrichmentsWb().deleteRecord(tmpVb,finDlyEnrichmentsVb);
			    exceptionCode.setActionType("Delete");
			}else{
				exceptionCode = new ExceptionCode();
				if(Integer.parseInt(request.getParameter("currentRecord"))!=0){
				    finDlyEnrichmentPostings.remove(Integer.parseInt(request.getParameter("currentRecord")));
				    exceptionCode.setResponse(finDlyEnrichmentPostings);
					exceptionCode.setOtherInfo(finDlyEnrichmentsVb);
					exceptionCode.setErrorCode(1);
				    exceptionCode.setActionType("Delete");
				}else{
					exceptionCode.setResponse(finDlyEnrichmentPostings);
					exceptionCode.setOtherInfo(finDlyEnrichmentsVb);
					exceptionCode.setErrorCode(1);
				    exceptionCode.setActionType("Delete1");
				}
			}
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
	public ModelAndView finDlyEnrichmentPostings(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		String query ="QueryResults";
		try{
			modelAndView = new ModelAndView("FinDlyEnrichmentPostings");
			FinDlyEnrichmentsVb finDlyEnrichmentsVb=new FinDlyEnrichmentsVb();
			ServletRequestDataBinder binder = createBinder(request, finDlyEnrichmentsVb);
			binder.bind(request);
			if(request.getParameter("postinternalStatus")!=null)
				finDlyEnrichmentsVb.setInternalStatus(Integer.parseInt(request.getParameter("postinternalStatus")));
			if(request.getParameter("postcurrentPage") != null){
				if(Integer.parseInt(request.getParameter("postcurrentPage"))!=0)
					finDlyEnrichmentsVb.setCurrentPage(Integer.parseInt(request.getParameter("postcurrentPage")));
			}
			finDlyEnrichmentsVb.setMaxRecords(finDlyEnrichmentsVb.getMaxRecords()-19);
			if(request.getParameter("MainPageTotalRows") != null)
				finDlyEnrichmentsVb.setTotalRows(Long.parseLong(request.getParameter("MainPageTotalRows")));
			ExceptionCode exceptionCode = getFinDlyEnrichmentsWb().getQueryForAdj(finDlyEnrichmentsVb);
			request.getSession().setAttribute("QueryPopupResult","");
			if(request.getSession().getAttribute("QueryPopupResult")!=null)
				request.getSession().setAttribute("QueryPopupResult", request.getSession().getAttribute("QueryPopupResult"));
			arrListLocal.add(query);
			arrListLocal.add(exceptionCode);
			exceptionCode.setActionType("QueryResults");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView queryResults(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		String query ="QueryResults";
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("FinDlyEnrichments");
			FinDlyEnrichmentsVb finDlyEnrichmentsVb=new FinDlyEnrichmentsVb();
			ServletRequestDataBinder binder = createBinder(request, finDlyEnrichmentsVb);
			binder.bind(request);
			if(request.getParameter("MainPageInternalStatus")!=null)
				finDlyEnrichmentsVb.setInternalStatus(Integer.parseInt(request.getParameter("MainPageInternalStatus")));
			if(request.getParameter("MainPageCurrentPage") != null){
				if(Integer.parseInt(request.getParameter("MainPageCurrentPage"))!=0)
					finDlyEnrichmentsVb.setCurrentPage(Integer.parseInt(request.getParameter("MainPageCurrentPage")));
			}
			finDlyEnrichmentsVb.setMaxRecords(finDlyEnrichmentsVb.getMaxRecords());
			if(request.getParameter("MainPageTotalRows") != null)
				finDlyEnrichmentsVb.setTotalRows(Long.parseLong(request.getParameter("MainPageTotalRows")));			
			ExceptionCode exceptionCode = getFinDlyEnrichmentsWb().getQueryResults(finDlyEnrichmentsVb);
			exceptionCode.setActionType("QueryResults");
			arrListLocal.add(query);
			arrListLocal.add(exceptionCode);
			session.setAttribute("QueryPopupResult", ""+arrListLocal.size());
		if(request.getSession().getAttribute("QueryPopupResult")!=null)
			request.getSession().setAttribute("QueryPopupResult", request.getSession().getAttribute("QueryPopupResult"));			
		modelAndView.addObject("QueryResults", arrListLocal);
	  return modelAndView;
	}catch (Exception e) {
		return modelAndView;
	}
}
	public ModelAndView queryPopup(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		String query ="QueryResults";
		try{
			modelAndView = new ModelAndView("FinDlyEnrichmentAdj");
			FinDlyEnrichmentsVb finDlyEnrichmentsVb=new FinDlyEnrichmentsVb();
			ServletRequestDataBinder binder = createBinder(request, finDlyEnrichmentsVb);
			binder.bind(request);
			if(request.getParameter("FinDlyEnrichmentAdjinternalStatus")!=null)
				finDlyEnrichmentsVb.setInternalStatus(Integer.parseInt(request.getParameter("FinDlyEnrichmentAdjinternalStatus")));
			if(request.getParameter("FinDlyEnrichmentAdjpostcurrentPage") != null){
				if(Integer.parseInt(request.getParameter("FinDlyEnrichmentAdjpostcurrentPage"))!=0)
					finDlyEnrichmentsVb.setCurrentPage(Integer.parseInt(request.getParameter("FinDlyEnrichmentAdjpostcurrentPage")));
			}
			finDlyEnrichmentsVb.setMaxRecords(finDlyEnrichmentsVb.getMaxRecords()-19);
			if(request.getParameter("MainPageTotalRows") != null)
				finDlyEnrichmentsVb.setTotalRows(Long.parseLong(request.getParameter("MainPageTotalRows")));
			ExceptionCode exceptionCode = getFinDlyEnrichmentsWb().getQueryForAdj(finDlyEnrichmentsVb);
			request.getSession().setAttribute("QueryPopupResult","");
			if(request.getSession().getAttribute("QueryPopupResult")!=null)
				request.getSession().setAttribute("QueryPopupResult", request.getSession().getAttribute("QueryPopupResult"));
			arrListLocal.add(query);
			exceptionCode.setErrorMsg("");
			arrListLocal.add(exceptionCode);
			exceptionCode.setActionType("QueryResults");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
public ModelAndView bulkAuthorizeAdj(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		List<FinDlyEnrichmentsVb> list = null;
		try{
			modelAndView = new ModelAndView("FinDlyEnrichments");
			ArrayList<FinDlyEnrichmentsVb> finDlyEnrichmentPostings = new ArrayList<FinDlyEnrichmentsVb>();
			FinDlyEnrichmentsVb finDlyEnrichmentsVb=new FinDlyEnrichmentsVb();
			ServletRequestDataBinder binder = createBinder(request, finDlyEnrichmentsVb);
			binder.bind(request);
			ServletRequestDataBinder binder1 = createBinder(request, finDlyEnrichmentPostings);
			binder1.bind(request);
			finDlyEnrichmentPostings=genrateLiist(request,finDlyEnrichmentsVb);
			ExceptionCode exceptionCode = getFinDlyEnrichmentsWb().bulkAuthorize(finDlyEnrichmentsVb,finDlyEnrichmentPostings);
			exceptionCode.setActionType("QueryResults");
			ExceptionCode exceptionCodeTmp = getFinDlyEnrichmentsWb().getQueryForAdj(finDlyEnrichmentsVb);
			exceptionCode.setOtherInfo(exceptionCodeTmp.getOtherInfo());
			exceptionCode.setResponse(exceptionCodeTmp.getResponse());
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
public ModelAndView authorize(HttpServletRequest request,HttpServletResponse response)  {
	ModelAndView modelAndView = null;
	List<FinDlyEnrichmentsVb> list = null;
	try{
		modelAndView = new ModelAndView("FinDlyEnrichmentAdj");
		FinDlyEnrichmentsVb finDlyEnrichmentsVb=new FinDlyEnrichmentsVb();
		ServletRequestDataBinder binder = createBinder(request, finDlyEnrichmentsVb);
		binder.bind(request); 
		ExceptionCode exceptionCode = getFinDlyEnrichmentsWb().authorize(finDlyEnrichmentsVb);
		exceptionCode.setActionType("Authorize");
		ExceptionCode exceptionCodeTmp = getFinDlyEnrichmentsWb().getQueryForAdj(finDlyEnrichmentsVb);
		exceptionCode.setOtherInfo(exceptionCodeTmp.getOtherInfo());
		exceptionCode.setResponse(exceptionCodeTmp.getResponse());
		exceptionCodeTmp.setErrorMsg(exceptionCode.getErrorMsg());
		exceptionCodeTmp.setErrorCode(exceptionCode.getErrorCode());
		modelAndView.addObject("ExceptionCode", exceptionCode);
	  return modelAndView;
	}catch (Exception e) {
		return modelAndView;
	}
}
	public ModelAndView clear(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		String query ="QueryResults";
		try{
			modelAndView = new ModelAndView("FinDlyEnrichments");
			FinDlyEnrichmentsVb finDlyEnrichmentsVb=new FinDlyEnrichmentsVb();
			ServletRequestDataBinder binder = createBinder(request, finDlyEnrichmentsVb);
			binder.bind(request);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	public ModelAndView clearposting(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		String query ="QueryResults";
		try{
			modelAndView = new ModelAndView("FinDlyEnrichmentAdj");
			FinDlyEnrichmentsVb finDlyEnrichmentsVb=new FinDlyEnrichmentsVb();
			ServletRequestDataBinder binder = createBinder(request, finDlyEnrichmentsVb);
			binder.bind(request);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	
	public ModelAndView close(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		String query ="QueryResults";
		try{
			modelAndView = new ModelAndView("FinDlyEnrichmentPostings");
			FinDlyEnrichmentsVb finDlyEnrichmentsVb=new FinDlyEnrichmentsVb();
			ServletRequestDataBinder binder = createBinder(request, finDlyEnrichmentsVb);
			binder.bind(request);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	//Generate List of postings while Delete
	public ArrayList<FinDlyEnrichmentsVb> getPostingCount(HttpServletRequest request, FinDlyEnrichmentsVb vObjMain){
		ArrayList<FinDlyEnrichmentsVb> list = new ArrayList<FinDlyEnrichmentsVb>();
		FinDlyEnrichmentsVb vObject=new FinDlyEnrichmentsVb();
	    int recordCount = Integer.parseInt(request.getParameter("htxtoffset1"));//Max Enrich Sequence
	    int tableCount = 0;
	    if(ValidationUtil.isValid(request.getParameter("txtTableCount")))//No of Records in a Table 
	    	tableCount = Integer.parseInt(request.getParameter("txtTableCount"));
	    
	    for(int i = 0; i<tableCount; i++){
			vObject = new FinDlyEnrichmentsVb();
			vObject.setLeBook(vObjMain.getLeBook());
			vObject.setCountry(vObjMain.getCountry());
			vObject.setRunStatus(vObjMain.getRunStatus());
			vObject.setYearMonth(vObjMain.getYearMonth());
			if(request.getParameter("txtNewRecord"+i) != null){
				if("true".equalsIgnoreCase(request.getParameter("txtNewRecord"+i)))
					vObject.setNewRecord(true);
			}
		    if(request.getParameter("txtPostingCount1"+i) != null)
				vObject.setPostingCount(Integer.parseInt(request.getParameter("txtPostingCount"+i)));
		    
		    if(request.getParameter("txtOrgCustomerId"+i) != null)
				vObject.setCustomerId(request.getParameter("txtOrgCustomerId"+i));
		    
		    if(request.getParameter("txtOrgContractId"+i) != null)
				vObject.setContractId(request.getParameter("txtOrgContractId"+i));
		    
		    if(request.getParameter("txtOrgTranAmount"+i) != null)
				vObject.setTranAmt(request.getParameter("txtOrgTranAmount"+i));
		    
		    if(request.getParameter("txtOrgTranParticular"+i) != null)
				vObject.setTranParticular(request.getParameter("txtOrgTranParticular"+i));
		 
		    if(request.getParameter("txtAdjCustomerId"+i) != null)
				vObject.setCustomerId(request.getParameter("txtAdjCustomerId"+i));
		    
		    if(request.getParameter("txtAdjContractId"+i) != null)
				vObject.setContractId(request.getParameter("txtAdjContractId"+i));
		    
		    if(request.getParameter("txtAdjCostCenter"+i) != null)
				vObject.setCostCenter(request.getParameter("txtAdjCostCenter"+i));
		    
		    if(request.getParameter("txtAdjTranAmount"+i) != null)
				vObject.setTranAmt(request.getParameter("txtAdjTranAmount"+i));
		    
		    if(request.getParameter("txtAdjTranParticular"+i) != null)
				vObject.setTranParticular(request.getParameter("txtAdjTranParticular"+i));
		    
		    if(request.getParameter("officeAccount") != null)
				vObject.setOfficeAccount(request.getParameter("officeAccount"));
		    
            if(request.getParameter("txtvisionGladj") != null)
					vObject.setVisionGl(request.getParameter("txtvisionGladj"));
			
            if(request.getParameter("visionOuc") != null)
				vObject.setVisionOuc(request.getParameter("visionOuc"));
		
			if(request.getParameter("solId") != null)
				vObject.setSolId(request.getParameter("solId"));
			
			if(request.getParameter("tranId") != null)
				vObject.setTranId(request.getParameter("tranId"));
			
			if(request.getParameter("tranDate") != null)
				vObject.setTranDate(request.getParameter("tranDate"));

			if(request.getParameter("imbalance") != null)
				vObject.setImbalance(request.getParameter("imbalance"));

			if(request.getParameter("valueDate") != null)
				vObject.setValueDate(request.getParameter("valueDate"));

			if(request.getParameter("feedDate") != null)
				vObject.setFeedDate(request.getParameter("feedDate"));

			if(request.getParameter("partTranSrlNum") != null)
					vObject.setPartTranSrlNum((request.getParameter("partTranSrlNum")));
			
			if(request.getParameter("tranType") != null)
					vObject.setTranType(request.getParameter("tranType"));	
			
			if(request.getParameter("tranCcy") != null)
				vObject.setTranCcy((request.getParameter("tranCcy")));
		    
			if(request.getParameter("txtEnrichSeq"+i) != null)
				vObject.setEnrichSeq(request.getParameter("txtEnrichSeq"+i));
			
		    if(request.getParameter("product") != null)
				vObject.setProduct(request.getParameter("product"));	
		    
		    if(request.getParameter("misCurrency") != null)
				vObject.setMisCurrency(request.getParameter("misCurrency"));
		    
		    if(request.getParameter("txtAcidValue") != null)
				vObject.setAcid(request.getParameter("txtAcidValue"));
		    
		    if(request.getParameter("fdeStatus") != null)
				vObject.setFdeStatus(Integer.parseInt(request.getParameter("fdeStatus")));
		    
		    if(request.getParameter("profitCenter") != null)
				vObject.setProfitCenter(request.getParameter("profitCenter"));
		    
		    if(request.getParameter("txtSchmType") != null)
				vObject.setSchmType(request.getParameter("txtSchmType"));
		    
		    if(request.getParameter("txtPendingRecordCount"+i) != null)
				vObject.setSchmType(request.getParameter("txtPendingRecordCount"+i));
		   
		  	 if(request.getParameter("tableIDposting"+i)!=null){
				if("on".equalsIgnoreCase(request.getParameter("tableIDposting"+i))){
					vObject.setChecked(true);
				}
			}
			list.add(vObject);
		}
		return list;
	}
	//Generate List of Posting Records for Bulk Authorize
	public ArrayList<FinDlyEnrichmentsVb> genrateLiist(HttpServletRequest request, FinDlyEnrichmentsVb vObjMain){
		ArrayList<FinDlyEnrichmentsVb> list = new ArrayList<FinDlyEnrichmentsVb>();
		ArrayList<FinDlyEnrichmentsVb> list1 = new ArrayList<FinDlyEnrichmentsVb>();
		FinDlyEnrichmentsVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("htxtoffset"));
		for(int i = 0; i<recordCount; i++){
			vObject = new FinDlyEnrichmentsVb();
			vObject.setLeBook(vObjMain.getLeBook());
			vObject.setCountry(vObjMain.getCountry());
			vObject.setYearMonth(vObjMain.getYearMonth());
			
			if(request.getParameter("txtOfficeAccount"+i) != null)
				vObject.setOfficeAccount(request.getParameter("txtOfficeAccount"+i));

			if(request.getParameter("txtVisionGl"+i  ) != null)
					vObject.setVisionGl(request.getParameter("txtVisionGl"+i));
			
			if(request.getParameter("txtSolId"+i  ) != null)
				vObject.setSolId(request.getParameter("txtSolId"+i));
			
			if(request.getParameter("txtTranId"+i ) != null)
				vObject.setTranId(request.getParameter("txtTranId"+i));
			
			if(request.getParameter("txtTranDate"+i) != null)
				vObject.setTranDate(request.getParameter("txtTranDate"+i));

			if(request.getParameter("txtValueDate"+i) != null)
				vObject.setValueDate(request.getParameter("txtValueDate"+i));

			if(request.getParameter("txtFeedDate"+i) != null)
				vObject.setFeedDate(request.getParameter("txtFeedDate"+i));

			if(request.getParameter("txtPartTranSrlNum"+i) != null)
					vObject.setPartTranSrlNum((request.getParameter("txtPartTranSrlNum"+i)));
			
			if(request.getParameter("txtTranType"+i) != null)
					vObject.setTranType(request.getParameter("txtTranType"+i));	
			
			if(request.getParameter("txtTranCcy"+i) != null)
				vObject.setTranCcy((request.getParameter("txtTranCcy"+i)));
		
		    if(request.getParameter("txtTranAmt"+i) != null)
				vObject.setTranAmt(request.getParameter("txtTranAmt"+i));	
		    
		    if(request.getParameter("txtTranParticular"+i) != null)
				vObject.setTranParticular(request.getParameter("txtTranParticular"+i));	
			
		    if(request.getParameter("txtPosting"+i) != null)
				vObject.setPostingCount(Integer.parseInt(request.getParameter("txtPosting"+i)));
		    
		    if(request.getParameter("txtImbalance"+i) != null)
				vObject.setImbalance(request.getParameter("txtImbalance"+i));
		    
		    if(request.getParameter("txtProduct"+i) != null)
				vObject.setProduct(request.getParameter("txtProduct"+i));	
		    
		    if(request.getParameter("txtMisCurrency"+i) != null)
				vObject.setMisCurrency(request.getParameter("txtMisCurrency"+i));
		    
		    if(request.getParameter("txtPendingRecordCount"+i) != null)
				vObject.setSchmType(request.getParameter("txtPendingRecordCount"+i));
		    
		    if(request.getParameter("txtAdjCostCenter"+i) != null)
				vObject.setCostCenter(request.getParameter("txtAdjCostCenter"+i));
		    
		    if(request.getParameter("chk"+i)!=null){
				if("on".equalsIgnoreCase(request.getParameter("chk"+i))){
					vObject.setChecked(true);
				}
			}
		    if(vObject.isChecked()){
		    	list1.add(vObject);
		    }
			list.add(vObject);
		}
		return list1;
	}
	
}
