let vm = new Vue({
    el: "#out   ",
    data:{
        user:'',
        comments:[],
        blog:''
    },
    methods:{
        del:function(){
            let userId = nav.user.id;
            if (userId!=vm.blog.userId){
                alert("这个作者不是您!")
                return;
            }
            let qid = location.search;
            if (!qid){
                alert("无blogid")
            }
            qid = qid.substring("1")
            if (confirm("您确定删除这个博客吗?")){
                axios.get("/v1/del/"+qid).then(function (response) {
                    location.href="/"
                })
            }
        },
        like:function () {
            $("#like_filled").toggle()
            $("#like_span").text(parseInt($("#like_span").text())+1);
        },
        unlike:function () {
            $("#like_filled").toggle()
            $("#like_span").text(parseInt($("#like_span").text())-1);
        },
        comment:function () {
            if (nav.user==''){
                alert("先去登录")
                location.href = "/login.html"
            }
            let text = $("form input").text()
            let qid = location.search;
            if (!qid){
                alert("无博客id")
            }
            qid = qid.substring(1);
            let data = new FormData(document.querySelector("form"));
            /*let form = new FormData;
            form.append("comment",text)*/
            axios.post("/comment/"+qid,data).then(function (response) {
                vm.comments.push(response.data)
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
        /*loadDuration:function () {
            for(let i=0; i<vm.comments.length; i++){
                //创建问题时候的时间毫秒数
                let createtime = new Date(vm.comments[i].createtime).getTime();
                //当前时间毫秒数
                let now = new Date().getTime();
                let duration = now - createtime;
                if (duration < 1000*60){ //一分钟以内
                    vm.comments[i].duration = "刚刚";
                }else if(duration < 1000*60*60){ //一小时以内
                    vm.comments[i].duration =
                        (duration/1000/60).toFixed(0)+"分钟以前";
                }else if (duration < 1000*60*60*24){
                    vm.comments[i].duration =
                        (duration/1000/60/60).toFixed(0)+"小时以前";
                }else {
                    vm.comments[i].duration =
                        (duration/1000/60/60/24).toFixed(0)+"天以前";
                }
            }
        }*/
    },
    created:function () {
        console.log("页面加载中!")

        axios.get("/v1/getHot").then(function (response) {
            vm.hots = response.data
        })

        let qid = location.search;
        if (!qid){
            alert("无博客id")
        }
        qid = qid.substring(1);
        console.log("qid:"+qid)
        axios.get("/v1/getBlog/"+qid).then(function (response) {
            vm.blog = response.data;
            vm.blog.createtime = moment(vm.blog.createtime).format("YYYY年MM月DD日 HH:mm:ss");
        })
        axios.get("/getDetail/"+qid).then(function (response) {//评论
            vm.comments = response.data;

        })
    }
})

let hot = new Vue({
    el:"#hot_div",
    data:{
        hots:[]
    },
    created:function () {
        axios.get("/v1/getHot").then(function (response) {
            hot.hots = response.data
        })
    }
})

let nav = new Vue({
    el:"nav",
    data:{
        user:''
    },
    created:function () {
        axios.get("/v1/checkLogin").then(function (response) {
            nav.user = response.data
            console.log(response.data)
        })
    }
})