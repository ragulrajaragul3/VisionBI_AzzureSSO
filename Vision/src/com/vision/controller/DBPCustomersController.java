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
import com.vision.vb.DBPCustomersVb;
import com.vision.wb.DBPCustomersWb;

public class DBPCustomersController extends MultiActionController{
	private DBPCustomersWb dbpCustomersWb; 

	public DBPCustomersWb getDbpCustomersWb() {
		return dbpCustomersWb;
	}

	public void setDbpCustomersWb(DBPCustomersWb dbpCustomersWb) {
		this.dbpCustomersWb = dbpCustomersWb;
	}

	public ModelAndView redirect(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("DBPCustomers");
			ArrayList arrayList = getDbpCustomersWb().getPageLoadValues();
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
			modelAndView = new ModelAndView("DBPCustomersPop1");
			DBPCustomersVb dbpCustomersVb=new DBPCustomersVb();
			ServletRequestDataBinder binder = createBinder(request, dbpCustomersVb);
			binder.bind(request);
			List<DBPCustomersVb> queryList = getDbpCustomersWb().getQueryPopupResults(dbpCustomersVb);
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
			modelAndView = new ModelAndView("DBPCustomers");
			DBPCustomersVb dbpCustomersVb =new DBPCustomersVb();
			ServletRequestDataBinder binder = createBinder(request, dbpCustomersVb);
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
			modelAndView = new ModelAndView("DBPCustomers");
			DBPCustomersVb dbpCustomersVb =new DBPCustomersVb();
			if(request.getParameter("MainPageInternalStatus")!=null)
				dbpCustomersVb.setInternalStatus(Integer.parseInt(request.getParameter("MainPageInternalStatus")));
			if(request.getParameter("MainPageCurrentPage") != null){
				if(Integer.parseInt(request.getParameter("MainPageCurrentPage"))!=0)
					dbpCustomersVb.setCurrentPage(Integer.parseInt(request.getParameter("MainPageCurrentPage")));
			}
			if(request.getParameter("MainPageTotalRows") != null)
				dbpCustomersVb.setTotalRows(Long.parseLong(request.getParameter("MainPageTotalRows")));			
			ServletRequestDataBinder binder = createBinder(request, dbpCustomersVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getDbpCustomersWb().getQueryResults(dbpCustomersVb);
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
			modelAndView = new ModelAndView("DBPCustomersDetails");
			DBPCustomersVb dbpCustomersVb =new DBPCustomersVb();
			ServletRequestDataBinder binder = createBinder(request, dbpCustomersVb);
			binder.bind(request);
			ArrayList arrayList = getDbpCustomersWb().getDetailsPageLoadValues(dbpCustomersVb);
			ExceptionCode exceptionCode = getDbpCustomersWb().getQueryResultsForCustomer(dbpCustomersVb);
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
		List<DBPCustomersVb> dbpCustomersList = new ArrayList<DBPCustomersVb>();
		DBPCustomersVb dbpCustomersVb =new DBPCustomersVb();
		try{
			modelAndView = new ModelAndView("DBPCustomersDetails");
			if(request.getParameter("MainPageInternalStatus")!=null)
				dbpCustomersVb.setInternalStatus(Integer.parseInt(request.getParameter("MainPageInternalStatus")));
			if(request.getParameter("MainPageCurrentPage") != null){
				if(Integer.parseInt(request.getParameter("MainPageCurrentPage"))!=0)
					dbpCustomersVb.setCurrentPage(Integer.parseInt(request.getParameter("MainPageCurrentPage")));
			}
			if(request.getParameter("MainPageTotalRows") != null)
				dbpCustomersVb.setTotalRows(Long.parseLong(request.getParameter("MainPageTotalRows")));
			
			ServletRequestDataBinder binder = createBinder(request, dbpCustomersVb);
			binder.bind(request);
			dbpCustomersList = genrateLiist(request, dbpCustomersVb);
			exceptionCode.setOtherInfo(dbpCustomersVb);
			ExceptionCode exceptionCode1 = getDbpCustomersWb().modifyRecord(exceptionCode, dbpCustomersList);
			exceptionCode1.setOtherInfo(dbpCustomersVb);
			exceptionCode1.setResponse(dbpCustomersList);
			exceptionCode1.setActionType("Modify");
			modelAndView.addObject("ExceptionCode", exceptionCode1);
		  return modelAndView;
		}catch (Exception e) {
			exceptionCode.setOtherInfo(dbpCustomersVb);
			exceptionCode.setResponse(dbpCustomersList);
			exceptionCode.setErrorCode(Constants.ERRONEOUS_OPERATION);
			exceptionCode.setErrorMsg(e.getMessage());
			modelAndView.addObject("ExceptionCode", exceptionCode);
			return modelAndView;
		}
	}
	public ModelAndView modifyMain(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		List<DBPCustomersVb> dbpCustomersList = new ArrayList<DBPCustomersVb>();
		DBPCustomersVb dbpCustomersVb =new DBPCustomersVb();
		try{
			modelAndView = new ModelAndView("DBPCustomers");
			if(request.getParameter("MainPageInternalStatus")!=null)
				dbpCustomersVb.setInternalStatus(Integer.parseInt(request.getParameter("MainPageInternalStatus")));
			if(request.getParameter("MainPageCurrentPage") != null){
				if(Integer.parseInt(request.getParameter("MainPageCurrentPage"))!=0)
					dbpCustomersVb.setCurrentPage(Integer.parseInt(request.getParameter("MainPageCurrentPage")));
			}
			if(request.getParameter("MainPageTotalRows") != null)
				dbpCustomersVb.setTotalRows(Long.parseLong(request.getParameter("MainPageTotalRows")));
			ServletRequestDataBinder binder = createBinder(request, dbpCustomersVb);
			binder.bind(request);
			dbpCustomersList = genrateLiistMain(request, dbpCustomersVb);
			exceptionCode.setOtherInfo(dbpCustomersVb);
			exceptionCode.setResponse(dbpCustomersList);
			ExceptionCode exceptionCode1 = getDbpCustomersWb().modifyRecord(exceptionCode, dbpCustomersList);
			exceptionCode1.setActionType("Modify");
			exceptionCode1.setOtherInfo(dbpCustomersVb);
			exceptionCode1.setResponse(dbpCustomersList);
			modelAndView.addObject("ExceptionCode", exceptionCode1);
		  return modelAndView;
		}catch (Exception e) {
			exceptionCode.setActionType("QueryResults");
			exceptionCode.setResponse(dbpCustomersList);
			exceptionCode.setOtherInfo(dbpCustomersVb);
			exceptionCode.setErrorCode(Constants.ERRONEOUS_OPERATION);
			exceptionCode.setErrorMsg(e.getMessage());
			modelAndView.addObject("ExceptionCode", exceptionCode);
			return modelAndView;
		}
	}	
	public ModelAndView modifyAll(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		List<DBPCustomersVb> dbpCustomersList = new ArrayList<DBPCustomersVb>();
		try{
			modelAndView = new ModelAndView("DBPCustomers");
			DBPCustomersVb dbpCustomersVb =new DBPCustomersVb();
			ServletRequestDataBinder binder = createBinder(request, dbpCustomersVb);
			binder.bind(request);
			dbpCustomersList = genrateLiistMain(request, dbpCustomersVb);
			exceptionCode.setOtherInfo(dbpCustomersVb);
			ExceptionCode exceptionCode1 = getDbpCustomersWb().modifyRecordAll(exceptionCode, dbpCustomersList);
			exceptionCode1.setActionType("Modify");
			exceptionCode1.setOtherInfo(dbpCustomersVb);
			exceptionCode1.setResponse(dbpCustomersList);			
			modelAndView.addObject("ExceptionCode", exceptionCode1);
		  return modelAndView;
		}catch (Exception e) {
			exceptionCode.setActionType("QueryResults");
			exceptionCode.setResponse(dbpCustomersList);
			exceptionCode.setErrorCode(Constants.ERRONEOUS_OPERATION);
			exceptionCode.setErrorMsg(e.getMessage());
			modelAndView.addObject("ExceptionCode", exceptionCode);
			return modelAndView;
		}
	}	
	
	
	public List<DBPCustomersVb> genrateLiist(HttpServletRequest request, DBPCustomersVb vObjMain){
		List<DBPCustomersVb> list = new ArrayList<DBPCustomersVb>();
		DBPCustomersVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("htxtoffsetDetails"));
		for(int i = 0; i<recordCount; i++){
			vObject = new DBPCustomersVb();
			vObject.setCountry(vObjMain.getCountry());
			vObject.setLeBook(vObjMain.getLeBook());
			vObject.setCustomerId(vObjMain.getCustomerId());
			if(request.getParameter("txtErrorCode"+i) != null)
				vObject.setErrorCode(request.getParameter("txtErrorCode"+i));
			
			if(request.getParameter("txtCorrectValueDetails"+i) != null)
				vObject.setCorrectvalue(request.getParameter("txtCorrectValueDetails"+i).trim());

			if(request.getParameter("txtOriginalValueDetails"+i) != null)
				vObject.setOriginalvalue(request.getParameter("txtOriginalValueDetails"+i).trim());

			if(request.getParameter("txtErrorDescription"+i) != null)
				vObject.setErrorDescription(request.getParameter("txtErrorDescription"+i).trim());
			
			if(request.getParameter("lstDbpCustomersStatus"+i) != null)
				vObject.setDbpStatus(request.getParameter("lstDbpCustomersStatus"+i).trim());
			
			if(request.getParameter("chkDetails"+i)!=null){
				if("on".equalsIgnoreCase(request.getParameter("chkDetails"+i))){
					vObject.setChecked(true);
				}
			}	
			list.add(vObject);
		}
		return list;
	}
	public List<DBPCustomersVb> genrateLiistMain(HttpServletRequest request, DBPCustomersVb vObjMain){
		List<DBPCustomersVb> list = new ArrayList<DBPCustomersVb>();
		DBPCustomersVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("htxtoffset"));
		for(int i = 0; i<recordCount; i++){
			vObject = new DBPCustomersVb();
			vObject.setCountry(vObjMain.getCountry());
			vObject.setLeBook(vObjMain.getLeBook());
			vObject.setCustomerId(vObjMain.getCustomerId());
			vObject.setErrorCode(vObjMain.getErrorCode());
			if(request.getParameter("txtCustomerId"+i) != null)
				vObject.setCustomerId(request.getParameter("txtCustomerId"+i).trim());			
			
			if(request.getParameter("txtCustomerAcronym"+i) != null)
				vObject.setCustomerAcronym(request.getParameter("txtCustomerAcronym"+i).trim());
			
			if(request.getParameter("txtOriginalDescription"+i) != null)
				vObject.setOriginalvalueDescription(request.getParameter("txtOriginalDescription"+i).trim());			
			
			if(request.getParameter("txtCorrectValue"+i) != null)
				vObject.setCorrectvalue(request.getParameter("txtCorrectValue"+i).trim());

			if(request.getParameter("txtOriginalValue"+i) != null)
				vObject.setOriginalvalue(request.getParameter("txtOriginalValue"+i).trim());

			if(request.getParameter("txtErrorDescription"+i) != null)
				vObject.setErrorDescription(request.getParameter("txtErrorDescription"+i).trim());
			
			if(request.getParameter("lstCustomersStatus"+i) != null)
				vObject.setDbpStatus(request.getParameter("lstCustomersStatus"+i).trim());
			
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
