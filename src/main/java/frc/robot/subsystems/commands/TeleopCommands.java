package frc.robot.subsystems.arm;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;

public class TeleopCommands {
    private WheelSubsystem wheel;
    public TeleopCommands(WheelSubsystem wheel){
     this.wheel = wheel;   
    }


public Command setBenchmarkVelocity() {
    return Commands.runOnce(
        () -> {
            wheel.setVelocity(0);
            Commands.waitSeconds(1.0);
            wheel.setVelocity(20);
            Commands.waitSeconds(1.0);
            wheel.setVelocity(0);

        });
    }
    
public Command setVelocityAndWait() {
    return Commands.runOnce(() -> {
    wheel.setVelocity(20);
    
    });
}

public Command racePrintAndVelocity() {
    return Commands.race
        (
        Commands.run(() -> {setVelocityAndWait();}),
        Commands.run(() -> Commands.print("Velocity set to 20 for 1 second")),
        Commands.waitSeconds(3)
        ).finallyDo(() -> wheel.setVelocity(0));
    }

}