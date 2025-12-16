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
import com.vision.util.Constants;
import com.vision.vb.DBPAccountsVb;
import com.vision.wb.DBPAccountsWb;

public class DBPAccountsController extends MultiActionController{
	private DBPAccountsWb dbpAccountsWb;

	public DBPAccountsWb getDbpAccountsWb() {
		return dbpAccountsWb;
	}

	public void setDbpAccountsWb(DBPAccountsWb dbpAccountsWb) {
		this.dbpAccountsWb = dbpAccountsWb;
	}

	public ModelAndView redirect(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("DBPAccounts");
			ArrayList arrayList = getDbpAccountsWb().getPageLoadValues();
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
	
	public ModelAndView queryPopup(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("DBPAccountsPop1");
			DBPAccountsVb dbpAccountsVb=new DBPAccountsVb();
			ServletRequestDataBinder binder = createBinder(request, dbpAccountsVb);
			binder.bind(request);
			List<DBPAccountsVb> queryList = getDbpAccountsWb().getQueryPopupResults(dbpAccountsVb);
			arrListLocal.add(queryList);
			int lenght = queryList.size();
			session.setAttribute("QueryPopupResult", ""+lenght);
			modelAndView.addObject("queryPopupList", arrListLocal);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView clear(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		String query ="QueryResults";
		try{
			modelAndView = new ModelAndView("DBPAccounts");
			DBPAccountsVb dbpAccountsVb =new DBPAccountsVb();
			ServletRequestDataBinder binder = createBinder(request, dbpAccountsVb);
			binder.bind(request);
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
			modelAndView = new ModelAndView("DBPAccounts");
			DBPAccountsVb dbpAccountsVb =new DBPAccountsVb();
			if(request.getParameter("MainPageInternalStatus")!=null)
				dbpAccountsVb.setInternalStatus(Integer.parseInt(request.getParameter("MainPageInternalStatus")));
			if(request.getParameter("MainPageCurrentPage") != null){
				if(Integer.parseInt(request.getParameter("MainPageCurrentPage"))!=0)
					dbpAccountsVb.setCurrentPage(Integer.parseInt(request.getParameter("MainPageCurrentPage")));
			}
			if(request.getParameter("MainPageTotalRows") != null)
				dbpAccountsVb.setTotalRows(Long.parseLong(request.getParameter("MainPageTotalRows")));			
			ServletRequestDataBinder binder = createBinder(request, dbpAccountsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getDbpAccountsWb().getQueryResults(dbpAccountsVb);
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
	public ModelAndView review(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("DBPAccountsDetails");
			DBPAccountsVb dbpAccountsVb =new DBPAccountsVb();
			ServletRequestDataBinder binder = createBinder(request, dbpAccountsVb);
			binder.bind(request);
			ArrayList arrayList = getDbpAccountsWb().getDetailsPageLoadValues(dbpAccountsVb);
			ExceptionCode exceptionCode = getDbpAccountsWb().getQueryResultsForAccounts(dbpAccountsVb);
			exceptionCode.setRequest(arrayList);
			session.setAttribute("DetailsExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView modify(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		List<DBPAccountsVb> dbpAccountsList = new ArrayList<DBPAccountsVb>();
		DBPAccountsVb dbpAccountsVb =new DBPAccountsVb();
		try{
			modelAndView = new ModelAndView("DBPAccountsDetails");
			if(request.getParameter("MainPageInternalStatus")!=null)
				dbpAccountsVb.setInternalStatus(Integer.parseInt(request.getParameter("MainPageInternalStatus")));
			if(request.getParameter("MainPageCurrentPage") != null){
				if(Integer.parseInt(request.getParameter("MainPageCurrentPage"))!=0)
					dbpAccountsVb.setCurrentPage(Integer.parseInt(request.getParameter("MainPageCurrentPage")));
			}
			if(request.getParameter("MainPageTotalRows") != null)
				dbpAccountsVb.setTotalRows(Long.parseLong(request.getParameter("MainPageTotalRows")));
			
			ServletRequestDataBinder binder = createBinder(request, dbpAccountsVb);
			binder.bind(request);
			dbpAccountsList = genrateLiist(request, dbpAccountsVb);
			exceptionCode.setOtherInfo(dbpAccountsVb);
			ExceptionCode exceptionCode1 = getDbpAccountsWb().modifyRecord(exceptionCode, dbpAccountsList);
			exceptionCode1.setOtherInfo(dbpAccountsVb);
			exceptionCode1.setResponse(dbpAccountsList);
			exceptionCode1.setActionType("Modify");
			modelAndView.addObject("ExceptionCode", exceptionCode1);
		  return modelAndView;
		}catch (Exception e) {
			exceptionCode.setOtherInfo(dbpAccountsVb);
			exceptionCode.setResponse(dbpAccountsList);
			exceptionCode.setErrorCode(Constants.ERRONEOUS_OPERATION);
			exceptionCode.setErrorMsg(e.getMessage());
			modelAndView.addObject("ExceptionCode", exceptionCode);
			return modelAndView;
		}
	}
	public ModelAndView modifyMain(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		List<DBPAccountsVb> dbpAccountsList = new ArrayList<DBPAccountsVb>();
		DBPAccountsVb dbpAccountsVb =new DBPAccountsVb();
		try{
			modelAndView = new ModelAndView("DBPAccounts");
			
			if(request.getParameter("MainPageInternalStatus")!=null)
				dbpAccountsVb.setInternalStatus(Integer.parseInt(request.getParameter("MainPageInternalStatus")));
			if(request.getParameter("MainPageCurrentPage") != null){
				if(Integer.parseInt(request.getParameter("MainPageCurrentPage"))!=0)
					dbpAccountsVb.setCurrentPage(Integer.parseInt(request.getParameter("MainPageCurrentPage")));
			}
			if(request.getParameter("MainPageTotalRows") != null)
				dbpAccountsVb.setTotalRows(Long.parseLong(request.getParameter("MainPageTotalRows")));
			ServletRequestDataBinder binder = createBinder(request, dbpAccountsVb);
			binder.bind(request);
			dbpAccountsList = genrateLiistMain(request, dbpAccountsVb);
			exceptionCode.setOtherInfo(dbpAccountsVb);
			exceptionCode.setResponse(dbpAccountsList);
			ExceptionCode exceptionCode1 = getDbpAccountsWb().modifyRecord(exceptionCode, dbpAccountsList);
			exceptionCode1.setActionType("Modify");
			exceptionCode1.setOtherInfo(dbpAccountsVb);
			exceptionCode1.setResponse(dbpAccountsList);
			modelAndView.addObject("ExceptionCode", exceptionCode1);
		  return modelAndView;
		}catch (Exception e) {
			exceptionCode.setActionType("QueryResults");
			exceptionCode.setResponse(dbpAccountsList);
			exceptionCode.setOtherInfo(dbpAccountsVb);
			exceptionCode.setErrorCode(Constants.ERRONEOUS_OPERATION);
			exceptionCode.setErrorMsg(e.getMessage());
			modelAndView.addObject("ExceptionCode", exceptionCode);
			return modelAndView;
		}
	}	
	public ModelAndView modifyAll(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		List<DBPAccountsVb> dbpAccountsList = new ArrayList<DBPAccountsVb>();
		try{
			modelAndView = new ModelAndView("DBPAccounts");
			DBPAccountsVb dbpAccountsVb =new DBPAccountsVb();
			ServletRequestDataBinder binder = createBinder(request, dbpAccountsVb);
			binder.bind(request);
			dbpAccountsList = genrateLiistMain(request, dbpAccountsVb);
			exceptionCode.setOtherInfo(dbpAccountsVb);
			ExceptionCode exceptionCode1 = getDbpAccountsWb().modifyRecordAll(exceptionCode, dbpAccountsList);
			exceptionCode1.setActionType("Modify");
			exceptionCode1.setOtherInfo(dbpAccountsVb);
			exceptionCode1.setResponse(dbpAccountsList);			
			modelAndView.addObject("ExceptionCode", exceptionCode1);
		  return modelAndView;
		}catch (Exception e) {
			exceptionCode.setActionType("QueryResults");
			exceptionCode.setResponse(dbpAccountsList);
			exceptionCode.setErrorCode(Constants.ERRONEOUS_OPERATION);
			exceptionCode.setErrorMsg(e.getMessage());
			modelAndView.addObject("ExceptionCode", exceptionCode);
			return modelAndView;
		}
	}	
	
	
	public List<DBPAccountsVb> genrateLiist(HttpServletRequest request, DBPAccountsVb vObjMain){
		List<DBPAccountsVb> list = new ArrayList<DBPAccountsVb>();
		DBPAccountsVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("htxtoffsetDeatils"));
		for(int i = 0; i<recordCount; i++){
			vObject = new DBPAccountsVb();
			vObject.setCountry(vObjMain.getCountry());
			vObject.setLeBook(vObjMain.getLeBook());
			vObject.setAccountNo(vObjMain.getAccountNo());
			if(request.getParameter("txtErrorCode"+i) != null)
				vObject.setErrorCode(request.getParameter("txtErrorCode"+i));
			
			if(request.getParameter("txtCorrectValueDetails"+i) != null)
				vObject.setCorrectvalue(request.getParameter("txtCorrectValueDetails"+i).trim());

			if(request.getParameter("txtOriginalValueDetails"+i) != null)
				vObject.setOriginalvalue(request.getParameter("txtOriginalValueDetails"+i).trim());

			if(request.getParameter("txtErrorDescription"+i) != null)
				vObject.setErrorDescription(request.getParameter("txtErrorDescription"+i).trim());
			
			if(request.getParameter("lstDbpAccountStatus"+i) != null)
				vObject.setDbpStatus(request.getParameter("lstDbpAccountStatus"+i).trim());
			
			if(request.getParameter("chkDetails"+i)!=null){
				if("on".equalsIgnoreCase(request.getParameter("chkDetails"+i))){
					vObject.setChecked(true);
				}
			}	
			list.add(vObject);
		}
		return list;
	}
	public List<DBPAccountsVb> genrateLiistMain(HttpServletRequest request, DBPAccountsVb vObjMain){
		List<DBPAccountsVb> list = new ArrayList<DBPAccountsVb>();
		DBPAccountsVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("htxtoffset"));
		for(int i = 0; i<recordCount; i++){
			vObject = new DBPAccountsVb();
			vObject.setCountry(vObjMain.getCountry());
			vObject.setLeBook(vObjMain.getLeBook());
			vObject.setAccountNo(vObjMain.getAccountNo());
			vObject.setErrorCode(vObjMain.getErrorCode());
			if(request.getParameter("txtAccountNo"+i) != null)
				vObject.setAccountNo(request.getParameter("txtAccountNo"+i).trim());			
			
			if(request.getParameter("txtAccountName"+i) != null)
				vObject.setAccountName(request.getParameter("txtAccountName"+i).trim());
			
			if(request.getParameter("txtOriginalDescription"+i) != null)
				vObject.setOriginalvalueDescription(request.getParameter("txtOriginalDescription"+i).trim());			
			
			if(request.getParameter("txtCorrectValue"+i) != null)
				vObject.setCorrectvalue(request.getParameter("txtCorrectValue"+i).trim());

			if(request.getParameter("txtOriginalValue"+i) != null)
				vObject.setOriginalvalue(request.getParameter("txtOriginalValue"+i).trim());

			if(request.getParameter("txtErrorDescription"+i) != null)
				vObject.setErrorDescription(request.getParameter("txtErrorDescription"+i).trim());
			
			if(request.getParameter("lstAccountStatus"+i) != null)
				vObject.setDbpStatus(request.getParameter("lstAccountStatus"+i).trim());
			
			if(request.getParameter("chk"+i)!=null){
				if("on".equalsIgnoreCase(request.getParameter("chk"+i))){
					vObject.setChecked(true);
				}
			}			
			list.add(vObject);
		}
		return list;
	}	
	
}
