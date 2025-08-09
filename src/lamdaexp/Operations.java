package lamdaexp;

import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

@FunctionalInterface
interface Calculate{
	int calculate(int a,int b);
}
public class Operations {
public static void main(String[] args) {
	Calculate add=(x,y)->{
		return x+y;
	};
System.out.println(add.calculate(10, 30));

Calculate mul=(x,y)->x*y;
System.out.println(mul.calculate(10, 30));

Calculate div=(x,y)->x/y;
System.out.println(div.calculate(30, 30));

Calculate mod=(x,y)->x%y;
System.out.println(mod.calculate(14, 3));

Calculate sub=(x,y)->x-y;
System.out.println(sub.calculate(10, 30));

List<String> names=Arrays.asList("Vinay","Nithish","Prajwal","vaishwani","Vishya","kempi kunankunte","rossy raymonds","nancy");

Collections.sort(names ,(a,b) -> a.compareTo(b));
System.out.println(names);
}
}
