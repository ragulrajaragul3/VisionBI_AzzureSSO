<%@page contentType="text/html" pageEncoding="UTF-8"%>
<link type="text/css" rel="stylesheet" href="css/vision.css">
<script type="text/javascript">
function fnClose(){
	window.close();
}
</script>
<div class="myCorner" id="cornerror" style="height:330px;border-top-right-radius: 20px !important;border-bottom-right-radius: 20px !important;
 border-bottom-left-radius: 20px !important; border-top-left-radius: 20px !important; " data-corner="left 20px;right 20px;top 20px; bottom 20px">
		<div id="bottom">
			<div style="text-align: center;">
				<table style="text-align: center;color:red; height: 80%; padding-bottom: 50px; padding-top: 100px;" width="100%;"  cellspacing="1" cellpadding="2" border="0" >
				<tbody><tr><td style="color:#28326f !important;"></tr><tr style="padding-top:10px;"><td></td>
					<tr style="font-family: Arial; font-size: 12px;  font-weight: bold; margin-top: 50px;">
						<td>
							Access denied - You are not authorized Vision User
						</td>
					</tr>
					<tr style="font-family: Arial; font-size: 12px; font-weight: bold;">
						<td>
							Please contact system administrator
						</td>
					</tr>
					<tr>
						<td>
							<input type="button" style="background-color: #004076; border: 1px solid #AFAFAF; border-radius: 6px 6px 6px 6px;
    							color: #FFFFFF; cursor: pointer; height: 30px; width: 60px;" onclick="fnClose()" value="Close">	
						</td>
					</tr>
					</tbody>
				</table>
			</div>
			
		</div>
</div>
