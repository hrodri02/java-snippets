import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

class Reflection
{
    static class Person {
      private String name;
      private int age;
      public Person(String name, int age) { 
        this.name = name; 
        this.age = age;
      }
      public String getName() { return name; }
      public int getAge() { return age; }
    }

    public static void main(String[] args) throws ClassNotFoundException, NoSuchFieldException, IllegalAccessException, NoSuchMethodException, InvocationTargetException {
      Person person = new Person("Darcy", 22);
      Class<? extends Object> objClass = person.getClass();
      System.out.println(objClass);
        
      Field nameField = objClass.getDeclaredField("name");
      nameField.setAccessible(true);
      String oldNameValue = (String) nameField.get(person);
      System.out.println("name field value = " + oldNameValue);
      
      nameField.set(person, "Heri");
      String newNameValue = (String) nameField.get(person);
      System.out.println("name field value = " + newNameValue);
      
      Method getNameMethod = objClass.getDeclaredMethod("getName");
      String name = (String) getNameMethod.invoke(person);
      System.out.println("name field by invoking method: " + name);
      
      Field[] fields = objClass.getDeclaredFields();
      for (Field field : fields) {
        System.out.println(field);
      }
      
      Method[] methods = objClass.getDeclaredMethods();
      for (Method method : methods) {
        System.out.println(method);
      }
    }
}