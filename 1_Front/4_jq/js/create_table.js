function makeTable(rowList){
    //rowList : emplist.xml <ROW>들 

    //1. 테이블 생성
    let $table = $("<table border=1>");

    //2. 1번째 tr태그 생성(컬럼의 이름 가져오기)
    let $tr = $("<tr>");
    for(let i=0; i<rowList.eq(0).children().length; i++){
        let $th = $("<th>").append(rowList.eq(0).children().eq(i).prop("tagName")); 
        $tr.append($th);

    }
    $table.append($tr);

    //3. tr태그를 만들어가며 데이터를 테이블에 추가
    for(let i=0; i<rowList.length; i++){
        $tr = $("<tr>");

        for(let j=0; j<rowList.eq(i).children().length; j++){
            let $td = $("<td>").append(rowList.eq(i).children().eq(j).text());
            $tr.append($td);     
        }
        $table.append($tr);
    }

    return $table;
}