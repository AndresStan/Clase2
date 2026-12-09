import 'package:flutter/material.dart';

class Scoreprovider extends ChangeNotifier {


 var scoreLocal = 0;
 var scoreVisitante = 0;

 int get scorelocal => scoreLocal;
 int get scorevisitante => scoreVisitante;

 void incrementarLocal1(){
   scoreLocal += 1;
   notifyListeners();
 }

 void incrementarLocal2(){
   scoreLocal += 2;
   notifyListeners();
 }

 void decrementarLocal1(){
   scoreLocal -= 1;
   notifyListeners();
 }

 void incrementarVisitante1(){
   scoreVisitante += 1;
   notifyListeners();
 }

 void incrementarVisitante2(){
   scoreVisitante += 2;
   notifyListeners();
 }

  void decrementarVisitante1(){
   scoreVisitante -= 1;
   notifyListeners();
 }
}