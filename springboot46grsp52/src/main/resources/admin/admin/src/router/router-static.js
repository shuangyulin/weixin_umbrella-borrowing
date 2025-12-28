import Vue from 'vue';
//配置路由
import VueRouter from 'vue-router'
Vue.use(VueRouter);
//1.创建组件
import Index from '@/views/index'
import Home from '@/views/home'
import Login from '@/views/login'
import NotFound from '@/views/404'
import UpdatePassword from '@/views/update-password'
import pay from '@/views/pay'
import register from '@/views/register'
import center from '@/views/center'
	import news from '@/views/modules/news/list'
	import yuqifakuan from '@/views/modules/yuqifakuan/list'
	import yusanzujie from '@/views/modules/yusanzujie/list'
	import baosunfankui from '@/views/modules/baosunfankui/list'
	import sensitivewords from '@/views/modules/sensitivewords/list'
	import syslog from '@/views/modules/syslog/list'
	import storeup from '@/views/modules/storeup/list'
	import discusssanzhuangxinxi from '@/views/modules/discusssanzhuangxinxi/list'
	import yuqitixing from '@/views/modules/yuqitixing/list'
	import yusanguihai from '@/views/modules/yusanguihai/list'
	import chathelper from '@/views/modules/chathelper/list'
	import yonghu from '@/views/modules/yonghu/list'
	import chat from '@/views/modules/chat/list'
	import messages from '@/views/modules/messages/list'
	import config from '@/views/modules/config/list'
	import sanzhuangxinxi from '@/views/modules/sanzhuangxinxi/list'
	import newstype from '@/views/modules/newstype/list'


//2.配置路由   注意：名字
export const routes = [{
	path: '/',
	name: '系统首页',
	component: Index,
	children: [{
		// 这里不设置值，是把main作为默认页面
		path: '/',
		name: '系统首页',
		component: Home,
		meta: {icon:'', title:'center', affix: true}
	}, {
		path: '/updatePassword',
		name: '修改密码',
		component: UpdatePassword,
		meta: {icon:'', title:'updatePassword'}
	}, {
		path: '/pay',
		name: '支付',
		component: pay,
		meta: {icon:'', title:'pay'}
	}, {
		path: '/center',
		name: '个人信息',
		component: center,
		meta: {icon:'', title:'center'}
	}
	,{
		path: '/news',
		name: '通知公告',
		component: news
	}
	,{
		path: '/yuqifakuan',
		name: '逾期罚款',
		component: yuqifakuan
	}
	,{
		path: '/yusanzujie',
		name: '雨伞租借',
		component: yusanzujie
	}
	,{
		path: '/baosunfankui',
		name: '报损反馈',
		component: baosunfankui
	}
	,{
		path: '/sensitivewords',
		name: '敏感词',
		component: sensitivewords
	}
	,{
		path: '/syslog',
		name: '系统日志',
		component: syslog
	}
	,{
		path: '/storeup',
		name: '我的收藏',
		component: storeup
	}
	,{
		path: '/discusssanzhuangxinxi',
		name: '伞桩信息评论',
		component: discusssanzhuangxinxi
	}
	,{
		path: '/yuqitixing',
		name: '逾期提醒',
		component: yuqitixing
	}
	,{
		path: '/yusanguihai',
		name: '雨伞归还',
		component: yusanguihai
	}
	,{
		path: '/chathelper',
		name: '智能助手',
		component: chathelper
	}
	,{
		path: '/yonghu',
		name: '用户',
		component: yonghu
	}
	,{
		path: '/chat',
		name: '在线客服',
		component: chat
	}
	,{
		path: '/messages',
		name: '留言反馈',
		component: messages
	}
	,{
		path: '/config',
		name: '轮播图管理',
		component: config
	}
	,{
		path: '/sanzhuangxinxi',
		name: '伞桩信息',
		component: sanzhuangxinxi
	}
	,{
		path: '/newstype',
		name: '通知公告分类',
		component: newstype
	}
	]
	},
	{
		path: '/login',
		name: 'login',
		component: Login,
		meta: {icon:'', title:'login'}
	},
	{
		path: '/register',
		name: 'register',
		component: register,
		meta: {icon:'', title:'register'}
	},
	{
		path: '*',
		component: NotFound
	}
]
//3.实例化VueRouter  注意：名字
const router = new VueRouter({
	mode: 'hash',
	/*hash模式改为history*/
	routes // （缩写）相当于 routes: routes
})
const originalPush = VueRouter.prototype.push
//修改原型对象中的push方法
VueRouter.prototype.push = function push(location) {
	return originalPush.call(this, location).catch(err => err)
}
export default router;
