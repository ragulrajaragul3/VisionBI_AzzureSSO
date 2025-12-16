<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01//EN" "http://www.w3.org/TR/html4/strict.dtd">
<%
	String swfFileName = (String)request.getParameter("swfFileName");
	String chartName = (String)request.getParameter("chartName");
	String xmlString = (String)request.getParameter("xmlString");
%>
<html>
  <head>
    <title>PHP AJAX Example</title>
  </head>
  <body onload="MakeRequest();window.resizeTo(100,100)">
  <script language="JavaScript">
function getXMLHttp()
{
  var xmlHttp

  try
  {
    //Firefox, Opera 8.0+, Safari
    xmlHttp = new XMLHttpRequest();
  }
  catch(e)
  {
    //Internet Explorer
    try
    {
      xmlHttp = new ActiveXObject("Msxml2.XMLHTTP");
    }
    catch(e)
    {
      try
      {
        xmlHttp = new ActiveXObject("Microsoft.XMLHTTP");
      }
      catch(e)
      {
        alert("Your browser does not support AJAX!")
        return false;
      }
    }
  }
  return xmlHttp;
}

function MakeRequest()
{
  var xmlHttp = getXMLHttp();
  //var xmlString= "<chart caption='Profit trend by Products for last 6 months' yAxisName= 'Product' ><styles><definition><style name = 'myCaptionFont' type='font' font='Verdana' size='10' bold='1' color='000000'/></definition><application><apply toObject='Caption' styles='myCaptionFont'/></application></styles><categories><category label='Jan-11'/><category label='Feb-11'/><category label='Mar-11'/><category label='Apr-11'/><category label='May-11'/><category label='Jun-11'/></categories><dataset seriesName='Global Transaction S'><set value='504.0'/><set value='338.0'/><set value='489.0'/><set value='489.0'/><set value='422.0'/><set value='219.0'/></dataset><dataset seriesName='Retail Banking Produ'><set value='2002.0'/><set value='866.0'/><set value='104.0'/><set value='57.0'/><set value='32.0'/><set value='130.0'/></dataset><dataset seriesName='Corporate Finance'><set value='1947.0'/><set value='1682.0'/><set value='1782.0'/><set value='1472.0'/><set value='1664.0'/><set value='174.0'/></dataset><dataset seriesName='Channels'><set value='7.0'/><set value='8.0'/><set value='16.0'/><set value='6.0'/><set value='8.0'/><set value='2.0'/></dataset><dataset seriesName='Cards'><set value='9.0'/><set value='9.0'/><set value='11.0'/><set value='11.0'/><set value='10.0'/><set value='2.0'/></dataset><dataset seriesName='Treasury'><set value='2871.0'/><set value='1423.0'/><set value='991.0'/><set value='2089.0'/><set value='954.0'/><set value='240.0'/></dataset><dataset seriesName='Product Other'><set value='2589.0'/><set value='1182.0'/><set value='1631.0'/><set value='1290.0'/><set value='1636.0'/><set value='317.0'/></dataset></chart>";
  var swfFileName ="<%=swfFileName%>";
  var chartName ="<%=chartName%>";
  var xmlString ="<%=xmlString%>";
/*  xmlHttp.onreadystatechange = function(){
    if(xmlHttp.readyState == 4){
      HandleResponse(xmlHttp.responseText);
    }
  }*/
  xmlHttp.open("GET", "http://10.16.1.5:6600/FCImage/ajax.php?inputString="+xmlString+"&swfFileName="+swfFileName+"&chartName="+chartName, true); 
  xmlHttp.send(null);
}

function HandleResponse(response)
{
  alert(response);
  document.getElementById('ResponseDiv').innerHTML = response;
}
setTimeout("fnCloseWindow()", 3000); // Milliseconds.
function fnCloseWindow(){
	window.open("",'_self',''); //this is needed to close this
	window.close();
} 
  </script>
  </body>
</html>