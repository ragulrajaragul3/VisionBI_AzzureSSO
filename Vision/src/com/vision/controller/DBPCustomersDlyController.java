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
import com.vision.vb.DBPCustomersDlyVb;
import com.vision.wb.DBPCustomersDlyWb;

public class DBPCustomersDlyController extends MultiActionController{
	private DBPCustomersDlyWb dbpCustomersDlyWb;


	public DBPCustomersDlyWb getDbpCustomersDlyWb() {
		return dbpCustomersDlyWb;
	}

	public void setDbpCustomersDlyWb(DBPCustomersDlyWb dbpCustomersDlyWb) {
		this.dbpCustomersDlyWb = dbpCustomersDlyWb;
	}

	public ModelAndView redirect(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("DBPCustomersDly");
			ArrayList arrayList = getDbpCustomersDlyWb().getPageLoadValues();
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
			modelAndView = new ModelAndView("DBPCustomersDlyPop1");
			DBPCustomersDlyVb dbpCustomersDlyVb=new DBPCustomersDlyVb();
			ServletRequestDataBinder binder = createBinder(request, dbpCustomersDlyVb);
			binder.bind(request);
			List<DBPCustomersDlyVb> queryList = getDbpCustomersDlyWb().getQueryPopupResults(dbpCustomersDlyVb);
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
			modelAndView = new ModelAndView("DBPCustomersDly");
			DBPCustomersDlyVb dbpCustomersDlyVb =new DBPCustomersDlyVb();
			ServletRequestDataBinder binder = createBinder(request, dbpCustomersDlyVb);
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
			modelAndView = new ModelAndView("DBPCustomersDly");
			DBPCustomersDlyVb dbpCustomersDlyVb =new DBPCustomersDlyVb();
			if(request.getParameter("MainPageInternalStatus")!=null)
				dbpCustomersDlyVb.setInternalStatus(Integer.parseInt(request.getParameter("MainPageInternalStatus")));
			if(request.getParameter("MainPageCurrentPage") != null){
				if(Integer.parseInt(request.getParameter("MainPageCurrentPage"))!=0)
					dbpCustomersDlyVb.setCurrentPage(Integer.parseInt(request.getParameter("MainPageCurrentPage")));
			}
			if(request.getParameter("MainPageTotalRows") != null)
				dbpCustomersDlyVb.setTotalRows(Long.parseLong(request.getParameter("MainPageTotalRows")));			
			ServletRequestDataBinder binder = createBinder(request, dbpCustomersDlyVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getDbpCustomersDlyWb().getQueryResults(dbpCustomersDlyVb);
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
			modelAndView = new ModelAndView("DBPCustomersDlyDetails");
			DBPCustomersDlyVb dbpCustomersDlyVb =new DBPCustomersDlyVb();
			ServletRequestDataBinder binder = createBinder(request, dbpCustomersDlyVb);
			binder.bind(request);
			ArrayList arrayList = getDbpCustomersDlyWb().getDetailsPageLoadValues(dbpCustomersDlyVb);
			ExceptionCode exceptionCode = getDbpCustomersDlyWb().getQueryResultsForCustomer(dbpCustomersDlyVb);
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
		List<DBPCustomersDlyVb> dbpCustomersList = new ArrayList<DBPCustomersDlyVb>();
		DBPCustomersDlyVb dbpCustomersDlyVb =new DBPCustomersDlyVb();
		try{
			modelAndView = new ModelAndView("DBPCustomersDlyDetails");
			if(request.getParameter("MainPageInternalStatus")!=null)
				dbpCustomersDlyVb.setInternalStatus(Integer.parseInt(request.getParameter("MainPageInternalStatus")));
			if(request.getParameter("MainPageCurrentPage") != null){
				if(Integer.parseInt(request.getParameter("MainPageCurrentPage"))!=0)
					dbpCustomersDlyVb.setCurrentPage(Integer.parseInt(request.getParameter("MainPageCurrentPage")));
			}
			if(request.getParameter("MainPageTotalRows") != null)
				dbpCustomersDlyVb.setTotalRows(Long.parseLong(request.getParameter("MainPageTotalRows")));
			
			ServletRequestDataBinder binder = createBinder(request, dbpCustomersDlyVb);
			binder.bind(request);
			dbpCustomersList = genrateLiist(request, dbpCustomersDlyVb);
			exceptionCode.setOtherInfo(dbpCustomersDlyVb);
			ExceptionCode exceptionCode1 = getDbpCustomersDlyWb().modifyRecord(exceptionCode, dbpCustomersList);
			exceptionCode1.setOtherInfo(dbpCustomersDlyVb);
			exceptionCode1.setResponse(dbpCustomersList);
			exceptionCode1.setActionType("Modify");
			modelAndView.addObject("ExceptionCode", exceptionCode1);
		  return modelAndView;
		}catch (Exception e) {
			exceptionCode.setOtherInfo(dbpCustomersDlyVb);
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
		List<DBPCustomersDlyVb> dbpCustomersList = new ArrayList<DBPCustomersDlyVb>();
		DBPCustomersDlyVb dbpCustomersDlyVb =new DBPCustomersDlyVb();
		try{
			modelAndView = new ModelAndView("DBPCustomersDly");
			if(request.getParameter("MainPageInternalStatus")!=null)
				dbpCustomersDlyVb.setInternalStatus(Integer.parseInt(request.getParameter("MainPageInternalStatus")));
			if(request.getParameter("MainPageCurrentPage") != null){
				if(Integer.parseInt(request.getParameter("MainPageCurrentPage"))!=0)
					dbpCustomersDlyVb.setCurrentPage(Integer.parseInt(request.getParameter("MainPageCurrentPage")));
			}
			if(request.getParameter("MainPageTotalRows") != null)
				dbpCustomersDlyVb.setTotalRows(Long.parseLong(request.getParameter("MainPageTotalRows")));
			ServletRequestDataBinder binder = createBinder(request, dbpCustomersDlyVb);
			binder.bind(request);
			dbpCustomersList = genrateLiistMain(request, dbpCustomersDlyVb);
			exceptionCode.setOtherInfo(dbpCustomersDlyVb);
			exceptionCode.setResponse(dbpCustomersList);
			ExceptionCode exceptionCode1 = getDbpCustomersDlyWb().modifyRecord(exceptionCode, dbpCustomersList);
			exceptionCode1.setActionType("Modify");
			exceptionCode1.setOtherInfo(dbpCustomersDlyVb);
			exceptionCode1.setResponse(dbpCustomersList);
			modelAndView.addObject("ExceptionCode", exceptionCode1);
		  return modelAndView;
		}catch (Exception e) {
			exceptionCode.setActionType("QueryResults");
			exceptionCode.setResponse(dbpCustomersList);
			exceptionCode.setOtherInfo(dbpCustomersDlyVb);
			exceptionCode.setErrorCode(Constants.ERRONEOUS_OPERATION);
			exceptionCode.setErrorMsg(e.getMessage());
			modelAndView.addObject("ExceptionCode", exceptionCode);
			return modelAndView;
		}
	}	
	public ModelAndView modifyAll(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		List<DBPCustomersDlyVb> dbpCustomersList = new ArrayList<DBPCustomersDlyVb>();
		try{
			modelAndView = new ModelAndView("DBPCustomersDly");
			DBPCustomersDlyVb dbpCustomersDlyVb =new DBPCustomersDlyVb();
			ServletRequestDataBinder binder = createBinder(request, dbpCustomersDlyVb);
			binder.bind(request);
			dbpCustomersList = genrateLiistMain(request, dbpCustomersDlyVb);
			exceptionCode.setOtherInfo(dbpCustomersDlyVb);
			ExceptionCode exceptionCode1 = getDbpCustomersDlyWb().modifyRecordAll(exceptionCode, dbpCustomersList);
			exceptionCode1.setActionType("Modify");
			exceptionCode1.setOtherInfo(dbpCustomersDlyVb);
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
	
	
	public List<DBPCustomersDlyVb> genrateLiist(HttpServletRequest request, DBPCustomersDlyVb vObjMain){
		List<DBPCustomersDlyVb> list = new ArrayList<DBPCustomersDlyVb>();
		DBPCustomersDlyVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("htxtoffsetDetails"));
		for(int i = 0; i<recordCount; i++){
			vObject = new DBPCustomersDlyVb();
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
	public List<DBPCustomersDlyVb> genrateLiistMain(HttpServletRequest request, DBPCustomersDlyVb vObjMain){
		List<DBPCustomersDlyVb> list = new ArrayList<DBPCustomersDlyVb>();
		DBPCustomersDlyVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("htxtoffset"));
		for(int i = 0; i<recordCount; i++){
			vObject = new DBPCustomersDlyVb();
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
