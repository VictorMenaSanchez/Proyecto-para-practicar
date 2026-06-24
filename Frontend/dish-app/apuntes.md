

    function showMessage(event) {

        console.log("Enseñando el mensaje");

        // console.log(event);//generico

        //console.log(event.target)//sitio al que va

        console.log(event.target.innerText);

        document.getElementById("messageDiv").textContent = event.target.innerText + " compra " + dish.name;

    }

    function onSale(event) {

        console.log("ofertar");

        setDish(
            {
                name: "Plato",
                price: 5

            }
        )

        console.log(dish.price);


    }
<button onClick={onSale}>Poner en oferta</button>
<div id="messageDiv"></div>