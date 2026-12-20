package com.pantanal.server.content.scan.updater;

import am.b1;
import android.app.Application;
import androidx.window.embedding.x1;
import com.oplus.advice.business.breenocall.statistics.j;
import com.oplus.advice.business.breenocall.support.p;
import com.oplus.advice.business.card.music.plugin.service.source.wymusic.l;
import com.oplus.ums.business.courseschedule.wakeup.helper.i;
import com.oplus.ums.business.courseschedule.wakeup.helper.k;
import com.pantanal.server.common.utils.d0;
import com.pantanal.server.common.utils.i0;
import com.pantanal.server.common.utils.n;
import com.pantanal.server.common.utils.q;
import com.pantanal.server.common.utils.u;
import com.pantanal.server.content.scan.Scanner;
import com.pantanal.server.lifemanager.State;
import com.pantanal.server.repository.db.local_respository_db.entity.ServiceInfo;
import com.pantanal.server.repository.db.local_respository_db.entity.ServiceSwitchGroup;
import com.pantanal.server.repository.entry.FluidCloudEntity;
import com.pantanal.server.repository.support.e;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.collections.s;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.f;
import kotlinx.coroutines.i1;
import kotlinx.coroutines.v0;
import xu.r;
import xu.w;
import zs.d;

/* JADX INFO: loaded from: classes.dex */
public final class ServiceInfoUpdater implements com.pantanal.server.common.cloudconfig.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ServiceInfoUpdater f34094a = new ServiceInfoUpdater();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d f34095b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final d f34096c;

    static {
        int i8 = 6;
        f34095b = kotlin.a.c(new com.oplus.pantanal.ums.cardservice.common.commonlegacy.utils.log.a(i8));
        f34096c = kotlin.a.c(new i(i8));
    }

    public static final boolean c() {
        i0.l("ServiceInfoUpdater", "checkAssertUpdate");
        Intrinsics.checkNotNullParameter("serviceId/service_info_config_v2.json", "fileName");
        i0.l("ServiceInfoParser", "parse, fileName=serviceId/service_info_config_v2.json");
        ServiceInfoBean serviceInfoBean = null;
        try {
            Application application = ql.a.f48252g.b().f48255b;
            if (application != null) {
                InputStream inputStreamOpen = application.getAssets().open("serviceId/service_info_config_v2.json");
                Intrinsics.checkNotNullExpressionValue(inputStreamOpen, "open(...)");
                try {
                    ServiceInfoBean serviceInfoBeanA = b.a(inputStreamOpen);
                    kt.b.a(inputStreamOpen, null);
                    serviceInfoBean = serviceInfoBeanA;
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        kt.b.a(inputStreamOpen, th2);
                        throw th3;
                    }
                }
            }
        } catch (Throwable th4) {
            Throwable thA = Result.a(kotlin.b.a(th4));
            if (thA != null) {
                x1.a("parse catch Exception: ", thA.getMessage(), "ServiceInfoParser");
            }
        }
        if (serviceInfoBean == null) {
            return false;
        }
        e(serviceInfoBean, "local");
        return true;
    }

    public static final void d() {
        List list;
        ArrayList arrayList;
        wl.b.f51439a.b();
        List<ServiceInfo> listA = new com.pantanal.server.repository.support.d().f35025a.a();
        ArrayList arrayList2 = new ArrayList(s.o(listA, 10));
        Iterator<T> it = listA.iterator();
        while (it.hasNext()) {
            arrayList2.add(((ServiceInfo) it.next()).getServiceId());
        }
        com.pantanal.server.content.discover.discover.d.a("filterService: ", arrayList2, "ServiceInfoUpdater");
        EmptyList emptyList = EmptyList.f41023a;
        ql.a.C0527a c0527a = ql.a.f48252g;
        if (Intrinsics.areEqual(q.a(c0527a.a()), "2")) {
            ArrayList arrayList3 = new ArrayList();
            for (Object obj : listA) {
                ServiceInfo serviceInfo = (ServiceInfo) obj;
                if (serviceInfo.isFilterSystemServiceInPad() || (d0.c() >= 37 && serviceInfo.isFilterSystemServiceInPadOS16())) {
                    arrayList3.add(obj);
                }
            }
            ArrayList arrayList4 = new ArrayList(s.o(arrayList3, 10));
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                arrayList4.add(((ServiceInfo) it2.next()).getServiceId());
            }
            if (q.e(c0527a.a())) {
                ArrayList arrayList5 = new ArrayList();
                for (Object obj2 : listA) {
                    if (((ServiceInfo) obj2).isFilterUnSystemUser()) {
                        arrayList5.add(obj2);
                    }
                }
                ArrayList arrayList6 = new ArrayList(s.o(arrayList5, 10));
                Iterator it3 = arrayList5.iterator();
                while (it3.hasNext()) {
                    arrayList6.add(((ServiceInfo) it3.next()).getServiceId());
                }
                arrayList = arrayList6;
            } else {
                arrayList = arrayList4;
            }
            com.pantanal.server.content.discover.discover.d.a(" is in pad diffServiceIds: ", arrayList, "ServiceInfoUpdater");
            list = arrayList;
        } else {
            list = emptyList;
            if (q.e(c0527a.a())) {
                ArrayList arrayList7 = new ArrayList();
                for (Object obj3 : listA) {
                    if (((ServiceInfo) obj3).isFilterUnSystemUser()) {
                        arrayList7.add(obj3);
                    }
                }
                ArrayList arrayList8 = new ArrayList(s.o(arrayList7, 10));
                Iterator it4 = arrayList7.iterator();
                while (it4.hasNext()) {
                    arrayList8.add(((ServiceInfo) it4.next()).getServiceId());
                }
                com.pantanal.server.content.discover.discover.d.a(" isUnSystemUser diffServiceIds: ", arrayList8, "ServiceInfoUpdater");
                list = arrayList8;
            }
        }
        wl.c.a aVar = wl.c.f51454a;
        aVar.b();
        List<FluidCloudEntity> listC = wl.c.b().c();
        ArrayList<FluidCloudEntity> arrayList9 = new ArrayList();
        for (Object obj4 : listC) {
            if (list.contains(((FluidCloudEntity) obj4).getServiceId())) {
                arrayList9.add(obj4);
            }
        }
        i0.l("ServiceInfoUpdater", "deleteService: " + arrayList9);
        for (FluidCloudEntity fluidCloudEntity : arrayList9) {
            aVar.b();
            p.a("deleteService: result = ", wl.c.b().x(fluidCloudEntity.getServiceId()), "ServiceInfoUpdater");
        }
    }

    public static void e(ServiceInfoBean serviceInfoBean, String source) {
        ql.a aVarB;
        ql.a.C0527a c0527a = ql.a.f48252g;
        Intrinsics.checkNotNullParameter(source, "source");
        if (serviceInfoBean == null) {
            i0.i("ServiceInfoUpdater", "checkServiceInfoUpdate, serviceInfoList is null");
            return;
        }
        f().writeLock().lock();
        try {
            try {
                String strF = nk.c.f("service_info_version_v2", "0");
                String version = serviceInfoBean.getVersion();
                String strConcat = "action=check_".concat(source);
                Integer numG = r.g(version);
                int iIntValue = numG != null ? numG.intValue() : 0;
                Intrinsics.checkNotNullParameter(strF, "<this>");
                Integer numH = r.h(strF);
                if (iIntValue <= (numH != null ? numH.intValue() : 0) && (!g().f35025a.a().isEmpty())) {
                    i0.l("ServiceInfoUpdater", com.pantanal.server.common.cloudconfig.b.a("ServiceInfoUpdater", strConcat + " version=" + version + " curVersion=" + strF + " result=no_need_update"));
                    k(g().f35025a.a());
                    c0527a.b().a(State.STATE_INITIALIZED);
                    c0527a.b().f48258e = true;
                    f().writeLock().unlock();
                    return;
                }
                i0.l("ServiceInfoUpdater", com.pantanal.server.common.cloudconfig.b.a("ServiceInfoUpdater", strConcat + " version=" + version + " curVersion=" + strF + " will_update=true"));
                List<ServiceInfo> dataSets = serviceInfoBean.getDataSets();
                if (dataSets == null) {
                    i0.r("ServiceInfoUpdater", com.pantanal.server.common.cloudconfig.b.a("ServiceInfoUpdater", "action=skip reason=dataSets_null"));
                    c0527a.b().a(State.STATE_INITIALIZED);
                    c0527a.b().f48258e = true;
                    f().writeLock().unlock();
                    return;
                }
                LinkedHashSet linkedHashSetL = l(dataSets);
                m(dataSets);
                k(dataSets);
                n(serviceInfoBean.getSwitchGroups());
                if (!linkedHashSetL.isEmpty()) {
                    Scanner.f34028a.k(linkedHashSetL, true);
                }
                o(version);
                h(dataSets);
                c0527a.b().a(State.STATE_INITIALIZED);
                aVarB = c0527a.b();
                aVarB.f48258e = true;
                f().writeLock().unlock();
            } catch (Exception e8) {
                i0.i("ServiceInfoUpdater", "checkServiceInfoUpdate, " + e8.getMessage());
                c0527a.b().a(State.STATE_INITIALIZED);
                aVarB = c0527a.b();
            }
        } catch (Throwable th2) {
            c0527a.b().a(State.STATE_INITIALIZED);
            c0527a.b().f48258e = true;
            f().writeLock().unlock();
            throw th2;
        }
    }

    public static ReentrantReadWriteLock f() {
        return (ReentrantReadWriteLock) f34096c.getValue();
    }

    public static com.pantanal.server.repository.support.d g() {
        return (com.pantanal.server.repository.support.d) f34095b.getValue();
    }

    public static void h(List list) {
        if (d0.f()) {
            i0.b("ServiceInfoUpdater", new l(7));
            return;
        }
        i1 i1Var = i1.f43747a;
        d dVar = ok.d.f46573a;
        v0 v0Var = v0.f43867a;
        f.b(i1Var, ok.d.b(), null, new ServiceInfoUpdater$handleFluid$2(list, null), 2);
    }

    public static void i(j onFinish) {
        Intrinsics.checkNotNullParameter(onFinish, "onFinish");
        i0.l("ServiceInfoUpdater", "loadAssetsConfig");
        d dVar = ok.d.f46573a;
        v0 v0Var = v0.f43867a;
        f.b(kotlinx.coroutines.i0.a(ok.d.b()), null, null, new ServiceInfoUpdater$loadAssetsConfig$1(onFinish, null), 3);
    }

    public static ArrayList j(List serviceInfoList) {
        Intrinsics.checkNotNullParameter(serviceInfoList, "serviceInfoList");
        ArrayList<ServiceInfo> arrayList = new ArrayList();
        Iterator it = serviceInfoList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            String packageNameList = ((ServiceInfo) next).getPackageNameList();
            if (!(packageNameList == null || w.H(packageNameList))) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (ServiceInfo serviceInfo : arrayList) {
            if (serviceInfo.getPackageNameList() != null) {
                com.heytap.msp.push.service.d.b("resetPkgName id:", serviceInfo.getServiceId(), " packageNameList:", serviceInfo.getPackageNameList(), "ServiceInfoUpdater");
                ql.a.C0527a c0527a = ql.a.f48252g;
                if (!n.d(c0527a.a(), serviceInfo.getPackageName())) {
                    String packageNameList2 = serviceInfo.getPackageNameList();
                    List<String> listV = packageNameList2 != null ? w.V(packageNameList2, new String[]{";"}, 0, 6) : null;
                    List list = listV;
                    if (list != null && !list.isEmpty()) {
                        i0.l("ServiceInfoUpdater", "resetPkgName id:" + serviceInfo.getServiceId() + " pkgList:" + listV);
                        for (String str : listV) {
                            if (n.d(c0527a.a(), str)) {
                                i0.l("ServiceInfoUpdater", androidx.constraintlayout.motion.widget.q.a("resetPkgName id:", serviceInfo.getServiceId(), " childPkg:", str, " install"));
                                serviceInfo.setPackageName(str);
                                arrayList2.add(serviceInfo);
                            }
                        }
                    }
                }
            }
        }
        return arrayList2;
    }

    public static void k(List list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((ServiceInfo) obj).isPrivilege()) {
                arrayList.add(obj);
            }
        }
        ArrayList privilegeList = new ArrayList(s.o(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            privilegeList.add(((ServiceInfo) it.next()).getServiceId());
        }
        Application application = nk.c.f46092a;
        Intrinsics.checkNotNullParameter(privilegeList, "o");
        String json = u.b().toJson(privilegeList);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        nk.c.j("privilege_config", json);
        Intrinsics.checkNotNullParameter(privilegeList, "privilegeList");
        wl.c.f51454a.b();
        com.pantanal.server.repository.db.service_govern_db.dao.i1 i1VarB = wl.c.b();
        List<FluidCloudEntity> listJ0 = i1VarB.j0();
        if (listJ0.isEmpty()) {
            i0.r("FluidCloudUtil", "updatePrivilegeList, fluid cloud no data");
        } else {
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            if (privilegeList.isEmpty()) {
                List<FluidCloudEntity> list2 = listJ0;
                ArrayList arrayList4 = new ArrayList(s.o(list2, 10));
                Iterator<T> it2 = list2.iterator();
                while (it2.hasNext()) {
                    arrayList4.add(((FluidCloudEntity) it2.next()).getServiceId());
                }
                arrayList2.addAll(arrayList4);
            } else {
                arrayList3.addAll(privilegeList);
                List<FluidCloudEntity> list3 = listJ0;
                ArrayList arrayList5 = new ArrayList(s.o(list3, 10));
                Iterator<T> it3 = list3.iterator();
                while (it3.hasNext()) {
                    arrayList5.add(((FluidCloudEntity) it3.next()).getServiceId());
                }
                arrayList2.addAll(a0.b0(arrayList5, a0.E0(privilegeList)));
            }
            if (!arrayList2.isEmpty()) {
                i1VarB.c0(0, arrayList2);
            }
            if (!arrayList3.isEmpty()) {
                i1VarB.c0(1, arrayList3);
                i1VarB.H(arrayList3);
            }
        }
        p.a("syncPrivilegeList size=", privilegeList.size(), "ServiceInfoUpdater");
    }

    public static LinkedHashSet l(List serviceInfoList) {
        Intrinsics.checkNotNullParameter(serviceInfoList, "serviceInfoList");
        List<ServiceInfo> oldServiceInfoList = g().f35025a.a();
        Intrinsics.checkNotNullParameter(oldServiceInfoList, "oldServiceInfoList");
        Intrinsics.checkNotNullParameter(serviceInfoList, "serviceInfoList");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ArrayList arrayListJ = j(serviceInfoList);
        if (oldServiceInfoList.isEmpty()) {
            i0.l("ServiceInfoUpdater", "getChangeApkSet, oldServiceInfoList is Empty");
            if (!arrayListJ.isEmpty()) {
                ArrayList arrayList = new ArrayList(s.o(arrayListJ, 10));
                Iterator it = arrayListJ.iterator();
                while (it.hasNext()) {
                    arrayList.add(((ServiceInfo) it.next()).getPackageName());
                }
                linkedHashSet.addAll(arrayList);
            }
        } else {
            for (ServiceInfo serviceInfo : oldServiceInfoList) {
                if (!serviceInfoList.contains(serviceInfo)) {
                    linkedHashSet.add(serviceInfo.getPackageName());
                }
            }
            Iterator it2 = serviceInfoList.iterator();
            while (it2.hasNext()) {
                ServiceInfo serviceInfo2 = (ServiceInfo) it2.next();
                if (!oldServiceInfoList.contains(serviceInfo2)) {
                    linkedHashSet.add(serviceInfo2.getPackageName());
                }
            }
        }
        i0.l("ServiceInfoUpdater", "updateChangedApk, changedApkSet=" + linkedHashSet);
        return linkedHashSet;
    }

    public static void m(List serviceInfoList) {
        Intrinsics.checkNotNullParameter(serviceInfoList, "serviceInfo");
        List listB0 = a0.b0(g().f35025a.a(), a0.E0(serviceInfoList));
        ArrayList arrayList = new ArrayList(s.o(listB0, 10));
        Iterator it = listB0.iterator();
        while (it.hasNext()) {
            arrayList.add(((ServiceInfo) it.next()).getServiceId());
        }
        i0.l("ServiceInfoUpdater", "needDeleteList, ids  " + arrayList);
        com.pantanal.server.repository.support.d dVarG = g();
        ArrayList serviceIds = new ArrayList(s.o(listB0, 10));
        Iterator it2 = listB0.iterator();
        while (it2.hasNext()) {
            serviceIds.add(((ServiceInfo) it2.next()).getServiceId());
        }
        dVarG.getClass();
        Intrinsics.checkNotNullParameter(serviceIds, "serviceIds");
        dVarG.f35025a.e(serviceIds);
        com.pantanal.server.repository.support.d dVarG2 = g();
        dVarG2.getClass();
        Intrinsics.checkNotNullParameter(serviceInfoList, "serviceInfoList");
        dVarG2.f35025a.b(serviceInfoList);
        int i8 = 2;
        if (d0.f()) {
            i0.b("ServiceInfoUpdater", new k(i8));
            return;
        }
        i1 i1Var = i1.f43747a;
        d dVar = ok.d.f46573a;
        v0 v0Var = v0.f43867a;
        f.b(i1Var, ok.d.b(), null, new ServiceInfoUpdater$updateServiceInfoStorage$4(2, null), 2);
    }

    public static void n(List list) {
        if (list == null) {
            list = EmptyList.f41023a;
        }
        List<ServiceSwitchGroupBean> list2 = list;
        ArrayList groups = new ArrayList(s.o(list2, 10));
        for (ServiceSwitchGroupBean serviceSwitchGroupBean : list2) {
            String groupId = serviceSwitchGroupBean.getGroupId();
            List<String> o10 = serviceSwitchGroupBean.getMemberServiceIds();
            Intrinsics.checkNotNullParameter(o10, "o");
            String json = u.b().toJson(o10);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            String decisionFilterMode = serviceSwitchGroupBean.getDecisionFilterMode();
            String str = ServiceSwitchGroup.CREATE_TIME;
            if (!Intrinsics.areEqual(decisionFilterMode, ServiceSwitchGroup.CREATE_TIME)) {
                str = "priority";
            }
            groups.add(new ServiceSwitchGroup(groupId, json, str));
        }
        d dVar = e.f35026a;
        Intrinsics.checkNotNullParameter(groups, "groups");
        d dVar2 = e.f35026a;
        ((b1) dVar2.getValue()).d();
        ((b1) dVar2.getValue()).e(groups);
        e.c(groups);
    }

    public static void o(String str) {
        i0.l("ServiceInfoUpdater", com.pantanal.server.common.cloudconfig.b.a("ServiceInfoUpdater", "action=version_written version=" + str + " success=" + nk.c.k("service_info_version_v2", str)));
    }

    @Override // com.pantanal.server.common.cloudconfig.c
    public final String getFileName() {
        i0.l("ServiceInfoUpdater", "checkFileName use service_info_config_14_new_v2");
        return "service_info_config_14_new_v2";
    }

    @Override // com.pantanal.server.common.cloudconfig.a
    public final void onFileUpdated(File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        i0.l("ServiceInfoUpdater", "checkCloudUpdate,file:" + file.getName());
        Intrinsics.checkNotNullParameter(file, "file");
        i0.l("ServiceInfoParser", "parse, file=" + file);
        ServiceInfoBean serviceInfoBean = null;
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                ServiceInfoBean serviceInfoBeanA = b.a(fileInputStream);
                kt.b.a(fileInputStream, null);
                serviceInfoBean = serviceInfoBeanA;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    kt.b.a(fileInputStream, th2);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            Throwable thA = Result.a(kotlin.b.a(th4));
            if (thA != null) {
                x1.a("parse catch Exception: ", thA.getMessage(), "ServiceInfoParser");
            }
        }
        e(serviceInfoBean, "cloud");
    }

    @Override // com.pantanal.server.common.cloudconfig.a
    public final void onUpdateError(Throwable th2) {
        com.pantanal.server.common.cloudconfig.a.C0343a.c(th2);
    }
}
