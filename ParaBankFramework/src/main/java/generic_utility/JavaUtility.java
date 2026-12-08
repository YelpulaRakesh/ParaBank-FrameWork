package generic_utility;

import java.sql.Date;
import java.text.SimpleDateFormat;
import java.util.Calendar;

public class JavaUtility {
public String getSystemDate() {
	Date dateobj=new Date(0);
	SimpleDateFormat sdf=new SimpleDateFormat();
	String date=sdf.format(dateobj);
	return date;
	
}
public String getRequiredDate(int reqdays) {
	SimpleDateFormat sd=new SimpleDateFormat("yyyy-mm-dd");
	Calendar cal=Calendar.getInstance();
	cal.add(Calendar.DAY_OF_MONTH, reqdays); 
	String reqdate=sd.format(cal.getTime());
	return reqdate;
}
}
