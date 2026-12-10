import 'package:flutter/material.dart';
import 'package:practica5/provider/ScoreProvider.dart';
import 'package:practica5/provider/ScreenProvider.dart';
import 'package:practica5/screens/homescreen.dart';
import 'package:provider/provider.dart';

void main() => runApp(MultiProvider(providers: [
  ChangeNotifierProvider(create: (context) => Scoreprovider()),
  ChangeNotifierProvider(create: (context) => Screenprovider(),
  )
], child: MyApp(),)
);
  
class MyApp extends StatelessWidget {
  const MyApp({super.key});

  @override
  Widget build(BuildContext context) {
    return MaterialApp(
      debugShowCheckedModeBanner: false,
      title: 'Material App',
      home: Homescreen()
    );
  }
}