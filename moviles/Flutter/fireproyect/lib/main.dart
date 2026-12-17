import 'package:firebase_analytics/firebase_analytics.dart';
import 'package:firebase_core/firebase_core.dart';
import 'package:firebase_crashlytics/firebase_crashlytics.dart';
import 'package:fireproyect/firebase_options.dart';
import 'package:fireproyect/provider/AuthProvider.dart';
import 'package:fireproyect/screens/home_screen.dart';
import 'package:fireproyect/screens/login_screen.dart';
import 'package:fireproyect/screens/register_screen.dart';
import 'package:fireproyect/screens/wrapper.dart';
import 'package:flutter/material.dart';
import 'package:provider/provider.dart';

void main() async {
  WidgetsFlutterBinding.ensureInitialized();
  await Firebase.initializeApp(options: DefaultFirebaseOptions.currentPlatform);

  // ANALYTICS
  FirebaseAnalytics analytics = FirebaseAnalytics.instance;

  await analytics.logEvent( 
      name: "super_prueba", 
      parameters: {'timestamp': DateTime.now().toIso8601String()}
  );  


  await FirebaseAnalytics.instance
  .logBeginCheckout(
    value: 10.0,
    currency: 'USD',
    items: [
      AnalyticsEventItem(
        itemName: 'Socks',
        itemId: 'xjw73ndnw',
        price: 10.0
      ),
    ],
    coupon: '10PERCENTOFF'
  );


  // CRASHLYTICS - Forzamos un error para mostrarlo en el panel 
  FlutterError.onError = FirebaseCrashlytics.instance.recordFlutterFatalError;


  runApp(const MyApp());
}
class MyApp extends StatelessWidget {
  const MyApp({super.key});

  @override
  Widget build(BuildContext context) {
    return MultiProvider(
      providers: [
        ChangeNotifierProvider(create: (context) => AuthProvider(),)
      ],
      child: MaterialApp(
        title: 'Firebase App',
        debugShowCheckedModeBanner: false,
        initialRoute: "/",
        routes: {
          "/" : (context) => Wrapper(),
          "/login" :(context) => LoginScreen(),
          "/home" :(context) => HomeScreen(),
          "/register" :(context) => RegisterScreen()
        },
        
      ),
    );
  }
}