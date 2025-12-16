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
import com.vision.vb.AssetTypeVb;
import com.vision.vb.ReviewResultVb;
import com.vision.wb.AssetTypeWb;


public class AssetTypeController extends MultiActionController {
	private AssetTypeWb assetTypeWb; 
	
	public AssetTypeWb getAssetTypeWb() {
		return assetTypeWb;
	}
	public void setAssetTypeWb(AssetTypeWb assetTypeWb) {
		this.assetTypeWb = assetTypeWb;
	}
	public ModelAndView add(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("AssetType");
			AssetTypeVb assetTypeVb=new AssetTypeVb();
			ServletRequestDataBinder binder = createBinder(request, assetTypeVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getAssetTypeWb().insertRecord(assetTypeVb);
			exceptionCode.setActionType("Add");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView modify(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("AssetType");
			AssetTypeVb assetTypeVb=new AssetTypeVb();
			ServletRequestDataBinder binder = createBinder(request, assetTypeVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getAssetTypeWb().modifyRecord(assetTypeVb);
			exceptionCode.setActionType("Modify");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView delete(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("AssetType");
			AssetTypeVb assetTypeVb=new AssetTypeVb();
			ServletRequestDataBinder binder = createBinder(request, assetTypeVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getAssetTypeWb().deleteRecord(assetTypeVb);
			exceptionCode.setActionType("Delete");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView reject(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("AssetType");
			AssetTypeVb assetTypeVb=new AssetTypeVb();
			ServletRequestDataBinder binder = createBinder(request, assetTypeVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getAssetTypeWb().reject(assetTypeVb);
			exceptionCode.setActionType("Reject");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView approve(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("AssetType");
			AssetTypeVb assetTypeVb=new AssetTypeVb();
			ServletRequestDataBinder binder = createBinder(request, assetTypeVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getAssetTypeWb().approve(assetTypeVb);
			exceptionCode.setActionType("Approve");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView queryPopup(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("AssetTypePop1");
			AssetTypeVb assetTypeVb=new AssetTypeVb();
			ServletRequestDataBinder binder = createBinder(request, assetTypeVb);
			binder.bind(request);
			System.out.println("QueryPopUP");
			List<AssetTypeVb> queryList = getAssetTypeWb().getQueryPopupResults(assetTypeVb);
			int length = queryList.size();
			System.out.println("length:"+length);
			session.setAttribute("QueryPopupResult", ""+length);
			modelAndView.addObject("queryPopupList", queryList);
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
			modelAndView = new ModelAndView("AssetType");
			AssetTypeVb assetTypeVb=new AssetTypeVb();
			ServletRequestDataBinder binder = createBinder(request, assetTypeVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getAssetTypeWb().getQueryResults(assetTypeVb);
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
			modelAndView = new ModelAndView("ReviewPop");
			AssetTypeVb assetTypeVb=new AssetTypeVb();
			ServletRequestDataBinder binder = createBinder(request, assetTypeVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getAssetTypeWb().reviewRecord(assetTypeVb);
			modelAndView.addObject("arryReviewList", reviewList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	public ModelAndView bulkReject(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		List<AssetTypeVb> list = null;
		try{
			modelAndView = new ModelAndView("AssetTypePop1");
			AssetTypeVb assetTypeVb=new AssetTypeVb();
			ServletRequestDataBinder binder = createBinder(request, assetTypeVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getAssetTypeWb().bulkReject(genrateLiist(request), assetTypeVb);
			int length = ((ArrayList)exceptionCode.getOtherInfo()).size();
			if(request.getSession().getAttribute("QueryPopupResult")!=null)
				request.getSession().setAttribute("QueryPopupResult", ""+length);
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView bulkApprove(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		List<AssetTypeVb> list = null;
		try{
			modelAndView = new ModelAndView("AssetTypePop1");
			AssetTypeVb assetTypeVb=new AssetTypeVb();
			ServletRequestDataBinder binder = createBinder(request, assetTypeVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getAssetTypeWb().bulkApprove(genrateLiist(request), assetTypeVb);
			int length = ((ArrayList)exceptionCode.getOtherInfo()).size();
			if(request.getSession().getAttribute("QueryPopupResult")!=null)
				request.getSession().setAttribute("QueryPopupResult", ""+length);			
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public List<AssetTypeVb> genrateLiist(HttpServletRequest request){
		List<AssetTypeVb> list = new ArrayList<AssetTypeVb>();
		AssetTypeVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("txtRecodCount"));
		for(int i = 1; i<recordCount; i++){
			vObject = new AssetTypeVb();
			if(request.getParameter("txtAssetType"+i) != null)
				vObject.setAssettype(request.getParameter("txtAssetType"+i));
			if(request.getParameter("txtGlEnrichId"+i) != null)
				vObject.setGlEnrichId(request.getParameter("txtGlEnrichId"+i));
			if(request.getParameter("htxtRecordIndicator"+i) != null)
				vObject.setRecordIndicator(Integer.parseInt(request.getParameter("htxtRecordIndicator"+i)));
			if(request.getParameter("chk"+i)!=null){
				if("on".equalsIgnoreCase(request.getParameter("chk"+i))){
					vObject.setChecked(true);
				}
			}
			list.add(vObject);
		}
		return list;
	}
	public ModelAndView redirect(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("AssetType");
			ArrayList arrayList = getAssetTypeWb().getPageLoadValues();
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
	public ModelAndView clear(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("AssetType");
			AssetTypeVb assetTypeVb=new AssetTypeVb();
			ServletRequestDataBinder binder = createBinder(request, assetTypeVb);
			binder.bind(request);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
	public ModelAndView loadSelectLang(HttpServletRequest request,HttpServletResponse response) {
		ModelAndView modelAndView = null;
		try{
			AssetTypeVb assetTypeVb=new AssetTypeVb();
			ServletRequestDataBinder binder = createBinder(request, assetTypeVb);
			binder.bind(request);
			modelAndView = new ModelAndView("AssetType");
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}		
	}
}
