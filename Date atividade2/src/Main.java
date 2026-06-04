void  main (){




    Date agora = new Date();
    System.out.println(agora);


    Date data = new Date(0);
    System.out.println(data);


    long tempo = System.currentTimeMillis();
    System.out.println(tempo);


    Date d1 = new Date();
    Date d2 = new Date();
    System.out.println(d1.equals(d2));



    Date d10 = new Date();
    Date d20 = new Date(System.currentTimeMillis() + 1000);
    System.out.println(d20.after(d10));


    Date d100 = new Date();
    Date d200 = new Date(System.currentTimeMillis() + 1000);
    System.out.println(d100.before(d200));


    Date data5 = new Date();
    Calendar cal = Calendar.getInstance();
    cal.setTime(data5);
    cal.add(Calendar.DAY_OF_MONTH, 7);
    System.out.println(cal.getTime());


    cal = Calendar.getInstance();
    cal.setTime(data5);
    int ano = cal.get(Calendar.YEAR);
    System.out.println(ano);


    cal = Calendar.getInstance();
    cal.set(2026, Calendar.DECEMBER, 25);
    Date natal = cal.getTime();
    System.out.println(natal);


    Date d = new Date();
    tempo = d.getTime();
    System.out.println(tempo);
}








//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how IntelliJ IDEA suggests fixing it.
