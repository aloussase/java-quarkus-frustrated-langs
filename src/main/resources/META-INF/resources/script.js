const form = document.getElementById("translation-box");
const lang = document.getElementById("lang");
const word = document.getElementById("word");

form.addEventListener("submit", () => {
    localStorage.setItem("lang", lang.value);
    localStorage.setItem("word", word.value)
})

window.addEventListener("load", () => {
    const savedLang = localStorage.getItem("lang");
    const savedWord = localStorage.getItem("word");

    if (savedLang) {
        lang.value = savedLang;
    }

    if (savedWord) {
        word.value = savedWord;
    }
})