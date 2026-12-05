package competition.subsystems.drive.commands;

import javax.inject.Inject;

import xbot.common.command.BaseCommand;
import competition.subsystems.drive.DriveSubsystem;
import competition.subsystems.pose.PoseSubsystem;

public class TurnLeft90DegreesCommand extends BaseCommand {

    DriveSubsystem drive;
    PoseSubsystem pose;

    boolean atTargetDegree = false;
    double targetDegree;
    boolean over90 = false;

    @Inject
    public TurnLeft90DegreesCommand(DriveSubsystem driveSubsystem, PoseSubsystem pose) {
        this.drive = driveSubsystem;
        this.pose = pose;
    }

    @Override
    public void initialize() {
        if (pose.getCurrentHeading().getDegrees()>90){
            targetDegree = (pose.getCurrentHeading().getDegrees()+90-360);
            over90 = true;
        }
        else {
            targetDegree = (pose.getCurrentHeading().getDegrees()+90);
        }
    }


    @Override
    public void execute() {

        if(over90){
            if (pose.getCurrentHeading().getDegrees()<targetDegree+50 && pose.getCurrentHeading().getDegrees()>targetDegree-50){
                drive.tankDrive(0,0);
            }
            else {
                drive.tankDrive(-0.51,0.51);
            }
            if (pose.getCurrentHeading().getDegrees()>=targetDegree && pose.getCurrentHeading().getDegrees()<0){
                atTargetDegree = true;
            }
        }
        else{
            if (pose.getCurrentHeading().getDegrees()>=targetDegree-50){
                drive.tankDrive(0,0);
            }
            else {
                drive.tankDrive(-0.51,0.51);
            }
            if (pose.getCurrentHeading().getDegrees()>=targetDegree){
                atTargetDegree = true;
            }
        }


    }
    @Override
    public boolean isFinished() {
        // Modify this to return true once you have met your goal,
        // and you're moving fairly slowly (ideally stopped)
        if (atTargetDegree){
            return true;
        }
        return false;
    }
}
