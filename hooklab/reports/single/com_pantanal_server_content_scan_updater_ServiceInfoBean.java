package com.pantanal.server.content.scan.updater;

import androidx.activity.l;
import com.pantanal.server.decision.result.DecisionProvider;
import com.pantanal.server.repository.db.local_respository_db.entity.ServiceInfo;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003JI\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00052\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\"\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u000f\"\u0004\b\u0011\u0010\u0012R\"\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000f\"\u0004\b\u0014\u0010\u0012¨\u0006 "}, d2 = {"Lcom/pantanal/server/content/scan/updater/ServiceInfoBean;", "", "version", "", DecisionProvider.PATH_RESULT, "", "Lcom/pantanal/server/repository/db/local_respository_db/entity/ServiceInfo;", "switchGroups", "Lcom/pantanal/server/content/scan/updater/ServiceSwitchGroupBean;", "dataSets", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getVersion", "()Ljava/lang/String;", "getServices", "()Ljava/util/List;", "getSwitchGroups", "setSwitchGroups", "(Ljava/util/List;)V", "getDataSets", "setDataSets", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "servicescan_ballFullDomesticAallRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ServiceInfoBean {
    private List<ServiceInfo> dataSets;
    private final List<ServiceInfo> services;
    private List<ServiceSwitchGroupBean> switchGroups;
    private final String version;

    public ServiceInfoBean(String version, List<ServiceInfo> list, List<ServiceSwitchGroupBean> list2, List<ServiceInfo> list3) {
        Intrinsics.checkNotNullParameter(version, "version");
        this.version = version;
        this.services = list;
        this.switchGroups = list2;
        this.dataSets = list3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ServiceInfoBean copy$default(ServiceInfoBean serviceInfoBean, String str, List list, List list2, List list3, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            str = serviceInfoBean.version;
        }
        if ((i8 & 2) != 0) {
            list = serviceInfoBean.services;
        }
        if ((i8 & 4) != 0) {
            list2 = serviceInfoBean.switchGroups;
        }
        if ((i8 & 8) != 0) {
            list3 = serviceInfoBean.dataSets;
        }
        return serviceInfoBean.copy(str, list, list2, list3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    public final List<ServiceInfo> component2() {
        return this.services;
    }

    public final List<ServiceSwitchGroupBean> component3() {
        return this.switchGroups;
    }

    public final List<ServiceInfo> component4() {
        return this.dataSets;
    }

    public final ServiceInfoBean copy(String version, List<ServiceInfo> services, List<ServiceSwitchGroupBean> switchGroups, List<ServiceInfo> dataSets) {
        Intrinsics.checkNotNullParameter(version, "version");
        return new ServiceInfoBean(version, services, switchGroups, dataSets);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ServiceInfoBean)) {
            return false;
        }
        ServiceInfoBean serviceInfoBean = (ServiceInfoBean) other;
        return Intrinsics.areEqual(this.version, serviceInfoBean.version) && Intrinsics.areEqual(this.services, serviceInfoBean.services) && Intrinsics.areEqual(this.switchGroups, serviceInfoBean.switchGroups) && Intrinsics.areEqual(this.dataSets, serviceInfoBean.dataSets);
    }

    public final List<ServiceInfo> getDataSets() {
        return this.dataSets;
    }

    public final List<ServiceInfo> getServices() {
        return this.services;
    }

    public final List<ServiceSwitchGroupBean> getSwitchGroups() {
        return this.switchGroups;
    }

    public final String getVersion() {
        return this.version;
    }

    public int hashCode() {
        int iHashCode = this.version.hashCode() * 31;
        List<ServiceInfo> list = this.services;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<ServiceSwitchGroupBean> list2 = this.switchGroups;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<ServiceInfo> list3 = this.dataSets;
        return iHashCode3 + (list3 != null ? list3.hashCode() : 0);
    }

    public final void setDataSets(List<ServiceInfo> list) {
        this.dataSets = list;
    }

    public final void setSwitchGroups(List<ServiceSwitchGroupBean> list) {
        this.switchGroups = list;
    }

    public String toString() {
        String str = this.version;
        List<ServiceInfo> list = this.services;
        List<ServiceSwitchGroupBean> list2 = this.switchGroups;
        List<ServiceInfo> list3 = this.dataSets;
        StringBuilder sbB = l.b("ServiceInfoBean(version=", str, ", services=", list, ", switchGroups=");
        sbB.append(list2);
        sbB.append(", dataSets=");
        sbB.append(list3);
        sbB.append(")");
        return sbB.toString();
    }

    public /* synthetic */ ServiceInfoBean(String str, List list, List list2, List list3, int i8, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i8 & 2) != 0 ? null : list, (i8 & 4) != 0 ? null : list2, (i8 & 8) != 0 ? null : list3);
    }
}
