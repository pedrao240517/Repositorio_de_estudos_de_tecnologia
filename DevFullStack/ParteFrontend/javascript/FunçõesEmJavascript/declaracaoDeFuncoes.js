// // função liquidificador
let fruta ="Laranja";
let bolo = "chocolate"

// function liquidificador(item){
//     console.log("Processando...")
//     item? console.log(`Saiu ${item} liquido`):console.log("Você não tem nada no liquidificador ligado")
    
// }
// liquidificador(bolo);

// arrow functions

const liquidificador = (item) => {
    console.log("Processando...")
    item? console.log(`Saiu ${item} liquido`):console.log("Você não tem nada no liquidificador ligado")
}

liquidificador(fruta);

const minhaFuncao = () => {
    console.log("Eu sou um dado")
}

minhaFuncao();

const minhaFuncao2 = (Funcao) => {
    Funcao();
}
minhaFuncao2(minhaFuncao);

// objetos e arrays

const objeto = {
    arremessar: function(){
        console.log("Arremessei ...")
    }
}

objeto.arremessar();

const array = [
    function soma(a,b){return a +b},
    function subtrai(a,b){return a -b},
    function multiplica(a,b){return a *b},
    function divisao(a,b){return a /b}
]

console.log(array[2](2,2));