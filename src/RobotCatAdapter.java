public class RobotCatAdapter implements Cat{
    private final RobotCat robot;

    public RobotCatAdapter(RobotCat robot) {
        this.robot = robot;
    }

    @Override
    public void meow () {
        robot.beep();
    }
}
