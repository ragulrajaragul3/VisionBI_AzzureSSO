<%@taglib uri="http://www.springframework.org/tags" prefix="message"%>
<script>
var queryString='';
var width1 = '';
var width2 = '';
var width3 = '';
var ajx_reqMW;
function fnMagnifierContent(){
	var c=$('#lightcontent').attr('class');
	if(c=='white_overlaycontent ui-draggable'){

     	$(".slidingDiv").slideToggle();
         $(this).toggleClass("expanded");

         
         if(screen.height<=768){
         	$('.white_overlaycontent').toggleClass("expand1");
         }else{
         	$('.white_overlaycontent').toggleClass("expand");
         }
         $('#lightcontent').removeAttr('style');
         $('#lightcontent').css('display','block');
         $('#lightcontent').css('cursor','move');
         $('#lightcontent').css('z-index','1002');
         var w=$('#center').parent().width();
	 	 var aw=(w-586)/2;
	 	 $('.white_overlaycontent').css('left',aw);
	 	 $('.white_overlaycontent').css('right',aw);
     }
	if(ajx_req1){
		ajx_req1.abort();
	}
    	fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'MagnifierWindow.html',
		type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		data: queryString,
        beforeSend: function (){
        	document.getElementById('lightcontentreview').style.display='none';
        	document.getElementById('fadecontentreview').style.display='none';
   		    showProgressBar();
	  	},complete: function (){
          	hideProgressBar();
          	 $('.slidingDiv1 > .display1').dataTable( {
 		 		"scrollY":"450px",
 		 		"scrollCollapse": true,
 		 		"paging": false,
 		 		"searching": false,
 		 		"info": false,
 		 		"ordering": false,
 		 		"destroy": false
 		 	  });
        },success: function(output) {
        	var el = document.createElement( 'div' );
		    el.innerHTML = output;
		    var errorMsg = $(el).find('#txtErrorMsg').val();
        	if(errorMsg != 'Resend'){
	        	if(output!="" && output!="0"){
			 		$('#lightcontentreview').html(output);
		    	}else{
			 		$('#lightcontentreview').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/>.</p>');
		    	}
        	}else{
        		fnMagnifierContent();
        	}
		}
	  });
}
function fnQueryString(targetField1, targetField2, targetField3, header1, header3, header2, title, query, numberOfCol){
	queryString = '';
	queryString=queryString+'header1='+header1;
	if(stringHasValue(header2)){
		queryString=queryString+'&header2='+header2;
	}
	queryString=queryString+'&header3='+header3;
	if(parseInt(numberOfCol)>0){
		queryString=queryString+'&numberOfCols='+numberOfCol;
	}
	queryString=queryString+'&targetField1='+targetField1;
	queryString=queryString+'&targetFieldDesc='+targetField3;
	if(stringHasValue(targetField2)){
		queryString=queryString+'&targetField2='+targetField2;
	}
	queryString=queryString+'&makerName='+title;
	if(width1 != '')
		queryString=queryString+'&coumnOneWidth='+width1;

	if(width2 != '')
		queryString=queryString+'&coumnTowWidth='+width2;

	if(width3 != '')
		queryString=queryString+'&coumnThreeWidth='+width3;	

	queryString=queryString+'&query='+query;
	fnMagnifierContent();
}
function fnCountryLeBook(txtCountry, txtLeBook, txtDescription, title){
	var query = "SELECT COUNTRY, LE_BOOK, LEB_DESCRIPTION FROM LE_BOOK WHERE LEB_STATUS = 0";
	var country = document.getElementById(txtCountry).value;
	var leBook = document.getElementById(txtLeBook).value;
	if(stringHasValue(leBook)){
		query =  query+" AND LE_BOOK LIKE ___"+leBook+"---! ";
	}
	if(country != null && stringHasValue(country)){
		query =  query+" AND COUNTRY LIKE ___"+country+"---! ";
	}
	query = query + " ORDER BY COUNTRY, LE_BOOK";
	fnQueryString(txtCountry, txtLeBook, txtDescription, "<message:message code='country'/>", "<message:message code='description'/>", "<message:message code='leBook'/>", title, query, 3);
}
function fnAccountOfficer(txtAccountOfficer, txtAccountOfficerName, txtCountry, txtLeBook, title){
	var query = "SELECT ACCOUNT_OFFICER, AO_NAME FROM ACCOUNT_OFFICERS WHERE AO_STATUS = 0";
	var country = document.getElementById(txtCountry).value;
	var leBook = document.getElementById(txtLeBook).value;
	var accountOfficer = document.getElementById(txtAccountOfficer).value;
	if(stringHasValue(leBook)){
		query =  query+" AND LE_BOOK LIKE ___"+leBook+"---! ";
	}
	if(stringHasValue(country)){
		query =  query+" AND COUNTRY LIKE ___"+country+"---! ";
	}
	if(stringHasValue(accountOfficer)){
		query =  query+" AND ACCOUNT_OFFICER LIKE ___"+accountOfficer+"---! ";
	}
	query = query + " ORDER BY ACCOUNT_OFFICER";
	fnQueryString(txtAccountOfficer, '', txtAccountOfficerName, "<message:message code='accountOfficer'/>", "<message:message code='name'/>", '', title, query, 0);	
}
function fnAccountOfficerLocal(txtAccountOfficer, txtAccountOfficerName, txtCountry, txtLeBook,title){
	var query = "SELECT ACCOUNT_OFFICER, AO_NAME FROM ACCOUNT_OFFICERS";
	var country = document.getElementById(txtCountry).value;
	var leBook = document.getElementById(txtLeBook).value;
	var accountOfficer = document.getElementById(txtAccountOfficer).value;
	var isFirst = true;
	if(stringHasValue(leBook)){
		if(isFirst){
			query =  query+" WHERE LE_BOOK = ___"+leBook+"--- ";
			isFirst = false;
		}else{
			query =  query+" AND LE_BOOK = ___"+leBook+"--- ";
		}
	} 
	if(stringHasValue(country)){
		if(isFirst){
			isFirst = false;
			query =  query+" WHERE COUNTRY = ___"+country+"--- ";
		}else{
			query =  query+" AND COUNTRY = ___"+country+"--- ";
		}
	}
	if(stringHasValue(accountOfficer)){
		if(isFirst){
			query =  query+" WHERE ACCOUNT_OFFICER LIKE ___"+accountOfficer+"%---! ";	
		}else{
			query =  query+" AND ACCOUNT_OFFICER LIKE ___"+accountOfficer+"%---! ";
		}
	}
	query = query + " ORDER BY ACCOUNT_OFFICER";
	fnQueryString(txtAccountOfficer, '' , txtAccountOfficerName, "<message:message code='accountOfficer'/>", "<message:message code='name'/>", '', title, query, 0);	
}
function fnGlCodes(txtVisionGl, txtVisionGlDesc, txtCountry, txtLeBook,title){
	var query = "SELECT VISION_GL, GL_DESCRIPTION FROM GL_CODES WHERE GL_STATUS = 0";
	var country = document.getElementById(txtCountry).value;
	var leBook = document.getElementById(txtLeBook).value;
	var visionGl = document.getElementById(txtVisionGl).value;
	if(stringHasValue(leBook)){
		query =  query+" AND LE_BOOK LIKE ___"+leBook+"---! ";
	}
	if(stringHasValue(country)){
		query =  query+" AND COUNTRY LIKE ___"+country+"---! ";
	}		
	if(stringHasValue(visionGl)){
		query =  query+" AND VISION_GL LIKE ___"+visionGl+"---! ";
	}
	query = query + " ORDER BY VISION_GL";
	fnQueryString(txtVisionGl,'', txtVisionGlDesc, "<message:message code='visionGL'/>", "<message:message code='description'/>", '', title, query, 0);	
}
function fnVisionOuc(txtVisionOuc, txtVisionOucDesc, txtCountry, txtLeBook,title){
	var query = "SELECT VISION_OUC, OUC_DESCRIPTION FROM OUC_CODES WHERE OUC_STATUS = 0";
	var country = document.getElementById(txtCountry).value;
	var leBook = document.getElementById(txtLeBook).value;
	var visionOuc = document.getElementById(txtVisionOuc).value;		
	if(stringHasValue(leBook)){
		query =  query+" AND LE_BOOK LIKE ___"+leBook+"---! ";
	}
	if(stringHasValue(country)){
		query =  query+" AND COUNTRY LIKE ___"+country+"---! ";
	}		
	if(stringHasValue(visionOuc)){
		query =  query+" AND VISION_OUC LIKE ___"+visionOuc+"---! ";
	}
	query = query + " ORDER BY VISION_OUC";
	fnQueryString(txtVisionOuc, '', txtVisionOucDesc, "<message:message code='visionOUC'/>", "<message:message code='description'/>", '', title, query, 0);
}
function fnVisionOucLocal(txtVisionOuc, txtVisionOucDesc, txtCountry, txtLeBook,title){
	var query = "SELECT VISION_OUC, OUC_DESCRIPTION FROM OUC_CODES";
	var country = document.getElementById(txtCountry).value;
	var leBook = document.getElementById(txtLeBook).value;
	var visionOuc = document.getElementById(txtVisionOuc).value;		
	var isFirst = true;
	if(stringHasValue(leBook)){
		if(isFirst){
			query =  query+" WHERE LE_BOOK = ___"+leBook+"--- ";
			isFirst = false;
		}else{
			query =  query+" AND LE_BOOK = ___"+leBook+"--- ";
		}
	} 
	if(stringHasValue(country)){
		if(isFirst){
			isFirst = false;
			query =  query+" WHERE COUNTRY = ___"+country+"--- ";
		}else{
			query =  query+" AND COUNTRY = ___"+country+"--- ";
		}
	}
	if(stringHasValue(visionOuc)){
		if(isFirst){
			query =  query+" WHERE VISION_OUC LIKE ___"+visionOuc+"---! ";	
		}else{
			query =  query+" AND VISION_OUC LIKE ___"+visionOuc+"---! ";
		}
	}
	query = query + " ORDER BY VISION_OUC";
	fnQueryString(txtVisionOuc, txtVisionOucDesc, '', "<message:message code='visionOUC'/>", "<message:message code='description'/>", '', title, query, 0);
}

function fnGlEnrichId(txtGlEnrichId, txtGlEnrichDesc,title){
	var query = "SELECT GL_ENRICH_ID, GL_ENRICH_DESCRIPTION FROM GL_ENRICH_IDS WHERE GL_ENRICH_STATUS = 0";
	var glEnrichId = document.getElementById(txtGlEnrichId).value;
	if(stringHasValue(glEnrichId)){
		query =  query+" AND GL_ENRICH_ID LIKE ___"+glEnrichId+"---! ";
	}
	query = query + " ORDER BY GL_ENRICH_ID";
	fnQueryString(txtGlEnrichId,'', txtGlEnrichDesc, "<message:message code='glEnrichId'/>", "<message:message code='description'/>", '', title, query, 0);
}

function fnCurrency(txtCurrency, txtCurrencyDesc,title){
	var query = "SELECT CURRENCY, CCY_DESCRIPTION FROM CURRENCIES WHERE CCY_STATUS = 0";
	var currency = document.getElementById(txtCurrency).value;
	if(stringHasValue(currency)){
		query =  query+" AND CURRENCY LIKE ___"+currency+"---! ";
	}
	query = query + " ORDER BY CURRENCY";
	fnQueryString(txtCurrency,'', txtCurrencyDesc, "<message:message code='currency'/>", "<message:message code='description'/>", '', title, query, 0);
}

function fnPoolCodes(txtPoolCode, txtPoolCodeDesc, txtCountry, txtLeBook,title){
	var query = "SELECT POOL_CODE, POOL_CODE_DESCRIPTION FROM POOL_CODES WHERE POOL_CODE_STATUS = 0";
	var country = document.getElementById(txtCountry).value;
	var leBook = document.getElementById(txtLeBook).value;
	var poolCode = document.getElementById(txtPoolCode).value;
	if(stringHasValue(leBook)){
		query =  query+" AND LE_BOOK = ___"+leBook+"--- ";
	} 
	if(stringHasValue(country)){
		query =  query+" AND COUNTRY = ___"+country+"--- "; 
	}
	if(stringHasValue(poolCode)){
		query =  query+" AND POOL_CODE LIKE ___"+poolCode+"---! ";
	}
	query = query + " ORDER BY POOL_CODE";
	fnQueryString(txtPoolCode,'', txtPoolCodeDesc, "<message:message code='poolCode'/>", "<message:message code='description'/>", '', title, query, 0);	
}
function fnCustomers(txtCustomerId, txtCustomerIdDesc, txtCountry, txtLeBook,title){
	
	var query = "SELECT CUSTOMER_ID, CUSTOMER_NAME FROM CUSTOMERS WHERE CUSTOMER_STATUS = 0";
	
	var country = document.getElementById(txtCountry).value;
	var leBook = document.getElementById(txtLeBook).value;
	var customerId = document.getElementById(txtCustomerId).value;
		
	if(stringHasValue(leBook)){
		query =  query+" AND LE_BOOK = ___"+leBook+"--- ";
	} 
	if(stringHasValue(country)){
		query =  query+" AND COUNTRY = ___"+country+"--- "; 
	}
	if(stringHasValue(customerId)){
		query =  query+" AND CUSTOMER_ID LIKE ___"+customerId+"---! ";
	}
	query = query + " ORDER BY CUSTOMER_ID";
	fnQueryString(txtCustomerId,'',txtCustomerIdDesc, "<message:message code='customerId'/>", "<message:message code='customerName'/>", '', title, query, 0);		
}
function fnCustomersLocal(txtCustomerId, txtCustomerIdDesc, txtCountry, txtLeBook,title){
	var query = "SELECT CUSTOMER_ID, CUSTOMER_NAME FROM CUSTOMERS";
	
	var country = document.getElementById(txtCountry).value;
	var leBook = document.getElementById(txtLeBook).value;
	var customerId = document.getElementById(txtCustomerId).value;
	
	var isFirst = true;
	if(stringHasValue(leBook)){
		if(isFirst){
			query =  query+" WHERE LE_BOOK = ___"+leBook+"--- ";
			isFirst = false;
		}else{
			query =  query+" AND LE_BOOK = ___"+leBook+"--- ";
		}
	} 
	if(stringHasValue(country)){
		if(isFirst){
			isFirst = false;
			query =  query+" WHERE COUNTRY = ___"+country+"--- ";
		}else{
			query =  query+" AND COUNTRY = ___"+country+"--- ";
		}
	}
	if(stringHasValue(customerId)){
		if(isFirst){
			query =  query+" WHERE CUSTOMER_ID LIKE ___"+customerId+"---! ";	
		}else{
			query =  query+" AND CUSTOMER_ID LIKE ___"+customerId+"---! ";
		}
	}
	query = query + " ORDER BY CUSTOMER_ID";
	fnQueryString(txtCustomerId, '', txtCustomerIdDesc, "<message:message code='customerId'/>", "<message:message code='customerName'/>", '', title, query, 0);	
}
function fnNaicsCodes(txtNaicsCode, txtNaicsCodeDesc,title){
	var query = "SELECT NAICS_CODE, NAICS_DESCRIPTION FROM NAICS_CODES WHERE NAICS_STATUS = 0";
	var naicsCode = document.getElementById(txtNaicsCode).value;
	if(stringHasValue(naicsCode)){
		query =  query+" AND NAICS_CODE LIKE ___"+naicsCode+"---! ";
	}
	query = query + " ORDER BY NAICS_CODE";
	fnQueryString(txtNaicsCode, '', txtNaicsCodeDesc, "<message:message code='naicsCode'/>", "<message:message code='description'/>", '', title, query, 0);	
}
function fnCountry(txtCurrentCountry, txtCurrentCountryDesc, txtMainCountry,title){
	var query = "SELECT COUNTRY, COUNTRY_DESCRIPTION FROM COUNTRIES WHERE COUNTRY_STATUS = 0";
	var mainCountry = document.getElementById(txtCurrentCountry).value;
	var currentCountry = document.getElementById(txtCurrentCountry).value;
	if(stringHasValue(mainCountry)){
		query =  query+" AND COUNTRY = '"+mainCountry+"' ";
	}
	if(stringHasValue(currentCountry)){
		query =  query+" AND COUNTRY LIKE ___"+currentCountry+"---! ";
	}
	query = query + " ORDER BY COUNTRY";
	fnQueryString(txtCurrentCountry, '' , txtCurrentCountryDesc, "<message:message code='country'/>", "<message:message code='description'/>", '', title, query, 0);	
}
function fnCustomerAttributes(txtCustomerAttribute, txtCustomerAttributeName,title){
	
	var query = "SELECT CUSTOMER_ATTRIBUTE, CUSTOMER_ATTRIBUTE_NAME FROM CUSTOMER_ATTRIBUTES WHERE CUSTOMER_ATT_STATUS = 0";
	var customerAttribute = document.getElementById(txtCustomerAttribute).value;
	if(stringHasValue(customerAttribute)){
		query =  query+" AND CUSTOMER_ATTRIBUTE LIKE ___"+customerAttribute+"---! ";
	}
	query = query + " ORDER BY CUSTOMER_ATTRIBUTE";
	fnQueryString(txtCustomerAttribute, '' , txtCustomerAttributeName, "<message:message code='customerAttribute'/>", "<message:message code='attributeName'/>", '', title, query, 0);	
}
function fnMrlWithSourceType(txtMrlLine, txtMrlLineDesc,title){
	var query = "SELECT MRL_LINE, MRL_DESCRIPTION FROM MRL_LINES WHERE MRL_STATUS = 0 AND SOURCE_TYPE = 0";
	var mrlLine = document.getElementById(txtMrlLine).value;
	if(stringHasValue(mrlLine)){
		query =  query+" AND MRL_LINE LIKE ___"+mrlLine+"---! ";
	}
	query = query + " ORDER BY MRL_LINE";
	fnQueryString(txtMrlLine, '', txtMrlLineDesc, "<message:message code='mrlLine'/>", "<message:message code='description'/>", '', title, query, 0);		
}

function fnOucAttribute(txtOucAttribute, txtOucAttributeDesc, level ,title){
	var query = "SELECT OUC_ATTRIBUTE, OUC_ATT_DESCRIPTION FROM OUC_ATTRIBUTES WHERE OUC_ATT_STATUS = 0 AND OUC_ATTRIBUTE_LEVEL = "+level;
	var oucAttribute = document.getElementById(txtOucAttribute).value;	
	if(stringHasValue(oucAttribute)){
		query =  query+" AND OUC_ATTRIBUTE LIKE ___"+oucAttribute+"---! ";
	}
	query = query + " ORDER BY OUC_ATTRIBUTE";
	fnQueryString(txtOucAttribute, '', txtOucAttributeDesc, "<message:message code='oucAttribute'/>", "<message:message code='description'/>", '', title, query, 0);	
}

function fnProductAttribute(txtProductAttribute, txtProductAttributeDesc, level ,title){
	var query = "SELECT Product_ATTRIBUTE, PRODUCT_ATTR_DESCRIPTION FROM PRODUCT_ATTRIBUTES WHERE PRODUCT_ATTR_STATUS = 0 AND PRODUCT_ATTRIBUTE_LEVEL = "+level;
	var productAttribute = document.getElementById(txtProductAttribute).value;
	if(stringHasValue(productAttribute)){
		query =  query+" AND Product_ATTRIBUTE LIKE ___"+productAttribute+"---! ";
	}
	query = query + " ORDER BY Product_ATTRIBUTE";
	fnQueryString(txtProductAttribute, '', txtProductAttributeDesc, "<message:message code='productAttribute'/>", "<message:message code='description'/>", '', title, query, 0);	
}
function fnMrlAttribute(txtMrlAttribute, txtMrlAttributeDesc, level ,title){
	var query = "SELECT MRL_ATTRIBUTE, MRL_ATTRIBUTE_DESCRIPTION FROM MRL_ATTRIBUTES WHERE MRL_ATTRIBUTE_STATUS = 0  ";
	var mrlAttribute = document.getElementById(txtMrlAttribute).value;
	if(stringHasValue(mrlAttribute)){
		query =  query+" AND MRL_ATTRIBUTE LIKE ___"+mrlAttribute+"---! ";
	}
	if(level!=0)
		query =  query+" AND MRL_ATTRIBUTE_LEVEL = "+level;
		
	query = query + " ORDER BY MRL_ATTRIBUTE";
	fnQueryString(txtMrlAttribute, '', txtMrlAttributeDesc, "<message:message code='mrlAttribute'/>", "<message:message code='description'/>", '', title, query, 0);
}

function fnFrlAttribute(txtFrlAttribute, txtFrlAttributeDesc, level ,title){
	var query = "SELECT FRL_ATTRIBUTE, FRL_ATTRIBUTE_DESCRIPTION FROM FRL_ATTRIBUTES WHERE FRL_ATTRIBUTE_STATUS = 0 AND FRL_ATTRIBUTE_LEVEL = "+level;
	var frlAttribute = document.getElementById(txtFrlAttribute).value;
	if(stringHasValue(frlAttribute)){
		query =  query+" AND FRL_ATTRIBUTE LIKE ___"+frlAttribute+"---! ";
	}
	query = query + " ORDER BY FRL_ATTRIBUTE";
	fnQueryString(txtFrlAttribute, '' , txtFrlAttributeDesc, "<message:message code='frlAttribute'/>", "<message:message code='description'/>", '', title, query, 0);		
}

function fnFrlAttributePending(txtFrlAttribute, txtFrlAttributeDesc, level ,title){
	var frlAttribute = document.getElementById(txtFrlAttribute).value;
	var query = "";
	var queryApprove = "SELECT FRL_ATTRIBUTE, FRL_ATTRIBUTE_DESCRIPTION FROM FRL_ATTRIBUTES TAppr WHERE Not Exists (Select * From FRL_ATTRIBUTES_PEND TPend Where TPend.FRL_ATTRIBUTE = TAppr.FRL_ATTRIBUTE) AND FRL_ATTRIBUTE_STATUS = 0 AND FRL_ATTRIBUTE_LEVEL = "+level;
	var queryPend ="SELECT FRL_ATTRIBUTE, FRL_ATTRIBUTE_DESCRIPTION FROM FRL_ATTRIBUTES_PEND WHERE FRL_ATTRIBUTE_STATUS = 0 AND FRL_ATTRIBUTE_LEVEL = "+level; 
	if(stringHasValue(frlAttribute)){
		queryApprove =  queryApprove+" AND FRL_ATTRIBUTE LIKE ___"+frlAttribute+"---! ";
		queryPend =  queryPend+" AND FRL_ATTRIBUTE LIKE ___"+frlAttribute+"---! ";
	}
	query = queryApprove+" UNION "+queryPend;
	query = query + " ORDER BY FRL_ATTRIBUTE";
	fnQueryString(txtFrlAttribute, '' , txtFrlAttributeDesc, "<message:message code='frlAttribute'/>", "<message:message code='description'/>", '', title, query, 0);
}

function fnOucAttributePending(txtOucAttribute, txtOucAttributeDesc, level ,title){
	var oucAttribute = document.getElementById(txtOucAttribute).value;
	var query = "";
	var queryApprove = "SELECT OUC_ATTRIBUTE, OUC_ATT_DESCRIPTION FROM OUC_ATTRIBUTES TAppr WHERE Not Exists (Select * From OUC_ATTRIBUTES_PEND TPend Where TPend.OUC_ATTRIBUTE = TAppr.OUC_ATTRIBUTE) AND OUC_ATT_STATUS = 0 AND OUC_ATTRIBUTE_LEVEL = "+level;
	var queryPend ="SELECT OUC_ATTRIBUTE, OUC_ATT_DESCRIPTION FROM OUC_ATTRIBUTES_PEND WHERE OUC_ATT_STATUS = 0 AND OUC_ATTRIBUTE_LEVEL = "+level; 
	if(stringHasValue(oucAttribute)){
		queryApprove =  queryApprove+" AND OUC_ATTRIBUTE LIKE ___"+oucAttribute+"---! ";
		queryPend =  queryPend+" AND OUC_ATTRIBUTE LIKE ___"+oucAttribute+"---! ";
	}
	query = queryApprove+" UNION "+queryPend;
	query = query + " ORDER BY OUC_ATTRIBUTE";
	fnQueryString(txtOucAttribute, '', txtOucAttributeDesc, "<message:message code='oucAttribute'/>", "<message:message code='description'/>", '', title, query, 0);	
}

function fnProductAttributePending(txtProductAttribute, txtProductAttributeDesc, level ,title){
	var productAttribute = document.getElementById(txtProductAttribute).value;
	var query = "";
	var queryApprove = "SELECT PRODUCT_ATTRIBUTE, PRODUCT_ATTR_DESCRIPTION FROM PRODUCT_ATTRIBUTES TAppr WHERE Not Exists (Select * From PRODUCT_ATTRIBUTES_PEND TPend Where TPend.PRODUCT_ATTRIBUTE = TAppr.PRODUCT_ATTRIBUTE) AND PRODUCT_ATTR_STATUS = 0 AND PRODUCT_ATTRIBUTE_LEVEL = "+level;
	var queryPend ="SELECT PRODUCT_ATTRIBUTE, PRODUCT_ATTR_DESCRIPTION FROM PRODUCT_ATTRIBUTES_PEND WHERE PRODUCT_ATTR_STATUS = 0 AND PRODUCT_ATTRIBUTE_LEVEL = "+level; 
	if(stringHasValue(productAttribute)){
		queryApprove =  queryApprove+" AND PRODUCT_ATTRIBUTE LIKE ___"+productAttribute+"---! ";
		queryPend =  queryPend+" AND PRODUCT_ATTRIBUTE LIKE ___"+productAttribute+"---! ";
	}
	query = queryApprove+" UNION "+queryPend;
	query = query + " ORDER BY PRODUCT_ATTRIBUTE";
	fnQueryString(txtProductAttribute, '', txtProductAttributeDesc, "<message:message code='productAttribute'/>", "<message:message code='description'/>", '', title, query, 0);	
}
function fnMrlAttributePending(txtMrlAttribute, txtMrlAttributeDesc, level ,title){
	var mrlAttribute = document.getElementById(txtMrlAttribute).value;
	var query = "";
	var queryApprove = "SELECT MRL_ATTRIBUTE, MRL_ATTRIBUTE_DESCRIPTION FROM MRL_ATTRIBUTES TAppr WHERE Not Exists (Select * From MRL_ATTRIBUTES_PEND TPend Where TPend.MRL_ATTRIBUTE = TAppr.MRL_ATTRIBUTE) AND MRL_ATTRIBUTE_STATUS = 0 AND MRL_ATTRIBUTE_LEVEL = "+level;
	var queryPend ="SELECT MRL_ATTRIBUTE, MRL_ATTRIBUTE_DESCRIPTION FROM MRL_ATTRIBUTES_PEND WHERE MRL_ATTRIBUTE_STATUS = 0 AND MRL_ATTRIBUTE_LEVEL = "+level; 
	if(stringHasValue(mrlAttribute)){
		queryApprove =  queryApprove+" AND MRL_ATTRIBUTE LIKE ___"+mrlAttribute+"---! ";
		queryPend =  queryPend+" AND MRL_ATTRIBUTE LIKE ___"+mrlAttribute+"---! ";
	}
	query = queryApprove+" UNION "+queryPend;
	query = query + " ORDER BY MRL_ATTRIBUTE";
	fnQueryString(txtMrlAttribute, '', txtMrlAttributeDesc, "<message:message code='mrlAttribute'/>", "<message:message code='description'/>", '', title, query, 0);	
}
function fnTransCode(txtTransactionCode, txtTransCodeDesc, txtCountry, txtLeBook, transactionChannel,title){
	var transactionCode = document.getElementById(txtTransactionCode).value;
	var country = document.getElementById(txtCountry).value;
	var leBook = document.getElementById(txtLeBook).value;
	var query = "SELECT TRANSACTION_CODE, TRANS_CODE_DESCRIPTION FROM TRANSACTION_CODES WHERE TRANS_CODE_STATUS = 0";
	if(stringHasValue(leBook)){
		query =  query+" AND LE_BOOK = ___"+leBook+"--- ";
	} 
	if(stringHasValue(country)){
		query =  query+" AND COUNTRY = ___"+country+"--- "; 
	}
	if(stringHasValue(transactionChannel) && "-1" != transactionChannel){
		query =  query+" AND TRANSACTION_CHANNEL = '"+transactionChannel+"' ";
	}
	if(stringHasValue(transactionCode)){
		query =  query+" AND TRANSACTION_CODE LIKE ___"+transactionCode+"---! ";
	}
	query = query + " ORDER BY TRANSACTION_CODE";
	fnQueryString(txtTransactionCode,'',txtTransCodeDesc, "<message:message code='TransactionCode'/>", "<message:message code='description'/>", '', title, query, 0);	
}
function fnTransCodeGrp(txtTransactionCodeGroup, txtTransCodeGroupDesc, txtCountry, txtLeBook, transactionChannel,title){
	var transactionCodeGroup = document.getElementById(txtTransactionCodeGroup).value;
	var country = document.getElementById(txtCountry).value;
	var leBook = document.getElementById(txtLeBook).value;
	var query = "SELECT TRANSACTION_CODE_GROUP, TRANS_CODE_GROUP_DESC FROM TRANSACTION_CODE_GROUPS WHERE TRANS_CODE_GROUP_STATUS = 0";
	if(txtLeBook != null && stringHasValue(txtLeBook.value)){
		query =  query+" AND LE_BOOK = ___"+leBook+"--- ";
	} 
	if(txtCountry != null && stringHasValue(txtCountry.value)){
		query =  query+" AND COUNTRY = ___"+country+"--- "; 
	}
	if(stringHasValue(transactionChannel) && "-1" != transactionChannel){
		query =  query+" AND TRANSACTION_CHANNEL = '"+transactionChannel+"' ";
	}
	if(stringHasValue(transactionCodeGroup)){
		query =  query+" AND TRANSACTION_CODE_GROUP LIKE ___"+transactionCodeGroup+"---! ";
	}
	query = query + " ORDER BY TRANSACTION_CODE_GROUP";
	fnQueryString(txtTransactionCodeGroup, '', txtTransCodeGroupDesc, "<message:message code='transCodeGroup'/>", "<message:message code='description'/>", '', title, query, 0);	
}

function fnJobCodes(txtJobCode, txtJobCodeDesc,title){
	var jobCode = document.getElementById(txtJobCode).value;
	var query = "SELECT JOB_CODE, JOB_CODE_DESCRIPTION FROM JOB_CODES WHERE JOB_CODE_STATUS = 0";
	if(stringHasValue(jobCode)){
		query =  query+" AND JOB_CODE LIKE ___"+jobCode+"---! ";
	}
	query = query + " ORDER BY JOB_CODE";
	fnQueryString(txtJobCode, '', txtJobCodeDesc, "<message:message code='jobCode'/>", "<message:message code='description'/>", '', title, query, 0);	
}

function fnAccounts(txtAccountNo, txtAccountName, txtCountry, txtLeBook,title){
	var accountNo = document.getElementById(txtAccountNo).value;
	var country = document.getElementById(txtCountry).value;
	var leBook = document.getElementById(txtLeBook).value;
	var query = "SELECT ACCOUNT_NO, ACCOUNT_NAME FROM ACCOUNTS WHERE ACCOUNT_STATUS = 0";
	if(stringHasValue(leBook)){
		query =  query+" AND LE_BOOK = ___"+leBook+"--- ";
	} 
	if(stringHasValue(country)){
		query =  query+" AND COUNTRY = ___"+country+"--- "; 
	}
	if(stringHasValue(accountNo)){
		query =  query+" AND ACCOUNT_NO LIKE ___"+accountNo+"---! ";
	}
	query = query + " ORDER BY ACCOUNT_NO";
	fnQueryString(txtAccountNo, '' , txtAccountName, "<message:message code='accountNo'/>", "<message:message code='accountName'/>", '', title, query, 0);	
}
function fnAccountsDly(txtAccountNo, txtAccountName, txtCountry, txtLeBook,title){
	var accountNo = document.getElementById(txtAccountNo).value;
	var country = document.getElementById(txtCountry).value;
	var leBook = document.getElementById(txtLeBook).value;
	var query = "SELECT ACCOUNT_NO, ACCOUNT_NAME FROM ACCOUNTS_DLY WHERE ACCOUNT_STATUS = 0";
	if(stringHasValue(leBook)){
		query =  query+" AND LE_BOOK = ___"+leBook+"--- ";
	} 
	if(stringHasValue(country)){
		query =  query+" AND COUNTRY = ___"+country+"--- "; 
	}
	if(stringHasValue(accountNo)){
		query =  query+" AND ACCOUNT_NO LIKE ___"+accountNo+"---! ";
	}
	query = query + " ORDER BY ACCOUNT_NO";
	fnQueryString(txtAccountNo, '' , txtAccountName, "<message:message code='accountNo'/>", "<message:message code='accountName'/>", '', title, query, 0);
}
function fnCostCenter(txtCostCenter, txtCostCenterDesc,title){
	var costCenter = document.getElementById(txtCostCenter).value;
	var query = "SELECT COST_CENTER, COST_CENTER_DESCRIPTION FROM COST_CENTERS WHERE COST_CENTER_STATUS = 0";
	if(stringHasValue(costCenter)){
		query =  query+" AND COST_CENTER LIKE ___"+costCenter+"---! ";
	}
	query = query + " ORDER BY COST_CENTER";
	fnQueryString(txtCostCenter, '', txtCostCenterDesc, "<message:message code='costCenter'/>", "<message:message code='description'/>", '', title, query, 0);	
}
function fnDealType(txtDealType, txtDealSubType,title){
	var dealType = document.getElementById(txtDealType).value;
	var query = "SELECT DISTINCT DEAL_TYPE,DEAL_SUB_TYPE FROM CONTRACTS WHERE CONTRACT_STATUS = 0";
	if(stringHasValue(dealType)){
		query =  query+" AND DEAL_TYPE LIKE ___"+dealType+"---! ";
	}
	query = query + " ORDER BY DEAL_TYPE";
	fnQueryString(txtDealType, '', txtDealSubType, "<message:message code='dealType'/>", "<message:message code='accountName'/>", '', title, query, 0);
}
function fnAllCustomerAttributes(txtCustomerAttribute, txtCustomerAttributeName,title){
	var customerAttribute = document.getElementById(txtCustomerAttribute).value;
	var query = "SELECT CUSTOMER_ATTRIBUTE, CUSTOMER_ATTRIBUTE_NAME FROM CUSTOMER_ATTRIBUTES ";
	if(stringHasValue(customerAttribute)){
		query =  query+" WHERE CUSTOMER_ATTRIBUTE LIKE ___"+customerAttribute+"---! ";
	}
	query = query + " ORDER BY CUSTOMER_ATTRIBUTE";
	fnQueryString(txtCustomerAttribute, '', txtCustomerAttributeName, "<message:message code='customerAttribute'/>", "<message:message code='attributeName'/>", '', title, query, 0);	
}
function fnGradeCode(txtGradeCode, txtGradeCodeDesc,title){
	var bradeCode = document.getElementById(txtGradeCode).value;
	var query = "SELECT GRADE_CODE, GRADE_DESCRIPTION FROM BANK_GRADES WHERE GRADE_STATUS = 0";
	if(stringHasValue(bradeCode)){
		query =  query+" AND GRADE_CODE LIKE ___"+bradeCode+"---! ";
	}
	query = query + " ORDER BY GRADE_CODE";
	fnQueryString(txtGradeCode, '', txtGradeCodeDesc, "<message:message code='gradeCode'/>", "<message:message code='attributeName'/>", '', title, query, 0);	
}
function fnStaffIds(txtStaffId, txtName, txtCountry, txtLeBook,title){
	var staffId = document.getElementById(txtStaffId).value;
	var country = document.getElementById(txtCountry).value;
	var leBook = document.getElementById(txtLeBook).value;
	var query = "SELECT STAFF_ID, STAFF_NAME FROM STAFF_ID WHERE STF_STATUS = 0";
	if(stringHasValue(leBook)){
		query =  query+" AND LE_BOOK = ___"+leBook+"--- ";
	} 
	if(stringHasValue(country)){
		query =  query+" AND COUNTRY = ___"+country+"--- "; 
	}
	if(stringHasValue(staffId)){
		query =  query+" AND STAFF_ID LIKE ___"+staffId+"---! ";
	}
	query = query + " ORDER BY STAFF_ID";
	fnQueryString(txtStaffId, '', txtName, "<message:message code='reportingLine'/>", "<message:message code='description'/>", '', title, query, 0);	
}
function fnMgtLines(txtMgtLine, txtMgtLineDesc, txtMgtLineLevel,title){
	var mgtLine = document.getElementById(txtMgtLine).value;
	var query = "SELECT MGT_LINE, MGT_LINE_DESCRIPTION FROM MGT_LINES WHERE MGT_STATUS = 0";
	if(stringHasValue(txtMgtLineLevel)){
		query =  query+" AND MGT_LINE_LEVEL = "+txtMgtLineLevel;
	}
	if(stringHasValue(mgtLine)){
		query =  query+" AND MGT_LINE LIKE ___"+mgtLine+"---! ";
	}
	query = query + " ORDER BY MGT_LINE";
	fnQueryString(txtMgtLine, '', txtMgtLineDesc, "<message:message code='mgtLine'/>", "<message:message code='description'/>", '', title, query, 0);	
}

function fnRegionProvince(txtRegionProvince, txtRegionProvinceDesc, level ,title){
	var regionProvince = document.getElementById(txtRegionProvince).value;
	var query = "Select REGION_PROVINCE, OUC_DESCRIPTION from OUC_CODES JOIN OUC_ATTRIBUTES ON OUC_ATTRIBUTE = REGION_PROVINCE "+
		"WHERE OUC_STATUS = 0 AND OUC_ATTRIBUTE_LEVEL = "+level;
	if(stringHasValue(regionProvince)){
		query =  query+" AND REGION_PROVINCE LIKE ___"+regionProvince+"---! ";
	}
	query = query + " ORDER BY REGION_PROVINCE";
	fnQueryString(txtRegionProvince, '', txtRegionProvinceDesc, "<message:message code='regionProvince'/>", "<message:message code='description'/>", '', title, query, 0);
}
function fnLegalVehicle(txtLegalVehicle, txtLvDescription, title){
	var legalVehicle = document.getElementById(txtLegalVehicle).value;
	var query = "SELECT LEGAL_VEHICLE, LV_DESCRIPTION FROM LEGAL_VEHICLES WHERE LV_Status = 0";
	if(stringHasValue(legalVehicle)){
		query =  query+" AND LEGAL_VEHICLE LIKE ___"+legalVehicle+"---! ";
	}
	query = query + " ORDER BY LEGAL_VEHICLE";
	fnQueryString(txtLegalVehicle, '', txtLvDescription, "<message:message code='legalVehicle'/>", "<message:message code='description'/>", '', title, query, 0);
}
function fnUsers(txtUserId, txtUserDescription, title){
	var userId = document.getElementById(txtUserId).value;
	var query = "SELECT VISION_ID, USER_NAME FROM VISION_USERS WHERE USER_STATUS = 0";
	if(stringHasValue(userId)){
		query =  query+" AND VISION_ID LIKE ___"+userId+"---! ";
	}
	query = query + " ORDER BY VISION_ID";
	fnQueryString(txtUserId,'', txtUserDescription, "<message:message code='visionId'/>", "<message:message code='userName'/>", '', title, query, 0);	
}
function fnMgtReference(txtOldMgtReference, txtOldMgtReferenceDescription,title){
	var oldMgtReference = document.getElementById(txtOldMgtReference).value;
	var query = "SELECT MGT_REFERENCE, YEAR FROM MGT_HEADERS WHERE MGT_HEADERS_STATUS = 40";
	if(stringHasValue(oldMgtReference)){
		query =  query+" AND MGT_REFERENCE LIKE ___"+oldMgtReference+"---! ";
	}
	query = query + " ORDER BY MGT_REFERENCE";
	fnQueryString(txtOldMgtReference, txtOldMgtReferenceDescription, '', "<message:message code='mgtReference'/>", "<message:message code='year'/>", '', title, query, 0);
}
function fnOldMgtReference(txtOldMgtReference, txtOldMgtReferenceDescription,txtYear,title){
	var oldMgtReference = document.getElementById(txtOldMgtReference).value;
	var year = document.getElementById(txtYear).value;
	var query = "SELECT MGT_REFERENCE, YEAR FROM MGT_HEADERS WHERE MGT_HEADERS_STATUS = 40";
	if(stringHasValue(year)){
		query =  query+" AND YEAR LIKE '"+year+"' ";
	}
	if(stringHasValue(oldMgtReference)){
		query =  query+" AND MGT_REFERENCE LIKE ___"+oldMgtReference+"---! ";
	}
	query = query + " ORDER BY MGT_REFERENCE";
	fnQueryString(txtOldMgtReference, txtOldMgtReferenceDescription, '', "<message:message code='mgtReference'/>", "<message:message code='year'/>", '', title, query, 0);
}
function fnAllocationSequence(txtMgtReference, txtMgtReferenceDescription, title){
	var mgtReference = document.getElementById(txtMgtReference).value;
	var query = "SELECT ALLOCATION_SEQUENCE, ALLOCATION_DESCRIPTION FROM ALLOCATION_CONTROLS WHERE ALLOCATION_STATUS = 0";
	if(stringHasValue(mgtReference)){
		query =  query+" AND ALLOCATION_SEQUENCE LIKE ___"+mgtReference+"---! ";
	}
	query = query + " ORDER BY ALLOCATION_SEQUENCE";
	fnQueryString(txtMgtReference, txtMgtReferenceDescription, '', "<message:message code='oldSequence'/>", "<message:message code='description'/>", '', title, query, 0);
}
function fnProgram(txtBuild, txtBuildDescription, title){
	var build = document.getElementById(txtBuild).value;
	var query = "SELECT PROGRAM, PROGRAM_DESCRIPTION FROM PROGRAMS WHERE PROGRAM_STATUS = 0";
	if(stringHasValue(build)){
		query =  query+" AND PROGRAM LIKE ___"+build+"---! ";
	}
	query = query + " ORDER BY PROGRAM";
	fnQueryString(txtBuild, '' , txtBuildDescription, "<message:message code='program'/>", "<message:message code='description'/>", '', title, query, 0);
}
function fnTableName(txtTableName, txtTableNameDescription, title){
	var tableName = document.getElementById(txtTableName).value;
	var query = "SELECT TABLE_NAME, TABLE_DESCRIPTION FROM VISION_TABLES WHERE TABLE_STATUS = 0 AND UPLOAD_ALLOWED = 'Y'";
	if(stringHasValue(tableName)){
		query =  query+" AND TABLE_NAME LIKE ___"+tableName+"---! ";
	}
	query = query + " ORDER BY TABLE_NAME";
	width1 = 280;
	width3 = 280;
	fnQueryString(txtTableName, txtTableNameDescription, '', "<message:message code='tableName'/>", "<message:message code='description'/>", '', title, query, 0);	
}
function fnCreditLine(txtCreditLine, txtCreditLineDesc,title) {
	var creditLine = document.getElementById(txtCreditLine).value;
	var query = "SELECT CREDIT_LINE, DESCRIPTION FROM CREDIT_LINES WHERE CREDIT_LINE_STATUS = 0";
	if(stringHasValue(creditLine)){
		query =  query+" AND CREDIT_LINE LIKE ___"+creditLine+"---! ";
	}
	query = query + " ORDER BY CREDIT_LINE";
	fnQueryString(txtCreditLine, txtCreditLineDesc, '', "<message:message code='creditLine'/>", "<message:message code='description'/>", '', title, query, 0);
}
function fnContractIssue(txtIssueId,txtIssueCcy,txtIssueIdDesc,title) {
	var issueId = document.getElementById(txtIssueId).value;
	var query = "SELECT ISSUE_ID,ISSUE_CCY,ISSUE_NAME from CONTRACT_ISSUES";
	if(stringHasValue(issueId)){
		query =  query+" WHERE ISSUE_ID LIKE ___"+issueId+"---! ";
	}
	query = query + " ORDER BY ISSUE_ID";
	fnQueryString(txtIssueId, txtIssueCcy, txtIssueIdDesc, "<message:message code='issueId'/>", "<message:message code='ccy'/>", "<message:message code='description'/>", title, query, 3);
}
function fnMenu(txtMenuProgram, txtMenuProgramName,title){
	var menuProgram = document.getElementById(txtMenuProgram).value;
	var query = "SELECT MENU_PROGRAM, MENU_NAME FROM VISION_MENU WHERE MENU_STATUS = 0";
	if(stringHasValue(menuProgram)){
		query =  query+" AND MENU_PROGRAM LIKE ___"+menuProgram+"---! ";
	}
	query = query + " ORDER BY MENU_PROGRAM";
	fnQueryString(txtMenuProgram, txtMenuProgramName, '', "<message:message code='menuProgram'/>", "<message:message code='menuName'/>", '', title, query, 0);
}
function fnPromptIds(txtPromptId, txtPromptIdDesc,title){
	var promptId = document.getElementById(txtPromptId).value;
	var query = "SELECT PROMPT_ID , PROMPT_DESC FROM PROMPT_IDS WHERE PROMPT_STATUS = 0";
	if(stringHasValue(promptId)){
		query =  query+" AND PROMPT_ID LIKE ___"+promptId+"---! ";
	}
	query = query + " ORDER BY PROMPT_ID";
	fnQueryString(txtPromptId, '', txtPromptIdDesc, "<message:message code='promptId'/>", "<message:message code='menuName'/>", '', title, query, 0);
}
function fnStaffIds1(txtStaffId, txtName, txtCountry, txtLeBook,title, staffId){
	var staffId = document.getElementById(txtStaffId).value;
	var country = document.getElementById(txtCountry).value;
	var leBook = document.getElementById(txtLeBook).value;
	var query = "SELECT STAFF_ID, STAFF_NAME FROM STAFF_ID WHERE STF_STATUS = 0 AND STAFF_ID != '"+staffId+"' ";
	if(stringHasValue(leBook)){
		query =  query+" AND LE_BOOK = ___"+leBook+"--- ";
	} 
	if(stringHasValue(country)){
		query =  query+" AND COUNTRY = ___"+country+"--- "; 
	}
	if(stringHasValue(staffId)){
		query =  query+" AND STAFF_ID LIKE ___"+staffId+"---! ";
	}
	query = query + " ORDER BY STAFF_ID";
	fnQueryString(txtStaffId, txtName, '', "<message:message code='appraiserId'/>", "<message:message code='appraiserName'/>", '', title, query, 0);
}
function fnProducts(txtProduct, txtProductDesc, title, status){
	var product = document.getElementById(txtProduct).value;
	var query = "SELECT PRODUCT, PRODUCT_DESCRIPTION FROM PRODUCT_CODES ";
	var product = document.getElementById(txtProduct).value;
	if(!(status instanceof Array)){
		query = query + "WHERE PRODUCT_STATUS =" + status;
	}else{
		query = query + "WHERE PRODUCT_STATUS IN (";
		for(var i  = 0;i<status.length;i++){
			query = query + status[i];
			if(i != (status.length-1)){
				query = query + ",";
			}
		}
		query = query + ")";
	}
	if(stringHasValue(product)){
		query = query + " AND PRODUCT LIKE ___"+product+"---! ";
	}
	query = query + " ORDER BY PRODUCT";
	fnQueryString(txtProduct,'', txtProductDesc, "<message:message code='product'/>", "<message:message code='description'/>", '', title, query, 0);		
}
function fnFrl(txtFrlLine, txtFrlLineDesc, title, status){
	var frlLine = document.getElementById(txtFrlLine).value;
	var query = "SELECT FRL_LINE, FRL_DESCRIPTION FROM FRL_LINES ";
	if(!(status instanceof Array)){
		query = query + "WHERE FRL_STATUS =" + status;
	}else{
		query = query + "WHERE FRL_STATUS IN (";
		for(var i  = 0;i<status.length;i++){
			query = query + status[i];
			if(i != (status.length-1)){
				query = query + ",";
			}
		}
		query = query + ")";
	}
	if(stringHasValue(frlLine)){
		query = query + " AND FRL_LINE LIKE ___"+frlLine+"---! ";
	}
	query = query + " ORDER BY FRL_LINE";
	fnQueryString(txtFrlLine,'', txtFrlLineDesc, "<message:message code='frlLine'/>", "<message:message code='description'/>", '', title, query, 0);	
}
function fnMrl(txtMrlLine, txtMrlLineDesc, title, status){
	var mrlLine = document.getElementById(txtMrlLine).value;
	var query = "SELECT MRL_LINE, MRL_DESCRIPTION FROM MRL_LINES ";
	if(!(status instanceof Array)){
		query = query + "WHERE MRL_STATUS =" + status;
	}else{
		query = query + "WHERE MRL_STATUS IN (";
		for(var i  = 0;i<status.length;i++){
			query = query + status[i];
			if(i != (status.length-1)){
				query = query + ",";
			}
		}
		query = query + ")";
	}
	if(stringHasValue(mrlLine)){
		query = query + " AND MRL_LINE LIKE ___"+mrlLine+"---! ";
	}
	query = query + " ORDER BY MRL_LINE";
	fnQueryString(txtMrlLine,'', txtMrlLineDesc, "<message:message code='mrlLine'/>", "<message:message code='description'/>", '', title, query, 0);
}
function fnUserId(txtUserId, txtUserIdDescription,title){
	var userId = document.getElementById(txtUserId).value;
	var query = "SELECT VISION_ID, USER_NAME FROM VISION_USERS WHERE USER_STATUS = 0";
	if(stringHasValue(userId)){
		query =  query+" AND VISION_ID LIKE ___"+userId+"---! ";
	}
	width1 = 100;
	width3 = 360;
	query = query + " ORDER BY VISION_ID";
	fnQueryString(txtUserId, '', txtUserIdDescription, "<message:message code='visionId'/>", "<message:message code='userName'/>", '', title, query, 0);
}

function fnCountryLeBookADF(txtCountry, txtLeBook, txtDescription, title) {
	//var query = "SELECT COUNTRY, LE_BOOK, LEB_DESCRIPTION FROM LE_BOOK WHERE LEB_STATUS = 0";
	var query = "";
	var country = document.getElementById(txtCountry).value;
	var leBook = document.getElementById(txtLeBook).value;

	if (leBook.indexOf("-") != "0") {
		var leb = leBook.split(" - ");
		leBook = leb[0];
	} else {
		leBook = leBook;
	}
	if (stringHasValue(leBook)) {
		query = query + " AND LE_BOOK LIKE ___" + leBook + "---! ";
	}
	if (country != null && stringHasValue(country)) {
		query = query + " AND COUNTRY LIKE ___" + country + "---! ";
	}
	query = query + " ORDER BY COUNTRY, LE_BOOK";
	fnQueryStackholder(txtCountry, txtLeBook, txtDescription,"<message:message code='country'/>","<message:message code='description'/>","<message:message code='stakeHolder'/>", title, query, 3,'LEB_DESCRIPTION');
}
function fnQueryStackholder(targetField1, targetField2, targetField3, header1, header3, header2, title, query, numberOfCol ,Des){
	queryString = '';
	var saltToken = $('#txtCsrfPreventionSalt').val();
	queryString=queryString+'header1='+header1;
	if(stringHasValue(header2)){
		queryString=queryString+'&header2='+header2;
	}
	queryString=queryString+'&header3='+header3;
	if(parseInt(numberOfCol)>0){
		queryString=queryString+'&numberOfCols='+numberOfCol;
	}
	queryString=queryString+'&targetField1='+targetField1;
	queryString=queryString+'&targetFieldDesc='+targetField3;
	if(stringHasValue(targetField2)){
		queryString=queryString+'&targetField2='+targetField2;
	}
	queryString=queryString+'&makerName='+title;
	if(width1 != '')
		queryString=queryString+'&coumnOneWidth='+width1;

	if(width2 != '')
		queryString=queryString+'&coumnTowWidth='+width2;

	if(width3 != '')
		queryString=queryString+'&coumnThreeWidth='+width3;	
    if(Des != '')
		queryString=queryString+'&description='+Des;	

	queryString=queryString+'&query='+query;
	queryString=queryString+'&csrfPreventionSalt='+saltToken;
	fnMagnifierContentsStackholder(numberOfCol);
	}
function fnMagnifierContentsStackholder(numberOfCol){
	var c=$('#lightcontent').attr('class');
	if(c=='white_overlaycontent ui-draggable'){

     	$(".slidingDiv").slideToggle();
         $(this).toggleClass("expanded");
         if(screen.height<=768){
         	$('.white_overlaycontent').toggleClass("expand1");
         }else{
         	$('.white_overlaycontent').toggleClass("expand");
         }
         $('#lightcontent').removeAttr('style');
         $('#lightcontent').css('display','none');
         $('#lightcontent').css('cursor','move');
         $('#lightcontent').css('z-index','1002');
         var w=$('#center').parent().width();
	 	 var aw=(w-586)/2;
	 	 $('.white_overlaycontent').css('left',aw);
	 	 $('.white_overlaycontent').css('right',aw);
     }
		if(ajx_reqMW){
			ajx_reqMW.abort();
		}
	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_reqMW= $.ajax({ url: 'StakeholderMag.html',
		type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
		data: queryString,
        beforeSend: function (){
       		/* document.getElementById('lightcontentreview').style.display='none';
           	document.getElementById('fadecontentreview').style.display='none'; */	
        	$("#fadecontentreview, #lightcontentreview").hide();
   		    showProgressBar();
	  	},complete: function (){
          	hideProgressBar();
			if(numberOfCol==2 || numberOfCol==0){
          		$('.slidingDiv1 > .display1').dataTable( {
     		 		"scrollY":"450px",
     		 		"scrollCollapse": true,
     		 		"paging": false,
     		 		"searching": false,
     		 		"info": false,
     		 		"ordering": false,
     		 		"destroy": false,
     		 		"bAutoWidth": false,
    	            "columns": [
    					{ width: '20%'},{ width: '80%' }
                          ]
     		 	  }); 
          	}else if(numberOfCol==3){
          		$('.slidingDiv1 > .display1').dataTable( {
     		 		"scrollY":"450px",
     		 		"scrollCollapse": true,
     		 		"paging": false,
     		 		"searching": false,
     		 		"info": false,
     		 		"ordering": false,
     		 		"destroy": false,
     		 		"bAutoWidth": false,
    	            "columns": [
		    					{ width: '15%'},{width: '15%'},{ width: '70%' }
                          ]
     		 	  }); 
          	}else{
          		$('.slidingDiv1 > .display1').dataTable( {
     		 		"scrollY":"450px",
     		 		"scrollCollapse": true,
     		 		"paging": false,
     		 		"searching": false,
     		 		"info": false,
     		 		"ordering": false,
     		 		"destroy": false,
     		 		"bAutoWidth": false,
    	            "columns": [
		    					{ width: '10%'},{width: '10%'},{width: '10%'},{ width: '70%' }
                          ]
     		 	  }); 
          	} 
        },success: function(output) {
        	var el = document.createElement( 'div' );
		    el.innerHTML = output;
		    var errorMsg = $(el).find('#txtErrorMsg').val();
        	if(errorMsg != 'Resend'){
	        	if(output!="" && output!="0"){
			 		$('#lightcontentreview').html(output);
		    	}else{
			 		$('#lightcontentreview').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/>.</p>');
		    	}
        	}else{
        		fnMagnifierContentsStackholder(numberOfCol);
        	}
		}
	  });
}


</script>