import Vue from 'vue';
import Router from 'vue-router';

import Overview from '@/views/Overview.vue';
import OverMillion from '@/views/OverMillion.vue';
import StatusDetail from '@/views/StatusDetail.vue';
import ItemDetail from '@/views/ItemDetail.vue';

Vue.use(Router);

export default new Router({
  routes: [
    {
      path: '/',
      name: 'Overview',
      component: Overview
    },
    {
      path: '/over-million',
      name: 'OverMillion',
      component: OverMillion
    },
    {
      path: '/status',
      name: 'StatusDetail',
      component: StatusDetail
    },
    {
      path: '/items',
      name: 'ItemDetail',
      component: ItemDetail
    }
  ]
});
