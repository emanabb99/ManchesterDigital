const calculateAscii = () => {
    let bookName = document.getElementById("bookEntry").value;
    document.getElementById("book").textContent = bookName;
    for (char i:bookName){
        let ascii = parseInt(i);
        document.getElementById("ascii").textContent = ascii;
    }
}

document.getElementById("submit").addEventListener("click",calculateAscii);