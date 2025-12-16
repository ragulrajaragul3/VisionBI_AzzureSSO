package com.vision.controller;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.springframework.web.bind.ServletRequestDataBinder;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.multiaction.MultiActionController;

import com.vision.exception.ExceptionCode;
import com.vision.util.ValidationUtil;
import com.vision.vb.FrlAttributeLevelsVb;
import com.vision.vb.FrlAttributesVb;
import com.vision.vb.FrlBalanceTypesVb;
import com.vision.vb.FrlCalculationsVb;
import com.vision.vb.FrlLinesVb;
import com.vision.vb.ReviewResultVb;
import com.vision.wb.FrlAttributeLevelsWb;
import com.vision.wb.FrlLinesWb;

public class FrlLinesController  extends MultiActionController{
	private FrlLinesWb frlLinesWb;
	private FrlAttributeLevelsWb frlAttributeLevelsWb;

	List<FrlBalanceTypesVb> balanceTypesList = new ArrayList<FrlBalanceTypesVb>();
	List<FrlCalculationsVb> calculationsList = new ArrayList<FrlCalculationsVb>();
	
	public ModelAndView clear(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		String query ="QueryResults";
		try{
			modelAndView = new ModelAndView("FrlLines");
			FrlLinesVb frlLinesVb=new FrlLinesVb();
			ServletRequestDataBinder binder = createBinder(request, frlLinesVb);
			calculationsList = new ArrayList<FrlCalculationsVb>();
			balanceTypesList = new ArrayList<FrlBalanceTypesVb>();
			binder.bind(request);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView queryPopup(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("FrlLinesPop1");
			FrlLinesVb frlLinesVb=new FrlLinesVb();
			ServletRequestDataBinder binder = createBinder(request, frlLinesVb);
			binder.bind(request);
			List<FrlLinesVb> queryList = getFrlLinesWb().getQueryPopupResults(frlLinesVb);
			arrListLocal.add(queryList);
			int lenght = queryList.size();
			session.setAttribute("QueryPopupResult", ""+lenght);
			modelAndView.addObject("queryPopupList", arrListLocal);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView frlAttrAddMod(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("FrlAttributesAddModify");
			FrlAttributesVb frlAttributesVb = new FrlAttributesVb(); 
			ServletRequestDataBinder binder = createBinder(request, frlAttributesVb);
			binder.bind(request);
			List<FrlLinesVb> queryList = getFrlAttributeLevelsWb().getPageLoadValues(frlAttributesVb);
			modelAndView.addObject("childPageLoadValues", queryList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView addModAttribute(HttpServletRequest request,HttpServletResponse response)  {
		  ModelAndView modelAndView = null;
		  ArrayList<FrlAttributesVb> frlAttrList = new ArrayList<FrlAttributesVb>();
		  try{
			   modelAndView = new ModelAndView("FrlAttributesAddModify");
			   FrlAttributesVb frlAttributesVb = new FrlAttributesVb();
			   FrlAttributeLevelsVb frlAttributeLevelsVb = new FrlAttributeLevelsVb();
			   ServletRequestDataBinder binder = createBinder(request, frlAttributesVb);
			   binder.bind(request);
			   ServletRequestDataBinder binder1 = createBinder(request, frlAttributeLevelsVb);
			   binder1.bind(request);
			   frlAttributesVb.setChecked(true);
			   frlAttributesVb.setFrlAttrStatus(0);
			   frlAttrList.add(frlAttributesVb);
			   frlAttributeLevelsVb.setFrlAttLevelStatus(0);
			   frlAttributeLevelsVb.setRecordIndicator(frlAttributesVb.getRecordIndicator());
			   frlAttributeLevelsVb.setFrlAttributesList(frlAttrList);
			   ExceptionCode exceptionCode = getFrlAttributeLevelsWb().modifyRecord(frlAttributeLevelsVb);
			   exceptionCode.setRequest(frlAttributesVb);
			   exceptionCode.setActionType("Modify");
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
			modelAndView = new ModelAndView("FrlLines");
			FrlLinesVb frlLinesVb=new FrlLinesVb();
			ServletRequestDataBinder binder = createBinder(request, frlLinesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getFrlLinesWb().getQueryResults(frlLinesVb);
			if(request.getSession().getAttribute("QueryPopupResult")!=null)
				request.getSession().setAttribute("QueryPopupResult", request.getSession().getAttribute("QueryPopupResult"));			
			arrListLocal.add(query);
			arrListLocal.add(exceptionCode);
			modelAndView.addObject("QueryResults", arrListLocal);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	public ModelAndView redirect(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("FrlLines");
			ArrayList arrayList = getFrlLinesWb().getPageLoadValues();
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
	public ModelAndView add(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		try{
			modelAndView = new ModelAndView("FrlLines");
			FrlLinesVb frlLinesVb=new FrlLinesVb();
			ServletRequestDataBinder binder = createBinder(request, frlLinesVb);
			binder.bind(request);
			balanceTypesList = getBalTypeList(request, frlLinesVb);
			if(frlLinesVb.getSourceType() == 1 || frlLinesVb.getSourceType() == 2 || frlLinesVb.getSourceType() == 3 || frlLinesVb.getSourceType() == 4)
				calculationsList = getCalculationList(request, frlLinesVb);
			
			frlLinesVb.setFrlBalanceTypeList(balanceTypesList);
			frlLinesVb.setFrlCalculationsList(calculationsList);
			
			exceptionCode = getFrlLinesWb().insertRecord(frlLinesVb);
			exceptionCode.setActionType("Add");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView reject(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		try{
			modelAndView = new ModelAndView("FrlLines");
			FrlLinesVb frlLinesVb=new FrlLinesVb();
			ServletRequestDataBinder binder = createBinder(request, frlLinesVb);
			binder.bind(request);
			balanceTypesList = getBalTypeList(request, frlLinesVb);
			if(frlLinesVb.getSourceType() == 1 || frlLinesVb.getSourceType() == 2 || frlLinesVb.getSourceType() == 3 || frlLinesVb.getSourceType() == 4)
				calculationsList = getCalculationList(request, frlLinesVb);
			
			frlLinesVb.setFrlBalanceTypeList(balanceTypesList);
			frlLinesVb.setFrlCalculationsList(calculationsList);

			exceptionCode = getFrlLinesWb().reject(frlLinesVb);
			exceptionCode.setActionType("Reject");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView approve(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		try{
			modelAndView = new ModelAndView("FrlLines");
			FrlLinesVb frlLinesVb=new FrlLinesVb();
			ServletRequestDataBinder binder = createBinder(request, frlLinesVb);
			binder.bind(request);
			balanceTypesList = getBalTypeList(request, frlLinesVb);
			if(frlLinesVb.getSourceType() == 1 || frlLinesVb.getSourceType() == 2 || frlLinesVb.getSourceType() == 3 || frlLinesVb.getSourceType() == 4)
				calculationsList = getCalculationList(request, frlLinesVb);
			
			frlLinesVb.setFrlBalanceTypeList(balanceTypesList);
			frlLinesVb.setFrlCalculationsList(calculationsList);

			exceptionCode = getFrlLinesWb().approve(frlLinesVb);
			exceptionCode.setActionType("Approve");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView modify(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		try{
			modelAndView = new ModelAndView("FrlLines");
			FrlLinesVb frlLinesVb=new FrlLinesVb();
			ServletRequestDataBinder binder = createBinder(request, frlLinesVb);
			binder.bind(request);
			balanceTypesList = getBalTypeList(request, frlLinesVb);
			if(frlLinesVb.getSourceType() == 1 || frlLinesVb.getSourceType() == 2 || frlLinesVb.getSourceType() == 3 || frlLinesVb.getSourceType() == 4)
				calculationsList = getCalculationList(request, frlLinesVb);
			
			frlLinesVb.setFrlBalanceTypeList(balanceTypesList);
			frlLinesVb.setFrlCalculationsList(calculationsList);
			
			exceptionCode = getFrlLinesWb().modifyRecord(frlLinesVb);
			exceptionCode.setActionType("Modify");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView delete(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		try{
			modelAndView = new ModelAndView("FrlLines");
			FrlLinesVb frlLinesVb=new FrlLinesVb();
			ServletRequestDataBinder binder = createBinder(request, frlLinesVb);
			binder.bind(request);
			balanceTypesList = getBalTypeList(request, frlLinesVb);
			if(frlLinesVb.getSourceType() == 1 || frlLinesVb.getSourceType() == 2 || frlLinesVb.getSourceType() == 3 || frlLinesVb.getSourceType() == 4)
				calculationsList = getCalculationList(request, frlLinesVb);
			
			frlLinesVb.setFrlBalanceTypeList(balanceTypesList);
			frlLinesVb.setFrlCalculationsList(calculationsList);
			
			exceptionCode = getFrlLinesWb().deleteRecord(frlLinesVb);
			exceptionCode.setActionType("Delete");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	public List<FrlBalanceTypesVb> getBalTypeList(HttpServletRequest request, FrlLinesVb vObjMain){
		List<FrlBalanceTypesVb> list = new ArrayList<FrlBalanceTypesVb>();
		FrlBalanceTypesVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("htxtBalanceTypes"));
		for(int i = 0; i<recordCount; i++){
			vObject = new FrlBalanceTypesVb();
			vObject.setFrlLine(vObjMain.getFrlLine());
			if(request.getParameter("lstRecordIndicator"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstRecordIndicator"+i)))
					vObject.setRecordIndicator(Integer.parseInt(request.getParameter("lstRecordIndicator"+i)));

			if(request.getParameter("lstFrlBalanceStatus"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstFrlBalanceStatus"+i)))
					vObject.setFrlBalStatus(Integer.parseInt(request.getParameter("lstFrlBalanceStatus"+i)));

			if(request.getParameter("lstFrlBalType"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstFrlBalType"+i)))
					vObject.setBalType(Integer.parseInt(request.getParameter("lstFrlBalType"+i)));
			
			if(request.getParameter("lstYtdCalc"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstYtdCalc"+i)))
					vObject.setYtdCalc(Integer.parseInt(request.getParameter("lstYtdCalc"+i)));
			if(request.getParameter("lstSignChange"+i) != null)
				if(!"-2".equalsIgnoreCase(request.getParameter("lstSignChange"+i)))
					vObject.setSignChange(request.getParameter("lstSignChange"+i));

			if(request.getParameter("lstIndicator"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstIndicator"+i)))
					vObject.setBetterWorseInd(request.getParameter("lstIndicator"+i));
			
			if(request.getParameter("lstConversion"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstConversion"+i)))
					vObject.setConversion(request.getParameter("lstConversion"+i));
			
			if(request.getParameter("htxtDateCreated"+i) != null)
				vObject.setDateCreation(request.getParameter("htxtDateCreated"+i));
			
			if(request.getParameter("chk"+i)!=null){
				if("on".equalsIgnoreCase(request.getParameter("chk"+i))){
					vObject.setChecked(true);
				}
			}
			if(request.getParameter("htxtnewflag"+i) !=null ){
				if("true".equalsIgnoreCase(request.getParameter("htxtnewflag"+i)))
					vObject.setNewRecord(true);
			}
			if(request.getParameter("htxtMaker"+i) != null)
				if(!"".equalsIgnoreCase(request.getParameter("htxtMaker"+i)))
					vObject.setMaker(Long.parseLong(request.getParameter("htxtMaker"+i)));
			
			if(request.getParameter("htxtVerifier"+i) != null)
				if(!"".equalsIgnoreCase(request.getParameter("htxtVerifier"+i)))
					vObject.setVerifier(Long.parseLong(request.getParameter("htxtVerifier"+i)));
			list.add(vObject);
		}
		return list;
	}
	public List<FrlCalculationsVb> getCalculationList(HttpServletRequest request, FrlLinesVb vObjMain){
		List<FrlCalculationsVb> list = new ArrayList<FrlCalculationsVb>();
		FrlCalculationsVb vObject;
		int balTypeCnt = Integer.parseInt(request.getParameter("htxtBalanceTypes"));
		for(int j = 0; j<balTypeCnt; j++){
			int recordCount = Integer.parseInt(request.getParameter("htxtcountCalculations"+j));
			for(int i = 0; i<recordCount; i++){
				vObject = new FrlCalculationsVb();
				vObject.setFrlLine(vObjMain.getFrlLine());
				String cnt= j+""+i;
				String lstCalBalanceType=request.getParameter("htxtdatabasebaltype"+j);
				String txtSequence=request.getParameter("txtSequence"+cnt);
				String txtMRLFrom=request.getParameter("txtMRLFrom"+cnt);
				String txtMRLTo=request.getParameter("txtMRLTo"+cnt);
				String lstOperand=request.getParameter("lstOperand"+cnt);
				String lstCalcSrcBalanceType=request.getParameter("lstCalcSrcBalanceType"+cnt);
				String txtConstant=request.getParameter("txtConstant"+cnt);
				String lstPeriodYear=request.getParameter("lstPeriodYear"+cnt);
				String lstPeriodMonth=request.getParameter("lstPeriodMonth"+cnt);
				String lstFrlCalcStatus=request.getParameter("lstFrlCalcStatus"+cnt);
				String lstMrlCalcRecordIndicator=request.getParameter("lstMrlCalcRecordIndicator"+cnt);
				String balDescription = request.getParameter("lstCalcBalanceType"+cnt); 
				String chk=request.getParameter("chkCalc"+cnt);
				if (ValidationUtil.isValid(lstCalBalanceType))
					vObject.setBalType(Integer.parseInt(lstCalBalanceType));
				
				if (ValidationUtil.isValid(balDescription))
					vObject.setBalTypeDesc(balDescription);
				
				if (ValidationUtil.isValid(txtSequence))
					vObject.setFrlSequence(txtSequence);

				if (ValidationUtil.isValid(txtMRLFrom))
					vObject.setSourceFrlLineStart(txtMRLFrom);
				
				if (ValidationUtil.isValid(txtSequence))
					vObject.setSourceFrlLineEnd(txtMRLTo);
				
				if(ValidationUtil.isValid(lstOperand) && !"-1".equalsIgnoreCase(lstOperand))
					vObject.setOperand(lstOperand);
				
				if(ValidationUtil.isValid(lstCalcSrcBalanceType) && !"-1".equalsIgnoreCase(lstCalcSrcBalanceType))					
					vObject.setSourceBalType(Integer.parseInt(lstCalcSrcBalanceType));
				
				if (ValidationUtil.isValid(txtConstant))
					vObject.setFrlConstant(txtConstant);
				
				if(ValidationUtil.isValid(lstPeriodYear) && !"-1".equalsIgnoreCase(lstPeriodYear))
					vObject.setPeriodYear(lstPeriodYear);
				
				if(ValidationUtil.isValid(lstPeriodMonth) && !"-1".equalsIgnoreCase(lstPeriodMonth))
					vObject.setPeriodMonth(lstPeriodMonth);
				
				if(ValidationUtil.isValid(lstFrlCalcStatus) && !"-1".equalsIgnoreCase(lstFrlCalcStatus))
					vObject.setFrlCalcStatus(Integer.parseInt(lstFrlCalcStatus));
				
				if(ValidationUtil.isValid(lstMrlCalcRecordIndicator) && !"-1".equalsIgnoreCase(lstMrlCalcRecordIndicator))
					vObject.setRecordIndicator(Integer.parseInt(lstMrlCalcRecordIndicator));
				
				if(ValidationUtil.isValid(chk) && "on".equalsIgnoreCase(chk))
					vObject.setChecked(true);				
				
				if(request.getParameter("htxtDateCreated"+cnt) != null)
					vObject.setDateCreation(request.getParameter("htxtDateCreated"+cnt));
				
				if(request.getParameter("chkCalc"+cnt)!=null){
					if("on".equalsIgnoreCase(request.getParameter("chkCalc"+cnt))){
						vObject.setChecked(true);
					}
				}
				if(request.getParameter("htxtCalcnewflag"+cnt) !=null ){
					if("true".equalsIgnoreCase(request.getParameter("htxtCalcnewflag"+cnt)))
						vObject.setNewRecord(true);
				}
		        if (request.getParameter("txtmkr_"+ cnt) != null && request.getParameter("txtmkr_"+ cnt).trim().length() != 0)
		        	vObject.setMaker(Long.parseLong(request.getParameter("txtmkr_"+ cnt).trim()));

		        if (request.getParameter("txtverifr_"+ cnt) != null && request.getParameter("txtverifr_"+ cnt).trim().length() != 0)
		        	vObject.setVerifier(Long.parseLong(request.getParameter("txtverifr_"+ cnt).trim()));


				if (request.getParameter("htxtDateCreated_"+cnt) != null && request.getParameter("htxtDateCreated_"+cnt).trim().length() != 0 && request.getParameter("htxtDateCreated_"+cnt).trim().equals("") != true)
					vObject.setDateCreation(request.getParameter("htxtDateCreated_"+cnt));
				
				list.add(vObject);
			}
		}
		return list;
	}
	public FrlLinesWb getFrlLinesWb() {
		return frlLinesWb;
	}
	public void setFrlLinesWb(FrlLinesWb frlLinesWb) {
		this.frlLinesWb = frlLinesWb;
	}
	public FrlAttributeLevelsWb getFrlAttributeLevelsWb() {
		return frlAttributeLevelsWb;
	}
	public void setFrlAttributeLevelsWb(FrlAttributeLevelsWb frlAttributeLevelsWb) {
		this.frlAttributeLevelsWb = frlAttributeLevelsWb;
	}
	public ModelAndView review(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("ReviewPop");
			FrlLinesVb frlLinesVb = new FrlLinesVb();
			ServletRequestDataBinder binder = createBinder(request, frlLinesVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getFrlLinesWb().reviewRecord(frlLinesVb);
			modelAndView.addObject("arryReviewList", reviewList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView reviewBalances(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("ReviewPop");
			FrlBalanceTypesVb frlBalanceTypesVb = new FrlBalanceTypesVb();
			ServletRequestDataBinder binder = createBinder(request, frlBalanceTypesVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getFrlLinesWb().reviewRecordBalType(frlBalanceTypesVb);
			modelAndView.addObject("arryReviewList", reviewList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView reviewCalculations(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("ReviewPop");
			FrlCalculationsVb frlCalculationsVb = new FrlCalculationsVb();
			ServletRequestDataBinder binder = createBinder(request, frlCalculationsVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getFrlLinesWb().reviewRecordCalculation(frlCalculationsVb);
			modelAndView.addObject("arryReviewList", reviewList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
}
