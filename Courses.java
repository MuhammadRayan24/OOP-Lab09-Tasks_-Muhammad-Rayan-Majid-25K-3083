package task_10;
interface Assignment
{
    void assign();
}

interface Quiz
{
    void conduct();
}

abstract class Courses
{
    abstract void start();
}

class RegularCourse extends Courses implements Assignment, Quiz
{

    void start() {
        System.out.println("Regular course has been started.");
    }

    public void assign() {
        System.out.println("Assignments are given.");
    }

    public void conduct() {
        System.out.println("Quiz is conducted.");
    }
}

class University
{
    public static void main(String[] args)
    {
        // Regular course
        RegularCourse r = new RegularCourse();
        r.start();
        r.assign();
        r.conduct();
        // Guest instructor (anonymous class)
        Courses guest = new Courses() {
            void start() {
                System.out.println("Guest instructor has started the special course.");
            }
        };

        guest.start();
    }
}
