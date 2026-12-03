import 'package:api_rest2/providers/rickmorty_provider.dart';
import 'package:flutter/material.dart';
import 'package:go_router/go_router.dart';

class HomeScreen extends StatefulWidget {
   
  const HomeScreen({super.key});

  @override
  State<HomeScreen> createState() => _HomeScreenState();
}

class _HomeScreenState extends State<HomeScreen> {

  bool isLoading = false;

  @override
  void initState() {
    // TODO: implement initState
    super.initState();
    isLoading = true;
    setState(() {
      
    });
    RickmortyProvider().obtenerPersonajes();
    isLoading = false;
    setState(() {
      
    });
  }

  @override
  Widget build(BuildContext context) {
    final rickAndMortyProvider = RickmortyProvider();
    int pagina = 7;
    return Scaffold(
      appBar: AppBar(
        title: Text("Rick and Morty"),
        backgroundColor: Colors.blueAccent,
        foregroundColor: Colors.white,
      ),
      body: FutureBuilder(
        future: rickAndMortyProvider.obtenerPersonajes(pagina), 
        builder: (context, snapshot) {
          if (snapshot.hasError) {
              return Center(child: Text("Se ha producido un error " + snapshot.error.toString()),);
          }
          if (snapshot.connectionState == .waiting) {
            return Center(child: CircularProgressIndicator.adaptive(),);
          } else {

            // Si la conexion todo de puta madre

            final _personajes = rickAndMortyProvider.personajes;
            final _controller = ScrollController();
            print(_personajes.length);
            return GridView.builder(
              controller: _controller,
              gridDelegate: SliverGridDelegateWithFixedCrossAxisCount(
                crossAxisCount: 2,
              ), 
              itemCount: _personajes.length,
              itemBuilder: (context, index) {
                final personaje = _personajes[index];
                return GestureDetector(
                  onTap: () {
                    context.go("detalle", extra: personaje);
                  },
                  child: Card(
                    child: Padding(
                      padding: const EdgeInsets.all(8.0),
                      child: Column(
                        children: [
                          Expanded(child: Image.network(personaje.image)),
                          Text(personaje.name, style: TextStyle(fontSize: 16, overflow: .ellipsis),),
                        ],
                      ),
                    )
                  ),
                );
              },
              );
          }
          
        },
      )
    );
  }
}

class ListaPersonajes extends StatelessWidget {
  const ListaPersonajes({super.key});

  @override
  Widget build(BuildContext context) {
    return Container();
  }
}