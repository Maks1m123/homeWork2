public class Main {
    public static void main(String[] args) {
        var dog = 8.0;
        System.out.println(dog);
        var cat = 3.6;
        System.out.println(cat);
        var paper = 763789;
        System.out.println(paper);
        dog = dog + 4;
        System.out.println(dog = dog);
        cat = cat + 4;
        System.out.println(cat=cat);
        paper = paper + 4;
        System.out.println(paper = paper);
        dog = dog - 3.5 ;
        System.out.println(dog = dog);
        cat = cat - 1.6 ;
        System.out.println(cat = cat);
        paper = paper - 7639 ;
        System.out.println(paper = paper);
        var friends = 19 ;
        System.out.println(friends);
        friends = friends + 2;
        System.out.println(friends = friends);
        friends = friends / 7 ;
        System.out.println(friends = friends);
        var frog = 3.5 ;
        System.out.println(frog);
        frog = frog + 10 ;
        System.out.println(frog = frog);
        frog = frog / 3.5 ;
        System.out.println(frog = frog);
        frog = frog + 4 ;
        System.out.println(frog = frog);
        var weightFirstBoxer = 78.2;
        System.out.println(weightFirstBoxer);
        var weightSecondBoxer = 82.7;
        System.out.println(weightSecondBoxer);
        var totalWeight = weightFirstBoxer + weightSecondBoxer;
        System.out.println("Общий вес Боксеров " + totalWeight + " кг! ");
        var differenceWeight = weightFirstBoxer - weightSecondBoxer ;
        System.out.println("Разница в весе Боксёров " + differenceWeight + " кг! ");
        var difference = totalWeight % weightFirstBoxer  ;
        System.out.println("Разница в весе " + difference + " кг! ");
        var workingHours = 640;
        System.out.println("Всего рабочих часов " + workingHours + " ! ");
        workingHours = workingHours / 8;
        System.out.println(workingHours);
        var workers = 80;
        System.out.println("Всего сотрудников в компании " + workers + " человек! ");
        var newWorkers = 94;
        System.out.println(newWorkers);
        var totalWorkers = workers + newWorkers;
        System.out.println(totalWorkers);
        var totalHours = totalWorkers * 8;
        System.out.println(totalHours);
        System.out.println("Если в компании работает " + totalWorkers + " человек,то всего "+
                totalHours+" часов работы может быть поделено между сотрудниками");





        ////System.out.println("Если в компании работает " + totalWorkers + " человек,то всего " + totalHourse + " часов работы может быть поделенно между сотрудниками");








    }
}