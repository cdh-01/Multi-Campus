//함수 test 생성
function test(){
    window.alert("외부 작성 방식!!");
}

//window.alert("test1"); 
//스크립트가 로드될 때 바로 실행됨. (페이지가 로드되기 전에 실행됨)

window.onload = function(){
    // 페이지 로딩 후 실행되는 함수
    window.alert("test2");
    console.log(document.getElementsByTagName("li"));
    this.document.getElementsByTagName("li")[7].style.color = "green";
}
// window.onload = () => {
// }
// 작성 방식 
 
console.log(document.getElementsByTagName("li"));
document.getElementsByTagName("li")[7].style.color = "green";
























