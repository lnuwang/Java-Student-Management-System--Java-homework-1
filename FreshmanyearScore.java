import java.util.Scanner;

public abstract class FreshmanyearScore extends TotalGrade{
    public double advancedmathematicsScore;//公共课 高数
    public double collegeEnglishScore;//公共课 大学英语
    public double politicalTheoryScore;//公共课 思政
    public FreshmanyearScore(){
        //无参构造一下
    }
    //录入成绩的方法
    public void ReadFreshmanyearScore(Scanner sc){
        System.out.println("请录入高等数学成绩：" + "\n");
        advancedmathematicsScore = sc.nextDouble();
        System.out.println("请录入大学英语成绩：" + "\n");
        collegeEnglishScore = sc.nextDouble();
        System.out.println("请录入思想政治成绩：" + "\n");
        politicalTheoryScore = sc.nextDouble();
        sc.nextLine();//吃回车
    }
    @Override//重写大一成绩获取方法
    public void getFreshmanyearScore(){
        System.out.println("大学一年级公共课成绩" + "\n");
        System.out.println("高等数学成绩：" + advancedmathematicsScore + "\n");
        System.out.println("大学英语成绩：" + collegeEnglishScore + "\n");
        System.out.println("思想政治成绩：" + politicalTheoryScore + "\n");
    }
    public abstract void getComputerScienceAndTechnologyScore1();
    public abstract void getBigDataTechnologyScore1();
    public abstract void getCyberSecurityScore1();
    //重写一下其余三个抽象方法，别删
    @Override
    public void getSophomoreyearScore(){  }
    @Override
    public void getJunioryearScore(){  }
    @Override
    public void getSenioryearScore(){  }
}