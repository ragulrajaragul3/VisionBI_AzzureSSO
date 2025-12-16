package com.vision.controller;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.springframework.web.bind.ServletRequestDataBinder;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.multiaction.MultiActionController;

import com.vision.dao.KriDefinitionsDao;
import com.vision.exception.ExceptionCode;
import com.vision.util.ValidationUtil;
import com.vision.vb.KriDefinitionsDetVb;
import com.vision.vb.KriDefinitionsVb;
import com.vision.vb.LossEventDetailsVb;
import com.vision.vb.NumSubTabVb;
import com.vision.vb.RsAccessVb;
import com.vision.wb.KriDefinitionsWb;

public class KriDefinitionsController extends MultiActionController{
	private KriDefinitionsWb kriDefinitionsWb;
	private KriDefinitionsDao kriDefinitionsDao;
	public KriDefinitionsDao getKriDefinitionsDao() {
		return kriDefinitionsDao;
	}
	public void setKriDefinitionsDao(KriDefinitionsDao kriDefinitionsDao) {
		this.kriDefinitionsDao = kriDefinitionsDao;
	}
	ArrayList<KriDefinitionsDetVb> kriDefinitionsDetList = new ArrayList<KriDefinitionsDetVb>();
	
	public ModelAndView add(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		try{
			modelAndView = new ModelAndView("KriDefinitions");
			KriDefinitionsVb kriDefinitionsVb=new KriDefinitionsVb();
			ServletRequestDataBinder binder = createBinder(request, kriDefinitionsVb);
			binder.bind(request);
			kriDefinitionsDetList = (ArrayList<KriDefinitionsDetVb>) genrateLiist(request, kriDefinitionsVb);
			kriDefinitionsVb.setKriDefinitionsDetList(kriDefinitionsDetList);
			exceptionCode = getKriDefinitionsWb().insertRecord(kriDefinitionsVb);
			exceptionCode.setResponse(kriDefinitionsDetList);
			exceptionCode.setActionType("Add");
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
			modelAndView = new ModelAndView("KriDefinitions");
			KriDefinitionsVb kriDefinitionsVb=new KriDefinitionsVb();
			ServletRequestDataBinder binder = createBinder(request, kriDefinitionsVb);
			binder.bind(request);
			kriDefinitionsDetList = genrateLiist(request, kriDefinitionsVb);
			kriDefinitionsVb.setKriDefinitionsDetList(kriDefinitionsDetList);
			exceptionCode = getKriDefinitionsWb().modifyRecord(kriDefinitionsVb);
			exceptionCode.setResponse(kriDefinitionsDetList);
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
			modelAndView = new ModelAndView("KriDefinitions");
			KriDefinitionsVb kriDefinitionsVb=new KriDefinitionsVb();
			ServletRequestDataBinder binder = createBinder(request, kriDefinitionsVb);
			binder.bind(request);
			kriDefinitionsDetList = genrateLiist(request, kriDefinitionsVb);
			kriDefinitionsVb.setKriDefinitionsDetList(kriDefinitionsDetList);
			exceptionCode = getKriDefinitionsWb().deleteRecord(kriDefinitionsVb);
			exceptionCode.setResponse(kriDefinitionsDetList);
			exceptionCode.setActionType("Delete");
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
			modelAndView = new ModelAndView("KriDefinitionsPop1");
			KriDefinitionsVb kriDefinitionsVb=new KriDefinitionsVb();
			ServletRequestDataBinder binder = createBinder(request, kriDefinitionsVb);
			binder.bind(request);
			List<KriDefinitionsVb> queryList = getKriDefinitionsWb().getQueryPopupResults(kriDefinitionsVb);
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
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("KriDefinitions");
			KriDefinitionsVb kriDefinitionsVb=new KriDefinitionsVb();
			ServletRequestDataBinder binder = createBinder(request, kriDefinitionsVb);
			binder.bind(request);
			if(request.getParameter("MainPageInternalStatus")!=null)
				kriDefinitionsVb.setInternalStatus(Integer.parseInt(request.getParameter("MainPageInternalStatus")));
			if(request.getParameter("MainPageCurrentPage") != null){
				if(Integer.parseInt(request.getParameter("MainPageCurrentPage"))!=0)
					kriDefinitionsVb.setCurrentPage(Integer.parseInt(request.getParameter("MainPageCurrentPage")));
			}
			if(request.getParameter("MainPageTotalRows") != null)
				kriDefinitionsVb.setTotalRows(Long.parseLong(request.getParameter("MainPageTotalRows")));			
			ExceptionCode exceptionCode = getKriDefinitionsWb().getQueryResults(kriDefinitionsVb);
			if(request.getSession().getAttribute("QueryPopupResult")!=null)
				request.getSession().setAttribute("QueryPopupResult", request.getSession().getAttribute("QueryPopupResult"));
			
			KriDefinitionsVb tmpVb = (KriDefinitionsVb)exceptionCode.getOtherInfo();
			tmpVb.setRecordIndicator(0);
			exceptionCode.setOtherInfo(tmpVb);
			List<NumSubTabVb> subCatg = getKriDefinitionsDao().getSubCategoryByCategory(tmpVb.getLossCatgId());
			session.setAttribute("subCatgKri", subCatg);
			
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
			modelAndView = new ModelAndView("KriDefinitions");
			KriDefinitionsVb kriDefinitionsVb=new KriDefinitionsVb();
			ServletRequestDataBinder binder = createBinder(request, kriDefinitionsVb);
			binder.bind(request);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	public ModelAndView redirect(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("KriDefinitions");
			ArrayList arrayList = getKriDefinitionsWb().getPageLoadValues();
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
	public ArrayList<KriDefinitionsDetVb> genrateLiist(HttpServletRequest request, KriDefinitionsVb vObjMain){
		ArrayList<KriDefinitionsDetVb> list = new ArrayList<KriDefinitionsDetVb>();
		KriDefinitionsDetVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("htxtoffset"));
		for(int i = 0; i<recordCount; i++){
			vObject = new KriDefinitionsDetVb();
			vObject.setKriId(vObjMain.getId());
			if(ValidationUtil.isValid(request.getParameter("txtDetId"+i)))
				vObject.setId(request.getParameter("txtDetId"+i));
			if(ValidationUtil.isValid(request.getParameter("txtRecordDate"+i)))
				vObject.setRecordDate(request.getParameter("txtRecordDate"+i));
			
			if(ValidationUtil.isValid(request.getParameter("txtAmount"+i)))
				vObject.setAmount(request.getParameter("txtAmount"+i));
			
			if(ValidationUtil.isValid(request.getParameter("txtBenchMark"+i)))
				vObject.setBenchMark(request.getParameter("txtBenchMark"+i));
			
			if(ValidationUtil.isValid(request.getParameter("lstVariable"+i)))
				vObject.setVariableId(request.getParameter("lstVariable"+i));

			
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
			
			if(request.getParameter("lstRecordIndicator"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstRecordIndicator"+i)))
					vObject.setRecordIndicator(Integer.parseInt(request.getParameter("lstRecordIndicator"+i)));
			
			if(request.getParameter("lstStatus"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstStatus"+i)))
					vObject.setKridetailStatus(Integer.parseInt(request.getParameter("lstStatus"+i)));
			list.add(vObject);
		}
		return list;
	}
	
	public ModelAndView lossSubCategory(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		List collTemp = null;
		ArrayList<Object> arrListLocalSub = new ArrayList<Object>();
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("LossSubCategory");
			KriDefinitionsVb kriDefinitionsVb=new KriDefinitionsVb();
			ServletRequestDataBinder binder = createBinder(request, kriDefinitionsVb);
			binder.bind(request);
			collTemp = getKriDefinitionsDao().getSubCategoryByCategory(kriDefinitionsVb.getLossCatgId());
			modelAndView.addObject("ExceptionCode",collTemp);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public KriDefinitionsWb getKriDefinitionsWb() {
		return kriDefinitionsWb;
	}
	public void setKriDefinitionsWb(KriDefinitionsWb kriDefinitionsWb) {
		this.kriDefinitionsWb = kriDefinitionsWb;
	}
}

