import 'package:flutter/material.dart';
import 'package:practica5/provider/ScoreProvider.dart';
import 'package:practica5/provider/ScreenProvider.dart';
import 'package:practica5/screens/resultado.dart';
import 'package:provider/provider.dart';

class Homescreen extends StatelessWidget {

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(title: Text("Basketball Score"),
      backgroundColor: Colors.purple, foregroundColor: Colors.white,),
      body: context.watch<Screenprovider>().currentIndex == 0 ? ContadorMio() : Resultado(),
    );
  }
}

class ContadorMio extends StatelessWidget {
  const new({
    super.key,
  });

  @override
  Widget build(BuildContext context) {
    return Column(
      mainAxisAlignment: .center,
      children: [
        Text("LOCAL" ,style: TextStyle(fontWeight: .w900, fontSize: 30), ),
        Row(
          mainAxisAlignment: .spaceEvenly,
          children: [
            ElevatedButton(onPressed: () { context.read<Scoreprovider>().decrementarLocal1();}, child: Text("-1")),
            Text(context.watch<Scoreprovider>().scoreLocal.toString(),style: TextStyle(fontWeight: .w900, fontSize: 50), ),
            Column(
              children: [
                ElevatedButton(onPressed: () { context.read<Scoreprovider>().incrementarLocal1();}, child: Text("+1")),
                ElevatedButton(onPressed: () { context.read<Scoreprovider>().incrementarLocal2();}, child: Text("+2")),
              ],
            ),
          ],
        ),
        Row(
          mainAxisAlignment: .spaceEvenly,
          children: [
            ElevatedButton(onPressed: () {}, child: Text("historial")),
            Image.asset("assets/basketball.png", height: 150, width: 150,),
            ElevatedButton(onPressed: () { context.read<Screenprovider>().cambiarTab(1); }, child: Text("Resultado")),
          ],
        ),
      
        Row(
          mainAxisAlignment: .spaceEvenly,
          children: [
            ElevatedButton(onPressed: () {context.read<Scoreprovider>().decrementarVisitante1();}, child: Text("-1")),
            Text(context.watch<Scoreprovider>().scoreVisitante.toString(), style: TextStyle(fontWeight: .w900, fontSize: 50), ),
            Column(
              children: [
                ElevatedButton(onPressed: () {context.read<Scoreprovider>().incrementarVisitante1();}, child: Text("+1")),
                ElevatedButton(onPressed: () {context.read<Scoreprovider>().incrementarVisitante2();}, child: Text("+2")),
              ],
            ),
          ],
        ),
        Text("VISITANTE" ,style: TextStyle(fontWeight: .w900, fontSize: 30), ),
      ],
    );
  }
}
