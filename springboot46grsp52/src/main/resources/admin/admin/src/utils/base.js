const base = {
    get() {
        return {
            url : "http://localhost:8080/springboot46grsp52/",
            name: "springboot46grsp52",
            // 退出到首页链接
            indexUrl: 'http://localhost:8080/springboot46grsp52/front/h5/index.html'
        };
    },
    getProjectName(){
        return {
            projectName: "基于小程序的智能雨伞借取系统"
        } 
    }
}
export default base
