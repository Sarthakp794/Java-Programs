package practicePrograms;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.testng.annotations.Test;

public class JavaStreams {
	
	public void Streamfilter(){
	
	ArrayList<String> name= new ArrayList<String>();
	name.add("sarthak");
	name.add("Prashish");
	name.add("Prashant");
	name.add("Pravin");
	name.add("Rajik");

	int count = 0;
	for(int i=0;i<name.size();i++) {
		
	String actual= name.get(i);
	if(actual.startsWith("P")) {
		
		count++;
		
	}
	}
	System.out.println(count);
}


@Test

public void Stream() {
	
  List<String> name= Arrays.asList("Aniket", "Abhijeet", "Ankush", "Prem", "Pinki");
  //print a namemstart with A and at index 2
  
 name.stream().filter(s->s.startsWith("A")).sorted().forEach(s->System.out.println(s));
 
	
}

@Test
public void Stream2() {
	//print a name 
	List<String> name1= Arrays.asList("Ram","Sham","Lal","Bal","Pal");
	name1.stream().distinct().filter(S->S.matches("Bal")).map(S->S.toUpperCase()).forEach(S->System.out.println(S));
	
}
}
