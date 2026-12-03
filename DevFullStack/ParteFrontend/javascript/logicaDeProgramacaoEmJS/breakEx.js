let numeros = [1,2,3,4,5];

for(let numero of numeros ){
    if(numero == 3){
        continue;
    }

    if (numero == 4 ){
        break;
    }

    console.log(numero)
}
