import java.util.*;
class Main
{
public static void main(String arg[])
{
Rect r1=new Rect(14,10,20);
r1.print();
}
}
public final class Circle
{
int rad=0;
public Circle(int r)
{
rad=r;
}
public void print()
{
System.out.println(3.14*rad*rad);
}
}
public class Rect extends Circle
{
int len,br;
public Rect(int r,int l,int b)
{
super(r);
len=l;
br=b;
}
public void print()
{
super.print();
System.out.println(len*br);
}
}

/*
=========================== COMPILER OUTPUT (ERROR) ===========================

FinalKeywordDemo.java:14: error: class Circle is public, should be declared in a file named Circle.java
public final class Circle
       ^
FinalKeywordDemo.java:23: error: class Rect is public, should be declared in a file named Rect.java
public class Rect extends Circle
       ^
FinalKeywordDemo.java:23: error: cannot inherit from final Circle
public class Rect extends Circle
           ^
3 errors

==============================================================================

EXPLANATION:
- A class declared as "final" cannot be extended (inherited).
- Here Circle is declared as "public final class Circle", so Rect cannot
  extend it -> compile error: "cannot inherit from final Circle".
- Also, only one public class is allowed per .java file (and the file must
  match its name), hence the other two errors.
- A "final" method (e.g. public final void print()) cannot be overridden
  by a subclass, which would give:
      error: print() in Rect cannot override print() in Circle;
      overridden method is final

Fix: remove the "final" modifier from Circle if inheritance is required.
*/
