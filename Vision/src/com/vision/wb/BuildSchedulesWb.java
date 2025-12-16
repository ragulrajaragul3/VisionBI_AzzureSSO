package com.vision.wb;

import java.io.OutputStream;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.jcraft.jsch.Channel;
import com.jcraft.jsch.ChannelSftp;
import com.jcraft.jsch.JSch;
import com.jcraft.jsch.Session;
import com.jcraft.jsch.UserInfo;
import com.vision.authentication.SessionContextHolder;
import com.vision.dao.AbstractDao;
import com.vision.dao.BuildControlsDao;
import com.vision.dao.BuildControlsStatsDao;
import com.vision.dao.BuildSchedulesDao;
import com.vision.dao.BuildSchedulesDetailsDao;
import com.vision.dao.ProgramsDao;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.DeepCopy;
import com.vision.util.ValidationUtil;
import com.vision.vb.BuildControlsStatsVb;
import com.vision.vb.BuildControlsVb;
import com.vision.vb.BuildSchedulesDetailsVb;
import com.vision.vb.BuildSchedulesVb;
import com.vision.vb.ProgramsVb;
import com.vision.wb.VisionUploadWb.MyUserInfo;

public class BuildSchedulesWb extends AbstractDynaWorkerBean<BuildSchedulesVb> {

	private BuildSchedulesDao buildSchedulesDao; 
	private BuildSchedulesDetailsDao buildSchedulesDetailsDao;
	private ProgramsDao programsDao;
	private VisionUploadWb visionUploadWb; 
	private BuildControlsDao buildControlsDao;
	private BuildControlsStatsDao buildControlsStatsDao;
	private String serverType;
	private String hostName;
	private char prompt;
    private String userName;
    private String password;
    private boolean securedFtp;
    private String knownHostsFileName;
    private String processDir;
	
	@Override
	protected AbstractDao<BuildSchedulesVb> getScreenDao() {
		return buildSchedulesDao;
	}

	@Override
	protected void setAtNtValues(BuildSchedulesVb object) {
		object.setBuildScheduleStatusAt(206);
		object.setRecurringFrequencyAt(213);
	}

	@Override
	protected void setVerifReqDeleteType(BuildSchedulesVb object) {
		object.setVerificationRequired(false);
	}
	public ArrayList getPageLoadValues(BuildSchedulesVb lBuildSchedulesVb){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(206);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(213);
			arrListLocal.add(collTemp);
			setVerifReqDeleteType(lBuildSchedulesVb);
			ExceptionCode exception = getQueryResults(lBuildSchedulesVb);
			arrListLocal.add(exception);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(211);
			arrListLocal.add(collTemp);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	@Override
	public ExceptionCode getQueryResults(BuildSchedulesVb vObject){
		int intStatus = 1;
		setVerifReqDeleteType(vObject);
		List<BuildSchedulesVb> collTemp = getBuildSchedulesDao().getQueryResults(vObject,intStatus);
		String cronStatusFromDB = getVisionVariableValue("VISION_BUILD_CRON");
		if(cronStatusFromDB == null || cronStatusFromDB.isEmpty()){
			cronStatusFromDB = "Stopped";
		}
		if(!("STOPPED".equalsIgnoreCase(cronStatusFromDB) || "Stopping".equalsIgnoreCase(cronStatusFromDB))){
			if(getBuildSchedulesDao().getLastFetchIntervel() > 2){
				cronStatusFromDB = "<font color='#5F04B4'><b>Not Responding</b></font>";
		    }
		    else{
		    	cronStatusFromDB = "<font color='green'><b>Running</b></font>";
		    }
		}else if("STOPPED".equalsIgnoreCase(cronStatusFromDB)){
			cronStatusFromDB = "<font color='red'><b>Stopped</b></font>";	
		}else if("Stopping".equalsIgnoreCase(cronStatusFromDB)){
			cronStatusFromDB = "<font color='#FF8000'><b>Stopping</b></font>";
		}
		String dbDateTime = getBuildSchedulesDetailsDao().getSystemDate();
		dbDateTime = dbDateTime.replace('/', '-');
		vObject.setDbDateTime(dbDateTime);
		vObject.setCronStatus(cronStatusFromDB);
		//setLogInformation(collTemp);
		ExceptionCode exceptionCode = CommonUtils.getResultObject(getBuildSchedulesDao().getServiceName(), Constants.SUCCESSFUL_OPERATION, "Query", "");
		exceptionCode.setOtherInfo(vObject);
		exceptionCode.setResponse(collTemp);
		return exceptionCode;
	}
	
	public ExceptionCode getBuildScheduleDetails(BuildSchedulesVb vObject){
		ExceptionCode exceptionCode = null;
		BuildSchedulesVb vObjectTemp;
		vObjectTemp = getBuildSchedulesDao().getQueryResultsForDetails(vObject.getBuildNumber(),vObject.getBuild());
		if(vObjectTemp == null){
			exceptionCode = CommonUtils.getResultObject("Build Schedules", Constants.WE_HAVE_WARNING_DESCRIPTION, "Query", "Build has completed successfully.");
			exceptionCode.setOtherInfo(vObject);
		}else{
			List<BuildSchedulesDetailsVb> collTemp = getBuildSchedulesDetailsDao().getQueryDisplayResults(vObject.getBuildNumber());
			ProgramsVb programsVb = getProgramsDao().getSupportContactDetails(vObjectTemp.getBuild());
			vObjectTemp.setSupportContactNumber(programsVb.getSupportContactMobile());
			exceptionCode = CommonUtils.getResultObject(getBuildSchedulesDao().getServiceName(), Constants.SUCCESSFUL_OPERATION, "Query", "");
			vObjectTemp.setBuildSchedulesDetails(collTemp);
			exceptionCode.setOtherInfo(vObjectTemp);
		}
		return exceptionCode;
	}
	
	public ExceptionCode insertBuildSchedules(BuildSchedulesVb pBuildSchedulesVb, List<BuildControlsVb> pBuildControls,
			String operation){
		
		ExceptionCode exceptionCode  = null;
		try
		{
			ProgramsVb lProgramsVb = getProgramsDao().getSupportContactDetails(pBuildSchedulesVb.getBuild());
			if(lProgramsVb != null){
				pBuildSchedulesVb.setSupportContact(lProgramsVb.getSupportContactMail());
				pBuildSchedulesVb.setSupportContactNumber(lProgramsVb.getSupportContactMobile());
				pBuildSchedulesVb.setNotify(lProgramsVb.getNotify());
			}
			ArrayList<BuildSchedulesDetailsVb> listBSDetails = new ArrayList<BuildSchedulesDetailsVb>();
			ArrayList<SubbuildNumberStore> pSubbuildNumbersList = new ArrayList<SubbuildNumberStore>();
			
			pBuildSchedulesVb.setBuildScheduleStatusAt(206);
			pBuildSchedulesVb.setRecurringFrequencyAt(213);
			parseRequest(pBuildControls, listBSDetails, pSubbuildNumbersList);
			pBuildSchedulesVb.setParallelProcsCount(pSubbuildNumbersList.size());
			pBuildSchedulesVb.setBuildSchedulesDetails(listBSDetails);
			//Expand Sub builds If Country is ZZ and LE Book is 99
			expandBuildSchedulesDeailsForCountryLeBook(pBuildSchedulesVb);
			//Code for Build Schedules Full Build.
			for (BuildControlsVb buildControlsVb: pBuildControls) {
				if("ZZ".equalsIgnoreCase(pBuildSchedulesVb.getCountry()) && "99".equalsIgnoreCase(pBuildSchedulesVb.getLeBook())){
					 if("Y".equalsIgnoreCase(buildControlsVb.getFullBuild()) && "Y".equalsIgnoreCase(buildControlsVb.getExpandFlag())){
						List<BuildControlsStatsVb> collTemp = null;
						BuildControlsStatsVb buildStatsVb = new BuildControlsStatsVb();
						String yrValue = getCommonDao().findVisionVariableValue("CURRENT_YEAR");
						buildStatsVb.setYear(yrValue);
						buildStatsVb.setDataSource("A");
						buildStatsVb.setBuildModule(buildControlsVb.getBuildModule());
						buildStatsVb.setLastBuildDate("01-01-1900 00:00:00");
						collTemp = getBuildControlsStatsDao().getQueryResultsForBuild(buildStatsVb);
						if(collTemp != null && collTemp.size() != 0){
							getBuildControlsStatsDao().doUpdateApprForAll(buildStatsVb);
						}
					 }else if("Y".equalsIgnoreCase(buildControlsVb.getFullBuild()) && "N".equalsIgnoreCase(buildControlsVb.getExpandFlag())){
						 List<BuildControlsStatsVb> collTemp = null;
						 BuildControlsStatsVb buildStatsVb = new BuildControlsStatsVb();
						 String yrValue = getCommonDao().findVisionVariableValue("CURRENT_YEAR");
						 buildStatsVb.setYear(yrValue);
						 buildStatsVb.setDataSource("A");
						 buildStatsVb.setBuildModule(buildControlsVb.getBuildModule());
						 buildStatsVb.setCountry(buildControlsVb.getCountry());
						 buildStatsVb.setLeBook(buildControlsVb.getLeBook());
						 buildStatsVb.setLastBuildDate("01-01-1900 00:00:00");
						 collTemp = getBuildControlsStatsDao().getQueryResultsForReview(buildStatsVb, 0);
						 if(collTemp != null && collTemp.size() != 0){
							 getBuildControlsStatsDao().doUpdateApprRecord(buildStatsVb);
						 }
					 }
				}else{
					if("Y".equalsIgnoreCase(buildControlsVb.getFullBuild()) && "N".equalsIgnoreCase(buildControlsVb.getExpandFlag())){
						List<BuildControlsStatsVb> collTemp = null;
						BuildControlsStatsVb buildStatsVb = new BuildControlsStatsVb();
						String yrValue = getCommonDao().findVisionVariableValue("CURRENT_YEAR");
						buildStatsVb.setYear(yrValue);
						buildStatsVb.setDataSource("A");
						buildStatsVb.setBuildModule(buildControlsVb.getBuildModule());
						buildStatsVb.setCountry(buildControlsVb.getCountry());
						buildStatsVb.setLeBook(buildControlsVb.getLeBook());
						buildStatsVb.setLastBuildDate("01-01-1900 00:00:00");
						collTemp = getBuildControlsStatsDao().getQueryResultsForReview(buildStatsVb, 0);
						if(collTemp != null && collTemp.size() != 0){
							getBuildControlsStatsDao().doUpdateApprRecord(buildStatsVb);
						}						
					}
				}
			}
			if("Add".equalsIgnoreCase(operation)){
				pBuildSchedulesVb.setBuildScheduleStatus("P");
				exceptionCode = getBuildSchedulesDao().doInsertApprRecord(pBuildSchedulesVb);
			}else{
				exceptionCode = getBuildSchedulesDao().doUpdateApprRecord(pBuildSchedulesVb);
			}
			exceptionCode.setResponse(pBuildControls);
			exceptionCode.setOtherInfo(pBuildSchedulesVb);
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Insert Exception " + rex.getCode().getErrorMsg());
			exceptionCode = rex.getCode();
			exceptionCode.setResponse(pBuildControls);
			exceptionCode.setOtherInfo(pBuildSchedulesVb);
			return exceptionCode;
		}
	}
	public ExceptionCode reInitiate(ExceptionCode pExceptionCode, List<BuildSchedulesVb> pBuildSchedules){
		ExceptionCode exceptionCode  = null;
		BuildSchedulesVb pBuildSchedulesVb = (BuildSchedulesVb) pExceptionCode.getOtherInfo();
		try
		{
			exceptionCode = getBuildSchedulesDao().reInitiate(pBuildSchedules);
			exceptionCode.setResponse(pBuildSchedules);
			exceptionCode.setOtherInfo(pBuildSchedulesVb);
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Insert Exception " + rex.getCode().getErrorMsg());
			exceptionCode = rex.getCode();
			exceptionCode.setResponse(pBuildSchedules);
			exceptionCode.setOtherInfo(pBuildSchedulesVb);
			return exceptionCode;
		}
	}
	
	private void parseRequest(List<BuildControlsVb> pBuildControls, ArrayList<BuildSchedulesDetailsVb> listBSDetails,
					ArrayList<SubbuildNumberStore> pSubbuildNumbersList){
		BuildSchedulesDetailsVb vObjectBsd = null;
		for (BuildControlsVb buildControlsVb: pBuildControls) {
			vObjectBsd = new BuildSchedulesDetailsVb();
			int level = 1;
			vObjectBsd.setBuildModule(buildControlsVb.getBuildModule());
			if("Y".equalsIgnoreCase(buildControlsVb.getRunIt())) {
				vObjectBsd.setAssociatedBuild(buildControlsVb.getBuild());
				vObjectBsd.setSubBuildNumber(buildControlsVb.getSubBuildNumber());
				vObjectBsd.setExpandFlag(buildControlsVb.getExpandFlag());
				Integer lSubBuildNum = getSubBuildNumber(pSubbuildNumbersList, Integer.parseInt(vObjectBsd.getSubBuildNumber()));
				level = buildControlsVb.getBuildLevel();
				if(level > 1 && !isParentBuildAdded(buildControlsVb.getParent(),listBSDetails, lSubBuildNum) ){
					List<BuildSchedulesDetailsVb> lBuildSchedulesDetails 
						= getParents(buildControlsVb.getParent(), listBSDetails,lSubBuildNum,pSubbuildNumbersList, Integer.parseInt(vObjectBsd.getSubBuildNumber()));
					listBSDetails.addAll(lBuildSchedulesDetails);
				}
				doPutDetails(buildControlsVb,vObjectBsd,""+getBsdSequence(pSubbuildNumbersList, Integer.parseInt(vObjectBsd.getSubBuildNumber())));
				vObjectBsd.setSubBuildNumber(lSubBuildNum+"");
				listBSDetails.add(vObjectBsd);
			}
			if(buildControlsVb.getChildren() != null && !buildControlsVb.getChildren().isEmpty()){
				for(BuildControlsVb childControlsVb :buildControlsVb.getChildren()){
					childControlsVb.setParent(buildControlsVb);
				}
				parseRequest(buildControlsVb.getChildren(), listBSDetails, pSubbuildNumbersList);
			}
		}
	}
	/**
	 * Expands the Build Schedules Details for all countries in Build Controls if the Country is ZZ and LE Book is 99
	 * else assign the parent country and LE Book for the Build Schedules Details.
	 * @param pBuildSchedulesVb 
	 */
	private void expandBuildSchedulesDeailsForCountryLeBook(BuildSchedulesVb pBuildSchedulesVb) {
		if("ZZ".equalsIgnoreCase(pBuildSchedulesVb.getCountry()) && "99".equalsIgnoreCase(pBuildSchedulesVb.getLeBook())){
			ArrayList<SubbuildNumberStore> pSubbuildNumbersList = new ArrayList<SubbuildNumberStore>();
			Map<String,ArrayList<BuildControlsVb>> lBuildControlsMap = new HashMap<String, ArrayList<BuildControlsVb>>();
			ArrayList<BuildSchedulesDetailsVb> lDetails = new ArrayList<BuildSchedulesDetailsVb>();
			DeepCopy<BuildSchedulesDetailsVb> deepCopy = new DeepCopy<BuildSchedulesDetailsVb>();
			for(int loopCount=0;loopCount < pBuildSchedulesVb.getBuildSchedulesDetails().size(); loopCount++){
				BuildSchedulesDetailsVb lDetailsVb = pBuildSchedulesVb.getBuildSchedulesDetails().get(loopCount);
				if("N".equalsIgnoreCase(lDetailsVb.getExpandFlag())){
					BuildSchedulesDetailsVb lTempDetailsVb = deepCopy.copy(lDetailsVb);
					lTempDetailsVb.setSubBuildNumber(""+getSubBuildNumber(pSubbuildNumbersList, Integer.parseInt(lTempDetailsVb.getSubBuildNumber())));
					lTempDetailsVb.setBsdSequence(""+getBsdSequence(pSubbuildNumbersList, Integer.parseInt(lTempDetailsVb.getSubBuildNumber())));
					lTempDetailsVb.setCountry(pBuildSchedulesVb.getCountry());
					lTempDetailsVb.setLeBook(pBuildSchedulesVb.getLeBook());
					lDetails.add(lTempDetailsVb);
				}else{
					if(!isBuildAdded(lDetailsVb, lDetails)){
						ArrayList<BuildControlsVb> arrListControls  = (ArrayList<BuildControlsVb>) getDistinctCountryLeBook(lBuildControlsMap,lDetailsVb.getAssociatedBuild());
						if(arrListControls == null || arrListControls.isEmpty()){
							BuildSchedulesDetailsVb lTempDetailsVb = deepCopy.copy(lDetailsVb);
							lTempDetailsVb.setSubBuildNumber(""+getSubBuildNumber(pSubbuildNumbersList, Integer.parseInt(lTempDetailsVb.getSubBuildNumber())));
							lTempDetailsVb.setBsdSequence(""+getBsdSequence(pSubbuildNumbersList, Integer.parseInt(lTempDetailsVb.getSubBuildNumber())));
							lTempDetailsVb.setCountry(pBuildSchedulesVb.getCountry());
							lTempDetailsVb.setLeBook(pBuildSchedulesVb.getLeBook());
							lDetails.add(lTempDetailsVb);
						}else {
							ArrayList<BuildSchedulesDetailsVb> lChildDetails = getChilds(pBuildSchedulesVb.getBuildSchedulesDetails(), 
										lDetailsVb.getBuildModule(),loopCount+1);
							for(BuildControlsVb lBuildControlsVb : arrListControls){
								BuildSchedulesDetailsVb lTempDetailsVb = deepCopy.copy(lDetailsVb);
								lTempDetailsVb.setSubBuildNumber(""+getSubBuildNumber(pSubbuildNumbersList, Integer.parseInt(lTempDetailsVb.getSubBuildNumber())));
								lTempDetailsVb.setBsdSequence(""+getBsdSequence(pSubbuildNumbersList, Integer.parseInt(lTempDetailsVb.getSubBuildNumber())));
								lTempDetailsVb.setCountry(lBuildControlsVb.getCountry());
								lTempDetailsVb.setLeBook(lBuildControlsVb.getLeBook());
								lDetails.add(lTempDetailsVb);
								for(BuildSchedulesDetailsVb lBDetailsVb : lChildDetails){
									BuildSchedulesDetailsVb lTempDetailsChildVb = deepCopy.copy(lBDetailsVb);
									lTempDetailsChildVb.setSubBuildNumber(""+getSubBuildNumber(pSubbuildNumbersList, Integer.parseInt(lTempDetailsVb.getSubBuildNumber())));
									lTempDetailsChildVb.setBsdSequence(""+getBsdSequence(pSubbuildNumbersList, Integer.parseInt(lTempDetailsVb.getSubBuildNumber())));
									lTempDetailsChildVb.setCountry(lBuildControlsVb.getCountry());
									lTempDetailsChildVb.setLeBook(lBuildControlsVb.getLeBook());
									lDetails.add(lTempDetailsChildVb);
								}
							}
						}
					}
				}
			}
			pBuildSchedulesVb.getBuildSchedulesDetails().clear();
			pBuildSchedulesVb.getBuildSchedulesDetails().addAll(lDetails);
		}else{
			for(BuildSchedulesDetailsVb lDetailsVb: pBuildSchedulesVb.getBuildSchedulesDetails()){
				lDetailsVb.setCountry(pBuildSchedulesVb.getCountry());
				lDetailsVb.setLeBook(pBuildSchedulesVb.getLeBook());
			}
		}
		
	}
	private ArrayList<BuildControlsVb> getDistinctCountryLeBook(Map<String,ArrayList<BuildControlsVb>> pMapBuildControls, String pBuildName){
		if(pMapBuildControls == null){
			pMapBuildControls = new HashMap<String, ArrayList<BuildControlsVb>>();
		}
		if(pMapBuildControls.containsKey(pBuildName)){
			return pMapBuildControls.get(pBuildName);
		}
		ArrayList<BuildControlsVb> arrListControls  = (ArrayList<BuildControlsVb>) getBuildControlsDao().getDistCountryLeBook(pBuildName);
		pMapBuildControls.put(pBuildName, arrListControls);
		return arrListControls;
	}
	private ArrayList<BuildSchedulesDetailsVb> getChilds(List<BuildSchedulesDetailsVb> pDetails, String pBuild,int pLoopCount){
		ArrayList<BuildSchedulesDetailsVb> lDetails = new ArrayList<BuildSchedulesDetailsVb>();
			if(pLoopCount >= pDetails.size()){
				return lDetails;
			}
			for(int loopCount = pLoopCount; loopCount<pDetails.size(); loopCount++){
				BuildSchedulesDetailsVb lBuildSchedulesDetailsVb = pDetails.get(loopCount);
				if(lBuildSchedulesDetailsVb.getAssociatedBuild().equalsIgnoreCase(pBuild)){
					lDetails.addAll(getChilds(pDetails, lBuildSchedulesDetailsVb.getBuildModule(),loopCount));
				}else if(lBuildSchedulesDetailsVb.getBuildModule().equals(pBuild) && !isBuildAdded(lBuildSchedulesDetailsVb, lDetails)){
					lDetails.add(lBuildSchedulesDetailsVb);
				}else if (!(lBuildSchedulesDetailsVb.getBuildModule().equals(pBuild) && lBuildSchedulesDetailsVb.getAssociatedBuild().equals(pBuild))){
					return lDetails;
				}
			}
		return lDetails;
	}
	private boolean isBuildAdded(BuildSchedulesDetailsVb sourceBuild, List<BuildSchedulesDetailsVb> lBuildSchedulesDetails) {
		for(BuildSchedulesDetailsVb lBuildSchedulesDetailsVb : lBuildSchedulesDetails){
			if(lBuildSchedulesDetailsVb.getAssociatedBuild().equalsIgnoreCase(sourceBuild.getAssociatedBuild()) 
					&& lBuildSchedulesDetailsVb.getBuildModule().equalsIgnoreCase(sourceBuild.getBuildModule())
					&& sourceBuild.getSubBuildNumber().equalsIgnoreCase(lBuildSchedulesDetailsVb.getSubBuildNumber())) return true;
		}
		return false;
	}
	private Integer getSubBuildNumber(ArrayList<SubbuildNumberStore> pSubbuildNumbersList, Integer pSubbuildNumber){
		//Contains values of Actual Subbuild Number, Assigned Subbuild Number , BsdSequence
		for(SubbuildNumberStore lSubbildNumberStore: pSubbuildNumbersList){
			if(lSubbildNumberStore.getLActualSubBuildNumber() == pSubbuildNumber){
				return lSubbildNumberStore.getLAssignedSubBuildNumber();
			}
		}
		if(pSubbuildNumbersList.isEmpty()){
			SubbuildNumberStore lSubbildNumberStore = new SubbuildNumberStore();
			lSubbildNumberStore.setLActualSubBuildNumber(pSubbuildNumber);
			lSubbildNumberStore.setLAssignedSubBuildNumber(1);
			pSubbuildNumbersList.add(lSubbildNumberStore);
			return  lSubbildNumberStore.getLAssignedSubBuildNumber();
		}
		SubbuildNumberStore lSubbildNumberStore = new SubbuildNumberStore();
		lSubbildNumberStore.setLActualSubBuildNumber(pSubbuildNumber);
		lSubbildNumberStore.setLAssignedSubBuildNumber(pSubbuildNumbersList.get(pSubbuildNumbersList.size() -1).getLAssignedSubBuildNumber()+1);
		pSubbuildNumbersList.add(lSubbildNumberStore);
		return  lSubbildNumberStore.getLAssignedSubBuildNumber();
	}
	private boolean isParentBuildAdded(BuildControlsVb buildControlsVb, List<BuildSchedulesDetailsVb> lBuildSchedulesDetails, int subBuildNumber) {
		if(buildControlsVb == null){
			return true;
		}
		for(BuildSchedulesDetailsVb lBuildSchedulesDetailsVb : lBuildSchedulesDetails){
			if(lBuildSchedulesDetailsVb.getBuildModule().equalsIgnoreCase(buildControlsVb.getBuildModule())
					&& String.valueOf(subBuildNumber).equalsIgnoreCase(lBuildSchedulesDetailsVb.getSubBuildNumber())) return true;
		}
		return false;
	}
	private ArrayList<BuildSchedulesDetailsVb> getParents(BuildControlsVb pBuildControlsVb, ArrayList<BuildSchedulesDetailsVb> pBuildSchedulesDetails, 
			int subBuildNumber, ArrayList<SubbuildNumberStore> pSubbuildNumbersList, Integer actualSubBuildNumber){
		ArrayList<BuildSchedulesDetailsVb> lBuildSchedulesDetails = new ArrayList<BuildSchedulesDetailsVb>();
		if(!isParentBuildAdded(pBuildControlsVb.getParent(), pBuildSchedulesDetails, subBuildNumber) && pBuildControlsVb.getBuildLevel() >1){
			List<BuildSchedulesDetailsVb> lBuildSchedulesDetailsTmp 
				= getParents(pBuildControlsVb.getParent(), pBuildSchedulesDetails, subBuildNumber, pSubbuildNumbersList,actualSubBuildNumber);
			lBuildSchedulesDetails.addAll(lBuildSchedulesDetailsTmp);
		}
		BuildSchedulesDetailsVb vObjectBsd = new BuildSchedulesDetailsVb();
		vObjectBsd.setBuildModule(pBuildControlsVb.getBuildModule());
		vObjectBsd.setAssociatedBuild(pBuildControlsVb.getBuild());
		vObjectBsd.setSubBuildNumber(subBuildNumber+"");
		Integer bsdSequence = getBsdSequence(pSubbuildNumbersList, actualSubBuildNumber);
		vObjectBsd.setBsdSequence(bsdSequence+"");
		vObjectBsd.setSubmitterId(SessionContextHolder.getContext().getVisionId()+"");
		vObjectBsd.setProgramType(pBuildControlsVb.getProgramType());
		vObjectBsd.setModuleStatus("P");
		vObjectBsd.setRunItAt(207);
		vObjectBsd.setProgramTypeAt(201);
		vObjectBsd.setModuleStatusAt(211);
		vObjectBsd.setRunIt(pBuildControlsVb.getRunIt());
		vObjectBsd.setProgressPercent("0");
		vObjectBsd.setDebugMode(pBuildControlsVb.getDebug());
		vObjectBsd.setStartTime("");
		vObjectBsd.setEndTime("");
		vObjectBsd.setDateLastModified("");
		vObjectBsd.setDateCreation("");
		vObjectBsd.setExpandFlag(pBuildControlsVb.getExpandFlag());
		lBuildSchedulesDetails.add(vObjectBsd);
		return lBuildSchedulesDetails;
	}
	private Integer getBsdSequence(ArrayList<SubbuildNumberStore> pSubbuildNumbersList, Integer pSubbuildNumber){
		//Contains values of Actual Sub-build Number, Assigned Sub-build Number , BsdSequence
		for(SubbuildNumberStore lSubbildNumberStore: pSubbuildNumbersList){
			if(lSubbildNumberStore.getLActualSubBuildNumber() == pSubbuildNumber){
				ArrayList<Integer> lBsdSequenceList = lSubbildNumberStore.getLBsdSequenceList();
				if(lBsdSequenceList.isEmpty()){
					lBsdSequenceList.add(1);
					return lBsdSequenceList.get(0);
				}
				else{
					Integer bsdSequence = lBsdSequenceList.get(lBsdSequenceList.size()-1);
					bsdSequence = bsdSequence+1;
					lBsdSequenceList.add(bsdSequence);
					return bsdSequence;
				}
			}
		}
		return 1;
	}
	private void doPutDetails(BuildControlsVb pBuildControlsVb, BuildSchedulesDetailsVb vObjectBsd, String bsdSequenceCount){

		vObjectBsd.setBsdSequence(bsdSequenceCount);
		vObjectBsd.setSubmitterId(SessionContextHolder.getContext().getVisionId()+"");
		vObjectBsd.setRunItAt(207);
		vObjectBsd.setProgramTypeAt(201);
		vObjectBsd.setProgramType(pBuildControlsVb.getProgramType());
		vObjectBsd.setModuleStatusAt(211);
		vObjectBsd.setModuleStatus("P");
		vObjectBsd.setExpandFlag(pBuildControlsVb.getExpandFlag());
		vObjectBsd.setRunIt(pBuildControlsVb.getRunIt());
		vObjectBsd.setProgressPercent("0");
		vObjectBsd.setDebugMode(pBuildControlsVb.getDebug());
		vObjectBsd.setStartTime("");
		vObjectBsd.setEndTime("");
		vObjectBsd.setDateLastModified("");
		vObjectBsd.setDateCreation("");
	}
	public ExceptionCode terminateBuild(ExceptionCode pExceptionCode, List<BuildSchedulesVb> pBuildSchedules){
		ExceptionCode exceptionCode  = null;
		TelnetConnection telnetConnection = null;
		BuildSchedulesVb pBuildSchedulesVb = (BuildSchedulesVb) pExceptionCode.getOtherInfo();
		try
		{
			System.out.println("1 : " + isSecuredFtp());
			setProcessDirFromDB("Terminate");
			if(isSecuredFtp()){
				return terminateSecuredBuild(pExceptionCode,pBuildSchedules);
			}
			List<BuildSchedulesVb> lBuildSchList = new ArrayList<BuildSchedulesVb>(pBuildSchedules);
			String killBuildPath = getVisionVariableValue("JAVA_BUILDCRON_KILLSCRIPT_FILE_PATH");
			processDir = killBuildPath; 
			telnetConnection = new TelnetConnection(hostName, userName, password, processDir, prompt);
			telnetConnection.connect();
			for(BuildSchedulesVb lBuildSchedulesVb : lBuildSchList){
				if(lBuildSchedulesVb.isChecked()){
					telnetConnection.killBuild(lBuildSchedulesVb.getBuildNumber());
				}
			}
			Thread.sleep(5000);
		}catch(Exception rex){
			rex.printStackTrace();
			exceptionCode = CommonUtils.getResultObject("Build Schedules", Constants.SUCCESSFUL_OPERATION, "Kill bild", "");
			exceptionCode.setResponse(pBuildSchedules);
			exceptionCode.setOtherInfo(pBuildSchedulesVb);
			return exceptionCode;
		}finally{
			if(telnetConnection != null && telnetConnection.isConnected()){
				telnetConnection.disconnect();
				telnetConnection = null;
			}
		}
		return getQueryResults(pBuildSchedulesVb);
	}
	private ExceptionCode terminateSecuredBuild(ExceptionCode pExceptionCode, List<BuildSchedulesVb> pBuildSchedules) {
		ExceptionCode exceptionCode  = null;
		BuildSchedulesVb pBuildSchedulesVb = (BuildSchedulesVb) pExceptionCode.getOtherInfo();
		System.out.println("terminateSecuredBuild");
		try
		{
			Channel channel = null;
			Session session = null;
        	JSch jsch = new JSch();  
        	logger.info(" USERName :: "+getUserName()+" HostName : "+getHostName());
        	System.out.println(" USERName :: "+getUserName()+" HostName : "+getHostName());
			jsch.setKnownHosts( getKnownHostsFileName() );
//			System.out.println("KnownHostsFileName :: : "+getKnownHostsFileName());
//			System.out.println("UserName : "+getUserName()+" HostName : "+getHostName());
			session = jsch.getSession( getUserName(), getHostName() ); 
			{   // "interactive" version   // can selectively update specified known_hosts file    
				// need to implement UserInfo interface
				// MyUserInfo is a swing implementation provided in
				//  examples/Sftp.java in the JSch dist
				session.setPassword( getPassword());
			}
			session.setConfig("StrictHostKeyChecking", "no");
			session.connect();
//			logger.info(" USERName :: "+getUserName()+" HostName : "+getHostName()+" : "+getPassword());
/*			JSch jsch = new JSch();
			logger.info(" USERName :: "+getUserName()+" HostName : "+getHostName());
			System.out.println(" USERName :: "+getUserName()+" HostName : "+getHostName());*/
			//session = jsch.getSession(getUserName(), getHostName(), 22);
			session = jsch.getSession( getUserName(), getHostName() ); 
			java.util.Properties config = new java.util.Properties(); 
//			config.put("StrictHostKeyChecking", "no");
//			session.setConfig(config);
			session.setPassword(getPassword()); 
			session.connect();
			System.out.println("Connection Successfull......................");
			System.out.println("processDir : "+processDir);
			channel = session.openChannel("shell");  
			OutputStream inputstream_for_the_channel = channel.getOutputStream();
			PrintStream commander = new PrintStream(inputstream_for_the_channel, true);
			channel.connect();
			
			commander.println("cd "+processDir);
			// C:\VISION_HOME\EXECS\SENDMESSAGEMSMQ.EXE VISIONJKBQ 1
			List<BuildSchedulesVb> lBuildSchList = new ArrayList<BuildSchedulesVb>(pBuildSchedules);
			for(BuildSchedulesVb lBuildSchedulesVb : lBuildSchList){
				if(lBuildSchedulesVb.isChecked()){
					System.out.println("2 : ");
//					commander.println("killbuild "+lBuildSchedulesVb.getBuildNumber()+";");
					commander.println("SENDMESSAGEMSMQ.EXE VISIONJKBQ "+lBuildSchedulesVb.getBuildNumber());
					
				}
			}
			commander.println("exit");
			commander.close();
			do {Thread.sleep(1000); } while(!channel.isEOF());
			
		}catch(Exception rex){
			rex.printStackTrace();
			exceptionCode = CommonUtils.getResultObject("Build Schedules", Constants.SUCCESSFUL_OPERATION, "Kill bild", "");
			exceptionCode.setResponse(pBuildSchedules);
			exceptionCode.setOtherInfo(pBuildSchedulesVb);
			return exceptionCode;
		}finally{
			
		}
		return getQueryResults(pBuildSchedulesVb);
	}
	private ExceptionCode startSecuredCron(BuildSchedulesVb vObject){
		ExceptionCode exceptionCode  = null;
		Session session = null;
		Channel channel = null;
		try
		{
			JSch jsch = new JSch(); 
			jsch.setKnownHosts( getKnownHostsFileName() );
			session = jsch.getSession( getUserName(), getHostName() ); 
			{   // "interactive" version   // can selectively update specified known_hosts file    
				// need to implement UserInfo interface
				// MyUserInfo is a swing implementation provided in
				//  examples/Sftp.java in the JSch dist
				session.setPassword( getPassword());
			}
			session.setConfig("StrictHostKeyChecking", "no");
			session.connect();
			session = jsch.getSession( getUserName(), getHostName() ); 
			session.setPassword(getPassword()); 
			session.connect();
			System.out.println("Connection Successfull......................");
			System.out.println("processDir : "+processDir);
			channel = session.openChannel("shell");  
			OutputStream inputstream_for_the_channel = channel.getOutputStream();
			PrintStream commander = new PrintStream(inputstream_for_the_channel, true);
			channel.connect();
			commander.println("cd "+processDir);
			commander.println("StartBuildCron.bat");
			commander.println("exit");
			System.out.println("****Exit Cron**** ");
			commander.close();
//			do {Thread.sleep(1000);} while(!channel.isEOF()); 
//			Thread.sleep(1000);
		}catch(Exception rex){
			rex.printStackTrace();
			exceptionCode = CommonUtils.getResultObject("Build Schedules", Constants.ERRONEOUS_OPERATION, "Start Cron", "");
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}finally{
			System.out.println("Finally ");
			if(channel != null && channel.isConnected()){
				channel.disconnect();
				channel = null;
			}
			if(session != null && session.isConnected()){
				session.disconnect();
				session = null;
			}
		}
		System.out.println("End Cron ");
		return getQueryResults(vObject);
	}
	public ExceptionCode startCron(BuildSchedulesVb vObject){
		setProcessDirFromDB("BuildCron");
		ExceptionCode exceptionCode = null;
		TelnetConnection telnetConnection = null;
		if(isSecuredFtp()){
			return startSecuredCron(vObject);
		}else{
			try{
				telnetConnection = new TelnetConnection(hostName, userName, password, processDir, prompt);
				telnetConnection.connect();
				telnetConnection.startCron();
				Thread.sleep(5000);
			}catch(Exception rex){
				rex.printStackTrace();
				exceptionCode = CommonUtils.getResultObject("Build Schedules", Constants.ERRONEOUS_OPERATION, "Start Cron", "");
				exceptionCode.setOtherInfo(vObject);
				return exceptionCode;
			}finally{
				if(telnetConnection != null && telnetConnection.isConnected()){
					telnetConnection.disconnect();
					telnetConnection = null;
				}
			}
		}
		return getQueryResults(vObject);
	}
	private void setProcessDirFromDB(String commandType){
		String uploadLogFilePathFromDB;
		if("BuildCron".equalsIgnoreCase(commandType)){
			uploadLogFilePathFromDB = getVisionVariableValue("JAVA_BUILDCRON_SCRIPTS_PATH");	
		}else{
			uploadLogFilePathFromDB = getVisionVariableValue("JAVA_BUILDCRON_EXECUTABLES_PATH");
		}
    	if(uploadLogFilePathFromDB != null && !uploadLogFilePathFromDB.isEmpty()){
    		processDir = uploadLogFilePathFromDB;
    	}
    }
	public BuildSchedulesDao getBuildSchedulesDao() {
		return buildSchedulesDao;
	}

	public void setBuildSchedulesDao(BuildSchedulesDao buildSchedulesDao) {
		this.buildSchedulesDao = buildSchedulesDao;
	}

	public BuildSchedulesDetailsDao getBuildSchedulesDetailsDao() {
		return buildSchedulesDetailsDao;
	}

	public void setBuildSchedulesDetailsDao(
			BuildSchedulesDetailsDao buildSchedulesDetailsDao) {
		this.buildSchedulesDetailsDao = buildSchedulesDetailsDao;
	}

	public ProgramsDao getProgramsDao() {
		return programsDao;
	}

	public void setProgramsDao(ProgramsDao programsDao) {
		this.programsDao = programsDao;
	}

	public VisionUploadWb getVisionUploadWb() {
		return visionUploadWb;
	}

	public void setVisionUploadWb(VisionUploadWb visionUploadWb) {
		this.visionUploadWb = visionUploadWb;
	}

	public BuildControlsDao getBuildControlsDao() {
		return buildControlsDao;
	}

	public void setBuildControlsDao(BuildControlsDao buildControlsDao) {
		this.buildControlsDao = buildControlsDao;
	}

	public String getServerType() {
		return serverType;
	}

	public void setServerType(String serverType) {
		this.serverType = serverType;
	}

	public String getHostName() {
		return hostName;
	}

	public void setHostName(String hostName) {
		this.hostName = hostName;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = ValidationUtil.passwordDecrypt(password);
	}

	public boolean isSecuredFtp() {
		return securedFtp;
	}

	public void setSecuredFtp(boolean securedFtp) {
		this.securedFtp = securedFtp;
	}

	public String getKnownHostsFileName() {
		return knownHostsFileName;
	}

	public void setKnownHostsFileName(String knownHostsFileName) {
		this.knownHostsFileName = knownHostsFileName;
	}

	public String getProcessDir() {
		return processDir;
	}

	public void setProcessDir(String processDir) {
		this.processDir = processDir;
	}
	public BuildControlsStatsDao getBuildControlsStatsDao() {
		return buildControlsStatsDao;
	}

	public void setBuildControlsStatsDao(BuildControlsStatsDao buildControlsStatsDao) {
		this.buildControlsStatsDao = buildControlsStatsDao;
	}

	public char getPrompt() {
		return prompt;
	}

	public void setPrompt(char prompt) {
		this.prompt = prompt;
	}
}
class SubbuildNumberStore{
	private Integer lActualSubBuildNumber =1;
	private Integer lAssignedSubBuildNumber =1;
	private ArrayList<Integer> lBsdSequenceList = new ArrayList<Integer>();
	public Integer getLActualSubBuildNumber() {
		return lActualSubBuildNumber;
	}
	public void setLActualSubBuildNumber(Integer actualSubBuildNumber) {
		lActualSubBuildNumber = actualSubBuildNumber;
	}
	public Integer getLAssignedSubBuildNumber() {
		return lAssignedSubBuildNumber;
	}
	public void setLAssignedSubBuildNumber(Integer assignedSubBuildNumber) {
		lAssignedSubBuildNumber = assignedSubBuildNumber;
	}
	public ArrayList<Integer> getLBsdSequenceList() {
		return lBsdSequenceList;
	}
	public void setLBsdSequenceList(ArrayList<Integer> bsdSequenceList) {
		lBsdSequenceList = bsdSequenceList;
	}
}