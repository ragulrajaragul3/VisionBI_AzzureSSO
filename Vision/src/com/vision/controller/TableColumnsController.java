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
import com.vision.util.CommonUtils;
import com.vision.util.ValidationUtil;
import com.vision.vb.MagnifierResultVb;
import com.vision.vb.ReviewResultVb;
import com.vision.vb.TableColumnsVb;
import com.vision.wb.TableColumnsWb;
import com.vision.wb.MagnifierWb;

public class TableColumnsController extends MultiActionController{
	private TableColumnsWb tableColumnsWb;
	private MagnifierWb magnifierWb;
	public ModelAndView add(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		List<TableColumnsVb> tableColumnsList = new ArrayList<TableColumnsVb>();
		try{
			modelAndView = new ModelAndView("TableColumns");
			TableColumnsVb tableColumnsVb=new TableColumnsVb();
			ServletRequestDataBinder binder = createBinder(request, tableColumnsVb);
			binder.bind(request);
			tableColumnsList = genrateLiist(request, tableColumnsVb);
			exceptionCode.setOtherInfo(tableColumnsVb);
			ExceptionCode exceptionCode1 = getTableColumnsWb().insertRecordTableColumns(exceptionCode, tableColumnsList);
			exceptionCode1.setActionType("Add");
			modelAndView.addObject("ExceptionCode", exceptionCode1);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	public ModelAndView modify(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		List<TableColumnsVb> tableColumnsList = new ArrayList<TableColumnsVb>();
		try{
			modelAndView = new ModelAndView("TableColumns");
			TableColumnsVb tableColumnsVb=new TableColumnsVb();
			ServletRequestDataBinder binder = createBinder(request, tableColumnsVb);
			binder.bind(request);
			tableColumnsList = genrateLiist(request, tableColumnsVb);
			exceptionCode.setOtherInfo(tableColumnsVb);
			ExceptionCode exceptionCode1 = getTableColumnsWb().modifyRecord(exceptionCode, tableColumnsList);
			exceptionCode1.setActionType("Modify");
			modelAndView.addObject("ExceptionCode", exceptionCode1);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView delete(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		List<TableColumnsVb> tableColumnsList = new ArrayList<TableColumnsVb>();
		try{
			modelAndView = new ModelAndView("TableColumns");
			TableColumnsVb tableColumnsVb=new TableColumnsVb();
			ServletRequestDataBinder binder = createBinder(request, tableColumnsVb);
			binder.bind(request);
			tableColumnsList = genrateLiist(request, tableColumnsVb);
			exceptionCode.setOtherInfo(tableColumnsVb);
			ExceptionCode exceptionCode1 = getTableColumnsWb().deleteRecord(exceptionCode, tableColumnsList);
			exceptionCode1.setActionType("Delete");
			modelAndView.addObject("ExceptionCode", exceptionCode1);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	public ModelAndView bulkReject(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		List<TableColumnsVb> tableColumnsList = new ArrayList<TableColumnsVb>();
		try{
			
			modelAndView = new ModelAndView("TableColumns");
			TableColumnsVb tableColumnsVb=new TableColumnsVb();
			ServletRequestDataBinder binder = createBinder(request, tableColumnsVb);
			binder.bind(request);
			tableColumnsList = genrateLiist(request, tableColumnsVb);
			ExceptionCode exceptionCode = getTableColumnsWb().bulkReject(tableColumnsList, tableColumnsVb);
			exceptionCode.setActionType("Reject");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView bulkApprove(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		List<TableColumnsVb> tableColumnsList = new ArrayList<TableColumnsVb>();
		try{
			modelAndView = new ModelAndView("TableColumns");
			TableColumnsVb tableColumnsVb=new TableColumnsVb();
			ServletRequestDataBinder binder = createBinder(request, tableColumnsVb);
			binder.bind(request);
			tableColumnsList = genrateLiist(request, tableColumnsVb);
			ExceptionCode exceptionCode = getTableColumnsWb().bulkApprove(tableColumnsList, tableColumnsVb);
			exceptionCode.setActionType("Approve");
			if(exceptionCode.getErrorCode() == 20){
				exceptionCode.setErrorMsg(CommonUtils.getResourceManger().getString("recordalreadypresentinapprovedbutinInactiveDeletestate"));
			}
			modelAndView.addObject("ExceptionCode", exceptionCode);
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
			modelAndView = new ModelAndView("TableColumnsPop1");
			TableColumnsVb tableColumnsVb=new TableColumnsVb();
			ServletRequestDataBinder binder = createBinder(request, tableColumnsVb);
			binder.bind(request);
			session.setAttribute("vObjQueryCriteria",tableColumnsVb);
			List<TableColumnsVb> queryList = getTableColumnsWb().getQueryPopupResults(tableColumnsVb);
			arrListLocal.add(getTableColumnsWb().getNumSubTabDao().findActiveNumSubTabsByNumTab(8));
			arrListLocal.add(queryList);
			int lenght = queryList.size();
			session.setAttribute("QueryPopupResult", ""+lenght);
			modelAndView.addObject("queryPopupList", arrListLocal);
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
			modelAndView = new ModelAndView("TableColumns");
			TableColumnsVb tableColumnsVb=new TableColumnsVb();
			ServletRequestDataBinder binder = createBinder(request, tableColumnsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getTableColumnsWb().getQueryResults(tableColumnsVb);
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
	public ModelAndView clear(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		String query ="QueryResults";
		try{
			modelAndView = new ModelAndView("TableColumns");
			TableColumnsVb tableColumnsVb=new TableColumnsVb();
			ServletRequestDataBinder binder = createBinder(request, tableColumnsVb);
			binder.bind(request);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	public ModelAndView review(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("ReviewPop");
			TableColumnsVb tableColumnsVb=new TableColumnsVb();
			ServletRequestDataBinder binder = createBinder(request, tableColumnsVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getTableColumnsWb().reviewRecord(tableColumnsVb);
			modelAndView.addObject("arryReviewList", reviewList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView rowcol(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		String query ="RowcolQueryResults";
		try{
			modelAndView = new ModelAndView("TableColumns");
			TableColumnsVb tableColumnsVb=new TableColumnsVb();
			ServletRequestDataBinder binder = createBinder(request, tableColumnsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getTableColumnsWb().getQueryResultsrowcol(tableColumnsVb);
			arrListLocal.add("Rowcol");
			exceptionCode.setActionType("Rowcol");
			arrListLocal.add(exceptionCode);
			modelAndView.addObject("RowcolQueryResults", arrListLocal);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView redirect(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("TableColumns");
			ArrayList arrayList = getTableColumnsWb().getPageLoadValues();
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
	public List<TableColumnsVb> genrateLiist(HttpServletRequest request, TableColumnsVb vObjMain){
		List<TableColumnsVb> list = new ArrayList<TableColumnsVb>();
		TableColumnsVb vObject;
		int recordCount = 0;
		String actiontype= (request.getParameter("txtActiontype"));
		if(ValidationUtil.isValid(actiontype)){
			if(actiontype.equalsIgnoreCase("Rowcol")){
				recordCount = Integer.parseInt(request.getParameter("htxtrowcoloffset"));
			}else{
				recordCount = Integer.parseInt(request.getParameter("htxtoffset"));
			}
		}
		for(int i = 0; i<recordCount; i++){
			vObject = new TableColumnsVb();
			vObject.setTableName(vObjMain.getTableName());
			
			if(request.getParameter("txtColSeq"+i) != null)
				vObject.setColSeq(request.getParameter("txtColSeq"+i));
			if(request.getParameter("txtColName"+i) != null)
					vObject.setColName(request.getParameter("txtColName"+i));
			if(request.getParameter("txtColDesc"+i) != null)
				vObject.setColDesc(request.getParameter("txtColDesc"+i));
			if(request.getParameter("chkPrimaryKey"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("chkPrimaryKey"+i)))
					vObject.setPrimaryKey(request.getParameter("chkPrimaryKey"+i));
			if("on".equalsIgnoreCase(request.getParameter("chkPrimaryKey"+i)))
				vObject.setPrimaryKey("Y");
			if(request.getParameter("lstManFlag"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstManFlag"+i)))
					vObject.setManFlag(Integer.parseInt(request.getParameter("lstManFlag"+i)));
			if(request.getParameter("txtValidationRuleId"+i) != null)
				vObject.setValRuleId(request.getParameter("txtValidationRuleId"+i));
			if(request.getParameter("txtEffectiveDate"+i) != null)
				vObject.setEffectiveDate(request.getParameter("txtEffectiveDate"+i));
			if(request.getParameter("chkMacMap"+i) != null)
				vObject.setHidMacMap(request.getParameter("chkMacMap"+i));
			if(request.getParameter("txtLookUpTable"+i) != null)
				vObject.setLookUpTable(request.getParameter("txtLookUpTable"+i));
			if(request.getParameter("lstLookUpDataLoad"+i) != null)
				vObject.setLookUpDataLoad(request.getParameter("lstLookUpDataLoad"+i));
			if(request.getParameter("txtDefValue"+i) != null)
				vObject.setDefValue(request.getParameter("txtDefValue"+i));
			if(request.getParameter("chkEnableAudit"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("chkEnableAudit"+i)))
					vObject.setEnableAudit(request.getParameter("chkEnableAudit"+i));
			if("on".equalsIgnoreCase(request.getParameter("chkEnableAudit"+i)))
				vObject.setEnableAudit("Y");
			if(request.getParameter("txtInValValue"+i) != null)
				vObject.setInValValue(request.getParameter("txtInValValue"+i));
			if(request.getParameter("lstValueTrim"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstValueTrim"+i)))
					vObject.setValueTrim(request.getParameter("lstValueTrim"+i));
			if(request.getParameter("lstTableColumnStatus"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstTableColumnStatus"+i)))
					vObject.setTableColumnStatus(Integer.parseInt(request.getParameter("lstTableColumnStatus"+i)));
			if(request.getParameter("lstRecordIndicator"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstRecordIndicator"+i)))
					vObject.setRecordIndicator(Integer.parseInt(request.getParameter("lstRecordIndicator"+i)));
			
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
	
	public ModelAndView validationRuleIDList(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		try{
			modelAndView = new ModelAndView("ValidationRuleIDMagDynamic");
			MagnifierResultVb magnifierResultVb = new MagnifierResultVb();
			ServletRequestDataBinder binder = createBinder(request, magnifierResultVb);
			binder.bind(request);
			if(ValidationUtil.isValid(magnifierResultVb.getQuery())){
				if(magnifierResultVb.getQuery().contains("------")){
					magnifierResultVb.setQuery(magnifierResultVb.getQuery().replaceAll("------", "+"));
				}
				magnifierResultVb.setMaxRecords(2000000);
				if(magnifierResultVb.getQuery().contains("LIKE ___")){
					magnifierResultVb.setQuery(magnifierResultVb.getQuery().replaceAll("LIKE ___", "LIKE '%"));
				}
				if(magnifierResultVb.getQuery().contains("LIKE") && magnifierResultVb.getQuery().contains("---!")){
					magnifierResultVb.setQuery(magnifierResultVb.getQuery().replaceAll("---!", "%'"));	
				}
				if(magnifierResultVb.getQuery().contains("___")){
					magnifierResultVb.setQuery(magnifierResultVb.getQuery().replaceAll("___", "'"));
				}
				if(magnifierResultVb.getQuery().contains("---")){
					magnifierResultVb.setQuery(magnifierResultVb.getQuery().replaceAll("---", "'"));
				}
				magnifierResultVb.setQuery(magnifierResultVb.getQuery().toUpperCase());
				List<MagnifierResultVb> queryList = getMagnifierWb().getQueryPopupResults(magnifierResultVb);
				
				TableColumnsVb tableColumnsVb = new TableColumnsVb();
				if(request.getParameter("valRuleIdDesc") != null)
					tableColumnsVb.setValRuleId(request.getParameter("valRuleIdDesc"));
			
				List ruleIDDesc = getTableColumnsWb().getValidationRuleIdDesc(tableColumnsVb);
				String valRuleIdDescTemp = "";
			    for (int Ctr = 0; Ctr < ruleIDDesc.size(); Ctr++){
			    	tableColumnsVb = (TableColumnsVb) ruleIDDesc.get(Ctr);
			    	valRuleIdDescTemp = (ValidationUtil.isValid(valRuleIdDescTemp))?valRuleIdDescTemp+"$@!"+tableColumnsVb.getValRuleIdDesc():tableColumnsVb.getValRuleIdDesc();
			    }
			    magnifierResultVb.setDescription(valRuleIdDescTemp);
				exceptionCode.setOtherInfo(magnifierResultVb);
				exceptionCode.setResponse(queryList);
				modelAndView.addObject("ExceptionCode", exceptionCode);
			}else{
				exceptionCode.setErrorMsg("Resend");
				System.out.println(request.getParameter("query"));
				modelAndView.addObject("ExceptionCode", exceptionCode);
			}
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView macroMappings(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("TableColumnsMacroMappings");
			TableColumnsVb tableColumnsVb=new TableColumnsVb();
			ServletRequestDataBinder binder = createBinder(request, tableColumnsVb);
			binder.bind(request);
			
			if(request.getParameter("valRuleId") != null)
				tableColumnsVb.setValRuleId(request.getParameter("valRuleId"));
			
			if(request.getParameter("valRuleIdCnt") != null)
				tableColumnsVb.setTotalRows(Integer.parseInt(request.getParameter("valRuleIdCnt")));
			
			if(request.getParameter("tableName") != null)
				tableColumnsVb.setTableName(request.getParameter("tableName"));
	
			ArrayList arrayList = getTableColumnsWb().getMacroMappingsParam(tableColumnsVb);
			ArrayList arrayList1 = getTableColumnsWb().getColumnList(tableColumnsVb);
			if (arrayList != null && arrayList.size()>0){
				if(request.getParameter("valRuleIdCnt") != null)
					tableColumnsVb.setTotalRows(Integer.parseInt(request.getParameter("valRuleIdCnt")));
					arrayList.add(1, request.getParameter("valRuleIdCnt"));
					arrayList.add(2, request.getParameter("valRuleId"));
					arrayList.add(3, request.getParameter("intIndex"));
			}
			session.setAttribute("QueryPopupResultMacro", arrayList);
			session.setAttribute("TableColumnsList", arrayList1);
			return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	public TableColumnsWb getTableColumnsWb() {
		return tableColumnsWb;
	}
	public void setTableColumnsWb(TableColumnsWb tableColumnsWb) {
		this.tableColumnsWb = tableColumnsWb;
	}
	public MagnifierWb getMagnifierWb() {
		return magnifierWb;
	}
	public void setMagnifierWb(MagnifierWb magnifierWb) {
		this.magnifierWb = magnifierWb;
	}
}
