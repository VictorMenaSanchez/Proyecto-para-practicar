package com.victor.apicurso;

import com.victor.apicurso.Models.*;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@SpringBootApplication
//@RestController
//Commit lanzado desde casa
// http://localhost:8080/
//Peticion peliculas:
//http://localhost:8080/apicurso/movies
//http://localhost:8080/apicurso/dishes


public class ApicursoApplication {

	public static List<MovieModel> movieModels;
	public static List<DishModel> dishModels;/// Ejercicio platos

	//public static List<VideoClubModel> videoClubModels; /// Ejercicio videoclub

	public static List<RentalModel> rentalModels;

	public static List<ProductModel> productModels;

	public static List<PurchaseModel> purchaseModels;

	public static void main(String[] args) {
		SpringApplication.run(ApicursoApplication.class, args);

		ApicursoApplication.movieModels = ApicursoApplication.getMovieModel();

		ApicursoApplication.dishModels = ApicursoApplication.getDishModel();

		rentalModels = getRentalModels();

		ApicursoApplication.productModels = ApicursoApplication.getProductmodels();

		ApicursoApplication.purchaseModels = ApicursoApplication.getPurchasemodels();

		//ApicursoApplication.videoClubModels = ApicursoApplication.getVideoClubModel();

		/*
		* Cuando Thunder Client hace la petición GET, el controlador va a buscar a ApicursoApplication.videoClubModels.
		*  Gracias a este cambio, la lista ya no estará en null porque el main se encargó de rellenarla con los datos de "Frousen
		* , "Vatman" y "Pul Fictio" justo al encender la aplicación.
		* */


	}

	private static List<ProductModel> getProductmodels() {

		List<ProductModel> result = new ArrayList<>();

		result.add(new ProductModel(
				"1",
				"Oro",
				120
		));

		result.add(new ProductModel(
				"2",
				"plata",
				60
		));

		result.add(new ProductModel(
				"3",
				"Bronce",
				30
		));

		return result;
	}

	private static List<RentalModel> getRentalModels() {

		List<RentalModel> result = new ArrayList<>();

		List<String> rentedMovies = new ArrayList<>();

		rentedMovies.add("12");
		rentedMovies.add("13");

		result.add(
				new RentalModel(
						"1",
						rentedMovies
				)
		);

		return result;

	}

	/*MovieModel batMan = new MovieModel("1", "Vatman", 200);
	MovieModel pufitio = new MovieModel("2", "Pul Fictio", 300);

	MovieModel frousen = new MovieModel("3","Frousen", 120);

	No se por que coño no se declaran aqui y se añaden abajo
	*/
	public static List<MovieModel> getMovieModel() {

		//Firma del prototipo sacando el valor del parámetro

		System.out.println("Llamado a getMovieModel");

		List<MovieModel> result = new ArrayList<>();
/*


		MovieModel peli1 = new MovieModel("1","Frousen", 120);
		MovieModel peli2 = new MovieModel("2", "Vatman", 200);
		MovieModel peli3 = new MovieModel("3", "Pul Fictio", 300);
		MovieModel peli4 = new MovieModel("4", "el kinto helemento", 300);
		MovieModel peli5 = new MovieModel("5", "desafilo parcial", 3000);
		MovieModel peli6 = new MovieModel("6", "matris reintegro", 430);
		MovieModel peli7 = new MovieModel("7", "el principe salmón", 9000);
		MovieModel peli8 = new MovieModel("8", "la madrina", 500);
		MovieModel peli9 = new MovieModel("9", "Moulin rush", 30);
		MovieModel peli10 = new MovieModel("10", "la mandarina ingeniera", 110);
		MovieModel peli11 = new MovieModel("10", "EL dia de la nutria", 110);
*/

		MovieModel peli12 = new MovieModel("12", "Mangolito tortaja", 110);
		MovieModel peli13 = new MovieModel("13", "La selva de papel", 550);
	//	peli12.setRented(true);
		//peli13.setRented(true);
		result.add(new MovieModel("1","Frousen", 120));
		result.add(new MovieModel("2", "Vatman", 200));
		result.add(new MovieModel("3", "Pul Fictio", 300));
		result.add(new MovieModel("4", "el kinto helemento", 300));
		result.add(new MovieModel("5", "desafilo parcial", 3000));
		result.add(new MovieModel("6", "matris reintegro", 430));
		result.add(new MovieModel("7", "el principe salmón", 9000));
		result.add(new MovieModel("8", "la madrina", 500));
		result.add(new MovieModel("9", "Moulin rush", 30));
		result.add(new MovieModel("10", "la mandarina ingeniera", 110));
		result.add(peli12);
		result.add(peli13);
		return result;
	}


	/// Ejercicio platos

	private static List<DishModel> getDishModel() {


		System.out.println("Llamado a getDishModel");

		List<DishModel> result = new ArrayList<>();

		result.add(new DishModel("1","Cacahuete", 120000));
		result.add(new DishModel("2", "Manzana", 200));
		result.add(new DishModel("3", "Platano", 300));


		return result;

	}


	/// Ejercicio videoclub
/*
	public static List<VideoClubModel> getVideoClubModel(){

		System.out.println("Llamando a getVideClubModel");

		List<MovieModel> listapelis1 = new ArrayList<>();


		for (MovieModel pelis : ApicursoApplication.getMovieModel()){

			if (pelis.isRented() == true){
				listapelis1.add(pelis);
			}

		}

		VideoClubModel videoClubModels1 = new VideoClubModel("1", listapelis1);

		List<VideoClubModel> result = new ArrayList<>();

		result.add(0, videoClubModels1);

		return result;

	}*/

/*
*Obtener todos los alquileres
*GET http://localhost:8080/apicurso/rentals
*
*Obtener alquiler por id
* GET http://localhost:8080/apicurso/rentals/1
*
*Obtener alquileres por película
* GET http://localhost:8080/apicurso/rentals/movie/12
*
*
* Crear alquiler
* POST http://localhost:8080/apicurso/rentals
*
* Body:
* [
  "1",
  "2",
  "3"
]
*
*
* Liberar películas del alquiler
* DELETE http://localhost:8080/apicurso/rentals/1
*
*
*
*
* */

	/// - - - RENTAL OPERATIONS - - -


	private static List<PurchaseModel> getPurchasemodels() {//Tiene que devolver una lista!!!!

		List<PurchaseModel> result = new ArrayList<>();
		/// COMO COÑO SE INSTANCIA UN MAP

		//Añadir el map
		result.add(new PurchaseModel("1", "1", 30.90f, Map.of("1", 50)));
		result.add(new PurchaseModel("2", "1", 80.50f, Map.of("2", 150)));
		result.add(new PurchaseModel("3", "3", 90.90f, Map.of("1", 50)));



		return result;


	}


}










