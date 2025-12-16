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
import com.vision.vb.PromptIdsVb;
import com.vision.vb.ReportStgVb;
import com.vision.vb.ReportsWriterVb;
import com.vision.vb.WidgetVb;
import com.vision.wb.DashboardWb;
import com.vision.wb.ReportWriterWb;
import com.vision.wb.WidgetWb;

public class WidgetController extends MultiActionController{

	String params="";
	private WidgetWb widgetWb;
	private ReportWriterWb reportWriterWb;

	private DashboardWb dashboardWb;
	
	public WidgetWb getWidgetWb() {
		return widgetWb;
	}
	public void setWidgetWb(WidgetWb widgetWb) {
		this.widgetWb = widgetWb;
	}
	public DashboardWb getDashboardWb() {
		return dashboardWb;
	}
	public void setDashboardWb(DashboardWb dashboardWb) {
		this.dashboardWb = dashboardWb;
	}
	public ReportWriterWb getReportWriterWb() {
		return reportWriterWb;
	}
	public void setReportWriterWb(ReportWriterWb reportWriterWb) {
		this.reportWriterWb = reportWriterWb;
	}
	
	public ModelAndView createWidgetPrompts(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = null;
		try{
			modelAndView = new ModelAndView("WidgetPrompts");
			ReportsWriterVb reportsWriterVb = new ReportsWriterVb();
			ServletRequestDataBinder binder = createBinder(request, reportsWriterVb);
			binder.bind(request);
			exceptionCode = getReportWriterWb().getQueryForPrompts(reportsWriterVb);
			modelAndView.addObject("promptsPageLoadValues", exceptionCode);
			return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView AccountIterations(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("WidgetAccountIteration");
			WidgetVb widgetVb=new WidgetVb();
			ServletRequestDataBinder binder = createBinder(request, widgetVb);
			binder.bind(request);
			List<ReportStgVb> arrayList = getWidgetWb().getWidgetAccountIterations(widgetVb);
			modelAndView.addObject("pageLoadValues", arrayList);
			return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView DepositComposition(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("WidgetDepositComposition");
			WidgetVb widgetVb=new WidgetVb();
			ServletRequestDataBinder binder = createBinder(request, widgetVb);
			binder.bind(request);
			List<ReportStgVb> arrayList = getWidgetWb().getWidgetDepositComposition(widgetVb);
			modelAndView.addObject("pageLoadValues", arrayList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView InvestmentComposition(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("WidgetInvestmentComposition");
			WidgetVb widgetVb=new WidgetVb();
			ServletRequestDataBinder binder = createBinder(request, widgetVb);
			binder.bind(request);
			List<ReportStgVb> arrayList = getWidgetWb().getWidgetInvestmentComposition(widgetVb);
			modelAndView.addObject("pageLoadValues", arrayList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView NonInterestIncome(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("WidgetNonInterestIncome");
			WidgetVb widgetVb=new WidgetVb();
			ServletRequestDataBinder binder = createBinder(request, widgetVb);
			binder.bind(request);
			List<ReportStgVb> arrayList = getWidgetWb().getWidgetNonInterestIncome(widgetVb);
			modelAndView.addObject("pageLoadValues", arrayList);
			return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView DirectExpensesTrendAnalysis(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("WidgetDirectExpensesTrendAnalysis");
			WidgetVb widgetVb=new WidgetVb();
			ServletRequestDataBinder binder = createBinder(request, widgetVb);
			binder.bind(request);
			String chartData =  getWidgetWb().getWidgetDirectExpensesTrendAnalysis(widgetVb);
			modelAndView.addObject("pageLoadValues", chartData);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView RevenueBySBU(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("WidgetRevenueBySBU");
			WidgetVb widgetVb=new WidgetVb();
			ServletRequestDataBinder binder = createBinder(request, widgetVb);
			binder.bind(request);
			String chartData = getWidgetWb().getWidgetRevenueBySBU(widgetVb);
			modelAndView.addObject("pageLoadValues", chartData);
			return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView DepositTrendAnalysis(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("WidgetDepositTrendAnalysis");
			WidgetVb widgetVb=new WidgetVb();
			ServletRequestDataBinder binder = createBinder(request, widgetVb);
			binder.bind(request);
			String chartData =  getWidgetWb().getWidgetDepositTrendAnalysis(widgetVb);
			modelAndView.addObject("pageLoadValues", chartData);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView AssetUnderManagement(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("WidgetAssetUnderManagement");
			WidgetVb widgetVb=new WidgetVb();
			ServletRequestDataBinder binder = createBinder(request, widgetVb);
			binder.bind(request);
			String chartData = getWidgetWb().getWidgetAssetUnderManagement(widgetVb);
			modelAndView.addObject("pageLoadValues", chartData);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView CustomerLiabilityAnalysi(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("WidgetCustomerLiabilityAnalysi");
			WidgetVb widgetVb=new WidgetVb();
			ServletRequestDataBinder binder = createBinder(request, widgetVb);
			binder.bind(request);
			String chartData = getWidgetWb().getWidgetCustomerLiabilityAnalysis(widgetVb);
			modelAndView.addObject("pageLoadValues", chartData);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView EfficiencyRatio(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("WidgetEfficiencyRatio");
			WidgetVb widgetVb=new WidgetVb();
			ServletRequestDataBinder binder = createBinder(request, widgetVb);
			binder.bind(request);
			String chartData = getWidgetWb().getWidgetEfficiencyRatio(widgetVb);
			modelAndView.addObject("pageLoadValues", chartData);
			return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView GrowthRatios(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("WidgetGrowthRatios");
			WidgetVb widgetVb=new WidgetVb();
			ServletRequestDataBinder binder = createBinder(request, widgetVb);
			binder.bind(request);
			String chartData =  getWidgetWb().getWidgetGrowthRatios(widgetVb);
			modelAndView.addObject("pageLoadValues", chartData);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView WaterFallRatio(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("WidgetWaterFallRatio");
			WidgetVb widgetVb=new WidgetVb();
			ServletRequestDataBinder binder = createBinder(request, widgetVb);
			binder.bind(request);
			String chartData = getWidgetWb().getWidgetWaterFallRatio(widgetVb);
			modelAndView.addObject("pageLoadValues", chartData);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView Top5Deals(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("WidgetTop5Deals");
			WidgetVb widgetVb=new WidgetVb();
			ServletRequestDataBinder binder = createBinder(request, widgetVb);
			binder.bind(request);
			String chartData = getWidgetWb().getWidgetTop5Deals(widgetVb);
			modelAndView.addObject("pageLoadValues", chartData);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView RevenueTrendActualVsBudget(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("WidgetRevenueTrendActualVsBudget");
			WidgetVb widgetVb=new WidgetVb();
			ServletRequestDataBinder binder = createBinder(request, widgetVb);
			binder.bind(request);
			String chartData = getWidgetWb().getWidgetRevenueTrendAnalysisActualVsBudget(widgetVb);
			modelAndView.addObject("pageLoadValues", chartData);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView RevenueVsExpenseTrendAnalysis(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("WidgetRevenueVsExpenseTrendAnalysis");
			WidgetVb widgetVb=new WidgetVb();
			ServletRequestDataBinder binder = createBinder(request, widgetVb);
			binder.bind(request);
			String chartData = getWidgetWb().getWidgetRevenueVsExpenseTrendAnalysis(widgetVb);
			modelAndView.addObject("pageLoadValues", chartData);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView AssetLiabilityDistribution(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("WidgetAssetLiabilityDistribution");
			WidgetVb widgetVb=new WidgetVb();
			ServletRequestDataBinder binder = createBinder(request, widgetVb);
			binder.bind(request);
			List<ReportStgVb> arrayList = getWidgetWb().getWidgetAssetLiabilityDistribution(widgetVb);
			modelAndView.addObject("pageLoadValues", arrayList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView IntExpAnalysis(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("WidgetIntExpAnalysis");
			WidgetVb widgetVb=new WidgetVb();
			ServletRequestDataBinder binder = createBinder(request, widgetVb);
			binder.bind(request);
			List<ReportStgVb> arrayList = getWidgetWb().getWidgetExpAnalysis(widgetVb);
			modelAndView.addObject("pageLoadValues", arrayList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView BranchEfficiency(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("WidgetBranchEfficiency");
			WidgetVb widgetVb=new WidgetVb();
			ServletRequestDataBinder binder = createBinder(request, widgetVb);
			binder.bind(request);
			List<ReportStgVb> arrayList = getWidgetWb().getWidgetBranchEfficiency(widgetVb);
			modelAndView.addObject("pageLoadValues", arrayList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView LoanAnalysis(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("WidgetLoanAnalysis");
			WidgetVb widgetVb=new WidgetVb();
			ServletRequestDataBinder binder = createBinder(request, widgetVb);
			binder.bind(request);
			List<ReportStgVb> arrayList = getWidgetWb().getWidgetLoanAnalysis(widgetVb);
			modelAndView.addObject("pageLoadValues", arrayList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView BranchTopBottomPerfomers(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("WidgetBranchTopBottomPerfomers");
			WidgetVb widgetVb=new WidgetVb();
			ServletRequestDataBinder binder = createBinder(request, widgetVb);
			binder.bind(request);
			List<ReportStgVb> arrayList = getWidgetWb().getWidgetBranchTopBottomPerfomers(widgetVb);
			modelAndView.addObject("pageLoadValues", arrayList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView MostExpensiveBranches(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("WidgetMostExpensiveBranches");
			WidgetVb widgetVb=new WidgetVb();
			ServletRequestDataBinder binder = createBinder(request, widgetVb);
			binder.bind(request);
			List<ReportStgVb> arrayList = getWidgetWb().getWidgetMostExpensiveBranches(widgetVb);
			modelAndView.addObject("pageLoadValues", arrayList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView RMTopBottomPerformers(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("WidgetRMTopBottomPerformers");
			WidgetVb widgetVb=new WidgetVb();
			ServletRequestDataBinder binder = createBinder(request, widgetVb);
			binder.bind(request);
			List<ReportStgVb> arrayList = getWidgetWb().getWidgetRMTopBottomPerformers(widgetVb);
			modelAndView.addObject("pageLoadValues", arrayList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView RevenuebyRegionProvince(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("WidgetRevenuebyRegionProvince");
			WidgetVb widgetVb=new WidgetVb();
			ServletRequestDataBinder binder = createBinder(request, widgetVb);
			binder.bind(request);
			String chartData = getWidgetWb().getWidgetRevenuebyRegionProvince(widgetVb);
			modelAndView.addObject("pageLoadValues", chartData);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView Top10Customers(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("WidgetTop10Customers");
			WidgetVb widgetVb=new WidgetVb();
			ServletRequestDataBinder binder = createBinder(request, widgetVb);
			binder.bind(request);
			String chartData = getWidgetWb().getWidgetTop10Customers(widgetVb);
			modelAndView.addObject("pageLoadValues", chartData);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView LoanExposurebySector(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("WidgetLoanExposurebySector");
			WidgetVb widgetVb=new WidgetVb();
			ServletRequestDataBinder binder = createBinder(request, widgetVb);
			binder.bind(request);
			String chartData = getWidgetWb().getWidgetLoanExposurebySector(widgetVb);
			modelAndView.addObject("pageLoadValues", chartData);
			return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView ProfitPyramid(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("WidgetProfitPyramid");
			WidgetVb widgetVb=new WidgetVb();
			ServletRequestDataBinder binder = createBinder(request, widgetVb);
			binder.bind(request);
			String chartData = getWidgetWb().getWidgetProfitPyramid(widgetVb);
			modelAndView.addObject("pageLoadValues", chartData);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView TotalRevenuActualVsBudget(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("WidgetTotalRevenuActualVsBudget");
			WidgetVb widgetVb=new WidgetVb();
			ServletRequestDataBinder binder = createBinder(request, widgetVb);
			binder.bind(request);
			String chartData = getWidgetWb().getWidgetTotalRevenuActualVsBudget(widgetVb);
			modelAndView.addObject("pageLoadValues", chartData);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView CapitalAdequacyRatios(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("WidgetCapitalAdequacyRatios");
			WidgetVb widgetVb=new WidgetVb();
			ServletRequestDataBinder binder = createBinder(request, widgetVb);
			binder.bind(request);
			String chartData = getWidgetWb().getWidgetCapitalAdequacyRatios(widgetVb);
			modelAndView.addObject("pageLoadValues", chartData);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	public ModelAndView SBUAnalysis(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("WidgetSBUAnalysis");
			WidgetVb widgetVb=new WidgetVb();
			ServletRequestDataBinder binder = createBinder(request, widgetVb);
			binder.bind(request);
			List<ReportStgVb> arrayList = getWidgetWb().getWidgetSBUAnalysis(widgetVb);
			modelAndView.addObject("pageLoadValues", arrayList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView CreditToDepositRatios(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("WidgetCreditToDepositRatios");
			WidgetVb widgetVb=new WidgetVb();
			ServletRequestDataBinder binder = createBinder(request, widgetVb);
			binder.bind(request);
			List<ReportStgVb> arrayList = getWidgetWb().getWidgetCreditToDepositRatios(widgetVb);
			modelAndView.addObject("pageLoadValues", arrayList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView ChannelGrowth(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("WidgetChannelGrowth");
			WidgetVb widgetVb=new WidgetVb();
			ServletRequestDataBinder binder = createBinder(request, widgetVb);
			binder.bind(request);
			List<ReportStgVb> arrayList = getWidgetWb().getWidgetChannelGrowth(widgetVb);
			modelAndView.addObject("pageLoadValues", arrayList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView DepositGrowthRatios(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("WidgetDepositGrowthRatios");
			WidgetVb widgetVb=new WidgetVb();
			ServletRequestDataBinder binder = createBinder(request, widgetVb);
			binder.bind(request);
			List<ReportStgVb> arrayList = getWidgetWb().getWidgetDepositGrowthRatios(widgetVb);
			modelAndView.addObject("pageLoadValues", arrayList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView SnapShotDeposits(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("WidgetSnapShotDeposits");
			WidgetVb widgetVb=new WidgetVb();
			ServletRequestDataBinder binder = createBinder(request, widgetVb);
			binder.bind(request);
			List<ReportStgVb> arrayList = getWidgetWb().getWidgetSnapShotDeposits(widgetVb);
			modelAndView.addObject("pageLoadValues", arrayList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView SnapShotLoans(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("WidgetSnapShotLoans");
			WidgetVb widgetVb=new WidgetVb();
			ServletRequestDataBinder binder = createBinder(request, widgetVb);
			binder.bind(request);
			List<ReportStgVb> arrayList = getWidgetWb().getWidgetSnapShotLoans(widgetVb);
			modelAndView.addObject("pageLoadValues", arrayList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
	/*Drill Down -Widgets*/
	public ModelAndView DrillDownDirectExpensesTrendAnalysis(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("WidgetDrillDownDirectExpensesTrendAnalysis");
			WidgetVb widgetVb=new WidgetVb();
			ServletRequestDataBinder binder = createBinder(request, widgetVb);
			binder.bind(request);
			List<ReportStgVb> arrayList = getWidgetWb().getWidgetDrillDownDirectExpensesTrendAnalysis(widgetVb);
			modelAndView.addObject("pageLoadValues", arrayList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView DrillDownRevenueTrendAnalysisActualVsBudget(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("WidgetDrillDownRevenueTrendAnalysisActualVsBudget");
			WidgetVb widgetVb=new WidgetVb();
			ServletRequestDataBinder binder = createBinder(request, widgetVb);
			binder.bind(request);
			List<ReportStgVb> arrayList = getWidgetWb().getWidgetDrillDownRevenueTrendAnalysisActualVsBudget(widgetVb);
			modelAndView.addObject("pageLoadValues", arrayList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView DrillDownRevenueVsExpenseTrendAnalysis(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("WidgetDrillDownRevenueVsExpenseTrendAnalysis");
			WidgetVb widgetVb=new WidgetVb();
			ServletRequestDataBinder binder = createBinder(request, widgetVb);
			binder.bind(request);
			List<ReportStgVb> arrayList = getWidgetWb().getWidgetDrillDownRevenueVsExpenseTrendAnalysis(widgetVb);
			modelAndView.addObject("pageLoadValues", arrayList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView DrillDownAssetLiabilityDistribution(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("WidgetDrillDownAssetLiabilityDistribution");
			WidgetVb widgetVb=new WidgetVb();
			ServletRequestDataBinder binder = createBinder(request, widgetVb);
			binder.bind(request);
			List<ReportStgVb> arrayList = getWidgetWb().getWidgetDrillDownAssetLiabilityDistribution(widgetVb);
			modelAndView.addObject("pageLoadValues", arrayList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView DrillDownBranchTopBottomPerfomers(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("WidgetDrillDownBranchTopBottomPerfomers");
			WidgetVb widgetVb=new WidgetVb();
			ServletRequestDataBinder binder = createBinder(request, widgetVb);
			binder.bind(request);
			List<ReportStgVb> arrayList = getWidgetWb().getWidgetDrillDownBranchTopBottomPerfomers(widgetVb);
			modelAndView.addObject("pageLoadValues", arrayList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView DrillDownRevenuebyRegionProvince(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("WidgetDrillDownRevenuebyRegionProvince");
			WidgetVb widgetVb=new WidgetVb();
			ServletRequestDataBinder binder = createBinder(request, widgetVb);
			binder.bind(request);
			List<ReportStgVb> chartData = getWidgetWb().getWidgetDrillDownRevenuebyRegionProvince(widgetVb);
			modelAndView.addObject("pageLoadValues", chartData);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView DrillDownTop10Customers(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("WidgetDrillDownTop10Customers");
			WidgetVb widgetVb=new WidgetVb();
			ServletRequestDataBinder binder = createBinder(request, widgetVb);
			binder.bind(request);
			List<ReportStgVb> arrayList = getWidgetWb().getWidgetDrillDownTop10Customers(widgetVb);
			modelAndView.addObject("pageLoadValues", arrayList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView DrillDownIntExpAnalysis(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("WidgetDrillDownIntExpAnalysis");
			WidgetVb widgetVb=new WidgetVb();
			ServletRequestDataBinder binder = createBinder(request, widgetVb);
			binder.bind(request);
			List<ReportStgVb> arrayList = getWidgetWb().getWidgetDrillDownExpAnalysis(widgetVb);
			modelAndView.addObject("pageLoadValues", arrayList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView DrillDownPerformingLoans(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("WidgetDrillDownPerformingLoans");
			WidgetVb widgetVb=new WidgetVb();
			ServletRequestDataBinder binder = createBinder(request, widgetVb);
			binder.bind(request);
			List<ReportStgVb> arrayList = getWidgetWb().getWidgetDrillDownPerformingLoans(widgetVb);
			modelAndView.addObject("pageLoadValues", arrayList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView DrillDownNonInterestIncome(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("WidgetDrillDownNonInterestIncome");
			WidgetVb widgetVb=new WidgetVb();
			ServletRequestDataBinder binder = createBinder(request, widgetVb);
			binder.bind(request);
			List<ReportStgVb> arrayList = getWidgetWb().getWidgetDrillDownNonInterestIncome(widgetVb);
			modelAndView.addObject("pageLoadValues", arrayList);
			return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView DrillDownTop10Deals(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("WidgetDrillDownTop10Deals");
			WidgetVb widgetVb=new WidgetVb();
			ServletRequestDataBinder binder = createBinder(request, widgetVb);
			binder.bind(request);
			List<ReportStgVb> arrayList = getWidgetWb().getWidgetDrillDownTop10Deals(widgetVb);
			modelAndView.addObject("pageLoadValues", arrayList);
			return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView DrillDownRMTopBottomPerformers(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("WidgetDrillDownRMTopBottomPerformers");
			WidgetVb widgetVb=new WidgetVb();
			ServletRequestDataBinder binder = createBinder(request, widgetVb);
			binder.bind(request);
			List<ReportStgVb> arrayList = getWidgetWb().getWidgetDrillDownRMTopBottomPerformers(widgetVb);
			modelAndView.addObject("pageLoadValues", arrayList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView DrillDownBranchEfficiency(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("WidgetDrillDownBranchEfficiency");
			WidgetVb widgetVb=new WidgetVb();
			ServletRequestDataBinder binder = createBinder(request, widgetVb);
			binder.bind(request);
			List<ReportStgVb> arrayList = getWidgetWb().getWidgetDrillDownBranchEfficiency(widgetVb);
			modelAndView.addObject("pageLoadValues", arrayList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView DrillDownDepositComposition(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("WidgetDrillDownDepositComposition");
			WidgetVb widgetVb=new WidgetVb();
			ServletRequestDataBinder binder = createBinder(request, widgetVb);
			binder.bind(request);
			List<ReportStgVb> arrayList = getWidgetWb().getWidgetDrillDownDepositComposition(widgetVb);
			modelAndView.addObject("pageLoadValues", arrayList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView DrillDownDepositTrendAnalysis(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("WidgetDrillDownDepositTrendAnalysis");
			WidgetVb widgetVb=new WidgetVb();
			ServletRequestDataBinder binder = createBinder(request, widgetVb);
			binder.bind(request);
			List<ReportStgVb> arrayList = getWidgetWb().getWidgetDrillDownDepositTrendAnalysis(widgetVb);
			modelAndView.addObject("pageLoadValues", arrayList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView DrillDownMostExpensiveBranches(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("WidgetDrillDownMostExpensiveBranches");
			WidgetVb widgetVb=new WidgetVb();
			ServletRequestDataBinder binder = createBinder(request, widgetVb);
			binder.bind(request);
			List<ReportStgVb> arrayList = getWidgetWb().getWidgetDrillDownMostExpensiveBranches(widgetVb);
			modelAndView.addObject("pageLoadValues", arrayList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView DrillDownAccountIterations(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("WidgetDrillDownAccountIterations");
			WidgetVb widgetVb=new WidgetVb();
			ServletRequestDataBinder binder = createBinder(request, widgetVb);
			binder.bind(request);
			List<ReportStgVb> arrayList = getWidgetWb().getWidgetDrillDownAccountIterations(widgetVb);
			modelAndView.addObject("pageLoadValues", arrayList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView DrillDownInvestmentcomposition(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("WidgetDrillDownInvestmentcomposition");
			WidgetVb widgetVb=new WidgetVb();
			ServletRequestDataBinder binder = createBinder(request, widgetVb);
			binder.bind(request);
			List<ReportStgVb> arrayList = getWidgetWb().getWidgetDrillDownInvestmentcomposition(widgetVb);
			modelAndView.addObject("pageLoadValues", arrayList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView DrillDownLoanExposurebySector(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("WidgetDrillDownLoanExposurebySector");
			WidgetVb widgetVb=new WidgetVb();
			ServletRequestDataBinder binder = createBinder(request, widgetVb);
			binder.bind(request);
			List<ReportStgVb> arrayList = getWidgetWb().getWidgetDrillDownLoanExposurebySector(widgetVb);
			modelAndView.addObject("pageLoadValues", arrayList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView DrillDownSnapShotLoans(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("WidgetDrillDownSnapShotLoans");
			WidgetVb widgetVb=new WidgetVb();
			ServletRequestDataBinder binder = createBinder(request, widgetVb);
			binder.bind(request);
			List<ReportStgVb> arrayList = getWidgetWb().getWidgetDrillDownSnapShotLoans(widgetVb);
			modelAndView.addObject("pageLoadValues", arrayList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView DrillDownSnapShotDeposits(HttpServletRequest request,HttpServletResponse response)	{
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("WidgetDrillDownSnapShotDeposits");
			WidgetVb widgetVb=new WidgetVb();
			ServletRequestDataBinder binder = createBinder(request, widgetVb);
			binder.bind(request);
			List<ReportStgVb> arrayList = getWidgetWb().getWidgetDrillDownSnapShotDeposits(widgetVb);
			modelAndView.addObject("pageLoadValues", arrayList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView DrillDownRevenueBySBU(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("WidgetDrillDownRevenueBySBU");
			WidgetVb widgetVb=new WidgetVb();
			ServletRequestDataBinder binder = createBinder(request, widgetVb);
			binder.bind(request);
			List<ReportStgVb> arrayList = getWidgetWb().getWidgetDrillDownRevenueBySBU(widgetVb);
			modelAndView.addObject("pageLoadValues", arrayList);
			return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView DrillDownAssetUnderManagement(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("WidgetDrillDownAssetUnderManagement");
			WidgetVb widgetVb=new WidgetVb();
			ServletRequestDataBinder binder = createBinder(request, widgetVb);
			binder.bind(request);
			List<ReportStgVb> arrayList = getWidgetWb().getWidgetDrillDownAssetUnderManagement(widgetVb);
			modelAndView.addObject("pageLoadValues", arrayList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView DrillDownCustomerLiabilityAnalysis(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("WidgetDrillDownCustomerLiability");
			WidgetVb widgetVb=new WidgetVb();
			ServletRequestDataBinder binder = createBinder(request, widgetVb);
			binder.bind(request);
			List<ReportStgVb> arrayList = getWidgetWb().getWidgetDrillDownCustomerLiabilityAnalysis(widgetVb);
			modelAndView.addObject("pageLoadValues", arrayList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	/*Drill Down -Widgets*/
	private List<WidgetVb> genrateLiist(HttpServletRequest request){
		List<WidgetVb> list = new ArrayList<WidgetVb>();
		WidgetVb vObject;
		int cnt=0;
		for(int i = 1; i<6; i++){
			cnt++;
			vObject = new WidgetVb();
			if(ValidationUtil.isValid(request.getParameter("txtReportId"+i))){
				vObject.setReportId(request.getParameter("txtReportId"+cnt));
				vObject.setSequenceNo(i);
				vObject.setInternalStatus(0);
				vObject.setUserPrefReportStatusNt(1);
				vObject.setUserPrefReportStatus(0);
				vObject.setRecordIndicator(0);
				vObject.setRecordIndicatorNt(7);
				list.add(vObject);
			}
		}
		return list;
	}
	public ModelAndView saveWidgets(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		try{
		  	modelAndView = new ModelAndView("welcome");
		  	WidgetVb widgetVb = new WidgetVb();
			ServletRequestDataBinder binder = createBinder(request, widgetVb);
			binder.bind(request);
			ExceptionCode exceptionCode =getWidgetWb().saveWidgets(genrateLiist(request));
			exceptionCode.setActionType("Save");
			modelAndView.addObject("ExceptionCode", exceptionCode);
			return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
	public void exporToPDF(HttpServletRequest request,HttpServletResponse response){
		try{
			ReportsWriterVb reportsWriterVb = new ReportsWriterVb();
			reportsWriterVb.setScalingFactor("1");
			reportsWriterVb.setReportId(request.getParameter("reportId"));
			reportsWriterVb.setReportTitle(request.getParameter("reportTitle"));
			reportsWriterVb.setOrientation("L");
			String exportString = request.getParameter("stockID");
			String expoString1[] = exportString.split(",");
			ExceptionCode exceptionCodeTemp = getDashboardWb().exportToPdf(expoString1[1],reportsWriterVb,new ArrayList<PromptIdsVb>(0));
			if(exceptionCodeTemp.getErrorCode()==1){
				response.setStatus(HttpServletResponse.SC_OK);
			}else{
				response.setStatus(5);
			}
			response.getWriter().write(exceptionCodeTemp.getErrorCode());
			response.getWriter().flush();
			response.getWriter().close();
			return;
		}catch (Exception e) {
			return;
		}
	}
	public ModelAndView FundedAssetIncome(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("WidgetFundedAssetIncome");
			WidgetVb widgetVb=new WidgetVb();
			ServletRequestDataBinder binder = createBinder(request, widgetVb);
			binder.bind(request);
			List<ReportStgVb> arrayList = getWidgetWb().getWidgetFundedAssetIncome(widgetVb);
			modelAndView.addObject("pageLoadValues", arrayList);
			return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView NonFundedIncome(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("WidgetNonFundedIncome");
			WidgetVb widgetVb=new WidgetVb();
			ServletRequestDataBinder binder = createBinder(request, widgetVb);
			binder.bind(request);
			List<ReportStgVb> arrayList = getWidgetWb().getWidgetNonFundedIncome(widgetVb);
			modelAndView.addObject("pageLoadValues", arrayList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView DepositBorrowings(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("WidgetDepositBorrowings");
			WidgetVb widgetVb=new WidgetVb();
			ServletRequestDataBinder binder = createBinder(request, widgetVb);
			binder.bind(request);
			List<ReportStgVb> arrayList = getWidgetWb().getWidgetDepositBorrowings(widgetVb);
			modelAndView.addObject("pageLoadValues", arrayList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView Top10Deposit(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("WidgetTop10Deposit");
			WidgetVb widgetVb=new WidgetVb();
			ServletRequestDataBinder binder = createBinder(request, widgetVb);
			binder.bind(request);
			List<ReportStgVb> arrayList = getWidgetWb().getWidgetTop10Deposit(widgetVb);
			modelAndView.addObject("pageLoadValues", arrayList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView TodaysFinMovement(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("WidgetTodaysFinMovement");
			WidgetVb widgetVb=new WidgetVb();
			ServletRequestDataBinder binder = createBinder(request, widgetVb);
			binder.bind(request);
			String chartData = getWidgetWb().getWidgetTodaysFinMovement(widgetVb);
			modelAndView.addObject("pageLoadValues", chartData);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView TodaysDepMovement(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("WidgetTodaysDepMovement");
			WidgetVb widgetVb=new WidgetVb();
			ServletRequestDataBinder binder = createBinder(request, widgetVb);
			binder.bind(request);
			String chartData = getWidgetWb().getWidgetTodaysDepMovement(widgetVb);
			modelAndView.addObject("pageLoadValues", chartData);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public void xlsExportDrillDownWidget(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("WidgetReport");
			WidgetVb widgetVb=new WidgetVb();
			ServletRequestDataBinder binder = createBinder(request, widgetVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getWidgetWb().listDrillDownExportToXls(widgetVb);
			if(exceptionCode.getErrorCode()==1){
				response.setStatus(HttpServletResponse.SC_OK);
			}else{
				response.setStatus(404);
			}
			response.getWriter().write(exceptionCode.getErrorCode());
			response.getWriter().flush();
			response.getWriter().close();
			return;
		}catch (Exception e) {
			return;
		}
	}
	public ModelAndView YtdCostOfFunds(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("WidgetYtdCostOfFunds");
			WidgetVb widgetVb=new WidgetVb();
			ServletRequestDataBinder binder = createBinder(request, widgetVb);
			binder.bind(request);
			List<ReportStgVb> arrayList = getWidgetWb().getWidgetYtdCostOfFunds(widgetVb);
			modelAndView.addObject("pageLoadValues", arrayList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView BranchPerfomance(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("WidgetBranchPerfomance");
			WidgetVb widgetVb=new WidgetVb();
			ServletRequestDataBinder binder = createBinder(request, widgetVb);
			binder.bind(request);
			List<ReportStgVb> arrayList = getWidgetWb().getWidgetBranchPerfomance(widgetVb);
			modelAndView.addObject("pageLoadValues", arrayList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	//Ipe Widget
	public ModelAndView IncomeWiseRevLeakage(HttpServletRequest request,HttpServletResponse response){
		  ModelAndView modelAndView = null;
		  try{
		   modelAndView = new ModelAndView("IncomeWiseRevLeakage");
		   WidgetVb widgetVb=new WidgetVb();
		   ServletRequestDataBinder binder = createBinder(request, widgetVb);
		   binder.bind(request);
		   List<ReportStgVb> arrayList = getWidgetWb().getIncomeWiseRevLeakage(widgetVb);
		   modelAndView.addObject("pageLoadValues", arrayList);
		    return modelAndView;
		  }catch (Exception e) {
		   return modelAndView;
		 }
	}
	
}