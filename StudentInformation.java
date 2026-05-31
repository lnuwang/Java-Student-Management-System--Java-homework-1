//定义学生信息类，包括学号，入学年份，姓名，专业班级，成绩（类），并且提供了 输入 和 获取 方法  20251403209
public class StudentInformation{
    public StudentInformation(){
    };
    private Long StudentNumber;
    private Long EnrollmentYear;
    private Long ClassNumber;
    private String Name;
    private String Major;
    private TotalGrade grade;
    Long a = 0L;//判断学号用
    Long b = 0L;
    //录入学生基本信息
    public void ReadStudentInformation(Long StudentNumber,String Name){
        this.StudentNumber = StudentNumber;
        this.Name = Name;
        a = (StudentNumber / 1000) % 10000;
        b = (StudentNumber / 100) % 10;

        if(StudentNumber <= 10000000000L && StudentNumber >= 100000000000L){
            System.out.println("学号不合法，请重新输入" + "\n");
        }
        else{
            EnrollmentYear = (StudentNumber - (StudentNumber % 1000000)) / 10000000;
            if(a == 1403L){
                Major = "计算机科学与技术";
                ClassNumber = b;
            }
            if(a == 1408L){
                Major = "大数据技术";
                ClassNumber = b;
            }
            if(a == 1405L){
                Major = "网络空间安全";
                ClassNumber = b;
            }

        }

    }
    //读取学生基本信息
    public Long getStudentNumber(){return StudentNumber;}
    public Long getEnrollmentYear(){return EnrollmentYear;}
    public Long getClassNumber(){return ClassNumber;}
    public String getName(){return Name;}
    public String getMajor(){return Major;}
    public TotalGrade getGrade(){return grade;}
    public Long getMajorCode(){return a;}
    //录入学生成绩
    private TotalGrade studentScore;
    public void setStudentScore(TotalGrade studentScore){
        this.studentScore = studentScore;
    }
    //读取学生成绩
    public TotalGrade getStudentScore(){
        return studentScore;
    }
}