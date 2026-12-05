package competition.subsystems.drive.commands;

import javax.inject.Inject;

import competition.subsystems.pose.PoseSubsystem;
import xbot.common.command.BaseCommand;
import competition.subsystems.drive.DriveSubsystem;

public class DriveToOrientationCommand extends BaseCommand {

    DriveSubsystem drive;
    PoseSubsystem pose;

    double targetHeading;
    double targetLocation;
    boolean atTargetLocation;
    boolean atTargetHeading;
    boolean negativeDegree;

    @Inject
    public DriveToOrientationCommand(DriveSubsystem driveSubsystem, PoseSubsystem pose) {
        this.drive = driveSubsystem;
        this.pose = pose;
    }

    public void setTargetHeading(double heading) {
        // This method will be called by the test, and will give you a goal heading.
        // You'll need to remember this target position and use it in your calculations.
        targetHeading = heading;
    }

    public void setTargetLocation(double position) {
        targetLocation = position;
    }

    @Override
    public void initialize() {
        // If you have some one-time setup, do it here.
        if (targetHeading<0){
            negativeDegree = true;
        }
            setTargetHeading(targetHeading);

    }

    @Override
    public void execute() {
        // Here you'll need to figure out a technique that:
        // - Gets the robot to turn to the target orientation
        // - Gets the robot stop (or at least be moving really really slowly) at the
        // target position

        if(negativeDegree){
            if (pose.getCurrentHeading().getDegrees()>=targetHeading-100+360||pose.getCurrentHeading().getDegrees()<targetHeading){
                drive.tankDrive(-0.01,0.01);
            }
            else {
                drive.tankDrive(-0.7,0.7);
            }
            if (pose.getCurrentHeading().getDegrees()>=targetHeading && pose.getCurrentHeading().getDegrees()<0){
                drive.tankDrive(0,0);
                atTargetHeading = true;
            }
        }
        else{
            if (pose.getCurrentHeading().getDegrees()>=targetHeading-100){
                drive.tankDrive(-0.01,0.01);
            }
            else {
                drive.tankDrive(-0.7,0.7);
            }

            if (pose.getCurrentHeading().getDegrees()>targetHeading){
                drive.tankDrive(0,0);
                atTargetHeading = true;
            }
        }

        // How you do this is up to you. If you get stuck, ask a mentor or student for
        // some hints!
    }

    @Override
    public boolean isFinished() {
        // Modify this to return true once you have met your goal,
        // and you're moving fairly slowly (ideally stopped)
        if (atTargetHeading){
            return true;
        }
        return false;
    }
}
