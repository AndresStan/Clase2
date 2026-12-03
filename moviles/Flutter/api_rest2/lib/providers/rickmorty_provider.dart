import 'package:api_rest2/model/Personaje.dart';
import 'package:flutter/material.dart';
import 'package:http/http.dart' as http;

class RickmortyProvider extends ChangeNotifier {
  
    final url = "rickandmortyapi.com";
    List<Result> personajes = [];

    Future<void> obtenerPersonajes([int pagina = 1]) async {
      final result = await http.get(Uri.https(url, "/api/character", {'page': pagina.toString()}));
      final response = personajeResponseFromJson(result.body);
      personajes.addAll(response.results);
      notifyListeners();
      
      
      
    }

}