var existingPropsDl = [];
var existingPropsDl1 = [];
var existingProps = [];
var existingProps1 = [];
var finalExistingProps = [];
var maxRowCount = 0;
var panelMaxRowCount = 0;
var isDomChanged = false;
function disableKeyFields(disableValue) {
}
var reportTypeVal = "";
var that = "";
function leftToggle(obj) {
    that = $(obj);
    if (obj != "pop") {
        var reportType = $(obj).attr('data-type');
        reportTypeVal = reportType;
        if (!stringHasValue(reportType)) {
            showAlert("Report Type", "Please select a report type to select query", msgErrorCode, '');
            return false;
        }
        var seq = $(obj).attr('data-seq');
        document.getElementById('highLighted').value = seq;
    }
    var reportId = document.getElementById('txtreportId').value;
    if (!stringHasValue(reportId)) {
        showAlert("Report ID", "Please enter value for Report ID", msgErrorCode, 'txtreportId');
        return false;
    }
    var reportTitle = document.getElementById('txtReportTitle').value;
    if (!stringHasValue(reportTitle)) {
        showAlert("Title", "Please enter value for Title", msgErrorCode, 'txtReportTitle');
        return false;
    }
    var reportDesc = document.getElementById('txtReportDesc').value;
    if (!stringHasValue(reportDesc)) {
        showAlert("Description", "Please enter value for Description", msgErrorCode, 'txtReportDesc');
        return false;
    }
    var reportQuery = $(obj).attr('data-queryid');
    if (!stringHasValue(reportQuery)) {
        $("#toggle").trigger("click");

        var overallH = $('.menuWrap').outerHeight();
        var ulHeaderH = $('#accordion ul li.top div').height();
        var sideBarPrpH = $('#accordion .sidebar-widget').height();
        var sideBarTopH = $('.menu .sidebar-widget').height();
        var setLiH = overallH - (ulHeaderH * 3 + sideBarPrpH + sideBarTopH + 150);
        $('#accordion ul li.top ul#queryListUl').height(setLiH + "px");
        $('#accordion ul li.top ul#queryListUl').css('overflow', 'auto');
        $("#toggle").show();
        setTimeout(function () {
            $('#accordion ul li.top ul#queryListUl').height(setLiH + "px");
        }, 200);
    } else {
        validate(reportQuery, 'Y');
    }
}
function validate(queryID, showHashPop) {
    var c = $('#lightcontentHashScript').attr('class');
    if (c == 'white_overlaycontentHashScript ui-draggable expand' || c == 'white_overlaycontentHashScript ui-draggable expand1' || c == 'white_overlaycontentHashScript expand' || c == 'white_overlaycontentHashScript expand1') {
        $(".slidingDiv").stop().slideToggle();
        $(this).toggleClass("expanded");

        if (screen.height <= 768) {
            $('.white_overlaycontentHashScript').toggleClass("expand1");
        } else {
            $('.white_overlaycontentHashScript').toggleClass("expand");
        }
        $('#lightcontentHashScript').removeAttr('style');
        $('#lightcontentHashScript').fadeIn("fast");
        $('#lightcontentHashScript').css('cursor', 'move');
        var w = $('#center').parent().width();
        var aw = (w - 515) / 2;
        $('.white_overlaycontentHashScript').css('left', aw);
        $('.white_overlaycontentHashScript').css('right', aw);
    }
    var queryType = $('.' + queryID).attr('data-querytype');
    if (!stringHasValue(queryType)) {
    	var checkdata= queryID.substring(0, 5);
    	if(checkdata=="VCQD_"){
    		queryType="D";	
    	}else{
    		queryType="M";
    	}
    }

    var displayCheck = "";
    var saltToken = $("#txtCsrfPreventionSalt").val();
    var queryString = "queryId=" + queryID;
    queryString = queryString + '&queryType=' + queryType;
    queryString=queryString+'&csrfPreventionSalt='+saltToken;

    if (ajx_req1) {
        ajx_req1.abort();
    }
    if(ajx_req1){
	  	ajx_req1.abort();
   	}
    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1 = $.ajax({
        url: 'getHashListVcReportDesign.html',
        type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
        data: queryString,
        async: false,
        beforeSend: function () {
            $('#lightcontentHashScript').fadeOut("fast");
            showProgressBar();
        }, complete: function () {
            hideProgressBar();

            var tit = $('.' + queryID).attr('title');
            $('#lightcontentHashScript .wowwindow-title').html(tit + ' - Hash List');

            if ($('#radioPop').css('display') == "none") {
                $('#lightcontentHashScript').fadeIn("fast");
            }
        }, success: function (output) {
            if (output != "" && output != "0") { 
			  /*var el = document.createElement('div');
			  el.innerHTML = output;
			  var len = $(el).find('#vcHashListPop').length();
			  if(len=='0'){
				  $.msgBox({
				   title:"<message:message code='hashList' />", 
				   content:"No Records Found",
				   type:"error",
				   afterClose: function() {
						$('body > #commonOverlay').remove();
				   }
				 });
				  return false;
			  }else{*/
					$('#lightcontentHashScript').html(output);
					displayCheck = $('#hTxtHashArrayCount').val();
					var hashArr;
					var hashValArr;
					if (document.getElementById('dynamic' + queryID + 'hashArr')) {
						hashArr = document.getElementById('dynamic' + queryID + 'hashArr').value;
						hashValArr = document.getElementById('dynamic' + queryID + 'hashValArr').value;
					}
					var SelectedRadioButton = $("#radioButtonType").val();
					var seq = $("#radioButtonType").attr('data-seq');
					if ($("#radioButtonType").length > 0 && $('#radioPop').css('display') == "block") {
						hashArr = $('#promptList' + seq).attr("data-promtpshasharr");
						hashValArr = $('#promptList' + seq).attr("data-promtpshasharrVal");
					}
					var arryhashArr = [];
					var arryhashValArr = [];
					if (stringHasValue(hashArr)) {
						var data = hashArr.split("@~@");
						for (var d = 0; d < data.length; d++) {
							var val = data[d];
							if (stringHasValue(val)) {
								var myString = val.charAt(0);
								if (myString == ",") {
									val = val.substr(1);
								}
								arryhashArr.push(val);
							}
						}
						var dataVal = hashValArr.split("@~@");
						for (var d = 0; d < dataVal.length; d++) {
							var val = dataVal[d];
							if (stringHasValue(val)) {
								var myString = val.charAt(0);
								if (myString == ",") {
									val = val.substr(1);
								}
								arryhashValArr.push(val);
							}
						}
						for (var k = 0; k < arryhashArr.length; k++) {
							$(".slidingDivHashScript > table#HashListTableID tr").each(function (i) {
								if ($(this).attr("data-hashName") == arryhashArr[k]) {
									$(this).find('td:eq(1) input').val(arryhashValArr[k]);
								}
							});
						}
					}
					if (displayCheck != 0 && $(".colSel1Hld, .colSel2Hld").css('display') != 'block') {
						$('#lightcontentHashScript').fadeIn("fast");
						fnDisplayHashListDrag();
					}
					if ($('body > #commonOverlay').length == "0") {
						$('body').append('<div id="commonOverlay" style="z-index:52 !important;"></div>');
					}
					if(document.getElementById('vcHashListPop')){
						if("Y" == showHashPop && displayCheck != 0){
							$('#lightcontentHashScript').fadeOut("fast");
							formArray();
						}else if ($(".colSel1Hld, .colSel2Hld").css('display') == 'block' && $('#radioPop').css('display') == "block") {
							formArray();
						}
					}else if(stringHasValue(getErrorMsg)){
					}
			  // }
            } else {
                $('#lightcontentHashScript').html('<p style="padding:5px;color:red;">' + msgNoRecords + '</p>');
            }
        }
    });
}
function fnProperCaseWthUnderscore(plainText) {
    var returnString = "";
    if (stringHasValue(plainText)) {
        if (plainText.indexOf('_') != -1) {
            var strArray = [];
            strArray = plainText.split("_");
            for (var strIndex = 0; strIndex < strArray.length; strIndex++) {
                var partStr = strArray[strIndex].toLowerCase();
                if (strIndex == 0)
                    returnString = partStr.charAt(0).toUpperCase() + partStr.substring(1, partStr.length);
                else
                    returnString = returnString + ' ' + partStr.charAt(0).toUpperCase() + partStr.substring(1, partStr.length);
            }
        } else {
            returnString = plainText.charAt(0).toUpperCase() + plainText.substring(1, plainText.length).toLowerCase();
        }
    }
    return returnString;
}
function lightCloseForVcHashScriptPopup() {
    $('#lightcontentHashScript').fadeOut("fast");
    $('body > #commonOverlay').remove();
    document.getElementById('highLighted').value = "";
    $("#fadecontentPromptHashListPop").fadeOut("fast");
}
function fnDisplayHashListDrag() {
    var w = $('#center').parent().width();
    var aw = (w - 586) / 2;
    $('.white_overlaycontentHashScript').css('left', aw);
    $('.white_overlaycontentHashScript').css('right', aw);
    $('.white_overlaycontentHashScript').css('top', '');
    $('.white_overlaycontentHashScript').removeClass("top");
}

function getColumns(obj, inc) {
    var queryID = $('#queryName' + inc).attr('class');
    validate(queryID, 'Y');
}
function titleCase(str) {
	  return str.toLowerCase().replace(/\b(\w)/g, s => s.toUpperCase());
}
function replaceAll(str, find, replace) {
    return str.replace(new RegExp(find, 'g'), replace);
}
function addListing(intIndex, colName,colType) {
    var tableObj = document.getElementById("table-2");
    var e1 = document.createElement('tr');
    var td1 = document.createElement('td');
    var td2 = document.createElement('td');
    var td3 = document.createElement('td');
    var td4 = document.createElement('td');
    var td5 = document.createElement('td');
    var td6 = document.createElement('td');

    e1.id = 'remove' + intIndex + '';
    if (intIndex % 2 == 0)
        e1.className = 'row1';
    else
        e1.className = 'row2';

    td1.align = 'center';
    td2.align = 'center';
    td3.align = 'center';
    td4.align = 'center';
    td5.align = 'center';
    td6.align = 'center';
    
    //var colNameNew = replaceAll(colName, "_", " ");
    var strHtml = "<input type='text' name='txtListColName" + intIndex + "' style='text-transform: capitalize;' id='txtListColName" + intIndex + "' readonly='readonly' value='" + colName + "'>";
    //strHtml = strHtml +"<label style='text-transform: capitalize;'>" + titleCase(colNameNew) + "</label>";
    td1.innerHTML = strHtml;
    var strHtml = "<input type='text' name='txtListColDisplayName" + intIndex + "' id='txtListColDisplayName" + intIndex + "' value='" + colName + "'>";
    //strHtml = strHtml +"<label style='text-transform: capitalize;'>" + titleCase(colNameNew) + "</label>";
    td2.innerHTML = strHtml;
    
    var strHtmlInput = "<input type='checkbox' id='txtMaskingBy" + intIndex + "' name='txtMaskingBy" + intIndex + "' data-masktype='M' data-name='txtMaskingBy' data-char='txtMaskingChar' data-type='txtMaskingType' class='checkbox' onclick='fnMaskingBy(this, " + intIndex + ")'/>";
    	strHtmlInput=strHtmlInput+"<input type='hidden' name='txtMaskingChar" + intIndex + "' id='txtMaskingChar' readonly='readonly' style='text-align:left;' value=''/>" ;
       strHtmlInput=strHtmlInput+"<input type='hidden' name='txtMaskingType" + intIndex + "' id='txtMaskingType' readonly='readonly' style='text-align:left;' value=''/>";
       strHtmlInput=strHtmlInput+"<input type='hidden' name='txtMaskingLastPartialChar" + intIndex + "' id='txtMaskingLastPartialChar' readonly='readonly' style='text-align:left;' value=''/>";
       strHtmlInput=strHtmlInput+"<input type='hidden' name='txtMaskingFirstPartialChar" + intIndex + "' id='txtMaskingFirstPartialChar' readonly='readonly' style='text-align:left;' value=''/>";

    td3.innerHTML = strHtmlInput;  

    td4.innerHTML = "<input type='checkbox' id='txtGroupBy" + intIndex + "' name='txtGroupBy" + intIndex + "' class='checkbox' onclick='fnGroupBy(this, " + intIndex + ")'>";
    //td3.innerHTML = "<input type='checkbox' id='txtSubTotal" + intIndex + "' name='txtSubTotal" + intIndex + "' class='checkbox' onclick='fnSubTotal(this, " + intIndex + ")'>";
    if(colType=="D"){
    	td5.innerHTML = "<img src='images/edit_Ico.png' id='colProperty' name='colProperty' data-coltype='D' data-name='txtColProperty' onclick='fnColProperty(this, " + intIndex + ")'/><input type='hidden' name='txtColProperty" + intIndex + "' id='txtColProperty' readonly='readonly' style='text-align:left;' value='text-align:left;'/>";
    }else{
    	td5.innerHTML = "<img src='images/edit_Ico.png' id='colProperty' name='colProperty' data-coltype='M' data-name='txtColProperty' onclick='fnColProperty(this, " + intIndex + ")'/><input type='hidden' name='txtColProperty" + intIndex + "' id='txtColProperty' readonly='readonly' style='text-align:right;' value='text-align:right;'/>";
    }
    td6.innerHTML = "<img src='images/reject.png' onclick='fnRemoveSelect(this, " + intIndex + ")'/>";

    e1.appendChild(td1);
    e1.appendChild(td2);
    e1.appendChild(td3);
    e1.appendChild(td4);
    e1.appendChild(td5);
    e1.appendChild(td6);

    if (intIndex == 0) {
        tableObj.getElementsByTagName('tbody')[0].appendChild(e1);
    } else {
        if ($('#table-2 > tbody > tr#' + intIndex + '').length > 0) {
            $('#table-2 > tbody > tr#' + intIndex + '').html(td1);
            $('#table-2 > tbody > tr#' + intIndex + '').append(td2);
            $('#table-2 > tbody > tr#' + intIndex + '').append(td3);
            $('#table-2 > tbody > tr#' + intIndex + '').append(td4);
            $('#table-2 > tbody > tr#' + intIndex + '').append(td5);
            $('#table-2 > tbody > tr#' + intIndex + '').append(td6);
        } else {
            tableObj.getElementsByTagName('tbody')[0].appendChild(e1);
        }
    }
}

function addSubHeaderListing(intIndex, colName) {
    var tableObj = document.getElementById("table-subHeader");
    var e1 = document.createElement('tr');
    var td1 = document.createElement('td');
    var td2 = document.createElement('td');

    if (intIndex % 2 == 0)
        e1.className = 'row1';
    else
        e1.className = 'row2';

    td1.align = 'center';
    td2.align = 'center';

    td1.innerHTML = "<input type='text' name='txtSubHeaderName" + intIndex + "' id='txtSubHeaderName" + intIndex + "' readonly='readonly' value='" + colName + "'>";
    td2.innerHTML = "<input type='checkbox' id='txtSubHeader" + intIndex + "' name='txtSubHeader" + intIndex + "' class='checkbox' onclick='fnSubHeader(this, " + intIndex + ")'>";

    e1.appendChild(td1);
    e1.appendChild(td2);

    if (intIndex == 0) {
        tableObj.getElementsByTagName('tbody')[0].appendChild(e1);
    } else {
        if ($('#table-subHeader > tbody > tr#' + intIndex + '').length > 0) {
            $('#table-subHeader > tbody > tr#' + intIndex + '').html(td1);
            $('#table-subHeader > tbody > tr#' + intIndex + '').append(td2);
        } else {
            tableObj.getElementsByTagName('tbody')[0].appendChild(e1);
        }
    }
}

function addSubTitleListing(intIndex, colName) {
    var tableObj = document.getElementById("table-subTitle");
    var e1 = document.createElement('tr');
    var td1 = document.createElement('td');
    var td2 = document.createElement('td');

    if (intIndex % 2 == 0)
        e1.className = 'row1';
    else
        e1.className = 'row2';

    td1.align = 'center';
    td2.align = 'center';

    td1.innerHTML = "<input type='text' name='txtSubTitleName" + intIndex + "' id='txtSubTitleName" + intIndex + "' readonly='readonly' value='" + colName + "'>";
    td2.innerHTML = "<input type='checkbox' id='txtSubTitle" + intIndex + "' name='txtSubTitle" + intIndex + "' class='checkbox' onclick='fnSubTitle(this, " + intIndex + ")'>";

    e1.appendChild(td1);
    e1.appendChild(td2);

    if (intIndex == 0) {
        tableObj.getElementsByTagName('tbody')[0].appendChild(e1);
    } else {
        if ($('#table-subTitle > tbody > tr#' + intIndex + '').length > 0) {
            $('#table-subTitle > tbody > tr#' + intIndex + '').html(td1);
            $('#table-subTitle > tbody > tr#' + intIndex + '').append(td2);
        } else {
            tableObj.getElementsByTagName('tbody')[0].appendChild(e1);
        }
    }
}

function addCndMapListing(intIndex, colName) {
    var strInnerHtml = "";
    var tableObj = document.getElementById("table-cndTitle");
    var e1 = document.createElement('tr');
    var td1 = document.createElement('td');
    var td2 = document.createElement('td');
    var td3 = document.createElement('td');

    if (intIndex % 2 == 0)
        e1.className = 'row1';
    else
        e1.className = 'row2';

    td1.align = 'center';
    td2.align = 'center';
    td3.align = 'center';

    td1.innerHTML = "<input type='text' name='txtCndTitleName" + intIndex + "' id='txtCndTitleName" + intIndex + "' readonly='readonly' value='" + colName + "'>";
    strInnerHtml = "<select class='chosen-select' style='width:100%' name='lstColCndMap" + intIndex + "'  id='lstColCndMap" + intIndex + "' size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'> - Select -</option>";
    strInnerHtml = strInnerHtml + " </select>";
    td2.innerHTML = strInnerHtml;
    td3.innerHTML = "<img src='images/reject.png' onclick='fnRemoveCndSelect(this, " + intIndex + ")'/>";

    e1.appendChild(td1);
    e1.appendChild(td2);
    e1.appendChild(td3);

    if (intIndex == 0) {
        tableObj.getElementsByTagName('tbody')[0].appendChild(e1);
    } else {
        if ($('#table-cndTitle > tbody > tr#' + intIndex + '').length > 0) {
            $('#table-cndTitle > tbody > tr#' + intIndex + '').html(td1);
            $('#table-cndTitle > tbody > tr#' + intIndex + '').append(td2);
            $('#table-cndTitle > tbody > tr#' + intIndex + '').append(td3);
        } else {
            tableObj.getElementsByTagName('tbody')[0].appendChild(e1);
        }
    }
}

function addSortByListing(intIndex, colName) {
    var tableObj = document.getElementById("table-sortBy");
    var e1 = document.createElement('tr');
    var td1 = document.createElement('td');
    var td2 = document.createElement('td');
    var td3 = document.createElement('td');

    e1.id = 'remove' + intIndex + '';
    if (intIndex % 2 == 0)
        e1.className = 'row1';
    else
        e1.className = 'row2';

    td1.align = 'center';
    td2.align = 'center';
    td2.className = 'sortBy';

    td3.align = 'center';

    td1.innerHTML = "<input type='text' name='txtSortColName" + intIndex + "' id='txtSortColName" + intIndex + "' readonly='readonly' value='" + colName + "'/>";
    td2.innerHTML = "<img id='asc' src='images/asc.png' data-name='asc' title='Ascending' onclick='fnSortBy(this, " + intIndex + ",'asc');'><img id='desc' src='images/desc.png' data-name='desc' style='display:none;' title='Descending' onclick='fnSortBy(this, " + intIndex + ",'desc');'><input type='hidden' name='txtSortType" + intIndex + "' id='txtSortType" + intIndex + "' value='asc'/>";
    td3.innerHTML = "<img src='images/reject.png' onclick='fnRemoveSelect(this, " + intIndex + ")'/>";

    e1.appendChild(td1);
    e1.appendChild(td2);
    e1.appendChild(td3);

    if (intIndex == 0) {
        tableObj.getElementsByTagName('tbody')[0].appendChild(e1);
    } else {
        if ($('#table-sortBy > tbody > tr#' + intIndex + '').length > 0) {
            $('#table-sortBy > tbody > tr#' + intIndex + '').html(td1);
            $('#table-sortBy > tbody > tr#' + intIndex + '').append(td2);
            $('#table-sortBy > tbody > tr#' + intIndex + '').append(td3);
        } else {
            tableObj.getElementsByTagName('tbody')[0].appendChild(e1);
        }
    }
}

function addGrandListing(intIndex, colName) {
    var tableObj = document.getElementById("table-grand");
    var e1 = document.createElement('tr');
    var td1 = document.createElement('td');
    var td2 = document.createElement('td');
    var td3 = document.createElement('td');

    e1.id = 'remove' + intIndex + '';
    if (intIndex % 2 == 0)
        e1.className = 'row1';
    else
        e1.className = 'row2';

    td1.align = 'center';
    td2.align = 'center';
    td3.align = 'center';

    td1.innerHTML = "<input type='text' name='txtGrandColName" + intIndex + "' id='txtGrandColName" + intIndex + "' readonly='readonly' value='" + colName + "'/>";
    strInnerHtml = "<select class='chosen-select' style='width:100%' name='lstGrandColAFunctionList" + intIndex + "'  id='lstGrandColAFunctionList" + intIndex + "' size=1>";
    strInnerHtml = strInnerHtml + " <option value='-1'> - Select -</option>";
    strInnerHtml = strInnerHtml + " </select>";
    td2.innerHTML = strInnerHtml;
    td3.innerHTML = "<img src='images/reject.png' onclick='fnRemoveSelect(this, " + intIndex + ")'/>";

    e1.appendChild(td1);
    e1.appendChild(td2);
    e1.appendChild(td3);

    if (intIndex == 0) {
        tableObj.getElementsByTagName('tbody')[0].appendChild(e1);
    } else {
        if ($('#table-grand > tbody > tr#' + intIndex + '').length > 0) {
            $('#table-grand > tbody > tr#' + intIndex + '').html(td1);
            $('#table-grand > tbody > tr#' + intIndex + '').append(td2);
            $('#table-grand > tbody > tr#' + intIndex + '').append(td3);
        } else {
            tableObj.getElementsByTagName('tbody')[0].appendChild(e1);
        }
    }
}
function addConditionalFormatting(intIndex) {
    var cnt = intIndex + 1;
    var tableObj = document.getElementById("table-cnd");
    var e1 = document.createElement('tr');
    var td1 = document.createElement('td');
    var td2 = document.createElement('td');
    var td3 = document.createElement('td');
    var td4 = document.createElement('td');

    if (intIndex % 2 == 0)
        e1.className = 'row1';
    else
        e1.className = 'row2';

    td1.align = 'center';
    td2.align = 'center';
    td3.align = 'center';
    td4.align = 'center';

    td1.innerHTML = "<input type='text' name='txtCndFmtName" + intIndex + "' id='txtCndFmtName" + intIndex + "' readonly=readonly value='Expression" + cnt + " '/>";
    td2.innerHTML = "<input type='text' name='txtCndFmtRule" + intIndex + "' id='txtCndFmtRule" + intIndex + "' value='' style='width:98%;'/>";
    td3.innerHTML = "<img src='images/edit_Ico.png' id='cndFmtProperty' name='cndFmtProperty' data-name='txtCndFmtProperty' onclick='fnColProperty(this, " + intIndex + ")'/><input type='hidden' name='txtCndFmtProperty" + intIndex + "' id='txtCndFmtProperty" + intIndex + "' readonly='readonly' value=''/>";
    td4.innerHTML = "<img src='images/reject.png' onclick='fnRemoveCndFmtSelect(this, " + intIndex + ")'/>";

    e1.appendChild(td1);
    e1.appendChild(td2);
    e1.appendChild(td3);
    e1.appendChild(td4);

    if (intIndex == 0) {
        tableObj.getElementsByTagName('tbody')[0].appendChild(e1);
    } else {
        if ($('#table-cnd > tbody > tr#' + intIndex + '').length > 0) {
            $('#table-cnd > tbody > tr#' + intIndex + '').html(td1);
            $('#table-cnd > tbody > tr#' + intIndex + '').append(td2);
            $('#table-cnd > tbody > tr#' + intIndex + '').append(td3);
            $('#table-cnd > tbody > tr#' + intIndex + '').append(td4);
        } else {
            tableObj.getElementsByTagName('tbody')[0].appendChild(e1);
        }
    }
}

function fnRemoveCndSelect(obj, seq) {
    $('#CFrmtMapDivCon > tr:eq(' + seq + ')').remove();
    $('tbody#CFrmtMapDivCon > tr:odd').attr("class", "row1");
    $('tbody#CFrmtMapDivCon > tr:even').attr("class", "row2");
    var len = $("#CFrmtMapDivCon > tr").length;
    if (len > 1) {
        $("#CFrmtMapDivCon > tr").each(function (i) {
            $(this).find('td:eq(0) input').attr('id', "txtCndTitleName" + i + "");
            $(this).find('td:eq(0) input').attr('name', "txtCndTitleName" + i + "");

            $(this).find('td:eq(1) select').attr('id', "lstColCndMap" + i + "");
            $(this).find('td:eq(1) select').attr('name', "lstColCndMap" + i + "");
            $(this).find('td:eq(1) div').attr('id', "lstColCndMap" + i + "_chosen");

            $(this).find('td:eq(2) img').attr('onClick', "fnRemoveCndSelect(this, " + i + ")");
        });
    }
}
function fnRemoveCndFmtSelect(obj, seq) {
    $('#CFrmtDivCon > tr:eq(' + seq + ')').remove();
    var len = $("#CFrmtDivCon > tr").length;
    if (len > 0) {
        $("#CFrmtDivCon > tr").each(function (i) {
            var k = i + 1;
            /*if(len != i-1){*/
            $(this).find('td:eq(0) input').attr('id', "txtCndFmtName" + i + "");
            $(this).find('td:eq(0) input').attr('name', "txtCndFmtName" + i + "");
            $(this).find('td:eq(0) input').val("Expression " + k + "");

            $(this).find('td:eq(1) input').attr('id', "txtCndFmtRule" + i + "");
            $(this).find('td:eq(1) input').attr('name', "txtCndFmtRule" + i + "");

            $(this).find('td:eq(2) img').attr('onclick', "fnColProperty(this," + i + ")");

            $(this).find('td:eq(2) input').attr('id', "txtCndFmtProperty" + i + "");
            $(this).find('td:eq(2) input').attr('name', "txtCndFmtProperty" + i + "");

            $(this).find('td:eq(3) img').attr('onclick', "fnRemoveCndFmtSelect(this," + i + ")");
            /*}*/
        });
        $('#CFrmtDivCon > tr:last').find('td:eq(0) input').val('Default');
    }
}
//add level in sub total screen
var measuresArr = [];
var dimension1Arr = [];
var dimension2Arr = [];
var measuresArr1 = [];
var dimension1Arr1 = [];
var dimension2Arr1 = [];
var finalMeasures = ""
var selTypeVal = "";
var measuresArrWithType = [];
var mainDimension = "";
var checkMainDimensionArr = [];

function fnAddSubTot() {
    lArr= [];
    measuresArr = [];
    dimension1Arr = [];
    dimension2Arr = [];
    selTypeVal = "";
    checkMainDimensionArr = [];
    measuresArrWithType = [];
    
	var measuresOnlyUl = new Array();
	$(".measuresOnlyUl>li").each(function () {
		var thisVal = $(this).find(".mdName").text().trim();
		measuresOnlyUl.push(thisVal);
	});
	/***design -sub total and listing add -delete validations***/   
	$("#ListingDivCon tr").each(function () {
	    var name=$(this).find('td:eq(0)>input').val();
	    var colType=$(this).find('td:eq(4)>img').attr('data-coltype');
	    if(colType=='M'){
	    	lArr.push(name);
	    }
	});
	var flag=false;
	for(var k=0;k<measuresOnlyUl.length;k++){
	  if(lArr.indexOf(measuresOnlyUl[k])=="-1"){ // && flag==false
		  flag=true;
			$.msgBox({
	              title: "Add/Delete Measures",
	              content: "Add "+measuresOnlyUl[k]+" Column in Listing OR Delete from Measures",
	              type: msgErrorCode
	          });
			  return false;
	  }
	}
	if(flag==true){
		return false;
	}
	/***design -sub total and listing add -delete validations***/
    if ($(".dimensionsOnlyUl>li").length && $(".measuresOnlyUl>li").length) {
        var thisIndex = $("#selSubTotal option:selected").index();
        
            $(".measuresUl>li").each(function (i) {
            	var thisVal = $(this).find("a:eq(0) span").text().trim();
            	var ex= measuresOnlyUl.indexOf(thisVal);
            	if(ex!="-1"){
            		selTypeVal = $(this).find("select option:selected").val();
            		var selId = $(this).find("select").attr("id");
            		if(selTypeVal=="-1"){
            			$.msgBox({
            	            title: "Sub Total - Measure",
            	            content: thisVal +" select aggregate function for the specified measure",
            	            type: msgErrorCode,
            	            afterClose: function () {
            	    		    $('#'+selId+'').chosen().trigger("liszt:activate");
            	    		    document.getElementById(selId).focus();
            	            }
            	        });
            	        return false;
            		}
            		  var withType = thisVal + strDelimiter + selTypeVal;
                      measuresArr.push(thisVal);
                      measuresArrWithType.push(withType);
            	}
            });
        $(".dimensionsOnlyUl>li").each(function () {
            var thisVal = $(this).find(".mdName").text();
            dimension1Arr.push(thisVal);
        });
        $(".dimensionsOnlyUl-2>li").each(function () {
            var thisVal = $(this).find(".mdName").text();
            dimension2Arr.push(thisVal);
        });

        $("#typeLabel").hide();
        if ($("#typeLabel").is(":visible") == false && $("#selSubTotal").val() != -1) {
            var selLabel = $("#selSubTotal option:selected").text().trim();
            var levelString = "<L><NAME>" + selLabel + "</NAME><MEASURE>" + measuresArr + "</MEASURE><DIMENSION>" + dimension1Arr + "</DIMENSION></L>";
            var levelStringXML = "<L><NAME>" + selLabel + "</NAME><MEASURE>" + measuresArr + "</MEASURE><DIMENSION>" + dimension1Arr + "</DIMENSION><DATASET>" + selTypeVal + "</DATASET><DATAM>" + measuresArrWithType + "</DATAM><DATAD>" + dimension2Arr + "</DATAD></L>";
            $("#selSubTotal option:selected").val(levelStringXML);
            $("#selSubTotal option:selected").attr("data-selType", selTypeVal);
            $("#selSubTotal option:selected").attr("data-measures", measuresArrWithType);
            $("#selSubTotal option:selected").attr("data-dimensions", dimension2Arr);
            $("#selSubTotal option:selected").attr("data-maindimensions", dimension1Arr);
            $("#selSubTotal option:selected").attr("data-level", thisIndex);
            $("#selSubTotal option:selected").attr("data-finlevelxml", levelStringXML);
        }
        //$(".addSubTotal").hide();
        //$(".addToSel").show();
    } else {
        if ($(".addSubTotal").hasClass("ipfv") == false) {
            showAlert("Measures and Dimensions empty", "Measures and Dimensions cannot be empty", msgErrorCode, '');
            return;
        }
    }
    $(".addSubTotal").removeClass("ipfv");
}
//apply type
var applyClickCount1 = 0;
var selStr = "";
var finalMeasuresArr = [];
var finalDimensionsArr = [];
function fnApplyType() {
    measuresArr1 = [];
    dimension1Arr1 = [];
    dimension2Arr1 = [];
    applyClickCount1++;
    selStr = "";
    finalMeasuresArr = [];
    finalDimensionsArr = [];
    $(".measuresOnlyUl>li").each(function () {
        var thisVal = $(this).find(".mdName").text();
        measuresArr1.push(thisVal);
    });
    $(".dimensionsOnlyUl>li").each(function () {
        var thisVal = $(this).find(".mdName").text();
        dimension1Arr1.push(thisVal);
    });
    $(".dimensionsOnlyUl-2>li").each(function () {
        var thisVal = $(this).find(".mdName").text();
        dimension2Arr1.push(thisVal);
    });
    $("#selSubTotal option").each(function () {
        if ($(this).val() != -1) {
            var finalSelTypeVal = $(this).attr("data-seltype");
            var finalMeasures = $(this).attr("data-measures");
            var finalDimensions = $(this).attr("data-dimensions");
            var finalLevelXML = $(this).attr("data-finLevelXML");
            //var thisVal = $(this).val();
            finalMeasuresArr.push(finalMeasures);
            finalDimensionsArr.push(finalLevelXML);
            selStr += finalLevelXML;
        }

    });
    
    //finalMeasuresArr = finalMeasuresArr.filter(function (item, i, ar) { return ar.indexOf(item) === i; });
    
	/*Changed by DD
	 * 
	 * $(".finalMeasures .measuresRow").each(function () {
        finalMeasuresArr.push($(this).text());
    });
    var levelString = "<SubTotalXML>"+selStr+"</SubTotalXML>";
	var dimensionsString = "<DIMENTIONS_USED>"+dimension2Arr1+"</DIMENTIONS_USED>";
	var measuresUsed = "<MEASURES_USED>"+finalMeasuresArr+"</MEASURES_USED>";
	var finalXml = levelString + dimensionsString + measuresUsed;
	document.getElementById('subTotalXml').value=finalXml;*/

    var dimensionsString = "<DIMENTIONS_USED>" + dimension2Arr1 + "</DIMENTIONS_USED>";
    var measuresUsed = "<MEASURES_USED>" + finalMeasuresArr + "</MEASURES_USED>";
    var finalXml = "<SubTotalXML>" + selStr + dimensionsString + measuresUsed + "</SubTotalXML>";
    document.getElementById('subTotalXml').value = finalXml;
    /*var getSubTotalXML = document.getElementById('subTotalXml').value;
	
    if(stringHasValue(getSubTotalXML)){
    	var listingCols =new Array();
		$("#ListingDivCon tr").each(function (i) {
            var colName = $(this).find("td input").val();
            listingCols.push(colName);
        });
		
        var measureInSubTotal =new Array(); //Measure columns listed in right side
        $(".measuresUl>li").each(function (i) {
        	measureInSubTotal.push($(this).find("a:eq(0) span").text().trim());
        });
        
        var measureUsedInSubTotal =new Array();
        var matchGroupXmlPattern = new RegExp("<MEASURE>(.*?)</MEASURE>","g");
		var matchGroupXml = matchGroupXmlPattern.exec(getSubTotalXML);
	    if(matchGroupXml!=null){
	        var hiddenTblXml = matchGroupXml[1];
   				hiddenTblXml = hiddenTblXml.split(",");
   				for(var k=0;k<hiddenTblXml.length;k++){
					measureUsedInSubTotal.push(hiddenTblXml[k]);
					if(listingCols.indexOf(hiddenTblXml[k]) =="-1"){
			    		$.msgBox({
						    title:"Description",
						    content:hiddenTblXml[k] +" this measure column is not specified in listing",
						    type:"error"
						});
						return false;
			    	}
   				}
	    }
		
		var measureExists = diffArray(measureInSubTotal, measureUsedInSubTotal);

		var issueCol=intersect(listingCols, measureExists);
		if(issueCol.length>0){
			$.msgBox({
			    title:"Description",
			    content:issueCol +" Use this measure column in sub total else remove from listing",
			    type:"error"
			});
			return false;
		}	
	 }*/
}

function fnChartProperty(){
	var chartProperty = "";
	var chartPropLabelLength = $(".chartPropLabel").length;
	for(i=0; i<chartPropLabelLength; i++){
		var currentLabel = $(".chartPropLabel").eq(i).attr("data-name");
		var currentLabelVal = "";
		if($(".chartPropVal").eq(i).is(":checkbox")){
			if($(".chartPropVal").eq(i).is(":checked")){
				currentLabelVal = "1";
			}else{
				currentLabelVal = "0";
			}
		}else{
			currentLabelVal = $(".chartPropVal").eq(i).val();
		}
		
		chartProperty += "<" +currentLabel + ">"+currentLabelVal+"</" +currentLabel + ">";
	}
	return chartProperty;
}
function fnChartApply() {
	var measureProp = "<MEASURE_PROP>";
    var xAxisValue = "";
    $(".chartObj>.xAxisProperties>.card-body>ul>li").each(function () {
        xAxisValue += xAxisValue + $(this).find('span:eq(0)').text().trim() + ",";
    });
    xAxisValue = xAxisValue.substring(0, (xAxisValue.length - 1));
    var yAxisValue = "";
    $(".chartObj>.yAxisProperties>.card-body>ul>li").each(function () {
        yAxisValue += $(this).find('span:eq(0)').text().trim() + ",";
        //measureProp +="<"+yAxisValue.substring(0,(yAxisValue.length-1))+"><FUNCTION>"+$(this).find(".aggregateSelect").val()+"</FUNCTION></"+yAxisValue.substring(0,(yAxisValue.length-1))+">";
        measureProp +="<"+$(this).find('span:eq(0)').text().trim()+"><FUNCTION>"+$(this).find(".aggregateSelect").val()+"</FUNCTION></"+$(this).find('span:eq(0)').text().trim()+">";
    });
    measureProp += "</MEASURE_PROP>";
    yAxisValue = yAxisValue.substring(0, (yAxisValue.length - 1));
    var seriesAxisValue = "";
    $(".chartObj>.seriesProperties>.card-body>ul>li").each(function () {
        seriesAxisValue += $(this).find('span:eq(0)').text().trim() + ",";
    });
    seriesAxisValue = seriesAxisValue.substring(0, (seriesAxisValue.length - 1));
    var chartType = $('#chartList option:selected').val();
    var colorPalette = $('#choosePalletColorSet option:selected').val();
    var singleColor = $('#choosePalletColorSet option:selected').attr('data-isradiant');
    var finalXml = "<ChartXML><X-AXIS>" + xAxisValue + "</X-AXIS><Y-AXIS>" + yAxisValue + "</Y-AXIS><Z-AXIS></Z-AXIS><SERIES>" + seriesAxisValue + "</SERIES>";
    finalXml = finalXml + "<ChartType>" + chartType + "</ChartType>";

    if (colorPalette == "custom") {
        colorPalette = $('#choosePalletColorSet option:selected').attr('data-colorset');
        finalXml = finalXml + "<isCustomColor>true</isCustomColor>";
    } else {
        finalXml = finalXml + "<isCustomColor>false</isCustomColor>";
    }
    finalXml = finalXml + "<isRadiantColor>" + singleColor + "</isRadiantColor>";
    finalXml = finalXml + "<GenericAttributes>" + fnChartProperty() + "</GenericAttributes>";
    finalXml = finalXml + measureProp;
    finalXml = finalXml + "<ColorPalette>" + colorPalette + "</ColorPalette></ChartXML>";

    document.getElementById('htxtChartXml').value = finalXml;
}
//detect whether type value changed
function fnTypeChanged() {
	$("#measuresSection > .measuresUl").each(function (i) {
		//$(this).find("li > select").val("-1");
		$(this).find("li > select").trigger("liszt:updated");
	});
    if ($('.dimensionsOnlyUl-2 li').length) {
        $('.dimensionsOnlyUl-2').css('display', 'inline-block');
    }
    if ($("#selSubTotal").val() != -1) {
        $(".delType").show();
        $(".addToSel").hide();
        $(".addSubTotal").show();
    } else {
        $(".delType").hide();
        $(".addToSel").show();
        $(".addSubTotal").hide();
    }
    if ($("#selSubTotal option:selected").val() != "" || $("#selSubTotal option:selected").val() == "" && $("#selSubTotal option").length > 2) {
        //$(".measuresOnlyUl>li, .dimensionsOnlyUl>li").remove();
    }
    if ($("#selSubTotal").val() == -1) {
        $(".addToSel").show();
        $(".addSubTotal").hide();
        $(".measuresOnlyUl>li, .dimensionsOnlyUl>li").remove();
    }
    
    var xml = $("#selSubTotal option:selected").val();
    if(xml=="-1"){
   		$('.measuresTypeSelect').val("-1");
   		$('.measuresTypeSelect').trigger("liszt:updated");
    }
    if (stringHasValue($("#selSubTotal").val()) && $("#selSubTotal").val() != -1) {
        $(".measuresOnlyUl>li, .dimensionsOnlyUl>li").remove();
        var parser = new DOMParser();
        /*var xml = $("#selSubTotal option:selected").val();*/
        var xml =  $("#selSubTotal option:selected").attr('data-finlevelxml');
        var xmlDoc = parser.parseFromString(xml, "text/xml");
        var x = xmlDoc.getElementsByTagName("L");
        for (var i = 0; i < x.length; i++) {
            var len = x[i].childNodes.length;
            for (var k = 0; k < x[i].childNodes.length; k++) {
                var cndName = x[0].childNodes[k].nodeName;
                if (cndName == "MEASURE") {
                    var cndRule = x[i].childNodes[k].childNodes[0].textContent;
                    var cndRuleSplit = cndRule.split(",");

                    /*append to measure div*/
                    for (var z = 0; z < cndRule.split(",").length; z++) {
                        $(".measuresOnlyUl").append('<li class="mdLabels">' +
                                '<span class="mdName" data-seltype="">' + cndRuleSplit[z] + '</span>' +
                                '<span class="removeMeasures">X</span>' +
                            '</li>');
                    }
                } else if (cndName == "DIMENSION") {
                    var cndRule = x[i].childNodes[k].childNodes[0].textContent;
                    var cndRuleSplit = cndRule.split(",");

                    /*append to dimesnion div*/
                    for (var z = 0; z < cndRule.split(",").length; z++) {
                        $(".dimensionsOnlyUl").append('<li class="mdLabels">' +
                                '<span class="mdName" data-seltype="">' + cndRuleSplit[z] + '</span>' +
                                '<span class="removeMeasures">X</span>' +
                            '</li>');
                    }

                } else if (cndName == "DATAM") {
                    var cndRule = x[i].childNodes[k].childNodes[0].textContent;
                    var cndRuleSplit = cndRule.split(",");
                    /*append to select div*/
                    for (var z = 0; z < cndRule.split(",").length; z++) {
                    	var cndRuleExSplit =  cndRuleSplit[z].split("$@!");
                    	var ch=cndRuleExSplit;
                         $(".measuresUl>li").each(function (i) {
                        	 if(cndRuleExSplit[0] == $(this).find("a:eq(0) span").text().trim()){
                        		var selId = $(this).find("select").attr("id");
                        		$(this).find("select#"+selId).val(cndRuleExSplit[1]);
                        		$("#"+selId).trigger("liszt:updated");
                        	}
                        });
                    }

                }
            }
        }
    }
}
//delete selected type
var measurArr = [];
function fnDelType() {
    if ($("#selSubTotal").val() != -1) {
        measurArr = [];
        $("#selSubTotal option:selected").remove();
        if ($("#selSubTotal option").length <= 1) {
            $(".delType").hide();
        }
    }
    if ($("#selSubTotal option").length <= 1) {
        $(".measuresOnlyUl>li, .dimensionsOnlyUl>li, .dimensionsOnlyUl-2>li").remove();
        $(".measuresUl>li .measuresTypeSelect").val("-1");
        $(".measuresUl>li .measuresTypeSelect").trigger("liszt:updated");
		$(".addToSel").show();
	} else {
        $(".measuresOnlyUl>li, .dimensionsOnlyUl>li").remove();
        //$(".addSubTotal").show();
    }

}
//add to select
function fnAddToSelect() {
    if (!$(".measuresOnlyUl>li").length || !$(".dimensionsOnlyUl>li").length) {
        showAlert("Measures and Dimensions empty", "Measures and Dimensions cannot be empty", msgErrorCode, '');
        return false;
    } else {
        $("#typeLabel").show();
        $("#selSubTotal").hide();
    }
}
function fnOnKeyPress() {
    if ($("#typeLabel").val() != "") {
        $(".addToSel").hide();
        $(".addSubTotal").show();
        $(".addSubTotal").addClass("ipfv");
    }
}
function fnInputOnBlur() {
    var ipVal = $("#typeLabel").val();
    $(".addToSel").hide();
    if (ipVal != "") {
        $("#selSubTotal").append("<option value='' data-selType='' data-measures='' data-dimensions='' data-maindimensions='' data-level='' data-finLevelXML=''>" + ipVal + "</option>");
        $("#selSubTotal option:last-child").prop("selected", true);
        $("#selSubTotal").trigger("change");
        $("#typeLabel").hide();
        $("#selSubTotal, .addSubTota").show(); //, .addSubTotal
    }
    $("#typeLabel").val("");
}
function fnAddCndFmt() {

    var intCount = $('#CFrmtDivCon tr').length;
    if (intCount > 1) {
        for (var j = 0; j < intCount - 1; j++) {
            var cndName = document.getElementById('txtCndFmtName' + j).value;
            var cndRule = document.getElementById('txtCndFmtRule' + j).value;
            if (!stringHasValue(cndRule)) {
                showAlert(cndName + " Rule", "Please select value for Expression Rule", 'error', 'txtCndFmtRule' + j);
                return false;
            }
            var cndPrp = document.getElementById('txtCndFmtProperty' + j).value;
            if (!stringHasValue(cndPrp)) {
                showAlert(cndName + " Property", "Please select value for Expression Property", msgErrorCode, 'txtCndFmtProperty' + j);
                return false;
            }
        }
    } else if (intCount == "1") {
        var cndPrp = document.getElementById('txtCndFmtProperty' + 0).value;
        var cndName = document.getElementById('txtCndFmtName' + 0).value;
        if (!stringHasValue(cndPrp)) {
            showAlert(cndName + " Property", "Please select value for Expression Property", msgErrorCode, 'txtCndFmtProperty' + 0);
            return false;
        }
    }
    document.getElementById('lightcontentListingCnd').style.display = 'block';
    document.getElementById('fadecontentListingCnd').style.display = 'block';

    document.getElementById('txtMainCndFmtName').value = "";
    document.getElementById('txtMainCndFmtDescription').value = "";

    var w = $('#center').parent().width();
    var aw = (w - 520) / 2;
    $('#lightcontentListingCnd').css('width', '520px');
    $('.white_overlaycontentListingCnd').css('left', aw);
    $('.white_overlaycontentListingCnd').css('right', aw);
    $('.white_overlaycontentListingCnd').css('top', '');
    $('.white_overlaycontentListingCnd').removeClass("top");
    $("#lightcontentListingCnd").draggable({
        containment: "body",
        cursor: "move",
        handle: ".wowwindow-controlbar"
    });
    if ($('#lightcontentQuery > #commonOverlay').length == "0") {
        $('#lightcontentQuery').append('<div id="commonOverlay" style="z-index:23 !important;"></div>');
    }
}

function fnModifyCndFmt() {
    var intCount = $('#CFrmtDivCon tr').length;
    if (intCount > 1) {
        for (var j = 0; j < intCount - 1; j++) {
            var cndName = document.getElementById('txtCndFmtName' + j).value;
            var cndRule = document.getElementById('txtCndFmtRule' + j).value;
            if (!stringHasValue(cndRule)) {
                showAlert(cndName + " Rule", "Please select value for Expression Rule", 'error', 'txtCndFmtRule' + j);
                return false;
            }
            var cndPrp = document.getElementById('txtCndFmtProperty' + j).value;
            if (!stringHasValue(cndPrp)) {
                showAlert(cndName + " Property", "Please select value for Expression Property", msgErrorCode, 'txtCndFmtProperty' + j);
                return false;
            }
        }
    } else if (intCount == "1") {
        var cndPrp = document.getElementById('txtCndFmtProperty' + 0).value;
        var cndName = document.getElementById('txtCndFmtName' + 0).value;
        if (!stringHasValue(cndPrp)) {
            showAlert(cndName + " Property", "Please select value for Expression Property", msgErrorCode, 'txtCndFmtProperty' + 0);
            return false;
        }
    }

    var txtMainCndFmtName = document.getElementById('lstCndFmt').value;
    var genXML = "<" + txtMainCndFmtName.toLowerCase().trim() + ">";
    var cntCnd = 1;
    var len = $("#CFrmtDivCon > tr").length;

    $("#CFrmtDivCon > tr").each(function (i) {
        var cndName = document.getElementById('txtCndFmtName' + i).value;
        if (stringHasValue(cndName)) {
            if (i == len - 1) {
                genXML = genXML + "<condition-def>";
            } else {
                genXML = genXML + "<condition>";
            }
        }
        var cndRule = document.getElementById('txtCndFmtRule' + i).value;
        if (i == len - 1) {
            if (stringHasValue(cndRule)) {
                genXML = genXML + "<expression>" + cndRule.trim() + "</expression>";
            } else {
                genXML = genXML + "<expression>Condition_Def_Rule</expression>";
            }
        } else {
            genXML = genXML + "<expression>" + cndRule.trim() + "</expression>";
        }
        var cndStyle = document.getElementById('txtCndFmtProperty' + i).value;
        if (i == len - 1) {
            if (stringHasValue(cndRule)) {
                genXML = genXML + "<style>" + cndStyle.trim() + "</style>";
            } else {
                genXML = genXML + "<style>Condition_Style_Rule</style>";
            }
        } else {
            genXML = genXML + "<style>" + cndStyle.trim() + "</style>";
        }

        if (stringHasValue(cndName)) {
            if (i == len - 1) {
                genXML = genXML + "</condition-def>";
            } else {
                genXML = genXML + "</condition>";
            }
        }
        cntCnd++;
    });
    genXML = genXML + "</" + txtMainCndFmtName.toLowerCase() + ">";
    genXML = genXML.replace(/"/g, '\'');
    $('#cndSelectCndFmt > #' + txtMainCndFmtName.toLowerCase().trim() + '').html(genXML);

    var desc = $("#lstCndFmt option:selected").text();
    showAlert(txtMainCndFmtName, desc + " Modified Succesfully", 'success', '');
}

function fnAddConditionalFmt() {
    var txtMainCndFmtName = document.getElementById('txtMainCndFmtName').value;
    var txtMainCndFmtDescription = document.getElementById('txtMainCndFmtDescription').value;

    if (!stringHasValue(document.getElementById('txtMainCndFmtName').value)) {
        showAlert("Cnd Fmt Name", "Please select value for Cnd Fmt Name", 'error', 'txtMainCndFmtName');
        return false;
    }
    if (!stringHasValue(document.getElementById('txtMainCndFmtDescription').value)) {
        showAlert("Description", "Please enter value for Description", 'error', 'txtMainCndFmtDescription');
        return false;
    }
    txtMainCndFmtName = txtMainCndFmtName.replace(/ /g, "_");

    var genXML = "<" + txtMainCndFmtName.toLowerCase().trim() + ">";
    var cntCnd = 1;
    var len = $("#CFrmtDivCon > tr").length;

    $("#CFrmtDivCon > tr").each(function (i) {
        var cndName = document.getElementById('txtCndFmtName' + i).value;
        if (stringHasValue(cndName)) {
            if (i == len - 1) {
                genXML = genXML + "<condition-def>";
            } else {
                genXML = genXML + "<condition>";
            }
        }
        var cndRule = document.getElementById('txtCndFmtRule' + i).value;
        if (i == len - 1) {
            if (stringHasValue(cndRule)) {
                genXML = genXML + "<expression>" + cndRule.trim() + "</expression>";
            } else {
                genXML = genXML + "<expression>Condition_Def_Rule</expression>";
            }
        } else {
            genXML = genXML + "<expression>" + cndRule.trim() + "</expression>";
        }
        var cndStyle = document.getElementById('txtCndFmtProperty' + i).value;
        if (i == len - 1) {
            if (stringHasValue(cndRule)) {
                genXML = genXML + "<style>" + cndStyle.trim() + "</style>";
            } else {
                genXML = genXML + "<style>Condition_Style_Rule</style>";
            }
        } else {
            genXML = genXML + "<style>" + cndStyle.trim() + "</style>";
        }

        if (stringHasValue(cndName)) {
            if (i == len - 1) {
                genXML = genXML + "</condition-def>";
            } else {
                genXML = genXML + "</condition>";
            }
        }
        cntCnd++;
    });
    genXML = genXML + "</" + txtMainCndFmtName.toLowerCase() + ">";
    genXML = genXML.replace(/"/g, '\'');

    $('#cndSelectCndFmt').append('<div id="' + txtMainCndFmtName.toLowerCase().trim() + '" data-set="cnd" style="display:none;">' + genXML + '</div>');
    $('#cndSelectCndFmt img').css('margin-left', '5px');
    $('#lstCndFmt').css("display", "inline-block");
    $('#lstCndFmt').append("<option value='" + txtMainCndFmtName.toLowerCase().trim() + "'>" + txtMainCndFmtDescription.trim() + "</option>");
    $('#lstCndFmt').trigger("liszt:updated");
    lightcloseListingCnd();

    $('#CFrmtDivCon').html('');
    addConditionalFormatting(0);
    document.getElementById('txtCndFmtName0').value = 'Default';
    $('#txtCndFmtName0').attr('readonly', 'readonly');
    $('#CFrmtDivCon tr:last').find('td:last').html('');

    if (document.getElementById('#lstCndFmt')) {
        document.getElementById('#lstCndFmt').value = "-1";
        $('#lstCndFmt').trigger("liszt:updated");
    }
}

function fnExtraRecAdder(Obj) {

    var intCount = $('#CFrmtDivCon tr').length;
    if (intCount > 1) {
        for (var j = 0; j < intCount - 1; j++) {
            var cndName = document.getElementById('txtCndFmtName' + j).value;
            var cndRule = document.getElementById('txtCndFmtRule' + j).value;
            if (!stringHasValue(cndRule)) {
                showAlert(cndName + " Rule", "Please enter value for Expression Rule", 'error', 'txtCndFmtRule' + j);
                return false;
            }
            var cndPrp = document.getElementById('txtCndFmtProperty' + j).value;
            if (!stringHasValue(cndPrp)) {
                showAlert(cndName + " Property", "Please select value for Expression Property", msgErrorCode, 'txtCndFmtProperty' + j);
                return false;
            }
        }
    }
    var con = $('#CFrmtDivCon tr:last').html();

    var defName = $('#CFrmtDivCon tr:last').find('td:eq(0) input').val();
    var defRule = $('#CFrmtDivCon tr:last').find('td:eq(1) input').val();
    var defStyle = $('#CFrmtDivCon tr:last').find('td:eq(2) input').val();

    $('#CFrmtDivCon tr:last').remove();
    addConditionalFormatting(intCount - 1);
    $('#CFrmtDivCon').append("<tr>" + con + "</tr>");

    $('#CFrmtDivCon tr:last').find('td:eq(0) input').attr('name', 'txtCndFmtName' + intCount);
    $('#CFrmtDivCon tr:last').find('td:eq(0) input').attr('id', 'txtCndFmtName' + intCount);
    $('#CFrmtDivCon tr:last').find('td:eq(0) input').val(defName);

    $('#CFrmtDivCon tr:last').find('td:eq(1) input').attr('name', 'txtCndFmtRule' + intCount);
    $('#CFrmtDivCon tr:last').find('td:eq(1) input').attr('id', 'txtCndFmtRule' + intCount);
    $('#CFrmtDivCon tr:last').find('td:eq(1) input').val(defRule);

    $('#CFrmtDivCon tr:last').find('td:eq(2) img').attr('onclick', 'fnColProperty(this, ' + intCount + ')');

    $('#CFrmtDivCon tr:last').find('td:eq(2) input').attr('name', 'txtCndFmtProperty' + intCount);
    $('#CFrmtDivCon tr:last').find('td:eq(2) input').attr('id', 'txtCndFmtProperty' + intCount);
    $('#CFrmtDivCon tr:last').find('td:eq(2) input').val(defStyle);

    $('#CFrmtDivCon tr:last').find('td:last').html('');
}

function lightcloseListingCnd() {
    document.getElementById('lightcontentListingCnd').style.display = 'none';
    document.getElementById('fadecontentListingCnd').style.display = 'none';
    $('#partitle .x-panel-body').css('position', 'realtive');
    if ($('#lightcontentQuery > #commonOverlay').length > 0) {
        $('#lightcontentQuery > #commonOverlay').remove();
    }
}
var specID = "";

function fnConfirmSelected() {
    if ($("#defaultOpenListing").is(":visible")) {
        specID = $('.midCol1 .tab > #defaultOpenListing').attr('data-class');
    } else {
        specID = $('.midCol2 .tab > .active').attr('id');
    }
    specID = specID + "Div";
    if (specID == "SubHeaderDiv" || specID == "SubTitleDiv" || specID == "CFrmtDiv") {
    }

    var colID = new Array();
    $('tbody#' + specID + 'Con > tr').each(function () {
        colID.push($(this).find('td input').val());
    });
    $('.tabContentTable > table > tbody > tr').each(function (i) {
        var dataname = $(this).attr('data-name');
        var exists = $(this).find('td span').html();
        var dataColType = $(this).find('td input:eq(1)').val();
        if(dataname=="selected" && specID == "GrandDiv" && dataColType=="D"){
        	showAlert($(this).find('td input').val(), "Dimensions not allowed", msgErrorCode, '');
            return false;
        }
        var tmpCheck = colID.indexOf(exists);
        if (tmpCheck == '-1') {
            if (dataname == "selected") {
                var colName = $(this).find('td input').val();
                var colType = $(this).find('td input:eq(1)').val();
                if (specID == "ListingDiv") {
                    addListing(i, colName,colType);
                    addSubHeaderListing(i, colName);
                    addSubTitleListing(i, colName);
                } else if (specID == "SortByDiv") {
                    addSortByListing(i, colName);
                } else if (specID == "GrandDiv") {
                    addGrandListing(i, colName);
                    var data =$('#lstAggrigateGrandTotFunctionList').html();
                    $('#lstGrandColAFunctionList'+i).html(data);
                }  else if (specID == "CFrmtMapDiv") {
                    addCndMapListing(i, colName);
                    var len = $('#CFrmtMapDivCon tr').length;
                    /*var config = {
                      '.chosen-select'           : {},
                      '.chosen-select-deselect'  : {allow_single_deselect:true},
                      '.chosen-select-no-single' : {disable_search_threshold:10},
                      '.chosen-select-no-results': {no_results_text:'Oops, nothing found!'},
                      '.chosen-select-width'     : {width:"95%"}
                    }
                    for (var selector in config) {
                      $('#lstColCndMap'+i).chosen(config[selector]);
                    }*/
                    /*Cnd Map*/
                    if ($('select#lstCndFmt option').length > 1) {
                        var $options = $("#lstCndFmt > option").clone();
                        var mapVal = $("#lstColCndMap" + i).val();
                        $("#lstColCndMap" + i).find('option').not(':first').remove();
                        $("#lstColCndMap" + i).find('option:first').remove();
                        $("#lstColCndMap" + i).append($options);
                        $("#lstColCndMap" + i).trigger("liszt:updated");
                        if (mapVal != "-1") {
                            $("#lstColCndMap" + i).val(mapVal);
                            $("#lstColCndMap" + i).trigger("liszt:updated");
                        }
                    }
                    /*Cnd Map*/
                }
                $('tbody#' + specID + 'Con').find('tr').removeAttr('onClick');
                $('tbody#' + specID + 'Con').find('tr').attr('data-name', '');
            }
        }
    });

    $('.tabContentTable > table > tbody > tr').each(function () {
        var dataname = $(this).attr('data-name');
        if (dataname == "selected") {
            $(this).attr('data-name', '');
            $(this).removeAttr('style');
        }
    });
    altId(specID);
    moveFunction();
}

function moveFunction() {
    var specID = $('.midCol2 .tab > .active').attr('id');
    specID = specID + "Div";

    $("#table-2,#table-subHeader,#table-subTitle").tableDnD({
        onDragClass: "myDragClass",
        onDrop: function (table, row) {
            var rows = table.tBodies[0].rows;
            var debugStr = "Row dropped was " + row.id + ". New order: ";
            for (var i = 0; i < rows.length; i++) {
                debugStr += rows[i].id + " ";
            }
            $(table).parent().find('.result').text(debugStr);
            altId(specID);
        }, onDragStart: function (table, row) {
            $(table).parent().find('.result').text("Started dragging row " + row.id);
            altId(specID);
        }
    });
}

function altId(specID) {
    $('tbody#' + specID + 'Con > tr').each(function (i) {
        if (specID == "ListingDiv") {
            $(this).attr('id', 'remove' + i);
            $(this).find('td:eq(5) img').attr('onClick', "fnRemoveSelect(this, " + i + ")");

            $(this).find('td:eq(0) input').attr('id', "txtListColName" + i + "");
            $(this).find('td:eq(0) input').attr('name', "txtListColName" + i + "");

            $(this).find('td:eq(1) input').attr('id', "txtListColDisplayName" + i + "");
            $(this).find('td:eq(1) input').attr('name', "txtListColDisplayName" + i + "");

            $(this).find('td:eq(2) input:eq(0):checkbox').attr('onClick', "fnMaskingBy(this, " + i + ")");
            $(this).find('td:eq(2) input:eq(0):checkbox').attr('id', "txtMaskingBy" + i + "");
            $(this).find('td:eq(2) input:eq(0):checkbox').attr('name', "txtMaskingBy" + i + "");
            
            $(this).find('td:eq(2) input:eq(1)').attr('id', "txtMaskingChar" + i + "");
            $(this).find('td:eq(2) input:eq(1)').attr('name', "txtMaskingChar" + i + "");
            
            $(this).find('td:eq(2) input:eq(2)').attr('id', "txtMaskingType" + i + "");
            $(this).find('td:eq(2) input:eq(2)').attr('name', "txtMaskingType" + i + "");

            $(this).find('td:eq(2) input:eq(3)').attr('id', "txtMaskingFirstPartial" + i + "");
            $(this).find('td:eq(2) input:eq(3)').attr('name', "txtMaskingFirstPartial" + i + "");
            
            $(this).find('td:eq(2) input:eq(4)').attr('id', "txtMaskingLastPartial" + i + "");
            $(this).find('td:eq(2) input:eq(4)').attr('name', "txtMaskingLastPartial" + i + "");

            $(this).find('td:eq(3) input:checkbox').attr('onClick', "fnGroupBy(this, " + i + ")");
            $(this).find('td:eq(3) input:checkbox').attr('id', "txtGroupBy" + i + "");
            $(this).find('td:eq(3) input:checkbox').attr('name', "txtGroupBy" + i + "");

            //$(this).find('td:eq(2) input:checkbox').attr('onClick', "fnSubTotal(this, " + i + ")");
            //$(this).find('td:eq(2) input:checkbox').attr('id', "txtSubTotal" + i + "");
            //$(this).find('td:eq(2) input:checkbox').attr('name', "txtSubTotal" + i + "");

            $(this).find('td:eq(4) img').attr('onClick', "fnColProperty(this, " + i + ")");
            $(this).find('td:eq(4) input').attr('name', "txtColProperty" + i + "");
            $(this).find('td:eq(4) input').attr('id', "txtColProperty" + i + "");

            $('tbody#SubHeaderDivCon > tr:eq(' + i + ')').find('td:eq(0) input').attr('id', "txtSubHeaderName" + i + "");
            $('tbody#SubHeaderDivCon > tr:eq(' + i + ')').find('td:eq(0) input').attr('name', "txtSubHeaderName" + i + "");

            $('tbody#SubHeaderDivCon > tr:eq(' + i + ')').find('td:eq(1) input:checkbox').attr('onClick', "fnSubHeader(this, " + i + ")");
            $('tbody#SubHeaderDivCon > tr:eq(' + i + ')').find('td:eq(1) input:checkbox').attr('id', "txtSubHeader" + i + "");
            $('tbody#SubHeaderDivCon > tr:eq(' + i + ')').find('td:eq(1) input:checkbox').attr('name', "txtSubHeader" + i + "");

            $('tbody#SubHeaderDivCon > tr:odd').attr("class", "row1");
            $('tbody#SubHeaderDivCon > tr:even').attr("class", "row2");

            $('tbody#SubTitleDivCon > tr:eq(' + i + ')').find('td:eq(0) input').attr('id', "txtSubTitleName" + i + "");
            $('tbody#SubTitleDivCon > tr:eq(' + i + ')').find('td:eq(0) input').attr('name', "txtSubTitleName" + i + "");

            $('tbody#SubTitleDivCon > tr:eq(' + i + ')').find('td:eq(1) input:checkbox').attr('onClick', "fnSubTitle(this, " + i + ")");
            $('tbody#SubTitleDivCon > tr:eq(' + i + ')').find('td:eq(1) input:checkbox').attr('id', "txtSubTitle" + i + "");
            $('tbody#SubTitleDivCon > tr:eq(' + i + ')').find('td:eq(1) input:checkbox').attr('name', "txtSubTitle" + i + "");

            $('tbody#SubTitleDivCon > tr:odd').attr("class", "row1");
            $('tbody#SubTitleDivCon > tr:even').attr("class", "row2");

        } else if (specID == "SubHeaderDiv") {

            $(this).find('td:eq(0) input').attr('id', "txtSubHeaderName" + i + "");
            $(this).find('td:eq(0) input').attr('name', "txtSubHeaderName" + i + "");

            $(this).find('td:eq(1) input:checkbox').attr('onClick', "fnSubHeader(this, " + i + ")");
            $(this).find('td:eq(1) input:checkbox').attr('id', "txtSubHeader" + i + "");
            $(this).find('td:eq(1) input:checkbox').attr('name', "txtSubHeader" + i + "");

        } else if (specID == "SubTitleDiv") {

            $(this).find('td:eq(0) input').attr('id', "txtSubTitleName" + i + "");
            $(this).find('td:eq(0) input').attr('name', "txtSubTitleName" + i + "");

            $(this).find('td:eq(1) input:checkbox').attr('onClick', "fnSubTitle(this, " + i + ")");
            $(this).find('td:eq(1) input:checkbox').attr('id', "txtSubTitle" + i + "");
            $(this).find('td:eq(1) input:checkbox').attr('name', "txtSubTitle" + i + "");

        } else if (specID == "SortByDiv") {
            $(this).attr('id', 'remove' + i);
            $(this).find('td:eq(2) img').attr('onClick', "fnRemoveSelect(this, " + i + ")");

            $(this).find('td:eq(1) img:eq(0)').attr('id', "asc" + i + "");
            $(this).find('td:eq(1) img:eq(0)').attr('onClick', "fnSortBy(this, " + i + ",'asc')");

            $(this).find('td:eq(1) img:eq(1)').attr('id', "desc" + i + "");
            $(this).find('td:eq(1) img:eq(1)').attr('onClick', "fnSortBy(this, " + i + ",'desc')");

            $(this).find('td:eq(1) input').attr('id', "txtSortType" + i + "");
            $(this).find('td:eq(1) input').attr('name', "txtSortType" + i + "");

            $(this).find('td:eq(0) input').attr('id', "txtSortColName" + i + "");
            $(this).find('td:eq(0) input').attr('name', "txtSortColName" + i + "");

        } else if (specID == "GrandDiv") {
            $(this).attr('id', 'remove' + i);
            $(this).find('td:eq(2) img').attr('onClick', "fnRemoveSelect(this, " + i + ")");

            $(this).find('td:eq(1) select').attr('id', "lstGrandColAFunctionList" + i + "");
            $(this).find('td:eq(1) select').attr('name', "lstGrandColAFunctionList" + i + "");
            $(this).find('td:eq(1) div').attr('id', "lstGrandColAFunctionList" + i + "_chosen");
            
            $(this).find('td:eq(0) input').attr('id', "txtGrandColName" + i + "");
            $(this).find('td:eq(0) input').attr('name', "txtGrandColName" + i + "");

        }else if (specID == "CFrmtMapDiv") {

            $(this).find('td:eq(0) input').attr('id', "txtCndTitleName" + i + "");
            $(this).find('td:eq(0) input').attr('name', "txtCndTitleName" + i + "");

            $(this).find('td:eq(1) select').attr('id', "lstColCndMap" + i + "");
            $(this).find('td:eq(1) select').attr('name', "lstColCndMap" + i + "");
            $(this).find('td:eq(1) div').attr('id', "lstColCndMap" + i + "_chosen");

            $(this).find('td:eq(2) img').attr('onClick', "fnRemoveCndSelect(this, " + i + ")");

        } else {
        }
    });
    $('tbody#' + specID + 'Con > tr:odd').attr("class", "row1");
    $('tbody#' + specID + 'Con > tr:even').attr("class", "row2");
}

function queryBasedColumns() {
    var highLighted = document.getElementById('highLighted').value;
    var type = $('#panelSeq' + highLighted).attr('data-type');
    if(type =="T"){
        if (document.getElementById('activeQueryId') && stringHasValue(document.getElementById('activeQueryId').value)) {
            var queryName = document.getElementById('activeQueryId').value;
            $('#panelSeq' + highLighted).attr('data-queryid',queryName);
        }
        $("#toggle").trigger("click");
        return false;
    }
    document.getElementById("defaultOpenQue").click();
    document.getElementById("Listing").click();
    document.getElementById('lightcontentQuery').style.display = 'block';
    $('#duplicateSuppression').trigger('click');
    $('#subHeader').val('');
    $('#ListingDivCon,#SubHeaderDivCon,#SubTitleDivCon,#SortByDivCon,#GrandDivCon').html('');
    fnPopVCDrag();
    
    if (!stringHasValue($('#panelSeq' + highLighted).attr('data-queryid'))) {
        leftToggle('pop');
    }
    if (document.getElementById('activeQueryId') && stringHasValue(document.getElementById('activeQueryId').value)) {
        var queryName = document.getElementById('activeQueryId').value;
        var tit = $('.' + queryName).attr('title');
        $('#VcHeadLeft .heading').html('<h3>' + queryName + '</h3>');
        $('#defaultOpenQue').html(tit);
        $('.breadcrumb > .divCon').next().remove();
        if ($('.liChange').length > 0) {
            $('.liChange').remove();
        }
        $('.breadcrumb').append('<li class="liChange"><a href="#">Queries</a></li><span class="divider liChange"><i class="s16 icomoon-icon-arrow-right-3"></i></span><li class="liChange">' + queryName + '</li>');
        var reportType = $('#panelSeq' + highLighted).attr('data-type');
        var subReportId = $('#panelSeq' + highLighted).attr('data-subreportid');
        if (reportType == "L") {
            reportType = "List";
        } else if (reportType = "C") {
            reportType = "Chart";
        } else if (reportType = "G") {
            reportType = "Grid";
        }else if (reportType = "S") {
            reportType = "Singleton";
        }
        var exactSeq = 0;
        if (highLighted != "0") {
            exactSeq = highLighted - 1;
        }
        if (stringHasValue($('.grid-stack-item:eq(' + exactSeq + ') .grid-stack-item-content .head span').text())) {
            var tit = $('.grid-stack-item:eq(' + exactSeq + ') .grid-stack-item-content .head span').text();
            $('#lightcontentQuery .wowwindow-titleQuery').html(tit);
        } else {
            $('#lightcontentQuery .wowwindow-titleQuery').html('Panel' + highLighted + ' - ' + queryName + ' - ' + reportType + ' Report');
        }
        getPanelXMlCOnversion(queryName, subReportId);

    } else {
        addConditionalFormatting(0);
        document.getElementById('txtCndFmtName0').value = 'Default';
        $('#txtCndFmtName0').attr('readonly', 'readonly');
        $('#CFrmtDivCon tr:last').find('td:last').html('');
        $('#midColRt').css('display', 'block');
    }
    if(reportTypeVal=="C"){  
        $(".nonChart_t, .nonChart, #lightcontentQuery .midCol.Column, .gridModify, #defaultOpenListing").hide();
        $(".chartSec").show();
        existingProps = [];
    } else if (reportTypeVal == "G") {
        $(".nonChart_t, .nonChart, #lightcontentQuery .midCol.Column, #midColRt, #defaultOpenListing, .otherModify").hide();
        $(".gridModify").show();  
        $(".gridSec").show();
        document.getElementById("CapColGrid").click();
        $("#CapGridDiv").show();
    } else if (reportTypeVal == "S") {
        $(".nonChart_t, .nonChart, #lightcontentQuery .midCol.Column, #midColRt, #defaultOpenListing, .otherModify").hide();
        $(".singletonSec").show();
        document.getElementById("CapColSingleton").click();
        $("#CapSingletonDiv").show();
        $(".chartSec, .gridModify, .gridSec").hide();
    } else {
        $(".nonChart_t, .nonChart:eq(0), #lightcontentQuery .midCol.Column").show();
        $(".chartSec, .gridModify, .gridSec, .singletonSec").hide();
    }
}

function fnRemoveSelect(obj, id) {
	/*** Check whether added column in listing is draggable in sub total and Measure column listing deletion validation ****/
	var mArr=[]; 
	$("#selSubTotal option").each(function () {
	    var data =$(this).val();
	    var matchGroupXmlPattern = new RegExp("<MEASURE>(.*?)</MEASURE>","g");
	    var matchGroupXml = matchGroupXmlPattern.exec(data);
		if(matchGroupXml!=null){
		   	var hiddenTblXml = matchGroupXml[1];
		   if(stringHasValue(hiddenTblXml)){
			   var colArr = hiddenTblXml.split(",");
			   for(var i=0;i<colArr.length;i++){
				   mArr.push(colArr[i]);
			   }
			}
		}	
	});
	var name=$('#txtListColName'+id).val();
	if(mArr.indexOf(name)!="-1"){
		  $.msgBox({
              title: "Column",
              content: name+" Column used in sub total",
              type: msgErrorCode
          });
          return false;
	}
	/*************draggable /deletion/Add Measure columns Ends ********************/
	
    if ($("#defaultOpenListing").is(":visible")) {
        specID = $('.midCol1 .tab > #defaultOpenListing').attr('data-class');
    } else {
        specID = $('.midCol2 .tab > .active').attr('id');
    }
    specID = specID + "Div";
    var dataname = $('tbody#' + specID + 'Con > tr#remove' + id).attr('data-name');
    if (dataname == "removeselected") {
        $('tbody#' + specID + 'Con > tr#remove' + id).removeAttr('style');
        $('tbody#' + specID + 'Con > tr#remove' + id).attr('data-name', '');
    } else {
        $('tbody#' + specID + 'Con > tr#remove' + id).css('background-color', '#29abe1');
        $('tbody#' + specID + 'Con > tr#remove' + id).attr('data-name', 'removeselected');
    }
    fnDeleteSelected(obj);
}
function fnDeleteSelected(obj) {
    if ($("#defaultOpenListing").is(":visible")) {
        specID = $('.midCol1 .tab > #defaultOpenListing').attr('data-class');
    } else {
        specID = $('.midCol2 .tab > .active').attr('id');
    }
    specID = specID + "Div";
    var deleteData = new Array();
    $('tbody#' + specID + 'Con > tr').each(function () {
        if ($(this).attr('data-name') == "removeselected") {
            deleteData.push($(this).find('td:eq(0)').html());
            $(this).remove();
        }
    });
    for (var k = 0; k < deleteData.length; k++) {
        $('tbody#SubHeaderDivCon > tr').each(function () {
            if ($(this).find('td:eq(0)').html() == deleteData[k]) {
                $(this).remove();
            }
        });
        $('tbody#SubTitleDivCon > tr').each(function () {
            if ($(this).find('td:eq(0)').html() == deleteData[k]) {
                $(this).remove();
            }
        });
    }
    altId(specID);
    altId('ListingDiv');
}

function fnSubHeader(obj, i) {
    if ($('#txtSubHeader' + i).is(":checked") == true) {
        $('#txtSubHeader' + i).attr('checked', 'checked');
        $('#txtSubHeader' + i).val("Y");
    } else {
        $('#txtSubHeader' + i).removeAttr('checked');
        $('#txtSubHeader' + i).val("N");
    }

    var bufferChecked = "";
    var buffer = "";
    $('#SubHeaderDivCon > tr').each(function (i) {
        if ($('#txtSubHeader' + i).prop('checked') == true || $('#txtSubHeader' + i).prop('checked') == "true") {
            bufferChecked = bufferChecked + "<tr> " + $(this).html() + "</tr>";
        } else {
            buffer = buffer + "<tr>" + $(this).html() + "</tr>";
        }
    });

    $('#SubHeaderDivCon').html('');
    $('#SubHeaderDivCon').html(bufferChecked + buffer);
    altId('SubHeaderDiv');
    moveFunction();
    $('tbody#SubHeaderDivCon > tr:odd').attr("class", "row1");
    $('tbody#SubHeaderDivCon > tr:even').attr("class", "row2");
}
function fnGroupBy(obj, i) {
    $('#ListingDivCon tr:eq(' + i + ')').removeAttr('style');
    $('#ListingDivCon tr:eq(' + i + ')').attr('data-name', '');
    if ($("#txtGroupBy" + i).prop('checked') == true) {
        $("#txtGroupBy" + i).val('Y');
    } else {
        $("#txtGroupBy" + i).val('N');
    }
}
function fnSubTotal(obj, i) {
    if ($("#txtSubTotal" + i).prop('checked') == true) {
        $("#txtSubTotal" + i).val('Y');
    } else {
        $("#txtSubTotal" + i).val('N');
    }
}
function fnSubTitle(obj, i) {
    if ($("#txtSubTitle" + i).prop('checked') == true) {
        $("#txtSubTitle" + i).val('Y');
    } else {
        $("#txtSubTitle" + i).val('N');
    }
}
function fnSortBy(Obj, i, val) {
    var imgName = $(Obj).attr('data-name');
    var imgID = $(Obj).attr('id');
    $('#' + imgName + i).css('display', 'none');
    if (imgName == "asc") {
        document.getElementById('txtSortType' + i).value = 'desc';
        $('#desc' + i).removeAttr('style');
    } else {
        document.getElementById('txtSortType' + i).value = 'asc';
        $('#asc' + i).removeAttr('style');
    }
}

function fnPopVCDrag() {
    var h = $('#center').parent().height();
    var Ch = (h * 95) / 100;
    var barHeight = $('#lightcontentQuery > .wowwindow-controlbar').height();
    // $('#lightcontentQuery').css('height', (Ch + 44));
    $('.slidingDivQuery').css('height', Ch - barHeight);

    if ($('body > #commonOverlay').length == "0") {
        $('body').append('<div id="commonOverlay" style="z-index:22 !important;"></div>');
    }
    $("#lightcontentQuery").draggable({
        containment: "body",
        cursor: "move",
        handle: ".wowwindow-controlbar"
    });
    $('.midCol1 #query1').outerHeight($('.slidingDivQuery').height()-$('.midCol1 .tab').height()-$('.midCol1 .sidebar-widget').height());
    $('#ListingDiv,#SubHeaderDiv,#SubTitleDiv,#SortByDiv,#GrandDiv,#CFrmtDiv,#CFrmtMapDiv, #subTotDiv, #gridReportDiv ,#chartDiv, #DataGridDiv, #CapGridDiv, #DefGridDiv, #singletonReportDiv, #CapSingletonDiv').height($('.midCol1 .sidebar-widget').height()+$('#query1').outerHeight());
    $('.midCol1 #query1').height($('.midCol1 #query1').height()+15);
    
    var confirmTableH=$('.confirmTable').outerHeight()+$('.slidingDivQuery').height();
    $('.slidingDivQuery').css('height','auto');
    var col1W=$('.midCol1').outerWidth(true);
    var col2W=$('.midCol').outerWidth(true);
	
    var highLighted= document.getElementById('highLighted').value;
    var reportType  = $('#panelSeq'+highLighted).attr('data-type');
    if(reportType=="L"){
    	if($('#subTot').hasClass('active')){
    		$('#lightcontentQuery').find('.midCol2.Column').css('width', '100%');
    	}else{
    		$('.midCol2').outerWidth($('.slidingDivQuery').width()-(col1W+col2W)-14);
            $('.midCol2').css({'padding-left':'10px', "float":"right", "margin-right":"10px"});	
    	}
        
    }else if(reportType=="G" || reportType=="C"){
    	$('.midCol2').outerWidth($('.slidingDivQuery').width()-(col1W)-12);
    }else{
        $('.midCol2').outerWidth($('.slidingDivQuery').width()-(col1W)-30);
        $('.midCol2').css('padding-left','13px');

    }
}

function checkBoxDisableYes(chkObj, updateField) {
    var name = chkObj.id;
    document.getElementById(name).value = "";
    document.getElementById(name).value = "N";
    document.getElementById(updateField).value = "N";
}
function checkBoxDisableNo(chkObj, updateField) {
    var name = chkObj.id;
    document.getElementById(name).value = "";
    document.getElementById(name).value = "Y";
    document.getElementById(updateField).value = "Y";
}



function fnListingPrpPopDrag(i, prpName) {
    $('.slidingDivListingPrp').css('width', '100%');
    $('body').css('overflow', 'hidden');
    $('#fontTest').html($('#ListingDivCon tr:eq(' + i + ') td').html());
    $('.slidingDivListingPrp .confirmTable #buttonSave').attr('onclick', 'fnListingPrpConfirm(' + i + ',"' + prpName + '")');
    $('#lightcontentQuery').append('<div id="commonOverlay" style="z-index:22 !important;"></div>');
    $("#lightcontentListingPrp").draggable({
        containment: "body",
        cursor: "move",
        handle: ".wowwindow-controlbar"
    });
}

function fnListingPrpConfirm(i, prpName) {
    var fontFamily = $('.font-select a span').text();
    var fontSize="";
    if (document.getElementById('lstFontSize').value != '-1') {
        fontSize = document.getElementById('lstFontSize').value;
    }
    var bgColor = document.getElementById('txtBgColor').value;
    if(bgColor.length>0 && bgColor.charAt(0)!="#")
    	bgColor = "#"+bgColor;
    var txtColor = document.getElementById('txtColor').value;
    if(txtColor.length>0 && txtColor.charAt(0)!="#")
    	txtColor = "#"+txtColor;
    var fontStyle = $('.radioSecStyle input[type=radio]:checked').val();
    var txtAlignment = $('.radioSecAlign input[type=radio]:checked').val();
    var drillDownFlag = $('#chkDrillDown').attr('checked');
    if(drillDownFlag == undefined || drillDownFlag == "undefined")
    	drillDownFlag = "N";
    else
    	drillDownFlag = "Y";
    var drillDownProp = $('#hTxtDrillDownScript').val();
    
    var scalingFlag = $('#chkScalingFactor').attr('checked');
    if(scalingFlag == undefined || scalingFlag == "undefined")
    	scalingFlag = "N";
    else
    	scalingFlag = "Y";
    var scalingProp = $('#listScalingFactorProp').val();
    
    var mainStyle = "background-color:" + bgColor + ";textColor:" + txtColor + ";font-style:" + fontStyle + ";font-weight:" + fontStyle + ";text-align:" + txtAlignment+";drilldown-flag:" +drillDownFlag+ ";drilldown-prop:" + drillDownProp +";scaling-flag:"+scalingFlag +";scaling-prop:"+ scalingProp;

    if (stringHasValue(fontSize)) {
        fontSize = "font-size:" + fontSize;
        mainStyle = fontSize + ";" + mainStyle;
    }
    if (fontFamily != '- Select -') {
        mainStyle = "font-family:"+fontFamily + ";" + mainStyle;
    }
    //document.getElementById(prpName + i).value = mainStyle;
    $("#" + prpName + i).val(mainStyle);
    $("#" + prpName + i).removeAttr('style');
   
    lightcloseListingPrp();
}
function lightcloseListingPrp() {
    document.getElementById('lightcontentListingPrp').style.display = 'none';
    document.getElementById('fadecontentListingPrp').style.display = 'none';
    $('#lightcontentQuery > #commonOverlay').remove();
}

function fnValidatePanel() {
    var htxtColoffset = $('#queryDivCon > tr').length;
    var htxtListoffset = $('#ListingDivCon > tr').length;
    var htxtSortTypeoffset = $('#SortByDivCon > tr').length;
    var htxtGrandoffset = $('#GrandDivCon > tr').length;
    var htxtSubHeaderoffset = $('#SubHeaderDivCon > tr').length;
    var htxtSubTotaloffset = $('#SubTitleDivCon > tr').length;
    var cndFmt = document.getElementById('lstCndFmt').value;
    var activeQueryId = document.getElementById('activeQueryId').value;
    var queryType = $('.' + activeQueryId).attr('data-querytype');

    if (!stringHasValue(queryType)) {
    	var checkdata= activeQueryId.substring(0, 5);
    	if(checkdata=="VCQD_"){
    		queryType="D";	
    	}else{
    		queryType="M";
    	}
    }

    var duplicateSuppression = $('#duplicateSuppression').prop('checked');
    if (duplicateSuppression == true || duplicateSuppression == "true") {
        document.getElementById('duplicateSuppression').value = "Y";
    } else {
        document.getElementById('duplicateSuppression').value = "N";
    }

    var highLighted = document.getElementById('highLighted').value;
    var reportType = $('#panelSeq' + highLighted).attr('data-type');

    if(reportType=="L"){
		if(!fnGetGrandTotalXml()){return false;};
    }
    
    if(reportType=="S"){
    	if($('.measuresSingletonOnlyUl').length=="0"){
            showAlert("Measure", "Please select a measure", msgErrorCode, '');
            return false;
    	}
    	if($('.dimensionsSingletonOnlyUl').length=="0"){
            showAlert("Dimension", "Please select a dimension", msgErrorCode, '');
            return false;
    	}
    	if(document.getElementById('txtSingletonFun').value =='-1'){
    		$.msgBox({
    			title:"Functions",
    		    content:"Please select a function",
    		    type:"error",
    		    afterClose: function() { 
    		    $('#txtSingletonFun').chosen().trigger("liszt:activate");
    		    document.getElementById('txtSingletonFun').focus(); }
    		});
    		return false;			
    	}
    }
/*    
    if (reportType=="L" && htxtGrandoffset == "0") {
        $.msgBox({
            title: "Listing",
            content: chooseColumnsForListing,
            type: msgErrorCode,
            afterClose: function () {
                document.getElementById("Listing").click();
            }
        });
        return false;
    }
    if(reportType=="L" && htxtSubTotaloffset == "0"){
    	 $.msgBox({
             title: "Listing",
             content: chooseColumnsForListing,
             type: msgErrorCode,
             afterClose: function () {
                 document.getElementById("Listing").click();
             }
         });
         return false;
    }*/
    if (reportType=="L" && htxtListoffset == "0") {
        $.msgBox({
            title: "Listing",
            content: chooseColumnsForListing,
            type: msgErrorCode,
            afterClose: function () {
                document.getElementById("Listing").click();
            }
        });
        return false;
    }
    if ($('.slidingDivQuery > #commonOverlay').length == "0") {
        $('.slidingDivQuery').append('<div id="commonOverlay" style="z-index:22 !important;"></div>');
    }
    if ($('#lstCndFmt option').length == "1" || $('#lstCndFmt option').length == 1) {
        $('#panelGrp').fadeOut('fast');
    } else {
        $('#panelGrp').fadeIn('fast');
    }
    $('.savPanelInfo').fadeIn('fast');
    $('.modPanelInfo').fadeOut('fast');
    $('#lightcontentPanelInfo').fadeIn('fast');
    $('#fadecontentPanelInfo').fadeIn('fast');
    return false;
}

function fnGetSingletonXml(){
	var mes = $('.measuresSingletonOnlyUl > li > span:eq(0)').text();
	var dim = $('.dimensionsSingletonOnlyUl > li > span:eq(0)').text();
	var fun = document.getElementById('txtSingletonFun').value;
	var scaling = document.getElementById('txtSingletonScaling').value;
	var prefix = document.getElementById('txtSingletonPrefix').value;
	var suffix = document.getElementById('txtSingletonSuffix').value;
	var rank = document.getElementById('txtSingletonRank').value;
	var order = document.getElementById('txtSingletonOrderBy').value;
	var icon = document.getElementById('txtSingletonIcon').value;
	var dsize = document.getElementById('lstDSingletonFontSize').value;
	var msize = document.getElementById('lstMSingletonFontSize').value;
	var color = document.getElementById('txtSingletonColor').value;
	
    if (!stringHasValue(rank)) {
    	rank ="1";
    }
	var singXML="<measure>"+mes+"</measure>";
		singXML=singXML+"<dimension>"+dim+"</dimension>";
		singXML=singXML+"<aggregate>"+fun+"</aggregate>";
		singXML=singXML+"<scaling>"+scaling+"</scaling>";
		singXML=singXML+"<prefix>"+prefix+"</prefix>";
		singXML=singXML+"<suffix>"+suffix+"</suffix>";
		singXML=singXML+"<rank>"+rank+"</rank>";
		singXML=singXML+"<order>"+order+"</order>";
		singXML=singXML+"<icon>"+icon+"</icon>";
		singXML=singXML+"<dsize>"+dsize+"</dsize>";
		singXML=singXML+"<msize>"+msize+"</msize>";
		singXML=singXML+"<color>"+color+"</color>";
	document.getElementById('singletonXml').value=singXML;
	
}

function fnGetGrandTotalXml(){
	var grandTotalLen = $('#GrandDivCon > tr').length;
	
	for(var g=0; g<grandTotalLen; g++){
		var grandMeasure= document.getElementById('txtGrandColName'+g).value;
	    var grandMeasureAgg= document.getElementById('lstGrandColAFunctionList'+g).value;
	    if (document.getElementById('lstGrandColAFunctionList'+g).value== "-1") {
	        $.msgBox({
	            title: "Grand Total Aggregate Function",
	            content: "Please select a function",
	            type: "error",
	            afterClose: function () {  
	            	$('#lstGrandColAFunctionList'+g).chosen().trigger("liszt:activate");
	            	document.getElementById('lstGrandColAFunctionList'+g).focus();
	            }
	        });
	        return false;
	    }
	}
	return true;
}

function fnAddPanelInfo() {
    if (!stringHasValue(document.getElementById('txtPanelName').value)) {
        $.msgBox({
            title: "Panel Title",
            content: pleaseEnterValueForPanelTitle,
            type: "error",
            afterClose: function () { document.getElementById('txtPanelName').focus(); }
        });
        return false;
    }
    var highLighted = document.getElementById('highLighted').value;
    var reportType = $('#panelSeq' + highLighted).attr('data-type');
    var singletonXml = "";

    if(reportType!="S"){
	    if ($('#lstCndFmt option').length == "1" || $('#lstCndFmt option').length == 1) {
	        document.getElementById('txtGroupCnd').value = "";
	    } else {
	        if (!stringHasValue(document.getElementById('txtPanelCndGrp').value)) {
	            $.msgBox({
	                title: "Cnd Group Name",
	                content: pleaseEnterValueForCndGroupName,
	                type: "error",
	                afterClose: function () { document.getElementById('txtPanelCndGrp').focus(); }
	            });
	            return false;
	        }
	        document.getElementById('txtGroupCnd').value = document.getElementById('txtPanelCndGrp').value;
	    }
    }else if(reportType=="S"){
    	fnGetSingletonXml();
    	singletonXml = document.getElementById('singletonXml').value;
    }
    if(reportType=="L"){
		if(!fnGetGrandTotalXml()){return false;};
    }
    var htxtCndoffset = $('#CFrmtMapDivCon > tr').length;
    var htxtColoffset = $('#queryDivCon > tr').length;
    var htxtListoffset = $('#ListingDivCon > tr').length;
    var htxtSortTypeoffset = $('#SortByDivCon > tr').length;
    var htxtGrandoffset = $('#GrandDivCon > tr').length;
    var htxtSubHeaderoffset = $('#SubHeaderDivCon > tr').length;
    var htxtSubTotaloffset = $('#SubTitleDivCon > tr').length;
    var cndFmt = document.getElementById('lstCndFmt').value;
    var activeQueryId = document.getElementById('activeQueryId').value;
    var queryType = $('.' + activeQueryId).attr('data-querytype');
    if (!stringHasValue(queryType)) {
    	var checkdata= activeQueryId.substring(0, 5);
    	if(checkdata=="VCQD_"){
    		queryType="D";	
    	}else{
    		queryType="M";
    	}
    }

    var duplicateSuppression = $('#duplicateSuppression').prop('checked');
    if (duplicateSuppression == true || duplicateSuppression == "true") {
        document.getElementById('duplicateSuppression').value = "Y";
    } else {
        document.getElementById('duplicateSuppression').value = "N";
    }

    var finalOverallGridXml = "";
    if("G"==reportType){
    	if(!fnValidateGridProperties('Add')){
    		return false;
    	}
    	if($("#lightcontentQuery #htxtFinalOverallGridXml").length){
        	finalOverallGridXml = $("#lightcontentQuery #htxtFinalOverallGridXml").val();
        	finalOverallGridXml = finalOverallGridXml.replace(/#/g, "@HASH@");
        }
    	if(isDomChanged){
    		$.msgBox({
            	title: alertVcReportDesign,
            	content: youHaveMadeChangesToTheTreePleaseSetPropertiesForTheNewStructure,
            	type: "error"
            });
    		return false;
    	}else if(!stringHasValue(finalOverallGridXml)){
    		$.msgBox({
            	title: alertVcReportDesign,
            	content: pleaseSetPropertiesForTheGridStructureByClickingOnPreview,
            	type: "error"
            });
    		return false;
    	}
    }
    var panelTitle = document.getElementById('txtPanelName').value;
    	panelTitle = panelTitle.replace("&", new RegExp("&amp;", 'g'));

    var cndGroup = document.getElementById('txtGroupCnd').value;

    var fingenXML = "";
    if ($('#cndSelectCndFmt > div').length > 0) {
        fingenXML = "<Conditions><" + cndGroup + ">";
        $("#cndSelectCndFmt > div").each(function () {
            var divId = $(this).attr('id');
            var divSet = $(this).attr('data-set');
            if (stringHasValue(divSet) && divSet == "cnd") {
                fingenXML = fingenXML + $('#' + divId).html();
            }
        });
        fingenXML = fingenXML + "</" + cndGroup + "></Conditions>";
    }
    document.getElementById('fingenXML').value = fingenXML;

    fnApplyType();
    fnChartApply();
    if (ajx_req1) {
        ajx_req1.abort();
    }
    var exists = document.getElementById('txtExistingRec').value;
    var existSubReportId = document.getElementById('txtPanelReportQueryID').value;
    var chartXml = document.getElementById('htxtChartXml').value;

    var queryString = '';
    queryString = queryString + 'htxtCndoffset=' + htxtCndoffset;
    queryString = queryString + '&htxtColoffset=' + htxtColoffset;
    queryString = queryString + '&htxtListoffset=' + htxtListoffset;
    queryString = queryString + '&htxtSortTypeoffset=' + htxtSortTypeoffset;
    queryString = queryString + '&htxtGrandoffset=' + htxtGrandoffset;
    queryString = queryString + '&htxtSubHeaderoffset=' + htxtSubHeaderoffset;
    queryString = queryString + '&htxtSubTotaloffset=' + htxtSubTotaloffset;
    queryString = queryString + '&queryId=' + activeQueryId;
    queryString = queryString + '&queryType=' + queryType;
    queryString = queryString + '&cndFmt=' + cndGroup;
    queryString = queryString + '&reportType=' + reportType;
    queryString = queryString + '&exists=' + exists;
    queryString = queryString + '&existSubReportId=' + existSubReportId;
    queryString = queryString + '&panelTitle=' + panelTitle;
    queryString = queryString + '&tabId=1';
    queryString = queryString + '&chartXml=' + chartXml;
    queryString = queryString + '&finalOverallGridXml=' + finalOverallGridXml;
    queryString = queryString + '&singletonXml=' + singletonXml;

    var panelForm = $("#panelForm").serialize();
    var subReportPreview = "";
    /* Needed to run in web servers that strictly follow RFC 7230 and RFC 3986 standards */
    var urlEncoded = encodeURI('getPanelVcReportDesign.html?' + queryString);
    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1 = $.ajax({
        url: urlEncoded,
        type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
        data: panelForm,
        async: true,
        beforeSend: function () {
            showProgressBar();
        }, complete: function () {
            hideProgressBar();
        }, success: function (output) {
            if (output != "" && output != "0") {
                var el = document.createElement('div');
                el.innerHTML = output;
                var severityCheck = $(el).find('#txtSeverityCheck').val();
                var SeverityDescCheck = $(el).find('#txtSeverityDescCheck').val();
                var subReportId = $(el).find('#htxtSubReportId').val();
                var subTabId = $(el).find('#htxtDataTabId').val();
                var subStatus= $(el).find('#htxtDataStatus').val();

                subReportPreview = $(el).find('#htxtSubReportPreview').val();
                if (severityCheck == "S") {
                	
                	fnChackAndUpdateStatus();
                	
                    $.msgBox({
                        title: vcReportDesignSubReport,
                        content: SeverityDescCheck,
                        type: "success",
                        afterClose: function () {
                        	var highLighted = document.getElementById('highLighted').value;
                            $('#panelSeq' + highLighted).attr('data-queryid', activeQueryId);
                            $('#panelSeq' + highLighted).attr('data-querytype', queryType);
                            $('#panelSeq' + highLighted).attr('data-subreportid', subReportId);
                            $('#panelSeq' + highLighted).attr('data-tabid', subTabId);
                            $('#panelSeq' + highLighted).attr('data-status', subStatus);
                            $('#panelSeq' + highLighted).attr('data-preview', subReportPreview);
                            $('#txtpanelReportType').val($('#txtpanelReportType').val() + "," + $('#panelSeq' + highLighted).attr('data-type'));
                            $('#txtPanelReportQueryID').val($('#txtPanelReportQueryID').val() + "," + 1 + "@-@" + $('#panelSeq' + highLighted).attr('data-queryid'));
                            $('#txtExistingRec').val("true");
                            
                            var exactSeq = 0;
                            if (highLighted != "0") {
                                exactSeq = highLighted - 1;
                            }
                            $('.grid-stack-item:eq(' + exactSeq + ') .grid-stack-item-content .head span').text(panelTitle);
                            $('.grid-stack-item:eq(' + exactSeq + ') .grid-stack-item-content .ctn a').attr('data-tabid', "1");

                            lightcloseQuery();
                            lightclosePanelInfo();
                            fnBuildPrevPanel(highLighted);
                            fnPanelPreview();
                        }
                    });
                } else {
                    showAlert(vcReportDesignSubReport, SeverityDescCheck, msgErrorCode, '');
                    return false;
                }
            } else {
                showAlert(vcReportDesignSubReport, msgErrorCode, msgErrorCode, '');
                return false;
            }
        }
    });
}

function diffArray(arr1, arr2) {
    return arr1.concat(arr2).filter(function (val) {
        if (!(arr1.includes(val) && arr2.includes(val)))
            return val;
    });
}
function intersect(a, b) {
    var t;
    if (b.length > a.length) t = b, b = a, a = t; // indexOf to loop over shorter
    return a.filter(function (e) {
        return b.indexOf(e) > -1;
    });
}

function fnModifyPanel() {
	 var highLighted = document.getElementById('highLighted').value;
 var htxtListoffset = $('#ListingDivCon > tr').length;
   var reportType = $('#panelSeq' + highLighted).attr('data-type');
if (reportType=="L" && htxtListoffset == "0") {
        $.msgBox({
            title: "Listing",
            content: chooseColumnsForListing,
            type: msgErrorCode,
            afterClose: function () {
                document.getElementById("Listing").click();
            }
        });
        return false;
    }
	if($("#gridReportDiv").is(":visible")){
		if(!fnValidateGridProperties('Modify')){
			return false;
		}
		/*if($(".prevTblHold").width()>1){
			$(".closeGridPrev").trigger("click");
		}*/
	}
    var singletonXml = "";
    var htxtColoffset = $('#queryDivCon > tr').length;
    var htxtCndoffset = $('#CFrmtMapDiv > tr').length;
    var htxtListoffset = $('#ListingDivCon > tr').length;
    var htxtSortTypeoffset = $('#SortByDivCon > tr').length;
    var htxtGrandoffset = $('#GrandDivCon > tr').length;  
    var htxtSubHeaderoffset = $('#SubHeaderDivCon > tr').length;
    var htxtSubTotaloffset = $('#SubTitleDivCon > tr').length;
    var cndFmt = document.getElementById('lstCndFmt').value;
    var activeQueryId = document.getElementById('activeQueryId').value;
    var queryType = $('.' + activeQueryId).attr('data-querytype');
    if (!stringHasValue(queryType)) {
    	var checkdata= activeQueryId.substring(0, 5);
    	if(checkdata=="VCQD_"){
    		queryType="D";	
    	}else{
    		queryType="M";
    	}
    }

    var panelTitle = document.getElementById('txtPanelName').value;
    
    var duplicateSuppression = $('#duplicateSuppression').prop('checked');
    if (duplicateSuppression == true || duplicateSuppression == "true") {
        document.getElementById('duplicateSuppression').value = "Y";
    } else {
        document.getElementById('duplicateSuppression').value = "N";
    }

   

    if(reportType=="S"){
    	fnGetSingletonXml();
    	singletonXml = document.getElementById('singletonXml').value;
    }    
    /*Listing columns is more than sub total cols*/
    var listColCount = $('.measuresUl > li').length;
    var AllColCount = $('#queryDivCon tr').length;
    fnApplyType();
    
    if(reportType=="L"){
    	if(!fnGetGrandTotalXml()){
			return false;
		}
    }   

    
   var cndGroup = document.getElementById('txtGroupCnd').value;
    if (cndGroup == "-1" || !stringHasValue(cndGroup)) {
        $('.savPanelInfo').fadeOut('fast');
        $('.modPanelInfo').fadeIn('fast');

        if (!stringHasValue(panelTitle)) {
        	var windTitle=  $('#lightcontentQuery .wowwindow-titleQuery').html();
            windTitle = windTitle.replace(new RegExp("&amp;", 'g'), "&");
            document.getElementById('txtPanelName').value = windTitle;
        }
        if ($('#lstCndFmt option').length == "1" || $('#lstCndFmt option').length == 1) {
            $('#panelGrp').fadeOut('fast');
        } else {
            $('#panelGrp').fadeIn('fast');
        }
        if ($('.slidingDivQuery > #commonOverlay').length == "0") {
            $('.slidingDivQuery').append('<div id="commonOverlay" style="z-index:22 !important;"></div>');
        }
        $('#fadecontentPanelInfo').fadeIn('fast');
        $('#lightcontentPanelInfo').fadeIn('fast');
        return false;
    } else {
    	fnModifySubPanel('check');
    }
}
function fnChackAndUpdateStatus(){
	var currentStatus = $('#txtReportStat').attr('data-actstatus');
	if('0'==currentStatus){
		$('#txtReportStat').attr('data-actstatus','2');
		$('#txtReportStat').val(mainStatusArr['2']);
		document.getElementById('lTreePublishBtn').style.display = "inline-block";
		if($('.rejectBtn').hasClass('hidden'))
			$('.rejectBtn').removeClass('hidden');
	}else if('1'==currentStatus){
		
	}else if('2'==currentStatus){
		
	}else if('9'==currentStatus){
		$('#txtReportStat').attr('data-actstatus','1');
		$('#txtReportStat').val(mainStatusArr['1']);
		document.getElementById('lTreePublishBtn').style.display = "inline-block";
		if($('.rejectBtn').hasClass('hidden'))
			$('.rejectBtn').removeClass('hidden');
	}else{
		$('#txtReportStat').attr('data-actstatus','1');
		$('#txtReportStat').val(mainStatusArr['1']);
		document.getElementById('lTreePublishBtn').style.display = "inline-block";
		if($('.rejectBtn').hasClass('hidden'))
			$('.rejectBtn').removeClass('hidden');
	}
	
}
function fnModifySubPanel(check) {
	 if (stringHasValue(check)) {
		$('#lightcontentPanelInfo').fadeIn('fast');
		$('#fadecontentPanelInfo').fadeIn('fast');
		$('.savPanelInfo, #panelGrp').fadeOut('fast');
		$('.modPanelInfo').fadeIn('fast');
		document.getElementById('txtPanelName').value= $('#lightcontentQuery .wowwindow-titleQuery').html();
		document.getElementById('txtPanelName').focus(); 
		return false;
	 }else{
		var singletonXml = "";
		var panelTitle = document.getElementById('txtPanelName').value;
		panelTitle = panelTitle.replace(new RegExp("&amp;", 'g'),"&");

		if ($('#lstCndFmt option').length == "1" || $('#lstCndFmt option').length == 1) {
			document.getElementById('txtGroupCnd').value = "";
		} else {
			var cndGrp = document.getElementById('txtGroupCnd').value;
			if (stringHasValue(cndGrp)) {
				document.getElementById('txtPanelCndGrp').value = document.getElementById('txtGroupCnd').value;
			}
			if (!stringHasValue(document.getElementById('txtPanelCndGrp').value)) {
				$.msgBox({
					title: "Cnd Group Name",
					content: pleaseEnterValueForCndGroupName,
					type: "error",
					afterClose: function () { document.getElementById('txtPanelCndGrp').focus(); }
				});
				return false;
			}
			document.getElementById('txtGroupCnd').value = document.getElementById('txtPanelCndGrp').value;
		}
		var highLighted = document.getElementById('highLighted').value;
		var reportType = $('#panelSeq' + highLighted).attr('data-type');
		if(reportType=="S"){
			fnGetSingletonXml();
			singletonXml = document.getElementById('singletonXml').value;
		}
		if(reportType=="L"){
			if(!fnGetGrandTotalXml()){return false;};
		}
		
		var htxtCndoffset = $('#CFrmtMapDivCon > tr').length;
		var htxtColoffset = $('#queryDivCon > tr').length;
		var htxtListoffset = $('#ListingDivCon > tr').length;
		var htxtSortTypeoffset = $('#SortByDivCon > tr').length;
		var htxtGrandoffset = $('#GrandDivCon > tr').length;
		var htxtSubHeaderoffset = $('#SubHeaderDivCon > tr').length;
		var htxtSubTotaloffset = $('#SubTitleDivCon > tr').length;
		var cndFmt = document.getElementById('lstCndFmt').value;
		var activeQueryId = document.getElementById('activeQueryId').value;
		var queryType = $('.' + activeQueryId).attr('data-querytype');
		if (!stringHasValue(queryType)) {
			var checkdata= activeQueryId.substring(0, 5);
			if(checkdata=="VCQD_"){
				queryType="D";	
			}else{
				queryType="M";
			}
		}

		var cndGroup = document.getElementById('txtGroupCnd').value;

		var duplicateSuppression = $('#duplicateSuppression').prop('checked');
		if (duplicateSuppression == true || duplicateSuppression == "true") {
			document.getElementById('duplicateSuppression').value = "Y";
		} else {
			document.getElementById('duplicateSuppression').value = "N";
		}

		var highLighted = document.getElementById('highLighted').value;
		var reportType = $('#panelSeq' + highLighted).attr('data-type');

		
		var finalOverallGridXml = "";
		if($("#lightcontentQuery #htxtFinalOverallGridXml").length){
			finalOverallGridXml = $("#lightcontentQuery #htxtFinalOverallGridXml").val();
			finalOverallGridXml = finalOverallGridXml.replace(/#/g, "@HASH@");
		}
		if("G"==reportType){
			if(isDomChanged){
				$.msgBox({
					title: alertVcReportDesign,
					content: youHaveMadeChangesToTheTreePleaseSetPropertiesForTheNewStructure,
					type: "error"
				});
				return false;
			}else if(!stringHasValue(finalOverallGridXml)){
				$.msgBox({
					title: alertVcReportDesign,
					content: pleaseSetPropertiesForTheGridStructureByClickingOnPreview,
				});
				return false;
			}
		}
			
		var fingenXML = "";
		if ($('#cndSelectCndFmt > div').length > 0) {
			fingenXML = "<Conditions><" + cndGroup + ">";
			$("#cndSelectCndFmt > div").each(function () {
				var divId = $(this).attr('id');
				var divSet = $(this).attr('data-set');
				if (stringHasValue(divSet) && divSet == "cnd") {
					fingenXML = fingenXML + $('#' + divId).html();
				}
			});
			fingenXML = fingenXML + "</" + cndGroup + "></Conditions>";
		}
		document.getElementById('fingenXML').value = fingenXML;

		fnApplyType();
		fnChartApply();

		if (ajx_req1) {
			ajx_req1.abort();
		}
		var exists = document.getElementById('txtExistingRec').value;
		var existSubReportId = document.getElementById('txtPanelReportQueryID').value;
		var chartXml = document.getElementById('htxtChartXml').value;

		var reportTitle = "";
		var reportType = "";
		var reportHeight = "";
		var reportWidth = "";
		var reportTop = "";
		var reportLeft = "";
		arr = [];
		var kr=0;
		$(".grid-stack-item").each(function () {
		 kr++;
		});
		
		var reportPageXMLContent = "<Container>";
		var panSeq = 1;
		$(".grid-stack-item").each(function () {
			if (stringHasValue($(this).find(".ctn a").attr('data-subreportid')) || $(this).find('.ctn > a').attr('id') == "panelSeq"+highLighted) {
				reportPageXMLContent = reportPageXMLContent + "<reportContent>";
				reportPageXMLContent = reportPageXMLContent + "<style>height:" + $(this).attr('data-gs-height') + ";left:" + $(this).attr('data-gs-y') + ";top:" + $(this).attr('data-gs-x') + ";width:" + $(this).attr('data-gs-width') + ";</style>";
				reportPageXMLContent = reportPageXMLContent + "<type>" + $(this).find(".ctn a").attr('data-type') + "</type>";
				reportPageXMLContent = reportPageXMLContent + "<tab>" + $(this).find(".ctn a").attr('data-tabid') + "</tab>";
				if($(this).find('.ctn > a').attr('id') == "panelSeq"+highLighted){
					reportPageXMLContent = reportPageXMLContent + "<text>" + panelTitle + "</text>";
				}else{
					reportPageXMLContent = reportPageXMLContent + "<text>" + $(this).find(".headLeft .head span").text() + "</text>";
				}
				reportPageXMLContent = reportPageXMLContent + "<queryId>" + $(this).find(".ctn a").attr('data-queryid') + "</queryId>";
				if (stringHasValue($(this).find(".ctn a").attr('data-subreportid'))) {
					reportPageXMLContent = reportPageXMLContent + "<subReportId>" + $(this).find(".ctn a").attr('data-subreportid') + "</subReportId>";
				} else {
					reportPageXMLContent = reportPageXMLContent + "<subReportId></subReportId>";
				}
				reportPageXMLContent = reportPageXMLContent + "<titleOption>" + $(this).find(".panelTitleCheck").is(':checked') + "</titleOption>";
				reportPageXMLContent = reportPageXMLContent + "<borderOption>" + $(this).find(".panelBorderCheck").is(':checked') + "</borderOption>";
				
				var mainStyle =$(this).find('.panelTheme').attr('style');
				var extVal =getRegex("background-color:",mainStyle);
				 color="006599";
				if (stringHasValue(extVal)) {
					extVal=extVal.trim();
					var color ="";
					if(extVal.indexOf("#")!="-1"){
						color = extVal;	
					}else{
						color =rgb2hex(extVal);
					}
				}
				color=color.replace("#","")
				reportPageXMLContent = reportPageXMLContent + "<titleColor>" + color + "</titleColor>";
				reportPageXMLContent = reportPageXMLContent + "</reportContent>";
			}
			panSeq = panSeq + 1;
		});
		reportPageXMLContent = reportPageXMLContent + "</Container>";
		var reportType = $('#panelSeq' + highLighted).attr('data-type');

		var tabId = $('#panelSeq' + highLighted).attr('data-tabid');
		var subReportId = $('#panelSeq' + highLighted).attr('data-subreportid');
		var actStatus = $('#txtReportStat').attr('data-actstatus');
		var queryString = '';
		queryString = queryString + 'htxtCndoffset=' + htxtCndoffset;
		queryString = queryString + '&htxtColoffset=' + htxtColoffset;
		queryString = queryString + '&htxtListoffset=' + htxtListoffset;
		queryString = queryString + '&htxtSortTypeoffset=' + htxtSortTypeoffset;
		queryString = queryString + '&htxtGrandoffset=' + htxtGrandoffset;
		queryString = queryString + '&htxtSubHeaderoffset=' + htxtSubHeaderoffset;
		queryString = queryString + '&htxtSubTotaloffset=' + htxtSubTotaloffset;
		queryString = queryString + '&queryId=' + activeQueryId;
		queryString = queryString + '&queryType=' + queryType;
		queryString = queryString + '&cndFmt=' + cndGroup;
		queryString = queryString + '&reportType=' + reportType;
		queryString = queryString + '&exists=' + exists;
		queryString = queryString + '&existSubReportId=' + existSubReportId;
		queryString = queryString + '&panelTitle=' + panelTitle;
		queryString = queryString + '&chartXml=' + chartXml;
		queryString = queryString + '&subReportId=' + subReportId;
		queryString = queryString + '&finalOverallGridXml=' + finalOverallGridXml;
		queryString = queryString + '&vrdStatus=' + actStatus;
		queryString = queryString + '&singletonXml=' + singletonXml;
		queryString = queryString + '&reportPageXMLContent=' + reportPageXMLContent;
	  

		if (stringHasValue(tabId)) {
			queryString = queryString + '&tabId=' + tabId;
		} else {
			var tab = 0;
			var gridLength = $(".grid-stack-item").length;
			for (var k = 0; k < gridLength; k++) {
				var tabVal = $(".grid-stack-item:eq(" + k + ")").find('.ctn a').data('tabid');
				if (stringHasValue(tabVal)) {
					if (tabVal > tab) {
						tab = tabVal;
					} else {
						tab = tab;
					}
				}
			}
			tab = tab + 1;
			queryString = queryString + '&tabId=' + tab;
		}

		var panelForm = $("#panelForm").serialize();
		/* Needed to run in web servers that strictly follow RFC 7230 and RFC 3986 standards */
		var urlEncoded = encodeURI('modifyPanelVcReportDesign.html?' + queryString);
		fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1 = $.ajax({
			url: urlEncoded,
			type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
			data: panelForm,
			async: true,
			beforeSend: function () {
				showProgressBar();
			}, complete: function () {
				hideProgressBar();
			}, success: function (output) {
				if (output != "" && output != "0") {
					var el = document.createElement('div');
					el.innerHTML = output;
					var severityCheck = $(el).find('#txtSeverityCheck').val();
					var SeverityDescCheck = $(el).find('#txtSeverityDescCheck').val();
					var subReportId = $(el).find('#htxtSubReportId').val();
					var subReportPreview = $(el).find('#htxtSubReportPreview').val();
					if (severityCheck == "S") {
						fnChackAndUpdateStatus();
						$.msgBox({
							title: vcReportDesignSubReport,
							content: SeverityDescCheck,
							type: "success",
							afterClose: function () {
								var highLighted = document.getElementById('highLighted').value;
								$('#panelSeq' + highLighted).attr('data-queryid', activeQueryId);
								$('#panelSeq' + highLighted).attr('data-subreportid', subReportId);
								$('#panelSeq' + highLighted).attr('data-preview', subReportPreview);
								$('#txtpanelReportType').val($('#txtpanelReportType').val() + "," + $('#panelSeq' + highLighted).attr('data-type'));
								$('#txtPanelReportQueryID').val($('#txtPanelReportQueryID').val() + "," + tab + "@-@" + $('#panelSeq' + highLighted).attr('data-queryid'));
								$('#txtExistingRec').val("true");
								fnBuildPrevPanel(highLighted);
								fnPanelPreview();
								var exactSeq = 0;
								if (highLighted != "0") {
									exactSeq = highLighted - 1;
								}
								$('.grid-stack-item:eq(' + exactSeq + ') .grid-stack-item-content .head span').text(panelTitle);
								//$('.grid-stack-item:eq(' + exactSeq + ') .grid-stack-item-content .ctn a').text('List Report');
								$('.grid-stack-item:eq(' + exactSeq + ') .grid-stack-item-content .ctn a').attr('data-tabid', tab);

								lightcloseQuery();
								lightclosePanelInfo();
							}
						});
					} else {
						showAlert(vcReportDesignSubReport, SeverityDescCheck, msgErrorCode, '');
						return false;
					}
				} else {
					showAlert(vcReportDesignSubReport, msgErrorCode, msgErrorCode, '');
					return false;
				}
			}
		});
	 }
}
/*************** Added on 07-Feb-2019 for multiple column select (starts) ****************/
function fnMultiSelect(obj) {
    var objId = $(obj).attr('id');
    $('tbody > tr#' + objId).css('background-color', 'rgb(41, 171, 225)');
    $('tbody > tr#' + objId).attr('data-name', 'selected');
}

function fnMultiUnSelect(obj) {
    var objId = $(obj).attr('id');
    $('tbody > tr#' + objId).removeAttr('style');
	$('tbody > tr#' + objId).attr('data-name', '');
}

function fnSelect(obj) {
    /*var objId = $(obj).attr('id');
    var dataname = $('tbody > tr#' + objId).attr('data-name');
    if (dataname == "selected") {
        $('tbody > tr#' + objId).removeAttr('style');
        $('tbody > tr#' + objId).attr('data-name', '');
    } else {
        $('tbody > tr#' + objId).css('background-color', 'rgb(41, 171, 225)');
        $('tbody > tr#' + objId).attr('data-name', 'selected');
    }*/
    if(document.getElementById('multi_select_checkbox').checked){
	    var objId = $(obj).attr('id');
	    var spi = objId.split("dynamic");
	    var dataname = $('tbody > tr#' + objId).attr('data-name');
	    if (dataname == "selected") {
			var array_selected=[];
			var queryDivCon_length = $('#queryDivCon > tr').length;
			var for_multiselect=document.getElementsByClassName('for_multiselect');
			for (var k = 0; k < queryDivCon_length; k++) {
				if(for_multiselect[k].getAttribute('data-name') == 'selected'){
					array_selected.push(k);
				}
			}
			if(spi[1] == array_selected[0] && array_selected.length==1){
				fnMultiUnSelect(for_multiselect[spi[1]]);
			}
			if(array_selected.length >1){
				for (var k =array_selected[0]+1; k<=array_selected[array_selected.length -1]; k++) {
					if(spi[1] < array_selected[1]){
						if(spi[1] == array_selected[0]){
							if(k==spi[1]){
								fnMultiSelect(for_multiselect[spi[1]]);
							}
							else{
								fnMultiUnSelect(for_multiselect[k]);
							}
						}
						else{
							fnMultiSelect(for_multiselect[k]);
						}
					}
					else{
						var temp=array_selected[1]-array_selected[0];
						if(spi[1] == array_selected[1] && array_selected.length==2 && temp ==1){
							fnMultiUnSelect(for_multiselect[spi[1]]);
						}else{
							if(k<=spi[1]){
								fnMultiSelect(for_multiselect[k]);
							}
							else{
								fnMultiUnSelect(for_multiselect[k]);
							}
						}
					}
				}
			}

	    } else {
	        $('tbody > tr#' + objId).css('background-color', 'rgb(41, 171, 225)');
	        $('tbody > tr#' + objId).attr('data-name', 'selected');
			var array_selected=[];
			var queryDivCon_length = $('#queryDivCon > tr').length;
			var for_multiselect=document.getElementsByClassName('for_multiselect');
			for (var k = 0; k < queryDivCon_length; k++) {
				if(for_multiselect[k].getAttribute('data-name') == 'selected'){
					array_selected.push(k);
				}
			}
			if(array_selected.length >1){
				for (var k =array_selected[0]+1; k<=array_selected[array_selected.length -1]; k++) {
					if(spi[1] < array_selected[1]){
						fnMultiSelect(for_multiselect[k]);
					}
					else{
						if(k<=spi[1]){
							fnMultiSelect(for_multiselect[k]);
						}
						else{
							fnMultiUnSelect(for_multiselect[k]);
						}
					}
				}
			}	
	    }
	 }
	else{
	    var objId = $(obj).attr('id');
	    var dataname = $('tbody > tr#' + objId).attr('data-name');
	    if (dataname == "selected") {
	        $('tbody > tr#' + objId).removeAttr('style');
	        $('tbody > tr#' + objId).attr('data-name', '');
	    } else {
	        $('tbody > tr#' + objId).css('background-color', 'rgb(41, 171, 225)');
	        $('tbody > tr#' + objId).attr('data-name', 'selected');
	    }
	}
}

/*************** Added on 07-Feb-2019 for multiple column select (starts) ****************/

function lightclosePanelInfo() {
    document.getElementById('txtPanelName').value = "";
    document.getElementById('txtPanelCndGrp').value = "";
    if ($('.slidingDivQuery > #commonOverlay')) {
        $('.slidingDivQuery > #commonOverlay').remove();
    }
    $('#lightcontentPanelInfo, #fadecontentPanelInfo').fadeOut('fast');
    return false;
}
function lightcloseQuery() {
    document.getElementById('lightcontentQuery').style.display = 'none';
    //if($(".vcHeadIconsPanel.reptType").attr("data-reportType")=="C"){
    $(".nonChart_t, .nonChart, #lightcontentQuery .midCol.Column").hide();
    $(".chartSec").hide();
    $(".gridSec").hide();
    $(".singletonSec").hide();
    //}
    $('body > #commonOverlay').remove();
    $('.breadcrumb > .divCon').next().remove();
    if ($('.liChange').length > 0) {
        $('.liChange').remove();
    }
    $('.breadcrumb').append('<li>Dashboard</li>');
    $('#VcHeadLeft .heading').html('<h3>Dashboard</h3>');
    document.getElementById('highLighted').value = "";
}
var dimensionsArray = ["Dimension1", "Dimension2", "Dimension3", "Dimension4", "Dimension5", "Dimension6", "Dimension7", "Dimension8", "Dimension9", "Dimension10"];
var measuresArray = ["Measure1", "Measure2", "Measure3", "Measure4", "Measure5", "Measure6", "Measure7", "Measure8", "Measure9", "Measure10"];
var selVal = "Sum";
var strDelimiter = "$@!";
var strComma = ",";
var uniqueDimensionsArr = [];
function openFunctions(evt, cityName) {

	if(cityName == "subTotDiv" &&  $('#ListingDivCon tr').length =='0'){
	    var highLighted = document.getElementById('highLighted').value;
	    var htxtListoffset = $('#ListingDivCon > tr').length;
	    var reportType = $('#panelSeq' + highLighted).attr('data-type');
	    if (reportType=="L" && htxtListoffset == "0") {
	        $.msgBox({
	            title: "Listing",
	            content: chooseColumnsForListing,
	            type: msgErrorCode,
	            afterClose: function () {
	                document.getElementById("Listing").click();
	            }
	        });
	        return false;
	    }
	}
	if(cityName == "GrandDiv" &&  $('#ListingDivCon tr').length =='0'){
	    var highLighted = document.getElementById('highLighted').value;
	    var htxtListoffset = $('#ListingDivCon > tr').length;
	    var reportType = $('#panelSeq' + highLighted).attr('data-type');
	    if (reportType=="L" && htxtListoffset == "0") {
	        $.msgBox({
	            title: "Listing",
	            content: chooseColumnsForListing,
	            type: msgErrorCode,
	            afterClose: function () {
	                document.getElementById("Listing").click();
	            }
	        });
	        return false;
	    }
	}
    if (cityName == "CFrmtMapDiv" && $('select#lstCndFmt option').length > 1) {
        var config = {
            '.chosen-select': {},
            '.chosen-select-deselect': { allow_single_deselect: true },
            '.chosen-select-no-single': { disable_search_threshold: 10 },
            '.chosen-select-no-results': { no_results_text: 'Oops, nothing found!' },
            '.chosen-select-width': { width: "95%" }
        }
        $("#CFrmtMapDivCon tr").each(function (i) {
            var $options = $("#lstCndFmt > option").clone();
            var mapVal = $("#lstColCndMap" + i).val();
            $("#lstColCndMap" + i).find('option').not(':first').remove();
            $("#lstColCndMap" + i).find('option:first').remove();
            $("#lstColCndMap" + i).append($options);
            for (var selector in config) {
                $("#lstColCndMap" + i).chosen(config[selector]);
            }
            $("#lstColCndMap" + i).trigger("liszt:updated");
            if (mapVal != "-1") {
                $("#lstColCndMap" + i).val(mapVal);
                $("#lstColCndMap" + i).trigger("liszt:updated");
            }
        });
    } else if (cityName == "CFrmtMapDiv") {
        showAlert("Cnd Map", "Create condition formatting set to map conditions based on column", msgErrorCode, '');
        return false;
    }

    var i, tabcontent, tablinks;
    tabcontent = document.getElementsByClassName("tabcontent");
    for (i = 0; i < tabcontent.length; i++) {
        tabcontent[i].style.display = "none";
    }
    tablinks = document.getElementsByClassName("tablinks");
    for (i = 0; i < tablinks.length; i++) {
        tablinks[i].className = tablinks[i].className.replace(" active", "");
    }
    document.getElementById(cityName).style.display = "block";
    evt.currentTarget.className += " active";

    if ($("#subTotDiv").is(":visible")) {

        $("#panelForm .midCol1.Column, #panelForm .midCol.Column").hide();
        $("#panelForm .midCol2.Column").css({ "width": "100%", "padding-right": "10px" });
        var labelName = "";
        var labelType = "";
        $("#contentSection").height($("#subTotDiv").outerHeight() - 10);
        var contentSectionHgt = $("#contentSection").outerHeight();
        $("#dimensionsSection, #measuresSection").height(contentSectionHgt - 21);
        $(".gettingCurlabel").on("mousedown", "li a", function () {
            labelName = $(this).text();
            if ($(this).parent().find("select.measuresTypeSelect option:selected").val() != -1) {
                selVal = $(this).parent().find("select.measuresTypeSelect option:selected").text();
            } else {
                selVal = "Sum";
            }
            labelType = $(this).parents("ul").attr("data-type");
        });
        $("html").on("dragover", function (event) {
            event.preventDefault();
            event.stopPropagation();
        });

        $("html").on("dragleave", function (event) {
            event.preventDefault();
            event.stopPropagation();
        });

        var existingDimensions = [];
        var existingMeasures = [];
        var existingDimensions2 = [];
        var fMeasuresVal = [];
        $("#contentSection").on("drop", function (event) {
            event.preventDefault();
            event.stopPropagation();
            var tarElem = event.target;
            existingDimensions = [];
            existingDimensions2 = [];
            existingMeasures = [];
            fMeasuresVal = [];
            uniqueDimensionsArr = [];
            $(".dimensionsOnly").find("li").each(function (i) {
                var thisVal = $(this).find(".mdName").text();
                existingDimensions.push(thisVal);
            });
            $(".dimensionsOnly-2").find("li").each(function (i) {
                var thisVal = $(this).find(".mdName").text();
                existingDimensions2.push(thisVal);
            });
            $(".measuresOnly").find("li").each(function (i) {
                var thisVal = $(this).find(".mdName").text();
                existingMeasures.push(thisVal);
            });
            $(".finalMeasures span.measu").each(function () {
                if ($(this).text() != "") {
                    fMeasuresVal.push($(this).text());
                }
            });
            var isUnique = 0;
            if ($(tarElem).parents('.dimensionsOnly').hasClass("uniqueDimensions") == true) {
                $("#selSubTotal option").each(function () {
                    var thisVal = $(this).attr("data-maindimensions");
                    if (labelName == thisVal) {
                        isUnique = 1;
                    }
                });
            }
            if (labelType == "measures") {
                if ($('.dimensionsOnlyUl-2 li').length) {
                    $('.dimensionsOnlyUl-2').css('display', 'inline-block');
                }
                var currMeasure = labelName + strDelimiter;
                /*****validation for measures -should not be draggable if the measure is not selected in listing********/
                var mArray=[]; 
                $("#ListingDivCon tr").each(function () {
                	if( $(this).find("td:eq(3)>img").attr('data-colType')=="M"){
                		mArray.push($(this).find("td:eq(0)>input").val());
        			}
                });
                if ($(tarElem).parents('.measuresOnly').length) { // || $(tarElem).hasClass('measuresOnlyUl')==true || 	$(tarElem).hasClass('measuresOnly')==true
                	/*if(mArray.indexOf(labelName)=="-1"){
                		$.msgBox({
                            title: "Listing column",
                            content: "Column not listed in listing",
                            type: msgErrorCode
                        });
                		return false;
                	}*/
                 /******validation for measures -should not be draggable if the measure is not selected in listing*******/	
					if (($.inArray(labelName, existingMeasures)) == "-1") {
							$(tarElem).parent().find(".measuresOnlyUl").append("<li class='mdLabels'><span class='mdName' data-seltype='" + selVal + "'>" + labelName + "</span><span class='removeMeasures'>X</span></li>");
						 if (($.inArray(currMeasure, fMeasuresVal)) == "-1") {  
							$(".finalMeasures").append("<div class='measuresRow'><span class='measu'>" + currMeasure + "</span><span class='selVal'>" + selVal + "</span></div>");
						} else {
							$(".finalMeasures").find(".measu:contains('" + currMeasure + "')").next("span.selVal").text(selVal)
						}
					}/*else {
							$.msgBox({
								title: "Existing property",
								content: "Property already exists",
								type: msgErrorCode
							});
							return false;
					}*/

                }
                if ($(tarElem).parent('li.mdLabels').length) {
                    if ($.inArray(labelName, existingMeasures) == -1) {
                        $(tarElem).parents("ul").append("<li class='mdLabels'><span class='mdName' data-seltype='" + selVal + "'>" + labelName + "</span><span class='removeMeasures'>X</span></li>");
                    }
                }
                if ($(tarElem).hasClass('measuresOnlyUl') == true) {
                    if ($.inArray(labelName, existingMeasures) == -1) {
                        $(tarElem).find(".measuresOnlyUl").append("<li class='mdLabels'><span class='mdName' data-seltype='" + selVal + "'>" + labelName + "</span><span class='removeMeasures'>X</span></li>");
                    }
                }
                if ($(tarElem).hasClass('mdLabels') == true) {
                    if ($.inArray(labelName, existingMeasures) == -1) {
                        $(tarElem).parent("ul").append("<li class='mdLabels'><span class='mdName' data-seltype='" + selVal + "'>" + labelName + "</span><span class='removeMeasures'>X</span></li>");
                    }
                }
            }
            if (labelType == "dimensions") {
                if ($('.dimensionsOnlyUl-2 li').length) {
                    $('.dimensionsOnlyUl-2').css('display', 'inline-block');
                }
                if ($(tarElem).parents(".dimensionsOnly").length && $(tarElem).parents(".dimensionsOnly").find(".dimensionsOnlyUl>li").length <= 0) {
                    if ($(tarElem).parents('.dimensionsOnly').length) {
                        if ($.inArray(labelName, existingDimensions) == -1 && $.inArray(labelName, existingDimensions2) == -1 && isUnique == 0) {
                            $(tarElem).parent().find(".dimensionsOnlyUl").append("<li class='mdLabels'><span class='mdName' data-seltype='" + selVal + "'>" + labelName + "</span><span class='removeMeasures'>X</span></li>");
                            $(".dimensionsOnly-2").find(".dimensionsOnlyUl-2").append("<li class='mdLabels-2'><span class='mdName' data-seltype='" + selVal + "'>" + labelName + "</span><span class='removeMeasures'>X</span></li>");
                        } else {
                            //$(tarElem).parent().find(".dimensionsOnlyUl").append("<li class='mdLabels'><span class='mdName' data-seltype='"+selVal+"'>"+labelName+"</span><span class='removeMeasures'>X</span></li>");
                            $.msgBox({
                                title: "Existing property",
                                content: "Dimension already used in other level",
                                type: msgErrorCode
                            });
                        }
                    }
                }
                if ($(tarElem).parents('.dimensionsOnly-2').length) {
                    if ($.inArray(labelName, existingDimensions2) == -1) {
                        $(tarElem).parents(".dimensionsOnly-2").find(".dimensionsOnlyUl-2").append("<li class='mdLabels-2'><span class='mdName' data-seltype='" + selVal + "'>" + labelName + "</span><span class='removeMeasures'>X</span></li>");
                    } /*else {
                        showAlert("Existing property", "Property already exists", msgErrorCode, '');
                        return false;
                    }*/
                }
            }
        });

        $(".sortable").sortable();
        $("#contentSection").on("click", ".removeMeasures", function () {
            var that = $(this);
            checkMainDimensionArr = [];
            if ($(this).parent().hasClass("mdLabels-2") == true) {
                var getLabelValue = $(this).prev().text();
                $("#selSubTotal option").each(function () {
                    checkMainDimensionArr.push($(this).attr("data-maindimensions"));
                });
                var numOccurences = $.grep(checkMainDimensionArr, function (elem) {
                    return elem === getLabelValue;
                }).length;
                if (numOccurences >= 1) {
                    $.msgBox({
                        title: "<message:message code='confirm' javaScriptEscape='true' />",
                        content: "Dimension already used in " + numOccurences + " levels. Do you want to remove from other levels too?",
                        type: "confirm",
                        buttons: [{ value: confirmYes }, { value: confirmNo }],
                        success: function (result) {
                            if (result == confirmYes) {
                                that.parent("li").remove();
                                fnToggleBtns();
                                $("#selSubTotal option[data-maindimensions='" + getLabelValue + "']").remove();
                                $("#selSubTotal option:eq(1)").prop('selected', true);
                                $("#selSubTotal").trigger("change");
                            } else {
                            }
                            if ($("#selSubTotal option").length < 2) {
                                $(".addSubTotal").hide();
                            } else {
                                $(".addSubTotal").show();
                            }
                        }
                    });
                    return;

                }
                else {
                    that.parent("li").remove();
                    $("#selSubTotal option[data-maindimensions='" + getLabelValue + "']").remove();
                    $("#selSubTotal option:eq(1)").prop('selected', true);
                    $("#selSubTotal").trigger("change");
                    if ($("#selSubTotal option").length < 2) {
                        $(".addSubTotal").hide();
                    } else {
                        $(".addSubTotal").show();
                    }
                    fnToggleBtns();
                }
            } else if ($(this).parents().hasClass("measuresOnlyUl") == true) {
                var thisMeasure = $(this).prev().text();
                $(this).parent().remove()
                $(".finalMeasures").find(".measu:contains('" + thisMeasure + strDelimiter + "')").parent().remove();//.next("span.selVal").text(selVal);
                fnToggleBtns();
            }
            else {
                that.parent("li").remove();
                fnToggleBtns();
            }
        });
        $("#contentSection").on("mouseenter", ".mdLabels, .mdLabels-2", function () {
            $(this).find(".removeMeasures").css({ "visibility": "visible" });
        });
        $("#contentSection").on("mouseleave", ".mdLabels, .mdLabels-2", function () {
            $(this).find(".removeMeasures").css({ "visibility": "hidden" });
        });
        var config = {
            '.chosen-select': {},
            '.chosen-select-deselect': { allow_single_deselect: true },
            '.chosen-select-no-single': { disable_search_threshold: 10 },
            '.chosen-select-no-results': { no_results_text: 'Oops, nothing found!' },
            '.chosen-select-width': { width: "95%" }
        }
        for (var selector in config) {
            //$('#selSubTotal').chosen(config[selector]);
            $('.measuresTypeSelect').chosen(config[selector]);
        }

        var length = $('#selSubTotal > option').length;
        if (length > 1) {
            if ($('#selSubTotal_chosen').length > 0) {
                $('#selSubTotal_chosen').css('display', 'inline-block');
                $('#selSubTotal').trigger("liszt:updated");
            }
        }

    } else {
        $("#panelForm .midCol1.Column, #panelForm .midCol.Column").fadeIn("fast");
        fnPopVCDrag();
    }
}
function openTable(evt, cityName) {
    var i, tabcontent, tablinks;
    tabcontent = document.getElementsByClassName("tabContentTable");
    for (i = 0; i < tabcontent.length; i++) {
        tabcontent[i].style.display = "none";
    }
    tablinks = document.getElementsByClassName("tablinksTable");
    for (i = 0; i < tablinks.length; i++) {
        tablinks[i].className = tablinks[i].className.replace(" active", "");
    }
    document.getElementById(cityName).style.display = "block";
    evt.currentTarget.className += " active";
    /*$("#chartDiv").show();
    $("#ListingDiv").hide();*/
}

function tabPreview(){
	if(!isDomChanged){
		var gridXml = $("#lightcontentQuery #htxtFinalOverallGridXml").val();
		var gridDataBXml = $("#lightcontentQuery #htxtFinalOverallGridXml").val();
		if (stringHasValue(gridXml)) {
			var groupCount = (gridXml.match(/<Group/g) || []).length;
			var groupBaseColCount = (gridXml.match(/<Basecol><\/Basecol><\/Group/g) || []).length;
			for(var idx=1;idx<=groupBaseColCount;idx++){
				var matchGroupXmlPattern = new RegExp("<Group"+idx+">(.*?)</Group"+idx+">","g");
				var matchGroupXml = matchGroupXmlPattern.exec(gridXml);
			      if(matchGroupXml!=null){
			    	var hiddenTblXml = matchGroupXml[1];
			    	  gridDataBXml =gridDataBXml.replace("<Group"+idx+">"+hiddenTblXml+"</Group"+idx+">","");
			    	hiddenTblXml = hiddenTblXml.replace(/@HASH@/g, "#");
		    		if(!$("#lightcontentQuery #htxtbaseColTr"+idx+"Prop").length){
						$("#lightcontentQuery").append("<input type='hidden' class='gridGroup' id='htxtbaseColTr"+idx+"Prop' value=''>");
						$("#htxtbaseColTr"+idx+"Prop").val(hiddenTblXml);
			    	}else{
		    			$("#lightcontentQuery #htxtbaseColTr"+idx+"Prop").val(hiddenTblXml);	
		    		}
			      }
			}
			var groupDataColCount = groupCount-groupBaseColCount;
			for(var idx=1;idx<=groupDataColCount;idx++){
				var matchGroupXmlPattern = new RegExp("<Group"+idx+">(.*?)</Group"+idx+">","g");
				var matchGroupXml = matchGroupXmlPattern.exec(gridDataBXml);
			      if(matchGroupXml!=null){
			    	var hiddenTblXml = matchGroupXml[1];
			    	hiddenTblXml = hiddenTblXml.replace(/@HASH@/g, "#");
			    		if(!$("#lightcontentQuery #htxtcaptionTempTable"+idx+"Prop").length){
							$("#lightcontentQuery").append("<input type='hidden' class='gridGroup' id='htxtcaptionTempTable"+idx+"Prop' value=''>");
							$("#htxtcaptionTempTable"+idx+"Prop").val(hiddenTblXml);
				    	}else{
			    			$("#lightcontentQuery #htxtcaptionTempTable"+idx+"Prop").val(hiddenTblXml);	
			    		}
			      }
			}
		}
	}
    dataColPreview();
    var prevTblHoldWidth = $(".prevTblHold").width();
    var dataPrevTableWidth = $("#dataPrevTable").width();
    var defaultMeasureVal = $("#measuresList option:selected").text();
    var arrLevel = [];
    var mainTblLength = $("#dropCapColUl .capParentLi>li").length;
    var totalTblArr = [];
    var tblObj = {};
    $("#dropCapColUl .capParentLi>li").each(function (i) {
        if (i == 0) {
            $(this).find("ul").each(function (j) {
            });
        }
    });
    var commStr = "";
    var finalCommStrArr = [];
    var expandIcon = '<i class="fa fa-plus-square gridTreeExpand" id="gridTreeExpand" aria-hidden="true"></i>';
    var collapseIcon = '<i class="fa fa-minus-square gridTreeCollapse" id="gridTreeCollapse" aria-hidden="true"></i>';
    $("#dropCapColUl .capParentLi>li").each(function (i) {
        $(this).find(".lastChild").each(function (j) {
            if ($(this).attr("data-colType") == "DI") {
                $(this).removeClass("lastChild");
                if(!$(this).children(".gridTreeExpand").length){
                	$(this).children("span").before(expandIcon);
                }
                if(!$(this).children(".gridTreeCollapse").length){
                    $(this).children("span").before(collapseIcon);	
                }
                $(".capChildLi1 ul").slideUp("500");
                $(this).children("ul").append("<li class='capChildLi1 lastChild defMeasure' data-colType='ME'><span>" + defaultMeasureVal + "</span><a href='javascript:;' class='removeLi'><i class='fa fa-times'></i></a><ul></ul></li>");
                $(this).children(".gridTreeExpand").show();
            }
        });
        if ($(this).hasClass("lastChild") && $(this).attr("data-colType") == "DI") {
            $(this).removeClass("lastChild");
            if(!$(this).children(".gridTreeExpand").length){
            	$(this).children("span").before(expandIcon);
            }
            if(!$(this).children(".gridTreeCollapse").length){
                $(this).children("span").before(collapseIcon);	
            }
            $(".capChildLi1 ul").slideUp("500");
            $(this).children("ul").append("<li class='capChildLi1 lastChild' data-colType='ME'><span>" + defaultMeasureVal + "</span><a href='javascript:;' class='removeLi'><i class='fa fa-times'></i></a><ul></ul></li>");
            $(this).children(".gridTreeExpand").show();
        }
    });
    $("#dropCapColUl .capParentLi>li").each(function (i) {
        if ($(this).children("ul").children("li").length) {
            $(this).find(".lastChild").each(function (j) {
                commStr = "";
                $(this).parent().children("li[data-coltype=ME]").each(function () {
                    if ($(this).hasClass("lastChild") == true) {
                        commStr += $(this).children().text() + "|";
                    }
                });
                fnGetParentElement(this, $(this).children("span").text());
                finalCommStrArr.push(commStr);
            });
        } else {
            finalCommStrArr.push($(this).children('span').text().trim());
        }
    });
    /*forming unique array from [finalCommStrArr]*/
    var initTableIdArr = finalCommStrArr.filter(function (item, i, ar) { return ar.indexOf(item) === i; });
    for (var i = 0; i < initTableIdArr.length; i++) {
        var currArr = initTableIdArr[i].split(",");
        var currentRowCount = currArr.length;
        if (maxRowCount < currentRowCount)
            maxRowCount = currentRowCount;
    }
    var captionFinalString = "";
    for (var i = 0; i < initTableIdArr.length; i++) {
        var tableStr = "<table class='captionTempTable' id='captionTempTable" + (i + 1) + "'><thead>";
        var tr = "";
        var td = "";
        var currArr = initTableIdArr[i].split(",");
        var currentRowCount = currArr.length;
        var measureColArr = currArr[0].split("|");
        var colSpanCount = (measureColArr.length) - 1;
        var rowSpan = (maxRowCount - currentRowCount) + 1;
        for (var j = ((currArr.length) - 1) ; j >= 0; j--) {
            if (currArr.length != 1) {
                if (j == 0) {
                    tr += "<tr>";
                    td = "";
                    for (var k = 0; k < colSpanCount; k++) {
                        td += "<td>" + measureColArr[k] + "</td>";
                    }
                    tr += td + "</tr>";
                } else if (j == 1) {
                    rowSpan = (maxRowCount - currentRowCount) + 1;
                    tr += "<tr><td colspan='" + colSpanCount + "' rowspan='" + rowSpan + "'>" + currArr[j] + "</td></tr>";
                    if (rowSpan > 1) {
                        while (rowSpan > 1) {
                            tr += "<tr></tr>";
                            rowSpan = rowSpan - 1;
                        }
                    }
                } else {
                    tr += "<tr><td colspan='" + colSpanCount + "'>" + currArr[j] + "</td></tr>";
                }
            }
        }
        if (currArr.length == 1) {
            tr += "<tr><td colspan='" + colSpanCount + "' rowspan='" + rowSpan + "'>" + currArr + "</td></tr>";
            if (rowSpan > 1) {
                while (rowSpan > 1) {
                    tr += "<tr></tr>";
                    rowSpan = rowSpan - 1;
                }
            }
        }
        tableStr += tr + "</thead><tbody></tbody></table>";
        captionFinalString += tableStr;

    }
    $("#prevTable .captionGridHld").html(captionFinalString);

    function fnGetParentElement(obj, thisText) {
        if ($(obj).parent().parent().hasClass("capChildLi1") == true) {
            commStr += ", " + $(obj).parent().parent().children("span").text().trim();
            fnGetParentElement($(obj).parent().parent(), $(obj).parent().parent().children("span").text().trim());
        } else {
            return;
        }
    }

    var prevTableWidth = "";
    if (prevTblHoldWidth > dataPrevTableWidth) {
        prevTableWidth = prevTblHoldWidth - dataPrevTableWidth;
        //$("#prevTable").width(prevTableWidth - 30);
    } else {
        $("#prevTable").css({ "max-width": "60%" });
        //$("#dataPrevTable").css({ "width": "35%" });
    }

    var emptyTrToBeAdded = $("#prevTable>table tr").length;
    var captionTblLastTrTdCount = $("#prevTable>table tr:last-child td").length;
    var dataColRows = "";
    
    //Append empty tr for base table
    var appendEmptyTr = "";
    for (i = 0; i < maxRowCount; i++) {
        appendEmptyTr += "<tr><td class='leftBorder' colspan='"+macTdCount+"'></td></tr>";
    }
    $("#dataColTbl tbody").prepend(appendEmptyTr);
    $(".leftBorder").each(function(i){
    	if(i>0){
    		$(this)	.remove();
    	}
    });
    var dataTblTrCount = $("#dataColTbl tr").length;
    $("#dataColTbl tbody tr:first-child td").attr("rowspan", maxRowCount);
    if (dataTblTrCount > maxRowCount) {
        dataColRows = dataTblTrCount - maxRowCount;
    } else {
        dataColRows = maxRowCount - dataTblTrCount;
    }
    //Append empty tr for Caption table (Transpose tables)
    var trStr = "";
    for (i = 0; i < dataColRows; i++) {
        trStr += '<tr class="emptyTrInTransposeTbl"><td></td></tr>';
    }
    $(".captionGridHld table").each(function () {
    	var colSpanForCaptionTd = $(this).find("thead tr:last-child td").length;
        $(this).find("tbody").append(trStr);
        $(this).find("tbody tr td").attr("colspan", colSpanForCaptionTd);
    });
    
    $("#dataColTbl").find("tr.emptyTr").each(function(indx, el) {
	   // As a side note, this === el.
	   //if (indx % 2 !== 0) { /* we are odd */ 
	   if(!$(this).find(".placeholderTextArea").length){
		   $(this).find("td:eq(0)").append('<div class="placeholderTextArea"><span class="emptyTrPlaceholderText"></span></div>'); //<input type="text">			   
	   }
	   //}
	});
    
    if ($("#dataColTbl tbody tr").length || $("#prevTable>table tr").length) {
        $(".prevTblHold .placeHolderText").hide();
    } else {
        $(".prevTblHold .placeHolderText").show();
    }
    //$("#gridPrevOverlay").fadeIn("500");
    /*$( ".prevTblHold" ).animate({
    	width:"96%",
    	height:"93%",
        top:"14px",
        padding:"15px"
      }, 500);*/
    setTimeout(function(){
    	var captionGridHldWidth = 0;
        $("#prevTable .captionGridHld table").each(function () {
            var thisWidth = parseInt($(this).width());
            captionGridHldWidth = captionGridHldWidth + thisWidth
        });
        $("#prevTable .captionGridHld").width(captionGridHldWidth+50);
        //$(".closeGridPrev").fadeIn("500");
    }, 600);
    $(".closeGridPrev").on("click", function(){
    	//$(".prevTblHold").css({"height":"0%", "width":"0%", "padding":"0", "border":"none"});
    	//$("#gridPrevOverlay").fadeOut("500"); //, .closeGridPrev
    	if($(".gridPropertiesPop").hasClass("toggleProp")==true){
    		$(".toggleGridProp").trigger("click");
    	}
    });
    var prevTblHoldWrapWidth = 0;
    $(".prevTblHold table").each(function(){
    	var thisWidth = $(this).width();
    	prevTblHoldWrapWidth += thisWidth;
    });
    //var dataPrevTableWidth = $("#dataPrevTable").width();
    $(".prevTblHoldWrap").width(prevTblHoldWrapWidth+115);
    //var placeholderLabelWidth = dataPrevTableWidth + prevTblHoldWrapWidth;
    $(".placeholderTextArea").width(prevTblHoldWrapWidth-6);
    
}
var macTdCount = "";;
function dataColPreview() {
    var tblTdCountArr = [];
    var tr = "<tr class='baseColTr'></tr>";
    var td = "";
    $("#dataColTbl tbody").html("");
    $(".parentLi").each(function (i) {
        var thisText = $(this).find(".dataColLevel").text().trim();
        if (thisText != "Drop to Create New Level") {
        	var baseColTrLen= $("#dataColTbl tbody").find('.baseColTr').length+1;
            var tr = "<tr class='baseColTr' id='baseColTr"+baseColTrLen+"'></tr>";
            $("#dataColTbl tbody").append(tr);
            td = "";
            //var lgth =$("#dataColTbl tbody").find('.baseColTr > td').length;
            $(this).find(".dataColName").each(function (j) {
                var thisDataColName = $(this).text().trim();
                td += "<td>" + thisDataColName + "</td>";
            });
            $("#dataColTbl tbody tr:last-child").append(td);
            $("#dataColTbl tbody tr:last-child").after("<tr class='emptyTr'><td>&nbsp;</td></tr>");
        }
    });
    //$("#dataColTbl tbody tr:last-child").remove();
    $("#dataColTbl tbody tr").each(function (i) {
        var thisTdCount = $(this).find("td").length;
        tblTdCountArr.push(thisTdCount);
    });
    macTdCount = Math.max.apply(Math, tblTdCountArr);
    $("#dataColTbl tbody tr").each(function (i) {
        var thisTdCount = $(this).find("td").length;
        var colspanVal = (macTdCount + 1) - thisTdCount;
        if (macTdCount > thisTdCount) {
            $(this).find("td:last-child").attr("colspan", colspanVal);
        }
    });
}
function getPanelXMlCOnversion(queryName, subReportId) {
    var highLighted = document.getElementById('highLighted').value;
    var existingRec = document.getElementById('txtExistingRec').value;
    if (existingRec == true || existingRec == "true") {
        $('.modPanel').fadeIn("fast");
        $('.cfmPanel').fadeOut("fast");
    } else {
        $('.cfmPanel').fadeIn("fast");
        $('.modPanel').fadeOut("fast");
    }
    var reportId = document.getElementById('txtreportId').value;
    var reportTitle = document.getElementById('txtReportTitle').value;
    var reportDesc = document.getElementById('txtReportDesc').value;
    var tabId = $('#panelSeq' + highLighted).attr('data-tabid');
    var type = $('#panelSeq' + highLighted).attr('data-type');

    var chartSelectOption = "";
    var saltToken = $("#txtCsrfPreventionSalt").val();
    var queryString = 'operation=Select';
    queryString=queryString+'csrfPreventionSalt='+saltToken;
    
    if (ajx_req1) {
        ajx_req1.abort();
    }
    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1 = $.ajax({
        url: 'addOrModifyColorPalette.html',
        type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
        data: queryString,
        async: false,
        beforeSend: function () {

        }, complete: function () {

        }, success: function (output) {
            if (output != "" && output != "0") {
                var el = document.createElement('div');
                el.innerHTML = output;
                chartSelectOption = $(el).find('#colorOption').html();
                //	 			$("#choosePalletColorSet").html(selectOption);
            }
        }
    });
    var actStatus = $('#txtReportStat').attr('data-actstatus');
    queryString = '';
    var saltToken = $("#txtCsrfPreventionSalt").val();
    queryString = queryString + 'queryId=' + queryName;
    queryString = queryString + '&reportId=' + reportId;
    queryString = queryString + '&reportTitle=' + reportTitle;
    queryString = queryString + '&reportDescription=' + reportDesc;
    queryString = queryString + '&subReportId=' + subReportId;
    queryString = queryString + '&vrdStatus=' + actStatus;
    queryString=queryString+'&csrfPreventionSalt='+saltToken;
    if (stringHasValue(tabId)) {
        queryString = queryString + '&tabId=' + tabId;
    } else {
        var tab = 0;
        var gridLength = $(".grid-stack-item").length;
        for (var k = 0; k < gridLength; k++) {
            var tabVal = $(".grid-stack-item:eq(" + k + ")").find('.ctn a').data('tabid');
            if (stringHasValue(tabVal)) {
                if (tabVal > tab) {
                    tab = tabVal;
                } else {
                    tab = tab;
                }
            }
        }
        tab = tab + 1;
        queryString = queryString + '&tabId=' + tab;
    }
    
    var currentColorPaletteValue = "";
    var isCustomColor = "";
    var isRadiantColor = "";
    if (ajx_req1) {
        ajx_req1.abort();
    }
    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1 = $.ajax({
        url: 'getPanelXMLVcReportDesign.html?' + queryString,
        type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
        beforeSend: function () {
            showProgressBar();
        }, complete: function () {
            $("#choosePalletColorSet").html(chartSelectOption);
            if (isCustomColor != "true") {
                $("#choosePalletColorSet option[value=" + currentColorPaletteValue + "]").prop("selected", true);
            } else {
                $("#choosePalletColorSet option[value=custom]").attr("data-isradiant", isRadiantColor);
                $("#choosePalletColorSet option[value=custom]").attr("data-colorset", currentColorPaletteValue);
                $("#choosePalletColorSet option[value=custom]").prop("selected", true);
            }
            if (stringHasValue(queryName)) {
            	var checkdata= queryName.substring(0, 5);
            	if(checkdata=="VCQD_"){
                    $('#defaultOpenQue').html(queryName+"_DQuery");
            	}else{
                    $('#defaultOpenQue').html(queryName+"_MQuery");
            	}
            }
            hideProgressBar();
        }, success: function (output) {
            if (output != "" && output != "0") {
                var el = document.createElement('div');
                el.innerHTML = output;
                var severityCheck = $(el).find('#txtSeverityCheck').val();
                var SeverityDescCheck = $(el).find('#txtSeverityDescCheck').val();
                currentColorPaletteValue = $(el).find('#htxtColorPalette').val();
                isCustomColor = $(el).find('#htxtIsCustomColor').val();
                isRadiantColor = $(el).find('#htxtIsRadiantColor').val();
                if (severityCheck == "S") {
                    var actionType = $(el).find('#txtActionType').val();

                    if (actionType == "Modify") {
                        $(el).find('#txtActionType').val(actionType);
                        $('#defPanelTitle').html($(el).find('#defPanelTitle').html());
                        $('#duplicateSup').html($(el).find('#duplicateSup').html());
                        $('#ListingDivCon').html($(el).find('#ListingDivCon').html());
                        $('#txtGroupCnd').val($(el).find('#txtGroupCnd').val());
                        $('#SubHeaderDivCon').html($(el).find('#SubHeaderDivCon').html());
                        $('#SubTitleDivCon').html($(el).find('#SubTitleDivCon').html());
                        $('#SortByDivCon').html($(el).find('#SortByDivCon').html());
                        $('#GrandDivCon').html($(el).find('#GrandDivCon').html());
                        var length = $(el).find('#selSubTotal > option').length;
                        if (length > 1) {
                            $('#cndSelect').html($(el).find('#cndSelect').html());
                            $('#selSubTotal').show();
                            $('#selSubTotal_chosen').show();
                            $('#selSubTotal').trigger("liszt:updated");
                            $('.dimensionsOnlyUl-2').html($(el).find('.dimensionsOnlyUl-2').html());
                        }
                        $('#CFrmtDiv').html($(el).find('#CFrmtDiv').html());
                        $('#CFrmtMapDivCon').html($(el).find('#CFrmtMapDivCon').html());
                        if ($('#cndSelectCndFmt div').length > 0) {
                            $('#lstCndFmt').css("display", "inline-block");
                            $('#lstCndFmt').trigger("liszt:updated");
                        }
                    }
                    addConditionalFormatting(0);
                    document.getElementById('txtCndFmtName0').value = 'Default';
                    $('#txtCndFmtName0').attr('readonly', 'readonly');
                    $('#CFrmtDivCon tr:last').find('td:last').html('');
                    $('#midColRt').css('display', 'block');

                    var cnt = $('#ListingDivCon tr').length;
                    var data = "";
                    for (var k = 0; k < cnt; k++) {
                        $("#ListingDivCon tr").each(function (i) {
                            var order = $(this).attr('data-order');
                            if (order == k) {
                                data = data + "<tr data-name='' id='remove" + order + "' data-order='" + order + "'>" + $(this).html() + "</tr>";
                            }
                        });
                    }
                    if (stringHasValue(data)) {
                        $('#ListingDivCon').html(data);
                        fnConfirmSelected();
                    }
                    $('#txtFilter').on("keyup", function () {
                        searchTable($(this).val());
                    });
                    if (type == "C") {
                    	$(".gridModify, #defaultOpenListing").hide();
                        $('.chartObj').html($(el).find('.chartObj').html());
                        $('.chartProp').html($(el).find('.chartProp').html());
                        var chartDivWd = $("#chartDiv").outerWidth();
                        var chartDivHgt = $("#chartDiv").outerHeight();
                        var cardLength = $(".card-body").length;
                        var headerHeight = $(".card-title:eq(0)").outerHeight();
                        var finalHeight = (chartDivHgt / cardLength) - (headerHeight + 10);
                        $(".chartObj").css({ "width": "48%" });
                        $(".chartProp").css({ "width": "50%" });
                        $(".card-body").outerHeight(finalHeight);
                        $(".chartProp").outerHeight(chartDivHgt - 20);
                        $("#chartList").chosen();
                        $("#chartList_chosen .chosen-results").css("width", "100%");
                        $("#chartList option").each(function () {
                            var cls = $(this).attr('class');
                            if (stringHasValue(cls)) {
                                $("." + cls).before().css('background', 'url(images/' + cls + '.png) 13px 4px no-repeat');
                            }
                        });
                        
                        fnChartObjectPrp();
                    }
                    if(type == "L"){
                    	$('.otherModify').show();
                    	$(".gridModify").hide();
                    }
                    if (type == "S") {
                    	$('.otherModify').show();
                         $("#queryDivCon tr").removeAttr('onclick');
                         $(".nonChart_t, .nonChart, #lightcontentQuery .midCol.Column, #midColRt, #defaultOpenListing, .otherModify,.gridModify").hide();
                         $("#CapSingletonDiv").show();

                         $("html").on("dragover", function (event) {
                             event.preventDefault();
                             event.stopPropagation();
                         });

                         $("html").on("dragleave", function (event) {
                             event.preventDefault();
                             event.stopPropagation();
                         });
                      
 	                     	
                        if(document.getElementById('lstSingletonFmt')){ 
	                     	var singletonHT = $(el).find('#lstSingletonFmt').val();
	                    	if (stringHasValue(singletonHT)) {
		                    	var existsMeasure = /<measure>(.*?)<\/measure>/g.exec(singletonHT);  
		                    	if (stringHasValue(existsMeasure)) {
		                        	$(".measuresSingletonOnlyUl").append("<li class='mdLabels'><span class='mdName' data-seltype=''>" + existsMeasure[1] + "</span><span class='removeSingletonMeasures' style='visibility: visible;' onClick='fnClickMes();'>X</span></li>");
		                    	}
		                    	var existsDimension = /<dimension>(.*?)<\/dimension>/g.exec(singletonHT);  
		                    	if (stringHasValue(existsDimension)) {
		                        	$(".dimensionsSingletonOnlyUl").append("<li class='mdLabels'><span class='mdName' data-seltype=''>" + existsDimension[1] + "</span><span class='removeSingletonMeasures' style='visibility: visible;' onClick='fnClickDim();'>X</span></li>");
		                    	}
		                    	var existsAggregate = /<aggregate>(.*?)<\/aggregate>/g.exec(singletonHT);  
		                    	if (stringHasValue(existsAggregate[1])) {
		                    		$("#txtSingletonFun").val(existsAggregate[1]);
		                    	}
		                    	var existsScaling = /<scaling>(.*?)<\/scaling>/g.exec(singletonHT);  
		                    	if (stringHasValue(existsScaling[1])) {
		                    		$("#txtSingletonScaling").val(existsScaling[1]);
		                    	}
		                    	var existsPrefix = /<prefix>(.*?)<\/prefix>/g.exec(singletonHT);  
		                    	if (stringHasValue(existsPrefix[1])) {
		                    		$("#txtSingletonPrefix").val(existsPrefix[1]);
		                    	}
		                    	var existsSuffix = /<suffix>(.*?)<\/suffix>/g.exec(singletonHT);  
		                    	if (stringHasValue(existsSuffix[1])) {
		                    		$("#txtSingletonSuffix").val(existsSuffix[1]);
		                    	} 
		                    	var existsRank = /<rank>(.*?)<\/rank>/g.exec(singletonHT);  
		                    	if (stringHasValue(existsRank[1])) {
		                    		$("#txtSingletonRank").val(existsRank[1]);
		                    	}
		                    	var existsOrder = /<order>(.*?)<\/order>/g.exec(singletonHT);  
		                    	if (stringHasValue(existsOrder) && stringHasValue(existsOrder[1])) {
		                    		$("#txtSingletonOrderBy").val(existsOrder[1]);
		                    	}
		                    	var existsSize = /<dsize>(.*?)<\/dsize>/g.exec(singletonHT);  
		                    	if (stringHasValue(existsSize) && stringHasValue(existsSize[1])) {
		                    		$("#lstSingletonFontSize").val(existsSize[1]);
		                    	}
		                    	var existsSize = /<msize>(.*?)<\/msize>/g.exec(singletonHT);  
		                    	if (stringHasValue(existsSize) && stringHasValue(existsSize[1])) {
		                    		$("#lstSingletonFontSize").val(existsSize[1]);
		                    	}
		                    	var existsColor = /<color>(.*?)<\/color>/g.exec(singletonHT);  
		                    	if (stringHasValue(existsColor) && stringHasValue(existsColor[1])) {
		                    		$("#txtSingletonColor").val(existsColor[1]);
		                    	}
	                    	}
                        }
                             
                         var labelName = "";
                         var labelType = "";
                         $(".for_multiselect").on("mousedown", "td a span", function () {
                             labelName = $(this).text();
                             labelType = $(this).attr("class");
                         });
                         var existingDimensions = [];
                         var existingMeasures = [];
                         $(".measuresSingletonOnlyUl").on("drop", function (event) {
                             event.preventDefault();
                             event.stopPropagation();
                             var tarElem = event.target;
                             existingMeasures = [];
                             if(labelType.indexOf("mIcon")!="-1"){
                            	$(tarElem).parent().find(".measuresSingletonOnlyUl").html("");
                            	$(tarElem).parent().find(".measuresSingletonOnlyUl").append("<li class='mdLabels'><span class='mdName' data-seltype=''>" + labelName + "</span><span class='removeSingletonMeasures' style='visibility: visible;' onClick='fnClickMes();'>X</span></li>");
                             }
                         });
                         $(".dimensionsSingletonOnlyUl").on("drop", function (event) {
                             event.preventDefault();
                             event.stopPropagation();
                             var tarElem = event.target;
                             existingDimensions = [];
                             if(labelType.indexOf("dIcon")!="-1"){
                            	$(tarElem).parent().find(".dimensionsSingletonOnlyUl").html("");
                            	$(tarElem).parent().find(".dimensionsSingletonOnlyUl").append("<li class='mdLabels'><span class='mdName' data-seltype=''>" + labelName + "</span><span class='removeSingletonMeasures' style='visibility: visible;' onClick='fnClickDim();'>X</span></li>");
                             }
                         });
                     	$('.otherModify').show();
                     	jscolor.installByClassName("jscolor");
                    }
                    if (type == "G") {
                        $("#queryDivCon tr").removeAttr('onclick');
                        $(".nonChart_t, .nonChart, #lightcontentQuery .midCol.Column, #midColRt, #defaultOpenListing, .otherModify").hide();
                        $("#CapGridDiv").show();
                        $(".gridModify").show();
                        var h = $('.gridReportDiv').height();
                        
                        var actStatus = $('#txtReportStat').attr('data-actstatus');
                        fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1 = $.ajax({
                            url: 'getGridPropertiesToModify.html?reportId='+reportId+'&subReportId='+subReportId+'&vrdStatus='+actStatus+'&csrfPreventionSalt='+saltToken,
                            type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
                            async: false,
                            beforeSend: function () {
                            }, complete: function () {
                            /********** Build base column levels from the stored string **********/
                            	if($("#htxtFinalOverallGridXml").length){
                            		var baseXml = $("#htxtFinalOverallGridXml").val();
                            		
                            		/********** Build default measure dropdown stored string **********/
                                	var defaultMeasureMatch = /<gridDefaultMeasure>(.*?)<\/gridDefaultMeasure>/g.exec(baseXml);  //<gridDefaultMeasure>AMOUNT</gridDefaultMeasure>
                                	if(defaultMeasureMatch != null) {
                                    	$("#measuresList").val(defaultMeasureMatch[1]);
                                	}
                            		
                            		/********** Build base column levels from the stored string **********/
                                	if($("#htxtCaptionTreeUlLi").length){
                                		$(".duplicate").html($("#htxtCaptionTreeUlLi").val());
                                	}
                                	var masterMatch = /{BaseColumn:#(.*?)\$@!\(#(.*?)#\)}/g.exec(baseXml);
                                	if(masterMatch != null) {
                                		var baseColLevelStr = masterMatch[2];
                                		var regExe = /\((.*?)\)/g;
                                		masterMatch = regExe.exec(baseColLevelStr);
                                		var levelCount = 0;
                                		$("#dropDataColUl").empty();
                                	    while(masterMatch!=null){
                                            var parentLevelLiText = '<li class="parentLi"><a href="javascript:;" class="toggleLi"><i class="fa fa-plus-square"></i></a><span class="dataColLevel">Level'+(levelCount+1)+'</span><label class="ml10">Empty Row <input type="checkbox" class="blankRow" data-checkboxindex="'+levelCount+'" /> </label><a href="javascript:;" class="removeLi"><i class="fa fa-times"></i></a><ul class="childUl"></ul></li>';
                                			$("#dropDataColUl").append(parentLevelLiText);
                                			var colArr = masterMatch[1].split(",");
                                			for(var iIdx=0;iIdx<colArr.length;iIdx++){
                                				var childUlLi = '<li class="childLi"><span class="dataColName">'+colArr[iIdx]+'</span> <a href="javascript:;" class="removeLi"><i class="fa fa-times"></i></a></li>';
                                				$(".parentLi:eq("+levelCount+")>ul").append(childUlLi);
                                			}
                                			masterMatch = regExe.exec(baseColLevelStr);
                                			levelCount = levelCount+1;
                                	    }
                                	    //$("#dropDataColUl").prepend('<li class="parentLi"><a href="javascript:;" class="toggleLi"><i class="fa fa-plus-square"></i></a><span class="dataColLevel">Drop to Create New Level</span><a href="javascript:;" class="removeLi"><i class="fa fa-times"></i></a><ul class="childUl"></ul></li>');
                                	    $("#dropDataColUl>li:eq(0)").before('<li class="parentLi"><a href="javascript:;" class="toggleLi"><i class="fa fa-plus-square"></i></a><span class="dataColLevel">Drop to Create New Level</span><a href="javascript:;" class="removeLi"><i class="fa fa-times"></i></a><ul class="childUl"></ul></li>');
                                	}
                            	}
                            	
                            	/********** For retriving the Caption tree from stored string **********/
                            	if($("#htxtCaptionTreeUlLi").length){
                            		var measuresArrayRetrival = [];
                                	$("#queryDivCon .mIcon").each(function(){
                                		var currentColText = $(this).text().trim(); 
                                		measuresArrayRetrival.push(currentColText);
                                	});
                                    $(".duplicate li").each(function(i){
                                    	if(i==0){
                                    		$(this).addClass("capParentLi");
                                    	}else{
                                    		var thisText = $(this).children("span").text().trim();
                                    		$(".duplicate .capParentLi>li").children("li").addClass("capChildLi");
                                    		$(this).addClass("capChildLi1");
                                    		if ($.inArray(thisText, measuresArrayRetrival) == -1) {
                                    			$(this).attr("data-coltype", "DI");
                                    		}else{
                                    			$(this).attr("data-coltype", "ME");
                                    		}
                                    		$(this).children("span").addClass("colName");
                                    		if(!$(this).children(".gridTreeExpand").length){
                                    			$(this).children("span").before('<i class="fa fa-plus-square gridTreeExpand" id="gridTreeExpand" aria-hidden="true"></i>');
                                            }
                                            if(!$(this).children(".gridTreeCollapse").length){
                                            	$(this).children("span").before('<i class="fa fa-minus-square gridTreeCollapse" id="gridTreeCollapse" aria-hidden="true"></i>');	
                                            }
                                    		$(this).children("span").after('<a href="javascript:;" class="removeLi"><i class="fa fa-times"></i></a>');
                                    	}
                                    });
                                    
                                    //$(".duplicate>li:last-child").addClass("lastChild");
                                    $(".duplicate>li:eq(0)").remove();
                                    var getDuplicateULLiHtml = $(".duplicate").html();
                                    $("#dropCapColUl").html("<li class='capParentLi'>...</li>");
                                    $("#dropCapColUl .capParentLi").append(getDuplicateULLiHtml);
                                    $(".dropCapColUl li").each(function(i){
                                    	if(!$(this).hasClass("capParentLi")){
	                                        if(!$(this).children("ul").find("li").length){
	                                    		$(this).addClass("lastChild");
	                                        }
                                    	}
                                    });
                                    
                                    $(".gridTreeExpand, .gridTreeCollapse").hide()
                                    $(".dropCapColUl .capParentLi li").each(function(i){
                                        if($(this).children("ul").find("li").length){
                                            $(this).children("#gridTreeExpand").show();
                                        }
                                    });
                            	}
                        		$("#gridPreviewIcon").trigger("click");
                        		setTimeout(function(){
                        			
                        			/****************** Form XML for empty row status ***********************/
                                	var emptyTrmasterMatchStatus = /{EmptyRowStatus:#(.*?)\$@!\(#(.*?)#\)}/g.exec(baseXml);
                                	if(emptyTrmasterMatchStatus != null) {
                                		var trLevelStr = emptyTrmasterMatchStatus[2];
                                		var regExe = /\((.*?)\)/g;
                                		emptyTrmasterMatchStatus = regExe.exec(trLevelStr);
                                		var levelCount = 0;
                                	    while(emptyTrmasterMatchStatus!=null){
                                			var colArr = emptyTrmasterMatchStatus[1].split(",");
                                			for(var iIdx=0;iIdx<colArr.length;iIdx++){
                                				//$(".emptyTrPlaceholderText").eq(iIdx).text(colArr[iIdx]);
                                				if(colArr[iIdx]=="N"){
                                					$(".blankRow").eq(iIdx).prop("checked", false);
                                					$(".emptyTr").eq(iIdx).hide();
                                					$("#dataColTbl tr").each(function(i){
                                						if(!$(this).is(":visible")){
                                							$(".captionTempTable").each(function(j){
                                								$(this).find("tr").eq(i).hide();
                                							});
                                						}
                                					});
                                				}else{
                                					$(".blankRow").eq(iIdx).prop("checked", true);
                                					$(".emptyTr").eq(iIdx).show();
                                					$("#dataColTbl tr").each(function(i){
                                						if($(this).is(":visible")){
                                							$(".captionTempTable").each(function(j){
                                								$(this).find("tr").eq(i).show();
                                							});
                                						}
                                					});
                                				}
                                			}
                                			emptyTrmasterMatchStatus = regExe.exec(trLevelStr);
                                			levelCount = levelCount+1;
                                	    }
                                	}
                        			
                        			/**************** Retrive blank row text for grid *****************/
                                	var emptyTrmasterMatch = /{EmptyTrText:#(.*?)\$@!\(#(.*?)#\)}/g.exec(baseXml);
                                	if(emptyTrmasterMatch != null) {
                                		var trLevelStr = emptyTrmasterMatch[2];
                                		var regExe = /\((.*?)\)/g;
                                		emptyTrmasterMatch = regExe.exec(trLevelStr);
                                		var levelCount = 0;
                                	    while(emptyTrmasterMatch!=null){
                                			var colArr = emptyTrmasterMatch[1].split(",");
                                			for(var iIdx=0;iIdx<colArr.length;iIdx++){
                                				$(".emptyTrPlaceholderText").eq(iIdx).text(colArr[iIdx]);
                                			}
                                			emptyTrmasterMatch = regExe.exec(trLevelStr);
                                			levelCount = levelCount+1;
                                	    }
                                	}
                                	
                        		}, 10);
                            }, success: function (output) {
                                if (output != "" && output != "0") {
                                	var el = document.createElement('div');
                                    el.innerHTML = output;
                                    var severityCheck = $(el).find('#hTxtStrSeverity').val();
                                    if("S"==severityCheck){
                                    	var fullXml = $(el).find('#hTxtGridFullXml').val();
                            			var matchGridObj = /<GridXML>(.*?)<\/GridXML>/g.exec(fullXml);
                            			if(matchGridObj!=null){
                            				var gridXml = matchGridObj[1];
                            				
                            				if(!$("#lightcontentQuery #htxtFinalOverallGridXml").length){
                            					$("#lightcontentQuery").append("<input type='hidden' class='gridGroupHid' id='htxtFinalOverallGridXml' value=''/>");
                            					$('#htxtFinalOverallGridXml').val(gridXml);
                            				}else{
                            					$("#lightcontentQuery #htxtFinalOverallGridXml").val(gridXml);
                            				}
                            				var matchTreeUlLiObj = /<captionTreeUlLi>(.*?)<\/captionTreeUlLi>/g.exec(gridXml);
                            			    if(matchTreeUlLiObj!=null){
                            			    	if(!$("#lightcontentQuery #htxtCaptionTreeUlLi").length){
                            			    		$("#lightcontentQuery").append("<input type='hidden' id='htxtCaptionTreeUlLi' value=''>");
                            			    		$('#htxtCaptionTreeUlLi').val(matchTreeUlLiObj[1]);
                            			    	}else{
                            			    		$("#lightcontentQuery #htxtCaptionTreeUlLi").val(matchTreeUlLiObj[1]);
                            			    	}
                            			    }
                            			}
                            			isDomChanged = false;
                                    }else{
                                    	$("#lightcontentQuery #htxtFinalOverallGridXml").remove();
                                    	$("#lightcontentQuery #htxtCaptionTreeUlLi").remove();
                                    	$("#dropCapColUl .capParentLi").html("...");
                                    	$("#dropDataColUl").html('<li class="parentLi"><a href="javascript:;" class="toggleLi"><i class="fa fa-plus-square"></i></a><span class="dataColLevel">Drop to Create New Level</span><a href="javascript:;" class="removeLi"><i class="fa fa-times"></i></a><ul class="childUl"></ul></li>');
                                    }
                                }
                             }
                        });
                        $('.gridReportDiv #CapGridDiv #prevTable').height((h / 2 - 52) + "px");

                    }
                } else if (severityCheck == "W") {
                    addConditionalFormatting(0);
                    document.getElementById('txtCndFmtName0').value = 'Default';
                    $('#txtCndFmtName0').attr('readonly', 'readonly');
                    $('#CFrmtDivCon tr:last').find('td:last').html('');
                    $('#midColRt').css('display', 'block');
                } else {
                    var content = "Error in listing data";
                    if (stringHasValue(SeverityDescCheck)) {
                        content = SeverityDescCheck;
                    }
                    $.msgBox({
                        title: "Panel",
                        content: content,
                        type: msgErrorCode,
                        afterClose: function () {
                            $('#queryDivCon').html('');
                            $('#lightcontentQuery').fadeOut("fast");
                            if ($('body > #commonOverlay').length > 0) {
                                $('body > #commonOverlay').remove();
                            }
                        }
                    });
                }
            } else {

            }
        }
    });
}

function getCharts(obj, inc) {
    var chartName = $('#chart' + inc).html();
    $('#VcHeadLeft .heading').html('<h3>' + chartName + '</h3>');
    $('.breadcrumb > .divCon').next().remove();
    if ($('.liChange').length > 0) {
        $('.liChange').remove();
    }
    $('.breadcrumb').append('<li class="liChange"><a href="#">Charts</a></li><span class="divider liChange"><i class="s16 icomoon-icon-arrow-right-3"></i></span><li class="liChange">' + chartName + '</li>');
    leftToggle();
}

function fnCndSelectXMLConversion() {
    if (document.getElementById('lstCndFmt').value != '-1') {
        var divId = document.getElementById('lstCndFmt').value;
        if ($('#' + divId.toLowerCase().trim()).length > 0 || $('#' + divId.trim()).length > 0) {
            var parser = new DOMParser();
            var xml = $("#" + divId).html();
            var xmlDoc = parser.parseFromString(xml, "text/xml");
            $('#CFrmtDivCon').html('');
            var x = xmlDoc.getElementsByTagName(divId.toLowerCase().trim());
            for (var i = 0; i < x.length; i++) {
                var len = x[i].childNodes.length;
                for (var k = 0; k < x[i].childNodes.length; k++) {
                    var cndName = x[0].childNodes[k].nodeName;
                    if (len == k - 1) {
                        cndName = "Default";
                    }
                    var y = x[i].childNodes[k];
                    var cndRule;
                    var cndProperty;
                    if (x[i].childNodes[k].childNodes.length > 0) {
                        if (x[i].childNodes[k].childNodes[0] != null) {
                            cndRule = x[i].childNodes[k].childNodes[0].textContent;
                        }
                        if (x[i].childNodes[k].childNodes[1] != null) {
                            cndProperty = x[i].childNodes[k].childNodes[1].textContent;
                        }
                    } else {
                        cndRule = "Condition_Def_Rule";
                        cndProperty = "font-size:12px;";
                    }
                    addConditionalFormatting(k);
                    if (k == x[i].childNodes.length - 1) {
                        $('#txtCndFmtName' + k).val("Default");
                    }
                    if (cndRule == "Condition_Def_Rule") {
                        cndRule = "";
                    }
                    $('#txtCndFmtRule' + k).val(cndRule);
                    $('#txtCndFmtProperty' + k).val(cndProperty);
                }
            }
            $('#CFrmtDivCon tr:last').find('td:last').html('');
        }

        $('.modCnd').fadeIn('fast');
        $('.addCnd').fadeOut('fast');
    } else {
        $('#CFrmtDivCon').html('');
        addConditionalFormatting(0);
        document.getElementById('txtCndFmtName0').value = 'Default';
        $('#txtCndFmtName0').attr('readonly', 'readonly');
        $('#CFrmtDivCon tr:last').find('td:last').html('');
        $('.modCnd').fadeOut('fast');
        $('.addCnd').fadeIn('fast');
    }
}

function fnVcReportQuery() {
    var reportId = document.getElementById('txtreportId').value;
    var reportDescription = document.getElementById('txtReportDesc').value;
    var reportTitle = document.getElementById('txtReportTitle').value;
    var vrdStatus = document.getElementById('lstVrdStatus').value;

    if ($('#lightcontentVcCatalog').css('display') == "block") {
        $("#show_hide").trigger("click");
        return false;
    }

    var c = $('#lightcontentVcCatalog').attr('class');
    if (c == 'white_overlaycontent ui-draggable expand' || c == 'white_overlaycontent ui-draggable expand1' || c == 'white_overlaycontent expand' || c == 'white_overlaycontent expand1') {
        $(".slidingDiv").stop().slideToggle();
        $(this).toggleClass("expanded");

        if (screen.height <= 768) {
            $('.white_overlaycontent').toggleClass("expand1");
        } else {
            $('.white_overlaycontent').toggleClass("expand");
        }
        $('#lightcontentVcCatalog').removeAttr('style');
        $('#lightcontentVcCatalog').fadeIn("fast");
        $('#lightcontentVcCatalog').css('cursor', 'move');
        $('#lightcontentVcCatalog').css('z-index', '1002');
        var w = $('#center').parent().width();
        var aw = (w - 586) / 2;
        $('.white_overlaycontent').css('left', aw);
        $('.white_overlaycontent').css('right', aw);
    }

    var queryString = "";
    var saltToken = $("#txtCsrfPreventionSalt").val();
    queryString = "reportId=" + reportId;
    queryString = queryString + '&reportTitle=' + reportTitle;
    queryString = queryString + "&reportDescription=" + reportDescription;
    queryString = queryString + "&vrdStatus=" + vrdStatus;
    queryString=queryString+'&csrfPreventionSalt='+saltToken;

    if (ajx_req1) {
        ajx_req1.abort();
    }
    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1 = $.ajax({
        url: 'queryPopUpVcReportDesign.html',
        type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
        async: false,
        data: queryString,
        beforeSend: function () {
            $('#lightcontentVcCatalog').fadeOut('fast');
            showProgressBar();
        },
        complete: function () {
            hideProgressBar();
            $('#lightcontentVcCatalog').removeAttr('style');
            $('#lightcontentVcCatalog').fadeIn('fast');
            $('#fadecontentVcCatalog').fadeIn('fast');
            $('#lightcontentVcCatalog').css('cursor', 'move');
            var w = $('#center').parent().width();
            var aw = (w - 586) / 2;
            $('.white_overlaycontent').css('left', aw);
            $('.white_overlaycontent').css('right', aw);
            //jscolor.init();
        },
        success: function (output) {
            if (output != "" && output != "0") {
                sessionStorage.setItem("popup", output);
                $('#lightcontentVcCatalog').html(output);
            } else {
                $('#lightcontentVcCatalog').html('<p style="padding:5px;color:red;">' + msgNoRecords + '</p>');
            }
        }
    });
    
}
function getPanelInformation(repID) {

    var queryString = "";
    queryString = "reportId=" + repID;

    if (ajx_req1) {
        ajx_req1.abort();
    }
    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1 = $.ajax({
        url: 'getVCReportPanelInformation.html',
        type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
        data: queryString,
        beforeSend: function () {
            showProgressBar();
        }, complete: function () {
            hideProgressBar();
        }, success: function (output) {
            if (output != "" && output != "0") {
                var el = document.createElement('div');
                el.innerHTML = output;
                var severityCheck = $(el).find('#txtSeverityCheck').val();
                var SeverityDescCheck = $(el).find('#txtSeverityDescCheck').val();
                if (severityCheck == "S") {
                } else {


                }
            }
        }
    });
}

function removePanel(seq, subRId, qId, tbId) {
	var testSeq=seq;
    var cnt = $('.grid-stack-item').length;
    if (cnt == "0") {
    	$("#ctnTranslate").remove();
        $("<div class='ctn' id='ctnTranslate'><span>Click on add panel icon to create reports </span><i class='s12 iconic-icon-new-window' aria-hidden='true'></i></div>").insertBefore(".container-fluid");
    }
    var exactSeq = 0;
    if (seq != "0") {
        exactSeq = seq - 1;
    }

    var reportType = $('.grid-stack-item:eq(' + exactSeq + ') .grid-stack-item-content .ctn a').attr('data-type');
    //var queryId = $('.grid-stack-item:eq(' + exactSeq + ') .grid-stack-item-content .ctn a').attr('data-queryid');
    //var subReportId = $('.grid-stack-item:eq(' + exactSeq + ') .grid-stack-item-content .ctn a').attr('data-subreportid');
    
    if(!stringHasValue(qId)){
    	var queryId = $('.grid-stack-item:eq(' + exactSeq + ') .grid-stack-item-content .ctn a').attr('data-queryid');
    	qId=queryId;
    }
    if(!stringHasValue(subRId)){
    	var subReportId = $('.grid-stack-item:eq(' + exactSeq + ') .grid-stack-item-content .ctn a').attr('data-subreportid');
    	subRId=subReportId;
    }
    if(!stringHasValue(tbId)){
    	var tab = $('.grid-stack-item:eq(' + exactSeq + ') .grid-stack-item-content .ctn a').attr('data-tabid');
    	tbId=tab;
    }
    var queryId = qId;
    var subReportId = subRId;
    var tab =tbId;
    var tabId =tbId;

    if (stringHasValue(queryId) && stringHasValue(reportType)) {

        var reportTitle = document.getElementById('txtReportTitle').value;
        var vrdStatus = document.getElementById('lstVrdStatus').value;
        var reportId = document.getElementById('txtreportId').value;
        var reportTitle = document.getElementById('txtReportTitle').value;
        var reportDesc = document.getElementById('txtReportDesc').value;
        if (!stringHasValue(reportId)) {
            showAlert("Report ID", "Please enter value for Report ID", msgErrorCode, 'txtreportId');
            return false;
        }

        var queryString = "";
        var saltToken = $("#txtCsrfPreventionSalt").val();
        queryString = "reportId=" + reportId;
        queryString = queryString + '&reportTitle=' + reportTitle;
        queryString = queryString + '&reportDescription=' + reportDesc;
        queryString = queryString + "&queryId=" + queryId;
        queryString = queryString + "&subReportId=" + subReportId;
        queryString = queryString + "&vrdStatus=" + vrdStatus;
        queryString = queryString + "&reportType=" + reportType;
        queryString=queryString+'&csrfPreventionSalt='+saltToken;
       /* var tabId = $('.grid-stack-item:eq(' + exactSeq + ') .grid-stack-item-content .ctn a').attr('data-tabid');
        if (!stringHasValue(tabId)) {
            queryString = queryString + "&tabId=" + seq;
        } else {
            queryString = queryString + "&tabId=" + tabId;
        }*/
        queryString = queryString + "&tabId=" + tabId;
        $.msgBox({
            title: confirm,
            content: "Do you want to remove this panel from report [" + reportTitle + "] ?",
            type: "confirm",
            buttons: [{ value: confirmYes }, { value: confirmNo }],
            success: function (result) {
                if (result == confirmYes) {
                    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1 = $.ajax({
                        url: 'deletePanelVcReportDesign.html',
                        data: queryString,
                        type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
                        beforeSend: function () {
                            showProgressBar();
                        }, complete: function () {
                            hideProgressBar();
                        }, success: function (output) {
                            if (output != "" && output != "0") {
                                var el = document.createElement('div');
                                el.innerHTML = output;
                                var severityCheck = $(el).find('#txtSeverityCheck').val();
                                var SeverityDescCheck = $(el).find('#txtSeverityDescCheck').val();
                                if (severityCheck == "S") {
                                    $.msgBox({
                                        title: alertVcReportDesign,
                                        content: SeverityDescCheck,
                                        type: "success",
                                        afterClose: function () {
                                        	if(document.getElementById('lstVrdStatus').value!="0"){
	                                            var exactPanSeq = testSeq - 1;
	                                            $('.grid-stack-item:eq(' + exactPanSeq + ')').remove();
	                                            setTimeout(function(){
	                                            	altSeq();
	                                            }, 1000);
                                        	}else{
                                    			var exactPanSeq = testSeq - 1;
                                    			var k=exactPanSeq;
                                                var seq = $('.grid-stack-item:eq(' + k + ') .grid-stack-item-content .ctn a').attr('data-seq');
                                                var qid = $('.grid-stack-item:eq(' + k + ') .grid-stack-item-content .ctn a').attr('data-queryid');
                                                var typ = $('.grid-stack-item:eq(' + k + ') .grid-stack-item-content .ctn a').attr('data-type');
                                                var tab = $('.grid-stack-item:eq(' + k + ') .grid-stack-item-content .ctn a').attr('data-tabid');
                                                var subRepId = $('.grid-stack-item:eq(' + k + ') .grid-stack-item-content .ctn a').attr('data-subreportid');

                                                $('.grid-stack-item:eq(' + k + ') .grid-stack-item-content .ctn a').attr('data-status', "9");
                                                $('.grid-stack-item:eq(' + k + ') .grid-panel-title .del a i').attr('class', 'icomoon-icon-pencil');
                                                $('.grid-stack-item:eq(' + k + ') .grid-panel-title .del a').attr('onclick', "fnActivatePanel('" + seq + "','" + qid + "','" + subRepId + "','" + typ + "','" + tab + "')");

                                                $('.grid-stack-item:eq(' + k + ') .grid-panel-title .del a i').attr('title', 'Activate');
                                                $('.grid-stack-item:eq(' + k + ') .grid-stack-item-content').css('background-color', '#ececec');
                                                $('.grid-stack-item:eq(' + k + ') .grid-stack-item-content .ctn a').removeAttr('onclick');
                                                $('.grid-stack-item:eq(' + k + ') .grid-stack-item-content .ctn a').css('cursor', 'default');
                                                $('.grid-stack-item:eq(' + k + ') .grid-stack-item-content .ctn a').text('Activate panel by clicking on activate icon');
                                             }
                                        }
                                    });
                                } else {
                                    showAlert(msgVcReportDesign, SeverityDescCheck, msgErrorCode, '');
                                    return false;
                                }
                            } else {
                                showAlert(msgVcReportDesign, msgErrorCode, msgErrorCode, '');
                                return false;
                            }
                        }
                    });
                }
            }
        });
    } else {
        var exactPanSeq = seq - 1;
        $('.grid-stack').data('gridstack').remove_widget($('.grid-stack-item:eq(' + exactPanSeq + ')'));
        //$('.grid-stack-item:eq('+exactPanSeq+')').remove();
        setTimeout(function(){
        	altSeq();
        }, 1000);
        var cnt = $('.grid-stack-item').length;
        if (cnt == "0") {
        	$("#ctnTranslate").remove();
            $("<div class='ctn' id='ctnTranslate'><span>Click on add panel icon to create reports </span><i class='s12 iconic-icon-new-window' aria-hidden='true'></i></div>").insertBefore(".container-fluid");
        }
    }
}
function fnDataValidation() {
    var reportId = document.getElementById('txtreportId').value;
    if (!stringHasValue(reportId)) {
        showAlert("Report ID", "Please enter value for Report ID", msgErrorCode, 'txtreportId');
        return false;
    }
    var reportTitle = document.getElementById('txtReportTitle').value;
    if (!stringHasValue(reportTitle)) {
        showAlert("Title", "Please enter value for Title", msgErrorCode, 'txtReportTitle');
        return false;
    }
    var reportDesc = document.getElementById('txtReportDesc').value;
    if (!stringHasValue(reportDesc)) {
        showAlert("Description", "Please enter value for Description", msgErrorCode, 'txtReportDesc');
        return false;
    }
    return true;
}
function addPanel() {
    var recordExists = document.getElementById('txtExistingRec').value;
    if (stringHasValue(recordExists)) {
        if (fnDataValidation()) {
            $('.panelFluid #ctnTranslate').remove();
            var arr = [];
            var reportHeight = "";
            var reportWidth = "";
            var reportTop = "";
            var reportLeft = "";
            $(".grid-stack-item").each(function () {
                var obj = {
                    reportHeight: $(this).attr('data-gs-height'),
                    reportWidth: $(this).attr('data-gs-width'),
                    reportTop: $(this).attr('data-gs-x'),
                    reportLeft: $(this).attr('data-gs-y'),
                };
                arr.push(obj);
            });

            var arrX = [];
            $(".grid-stack-item").each(function () {
                arrX.push(parseInt($(this).attr("data-gs-x")));
            });
            var maxInX = Math.max.apply(Math, arrX);

            var arrY = [];
            $(".grid-stack-item").each(function () {
                arrY.push(parseInt($(this).attr("data-gs-y")));
            });
            var maxInY = Math.max.apply(Math, arrY);

            $('#addNewWidget').trigger('click');

            var len = $('.grid-stack-item').length;
            for (var k = 0; k < len - 1; k++) {
                $('.grid-stack-item:eq(' + k + ')').attr('data-gs-height', arr[k].reportHeight);
                $('.grid-stack-item:eq(' + k + ')').attr('data-gs-y', arr[k].reportLeft);
                $('.grid-stack-item:eq(' + k + ')').attr('data-gs-x', arr[k].reportTop);
                $('.grid-stack-item:eq(' + k + ')').attr('data-gs-width', arr[k].reportWidth);
            }
            $('.grid-stack-item:last-child').attr('data-gs-y', maxInY + 3);
            if (maxInX == "6") {
                $('.grid-stack-item:last-child').attr('data-gs-x', 0);
            } else {
                $('.grid-stack-item:last-child').attr('data-gs-x', 6);
            }
            setTimeout(function(){
            	altSeq();
            }, 1000);
            var cenH = $('#center').parent().height();
            var headH = $('#VcHeader').outerHeight();

            var rowHeight = cenH - headH;
            $('.panelFluid').height(rowHeight);
            jscolor.installByClassName("jscolor");
            return false;
        }
        return false;
    }
    var reportId = document.getElementById('txtreportId').value;
    var reportTitle = document.getElementById('txtReportTitle').value;
    var reportDesc = document.getElementById('txtReportDesc').value;
    if (!stringHasValue(reportId)) {
        showAlert("Report ID", "Please enter value for Report ID", 'error', 'txtreportId');
        return false;
    }

    var reportDescription = document.getElementById('txtReportDesc').value;
    var vrdStatus = document.getElementById('lstVrdStatus').value;

    var queryString = "";
    queryString = "reportId=" + reportId;
    queryString = queryString + '&reportTitle=' + reportTitle;
    var saltToken = $("#txtCsrfPreventionSalt").val();
    queryString = queryString + "&reportDescription=" + reportDescription;
    queryString = queryString + "&vrdStatus=" + vrdStatus;
    queryString=queryString+'&csrfPreventionSalt='+saltToken;

    if (ajx_req1) {
        ajx_req1.abort();
    }
    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1 = $.ajax({
        url: 'queryPopUpVcReportDesign.html',
        type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
        async: false,
        data: queryString,
        beforeSend: function () {
            showProgressBar();
        }, complete: function () {
            hideProgressBar();
        }, success: function (output) {
            if (output != "" && output != "0") {
                var el = document.createElement('div');
                el.innerHTML = output;
                var recCnt = $(el).find('#txtRecodCount').val();
                if (recCnt == "2") {
                    var vrd = $(el).find('#txtRecordlstVrdStatus').val();
                    fnQueryResultVrdReportDesign(vrd);
                } else {
                    var reportId = document.getElementById('txtreportId').value;
                    if (!stringHasValue(reportId)) {
                        showAlert("Report ID", "Please enter value for Report ID", 'error', 'txtreportId');
                        return false;
                    }
                    var reportTitle = document.getElementById('txtReportTitle').value;
                    if (!stringHasValue(reportTitle)) {
                        showAlert("Title", "Please enter value for Title", 'error', 'txtReportTitle');
                        return false;
                    }
                    var reportDesc = document.getElementById('txtReportDesc').value;
                    if (!stringHasValue(reportDesc)) {
                        showAlert("Description", "Please enter value for Description", 'error', 'txtReportDesc');
                        return false;
                    }
                    $('.panelFluid #ctnTranslate').remove();
                    $('#addNewWidget').trigger('click');
                    setTimeout(function(){
                    	altSeq();
                    }, 1000);
                    var cenH = $('#center').parent().height();

                    var headH = $('#VcHeader').outerHeight();
                    var rowHeight = cenH - headH;

                    $('.panelFluid').height(rowHeight);
                }
            } else {
            }
        }
    });
    jscolor.installByClassName("jscolor");
}

function fnActivatePanel(seq, queryId, subReportId, reportType, tab) {
    var reportId = document.getElementById('txtreportId').value;
    var reportTitle = document.getElementById('txtReportTitle').value;
    var reportDesc = document.getElementById('txtReportDesc').value;
    var vrdStatus = document.getElementById('lstVrdStatus').value;

    var queryString = "";
    var saltToken = $("#txtCsrfPreventionSalt").val();
    queryString = "reportId=" + reportId;
    queryString = queryString + '&reportTitle=' + reportTitle;
    queryString = queryString + '&reportDescription=' + reportDesc;
    queryString = queryString + "&vrdStatus=" + vrdStatus;
    queryString = queryString + "&subReportId=" + subReportId;
    queryString = queryString + "&queryId=" + queryId;
    queryString = queryString + "&tabId=" + tab;
    queryString=queryString+'&csrfPreventionSalt='+saltToken;

    if (ajx_req1) {
        ajx_req1.abort();
    }
    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1 = $.ajax({
        url: 'activatePanelVcReportDesign.html',
        type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
        data: queryString,
        beforeSend: function () {
            showProgressBar();
        }, complete: function () {
            hideProgressBar();
        }, success: function (output) {
            if (output != "" && output != "0") {
                var el = document.createElement('div');
                el.innerHTML = output;
                var severityCheck = $(el).find('#txtSeverityCheck').val();
                var SeverityDescCheck = $(el).find('#txtSeverityDescCheck').val();
                if (severityCheck == "S") {
                    $.msgBox({
                        title: alertVcReportDesign,
                        content: SeverityDescCheck,
                        type: "success",
                        afterClose: function () {
                            var exactSeq = seq - 1;
                            $('.grid-stack-item:eq(' + exactSeq + ') .grid-stack-item-content .ctn a').attr('data-status', '0');
                            $('.grid-stack-item:eq(' + exactSeq + ') .grid-panel-title .del a i').attr('class', 'icomoon-icon-close');
                            $('.grid-stack-item:eq(' + exactSeq + ') .grid-panel-title .del a').attr('onclick', "removePanel('" + seq + "','" + subReportId + "','" + queryId + "','" + tab + "')");

                            $('.grid-stack-item:eq(' + exactSeq + ') .grid-panel-title .del a i').attr('title', 'Close');
                            $('.grid-stack-item:eq(' + exactSeq + ') .grid-stack-item-content').css('background-color', '');
                            $('.grid-stack-item:eq(' + exactSeq + ') .grid-stack-item-content .ctn a').attr('onclick', 'leftToggle(this);');
                            $('.grid-stack-item:eq(' + exactSeq + ') .grid-stack-item-content .ctn a').css('cursor', 'pointer');
                            if(reportType!="T"){
                            	$('.grid-stack-item:eq(' + exactSeq + ') .grid-stack-item-content .ctn a').text('List Report');
                        	}
                            if(reportType=="T"){
                            	$('.grid-stack-item:eq(' + exactSeq + ') .grid-stack-item-content .ctn > img:eq(0)').css('display','inline-block');
                            	$('.grid-stack-item:eq(' + exactSeq + ') .grid-stack-item-content .ctn > img:eq(1)').css('display','inline-block');
                            	$('.grid-stack-item:eq(' + exactSeq + ') .grid-stack-item-content .ctn > img:eq(2)').css('display','none');
                            	$('.grid-stack-item:eq(' + exactSeq + ') .grid-stack-item-content .ctn > #appText').remove();
                            }
                        }
                    });

                } else {
                    showAlert(msgVcReportDesign, SeverityDescCheck, msgErrorCode, '');
                    return false;
                }
            } else {
                showAlert(msgVcReportDesign, msgNoRecords, msgErrorCode, '');
                return false;
            }
        }
    });
}
function searchTable(inputVal) {
    var table = $('tbody#queryDivCon');
    table.find('tr').each(function (index, row) {
        var allCells = $(row).find('td');
        if (allCells.length > 0) {
            var found = false;
            allCells.each(function (index, td) {
                var regExp = new RegExp(inputVal, 'i');
                if (regExp.test($(td).text())) {
                    found = true;
                    return false;
                }
            });
            if (found == true) $(row).show(); else $(row).hide();
        }
    });
}
function fnQueryResultVrdReportDesign(vrd) {
    sessionStorage.removeItem("popup");
    var output = document.getElementById('lightcontentVcCatalog').innerHTML;
    sessionStorage.setItem("popup", output);
    //disableKeyFields(false);
    $('#txtExistingRec').val('');
    var reportId = document.getElementById('txtreportId').value;
    var reportTitle = document.getElementById('txtReportTitle').value;
    var reportDesc = document.getElementById('txtReportDesc').value;
    document.getElementById('lstVrdStatus').value = vrd;
    var vrdStatus = document.getElementById('lstVrdStatus').value;
    var queryString = "";
    var saltToken = $("#txtCsrfPreventionSalt").val();
    queryString = "reportId=" + reportId;
    queryString = queryString + '&reportTitle=' + reportTitle;
    queryString = queryString + '&reportDescription=' + reportDesc;
    queryString = queryString + "&vrdStatus=" + vrdStatus;
    queryString=queryString+'&csrfPreventionSalt='+saltToken;

    if (ajx_req1) {
        ajx_req1.abort();
    }
    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1 = $.ajax({
        url: 'queryVcReportDesign.html',
        type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
        data: queryString,
        beforeSend: function () {
            showProgressBar();
            $('.grid-stack').html('');
        }, complete: function () {
        	 if ("Y" == document.getElementById('htxtPopUpCloseFlag').value) {
                 document.getElementById('htxtPopUpCloseFlag').value = 'N';
                 $('#lightcontentVcCatalog').fadeOut("fast");
                 $('#fadecontentVcCatalog').fadeOut("fast");
             } else {
                 $("#show_hide").trigger("click");
             }
             var resultWidgets = _.map($('.grid-stack .grid-stack-item:visible'), function (el) {
                 el = $(el);
                 var $this = $(this);
                 var node = el.data('_gridstack_node');
                 return {
                     id: el.html(),
                     x: el.attr("data-gs-x"),
                     y: el.attr("data-gs-y"),
                     width: el.attr("data-gs-width"),
                     height: el.attr("data-gs-height")
                     //autoPosition: true
                 };
             });
            
             var serialization = resultWidgets;

             serialization = GridStackUI.Utils.sort(serialization);

             var grid = $('.grid-stack').data('gridstack');
             grid.removeAll();

             _.each(serialization, function (node) {
                 grid.addWidget($('<div><div class="grid-stack-item-content" />'+node.id+'</div>'),
                     node.x, node.y, node.width, node.height); //, node.autoPosition
                 grid.resizable('.grid-stack-item', true);
             });
              $(".grid-stack-item").each(function(){
             	$(this).find(".ui-resizable-handle").eq(1).remove();
             });
             
             $(".grid-stack-item-content").each(function(){
             	if ($(this).is(':empty')) { 
             	    $(this).remove();
             	} 
             });
             
           if ($('#txtpanelReportType').length > 0 && stringHasValue($('#txtpanelReportType').val())) {
               var reportTypes = $('#txtpanelReportType').val().split(",");
               var reportQuery = $('#txtPanelReportQueryID').val().split(",");
               var reportPreview = $('#txtpanelReportPreview').val().split("^");
               for (var k = 0; k < reportTypes.length; k++) {
                   //$('#addNewWidget').trigger('click');
                   //setTimeout(function(){
                   	altSeq();
                   //}, 1000);
                   if (reportTypes[k] == "L") {
                       $('.grid-stack-item:eq(' + k + ') .grid-stack-item-content .objIcon a:eq(1)').trigger('click');
                   } else {
                       $('.grid-stack-item:eq(' + k + ') .grid-stack-item-content .objIcon a:eq(0)').trigger('click');
                   }
                   $('.grid-stack-item:eq(' + k + ') .grid-stack-item-content .ctn a').attr('data-type', reportTypes[k]);

                   var rQ = reportQuery[k].split("@-@");

                   $('.grid-stack-item:eq(' + k + ') .grid-stack-item-content .ctn a').attr('data-tabid', rQ[0]);
                   $('.grid-stack-item:eq(' + k + ') .grid-stack-item-content .ctn a').attr('data-subreportid', rQ[1]);
                   $('.grid-stack-item:eq(' + k + ') .grid-stack-item-content .ctn a').attr('data-queryid', rQ[2]);
                   $('.grid-stack-item:eq(' + k + ') .grid-stack-item-content .ctn a').attr('data-preview', reportPreview[k]);
                   if (reportTypes[k] == "L") {
                       $('.grid-stack-item:eq(' + k + ') .grid-stack-item-content .ctn a').text("List Report");
                   } else if (reportTypes[k] == "C") {
                       $('.grid-stack-item:eq(' + k + ') .grid-stack-item-content .ctn a').text("Chart Report");
                   } else if (reportTypes[k] == "G") {
                       $('.grid-stack-item:eq(' + k + ') .grid-stack-item-content .ctn a').text("Grid Report");
                   }/*else if (reportTypes[k] == "T") {
                       $('.grid-stack-item:eq(' + k + ') .grid-stack-item-content .ctn a').text("Text Report");
                   }else if (reportTypes[k] == "S") {
                       $('.grid-stack-item:eq(' + k + ') .grid-stack-item-content .ctn a').text("Singleton Report");
                   }*/
               }
               $('.panelFluid #ctnTranslate').remove();
               var cenH = $('#center').parent().height();
               var headH = $('#VcHeader').outerHeight();
               var rowHeight = cenH - headH;
               $('.panelFluid').height(rowHeight);
               document.getElementById('txtExistingRec').value = "true";
           }
            if ($('#txtpanelReportType').length > 0 && stringHasValue($('#txtpanelReportType').val())) {
                var reportStyle = $('#txtPanelReportStyle').val();
                if (stringHasValue(reportStyle)) {
                    reportStyle = $('#txtPanelReportStyle').val().split(",");
                }
            	jscolor.installByClassName("jscolor");

                if ($('.grid-stack-item').length > 0) {
                    for (var k = 0; k < reportStyle.length; k++) {
                        var repSts = reportStyle[k].split("@-:@");
                        
                        if (stringHasValue(repSts[3])){
                        	var data=repSts[3].split("/");
                    	    var h=k+1;
                    	    
                        	if(data[0]==true || data[0]=="true"){
                        		$('#txtPanelTitleCheck'+h).prop('checked', true);	
                        	}else{
                        		$('#txtPanelTitleCheck'+h).prop('checked', false);
                        	}
                        	
                        	if(data[1]==true || data[1]=="true"){
                        		$('#txtPanelBorderCheck'+h).prop('checked', true);	
                        	}else{
                        		$('#txtPanelBorderCheck'+h).prop('checked', false);
                        	}

                        	if (stringHasValue(data[2])){
                        		 $('#txtPanelThemeColor'+h).val(data[2]);
                        		 $('#txtPanelThemeColor'+h).attr('style', 'background-image: none; background-color:'+data[2]+'; color: '+data[2]+';');	 
                                 $('#txtPanelThemeColor'+h).trigger('blur');
                        	}
                        }
                    }
                }
            }
            fnBuildPrevPanel();
            fnPanelPreview();
            
            if ($('#txtpanelReportType').length > 0 && stringHasValue($('#txtpanelReportType').val())) {
                var reportStyle = $('#txtPanelReportStyle').val();
                if (stringHasValue(reportStyle)) {
                    reportStyle = $('#txtPanelReportStyle').val().split(",");
                }
                if ($('.grid-stack-item').length > 0) {
                    for (var k = 0; k < reportStyle.length; k++) {
                        var repSts = reportStyle[k].split("@-:@");
                        if (stringHasValue(repSts[0])) {
                            var repStsData = repSts[0].split(";");
                            $('.grid-stack-item:eq(' + k + ')').attr('data-gs-height', repStsData[0].replace("height:", ""));
                            $('.grid-stack-item:eq(' + k + ')').attr('data-gs-y', repStsData[1].replace("left:", ""));
                            $('.grid-stack-item:eq(' + k + ')').attr('data-gs-x', repStsData[2].replace("top:", ""));
                            $('.grid-stack-item:eq(' + k + ')').attr('data-gs-width', repStsData[3].replace("width:", ""));
                        }
                        if (stringHasValue(repSts[2])) {
                            $('.grid-stack-item:eq(' + k + ') .grid-stack-item-content .head span').text(repSts[2]);
                        }

                        $('.grid-stack-item:eq(' + k + ') .grid-stack-item-content .ctn a').attr('data-status', repSts[1]);

                        if (repSts[1] == "9") {
                            var seq = $('.grid-stack-item:eq(' + k + ') .grid-stack-item-content .ctn a').attr('data-seq');
                            var qid = $('.grid-stack-item:eq(' + k + ') .grid-stack-item-content .ctn a').attr('data-queryid');
                            var typ = $('.grid-stack-item:eq(' + k + ') .grid-stack-item-content .ctn a').attr('data-type');
                            var tab = $('.grid-stack-item:eq(' + k + ') .grid-stack-item-content .ctn a').attr('data-tabid');
                            var subRepId = $('.grid-stack-item:eq(' + k + ') .grid-stack-item-content .ctn a').attr('data-subreportid');

                            $('.grid-stack-item:eq(' + k + ') .grid-panel-title .del a i').attr('class', 'icomoon-icon-pencil');
                            $('.grid-stack-item:eq(' + k + ') .grid-panel-title .del a').attr('onclick', "fnActivatePanel('" + seq + "','" + qid + "','" + subRepId + "','" + typ + "','" + tab + "')");

                            
                            if(typ=="T"){
                            	$('.grid-stack-item:eq(' + k + ') .grid-stack-item-content .ctn').find('img:eq(1)').css('display','none');
                            	$('.grid-stack-item:eq(' + k + ') .grid-stack-item-content .ctn').find('img:eq(2)').css('display','none');
                            	$('.grid-stack-item:eq(' + k + ') .grid-stack-item-content .ctn').find('img:eq(3)').css('display','inline-block');
                            	$('.grid-stack-item:eq(' + k + ') .grid-stack-item-content .ctn').find('img:eq(3)').attr('onclick', "fnActivatePanel('" + seq + "','" + qid + "','" + subRepId + "','" + typ + "','" + tab + "')");
                            	$('.grid-stack-item:eq(' + k + ') .grid-stack-item-content .ctn').find('img:eq(3)').attr('title', 'Activate');
                              	
                                $('.grid-stack-item:eq(' + k + ') .grid-stack-item-content').css('background-color', '#ececec');
                                $('.grid-stack-item:eq(' + k + ') .grid-stack-item-content .ctn').append('<div id="appText">Activate panel by clicking on activate icon<div>');
                            }else{
                                $('.grid-stack-item:eq(' + k + ') .grid-stack-item-content .ctn a').removeAttr('onclick');
                                $('.grid-stack-item:eq(' + k + ') .grid-stack-item-content .ctn a').css('cursor', 'default');
                                $('.grid-stack-item:eq(' + k + ') .grid-stack-item-content .ctn a').text('Activate panel by clicking on activate icon');
                            }
                            $('.grid-stack-item:eq(' + k + ') .grid-panel-title .del a i').attr('title', 'Activate');
                            $('.grid-stack-item:eq(' + k + ') .grid-stack-item-content').css('background-color', '#ececec');
                        }
                        var typ = $('.grid-stack-item:eq(' + k + ') .grid-stack-item-content .ctn a').attr('data-type');
                        $(".grid-stack-item:eq("+k+") .objIcon a[data-reporttype="+typ+"]").trigger("click");
                       
                    }
                }
            }
            $(".grid-stack-item").on("mouseup, resize", function(){
            	$(this).find(".chartPrevSec").parents(".grid-stack-item-content").each(function(){
                    var gridContentHeight = $(this).height();
                    var gridPanelTitleHeight = $(this).find(".grid-panel-title").height();
                    $(this).find(".chartPrevSec").height(gridContentHeight-gridPanelTitleHeight-70);
            	});
            });
            $(".chartPrevSec").parents(".grid-stack-item-content").each(function(){
                var gridContentHeight = $(this).height();
                var gridPanelTitleHeight = $(this).find(".grid-panel-title").height();
                $(this).find(".chartPrevSec").height(gridContentHeight-gridPanelTitleHeight-70);
        	});
            if($("#lstFreeTxtFmt > option").length>0){
            	$("#lstFreeTxtFmt > option").each(function() {
            		var key =$(this).val();
    		  		var xml = $(this).attr('data-keyval');
            		$('.grid-stack-item').each(function() {
            			var exactkey = $(this).find('.grid-stack-item-content > .ctn > a').attr('data-subreportid');
            			if(key ==  exactkey){
                    		var matchGroupXmlPattern = new RegExp("<panelVal>(.*?)</panelVal>","g");
                    		var matchGroupXml = matchGroupXmlPattern.exec(xml);
                    	    if(matchGroupXml!=null){
                    	        var hiddenTblXml = matchGroupXml[1];
                    	        if(stringHasValue(hiddenTblXml)){
                    	        	$(this).find('.grid-stack-item-content > .ctn > input').val(hiddenTblXml);
                        	    }
                    	    }
                    	    var matchGroupXmlPattern = new RegExp("<panelSize>(.*?)</panelSize>","g");
                    		var matchGroupXml = matchGroupXmlPattern.exec(xml);
                    	    if(matchGroupXml!=null){
                    	        var hiddenTblXml = matchGroupXml[1];
                    	        if(stringHasValue(hiddenTblXml)){
                    	        	$(this).find('.grid-stack-item-content > .ctn > select').val(hiddenTblXml+"px");
                    	        	$(this).find('.grid-stack-item-content > .ctn > select').trigger("liszt:updated");
                        	    }
                    	    }
                    	    var matchGroupXmlPattern = new RegExp("<panelColor>(.*?)</panelColor>","g");
                    		var matchGroupXml = matchGroupXmlPattern.exec(xml);
                    	    if(matchGroupXml!=null){
                    	        var hiddenTblXml = matchGroupXml[1];
                    	        if(stringHasValue(hiddenTblXml)){
                    	        	$(this).find('.grid-stack-item-content > .ctn > button').val(hiddenTblXml);
                    	        	$(this).find('.grid-stack-item-content > .ctn > button').attr('style', 'background-image: none; background-color:#'+hiddenTblXml+'; color: #'+hiddenTblXml+';');	 
                    	        	$(this).find('.grid-stack-item-content > .ctn > button').trigger('blur');
                        	    }
                    	    }
            			}
            		});
            	});
            }
            hideProgressBar();
            $('body > #commonOverlay').remove();
            
        }, success: function (output) {
            if (output != "" && output != "0") {
                var el = document.createElement('div');
                el.innerHTML = output;
                var severityCheck = $(el).find('#txtSeverityCheck').val();
                var SeverityDescCheck = $(el).find('#txtSeverityDescCheck').val();
                var reportMaker = $(el).find('#htxtMaker').val();
                if (severityCheck == "S") {
                	if($(el).find("#lstFreeTxtFmt > option").length>0){
                		$("#lstFreeTxtFmt").html($(el).find('#lstFreeTxtFmt').html());
                	}                	
                    $('#txtReportStat').val($(el).find('#txtReportStat').val());
                    $('#txtReportStat').attr('data-actstatus', $(el).find('#txtReportStat').attr('data-actstatus'));
                    $('#txtpanelReportType').val($(el).find('#txtpanelReportType').val());
                    $('#txtPanelReportQueryID').val($(el).find('#txtPanelReportQueryID').val());
                    $('#txtPanelReportStyle').val($(el).find('#txtPanelReportStyle').val());
                    $('#txtreportId').val($(el).find('#txtreportId').val());
                    $('#txtReportDesc').val($(el).find('#txtReportDesc').val());
                    $('#txtReportTitle').val($(el).find('#txtReportTitle').val());
                    $('#txtpanelReportPreview').val($(el).find('#txtpanelReportPreview').val());
                    $('#htxtPrePublishmentDetail').val($(el).find('#htxtPrePublishmentDetail').val());
                    if("0"==$('#txtReportStat').attr('data-actstatus')){
                    	document.getElementById('lTreePublishBtn').style.display = "none";
                    	$(".rejectBtn").addClass("hidden");
                    }else{
                    	if(currentMaker==reportMaker){
                    		$(".rejectBtn").removeClass("hidden");
                    		document.getElementById('lTreePublishBtn').style.display = "inline-block";
                    	}else{
                    		$(".rejectBtn").addClass("hidden");
                    		document.getElementById('lTreePublishBtn').style.display = "none";
                    	}
                    }

                    //disableKeyFields(true);
                    if ($('#txtpanelReportType').length > 0 && stringHasValue($('#txtpanelReportType').val())) {
                        var reportTypes = $('#txtpanelReportType').val().split(",");
                        var reportQuery = $('#txtPanelReportQueryID').val().split(",");
                        var reportPreview = $('#txtpanelReportPreview').val().split("^");
                        for (var k = 0; k < reportTypes.length; k++) {
                        	if(reportTypes[k]=="T"){
                        		freeTxtPanel();
                        	}else{
                        		$('#addNewWidget').trigger('click');
                        	}
                            //setTimeout(function(){
                            	altSeq();
                            //}, 1000);
                            if (reportTypes[k] == "L") {
                                $('.grid-stack-item:eq(' + k + ') .grid-stack-item-content .objIcon a:eq(1)').trigger('click');
                            } else {
                                $('.grid-stack-item:eq(' + k + ') .grid-stack-item-content .objIcon a:eq(0)').trigger('click');
                            }
                            $('.grid-stack-item:eq(' + k + ') .grid-stack-item-content .ctn a').attr('data-type', reportTypes[k]);

                            var rQ = reportQuery[k].split("@-@");
                            
                            $('.grid-stack-item:eq(' + k + ') .grid-stack-item-content .ctn a').attr('data-tabid', rQ[0]);
                            $('.grid-stack-item:eq(' + k + ') .grid-stack-item-content .ctn a').attr('data-subreportid', rQ[1]);
                            $('.grid-stack-item:eq(' + k + ') .grid-stack-item-content .ctn a').attr('data-queryid', rQ[2]);
                            $('.grid-stack-item:eq(' + k + ') .grid-stack-item-content .ctn a').attr('data-preview', reportPreview[k]);
                            if (reportTypes[k] == "L") {
                                $('.grid-stack-item:eq(' + k + ') .grid-stack-item-content .ctn a').text("List Report");
                            } else if (reportTypes[k] == "C") {
                                $('.grid-stack-item:eq(' + k + ') .grid-stack-item-content .ctn a').text("Chart Report");
                            } else if (reportTypes[k] == "G") {
                                $('.grid-stack-item:eq(' + k + ') .grid-stack-item-content .ctn a').text("Grid Report");
                            } /*else if (reportTypes[k] == "T") {
                                $('.grid-stack-item:eq(' + k + ') .grid-stack-item-content .ctn a').text("Text Report");
                            }else if (reportTypes[k] == "S") {
                                $('.grid-stack-item:eq(' + k + ') .grid-stack-item-content .ctn a').text("Singleton Report");
                            }*/
                        }
                        $('.panelFluid #ctnTranslate').remove();
                        var cenH = $('#center').parent().height();
                        var headH = $('#VcHeader').outerHeight();
                        var rowHeight = cenH - headH;
                        $('.panelFluid').height(rowHeight);
                        document.getElementById('txtExistingRec').value = "true";
                    }
                   
                } else {
                	if(!stringHasValue(SeverityDescCheck)){
                		SeverityDescCheck="VC Report Design Failed to Fetch Data";
                	}
                    showAlert(msgVcReportDesign, SeverityDescCheck, msgErrorCode, '');
                    return false;
                }
            } else {
                showAlert(msgVcReportDesign, msgNoRecords, msgErrorCode, '');
                return false;
            }
        }
    });
}

function rgb2hex(rgb){
	 rgb = rgb.match(/^rgb?[\s+]?\([\s+]?(\d+)[\s+]?,[\s+]?(\d+)[\s+]?,[\s+]?(\d+)[\s+]?/i);
	 return (rgb && rgb.length === 4) ? "#" +
	  ("0" + parseInt(rgb[1],10).toString(16)).slice(-2) +
	  ("0" + parseInt(rgb[2],10).toString(16)).slice(-2) +
	  ("0" + parseInt(rgb[3],10).toString(16)).slice(-2) : '';
}
function fnPalletColorChange(colorCode) {
    currentColor = colorCode.value;
    if ($(".scf").length) {
        $(".scf").text(currentColor);
    } else {
        $(".colorCodes").append("<span class='palletColorHld'><span class='hexCode'>" + currentColor + " </span></span>"); //<span><input type='text' class='getPalleteColor' /></span>
    }
    $("#lightcontentQuery .hexCode").removeClass("scf");
    palletColor = $(".colorCodes").text().trim().split(" ");
}
function fnPalletColorClick(colorCode) {
    currentColor = colorCode.value;
}

function promptPopup() {
    var reportId = document.getElementById('txtreportId').value;
    var reportTitle = document.getElementById('txtReportTitle').value;
    var reportDescription = document.getElementById('txtReportDesc').value;
    var vrdStatus = $('#txtReportStat').attr("data-actstatus");

    if (stringHasValue(vrdStatus) && vrdStatus != "-1") {
        promptPopupCall(vrdStatus);
    } else {
        /*if($('#lightcontentVcCatalog').css('display')=="block"){
			$("#show_hide" ).trigger( "click" );
			return false;
		}*/

        var c = $('#lightcontentVcCatalog').attr('class');
        if (c == 'white_overlaycontent ui-draggable expand' || c == 'white_overlaycontent ui-draggable expand1' || c == 'white_overlaycontent expand' || c == 'white_overlaycontent expand1') {
            $(".slidingDiv").stop().slideToggle();
            $(this).toggleClass("expanded");

            if (screen.height <= 768) {
                $('.white_overlaycontent').toggleClass("expand1");
            } else {
                $('.white_overlaycontent').toggleClass("expand");
            }
            $('#lightcontentVcCatalog').removeAttr('style');
            $('#lightcontentVcCatalog').fadeIn("fast");
            $('#lightcontentVcCatalog').css('cursor', 'move');
            $('#lightcontentVcCatalog').css('z-index', '1002');
            var w = $('#center').parent().width();
            var aw = (w - 586) / 2;
            $('.white_overlaycontent').css('left', aw);
            $('.white_overlaycontent').css('right', aw);
        }

        var queryString = "";
        var saltToken = "<c:out value='${csrfPreventionSalt}'/>";
        queryString = "reportId=" + reportId;
        queryString = queryString + '&reportTitle=' + reportTitle;
        queryString = queryString + "&reportDescription=" + reportDescription;
        queryString = queryString + "&vrdStatus=" + vrdStatus;
        queryString=queryString+'&csrfPreventionSalt='+saltToken;

        if (ajx_req1) {
            ajx_req1.abort();
        }
        fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1 = $.ajax({
            url: 'queryPopUpVcReportDesign.html',
            type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
            async: false,
            data: queryString,
            beforeSend: function () {
                $('#lightcontentVcCatalog').fadeOut('fast');
                showProgressBar();
            },
            complete: function () {
                hideProgressBar();
                if (stringHasValue($('#lightcontentVcCatalog .slidingDiv').html().trim())) {
                    $('#lightcontentVcCatalog').removeAttr('style');
                    $('#lightcontentVcCatalog').fadeIn('fast');
                    $('#fadecontentVcCatalog').fadeIn('fast');
                    $('#lightcontentVcCatalog').css('cursor', 'move');
                    var w = $('#center').parent().width();
                    var aw = (w - 586) / 2;
                    $('.white_overlaycontent').css('left', aw);
                    $('.white_overlaycontent').css('right', aw);
                }
            },
            success: function (output) {
                if (output != "" && output != "0") {
                    var el = document.createElement('div');
                    el.innerHTML = output;
                    var recCnt = $(el).find('#txtRecodCount').val();
                    if (recCnt > 2) {
                        $('#lightcontentVcCatalog').html(output);
                    } else if (recCnt == "2") {
                        var vrd = $(el).find('#txtRecordlstVrdStatus').val();
                        promptPopupCall(vrd);
                    } else if (recCnt == "1") {
                        var vrd = $(el).find('#txtRecordlstVrdStatus').val();
                        promptPopupCall(vrd);
                    }
                } else {
                    $('#lightcontentVcCatalog').html('<p style="padding:5px;color:red;">' + msgNoRecords + '</p>');
                }
            }
        });
    }
}

function promptPopupCall(vrd) {

    var getReportId = $("#txtreportId").val();
    var reportTitle = document.getElementById('txtReportTitle').value;
    var reportDesc = document.getElementById('txtReportDesc').value;
    var vrdStatus = vrd;

    if (!stringHasValue(getReportId)) {
        showAlert("Report ID", "Please enter value for Report ID", msgErrorCode, 'txtreportId');
        return false;
    }
    $(".white_overlaycontentQuery").fadeOut("fast");
    var queryString = '';
    var saltToken = $("#txtCsrfPreventionSalt").val();
    queryString = queryString + '&reportId=' + getReportId;
    queryString = queryString + '&reportTitle=' + reportTitle;
    queryString = queryString + '&reportDescription=' + reportDesc;
    queryString = queryString + "&vrdStatus=" + vrdStatus;
    queryString=queryString+'&csrfPreventionSalt='+saltToken;

    if (ajx_req1) {
        ajx_req1.abort();
    }
    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1 = $.ajax({
        url: 'promptPopupDisplay.html?' + queryString,
        type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
        beforeSend: function () {
            showProgressBar();
        }, complete: function () {
            var mainPopUpDivHgt = $("#lightcontentQueryPropmtPop").height();
            $("#lightcontentQueryPropmtPop .slidingDivQueryPromptPop").height(mainPopUpDivHgt-25+"px");
            
/*            var promptDefSecHgt = $(".promptDefSec").height();
            var promptsDivHgt = $("#promptsDiv").height();
            var headHgt = $("#fadecontentPromptHashListPop .wowwindow-controlbarQuery").height();
            var confirmHgt = $("#fadecontentPromptHashListPop .confirmTable").height();
            var overAllWidth = $("#promptForm").width();
            var leftColWidth = $(".midCol1PromptPop").outerWidth(true);
            var rightColWidth = (overAllWidth - leftColWidth);
            var finalHgt = mainPopUpDivHgt - (promptDefSecHgt + promptsDivHgt + headHgt + confirmHgt);
            $(".midCol1PromptPop, .midCol2PromptPop, .promptsDiv").height(finalHgt + 10);
            $(".midCol2PromptPop").width(rightColWidth - 24);*/
            hideProgressBar();

            var length = $(".midCol1PromptPop > .sidebar-widget h6").length;
            var existing = $(".midCol1PromptPop > .sidebar-widget h6").attr('data-sort');
            var cntExt = 0;
            $(".midCol1PromptPop > .sidebar-widget h6").each(function (i) {
                var existing = $(this).attr('data-sort');
                if (typeof existing !== typeof undefined && existing !== false) {
                    var type = $(this).attr('data-prompttype');
                    if (type != "TREE") {
                        cntExt = cntExt + 1;
                    }
                }
            });
            if (cntExt > 0) {
                for (var k = 0; k < cntExt; k++) {
                    $('.ui-sortable').append("<tr class='sortable'></tr>");
                }
            }

            
            var maxSortingAvailable = 0;
            $(".midCol1PromptPop > .sidebar-widget h6").each(function (i) {
            	if(maxSortingAvailable<$(this).attr('data-sort'))
            		maxSortingAvailable = $(this).attr('data-sort');
            });
            
            
            $(".midCol1PromptPop > .sidebar-widget h6").each(function (i) {
                var indx = $(this).attr('data-sort');
                if(indx==undefined || indx==null || indx==""){
                	maxSortingAvailable++;
                	indx = maxSortingAvailable; 
                }
                indx = indx - 1;
                var promptType = $(this).attr('data-prompttype');
                if (promptType == "COMBO") {
                    $('.promptFieldsTbl>.ui-sortable>tr:eq(' + indx + ')').append("<td class='tdHashName'>" + $(this).find('.hashName a').text() + "</td><td class='tdSelBox'><select class='chosen-select'><option value='-1'>-Select-</option></select></td><td class='tdRemovePrompt'><span class='removePrompt'>X</span></td>");
                } else if (promptType == "LABEL" || promptType == "NTEXT" || promptType == "TEXT" || promptType == "UNTEXT" || promptType == "CALENDAR" || promptType == "MAGNIFIER") {
                    $('.promptFieldsTbl>.ui-sortable>tr:eq(' + indx + ')').append("<td class='tdHashName'>" + $(this).find('.hashName a').text() + "</td><td class='tdSelBox'><input type='text' class=' x-form-text x-form-field' style='width:210px;'></td><td class='tdRemovePrompt'><span class='removePrompt'>X</span></td>");
                } else if (promptType == "HIDDEN") {
                    $('.promptFieldsTbl>.ui-sortable>tr:eq(' + indx + ')').append("<td class='tdHashName'>" + $(this).find('.hashName a').text() + "</td><td class='tdSelBox'><input type='text' class=' x-form-text x-form-field' style='width:210px;'></td><td class='tdRemovePrompt'><span class='removePrompt'>X</span></td>");
                } else if (promptType == "RANGE") {
                    $('.promptFieldsTbl>.ui-sortable>tr:eq(' + indx + ')').append("<td colspan='3'><table><tr class='rangePrompt'><td class='tdHashName rightAlign'>" + $(this).find('.hashName a').text() + "</td><td colspan='2'></td></tr><tr class='rangePrompt'><td class='rightAlign'>From </td><td colspan='2' class='rangePrompt'><input class='x-form-text x-form-field wd95 rightAlign' type='text' /> To <input class='x-form-text x-form-field wd95 rightAlign' type='text' /><span class='removePrompt removeRange'>X</span></td></tr></table></td>");
                    //$('.promptFieldsTbl>.ui-sortable>tr:eq('+indx+')').append("<td colspan='3'><table><tr class='rangePrompt'><td class='tdHashName rightAlign'>"+$(this).find('.hashName a').text()+"</td><td colspan='2'></td></tr><tr class='rangePrompt'><td class='rightAlign'>From </td><td colspan='2'><input class='x-form-text x-form-field' type='text' style='width: 211px; text-align:right;'></td></tr><tr class='rangePrompt'><td class='rightAlign'>To</td><td colspan='2'><input class='x-form-text x-form-field' type='text' style='width: 211px; text-align:right;'><span class='removePrompt removeRange'>X</span></td></tr></table></td>");
                } else if (promptType == "TREE") {
                    $(".promptContLeft").removeClass("hidden");
                    $(".promptContRight").css({ "width": "67%", "float": "left", "right": "0" });
                    if (!$(".treeRow").length) {
                        $(".promptContLeft .treePromptTbl tbody").append("<tr class='treeRow sortable'><td class='tdHashName'>" + $(this).find('.hashName a').text() + " <span class='removePrompt removeTree'>X</span></td></tr>");
                    }
                } else {
                    $('.promptFieldsTbl>.ui-sortable>tr:eq(' + indx + ')').append("<td class='tdHashName'>" + $(this).find('.hashName a').text() + "</td><td class='tdSelBox'><input type='text' class=' x-form-text x-form-field' style='width:210px;'></td><td class='tdRemovePrompt'><span class='removePrompt'>X</span></td>");
                }
            });
            togglePromptsHldHgt();
            
            var slidingDivHgt = $("#lightcontentQueryPropmtPop .slidingDivQueryPromptPop").outerHeight();
   	 	  	var promptForm = $("#promptForm").outerHeight();
   	 	  	var promptTemplateForm = $(".promptTemplateList").outerHeight();
   	 	  	var promptFoterForm = $(".slidingDivQueryPromptPop .confirmTable").outerHeight();
   	 	  	$(".slidingDivQueryPromptPop .promptDataEntryList").height(slidingDivHgt-(promptForm+promptTemplateForm+promptFoterForm)+"px");

        }, success: function (output) {
            if (output != "" && output != "0" && output.trim() != "") {
                var el = document.createElement('div');
                el.innerHTML = output;
                var hashVarCnt = $(el).find('#hTxtHashArrayCount').val();
                var promptExists = $(el).find('#promptExists').val();
                if (hashVarCnt > 0) {
                    $('#lightcontentQueryPropmtPop').html(output);
                    $("#lightcontentQueryPropmtPop").fadeIn("fast");
                    if ($('body > #commonOverlay').length == "0") {
                        $('body').append('<div id="commonOverlay" style="z-index:22 !important;"></div>');
                    }
                    if (promptExists == true || promptExists == "true") {
                        $('.modPrompt').fadeIn("fast");
                        $('.cfmPrompt').fadeOut("fast");
                    } else {
                        $('.cfmPrompt').fadeIn("fast");
                        $('.modPrompt').fadeOut("fast");
                    }
                } else {
                    showAlert("Report Prompts", msgNoRecords, msgErrorCode, '');
                    return false;
                }
            } else {
                showAlert("Report Prompts", msgNoRecords, msgErrorCode, '');
                return false;
            }
        }
    });
}

function fnList(obj) {
    var seq = $(obj).attr('data-seq');
    $(obj).find('i').css('color', '#23a0cf');
    $('#chart' + seq).find('i').css('color', '#000');
    $('#grid' + seq).find('i').css('color', '#000');
    $('#singleton' + seq).find('i').css('color', '#000');
    $('#panelSeq' + seq).attr('data-type', 'L');
    $(obj).parents('.objIcon').find(".vcHeadIconsPanel").removeClass("reptType");
    $(obj).addClass("reptType");
    //$(".prevSec").hide();
    $('#panelSeq' + seq).text("List Report");
    if($(".listPrevSec").length){
    	$(".listPrevSec").show();
    }
}
function fnChart(obj) {
    var seq = $(obj).attr('data-seq');
    $(obj).find('i').css('color', '#23a0cf');
    $('#list' + seq).find('i').css('color', '#000');
    $('#grid' + seq).find('i').css('color', '#000');
    $('#singleton' + seq).find('i').css('color', '#000');
    $('#panelSeq' + seq).attr('data-type', 'C');
    $(obj).parents('.objIcon').find(".vcHeadIconsPanel").removeClass("reptType");
    $(obj).addClass("reptType");
    //$(".prevSec").hide();
    $('#panelSeq' + seq).text("Chart Report");
    if($(".chartPrevSec").length){
    	$(".chartPrevSec").show();
    }
}
function fnGrid(obj) {
    var seq = $(obj).attr('data-seq');
    $(obj).find('i').css('color', '#23a0cf');
    $('#list' + seq).find('i').css('color', '#000');
    $('#chart' + seq).find('i').css('color', '#000');
    $('#singleton' + seq).find('i').css('color', '#000');
    $('#panelSeq' + seq).attr('data-type', 'G');
    $(obj).parents('.objIcon').find(".vcHeadIconsPanel").removeClass("reptType");
    $(obj).addClass("reptType");
    //$(".prevSec").hide();
    $('#panelSeq' + seq).text("Grid Report");
    if($(".gridPrevSec").length){
    	$(".gridPrevSec").show();
    }
}
function togglePromptsHldHgt() {
    if ($("#scalingFactor").is(":checked")) {
        $(".promptCont").css({ "height": "100%" });
        $(".promptContLeft, .promptContRight").css({ "height": "93%" });
        $(".hashTreeArea").css({ "height": "95%", "top": "9px" });
        $("#rept_top").fadeIn("fast");
        $('#scalingFactor').trigger("liszt:updated");
    } else {
        $("#rept_top").fadeOut("fast", function () {
            $(".promptCont").css({ "height": "100%" });
            $(".promptContLeft, .promptContRight").css({ "height": "100%" });
            $(".hashTreeArea").css({ "height": "96%", "top": "8px" });
        });
    }
}
function fnToggleBtns() {
    if ($("#selSubTotal option").length >= 2) {
        $(".addToSel").hide();
        $(".addSubTotal").show();
    } else {
        $(".addToSel").show();
        $(".addSubTotal").hide();
    }
}
/*Chart*/
var getProperty = "";
var countDrop = 0;
var getDataCol = "";
var dataColArr = [];
var mailDataColLi = "";
var colType = "";
var existingDataColsArr = [];
var existingCapColsArr = [];
$("#lightcontentQuery").on("mousedown", " #queryDivCon td", function () {
    getProperty = $(this).text().trim();
});
$("#lightcontentQuery").on("mousedown", "table .drag-source", function () {
    getDataCol = "";
    getDataCol = $(this).text().trim();
    if ($(this).hasClass("mIcon") == true) {
        colType = "ME"
    }
    else {
        colType = "DI"
    }
});
$("html").on("dragover", function (event) {
    event.preventDefault();
    event.stopPropagation();
});
$('html').on('dragenter', function (event) {
    event.preventDefault();
    event.stopPropagation();
})
$("html").on("dragleave", function (event) {
    event.preventDefault();
    event.stopPropagation();
    countDrop = 0;
});

$("html").on("drop", function (event) {
    event.preventDefault();
    event.stopPropagation();
    var tarElem = event.target;
    var curTarElem = event.srcElement;
    var defaultMeasure = $("#measuresList").val();
    var isDefaulTMeasure = false;
    if(defaultMeasure == getDataCol){
    	isDefaulTMeasure = true;
    }
    /*****************************************/
    /********** Chart drag and drop **********/
    /*****************************************/
    existingProps = [];
    $("ul.prop-ul li").each(function (i) {
        var thisVal = $("a span:eq(0)", this).text();
        existingProps.push(thisVal);
    });
    countDrop = countDrop + 1;
    var columnTypeFullName = "Dimension";
    var chartAggregateDropDown = aggrigateFunctionOptionString;
    if (countDrop == 1) { 

        if ($(tarElem).hasClass('card-body') == true) {
        	var data_column_type = $(tarElem).parent().attr("data-column_type");
        	var is_multi_column_type = $(tarElem).parent().attr("data-multi_column_type");
        	var columnLength = $(tarElem).find(".prop-ul>li").length;
        	if(data_column_type=="M"){
        		columnTypeFullName = "Measure";
        	}
//        	if(colType == data_column_type){
        	if((colType=="ME" && data_column_type=="M") || (colType=="DI" && data_column_type=="D")){
        		if(is_multi_column_type=="N" && columnLength >= 1){
        			$.msgBox({
                        content: "Multiple columns are not allowed for this chart.",
                        type: "error"
                    });
                    return false;
                }else{
                    if (($(tarElem).parent().hasClass('y_axis') && colType=="ME") || $.inArray(getProperty, existingProps) == -1) {
                        if(colType=="ME"){
                        	if($(tarElem).parent().hasClass('y_axis')){
	                            $(tarElem).find("ul").append("<li><a><span>" + getProperty + "</span>"+chartAggregateDropDown+"<span class='removeProp'>X</span></a></li>");
	                            //$(tarElem).find("ul select option:eq(0)").remove();
	                            $(tarElem).find("ul select.aggregateSelect").val("SUM");
                        	}else{
                        		$(tarElem).find("ul").append("<li><a><span>" + getProperty + "</span><span class='removeProp'>X</span></a></li>");
                    		}
                        }else
                            $(tarElem).find("ul").append("<li><a><span>" + getProperty + "</span><span class='removeProp'>X</span></a></li>");
                    } else {
                        $.msgBox({
                            content: "Property already exists.",
                            type: "error"
                        });
                        return false;
                    }
        		}
        	}else if(data_column_type=="B"){
        		if ($.inArray(getProperty, existingProps) == -1) {
        			$(tarElem).find("ul").append("<li><a><span>" + getProperty + "</span><span class='removeProp'>X</span></a></li>");
        			if($(tarElem).parent().hasClass('y_axis')){
        				$(tarElem).find("ul select.aggregateSelect").val("SUM");
        			}
        		}
        	}else{
        		$.msgBox({
                    content: "Only " + columnTypeFullName + " allowed in this section.",
                    type: "error"
                });
                return false;
            }
        } else if ($(tarElem).parents('.card-body').length) {
        	var data_column_type = $(tarElem).parents(".card").attr("data-column_type");
        	var is_multi_column_type = $(tarElem).parents().attr("data-multi_column_type");
        	var columnLength = $(tarElem).parents('.card-body').find(".prop-ul>li").length;
        	if(data_column_type=="M"){
        		columnTypeFullName = "Measure";
        	}
//        	if(colType == data_column_type){
        	if((colType=="ME" && data_column_type=="M") || (colType=="DI" && data_column_type=="D")){
        		if(is_multi_column_type=="N" && columnLength >= 1){
        			$.msgBox({
                        content: "Multiple columns are not allowed for this axis.",
                        type: "error"
                    });
                    return false;
                }else{
                    if ($.inArray(getProperty, existingProps) == -1) {
                        if(colType=="ME"){
                        	if($(tarElem).parents('.card').hasClass("y_axis")){
                        		$(tarElem).parents('.card-body').find("ul").append("<li><a><span>" + getProperty + "</span>"+chartAggregateDropDown+"<span class='removeProp'>X</span></a></li>");
                        		//$(tarElem).parents('.card-body').find("ul select option:eq(0)").remove();
                            	$(tarElem).parents('.card-body').find("ul select.aggregateSelect").val("SUM");
                            }else{
                            	$(tarElem).parents('.card-body').find("ul").append("<li><a><span>" + getProperty + "</span><span class='removeProp'>X</span></a></li>");
                            }
                        }else
                            $(tarElem).parents('.card-body').find("ul").append("<li><a><span>" + getProperty + "</span><span class='removeProp'>X</span></a></li>");
                    } else {
                        $.msgBox({
                            content: "Property already exists.",
                            type: "error"
                        });
                        return false;
                    }
        		}
        		
        	}else if(data_column_type=="B"){
        		if ($.inArray(getProperty, existingProps) == -1) {
        			$(tarElem).parents('.card-body').find("ul").append("<li><a><span>" + getProperty + "</span><span class='removeProp'>X</span></a></li>");
        			if($(tarElem).parents('.card').hasClass("y_axis")){
        				$(tarElem).parents('.card-body').find("ul select.aggregateSelect").val("SUM");	
        			}
        			
        		}
        	}else{
        		$.msgBox({
                    content: "Only " + columnTypeFullName + " allowed in this section.",
                    type: "error"
                });
                return false;
            }
        } else if ($(tarElem).parent('.card').length) {
        	var data_column_type = $(tarElem).parent(".card").attr("data-column_type");
        	var is_multi_column_type = $(tarElem).parent('.card').attr("data-multi_column_type");
        	var columnLength = $(tarElem).parent('.card').find(".prop-ul>li").length;
        	if(data_column_type=="M"){
        		columnTypeFullName = "Measure";
        	}
//        	if(colType == data_column_type){
        	if((colType=="ME" && data_column_type=="M") || (colType=="DI" && data_column_type=="D")){
        		if(is_multi_column_type=="N" && columnLength >= 1){
        			$.msgBox({
                        content: "Multiple columns are not allowed for this axis.",
                        type: "error"
                    });
                    return false;
                }else{
                    if ($.inArray(getProperty, existingProps) == -1) {
                        if(colType=="ME"){
                        	if($(tarElem).parent('.card').hasClass("y_axis")){
	                            $(tarElem).parent('.card').find("ul").append("<li><a><span>" + getProperty + "</span>"+chartAggregateDropDown+"<span class='removeProp'>X</span></a></li>");
	                            //$(tarElem).parent('.card').find("ul select option:eq(0)").remove();
	                            $(tarElem).parent('.card').find("ul select.aggregateSelect").val("SUM");
                        	}else{
                        		$(tarElem).parent('.card').find("ul").append("<li><a><span>" + getProperty + "</span><span class='removeProp'>X</span></a></li>");
                        	}
                        }else
                            $(tarElem).parent('.card').find("ul").append("<li><a><span>" + getProperty + "</span><span class='removeProp'>X</span></a></li>");
                    } else {
                        $.msgBox({
                            content: "Property already exists.",
                            type: "error"
                        });
                        return false;
                    }
        		}
        	}else if(data_column_type=="B"){
        		if ($.inArray(getProperty, existingProps) == -1) {
        			$(tarElem).parent('.card').find("ul").append("<li><a><span>" + getProperty + "</span><span class='removeProp'>X</span></a></li>");
        			if($(tarElem).parent('.card').hasClass("y_axis")){
        				$(tarElem).parent('.card').find("ul select.aggregateSelect").val("SUM");	
        			}
        		}
        	}else{
        		$.msgBox({
                    content: "Only " + columnTypeFullName + " allowed in this section.",
                    type: "error"
                });
                return false;
            }
        }
    }
    
    var isExistingCapCol = true;
    /*****************************************/
    /********** Grid drag and drop **********/
    /*****************************************/
    var emptyTrTextArray = [];
    $(".emptyTrPlaceholderText").each(function(){
    	var currentEmptyTrText = $(this).text();
    	emptyTrTextArray.push(currentEmptyTrText);
    });
    if ($(tarElem).hasClass('dropDataCol') == true || $(tarElem).hasClass('dropDataColUl') == true || $(tarElem).parents("#dropDataColUl").hasClass('dropDataColUl') == true || $(tarElem).parent().hasClass('dropDataColUl') == true) {
        var emptyParentLiHtml = "<li class='parentLi'><a href='javascript:;' class='toggleLi'><i class='fa fa-plus-square'></i><a/> <span class='dataColLevel'>Drop to Create New Level</span><a href='javascript:;' class='removeLi'><i class='fa fa-times'></i></a><ul class='childUl'></ul></li>";
        var isExistingDataCol = "";
        if ($(tarElem).hasClass('parentLi') == true && getDataCol != "") {
            existingDataColsArr = [];
            existingCapColsArr = [];
            $(tarElem).find(".dataColName").each(function () {
                var thisDataColText = $(this).text().trim();
                existingDataColsArr.push(thisDataColText);
            });
            $("#dropCapColUl .capParentLi").find(".colName").each(function () {
                var thisCaptionColText = $(this).text().trim();
                existingCapColsArr.push(thisCaptionColText);
            });
            isExistingCapCol = $.inArray(getDataCol, existingCapColsArr) == -1;
            isExistingDataCol = $.inArray(getDataCol, existingDataColsArr) == -1;
            if (isExistingDataCol == true && isExistingCapCol == true) { // && isDefaulTMeasure == false
                $(tarElem).children("ul.childUl").append("<li class='childLi'><span class='dataColName'>" + getDataCol + "</span> <a href='javascript:;' class='removeLi'><i class='fa fa-times'></i></a></li>");
                $(tarElem).find('.dataColLevel').text('Level');
                $(tarElem).children("ul.childUl").show("fast", function(){
                	if(!$(tarElem).find(".toggleLi i").hasClass("fa-minus-square")){
                		$(tarElem).find(".toggleLi i").toggleClass("fa-minus-square");	
                	}
                	
                });
                fnOnTreeChange();
            }else {
                $.msgBox({
                	title: "VC Report Design - Property Exists",
                	content: "Property already exists",
                	type: "error",
                	afterClose: function () {
                		
                	}
                });
            }
        }else if ($(tarElem).parent("li").hasClass('parentLi') == true && getDataCol != "") {
            existingDataColsArr = [];
            existingCapColsArr = [];
            $(tarElem).parent("li").find(".dataColName").each(function () {
                var thisDataColText = $(this).text().trim();
                existingDataColsArr.push(thisDataColText);
            });
            $("#dropCapColUl .capParentLi").find(".colName").each(function () {
                var thisCaptionColText = $(this).text().trim();
                existingCapColsArr.push(thisCaptionColText);
            });
            isExistingCapCol = $.inArray(getDataCol, existingCapColsArr) == -1;
            isExistingDataCol = $.inArray(getDataCol, existingDataColsArr) == -1;
            if (isExistingDataCol == true && isExistingCapCol == true) { // && isDefaulTMeasure == false
                //$(tarElem).parent("li").children("ul.childUl").append("<li class='childLi'><span class='dataColName'>" + getDataCol + "</span> <a href='javascript:;' class='removeLi'><i class='fa fa-times'></i></a></li>");
                $(tarElem).parent("li").parent("ul").append(emptyParentLiHtml);
                $(tarElem).parent("li").parent().children('li:last').find('ul.childUl').append("<li class='childLi'><span class='dataColName'>" + getDataCol + "</span> <a href='javascript:;' class='removeLi'><i class='fa fa-times'></i></a></li>");
                $(tarElem).parent("li").parent().children('li:last').find('.dataColLevel').text('Level');
                /*$(tarElem).parent("li").children("ul.childUl").show("fast", function(){
                	if(!$(tarElem).parent().find(".toggleLi i").hasClass("fa-minus-square")){
                		$(tarElem).parent().find(".toggleLi i").toggleClass("fa-minus-square");	
                	}
                });*/
                fnOnTreeChange();
            }else {
            	$.msgBox({
                	title: "VC Report Design - Property Exists",
                	content: "Property already exists",
                	type: "error",
                	afterClose: function () {
                		
                	}
                });
            }
        }else if ($(tarElem).parents("li").hasClass('parentLi') == true && getDataCol != "") {
            existingDataColsArr = [];
            existingCapColsArr = [];
            $(tarElem).parents("li").find(".dataColName").each(function () {
                var thisDataColText = $(this).text().trim();
                existingDataColsArr.push(thisDataColText);
            });
            $("#dropCapColUl .capParentLi").find(".colName").each(function () {
                var thisCaptionColText = $(this).text().trim();
                existingCapColsArr.push(thisCaptionColText);
            });
            isExistingCapCol = $.inArray(getDataCol, existingCapColsArr) == -1;
            isExistingDataCol = $.inArray(getDataCol, existingDataColsArr) == -1;
            if (isExistingDataCol == true && isExistingCapCol == true) { // && isDefaulTMeasure == false
                $(tarElem).parents("li").children("ul.childUl").append("<li class='childLi'><span class='dataColName'>" + getDataCol + "</span> <a href='javascript:;' class='removeLi'><i class='fa fa-times'></i></a></li>");
                $(tarElem).parents("li").find('.dataColLevel').text('Level');
                $(tarElem).parents("li").children("ul.childUl").show("fast", function(){
                	if(!$(tarElem).parents("li").find(".toggleLi i").hasClass("fa-minus-square")){
                		$(tarElem).parents("li").find(".toggleLi i").toggleClass("fa-minus-square");
                	}
                });
                fnOnTreeChange();
            }else {
            	$.msgBox({
                	title: "VC Report Design - Property Exists",
                	content: "Property already exists",
                	type: "error",
                	afterClose: function () {
                		
                	}
                });
            }
        }
        /*if ($(".parentLi:first-child>ul.childUl>li").length) {
            //$("#dropDataColUl>li:eq(0)").before(emptyParentLiHtml);
            $("#dropDataColUl").append(emptyParentLiHtml);
        }*/
        $(".dataColLevel").each(function(i){
            if(i>0){
                $(this).text("Level" + i);
                if(!$(this).parent("li").find(".blankRow").length){
                    $(this).after('<label class="ml10">Empty Row <input type="checkbox" class="blankRow" data-checkboxindex="'+i+'" /></label> <span class="blankRowTextTri"><input type="text" class="blankRowText" ><a href="javascript:;" class="addTextInBlankRow" title="Add text in blank row" placeholder="Add text in blank row"><i class="fa fa-check" aria-hidden="true"></i></a></span>');	
                }
            	
            }
        });
        var dropDataColHeight = $("#dropDataCol").height();
        var dropDataColHeadingHgt = $(".dropDataCol>h2").outerHeight(true);
        var dropDataColUlFirstLiHgt = $(".dropDataColUl>li:eq(0)").height();
        var finaldropDataColUlHgt = dropDataColHeight - (dropDataColHeadingHgt+dropDataColUlFirstLiHgt);
        $(".dropDataColUl").height(finaldropDataColUlHgt+20);
        //tabPreview();
        $("#gridPreviewIcon").trigger("click");
        getDataCol = "";
        
    }
    if ($(tarElem).hasClass('tree') == true || $(tarElem).hasClass('dropCapColUl') == true || $(tarElem).parents("#dropCapColUl").hasClass('dropCapColUl') == true || $(tarElem).parent().hasClass('dropCapColUl') == true) {
        var emptyParentLiHtml = "<li class='capParentLi'><a href='javascript:;' class='toggleLi'><i class='fa fa-plus-square'></i><a/> <span class='capColLevel'>...</span><a href='javascript:;' class='removeLi'><i class='fa fa-times'></i></a><ul class='capChildUl'></ul></li>";
        var tarText = $(tarElem).text();
        if ($(curTarElem).hasClass('capParentLi') == true && getDataCol != "" || $(tarElem).hasClass('capParentLi') == true && getDataCol != "") {
        	existingDataColsArr = [];
            existingCapColsArr = [];
            $(tarElem).children(".capChildLi1").each(function () {
                var thisCapColText = $(this).children("span").text().trim();
                existingCapColsArr.push(thisCapColText);
            });
            $("#dropDataColUl").find(".dataColName").each(function () {
                var thisDataColText = $(this).text().trim();
                existingDataColsArr.push(thisDataColText);
            });
            isExistingCapCol = $.inArray(getDataCol, existingCapColsArr) == -1;
            isExistingDataCol = $.inArray(getDataCol, existingDataColsArr) == -1;
            if (isExistingDataCol == true && isExistingCapCol == true) { // && isDefaulTMeasure == false
            	fnOnTreeChange();
                $(tarElem).append("<li class='capChildLi capChildLi1 lastChild' data-colType=" + colType + "><span class='colName'>" + getDataCol + "</span><a href='javascript:;' class='removeLi' style='display: none;'><i class='fa fa-times'></i></a><ul></ul></li>"); //<i class='fa fa-plus-square-o' aria-hidden='true'></i>
                if ($(tarElem).children("ul").find("li").length) {
                	if(!$(tarElem).parent().find(".gridTreeExpand").length){
                		$(tarElem).prepend('<i class="fa fa-plus-square gridTreeExpand" id="gridTreeExpand" aria-hidden="true"></i>');	
                	}
                	if(!$(tarElem).parent().find(".gridTreeCollapse").length){
                		$(tarElem).prepend('<i class="fa fa-minus-square gridTreeCollapse" id="gridTreeCollapse" aria-hidden="true"></i>');
                	}
                    $(tarElem).removeClass("lastChild");
                    $(tarElem).children().slideDown();
                    $(tarElem).children(".gridTreeExpand").hide();
                }
            } else {
            	$.msgBox({
                	title: "VC Report Design - Property Exists",
                	content: "Property already exists",
                	type: "error",
                	afterClose: function () {
                		
                	}
                });
            }
        } else if ($(tarElem).hasClass('capChildLi1') == true && getDataCol != "" || $(tarElem).hasClass('capChildLi1') == true && getDataCol != "") {
            existingCapColsArr = [];
            existingDataColsArr = [];
            if($(tarElem).children(".colName").text() !=defaultMeasure){
            	if($(tarElem).parents(".capChildLi").length){
            		var currentParentsCol = $(tarElem).parents(".capChildLi").children("span.colName").text().trim();
                	existingCapColsArr.push(currentParentsCol);
            		$(tarElem).parents(".capChildLi").find("li.capChildLi1").each(function () {
                        var thisCapColText = $(this).children("span").text().trim();
                        existingCapColsArr.push(thisCapColText);
                    });
            	}else{
            		var currentParentsCol = $(tarElem).parent(".capChildLi").children("span.colName").text().trim();
                	existingCapColsArr.push(currentParentsCol);
            		$(tarElem).parent(".capChildLi").find("li.capChildLi1").each(function () {
                        var thisCapColText = $(this).children("span").text().trim();
                        existingCapColsArr.push(thisCapColText);
                    });
            	}
            	
	            $("#dropDataColUl").find(".dataColName").each(function () {
	                var thisDataColText = $(this).text().trim();
	                existingDataColsArr.push(thisDataColText);
	            });
	            isExistingCapCol = $.inArray(getDataCol, existingCapColsArr) == -1;
	            isExistingDataCol = $.inArray(getDataCol, existingDataColsArr) == -1;
	            if (isExistingDataCol == true && isExistingCapCol == true) { // && isDefaulTMeasure == false
	            	fnOnTreeChange();
	                $(tarElem).children("ul").append("<li class='capChildLi1 lastChild' data-colType=" + colType + "><span class='colName'>" + getDataCol + "</span><a href='javascript:;' class='removeLi' style='display: none;'><i class='fa fa-times'></i></a><ul></ul></li>"); //<i class='fa fa-plus-square-o' aria-hidden='true'></i>
	                if ($(tarElem).children("ul").find("li").length) {
	                	if(!$(tarElem).parent().find(".gridTreeExpand").length){
	                		$(tarElem).prepend('<i class="fa fa-plus-square gridTreeExpand" id="gridTreeExpand" aria-hidden="true"></i>');
	                	}
	                	if(!$(tarElem).parent().find(".gridTreeCollapse").length){
	                		$(tarElem).prepend('<i class="fa fa-minus-square gridTreeCollapse" id="gridTreeCollapse" aria-hidden="true"></i>');
	                	}
	                    $(tarElem).removeClass("lastChild");
	                    $(tarElem).children().slideDown();
	                    $(tarElem).children(".gridTreeExpand").hide();
	                }
	            } else {
	            	$.msgBox({
	                	title: "VC Report Design - Property Exists",
	                	content: "Property already exists",
	                	type: "error",
	                	afterClose: function () {
	                		
	                	}
	                });
	            }
            
            }
        } else if ($(curTarElem).parent().hasClass('capChildLi1') == true && getDataCol != "" || $(tarElem).parent().hasClass('capChildLi1') == true && getDataCol != "") {
            existingCapColsArr = [];
            existingDataColsArr = [];
            if($(tarElem).parent().children(".colName").text() !=defaultMeasure){
            	var currentParentsCol = $(tarElem).parents(".capChildLi").children("span.colName").text().trim();
            	existingCapColsArr.push(currentParentsCol);
	            $(tarElem).parents(".capChildLi").find("li.capChildLi1").each(function () {
	                var thisCapColText = $(this).children("span").text().trim();
	                existingCapColsArr.push(thisCapColText);
	            });
	            $("#dropDataColUl").find(".dataColName").each(function () {
	                var thisDataColText = $(this).text().trim();
	                existingDataColsArr.push(thisDataColText);
	            });
	            isExistingCapCol = $.inArray(getDataCol, existingCapColsArr) == -1;
	            isExistingDataCol = $.inArray(getDataCol, existingDataColsArr) == -1;
	            if (isExistingDataCol == true && isExistingCapCol == true) { // && isDefaulTMeasure == false
	            	fnOnTreeChange();
	                $(tarElem).parent().children("ul").append("<li class='capChildLi1 lastChild' data-colType=" + colType + "><span class='colName'>" + getDataCol + "</span><a href='javascript:;' class='removeLi' style='display: none;'><i class='fa fa-times'></i></a><ul></ul></li>"); //<i class='fa fa-plus-square-o' aria-hidden='true'></i>
	                if ($(tarElem).parent().children("ul").find("li").length) {
	                	if(!$(tarElem).parent().find(".gridTreeExpand").length){
	                		$(tarElem).parent().prepend('<i class="fa fa-plus-square gridTreeExpand" id="gridTreeExpand" aria-hidden="true"></i>');
	                	}if(!$(tarElem).parent().find(".gridTreeCollapse").length){
	                		$(tarElem).parent().prepend('<i class="fa fa-minus-square gridTreeCollapse" id="gridTreeCollapse" aria-hidden="true"></i>');
	                	}
	                    $(tarElem).parent().removeClass("lastChild");
	                    $(tarElem).parent().children().slideDown();
	                    $(tarElem).parent().children(".gridTreeExpand").hide();
	                }
	            } else {
	            	$.msgBox({
	                	title: "VC Report Design - Property Exists",
	                	content: "Property already exists",
	                	type: "error",
	                	afterClose: function () {
	                		
	                	}
	                });
	            }
	        }
        }
        //tabPreview();
        $("#gridPreviewIcon").trigger("click");
    }
    getDataCol = "";
    $(".blankRow").each(function(ind){
    	if($(this).is(":checked")){
    		$(".emptyTr").eq(ind).show();
    		$("#dataColTbl tr").each(function(i){
    			if($(this).is(":visible")){
    				$(".captionTempTable").each(function(j){
    					$(this).find("tr").eq(i).show();
    				});
    			}
    		});
    	}else{
    		$(".emptyTr").eq(ind).hide();
    		$("#dataColTbl tr").each(function(i){
    			if(!$(this).is(":visible")){
    				$(".captionTempTable").each(function(j){
    					$(this).find("tr").eq(i).hide();
    				});
    			}
    		});
    	}
    });
    
    var emptyTrPlaceholderTextLength = $(".emptyTrPlaceholderText").length;
    var emptyTrTextArrayLength = emptyTrTextArray.length
    for(i=emptyTrPlaceholderTextLength; i>0; i--){
    	$(".emptyTrPlaceholderText").eq(i).text(emptyTrTextArray[i-1]);
    }
});
/*Check all previous checkboxes in grid property starts*/
$("#lightcontentQuery").on("click", ".baseCols", function(){
	$(this).parent().prevAll(".baseColsLabel").find(".baseCols").prop("checked", true);
});

$("#lightcontentQuery").on("click", ".captionCols", function(){
	$(this).parent().prevAll(".captionColsLabel").find(".captionCols").prop("checked", true);
});
/*Check all previous checkboxes in grid property ends*/

$(".panelFluid").on("click", ".panelTitleCheck", function(){
	if($(this).is(":checked")){
		var thisText = $(this).parent().prev(".panelTitle").text().trim();
		$(this).parents(".grid-stack-item-content").children(".ctn").find("a").attr("data-paneltitle", thisText);
	}else{
		$(this).parents(".grid-stack-item-content").children(".ctn").find("a").attr("data-paneltitle", "");
	}
});
$("#lightcontentQuery").on("click", ".openGridSortPop", function(){
	$(".colIndProp").fadeIn("10", function(){
		$(".colIndProp").css({"background":"lighblue", "height":"100%", "width":"93%"});
	});
});

$("#lightcontentQuery").on("click", ".grandtotalFlag", function(){
   if($('.grandtotalFlag').prop("checked") ==true){
	   $('.grandTotalTxt').css('display','inline-block');
	   $('#txtGrandTotalGrid').val('');
   }else{
	   $('.grandTotalTxt').css('display','none');
	   $('#txtGrandTotalGrid').val('');
   }
});

$("#lightcontentQuery").on("click", "#dataColTbl tr td", function(){
    var thisTrIndex = $(this).parent().index();
    if($(this).text()!="" && $(this).html()!="&nbsp;"){
        $("#lightcontentQuery").find("td.highlightCell").removeClass("highlightCell");
        $(".captionTempTable").removeClass("activecaptionTempTable");
        $(this).parent("tr").children("td").each(function(){
            $(this).addClass("highlightCell");
        });
        $(".captionTempTable").each(function(){
            $(this).find("tr").eq(thisTrIndex).children("td").addClass("highlightCell");
        });	
        //$(".gridPropertiesPop").toggleClass("toggleProp");
        /*$(".summaryFilteringLbl").css("opacity", "1");
        $(".summaryFilteringFlag").attr("disabled", false);*/
    }else{
        $("#lightcontentQuery").find("td.highlightCell").removeClass("highlightCell");
        $(".captionTempTable").removeClass("activecaptionTempTable");
    }
});

/*********************************************/
/*******Insert remove empty row in grid*******/
/*********************************************/
$("#lightcontentQuery").on("click", ".blankRow", function(){
    var checkedCheckBoxIndex = $(this).parent().parent().index();//.attr("data-checkboxindex");
    var baseColTrLength = $(".baseColTr").length;
    var emptyTrLength = $(".emptyTr:visible").length;
    var totalVisibleGridRows = baseColTrLength + emptyTrLength;
    fnOnTreeChange();
    if($(this).is(":checked")){
        $("tr.emptyTr").eq(checkedCheckBoxIndex-1).show();
        $("#dataColTbl tr").each(function(i){
			if($(this).is(":visible")){
				$(".captionTempTable").each(function(j){
					$(this).find("tr").eq(i).show();
				});
			}
		});
    }else{
    	$(".emptyTrInTransposeTbl td").removeClass("highlightCell");
        $("tr.emptyTr").eq(checkedCheckBoxIndex-1).hide();
        $("#dataColTbl tr").each(function(i){
			if(!$(this).is(":visible")){
				$(".captionTempTable").each(function(j){
					$(this).find("tr").eq(i).hide();
				});
			}
		});
    }
    /*for(i=0; i<totalVisibleGridRows; i++){
    	if($("tr.emptyTr").eq(totalVisibleGridRows).is(":visible")){
    	}
    	$(".captionTempTable").each(function(){
    		$(this).find(".emptyTrInTransposeTbl").eq(i).show();
    	});
    }*/
});
/*********************************************/
/******** Insert text into blank row *********/
/*********************************************/
var getActualTrText = "";
$("#lightcontentQuery").on("dblclick", ".emptyTrPlaceholderText", function(){
	clearSelection();
	getActualTrText = $(this).text();
	$(this).attr("contentEditable", true);
	$(this).text("");
	$(this).focus();
});
$("#lightcontentQuery").on("blur", ".emptyTrPlaceholderText", function(){
	$(this).attr("contentEditable", false);
	if($(this).text()==""){
		$(this).text(getActualTrText);
	}
});

function clearSelection() {
    if(document.selection && document.selection.empty) {
        document.selection.empty();
    } else if(window.getSelection) {
        var sel = window.getSelection();
        sel.removeAllRanges();
    }
}
var captionGridTableIndex = "";
var rowLevelHtmlHold = "";
var rowLevelHtmlHold = "";
var finalGridRowXmlStr = "";
var uniqueId  = "";
//var aggregateSelectBox = '<select class="aggregateSelect"><option value="SUM">Sum</option><option value="AVG">Avg</option></select>';
var aggregateSelectBox = aggrigateFunctionOptionString;
var scalingAggregateSelectBox = "<select><option value='1'>1</option><option value='10'>10</option><option value='100'>100</option><option value='1000'>1000</option><option value='100000'>100000</option></select>";
var sortingAggregateSelectBox = "<select><option value='asc'>Asc</option><option value='desc'>Desc</option></select>";
var propertyAggregateSelectBox = "<select><option value='left'>Left</option><option value='right'>Right</option><option value='center'>Center</option></select>";
var propertyAggregateSelectBox1 = "<select><option value='upper'>UPPER</option><option value='lower'>LOWER</option><option value='initcap'>INITCAP</option></select>";
var propertyAggregateSelectBox2 = "<select><option value='10px'>10</option><option value='12px'>12</option><option value='14px'>14</option><option value='16px'>16<option></select>";
var propertyAggregateInputBox1 ="<input class='jscolor x-form-text x-form-field' id='txtAggColColor' type='text' value='000000' style='width:100px;'>";
var propertyAggregateInputBox2 ="<input class='jscolor x-form-text x-form-field' id='txtAggColBgColor' type='text' value='FFFFFF' style='width:100px;'>";

var subtotalAggregateSelectBox = "<input type='checkbox'>";
var grandtotalAggregateSelectBox = "<input type='checkbox'>";
var summaryfilterAggregateSelectBox = "<textarea rows='10' cols='100'></textarea>";
var detailedfilterAggregateSelectBox = "<textarea rows='10' cols='100'></textarea>";

$("#lightcontentQuery").on("click", ".baseColTr", function () {
	$('#sortingAllCols').html('');
	$('#propertyAllCols').html('');
	$("tbody#queryDivCon tr").each(function(){
		var currentColText = $(this).find("td > a > span").text().trim();
		$('#sortingAllCols').append("<option value='"+currentColText+"'>"+currentColText+"</option>");
		$('#propertyAllCols').append("<option value='"+currentColText+"'>"+currentColText+"</option>");
    });
	 $(".sibElementsH:eq(0)").css("display","none");
     $(".sibElementsH:eq(1)").css("display","none");
     $(".sibElementsH:eq(4)").css("display","none");
     $(".sibElements:eq(0)").css("display","none");

	$(".grid_property_overlay").show();
	$(".distinctFlag").prop("checked", false);
	$(".grandtotalFlag").prop("checked", false);
	$(".grandTotalTxt").css("display", "none");
	$("#txtGrandTotalGrid").val('');
    captionGridTableIndex = $(this).index();
    $(".baseColTr").removeClass("activebaseColTr");
    $("#lightcontentQuery").find("table.activecaptionTempTable").removeClass("activecaptionTempTable");
    $(this).addClass("activebaseColTr");
    var thisId = $(this).attr("id");
    uniqueId = "htxt" + thisId + "Prop";
    var gridPropXmlFormationStr = "";
    var gridPropRowLevelStr = "";
    if ($(".gridPropertiesPop").hasClass("toggleProp") == false) {
        $(".gridPropertiesPop").addClass("toggleProp");
    }
    $(".chooseDetailedFilter").trigger('click');
    var rowXmlStr_latest = "";
    var colXmlStr_latest = "";
    //////////////////////////////////////////////////////
    /********** Form updated Row XML string ************/
    ////////////////////////////////////////////////////
    if ($("#lightcontentQuery #" + uniqueId).length && isDomChanged == false) {
        finalGridRowXmlStr = $("#" + uniqueId).val();
        fnGridPropXmlToHtmlConversion();
        //$("input[name=totColumnFlag]").eq(0).trigger("click");
    }else if(isDomChanged == true){
    	var chkId = uniqueId+"_DomChk";
    	if ($("#lightcontentQuery #" + chkId).length){
    		if ($("#lightcontentQuery #" + uniqueId).length){
    			finalGridRowXmlStr = $("#" + uniqueId).val();
    		}else{
    			fnFormXmlForRowAndColumn();
    			$("#lightcontentQuery").append("<input type='hidden' class='gridGroup' id='" + uniqueId + "' value='" + finalGridRowXmlStr + "' />");
    		}
    		fnGridPropXmlToHtmlConversion();
    	}else{
    		$("#lightcontentQuery").append("<input type='hidden' class='gridGroupHid' id='" + chkId + "'>")
    		fnFormXmlForRowAndColumn();
    		if (!$("#lightcontentQuery #" + uniqueId).length){
    			$("#lightcontentQuery").append("<input type='hidden' class='gridGroup' id='" + uniqueId + "' value='" + finalGridRowXmlStr + "' />");
    		}
    		fnGridPropXmlToHtmlConversion();
    	}
    } else {
    	fnFormXmlForRowAndColumn();
        fnGridPropXmlToHtmlConversion();
    }
});
	
$("#lightcontentQuery").on("click", ".captionTempTable", function () {
	$('#sortingAllCols').html('');
	$('#propertyAllCols').html('');
	$("tbody#queryDivCon tr").each(function(){
		var currentColText = $(this).find("td > a > span").text().trim();
		$('#sortingAllCols').append("<option value='"+currentColText+"'>"+currentColText+"</option>");
		$('#propertyAllCols').append("<option value='"+currentColText+"'>"+currentColText+"</option>");
    });
	 $(".sibElementsH:eq(4)").css("display","inline-block");
	 $(".sibElementsH:eq(0)").css("display","inline-block");
     $(".sibElementsH:eq(1)").css("display","inline-block");
     $(".sibElements:eq(0)").css("display","inline-block");
	
	$(".grid_property_overlay").show();
	$(".distinctFlag").prop("checked", false);
	$(".grandtotalFlag").prop("checked", false);
	$(".grandTotalTxt").css("display", "none");
	$("#txtGrandTotalGrid").val('');

    captionGridTableIndex = $(this).index();
    $(".captionTempTable").removeClass("activecaptionTempTable");
    $("#lightcontentQuery").find(".activebaseColTr").removeClass("activebaseColTr");
    $("#lightcontentQuery").find("td.highlightCell").removeClass("highlightCell");
    $(this).addClass("activecaptionTempTable");
    var thisId = $(this).attr("id");
    uniqueId = "htxt" + thisId + "Prop";
    var gridPropXmlFormationStr = "";
    var gridPropRowLevelStr = "";

    if ($(".gridPropertiesPop").hasClass("toggleProp") == false) {
        $(".gridPropertiesPop").addClass("toggleProp");
    }
    $(".choseAggregate").trigger('click');
    /*$(".aggregateSelect").remove();*/
    var rowXmlStr_latest = "";
    var colXmlStr_latest = "";
    //////////////////////////////////////////////////////
    /********** Form updated Row XML string ************/
    ////////////////////////////////////////////////////
    if ($("#lightcontentQuery #" + uniqueId).length && isDomChanged == false) {
        finalGridRowXmlStr = $("#" + uniqueId).val();
        fnGridPropXmlToHtmlConversion();
        //$("input[name=totColumnFlag]").eq(0).trigger("click");
    }else if(isDomChanged == true){
    	var chkId = uniqueId+"_DomChk";
    	if ($("#lightcontentQuery #" + chkId).length){
    		if ($("#lightcontentQuery #" + uniqueId).length){
    			finalGridRowXmlStr = $("#" + uniqueId).val();
    		}else{
    			fnFormXmlForRowAndColumn();
    			$("#lightcontentQuery").append("<input type='hidden' class='gridGroup' id='" + uniqueId + "' value='" + finalGridRowXmlStr + "' />");
    		}
    		fnGridPropXmlToHtmlConversion();
    	}else{
    		$("#lightcontentQuery").append("<input type='hidden' class='gridGroupHid' id='" + chkId + "'>")
    		fnFormXmlForRowAndColumn();
    		if (!$("#lightcontentQuery #" + uniqueId).length){
    			$("#lightcontentQuery").append("<input type='hidden' class='gridGroup' id='" + uniqueId + "' value='" + finalGridRowXmlStr + "' />");
    		}
    		fnGridPropXmlToHtmlConversion();
    	}
    } else {
    	fnFormXmlForRowAndColumn();
        fnGridPropXmlToHtmlConversion();
    }
});
function fnFormXmlForRowAndColumn(){
    /**************Form XML string for row***************/
    var distinctXmlStr ="{DistinctFlag:#Constant$@!N}";
    var grandtotalXmlStr = "{GrandTotalFlag:#Constant$@!N}";
    var grandtotaltxtXmlStr = "{GrandTotalText:#Constant$@!}";
    var detailedfilterXmlStr ="{DetailedFilterText:#Constant$@!}";
    var summaryfilterXmlStr ="{SummaryFilterText:#Constant$@!}";
    var aggregateStr = "{AggregateFunction:#Constant$@!(#";
    var scalingStr = "{ScalingFunction:#Constant$@!(#";
    var subtotalStr = "{SubTotalFunction:#Constant$@!(#";
    var sortingStr = "{SortingFunction:#Constant$@!(#";
    var propertyStr = "{PropertyFunction:#Constant$@!(#";
    var emptyTrText = "{EmptyTrText:#Constant$@!(#(";
    $(".emptyTrPlaceholderText").each(function(){
    	var currentTrText = $(this).text();
    	emptyTrText += currentTrText + ",";
    });
    emptyTrText = emptyTrText.substring(0, (emptyTrText.length-1));
    emptyTrText = emptyTrText + ")#)}";
    /*************Form XML string for Aggregate***********/
    var aggregateFunctionXmlStr = "{AggregateFunction:#Constant$@!(#";
    var scalingFunctionXmlStr = "{ScalingFunction:#Constant$@!(#";
    var subtotalFunctionXmlStr = "{SubTotalFunction:#Constant$@!(#";
    var sortingFunctionXmlStr = "{SortingFunction:#Constant$@!(#";
    var propertyFunctionXmlStr = "{PropertyFunction:#Constant$@!(#";

    $(".activecaptionTempTable thead tr:last-child").each(function(){
    	if($(this).find("td").length<=0){
    		$(this).parent("thead").find("tr:first-child td").each(function(){
    			var currentMeasureText = $(this).text().trim();
            	if(currentMeasureText !="")
            		aggregateFunctionXmlStr += "SUM$@!"+currentMeasureText + ",";		
    		});
    	}else{
	    	$(this).find("td").each(function(){
	    		var currentMeasureText = $(this).text().trim();
	        	if(currentMeasureText !="")
	        		aggregateFunctionXmlStr += "SUM$@!"+currentMeasureText + ",";	
	    	});
    	}
    });
    aggregateFunctionXmlStr = aggregateFunctionXmlStr.substring(0, (aggregateFunctionXmlStr.length - 1));
    aggregateFunctionXmlStr = aggregateFunctionXmlStr + "#)}";
    
    $(".activecaptionTempTable thead tr:last-child").each(function(){
    	if($(this).find("td").length<=0){
    		$(this).parent("thead").find("tr:first-child td").each(function(){
    			var currentMeasureText = $(this).text().trim();
            	if(currentMeasureText !="")
            		scalingFunctionXmlStr += "1000$@!"+currentMeasureText + ",";		
            		//scalingFunctionXmlStr += currentMeasureText + "$@!1000,";
    		});
    	}else{
	    	$(this).find("td").each(function(){
	    		var currentMeasureText = $(this).text().trim();
	        	if(currentMeasureText !="")
	        		scalingFunctionXmlStr += "10000$@!"+currentMeasureText + ",";
	        		//scalingFunctionXmlStr += currentMeasureText + "$@!100000,";
	    	});
    	}
    });
    scalingFunctionXmlStr = scalingFunctionXmlStr.substring(0, (scalingFunctionXmlStr.length - 1));
    scalingFunctionXmlStr = scalingFunctionXmlStr + "#)}";
    
    if($('.activebaseColTr').length>0){
    	$(".activebaseColTr td").each(function(){
			var currentMeasureText = $(this).text().trim();
        	if(currentMeasureText !="")
        		subtotalFunctionXmlStr += "Y$@!"+currentMeasureText + ",";
	    });
   }else{
	    var trlength=$(".activecaptionTempTable thead tr").length;
	    var cnt=0;
	    $(".activecaptionTempTable thead tr").each(function(){
	    	var tdCnt =$(this).find("td").length;
	    	cnt =cnt +tdCnt;
	    });
	    if(cnt==1 && trlength>1){
	    	subtotalFunctionXmlStr = subtotalFunctionXmlStr + "#)}";
	    }else{
		    $(".activecaptionTempTable thead tr:not(:last-child)").each(function(){
		    	$(this).find("td").each(function(){
					var currentMeasureText = $(this).text().trim();
		        	if(currentMeasureText !="")
		        		subtotalFunctionXmlStr += "Y$@!"+currentMeasureText + ",";
		    	});
		    });
	    }
	}
    subtotalFunctionXmlStr = subtotalFunctionXmlStr.substring(0, (subtotalFunctionXmlStr.length - 1));
    subtotalFunctionXmlStr = subtotalFunctionXmlStr + "#)}";
    
    sortingFunctionXmlStr = sortingFunctionXmlStr + "#)}";
    propertyFunctionXmlStr = propertyFunctionXmlStr + "#)}";
    
    finalGridRowXmlStr = distinctXmlStr + grandtotalXmlStr+ grandtotaltxtXmlStr + detailedfilterXmlStr + summaryfilterXmlStr+ aggregateFunctionXmlStr + scalingFunctionXmlStr + subtotalFunctionXmlStr + sortingFunctionXmlStr + propertyFunctionXmlStr +emptyTrText;
    return finalGridRowXmlStr;
}

$("#lightcontentQuery").on("click", ".toggleGridProp", function () {
    $(".gridPropertiesPop").removeClass("toggleProp");
    $(".captionTempTable").removeClass("activecaptionTempTable");
    $(".baseColTr").removeClass("activebaseColTr");
    $(".grid_property_overlay").hide();
});


//////////////////////////////////////////////////////////////
/*Form XML for grid main properties*/
//////////////////////////////////////////////////////////////
function fnGridPropXmlToHtmlConversion() {
    var tempDistinct = "";
    var tempAggregate = "";
    var finalAggLabelStr = "";
    var masterRegexp = /{(.*?):#(.*?)\$@!(.*?)}/g;
    var masterMatch = masterRegexp.exec(finalGridRowXmlStr);
    while (masterMatch != null) {
    	if("DistinctFlag"==masterMatch[1]){
    		if("Y"==masterMatch[3]){
    			$(".distinctFlag").prop("checked",true);
    		}else{
    			$(".distinctFlag").prop("checked",false);
    		}
    	}else if("GrandTotalFlag"==masterMatch[1]){
    		if("Y"==masterMatch[3]){
    			$(".grandtotalFlag").prop("checked",true);
    		}else{
    			$(".grandtotalFlag").prop("checked",false);
    		}
    	}else if("GrandTotalText"==masterMatch[1]){
    		if(stringHasValue(masterMatch[3])){
    			$('#txtGrandTotalGrid').val(masterMatch[3]);
    		}else{
    			$('#txtGrandTotalGrid').val("");
    		}
			if($(".grandtotalFlag").prop("checked")==true){
				$('.grandTotalTxt').css("display","inline-block");
			}else{
				$('.grandTotalTxt').css("display","none");
			}
    	}else if("DetailedFilterText"==masterMatch[1]){
    		if(stringHasValue(masterMatch[3])){
    			var data =replaceAll(masterMatch[3], "$lt;", "<");
    			data =replaceAll(data, "$gt;", ">");
    			$('#txtDetailedFilter').val(data);
    		}else{
    			$('#txtDetailedFilter').val("");
    		}
    	}else if("SummaryFilterText"==masterMatch[1]){
    		if(stringHasValue(masterMatch[3])){
    			var data =replaceAll(masterMatch[3], "$lt;", "<");
    			data =replaceAll(data, "$gt;", ">");
    			$('#txtSummaryFilter').val(data);
    		}else{
    			$('#txtSummaryFilter').val("");
    		}
    	}else if("AggregateFunction"==masterMatch[1]){
    		var aggMasterRegexp = /\(#(.*?)#\)/g;
    		var aggMasterMatch = aggMasterRegexp.exec(masterMatch[3]);
    		if(aggMasterMatch!=null){
    			$(".choseAggregate").attr("data-aggregate", aggMasterMatch[1]);
    			fnAggregateAppend();
    		}
    	}else if("ScalingFunction"==masterMatch[1]){
    		var scalingMasterRegexp = /\(#(.*?)#\)/g;
    		var scalingMasterRegexp = scalingMasterRegexp.exec(masterMatch[3]);
    		if(scalingMasterRegexp!=null){
    			$(".chooseScaling").attr("data-scalingaggregate", scalingMasterRegexp[1]);
    			fnScalingAggregateAppend();
    		}
    	}else if("SubTotalFunction"==masterMatch[1]){
    		var subTotalMasterRegexp = /\(#(.*?)#\)/g;
    		var subTotalMasterRegexp = subTotalMasterRegexp.exec(masterMatch[3]);
    		if(subTotalMasterRegexp!=null){
    			$(".chooseSubTotal").attr("data-subtotalaggregate", subTotalMasterRegexp[1]);
    			fnSubTotalAggregateAppend();
    		}else{
    			$(".chooseSubTotal").attr("data-subtotalaggregate", "");
    			$(".subTotalAggregateSection").html('');
    		}
    	}else if("SortingFunction"==masterMatch[1]){
    		var sortingMasterRegexp = /\(#(.*?)#\)/g;
    		var sortingMasterRegexp = sortingMasterRegexp.exec(masterMatch[3]);
    		if(sortingMasterRegexp!=null){
    			$(".chooseSorting").attr("data-summarysorting", "");
    			$(".chooseSorting").attr("data-summarysorting", sortingMasterRegexp[1]);
    			$('#sortable').sortable();
    			fnSortingAggregateAppend();
    		}
    	}else if("PropertyFunction"==masterMatch[1]){
    		var propertyMasterRegexp = /\(#(.*?)#\)/g;
    		var propertyMasterRegexp = propertyMasterRegexp.exec(masterMatch[3]);
    		if(propertyMasterRegexp!=null){
    			$(".chooseProperty").attr("data-summaryproperty", "");
    			$(".chooseProperty").attr("data-summaryproperty", propertyMasterRegexp[1]);
    			fnPropertyAggregateAppend();
    		}
    	}
    	masterMatch = masterRegexp.exec(finalGridRowXmlStr);
    }
}
function replaceAll(str, term, replacement) {
	  return str.replace(new RegExp(escapeRegExp(term), 'g'), replacement);
	}
$("#lightcontentQuery").on("click", ".choseAggregate", function () {
	$(".subTotalColumnLists, .subTotalAggregateSection, .saveSubTotalAggregate").hide();
	$(".grandTotalColumnLists, .grandTotalAggregateSection, .saveGrandTotalAggregate").hide();
	$(".scalingColumnLists, .scalingAggregateSection, .saveScalingAggregate").hide();
	$(".gridSummaryFilterConditionHld,.summaryFilterUlSection, .saveSummaryFilterAggregate").hide();
	$(".gridDetailedFilterConditionHld,.detailedFilterUlSection, .saveDetailedFilterAggregate").hide();
	$(".sortingSectionHld,.sortingUlSection, .saveSortingAggregate").hide();
	$(".propertySectionHld,.propertyUlSection, .savePropertyAggregate").hide();
	$(".aggregateSection, .aggregateSectionHld, .saveAggregate").show();
	$('.sibElementsH >span').css('color','#000');
	$('.sibElementsH:eq(0) >span').css('color','#29abe1');
	fnSaveAggregate();
});
$("#lightcontentQuery").on("click", ".chooseScaling", function(){
	$(".aggregateSection, .aggregateSectionHld, .saveAggregate").hide();
	$(".subTotalColumnLists, .subTotalAggregateSection, .saveSubTotalAggregate").hide();
	$(".grandTotalColumnLists, .grandTotalAggregateSection, .saveGrandTotalAggregate").hide();
	$(".gridSummaryFilterConditionHld,.summaryFilterUlSection, .saveSummaryFilterAggregate").hide();
	$(".gridDetailedFilterConditionHld,.detailedFilterUlSection, .saveDetailedFilterAggregate").hide();
	$(".sortingSectionHld,.sortingUlSection, .saveSortingAggregate").hide();
	$(".propertySectionHld,.propertyUlSection, .savePropertyAggregate").hide();
	$(".scalingColumnLists, .scalingAggregateSection, .saveScalingAggregate").show();
	$('.sibElementsH >span').css('color','#000');
	$('.sibElementsH:eq(1) >span').css('color','#29abe1');
	fnSaveScalingAggregate();
});
$("#lightcontentQuery").on("click", ".chooseSubTotal", function(){
	var val=$(this).attr('data-subtotalaggregate');
	if(!stringHasValue(val)){
		showAlert("Success", "No Dimensions Found", "success", '');
		return false;
	}
	$(".aggregateSection, .aggregateSectionHld, .saveAggregate").hide();
	$(".grandTotalColumnLists, .grandTotalAggregateSection, .saveGrandTotalAggregate").hide();
	$(".scalingColumnLists, .scalingAggregateSection, .saveScalingAggregate").hide();
	$(".gridSummaryFilterConditionHld,.summaryFilterUlSection, .saveSummaryFilterAggregate").hide();
	$(".gridDetailedFilterConditionHld,.detailedFilterUlSection, .saveDetailedFilterAggregate").hide();
	$(".sortingSectionHld,.sortingUlSection, .saveSortingAggregate").hide();
	$(".propertySectionHld,.propertyUlSection, .savePropertyAggregate").hide();
	$(".subTotalColumnLists, .subTotalAggregateSection, .saveSubTotalAggregate").show();
	$('.sibElementsH >span').css('color','#000');
	$('.sibElementsH:eq(2) >span').css('color','#29abe1');
	fnSaveSubTotalAggregate();
});
$("#lightcontentQuery").on("click", ".chooseDetailedFilter", function(){
	$(".aggregateSection, .aggregateSectionHld, .saveAggregate").hide();
	$(".scalingColumnLists, .scalingAggregateSection, .saveScalingAggregate").hide();
	$(".subTotalColumnLists, .subTotalAggregateSection, .saveSubTotalAggregate").hide();
	$(".grandTotalColumnLists, .grandTotalAggregateSection, .saveGrandTotalAggregate").hide();
	$(".gridSummaryFilterConditionHld,.summaryFilterUlSection, .saveSummaryFilterAggregate").hide();
	$(".sortingSectionHld,.sortingUlSection, .saveSortingAggregate").hide();
	$(".propertySectionHld,.propertyUlSection, .savePropertyAggregate").hide();
	$(".gridDetailedFilterConditionHld,.detailedFilterUlSection, .saveDetailedFilterAggregate").show();
	$('.sibElementsH >span').css('color','#000');
	$('.sibElementsH:eq(3) >span').css('color','#29abe1');
	fnSaveDetailedFilterAggregate();
});
$("#lightcontentQuery").on("click", ".chooseSummaryFilter", function(){
	$(".aggregateSection, .aggregateSectionHld, .saveAggregate").hide();
	$(".scalingColumnLists, .scalingAggregateSection, .saveScalingAggregate").hide();
	$(".subTotalColumnLists, .subTotalAggregateSection, .saveSubTotalAggregate").hide();
	$(".grandTotalColumnLists, .grandTotalAggregateSection, .saveGrandTotalAggregate").hide();
	$(".gridDetailedFilterConditionHld,.detailedFilterUlSection, .saveDetailedFilterAggregate").hide();
	$(".sortingSectionHld,.sortingUlSection, .saveSortingAggregate").hide();
	$(".propertySectionHld,.propertyUlSection, .savePropertyAggregate").hide();
	$(".gridSummaryFilterConditionHld,.summaryFilterUlSection, .saveSummaryFilterAggregate").show();
	$('.sibElementsH >span').css('color','#000');
	$('.sibElementsH:eq(4) >span').css('color','#29abe1');
	fnSaveSummaryFilterAggregate();
});
$("#lightcontentQuery").on("click", ".chooseSorting", function(){
	$(".aggregateSection, .aggregateSectionHld, .saveAggregate").hide();
	$(".scalingColumnLists, .scalingAggregateSection, .saveScalingAggregate").hide();
	$(".subTotalColumnLists, .subTotalAggregateSection, .saveSubTotalAggregate").hide();
	$(".grandTotalColumnLists, .grandTotalAggregateSection, .saveGrandTotalAggregate").hide();
	$(".gridDetailedFilterConditionHld,.detailedFilterUlSection, .saveDetailedFilterAggregate").hide();
	$(".gridSummaryFilterConditionHld,.summaryFilterUlSection, .saveSummaryFilterAggregate").hide();
	$(".propertySectionHld,.propertyUlSection, .savePropertyAggregate").hide();
	$(".sortingSectionHld,.sortingUlSection, .saveSortingAggregate").show();
	$('.sibElementsH >span').css('color','#000');
	$('.sibElementsH:eq(5) >span').css('color','#29abe1');
	fnSaveSortingAggregate();
});
$("#lightcontentQuery").on("click", ".chooseProperty", function(){
	$(".aggregateSection, .aggregateSectionHld, .saveAggregate").hide();
	$(".scalingColumnLists, .scalingAggregateSection, .saveScalingAggregate").hide();
	$(".subTotalColumnLists, .subTotalAggregateSection, .saveSubTotalAggregate").hide();
	$(".grandTotalColumnLists, .grandTotalAggregateSection, .saveGrandTotalAggregate").hide();
	$(".gridDetailedFilterConditionHld,.detailedFilterUlSection, .saveDetailedFilterAggregate").hide();
	$(".gridSummaryFilterConditionHld,.summaryFilterUlSection, .saveSummaryFilterAggregate").hide();
	$(".sortingSectionHld,.sortingUlSection, .saveSortingAggregate").hide();
	$(".propertySectionHld,.propertyUlSection, .savePropertyAggregate").show();
	$('.sibElementsH >span').css('color','#000');
	$('.sibElementsH:eq(6) >span').css('color','#29abe1');
	jscolor.installByClassName("jscolor");
	fnSavePropertyAggregate();
});
function fnSaveDetailedFilterAggregate(){
	var val= $('#txtDetailedFilter').val();
	if(stringHasValue(val)){
		val= replaceAll(val, '<', '$lt;');
		val= replaceAll(val, '>', '$gt;');
	}else{
		val="";
	}
	$(".chooseDetailedFilter").attr("data-detailedfilteraggregate",val);
}
function fnSaveSummaryFilterAggregate(){
	var val= $('#txtSummaryFilter').val();
	if(stringHasValue(val)){
		val= replaceAll(val, '<', '$lt;');
		val= replaceAll(val, '>', '$gt;');
	}else{
		val="";
	}
	$(".chooseSummaryFilter").attr("data-summaryfilteraggregate",val);
}
function escapeRegExp(string){
    return string.replace(/[.*+?^${}()|[\]\\]/g, "\\$&");
}
function fnSaveAggregate(){
	var confirmAggregateCol = "";
	$(".aggregateSection .aggType").each(function(){
		var aggValue = $(this).children().children("select").val();
    	var thisText = $(this).children("span.aggL:eq(0)").text();
    	confirmAggregateCol += aggValue + "|" + thisText +",";
    });
	confirmAggregateCol = confirmAggregateCol.substring(0, (confirmAggregateCol.length-1));
	$(".choseAggregate").attr("data-aggregate",confirmAggregateCol);
	/*$(".aggregateSectionHld, .aggregateSection").hide();*/
}
function fnSaveScalingAggregate(){
	var confirmAggregateCol = "";
	$(".scalingAggregateSection .aggType").each(function(){
		var aggValue = $(this).children().children("select").val();
    	var thisText = $(this).children("span.aggL:eq(0)").text();
    	confirmAggregateCol += aggValue + "|" + thisText +",";
    });
	confirmAggregateCol = confirmAggregateCol.substring(0, (confirmAggregateCol.length-1));
	$(".chooseScaling").attr("data-scalingaggregate",confirmAggregateCol);
	/*$(".scalingColumnLists, .scalingAggregateSection").hide();*/
}
function fnSaveSubTotalAggregate(){
	var confirmAggregateCol = "";
	$(".subTotalAggregateSection .aggType").each(function(i){
    	var aggValue = $(this).find('.aggR > input').is(":checked");
		var thisText = $(this).children("span.aggL").text();
    	if(stringHasValue(thisText) && (thisText=="undefined" || thisText===undefined)){
    		thisText =$(".scalingAggregateSection li:eq("+i+")").children("span.aggL:eq(0)").text();
    		$(this).find('.aggL').text(thisText);
    	}
    	if(!stringHasValue(aggValue)){
    		aggValue ="N";
    	}
    	if(aggValue =="Y" || (aggValue=="true" || aggValue==true)){
    		$(this).find('.aggR').html("<input type='checkbox' checked='checked'>");
    	}else{
    		$(this).find('.aggR').html("<input type='checkbox'>");
    	}
    	if(aggValue =="Y" || aggValue=="true" || aggValue==true || aggValue=="TRUE"){
    		aggValue="Y";
    	}else{
    		aggValue="N";
    	}
    	confirmAggregateCol += aggValue + "|" + thisText +",";
    });
	confirmAggregateCol = confirmAggregateCol.substring(0, (confirmAggregateCol.length-1));
	$(".chooseSubTotal").attr("data-subtotalaggregate",confirmAggregateCol);
}
function fnAddSorting(){
	var data =$('#sortingAllCols').val();
	if(data=="-1" || data==-1){
		$.msgBox({
		    title:"Sorting Column",
		    content:"Choose column to add in sorting",
		    type:"error"
		});
		return false;
	}
	var confirmAggregateCol = [];
	$(".sortingUlSection .aggType").each(function(){
    	var thisText = $(this).children("span.aggL:eq(0)").text();
    	confirmAggregateCol.push(thisText);
    });
	if(confirmAggregateCol.indexOf(data)!=-"1"){
		$.msgBox({
		    title:"Sorting Column",
		    content:data+" Column already exists in sorting",
		    type:"error"
		});
		return false;
	}	
	$('.sortingUlSection').append("<li class='aggType'><span class='aggL'>"+data+"</span><span class='aggR'>"+sortingAggregateSelectBox+"</span><span><img src='images/reject.png' value='del' onClick='fnrej(this);'/></span></li>");
}
function fnAddProperty(){
	var data =$('#propertyAllCols').val();
	if(data=="-1" || data==-1){
		$.msgBox({
		    title:"Property Column",
		    content:"Choose column to add in property",
		    type:"error"
		});
		return false;
	}
	var confirmAggregateCol = [];
	$(".propertyUlSection .aggType").each(function(){
    	var thisText = $(this).children("span.aggL:eq(0)").text();
    	confirmAggregateCol.push(thisText);
    });
	if(confirmAggregateCol.indexOf(data)!=-"1"){
		$.msgBox({
		    title:"Property Column",
		    content:data+" Column already exists in property",
		    type:"error"
		});
		return false;
	}
	var l=$('.propertyUlSection').length;
	var h=l+1;
	$('.propertyUlSection').append("<li class='aggType'><span class='aggL'>"+data+"</span><span class='aggR'>"+propertyAggregateSelectBox+"</span><span class='aggR'>"+propertyAggregateSelectBox1+"</span><span class='aggR'>"+propertyAggregateSelectBox2+"</span><span class='aggR'>"+propertyAggregateInputBox1+"</span><span class='aggR'>"+propertyAggregateInputBox2+"</span></li>");
	$('.propertyUlSection > li:last').attr('txtAggColColor','txtAggColColor'+h);
	$('.propertyUlSection > li:last').attr('txtAggColBgColor','txtAggColBgColor'+h);
	jscolor.installByClassName("jscolor");
}
function fnrej(obj){
	$(obj).parent().parent().remove();
}
function fnSaveSortingAggregate(){
	var confirmAggregateCol = "";
	$(".sortingUlSection .aggType").each(function(){
		var aggValue = $(this).children().children("select").val();
    	var thisText = $(this).children("span.aggL:eq(0)").text();
    	confirmAggregateCol += aggValue + "$@!" + thisText +",";
    });
	confirmAggregateCol = confirmAggregateCol.substring(0, (confirmAggregateCol.length-1));
	$(".chooseSorting").attr("data-summarysorting",confirmAggregateCol);
}
function fnSavePropertyAggregate(){
	var confirmAggregateCol = "";
	$(".propertyUlSection .aggType").each(function(){
		var aggValue = $(this).find("select:eq(0)").val();
		var aggValue1 = $(this).find("select:eq(1)").val();
		var aggValue2 = $(this).find("select:eq(2)").val();
		var aggValue3 = $(this).find("input:eq(0)").val();
		var aggValue4 = $(this).find("input:eq(1)").val();

    	var thisText = $(this).children("span.aggL:eq(0)").text();
    	confirmAggregateCol += aggValue+"@"+aggValue1+"@"+aggValue2+"@"+aggValue3+"@"+aggValue4+"$@!" + thisText +",";
    });
	confirmAggregateCol = confirmAggregateCol.substring(0, (confirmAggregateCol.length-1));
	$(".chooseProperty").attr("data-summaryproperty",confirmAggregateCol);
	$('#propertyAllCols').html("");
	$(".subTotalAggregateSection .aggType").each(function(i){
		var thisText = $(this).children("span.aggL").text();
		$('#propertyAllCols').append("<option value='"+thisText+"'>"+thisText+"</option>");
	});	
}
function fnAggregateAppend(){
	var appendAggregateStr = $(".choseAggregate").attr("data-aggregate");
	$(".aggregateSection").empty();
	if(appendAggregateStr !=""){
		var levelSplit = appendAggregateStr.split(",");
		var lblStr = "";
		for(jIdx=0; jIdx<levelSplit.length; jIdx++){
			var aggFlagSplit = levelSplit[jIdx].split("$@!");
			var aggCheckFlag = aggFlagSplit[0];
	        var aggColumn = aggFlagSplit[1];
            if(aggColumn !=""){
                lblStr = '<li class="aggType"><span class="aggL">'+aggColumn+'</span><span class="aggR">'+aggregateSelectBox+'</span></li>';
            }
	        $(".aggregateSection").append(lblStr);
	        $(".aggregateSection li").eq(jIdx).find("option[value=" + aggCheckFlag + "]").prop("selected", true);
		}
	}
}
function fnScalingAggregateAppend(){
	var appendScalingAggregateStr = $(".chooseScaling").attr("data-scalingaggregate");
	$(".scalingAggregateSection").empty();
	if(appendScalingAggregateStr !=""){
		var levelSplit = appendScalingAggregateStr.split(",");
		var lblStr = "";
		for(jIdx=0; jIdx<levelSplit.length; jIdx++){
			var aggFlagSplit = levelSplit[jIdx].split("$@!");
			var scalingValue = aggFlagSplit[0];
			var aggColumn = aggFlagSplit[1];
            if(aggColumn !=""){
                lblStr = '<li class="aggType"><span class="aggL">'+aggColumn+'</span><span class="aggR">'+scalingAggregateSelectBox+'</span></li>';
            }
	        $(".scalingAggregateSection").append(lblStr);
	        $(".scalingAggregateSection li").eq(jIdx).find("option[value=" + scalingValue + "]").prop("selected", true);
		}
	}
}
function fnSubTotalAggregateAppend(){
	var appendSubTotalAggregateStr = $(".chooseSubTotal").attr("data-subtotalaggregate");
	$(".subTotalAggregateSection").empty();
	if(stringHasValue(appendSubTotalAggregateStr)){
		var levelSplit = appendSubTotalAggregateStr.split(",");
		var lblStr = "";
		for(jIdx=0; jIdx<levelSplit.length; jIdx++){
			var aggFlagSplit = levelSplit[jIdx].split("$@!");
			var subtotalValue = aggFlagSplit[0];
			var aggColumn = aggFlagSplit[1];
			var subTotCheckbox= "<input type='checkbox'>";
			if(subtotalValue!="Y"){
				subTotCheckbox = subtotalAggregateSelectBox;
			}
            if(aggColumn !=""){
                lblStr = '<li class="aggType"><span class="aggL">'+aggColumn+'</span><span class="aggR">'+subTotCheckbox+'</span></li>';
            }
	        $(".subTotalAggregateSection").append(lblStr);
		}
	}
}
function fnSortingAggregateAppend(){
	var appendSortingAggregateStr = $(".chooseSorting").attr("data-summarysorting");
	$(".sortingUlSection").empty();
	if(appendSortingAggregateStr !=""){
		var levelSplit = appendSortingAggregateStr.split(",");
		var lblStr = "";
		for(jIdx=0; jIdx<levelSplit.length; jIdx++){
			var aggFlagSplit = levelSplit[jIdx].split("$@!");
			var aggCheckFlag = aggFlagSplit[0];
	        var aggColumn = aggFlagSplit[1];
            if(aggColumn !=""){
                lblStr = '<li class="aggType"><span class="aggL">'+aggColumn+'</span><span class="aggR">'+sortingAggregateSelectBox+'</span><span><img src="images/reject.png" onClick="fnrej(this);"/></span></li>';
            }
	        $(".sortingUlSection").append(lblStr);
	        $(".sortingUlSection li").eq(jIdx).find("option[value=" + aggCheckFlag + "]").prop("selected", true);
		}
	}
}
function fnPropertyAggregateAppend(){
	var appendPropertyAggregateStr = $(".chooseProperty").attr("data-summaryproperty");
	$(".propertyUlSection").empty();
	if(appendPropertyAggregateStr !=""){
		var levelSplit = appendPropertyAggregateStr.split(",");
		var lblStr = "";
		for(jIdx=0; jIdx<levelSplit.length; jIdx++){
			var aggFlagSplit = levelSplit[jIdx].split("$@!");
			var aggCheckFlag = aggFlagSplit[0];
	        var aggColumn = aggFlagSplit[1];
            if(aggColumn !=""){
                lblStr = '<li class="aggType"><span class="aggL">'+aggColumn+'</span><span class="aggR">'+propertyAggregateSelectBox+'</span><span class="aggR">'+propertyAggregateSelectBox1+'</span><span class="aggR">'+propertyAggregateSelectBox2+'</span><span class="aggR">'+propertyAggregateInputBox1+'</span><span class="aggR">'+propertyAggregateInputBox2+'</span></li>';
            }
	        $(".propertyUlSection").append(lblStr);
	        var aggCheckFlagSplit = aggCheckFlag.split("@");
	        $(".propertyUlSection li").eq(jIdx).find("select:eq(0) option[value=" + aggCheckFlagSplit[0] + "]").prop("selected", true);
	        $(".propertyUlSection li").eq(jIdx).find("select:eq(1) option[value=" + aggCheckFlagSplit[1] + "]").prop("selected", true);
	        $(".propertyUlSection li").eq(jIdx).find("select:eq(2) option[value=" + aggCheckFlagSplit[2] + "]").prop("selected", true);
	        $(".propertyUlSection li").eq(jIdx).find("input:eq(0)").val(aggCheckFlagSplit[3]);
	        $(".propertyUlSection li").eq(jIdx).find("input:eq(1)").val(aggCheckFlagSplit[4]);
		}
	}
	$('#propertyAllCols').html("");
	$(".subTotalAggregateSection .aggType").each(function(i){
		var thisText = $(this).children("span.aggL").text();
		$('#propertyAllCols').append("<option value='"+thisText+"'>"+thisText+"</option>");
	});
}
$("#lightcontentQuery").on("click", ".toggleLi", function () {
    $(this).parent().find("ul").stop().slideToggle();
    if($(this).parent(".parentLi").length){
    	$(this).find("i").toggleClass("fa-minus-square");
    }
});
$("#lightcontentQuery").on("click", ".dataColLevel", function () {
	$(this).prev(".toggleLi").trigger("click");
});
$("#lightcontentQuery").on("click", "#dropCapColUl .capParentLi>.capChildLi1>span", function () { //, .gridTreeCollapse, .gridTreeExpand
	$(this).parent("li").children("ul").stop().slideToggle(function(){
		if($(this).parent("li").children("ul").children("li").length){
			if($(this).parent("li").children("ul").is(":visible")){
	    		$(this).parent("li").children(".gridTreeExpand").hide();
	    		$(this).parent("li").children(".gridTreeCollapse").show();
	    	}else{
	    		$(this).parent("li").children(".gridTreeExpand").show();
	    		$(this).parent("li").children(".gridTreeCollapse").hide();
	    	}	
		}
    	
    });
});

$("#lightcontentQuery").on("click", "#dropCapColUl .capParentLi>.capChildLi1>ul li>span", function () { //, .gridTreeCollapse, .gridTreeExpand
	$(this).parent("li").children("ul").stop().slideToggle(function(){
		if($(this).parent("li").children("ul").children("li").length){
	    	if($(this).parent("li").children("ul").is(":visible")){
	    		$(this).parent("li").children(".gridTreeExpand").hide();
	    		$(this).parent("li").children(".gridTreeCollapse").show();
	    	}else{
	    		$(this).parent("li").children(".gridTreeExpand").show();
	    		$(this).parent("li").children(".gridTreeCollapse").hide();
	    	}
		}
    });
});
$("#lightcontentQuery").on("click", ".gridTreeCollapse, .gridTreeExpand", function () {
	$(this).parent().children(".colName").trigger("click");
});
$("#lightcontentQuery").on("click", ".removeLi", function () {
	
	if($(this).parent().hasClass("lastChild")){
		//$(this).parents("ul").parent("li.capChildLi1").addClass("lastChild");
		//$(this).parent().remove();
		if($(this).parent().siblings().length){
			$(this).parent().remove();
			$("#gridPreviewIcon").trigger("click");
			
		}else{
			$(this).parents("ul").parent("li.capChildLi1").addClass("lastChild");
			$(this).parent().parent().parent().children(".gridTreeCollapse").hide();
			$(this).parent().parent().parent().children(".gridTreeExpand").hide();
			$(this).parent().remove();
		}
	}else{
		if($(this).parents(".parentLi").length){
			if($(this).parents(".parentLi").find(".childLi").length<2){
				$(this).parents(".parentLi").remove();
			}else{
				$(this).parent().remove();
			}
		}else{
			$(this).parent().parent().parent().children(".gridTreeCollapse").hide();
			$(this).parent().parent().parent().children(".gridTreeExpand").hide();
			$(this).parent().remove();
		}
		
		/*existingDataColsArr = [];
        existingCapColsArr = [];
        $(this).parents(".parentLi").find(".dataColName").each(function () {
            var thisDataColText = $(this).text().trim();
            existingDataColsArr.push(thisDataColText);
        });
        $(".capParentLi").find(".colName").each(function () {
            var thisCaptionColText = $(this).text().trim();
            existingCapColsArr.push(thisCaptionColText);
        });*/
		$("#gridPreviewIcon").trigger("click");
		$("#dropDataColUl .dataColLevel").each(function(i){
			if(i>0){
				$(this).text("Level"+i);	
			}
			
		});
	}
});
$("#lightcontentQuery").on("click", "#CapGridDiv .removeLi", function () {
	fnOnTreeChange();
});

$("#lightcontentQuery").on("mouseenter", ".capChildLi1", function () {
    var thisDataColText = $(this).find(".dataColLevel").text().trim();
    if (thisDataColText != "...") {
        $(this).children(".removeLi").css({ "display": "inline-block" });
    }
});
$("#lightcontentQuery").on("mouseenter", ".parentLi", function () {
    var thisDataColText = $(this).find(".dataColLevel").text().trim();
    if (thisDataColText != "...") {
        $(this).find(".removeLi").css({ "display": "inline-block" });
    }
});
$("#lightcontentQuery").on("mouseleave", ".parentLi, .capChildLi1", function () {
    $(this).find(".removeLi").css({ "display": "none" });
});

$("#lightcontentQuery").on("mouseenter", ".childLi", function () {
    $(this).find(".removeLi").css({ "display": "inline-block" });
});
$("#lightcontentQuery").on("mouseleave", ".childLi", function () {
    $(this).find(".removeLi").css({ "display": "none" });
});

$("#lightcontentQuery").on("mouseenter", ".prop-ul>li", function () {
    $(this).find(".removeProp").css({ "visibility": "visible" });
});
$("#lightcontentQuery").on("mouseleave", ".prop-ul>li", function () {
    $(this).find(".removeProp").css({ "visibility": "hidden" });
});
$("#lightcontentQuery").on("click", ".removeProp", function () {
    var $this = $(this);
    var $thisName = $(this).prev().text();
    $this.parents("li").remove();
    existingProps = existingProps.filter(function (a) {
        return a != $thisName;
    });
});
$("#lightcontentQuery").on("click", ".hexCode", function () {
    $(":not(this)").removeClass("scf");
    $(this).addClass("scf");
    $("#colorChoice").trigger("click");
});

/***************************************************************/
/*************** VC Report design query search *****************/
/***************************************************************/

$.expr[":"].contains_ci = $.expr.createPseudo(function(arg) {
	   return function( elem ) {
	     return $(elem).text().toUpperCase().indexOf(arg.toUpperCase()) >= 0;
	   };
	 });
/*$('#searchQueries').on('keyup', function(event) {
	// Prevent the original click for not reloading the whole page
	event.preventDefault();
	// Get value from search input
	var searchInputValue = $('#searchQueries').val();
	// Search the list and if it matches display it, else hide it
	$('.queryListUlManual li').hide().find('a:contains_ci(' + searchInputValue + ')').parents('.queryListUlManual li').show();
	$('.queryListUlDesign li').hide().find('a:contains_ci(' + searchInputValue + ')').parents('.queryListUlDesign li').show();
});
*/
/********** 06Mar2018 **********/
function onlyUnique(value, index, self) {
    return self.indexOf(value) === index;
}

function hexToRGBA(hex) {
    return 'rgba(' + (hex = hex.replace('#', '')).match(new RegExp('(.{' + hex.length/3 + '})', 'g')).map(function(l) { return parseInt(hex.length%2 ? l+l : l, 16) }) + ')';
}
function fnPublishFinal(publishAs) {
    var repCategory = "";
    var repSubCategory = "";
    var reportCatLink = "";
    var reportCategoriesHier = "";
    var deleteReportCategories = "";
    if (publishAs == "R") {
        repCategory = 'NA';
        repSubCategory = 'NA';
        reportCatLink = $('#txtReportLink').val();
        reportCategoriesHier = $('#txtReportCategoryHier').val(); 
        deleteReportCategories =  $('#txtDeleteReportCategories').val();
    }
    var gridLength = $(".grid-stack-item").length;
    if (gridLength == "0") {
        showAlert(msgVcReportPageDesign, "Add panel to publish the report", msgErrorCode, '');
        return false;
    } else {
        for (var k = 0; k < gridLength; k++) {
            var qid = $(".grid-stack-item:eq(" + k + ")").find('.ctn a').attr('data-queryid');
            var seq = $(".grid-stack-item:eq(" + k + ")").find('.ctn a').attr('data-seq');
            var type = $(".grid-stack-item:eq(" + k + ")").find('.ctn a').attr('data-type');
            if(type!="T"){
	            if (!stringHasValue(qid)) {
	                showAlert("Panel " + seq, msgNotAllowed, msgErrorCode, '');
	                return false;
	            }
            }
        }
    }
    var reportTitle = "";
    var reportType = "";
    var reportHeight = "";
    var reportWidth = "";
    var reportTop = "";
    var reportLeft = "";
    arr = [];
    var kr=0;
    $(".grid-stack-item").each(function () {
     kr++;
    });
    var reportPageXMLContent = "<Container>";
    var panSeq = 1;
    $(".grid-stack-item").each(function () {
        reportPageXMLContent = reportPageXMLContent + "<reportContent>";
		reportPageXMLContent = reportPageXMLContent + "<style>height:" + $(this).attr('data-gs-height') + ";left:" + $(this).attr('data-gs-y') + ";top:" + $(this).attr('data-gs-x') + ";width:" + $(this).attr('data-gs-width') + ";</style>";
        reportPageXMLContent = reportPageXMLContent + "<type>" + $(this).find(".ctn a").attr('data-type') + "</type>";
        reportPageXMLContent = reportPageXMLContent + "<tab>" + $(this).find(".ctn a").attr('data-tabid') + "</tab>";
        reportPageXMLContent = reportPageXMLContent + "<text>" + $(this).find(".headLeft .head span").text() + "</text>";
        reportPageXMLContent = reportPageXMLContent + "<queryId>" + $(this).find(".ctn a").attr('data-queryid') + "</queryId>";
        reportPageXMLContent = reportPageXMLContent + "<subReportId>" + $(this).find(".ctn a").attr('data-subreportid') + "</subReportId>";
        reportPageXMLContent = reportPageXMLContent + "<titleOption>" + $(this).find(".panelTitleCheck").is(':checked') + "</titleOption>";
        reportPageXMLContent = reportPageXMLContent + "<borderOption>" + $(this).find(".panelBorderCheck").is(':checked') + "</borderOption>";
        
        var mainStyle =$(this).find('.panelTheme').attr('style');
        var extVal =getRegex("background-color:",mainStyle);
         color="006599";
   		if (stringHasValue(extVal)) {
   			extVal=extVal.trim();
   			var color ="";
   			if(extVal.indexOf("#")!="-1"){
   				color = extVal;	
   			}else{
   				color =rgb2hex(extVal);
   			}
        }
   		color=color.replace("#","");
   		reportPageXMLContent = reportPageXMLContent + "<titleColor>" + color + "</titleColor>";   		
        reportPageXMLContent = reportPageXMLContent + "</reportContent>";
        panSeq = panSeq + 1;
    });
    reportPageXMLContent = reportPageXMLContent + "</Container>";

    var reportId = document.getElementById('txtreportId').value;
    var reportTitle = document.getElementById('txtReportTitle').value;
    var reportDesc = document.getElementById('txtReportDesc').value;
    
    var panelReportType = $(".grid-stack-item:eq(0)").find('.ctn a').attr('data-type');
    var queryString = "";
    var saltToken = $("#txtCsrfPreventionSalt").val();
    queryString = queryString + '&reportId=' + reportId;
    queryString = queryString + '&reportTitle=' + reportTitle;
    queryString = queryString + '&reportDescription=' + reportDesc;
    queryString = queryString + '&publishAs=' + publishAs;
    queryString = queryString + '&repCategory=' + repCategory;
    queryString = queryString + '&repSubCategory=' + repSubCategory;
    queryString = queryString + '&reportType=' + panelReportType;
    queryString = queryString + '&reportCatLink=' + reportCatLink;
    queryString = queryString + '&reportCategoriesHier=' + reportCategoriesHier;
    queryString = queryString + '&deleteReportCategories=' + deleteReportCategories;
    queryString=queryString+'&csrfPreventionSalt='+saltToken;

    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1 = $.ajax({
        url: 'publishVcReportDesign.html?' + queryString,
        type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
        data: { reportPageXMLContent: reportPageXMLContent },
        beforeSend: function () {
            showProgressBar();
        }, complete: function () {
            hideProgressBar();
        }, success: function (output) {
            if (output != "" && output != "0") {
                var el = document.createElement('div');
                el.innerHTML = output;
                var severityCheck = $(el).find('#txtSeverityCheck').val();
                var SeverityDescCheck = $(el).find('#txtSeverityDescCheck').val();
                if (severityCheck == "S") {
                	
                	$('#txtReportStat').attr('data-actstatus','0');
        			$('#txtReportStat').val(mainStatusArr['0']);
        			document.getElementById('lTreePublishBtn').style.display = "none";
        			$(".rejectBtn").addClass("hidden");
                	
                    $.msgBox({
                        title: alertVcReportDesign,
                        content: SeverityDescCheck,
                        type: "success",
                        afterClose: function () {
                            var highLighted = document.getElementById('highLighted').value;
                            $('#txtpanelReportType').val($('#txtpanelReportType').val() + "," + $('#panelSeq' + highLighted).attr('data-type'));
                            $('#txtPanelReportQueryID').val($('#txtPanelReportQueryID').val() + "," + $('#panelSeq' + highLighted).attr('data-queryid'));
                            $('#txtExistingRec').val("true");
                            lightcloseQuery();
                        }
                    });
                } else {
                	if(SeverityDescCheck == "No records in work in progress table(VRD_PROMPT_DESIGN_WIP)"){
                		$.msgBox({
                		    title:msgVcReportDesign,
                		    content:SeverityDescCheck,
                		    type:msgErrorCode,
                		    afterClose: function() {
                		    	promptPopup();
                		    }
                		});	
                	}else{
                		showAlert(msgVcReportDesign, SeverityDescCheck, msgErrorCode, '');
                	}
                    return false;
                }
            } else {
                showAlert(msgVcReportPageDesign, msgErrorCode, msgErrorCode, '');
                return false;
            }
        }
    });
}

var arr = [];

function fnSaveAll() {
    var gridLength = $(".grid-stack-item").length;
    if (gridLength == "0") {
        showAlert(msgVcReportPageDesign, msgAddPanel, msgErrorCode, '');
        return false;
    } else {
        for (var k = 0; k < gridLength; k++) {
            var qid = $(".grid-stack-item:eq(" + k + ")").find('.ctn a').attr('data-queryid');
            var seq = $(".grid-stack-item:eq(" + k + ")").find('.ctn a').attr('data-seq');
            var type = $(".grid-stack-item:eq(" + k + ")").find('.ctn a').attr('data-type');
            if(type!="T"){
	            if (!stringHasValue(qid)) {
	                showAlert("Panel " + seq, msgNotAllowed, msgErrorCode, '');
	                return false;
	            }
            }
        }
    }
    var reportTitle = "";
    var reportType = "";
    var reportHeight = "";
    var reportWidth = "";
    var reportTop = "";
    var reportLeft = "";
    arr = [];
    var reportPageXMLContent = "<Container>";
    var panSeq = 1;
    $(".grid-stack-item").each(function () {
            reportPageXMLContent = reportPageXMLContent + "<reportContent>";
            reportPageXMLContent = reportPageXMLContent + "<style>height:" + $(this).attr('data-gs-height') + ";left:" + $(this).attr('data-gs-y') + ";top:" + $(this).attr('data-gs-x') + ";width:" + $(this).attr('data-gs-width') + ";</style>";
            reportPageXMLContent = reportPageXMLContent + "<type>" + $(this).find(".ctn a").attr('data-type') + "</type>";
            reportPageXMLContent = reportPageXMLContent + "<tab>" + $(this).find(".ctn a").attr('data-tabid') + "</tab>";
            reportPageXMLContent = reportPageXMLContent + "<text>" + $(this).find(".headLeft .head span").text() + "</text>";
            reportPageXMLContent = reportPageXMLContent + "<queryId>" + $(this).find(".ctn a").attr('data-queryid') + "</queryId>";
            reportPageXMLContent = reportPageXMLContent + "<subReportId>" + $(this).find(".ctn a").attr('data-subreportid') + "</subReportId>";
            reportPageXMLContent = reportPageXMLContent + "<titleOption>" + $(this).find(".panelTitleCheck").is(':checked') + "</titleOption>";
            reportPageXMLContent = reportPageXMLContent + "<borderOption>" + $(this).find(".panelBorderCheck").is(':checked') + "</borderOption>";
            
            var mainStyle =$(this).find('.panelTheme').attr('style');
            var extVal =getRegex("background-color:",mainStyle);
             color="006599";
       		if (stringHasValue(extVal)) {
	   			extVal=extVal.trim();
	   			var color ="";
	   			if(extVal.indexOf("#")!="-1"){
	   				color = extVal;	
	   			}else{
	   				color =rgb2hex(extVal);
	   			}
            }
       		color=color.replace("#","")
       		reportPageXMLContent = reportPageXMLContent + "<titleColor>" + color + "</titleColor>";
            reportPageXMLContent = reportPageXMLContent + "</reportContent>";
            panSeq = panSeq + 1;
    });
    reportPageXMLContent = reportPageXMLContent + "</Container>";

    if (reportPageXMLContent == "<Container></Container>") {
        showAlert(msgReportPanel, msgNotAllowed, msgErrorCode, '');
        return false;
    }

    var reportId = document.getElementById('txtreportId').value;
    var reportTitle = document.getElementById('txtReportTitle').value;
    var reportDesc = document.getElementById('txtReportDesc').value;

    var queryString = "";
    var saltToken = $("#txtCsrfPreventionSalt").val();
    queryString = queryString + '&reportId=' + reportId;
    queryString = queryString + '&reportTitle=' + reportTitle;
    queryString = queryString + '&reportDescription=' + reportDesc;
    queryString=queryString+'&csrfPreventionSalt='+saltToken;

    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1 = $.ajax({
        url: 'saveVcReportPageDesign.html?' + queryString,
        type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
        data: { reportPageXMLContent: reportPageXMLContent },
        beforeSend: function () {
            showProgressBar();
        }, complete: function () {
            hideProgressBar();
        }, success: function (output) {
            if (output != "" && output != "0") {
                var el = document.createElement('div');
                el.innerHTML = output;
                var severityCheck = $(el).find('#txtSeverityCheck').val();
                var SeverityDescCheck = $(el).find('#txtSeverityDescCheck').val();
                if (severityCheck == "S") {
                	fnChackAndUpdateStatus();
                    $.msgBox({
                        title: msgVcReportPageDesign,
                        content: SeverityDescCheck,
                        type: "success",
                        afterClose: function () {
                            var highLighted = document.getElementById('highLighted').value;
                            //$('#panelSeq'+highLighted).attr('data-queryid',activeQueryId);
                            $('#txtpanelReportType').val($('#txtpanelReportType').val() + "," + $('#panelSeq' + highLighted).attr('data-type'));
                            $('#txtPanelReportQueryID').val($('#txtPanelReportQueryID').val() + "," + $('#panelSeq' + highLighted).attr('data-queryid'));
                            $('#txtExistingRec').val("true");
                            lightcloseQuery();
                        }
                    });
                } else {
                    showAlert(msgVcReportPageDesign, SeverityDescCheck, msgErrorCode, '');
                    return false;
                }
            } else {
                showAlert(msgVcReportPageDesign, msgErrorCode, msgErrorCode, '');
                return false;
            }
        }
    });
}

$(".setProp").on("click", function () {
    for (i = 0; i < arr.length; i++) {
        $(".grid-stack-item").eq(i).css({ "height": arr[i].reportHeight, "width": arr[i].reportWidth, "top": arr[i].reportTop, "left": arr[i].reportLeft });
    }
});

function fnClearVisionReport() {
    fnSubmitForm("clearVcReportDesign.html", "panelForm");
}
function fnChartObjectPrp() {
    if (document.getElementById('chartList').value != "-1") {

        var chartList = document.getElementById('chartList').value;

        var queryString = "";
        var saltToken = $("#txtCsrfPreventionSalt").val();
        queryString = queryString + '&objTagID=' + chartList;
        queryString=queryString+'&csrfPreventionSalt='+saltToken;

        fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1 = $.ajax({
            url: 'fetchVcReportDesignChartProperties.html?' + queryString,
            type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
            beforeSend: function () {
                showProgressBar();
            }, complete: function () {
            	var chartProperties = $("#chartList").attr("data-chart_prop");
            	if(stringHasValue(chartProperties)){
	                var chartPropertiesArray = chartProperties.split("||"); //[X_AXIS-N!@#D, Y_AXIS-N!@#M]
	                $(".chartObj .card").fadeOut("500");
	                //$(".chartObj .prop-ul").empty();
	                for(i=0; i<chartPropertiesArray.length; i++){
	                	var axisArray = chartPropertiesArray[i].split("-"); //[X_AXIS, N!@#D]
	                	var axisName = axisArray[0].toLowerCase();
	                	var isMultiColArr = axisArray[1].split("!@#");
	                	var isMultiCol = isMultiColArr[0];
	                	var columnType = isMultiColArr[1];
	                	$(".card."+axisName).fadeIn("500");
	                	$(".card."+axisName).attr("data-column_type", columnType);
	                	$(".card."+axisName).attr("data-multi_column_type", isMultiCol);
	                }
            	}
                hideProgressBar();
            }, success: function (output) {
                if (output != "" && output != "0") {
                   $("#chartList").attr("data-chart_prop",output.trim());
                } else {
                    showAlert(msgVcReportPageDesign, msgErrorCode, msgErrorCode, '');
                    return false;
                }
            }
        });
    }
}

function openGridFunctions(evt, cityName) {
    var i, tabcontent, tablinks;
    tabcontent = document.getElementsByClassName("tabcontentGrid");
    for (i = 0; i < tabcontent.length; i++) {
        tabcontent[i].style.display = "none";
    }
    tablinks = document.getElementsByClassName("tabGridlinks");
    for (i = 0; i < tablinks.length; i++) {
        tablinks[i].className = tablinks[i].className.replace(" active", "");
    }
    document.getElementById(cityName).style.display = "block";
    evt.currentTarget.className += " active";

}

function openSingletonFunctions(evt, cityName) {
    var i, tabcontent, tablinks;
    tabcontent = document.getElementsByClassName("tabcontentGrid");
    for (i = 0; i < tabcontent.length; i++) {
        tabcontent[i].style.display = "none";
    }
    tablinks = document.getElementsByClassName("tabSingletonlinks");
    for (i = 0; i < tablinks.length; i++) {
        tablinks[i].className = tablinks[i].className.replace(" active", "");
    }
    document.getElementById(cityName).style.display = "block";
    evt.currentTarget.className += " active";

}
function closePalletPop(obj) {
    $(obj).parents("#colorPalletsHold").fadeOut("fast");
}
var customColors = "";
var customPalletName = "";
var customPalletDesc = "";
function fnSaveCustomPalletColors() {
    customColors = '';
    $("#palletHold .palletBody input[type=color]").each(function (i) {
        var myColor = $(this).attr("value");
        var charAt = myColor.charAt(0);
        if (myColor.charAt(0) === '#') {
            myColor = myColor.slice(1);
            customColors += myColor + ","
        }
    });
    if ($("#isSingleColor").is(":checked")) {
        var singleColor = $(".singleColor.chosenCol").attr("data-value");
        if (singleColor.charAt(0) === '#') {
            singleColor = singleColor.slice(1);
            customColors = singleColor + "@|@" + customColors.slice(0, -1);
        }
    } else {
        customColors = "000000@|@" + customColors.slice(0, -1);
    }
    if ($("#choosePalletColorSet").val() == "custom") {
        $("#choosePalletColorSet option[value=custom]").attr("data-colorset", customColors);
        $("#choosePalletColorSet option[value=custom]").attr("data-isradiant", $("#isSingleColor").is(":checked"));
        $("#colorPalletsHold").fadeOut("fast");
    } else {
        $.msgBox({
            title: "<message:message code='confirm' javaScriptEscape='true' />",
            content: "Do you want to save as new pallet?",
            type: "confirm",
            buttons: [{ value: "Yes" }, { value: "No" }],
            success: function (result) {
                if (result == "Yes") {
                    $("#getPalletName").val("");
                    $("#getPalletDesc").val("");
                    $(".getCusPalletName").fadeIn("fast");
                    $(".cusPalletSaveSection").fadeOut("fast");
                } else {
                    if ($("#choosePalletColorSet").val() == "Default" || $("#choosePalletColorSet").val() == "-1") {
                        $.msgBox({
                            title: "Default Pallet",
                            content: "Cannot edit default pallet values",
                            type: msgErrorCode,
                            afterClose: function () {
                            }
                        });
                    } else {

                        customPalletName = $("#choosePalletColorSet option:selected").val();
                        customPalletDesc = $(".currentPalDesc").text();
                        var singleColor = $('#isSingleColor').is(":checked");
                        var queryString = 'operation=Modify';
                        var saltToken = $("#txtCsrfPreventionSalt").val();
                        queryString = queryString + '&objTagId=' + customPalletName;
                        queryString = queryString + '&objTagDesc=' + customPalletDesc;
                        queryString = queryString + '&htmlTagProperty=' + customColors;
                        queryString = queryString + '&radiantColor=' + singleColor;
                        queryString=queryString+'&csrfPreventionSalt='+saltToken;
                        if (ajx_req1) {
                            ajx_req1.abort();
                        }
                        fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1 = $.ajax({
                            url: 'addOrModifyColorPalette.html',
                            type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
                            data: queryString,
                            async: true,
                            beforeSend: function () {

                            }, complete: function () {
                                $(".saveModifiedVal, #modifyPalletDesc").hide();
                                $(".currentPalDesc, .editPalIcon").fadeIn("fast");
                                $("#colorPalletsHold").fadeOut("fast");
                            }, success: function (output) {
                                if (output != "" && output != "0") {
                                    var el = document.createElement('div');
                                    el.innerHTML = output;
                                    var severityCheck = $(el).find('#hTxtStrSeverity').val();
                                    var SeverityDescCheck = $(el).find('#hTxtStrResult').val();
                                    var selectOption = $(el).find('#colorOption').html();
                                    $("#choosePalletColorSet").html(selectOption);
                                    if (severityCheck == "S") {
                                        $("#choosePalletColorSet option[value=" + customPalletName + "]").prop("selected", true);
                                    } else {
                                        $.msgBox({
                                            title: "<message:message code='error' />",
                                            content: SeverityDescCheck,
                                            type: "error",
                                            afterClose: function () {
                                            }
                                        });
                                    }
                                }
                            }
                        });
                    }
                }
            }
        });
    }
    return;

}

function fnPalletSelectChange() {
    var appendString = "";
    var selectOption = $('#choosePalletColorSet').html();
    var color = $('#choosePalletColorSet option:selected').attr('data-colorset');
    var isSingleColor = $('#choosePalletColorSet option:selected').attr("data-isradiant");
    if (isSingleColor == "true") {
        $('#isSingleColor').prop("checked", true);
        $(".singleColor").css("display", "inline-block");
    } else {
        $('#isSingleColor').prop("checked", false);
        $('.singleColor').hide();
    }
    /*if($("#choosePalletColorSet").val() == "custom"){
		color = $('#choosePalletColorSet option[value=Default]').attr('data-colorset');
	}*/
    if (color != "") {
        var initArr = color.split("@|@");
        var singleColor = '#' + initArr[0];
        var colorArr = initArr[1].split(",");
//        $('.singleColor.chosenCol').attr('data-value',singleColor);
        for (var index = 0; index < colorArr.length; index++) {
            appendString = appendString + '<input type="color" id="colorChoice" value="#' + colorArr[index] + '"  title="Choose pallete colours" />';
        }
        $('.palletBody').html(appendString);
        $(".chosenColour").css("background", singleColor);
    } else if ($("#choosePalletColorSet").val() == "custom") {
        color = $("#choosePalletColorSet option[value=Default]").attr("data-colorset");
        var initArr = color.split("@|@");
        var singleColor = '#' + initArr[0];
        var colorArr = initArr[1].split(",");
//        $('.singleColor.chosenCol').attr('data-value',singleColor);
        for (var index = 0; index < colorArr.length; index++) {
            appendString = appendString + '<input type="color" id="colorChoice" value="#' + colorArr[index] + '"  title="Choose pallete colours" />';
        }
        $('.palletBody').html(appendString);
        $(".chosenColour").css("background", singleColor);
    } else {
        $('.palletBody').html("");
    }
    if ($("#choosePalletColorSet").val() == "custom") {
        $(".editPalIcon, .currentPalDesc").hide();
        $('#forCustomColors').fadeIn("fast");
        $('#forCustomColors').html(selectOption);
        $('#forCustomColors option[value=custom],#forCustomColors option[value=-1]').remove();
        $("#colorPalletsHold").fadeIn("fast");
    } else if ($("#choosePalletColorSet").val() != "-1" && $("#choosePalletColorSet").val() != "Default") {
        $("#forCustomColors").hide();
        $(".currentPalDesc, .editPalIcon").fadeIn("fast");
        $("#colorPalletsHold").fadeIn("fast");
        $(".currentPalDesc").text("");
        $(".saveModifiedVal").hide();
        var selVal = $("#choosePalletColorSet option:selected").text();
        $(".currentPalDesc").text(selVal);
        $(".palletBody").css("pointer-ecvents", "auto");
    } else if ($("#choosePalletColorSet").val() == "Default") {
        $("#forCustomColors").hide();
        $(".currentPalDesc, .editPalIcon").fadeIn("fast");
        $("#colorPalletsHold").fadeIn("fast");
        $(".currentPalDesc").text("");
        var selVal = $("#choosePalletColorSet option:selected").text();
        $(".currentPalDesc").text(selVal);
        $(".palletBody").css("pointer-ecvents", "none");
    }
}
function fnColorPaletteChange(obj) {
    var appendString = "";
    var isSingleColor = $(obj).find("option:selected").attr("data-isradiant");
    if (isSingleColor == "true") {
        $('#isSingleColor').prop("checked", true);
        $(".singleColor").css("display", "inline-block");
    } else {
        $('#isSingleColor').prop("checked", false);
        $('.singleColor').hide();
    }
    var color = $(obj).find("option:selected").attr("data-colorset");
    var initArr = color.split("@|@");
    var singleColor = '#' + initArr[0];
    var colorArr = initArr[1].split(",");
    //$('.singleColor.chosenCol').attr('data-value',singleColor);
    for (var index = 0; index < colorArr.length; index++) {
        appendString = appendString + '<input type="color" id="colorChoice" value="#' + colorArr[index] + '"  title="Choose pallete colours" />';
    }
    $('.palletBody').html(appendString);
}
function fnSubmitPalletName() {
    customPalletName = $("#getPalletName").val();
    customPalletDesc = $("#getPalletDesc").val();
    var curPalletDesc = $(".currentPalDesc").text();
    var singleColor = $('#isSingleColor').is(":checked");
    if (curPalletDesc != "") {
        $("#getPalletDesc").val(curPalletDesc);
    }
    if (customPalletName == "") {
        $("#getPalletName").focus();
    } else if (customPalletDesc == "") {
        $("#getPalletName").hide();
        $("#getPalletDesc").show();
        $("#getPalletDesc").focus();
    } else if (customPalletName != "" && customPalletDesc != "") {
        $(".getCusPalletName").fadeOut("fast");
        $(".cusPalletSaveSection").fadeIn("fast");
        $("#colorPalletsHold").fadeOut("fast");
        var cusSelectLength = $("#choosePalletColorSet").length;
        $("#getPalletDesc").hide();
        $("#getPalletName").show();
        //$("#choosePalletColorSet").append("<option value='"+customPalletName+"' data-colorset='"+customColors+"'>"+customPalletDesc+"</option>");
        var queryString = 'operation=Add';
        var saltToken = $("#txtCsrfPreventionSalt").val();
        queryString = queryString + '&objTagId=' + customPalletName;
        queryString = queryString + '&objTagDesc=' + customPalletDesc;
        queryString = queryString + '&htmlTagProperty=' + customColors;
        queryString = queryString + '&radiantColor=' + singleColor;
        queryString=queryString+'&csrfPreventionSalt='+saltToken;
        if (ajx_req1) {
            ajx_req1.abort();
        }
        fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1 = $.ajax({
            url: 'addOrModifyColorPalette.html',
            type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
            data: queryString,
            async: true,
            beforeSend: function () {

            }, complete: function () {
                $("#colorPalletsHold").fadeOut("fast");
            }, success: function (output) {
                if (output != "" && output != "0") {
                    var el = document.createElement('div');
                    el.innerHTML = output;
                    var severityCheck = $(el).find('#hTxtStrSeverity').val();
                    var SeverityDescCheck = $(el).find('#hTxtStrResult').val();
                    var selectOption = $(el).find('#colorOption').html();
                    $("#choosePalletColorSet").html(selectOption);
                    if (severityCheck == "S") {
                        $("#choosePalletColorSet option[value=" + customPalletName + "]").prop("selected", true);
                    } else {
                        $.msgBox({
                            title: "<message:message code='error' />",
                            content: SeverityDescCheck,
                            type: "error",
                            afterClose: function () {
                            }
                        });
                    }
                }
            }
        });
    }
}
function fnClosePalletName() {
    $(".getCusPalletName").fadeOut("fast");
    $(".cusPalletSaveSection").fadeIn("fast");
}
function fnModifyPalletDesc() {
    var thisVal = $(".currentPalDesc").text();
    $(".currentPalDesc, .editPalIcon").hide();
    $("#modifyPalletDesc, .saveModifiedVal").fadeIn("fast");
    if (thisVal != "") {
        $("#modifyPalletDesc").val(thisVal);
    }
}
function saveModifiedVal() {
    var thisVal = $("#modifyPalletDesc").val();
    $(".saveModifiedVal, #modifyPalletDesc").hide();
    if (thisVal != "") {
        $(".currentPalDesc").text(thisVal);
    }
    $(".currentPalDesc, .editPalIcon").fadeIn("fast");
}

function fnEnterAlphaNumbersplLocal(e, vfield) {
    try {
        if (window.event) {
            var charCode = e.keyCode;
        } else if (e) {
            var charCode = e.which;
        } else { return true; }
        if ((charCode > 64 && charCode < 91) || (charCode > 96 && charCode < 123) || (charCode == 8 && charCode != 46) || (charCode > 47 && charCode < 58) || (charCode == 0) || (charCode == 95) || (charCode == 46)) {
            var start = vfield.selectionStart,
	        end = vfield.selectionEnd;
            //	    	vfield.value = vfield.value.toUpperCase();
            vfield.setSelectionRange(start, end);
            return true;
        } else {
            return false;
        }
    } catch (err) {
    }
}
function fnSingleColor() {
    if ($("#isSingleColor").is(":checked")) {
        $(".singleColor").css("display", "inline-block");
    } else {
        $(".singleColor").hide();
    }
}
function fnAddChosenColorClass(e, obj) {
    $(".palletDescHld .singleColor").removeClass("chosenCol");
    $(obj).addClass("chosenCol");
    var actCol = $(".chosenCol").attr("data-value");
    $(".chosenColour").css("background-color", actCol);
    $(".singleColorHld").hide();
}
function fnShowSingleColors(e, obj) {
	if($("#isSingleColor").is(":checked")){
		$(".singleColorHld").fadeIn("fast");		
	}
    /*$(".singleColor").hide();
    $(".chosenCol").show();*/
}
var baseColProp = "";
var dimensionsProp = "";
var measuresList = "";
var distinctTableFlag = "";
var grandtotalFlag = "";
var aggregateFuncion = "";
var totalColumns = "";
var checkedBaseStr = "";
var checkedDimensionStr = "";
var gridGroupXml = "";
var autoHeader = "{AutoHeaderFlag:#constant$@!Y}";
function fnIsPropUnset(){
	var isPropUnset = false;
	var dataBaseCol =$(".baseColTr").length; 
	var dataCaptCol =$(".captionTempTable").length; 
	var CTempLen=dataBaseCol+dataCaptCol;
	if(!isDomChanged){
		//isPropUnset;
	}else if(CTempLen!=$(".gridGroup").length){
		isPropUnset = true;
	}else if($(".gridGroup").length>0){
		var cnt=0; 
		$(".gridGroup").each(function(tabelIndex){
			var dataIndx=tabelIndex+1;
			if($("#htxtbaseColTr"+(dataIndx)+"Prop").length){
				cnt=cnt+1;
			}
		});	
		for(var h=1; h<=cnt;h++){
			if(!$("#htxtbaseColTr"+(h)+"Prop").length){
				if(!stringHasValue($("#htxtbaseColTr"+(h)+"Prop").val())){
					isPropUnset = true;
				}
			}
		}
		var groupCnt=$(".gridGroup").length;
		var captionGrpCnt=groupCnt-cnt;
		for(var h=1; h<=captionGrpCnt;h++){
			if(!$("#htxtcaptionTempTable"+(h)+"Prop").length){
				if(!stringHasValue($("#htxtcaptionTempTable"+(h)+"Prop").val())){
					isPropUnset = true;
				}
			}
		}
	}else{
		isPropUnset = true;
	}
	return isPropUnset;
}
function fnValidateGridProperties(operation){
	if($("#gridReportDiv").is(":visible")){
		if(fnIsPropUnset()){
			/*$.msgBox({
	            title: "<message:message code='confirm' javaScriptEscape='true' />",
	            content: "Not all group properties are set. Do you want to proceed with default properties?",
	            type: "confirm",
	            buttons: [{ value: "Yes" }, { value: "No" }],
	            success: function (result) {
	                if (result == "Yes") {
	                	fnFormDefaultTblGrpProp();
	                	fnOverallXmlForGridProperties();
	                	if('Add'==operation)
	                		fnAddPanelInfo();
	                	else
	                		fnModifyPanel();
	                	return true;
	                } else {
	                	return false;
	                }
	            }
	        });*/
			$.msgBox({
	            title: "<message:message code='confirm' javaScriptEscape='true' />",
	            content: "Not all group properties are set.",
	            type: "error"
			});
			return false;
		}else{
			fnOverallXmlForGridProperties();
		}
		return true;
	}
}
function fnOverallXmlForGridProperties() {
    var baseColTrLength = $(".baseColTr").length;
    var captionTempTableLength = $(".captionTempTable").length;
    
    /****************** Form XML for getting empty row text ***********************/
    var overallEmptyTrText = "{EmptyTrText:#Constant$@!(#(";
    $(".emptyTrPlaceholderText").each(function(){
    	var currentTrText = $(this).text();
    	overallEmptyTrText += currentTrText + ",";
    });
    overallEmptyTrText = overallEmptyTrText.substring(0, (overallEmptyTrText.length-1));
    overallEmptyTrText = overallEmptyTrText + ")#)}";
    /****************** Form XML for empty row status ***********************/
    var overallEmptyRowStatus = "{EmptyRowStatus:#Constant$@!(#(";
    $(".blankRow").each(function(){
    	var currentRowStatus = $(this).is(":checked");
    	if(currentRowStatus==false){
    		currentRowStatus="N";
    	}else{
    		currentRowStatus="Y";
    	}
    	overallEmptyRowStatus += currentRowStatus + ",";
    });
    overallEmptyRowStatus = overallEmptyRowStatus.substring(0, (overallEmptyRowStatus.length-1));
    overallEmptyRowStatus = overallEmptyRowStatus + ")#)}";
    
    baseColProp = "{BaseColumn:#Constant$@!(#";
    var cntbaseCl =0;
    $(".baseColTr").each(function (baseColIndex) {
    	
        measuresList = "{Measures:#Constant$@!(#"; 
        dimensionsProp = "{Dimensions:#Constant$@!(#"; //dimension string
        
        baseColProp += "(";
        $(this).children("td").each(function () {
            var currentBaseCol = $(this).text().trim();
            baseColProp += currentBaseCol + ",";
            cntbaseCl =cntbaseCl+1;
        });
        baseColProp = baseColProp.substring(0, (baseColProp.length - 1));
        baseColProp += ")";
        //For dimensions column XML string
        for (i = 0; i < captionTempTableLength; i++) {
            var getThisId = $(".captionTempTable").eq(i).attr("id");
            var isExistingTableVal = "htxt"+getThisId+"Prop";
            var isDistinctChecked = $(".distinctFlag").is(":checked");
            var isGrandTotalChecked = $(".grandtotalFlag").is(":checked");
            var checkedRadioVal = $(".totColumnFlag:checked").attr("data-label");
            distinctTableFlag = "{DistinctFlag:#Constant$@!" + isDistinctChecked + "}"; //distinct table flag
            grandtotalFlag = "{GrandTotalFlag:#Constant$@!" + isGrandTotalChecked + "}"; //distinct table flag

            //totalColumns = "{Total Column:#Constant$@!" + checkedRadioVal + "}"; //total column string

            /************* Overall dimension string formation ************/
            dimensionsProp += "("; 
            $(".captionTempTable").eq(i).find("thead tr").each(function () {
                if (!$(this).is(":last-child")) {
                    var currentDimensionCol = $(this).children("td").text().trim();
                    if(currentDimensionCol !="")
                    dimensionsProp += currentDimensionCol + ",";
                }
            });
            dimensionsProp = dimensionsProp.substring(0, (dimensionsProp.length - 1));
            dimensionsProp += ")";

            measuresList += "(";
            /************* Overall measures string formation ************/
            if($(".captionTempTable").eq(i).find("thead tr:last-child td").length){
            	$(".captionTempTable").eq(i).find("thead tr:last-child td").each(function () {
                    var currentDimensionCol = $(this).text().trim();
                    if(currentDimensionCol !="")
                    measuresList += currentDimensionCol + ",";
                });
            }else{
            	$(".captionTempTable").eq(i).find("thead tr:first-child td").each(function () {
                    var currentDimensionCol = $(this).text().trim();
                    if(currentDimensionCol !="")
                    measuresList += currentDimensionCol + ",";
                });
            }
            
            measuresList = measuresList.substring(0, (measuresList.length - 1));
            measuresList += ")";
        }
	    dimensionsProp += "#)}";
	    measuresList += "#)}";
	});
   /* if(cntbaseCl==0){
    	$.msgBox({
		    title:"Base Columns",
		    content:"Base Columns not selected",
		    type:"error"
		});
		return false;
    }*/
	baseColProp = baseColProp + "#)}";
	var combinedGrpPropertyString = "";
	var cnt=0;
	var groupCount = $(".gridGroup").length;
	$(".gridGroup").each(function(tabelIndex){
		if($("#htxtbaseColTr"+(tabelIndex+1)+"Prop").length){
			cnt =cnt+1;
			$("#htxtbaseColTr"+(tabelIndex+1)+"Prop_DomChk").remove();
			var hiddenEleId = "<Group"+(tabelIndex+1)+">"+$("#htxtbaseColTr"+(tabelIndex+1)+"Prop").val()+"<Basecol></Basecol></Group"+(tabelIndex+1)+">";
			combinedGrpPropertyString += hiddenEleId;
			$("#htxtbaseColTr"+(tabelIndex+1)+"Prop").remove();
		}
	});
	var groupBaseColCount = cnt;
	var groupDataCount=groupCount-groupBaseColCount;
	var grpIndexAct=groupBaseColCount;
	for (var grpIndex = 0; grpIndex < groupDataCount; grpIndex++) {
		if($("#htxtcaptionTempTable"+(grpIndex+1)+"Prop").length){
			$("#htxtcaptionTempTable"+(grpIndex+1)+"Prop_DomChk").remove();
			var hiddenEleId = "<Group"+(grpIndex+1)+">"+$("#htxtcaptionTempTable"+(grpIndex+1)+"Prop").val()+"</Group"+(grpIndex+1)+">";
			combinedGrpPropertyString += hiddenEleId;
			$("#htxtcaptionTempTable"+(grpIndex+1)+"Prop").remove();
		}
	}
	var finalOverallXml = baseColProp + dimensionsProp + measuresList + autoHeader + combinedGrpPropertyString;
	finalOverallXml = finalOverallXml.replace(/#/g, "@HASH@");
	if(!$("#htxtFinalOverallGridXml").length){
		$("#lightcontentQuery").append("<input type='hidden' class='gridGroupHid' id='htxtFinalOverallGridXml' value=''/>");
		$('#htxtFinalOverallGridXml').val(finalOverallXml);
	}else{
		$("#htxtFinalOverallGridXml").val(finalOverallXml);
	}
	$("ul.duplicate").empty();
    $("ul.duplicate").append($("#dropCapColUl").html());
    $("ul.duplicate li").each(function(){
    	var thisText = $(this).children("span").text();
    	$(this).removeAttr("class");
        $(this).removeAttr("data-coltype");
        $(this).children().removeAttr("style");
    	$(this).children("span").removeAttr("class");
    	$(this).children("a, i").remove();
    });
    var captionTreeUlLi = "<captionTreeUlLi>" + $("ul.duplicate").html().trim()+ "</captionTreeUlLi>";
    var gridDefaultMeasure = "<gridDefaultMeasure>"+$('#measuresList').val()+"</gridDefaultMeasure>";
    var captionGridTable = $("#CapGridDiv .prevTblHold").html().trim();
    var removeNewLine = /\n/g;
    var removeSpace = /\s\s/g;
    var removeTabSpace = />\s</g;
    captionGridTable = captionGridTable.replace(removeNewLine,"");
    captionGridTable = captionGridTable.replace(removeSpace,"");
    captionGridTable = captionGridTable.replace(removeTabSpace,"><");
    captionGridTable = "<GR>" + captionGridTable +"</GR>";
    var htxtFinalOverallGridXml = $("#htxtFinalOverallGridXml").val()+captionTreeUlLi + gridDefaultMeasure + overallEmptyTrText + overallEmptyRowStatus; // + captionGridTable
    $("#htxtFinalOverallGridXml").val(htxtFinalOverallGridXml);
	isDomChanged = false;
	//$(".prevTblHold").css({"height":"0%", "width":"0%", "padding":"0", "border":"none"});
	//$("#gridPrevOverlay, .closeGridPrev").fadeOut("500");
	if($(".gridPropertiesPop").hasClass("toggleProp")==true){
		$(".toggleGridProp").trigger("click");
	}
}
function fnFormDefaultTblGrpProp(){
	$(".captionTempTable").each(function(){
		var currentCaptionTblId = $(this).attr("id");
		var uniqueTblId = "htxt" + currentCaptionTblId + "Prop";
		var chkTblId = uniqueTblId+"_DomChk";
		if(isDomChanged){
			if(!$("#lightcontentQuery #" + chkTblId).length){
				$("#lightcontentQuery").append("<input type='hidden' class='gridGroupHid' id='" + chkTblId + "'>");
				var xmlVal = fnFormXmlForParticularTbl(currentCaptionTblId);
				if(!$("#lightcontentQuery #" + uniqueTblId).length){
					$("#lightcontentQuery").append("<input type='hidden' class='gridGroup' id='" + uniqueTblId + "' value='" + xmlVal + "' />");
				}else{
					$("#lightcontentQuery #" + uniqueTblId).val(xmlVal);
				}
			}
		}else{
			if(!$("#lightcontentQuery #" + uniqueTblId).length){
				var xmlVal = fnFormXmlForParticularTbl(currentCaptionTblId);
				$("#lightcontentQuery").append("<input type='hidden' class='gridGroup' id='" + uniqueTblId + "' value='" + xmlVal + "' />");
			}
		}
	});
}

function fnFormXmlForParticularTbl(currentCaptionTblId){
    /**************Form XML string for row***************/
    var distinctXmlStr = "{DistinctFlag:#Constant$@!N}";
    var grandTotalXmlStr = "{GrandTotal:#Constant$@!N}";
    var grandTotalTxtXmlStr = "{GrandTotalText:#Constant$@!}";
    var detailedFilterXmlStr = "{DetailedFilterText:#Constant$@!}";
    var summaryFilterXmlStr = "{SummaryFilterText:#Constant$@!}";
    var rowXmlStr = "{Row:#Constant$@!(#";
    var aggregateStr = "{AggregateFunction:#Constant$@!(#";
    
    /*************Form XML string empty rows in grid *************/
    var emptyTrText = "{EmptyTrText:#Constant$@!(#(";
    $(".emptyTrPlaceholderText").each(function(){
    	var currentTrText = $(this).text();
    	emptyTrText += currentTrText + ",";
    });
    emptyTrText = emptyTrText.substring(0, (emptyTrText.length-1));
    emptyTrText = emptyTrText + ")#)}";
    
    /*************Form XML string for getting empty row status*************/
    var particularTblEmptyRowStatus = "{EmptyRowStatus:#Constant$@!(#(";
    $(".blankRow").each(function(){
    	var currentRowStatus = $(this).is(":checked");
    	if(currentRowStatus==false){
    		currentRowStatus="N";
    	}else{
    		currentRowStatus="Y";
    	}
    	particularTblEmptyRowStatus += currentRowStatus + ",";
    });
    particularTblEmptyRowStatus = particularTblEmptyRowStatus.substring(0, (particularTblEmptyRowStatus.length-1));
    particularTblEmptyRowStatus = particularTblEmptyRowStatus + ")#)}";
    
    /*************Form XML string for Base column*************/
    $("#dropDataColUl .parentLi").each(function (i) {
        var thisText = $(this).find(".dataColLevel").text().trim();
        /*if (thisText != "Drop to Create New Level") {
            rowXmlStr += "(" + thisText + (i + 1) + "$";
        }*/
        if(i>0){
        	rowXmlStr += "(" + thisText + "$";
        
	        $(this).find(".childLi").each(function (j) {
	            var thisColNme = $(this).find(".dataColName").text().trim();
	            rowXmlStr += "N|" + thisColNme + ",";
	        });
	        rowXmlStr = rowXmlStr.substring(0, (rowXmlStr.length - 1));
	        rowXmlStr = rowXmlStr + ")";
        }
    });
    rowXmlStr = rowXmlStr + "#)}";
    
    /*************Form XML string for column*************/
    var thisTdLength = 0;
    $(".captionTempTable").eq(captionGridTableIndex).find("thead tr").each(function () {
        if ($(this).find("td").length) {
            thisTdLength = thisTdLength + 1;
        }
    });
    var columnXmlStr = "{Column:#Constant$@!(#";
    var columnName = "";
    $("#"+currentCaptionTblId).find("thead tr").each(function (i) {
        var i = i + 1;
        if (i < thisTdLength) {
            var thisTdText = $(this).find("td").text().trim();
            if (thisTdText != "") {
                columnName += "N|" + thisTdText + ",";
            }
        }
    });
    columnName = columnName.substring(0, (columnName.length - 1));
    columnXmlStr += columnName + "#)}";
    /*************Form XML string for Aggregate***********/
    var aggregateFunctionXmlStr = "{AggregateFunction:#Constant$@!(#";
    $("#"+currentCaptionTblId+" thead tr:last-child").each(function(){
    	if($(this).find("td").length<=0){
    		$(this).parent("thead").find("tr:first-child td").each(function(){
    			var currentMeasureText = $(this).text().trim();
            	if(currentMeasureText !="")
            		aggregateFunctionXmlStr += "SUM$@!"+currentMeasureText + ",";		
    		});
    	}else{
	    	$(this).find("td").each(function(){
	    		var currentMeasureText = $(this).text().trim();
	        	if(currentMeasureText !="")
	        		aggregateFunctionXmlStr += "SUM$@!"+currentMeasureText + ",";	
	    	});
    	}
    });
    aggregateFunctionXmlStr = aggregateFunctionXmlStr.substring(0, (aggregateFunctionXmlStr.length - 1));
    aggregateFunctionXmlStr = aggregateFunctionXmlStr + "#)}";
    
    /*************Form XML string for Scaling***********/
    var scalingAggregateFunctionXmlStr = "{ScalingFunction:#Constant$@!(#";
    $("#"+currentCaptionTblId+" thead tr:last-child").each(function(){
    	if($(this).find("td").length<=0){
    		$(this).parent("thead").find("tr:first-child td").each(function(){
    			var currentMeasureText = $(this).text().trim();
            	if(currentMeasureText !="")
            		scalingAggregateFunctionXmlStr += "1000$@!"+currentMeasureText + ",";		
    		});
    	}else{
	    	$(this).find("td").each(function(){
	    		var currentMeasureText = $(this).text().trim();
	        	if(currentMeasureText !="")
	        		scalingAggregateFunctionXmlStr += "1000$@!"+currentMeasureText + ",";	
	    	});
    	}
    });
    scalingAggregateFunctionXmlStr = scalingAggregateFunctionXmlStr.substring(0, (scalingAggregateFunctionXmlStr.length - 1));
    scalingAggregateFunctionXmlStr = scalingAggregateFunctionXmlStr + "#)}";
    
    /*************Form XML string for Sub total***********/
    var subtotalAggregateFunctionXmlStr = "{SubTotalFunction:#Constant$@!(#";
    var trlength=$("#"+currentCaptionTblId+" thead tr").length;
    var cnt=0;
    $("#"+currentCaptionTblId+" thead tr").each(function(){
    	var tdCnt =$(this).find("td").length;
    	cnt =cnt +tdCnt;
    });
    if(cnt==1 && trlength>1){
    	subtotalAggregateFunctionXmlStr = subtotalAggregateFunctionXmlStr + "#)}";
    }else{
	    $("#"+currentCaptionTblId+" thead tr:not(:last-child)").each(function(){
	    	$(this).find("td").each(function(){
	    		var currentMeasureText = $(this).text().trim();
	        	if(currentMeasureText !="")
	        		scalingAggregateFunctionXmlStr += "Y$@!"+currentMeasureText + ",";	
	    	});
	    });
    }
    subtotalAggregateFunctionXmlStr = subtotalAggregateFunctionXmlStr.substring(0, (subtotalAggregateFunctionXmlStr.length - 1));
    subtotalAggregateFunctionXmlStr = subtotalAggregateFunctionXmlStr + "#)}";
    
    
    /*************Form XML string for Sorting***********/
    var sortingAggregateFunctionXmlStr = "{SortingFunction:#Constant$@!(#";
    $("tbody#queryDivCon tr").each(function(){
		var currentMeasureText = $(this).find("td > a > span").text().trim();
    	if(currentMeasureText !="")
    		sortingAggregateFunctionXmlStr += "asc$@!"+currentMeasureText + ",";	
    });
    sortingAggregateFunctionXmlStr = sortingAggregateFunctionXmlStr.substring(0, (sortingAggregateFunctionXmlStr.length - 1));
    sortingAggregateFunctionXmlStr = sortingAggregateFunctionXmlStr + "#)}";

    /*************Form XML string for Property***********/
    var propertyAggregateFunctionXmlStr = "{PropertyFunction:#Constant$@!(#";
    $("tbody#queryDivCon tr").each(function(){
		var currentMeasureText = $(this).find("td > a > span").text().trim();
    	if(currentMeasureText !="")
    		propertyAggregateFunctionXmlStr += "left$upper$10px$000000$FFFFFF$@!"+currentMeasureText + ",";	
    });
    propertyAggregateFunctionXmlStr = propertyAggregateFunctionXmlStr.substring(0, (propertyAggregateFunctionXmlStr.length - 1));
    propertyAggregateFunctionXmlStr = propertyAggregateFunctionXmlStr + "#)}";
    
    return distinctXmlStr + grandTotalXmlStr + grandTotalTxtXmlStr + detailedFilterXmlStr + summaryFilterXmlStr + aggregateFunctionXmlStr + scalingAggregateFunctionXmlStr + subtotalAggregateFunctionXmlStr + sortingAggregateFunctionXmlStr + propertyAggregateFunctionXmlStr + rowXmlStr + columnXmlStr + totalColumnXmlStr + emptyTrText + particularTblEmptyRowStatus;
}
function fnCheckedBaseLists() {
    var baseColsChkedLength = $(".rowLists .baseCols:checked").length;
    checkedBaseStr = "{Row:#Constant$@!(#(";
    if (baseColsChkedLength == true) {
        $(".rowLists .level").eq(baseColIndex).find(".baseColsLabel").each(function () {
            if ($(this).children(".baseCols").is(":checked")) {
                var currentCheckedBaseCol = $(this).text().trim();
                checkedBaseStr += currentCheckedBaseCol + ",";
            }
        });
    }
    checkedBaseStr = checkedBaseStr.substring(0, (checkedBaseStr.length - 1));
    checkedBaseStr += ")}";
}
//function fnCheckAllLevels(obj){
	
//}
function fnCheckedDimensionLists() {
    checkedDimensionStr = "{Column:#Constant$@!(#(";
    $(".columnLists .captionColsLabel").each(function () {
        if ($(this).children(".captionCols").is(":checked")) {
            var currentCheckedDimensionCol = $(this).text().trim();
            checkedDimensionStr += currentCheckedDimensionCol + ",";
        }
    });
    checkedDimensionStr = checkedDimensionStr.substring(0, (checkedDimensionStr.length - 1));
    checkedDimensionStr += ")}";
}

function fnBuildPrevPanel(highLighted){
    if(highLighted!=undefined){
        var listColsArr = [];
        var thisPreviewAttr = $('#panelSeq' + highLighted).attr('data-preview');
        var thisReportType = $('#panelSeq' + highLighted).attr('data-type');
        if(thisReportType=="C"){
            $('#panelSeq' + highLighted).parent().children("div.prevSec").remove();
            $('#panelSeq' + highLighted).parent().append('<div class="prevSec chartPrevSec '+thisPreviewAttr+'" ><img src="images/'+thisPreviewAttr+'_Prev.png"/></div>');
            $('#panelSeq' + highLighted).parent().addClass("resetTopPosition");
        }else if(thisReportType=="L"){
            
        }else if(thisReportType == "G"){
        	$(".gridPrevSec .captionGridHld").css("width", "auto");
        	$(".gridPrevSec .prevTable").css("height", "auto");
        	var gridTableWidth = 0;
        	$(".gridPrevSec table").each(function(){
        		var thisTblWidth = $(this).outerWidth();
        		gridTableWidth += thisTblWidth;
        	});
        	$(".gridPrevSec").width(gridTableWidth);
        	$('#panelSeq' + highLighted).parent().addClass("resetTopPosition");
        }
    }else{
        $(".grid-stack-item-content .ctn a").each(function(){
            var listColsArr = [];
            var thisPreviewAttr = $(this).attr("data-preview");
            var thisReportType = $(this).attr("data-type");
            if(thisReportType=="C"){
                $(this).parent().children("div.prevSec").remove();
                $(this).parent().append('<div class="prevSec chartPrevSec '+thisPreviewAttr+'"><img src="images/'+thisPreviewAttr+'_Prev.png"/></div>');
            }else if(thisReportType=="L"){
                listColsArr = thisPreviewAttr.split(",");
                var tableStr = "<table><thead>";
                var tbody = "<tbody>"
                var tr = "<tr>";
                var tbodyTr = "<tr>";
                for(i=0; i<listColsArr.length; i++){
                    if(listColsArr[i] !=""){
                        tr += "<th>"+listColsArr[i]+"</th>";
                        tbodyTr += "<td>&nbsp;</td>";
                    }
                }
                tr += "</tr>";
                tbodyTr += "</tr>";
                tableStr += tr + "</thead>";
                tableStr += tbody + tbodyTr + tbodyTr + "</tbody></table>";
                $(this).parent().children("div.prevSec").remove();
                $(this).parent().append('<div class="prevSec listPrevSec">'+tableStr+'</div>');
            }else if(thisReportType == "G"){
            	/*var captionGridDiv = $("#htxtFinalOverallGridXml").val();
            	var captionGridDiv = captionGridDiv.substring((captionGridDiv.lastIndexOf("<GR>") + 4),captionGridDiv.lastIndexOf("</GR>"));
            	$('#panelSeq' + highLighted).parent().children("div.prevSec").remove();
            	$(this).parent().append('<div class="clear prevSec gridPrevSec">'+captionGridDiv+'</div>');*/
            	$(".gridPrevSec .captionGridHld").css("width", "auto");
            	$(".gridPrevSec .prevTable").css("height", "auto");
            	var gridTableWidth = "";
            	$(".gridPrevSec table").each(function(){
            		var thisTblWidth = $(this).outerWidth();
            		gridTableWidth += thisTblWidth; 
            	});
            	$(".gridPrevSec").width(gridTableWidth);
            }
        });
    }
}
function fnConfirmGridPropInfo(){
	if($('.grandtotalFlag').prop("checked") ==true){
		if(!stringHasValue($('#txtGrandTotalGrid').val())){
			$.msgBox({
			    title:"Grand Total Flag",
			    content:"Please enter value for grand total text",
			    type:"error",
			    afterClose: function() { document.getElementById('txtGrandTotalGrid').focus(); }
			});
			return false;
		}
	}
	$.msgBox({
	    type:"info",
	    title:"Information",
	    content:"Kindly save the properties in each tab before proceeding",
	    afterClose: function() {
	    	fnConfirmGridProp();
	    }
	});
}
function fnConfirmGridProp(){
	var combinedConfirmPropertyString = "";
    var isDistinctChecked = $(".distinctFlag").is(":checked");
    if(isDistinctChecked == true){
        isDistinctChecked = "Y";
    }else{
        isDistinctChecked = "N";
    }
    var isGrandTotalChecked = $(".grandtotalFlag").is(":checked");
    if(isGrandTotalChecked == true){
    	isGrandTotalChecked = "Y";
    }else{
    	isGrandTotalChecked = "N";
    }
	var grandTotalString = $('#txtGrandTotalGrid').val();
	var detailedFilterString = $('#txtDetailedFilter').val();
	if(stringHasValue(detailedFilterString)){
		detailedFilterString =replaceAll(detailedFilterString,">", "$gt;");
		detailedFilterString =replaceAll(detailedFilterString,"<", "$lt;");
	}
	var summaryFilterString = $('#txtSummaryFilter').val();
	if(stringHasValue(summaryFilterString)){
		summaryFilterString =replaceAll(summaryFilterString,">", "$gt;");
		summaryFilterString =replaceAll(summaryFilterString,"<", "$lt;");
	}

    /*************Form XML string for getting empty row text*************/
    var confirmEmptyTrText = "{EmptyTrText:#Constant$@!(#(";
    $(".emptyTrPlaceholderText").each(function(){
    	var currentTrText = $(this).text();
    	confirmEmptyTrText += currentTrText + ",";
    });
    confirmEmptyTrText = confirmEmptyTrText.substring(0, (confirmEmptyTrText.length-1));
    confirmEmptyTrText = confirmEmptyTrText + ")#)}";
    
    /*************Form XML string for getting empty row status*************/
    var confirmEmptyRowStatus = "{EmptyRowStatus:#Constant$@!(#(";
    $(".blankRow").each(function(){
    	var currentRowStatus = $(this).is(":checked");
    	if(currentRowStatus==false){
    		currentRowStatus="N";
    	}else{
    		currentRowStatus="Y";
    	}
    	confirmEmptyRowStatus += currentRowStatus + ",";
    });
    confirmEmptyRowStatus = confirmEmptyRowStatus.substring(0, (confirmEmptyRowStatus.length-1));
    confirmEmptyRowStatus = confirmEmptyRowStatus + ")#)}";
    
    
    var confirmDistinct = "{DistinctFlag:#Constant$@!" + isDistinctChecked + "}";
    var confirmGrandTotal = "{GrandTotalFlag:#Constant$@!" + isGrandTotalChecked + "}";
    var confirmGrandTotalString = "{GrandTotalText:#Constant$@!" + grandTotalString + "}";
    var confirmDetailedFilter = "{DetailedFilterText:#Constant$@!" + detailedFilterString + "}";
    var confirmSummaryFilter = "{SummaryFilterText:#Constant$@!" + summaryFilterString + "}";
    
     
    var confirmAggregate = "{AggregateFunction:#Constant$@!(#";
    var confirmAggregateCol = "";
    if($('.choseAggregate').parent().attr('style') !="display: none;"){
        $(".aggregateSection .aggType").each(function(){
        	var aggValue = $(this).children().children(".aggregateSelect").val();
        	var thisText = $(this).children("span.aggL").text();
        	confirmAggregateCol += aggValue + "$@!" + thisText +",";

        });
        confirmAggregateCol = confirmAggregateCol.substring(0, (confirmAggregateCol.length-1));    	
    }
    confirmAggregate +=confirmAggregateCol + "#)}";
    
    /******************** Confirm scaling aggrigate starts**********************/
    
    var confirmScalingAggregate = "{ScalingFunction:#Constant$@!(#";
    var confirmScalingAggregateCol = "";
    if($('.chooseScaling').parent().attr('style') !="display: none;"){
	    $(".scalingAggregateSection .aggType").each(function(){
	    	var aggValue = $(this).children().children("select").val();
	    	var thisText = $(this).children("span.aggL").text();
	    	confirmScalingAggregateCol += aggValue + "$@!" + thisText +",";
	
	    });
	    confirmScalingAggregateCol = confirmScalingAggregateCol.substring(0, (confirmScalingAggregateCol.length-1));
    }
    confirmScalingAggregate +=confirmScalingAggregateCol + "#)}";
    
    var confirmSubTotalAggregate = "{SubTotalFunction:#Constant$@!(#";
    var confirmSubTotalAggregateCol = "";
    $(".subTotalAggregateSection .aggType").each(function(i){
    	var aggValue = $(this).find('.aggR > input').prop("checked");
    	var thisText = $(this).children("span.aggL").text();
    	if(stringHasValue(thisText) && (thisText=="undefined" || thisText===undefined)){
    		thisText =$(".scalingAggregateSection li:eq("+i+")").children("span.aggL:eq(0)").text();
    		$(this).find('.aggL').text(thisText);
    	}
    	if(!stringHasValue(aggValue)){
    		aggValue ="Y";
    	}
    	if(aggValue =="Y"){
    		$(this).find('.aggR').html("<input type='checkbox' checked='checked'>");
    	}else{
    		$(this).find('.aggR').html("<input type='checkbox'>");
    	}
    	if(aggValue =="Y" || aggValue=="true" || aggValue==true || aggValue=="TRUE"){
    		aggValue="Y";
    	}else{
    		aggValue="N";
    	}
    	confirmSubTotalAggregateCol += aggValue + "$@!" + thisText +",";
    });
    confirmSubTotalAggregateCol = confirmSubTotalAggregateCol.substring(0, (confirmSubTotalAggregateCol.length-1));
    confirmSubTotalAggregate +=confirmSubTotalAggregateCol + "#)}";
    
    var confirmSortingAggregate = "{SortingFunction:#Constant$@!(#";
    var confirmSortingAggregateCol = "";
    $(".sortingUlSection .aggType").each(function(){
    	var aggValue = $(this).children("span.aggR").find("select").val();
    	var thisText = $(this).children("span.aggL").text();
    	confirmSortingAggregateCol += aggValue + "$@!" + thisText +",";
    });
    confirmSortingAggregateCol = confirmSortingAggregateCol.substring(0, (confirmSortingAggregateCol.length-1));
    confirmSortingAggregate +=confirmSortingAggregateCol + "#)}";
    
    var confirmPropertyAggregate = "{PropertyFunction:#Constant$@!(#";
    var confirmPropertyAggregateCol = "";
    $(".propertyUlSection .aggType").each(function(){
    	var aggValue = $(this).find("select:eq(0)").val();
    	var aggValue1 = $(this).find("select:eq(1)").val();
    	var aggValue2 = $(this).find("select:eq(2)").val();
    	var aggValue3 = $(this).find("input:eq(0)").val();
    	var aggValue4 = $(this).find("input:eq(1)").val();

    	var thisText = $(this).children("span.aggL").text();
    	confirmPropertyAggregateCol += aggValue+"@"+aggValue1+"@"+aggValue2+"@"+aggValue3+"@"+aggValue4+ "$@!" + thisText +",";
    });
    confirmPropertyAggregateCol = confirmPropertyAggregateCol.substring(0, (confirmPropertyAggregateCol.length-1));
    confirmPropertyAggregate +=confirmPropertyAggregateCol + "#)}";
   
    
    /******************** Confirm scaling aggrigate ends**********************/
    combinedConfirmPropertyString = confirmDistinct + confirmGrandTotal+ confirmGrandTotalString + confirmDetailedFilter + confirmSummaryFilter + confirmAggregate + confirmScalingAggregate + confirmSubTotalAggregate + confirmSortingAggregate + confirmPropertyAggregate + confirmEmptyTrText + confirmEmptyRowStatus;	

    if($("#"+uniqueId).length){
    	$("#"+uniqueId).val(combinedConfirmPropertyString);
    }else{
    	$("#lightcontentQuery").append("<input type='hidden' class='gridGroup' id='" + uniqueId + "' value='' />");
    	$("#"+uniqueId).val(combinedConfirmPropertyString);
    }
    $(".gridPropertiesPop").removeClass("toggleProp");
    $(".grid_property_overlay").hide();
}

function fnOnTreeChange(){
	isDomChanged = true;
	if($("#lightcontentQuery #htxtFinalOverallGridXml").length)
		$("#lightcontentQuery #htxtFinalOverallGridXml").val("");
	$("#lightcontentQuery input[id^='htxtcaptionTempTable']").remove();
	$("#lightcontentQuery input[id^='htxtbaseColTr']").remove();
}

function fnPanelPreview() {
    $("#panelGridPreviewUlLi").remove();
    $("body").append("<ul id='panelGridPreviewUlLi' style='display:none'></ul>");
    var panelCommStr = "";
    var panelFinalCommStrArr = [];
    var panelCaptionFinalString = "";
    var panelMaxRowCount = 0;
    $(".grid-stack-item .ctn a").each(function () {
        panelCaptionFinalString = "";
        var dataGridPrev = $(this).attr("data-preview");
        if ($(this).attr("data-type") == "G") {
            $("#panelGridPreviewUlLi").html('<li class="capParentLi">...</li>');
            var panelMatchTreeUlLiObj = /<captionTreeUlLi><li>...<\/li>(.*?)<\/captionTreeUlLi>/g.exec(dataGridPrev);
            var panelMatchMeasuresObj = /{Measures:#(.*?)\$@!\(#\((.*?)\)#\)}/g.exec(dataGridPrev);
            if(stringHasValue(panelMatchMeasuresObj)){
            var panelGridPrevMeasuresArr = panelMatchMeasuresObj[2].split(")(");
            $("#panelGridPreviewUlLi .capParentLi").html(panelMatchTreeUlLiObj[1]);
            $("#panelGridPreviewUlLi li").each(function (i) {
                if (i > 0) {
                    var thisText = $(this).children("span").text().trim();
                    $("#panelGridPreviewUlLi .capParentLi>li").children("li").addClass("capChildLi");
                    $(this).addClass("capChildLi1");
                    if ($.inArray(thisText, panelGridPrevMeasuresArr) == -1) {
                        $(this).attr("data-coltype", "DI");
                    } else {
                        $(this).attr("data-coltype", "ME");
                    }
                    $(this).children("span").addClass("colName");
                }
            });
            $("#panelGridPreviewUlLi li").each(function (i) {
                if (!$(this).hasClass("capParentLi")) {
                    if (!$(this).children("ul").find("li").length) {
                        $(this).addClass("lastChild");
                    }
                }
            });

            panelFinalCommStrArr = [];
            $("#panelGridPreviewUlLi .capParentLi>li").each(function (i) {
                if ($(this).children("ul").children("li").length) {
                    $(this).find(".lastChild").each(function (j) {
                        panelCommStr = "";
                        $(this).parent().children("li[data-coltype=ME]").each(function () {
                            if ($(this).hasClass("lastChild") == true) {
                                panelCommStr += $(this).children().text() + "|";
                            }
                        });
                        fnPanelGetParentElement(this, $(this).children("span").text());
                        panelFinalCommStrArr.push(panelCommStr);
                    });
                } else {
                    panelFinalCommStrArr.push($(this).children('span').text().trim());
                }
            });
            /*forming unique array from [panelFinalCommStrArr]*/
            var panelInitTableIdArr = panelFinalCommStrArr.filter(function (item, i, ar) { return ar.indexOf(item) === i; });
            for (var i = 0; i < panelInitTableIdArr.length; i++) {
                var panelCurrArr = panelInitTableIdArr[i].split(",");
                var panelCurrentRowCount = panelCurrArr.length;
                if (panelMaxRowCount < panelCurrentRowCount)
                    panelMaxRowCount = panelCurrentRowCount;
            }
            panelCaptionFinalString = "";
            for (var i = 0; i < panelInitTableIdArr.length; i++) {
                var panelTableStr = "<table class='pannelCaptionTempTable' id='pannelCaptionTempTable" + (i + 1) + "'><thead>";
                var tr = "";
                var td = "";
                var panelCurrArr = panelInitTableIdArr[i].split(",");
                var panelCurrentRowCount = panelCurrArr.length;
                //var measureColArr = panelCurrArr[0].split("|");	panelGridPrevMeasuresArr
                var measureColArr = panelGridPrevMeasuresArr[0].split(",");
                var colSpanCount = (measureColArr.length) - 1;
                var rowSpan = (panelMaxRowCount - panelCurrentRowCount) + 1;
                for (var j = ((panelCurrArr.length) - 1) ; j >= 0; j--) {
                    if (panelCurrArr.length != 1) {
                        if (j == 0) {
                            tr += "<tr>";
                            td = "";
                            for (var k = 0; k <= colSpanCount; k++) {
                                td += "<td>" + measureColArr[k] + "</td>";
                            }
                            tr += td + "</tr>";
                        } else if (j == 1) {
                            rowSpan = (panelMaxRowCount - panelCurrentRowCount) + 1;
                            tr += "<tr><td colspan='" + (colSpanCount+1) + "' rowspan='" + rowSpan + "'>" + panelCurrArr[j] + "</td></tr>";
                            if (rowSpan > 1) {
                                while (rowSpan > 1) {
                                    tr += "<tr></tr>";
                                    rowSpan = rowSpan - 1;
                                }
                            }
                        } else {
                            tr += "<tr><td colspan='" + (colSpanCount+1) + "'>" + panelCurrArr[j] + "</td></tr>";
                        }
                    }
                }
                if (panelCurrArr.length == 1) {
                    tr += "<tr><td colspan='" + (colSpanCount+1) + "' rowspan='" + rowSpan + "'>" + panelCurrArr + "</td></tr>";
                    if (rowSpan > 1) {
                        while (rowSpan > 1) {
                            tr += "<tr></tr>";
                            rowSpan = rowSpan - 1;
                        }
                    }
                }
                panelTableStr += tr + "</thead><tbody></tbody></table>";
                panelCaptionFinalString += panelTableStr;

            }
            $(this).parent().find(".gridPrevSec").remove();
            $(this).after('<div class="prevSec gridPrevSec"><div class="gridPrevSecTblHld clear">' + panelCaptionFinalString + '</div></div>');


            //Form base table forpreview panel
            var matchBaseObj = /{BaseColumn:#(.*?)\$@!\(#\((.*?)\)#\)}/g.exec(dataGridPrev);
            var panelGridPrevBaseArr = matchBaseObj[2].split(")(");

            var baseArrayLength = panelGridPrevBaseArr.length;
            var panelBaseTbltr = "";
            var panelBaseTbltd = "";
            for (i = 0; i < baseArrayLength; i++) {
                panelBaseTbltd = "";
                var panelCurrentRowArr = panelGridPrevBaseArr[i].split(",");
                for (j = 0; j < panelCurrentRowArr.length; j++) {
                    panelBaseTbltd += "<td>" + panelCurrentRowArr[j] + "</td>";
                }
                panelBaseTbltr += "<tr>" + panelBaseTbltd + "</tr><tr class='panelEmptyTr'><td>&nbsp;</td></tr>";
            }
            var panelBaseTable = "<table class='pannelBaseTempTable'><thead></thead><tbody>" + panelBaseTbltr + "</tbody></table>";
            $(this).parent().find(".gridPrevSecTblHld table.pannelCaptionTempTable:eq(0)").before(panelBaseTable);
            var panelBaseTableTbodyTrLength = $(this).parent().find(".gridPrevSecTblHld table.pannelBaseTempTable tbody tr").length;
            var panelCaptionTableTr = "";
            for (i = 0; i < panelBaseTableTbodyTrLength; i++) {
                panelCaptionTableTr += "<tr></tr>";
            }
            $(this).parent().find(".pannelCaptionTempTable tbody").append(panelCaptionTableTr);
            var panelCaptionTableEmptyTd = "";
            var panelLastTrTdCount = "";
            $(this).parent().find(".pannelCaptionTempTable").each(function (trCount) {

                panelCaptionTableEmptyTd = "";
                
                if($(this).find("thead tr:last-child td").length<=0){
                	panelLastTrTdCount = $(this).find("thead tr:first-child td").length;
                }else{
                	panelLastTrTdCount = $(this).find("thead tr:last-child td").length;
                }
                //var panelLastTrTdCount = $(this).find("thead tr:last-child td").length;
                for (i = 0; i < panelLastTrTdCount; i++) {
                    panelCaptionTableEmptyTd += "<td>&nbsp</td>";
                }
                $(this).find("tbody tr").append(panelCaptionTableEmptyTd);
            });
            var panelGridPrviewWidth = 0;
            $(this).parent().find(".gridPrevSec table").each(function () {
                var thisTblWidth = $(this).width();
                panelGridPrviewWidth += thisTblWidth;
            });
            $(this).parent().find(".gridPrevSecTblHld").width(panelGridPrviewWidth-2);
            var panelMaxTdCount = "";
            var panelTblTdCountArr = [];
            $(".pannelBaseTempTable tbody tr").each(function (i) {
                var panelThisTdCount = $(this).find("td").length;
                panelTblTdCountArr.push(panelThisTdCount);
            });
            panelMaxTdCount = Math.max.apply(Math, panelTblTdCountArr);
            $(".pannelBaseTempTable tbody tr").each(function (i) {
                var panelThisTdCount = $(this).find("td").length;
                var panelColspanVal = (panelMaxTdCount + 1) - panelThisTdCount;
                if (panelMaxTdCount > panelThisTdCount) {
                    $(this).find("td:last-child").attr("colspan", panelColspanVal);
                }
            });
         } 
        } else if ($(this).attr("data-type") == "L") {
            var panelListPreviewArr = dataGridPrev.split(",");
            var panelListTableStr = "<table><thead>";
            var panelListTableTbodyStr = "<tbody>"
            var tr = "<tr>";
            var panelListTableTbodyTrStr = "<tr>";
            for (i = 0; i < panelListPreviewArr.length; i++) {
                if (panelListPreviewArr[i] != "") {
                    tr += "<th>" + panelListPreviewArr[i] + "</th>";
                    panelListTableTbodyTrStr += "<td>&nbsp;</td>";
                }
            }
            tr += "</tr>";
            panelListTableTbodyTrStr += "</tr>";
            panelListTableStr += tr + "</thead>";
            panelListTableStr += panelListTableTbodyStr + panelListTableTbodyTrStr + panelListTableTbodyTrStr + "</tbody></table>";
            $(this).parent().find(".listPrevSec").remove();
            $(this).after('<div class="prevSec listPrevSec"><div class="listPrevSecTblHld clear">' + panelListTableStr + '</div></div>');
        }
    });
    function fnPanelGetParentElement(obj, thisText) {
        if ($(obj).parent().parent().hasClass("capChildLi1") == true) {
            panelCommStr += ", " + $(obj).parent().parent().children("span").text().trim();
            fnPanelGetParentElement($(obj).parent().parent(), $(obj).parent().parent().children("span").text().trim());
        } else {
            return;
        }
    }
}
function fnRejectConfirm(){
	var reportId = $("#txtreportId").val();
	
	if(!stringHasValue(reportId)){
		$.msgBox({
            title: "Error",
            content: "Report Id is undefined.",
            type: "Error",
        });
		return false;
	}
	
	$.msgBox({
        title: "<message:message code='confirm' javaScriptEscape='true' />",
        content: "You sure to reject the design that's still in progress?",
        type: "confirm",
        buttons: [{ value: confirmYes }, { value: confirmNo }],
        success: function (result) {
            if (result == confirmYes) {
            	fnRejuctWIPReport();
            } else {
            }
        }
    });
}
function fnRejuctWIPReport(){
	var reportId = $("#txtreportId").val();
	if (ajx_req1) {
        ajx_req1.abort();
    }
	var saltToken = $("#txtCsrfPreventionSalt").val();
    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1 = $.ajax({
        url: 'rejectWIPReport.html',
        type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
        data: {reportId:reportId,csrfPreventionSalt:saltToken},
        beforeSend: function () {
            $('#lightcontentHashScript').fadeOut("fast");
            showProgressBar();
        }, complete: function () {
            $.msgBox({
                title: "Reject",
                content: "Rejected successfully",
                type:"success",
                afterClose: function () {
                	fnClearVisionReport();
                }
            });
            hideProgressBar();
            lightCloseForVcConfigMainPopup();
        }, success: function (output) {
        }
    });
}

/*var selFilterConditions = "<select><option value='-1'></option> <option value='='>=</option><option value='>'>&gt;</option><option value='<='>&lt;=</option><option value='<'>&lt;</option><option value='>='>&gt;=</option><option value='!='>!=</option><option value='like'>like</option><option value='not like'>not like</option><option value='in'>in</option><option value='not in'>not in</option><option value='between'>between</option><option value='is not null'>is not null</option><option value='is null'>is null</option> </select>";
var displayColumnArray = [];

function fnDisplayColumn(obj){
	$(".rowAndColumnLists, .aggregateSectionHld").hide();
	$(".gridFilterConditionHld").show();
	displayColumnArray = [];
	if($(obj).is(":checked")){
		//$(".gridFilterCondition").empty();
		$(".detailedFilterUl").show();
		$("#queryDivCon tr").each(function(){
			var displayColumn = $(this).find("span").text();
			displayColumnArray.push(displayColumn);
		});
		
		
		for(displayColumnArrayIndex=0; displayColumnArrayIndex<displayColumnArray.length; displayColumnArrayIndex++){
			var displayColumnLiHtml = "<li><span class='displayCol txtElipsisCol' title='"+displayColumnArray[displayColumnArrayIndex]+"'>"+displayColumnArray[displayColumnArrayIndex]+"</span><span class='filterCndSelect'>"+selFilterConditions+"</span><span class='cndVal'><input type='text' class='ipCndValField' id='txtCndValField"+displayColumnArrayIndex+"' name='cndValField' /></span></li>";
			$(".detailedFilterUl").append(displayColumnLiHtml);
		}
	}else{
		$(".detailedFilterUl").hide();
	}
}

var summaryFilterArray = [];
function fnSummaryFilter(obj){
	$(".rowAndColumnLists, .aggregateSectionHld").hide();
	$(".gridFilterConditionHld").show();
	summaryFilterArray = [];
	if($(obj).is(":checked")){
		//$(".gridFilterCondition").empty();
		$(".summaryFilterUl").show();
		$(".activecaptionTempTable tr").each(function(){
			if(!$(this).is(":last-child") && $(this).children("td").text() !=""){
				var currentColumn = $(this).children("td").text();
				summaryFilterArray.push(currentColumn);
			}
		});
		
		for(summaryFilterArrayIndex=0; summaryFilterArrayIndex<summaryFilterArray.length; summaryFilterArrayIndex++){
			var displayColumnLiHtml = "<li><span class='displayCol txtElipsisCol' title='"+summaryFilterArray[summaryFilterArrayIndex]+"'>"+summaryFilterArray[summaryFilterArrayIndex]+"</span><span class='filterCndSelect'>"+selFilterConditions+"</span><span class='cndVal'><input type='text' class='ipCndValField' id='txtCndValField"+summaryFilterArrayIndex+"' name='cndValField' /></span></li>";
			$(".summaryFilterUl").append(displayColumnLiHtml);
		}
	}else{
		$(".summaryFilterUl").hide();
	}
}*/

function getRegex(firstvariable, mainStyle){
	var secondvariable=";";
    var regExString = new RegExp("(?:"+firstvariable+")(.*?)(?:"+secondvariable+")", "ig");
	var testRE = regExString.exec(mainStyle);
	if (testRE && testRE.length > 1) {  
	    return testRE[1];
	}else{
		return;
	}
}

function fnColProperty(Obj, i) {
    var prpName = $(Obj).attr('data-name');
    var colTypeDef = $(Obj).attr('data-coltype');
    var columnName = $('#txtListColName'+i).val();
    var columnType = "D";
    $('.tabContentTable > table:eq(1) > tbody > tr').each(function(index){
    	if(columnName == $(this).find('#txtActColName'+index).val()){
    		columnType = $(this).find('#txtActColType'+index).val();
    	}
    });
    fnListingPrpPopDrag(i, prpName);
    document.getElementById('lightcontentListingPrp').style.display = 'block';
    document.getElementById('fadecontentListingPrp').style.display = 'block';

    if ($('#' + prpName + i).length > 0) {
        var mainStyle = document.getElementById(prpName + i).value;
		 var extVal =getRegex("font-family:",mainStyle);
		 if (stringHasValue(extVal)) {
             $('.font-select span').html(extVal);
             $('.font-select span').attr("style", "font-family:"+extVal);
		 }else{
             $('.font-select span').html("- Select -");
             $('.font-select span').removeAttr("style");
         }
        	
		 var extVal =getRegex("font-size:",mainStyle);
		 if (stringHasValue(extVal)) {
	         document.getElementById('lstFontSize').value = extVal;
	         $('#lstFontSize').trigger("liszt:updated");
		 }else{
			 document.getElementById('lstFontSize').value = "-1";
             $('#lstFontSize').trigger("liszt:updated");
         }
		 
		 var extVal =getRegex("background-color:",mainStyle);
		 if (stringHasValue(extVal)) {
			 if(!extVal.charAt(0)){
				 extVal ="#"+extVal;
			 }
			 document.getElementById('txtBgColor').value = extVal;
             $('#txtBgColor').attr('style', 'background-image: none; background-color:' + extVal + '; color: #000000;');
             $('#txtBgColor').trigger('blur');
		 }else{
			 document.getElementById('txtBgColor').value = "#FFFFFF";
             $('#txtBgColor').attr('style', 'background-image: none; background-color:#FFFFFF; color: #000000;');
             $('#txtBgColor').trigger('blur');
         }
        	
		 var extVal =getRegex("font-style:",mainStyle);
		 if (stringHasValue(extVal)) {
	         $('.radioSecStyle input').attr('checked', false);
	         $('.'+extVal+'Al').attr('checked', true);
		 }else{
			 $('.radioSecStyle input').attr('checked', false);
       	     $('.radioSecStyle input[value=Normal]').attr('checked', true);
         }
       
		 var extVal =getRegex("text-align:",mainStyle);
		 if (stringHasValue(extVal)) {
			 $('.radioSecAlign input').attr('checked', false);
	         $('.'+extVal+'Al').attr('checked', true);
		 }else{
			 $('.radioSecAlign input').attr('checked', false);
			 if(colTypeDef =="D"){
                 $('.leftAl').attr('checked', true);
             }else{
                $('.rightAl').attr('checked', false);
             }
         }
   
		 var extVal =getRegex("textColor:",mainStyle);
		 if (stringHasValue(extVal)) {
			  if(!extVal.charAt(0)){
				 extVal ="#"+extVal;
			  }
			  document.getElementById('txtColor').value = extVal;
              $('#txtColor').attr('style', 'background-image: none; background-color:' + extVal + '; color: rgb(255, 255, 255);');
              $('#txtColor').trigger('blur');
		 }else{
			 document.getElementById('txtColor').value = "#000000";
             $('#txtColor').attr('style', 'background-image: none; background-color:#000000; color: rgb(255, 255, 255);');
             $('#txtColor').trigger('blur');
         }
       	 
		 var extVal =getRegex("font-weight:",mainStyle);
		 if (stringHasValue(extVal)) {
             $('.font-select span').css("font-weight", extVal);
		 }
        	
		 var extVal =getRegex("drilldown-flag:",mainStyle);
		 if (stringHasValue(extVal)) {
			 if(extVal == "Y")
           		$('#chkDrillDown').attr('checked', true);
           	else
           		$('#chkDrillDown').attr('checked', false);
		 }else{
				$('#chkDrillDown').attr('checked', false);
		 }
		 
		 var extVal =getRegex("drilldown-prop:",mainStyle);
		 if (stringHasValue(extVal)) {
	        $('#hTxtDrillDownScript').val(extVal);
		 }
		 
		 if(columnType == "D"){
			$('.slidingDivListingPrp > .tblHld > table > tbody > tr:last').css('display','none');
       	}else{
       		$('#chkScalingFactor').attr("disabled", false);
       		$('#chkScalingFactor').attr('checked', false);
       		$('.slidingDivListingPrp > .tblHld > table > tbody > tr:last').removeAttr('style');
       	}
		 
		 var extVal =getRegex("scaling-flag:",mainStyle);
		 if (stringHasValue(extVal)) {
          	if(extVal == "Y"){
          		$('#chkScalingFactor').attr('checked', true);
          	}
		 }
		 
		 var last = mainStyle.split(";");
		 var dat=last[last.length-1].split(":");
		 if (stringHasValue(dat[1])) {
             $('#listScalingFactorProp').val(dat[1]);
			 $('#listScalingFactorProp').trigger("liszt:updated");
		 }else{
			 $("#listScalingFactorProp").val($("#listScalingFactorProp option:first").val());
			 $('#listScalingFactorProp').trigger("liszt:updated");
		 }
    }
}
function fnDrillDownProp(){
	document.getElementById('lightcontentDrillDownProp').style.display = 'block';
    document.getElementById('fadecontentDrillDownProp').style.display = 'block';
    fnListingDrillDownProp();
	var c=$('#lightcontentDrillDownProp').attr('class');
    if(c=='white_overlaycontentDrillDownProp ui-draggable expand' || c=='white_overlaycontentDrillDownProp ui-draggable expand1' || c=='white_overlaycontentDrillDownProp expand' || c=='white_overlaycontentDrillDownProp expand1'){
    	$(".slidingDiv").slideToggle();
        $(this).toggleClass("expanded");
       
        if(screen.height<=768){
        	$('.white_overlaycontentDrillDownProp').toggleClass("expand1");
        }else{
        	$('.white_overlaycontentDrillDownProp').toggleClass("expand");
        }
        $('#lightcontentDrillDownProp').removeAttr('style');
        $('#lightcontentDrillDownProp').css('display','block');
        $('#lightcontentDrillDownProp').css('cursor','move');
        $('#lightcontentDrillDownProp').css('z-index','1002');
        var w=$('#center').parent().width();
	 	var aw=(w-586)/2;
	 	$('.white_overlaycontentDrillDownProp').css('left',aw);
	 	$('.white_overlaycontentDrillDownProp').css('right',aw);
    }
    var drillDownScript = $('#hTxtDrillDownScript').val();
    drillDownScript = drillDownScript.replace(/#/g , "@HASH@");
	var queryString = 'drillDownPropScript='+drillDownScript;
	var saltToken = $("#txtCsrfPreventionSalt").val();
	var reportTitle = document.getElementById('txtReportTitle').value;
    var reportDesc = document.getElementById('txtReportDesc').value;
	queryString = queryString + '&reportId='+$('#txtreportId').val();
	queryString = queryString + '&reportTitle=' + reportTitle;
    queryString = queryString + '&reportDescription=' + reportDesc;
	queryString = queryString + '&mainReportStatus='+$('#txtReportStat').attr('data-actstatus');
	queryString=queryString+'&csrfPreventionSalt='+saltToken;
    if(ajx_req1){
	  	ajx_req1.abort();
   	}
    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1= $.ajax({ url: 'vcReportDesignDrillDownProp.html?'+queryString,
    	type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
    	beforeSend: function (){
        	document.getElementById('lightcontentDrillDownProp').style.display='none';
			document.getElementById('fadecontentDrillDownProp').style.display='none';	
	    	showProgressBar();
	    }, complete: function (){
	    	hideProgressBar();
        	document.getElementById('lightcontentDrillDownProp').style.display='block';
			document.getElementById('fadecontentDrillDownProp').style.display='block';		
	    }, success: function(output) {
	    	if(output!="" && output!="0"){
	        	$('#lightcontentDrillDownProp').html(output);
	        }else{
	        	$('#lightcontentDrillDownProp').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound"/>"/></p>');
	        }
		}
    });
}
function lightcloseDrillDownProp() {
    document.getElementById('lightcontentDrillDownProp').style.display = 'none';
    document.getElementById('fadecontentDrillDownProp').style.display = 'none';
    $('#lightcontentListingPrp > #commonOverlay').remove();
}
function fnListingDrillDownProp() {
    $('#lightcontentListingPrp').append('<div id="commonOverlay" style="z-index:22 !important;"></div>');
    $("#lightcontentDrillDownProp").draggable({
        containment: "body",
        cursor: "move",
        handle: ".wowwindow-controlbar"
    });
}
$(window).load(function(){
	jscolor.installByClassName("jscolor");
});
function fnSingleton(obj) {
    var seq = $(obj).attr('data-seq');
    $(obj).find('i').css('color', '#23a0cf');
    $('#chart' + seq).find('i').css('color', '#000');
    $('#list' + seq).find('i').css('color', '#000');
    $('#grid' + seq).find('i').css('color', '#000');
    $('#panelSeq' + seq).attr('data-type', 'S');
    $(obj).parents('.objIcon').find(".vcHeadIconsPanel").removeClass("reptType");
    $(obj).addClass("reptType");
    $('#panelSeq' + seq).text("Singleton Report");
    if($(".singletonPrevSec").length){
    	$(".singletonPrevSec").show();
    }
}
function fnClickMes() {
	$('ul.measuresSingletonOnlyUl').html('');
}
function fnClickDim() {
	$('ul.dimensionsSingletonOnlyUl').html('');
}

function fnMaskingBy(Obj, i) {
  $("#partialMaskingTypeTr").hide();		
  $('#ListingDivCon tr:eq(' + i + ')').removeAttr('style');
  $('#ListingDivCon tr:eq(' + i + ')').attr('data-name', '');
  if ($("#txtMaskingBy" + i).prop('checked') == true) {
      $("#txtMaskingBy" + i).val('Y');
  } else {
      $("#txtMaskingBy" + i).val('N');
  }
  document.getElementById("txtFirstPartialCharacter").value=$("#txtMaskingFirstPartial" + i).val();
  document.getElementById("txtLastPartialCharacter").value=$("#txtMaskingLastPartial" + i).val();
  document.getElementById("txtCharacter").value=$("#txtMaskingChar" + i).val();
	      
  fnListingMaskingDrag(i);
  $("#maskCloseCls").attr("onclick","lightcloseListingMask('Close','"+i+"')");

  $(".maskCls").attr("onclick","lightcloseListingMask('Cancel','"+i+"')");
  	var ch=$("#txtMaskingChar" + i).val();
	var ph=$("#txtMaskingFirstPartial" + i).val();
	var lh=$("#txtMaskingLastPartial" + i).val();

	if(!stringHasValue(ch) && !stringHasValue(ph)) {
	   $('.FullAl').prop('checked',true);
	   $('.PartialAl').prop('checked',false);
	   document.getElementById('partialMaskingTypeTr').style.display = 'none';
	   document.getElementById("txtCharacter").disabled = false; 
	}
	$('.FullAl').prop('checked',true);
	if (stringHasValue(ch)) {
	  $('.FullAl').prop('checked',true);
	  $('.PartialAl').prop('checked',false);
 	  document.getElementById('partialMaskingTypeTr').style.display = 'none';
 	  document.getElementById("txtCharacter").disabled = false; 
	  document.getElementById("txtFirstPartialCharacter").value = ""; 
	  document.getElementById("txtLastPartialCharacter").value = ""; 
	}
	if (stringHasValue(ph)) {
	  $('.PartialAl').prop('checked',true);
	  $('.FullAl').prop('checked',false);
	  $("#partialMaskingTypeTr").show();
	  document.getElementById("txtCharacter").disabled = true; 
	  document.getElementById("txtCharacter").value = ""; 
	}
  document.getElementById('lightcontentListingMask').style.display = 'block';
  document.getElementById('fadecontentListingMask').style.display = 'block';
}
function fnListingMaskingDrag(i) {
	$('.slidingDivListingMask').css('width', '100%');
    $('body').css('overflow', 'hidden');
    $('#fontTest').html($('#ListingDivCon tr:eq(' + i + ') td').html());
    $('.slidingDivListingMask .confirmTable #buttonSave').attr('onclick', 'fnListingMaskConfirm(' + i + ')');
    $('#lightcontentQuery').append('<div id="commonOverlay" style="z-index:22 !important;"></div>');
    $("#lightcontentListingMask").draggable({
        containment: "body",
        cursor: "move",
        handle: ".wowwindow-controlbar"
    });
}
function fnListingMaskConfirm(i) {
	var allowedCharacters="*#_%$X";
	var txtCharacter = document.getElementById("txtCharacter").value;
	var firstPartialMaskingChar = document.getElementById("txtFirstPartialCharacter").value;
	var lastPartialMaskingChar = document.getElementById("txtLastPartialCharacter").value;
	var radioSelected = $('.radioSecStyle input[name=maskStyle]:checked').val();
	if(radioSelected=="Full"){
		 if (!stringHasValue(txtCharacter)) {
			 showAlert("Mask Character", "Please enter the character", msgErrorCode, 'txtCharacter');
			 return false;
		 }
		 $("#txtMaskingChar"+ i).val(txtCharacter);
		 var firstIndex = allowedCharacters.indexOf(txtCharacter);
	     if(firstIndex==-1){ 
        	 showAlert("Mask Character", "Please enter only allowed Characters *#_%$X", msgErrorCode, '');
			 return false;
	      }
	 }
	 if(radioSelected=="Partial"){
		 if (!stringHasValue(firstPartialMaskingChar) && !stringHasValue(lastPartialMaskingChar)) {
			 showAlert("Mask Character", "Please enter the partial character", msgErrorCode, '');
			 return false;
		 }
		 		 
		 $("#txtMaskingFirstPartial"+i).val(firstPartialMaskingChar);
		 $("#txtMaskingLastPartial"+i).val(lastPartialMaskingChar);
		 
		 for (var lp = 0; lp < lastPartialMaskingChar.length; lp++) {
			  var charac = lastPartialMaskingChar.charAt(lp);
		        var firstIndex = allowedCharacters.indexOf(charac); 
		        if(firstIndex==-1){
		        	 showAlert("Mask Character", "Please enter only allowed Characters *#_%$X", msgErrorCode, '');
					 return false;
		        }
		  }
	 }
	  
	 $("#txtMaskingType"+ i).val(radioSelected);
	 $("#txtMaskingBy"+i).val('Y');
	 $("#txtMaskingBy"+i).prop('checked',true);
	 document.getElementById('lightcontentListingMask').style.display = 'none';
	 document.getElementById('fadecontentListingMask').style.display = 'none';
	 $('#lightcontentQuery > #commonOverlay').remove();
}
function lightcloseListingMask(type,i) {
	if(type=="Cancel"){
      $("#txtMaskingBy" + i).val('N');
      $("#txtMaskingBy" + i).prop('checked',false);
      $("#txtMaskingChar" + i).val('');
      $("#txtMaskingType" + i).val('');
      $("#txtMaskingFirstPartial" + i).val('');
      $("#txtMaskingLastPartial" + i).val('');
	}else{
		var ch=$("#txtMaskingChar" + i).val();
		var ph=$("#txtMaskingFirstPartial" + i).val();
		var lh=$("#txtMaskingLastPartial" + i).val();

		if (!stringHasValue(ch) && !stringHasValue(ph)) {
			  $("#txtMaskingBy"+i).val('N');
		      $("#txtMaskingBy"+i+"").prop('checked',false);
		      $('.FullAl').prop('checked',true);
		      $('.PartialAl').prop('checked',false);
		 	 document.getElementById('partialMaskingTypeTr').style.display = 'none';
			 document.getElementById("txtCharacter").disabled = false; 
		}else{
			$("#txtMaskingBy"+i).val('Y');
			$("#txtMaskingBy"+i).prop('checked',true);
		}
	}
    document.getElementById('lightcontentListingMask').style.display = 'none';
    document.getElementById('fadecontentListingMask').style.display = 'none';
    $('#lightcontentQuery > #commonOverlay').remove();
}
function fnFullText(){
	 document.getElementById("txtCharacter").disabled = false; 
	 document.getElementById('partialMaskingTypeTr').style.display = 'none';
	 document.getElementById('txtCharacter').value="";
	 $('.slidingDivListingMask .confirmTable table').css('width', '');
	 $('.slidingDivListingMask .confirmTable table').css('margin-left', '');
}
function fnPartialText(){
	 document.getElementById('txtCharacter').value="";
	 document.getElementById('txtFirstPartialCharacter').value="";
	 document.getElementById('txtLastPartialCharacter').value="";
	 $("#partialMaskingTypeTr").show();
	 document.getElementById("txtCharacter").disabled = true; 
	 $('.slidingDivListingMask .confirmTable table').css('width', '218');
	 $('.slidingDivListingMask .confirmTable table').css('margin-left', '88px');
}

function addFreeTextPanel(obj){
	 var seq =$(obj).parent().find('a').attr('data-seq');
	 var mainStyle =$(obj).parent().find('.panelTheme').attr('style');
	 var subReportId = $(obj).parent().find('a').attr('data-subreportid');

     var extVal =getRegex("background-color:",mainStyle);
     var color="006599";
 		if (stringHasValue(extVal)) {
 			extVal=extVal.trim();
 			var color ="";
 			if(extVal.indexOf("#")!="-1"){
 				color = extVal;	
 			}else{
 				color =rgb2hex(extVal);
 			}
      }
 	  color=color.replace("#","");
	 
	 var size =$(obj).parent().find('select#FreeFontSize option:selected').text();
	
	 var txtVal = $(obj).parent().find('input#txtFreeCnt').val();
	 var activeQueryId = $(obj).parent().find('a').attr('data-queryid');
	 if (!stringHasValue(activeQueryId) && !stringHasValue(txtVal)) {
         showAlert("Free Text", "Please enter a text or select a query", msgErrorCode, '');
         return false;
     }
	 if (stringHasValue(activeQueryId) && stringHasValue(txtVal)) {
	        $.msgBox({
                title: "<message:message code='confirm' javaScriptEscape='true' />",
                content: "You entered the text and selected a query. Do you want to confirm with text?",
                type: "confirm",
                buttons: [{ value: confirmYes }, { value: confirmNo }],
                success: function (result) {
                    if (result == confirmYes) {
                    	activeQueryId="";
                    	$(obj).parent().find('a').attr('data-queryid','');
                    } else {
                    	txtVal="";
                    	$(obj).parent().find('input#txtFreeCnt').val('');
                    }
                }
            });
	        return;
     }
	 var queryType ="";
	 if (stringHasValue(activeQueryId)){
		 queryType = $('.' + activeQueryId).attr('data-querytype');
		 if (!stringHasValue(queryType)) {
	    	var checkdata= activeQueryId.substring(0, 5);
	    	if(checkdata=="VCQD_"){
	    		queryType="D";	
	    	}else{
	    		queryType="M";
	    	}
		}
	 } 
	 var reportId = document.getElementById('txtreportId').value;
	 var reportTitle = document.getElementById('txtReportTitle').value;
	 var reportDesc = document.getElementById('txtReportDesc').value;

	 var queryString = '';
	 	queryString = queryString + '&reportId=' + reportId;
	 	queryString = queryString + '&reportTitle=' + reportTitle;
	 	queryString = queryString + '&reportDescription=' + reportDesc;
	    queryString = queryString + '&reportType=T';
	    queryString = queryString + '&queryId=' + activeQueryId;
	    queryString = queryString + '&queryType=' + queryType;
	    queryString = queryString + '&tabId=1';
	    queryString = queryString + '&panelTitle=TEXT';
	    queryString = queryString + '&panelColor=' + color;
	    queryString = queryString + '&panelSize=' + size;
	    queryString = queryString + '&panelVal=' + txtVal;
	    queryString = queryString + '&subReportId=' + subReportId;

	    var panReportType = document.getElementById('txtpanelReportType').value;
	    var urlEncoded = encodeURI('getPanelVcReportDesign.html?' + queryString);
		if (stringHasValue(panReportType)) {
		    var actStatus = $('#txtReportStat').attr('data-actstatus');
		    queryString = queryString + '&vrdStatus=' + actStatus;
		    urlEncoded = encodeURI('modifyPanelVcReportDesign.html?' + queryString);
		}

	    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1 = $.ajax({
	          url: urlEncoded,
	          type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	          async: true,
	          beforeSend: function () {
	              showProgressBar();
	          }, complete: function () {
	              hideProgressBar();
	          }, success: function (output) {
	              if (output != "" && output != "0") {
	                  var el = document.createElement('div');
	                  el.innerHTML = output;
	                  var severityCheck = $(el).find('#txtSeverityCheck').val();
	                  var SeverityDescCheck = $(el).find('#txtSeverityDescCheck').val();
	                  var subReportId = $(el).find('#htxtSubReportId').val();
	                  var subTabId = $(el).find('#htxtDataTabId').val();
	                  var subStatus= $(el).find('#htxtDataStatus').val();
	                  subReportPreview = $(el).find('#htxtSubReportPreview').val();
	                  if (severityCheck == "S") {
	                   	  fnChackAndUpdateStatus();
	                      $.msgBox({
	                          title: vcReportDesignSubReport,
	                          content: SeverityDescCheck,
	                          type: "success",
	                          afterClose: function () {
	                          	 $(obj).parent().find('a').attr('data-queryid', activeQueryId);
	                          	 $(obj).parent().find('a').attr('data-subreportid', subReportId);
	                          	 $(obj).parent().find('a').attr('data-tabid', subTabId);
	                          	 $(obj).parent().find('a').attr('data-status', subStatus);
	                          	 $(obj).parent().find('a').attr('data-preview', subReportPreview);
	                          	 
	                              $('#txtpanelReportType').val($('#txtpanelReportType').val() + "," + $(obj).parent().find('a').attr('data-type'));
	                              $('#txtPanelReportQueryID').val($('#txtPanelReportQueryID').val() + "," + 1 + "@-@" + $(obj).parent().find('a').attr('data-queryid'));
	                              $('#txtExistingRec').val("true");

	                              var panID = $(obj).parent().find('a').attr('id');
	                            	panID=panID.replace("panelSeq","");
	                            	
	                              lightcloseQuery();
	                              lightclosePanelInfo();
	                              fnBuildPrevPanel(panID);
	                              fnPanelPreview();
	                          }
	                      });
	                  } else {
	                      showAlert(vcReportDesignSubReport, SeverityDescCheck, msgErrorCode, '');
	                      return false;
	                  }
	              } else {
	                  showAlert(vcReportDesignSubReport, msgErrorCode, msgErrorCode, '');
	                  return false;
	              }
	          }
	      });
}


function removePanelDis(obj) {
	
 	var panType= $(obj).parent().find('a').attr('data-type');
 	var panSubID= $(obj).parent().find('a').attr('data-subreportid');
 	var panPrev= $(obj).parent().find('a').attr('data-preview');
 	var panQID= $(obj).parent().find('a').attr('data-queryid');
 	var panStat= $(obj).parent().find('a').attr('data-status');
 	var panSq= $(obj).parent().find('a').attr('data-seq');
 	var panTabID= $(obj).parent().find('a').attr('data-tabid');

  	var panID = $(obj).parent().find('a').attr('id');
  	panID=panID.replace("panelSeq","");
  	
    var cnt = $('.grid-stack-item').length;
    if (cnt == "0") {
    	$("#ctnTranslate").remove();
        $("<div class='ctn' id='ctnTranslate'><span>Click on add panel icon to create reports </span><i class='s12 iconic-icon-new-window' aria-hidden='true'></i></div>").insertBefore(".container-fluid");
    }
    
    var reportType=panType;
    var queryId = panQID;
    var subReportId = panSubID;
    var tab =panTabID;
    var tabId =panTabID;
    var seq =panSq;
    var testSeq =panSq;

   	var freeText =$(obj).parent().find('input#txtFreeCnt').val();
    	
    if ( (stringHasValue(freeText) || stringHasValue(queryId)) && stringHasValue(reportType)) {

        var reportTitle = document.getElementById('txtReportTitle').value;
        var vrdStatus = document.getElementById('lstVrdStatus').value;
        var reportId = document.getElementById('txtreportId').value;
        var reportTitle = document.getElementById('txtReportTitle').value;
        var reportDesc = document.getElementById('txtReportDesc').value;
        if (!stringHasValue(reportId)) {
            showAlert("Report ID", "Please enter value for Report ID", msgErrorCode, 'txtreportId');
            return false;
        }

        var queryString = "";
        var saltToken = $("#txtCsrfPreventionSalt").val();
        queryString = "reportId=" + reportId;
        queryString = queryString + '&reportTitle=' + reportTitle;
        queryString = queryString + '&reportDescription=' + reportDesc;
        queryString = queryString + "&queryId=" + queryId;
        queryString = queryString + "&subReportId=" + subReportId;
        queryString = queryString + "&vrdStatus=" + vrdStatus;
        queryString = queryString + "&reportType=" + reportType;
        queryString=queryString+'&csrfPreventionSalt='+saltToken;
       /* if (!stringHasValue(tabId)) {
            queryString = queryString + "&tabId=" + panSq;
        } else {
            queryString = queryString + "&tabId=" + tabId;
        }*/
        queryString = queryString + "&tabId=" + tabId;
        $.msgBox({
            title: confirm,
            content: "Do you want to remove this panel from report [" + reportTitle + "] ?",
            type: "confirm",
            buttons: [{ value: confirmYes }, { value: confirmNo }],
            success: function (result) {
                if (result == confirmYes) {
                    fnScreenAudit("PoolCodes.htm", "ABCMENU", "ABCMENU");   ajx_req1 = $.ajax({
                        url: 'deletePanelVcReportDesign.html',
                        data: queryString,
                        type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
                        beforeSend: function () {
                            showProgressBar();
                        }, complete: function () {
                            hideProgressBar();
                        }, success: function (output) {
                            if (output != "" && output != "0") {
                                var el = document.createElement('div');
                                el.innerHTML = output;
                                var severityCheck = $(el).find('#txtSeverityCheck').val();
                                var SeverityDescCheck = $(el).find('#txtSeverityDescCheck').val();
                                if (severityCheck == "S") {
                                    $.msgBox({
                                        title: alertVcReportDesign,
                                        content: SeverityDescCheck,
                                        type: "success",
                                        afterClose: function () {
                                        	if(document.getElementById('lstVrdStatus').value!="0"){
	                                            var exactPanSeq = testSeq - 1;
	                                            $('.grid-stack-item:eq(' + exactPanSeq + ')').remove();
	                                            setTimeout(function(){
	                                            	altSeq();
	                                            }, 1000);
                                        	}else{
                                        			var exactPanSeq = testSeq - 1;
                                        			var k=exactPanSeq;
                                        			$(obj).parent().find('a').attr('data-status', "9");
                                                    $(obj).parent().find('img:eq(1)').css('display','none');
                                                    $(obj).parent().find('img:eq(2)').css('display','none');
                                                    $(obj).parent().find('img:eq(3)').css('display','inline-block');
                                                  	$(obj).parent().find('img:eq(3)').attr('onclick', "fnActivatePanel('" + seq + "','" + queryId + "','" + subReportId + "','" + reportType + "','" + tabId + "')");
                                                  	$(obj).parent().find('img:eq(3)').attr('title', 'Activate');
                                                  	
                                                    $('.grid-stack-item:eq(' + k + ') .grid-stack-item-content').css('background-color', '#ececec');
                                                    $(obj).parent().append('<div id="appText">Activate panel by clicking on activate icon<div>');
                                             }
                                        }
                                    });
                                } else {
                                    showAlert(msgVcReportDesign, SeverityDescCheck, msgErrorCode, '');
                                    return false;
                                }
                            } else {
                                showAlert(msgVcReportDesign, msgErrorCode, msgErrorCode, '');
                                return false;
                            }
                        }
                    });
                }
            }
        });
    } else {
        var exactPanSeq = seq - 1;
        $('.grid-stack').data('gridstack').remove_widget($('.grid-stack-item:eq(' + exactPanSeq + ')'));
        //$('.grid-stack-item:eq('+exactPanSeq+')').remove();
        setTimeout(function(){
        	altSeq();
        }, 1000);
        var cnt = $('.grid-stack-item').length;
        if (cnt == "0") {
        	$("#ctnTranslate").remove();
            $("<div class='ctn' id='ctnTranslate'><span>Click on add panel icon to create reports </span><i class='s12 iconic-icon-new-window' aria-hidden='true'></i></div>").insertBefore(".container-fluid");
        }
    }
}


/*******************Search Queries Manual and Design*****************************/
function searchQueriesInBoth(type){
	if (!stringHasValue(type)) {
	}else{
	  $('#searchQueries').val('');
	}
	if($('.gdl-accordion li:eq(0) > div').css('display')=="block"){
		nextPageDataProvider(0,"search");
	}else{
		nextPageDesignDataProvider(0,"search");
	}
}
function nextPage(d){
	$('.gdl-accordion > li:eq(1) > div:eq(0)').css('display','none');
	$('.gdl-accordion > li:eq(0) > div:eq(0)').css('display','block');
	var index = parseInt(document.getElementById("txtManualInternalStatus").value);
	if(index == 0)
		index = index + 1;
	index +=d;
	nextPageDataProvider(index,"");	
}
var ajx_req2;
function nextPageDataProvider(start,search){
	document.getElementById("txtManualCurrentPage").value = start;
	document.getElementById("txtManualInternalStatus").value = start;
    if(ajx_req2){
    	ajx_req2.abort();
   	}
   	var queryString = '';
    if (!stringHasValue(search)) {
       	queryString=queryString+'&totalRows='+document.getElementById("txtManualTotalRows").value;
    	queryString=queryString+'&currentPage='+document.getElementById("txtManualCurrentPage").value;
      	queryString=queryString+'&internalStatus='+document.getElementById("txtManualInternalStatus").value;
    }else{
    	queryString=queryString+'&queryId='+document.getElementById("searchQueries").value;
    	var currentStatus = $('#txtReportStat').attr('data-actstatus');
    	queryString=queryString+'&vrdStatus='+currentStatus;

    }
	$('.queryListUlManual').html('<img class="ajax-loader" style="margin-left:-45px;margin-top:-45px;" src="images/loading.png"/>');
	ajx_req2= $.ajax({     	
    	  url: 'queryPopupManual.html?'+queryString,
	 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	   beforeSend: function (){
     	  }, complete: function (){
    	  },success: function(output) {
		 	 if(output!=""){
		 		var el = document.createElement('div');
                el.innerHTML = output;
                var queryListUlManualHTML = $(el).find('.queryListUlManual').html();
			 	$('.queryListUlManual').html(queryListUlManualHTML);
			 	$('#txtManualTotalRows').val($(el).find('#txtManualTotalRows').val());
			 	$('#txtManualCurrentPage').val($(el).find('#txtManualCurrentPage').val());
			 	$('#txtManualInternalStatus').val($(el).find('#txtManualInternalStatus').val());
			 	$('#pageManual').html($(el).find('#pageManual').html());
		      }else{
		 		$('.queryListUlManual').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
		      }
 			}
	  });
}

function nextPageDesign(d){
	$('.gdl-accordion > li:eq(0) > div:eq(0)').css('display','none');
	$('.gdl-accordion > li:eq(1) > div:eq(0)').css('display','block');
	var index = parseInt(document.getElementById("txtDesignInternalStatus").value);
	if(index == 0)
		index = index + 1;
	index +=d;
	nextPageDesignDataProvider(index,"");	
}
function nextPageDesignDataProvider(start,search){
	document.getElementById("txtDesignCurrentPage").value = start;
	document.getElementById("txtDesignInternalStatus").value = start;
    if(ajx_req2){
	  	ajx_req2.abort();
   	}
   	var queryString = '';
    if (!stringHasValue(search)) {
	   	queryString=queryString+'&designTotalRows='+document.getElementById("txtDesignTotalRows").value;
	  	queryString=queryString+'&designCurrentPage='+document.getElementById("txtDesignCurrentPage").value;
	  	queryString=queryString+'&designInternalStatus='+document.getElementById("txtDesignInternalStatus").value;
    }else{
    	queryString=queryString+'&queryId='+document.getElementById("searchQueries").value;
    	var currentStatus = $('#txtReportStat').attr('data-actstatus');
    	queryString=queryString+'&vrdStatus='+currentStatus;
    }
	$('.queryListUlDesign').html('<img class="ajax-loader" style="margin-left:-45px;margin-top:-45px;" src="images/loading.png"/>');
	ajx_req2= $.ajax({     	
    	  url: 'queryPopupDesign.html?'+queryString,
	 	  type: 'post',headers: {"Authorization": 'Bearer '+checkCookie("accessToken")+'!@#'+checkCookie("refreshToken")},
	 	   beforeSend: function (){
     	  }, complete: function (){
    	  },success: function(output) {
		 	 if(output!=""){
		 		var el = document.createElement('div');
                el.innerHTML = output;
                var queryListUlDesignHTML = $(el).find('.queryListUlDesign').html();
			 	$('.queryListUlDesign').html(queryListUlDesignHTML);
			 	$('#txtDesignTotalRows').val($(el).find('#txtDesignTotalRows').val());
			 	$('#txtDesignCurrentPage').val($(el).find('#txtDesignCurrentPage').val());
			 	$('#txtDesignInternalStatus').val($(el).find('#txtDesignInternalStatus').val());
			 	$('#pageDesign').html($(el).find('#pageDesign').html());
		      }else{
		 		$('.queryListUlDesign').html('<p style="padding:5px;color:red;"><message:message code="sorryNoRecordsFound" javaScriptEscape="true" /></p>');
		      }
 			}
	  });
}
/*******************Search Queries Manual and Design*****************************/
