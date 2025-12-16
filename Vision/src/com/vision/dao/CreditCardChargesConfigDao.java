package com.vision.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Vector;

import org.springframework.jdbc.core.RowMapper;

import com.vision.authentication.SessionContextHolder;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.ValidationUtil;
import com.vision.vb.CreditCardChargesConfigVb;

public class CreditCardChargesConfigDao extends AbstractDao<CreditCardChargesConfigVb> {
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				CreditCardChargesConfigVb creditCardChargesConfigVb = new CreditCardChargesConfigVb();
				creditCardChargesConfigVb.setCountry(rs.getString("COUNTRY"));
				creditCardChargesConfigVb.setLeBook(rs.getString("LE_BOOK"));
				creditCardChargesConfigVb.setProductCode(rs.getString("PRODUCT_CODE"));
				creditCardChargesConfigVb.setProductCodeDesc(rs.getString("PRODUCT_CODE_DESC"));
				creditCardChargesConfigVb.setCurrency(rs.getString("CURRENCY"));
				if(rs.getString("STANDARD_JOINING_FEE")!=null)
				creditCardChargesConfigVb.setStandardJoiningFee(rs.getString("STANDARD_JOINING_FEE"));
				creditCardChargesConfigVb.setStandardJoiningFeeDesc(rs.getString("S_JOINING_FEE_DESC"));
				if(rs.getString("STANDARD_ANNUAL_FEE")!=null)
				creditCardChargesConfigVb.setStandardAnnualFee(rs.getString("STANDARD_ANNUAL_FEE"));
				creditCardChargesConfigVb.setStandardAnnualFeeDesc(rs.getString("S_ANNUAL_FEE_DESC"));
				if(rs.getString("STANDARD_ADD_CARD_JOINING_FEE")!=null)
				creditCardChargesConfigVb.setStandardAddCardJoiningFee(rs.getString("STANDARD_ADD_CARD_JOINING_FEE"));
				creditCardChargesConfigVb.setStandardAddCardJoiningFeeDesc(rs.getString("S_ADD_CARD_JOINING_FEE_DESC"));
				if(rs.getString("STANDARD_ADD_CARD_ANNUAL_FEE")!=null)
				creditCardChargesConfigVb.setStandardAddCardAnnualFee(rs.getString("STANDARD_ADD_CARD_ANNUAL_FEE"));
				creditCardChargesConfigVb.setStandardAddCardAnnualFeeDesc(rs.getString("S_ADD_CARD_ANNUAL_FEE_DESC"));
				if(rs.getString("FINANCE_CHARGES")!=null)
				creditCardChargesConfigVb.setFinanceCharges(rs.getString("FINANCE_CHARGES"));
				creditCardChargesConfigVb.setFinanceChargesDesc(rs.getString("F_CHARGES_DESC"));
				if(rs.getString("CASH_WITHDRAWAL_FEE")!=null)
				creditCardChargesConfigVb.setCashWithdrawalFee(rs.getString("CASH_WITHDRAWAL_FEE"));
				creditCardChargesConfigVb.setCashWithdrawalFeeDesc(rs.getString("C_WITHDRAWAL_FEE_DESC"));
				if(rs.getString("CASH_PAYMENT_FEE")!=null)
				creditCardChargesConfigVb.setCashPaymentFee(rs.getString("CASH_PAYMENT_FEE"));
				creditCardChargesConfigVb.setCashPaymentFeeDesc(rs.getString("C_PAYMENT_FEE_DESC"));
				if(rs.getString("CARD_REPLACEMENT_FEE")!=null)
				creditCardChargesConfigVb.setCardReplacementFee(rs.getString("CARD_REPLACEMENT_FEE"));
				creditCardChargesConfigVb.setCardReplacementFeeDesc(rs.getString("C_REPLACEMENT_FEE_DESC"));
				if(rs.getString("DUPLICATE_STATEMENT_FEE")!=null)
				creditCardChargesConfigVb.setDuplicateStatementFee(rs.getString("DUPLICATE_STATEMENT_FEE"));
				creditCardChargesConfigVb.setDuplicateStatementFeeDesc(rs.getString("D_STATEMENT_FEE_DESC"));
				if(rs.getString("EMERGENCY_CARD_REPLACEMENT_FEE")!=null)
				creditCardChargesConfigVb.setEmergencyCardReplacementFee(rs.getString("EMERGENCY_CARD_REPLACEMENT_FEE"));
				creditCardChargesConfigVb.setEmergencyCardReplacementFeeDesc(rs.getString("E_CARD_REPLACEMENT_FEE_DESC"));
				if(rs.getString("LATE_PAYMENT_FEE")!=null)
				creditCardChargesConfigVb.setLatePaymentFee(rs.getString("LATE_PAYMENT_FEE"));
				creditCardChargesConfigVb.setLatePaymentFeeDesc(rs.getString("L_PAYMENT_FEE_DESC"));
				if(rs.getString("OVER_LIMIT_PENALITY_FEE")!=null)
				creditCardChargesConfigVb.setOverLimitPenalityFee(rs.getString("OVER_LIMIT_PENALITY_FEE"));
				creditCardChargesConfigVb.setOverLimitPenalityFeeDesc(rs.getString("O_LIMIT_PENALITY_FEE_DESC"));
				if(rs.getString("CHARGE_SLIP_RETRIEVAL_FEE")!=null)
				creditCardChargesConfigVb.setChargeSlipRetrievalFee(rs.getString("CHARGE_SLIP_RETRIEVAL_FEE"));
				creditCardChargesConfigVb.setChargeSlipRetrievalFeeDesc(rs.getString("C_SLIP_RETRIEVAL_FEE_DESC"));
				if(rs.getString("CHEQUE_RETURN_FEE")!=null)
				creditCardChargesConfigVb.setChequeReturnFee(rs.getString("CHEQUE_RETURN_FEE"));
				creditCardChargesConfigVb.setChequeReturnFeeDesc(rs.getString("C_RETURN_FEE_DESC"));
				if(rs.getString("FOREIGN_CURRENCY_TRANS_FEE")!=null)
				creditCardChargesConfigVb.setForeignCurrencyTransFee(rs.getString("FOREIGN_CURRENCY_TRANS_FEE"));
				creditCardChargesConfigVb.setForeignCurrencyTransFeeDesc(rs.getString("F_CURRENCY_TRANS_FEE_DESC"));
				if(rs.getString("MOBILE_ALERT_TRANS_FEE")!=null)
				creditCardChargesConfigVb.setMobileAlertTransFee(rs.getString("MOBILE_ALERT_TRANS_FEE"));
				creditCardChargesConfigVb.setMobileAlertTransFeeDesc(rs.getString("M_ALERT_TRANS_FEE_DESC"));
				if(rs.getString("HOTLISTING_CHARGES_FEE")!=null)
				creditCardChargesConfigVb.setHotlistingChargesFee(rs.getString("HOTLISTING_CHARGES_FEE"));
				creditCardChargesConfigVb.setHotlistingChargesFeeDesc(rs.getString("H_CHARGES_FEE_DESC"));
				if(rs.getString("BALANCE_EQUIRE_CHARGES_FEE")!=null)
				creditCardChargesConfigVb.setBalanceEquireChargesFee(rs.getString("BALANCE_EQUIRE_CHARGES_FEE"));
				creditCardChargesConfigVb.setBalanceEquireChargesFeeDesc(rs.getString("B_EQUIRE_CHARGES_FEE_DESC"));
				creditCardChargesConfigVb.setCreditCardChagesStatusNt(rs.getInt("CREDIT_CARD_CHAGES_STATUS_NT"));
				creditCardChargesConfigVb.setCreditCardChagesStatus(rs.getInt("CREDIT_CARD_CHAGES_STATUS"));
				creditCardChargesConfigVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				creditCardChargesConfigVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				creditCardChargesConfigVb.setMaker(rs.getLong("MAKER"));
				creditCardChargesConfigVb.setVerifier(rs.getLong("VERIFIER"));
				creditCardChargesConfigVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				creditCardChargesConfigVb.setDateCreation(rs.getString("DATE_CREATION"));
				creditCardChargesConfigVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				return creditCardChargesConfigVb;
			}
		};
		return mapper;
	}
	
	public List<CreditCardChargesConfigVb> getQueryPopupResults(CreditCardChargesConfigVb dObj){
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select  TAppr.COUNTRY, TAppr.LE_BOOK, TAppr.PRODUCT_CODE,"
				+ "(SELECT PRODUCT_DESCRIPTION FROM PRODUCT_CODES WHERE TAppr.PRODUCT_CODE = PRODUCT) PRODUCT_CODE_DESC, TAppr.CURRENCY,"
				+ " TAppr.STANDARD_JOINING_FEE,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TAppr.STANDARD_JOINING_FEE = CHARGE_ID) S_JOINING_FEE_DESC,"
				+ " TAppr.STANDARD_ANNUAL_FEE,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TAppr.STANDARD_ANNUAL_FEE = CHARGE_ID) S_ANNUAL_FEE_DESC,"
				+ " TAppr.STANDARD_ADD_CARD_JOINING_FEE,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TAppr.STANDARD_ADD_CARD_JOINING_FEE = CHARGE_ID) S_ADD_CARD_JOINING_FEE_DESC,"
				+ " TAppr.STANDARD_ADD_CARD_ANNUAL_FEE,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TAppr.STANDARD_ADD_CARD_ANNUAL_FEE = CHARGE_ID) S_ADD_CARD_ANNUAL_FEE_DESC,"
				+ " TAppr.FINANCE_CHARGES,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TAppr.FINANCE_CHARGES = CHARGE_ID) F_CHARGES_DESC,"
				+ " TAppr.CASH_WITHDRAWAL_FEE,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TAppr.CASH_WITHDRAWAL_FEE = CHARGE_ID) C_WITHDRAWAL_FEE_DESC,"
				+ " TAppr.CASH_PAYMENT_FEE,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TAppr.CASH_PAYMENT_FEE = CHARGE_ID) C_PAYMENT_FEE_DESC,"
				+ " TAppr.CARD_REPLACEMENT_FEE,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TAppr.CARD_REPLACEMENT_FEE = CHARGE_ID) C_REPLACEMENT_FEE_DESC,"
				+ " TAppr.DUPLICATE_STATEMENT_FEE,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TAppr.DUPLICATE_STATEMENT_FEE = CHARGE_ID) D_STATEMENT_FEE_DESC,"
				+ " TAppr.EMERGENCY_CARD_REPLACEMENT_FEE,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TAppr.EMERGENCY_CARD_REPLACEMENT_FEE = CHARGE_ID) E_CARD_REPLACEMENT_FEE_DESC,"
				+ " TAppr.LATE_PAYMENT_FEE,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TAppr.LATE_PAYMENT_FEE = CHARGE_ID) L_PAYMENT_FEE_DESC,"
				+ " TAppr.OVER_LIMIT_PENALITY_FEE,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TAppr.OVER_LIMIT_PENALITY_FEE = CHARGE_ID) O_LIMIT_PENALITY_FEE_DESC,"
				+ " TAppr.CHARGE_SLIP_RETRIEVAL_FEE,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TAppr.CHARGE_SLIP_RETRIEVAL_FEE = CHARGE_ID) C_SLIP_RETRIEVAL_FEE_DESC,"
				+ " TAppr.CHEQUE_RETURN_FEE,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TAppr.CHEQUE_RETURN_FEE = CHARGE_ID) C_RETURN_FEE_DESC,"
				+ " TAppr.FOREIGN_CURRENCY_TRANS_FEE,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TAppr.FOREIGN_CURRENCY_TRANS_FEE = CHARGE_ID) F_CURRENCY_TRANS_FEE_DESC,"
				+ " TAppr.MOBILE_ALERT_TRANS_FEE,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TAppr.MOBILE_ALERT_TRANS_FEE = CHARGE_ID) M_ALERT_TRANS_FEE_DESC,"
				+ " TAppr.HOTLISTING_CHARGES_FEE,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TAppr.HOTLISTING_CHARGES_FEE = CHARGE_ID) H_CHARGES_FEE_DESC,"
				+ " TAppr.BALANCE_EQUIRE_CHARGES_FEE,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TAppr.BALANCE_EQUIRE_CHARGES_FEE = CHARGE_ID) B_EQUIRE_CHARGES_FEE_DESC,"
				+ " TAppr.CREDIT_CARD_CHAGES_STATUS_NT, TAppr.CREDIT_CARD_CHAGES_STATUS, TAppr.MAKER, TAppr.VERIFIER, TAppr.INTERNAL_STATUS, TAppr.RECORD_INDICATOR_NT,"
				+ " TAppr.RECORD_INDICATOR, Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,"
				+ "Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION"
				+ " FROM CR_CARD_CHARGES_CONFIG TAppr"); 
		String strWhereNotExists = new String( " Not Exists (Select 'X' From CR_CARD_CHARGES_CONFIG_PEND TPend Where TPend.COUNTRY = TAppr.COUNTRY AND "
				+ " TPend.LE_BOOK = TAppr.LE_BOOK AND TPend.PRODUCT_CODE = TAppr.PRODUCT_CODE AND TPend.CURRENCY = TAppr.CURRENCY)");
		StringBuffer strBufPending = new StringBuffer("Select  TPend.COUNTRY, TPend.LE_BOOK, TPend.PRODUCT_CODE,"
				+ "(SELECT PRODUCT_DESCRIPTION FROM PRODUCT_CODES WHERE TPend.PRODUCT_CODE = PRODUCT) PRODUCT_CODE_DESC, TPend.CURRENCY,"
				+ " TPend.STANDARD_JOINING_FEE,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TPend.STANDARD_JOINING_FEE = CHARGE_ID) S_JOINING_FEE_DESC,"
				+ " TPend.STANDARD_ANNUAL_FEE,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TPend.STANDARD_ANNUAL_FEE = CHARGE_ID) S_ANNUAL_FEE_DESC,"
				+ " TPend.STANDARD_ADD_CARD_JOINING_FEE,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TPend.STANDARD_ADD_CARD_JOINING_FEE = CHARGE_ID) S_ADD_CARD_JOINING_FEE_DESC,"
				+ " TPend.STANDARD_ADD_CARD_ANNUAL_FEE,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TPend.STANDARD_ADD_CARD_ANNUAL_FEE = CHARGE_ID) S_ADD_CARD_ANNUAL_FEE_DESC,"
				+ " TPend.FINANCE_CHARGES,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TPend.FINANCE_CHARGES = CHARGE_ID) F_CHARGES_DESC,"
				+ " TPend.CASH_WITHDRAWAL_FEE,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TPend.CASH_WITHDRAWAL_FEE = CHARGE_ID) C_WITHDRAWAL_FEE_DESC,"
				+ " TPend.CASH_PAYMENT_FEE,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TPend.CASH_PAYMENT_FEE = CHARGE_ID) C_PAYMENT_FEE_DESC,"
				+ " TPend.CARD_REPLACEMENT_FEE,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TPend.CARD_REPLACEMENT_FEE = CHARGE_ID) C_REPLACEMENT_FEE_DESC,"
				+ " TPend.DUPLICATE_STATEMENT_FEE,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TPend.DUPLICATE_STATEMENT_FEE = CHARGE_ID) D_STATEMENT_FEE_DESC,"
				+ " TPend.EMERGENCY_CARD_REPLACEMENT_FEE,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TPend.EMERGENCY_CARD_REPLACEMENT_FEE = CHARGE_ID) E_CARD_REPLACEMENT_FEE_DESC,"
				+ " TPend.LATE_PAYMENT_FEE,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TPend.LATE_PAYMENT_FEE = CHARGE_ID) L_PAYMENT_FEE_DESC,"
				+ " TPend.OVER_LIMIT_PENALITY_FEE,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TPend.OVER_LIMIT_PENALITY_FEE = CHARGE_ID) O_LIMIT_PENALITY_FEE_DESC,"
				+ " TPend.CHARGE_SLIP_RETRIEVAL_FEE,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TPend.CHARGE_SLIP_RETRIEVAL_FEE = CHARGE_ID) C_SLIP_RETRIEVAL_FEE_DESC,"
				+ " TPend.CHEQUE_RETURN_FEE,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TPend.CHEQUE_RETURN_FEE = CHARGE_ID) C_RETURN_FEE_DESC,"
				+ " TPend.FOREIGN_CURRENCY_TRANS_FEE,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TPend.FOREIGN_CURRENCY_TRANS_FEE = CHARGE_ID) F_CURRENCY_TRANS_FEE_DESC,"
				+ " TPend.MOBILE_ALERT_TRANS_FEE,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TPend.MOBILE_ALERT_TRANS_FEE = CHARGE_ID) M_ALERT_TRANS_FEE_DESC,"
				+ " TPend.HOTLISTING_CHARGES_FEE,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TPend.HOTLISTING_CHARGES_FEE = CHARGE_ID) H_CHARGES_FEE_DESC,"
				+ " TPend.BALANCE_EQUIRE_CHARGES_FEE,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TPend.BALANCE_EQUIRE_CHARGES_FEE = CHARGE_ID) B_EQUIRE_CHARGES_FEE_DESC,"
				+ " TPend.CREDIT_CARD_CHAGES_STATUS_NT, TPend.CREDIT_CARD_CHAGES_STATUS, TPend.MAKER, TPend.VERIFIER, TPend.INTERNAL_STATUS, TPend.RECORD_INDICATOR_NT,"
				+ " TPend.RECORD_INDICATOR, Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,"
				+ "Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION"
				+ " FROM CR_CARD_CHARGES_CONFIG_PEND TPend");
		
		try
		{
			
			//check if the column [COUNTRY] should be included in the query
			if (ValidationUtil.isValid(dObj.getCountry())){
				params.addElement(dObj.getCountry().toUpperCase());
				CommonUtils.addToQuery("TAppr.COUNTRY = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.COUNTRY = ?", strBufPending);
			}

			//check if the column [LE_BOOK] should be included in the query
			if (ValidationUtil.isValid(dObj.getLeBook())){
				params.addElement(dObj.getLeBook().toUpperCase());
				CommonUtils.addToQuery("TAppr.LE_BOOK = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.LE_BOOK = ?", strBufPending);
			}
			
			//check if the column [PRODUCT_CODE] should be included in the query
			if (ValidationUtil.isValid(dObj.getProductCode())){
				params.addElement("%" + dObj.getProductCode().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.PRODUCT_CODE) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.PRODUCT_CODE) LIKE ?", strBufPending);
			}
			
			//check if the column [CURRENCY] should be included in the query
			if (ValidationUtil.isValid(dObj.getCurrency())){
				params.addElement(dObj.getCurrency().toUpperCase());
				CommonUtils.addToQuery("TAppr.CURRENCY = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CURRENCY) = ?", strBufPending);
			}
			
			//check if the column [Standard_Joining_Fee] should be included in the query
			if (ValidationUtil.isValid(dObj.getStandardJoiningFee())){
				params.addElement(dObj.getStandardJoiningFee().toUpperCase());
				CommonUtils.addToQuery("TAppr.Standard_Joining_Fee = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.Standard_Joining_Fee) = ?", strBufPending);
			}
			
			//check if the column [Standard_Annual_Fee] should be included in the query
			if (ValidationUtil.isValid(dObj.getStandardAnnualFee())){
				params.addElement(dObj.getStandardAnnualFee().toUpperCase());
				CommonUtils.addToQuery("TAppr.Standard_Annual_Fee = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.Standard_Annual_Fee) = ?", strBufPending);
			}
			
			//check if the column [Standard_Add_Card_Joining_Fee] should be included in the query
			if (ValidationUtil.isValid(dObj.getStandardAddCardJoiningFee())){
				params.addElement(dObj.getStandardAddCardJoiningFee().toUpperCase());
				CommonUtils.addToQuery("TAppr.Standard_Add_Card_Joining_Fee = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.Standard_Add_Card_Joining_Fee) = ?", strBufPending);
			}
			
			//check if the column [Standard_Add_Card_Annual_Fee] should be included in the query
			if (ValidationUtil.isValid(dObj.getStandardAddCardAnnualFee())){
				params.addElement(dObj.getStandardAddCardAnnualFee().toUpperCase());
				CommonUtils.addToQuery("TAppr.Standard_Add_Card_Annual_Fee = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.Standard_Add_Card_Annual_Fee) = ?", strBufPending);
			}
			
			//check if the column [Finance_Charges] should be included in the query
			if (ValidationUtil.isValid(dObj.getFinanceCharges())){
				params.addElement(dObj.getFinanceCharges().toUpperCase());
				CommonUtils.addToQuery("TAppr.Finance_Charges = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.Finance_Charges) = ?", strBufPending);
			}
			
			//check if the column [Cash_Withdrawal_Fee] should be included in the query
			if (ValidationUtil.isValid(dObj.getCashWithdrawalFee())){
				params.addElement(dObj.getCashWithdrawalFee().toUpperCase());
				CommonUtils.addToQuery("TAppr.Cash_Withdrawal_Fee = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.Cash_Withdrawal_Fee) = ?", strBufPending);
			}
			
			//check if the column [Cash_Payment_Fee] should be included in the query
			if (ValidationUtil.isValid(dObj.getCashPaymentFee())){
				params.addElement(dObj.getCashPaymentFee().toUpperCase());
				CommonUtils.addToQuery("TAppr.Cash_Payment_Fee = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.Cash_Payment_Fee) = ?", strBufPending);
			}
			
			//check if the column [Card_Replacement_Fee] should be included in the query
			if (ValidationUtil.isValid(dObj.getCardReplacementFee())){
				params.addElement(dObj.getCardReplacementFee().toUpperCase());
				CommonUtils.addToQuery("TAppr.Card_Replacement_Fee = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.Card_Replacement_Fee) = ?", strBufPending);
			}
			
			//check if the column [Duplicate_Statement_Fee] should be included in the query
			if (ValidationUtil.isValid(dObj.getDuplicateStatementFee())){
				params.addElement(dObj.getDuplicateStatementFee().toUpperCase());
				CommonUtils.addToQuery("TAppr.Duplicate_Statement_Fee = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.Duplicate_Statement_Fee) = ?", strBufPending);
			}
			
			//check if the column [Emergency_Card_Replacement_Fee] should be included in the query
			if (ValidationUtil.isValid(dObj.getEmergencyCardReplacementFee())){
				params.addElement(dObj.getEmergencyCardReplacementFee().toUpperCase());
				CommonUtils.addToQuery("TAppr.Emergency_Card_Replacement_Fee = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.Emergency_Card_Replacement_Fee) = ?", strBufPending);
			}
			
			//check if the column [Late_Payment_Fee] should be included in the query
			if (ValidationUtil.isValid(dObj.getLatePaymentFee())){
				params.addElement(dObj.getLatePaymentFee().toUpperCase());
				CommonUtils.addToQuery("TAppr.Late_Payment_Fee = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.Late_Payment_Fee) = ?", strBufPending);
			}
			
			//check if the column [Over_Limit_Penality_Fee] should be included in the query
			if (ValidationUtil.isValid(dObj.getOverLimitPenalityFee())){
				params.addElement(dObj.getOverLimitPenalityFee().toUpperCase());
				CommonUtils.addToQuery("TAppr.Over_Limit_Penality_Fee = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.Over_Limit_Penality_Fee) = ?", strBufPending);
			}
			
			//check if the column [Charge_Slip_Retrieval_Fee] should be included in the query
			if (ValidationUtil.isValid(dObj.getChargeSlipRetrievalFee())){
				params.addElement(dObj.getChargeSlipRetrievalFee().toUpperCase());
				CommonUtils.addToQuery("TAppr.Charge_Slip_Retrieval_Fee = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.Charge_Slip_Retrieval_Fee) = ?", strBufPending);
			}
			
			//check if the column [Cheque_Return_Fee] should be included in the query
			if (ValidationUtil.isValid(dObj.getChequeReturnFee())){
				params.addElement(dObj.getChequeReturnFee().toUpperCase());
				CommonUtils.addToQuery("TAppr.Cheque_Return_Fee = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.Cheque_Return_Fee) = ?", strBufPending);
			}
			
			//check if the column [Foreign_Currency_Trans_Fee] should be included in the query
			if (ValidationUtil.isValid(dObj.getForeignCurrencyTransFee())){
				params.addElement(dObj.getForeignCurrencyTransFee().toUpperCase());
				CommonUtils.addToQuery("TAppr.Foreign_Currency_Trans_Fee = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.Foreign_Currency_Trans_Fee) = ?", strBufPending);
			}
			
			//check if the column [Mobile_Alert_Trans_Fee] should be included in the query
			if (ValidationUtil.isValid(dObj.getMobileAlertTransFee())){
				params.addElement(dObj.getMobileAlertTransFee().toUpperCase());
				CommonUtils.addToQuery("TAppr.Mobile_Alert_Trans_Fee = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.Mobile_Alert_Trans_Fee) = ?", strBufPending);
			}
			
			//check if the column [Hotlisting_Charges_Fee] should be included in the query
			if (ValidationUtil.isValid(dObj.getHotlistingChargesFee())){
				params.addElement(dObj.getHotlistingChargesFee().toUpperCase());
				CommonUtils.addToQuery("TAppr.Hotlisting_Charges_Fee = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.Hotlisting_Charges_Fee) = ?", strBufPending);
			}
			
			//check if the column [Balance_Equire_Charges_Fee] should be included in the query
			if (ValidationUtil.isValid(dObj.getBalanceEquireChargesFee())){
				params.addElement(dObj.getBalanceEquireChargesFee().toUpperCase());
				CommonUtils.addToQuery("TAppr.Balance_Equire_Charges_Fee = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.Balance_Equire_Charges_Fee) = ?", strBufPending);
			}
			
			//check if the column [RECORD_INDICATOR] should be included in the query
			if (dObj.getRecordIndicator() != -1){
				if (dObj.getRecordIndicator() > 3){
					params.addElement(new Integer(0));
					CommonUtils.addToQuery("TAppr.RECORD_INDICATOR > ?", strBufApprove);
					CommonUtils.addToQuery("TPend.RECORD_INDICATOR > ?", strBufPending);
				}else{
					params.addElement(new Integer(dObj.getRecordIndicator()));
					CommonUtils.addToQuery("TAppr.RECORD_INDICATOR = ?", strBufApprove);
					CommonUtils.addToQuery("TPend.RECORD_INDICATOR = ?", strBufPending);
				}
			}
			String orderBy=" Order By COUNTRY, CURRENCY, LE_BOOK, PRODUCT_CODE ";
			return getQueryPopupResults(dObj,strBufPending, strBufApprove, strWhereNotExists, orderBy, params);
			
		}catch(Exception ex){
			
			ex.printStackTrace();
			logger.error(((strBufApprove==null)? "strBufApprove is Null":strBufApprove.toString()));
			logger.error("UNION");
			logger.error(((strBufPending==null)? "strBufPending is Null":strBufPending.toString()));

			if (params != null)
				for(int i=0 ; i< params.size(); i++)
					logger.error("objParams[" + i + "]" + params.get(i).toString());
			return null;

		}
	}


	public List<CreditCardChargesConfigVb> getQueryResults(CreditCardChargesConfigVb dObj, int intStatus){
		setServiceDefaults();
		List<CreditCardChargesConfigVb> collTemp = null;
		final int intKeyFieldsCount = 4;
		String strQueryAppr = new String("Select  TAppr.COUNTRY, TAppr.LE_BOOK, TAppr.PRODUCT_CODE,"
				+ "(SELECT PRODUCT_DESCRIPTION FROM PRODUCT_CODES WHERE TAppr.PRODUCT_CODE = PRODUCT) PRODUCT_CODE_DESC,TAppr.CURRENCY,"
				+ " TAppr.STANDARD_JOINING_FEE,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TAppr.STANDARD_JOINING_FEE = CHARGE_ID) S_JOINING_FEE_DESC,"
				+ "TAppr.STANDARD_ANNUAL_FEE,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TAppr.STANDARD_ANNUAL_FEE = CHARGE_ID) S_ANNUAL_FEE_DESC,"
				+ "TAppr.STANDARD_ADD_CARD_JOINING_FEE,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TAppr.STANDARD_ADD_CARD_JOINING_FEE = CHARGE_ID) S_ADD_CARD_JOINING_FEE_DESC,"
				+ "TAppr.STANDARD_ADD_CARD_ANNUAL_FEE,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TAppr.STANDARD_ADD_CARD_ANNUAL_FEE = CHARGE_ID) S_ADD_CARD_ANNUAL_FEE_DESC,"
				+ "TAppr.FINANCE_CHARGES,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TAppr.FINANCE_CHARGES = CHARGE_ID) F_CHARGES_DESC,"
				+ "TAppr.CASH_WITHDRAWAL_FEE,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TAppr.CASH_WITHDRAWAL_FEE = CHARGE_ID) C_WITHDRAWAL_FEE_DESC,"
				+ "TAppr.CASH_PAYMENT_FEE,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TAppr.CASH_PAYMENT_FEE = CHARGE_ID) C_PAYMENT_FEE_DESC,"
				+ "TAppr.CARD_REPLACEMENT_FEE,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TAppr.CARD_REPLACEMENT_FEE = CHARGE_ID) C_REPLACEMENT_FEE_DESC,"
				+ "TAppr.DUPLICATE_STATEMENT_FEE,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TAppr.DUPLICATE_STATEMENT_FEE = CHARGE_ID) D_STATEMENT_FEE_DESC,"
				+ "TAppr.EMERGENCY_CARD_REPLACEMENT_FEE,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TAppr.EMERGENCY_CARD_REPLACEMENT_FEE = CHARGE_ID) E_CARD_REPLACEMENT_FEE_DESC,"
				+ "TAppr.LATE_PAYMENT_FEE,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TAppr.LATE_PAYMENT_FEE = CHARGE_ID) L_PAYMENT_FEE_DESC,"
				+ "TAppr.OVER_LIMIT_PENALITY_FEE,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TAppr.OVER_LIMIT_PENALITY_FEE = CHARGE_ID) O_LIMIT_PENALITY_FEE_DESC,"
				+ "TAppr.CHARGE_SLIP_RETRIEVAL_FEE,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TAppr.CHARGE_SLIP_RETRIEVAL_FEE = CHARGE_ID) C_SLIP_RETRIEVAL_FEE_DESC,"
				+ "TAppr.CHEQUE_RETURN_FEE,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TAppr.CHEQUE_RETURN_FEE = CHARGE_ID) C_RETURN_FEE_DESC,"
				+ "TAppr.FOREIGN_CURRENCY_TRANS_FEE,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TAppr.FOREIGN_CURRENCY_TRANS_FEE = CHARGE_ID) F_CURRENCY_TRANS_FEE_DESC,"
				+ "TAppr.MOBILE_ALERT_TRANS_FEE,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TAppr.MOBILE_ALERT_TRANS_FEE = CHARGE_ID) M_ALERT_TRANS_FEE_DESC,"
				+ "TAppr.HOTLISTING_CHARGES_FEE,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TAppr.HOTLISTING_CHARGES_FEE = CHARGE_ID) H_CHARGES_FEE_DESC,"
				+ "TAppr.BALANCE_EQUIRE_CHARGES_FEE,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TAppr.BALANCE_EQUIRE_CHARGES_FEE = CHARGE_ID) B_EQUIRE_CHARGES_FEE_DESC,"
				+ "TAppr.CREDIT_CARD_CHAGES_STATUS_NT,TAppr.CREDIT_CARD_CHAGES_STATUS,TAppr.MAKER, TAppr.VERIFIER, TAppr.INTERNAL_STATUS, TAppr.RECORD_INDICATOR_NT,"
				+ " TAppr.RECORD_INDICATOR,Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION "
				+ "FROM CR_CARD_CHARGES_CONFIG TAppr " + 
				" Where TAppr.COUNTRY = ? AND TAppr.LE_BOOK = ? AND TAppr.PRODUCT_CODE = ? AND TAppr.CURRENCY = ?");
		String strQueryPend = new String("Select  TPend.COUNTRY, TPend.LE_BOOK, TPend.PRODUCT_CODE,"
				+ "(SELECT PRODUCT_DESCRIPTION FROM PRODUCT_CODES WHERE TPend.PRODUCT_CODE = PRODUCT) PRODUCT_CODE_DESC,TPend.CURRENCY,"
				+ " TPend.STANDARD_JOINING_FEE,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TPend.STANDARD_JOINING_FEE = CHARGE_ID) S_JOINING_FEE_DESC,"
				+ "TPend.STANDARD_ANNUAL_FEE,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TPend.STANDARD_ANNUAL_FEE = CHARGE_ID) S_ANNUAL_FEE_DESC,"
				+ "TPend.STANDARD_ADD_CARD_JOINING_FEE,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TPend.STANDARD_ADD_CARD_JOINING_FEE = CHARGE_ID) S_ADD_CARD_JOINING_FEE_DESC,"
				+ "TPend.STANDARD_ADD_CARD_ANNUAL_FEE,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TPend.STANDARD_ADD_CARD_ANNUAL_FEE = CHARGE_ID) S_ADD_CARD_ANNUAL_FEE_DESC,"
				+ "TPend.FINANCE_CHARGES,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TPend.FINANCE_CHARGES = CHARGE_ID) F_CHARGES_DESC,"
				+ "TPend.CASH_WITHDRAWAL_FEE,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TPend.CASH_WITHDRAWAL_FEE = CHARGE_ID) C_WITHDRAWAL_FEE_DESC,"
				+ "TPend.CASH_PAYMENT_FEE,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TPend.CASH_PAYMENT_FEE = CHARGE_ID) C_PAYMENT_FEE_DESC,"
				+ "TPend.CARD_REPLACEMENT_FEE,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TPend.CARD_REPLACEMENT_FEE = CHARGE_ID) C_REPLACEMENT_FEE_DESC,"
				+ "TPend.DUPLICATE_STATEMENT_FEE,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TPend.DUPLICATE_STATEMENT_FEE = CHARGE_ID) D_STATEMENT_FEE_DESC,"
				+ "TPend.EMERGENCY_CARD_REPLACEMENT_FEE,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TPend.EMERGENCY_CARD_REPLACEMENT_FEE = CHARGE_ID) E_CARD_REPLACEMENT_FEE_DESC,"
				+ "TPend.LATE_PAYMENT_FEE,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TPend.LATE_PAYMENT_FEE = CHARGE_ID) L_PAYMENT_FEE_DESC,"
				+ "TPend.OVER_LIMIT_PENALITY_FEE,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TPend.OVER_LIMIT_PENALITY_FEE = CHARGE_ID) O_LIMIT_PENALITY_FEE_DESC,"
				+ "TPend.CHARGE_SLIP_RETRIEVAL_FEE,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TPend.CHARGE_SLIP_RETRIEVAL_FEE = CHARGE_ID) C_SLIP_RETRIEVAL_FEE_DESC,"
				+ "TPend.CHEQUE_RETURN_FEE,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TPend.CHEQUE_RETURN_FEE = CHARGE_ID) C_RETURN_FEE_DESC,"
				+ "TPend.FOREIGN_CURRENCY_TRANS_FEE,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TPend.FOREIGN_CURRENCY_TRANS_FEE = CHARGE_ID) F_CURRENCY_TRANS_FEE_DESC,"
				+ "TPend.MOBILE_ALERT_TRANS_FEE,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TPend.MOBILE_ALERT_TRANS_FEE = CHARGE_ID) M_ALERT_TRANS_FEE_DESC,"
				+ "TPend.HOTLISTING_CHARGES_FEE,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TPend.HOTLISTING_CHARGES_FEE = CHARGE_ID) H_CHARGES_FEE_DESC,"
				+ "TPend.BALANCE_EQUIRE_CHARGES_FEE,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TPend.BALANCE_EQUIRE_CHARGES_FEE = CHARGE_ID) B_EQUIRE_CHARGES_FEE_DESC,"
				+ "TPend.CREDIT_CARD_CHAGES_STATUS_NT,TPend.CREDIT_CARD_CHAGES_STATUS,TPend.MAKER, TPend.VERIFIER, TPend.INTERNAL_STATUS, TPend.RECORD_INDICATOR_NT,"
				+ " TPend.RECORD_INDICATOR,Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION "
				+ "FROM CR_CARD_CHARGES_CONFIG_PEND TPend " + 
				" Where TPend.COUNTRY = ? AND TPend.LE_BOOK = ? AND TPend.PRODUCT_CODE = ? AND TPend.CURRENCY = ?");
	
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getCountry());//[COUNTRY]
		objParams[1] = new String(dObj.getLeBook());//[LE BOOK]
		objParams[2] = new String(dObj.getProductCode());//[PRODUCT CODE]
		objParams[3] = new String(dObj.getCurrency());//[CURRENCY]
		
		try
		{if(!dObj.isVerificationRequired()){intStatus =0;}
			if(intStatus == 0)
			{
				logger.info("Executing approved query");
				collTemp = getJdbcTemplate().query(strQueryAppr.toString(),objParams,getMapper());
			}else{
				logger.info("Executing pending query");
				collTemp = getJdbcTemplate().query(strQueryPend.toString(),objParams,getMapper());
			}
			return collTemp;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResults Exception :   ");
			if(intStatus == 0)
				logger.error(((strQueryAppr == null) ? "strQueryAppr is Null" : strQueryAppr.toString()));
			else
				logger.error(((strQueryPend == null) ? "strQueryPend is Null" : strQueryPend.toString()));
	
			if (objParams != null)
				for(int i=0 ; i< objParams.length; i++)
					logger.error("objParams[" + i + "]" + objParams[i].toString());
			return null;
		}
	}
	
	public List<CreditCardChargesConfigVb> getQueryResults1(CreditCardChargesConfigVb dObj, int intStatus){
		setServiceDefaults();
		List<CreditCardChargesConfigVb> collTemp = null;
		final int intKeyFieldsCount = 4;
		String strQueryAppr = new String("Select  TAppr.COUNTRY, TAppr.LE_BOOK, TAppr.PRODUCT_CODE,"
				+ "(SELECT PRODUCT_DESCRIPTION FROM PRODUCT_CODES WHERE TAppr.PRODUCT_CODE = PRODUCT) PRODUCT_CODE_DESC,TAppr.CURRENCY,"
				+ " TAppr.STANDARD_JOINING_FEE,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TAppr.STANDARD_JOINING_FEE = CHARGE_ID) S_JOINING_FEE_DESC,"
				+ "TAppr.STANDARD_ANNUAL_FEE,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TAppr.STANDARD_ANNUAL_FEE = CHARGE_ID) S_ANNUAL_FEE_DESC,"
				+ "TAppr.STANDARD_ADD_CARD_JOINING_FEE,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TAppr.STANDARD_ADD_CARD_JOINING_FEE = CHARGE_ID) S_ADD_CARD_JOINING_FEE_DESC,"
				+ "TAppr.STANDARD_ADD_CARD_ANNUAL_FEE,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TAppr.STANDARD_ADD_CARD_ANNUAL_FEE = CHARGE_ID) S_ADD_CARD_ANNUAL_FEE_DESC,"
				+ "TAppr.FINANCE_CHARGES,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TAppr.FINANCE_CHARGES = CHARGE_ID) F_CHARGES_DESC,"
				+ "TAppr.CASH_WITHDRAWAL_FEE,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TAppr.CASH_WITHDRAWAL_FEE = CHARGE_ID) C_WITHDRAWAL_FEE_DESC,"
				+ "TAppr.CASH_PAYMENT_FEE,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TAppr.CASH_PAYMENT_FEE = CHARGE_ID) C_PAYMENT_FEE_DESC,"
				+ "TAppr.CARD_REPLACEMENT_FEE,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TAppr.CARD_REPLACEMENT_FEE = CHARGE_ID) C_REPLACEMENT_FEE_DESC,"
				+ "TAppr.DUPLICATE_STATEMENT_FEE,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TAppr.DUPLICATE_STATEMENT_FEE = CHARGE_ID) D_STATEMENT_FEE_DESC,"
				+ "TAppr.EMERGENCY_CARD_REPLACEMENT_FEE,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TAppr.EMERGENCY_CARD_REPLACEMENT_FEE = CHARGE_ID) E_CARD_REPLACEMENT_FEE_DESC,"
				+ "TAppr.LATE_PAYMENT_FEE,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TAppr.LATE_PAYMENT_FEE = CHARGE_ID) L_PAYMENT_FEE_DESC,"
				+ "TAppr.OVER_LIMIT_PENALITY_FEE,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TAppr.OVER_LIMIT_PENALITY_FEE = CHARGE_ID) O_LIMIT_PENALITY_FEE_DESC,"
				+ "TAppr.CHARGE_SLIP_RETRIEVAL_FEE,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TAppr.CHARGE_SLIP_RETRIEVAL_FEE = CHARGE_ID) C_SLIP_RETRIEVAL_FEE_DESC,"
				+ "TAppr.CHEQUE_RETURN_FEE,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TAppr.CHEQUE_RETURN_FEE = CHARGE_ID) C_RETURN_FEE_DESC,"
				+ "TAppr.FOREIGN_CURRENCY_TRANS_FEE,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TAppr.FOREIGN_CURRENCY_TRANS_FEE = CHARGE_ID) F_CURRENCY_TRANS_FEE_DESC,"
				+ "TAppr.MOBILE_ALERT_TRANS_FEE,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TAppr.MOBILE_ALERT_TRANS_FEE = CHARGE_ID) M_ALERT_TRANS_FEE_DESC,"
				+ "TAppr.HOTLISTING_CHARGES_FEE,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TAppr.HOTLISTING_CHARGES_FEE = CHARGE_ID) H_CHARGES_FEE_DESC,"
				+ "TAppr.BALANCE_EQUIRE_CHARGES_FEE,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TAppr.BALANCE_EQUIRE_CHARGES_FEE = CHARGE_ID) B_EQUIRE_CHARGES_FEE_DESC,"
				+ "TAppr.CREDIT_CARD_CHAGES_STATUS_NT,TAppr.CREDIT_CARD_CHAGES_STATUS,TAppr.MAKER, TAppr.VERIFIER, TAppr.INTERNAL_STATUS, TAppr.RECORD_INDICATOR_NT,"
				+ " TAppr.RECORD_INDICATOR,Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION "
				+ "FROM CR_CARD_CHARGES_CONFIG TAppr " + 
				" Where TAppr.COUNTRY = ? AND TAppr.LE_BOOK = ? AND TAppr.PRODUCT_CODE = ? AND TAppr.CURRENCY = ?");
		String strQueryPend = new String("Select  TPend.COUNTRY, TPend.LE_BOOK, TPend.PRODUCT_CODE,"
				+ "(SELECT PRODUCT_DESCRIPTION FROM PRODUCT_CODES WHERE TPend.PRODUCT_CODE = PRODUCT) PRODUCT_CODE_DESC,TPend.CURRENCY,"
				+ " TPend.STANDARD_JOINING_FEE,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TPend.STANDARD_JOINING_FEE = CHARGE_ID) S_JOINING_FEE_DESC,"
				+ "TPend.STANDARD_ANNUAL_FEE,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TPend.STANDARD_ANNUAL_FEE = CHARGE_ID) S_ANNUAL_FEE_DESC,"
				+ "TPend.STANDARD_ADD_CARD_JOINING_FEE,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TPend.STANDARD_ADD_CARD_JOINING_FEE = CHARGE_ID) S_ADD_CARD_JOINING_FEE_DESC,"
				+ "TPend.STANDARD_ADD_CARD_ANNUAL_FEE,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TPend.STANDARD_ADD_CARD_ANNUAL_FEE = CHARGE_ID) S_ADD_CARD_ANNUAL_FEE_DESC,"
				+ "TPend.FINANCE_CHARGES,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TPend.FINANCE_CHARGES = CHARGE_ID) F_CHARGES_DESC,"
				+ "TPend.CASH_WITHDRAWAL_FEE,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TPend.CASH_WITHDRAWAL_FEE = CHARGE_ID) C_WITHDRAWAL_FEE_DESC,"
				+ "TPend.CASH_PAYMENT_FEE,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TPend.CASH_PAYMENT_FEE = CHARGE_ID) C_PAYMENT_FEE_DESC,"
				+ "TPend.CARD_REPLACEMENT_FEE,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TPend.CARD_REPLACEMENT_FEE = CHARGE_ID) C_REPLACEMENT_FEE_DESC,"
				+ "TPend.DUPLICATE_STATEMENT_FEE,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TPend.DUPLICATE_STATEMENT_FEE = CHARGE_ID) D_STATEMENT_FEE_DESC,"
				+ "TPend.EMERGENCY_CARD_REPLACEMENT_FEE,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TPend.EMERGENCY_CARD_REPLACEMENT_FEE = CHARGE_ID) E_CARD_REPLACEMENT_FEE_DESC,"
				+ "TPend.LATE_PAYMENT_FEE,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TPend.LATE_PAYMENT_FEE = CHARGE_ID) L_PAYMENT_FEE_DESC,"
				+ "TPend.OVER_LIMIT_PENALITY_FEE,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TPend.OVER_LIMIT_PENALITY_FEE = CHARGE_ID) O_LIMIT_PENALITY_FEE_DESC,"
				+ "TPend.CHARGE_SLIP_RETRIEVAL_FEE,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TPend.CHARGE_SLIP_RETRIEVAL_FEE = CHARGE_ID) C_SLIP_RETRIEVAL_FEE_DESC,"
				+ "TPend.CHEQUE_RETURN_FEE,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TPend.CHEQUE_RETURN_FEE = CHARGE_ID) C_RETURN_FEE_DESC,"
				+ "TPend.FOREIGN_CURRENCY_TRANS_FEE,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TPend.FOREIGN_CURRENCY_TRANS_FEE = CHARGE_ID) F_CURRENCY_TRANS_FEE_DESC,"
				+ "TPend.MOBILE_ALERT_TRANS_FEE,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TPend.MOBILE_ALERT_TRANS_FEE = CHARGE_ID) M_ALERT_TRANS_FEE_DESC,"
				+ "TPend.HOTLISTING_CHARGES_FEE,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TPend.HOTLISTING_CHARGES_FEE = CHARGE_ID) H_CHARGES_FEE_DESC,"
				+ "TPend.BALANCE_EQUIRE_CHARGES_FEE,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TPend.BALANCE_EQUIRE_CHARGES_FEE = CHARGE_ID) B_EQUIRE_CHARGES_FEE_DESC,"
				+ "TPend.CREDIT_CARD_CHAGES_STATUS_NT,TPend.CREDIT_CARD_CHAGES_STATUS,TPend.MAKER, TPend.VERIFIER, TPend.INTERNAL_STATUS, TPend.RECORD_INDICATOR_NT,"
				+ " TPend.RECORD_INDICATOR,Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION "
				+ "FROM CR_CARD_CHARGES_CONFIG_PEND TPend " + 
				" Where TPend.COUNTRY = ? AND TPend.LE_BOOK = ? AND TPend.PRODUCT_CODE = ? AND TPend.CURRENCY = ?");
	
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getCountry());//[COUNTRY]
		objParams[1] = new String(dObj.getLeBook());//[LE BOOK]
		objParams[2] = new String(dObj.getProductCode());//[PRODUCT CODE]
		objParams[3] = new String(dObj.getCurrency());//[CURRENCY]
		
		try
		{if(!dObj.isVerificationRequired()){intStatus =0;}
			if(intStatus == 0)
			{
				logger.info("Executing approved query");
				collTemp = getJdbcTemplate().query(strQueryAppr.toString(),objParams,getMapper());
			}else{
				logger.info("Executing pending query");
				collTemp = getJdbcTemplate().query(strQueryPend.toString(),objParams,getMapper());
			}
			return collTemp;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResults Exception :   ");
			if(intStatus == 0)
				logger.error(((strQueryAppr == null) ? "strQueryAppr is Null" : strQueryAppr.toString()));
			else
				logger.error(((strQueryPend == null) ? "strQueryPend is Null" : strQueryPend.toString()));
	
			if (objParams != null)
				for(int i=0 ; i< objParams.length; i++)
					logger.error("objParams[" + i + "]" + objParams[i].toString());
			return null;
		}
	}
	
	@Override
	protected List<CreditCardChargesConfigVb> selectApprovedRecord(CreditCardChargesConfigVb vObject){
		return getQueryResults1(vObject, Constants.STATUS_ZERO);
	}
	
	@Override
	protected List<CreditCardChargesConfigVb> doSelectPendingRecord(CreditCardChargesConfigVb vObject){
		return getQueryResults1(vObject, Constants.STATUS_PENDING);
	}
	@Override
	protected int getStatus(CreditCardChargesConfigVb records){return records.getCreditCardChagesStatus();}
	@Override
	protected void setStatus(CreditCardChargesConfigVb vObject,int status){vObject.setCreditCardChagesStatus(status);}
	
	@Override
	protected int doInsertionAppr(CreditCardChargesConfigVb vObject){
		String query = "Insert Into CR_CARD_CHARGES_CONFIG (COUNTRY,LE_BOOK,PRODUCT_CODE,CURRENCY,STANDARD_JOINING_FEE,"
				+ "STANDARD_ANNUAL_FEE,STANDARD_ADD_CARD_JOINING_FEE,STANDARD_ADD_CARD_ANNUAL_FEE,FINANCE_CHARGES,CASH_WITHDRAWAL_FEE,"
				+ "CASH_PAYMENT_FEE,CARD_REPLACEMENT_FEE,DUPLICATE_STATEMENT_FEE,EMERGENCY_CARD_REPLACEMENT_FEE,LATE_PAYMENT_FEE,"
				+ "OVER_LIMIT_PENALITY_FEE,CHARGE_SLIP_RETRIEVAL_FEE,CHEQUE_RETURN_FEE,FOREIGN_CURRENCY_TRANS_FEE,MOBILE_ALERT_TRANS_FEE,"
				+ "HOTLISTING_CHARGES_FEE,BALANCE_EQUIRE_CHARGES_FEE,CREDIT_CARD_CHAGES_STATUS_NT,CREDIT_CARD_CHAGES_STATUS,MAKER,VERIFIER,"
				+ "INTERNAL_STATUS,RECORD_INDICATOR_NT,RECORD_INDICATOR,DATE_LAST_MODIFIED,DATE_CREATION) "+
					"Values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?, GetDate(), GetDate())";
		Object[] args = {vObject.getCountry(),vObject.getLeBook(),vObject.getProductCode(),vObject.getCurrency(),vObject.getStandardJoiningFee(),vObject.getStandardAnnualFee(),
				vObject.getStandardAddCardJoiningFee(),vObject.getStandardAddCardAnnualFee(),vObject.getFinanceCharges(),vObject.getCashWithdrawalFee(),vObject.getCashPaymentFee(),
				vObject.getCardReplacementFee(),vObject.getDuplicateStatementFee(),vObject.getEmergencyCardReplacementFee(),vObject.getLatePaymentFee(),vObject.getOverLimitPenalityFee(),
				vObject.getChargeSlipRetrievalFee(),vObject.getChequeReturnFee(),vObject.getForeignCurrencyTransFee(),vObject.getMobileAlertTransFee(),vObject.getHotlistingChargesFee(),
				vObject.getBalanceEquireChargesFee(),vObject.getCreditCardChagesStatusNt(),vObject.getCreditCardChagesStatus(),vObject.getMaker(),vObject.getVerifier(),vObject.getInternalStatus(),
				vObject.getRecordIndicatorNt(),vObject.getRecordIndicator()};  
		return getJdbcTemplate().update(query,args);
		}
	
	@Override
	protected int doInsertionPend(CreditCardChargesConfigVb vObject){
		String query = "Insert Into CR_CARD_CHARGES_CONFIG_PEND (COUNTRY,LE_BOOK,PRODUCT_CODE,CURRENCY,STANDARD_JOINING_FEE,"
				+ "STANDARD_ANNUAL_FEE,STANDARD_ADD_CARD_JOINING_FEE,STANDARD_ADD_CARD_ANNUAL_FEE,FINANCE_CHARGES,CASH_WITHDRAWAL_FEE,"
				+ "CASH_PAYMENT_FEE,CARD_REPLACEMENT_FEE,DUPLICATE_STATEMENT_FEE,EMERGENCY_CARD_REPLACEMENT_FEE,LATE_PAYMENT_FEE,"
				+ "OVER_LIMIT_PENALITY_FEE,CHARGE_SLIP_RETRIEVAL_FEE,CHEQUE_RETURN_FEE,FOREIGN_CURRENCY_TRANS_FEE,MOBILE_ALERT_TRANS_FEE,"
				+ "HOTLISTING_CHARGES_FEE,BALANCE_EQUIRE_CHARGES_FEE,CREDIT_CARD_CHAGES_STATUS_NT,CREDIT_CARD_CHAGES_STATUS,MAKER,VERIFIER,"
				+ "INTERNAL_STATUS,RECORD_INDICATOR_NT,RECORD_INDICATOR,DATE_LAST_MODIFIED,DATE_CREATION) "+
					"Values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?, GetDate(), GetDate())";
		Object[] args = {vObject.getCountry(),vObject.getLeBook(),vObject.getProductCode(),vObject.getCurrency(),vObject.getStandardJoiningFee(),vObject.getStandardAnnualFee(),
				vObject.getStandardAddCardJoiningFee(),vObject.getStandardAddCardAnnualFee(),vObject.getFinanceCharges(),vObject.getCashWithdrawalFee(),vObject.getCashPaymentFee(),
				vObject.getCardReplacementFee(),vObject.getDuplicateStatementFee(),vObject.getEmergencyCardReplacementFee(),vObject.getLatePaymentFee(),vObject.getOverLimitPenalityFee(),
				vObject.getChargeSlipRetrievalFee(),vObject.getChequeReturnFee(),vObject.getForeignCurrencyTransFee(),vObject.getMobileAlertTransFee(),vObject.getHotlistingChargesFee(),
				vObject.getBalanceEquireChargesFee(),vObject.getCreditCardChagesStatusNt(),vObject.getCreditCardChagesStatus(),vObject.getMaker(),vObject.getVerifier(),vObject.getInternalStatus(),
				vObject.getRecordIndicatorNt(),vObject.getRecordIndicator()};  
		return getJdbcTemplate().update(query,args);
		}
	
	@Override
	protected int doInsertionPendWithDc(CreditCardChargesConfigVb vObject){
		String query = "Insert Into CR_CARD_CHARGES_CONFIG_PEND (COUNTRY,LE_BOOK,PRODUCT_CODE,CURRENCY,STANDARD_JOINING_FEE,"
				+ "STANDARD_ANNUAL_FEE,STANDARD_ADD_CARD_JOINING_FEE,STANDARD_ADD_CARD_ANNUAL_FEE,FINANCE_CHARGES,CASH_WITHDRAWAL_FEE,"
				+ "CASH_PAYMENT_FEE,CARD_REPLACEMENT_FEE,DUPLICATE_STATEMENT_FEE,EMERGENCY_CARD_REPLACEMENT_FEE,LATE_PAYMENT_FEE,"
				+ "OVER_LIMIT_PENALITY_FEE,CHARGE_SLIP_RETRIEVAL_FEE,CHEQUE_RETURN_FEE,FOREIGN_CURRENCY_TRANS_FEE,MOBILE_ALERT_TRANS_FEE,"
				+ "HOTLISTING_CHARGES_FEE,BALANCE_EQUIRE_CHARGES_FEE,CREDIT_CARD_CHAGES_STATUS_NT,CREDIT_CARD_CHAGES_STATUS,MAKER,VERIFIER,"
				+ "INTERNAL_STATUS,RECORD_INDICATOR_NT,RECORD_INDICATOR,DATE_LAST_MODIFIED,DATE_CREATION) "+
					"Values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?, GetDate(), CONVERT(datetime, ?, 103))";
		Object[] args = {vObject.getCountry(),vObject.getLeBook(),vObject.getProductCode(),vObject.getCurrency(),vObject.getStandardJoiningFee(),vObject.getStandardAnnualFee(),
				vObject.getStandardAddCardJoiningFee(),vObject.getStandardAddCardAnnualFee(),vObject.getFinanceCharges(),vObject.getCashWithdrawalFee(),vObject.getCashPaymentFee(),
				vObject.getCardReplacementFee(),vObject.getDuplicateStatementFee(),vObject.getEmergencyCardReplacementFee(),vObject.getLatePaymentFee(),vObject.getOverLimitPenalityFee(),
				vObject.getChargeSlipRetrievalFee(),vObject.getChequeReturnFee(),vObject.getForeignCurrencyTransFee(),vObject.getMobileAlertTransFee(),vObject.getHotlistingChargesFee(),
				vObject.getBalanceEquireChargesFee(),vObject.getCreditCardChagesStatusNt(),vObject.getCreditCardChagesStatus(),vObject.getMaker(),vObject.getVerifier(),vObject.getInternalStatus(),
				vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getDateCreation()};  
		return getJdbcTemplate().update(query,args);
	}
	
	@Override
	protected int doUpdateAppr(CreditCardChargesConfigVb vObject){
		String query = "Update CR_CARD_CHARGES_CONFIG Set STANDARD_JOINING_FEE = ?,"
				+ "STANDARD_ANNUAL_FEE = ?,STANDARD_ADD_CARD_JOINING_FEE = ?,STANDARD_ADD_CARD_ANNUAL_FEE = ?,FINANCE_CHARGES = ?,CASH_WITHDRAWAL_FEE = ?,"
				+ "CASH_PAYMENT_FEE = ?,CARD_REPLACEMENT_FEE = ?,DUPLICATE_STATEMENT_FEE = ?,EMERGENCY_CARD_REPLACEMENT_FEE = ?,LATE_PAYMENT_FEE = ?,"
				+ "OVER_LIMIT_PENALITY_FEE = ?,CHARGE_SLIP_RETRIEVAL_FEE = ?,CHEQUE_RETURN_FEE = ?,FOREIGN_CURRENCY_TRANS_FEE = ?,MOBILE_ALERT_TRANS_FEE = ?,"
				+ "HOTLISTING_CHARGES_FEE = ?,BALANCE_EQUIRE_CHARGES_FEE = ?,CREDIT_CARD_CHAGES_STATUS_NT = ?,CREDIT_CARD_CHAGES_STATUS = ?,MAKER = ?,VERIFIER = ?,"
				+ "INTERNAL_STATUS = ?,RECORD_INDICATOR_NT = ?,RECORD_INDICATOR = ?,DATE_LAST_MODIFIED = GetDate()" +
				 " Where COUNTRY = ? AND LE_BOOK = ? AND PRODUCT_CODE = ? AND CURRENCY = ? ";
		Object[] args = {vObject.getStandardJoiningFee(),vObject.getStandardAnnualFee(),
				vObject.getStandardAddCardJoiningFee(),vObject.getStandardAddCardAnnualFee(),vObject.getFinanceCharges(),vObject.getCashWithdrawalFee(),vObject.getCashPaymentFee(),
				vObject.getCardReplacementFee(),vObject.getDuplicateStatementFee(),vObject.getEmergencyCardReplacementFee(),vObject.getLatePaymentFee(),vObject.getOverLimitPenalityFee(),
				vObject.getChargeSlipRetrievalFee(),vObject.getChequeReturnFee(),vObject.getForeignCurrencyTransFee(),vObject.getMobileAlertTransFee(),vObject.getHotlistingChargesFee(),
				vObject.getBalanceEquireChargesFee(),vObject.getCreditCardChagesStatusNt(),vObject.getCreditCardChagesStatus(),vObject.getMaker(),vObject.getVerifier(),vObject.getInternalStatus(),
				vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getCountry(),vObject.getLeBook(),vObject.getProductCode(),vObject.getCurrency()};
		return getJdbcTemplate().update(query,args);
	}
	
	@Override
	protected int doUpdatePend(CreditCardChargesConfigVb vObject){
		String query = "Update CR_CARD_CHARGES_CONFIG_PEND Set STANDARD_JOINING_FEE = ?,"
				+ "STANDARD_ANNUAL_FEE = ?,STANDARD_ADD_CARD_JOINING_FEE = ?,STANDARD_ADD_CARD_ANNUAL_FEE = ?,FINANCE_CHARGES = ?,CASH_WITHDRAWAL_FEE = ?,"
				+ "CASH_PAYMENT_FEE = ?,CARD_REPLACEMENT_FEE = ?,DUPLICATE_STATEMENT_FEE = ?,EMERGENCY_CARD_REPLACEMENT_FEE = ?,LATE_PAYMENT_FEE = ?,"
				+ "OVER_LIMIT_PENALITY_FEE = ?,CHARGE_SLIP_RETRIEVAL_FEE = ?,CHEQUE_RETURN_FEE = ?,FOREIGN_CURRENCY_TRANS_FEE = ?,MOBILE_ALERT_TRANS_FEE = ?,"
				+ "HOTLISTING_CHARGES_FEE = ?,BALANCE_EQUIRE_CHARGES_FEE = ?,CREDIT_CARD_CHAGES_STATUS_NT = ?,CREDIT_CARD_CHAGES_STATUS = ?,MAKER = ?,VERIFIER = ?,"
				+ "INTERNAL_STATUS = ?,RECORD_INDICATOR_NT = ?,RECORD_INDICATOR = ?,DATE_LAST_MODIFIED = GetDate()" +
				 " Where COUNTRY = ? AND LE_BOOK = ? AND PRODUCT_CODE = ? AND CURRENCY = ? ";
		Object[] args = {vObject.getStandardJoiningFee(),vObject.getStandardAnnualFee(),
				vObject.getStandardAddCardJoiningFee(),vObject.getStandardAddCardAnnualFee(),vObject.getFinanceCharges(),vObject.getCashWithdrawalFee(),vObject.getCashPaymentFee(),
				vObject.getCardReplacementFee(),vObject.getDuplicateStatementFee(),vObject.getEmergencyCardReplacementFee(),vObject.getLatePaymentFee(),vObject.getOverLimitPenalityFee(),
				vObject.getChargeSlipRetrievalFee(),vObject.getChequeReturnFee(),vObject.getForeignCurrencyTransFee(),vObject.getMobileAlertTransFee(),vObject.getHotlistingChargesFee(),
				vObject.getBalanceEquireChargesFee(),vObject.getCreditCardChagesStatusNt(),vObject.getCreditCardChagesStatus(),vObject.getMaker(),vObject.getVerifier(),vObject.getInternalStatus(),
				vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getCountry(),vObject.getLeBook(),vObject.getProductCode(),vObject.getCurrency()};
		return getJdbcTemplate().update(query,args);
	}
	
	@Override
	protected int doDeleteAppr(CreditCardChargesConfigVb vObject){
		String query = "Delete From CR_CARD_CHARGES_CONFIG	Where COUNTRY = ? AND LE_BOOK = ? AND PRODUCT_CODE = ? AND CURRENCY = ?";
		Object[] args = {vObject.getCountry(),vObject.getLeBook(),vObject.getProductCode(),vObject.getCurrency()};
		return getJdbcTemplate().update(query,args);
	}
	
	@Override
	protected int deletePendingRecord(CreditCardChargesConfigVb vObject){
		String query = "Delete From CR_CARD_CHARGES_CONFIG_PEND Where COUNTRY = ? AND LE_BOOK = ? AND PRODUCT_CODE = ? AND CURRENCY = ?";
		Object[] args = {vObject.getCountry(),vObject.getLeBook(),vObject.getProductCode(),vObject.getCurrency()};
		return getJdbcTemplate().update(query,args);
	}
	
	@Override
	protected String frameErrorMessage(CreditCardChargesConfigVb vObject, String strOperation){
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try{
			strErrMsg =  strErrMsg + "COUNTRY: " + vObject.getCountry();
			strErrMsg =  strErrMsg + "LE_BOOK: " + vObject.getLeBook();
			strErrMsg =  strErrMsg + "PRODUCT_CODE: " + vObject.getProductCode();
			strErrMsg =  strErrMsg + "CURRENCY: " + vObject.getCurrency();
			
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
	
	@Override
	protected String getAuditString(CreditCardChargesConfigVb vObject){
		StringBuffer strAudit = new StringBuffer("");
		if(vObject.getCountry() != null)
		    strAudit.append(vObject.getCountry().trim());
		else
		    strAudit.append("NULL");
		strAudit.append("!|#");
		
		if(vObject.getLeBook() != null)
		    strAudit.append(vObject.getLeBook().trim());
		else
		    strAudit.append("NULL");
		strAudit.append("!|#");
		
		if(vObject.getProductCode() != null)
			strAudit.append(vObject.getProductCode().trim());
		else
		    strAudit.append("NULL");
		strAudit.append("!|#");
		
		if(vObject.getCurrency() != null)
			strAudit.append(vObject.getCurrency().trim());
		else
		    strAudit.append("NULL");
		strAudit.append("!|#");
		
		if(vObject.getStandardJoiningFee() != null)
			strAudit.append(vObject.getStandardJoiningFee().trim());
		else
		    strAudit.append("NULL");
		strAudit.append("!|#");
		
		if(vObject.getStandardAnnualFee() != null)
			strAudit.append(vObject.getStandardAnnualFee().trim());
		else
		    strAudit.append("NULL");
		strAudit.append("!|#");
		
		if(vObject.getStandardAddCardJoiningFee() != null)
			strAudit.append(vObject.getStandardAddCardJoiningFee().trim());
		else
		    strAudit.append("NULL");
		strAudit.append("!|#");
		
		if(vObject.getStandardAddCardAnnualFee() != null)
			strAudit.append(vObject.getStandardAddCardAnnualFee().trim());
		else
		    strAudit.append("NULL");
		strAudit.append("!|#");
		
		if(vObject.getFinanceCharges() != null)
			strAudit.append(vObject.getFinanceCharges().trim());
		else
		    strAudit.append("NULL");
		strAudit.append("!|#");
		
		if(vObject.getCashWithdrawalFee() != null)
			strAudit.append(vObject.getCashWithdrawalFee().trim());
		else
		    strAudit.append("NULL");
		strAudit.append("!|#");
		
		if(vObject.getCashPaymentFee() != null)
			strAudit.append(vObject.getCashPaymentFee().trim());
		else
		    strAudit.append("NULL");
		strAudit.append("!|#");
		
		if(vObject.getCardReplacementFee() != null)
			strAudit.append(vObject.getCardReplacementFee().trim());
		else
		    strAudit.append("NULL");
		strAudit.append("!|#");
		
		if(vObject.getDuplicateStatementFee() != null)
			strAudit.append(vObject.getDuplicateStatementFee().trim());
		else
		    strAudit.append("NULL");
		strAudit.append("!|#");
		
		if(vObject.getEmergencyCardReplacementFee() != null)
			strAudit.append(vObject.getEmergencyCardReplacementFee().trim());
		else
		    strAudit.append("NULL");
		strAudit.append("!|#");
		
		if(vObject.getLatePaymentFee() != null)
			strAudit.append(vObject.getLatePaymentFee().trim());
		else
		    strAudit.append("NULL");
		strAudit.append("!|#");
		
		if(vObject.getOverLimitPenalityFee() != null)
			strAudit.append(vObject.getOverLimitPenalityFee().trim());
		else
		    strAudit.append("NULL");
		strAudit.append("!|#");
		
		if(vObject.getChargeSlipRetrievalFee() != null)
			strAudit.append(vObject.getChargeSlipRetrievalFee().trim());
		else
		    strAudit.append("NULL");
		strAudit.append("!|#");
		
		if(vObject.getChequeReturnFee() != null)
			strAudit.append(vObject.getChequeReturnFee().trim());
		else
		    strAudit.append("NULL");
		strAudit.append("!|#");
		
		if(vObject.getForeignCurrencyTransFee() != null)
			strAudit.append(vObject.getForeignCurrencyTransFee().trim());
		else
		    strAudit.append("NULL");
		strAudit.append("!|#");
		
		if(vObject.getMobileAlertTransFee() != null)
			strAudit.append(vObject.getMobileAlertTransFee().trim());
		else
		    strAudit.append("NULL");
		strAudit.append("!|#");
		
		if(vObject.getHotlistingChargesFee() != null)
			strAudit.append(vObject.getHotlistingChargesFee().trim());
		else
		    strAudit.append("NULL");
		strAudit.append("!|#");
		
		if(vObject.getBalanceEquireChargesFee() != null)
			strAudit.append(vObject.getBalanceEquireChargesFee().trim());
		else
		    strAudit.append("NULL");
		strAudit.append("!|#");
		
		strAudit.append(vObject.getCreditCardChagesStatusNt());
		strAudit.append("!|#");
		
		strAudit.append(vObject.getCreditCardChagesStatus());
		strAudit.append("!|#");
		
		strAudit.append(vObject.getRecordIndicatorNt());
		strAudit.append("!|#");
		
		if(vObject.getRecordIndicator()== -1)
			vObject.setRecordIndicator(0);
		strAudit.append(vObject.getRecordIndicator());
		strAudit.append("!|#");
		
		strAudit.append(vObject.getMaker());
		strAudit.append("!|#");
		
		strAudit.append(vObject.getVerifier());
		strAudit.append("!|#");
		
		strAudit.append(vObject.getInternalStatus());
		strAudit.append("!|#");
		
		if(vObject.getDateLastModified() != null  && !vObject.getDateLastModified().equalsIgnoreCase(""))
			strAudit.append(vObject.getDateLastModified().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
	
		if(vObject.getDateCreation() != null && !vObject.getDateCreation().equalsIgnoreCase(""))
			strAudit.append(vObject.getDateCreation().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
		return strAudit.toString();
	}
	
	@Override
	protected void setServiceDefaults(){
		serviceName = "CreditCardChargesConfig";
		serviceDesc = CommonUtils.getResourceManger().getString("creditCardChargesConfig");
		tableName = "Cr_Card_Charges_Config";
		childTableName = "Cr_Card_Charges_Config";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}
}