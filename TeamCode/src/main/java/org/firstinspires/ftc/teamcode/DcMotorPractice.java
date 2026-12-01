package org.firstinspires.ftc.teamcode;

import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.hardwareMap;

import org.firstinspires.ftc.teamcode.mechanisms.TestBench;

public class DcMotorPractice {
@Override
TestBench bench = new TestBench();

@Override
public void init() {
        bench.init(hardwareMap);
    }
@Override
public void loop() {
    bench.setMotorSpeed(0.5);
}
}
