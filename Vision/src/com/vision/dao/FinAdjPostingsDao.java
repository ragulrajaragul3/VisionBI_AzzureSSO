package com.vision.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Vector;

import org.springframework.jdbc.UncategorizedSQLException;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.transaction.annotation.Transactional;


import com.vision.authentication.SessionContextHolder;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.ValidationUtil;
import com.vision.vb.FinAdjHeadersVb;
import com.vision.vb.FinAdjPostingsVb;

public class FinAdjPostingsDao extends AbstractDao<FinAdjPostingsVb> {
	private FinAdjHeadersDao finAdjHeadersDao;
	private FinAdjDetailsDao finAdjDetailsDao;
	public RowMapper getSumOfPendingBalancesMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rst, int rowNum) throws SQLException {
				FinAdjPostingsVb finAdjPostingsVb = new FinAdjPostingsVb();
				finAdjPostingsVb.setProfitLossLcy(rst.getString("PROFIT_LOSS_LCY"));
				finAdjPostingsVb.setEopBalanceFcy(rst.getString("EOP_BALANCE_FCY"));
				finAdjPostingsVb.setEopBalanceLcy(rst.getString("EOP_BALANCE_LCY"));
				finAdjPostingsVb.setAvgBalanceDrLcy(rst.getString("AVG_BALANCE_DR_LCY"));
				finAdjPostingsVb.setAvgBalanceCrLcy(rst.getString("AVG_BALANCE_CR_LCY"));
				finAdjPostingsVb.setFloatingPoolDrLcy(rst.getString("FLOATING_POOL_DR_LCY"));
				finAdjPostingsVb.setFloatingPoolCrLcy(rst.getString("FLOATING_POOL_CR_LCY"));
				finAdjPostingsVb.setCorresPoolDrLcy(rst.getString("CORRES_POOL_DR_LCY"));
				finAdjPostingsVb.setCorresPoolCrLcy(rst.getString("CORRES_POOL_CR_LCY"));
				finAdjPostingsVb.setReserveAssetCostLcy(rst.getString("RESERVE_ASSET_COST_LCY"));
				return finAdjPostingsVb;
			}
		};
		return mapper;
	}
	public RowMapper getPendingPostingForFmsMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rst, int rowNum) throws SQLException {
				FinAdjPostingsVb finAdjPostingsVb = new FinAdjPostingsVb();
				finAdjPostingsVb.setCustomerId(rst.getString("CUSTOMER_ID"));
				finAdjPostingsVb.setCustomerIdMgt(rst.getString("CUSTOMER_ID_MGT"));
				finAdjPostingsVb.setGlEnrichId(rst.getString("GL_ENRICH_ID"));
				finAdjPostingsVb.setContractId(rst.getString("CONTRACT_ID"));
				finAdjPostingsVb.setOfficeAccount(rst.getString("OFFICE_ACCOUNT"));
				finAdjPostingsVb.setBsGl(rst.getString("BS_GL"));
				finAdjPostingsVb.setPlGl(rst.getString("PL_GL"));
				finAdjPostingsVb.setVisionOuc(rst.getString("VISION_OUC"));
				finAdjPostingsVb.setVisionSbuAt(rst.getInt("VISION_SBU_AT"));
				finAdjPostingsVb.setVisionSbu(rst.getString("VISION_SBU"));
				finAdjPostingsVb.setAccountOfficer(rst.getString("ACCOUNT_OFFICER"));
				finAdjPostingsVb.setMisCurrency(rst.getString("MIS_CURRENCY"));
				finAdjPostingsVb.setAccrualStatusNt(rst.getInt("ACCRUAL_STATUS_NT"));
				finAdjPostingsVb.setAccrualStatus(rst.getString("ACCRUAL_STATUS"));
				finAdjPostingsVb.setCreditLine(rst.getString("CREDIT_LINE"));
				finAdjPostingsVb.setCostCenter(rst.getString("COST_CENTER"));
				finAdjPostingsVb.setPoolCode(rst.getString("POOL_CODE"));
				finAdjPostingsVb.setProfitLossLcy(rst.getString("PROFIT_LOSS_LCY"));
				finAdjPostingsVb.setEopBalanceFcy(rst.getString("EOP_BALANCE_FCY"));
				finAdjPostingsVb.setEopBalanceLcy(rst.getString("EOP_BALANCE_LCY"));
				finAdjPostingsVb.setAvgBalanceDrLcy(rst.getString("AVG_BALANCE_DR_LCY"));
				finAdjPostingsVb.setAvgBalanceCrLcy(rst.getString("AVG_BALANCE_CR_LCY"));
				finAdjPostingsVb.setFloatingPoolDrLcy(rst.getString("FLOATING_POOL_DR_LCY"));
				finAdjPostingsVb.setFloatingPoolCrLcy(rst.getString("FLOATING_POOL_CR_LCY"));
				finAdjPostingsVb.setCorresPoolDrLcy(rst.getString("CORRES_POOL_DR_LCY"));
				finAdjPostingsVb.setCorresPoolCrLcy(rst.getString("CORRES_POOL_CR_LCY"));
				finAdjPostingsVb.setReserveAssetCostLcy(rst.getString("RESERVE_ASSET_COST_LCY"));
				return finAdjPostingsVb;
			}
		};
		return mapper;
	}
	public RowMapper getSelectMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rst, int rowNum) throws SQLException {
				FinAdjPostingsVb finAdjPostingsVb = new FinAdjPostingsVb();
					finAdjPostingsVb.setCountry(rst.getString("COUNTRY"));
					finAdjPostingsVb.setLeBook(rst.getString("LE_BOOK"));
					finAdjPostingsVb.setYearMonth(rst.getString("YEAR_MONTH"));
					finAdjPostingsVb.setAdjSourceAt(rst.getInt("ADJ_SOURCE_AT"));
					finAdjPostingsVb.setAdjSource(rst.getString("ADJ_SOURCE"));
					finAdjPostingsVb.setSequenceFm(rst.getString("SEQUENCE_FM"));
					finAdjPostingsVb.setAdjReference(rst.getString("ADJ_REFERENCE"));
					finAdjPostingsVb.setAdjId(rst.getInt("ADJ_ID"));
					finAdjPostingsVb.setSequenceFa(rst.getString("SEQUENCE_FA"));
					if(rst.getString("VALUE_DATE") != null)
						finAdjPostingsVb.setValueDate(rst.getString("VALUE_DATE"));
					else
						finAdjPostingsVb.setValueDate("");
					finAdjPostingsVb.setAssociatedGl(rst.getString("ASSOCIATED_GL"));
					finAdjPostingsVb.setInterestRate(rst.getString("INTEREST_RATE"));
					finAdjPostingsVb.setReversalPosting(rst.getString("REVERSAL_POSTING"));
					finAdjPostingsVb.setCalcPoolRate(rst.getString("CALC_POOL_RATE"));
					finAdjPostingsVb.setCalcPool(rst.getString("CALC_POOL"));
					finAdjPostingsVb.setCustomerId(rst.getString("CUSTOMER_ID"));
					finAdjPostingsVb.setCustomerIdMgt(rst.getString("CUSTOMER_ID_MGT"));
					finAdjPostingsVb.setGlEnrichId(rst.getString("GL_ENRICH_ID"));
					finAdjPostingsVb.setContractId(rst.getString("CONTRACT_ID"));
					finAdjPostingsVb.setOfficeAccount(rst.getString("OFFICE_ACCOUNT"));
					finAdjPostingsVb.setBsGl(rst.getString("BS_GL"));
					finAdjPostingsVb.setPlGl(rst.getString("PL_GL"));
					finAdjPostingsVb.setVisionOuc(rst.getString("VISION_OUC"));
					finAdjPostingsVb.setVisionSbuAt(rst.getInt("VISION_SBU_AT"));
					finAdjPostingsVb.setVisionSbu(rst.getString("VISION_SBU"));
					finAdjPostingsVb.setAccountOfficer(rst.getString("ACCOUNT_OFFICER"));
					finAdjPostingsVb.setCostCenter(rst.getString("COST_CENTER"));
					finAdjPostingsVb.setCurrency(rst.getString("CURRENCY"));
					finAdjPostingsVb.setMisCurrency(rst.getString("MIS_CURRENCY"));
					finAdjPostingsVb.setAccrualStatusNt(rst.getInt("ACCRUAL_STATUS_NT"));
					finAdjPostingsVb.setAccrualStatus(rst.getString("ACCRUAL_STATUS"));
					finAdjPostingsVb.setCreditLine(rst.getString("CREDIT_LINE"));
					finAdjPostingsVb.setPoolCode(rst.getString("POOL_CODE"));
					finAdjPostingsVb.setSourceIdNt(rst.getInt("SOURCE_ID_NT"));
					finAdjPostingsVb.setSourceId(rst.getString("SOURCE_ID"));
					finAdjPostingsVb.setRecordTypeNt(rst.getInt("RECORD_TYPE_NT"));
					finAdjPostingsVb.setRecordType(rst.getString("RECORD_TYPE"));
					finAdjPostingsVb.setOriginalOuc(rst.getString("ORIGINAL_OUC"));
					finAdjPostingsVb.setProfitLossLcy(rst.getString("PROFIT_LOSS_LCY"));
					finAdjPostingsVb.setEopBalanceFcy(rst.getString("EOP_BALANCE_FCY"));
					finAdjPostingsVb.setEopBalanceLcy(rst.getString("EOP_BALANCE_LCY"));
					finAdjPostingsVb.setAvgBalanceDrLcy(rst.getString("AVG_BALANCE_DR_LCY"));
					finAdjPostingsVb.setAvgBalanceCrLcy(rst.getString("AVG_BALANCE_CR_LCY"));
					finAdjPostingsVb.setFloatingPoolDrLcy(rst.getString("FLOATING_POOL_DR_LCY"));
					finAdjPostingsVb.setFloatingPoolCrLcy(rst.getString("FLOATING_POOL_CR_LCY"));
					finAdjPostingsVb.setCorresPoolDrLcy(rst.getString("CORRES_POOL_DR_LCY"));
					finAdjPostingsVb.setCorresPoolCrLcy(rst.getString("CORRES_POOL_CR_LCY"));
					finAdjPostingsVb.setReserveAssetCostLcy(rst.getString("RESERVE_ASSET_COST_LCY"));
					finAdjPostingsVb.setFinancialAttribute1(rst.getString("FINANCIAL_ATTRIBUTE_1"));
					finAdjPostingsVb.setFinancialAttribute2(rst.getString("FINANCIAL_ATTRIBUTE_2"));
					finAdjPostingsVb.setFinancialAttribute3(rst.getString("FINANCIAL_ATTRIBUTE_3"));
					finAdjPostingsVb.setSourceFlag(rst.getString("SOURCE_FLAG"));
					finAdjPostingsVb.setMaker(rst.getLong("MAKER"));
					finAdjPostingsVb.setVerifier(rst.getLong("VERIFIER"));
					finAdjPostingsVb.setInternalStatus(rst.getInt("INTERNAL_STATUS"));
					finAdjPostingsVb.setDateLastModified(rst.getString("DATE_LAST_MODIFIED"));
					finAdjPostingsVb.setDateCreation(rst.getString("DATE_CREATION"));
				return finAdjPostingsVb;
			}
		};
		return mapper;
	}	
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rst, int rowNum) throws SQLException {
				FinAdjPostingsVb finAdjPostingsVb = new FinAdjPostingsVb();
					finAdjPostingsVb.setCountry(rst.getString("COUNTRY"));
					finAdjPostingsVb.setLeBook(rst.getString("LE_BOOK"));
					finAdjPostingsVb.setYearMonth(rst.getString("YEAR_MONTH"));
					finAdjPostingsVb.setAdjSourceAt(rst.getInt("ADJ_SOURCE_AT"));
					finAdjPostingsVb.setAdjSource(rst.getString("ADJ_SOURCE"));
					finAdjPostingsVb.setSequenceFm(rst.getString("SEQUENCE_FM"));
					finAdjPostingsVb.setAdjReference(rst.getString("ADJ_REFERENCE"));
					finAdjPostingsVb.setAdjId(rst.getInt("ADJ_ID"));
					finAdjPostingsVb.setSequenceFa(rst.getString("SEQUENCE_FA"));
					if(rst.getString("VALUE_DATE") != null)
						finAdjPostingsVb.setValueDate(rst.getString("VALUE_DATE"));
					else
						finAdjPostingsVb.setValueDate("");
					finAdjPostingsVb.setAssociatedGl(rst.getString("ASSOCIATED_GL"));
					finAdjPostingsVb.setInterestRate(rst.getString("INTEREST_RATE"));
					finAdjPostingsVb.setReversalPosting(rst.getString("REVERSAL_POSTING"));
					finAdjPostingsVb.setCalcPoolRate(rst.getString("CALC_POOL_RATE"));
					finAdjPostingsVb.setCalcPool(rst.getString("CALC_POOL"));
					finAdjPostingsVb.setCustomerId(rst.getString("CUSTOMER_ID"));
					finAdjPostingsVb.setCustomerIdMgt(rst.getString("CUSTOMER_ID_MGT"));
					finAdjPostingsVb.setGlEnrichId(rst.getString("GL_ENRICH_ID"));
					finAdjPostingsVb.setContractId(rst.getString("CONTRACT_ID"));
					finAdjPostingsVb.setOfficeAccount(rst.getString("OFFICE_ACCOUNT"));
					finAdjPostingsVb.setBsGl(rst.getString("BS_GL"));
					finAdjPostingsVb.setPlGl(rst.getString("PL_GL"));
					finAdjPostingsVb.setVisionOuc(rst.getString("VISION_OUC"));
					finAdjPostingsVb.setVisionSbuAt(rst.getInt("VISION_SBU_AT"));
					finAdjPostingsVb.setVisionSbu(rst.getString("VISION_SBU"));
					finAdjPostingsVb.setAccountOfficer(rst.getString("ACCOUNT_OFFICER"));
					finAdjPostingsVb.setCostCenter(rst.getString("COST_CENTER"));
					finAdjPostingsVb.setCurrency(rst.getString("CURRENCY"));
					finAdjPostingsVb.setMisCurrency(rst.getString("MIS_CURRENCY"));
					finAdjPostingsVb.setAccrualStatusNt(rst.getInt("ACCRUAL_STATUS_NT"));
					finAdjPostingsVb.setAccrualStatus(rst.getString("ACCRUAL_STATUS"));
					finAdjPostingsVb.setCreditLine(rst.getString("CREDIT_LINE"));
					finAdjPostingsVb.setPoolCode(rst.getString("POOL_CODE"));
					finAdjPostingsVb.setSourceIdNt(rst.getInt("SOURCE_ID_NT"));
					finAdjPostingsVb.setSourceId(rst.getString("SOURCE_ID"));
					finAdjPostingsVb.setRecordTypeNt(rst.getInt("RECORD_TYPE_NT"));
					finAdjPostingsVb.setRecordType(rst.getString("RECORD_TYPE"));
					finAdjPostingsVb.setOriginalOuc(rst.getString("ORIGINAL_OUC"));
					finAdjPostingsVb.setProfitLossLcy(rst.getString("PROFIT_LOSS_LCY"));
					finAdjPostingsVb.setEopBalanceFcy(rst.getString("EOP_BALANCE_FCY"));
					finAdjPostingsVb.setEopBalanceLcy(rst.getString("EOP_BALANCE_LCY"));
					finAdjPostingsVb.setAvgBalanceDrLcy(rst.getString("AVG_BALANCE_DR_LCY"));
					finAdjPostingsVb.setAvgBalanceCrLcy(rst.getString("AVG_BALANCE_CR_LCY"));
					finAdjPostingsVb.setFloatingPoolDrLcy(rst.getString("FLOATING_POOL_DR_LCY"));
					finAdjPostingsVb.setFloatingPoolCrLcy(rst.getString("FLOATING_POOL_CR_LCY"));
					finAdjPostingsVb.setCorresPoolDrLcy(rst.getString("CORRES_POOL_DR_LCY"));
					finAdjPostingsVb.setCorresPoolCrLcy(rst.getString("CORRES_POOL_CR_LCY"));
					finAdjPostingsVb.setReserveAssetCostLcy(rst.getString("RESERVE_ASSET_COST_LCY"));
					finAdjPostingsVb.setFinancialAttribute1(rst.getString("FINANCIAL_ATTRIBUTE_1"));
					finAdjPostingsVb.setFinancialAttribute2(rst.getString("FINANCIAL_ATTRIBUTE_2"));
					finAdjPostingsVb.setFinancialAttribute3(rst.getString("FINANCIAL_ATTRIBUTE_3"));
					finAdjPostingsVb.setSourceFlag(rst.getString("SOURCE_FLAG"));
					finAdjPostingsVb.setMaker(rst.getLong("MAKER"));
					finAdjPostingsVb.setVerifier(rst.getLong("VERIFIER"));
					finAdjPostingsVb.setInternalStatus(rst.getInt("INTERNAL_STATUS"));
					finAdjPostingsVb.setDateLastModified(rst.getString("DATE_LAST_MODIFIED"));
					finAdjPostingsVb.setDateCreation(rst.getString("DATE_CREATION"));
					finAdjPostingsVb.setSupplement(rst.getString("SUPLIMENT"));
					finAdjPostingsVb.setAssociatedGlDesc(rst.getString("ASSOCIATED_GL_DESC"));
					finAdjPostingsVb.setCustomerName(rst.getString("CUSTOMER_NAME"));
					finAdjPostingsVb.setCustomerNameMgt(rst.getString("CUSTOMER_ID_MGT_NAME"));
					finAdjPostingsVb.setGlEnrichIdDesc(rst.getString("GL_ENRICH_DESC"));
					finAdjPostingsVb.setBsGlDesc(rst.getString("BS_GL_DESC"));
					finAdjPostingsVb.setPlGlDesc(rst.getString("PL_GL_DESC"));
					finAdjPostingsVb.setVisionOucDesc(rst.getString("VISION_OUC_DESC"));
					finAdjPostingsVb.setAccountOfficerName(rst.getString("AO_DESC"));
					finAdjPostingsVb.setCostCenterDesc(rst.getString("CC_DESC"));
					finAdjPostingsVb.setOriginalOucDesc(rst.getString("ORIGINAL_OUC_DESC"));				

				return finAdjPostingsVb;
			}
		};
		return mapper;
	}
	public RowMapper getMapper1(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rst, int rowNum) throws SQLException {
				FinAdjPostingsVb finAdjPostingsVb = new FinAdjPostingsVb();
					finAdjPostingsVb.setCountry(rst.getString("COUNTRY"));
					finAdjPostingsVb.setLeBook(rst.getString("LE_BOOK"));
					finAdjPostingsVb.setYearMonth(rst.getString("YEAR_MONTH"));
					finAdjPostingsVb.setAdjSourceAt(rst.getInt("ADJ_SOURCE_AT"));
					finAdjPostingsVb.setAdjSource(rst.getString("ADJ_SOURCE"));
					finAdjPostingsVb.setSequenceFm(rst.getString("SEQUENCE_FM"));
					finAdjPostingsVb.setAdjReference(rst.getString("ADJ_REFERENCE"));
					finAdjPostingsVb.setAdjId(rst.getInt("ADJ_ID"));
					finAdjPostingsVb.setSequenceFa(rst.getString("SEQUENCE_FA"));
					if(rst.getString("VALUE_DATE") != null)
						finAdjPostingsVb.setValueDate(rst.getString("VALUE_DATE"));
					else
						finAdjPostingsVb.setValueDate("");
					finAdjPostingsVb.setAssociatedGl(rst.getString("ASSOCIATED_GL"));
					finAdjPostingsVb.setInterestRate(rst.getString("INTEREST_RATE"));
					finAdjPostingsVb.setReversalPosting(rst.getString("REVERSAL_POSTING"));
					finAdjPostingsVb.setCalcPoolRate(rst.getString("CALC_POOL_RATE"));
					finAdjPostingsVb.setCalcPool(rst.getString("CALC_POOL"));
					finAdjPostingsVb.setCustomerId(rst.getString("CUSTOMER_ID"));
					finAdjPostingsVb.setCustomerIdMgt(rst.getString("CUSTOMER_ID_MGT"));
					finAdjPostingsVb.setGlEnrichId(rst.getString("GL_ENRICH_ID"));
					finAdjPostingsVb.setContractId(rst.getString("CONTRACT_ID"));
					finAdjPostingsVb.setOfficeAccount(rst.getString("OFFICE_ACCOUNT"));
					finAdjPostingsVb.setBsGl(rst.getString("BS_GL"));
					finAdjPostingsVb.setPlGl(rst.getString("PL_GL"));
					finAdjPostingsVb.setVisionOuc(rst.getString("VISION_OUC"));
					finAdjPostingsVb.setVisionSbuAt(rst.getInt("VISION_SBU_AT"));
					finAdjPostingsVb.setVisionSbu(rst.getString("VISION_SBU"));
					finAdjPostingsVb.setAccountOfficer(rst.getString("ACCOUNT_OFFICER"));
					finAdjPostingsVb.setCostCenter(rst.getString("COST_CENTER"));
					finAdjPostingsVb.setCurrency(rst.getString("CURRENCY"));
					finAdjPostingsVb.setMisCurrency(rst.getString("MIS_CURRENCY"));
					finAdjPostingsVb.setAccrualStatusNt(rst.getInt("ACCRUAL_STATUS_NT"));
					finAdjPostingsVb.setAccrualStatus(rst.getString("ACCRUAL_STATUS"));
					finAdjPostingsVb.setCreditLine(rst.getString("CREDIT_LINE"));
					finAdjPostingsVb.setPoolCode(rst.getString("POOL_CODE"));
					finAdjPostingsVb.setSourceIdNt(rst.getInt("SOURCE_ID_NT"));
					finAdjPostingsVb.setSourceId(rst.getString("SOURCE_ID"));
					finAdjPostingsVb.setRecordTypeNt(rst.getInt("RECORD_TYPE_NT"));
					finAdjPostingsVb.setRecordType(rst.getString("RECORD_TYPE"));
					finAdjPostingsVb.setOriginalOuc(rst.getString("ORIGINAL_OUC"));
					finAdjPostingsVb.setProfitLossLcy(rst.getString("PROFIT_LOSS_LCY"));
					finAdjPostingsVb.setEopBalanceFcy(rst.getString("EOP_BALANCE_FCY"));
					finAdjPostingsVb.setEopBalanceLcy(rst.getString("EOP_BALANCE_LCY"));
					finAdjPostingsVb.setAvgBalanceDrLcy(rst.getString("AVG_BALANCE_DR_LCY"));
					finAdjPostingsVb.setAvgBalanceCrLcy(rst.getString("AVG_BALANCE_CR_LCY"));
					finAdjPostingsVb.setFloatingPoolDrLcy(rst.getString("FLOATING_POOL_DR_LCY"));
					finAdjPostingsVb.setFloatingPoolCrLcy(rst.getString("FLOATING_POOL_CR_LCY"));
					finAdjPostingsVb.setCorresPoolDrLcy(rst.getString("CORRES_POOL_DR_LCY"));
					finAdjPostingsVb.setCorresPoolCrLcy(rst.getString("CORRES_POOL_CR_LCY"));
					finAdjPostingsVb.setReserveAssetCostLcy(rst.getString("RESERVE_ASSET_COST_LCY"));
					finAdjPostingsVb.setFinancialAttribute1(rst.getString("FINANCIAL_ATTRIBUTE_1"));
					finAdjPostingsVb.setFinancialAttribute2(rst.getString("FINANCIAL_ATTRIBUTE_2"));
					finAdjPostingsVb.setFinancialAttribute3(rst.getString("FINANCIAL_ATTRIBUTE_3"));
					finAdjPostingsVb.setSourceFlag(rst.getString("SOURCE_FLAG"));
					finAdjPostingsVb.setMaker(rst.getLong("MAKER"));
					finAdjPostingsVb.setVerifier(rst.getLong("VERIFIER"));
					finAdjPostingsVb.setInternalStatus(rst.getInt("INTERNAL_STATUS"));
					finAdjPostingsVb.setDateLastModified(rst.getString("DATE_LAST_MODIFIED"));
					finAdjPostingsVb.setDateCreation(rst.getString("DATE_CREATION"));
				return finAdjPostingsVb;
			}
		};
		return mapper;
	}	
	public RowMapper getMapperForPendingPostings(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rst, int rowNum) throws SQLException {
				FinAdjPostingsVb finAdjPostingsVb = new FinAdjPostingsVb();
					finAdjPostingsVb.setCountry(rst.getString("COUNTRY"));
					finAdjPostingsVb.setCustomerId(rst.getString("CUSTOMER_ID"));
					finAdjPostingsVb.setCustomerIdMgt(rst.getString("CUSTOMER_ID_MGT"));
					finAdjPostingsVb.setGlEnrichId(rst.getString("GL_ENRICH_ID"));
					finAdjPostingsVb.setContractId(rst.getString("CONTRACT_ID"));
					finAdjPostingsVb.setOfficeAccount(rst.getString("OFFICE_ACCOUNT"));
					finAdjPostingsVb.setBsGl(rst.getString("BS_GL"));
					finAdjPostingsVb.setPlGl(rst.getString("PL_GL"));
					finAdjPostingsVb.setVisionOuc(rst.getString("VISION_OUC"));
					finAdjPostingsVb.setVisionSbuAt(rst.getInt("VISION_SBU_AT"));
					finAdjPostingsVb.setVisionSbu(rst.getString("VISION_SBU"));
					finAdjPostingsVb.setAccountOfficer(rst.getString("ACCOUNT_OFFICER"));
					finAdjPostingsVb.setMisCurrency(rst.getString("MIS_CURRENCY"));
					finAdjPostingsVb.setAccrualStatusNt(rst.getInt("ACCRUAL_STATUS_NT"));
					finAdjPostingsVb.setAccrualStatus(rst.getString("ACCRUAL_STATUS"));
					finAdjPostingsVb.setCreditLine(rst.getString("CREDIT_LINE"));
					finAdjPostingsVb.setCostCenter(rst.getString("COST_CENTER"));
					finAdjPostingsVb.setPoolCode(rst.getString("POOL_CODE"));
					finAdjPostingsVb.setProfitLossLcy(rst.getString("PROFIT_LOSS_LCY"));
					finAdjPostingsVb.setEopBalanceFcy(rst.getString("EOP_BALANCE_FCY"));
					finAdjPostingsVb.setEopBalanceLcy(rst.getString("EOP_BALANCE_LCY"));
					finAdjPostingsVb.setAvgBalanceDrLcy(rst.getString("AVG_BALANCE_DR_LCY"));
					finAdjPostingsVb.setAvgBalanceCrLcy(rst.getString("AVG_BALANCE_CR_LCY"));
					finAdjPostingsVb.setFloatingPoolDrLcy(rst.getString("FLOATING_POOL_DR_LCY"));
					finAdjPostingsVb.setFloatingPoolCrLcy(rst.getString("FLOATING_POOL_CR_LCY"));
					finAdjPostingsVb.setCorresPoolDrLcy(rst.getString("CORRES_POOL_DR_LCY"));
					finAdjPostingsVb.setCorresPoolCrLcy(rst.getString("CORRES_POOL_CR_LCY"));
					finAdjPostingsVb.setReserveAssetCostLcy(rst.getString("RESERVE_ASSET_COST_LCY"));
					finAdjPostingsVb.setFinancialAttribute1(rst.getString("FINANCIAL_ATTRIBUTE_1"));
					finAdjPostingsVb.setFinancialAttribute2(rst.getString("FINANCIAL_ATTRIBUTE_2"));
					finAdjPostingsVb.setFinancialAttribute3(rst.getString("FINANCIAL_ATTRIBUTE_3"));
				return finAdjPostingsVb;
			}
		};
		return mapper;
	}	
	public RowMapper getRetriveSearchMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rst, int rowNum) throws SQLException {
				FinAdjPostingsVb finAdjPostingsVb = new FinAdjPostingsVb();
					finAdjPostingsVb.setCountry(rst.getString("COUNTRY"));
					finAdjPostingsVb.setLeBook(rst.getString("LE_BOOK"));
					finAdjPostingsVb.setYearMonth(rst.getString("YEAR_MONTH"));
					finAdjPostingsVb.setAdjSourceAt(rst.getInt("ADJ_SOURCE_AT"));
					finAdjPostingsVb.setAdjSource(rst.getString("ADJ_SOURCE"));
					if(rst.getString("SEQUENCE_FM") != null)
						finAdjPostingsVb.setSequenceFm(rst.getString("SEQUENCE_FM"));
					else
						finAdjPostingsVb.setSequenceFm("");					
					finAdjPostingsVb.setAdjReference(rst.getString("ADJ_REFERENCE"));
					finAdjPostingsVb.setAdjId(rst.getInt("ADJ_ID"));
					finAdjPostingsVb.setSequenceFa(rst.getString("SEQUENCE_FA"));
					if(rst.getString("VALUE_DATE") != null)
						finAdjPostingsVb.setValueDate(rst.getString("VALUE_DATE"));
					else
						finAdjPostingsVb.setValueDate("");
					finAdjPostingsVb.setAssociatedGl(rst.getString("ASSOCIATED_GL"));
					finAdjPostingsVb.setInterestRate(rst.getString("INTEREST_RATE"));
					finAdjPostingsVb.setReversalPosting(rst.getString("REVERSAL_POSTING"));
					finAdjPostingsVb.setCalcPoolRate(rst.getString("CALC_POOL_RATE"));
					finAdjPostingsVb.setCalcPool(rst.getString("CALC_POOL"));
					finAdjPostingsVb.setCustomerId(rst.getString("CUSTOMER_ID"));
					finAdjPostingsVb.setCustomerIdMgt(rst.getString("CUSTOMER_ID_MGT"));
					finAdjPostingsVb.setGlEnrichId(rst.getString("GL_ENRICH_ID"));
					finAdjPostingsVb.setContractId(rst.getString("CONTRACT_ID"));
					finAdjPostingsVb.setOfficeAccount(rst.getString("OFFICE_ACCOUNT"));
					finAdjPostingsVb.setBsGl(rst.getString("BS_GL"));
					finAdjPostingsVb.setPlGl(rst.getString("PL_GL"));
					finAdjPostingsVb.setVisionOuc(rst.getString("VISION_OUC"));
					finAdjPostingsVb.setVisionSbuAt(rst.getInt("VISION_SBU_AT"));
					finAdjPostingsVb.setVisionSbu(rst.getString("VISION_SBU"));
					finAdjPostingsVb.setAccountOfficer(rst.getString("ACCOUNT_OFFICER"));
					finAdjPostingsVb.setCostCenter(rst.getString("COST_CENTER"));
					finAdjPostingsVb.setCurrency(rst.getString("CURRENCY"));
					finAdjPostingsVb.setMisCurrency(rst.getString("MIS_CURRENCY"));
					finAdjPostingsVb.setAccrualStatusNt(rst.getInt("ACCRUAL_STATUS_NT"));
					finAdjPostingsVb.setAccrualStatus(rst.getString("ACCRUAL_STATUS"));
					finAdjPostingsVb.setCreditLine(rst.getString("CREDIT_LINE"));
					finAdjPostingsVb.setPoolCode(rst.getString("POOL_CODE"));
					finAdjPostingsVb.setSourceIdNt(rst.getInt("SOURCE_ID_NT"));
					finAdjPostingsVb.setSourceId(rst.getString("SOURCE_ID"));
					finAdjPostingsVb.setRecordTypeNt(rst.getInt("RECORD_TYPE_NT"));
					finAdjPostingsVb.setRecordType(rst.getString("RECORD_TYPE"));
					finAdjPostingsVb.setOriginalOuc(rst.getString("ORIGINAL_OUC"));
					finAdjPostingsVb.setProfitLossLcy(rst.getString("PROFIT_LOSS_LCY"));
					finAdjPostingsVb.setEopBalanceFcy(rst.getString("EOP_BALANCE_FCY"));
					finAdjPostingsVb.setEopBalanceLcy(rst.getString("EOP_BALANCE_LCY"));
					finAdjPostingsVb.setAvgBalanceDrLcy(rst.getString("AVG_BALANCE_DR_LCY"));
					finAdjPostingsVb.setAvgBalanceCrLcy(rst.getString("AVG_BALANCE_CR_LCY"));
					finAdjPostingsVb.setFloatingPoolDrLcy(rst.getString("FLOATING_POOL_DR_LCY"));
					finAdjPostingsVb.setFloatingPoolCrLcy(rst.getString("FLOATING_POOL_CR_LCY"));
					finAdjPostingsVb.setCorresPoolDrLcy(rst.getString("CORRES_POOL_DR_LCY"));
					finAdjPostingsVb.setCorresPoolCrLcy(rst.getString("CORRES_POOL_CR_LCY"));
					finAdjPostingsVb.setReserveAssetCostLcy(rst.getString("RESERVE_ASSET_COST_LCY"));
					finAdjPostingsVb.setFinancialAttribute1(rst.getString("FINANCIAL_ATTRIBUTE_1"));
					finAdjPostingsVb.setFinancialAttribute2(rst.getString("FINANCIAL_ATTRIBUTE_2"));
					finAdjPostingsVb.setFinancialAttribute3(rst.getString("FINANCIAL_ATTRIBUTE_3"));
					finAdjPostingsVb.setSourceFlag(rst.getString("SOURCE_FLAG"));
					finAdjPostingsVb.setMaker(rst.getLong("MAKER"));
					finAdjPostingsVb.setVerifier(rst.getLong("VERIFIER"));
					finAdjPostingsVb.setInternalStatus(rst.getInt("INTERNAL_STATUS"));
					finAdjPostingsVb.setDateLastModified(rst.getString("DATE_LAST_MODIFIED"));
					finAdjPostingsVb.setDateCreation(rst.getString("DATE_CREATION"));
				return finAdjPostingsVb;
			}
		};
		return mapper;
	}
	public List<FinAdjPostingsVb> getQueryResults(FinAdjPostingsVb dObj, int intStatus){
		Vector<Object> params = new Vector<Object>();
		setServiceDefaults();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.COUNTRY, TAppr.LE_BOOK, TAppr.YEAR_MONTH, TAppr.ADJ_SOURCE_AT," +
				"TAppr.ADJ_SOURCE, TAppr.SEQUENCE_FM, TAppr.ADJ_REFERENCE,(SELECT SUPPLEMENT FROM FIN_ADJ_HEADERS FAH WHERE FAH.COUNTRY =TAppr.COUNTRY " +
				"AND FAH.LE_BOOK = TAppr.LE_BOOK AND FAH.YEAR_MONTH = TAppr.YEAR_MONTH AND FAH.ADJ_SOURCE = TAppr.ADJ_SOURCE AND FAH.ADJ_REFERENCE = TAppr.ADJ_REFERENCE) AS SUPLIMENT," +
				"TAppr.ADJ_ID, TAppr.SEQUENCE_FA, Format(TAppr.VALUE_DATE, 'dd-MM-yyyy') VALUE_DATE," +
				"TAppr.ASSOCIATED_GL,(SELECT GL_DESCRIPTION FROM GL_CODES GC WHERE GC.COUNTRY = TAppr.COUNTRY AND GC.LE_BOOK = TAppr.LE_BOOK AND GC.VISION_GL = TAppr.ASSOCIATED_GL) AS ASSOCIATED_GL_DESC, " +
				"TAppr.INTEREST_RATE, TAppr.REVERSAL_POSTING," +
				"TAppr.CALC_POOL_RATE, TAppr.CALC_POOL, TAppr.CUSTOMER_ID, (SELECT CUSTOMER_NAME FROM CUSTOMERS C WHERE C.COUNTRY =TAppr.COUNTRY AND C.LE_BOOK = TAppr.LE_BOOK AND C.CUSTOMER_ID=TAppr.CUSTOMER_ID ) AS CUSTOMER_NAME," +
				"TAppr.CUSTOMER_ID_MGT, (SELECT CUSTOMER_NAME FROM CUSTOMERS C WHERE C.COUNTRY =TAppr.COUNTRY AND C.LE_BOOK = TAppr.LE_BOOK AND C.CUSTOMER_ID=TAppr.CUSTOMER_ID_MGT ) AS CUSTOMER_ID_MGT_NAME , " +
				"TAppr.GL_ENRICH_ID, (SELECT GL_ENRICH_DESCRIPTION FROM GL_ENRICH_IDS GEIDS WHERE TAppr.GL_ENRICH_ID = GEIDS.GL_ENRICH_ID) AS GL_ENRICH_DESC, TAppr.CONTRACT_ID," +
				"TAppr.OFFICE_ACCOUNT, TAppr.BS_GL,(SELECT GL_DESCRIPTION FROM GL_CODES GC WHERE GC.COUNTRY = TAppr.COUNTRY AND GC.LE_BOOK = TAppr.LE_BOOK AND GC.VISION_GL = TAppr.BS_GL) AS BS_GL_DESC," +
				"TAppr.PL_GL, (SELECT GL_DESCRIPTION FROM GL_CODES GC WHERE GC.COUNTRY = TAppr.COUNTRY AND GC.LE_BOOK = TAppr.LE_BOOK AND GC.VISION_GL = TAppr.PL_GL) AS PL_GL_DESC," +
				"TAppr.VISION_OUC,(SELECT OUC_DESCRIPTION FROM OUC_CODES OC WHERE TAppr.VISION_OUC = OC.VISION_OUC) AS VISION_OUC_DESC, TAppr.VISION_SBU_AT, TAppr.VISION_SBU," +
				"TAppr.ACCOUNT_OFFICER, (SELECT AO_NAME FROM ACCOUNT_OFFICERS AO WHERE AO.ACCOUNT_OFFICER=TAppr.ACCOUNT_OFFICER AND AO.COUNTRY = TAppr.COUNTRY AND AO.LE_BOOK= TAppr.LE_BOOK) AS AO_DESC, " +
				"TAppr.COST_CENTER, (SELECT COST_CENTER_DESCRIPTION FROM COST_CENTERS CC WHERE TAppr.COST_CENTER = CC.COST_CENTER " +
				"AND CC.MIS_COUNTRY = TAppr.COUNTRY AND CC.MIS_LE_BOOK= TAppr.LE_BOOK) AS CC_DESC, TAppr.CURRENCY," +
				"TAppr.MIS_CURRENCY, TAppr.ACCRUAL_STATUS_NT, TAppr.ACCRUAL_STATUS," +
				"TAppr.CREDIT_LINE, TAppr.POOL_CODE, TAppr.SOURCE_ID_NT," +
				"TAppr.SOURCE_ID, TAppr.RECORD_TYPE_NT, TAppr.RECORD_TYPE," +
				"TAppr.ORIGINAL_OUC,(SELECT OUC_DESCRIPTION FROM OUC_CODES OC WHERE TAppr.ORIGINAL_OUC = OC.VISION_OUC) AS ORIGINAL_OUC_DESC, " +
				"RTRIM(LTRIM(format(TAppr.PROFIT_LOSS_LCY,'N2'))) as PROFIT_LOSS_LCY , RTRIM(LTRIM(format(TAppr.EOP_BALANCE_FCY,'N2'))) as EOP_BALANCE_FCY ," +
				"RTRIM(LTRIM(format(TAppr.EOP_BALANCE_LCY,'N2'))) as EOP_BALANCE_LCY, RTRIM(LTRIM(format(TAppr.AVG_BALANCE_DR_LCY,'N2'))) as AVG_BALANCE_DR_LCY ," +
				"RTRIM(LTRIM(format(TAppr.AVG_BALANCE_CR_LCY,'N2'))) as AVG_BALANCE_CR_LCY , RTRIM(LTRIM(format(TAppr.FLOATING_POOL_DR_LCY,'N2'))) as FLOATING_POOL_DR_LCY," +
				"RTRIM(LTRIM(format(TAppr.FLOATING_POOL_CR_LCY,'N2'))) as FLOATING_POOL_CR_LCY , RTRIM(LTRIM(format(TAppr.CORRES_POOL_DR_LCY,'N2'))) as CORRES_POOL_DR_LCY ," +
				"RTRIM(LTRIM(format(TAppr.CORRES_POOL_CR_LCY,'N2'))) as CORRES_POOL_CR_LCY , RTRIM(LTRIM(format(TAppr.RESERVE_ASSET_COST_LCY,'N2'))) as RESERVE_ASSET_COST_LCY ," +
				"TAppr.FINANCIAL_ATTRIBUTE_1, TAppr.FINANCIAL_ATTRIBUTE_2," +
				"TAppr.FINANCIAL_ATTRIBUTE_3, TAppr.SOURCE_FLAG," +
				"TAppr.MAKER, TAppr.VERIFIER, TAppr.INTERNAL_STATUS," +
				"Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From FIN_ADJ_POSTINGS TAppr ");

		try
		{
			if (ValidationUtil.isValid(dObj.getCountry()))
			{
				params.addElement(dObj.getCountry());
				CommonUtils.addToQuery("TAppr.COUNTRY = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getLeBook()))
			{
				params.addElement(dObj.getLeBook());
				CommonUtils.addToQuery("TAppr.LE_BOOK = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getYearMonth()))
			{
				params.addElement(dObj.getYearMonth());
				CommonUtils.addToQuery("TAppr.YEAR_MONTH = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getAdjSource()))
			{
				params.addElement("%" + dObj.getAdjSource().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.ADJ_SOURCE) like ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getAdjReference()))
			{
				params.addElement("%" + dObj.getAdjReference().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.ADJ_REFERENCE) like ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getAdjId()))
			{
				params.addElement(dObj.getAdjId());
				CommonUtils.addToQuery("TAppr.ADJ_ID = ?", strBufApprove);
			}

			String orderBy = " Order By COUNTRY, LE_BOOK, YEAR_MONTH, ADJ_SOURCE, ADJ_REFERENCE, ADJ_ID, SEQUENCE_FA";
			return getQueryPopupResults(dObj,new StringBuffer(), strBufApprove, new String(), orderBy, params,getMapper());
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error(((strBufApprove==null)? "strBufApprove is null":strBufApprove.toString()));

			if (params != null)
				for(int i=0 ; i< params.size(); i++)
					logger.error("objParams[" + i + "]" + params.get(i).toString());
			return null;
		}
	}
	public List<FinAdjPostingsVb> getPostingsResultsForSequenceFM(FinAdjPostingsVb dObj, ArrayList arrList){
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.COUNTRY, TAppr.LE_BOOK, TAppr.YEAR_MONTH, TAppr.ADJ_SOURCE_AT," +
				"TAppr.ADJ_SOURCE, TAppr.SEQUENCE_FM, TAppr.ADJ_REFERENCE,(SELECT SUPPLEMENT FROM FIN_ADJ_HEADERS FAH WHERE FAH.COUNTRY =TAppr.COUNTRY " +
				"AND FAH.LE_BOOK = TAppr.LE_BOOK AND FAH.YEAR_MONTH = TAppr.YEAR_MONTH AND FAH.ADJ_SOURCE = TAppr.ADJ_SOURCE AND FAH.ADJ_REFERENCE = TAppr.ADJ_REFERENCE) AS SUPLIMENT," +
				"TAppr.ADJ_ID, TAppr.SEQUENCE_FA, Format(TAppr.VALUE_DATE, 'dd-MM-yyyy') VALUE_DATE," +
				"TAppr.ASSOCIATED_GL,(SELECT GL_DESCRIPTION FROM GL_CODES GC WHERE GC.COUNTRY = TAppr.COUNTRY AND GC.LE_BOOK = TAppr.LE_BOOK AND GC.VISION_GL = TAppr.ASSOCIATED_GL) AS ASSOCIATED_GL_DESC, " +
				"TAppr.INTEREST_RATE, TAppr.REVERSAL_POSTING," +
				"TAppr.CALC_POOL_RATE, TAppr.CALC_POOL, TAppr.CUSTOMER_ID, (SELECT CUSTOMER_NAME FROM CUSTOMERS C WHERE C.COUNTRY =TAppr.COUNTRY AND C.LE_BOOK = TAppr.LE_BOOK AND C.CUSTOMER_ID=TAppr.CUSTOMER_ID ) AS CUSTOMER_NAME," +
				"TAppr.CUSTOMER_ID_MGT, (SELECT CUSTOMER_NAME FROM CUSTOMERS C WHERE C.COUNTRY =TAppr.COUNTRY AND C.LE_BOOK = TAppr.LE_BOOK AND C.CUSTOMER_ID=TAppr.CUSTOMER_ID_MGT ) AS CUSTOMER_ID_MGT_NAME , " +
				"TAppr.GL_ENRICH_ID, (SELECT GL_ENRICH_DESCRIPTION FROM GL_ENRICH_IDS GEIDS WHERE TAppr.GL_ENRICH_ID = GEIDS.GL_ENRICH_ID) AS GL_ENRICH_DESC, TAppr.CONTRACT_ID," +
				"TAppr.OFFICE_ACCOUNT, TAppr.BS_GL,(SELECT GL_DESCRIPTION FROM GL_CODES GC WHERE GC.COUNTRY = TAppr.COUNTRY AND GC.LE_BOOK = TAppr.LE_BOOK AND GC.VISION_GL = TAppr.BS_GL) AS BS_GL_DESC," +
				"TAppr.PL_GL, (SELECT GL_DESCRIPTION FROM GL_CODES GC WHERE GC.COUNTRY = TAppr.COUNTRY AND GC.LE_BOOK = TAppr.LE_BOOK AND GC.VISION_GL = TAppr.PL_GL) AS PL_GL_DESC," +
				"TAppr.VISION_OUC,(SELECT OUC_DESCRIPTION FROM OUC_CODES OC WHERE TAppr.VISION_OUC = OC.VISION_OUC) AS VISION_OUC_DESC, TAppr.VISION_SBU_AT, TAppr.VISION_SBU," +
				"TAppr.ACCOUNT_OFFICER, (SELECT AO_NAME FROM ACCOUNT_OFFICERS AO WHERE AO.ACCOUNT_OFFICER=TAppr.ACCOUNT_OFFICER AND AO.COUNTRY = TAppr.COUNTRY AND AO.LE_BOOK= TAppr.LE_BOOK) AS AO_DESC, " +
				"TAppr.COST_CENTER, (SELECT COST_CENTER_DESCRIPTION FROM COST_CENTERS CC WHERE TAppr.COST_CENTER = CC.COST_CENTER ) AS CC_DESC, TAppr.CURRENCY," +
				"TAppr.MIS_CURRENCY, TAppr.ACCRUAL_STATUS_NT, TAppr.ACCRUAL_STATUS," +
				"TAppr.CREDIT_LINE, TAppr.POOL_CODE, TAppr.SOURCE_ID_NT," +
				"TAppr.SOURCE_ID, TAppr.RECORD_TYPE_NT, TAppr.RECORD_TYPE," +
				"TAppr.ORIGINAL_OUC,(SELECT OUC_DESCRIPTION FROM OUC_CODES OC WHERE TAppr.ORIGINAL_OUC = OC.VISION_OUC) AS ORIGINAL_OUC_DESC, TAppr.PROFIT_LOSS_LCY, TAppr.EOP_BALANCE_FCY," +
				"TAppr.EOP_BALANCE_LCY, TAppr.AVG_BALANCE_DR_LCY," +
				"TAppr.AVG_BALANCE_CR_LCY, TAppr.FLOATING_POOL_DR_LCY," +
				"TAppr.FLOATING_POOL_CR_LCY, TAppr.CORRES_POOL_DR_LCY," +
				"TAppr.CORRES_POOL_CR_LCY, TAppr.RESERVE_ASSET_COST_LCY," +
				"TAppr.FINANCIAL_ATTRIBUTE_1, TAppr.FINANCIAL_ATTRIBUTE_2," +
				"TAppr.FINANCIAL_ATTRIBUTE_3, TAppr.SOURCE_FLAG," +
				"TAppr.MAKER, TAppr.VERIFIER, TAppr.INTERNAL_STATUS," +
				"Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From FIN_ADJ_POSTINGS TAppr, FIN_ADJ_DETAILS FAD " + 
				" Where FAD.COUNTRY= TAppr.COUNTRY AND FAD.LE_BOOK= TAppr.LE_BOOK AND TAppr.YEAR_MONTH = FAD.YEAR_MONTH AND TAppr.ADJ_SOURCE = FAD.ADJ_SOURCE" +
				" AND TAppr.ADJ_REFERENCE = FAD.ADJ_REFERENCE AND TAppr.ADJ_ID = FAD.ADJ_ID AND FAD.FIN_ADJ_DETAILS_STATUS !=40 AND TAppr.COUNTRY = ? AND TAppr.LE_BOOK = ? AND TAppr.YEAR_MONTH = ? ");

		try
		{
			params.addElement(dObj.getCountry());	//[COUNTRY]
			params.addElement(dObj.getLeBook());	//[LE_BOOK]
			params.addElement(new Long(dObj.getYearMonth()));	//[YEAR_MONTH]
			int Ctr = 0;
			if (arrList != null && arrList.size() > 0)
			{
				for (Ctr=0; Ctr<arrList.size(); Ctr++)
				{
					if (Ctr == 0)
					{
						strBufApprove.append("AND TAppr.SEQUENCE_FM IN ( ?");
						params.addElement((Long)arrList.get(Ctr));
					}
					else if (Ctr == (arrList.size()-1))
					{
						strBufApprove.append(", ? )");
						params.addElement((Long)arrList.get(Ctr));
					}
					else
					{
						strBufApprove.append(", ?");
						params.addElement((Long)arrList.get(Ctr));
					}
				}
				if (arrList.size() == 1)
					strBufApprove.append(" )");
			}
			String orderBy = "ORDER BY COUNTRY";
			return getQueryPopupResults(dObj,new StringBuffer(), strBufApprove, new String(), orderBy, params,getMapper());
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error(((strBufApprove==null)? "strBufApprove is null":strBufApprove.toString()));

			if (params != null)
				for(int i=0 ; i< params.size(); i++)
					logger.error("objParams[" + i + "]" + params.get(i).toString());
			return null;
		}
	}
	public List<FinAdjPostingsVb> getPostingsResultsForSequenceFM(FinAdjPostingsVb dObj, String seqenceFM){
		Vector<Object> params = new Vector<Object>();
		dObj.setVerificationRequired(false);
		String strBufApprove = new String("Select TAppr.COUNTRY, TAppr.LE_BOOK, TAppr.YEAR_MONTH, TAppr.ADJ_SOURCE_AT," +
				"TAppr.ADJ_SOURCE, TAppr.SEQUENCE_FM, TAppr.ADJ_REFERENCE,(SELECT SUPPLEMENT FROM FIN_ADJ_HEADERS FAH WHERE FAH.COUNTRY =TAppr.COUNTRY " +
				"AND FAH.LE_BOOK = TAppr.LE_BOOK AND FAH.YEAR_MONTH = TAppr.YEAR_MONTH AND FAH.ADJ_SOURCE = TAppr.ADJ_SOURCE AND FAH.ADJ_REFERENCE = TAppr.ADJ_REFERENCE) AS SUPLIMENT," +
				"TAppr.ADJ_ID, TAppr.SEQUENCE_FA, Format(TAppr.VALUE_DATE, 'dd-MM-yyyy') VALUE_DATE," +
				"TAppr.ASSOCIATED_GL,(SELECT GL_DESCRIPTION FROM GL_CODES GC WHERE GC.COUNTRY = TAppr.COUNTRY AND GC.LE_BOOK = TAppr.LE_BOOK AND GC.VISION_GL = TAppr.ASSOCIATED_GL) AS ASSOCIATED_GL_DESC, " +
				"TAppr.INTEREST_RATE, TAppr.REVERSAL_POSTING," +
				"TAppr.CALC_POOL_RATE, TAppr.CALC_POOL, TAppr.CUSTOMER_ID, (SELECT CUSTOMER_NAME FROM CUSTOMERS C WHERE C.COUNTRY =TAppr.COUNTRY AND C.LE_BOOK = TAppr.LE_BOOK AND C.CUSTOMER_ID=TAppr.CUSTOMER_ID ) AS CUSTOMER_NAME," +
				"TAppr.CUSTOMER_ID_MGT, (SELECT CUSTOMER_NAME FROM CUSTOMERS C WHERE C.COUNTRY =TAppr.COUNTRY AND C.LE_BOOK = TAppr.LE_BOOK AND C.CUSTOMER_ID=TAppr.CUSTOMER_ID_MGT ) AS CUSTOMER_ID_MGT_NAME , " +
				"TAppr.GL_ENRICH_ID, (SELECT GL_ENRICH_DESCRIPTION FROM GL_ENRICH_IDS GEIDS WHERE TAppr.GL_ENRICH_ID = GEIDS.GL_ENRICH_ID) AS GL_ENRICH_DESC, TAppr.CONTRACT_ID," +
				"TAppr.OFFICE_ACCOUNT, TAppr.BS_GL,(SELECT GL_DESCRIPTION FROM GL_CODES GC WHERE GC.COUNTRY = TAppr.COUNTRY AND GC.LE_BOOK = TAppr.LE_BOOK AND GC.VISION_GL = TAppr.BS_GL) AS BS_GL_DESC," +
				"TAppr.PL_GL, (SELECT GL_DESCRIPTION FROM GL_CODES GC WHERE GC.COUNTRY = TAppr.COUNTRY AND GC.LE_BOOK = TAppr.LE_BOOK AND GC.VISION_GL = TAppr.PL_GL) AS PL_GL_DESC," +
				"TAppr.VISION_OUC,(SELECT OUC_DESCRIPTION FROM OUC_CODES OC WHERE TAppr.VISION_OUC = OC.VISION_OUC) AS VISION_OUC_DESC, TAppr.VISION_SBU_AT, TAppr.VISION_SBU," +
				"TAppr.ACCOUNT_OFFICER, (SELECT AO_NAME FROM ACCOUNT_OFFICERS AO WHERE AO.ACCOUNT_OFFICER=TAppr.ACCOUNT_OFFICER AND AO.COUNTRY = TAppr.COUNTRY AND AO.LE_BOOK= TAppr.LE_BOOK) AS AO_DESC, " +
				"TAppr.COST_CENTER, (SELECT COST_CENTER_DESCRIPTION FROM COST_CENTERS CC WHERE TAppr.COST_CENTER = CC.COST_CENTER ) AS CC_DESC, TAppr.CURRENCY," +
				"TAppr.MIS_CURRENCY, TAppr.ACCRUAL_STATUS_NT, TAppr.ACCRUAL_STATUS," +
				"TAppr.CREDIT_LINE, TAppr.POOL_CODE, TAppr.SOURCE_ID_NT," +
				"TAppr.SOURCE_ID, TAppr.RECORD_TYPE_NT, TAppr.RECORD_TYPE," +
				"TAppr.ORIGINAL_OUC,(SELECT OUC_DESCRIPTION FROM OUC_CODES OC WHERE TAppr.ORIGINAL_OUC = OC.VISION_OUC) AS ORIGINAL_OUC_DESC, TAppr.PROFIT_LOSS_LCY, TAppr.EOP_BALANCE_FCY," +
				"TAppr.EOP_BALANCE_LCY, TAppr.AVG_BALANCE_DR_LCY," +
				"TAppr.AVG_BALANCE_CR_LCY, TAppr.FLOATING_POOL_DR_LCY," +
				"TAppr.FLOATING_POOL_CR_LCY, TAppr.CORRES_POOL_DR_LCY," +
				"TAppr.CORRES_POOL_CR_LCY, TAppr.RESERVE_ASSET_COST_LCY," +
				"TAppr.FINANCIAL_ATTRIBUTE_1, TAppr.FINANCIAL_ATTRIBUTE_2," +
				"TAppr.FINANCIAL_ATTRIBUTE_3, TAppr.SOURCE_FLAG," +
				"TAppr.MAKER, TAppr.VERIFIER, TAppr.INTERNAL_STATUS," +
				"Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From FIN_ADJ_POSTINGS TAppr, FIN_ADJ_DETAILS FAD " + 
				" Where FAD.COUNTRY= TAppr.COUNTRY AND FAD.LE_BOOK= TAppr.LE_BOOK AND TAppr.YEAR_MONTH = FAD.YEAR_MONTH AND TAppr.ADJ_SOURCE = FAD.ADJ_SOURCE" +
				" AND TAppr.ADJ_REFERENCE = FAD.ADJ_REFERENCE AND TAppr.ADJ_ID = FAD.ADJ_ID AND FAD.FIN_ADJ_DETAILS_STATUS !=40 " +
				" AND TAppr.COUNTRY = ? AND TAppr.LE_BOOK = ? AND TAppr.YEAR_MONTH = ? AND TAppr.ADJ_REFERENCE = ?" +
				" AND TAppr.ADJ_ID =? AND TAppr.ADJ_SOURCE =? AND TAppr.SEQUENCE_FM = ?");

		try
		{
			Object objParams[] = new Object[7];
			objParams[0] = new String(dObj.getCountry());	//[COUNTRY]
			objParams[1] = new String(dObj.getLeBook());	//[LE_BOOK]
			objParams[2] = new String(dObj.getYearMonth());	//[YEAR_MONTH]
			objParams[3] = new String(dObj.getAdjReference());	//[ADJ_REFERENCE]
			objParams[4] = new Integer(dObj.getAdjId());//[ADJ_ID]
			objParams[5] = new String(dObj.getAdjSource());//[ADJ_SOURCE]
			objParams[6] = new String(seqenceFM);//[SEQUENCE_FM]
			return getJdbcTemplate().query(strBufApprove.toString(), objParams,getMapper());
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error(((strBufApprove==null)? "strBufApprove is null":strBufApprove.toString()));

			if (params != null)
				for(int i=0 ; i< params.size(); i++)
					logger.error("objParams[" + i + "]" + params.get(i).toString());
			return null;
		}
	}
	public List<FinAdjPostingsVb> getRetriveQueryResults(FinAdjPostingsVb dObj){
		Vector<Object> vect = new Vector<Object>();
		dObj.setVerificationRequired(false);
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.COUNTRY, TAppr.LE_BOOK, TAppr.YEAR_MONTH, TAppr.ADJ_SOURCE_AT," +
				"TAppr.ADJ_SOURCE, TAppr.SEQUENCE_FM, TAppr.ADJ_REFERENCE, " +
				"TAppr.ADJ_ID, TAppr.SEQUENCE_FA, Format(TAppr.VALUE_DATE, 'dd-MM-yyyy') VALUE_DATE," +
				"TAppr.ASSOCIATED_GL, TAppr.INTEREST_RATE, TAppr.REVERSAL_POSTING," +
				"TAppr.CALC_POOL_RATE, TAppr.CALC_POOL, TAppr.CUSTOMER_ID," +
				"TAppr.CUSTOMER_ID_MGT," +
				"TAppr.GL_ENRICH_ID, TAppr.CONTRACT_ID," +
				"TAppr.OFFICE_ACCOUNT, TAppr.BS_GL," +
				"TAppr.PL_GL," +
				"TAppr.VISION_OUC, TAppr.VISION_SBU_AT, TAppr.VISION_SBU," +
				"TAppr.ACCOUNT_OFFICER, " +
				"TAppr.COST_CENTER, TAppr.CURRENCY," +
				"TAppr.MIS_CURRENCY, TAppr.ACCRUAL_STATUS_NT, TAppr.ACCRUAL_STATUS," +
				"TAppr.CREDIT_LINE, TAppr.POOL_CODE, TAppr.SOURCE_ID_NT," +
				"TAppr.SOURCE_ID, TAppr.RECORD_TYPE_NT, TAppr.RECORD_TYPE," +
				"TAppr.ORIGINAL_OUC, " +
				"TAppr.PROFIT_LOSS_LCY, TAppr.EOP_BALANCE_FCY," +
				"TAppr.EOP_BALANCE_LCY, TAppr.AVG_BALANCE_DR_LCY," +
				"TAppr.AVG_BALANCE_CR_LCY, TAppr.FLOATING_POOL_DR_LCY," +
				"TAppr.FLOATING_POOL_CR_LCY, TAppr.CORRES_POOL_DR_LCY," +
				"TAppr.CORRES_POOL_CR_LCY, TAppr.RESERVE_ASSET_COST_LCY," +
				"TAppr.FINANCIAL_ATTRIBUTE_1, TAppr.FINANCIAL_ATTRIBUTE_2," +
				"TAppr.FINANCIAL_ATTRIBUTE_3, TAppr.SOURCE_FLAG," +
				"TAppr.MAKER, TAppr.VERIFIER, TAppr.INTERNAL_STATUS," +
				"Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From FIN_ADJ_POSTINGS TAppr " + 
				"Where TAppr.COUNTRY = ? AND TAppr.LE_BOOK = ? AND TAppr.YEAR_MONTH = ? AND TAppr.ADJ_SOURCE = ? AND TAppr.ADJ_REFERENCE = ? AND TAppr.ADJ_ID = ?");

		try
		{
			vect.addElement(new String(dObj.getCountry()));	//[COUNTRY]
			vect.addElement(new String(dObj.getLeBook()));	//[LE_BOOK]
			vect.addElement(new Integer(dObj.getYearMonth()));	//[YEAR_MONTH]
			vect.addElement(new String(dObj.getAdjSource()));	//[ADJ_SOURCE]
			vect.addElement(new String(dObj.getAdjReference()));	//[ADJ_REFERENCE]
			vect.addElement(new Integer(dObj.getAdjId()));	//[ADJ_ID]
			if (ValidationUtil.isValid(dObj.getSequenceFa()))
			{
				vect.addElement(new Integer(dObj.getSequenceFa()));
				CommonUtils.addToQuery("TAppr.SEQUENCE_FA = ?", strBufApprove);
			}
			
			//check if the column [SEQUENCE_FM] should be included in the query
			if (ValidationUtil.isValid(dObj.getSequenceFm()))
			{
				vect.addElement(new Integer(dObj.getSequenceFm()));
				CommonUtils.addToQuery("TAppr.SEQUENCE_FM = ?", strBufApprove);
			}
			//check if the column [CUSTOMER_ID] should be included in the query
			if (ValidationUtil.isValid(dObj.getCustomerId()))
			{
				vect.addElement( dObj.getCustomerId());
				CommonUtils.addToQuery("TAppr.CUSTOMER_ID = ?", strBufApprove);
			}

			//check if the column [CUSTOMER_ID_MGT] should be included in the query
			if (ValidationUtil.isValid(dObj.getCustomerIdMgt()))
			{
				vect.addElement(dObj.getCustomerIdMgt());
				CommonUtils.addToQuery("TAppr.CUSTOMER_ID_MGT = ?", strBufApprove);
			}

			//check if the column [GL_ENRICH_ID] should be included in the query
			if (ValidationUtil.isValid(dObj.getGlEnrichId()))
			{
				vect.addElement(dObj.getGlEnrichId());
				CommonUtils.addToQuery("TAppr.GL_ENRICH_ID = ?", strBufApprove);
			}

			//check if the column [CONTRACT_ID] should be included in the query
			if (ValidationUtil.isValid(dObj.getContractId()))
			{
				vect.addElement( dObj.getContractId() );
				CommonUtils.addToQuery("TAppr.CONTRACT_ID = ?", strBufApprove);
			}

			//check if the column [OFFICE_ACCOUNT] should be included in the query
			if (ValidationUtil.isValid(dObj.getOfficeAccount()))
			{
				vect.addElement( dObj.getOfficeAccount() );
				CommonUtils.addToQuery("TAppr.OFFICE_ACCOUNT = ?", strBufApprove);
			}

			//check if the column [BS_GL] should be included in the query
			if (ValidationUtil.isValid(dObj.getBsGl()))
			{
				vect.addElement( dObj.getBsGl() );
				CommonUtils.addToQuery("TAppr.BS_GL = ?", strBufApprove);
			}

			//check if the column [PL_GL] should be included in the query
			if (ValidationUtil.isValid(dObj.getPlGl()))
			{
				vect.addElement( dObj.getPlGl() );
				CommonUtils.addToQuery("TAppr.PL_GL = ?", strBufApprove);
			}

			//check if the column [VISION_OUC] should be included in the query
			if (ValidationUtil.isValid(dObj.getVisionOuc()))
			{
				vect.addElement( dObj.getVisionOuc() );
				CommonUtils.addToQuery("TAppr.VISION_OUC = ?", strBufApprove);
			}
			//check if the column [VISION_SBU] should be included in the query
			if (ValidationUtil.isValid(dObj.getVisionSbu()) && !"-1".equalsIgnoreCase(dObj.getVisionSbu()))
			{
				vect.addElement(dObj.getVisionSbu() );
				CommonUtils.addToQuery("TAppr.VISION_SBU = ?", strBufApprove);
			}

			//check if the column [ACCOUNT_OFFICER] should be included in the query
			if (ValidationUtil.isValid(dObj.getAccountOfficer()))
			{
				vect.addElement(dObj.getAccountOfficer() );
				CommonUtils.addToQuery("TAppr.ACCOUNT_OFFICER = ?", strBufApprove);
			}

			//check if the column [COST_CENTER] should be included in the query
			if (ValidationUtil.isValid(dObj.getCostCenter()))
			{
				vect.addElement( dObj.getCostCenter() );
				CommonUtils.addToQuery("TAppr.COST_CENTER = ?", strBufApprove);
			}

			//check if the column [CURRENCY] should be included in the query
			if (ValidationUtil.isValid(dObj.getCurrency()))
			{
				vect.addElement(dObj.getCurrency());
				CommonUtils.addToQuery("TAppr.CURRENCY = ?", strBufApprove);
			}

			//check if the column [MIS_CURRENCY] should be included in the query
			if (ValidationUtil.isValid(dObj.getMisCurrency()))
			{
				vect.addElement(dObj.getMisCurrency() );
				CommonUtils.addToQuery("TAppr.MIS_CURRENCY = ?", strBufApprove);
			}

			//check if the column [ACCRUAL_STATUS] should be included in the query
			if (ValidationUtil.isValid(dObj.getAccrualStatus()) && !"-1".equalsIgnoreCase(dObj.getAccrualStatus()))
			{
				vect.addElement(dObj.getAccrualStatus());
				CommonUtils.addToQuery("TAppr.ACCRUAL_STATUS = ?", strBufApprove);
			}

			//check if the column [CREDIT_LINE] should be included in the query
			if (ValidationUtil.isValid(dObj.getCreditLine()))
			{
				vect.addElement( dObj.getCreditLine() );
				CommonUtils.addToQuery("TAppr.CREDIT_LINE = ?", strBufApprove);
			}

			//check if the column [POOL_CODE] should be included in the query
			if (ValidationUtil.isValid(dObj.getPoolCode()))
			{
				vect.addElement( dObj.getPoolCode() );
				CommonUtils.addToQuery("TAppr.POOL_CODE = ?", strBufApprove);
			}

			//check if the column [SOURCE_ID] should be included in the query
			if (ValidationUtil.isValid(dObj.getSourceId()) && !"-1".equalsIgnoreCase(dObj.getSourceId()))
			{
				vect.addElement(dObj.getSourceId());
				CommonUtils.addToQuery("TAppr.SOURCE_ID = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getRecordType()) && !"-1".equalsIgnoreCase(dObj.getRecordType()))
			{
				vect.addElement(dObj.getRecordType());
				CommonUtils.addToQuery("TAppr.RECORD_TYPE = ?", strBufApprove);
			}

			//check if the column [ORIGINAL_OUC] should be included in the query
			if (ValidationUtil.isValid(dObj.getOriginalOuc()))
			{
				vect.addElement( dObj.getOriginalOuc() );
				CommonUtils.addToQuery("TAppr.ORIGINAL_OUC = ?", strBufApprove);
			}			
			String orderBy = "Order By COUNTRY, LE_BOOK, YEAR_MONTH, ADJ_SOURCE, ADJ_REFERENCE";
			return getQueryPopupResults(dObj,new StringBuffer(), strBufApprove, new String(), orderBy, vect,getRetriveSearchMapper());
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error(((strBufApprove==null)? "strBufApprove is null":strBufApprove.toString()));

			if (vect != null)
				for(int i=0 ; i< vect.size(); i++)
					logger.error("objParams[" + i + "]" + vect.get(i).toString());
			return null;
		}
	}	
	public List<FinAdjPostingsVb> getPendingPostingForFms(FinAdjPostingsVb dObj, String sequenceFm, String sequenceFa, String requestedAdjId){
		dObj.setVerificationRequired(false);
		int intKeyFieldsCount = 3;
		if(sequenceFa != null && !sequenceFa.isEmpty() && Integer.parseInt(sequenceFa) != 0){
			intKeyFieldsCount = 5;
		}
		Object objParams[] = new Object[intKeyFieldsCount];
		List<FinAdjPostingsVb> collTemp = null;
		StringBuffer strQuery = new StringBuffer("SELECT TAppr.COUNTRY," +
				"TAppr.CUSTOMER_ID," +
				"TAppr.CUSTOMER_ID_MGT, TAppr.GL_ENRICH_ID, TAppr.CONTRACT_ID," +
				"TAppr.OFFICE_ACCOUNT, TAppr.BS_GL, TAppr.PL_GL," +
				"TAppr.VISION_OUC, TAppr.VISION_SBU,TAppr.VISION_SBU_AT," +
				"TAppr.ACCOUNT_OFFICER, " +
				"TAppr.MIS_CURRENCY, TAppr.ACCRUAL_STATUS,TAppr.COST_CENTER,TAppr.OFFICE_ACCOUNT," +
				"TAppr.CREDIT_LINE, TAppr.POOL_CODE,TAppr.ACCRUAL_STATUS,TAppr.ACCRUAL_STATUS_NT," +
				"TAppr.PROFIT_LOSS_LCY, TAppr.EOP_BALANCE_FCY," +
				"TAppr.EOP_BALANCE_LCY, TAppr.AVG_BALANCE_DR_LCY," +
				"TAppr.AVG_BALANCE_CR_LCY, TAppr.FLOATING_POOL_DR_LCY," +
				"TAppr.FLOATING_POOL_CR_LCY, TAppr.CORRES_POOL_DR_LCY," +
				"TAppr.CORRES_POOL_CR_LCY, TAppr.RESERVE_ASSET_COST_LCY," +
				"TAppr.FINANCIAL_ATTRIBUTE_1, TAppr.FINANCIAL_ATTRIBUTE_2," +
				"TAppr.FINANCIAL_ATTRIBUTE_3 " +
				" FROM FIN_ADJ_POSTINGS TAppr, FIN_ADJ_DETAILS FAD where TAppr.COUNTRY=? AND TAppr.LE_BOOK=? "+ 
			    " AND TAppr.YEAR_MONTH = ? "+ 
		        " AND  (CUSTOMER_ID IS NOT NULL OR CUSTOMER_ID_MGT IS NOT NULL OR GL_ENRICH_ID IS NOT NULL OR CONTRACT_ID IS NOT NULL OR"+
				" OFFICE_ACCOUNT IS NOT NULL OR BS_GL IS NOT NULL OR PL_GL IS NOT NULL  OR  VISION_OUC IS NOT NULL OR VISION_SBU IS NOT NULL OR"+
				" ACCOUNT_OFFICER IS NOT NULL OR MIS_CURRENCY IS NOT NULL OR COST_CENTER IS NOT NULL OR (PROFIT_LOSS_LCY IS NOT NULL AND PROFIT_LOSS_LCY !=0) OR"+
				" (EOP_BALANCE_LCY IS NOT NULL AND EOP_BALANCE_LCY !=0) OR (AVG_BALANCE_DR_LCY IS NOT NULL AND AVG_BALANCE_DR_LCY !=0) OR"+
				"(AVG_BALANCE_CR_LCY IS NOT NULL AND AVG_BALANCE_CR_LCY !=0) OR (FLOATING_POOL_DR_LCY IS NOT NULL AND FLOATING_POOL_DR_LCY !=0)  OR"+
				" (FLOATING_POOL_CR_LCY IS NOT NULL AND FLOATING_POOL_CR_LCY !=0)  OR (CORRES_POOL_DR_LCY   IS NOT NULL AND CORRES_POOL_DR_LCY !=0)  OR"+
				" (CORRES_POOL_CR_LCY   IS NOT NULL AND CORRES_POOL_CR_LCY !=0) OR (RESERVE_ASSET_COST_LCY IS NOT NULL AND RESERVE_ASSET_COST_LCY !=0) OR"+
				" FINANCIAL_ATTRIBUTE_1 IS NOT NULL OR FINANCIAL_ATTRIBUTE_2 IS NOT NULL OR FINANCIAL_ATTRIBUTE_3 IS NOT NULL )"+
				" AND TAppr.COUNTRY = FAD.COUNTRY AND TAppr.LE_BOOK= FAD.LE_BOOK AND TAppr.YEAR_MONTH = FAD.YEAR_MONTH AND TAppr.ADJ_ID = FAD.ADJ_ID"+
				" AND TAppr.ADJ_SOURCE = FAD.ADJ_SOURCE AND TAppr.ADJ_REFERENCE = TAppr.ADJ_REFERENCE AND FAD.FIN_ADJ_DETAILS_STATUS != 40" +
				" AND TAppr.SEQUENCE_FM IN ("+sequenceFm+")");

		try
		{
			objParams[0] = new String(dObj.getCountry());	//[COUNTRY]
			objParams[1] = new String(dObj.getLeBook());	//[LE_BOOK]
			objParams[2] = new Integer(dObj.getYearMonth());	//[YEAR_MONTH]			
			if(sequenceFa != null && !sequenceFa.isEmpty() && Integer.parseInt(sequenceFa) != 0){
				objParams[3] = new Integer(requestedAdjId);	//[YEAR_MONTH]
				objParams[4] = new Integer(sequenceFa);	//[YEAR_MONTH]
				strQuery.append("AND NOT EXISTS (select 'X' from FIN_ADJ_POSTINGS PS WHERE PS.COUNTRY = TAppr.COUNTRY AND PS.LE_BOOK=TAppr.LE_BOOK"+
				" AND PS.YEAR_MONTH=TAppr.YEAR_MONTH AND PS.ADJ_REFERENCE=TAppr.ADJ_REFERENCE"+ 
				" AND PS.ADJ_SOURCE=TAppr.ADJ_SOURCE AND PS.ADJ_ID=? AND PS.SEQUENCE_FA=?)");
			}
			
			collTemp = getJdbcTemplate().query(strQuery.toString(),objParams,getMapperForPendingPostings());
			return collTemp;
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error(((strQuery==null)? "strBufApprove is null":strQuery.toString()));
			return null;
		}
	}	
	public List<FinAdjPostingsVb> getSumOfPendingBalancesForSeqFm(FinAdjPostingsVb dObj){
		Vector<Object> params = new Vector<Object>();
		dObj.setVerificationRequired(false);
		StringBuffer strBufApprove = new StringBuffer("Select SUM(TAppr.PROFIT_LOSS_LCY) AS PROFIT_LOSS_LCY, SUM(TAppr.EOP_BALANCE_FCY) AS EOP_BALANCE_FCY," +
				"SUM(TAppr.EOP_BALANCE_LCY) AS EOP_BALANCE_LCY, SUM(TAppr.AVG_BALANCE_DR_LCY) AS AVG_BALANCE_DR_LCY," +
				"SUM(TAppr.AVG_BALANCE_CR_LCY) AS AVG_BALANCE_CR_LCY, SUM(TAppr.FLOATING_POOL_DR_LCY) AS FLOATING_POOL_DR_LCY," +
				"SUM(TAppr.FLOATING_POOL_CR_LCY) AS FLOATING_POOL_CR_LCY, SUM(TAppr.CORRES_POOL_DR_LCY) AS CORRES_POOL_DR_LCY," +
				"SUM(TAppr.CORRES_POOL_CR_LCY) AS CORRES_POOL_CR_LCY, SUM(TAppr.RESERVE_ASSET_COST_LCY) AS RESERVE_ASSET_COST_LCY" +
				" From FIN_ADJ_POSTINGS TAppr, FIN_ADJ_DETAILS FAD " + 
				" Where FAD.COUNTRY= TAppr.COUNTRY AND FAD.LE_BOOK= TAppr.LE_BOOK AND TAppr.YEAR_MONTH = FAD.YEAR_MONTH AND TAppr.ADJ_SOURCE = FAD.ADJ_SOURCE" +
				" AND TAppr.ADJ_REFERENCE = FAD.ADJ_REFERENCE AND TAppr.ADJ_ID = FAD.ADJ_ID AND FAD.FIN_ADJ_DETAILS_STATUS !=40" +
				" AND TAppr.COUNTRY = ? AND TAppr.LE_BOOK = ? AND TAppr.YEAR_MONTH = ? AND TAppr.SEQUENCE_FM = ? AND FAD.ADJ_ID != ? AND FAD.ADJ_REFERENCE != ?" +
				" GROUP BY TAppr.COUNTRY,TAppr.LE_BOOK,TAppr.YEAR_MONTH,TAppr.SEQUENCE_FM");

		try
		{
			params.addElement(dObj.getCountry());	//[COUNTRY]
			params.addElement(dObj.getLeBook());	//[LE_BOOK]
			params.addElement(new Long(dObj.getYearMonth()));	//[YEAR_MONTH]
			params.addElement(dObj.getSequenceFm());	//[SEQUENCE_FM]
			params.addElement(dObj.getAdjId());
			params.addElement(dObj.getAdjReference());
			String orderBy = "ORDER BY PROFIT_LOSS_LCY";
			return getQueryPopupResults(dObj,new StringBuffer(), strBufApprove, new String(), orderBy, params,getSumOfPendingBalancesMapper());
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error(((strBufApprove==null)? "strBufApprove is null":strBufApprove.toString()));

			if (params != null)
				for(int i=0 ; i< params.size(); i++)
					logger.error("objParams[" + i + "]" + params.get(i).toString());
			return null;
		}
	}	
	
	public List<FinAdjPostingsVb> getQueryResultsForReview(FinAdjPostingsVb dObj, int intStatus){
		List<FinAdjPostingsVb> collTemp = null;
		final int intKeyFieldsCount = 7;
		StringBuffer strQueryAppr = new StringBuffer("Select TAppr.COUNTRY,TAppr.LE_BOOK, " + 
			"TAppr.YEAR_MONTH,TAppr.ADJ_SOURCE_AT,TAppr.ADJ_SOURCE,TAppr.SEQUENCE_FM,TAppr.ADJ_REFERENCE, " + 
			"TAppr.ADJ_ID,TAppr.SEQUENCE_FA,Format(TAppr.VALUE_DATE, 'dd-MM-yyyy') VALUE_DATE, " + 
			"TAppr.ASSOCIATED_GL,TAppr.INTEREST_RATE,TAppr.REVERSAL_POSTING,TAppr.CALC_POOL_RATE, " + 
			"TAppr.CALC_POOL,TAppr.CUSTOMER_ID,TAppr.CUSTOMER_ID_MGT,TAppr.GL_ENRICH_ID,TAppr.CONTRACT_ID, " + 
			"TAppr.OFFICE_ACCOUNT,TAppr.BS_GL,TAppr.PL_GL,TAppr.VISION_OUC,TAppr.VISION_SBU_AT, " + 
			"TAppr.VISION_SBU,TAppr.ACCOUNT_OFFICER,TAppr.COST_CENTER,TAppr.CURRENCY,TAppr.MIS_CURRENCY, " + 
			"TAppr.ACCRUAL_STATUS_NT,TAppr.ACCRUAL_STATUS,TAppr.CREDIT_LINE,TAppr.POOL_CODE,TAppr.SOURCE_ID_NT, " + 
			"TAppr.SOURCE_ID,TAppr.RECORD_TYPE_NT,TAppr.RECORD_TYPE,TAppr.ORIGINAL_OUC,TAppr.PROFIT_LOSS_LCY, " + 
			"TAppr.EOP_BALANCE_FCY,TAppr.EOP_BALANCE_LCY,TAppr.AVG_BALANCE_DR_LCY,TAppr.AVG_BALANCE_CR_LCY, " + 
			"TAppr.FLOATING_POOL_DR_LCY,TAppr.FLOATING_POOL_CR_LCY,TAppr.CORRES_POOL_DR_LCY,TAppr.CORRES_POOL_CR_LCY, " + 
			"TAppr.RESERVE_ASSET_COST_LCY,TAppr.FINANCIAL_ATTRIBUTE_1,TAppr.FINANCIAL_ATTRIBUTE_2, " + 
			"TAppr.FINANCIAL_ATTRIBUTE_3,TAppr.SOURCE_FLAG,TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS, " + 
			"Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy') DATE_LAST_MODIFIED," +
			"Format(TAppr.DATE_CREATION, " + 
			" 'dd-MM-yyyy') DATE_CREATION" +
			" From FIN_ADJ_POSTINGS TAppr " + 
			"Where TAppr.COUNTRY = ?  And TAppr.LE_BOOK = ?  And TAppr.YEAR_MONTH = ?  And TAppr.ADJ_SOURCE = ?  And TAppr.ADJ_REFERENCE = ?  And TAppr.ADJ_ID = ?  And TAppr.SEQUENCE_FA = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getCountry());	//[COUNTRY]
		objParams[1] = new String(dObj.getLeBook());	//[LE_BOOK]
		objParams[2] = new Integer(dObj.getYearMonth());	//[YEAR_MONTH]
		objParams[3] = new String(dObj.getAdjSource());	//[ADJ_SOURCE]
		objParams[4] = new String(dObj.getAdjReference());	//[ADJ_REFERENCE]
		objParams[5] = new Integer(dObj.getAdjId());	//[ADJ_ID]
		objParams[6] = new String(dObj.getSequenceFa());	//[SEQUENCE_FA]
		try
		{
			logger.info("Executing approved query");
			collTemp = getJdbcTemplate().query(strQueryAppr.toString(),objParams,getMapper1());
			return collTemp;
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResultsForReview Exception :   ");
			logger.error(((strQueryAppr == null) ? "strQueryAppr is null" : strQueryAppr.toString()));
			return null;
		}
	}
	public List<FinAdjPostingsVb> getQueryPopupResults(FinAdjPostingsVb dObj){
		Vector<Object> vect = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.COUNTRY," +
				"TAppr.LE_BOOK, TAppr.YEAR_MONTH, TAppr.ADJ_SOURCE_AT," +
				"TAppr.ADJ_SOURCE, TAppr.SEQUENCE_FM, TAppr.ADJ_REFERENCE," +
				"TAppr.ADJ_ID, TAppr.SEQUENCE_FA, Format(TAppr.VALUE_DATE, 'dd-MM-yyyy') VALUE_DATE," +
				"TAppr.ASSOCIATED_GL, TAppr.INTEREST_RATE, TAppr.REVERSAL_POSTING," +
				"TAppr.CALC_POOL_RATE, TAppr.CALC_POOL, TAppr.CUSTOMER_ID," +
				"TAppr.CUSTOMER_ID_MGT, TAppr.GL_ENRICH_ID, TAppr.CONTRACT_ID," +
				"TAppr.OFFICE_ACCOUNT, TAppr.BS_GL, TAppr.PL_GL," +
				"TAppr.VISION_OUC, TAppr.VISION_SBU_AT, TAppr.VISION_SBU," +
				"TAppr.ACCOUNT_OFFICER, TAppr.COST_CENTER, TAppr.CURRENCY," +
				"TAppr.MIS_CURRENCY, TAppr.ACCRUAL_STATUS_NT, TAppr.ACCRUAL_STATUS," +
				"TAppr.CREDIT_LINE, TAppr.POOL_CODE, TAppr.SOURCE_ID_NT," +
				"TAppr.SOURCE_ID, TAppr.RECORD_TYPE_NT, TAppr.RECORD_TYPE," +
				"TAppr.ORIGINAL_OUC, " +
				"RTRIM(LTRIM(format(TAppr.PROFIT_LOSS_LCY,'N5'))) as PROFIT_LOSS_LCY , RTRIM(LTRIM(format(TAppr.EOP_BALANCE_FCY,'N5'))) as EOP_BALANCE_FCY ," +
				"RTRIM(LTRIM(format(TAppr.EOP_BALANCE_LCY,'N5'))) as EOP_BALANCE_LCY, RTRIM(LTRIM(format(TAppr.AVG_BALANCE_DR_LCY,'N5'))) as AVG_BALANCE_DR_LCY ," +
				"RTRIM(LTRIM(format(TAppr.AVG_BALANCE_CR_LCY,'N5'))) as AVG_BALANCE_CR_LCY , RTRIM(LTRIM(format(TAppr.FLOATING_POOL_DR_LCY,'N5'))) as FLOATING_POOL_DR_LCY," +
				"RTRIM(LTRIM(format(TAppr.FLOATING_POOL_CR_LCY,'N5'))) as FLOATING_POOL_CR_LCY , RTRIM(LTRIM(format(TAppr.CORRES_POOL_DR_LCY,'N5'))) as CORRES_POOL_DR_LCY ," +
				"RTRIM(LTRIM(format(TAppr.CORRES_POOL_CR_LCY,'N5'))) as CORRES_POOL_CR_LCY , RTRIM(LTRIM(format(TAppr.RESERVE_ASSET_COST_LCY,'N5'))) as RESERVE_ASSET_COST_LCY ," +				
				"TAppr.FINANCIAL_ATTRIBUTE_1, TAppr.FINANCIAL_ATTRIBUTE_2," +
				"TAppr.FINANCIAL_ATTRIBUTE_3, TAppr.SOURCE_FLAG," +
				"TAppr.MAKER, TAppr.VERIFIER, TAppr.INTERNAL_STATUS," +
				"Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From FIN_ADJ_POSTINGS TAppr ");

		try
		{
			if (ValidationUtil.isValid(dObj.getCountry()))
			{
				vect.addElement(dObj.getCountry());
				CommonUtils.addToQuery("TAppr.COUNTRY = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getLeBook()))
			{
				vect.addElement(dObj.getLeBook());
				CommonUtils.addToQuery("TAppr.LE_BOOK = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getYearMonth()))
			{
				vect.addElement(dObj.getYearMonth());
				CommonUtils.addToQuery("TAppr.YEAR_MONTH = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getAdjSource()))
			{
				vect.addElement("%" + dObj.getAdjSource().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.ADJ_SOURCE) like ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getSequenceFm()))
			{
				vect.addElement(dObj.getSequenceFm());
				CommonUtils.addToQuery("TAppr.SEQUENCE_FM = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getAdjId()))
			{
				vect.addElement(dObj.getAdjId());
				CommonUtils.addToQuery("TAppr.ADJ_ID = ?", strBufApprove);
			}			
			if (ValidationUtil.isValid(dObj.getSequenceFa()))
			{
				vect.addElement(new Integer(dObj.getSequenceFa()));
				CommonUtils.addToQuery("TAppr.SEQUENCE_FA = ?", strBufApprove);
			}

			//check if the column [CUSTOMER_ID] should be included in the query
			if (ValidationUtil.isValid(dObj.getCustomerId()))
			{
				vect.addElement( dObj.getCustomerId());
				CommonUtils.addToQuery("TAppr.CUSTOMER_ID = ?", strBufApprove);
			}

			//check if the column [CUSTOMER_ID_MGT] should be included in the query
			if (ValidationUtil.isValid(dObj.getCustomerIdMgt()))
			{
				vect.addElement(dObj.getCustomerIdMgt());
				CommonUtils.addToQuery("TAppr.CUSTOMER_ID_MGT = ?", strBufApprove);
			}

			//check if the column [GL_ENRICH_ID] should be included in the query
			if (ValidationUtil.isValid(dObj.getGlEnrichId()))
			{
				vect.addElement(dObj.getGlEnrichId());
				CommonUtils.addToQuery("TAppr.GL_ENRICH_ID = ?", strBufApprove);
			}

			//check if the column [CONTRACT_ID] should be included in the query
			if (ValidationUtil.isValid(dObj.getContractId()))
			{
				vect.addElement( dObj.getContractId() );
				CommonUtils.addToQuery("TAppr.CONTRACT_ID = ?", strBufApprove);
			}

			//check if the column [OFFICE_ACCOUNT] should be included in the query
			if (ValidationUtil.isValid(dObj.getOfficeAccount()))
			{
				vect.addElement( dObj.getOfficeAccount() );
				CommonUtils.addToQuery("TAppr.OFFICE_ACCOUNT = ?", strBufApprove);
			}

			//check if the column [BS_GL] should be included in the query
			if (ValidationUtil.isValid(dObj.getBsGl()))
			{
				vect.addElement( dObj.getBsGl() );
				CommonUtils.addToQuery("TAppr.BS_GL = ?", strBufApprove);
			}

			//check if the column [PL_GL] should be included in the query
			if (ValidationUtil.isValid(dObj.getPlGl()))
			{
				vect.addElement( dObj.getPlGl() );
				CommonUtils.addToQuery("TAppr.PL_GL = ?", strBufApprove);
			}

			//check if the column [VISION_OUC] should be included in the query
			if (ValidationUtil.isValid(dObj.getVisionOuc()))
			{
				vect.addElement( dObj.getVisionOuc() );
				CommonUtils.addToQuery("TAppr.VISION_OUC = ?", strBufApprove);
			}
			//check if the column [VISION_SBU] should be included in the query
			if (ValidationUtil.isValid(dObj.getVisionSbu()) && !"-1".equalsIgnoreCase(dObj.getVisionSbu()))
			{
				vect.addElement(dObj.getVisionSbu() );
				CommonUtils.addToQuery("TAppr.VISION_SBU = ?", strBufApprove);
			}

			//check if the column [ACCOUNT_OFFICER] should be included in the query
			if (ValidationUtil.isValid(dObj.getAccountOfficer()))
			{
				vect.addElement(dObj.getAccountOfficer() );
				CommonUtils.addToQuery("TAppr.ACCOUNT_OFFICER = ?", strBufApprove);
			}

			//check if the column [COST_CENTER] should be included in the query
			if (ValidationUtil.isValid(dObj.getCostCenter()))
			{
				vect.addElement( dObj.getCostCenter() );
				CommonUtils.addToQuery("TAppr.COST_CENTER = ?", strBufApprove);
			}

			//check if the column [CURRENCY] should be included in the query
			if (ValidationUtil.isValid(dObj.getCurrency()))
			{
				vect.addElement(dObj.getCurrency());
				CommonUtils.addToQuery("TAppr.CURRENCY = ?", strBufApprove);
			}

			//check if the column [MIS_CURRENCY] should be included in the query
			if (ValidationUtil.isValid(dObj.getMisCurrency()))
			{
				vect.addElement(dObj.getMisCurrency() );
				CommonUtils.addToQuery("TAppr.MIS_CURRENCY = ?", strBufApprove);
			}

			//check if the column [ACCRUAL_STATUS] should be included in the query
			if (ValidationUtil.isValid(dObj.getAccrualStatus()) && !"-1".equalsIgnoreCase(dObj.getAccrualStatus()))
			{
				vect.addElement(dObj.getAccrualStatus());
				CommonUtils.addToQuery("TAppr.ACCRUAL_STATUS = ?", strBufApprove);
			}
			

			//check if the column [CREDIT_LINE] should be included in the query
			if (ValidationUtil.isValid(dObj.getCreditLine()))
			{
				vect.addElement( dObj.getCreditLine() );
				CommonUtils.addToQuery("TAppr.CREDIT_LINE = ?", strBufApprove);
			}

			//check if the column [POOL_CODE] should be included in the query
			if (ValidationUtil.isValid(dObj.getPoolCode()))
			{
				vect.addElement( dObj.getPoolCode() );
				CommonUtils.addToQuery("TAppr.POOL_CODE = ?", strBufApprove);
			}

			//check if the column [SOURCE_ID] should be included in the query
			if (ValidationUtil.isValid(dObj.getSourceId()) && !"-1".equalsIgnoreCase(dObj.getSourceId()))
			{
				vect.addElement(dObj.getSourceId());
				CommonUtils.addToQuery("TAppr.SOURCE_ID = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getRecordType()) && !"-1".equalsIgnoreCase(dObj.getRecordType()))
			{
				vect.addElement(dObj.getRecordType());
				CommonUtils.addToQuery("TAppr.RECORD_TYPE = ?", strBufApprove);
			}

			//check if the column [ORIGINAL_OUC] should be included in the query
			if (ValidationUtil.isValid(dObj.getOriginalOuc()))
			{
				vect.addElement( dObj.getOriginalOuc() );
				CommonUtils.addToQuery("TAppr.ORIGINAL_OUC = ?", strBufApprove);
			}
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error(((strBufApprove==null)? "strBufApprove is null":strBufApprove.toString()));
			if (vect != null)
				for(int i=0 ; i< vect.size(); i++)
					logger.error("objParams[" + i + "]" + vect.get(i).toString());
			return null;
		}

		String orderBy = " Order By COUNTRY, LE_BOOK, YEAR_MONTH, ADJ_SOURCE, ADJ_REFERENCE, ADJ_ID, SEQUENCE_FA";
		return getQueryPopupResults(dObj,new StringBuffer(), strBufApprove, new String(), orderBy, vect, getRetriveSearchMapper());
	}	
	@Override
	protected List<FinAdjPostingsVb> selectApprovedRecord(FinAdjPostingsVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_ZERO);
	}

	@Override
	protected List<FinAdjPostingsVb> doSelectPendingRecord(FinAdjPostingsVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_PENDING);
	}
	@Override
	protected int doDeleteAppr(FinAdjPostingsVb vObject){
		String query = "Delete From FIN_ADJ_POSTINGS Where " + 
		"COUNTRY = ? " + 
		" AND LE_BOOK = ? " + 
		"AND YEAR_MONTH = ? " + 
		"AND ADJ_SOURCE = ? " + 
		"AND ADJ_REFERENCE = ? " + 
		"AND ADJ_ID = ? " + 
		" AND SEQUENCE_FA = ? " ;

		Object args[] = {vObject.getCountry(), vObject.getLeBook(), vObject.getYearMonth(), 
			 vObject.getAdjSource(), vObject.getAdjReference(), vObject.getAdjId(), vObject.getSequenceFa()};

		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected void setServiceDefaults(){
		serviceName = "FinAdjPostings";
		serviceDesc = CommonUtils.getResourceManger().getString("finAdjPostings");
		tableName = "FIN_ADJ_POSTINGS";
		childTableName = "FIN_ADJ_POSTINGS";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}

	@Override
	protected String frameErrorMessage(FinAdjPostingsVb vObject, String strOperation)
	{
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try {
			strErrMsg =  strErrMsg + " COUNTRY:" + vObject.getCountry();
			strErrMsg =  strErrMsg + " LE_BOOK:" + vObject.getLeBook();
			strErrMsg =  strErrMsg + " YEAR_MONTH:" + vObject.getYearMonth();
			strErrMsg =  strErrMsg + " ADJ_SOURCE:" + vObject.getAdjSource();
			strErrMsg =  strErrMsg + " ADJ_REFERENCE:" + vObject.getAdjReference();
			strErrMsg =  strErrMsg + " ADJ_ID:" + vObject.getAdjId();
			strErrMsg =  strErrMsg + " SEQUENCE_FA:" + vObject.getSequenceFa();
			// Now concatenate the error message that has been sent
			if ("Approve".equalsIgnoreCase(strOperation))
				strErrMsg = strErrMsg + " failed during approve Operation. Bulk Approval aborted !!";
			else
				strErrMsg = strErrMsg + " failed during reject Operation. Bulk Rejection aborted !!";
		}catch(Exception ex){
			strErrorDesc = ex.getMessage();
			strErrMsg = strErrMsg + strErrorDesc;
			logger.error(strErrMsg, ex);
		}
		// Return back the error message string
		return strErrMsg;
	}

	public int doDeleteUplRecordsForUser(FinAdjHeadersVb vObject){
		String query = "Delete From FIN_ADJ_POSTINGS_UPL Where ACTION_ID = ? " ;
		Object args[] = {vObject.getActionId()};
		return getJdbcTemplate().update(query,args);
	}
	public int doInsertionUplRecord(FinAdjPostingsVb vObject){
		String query = "Insert Into FIN_ADJ_POSTINGS_UPL (NEW_RECORD_FLAG,BULK_UPDATE_FLAG,ACTION_ID,LINE_NUMBER, " +
				"COUNTRY, LE_BOOK, YEAR_MONTH, ADJ_SOURCE_AT, ADJ_SOURCE," +
				"SEQUENCE_FM, ADJ_REFERENCE, ADJ_ID, SEQUENCE_FA," +
				" VALUE_DATE, ASSOCIATED_GL, INTEREST_RATE," +
				"REVERSAL_POSTING, CALC_POOL_RATE, CALC_POOL, CUSTOMER_ID, CUSTOMER_ID_MGT, GL_ENRICH_ID," +
				"CONTRACT_ID, OFFICE_ACCOUNT, BS_GL, PL_GL, VISION_OUC, VISION_SBU_AT, VISION_SBU, ACCOUNT_OFFICER," +
				"COST_CENTER, CURRENCY, MIS_CURRENCY, ACCRUAL_STATUS_NT, ACCRUAL_STATUS, CREDIT_LINE," +
				"POOL_CODE, SOURCE_ID_NT, SOURCE_ID, RECORD_TYPE_NT, RECORD_TYPE, ORIGINAL_OUC, PROFIT_LOSS_LCY," +
				"EOP_BALANCE_FCY, EOP_BALANCE_LCY, AVG_BALANCE_DR_LCY, AVG_BALANCE_CR_LCY, FLOATING_POOL_DR_LCY," +
				"FLOATING_POOL_CR_LCY, CORRES_POOL_DR_LCY, CORRES_POOL_CR_LCY, RESERVE_ASSET_COST_LCY," +
				"FINANCIAL_ATTRIBUTE_1, FINANCIAL_ATTRIBUTE_2, FINANCIAL_ATTRIBUTE_3, SOURCE_FLAG," +
				"MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION)" +
				"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, CONVERT(date, ?, 103),  ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?," +
				" ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";
		
		Object args[] = {vObject.getNewRecordFlag(),vObject.getBulkUpdateFlag(),vObject.getActionId(),vObject.getLineNumber(),
				vObject.getCountry(), vObject.getLeBook(), vObject.getYearMonth(), vObject.getAdjSourceAt(), vObject.getAdjSource(),
			 vObject.getSequenceFm(),vObject.getAdjReference(),vObject.getAdjId(),vObject.getSequenceFa(),vObject.getValueDate(), vObject.getAssociatedGl(), vObject.getInterestRate(),
			 vObject.getReversalPosting(), vObject.getCalcPoolRate(), vObject.getCalcPool(),
			 vObject.getCustomerId(), vObject.getCustomerIdMgt(), vObject.getGlEnrichId(), vObject.getContractId(),
			 vObject.getOfficeAccount(), vObject.getBsGl(), vObject.getPlGl(), vObject.getVisionOuc(),
			 vObject.getVisionSbuAt(), vObject.getVisionSbu(), vObject.getAccountOfficer(), vObject.getCostCenter(),
			 vObject.getCurrency(), vObject.getMisCurrency(), vObject.getAccrualStatusNt(), vObject.getAccrualStatus(),
			 vObject.getCreditLine(), vObject.getPoolCode(), vObject.getSourceIdNt(), vObject.getSourceId(),
			 vObject.getRecordTypeNt(), vObject.getRecordType(), vObject.getOriginalOuc(), vObject.getProfitLossLcy(),
			 vObject.getEopBalanceFcy(), vObject.getEopBalanceLcy(), vObject.getAvgBalanceDrLcy(),
			 vObject.getAvgBalanceCrLcy(), vObject.getFloatingPoolDrLcy(), vObject.getFloatingPoolCrLcy(),
			 vObject.getCorresPoolDrLcy(), vObject.getCorresPoolCrLcy(), vObject.getReserveAssetCostLcy(),
			 vObject.getFinancialAttribute1(), vObject.getFinancialAttribute2(), vObject.getFinancialAttribute3(),
			 vObject.getSourceFlag(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}
	public int insertApprovedToUplRecordByParent(FinAdjPostingsVb vObject){
		String query = "Insert Into FIN_ADJ_POSTINGS_UPL (ACTION_ID,LINE_NUMBER, NEW_RECORD_FLAG, BULK_UPDATE_FLAG, COUNTRY, LE_BOOK, YEAR_MONTH, ADJ_SOURCE_AT, ADJ_SOURCE," +
		"SEQUENCE_FM, ADJ_REFERENCE, ADJ_ID, SEQUENCE_FA, VALUE_DATE, ASSOCIATED_GL, INTEREST_RATE," +
		"REVERSAL_POSTING, CALC_POOL_RATE, CALC_POOL, CUSTOMER_ID, CUSTOMER_ID_MGT, GL_ENRICH_ID," +
		"CONTRACT_ID, OFFICE_ACCOUNT, BS_GL, PL_GL, VISION_OUC, VISION_SBU_AT, VISION_SBU, ACCOUNT_OFFICER," +
		"COST_CENTER, CURRENCY, MIS_CURRENCY, ACCRUAL_STATUS_NT, ACCRUAL_STATUS, CREDIT_LINE," +
		"POOL_CODE, SOURCE_ID_NT, SOURCE_ID, RECORD_TYPE_NT, RECORD_TYPE, ORIGINAL_OUC, PROFIT_LOSS_LCY," +
		"EOP_BALANCE_FCY, EOP_BALANCE_LCY, AVG_BALANCE_DR_LCY, AVG_BALANCE_CR_LCY, FLOATING_POOL_DR_LCY," +
		"FLOATING_POOL_CR_LCY, CORRES_POOL_DR_LCY, CORRES_POOL_CR_LCY, RESERVE_ASSET_COST_LCY," +
		"FINANCIAL_ATTRIBUTE_1, FINANCIAL_ATTRIBUTE_2, FINANCIAL_ATTRIBUTE_3, SOURCE_FLAG," +
		"MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION)" +
		"(SELECT ? AS ACTION_ID,0 AS LINE_NUMBER , 'N' AS NEW_RECORD_FLAG, 'N' AS BULK_UPDATE_FLAG, COUNTRY, LE_BOOK, YEAR_MONTH, ADJ_SOURCE_AT, ADJ_SOURCE," +
		"SEQUENCE_FM, ADJ_REFERENCE, ADJ_ID, SEQUENCE_FA, VALUE_DATE, ASSOCIATED_GL, INTEREST_RATE," +
		"REVERSAL_POSTING, CALC_POOL_RATE, CALC_POOL, CUSTOMER_ID, CUSTOMER_ID_MGT, GL_ENRICH_ID," +
		"CONTRACT_ID, OFFICE_ACCOUNT, BS_GL, PL_GL, VISION_OUC, VISION_SBU_AT, VISION_SBU, ACCOUNT_OFFICER," +
		"COST_CENTER, CURRENCY, MIS_CURRENCY, ACCRUAL_STATUS_NT, ACCRUAL_STATUS, CREDIT_LINE," +
		"POOL_CODE, SOURCE_ID_NT, SOURCE_ID, RECORD_TYPE_NT, RECORD_TYPE, ORIGINAL_OUC, PROFIT_LOSS_LCY," +
		"EOP_BALANCE_FCY, EOP_BALANCE_LCY, AVG_BALANCE_DR_LCY, AVG_BALANCE_CR_LCY, FLOATING_POOL_DR_LCY, " +
		"FLOATING_POOL_CR_LCY, CORRES_POOL_DR_LCY, CORRES_POOL_CR_LCY, RESERVE_ASSET_COST_LCY," +
		"FINANCIAL_ATTRIBUTE_1, FINANCIAL_ATTRIBUTE_2, FINANCIAL_ATTRIBUTE_3, SOURCE_FLAG," +
		"MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION FROM FIN_ADJ_POSTINGS TAPPR " +
		"WHERE COUNTRY = ? AND LE_BOOK = ? AND YEAR_MONTH = ? AND ADJ_SOURCE = ? AND ADJ_REFERENCE = ? AND ADJ_ID = ?) ";

		Object args[] = {vObject.getActionId(),	vObject.getCountry(), vObject.getLeBook(), vObject.getYearMonth(), vObject.getAdjSource(),
			 vObject.getAdjReference(),vObject.getAdjId()};

		return getJdbcTemplate().update(query,args);
	}	

	public int doUpdatePostingCount(FinAdjPostingsVb vObject){
		String query = " UPDATE FIN_ADJ_DETAILS SET "+
				" POSTINGS_COUNT=(SELECT ISNULL(count(FAP.SEQUENCE_FA),0) AS COUNT"+
				" FROM FIN_ADJ_POSTINGS FAP WHERE COUNTRY = FAP.COUNTRY AND "+
				" LE_BOOK = FAP.LE_BOOK AND Year_Month = FAP.Year_Month  And FAP.Adj_Source = Adj_Source "+
				" And Adj_Reference = FAP.Adj_Reference And Adj_Id = FAP.Adj_Id) ,BATCH_TOTAL_AMOUNT =  "+
				" (SELECT ISNULL(sum(ISNULL(FAP.profit_loss_lcy,0))+sum(ISNULL(FAP.eop_balance_lcy,0)),0) AS BATCH_TOTAL "+
				" FROM FIN_ADJ_POSTINGS FAP WHERE COUNTRY = FAP.COUNTRY AND LE_BOOK = FAP.LE_BOOK AND "+
				" Year_Month = FAP.Year_Month And FAP.Adj_Source = Adj_Source "+
				" And Adj_Reference = FAP.Adj_Reference And Adj_Id = FAP.Adj_Id) "+
				" WHERE COUNTRY= ? AND LE_BOOK = ? AND Year_Month = ? And Adj_Source = ?  "+
				" And Adj_Reference = ? And Adj_Id = ? ";

		Object args[] = {vObject.getCountry(),vObject.getLeBook(),vObject.getYearMonth(),vObject.getAdjSource(),vObject.getAdjReference(), 
		vObject.getAdjId()};

		return getJdbcTemplate().update(query,args);
	}
	
	@Override
	protected ExceptionCode doDeleteApprRecordForNonTrans(FinAdjPostingsVb vObject) throws RuntimeCustomException  {
		List<FinAdjPostingsVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		strApproveOperation = "Delete"; 
		strErrorDesc  = "";
		strCurrentOperation = "Delete";
		setServiceDefaults();
		vObject.setMaker(getIntCurrentUserId());
		if("RUNNING".equalsIgnoreCase(getBuildStatus(vObject))){
			exceptionCode = getResultObject(Constants.BUILD_IS_RUNNING);
			throw buildRuntimeCustomException(exceptionCode);
		}
		collTemp = selectApprovedRecord(vObject);
		if (collTemp == null){
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		// Even if record is not there in Appr. table reject the record
		if (collTemp.size() == 0){
			exceptionCode = getResultObject(Constants.ATTEMPT_TO_DELETE_UNEXISTING_RECORD);
			throw buildRuntimeCustomException(exceptionCode);
		}
		retVal = doDeleteAppr(vObject);
		if (retVal == 0){
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		retVal = doUpdatePostingCount(vObject);
		if (retVal <=0){
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}		
		return exceptionCode = getResultObject(Constants.SUCCESSFUL_OPERATION);
	}	
	@Transactional(rollbackForClassName={"com.vision.exception.RuntimeCustomException"})
	public ExceptionCode doInsertRecordUpl(ArrayList<FinAdjPostingsVb> vPOObjects) throws RuntimeCustomException {
		ExceptionCode exceptionCode = null;
		strErrorDesc  = "";
		setServiceDefaults();
		try {
			if(vPOObjects != null){
				for (FinAdjPostingsVb vObjectlocal: vPOObjects) {
					retVal = doInsertionUplRecord(vObjectlocal);
					if (retVal <= 0){
						throw buildRuntimeCustomException(getResultObject(Constants.ERRONEOUS_OPERATION));
					}
				}
			}
			return getResultObject(Constants.SUCCESSFUL_OPERATION);
		}catch (RuntimeCustomException rcException) {
			throw rcException;
		}catch (UncategorizedSQLException uSQLEcxception) {
			strErrorDesc = parseErrorMsg(uSQLEcxception);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}catch(Exception ex){
			logger.error("Error in Add.",ex);
			strErrorDesc = ex.getMessage();
			strErrorDesc = parseErrorMsg(ex);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}
	}	
	public ExceptionCode addOrUpdatePORecords(ArrayList<FinAdjPostingsVb> pPOObjects,String operation){
		ExceptionCode exceptionCode  = null;
		FinAdjHeadersVb vObject = null;
		FinAdjPostingsVb lTmpPostingVb = null;
		int currentUserId = SessionContextHolder.getContext().getVisionId();
		try
		{	
			lTmpPostingVb = pPOObjects.get(0);			
			vObject = getHeaderForPosting(lTmpPostingVb);			
			if(vObject==null){
				exceptionCode = CommonUtils.getResultObject(CommonUtils.getResourceManger().getString("finAdjPostings"), Constants.ERRONEOUS_OPERATION, operation, "");
				return exceptionCode;
			}
			vObject.setActionId("SC"+currentUserId);
			doDeleteUplRecords(vObject);
			vObject.setNewRecordFlag("N");
			vObject.setBulkUpdateFlag("Y");
			vObject.setLineNumber("0");
			getFinAdjHeadersDao().doDeleteUplRecords(vObject);
			exceptionCode=getFinAdjHeadersDao().doInsertRecordUpl(vObject);
			if(exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				doDeleteUplRecords(vObject);
				return exceptionCode;
			}
			exceptionCode=doInsertRecordUpl(pPOObjects);
			if(exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				doDeleteUplRecords(vObject);
				return exceptionCode;
			}			
			getFinAdjHeadersDao().deleteErrors(vObject);
			vObject.setValidationFlag("N");
			vObject.setPartialFlag("N");
			vObject.setVerifierFlag("N");
			vObject.setVerifier(currentUserId);			
			vObject = getFinAdjHeadersDao().callProcedureValidation(vObject);
			if(vObject==null){
				exceptionCode = CommonUtils.getResultObject(CommonUtils.getResourceManger().getString("finAdjPostings"), Constants.ERRONEOUS_OPERATION, operation, "");
				exceptionCode.setOtherInfo(vObject);
				return exceptionCode;
			}
			if("E".equals(vObject.getStatus()) || "W".equals(vObject.getStatus())){
				vObject.setFinAdjHeadersStatus(20);
			}else if(!"F".equals(vObject.getStatus())){
				vObject.setFinAdjHeadersStatus(30);
			}	
			if("F".equals(vObject.getStatus()) ||"E".equals(vObject.getStatus()) || "W".equals(vObject.getStatus())){
				strErrorDesc +=" "+vObject.getErrorMsg();
				exceptionCode = CommonUtils.getResultObject(CommonUtils.getResourceManger().getString("finAdjPostings"), Constants.WE_HAVE_ERROR_DESCRIPTION, operation, strErrorDesc);
				exceptionCode.setOtherInfo(vObject);
				return exceptionCode;
			}else{
				exceptionCode = CommonUtils.getResultObject(CommonUtils.getResourceManger().getString("finAdjPostings"), Constants.SUCCESSFUL_OPERATION, operation, "");
			}
			
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Insert Exception " + rex.getCode().getErrorMsg());
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}
	}
	public FinAdjHeadersDao getFinAdjHeadersDao() {
		return finAdjHeadersDao;
	}
	public void setFinAdjHeadersDao(FinAdjHeadersDao finAdjHeadersDao) {
		this.finAdjHeadersDao = finAdjHeadersDao;
	}
	private FinAdjHeadersVb getHeaderForPosting(FinAdjPostingsVb vPostingVb){
		FinAdjHeadersVb vObject = new FinAdjHeadersVb();
		vObject.setCountry(vPostingVb.getCountry());
		vObject.setLeBook(vPostingVb.getLeBook());
		vObject.setYearMonth(vPostingVb.getYearMonth());
		vObject.setAdjReference(vPostingVb.getAdjReference());
		vObject.setAdjSource(vPostingVb.getAdjSource());
		Collection collTemp = getFinAdjHeadersDao().getQueryResults(vObject,0);
		if(collTemp == null || collTemp.isEmpty())
				return null;
		return (FinAdjHeadersVb)((ArrayList)collTemp).get(0);
	}	
	@Transactional(rollbackForClassName={"com.vision.exception.RuntimeCustomException"})
	public void doDeleteUplRecords(FinAdjHeadersVb vObject) {
		try {
			doDeleteUplRecordsForUser(vObject);
			getFinAdjDetailsDao().doDeleteUplRecordsForUser(vObject);
			getFinAdjHeadersDao().doDeleteUplRecordsForUser(vObject);
		}catch(Exception ex){
			//Do nothing
		}
	}
	public FinAdjDetailsDao getFinAdjDetailsDao() {
		return finAdjDetailsDao;
	}
	public void setFinAdjDetailsDao(FinAdjDetailsDao finAdjDetailsDao) {
		this.finAdjDetailsDao = finAdjDetailsDao;
	}

}
