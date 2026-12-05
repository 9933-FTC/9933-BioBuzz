    package org.firstinspires.ftc.teamcode;

    import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

    @Autonomous(preselectTeleOp = "JBTeleOpRed")
    public class RedHiveDownAuto extends TurtleOpMode {
        int step = 0;

        @Override
        public void init() {
            super.init();
            LemonLight.SetAllianceColor(true);
        }

        @Override
        public void loop() {
            super.loop();
            telemetry.addLine("step:" + step);

        /*

        Thousands Place = Major Step
        Tens Place = Minor Step
        Ones Place = Frantic Debug (At Comp Fixes, should be changed before the next event)

        Step 0000 = Start auto
            0000 = Zero Gyro
        Step 1000 = Shoot preloads
            1010 - Start Shooter
            1020 - Wait 1.5 Seconds
            1030 - Start Delivery
            1040 - Wait 3 Seconds
            1050 - Stop All Systems
        Step 2000 = Move to park


        */

            if (step == 0000) {
                drive.zeroGyro();
                step = 1010;

            } else if (step == 1010) {
                drive.autoMove(0, 6, 0);
                if (drive.isRobotAtTarget()) {
                    timer.reset();
                    step = 1019;
                }

            } else if (step == 1019) {
                drive.autoMove(0, 0, -17);
                if (drive.isRobotAtTarget()) {
                    step = 1020;

                } else if (step == 1020) {
                    // This is called a dwell timer, used to make sure systems stop and inputs updated before moving onto the next move
                    if (timer.seconds() >= 0.5) {
                        step = 2010;
                    }

                } else if (step == 2010) {
                    Shooter.setShooterVelocity(1245);
                    timer.reset();
                    step = 2020;

                } else if (step == 2020) {
                    if (timer.seconds() >= 8) {
                        step = 2030;
                    }

                } else if (step == 2030) {
                    Delivery.startDelivery();
                    Intake.lessIntake();
                    timer.reset();
                    step = 2040;

                } else if (step == 2040) {
                    if (timer.seconds() >= 6) {
                        step = 3000;
                    }


                } else if (step == 3000) {
                    Shooter.stopShooter();
                    Delivery.stopDelivery();
                    Intake.stopIntake();
                    timer.reset();
                    step = 3010;

                } else if (step == 3010) {
                    drive.autoMove(0, 12, 0);
                    if (drive.isRobotAtTarget()) {
                        timer.reset();
                        step = 3020;
                    }
                } else if (step == 3020) {
                    // This is called a dwell timer, used to make sure systems stop and inputs updated before moving onto the next move
                    if (timer.seconds() >= 0.5) {
                        step = 3029;
                    }
                } else if (step == 3029) {
                    drive.autoMove(0, 0, 17);
                    if (drive.isRobotAtTarget()) {
                        step = 3030;

                    }

                } else if (step == 3030) {
                    drive.autoMove(42, 0, 0);
                    if (drive.isRobotAtTarget()) {
                        timer.reset();
                        step = 3040;
                    }

                } else if (step == 3040) {
                    // This is called a dwell timer, used to make sure systems stop and inputs updated before moving onto the next move
                    if (timer.seconds() >= 0.5) {
                        step = 3050;
                    }

                }

            }
        }
    }