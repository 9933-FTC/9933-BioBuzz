package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp
public class JBTeleOpRed extends TurtleOpMode {

    @Override
    public void init() {
        super.init();
        LemonLight.SetAllianceColor(true);
    }

    @Override
    public void loop() {
        super.loop();
        if (gamepad1.right_bumper){
            drive.fieldCentricDrive(-gamepad1.left_stick_y* 0.3, gamepad1.left_stick_x * 0.3, LemonLight.txValue()* 0.03);
        }

        else {
            drive.fieldCentricDrive(-gamepad1.left_stick_y, gamepad1.left_stick_x, gamepad1.right_stick_x);
        }



        if (gamepad1.back) {
            drive.zeroGyro();
        }

        if (gamepad2.left_bumper) {
            Intake.startIntake();
        } else if (gamepad2.left_trigger >= 0.5){
            Intake.lessIntake();
        } else if (gamepad2.a) {
            Intake.OutTake();
        } else {
            Intake.stopIntake();
        }
        if (gamepad1.dpad_up) {
            Delivery.startDelivery();
        } else if (gamepad1.dpad_down) {
            Delivery.reverseDelivery();
        } else {
            Delivery.stopDelivery();
        }
        telemetry.addData("Clean Up", gamepad1.a);
         if (gamepad2.right_bumper) {
            Shooter.setShooterVelocity(1245);
        }else {
             Shooter.stopShooter();
         }
        if (gamepad1.dpad_right) {
            Flowery.startFlower();
        } else if (gamepad1.dpad_left) {
            Flowery.reverseFLower();
        }
        telemetry.addLine("OPShoot=Right_Bumper");
        telemetry.addLine("OPFullIntake=Left_Bumper");
        telemetry.addLine("OPSmallIntake=Left_Trigger");
        telemetry.addLine("OPOuttake=A");
        telemetry.addLine("DriverDeliveryUp=Dpad_Up");
        telemetry.addLine("DriverDeliveryDown=Dpad_Down");
        telemetry.addLine("OPShoot=Right_Bumper");
        telemetry.addLine("DriverFlowerLeft=Dpad_left");
        telemetry.addLine("DriverFlowerRight=Dpad_Right");
        telemetry.addLine("DiverMove=Joysticks");

    }
}


