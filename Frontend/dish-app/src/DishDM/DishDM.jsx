
/*
D I S H   D A T A   M A N A G E R

Este conecta con la api
Se trae los datos de esta

el que los pinta en la web es el dishMenu


*/

import { useEffect } from "react"

const DishDM = (props) => {

    useEffect(

        () => {

            console.log("Manejame el manejo");


            //Para consultar sin recargar la página como se haría con AJAX:

            let xhr = new XMLHttpRequest();

            /*
            En esta variable de arriba se almacena la función.

            Como no sé cuándo se va a ejecutar, manejo una condición.
            
            Es el único sitio donde se pueden manejar estas condiciones.

            el xhr devuelve los datos, pero para usarlos se han de parsear a json
            */

            xhr.onreadystatechange = function () {

                if (xhr.readyState == 4 && xhr.status == 200) {///Respuesta ok del server


                    console.log("NO SA RONPIO NADA");


                    let dishes = JSON.parse(xhr.responseText);

                    console.log(dishes)

                    props.dishesCharger(dishes);


                }
            }
            
                //Para traer la info de la API

                //1tipo de peticion 2ruta de la petición 3true en caso de validación
                xhr.open("GET", "http://localhost:8080/apicurso/dishes", true);
               // xhr.open("POST", "http://localhost:8080/apicurso/dishes", true);
                //xhr.setRequestHeader("Content-type tipoooooo", aplication / json); //Como se llama en mi header las peticiones

            /*
            Por ejemplo para enviar un body iria dentro del parentesis.

            para ello habría que parsearlo con JSON.parse(xhr.responseText);
            */
                xhr.send();
        }, []
    )
    return (
        <>
        MANAGEA
        </>
    )
}


export default DishDM;







































