import DishMenuItem from "../DishMenuItem/DishMenuItem";
import { useState } from "react";
import DishDM  from "../DishDM/DishDM";

const DishMenu = () => {

    const [dishes, setDishes] = useState(
     
        [
            /*AQUI  VA  EL  USEEFECT DEL DISHDM
            {
                id: 1,
                name: "Plato1",
                price: 20
            },
            {
                id: 2,
                name: "Plato2",
                price: 30
            },
            {
                id: 3,
                name: "Plato3",
                price: 40
            }
              */  
        ]

    )

    const listOfDishes = dishes.map(
        dish => <DishMenuItem key={dish.id} dish={dish}></DishMenuItem>
    )
//Esto es lo que se va a ver en html
    return (
        <div>
            <div>
                <h3>
                    MENU DEL DIA
                </h3>
                {listOfDishes}
            </div>
            <div>
                <span>
                    Nuevo plato
                </span>
                <br />
                <label htmlFor="dishName">Nombre</label>
                <input type="text" id="dishName" />
                <br />
                <label htmlFor="dishPrice">€€€</label>
                <input type="number" id="dishPrice" />
                <br />
                <button onClick={createDish}>Crear</button>
            </div>

            <DishDM dishesCharger={dishesCharger}></DishDM>
            
        </div>
    );


    function dishesCharger(dishes) {

        console.log("cargacomidas en el dishmenu");
         

        setDishes(dishes);


    }

    function createDish() {

        console.log("Crear comida");

        let nombrePlato = document.getElementById("dishName").value;

        console.log("EEL nomvbre de tu plato es " + nombrePlato);

        let precioPlato = document.getElementById("dishPrice").value;

        console.log("€€" + precioPlato);

        setDishes(
            [
                //...dishes es un Spread syntax
                //En vez de coger una referencia coge el objeto declarado para trabajar con él
                ...dishes,
                {
                    id: dishes.length + 1, //ID incremental
                    name : nombrePlato,
                    price : precioPlato
                }
            ]
        )

    }

}

export default DishMenu;




















