package task_02;
interface RecordedCourses {
    void playVideo();
}

interface LiveCourses {
    void playVideo();
}

abstract class Course {
    abstract void startingCourse();
}

class HybridCourse extends Course implements RecordedCourses, LiveCourses {

    public void playVideo() {
        System.out.println("Playing hybrid course video which includes Recorded and Live sessions.");
    }

    void startingCourse() {
        System.out.println("Starting the hybrid course.");
    }
}
class Main
{
    public static void main(String[] args) {
        HybridCourse h = new HybridCourse();

        h.startingCourse();
        h.playVideo();
    }
}
