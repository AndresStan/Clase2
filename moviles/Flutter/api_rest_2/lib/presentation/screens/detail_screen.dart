import 'package:api_rest_2/model/personaje.dart';
import 'package:flutter/material.dart';

class DetailScreen extends StatelessWidget {

  final Personaje personaje;
   
  const DetailScreen({super.key, required this.personaje});
  
  @override
  Widget build(BuildContext context) {

    // Obtenemos el ancho y el alto de la pantalla del dispositivo.
    final size = MediaQuery.of(context).size;

    return Scaffold(
      appBar: AppBar(title: Text( personaje.name ?? 'Sin Nombre' ),),
      body: SizedBox(
        width: double.infinity,
        height: double.infinity,
        child: Column(
          children: [
            SizedBox(
              height: size.height *0.35,
              width: double.infinity,
              child: Hero(
                tag: personaje.id!,
                child: Image.network(
                  personaje.image!,
                  fit: .cover,),
              ),
            ),
            Padding(
              padding: const EdgeInsets.all(8.0),
              child: Container(
                width: double.infinity,
                child: Row(
                  children: [
                    Text("Status", style: TextStyle(fontSize: 25))
                  ],
                ),
              ),
            )
          ],
        ),
      )
    );
  }
}