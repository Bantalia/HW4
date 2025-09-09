
public class Main {
    public static void main(String[] args) {

        // Задача1
        var dog = 8.0;
        var cat = 3.6;
        var paper = 763789;
        System.out.println("dog = " + dog);
        System.out.println("cat = " + cat);
        System.out.println("paper = " + paper);
        // Задача 2
        var plusDog = dog + 4;
        var plusCat = cat + 4;
        var plusPaper = paper + 4;
        System.out.println("dog = " + plusDog);
        System.out.println("cat = " + plusCat);
        System.out.println("paper = " + plusPaper);
        //Зажача 3
       var minusDog = dog - 3.5;
       var minusCat = cat - 1.6;
       var minusPaper = paper - 7639;
        System.out.println("dog = " + minusDog);
        System.out.println("cat = " + minusCat);
        System.out.println("paper = " + minusPaper);
        //Задача 4
        var friend = 19;
        System.out.println("Начальное значение friend = " + friend);
        var plusFriend = friend + 2;
        System.out.println("friend после увеличения на 2 = " + plusFriend);
        var divisionFriend = friend / 7;
        System.out.println("friend после деления на 7 = " + divisionFriend);
        //Задание 5
       var frog = 3.5;
       System.out.println("Начальное значение frog = " + frog);
        var multiplicationFrog = frog * 10;
        System.out.println("frog после умножения на 10 = " + multiplicationFrog);
        var divisionFrog = frog / 3.5;
        System.out.println("frog после деления на 3.5 = " + divisionFrog);
        var plusFrog = frog + 4;
        System.out.println("frog после увеличения на 4 = " + plusFrog );
        //Задача 6
        var boxer1 = 78.2;
        var boxer2 = 82.7;
        var totalMass = boxer1 + boxer2;
        System.out.println("Общая масса двух бойцов = " + totalMass);
       var differenceMass = boxer2 - boxer1 ;
        System.out.println("Разница между массами бойцов = " + differenceMass);
        //Задача 7
        var remainderDivision = boxer1 % boxer2;
        System.out.println( "Остаток от деления между двумя весами =" + remainderDivision);
        //Задача 8
        var allHours = 640;
        var dedicatesWork = 8;
        var totalEmployees = allHours / dedicatesWork;
        System.out.println( "Всего работников в компании — " + totalEmployees + " человек");
        var increasedEmployees = totalEmployees + 94 ;
        var newAllHours = increasedEmployees * dedicatesWork ;
        System.out.println( "Если в компании работает " + increasedEmployees + " человек,то всего " +newAllHours + " часов работы может быть поделено между сотрудниками.");
    }
}
