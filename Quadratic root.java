public class Quadratic Root {
public static void main(Stirng[] arg){
if(args.lenth<3){
System.out.println("usage:java QuadraticRoots<a><b><c>");
return;
}
double a=Double.ParseDouble(args[0])
double b=Double.ParseDouble(args[1])
double c=Double.ParseDouble(args[2])
double d=b*b-4*a*c;
if(d>0){
double root1=(-b + math .sqrt(d))/(2*a);
double root2=(-b - math .sqrt(d))/(2*a);
System.out.println("Roots are real and different:"root1+", "+root2);
}
else if(d==0){
System.out.println("Roots are real and equal:"+root);
}
else{
System.out.println("Roots are imaginary");
}
}
}


