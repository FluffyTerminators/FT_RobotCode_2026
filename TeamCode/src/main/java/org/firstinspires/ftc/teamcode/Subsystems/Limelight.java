package org.firstinspires.ftc.teamcode.Subsystems;

import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.LLResultTypes.FiducialResult;
import com.qualcomm.hardware.limelightvision.Limelight3A;

import org.firstinspires.ftc.robotcore.external.navigation.Pose3D;
import org.firstinspires.ftc.teamcode.Util.Constants;

import java.util.Arrays;
import java.util.List;

public class Limelight {
    private Limelight3A fluffyLime;
    private int pipeline;
    private LLResult latest;
    private boolean goodTags;
    private final int[] blueTags = {38, 39, 40, 41, 42, 43, 44, 45};
    private final int[] redTags = {30, 31, 32, 33, 34, 35, 36, 37};

    /**
     * Limelight Constructor, initializes the Limelight class
     *
     * @param lime            Limelight in use
     * @param defaultPipeline Default starting pipeline
     */
    public Limelight(Limelight3A lime, int defaultPipeline) {
        fluffyLime = lime;
        pipeline = defaultPipeline;

        fluffyLime.setPollRateHz(100);
        fluffyLime.start();
        fluffyLime.pipelineSwitch(pipeline);
    }

    /**
     * Returns the latest information from the limelight
     */
    public LLResult returnLatest() {
        latest = fluffyLime.getLatestResult();
        return latest;
    }

    /**
     * Returns the current pipleine index for the limelight
     */
    public int getIndex() {
        return latest.getPipelineIndex();
    }

    /**
     * Returns the current tag status
     *
     * @return true if limelight has tags, false if it does not
     */
    public boolean goodTags() {
        if (latest != null && latest.isValid()) {
            goodTags = true;
        } else {
            goodTags = false;
        }

        return goodTags;
    }

    /**
     * Increases the current pipeline by one
     */
    public void pipelineUp() {
        pipeline += 1;
        fluffyLime.pipelineSwitch(pipeline);
    }

    /**
     * Decreases the current pipeline by 1
     */
    public void pipelineDown() {
        pipeline -= 1;
        fluffyLime.pipelineSwitch(pipeline);
    }

    /**
     * Sets the current robot orientation for the limelight
     *
     * @param robotHeading current robot heading
     */
    public void setHeading(double robotHeading) {
        fluffyLime.updateRobotOrientation(robotHeading);
    }

    /**
     * Checks if the visible tags are within the alliance set
     * (setHeading(double robotHeading) needs to be run before tagCheck())
     *
     * @param isBlueAlliance true if blue, false if red
     * @return true if they are, false if they are not
     */
    public boolean tagCheck(boolean isBlueAlliance) {

        boolean validTags = false;

        if (latest != null && latest.isValid()) {
            Pose3D botpose = latest.getBotpose();
            if (botpose != null) {
                double x = botpose.getPosition().x;
                double y = botpose.getPosition().y;
            }
        }

        if (latest != null && latest.isValid()) {
            Pose3D botPose_mt2 = latest.getBotpose_MT2();

            List<FiducialResult> fiducials = latest.getFiducialResults();
            for (FiducialResult fiducial : fiducials) {
                int id = fiducial.getFiducialId(); // The ID number of the fiducial
                if (isBlueAlliance) {
                    if (Arrays.asList(blueTags).contains(id)) {
                        validTags = true;
                    } else {
                        validTags = false;
                    }
                } else if (!isBlueAlliance) {
                    if (Arrays.asList(redTags).contains(id)) {
                        validTags = true;
                    } else {
                        validTags = false;
                    }
                }
            }
        }
        return validTags;
    }

}