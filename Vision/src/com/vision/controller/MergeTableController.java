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
import com.vision.vb.MergeTableVb;
import com.vision.vb.ReviewResultVb;
import com.vision.wb.MergeTableWb;

public class MergeTableController extends MultiActionController{
	private MergeTableWb mergeTableWb;
	List<MergeTableVb> mergeTableList = new ArrayList<MergeTableVb>();
	
	public ModelAndView add(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		try{
			modelAndView = new ModelAndView("MergeTable");
			MergeTableVb mergeTableVb=new MergeTableVb();
			ServletRequestDataBinder binder = createBinder(request, mergeTableVb);
			binder.bind(request);
			mergeTableList = genrateLiist(request, mergeTableVb);
			exceptionCode.setOtherInfo(mergeTableVb);
			ExceptionCode exceptionCode1 = getMergeTableWb().insertRecord(exceptionCode, mergeTableList);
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
		try{
			modelAndView = new ModelAndView("MergeTable");
			MergeTableVb mergeTableVb=new MergeTableVb();
			ServletRequestDataBinder binder = createBinder(request, mergeTableVb);
			binder.bind(request);
			mergeTableList = genrateLiist(request, mergeTableVb);
			exceptionCode.setOtherInfo(mergeTableVb);
			ExceptionCode exceptionCode1 = getMergeTableWb().modifyRecord(exceptionCode, mergeTableList);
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
		try{
			modelAndView = new ModelAndView("MergeTable");
			MergeTableVb mergeTableVb=new MergeTableVb();
			ServletRequestDataBinder binder = createBinder(request, mergeTableVb);
			binder.bind(request);
			mergeTableList = genrateLiist(request, mergeTableVb);
			exceptionCode.setOtherInfo(mergeTableVb);
			ExceptionCode exceptionCode1 = getMergeTableWb().deleteRecord(exceptionCode, mergeTableList);
			exceptionCode1.setActionType("Delete");
			modelAndView.addObject("ExceptionCode", exceptionCode1);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	public ModelAndView bulkReject(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		try{
			
			modelAndView = new ModelAndView("MergeTable");
			MergeTableVb mergeTableVb=new MergeTableVb();
			ServletRequestDataBinder binder = createBinder(request, mergeTableVb);
			binder.bind(request);
			mergeTableList = genrateLiist(request, mergeTableVb);
			ExceptionCode exceptionCode = getMergeTableWb().bulkReject(mergeTableList, mergeTableVb);
			exceptionCode.setActionType("Reject");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView bulkApprove(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("MergeTable");
			MergeTableVb mergeTableVb=new MergeTableVb();
			ServletRequestDataBinder binder = createBinder(request, mergeTableVb);
			binder.bind(request);
			mergeTableList = genrateLiist(request, mergeTableVb);
			ExceptionCode exceptionCode = getMergeTableWb().bulkApprove(mergeTableList, mergeTableVb);
			exceptionCode.setActionType("Approve");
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
			modelAndView = new ModelAndView("MergeTablePop1");
			MergeTableVb mergeTableVb=new MergeTableVb();
			ServletRequestDataBinder binder = createBinder(request, mergeTableVb);
			binder.bind(request);
			List<MergeTableVb> queryList = getMergeTableWb().getQueryPopupResults(mergeTableVb);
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
			modelAndView = new ModelAndView("MergeTable");
			MergeTableVb mergeTableVb=new MergeTableVb();
			ServletRequestDataBinder binder = createBinder(request, mergeTableVb);
			binder.bind(request);
			if(request.getParameter("MainPageInternalStatus")!=null)
				mergeTableVb.setInternalStatus(Integer.parseInt(request.getParameter("MainPageInternalStatus")));
			if(request.getParameter("MainPageCurrentPage") != null){
				if(Integer.parseInt(request.getParameter("MainPageCurrentPage"))!=0)
					mergeTableVb.setCurrentPage(Integer.parseInt(request.getParameter("MainPageCurrentPage")));
			}
			if(request.getParameter("MainPageTotalRows") != null)
				mergeTableVb.setTotalRows(Long.parseLong(request.getParameter("MainPageTotalRows")));			
			ExceptionCode exceptionCode = getMergeTableWb().getQueryResults(mergeTableVb);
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
			modelAndView = new ModelAndView("MergeTable");
			MergeTableVb mergeTableVb=new MergeTableVb();
			ServletRequestDataBinder binder = createBinder(request, mergeTableVb);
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
			MergeTableVb mergeTableVb=new MergeTableVb();
			ServletRequestDataBinder binder = createBinder(request, mergeTableVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getMergeTableWb().reviewRecord(mergeTableVb);
			modelAndView.addObject("arryReviewList", reviewList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView redirect(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("MergeTable");
			ArrayList arrayList = getMergeTableWb().getPageLoadValues();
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
	public List<MergeTableVb> genrateLiist(HttpServletRequest request, MergeTableVb vObjMain){
		List<MergeTableVb> list = new ArrayList<MergeTableVb>();
		MergeTableVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("htxtoffset"));
		for(int i = 0; i<recordCount; i++){
			vObject = new MergeTableVb();
			vObject.setCountry(vObjMain.getCountry());
			vObject.setLeBook(vObjMain.getLeBook());
			vObject.setBsGl(vObjMain.getBsGl());
			if(request.getParameter("lstRecordIndicator"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstRecordIndicator"+i)))
					vObject.setRecordIndicator(Integer.parseInt(request.getParameter("lstRecordIndicator"+i)));

			if(request.getParameter("lstMergeTableStatus"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstMergeTableStatus"+i)))
					vObject.setMergeStatus(Integer.parseInt(request.getParameter("lstMergeTableStatus"+i)));

			if(request.getParameter("txtMergeTableSeq"+i) != null)
				vObject.setSequenceMt(request.getParameter("txtMergeTableSeq"+i));
			
			if(request.getParameter("lstDrCrMapping"+i) != null)
				vObject.setDrCrMapping(request.getParameter("lstDrCrMapping"+i));
			
			if(request.getParameter("txtPlGlStart"+i) != null)
				vObject.setPlGlStart(request.getParameter("txtPlGlStart"+i));
		
			if(request.getParameter("txtPlGlEnd"+i) != null)
				vObject.setPlGlEnd(request.getParameter("txtPlGlEnd"+i));
			
			if(request.getParameter("lstAccrualStatus"+i) != null)
				vObject.setAccrualStatus(Integer.parseInt(request.getParameter("lstAccrualStatus"+i)));
			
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
	public MergeTableWb getMergeTableWb() {
		return mergeTableWb;
	}
	public void setMergeTableWb(MergeTableWb mergeTableWb) {
		this.mergeTableWb = mergeTableWb;
	}

}
