// função liquidificador

const fruta ="Laranja";
const bolo = "chocolate"

function liquidificador(item){
    console.log("Processando...")
    item? console.log(`Saiu ${item} liquido`):console.log("Você não tem nada no liquidificador ligado")
    
}

liquidificador(fruta);