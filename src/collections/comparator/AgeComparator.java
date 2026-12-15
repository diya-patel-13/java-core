package collections.comparator;

import java.util.Comparator;

class AgeComparator implements Comparator<Student1>
{
    @Override
    public int compare(Student1 o1, Student1 o2) {
        return Integer.compare(o1.age, o2.age);
    }
}