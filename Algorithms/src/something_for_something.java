//<html lang="en">
//<head>
//    <title>third</title>
//    <style>
//        .square {
//    border: 1px solid black;
//    height: 500px;
//    width: 800px;
//    position: relative;
//}
//        .circle {
//    border-radius: 100%;
//    width: 100px;
//    height: 100px;
//    border: 1px solid lightblue;
//    background-color: lightblue;
//    position: absolute;
//}
//    </style>
//</head>
//<body>
//<div class="square">
//    <div class="circle" onmouseover="increase()" onmouseout="decrease()">
//
//    </div>
//</div>
//<button onclick="bounce()">Bounce</button>
//<script>
//function increase() {
//    let ball = document.getElementsByClassName("circle")[0];
//    ball.style.width = "120px";
//    ball.style.height = "120px";
//    ball.style.backgroundColor = "pink";
//}
//function decrease() {
//    let ball = document.getElementsByClassName("circle")[0];
//    ball.style.width = "100px";
//    ball.style.height = "100px";
//    ball.style.backgroundColor = "lightblue";
//}
//function bounce() {
//    let ball = document.getElementsByClassName("circle")[0];
//    let square = document.getElementsByClassName("square")[0];
//
//    // Square size
//    let squareWidth = square.clientWidth;
//    let squareHeight = square.clientHeight;
//
//    // Ball size (fixed at 100px)
//    let ballSize = 100;
//
//    // Random position (keeping ball inside the square)
//    let randomX = Math.random() * (squareWidth - ballSize);
//    let randomY = Math.random() * (squareHeight - ballSize);
//
//    // Random color
//    let randomColor = "#" + Math.floor(Math.random() * 16777215).toString(16);
//    let r = Math.floor (Math.random() * 256);
//    let g = Math.floor (Math.random() * 256);
//    let b = Math.floor (Math.random() * 256);
//    let rgbColor = `rgb(${r}, ${g}, ${b})`;
//
//    // Apply changes
//    ball.style.position = "relative";
//    ball.style.left = randomX + "px";
//    ball.style.top = randomY + "px";
//    ball.style.backgroundColor = rgbColor;
//}
//</script>
//</body>
//</html>