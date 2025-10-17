import { Esim } from 'capacitor-esim-plugin';

window.testEcho = () => {
    const inputValue = document.getElementById("echoInput").value;
    Esim.echo({ value: inputValue })
}
