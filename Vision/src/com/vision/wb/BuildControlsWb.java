package com.vision.wb;

import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;

import com.vision.dao.AbstractDao;
import com.vision.dao.BuildControlsDao;
import com.vision.vb.BuildControlsVb;

public class BuildControlsWb extends AbstractDynaWorkerBean<BuildControlsVb>{
	private BuildControlsDao buildControlsDao;
	public static Logger logger = Logger.getLogger(BuildControlsWb.class);
	
	public ArrayList getPageLoadValues(){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(210);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(207);
			arrListLocal.add(collTemp);
			collTemp = getCommonDao().findVerificationRequiredAndStaticDelete("ACCOUNT_OFFICERS");
			arrListLocal.add(collTemp);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}

	@Override
	protected AbstractDao<BuildControlsVb> getScreenDao() {
		return buildControlsDao;
	}

	@Override
	protected void setAtNtValues(BuildControlsVb object) {
		object.setRunItAt(207);
		object.setRecordIndicator(7);
		object.setBuildControlsStatusAt(210);
	}

	@Override
	protected void setVerifReqDeleteType(BuildControlsVb object) {
		object.setVerificationRequired(false);
	}

	public BuildControlsDao getBuildControlsDao() {
		return buildControlsDao;
	}

	public void setBuildControlsDao(BuildControlsDao buildControlsDao) {
		this.buildControlsDao = buildControlsDao;
	}
}
