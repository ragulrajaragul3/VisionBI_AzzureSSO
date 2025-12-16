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
import com.vision.vb.MrlAttributeLevelsVb;
import com.vision.vb.MrlAttributesVb;
import com.vision.vb.MrlBalanceTypesVb;
import com.vision.vb.MrlCalculationsVb;
import com.vision.vb.MrlLinesVb;
import com.vision.vb.MrlMappingsVb;
import com.vision.vb.ProductAttributeLevelsVb;
import com.vision.vb.ReviewResultVb;
import com.vision.wb.MrlAttributeLevelsWb;
import com.vision.wb.MrlLinesWb;

public class MrlLinesController  extends MultiActionController{
	private MrlLinesWb mrlLinesWb;
	private MrlAttributeLevelsWb mrlAttributeLevelsWb;

	List<MrlBalanceTypesVb> balanceTypesList = new ArrayList<MrlBalanceTypesVb>();
	List<MrlCalculationsVb> calculationsList = new ArrayList<MrlCalculationsVb>();
	List<MrlMappingsVb> mappingsList = new ArrayList<MrlMappingsVb>();
	
	public ModelAndView clear(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		String query ="QueryResults";
		try{
			modelAndView = new ModelAndView("MrlLines");
			MrlLinesVb mrlLinesVb=new MrlLinesVb();
			ServletRequestDataBinder binder = createBinder(request, mrlLinesVb);
			calculationsList = new ArrayList<MrlCalculationsVb>();
			balanceTypesList = new ArrayList<MrlBalanceTypesVb>();
			mappingsList = new ArrayList<MrlMappingsVb>();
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
			modelAndView = new ModelAndView("MrlLinesPop1");
			MrlLinesVb mrlLinesVb=new MrlLinesVb();
			ServletRequestDataBinder binder = createBinder(request, mrlLinesVb);
			binder.bind(request);
			List<MrlLinesVb> queryList = getMrlLinesWb().getQueryPopupResults(mrlLinesVb);
			arrListLocal.add(queryList);
			int lenght = queryList.size();
			session.setAttribute("QueryPopupResult", ""+lenght);
			modelAndView.addObject("queryPopupList", arrListLocal);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView mrlAttrAddMod(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("MrlAttributesAddModify");
			MrlAttributesVb mrlAttributesVb = new MrlAttributesVb(); 
			ServletRequestDataBinder binder = createBinder(request, mrlAttributesVb);
			binder.bind(request);
			List<MrlLinesVb> queryList = getMrlAttributeLevelsWb().getPageLoadValues(mrlAttributesVb);
			modelAndView.addObject("childPageLoadValues", queryList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView addModAttribute(HttpServletRequest request,HttpServletResponse response)  {
		  ModelAndView modelAndView = null;
		  ArrayList<MrlAttributesVb> mrlAttrList = new ArrayList<MrlAttributesVb>();
		  try{
			   modelAndView = new ModelAndView("MrlAttributesAddModify");
			   MrlAttributesVb mrlAttributesVb = new MrlAttributesVb();
			   MrlAttributeLevelsVb mrlAttributeLevelsVb = new MrlAttributeLevelsVb();
			   ServletRequestDataBinder binder = createBinder(request, mrlAttributesVb);
			   binder.bind(request);
			   ServletRequestDataBinder binder1 = createBinder(request, mrlAttributeLevelsVb);
			   binder1.bind(request);
			   mrlAttributesVb.setChecked(true);
			   mrlAttributesVb.setMrlAttrStatus(0);
			   mrlAttrList.add(mrlAttributesVb);
			   mrlAttributeLevelsVb.setMrlAttLevelStatus(0);
			   mrlAttributeLevelsVb.setRecordIndicator(mrlAttributesVb.getRecordIndicator());
			   mrlAttributeLevelsVb.setMrlAttributesList(mrlAttrList);
			   ExceptionCode exceptionCode = getMrlAttributeLevelsWb().modifyRecord(mrlAttributeLevelsVb);
			   exceptionCode.setRequest(mrlAttributesVb);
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
			modelAndView = new ModelAndView("MrlLines");
			MrlLinesVb mrlLinesVb=new MrlLinesVb();
			ServletRequestDataBinder binder = createBinder(request, mrlLinesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getMrlLinesWb().getQueryResults(mrlLinesVb);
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
			modelAndView = new ModelAndView("MrlLines");
			ArrayList arrayList = getMrlLinesWb().getPageLoadValues();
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
			modelAndView = new ModelAndView("MrlLines");
			MrlLinesVb mrlLinesVb=new MrlLinesVb();
			ServletRequestDataBinder binder = createBinder(request, mrlLinesVb);
			binder.bind(request);
			balanceTypesList = getBalTypeList(request, mrlLinesVb);
			mappingsList = getMappingsList(request, mrlLinesVb);
			if(mrlLinesVb.getSourceType() == 1 || mrlLinesVb.getSourceType() == 2 || mrlLinesVb.getSourceType() == 3 || mrlLinesVb.getSourceType() == 4)
				calculationsList = getCalculationList(request, mrlLinesVb);
			
			mrlLinesVb.setMrlBalanceTypeList(balanceTypesList);
			mrlLinesVb.setMrlMappingList(mappingsList);
			mrlLinesVb.setMrlCalculationsList(calculationsList);
			
			exceptionCode = getMrlLinesWb().insertRecord(mrlLinesVb);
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
			modelAndView = new ModelAndView("MrlLines");
			MrlLinesVb mrlLinesVb=new MrlLinesVb();
			ServletRequestDataBinder binder = createBinder(request, mrlLinesVb);
			binder.bind(request);
			balanceTypesList = getBalTypeList(request, mrlLinesVb);
			mappingsList = getMappingsList(request, mrlLinesVb);
			if(mrlLinesVb.getSourceType() == 1 || mrlLinesVb.getSourceType() == 2 || mrlLinesVb.getSourceType() == 3 || mrlLinesVb.getSourceType() == 4)
				calculationsList = getCalculationList(request, mrlLinesVb);
			
			mrlLinesVb.setMrlBalanceTypeList(balanceTypesList);
			mrlLinesVb.setMrlMappingList(mappingsList);
			mrlLinesVb.setMrlCalculationsList(calculationsList);

			exceptionCode = getMrlLinesWb().reject(mrlLinesVb);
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
			modelAndView = new ModelAndView("MrlLines");
			MrlLinesVb mrlLinesVb=new MrlLinesVb();
			ServletRequestDataBinder binder = createBinder(request, mrlLinesVb);
			binder.bind(request);
			balanceTypesList = getBalTypeList(request, mrlLinesVb);
			mappingsList = getMappingsList(request, mrlLinesVb);
			if(mrlLinesVb.getSourceType() == 1 || mrlLinesVb.getSourceType() == 2 || mrlLinesVb.getSourceType() == 3 || mrlLinesVb.getSourceType() == 4)
				calculationsList = getCalculationList(request, mrlLinesVb);
			
			mrlLinesVb.setMrlBalanceTypeList(balanceTypesList);
			mrlLinesVb.setMrlMappingList(mappingsList);
			mrlLinesVb.setMrlCalculationsList(calculationsList);

			exceptionCode = getMrlLinesWb().approve(mrlLinesVb);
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
			modelAndView = new ModelAndView("MrlLines");
			MrlLinesVb mrlLinesVb=new MrlLinesVb();
			ServletRequestDataBinder binder = createBinder(request, mrlLinesVb);
			binder.bind(request);
			balanceTypesList = getBalTypeList(request, mrlLinesVb);
			mappingsList = getMappingsList(request, mrlLinesVb);
			if(mrlLinesVb.getSourceType() == 1 || mrlLinesVb.getSourceType() == 2 || mrlLinesVb.getSourceType() == 3 || mrlLinesVb.getSourceType() == 4)
				calculationsList = getCalculationList(request, mrlLinesVb);
			
			mrlLinesVb.setMrlBalanceTypeList(balanceTypesList);
			mrlLinesVb.setMrlMappingList(mappingsList);
			mrlLinesVb.setMrlCalculationsList(calculationsList);
			
			exceptionCode = getMrlLinesWb().modifyRecord(mrlLinesVb);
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
			modelAndView = new ModelAndView("MrlLines");
			MrlLinesVb mrlLinesVb=new MrlLinesVb();
			ServletRequestDataBinder binder = createBinder(request, mrlLinesVb);
			binder.bind(request);
			balanceTypesList = getBalTypeList(request, mrlLinesVb);
			mappingsList = getMappingsList(request, mrlLinesVb);
			if(mrlLinesVb.getSourceType() == 1 || mrlLinesVb.getSourceType() == 2 || mrlLinesVb.getSourceType() == 3 || mrlLinesVb.getSourceType() == 4)
				calculationsList = getCalculationList(request, mrlLinesVb);
			
			mrlLinesVb.setMrlBalanceTypeList(balanceTypesList);
			mrlLinesVb.setMrlMappingList(mappingsList);
			mrlLinesVb.setMrlCalculationsList(calculationsList);
			
			exceptionCode = getMrlLinesWb().deleteRecord(mrlLinesVb);
			exceptionCode.setActionType("Delete");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	public List<MrlBalanceTypesVb> getBalTypeList(HttpServletRequest request, MrlLinesVb vObjMain){
		List<MrlBalanceTypesVb> list = new ArrayList<MrlBalanceTypesVb>();
		MrlBalanceTypesVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("htxtBalanceTypes"));
		for(int i = 0; i<recordCount; i++){
			vObject = new MrlBalanceTypesVb();
			vObject.setMrlLine(vObjMain.getMrlLine());
			if(request.getParameter("lstRecordIndicator"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstRecordIndicator"+i)))
					vObject.setRecordIndicator(Integer.parseInt(request.getParameter("lstRecordIndicator"+i)));

			if(request.getParameter("lstMrlBalanceStatus"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstMrlBalanceStatus"+i)))
					vObject.setMrlBalStatus(Integer.parseInt(request.getParameter("lstMrlBalanceStatus"+i)));

			if(request.getParameter("lstMrlBalType"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstMrlBalType"+i)))
					vObject.setBalType(Integer.parseInt(request.getParameter("lstMrlBalType"+i)));
			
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
	public List<MrlCalculationsVb> getCalculationList(HttpServletRequest request, MrlLinesVb vObjMain){
		List<MrlCalculationsVb> list = new ArrayList<MrlCalculationsVb>();
		MrlCalculationsVb vObject;
		int balTypeCnt = Integer.parseInt(request.getParameter("htxtBalanceTypes"));
		for(int j = 0; j<balTypeCnt; j++){
			int recordCount = Integer.parseInt(request.getParameter("htxtcountCalculations"+j));
			for(int i = 0; i<recordCount; i++){
				vObject = new MrlCalculationsVb();
				vObject.setMrlLine(vObjMain.getMrlLine());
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
				String lstMrlCalcStatus=request.getParameter("lstMrlCalcStatus"+cnt);
				String lstMrlCalcRecordIndicator=request.getParameter("lstMrlCalcRecordIndicator"+cnt);
				String balDescription = request.getParameter("lstCalcBalanceType"+cnt); 
				String chk=request.getParameter("chkCalc"+cnt);
				if (ValidationUtil.isValid(lstCalBalanceType))
					vObject.setBalType(Integer.parseInt(lstCalBalanceType));
				
				if (ValidationUtil.isValid(balDescription))
					vObject.setBalTypeDesc(balDescription);
				
				if (ValidationUtil.isValid(txtSequence))
					vObject.setMrlSequence(txtSequence);

				if (ValidationUtil.isValid(txtMRLFrom))
					vObject.setSourceMrlLineStart(txtMRLFrom);
				
				if (ValidationUtil.isValid(txtSequence))
					vObject.setSourceMrlLineEnd(txtMRLTo);
				
				if(ValidationUtil.isValid(lstOperand) && !"-1".equalsIgnoreCase(lstOperand))
					vObject.setOperand(lstOperand);
				
				if(ValidationUtil.isValid(lstCalcSrcBalanceType) && !"-1".equalsIgnoreCase(lstCalcSrcBalanceType))					
					vObject.setSourceBalType(Integer.parseInt(lstCalcSrcBalanceType));
				
				if (ValidationUtil.isValid(txtConstant))
					vObject.setMrlConstant(txtConstant);
				
				if(ValidationUtil.isValid(lstPeriodYear) && !"-1".equalsIgnoreCase(lstPeriodYear))
					vObject.setPeriodYear(lstPeriodYear);
				
				if(ValidationUtil.isValid(lstPeriodMonth) && !"-1".equalsIgnoreCase(lstPeriodMonth))
					vObject.setPeriodMonth(lstPeriodMonth);
				
				if(ValidationUtil.isValid(lstMrlCalcStatus) && !"-1".equalsIgnoreCase(lstMrlCalcStatus))
					vObject.setMrlCalcStatus(Integer.parseInt(lstMrlCalcStatus));
				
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
	public List<MrlMappingsVb> getMappingsList(HttpServletRequest request, MrlLinesVb vObjMain){
		List<MrlMappingsVb> list = new ArrayList<MrlMappingsVb>();
		MrlMappingsVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("htxtBalanceTypes"));
		for(int i = 0; i<recordCount; i++){
			vObject = new MrlMappingsVb();
			vObject.setMrlLine(vObjMain.getMrlLine());
			if(request.getParameter("lstMrlMapRecordIndicator"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstMrlMapRecordIndicator"+i)))
					vObject.setRecordIndicator(Integer.parseInt(request.getParameter("lstMrlMapRecordIndicator"+i)));
			
			if(request.getParameter("lstMapBalanceType"+i) != null)
				vObject.setBalType(Integer.parseInt(request.getParameter("lstMapBalanceType"+i)));			
			
			if(request.getParameter("lstMrlMapStatus"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstMrlMapStatus"+i)))
					vObject.setMrlMapStatus(Integer.parseInt(request.getParameter("lstMrlMapStatus"+i)));

			if(request.getParameter("txtMgtLine01"+i) != null)
				vObject.setMgtLine01(request.getParameter("txtMgtLine01"+i));
			
			if(request.getParameter("txtMgtLine02"+i) != null)
				vObject.setMgtLine02(request.getParameter("txtMgtLine02"+i));
			
			if(request.getParameter("txtMgtLine03"+i) != null)
				vObject.setMgtLine03(request.getParameter("txtMgtLine03"+i));
			
			if(request.getParameter("txtMgtLine04"+i) != null)
				vObject.setMgtLine04(request.getParameter("txtMgtLine04"+i));
			
			if(request.getParameter("txtMgtLine05"+i) != null)
				vObject.setMgtLine05(request.getParameter("txtMgtLine05"+i));
			
			if(request.getParameter("txtMgtLine06"+i) != null)
				vObject.setMgtLine06(request.getParameter("txtMgtLine06"+i));
			
			if(request.getParameter("txtMgtLine07"+i) != null)
				vObject.setMgtLine07(request.getParameter("txtMgtLine07"+i));
			
			if(request.getParameter("txtMgtLine08"+i) != null)
				vObject.setMgtLine08(request.getParameter("txtMgtLine08"+i));
			
			if(request.getParameter("txtMgtLine09"+i) != null)
				vObject.setMgtLine09(request.getParameter("txtMgtLine09"+i));
			
			if(request.getParameter("txtMgtLine10"+i) != null)
				vObject.setMgtLine10(request.getParameter("txtMgtLine10"+i));
			
			if(request.getParameter("txtMgtLine11"+i) != null)
				vObject.setMgtLine11(request.getParameter("txtMgtLine11"+i));
			
			if(request.getParameter("txtMgtLine12"+i) != null)
				vObject.setMgtLine12(request.getParameter("txtMgtLine12"+i));
			
			if(request.getParameter("txtMgtLine13"+i) != null)
				vObject.setMgtLine13(request.getParameter("txtMgtLine13"+i));
			
			if(request.getParameter("txtMgtLine14"+i) != null)
				vObject.setMgtLine14(request.getParameter("txtMgtLine14"+i));
			
			if(request.getParameter("txtMgtLine15"+i) != null)
				vObject.setMgtLine15(request.getParameter("txtMgtLine15"+i));
			
			if(request.getParameter("txtMgtLine16"+i) != null)
				vObject.setMgtLine16(request.getParameter("txtMgtLine16"+i));
			
			if(request.getParameter("txtMgtLine17"+i) != null)
				vObject.setMgtLine17(request.getParameter("txtMgtLine17"+i));
			
			if(request.getParameter("txtMgtLine18"+i) != null)
				vObject.setMgtLine18(request.getParameter("txtMgtLine18"+i));
			
			if(request.getParameter("txtMgtLine19"+i) != null)
				vObject.setMgtLine19(request.getParameter("txtMgtLine19"+i));
			
			if(request.getParameter("txtMgtLine20"+i) != null)
				vObject.setMgtLine20(request.getParameter("txtMgtLine20"+i));

			if(request.getParameter("htxDateCreated"+i) != null)
				vObject.setDateCreation(request.getParameter("htxDateCreated"+i));
			
			if(request.getParameter("chkMapping"+i)!=null){
				if("on".equalsIgnoreCase(request.getParameter("chkMapping"+i))){
					vObject.setChecked(true);
				}
			}
			if(request.getParameter("htxtMappingcnewflag"+i) !=null ){
				if("true".equalsIgnoreCase(request.getParameter("htxtMappingcnewflag"+i)))
					vObject.setNewRecord(true);
			}
			if(request.getParameter("htxtMappingsMaker"+i) != null)
				if(!"".equalsIgnoreCase(request.getParameter("htxtMappingsMaker"+i)))
					vObject.setMaker(Long.parseLong(request.getParameter("htxtMappingsMaker"+i)));
			
			if(request.getParameter("htxtMappingsVerifier"+i) != null)
				if(!"".equalsIgnoreCase(request.getParameter("htxtMappingsVerifier"+i)))
					vObject.setVerifier(Long.parseLong(request.getParameter("htxtMappingsVerifier"+i)));
			list.add(vObject);
		}
		return list;
	}
	public MrlLinesWb getMrlLinesWb() {
		return mrlLinesWb;
	}
	public void setMrlLinesWb(MrlLinesWb mrlLinesWb) {
		this.mrlLinesWb = mrlLinesWb;
	}
	public MrlAttributeLevelsWb getMrlAttributeLevelsWb() {
		return mrlAttributeLevelsWb;
	}
	public void setMrlAttributeLevelsWb(MrlAttributeLevelsWb mrlAttributeLevelsWb) {
		this.mrlAttributeLevelsWb = mrlAttributeLevelsWb;
	}
	public ModelAndView review(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("ReviewPop");
			MrlLinesVb mrlLinesVb = new MrlLinesVb();
			ServletRequestDataBinder binder = createBinder(request, mrlLinesVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getMrlLinesWb().reviewRecord(mrlLinesVb);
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
			MrlBalanceTypesVb mrlBalanceTypesVb = new MrlBalanceTypesVb();
			ServletRequestDataBinder binder = createBinder(request, mrlBalanceTypesVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getMrlLinesWb().reviewRecordBalType(mrlBalanceTypesVb);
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
			MrlCalculationsVb mrlCalculationsVb = new MrlCalculationsVb();
			ServletRequestDataBinder binder = createBinder(request, mrlCalculationsVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getMrlLinesWb().reviewRecordCalculation(mrlCalculationsVb);
			modelAndView.addObject("arryReviewList", reviewList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView reviewMappings(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("ReviewPop");
			MrlMappingsVb mrlMappingsVb = new MrlMappingsVb();
			ServletRequestDataBinder binder = createBinder(request, mrlMappingsVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getMrlLinesWb().reviewRecordMapping(mrlMappingsVb);
			modelAndView.addObject("arryReviewList", reviewList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}

}
