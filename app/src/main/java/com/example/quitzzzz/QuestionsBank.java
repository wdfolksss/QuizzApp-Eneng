package com.example.quitzzzz;


import java.util.ArrayList;
import java.util.List;

public class QuestionsBank {

    private static List<QuestionsList> javaQuestions(){

        final List<QuestionsList> questionLists = new ArrayList<>();

        final QuestionsList question1 = new QuestionsList("Di bawah ini merupakan tag javascript yang dapat disisipkan pada dokumen HTML","<js>","<javascript>","<script>","<jquery>","<script>","");
        final QuestionsList question2 = new QuestionsList("Di bawah adalah sintak javascript untuk mengambil elemen HTML secara spesifik pada atribut ID","document.getElementById(“demo”);","document.getElementByName(“demo”);","document.getElementsByClassName(“demo”);","document.getElementsByTagName(“demo”);","document.getElementById(“demo”);","");
        final QuestionsList question3 = new QuestionsList("Berikut sintak yang benar untuk menulis kalimat 'Hello World'","document.line(“Hello World”)","document.show(“Hello World”)","document.alert(“Hello World”)","document.write(“Hello World”)","document.write(“Hello World”)","");
        final QuestionsList question4 = new QuestionsList("Kita dapat menambahkan sintak javascript dalam dokumen HTML pada bagian","di dalam tag <head>","di dalam tag <body>","Bisa di dalam tag <head> maupun<body>","Semua salah","Bisa di dalam tag <head> maupun<body>","");
        final QuestionsList question5 = new QuestionsList("Bagaimana membuat komentar di javascript bila lebih dari satu baris kode"," <!–Komentar lebih dari satu baris–>", "//Komentar lebih dari satu baris//","</Komentar lebih dari satu baris/>","/*Komentar lebih dari satu baris*/","/*Komentar lebih dari satu baris*/","");

        questionLists.add(question1);
        questionLists.add(question2);
        questionLists.add(question3);
        questionLists.add(question4);
        questionLists.add(question5);

        return questionLists;
    }
    private static List<QuestionsList> htmlQuestions() {

        final List<QuestionsList> questionLists = new ArrayList<>();

        final QuestionsList question1 = new QuestionsList("HTML Merupakan singkatan dari", "Hyper Link Markup Leaguage", "Hyper Text Markup Laguage", "Hyper Tool Markup Laguage", "Hyper Test Markup Laguage", "Hyper Text Markup Laguage", "");
        final QuestionsList question2 = new QuestionsList("Berikut ini tag untuk membuat heading, kecuali", "<h4>", "<h5>", "<h6>", "<h7>", "<h7>", "");
        final QuestionsList question3 = new QuestionsList("sintak yang benar untuk menambah warna latar belakang?", "<body =’background:green’>", "<body style=’background-color:green’>", "<body color=’green’>", "<background>green</background>", "<body style=’background-color:green’>", "");
        final QuestionsList question4 = new QuestionsList("Untuk membuat checkbox menggunakan sintak?", "<checkbox>", "<input type=’checkbox’>", "<input type=’check’>", "<input type=’check_box’>", "<input type=’checkbox’>", "");
        final QuestionsList question5 = new QuestionsList("Sintak yang benar untuk memasukan gambar adalah", "<img href=’https://programmer.com’ alt=’Programmer’>", "<img src=’programmer.png’ alt=’Programmer’>", "<image src=’programmer.jpg’ alt=’Programmer’>", "<img type=’programmer.gif’>", "<img src=’programmer.png’ alt=’Programmer’>", "");


        questionLists.add(question1);
        questionLists.add(question2);
        questionLists.add(question3);
        questionLists.add(question4);
        questionLists.add(question5);

        return questionLists;
    }

    private static List<QuestionsList> laravelQuestions () {
        final List<QuestionsList> questionsLists = new ArrayList<>();

        final QuestionsList question1 = new QuestionsList("Untuk membuat tampilan di Browser berupa Views dalam aplikasi berbasis framework Laravel dapat dilakukan di folder...","config","database","app/Http","resouces/views","resources/views","");
        final QuestionsList question2 = new QuestionsList("Folder 'Controller' dalam aplikasi berbasis framework Laravel dapat ditemukan di.....", "app/Console","config/","app/Http","resources/views","app/Http","");
        final QuestionsList question3 = new QuestionsList("langkah pertama yang harus dilakukan untuk membuat aplikasi laravel BARU adalah...","php create-project laravel/laravel quiz","composer artisan:make laravel/laravel quiz","composer create-project laravel/laravel quiz","php artisan:make laravel/laravel quiz","composer create-project laravel/laravel quiz","");
        final QuestionsList question4 = new QuestionsList("Pada tahun berapa Laravel pertama kali dirilis?","2010","2011","2012","2013","2011","");
        final QuestionsList question5 = new QuestionsList("Siapakah programmer yang menciptakan Framework Laravel?","Rick Ellis","Taylor Otwell","Mc Dady","Rasmus Lerdorf","Taylor Otwell","");


        questionsLists.add(question1);
        questionsLists.add(question2);
        questionsLists.add(question3);
        questionsLists.add(question4);
        questionsLists.add(question5);

        return questionsLists;
    }

    private static List<QuestionsList> phpQuestions(){
        final  List<QuestionsList> questionsLists = new ArrayList<>();

        final QuestionsList question1 = new QuestionsList("PHP Merupakan singkatan dari?"," Private Home Page","Personal Hypertext Processor","Hypertext Processor","Program Hypertext Processor","Hypertext Processor","");
        final QuestionsList question2 = new QuestionsList("Kode PHP diawali dan di akhiri dengan tanda...","<?php … </?php>","<script> … </script>","<?php … ?>","<php … /?>","<?php … ?>","");
        final QuestionsList question3 = new QuestionsList("Sintak untuk mencetak output ‘Hello World’ di PHP yaitu...","cout<<“Hello World”;"," System.out.print(“Hello World”);","document.write (“Hello World”)","echo “Hello World”;","echo “Hello World”;","");
        final QuestionsList question4 = new QuestionsList(" Setiap variabel di PHP diawali dengan simbol...","#","$","%","*","$","");
        final QuestionsList question5 = new QuestionsList(" Untuk membuat komentar di PHP menggunakan tanda....","//","/*","%","$","//","");


        questionsLists.add(question1);
        questionsLists.add(question2);
        questionsLists.add(question3);
        questionsLists.add(question4);
        questionsLists.add(question5);



        return questionsLists;
    }

    public static List<QuestionsList> getQuestions (String selectedTopicName){
        switch (selectedTopicName) {
        case "java":
                return javaQuestions();
        case "html" :
            return htmlQuestions();
        case "laravel" :
            return laravelQuestions();
        default :
            return phpQuestions();

        }

    }

}



