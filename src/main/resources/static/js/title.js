
/*$("#is").click(function () {
    vm.arr.isVisible = true;
})*/
$("#like_filled").hide();
let vm = new Vue({
    el:"#index",
    data:{
        user:'',
        arr:[],
        commentCount:'',
        hots:[],
        titles:[],
        thisTitle:''
    },
    methods:{
        detail:function (blogId) {
            location.href="/detail.html?"+blogId;
        }
        ,
        comment:function(id){
            $("#comment_span"+id).text(parseInt($("#comment_span"+id).text())+1)
            console.log(id);
            if (vm.user==''){
                alert("请先登录")
                location.href="/login.html"
                return;
            }else {
                let text = $("#commentDiv" + id + " input").val()
                console.log(text)
                let formData = new FormData;
                formData.append("comment",text)
                axios.post("/comment/" + id, formData).then(function (response) {
                    /*let isVisible = false;
                    arr.push(isVisible);*/
                        alert("评论成功!")

                })
            }
        },
        unlike:function(id){
            $("#like_filled"+id).toggle();
            $("#like_span"+id).text(parseInt($("#like_span"+id).text())-1);
        },
        like:function(id){

            // $("#like_empty"+id).click(function () {
                $("#like_filled"+id).toggle();
                $("#like_span"+id).text(parseInt($("#like_span"+id).text())+1);
            // })
            console.log(id);
            axios.get("/v1/like/"+id).then(function (response) {
                if (response.data==1){
                    console.log("点赞成功!")
                    vm.arr.likeCount +=1
                }else {
                }

            })
        },
        logout: function () {
            if (confirm("您确定退出吗")){
                axios.get("/v1/logout").then(function (response) {
                    alert("退出成功!")
                    location.reload();
                })
            }
        },
        sendcheck: function (id) {
            if (vm.user==''){
                alert("先去登录")
                location.href="/login.html";
            }else {
                location.href="/send.html";
            }
        },
        showTitles:function (title) {
            console.log("title:"+title)
            let titleId;
            axios.get("/getTitles").then(function (response) {
                vm.titles = response.data;
                for (let i=0;i<vm.titles.length;i++){
                    if (title==vm.titles[i].title){
                        titleId = vm.titles[i].id;
                        console.log("该标题Id:"+titleId)
                        break;
                    }
                }
                location.href="/title.html?"+titleId;
            })
        }
    },
    created:function () {
        //加载title
        axios.get("/getTitles").then(function (response) {
            vm.titles = response.data;
            let  qid = location.search;
            if (!qid){
                alert("title路径错误")
            }
            qid = qid.substring(1);
            for (let i=0;i<vm.titles.length;i++){
                if (vm.titles[i].id==qid){
                    vm.thisTitle = vm.titles[i].title;
                }
            }
        })

        //加载热点内容 前五十
        axios.get("/v1/getHot").then(function (response) {
            vm.hots = response.data
        })


        axios.get("/v1/checkLogin").then(function (response) {
            vm.user = response.data;
            console.log(response.data)
        })
        let qid = location.search;
        if (!qid){
            alert("路径参数错误!")
        }
        qid = qid.substring(1);
        axios.get("/v1/getallByTitleId/"+qid).then(function (response) {
            console.log(response.data);
            vm.arr = response.data;
            console.log("vm.arr.titles:"+vm.arr.titles)
            let ts = [];
            let  titleStr;
            for (let i=0;i<vm.arr.length;i++){
                titleStr = vm.arr[i].titles
                if (!titleStr){
                    continue;
                }
                ts = titleStr.split(",")
                vm.arr[i].titles = ts;
                console.log("vm.arr[i].titles:"+vm.arr[i].titles)
            }


            // let blogs = this.arr;
            for(let i=0; i<vm.arr.length; i++){
                //创建问题时候的时间毫秒数
                let createtime = new Date(vm.arr[i].createtime).getTime();
                //当前时间毫秒数
                let now = new Date().getTime();
                let duration = now - createtime;
                if (duration < 1000*60){ //一分钟以内
                    vm.arr[i].duration = "刚刚";
                }else if(duration < 1000*60*60){ //一小时以内
                    vm.arr[i].duration =
                        (duration/1000/60).toFixed(0)+"分钟以前";
                }else if (duration < 1000*60*60*24){
                    vm.arr[i].duration =
                        (duration/1000/60/60).toFixed(0)+"小时以前";
                }else {
                    vm.arr[i].duration =
                        (duration/1000/60/60/24).toFixed(0)+"天以前";
                }
            }
        })

    }

})