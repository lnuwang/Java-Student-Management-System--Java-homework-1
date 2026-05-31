/*5.25 制作了StudentInformation 和 Test 已经能够实现输入信息，保存信息，查询信息
  5.26 新增了成绩录入和查询功能，只做了大一-计科的，后面还要做大二大三大四+网安大数据啊十二个我去有点后悔了
*/
import java.util.Scanner;
import java.util.Map;
import java.util.HashMap;
public class Test {
    public static void main(String[] args) {
        Map<Long,StudentInformation> stuInfoMap = new HashMap<Long,StudentInformation>();//创建一个Map容器，学号作为键，学生基础信息为值
        Scanner sc = new Scanner(System.in);
        System.out.println("欢迎使用学生信息管理系统\n");
        System.out.println("请按照提示输入对应指令进行下一步操作\n");
        System.out.println("录入学生信息请输入 1 \n");
        System.out.println("查询学生信息请输入 2 \n");
        System.out.println("录入学生成绩请输入 3 \n");
        System.out.println("查询学生成绩请输入 4 \n");
        System.out.println("退出系统请输入 0 \n");
        while(true){
            Long StudentNumber;
            String idText;//用于检验输入的学号是否合法时使用的字符型学号
            Long EnrollmentYear;
            Long ClassNumber;
            String Name;
            String Major;
            TotalGrade grade;
            int a = sc.nextInt();
            sc.nextLine();//吃回车，不吃这个回车第一次学号咋输入都错，服了
            if(a == 0){
                System.out.println("即将退出系统");
                sc.close();
                break;//跳出程序
            }
            if(a == 1){
                while(true){                                              //异常处理 5.28改的
                    System.out.println("请输入学生11位学号\n");
                    idText = sc.nextLine();//将学号转为字符型，便于判断是否合法
                    sc.nextLine();//吃回车！！！！别瞎删
                    if(idText.length()!=11){
                        System.out.println("输入的学号不合法，学号必须严格为11位数字！");//判断学号位数是否正确
                        continue;
                    }
                    if(!idText.matches("[0-9]+")){
                        System.out.println("学号禁止输入字母、汉字、特殊符号！");//判断学号中是否有数字以外的其他字符
                        continue;
                    }
                    break;//跳出学号输入的循环
                }
                StudentNumber = Long.parseLong(idText);//将字符型转化为long型
                System.out.println("请输入学生姓名\n");
                Name = sc.nextLine();
                StudentInformation stu = new StudentInformation();
                stu.ReadStudentInformation(StudentNumber,Name);
                stuInfoMap.put(StudentNumber,stu);//将学生信息存储到HashMap中，并且将学号作为唯一的键
                System.out.println("信息录入完毕\n");
                System.out.println("学生姓名：" + stu.getName() + "\n");
                System.out.println("学生学号：" + stu.getStudentNumber() + "\n");
                System.out.println("学生入学年份：" + stu.getEnrollmentYear() + "\n");
                System.out.println("学生专业班级：" + stu.getMajor() + stu.getClassNumber() + "班\n");
                System.out.println("学生成绩：待录入");
                System.out.println("可进行下一步操作");
            } 
            if(a == 2){
                while(true){                                              //异常处理 5.28改的
                    System.out.println("请输入要查询的学生的11位学号\n");
                    idText = sc.nextLine();//将学号转为字符型，便于判断是否合法
                    sc.nextLine();//吃回车！！！！别瞎删
                    if(idText.length()!=11){
                        System.out.println("输入的学号不合法，学号必须严格为11位数字！");//判断学号位数是否正确
                        continue;
                    }
                    if(!idText.matches("[0-9]+")){
                        System.out.println("学号禁止输入字母、汉字、特殊符号！");//判断学号中是否有数字以外的其他字符
                        continue;
                    }
                    break;//跳出学号输入的循环
                }
                Long stuid1 = Long.parseLong(idText);//将字符型转化为long型;临时储存查询时输入的学号
                StudentInformation reStudent = stuInfoMap.get(stuid1);//临时创建一个对象存储即将输出的Student信息
                if(reStudent == null){
                    System.out.println("暂无该学生信息！\n");
                    System.out.println("可进行下一步操作\n");
                }
                else{
                    System.out.println("学生姓名：" + reStudent.getName() + "\n");
                    System.out.println("学生学号：" + reStudent.getStudentNumber() + "\n");
                    System.out.println("学生入学年份：" + reStudent.getEnrollmentYear() + "\n");
                    System.out.println("学生专业班级：" + reStudent.getMajor() + reStudent.getClassNumber() + "班\n");
                    System.out.println("学生成绩：待录入");
                    System.out.println("可进行下一步操作\n");
                }

            }
            if(a == 3){
                while(true){                                              //异常处理 5.28改的
                    System.out.println("请输入要录入成绩的学生的11位学号" + "\n");
                    idText = sc.nextLine();//将学号转为字符型，便于判断是否合法
                    sc.nextLine();//吃回车！！！！别瞎删
                    if(idText.length()!=11){
                        System.out.println("输入的学号不合法，学号必须严格为11位数字！");//判断学号位数是否正确
                        continue;
                    }
                    if(!idText.matches("[0-9]+")){
                        System.out.println("学号禁止输入字母、汉字、特殊符号！");//判断学号中是否有数字以外的其他字符
                        continue;
                    }
                    break;//跳出学号输入的循环
                }
                Long stuid2 = Long.parseLong(idText);//将字符型转化为long型;临时储存查询时输入的学号
                StudentInformation reStudent2 = stuInfoMap.get(stuid2);
                if( reStudent2 == null){
                    System.out.println("查询失败，该学号学生暂无学生档案，请先按1录入学生基础信息" + "\n");
                    continue;
                }
                Long inYear = reStudent2.getEnrollmentYear();
                Long majorCode = reStudent2.getMajorCode();
                System.out.println("下面是即将录入成绩的学生信息" + "\n");
                System.out.println("学生姓名：" + reStudent2.getName() + "\n");
                System.out.println("学生学号：" + reStudent2.getStudentNumber() + "\n");
                System.out.println("学生入学年份：" + reStudent2.getEnrollmentYear() + "\n");
                System.out.println("学生专业班级：" + reStudent2.getMajor() + reStudent2.getClassNumber() + "班\n");
                //定义顶层抽象类变量
                TotalGrade scoreData = null;
                if(inYear == 2025L){
                    System.out.println("在读年级：大学一年级" + "\n");
                    if(majorCode == 1403L){
                        System.out.println("所属专业：计算机科学与技术" + "\n");
                        scoreData = new ComputerScienceAndTechnologyScore1();//再继承总的抽象父类
                        reStudent2.setStudentScore(scoreData);
                        FreshmanyearScore freshmanyearScore2 = (FreshmanyearScore)scoreData;//向下转型为大一成绩类
                        freshmanyearScore2.ReadFreshmanyearScore(sc);//便于系统在FreshmanyearScore里面找方法，要不找不到
                        ComputerScienceAndTechnologyScore1 computerScienceAndTechnologyScore12 = (ComputerScienceAndTechnologyScore1)freshmanyearScore2;
                        computerScienceAndTechnologyScore12.ReadComputerScienceAndTechnologyScore1(sc);
                    }
                    if(majorCode == 1405L){
                        System.out.println("所属专业：网络空间安全" + "\n");
                        scoreData = new CyberSecurityScore1();
                        reStudent2.setStudentScore(scoreData);
                        FreshmanyearScore freshmanyearScore2 = (FreshmanyearScore)scoreData;//向下转型为大一成绩类
                        freshmanyearScore2.ReadFreshmanyearScore(sc);//便于系统在FreshmanyearScore里面找方法，要不找不到，读取公共课成绩
                        CyberSecurityScore1 cyberSecurityScore12 = (CyberSecurityScore1)freshmanyearScore2;
                        cyberSecurityScore12.ReadCyberSecurityScore1(sc);
                    }
                    if(majorCode == 1408L){
                        System.out.println("所属专业：大数据技术" + "\n");
                        scoreData = new BigDataTechnologyScore1();
                        reStudent2.setStudentScore(scoreData);
                        FreshmanyearScore freshmanyearScore2 = (FreshmanyearScore)scoreData;//向下转型为大一成绩类
                        freshmanyearScore2.ReadFreshmanyearScore(sc);//便于系统在FreshmanyearScore里面找方法，要不找不到，读取公共课成绩
                        BigDataTechnologyScore1 bigDataTechnologyScore12 = (BigDataTechnologyScore1)freshmanyearScore2;
                        bigDataTechnologyScore12.ReadBigDataTechnonlgyScore1(sc);
                    }
                }
                if(inYear == 2024L){System.out.println("在读年级：大学二年级" + "\n");}
                if(inYear == 2023L){System.out.println("在读年级：大学三年级" + "\n");}
                if(inYear == 2022L){System.out.println("在读年级：大学四年级" + "\n");}
                if((inYear != 2025L)&&(inYear != 2024L)&&(inYear != 2023L)&&(inYear != 2022L)){System.out.println("已毕业" + "\n");}
                
            }
            if(a == 4){
                while(true){                                              //异常处理 5.28改的
                    System.out.println("请输入要查询成绩的学生的11位学号" + "\n");
                    idText = sc.nextLine();//将学号转为字符型，便于判断是否合法
                    sc.nextLine();//吃回车！！！！别瞎删
                    if(idText.length()!=11){
                        System.out.println("输入的学号不合法，学号必须严格为11位数字！");//判断学号位数是否正确
                        continue;
                    }
                    if(!idText.matches("[0-9]+")){
                        System.out.println("学号禁止输入字母、汉字、特殊符号！");//判断学号中是否有数字以外的其他字符
                        continue;
                    }
                    break;//跳出学号输入的循环
                }
                Long stuid3 = Long.parseLong(idText);//将字符型转化为long型;临时储存查询时输入的学号
                StudentInformation reStudent3 = stuInfoMap.get(stuid3);//临时创建一个对象存储即将输出的Student信息
                if( reStudent3 == null){
                    System.out.println("查询失败，该学号学生暂无学生档案，请先按1录入学生基础信息" + "\n");
                }
                TotalGrade scoreAll = reStudent3.getStudentScore();
                if(scoreAll == null){
                    System.out.println("该学生已有档案，但未录入成绩" + "\n");
                }
                Long inYear1 = reStudent3.getEnrollmentYear();
                Long majorCode1 = reStudent3.getMajorCode();
                //先写一个大一计科的成绩查询吧，我的天啊好复杂累死我了
                if (inYear1 == 2025L) {
                    //强制向下转型 转回大一成绩抽象类
                    FreshmanyearScore freshmanyearScore1 = (FreshmanyearScore) scoreAll;
                    freshmanyearScore1.getFreshmanyearScore();
                    if (majorCode1 == 1403L) {
                        //强制向下转型 转回计科大一成绩抽象类
                        ComputerScienceAndTechnologyScore1 computerScienceAndTechnologyScore11 = (ComputerScienceAndTechnologyScore1) freshmanyearScore1;
                        computerScienceAndTechnologyScore11.getComputerScienceAndTechnologyScore1();
                        sc.nextLine();//吃回车

                    }
                    if(majorCode1 == 1405L){
                        CyberSecurityScore1 cyberSecurityScore11 = (CyberSecurityScore1)freshmanyearScore1;
                        cyberSecurityScore11.getCyberSecurityScore1();
                        sc.nextLine();//吃回车
                    }
                    if(majorCode1 == 1408L){
                        BigDataTechnologyScore1 bigDataTechnologyScore11 = (BigDataTechnologyScore1)freshmanyearScore1;
                        bigDataTechnologyScore11.getBigDataTechnologyScore1();
                        sc.nextLine();//吃回车
                    }
                }
            }
        }
    }
}