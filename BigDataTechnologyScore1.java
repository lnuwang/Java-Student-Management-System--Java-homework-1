//这里面储存的是大数据大一专业课
import java.util.Scanner;
public class BigDataTechnologyScore1 extends FreshmanyearScore{
    private double cProgrammingScore;//C语言成绩
    private double objectOrientedProgrammingScore;//面对对象程序设计成绩
    private double discreteMathematicsScore;
    private double bigDataTechnologyScore;
    public BigDataTechnologyScore1(){
        //无参构造
    } 
    public void ReadBigDataTechnonlgyScore1(Scanner sc){
        System.out.println("请录入C语言程序设计成绩：" + "\n");
        cProgrammingScore = sc.nextDouble();
        System.out.println("请录入面对对象程序设计成绩：" + "\n");
        objectOrientedProgrammingScore = sc.nextDouble();
        System.out.println("请录入离散数学成绩：" + "\n");
        discreteMathematicsScore = sc.nextDouble();
        System.out.println("请录入大数据技术成绩：" + "\n");
        bigDataTechnologyScore = sc.nextDouble();
        sc.nextLine();//吃回车啊
        System.out.println("可进行下一步操作");//差一句提示，我还纳闷为啥回车没反应呢，原来是直接输入下一步指令就行我靠
    }
    @Override
    public void getBigDataTechnologyScore1(){
        System.out.println("大一大数据专业课程成绩" + "\n");
        System.out.println("C语言程序设计成绩：" + cProgrammingScore + "\n");
        System.out.println("面对对象程序设计成绩：" + objectOrientedProgrammingScore  + "\n");
        System.out.println("离散数学成绩：" + discreteMathematicsScore + "\n");
        System.out.println("计算理论成绩：" + bigDataTechnologyScore + "\n");
    }
    //重写其余五个
    @Override
    public void getComputerScienceAndTechnologyScore1(){  }
    @Override
    public void getCyberSecurityScore1(){  }
    @Override
    public void getSophomoreyearScore(){  }
    @Override
    public void getJunioryearScore(){  }
    @Override
    public void getSenioryearScore(){  }

}