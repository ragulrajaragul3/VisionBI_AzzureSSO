import org.apache.commons.lang.StringEscapeUtils;

public class test {
	public static void main(String args[]){
		String test = StringEscapeUtils.escapeXml("%");
		System.out.println(test);
		
	}
}
