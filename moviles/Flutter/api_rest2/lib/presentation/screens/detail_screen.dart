*++-import 'package:api_rest2/model/Personaje.dart';
import 'package:flutter/material.dart';

class DetailScreen extends StatelessWidget {
   
  final Result personaje;

  const DetailScreen({super.key, required this.personaje});
  
  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(
        title: Text(personaje.name),
      ),
      body: Container(
        alignment: .topCenter-****************,
          child: Image.network(personaje.image),
      ),
    );
  }
}