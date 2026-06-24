import { useState } from "react";


const DishMenuItem = (props) => {


    return (
        <>
            <img src="marine.jpg" height="200" width="200"></img>
            <h2>{props.dish.name}</h2>
            <h2>{props.dish.price}</h2>
        </>

    );


}

export default DishMenuItem;