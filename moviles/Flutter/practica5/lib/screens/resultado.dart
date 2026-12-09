import 'package:flutter/material.dart';
import 'package:practica5/provider/ScoreProvider.dart';
import 'package:practica5/provider/ScreenProvider.dart';
import 'package:provider/provider.dart';


class Resultado extends StatelessWidget {

  


  @override
  Widget build(BuildContext context) {


    final scoreProvider = context.watch<Scoreprovider>();
    final local = scoreProvider.scoreLocal;
    final visitante = scoreProvider.scoreVisitante;

    String mensaje;
    if (local > visitante) {
      mensaje = "GANA LOCAL";
    } else if (visitante > local) {
      mensaje = "GANA VISITANTE";
    } else {
      mensaje = "HA SIDO EMPATE";
    }

    return Center(
      child: Column(
        mainAxisAlignment: MainAxisAlignment.spaceEvenly,
        children: [
          const Text(
            "LOCAL - VISITANTE",
            style: TextStyle(fontWeight: FontWeight.w900, fontSize: 15),
          ),
          Text(
            "$local - $visitante",
            style: const TextStyle(fontWeight: FontWeight.w900, fontSize: 32),
          ),
          Text(
            mensaje,
            style: const TextStyle(fontWeight: FontWeight.w900, fontSize: 22),
          ),

          ElevatedButton(
  onPressed: () {
    context.read<Screenprovider>().cambiarTab(0);
  },
  child: const Text("Volver al marcador"),
)
        ],
      ));
  }
}