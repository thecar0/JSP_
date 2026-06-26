/**
 * board/detail.jsp => boardDetail_comment.js
 */
console.log(1);
console.log(bno);
console.log(id);

document.getElementById('cmtAddBtn').addEventListener('click', ()=>{
	const cmtWriter = document.getElementById('cmtWriter');
	const cmtText = document.getElementById('cmtText');

    if(cmtWriter.value.trim() == "" || cmtText.value.trim() == ""){
        alert('댓글을 입력해주세요.');
        return;
    }

    // 댓글 객체 생성
    const cmtData = {
        bno : bno,
        writer : cmtWriter.value,
        contents : cmtText.value
    }

    console.log(cmtData);

    cmtText.value = '';
    cmtText.focus();

    postCommentToServer(cmtData).then(result =>{
        console.log(result);
        if(result == '1'){
            alert('댓글 등록 성공');
        }else{
            alert('댓글 등록 실패');
        }

        // 댓글 리스트 띄우기
        printCommentList(bno);
    })
});

/* 데이터 전송 함수 (post)*/
async function postCommentToServer(cmtData){
    try {
        // Post 데이터를 전송할때
        // url, headers(content-type), body(cmtData)
        const url = "/cmt/post";
        const config = {
            method: 'post',
            headers:{
                'content-type': 'application/json; charset=utf-8'
            },
            body: JSON.stringify(cmtData)
        }

        const response = await fetch(url, config);
        const result = await response.text(); // isOk
        return result;

    } catch (error) {
        console.log(error);
    }
}

// list 호출
async function getCommentListFromServer(bno) {
    try {
        const response = await fetch(`/cmt/list?bno=${bno}`);
        const result = await response.json();
        return result;
    } catch (error) {
        console.log(error);
    }
}
function printCommentList(){
    getCommentListFromServer(bno).then(result =>{
        console.log(result);
        const div = document.getElementById('commentLine');
        let str='';
        if(result.length > 0){
            // 댓글이 있는 경우
            for(let i=0; i < result.length; i++){
                
				const cmt = result[i];
                
				str+=`<div>`;
                str+=`<div>${i + 1}. ${cmt.writer} [ ${cmt.regdate} ] </div>`;
                str+=`<div>`
                str+=`<input type="text" class="cmtText" value="${cmt.contents}">`;
				
				if(cmt.writer == id){
                str+=`<button type="button" class="mod" data-cno=${cmt.cno}>✍️</button>`;
                str+=`<button type="button" class="del" data-cno=${cmt.cno}>❌</button>`;			
				}
                
				str+=`</div></div>`;
            }

            div.innerHTML = str;
        }else{
            // 댓글이 없는 경우
            div.innerHTML = `<div>댓글이 없습니다.</div>`;
        }
    })
}

document.getElementById('commentLine').addEventListener('click',(e)=>{
    
    if(e.target.classList.contains('mod')){
        // 수정 => 수정된 cno, contents 객체를 만들어서 전송
        let cno = e.target.dataset.cno;

        let div = e.target.closest('div');
        console.log(div);
        let cmtText = div.querySelector(".cmtText").value;

        let cmtData = {
            cno: cno,
            contents: cmtText
        }
        console.log(cmtData);
        // 비동기 전송 함수 호출
        updateCommentToserver(cmtData).then(result =>{
            if(result > 0){
                alert("댓글 수정 완료");
            }else{
                alert("댓글 수정 실패");
            }
            printCommentList(bno);
        })
    }
    if(e.target.classList.contains('del')){
        // 삭제 => cno 만 인지하여 삭제 요청
        let cno = e.target.dataset.cno;

        if(!confirm("댓글을 삭제하시겠습니까?")){
            return;
        }

        deleteCommentFromServer(cno).then(result =>{
            if(parseInt(result) > 0){
                alert("댓글 삭제 완료");
            }else{
                alert("댓글 삭제 실패");
            }
            printCommentList(bno);
        })
    }
})

// 수정 데이터 전송 요청
async function updateCommentToserver(cmtData) {
    try {
        const url = "/cmt/modify";
        const config = {
            method:'post',
            headers:{
                'content-type':'application/json; charset=utf-8'
            },
            body: JSON.stringify(cmtData)
        }

        const response = await fetch(url, config);
        const result = await response.text();
        return result;
    } catch (error) {
        console.log(error);
    }
}

async function deleteCommentFromServer(cno){
    try {
        const url = "/cmt/delete";
        const config = {
            method: 'post',
            headers:{
                'content-type':'application/json; charset=utf-8'
            },
            body: JSON.stringify({ cno: cno })
        }

        const response = await fetch(url, config);
        const result = await response.text();
        return result;
    } catch (error) {
        console.log(error);
    }
}