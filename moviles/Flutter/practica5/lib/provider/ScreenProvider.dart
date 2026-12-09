import 'package:flutter/material.dart';

class Screenprovider extends ChangeNotifier{
  

  int _currentIndex = 0;
  int get currentIndex => _currentIndex;

  void cambiarTab(int index) {
    _currentIndex = index;
    notifyListeners();
  }


}