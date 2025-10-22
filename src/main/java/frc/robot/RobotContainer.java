// Copyright 2021-2025 FRC 6328
// http://github.com/Mechanical-Advantage
//
// This program is free software; you can redistribute it and/or
// modify it under the terms of the GNU General Public License
// version 3 as published by the Free Software Foundation or
// available in the root directory of this project.
//
// This program is distributed in the hope that it will be useful,
// but WITHOUT ANY WARRANTY; without even the implied warranty of
// MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. See the
// GNU General Public License for more details.


package frc.robot;
import edu.wpi.first.wpilibj2.command.Command;

/**
 * This class is where the bulk of the robot should be declared. Since Command-based is a "declarative" paradigm, very
 * little robot logic should actually be handled in the {@link Robot} periodic methods (other than the scheduler calls).
 * Instead, the structure of the robot (including subsystems, commands, and button mappings) should be declared here.
 */
public class RobotContainer {
    // Subsystems
    //@Getter
    //private static Drive drive;

    /** The container for the robot. Contains subsystems, OI devices, and commands. */
    public RobotContainer() {
    }

    // Use this to define named commands for autos
    private void configureNamedCommands() {
      /*
        NamedCommands.registerCommand("ShootL4", Commands.runOnce(() -> SimulatedArena.getInstance()
                .addGamePieceProjectile(new ReefscapeCoralOnFly(
                        driveSimulation.getSimulatedDriveTrainPose().getTranslation(),
                        new Translation2d(0.4, 0),
                        driveSimulation.getDriveTrainSimulatedChassisSpeedsFieldRelative(),
                        driveSimulation.getSimulatedDriveTrainPose().getRotation(),
                        Meters.of(2),
                        MetersPerSecond.of(1.5),
                        Degrees.of(-80)))));

        NamedCommands.registerCommand(
                "autoDriveToPoseStraight",
                new DriveToPoseStraight(drive, new Pose2d(new Translation2d(4.93, 5.17), new Rotation2d(-120))));

        */
        // NamedCommands.registerCommand("ShootL3", Commands.runOnce(() -> SimulatedArena.getInstance()
        //         .addGamePieceProjectile(new ReefscapeCoralOnFly(
        //                 driveSimulation.getSimulatedDriveTrainPose().getTranslation(),
        //                 new Translation2d(0.4, 0),
        //                 driveSimulation.getDriveTrainSimulatedChassisSpeedsFieldRelative(),
        //                 driveSimulation.getSimulatedDriveTrainPose().getRotation(),
        //                 Meters.of(1.35),
        //                 MetersPerSecond.of(1.5),
        //                 Degrees.of(-60)))));
    }

    /**
     * Use this method to define your button->command mappings. Buttons can be created by instantiating a
     * {@link GenericHID} or one of its subclasses ({@link edu.wpi.first.wpilibj.Joystick} or {@link XboxController}),
     * and then passing it to a {@link edu.wpi.first.wpilibj2.command.button.JoystickButton}.
     */
    private void configureButtonBindings() {
      /*
        // Default command, normal field-relative drive
        drive.setDefaultCommand(DriveCommands.joystickDrive(
                drive, () -> -controller.getLeftY(), () -> -controller.getLeftX(), () -> -controller.getRightX()));

        // Lock to 0° when A button is held
        controller
                .a()
                .whileTrue(DriveCommands.joystickDriveAtAngle(
                        drive, () -> -controller.getLeftY(), () -> -controller.getLeftX(), () -> new Rotation2d()));

        // Switch to X pattern when X button is pressed
        controller.x().onTrue(Commands.runOnce(drive::stopWithX, drive));

        controller
                .leftBumper()
                .toggleOnTrue(new DriveToPoseStraight(
                        drive,
                        new Pose2d(new Translation2d(4.93, 5.17), new Rotation2d(Units.degreesToRadians(-120)))));
        // controller
        //         .rightBumper()
        //         .toggleOnTrue(new DriveToPoseStraight(
        //                 drive, new Pose2d(new Translation2d(5.25, 3.07), new
        // Rotation2d(Units.degreesToRadians(120)))));

        controller
                .rightBumper()
                .toggleOnTrue(new DriveToPoseStraight(drive, drive.closerPose(drive.backMid, drive.frontMid)));
        // Reset gyro / odometry
        final Runnable resetOdometry = Constants.currentMode == Constants.Mode.SIM
                ? () -> drive.resetOdometry(driveSimulation.getSimulatedDriveTrainPose())
                : () -> drive.resetOdometry(new Pose2d(drive.getPose().getTranslation(), new Rotation2d()));
        controller.start().onTrue(Commands.runOnce(resetOdometry).ignoringDisable(true));

        // Example Coral Placement Code
        // TODO: delete these code for your own project
        if (Constants.currentMode == Constants.Mode.SIM) {
            // L4 placement
            controller.y().onTrue(Commands.runOnce(() -> SimulatedArena.getInstance()
                    .addGamePieceProjectile(new ReefscapeCoralOnFly(
                            driveSimulation.getSimulatedDriveTrainPose().getTranslation(),
                            new Translation2d(0.4, 0),
                            driveSimulation.getDriveTrainSimulatedChassisSpeedsFieldRelative(),
                            driveSimulation.getSimulatedDriveTrainPose().getRotation(),
                            Meters.of(2),
                            MetersPerSecond.of(1.5),
                            Degrees.of(-80)))));
            // L3 placement
            controller.b().onTrue(Commands.runOnce(() -> SimulatedArena.getInstance()
                    .addGamePieceProjectile(new ReefscapeCoralOnFly(
                            driveSimulation.getSimulatedDriveTrainPose().getTranslation(),
                            new Translation2d(0.4, 0),
                            driveSimulation.getDriveTrainSimulatedChassisSpeedsFieldRelative(),
                            driveSimulation.getSimulatedDriveTrainPose().getRotation(),
                            Meters.of(1.35),
                            MetersPerSecond.of(1.5),
                            Degrees.of(-60)))));
        }
                            */
    }

    /**
     * Use this to pass the autonomous command to the main {@link Robot} class.
     *
     * @return the command to run in autonomous
     */
    public Command getAutonomousCommand() {
        return null;//autoChooser.get();
    }

    public void resetSimulation() {

      //  if (Constants.currentMode != Constants.Mode.SIM) return;

        //drive.resetOdometry(new Pose2d(7.5, 4, new Rotation2d(Math.toRadians(180))));
        //SimulatedArena.getInstance().resetFieldForAuto();
    }

    public void updateSimulation() {
       // if (Constants.currentMode != Constants.Mode.SIM) return;

       // SimulatedArena.getInstance().simulationPeriodic();/
        //Logger.recordOutput("FieldSimulation/RobotPosition", driveSimulation.getSimulatedDriveTrainPose());
        //Logger.recordOutput(
      //          "FieldSimulation/Coral", SimulatedArena.getInstance().getGamePiecesArrayByType("Coral"));
      //  Logger.recordOutput(
      //          "FieldSimulation/Algae", SimulatedArena.getInstance().getGamePiecesArrayByType("Algae"));
    }
}