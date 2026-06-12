import java.lang.reflect.*;

public class ReflectionExercise {
    public static void main(String[] args) throws NoSuchFieldException, IllegalAccessException, NoSuchMethodException, InvocationTargetException {
      SecretAgent agent = new SecretAgent("James Bond");

      // Read the Private Field: Access and print out the initial value of the private clearanceLevel field.
      Class<?> agentClass = agent.getClass();
      Field clearanceLevelField = agentClass.getDeclaredField("clearanceLevel");
      clearanceLevelField.setAccessible(true);
      int clearanceLevel = (int) clearanceLevelField.get(agent);
      System.out.println("inital value of clearanceLevel: " + clearanceLevel);

      // Modify the Private Field: Dynamically change the clearanceLevel value from 1 to 5.
      clearanceLevelField.set(agent, 5);

      // Invoke the Private, Parameterless Method: Grab the private launchMission method —remembering it has no parameters —and execute it dynamically.   
      Method launchMissionMethod = agentClass.getDeclaredMethod("launchMission");
      launchMissionMethod.setAccessible(true);
      launchMissionMethod.invoke(agent);
    }
}

class SecretAgent {
  private String name;
  private int clearanceLevel = 1; // 1 is lowest, 5 is highest

  public SecretAgent(String name) {
    this.name = name;
  }

  private void launchMission() {
    if (clearanceLevel >= 5) {
      System.out.println("AGENT " + name.toUpperCase() + ": Mission launched! Intercepting the rogue server...");
    } else {
      System.out.println("ACCESS DENIED: Clearance level " + clearanceLevel + " is too low for this mission.");
    }
  }
}