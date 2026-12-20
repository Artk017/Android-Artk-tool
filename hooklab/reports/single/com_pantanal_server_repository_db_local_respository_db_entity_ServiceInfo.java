package com.pantanal.server.repository.db.local_respository_db.entity;

import androidx.appcompat.app.n;
import androidx.appcompat.app.o;
import androidx.window.embedding.u1;
import bm.h;
import com.oplus.advice.business.activation.listening.d;
import com.oplus.advice.business.breenocall.coordinator.e;
import com.oplus.nearx.track.internal.log.a;
import com.pantanal.server.common.utils.i0;
import com.pantanal.server.content.servicecore.provider.CloudSettingProvider;
import com.pantanal.server.decision.result.y;
import com.pantanal.server.repository.db.local_respository_db.entity.ServiceInfo;
import h0.g;
import h4.i;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import xu.s;
import xu.w;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b;\b\u0087\b\u0018\u00002\u00020\u0001B\u009b\u0001\u0012\u0006\u0010\u001c\u001a\u00020\u0006\u0012\u0006\u0010\u001d\u001a\u00020\u0006\u0012\u0006\u0010\u001e\u001a\u00020\r\u0012\u0006\u0010\u001f\u001a\u00020\r\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010%\u001a\u00020\r\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010(\u001a\u00020\u0002¢\u0006\u0004\bF\u0010GJ\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0004\u001a\u00020\u0002J\u0006\u0010\u0005\u001a\u00020\u0002J\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006J\t\u0010\u000b\u001a\u00020\u0006HÆ\u0003J\t\u0010\f\u001a\u00020\u0006HÆ\u0003J\t\u0010\u000e\u001a\u00020\rHÆ\u0003J\t\u0010\u000f\u001a\u00020\rHÆ\u0003J\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0013J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010\u0017\u001a\u00020\rHÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0002HÆ\u0003J¬\u0001\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u001c\u001a\u00020\u00062\b\b\u0002\u0010\u001d\u001a\u00020\u00062\b\b\u0002\u0010\u001e\u001a\u00020\r2\b\b\u0002\u0010\u001f\u001a\u00020\r2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010%\u001a\u00020\r2\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010(\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b)\u0010*J\t\u0010+\u001a\u00020\u0006HÖ\u0001J\t\u0010,\u001a\u00020\rHÖ\u0001J\u0013\u0010.\u001a\u00020\u00022\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u001a\u0010\u001c\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010/\u001a\u0004\b0\u00101R\"\u0010\u001d\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010/\u001a\u0004\b2\u00101\"\u0004\b3\u00104R\u001a\u0010\u001e\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u00105\u001a\u0004\b6\u00107R\u001a\u0010\u001f\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u00105\u001a\u0004\b8\u00107R\u001c\u0010 \u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b \u00109\u001a\u0004\b:\u0010\u0011R\u001c\u0010!\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b!\u0010;\u001a\u0004\b<\u0010\u0013R\u001c\u0010\"\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\"\u0010;\u001a\u0004\b=\u0010\u0013R\u001c\u0010#\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b#\u0010/\u001a\u0004\b>\u00101R\u001c\u0010$\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b$\u0010/\u001a\u0004\b?\u00101R\u001a\u0010%\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b%\u00105\u001a\u0004\b@\u00107R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010/\u001a\u0004\bA\u00101R\u001c\u0010&\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b&\u0010/\u001a\u0004\bB\u00101R\u001c\u0010'\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b'\u0010/\u001a\u0004\bC\u00101R\u001a\u0010(\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b(\u0010D\u001a\u0004\b(\u0010E¨\u0006H"}, d2 = {"Lcom/pantanal/server/repository/db/local_respository_db/entity/ServiceInfo;", "", "", "isFilterSystemServiceInPad", "isFilterUnSystemUser", "isFilterSystemServiceInPadOS16", "", "supportFeatureControl", "", "Lbm/h;", "featureBeanParser", "component1", "component2", "", "component3", "component4", "component5", "()Ljava/lang/Boolean;", "component6", "()Ljava/lang/Integer;", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "serviceId", "packageName", "serviceCategory", "channelType", "supportActiveUpdate", "minActiveUpdateInterval", CloudSettingProvider.KEY_SUPPORT_TYPE, "subDomain", CloudSettingProvider.KEY_BRAND_CODE, "unPlatform", "packageNameList", "switchGroupId", "isPrivilege", "copy", "(Ljava/lang/String;Ljava/lang/String;IILjava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Lcom/pantanal/server/repository/db/local_respository_db/entity/ServiceInfo;", "toString", "hashCode", "other", "equals", "Ljava/lang/String;", "getServiceId", "()Ljava/lang/String;", "getPackageName", "setPackageName", "(Ljava/lang/String;)V", "I", "getServiceCategory", "()I", "getChannelType", "Ljava/lang/Boolean;", "getSupportActiveUpdate", "Ljava/lang/Integer;", "getMinActiveUpdateInterval", "getSupportType", "getSubDomain", "getBrandCode", "getUnPlatform", "getSupportFeatureControl", "getPackageNameList", "getSwitchGroupId", "Z", "()Z", "<init>", "(Ljava/lang/String;Ljava/lang/String;IILjava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "repository_ballFullDomesticAallRelease"}, k = 1, mv = {2, 0, 0})
public final /* data */ class ServiceInfo {
    private final String brandCode;
    private final int channelType;
    private final boolean isPrivilege;
    private final Integer minActiveUpdateInterval;
    private String packageName;
    private final String packageNameList;
    private final int serviceCategory;
    private final String serviceId;
    private final String subDomain;
    private final Boolean supportActiveUpdate;
    private final String supportFeatureControl;
    private final Integer supportType;
    private final String switchGroupId;
    private final int unPlatform;

    public ServiceInfo(String serviceId, String packageName, int i8, int i10, Boolean bool, Integer num, Integer num2, String str, String str2, int i11, String str3, String str4, String str5, boolean z10) {
        Intrinsics.checkNotNullParameter(serviceId, "serviceId");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        this.serviceId = serviceId;
        this.packageName = packageName;
        this.serviceCategory = i8;
        this.channelType = i10;
        this.supportActiveUpdate = bool;
        this.minActiveUpdateInterval = num;
        this.supportType = num2;
        this.subDomain = str;
        this.brandCode = str2;
        this.unPlatform = i11;
        this.supportFeatureControl = str3;
        this.packageNameList = str4;
        this.switchGroupId = str5;
        this.isPrivilege = z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String featureBeanParser$lambda$0(String str, ServiceInfo serviceInfo) {
        return g.a("support_feature_control:", str, ", id:", serviceInfo.serviceId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String featureBeanParser$lambda$4$lambda$2(String str, ServiceInfo serviceInfo) {
        return g.a("enableString:", str, ", id:", serviceInfo.serviceId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String featureBeanParser$lambda$4$lambda$3(String str, ServiceInfo serviceInfo, boolean z10, boolean z11) {
        return u1.a(n.b("metaDataKey:", str, ", id:", serviceInfo.serviceId, ", enable:"), z10, ", disable:", z11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getServiceId() {
        return this.serviceId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getUnPlatform() {
        return this.unPlatform;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getSupportFeatureControl() {
        return this.supportFeatureControl;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getPackageNameList() {
        return this.packageNameList;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getSwitchGroupId() {
        return this.switchGroupId;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final boolean getIsPrivilege() {
        return this.isPrivilege;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPackageName() {
        return this.packageName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getServiceCategory() {
        return this.serviceCategory;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getChannelType() {
        return this.channelType;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Boolean getSupportActiveUpdate() {
        return this.supportActiveUpdate;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Integer getMinActiveUpdateInterval() {
        return this.minActiveUpdateInterval;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Integer getSupportType() {
        return this.supportType;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getSubDomain() {
        return this.subDomain;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getBrandCode() {
        return this.brandCode;
    }

    public final ServiceInfo copy(String serviceId, String packageName, int serviceCategory, int channelType, Boolean supportActiveUpdate, Integer minActiveUpdateInterval, Integer supportType, String subDomain, String brandCode, int unPlatform, String supportFeatureControl, String packageNameList, String switchGroupId, boolean isPrivilege) {
        Intrinsics.checkNotNullParameter(serviceId, "serviceId");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        return new ServiceInfo(serviceId, packageName, serviceCategory, channelType, supportActiveUpdate, minActiveUpdateInterval, supportType, subDomain, brandCode, unPlatform, supportFeatureControl, packageNameList, switchGroupId, isPrivilege);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ServiceInfo)) {
            return false;
        }
        ServiceInfo serviceInfo = (ServiceInfo) other;
        return Intrinsics.areEqual(this.serviceId, serviceInfo.serviceId) && Intrinsics.areEqual(this.packageName, serviceInfo.packageName) && this.serviceCategory == serviceInfo.serviceCategory && this.channelType == serviceInfo.channelType && Intrinsics.areEqual(this.supportActiveUpdate, serviceInfo.supportActiveUpdate) && Intrinsics.areEqual(this.minActiveUpdateInterval, serviceInfo.minActiveUpdateInterval) && Intrinsics.areEqual(this.supportType, serviceInfo.supportType) && Intrinsics.areEqual(this.subDomain, serviceInfo.subDomain) && Intrinsics.areEqual(this.brandCode, serviceInfo.brandCode) && this.unPlatform == serviceInfo.unPlatform && Intrinsics.areEqual(this.supportFeatureControl, serviceInfo.supportFeatureControl) && Intrinsics.areEqual(this.packageNameList, serviceInfo.packageNameList) && Intrinsics.areEqual(this.switchGroupId, serviceInfo.switchGroupId) && this.isPrivilege == serviceInfo.isPrivilege;
    }

    public final List<h> featureBeanParser(String supportFeatureControl) {
        int i8;
        Intrinsics.checkNotNullParameter(supportFeatureControl, "supportFeatureControl");
        if (w.H(supportFeatureControl)) {
            return EmptyList.f41023a;
        }
        i0.b("featureBeanParser", new e(3, supportFeatureControl, this));
        List listV = w.V(supportFeatureControl, new String[]{";"}, 0, 6);
        ArrayList arrayList = new ArrayList();
        ArrayList<String> arrayList2 = new ArrayList();
        Iterator it = listV.iterator();
        while (true) {
            i8 = 1;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (true ^ w.H((String) next)) {
                arrayList2.add(next);
            }
        }
        for (String str : arrayList2) {
            String strE0 = w.e0(str, ",");
            i0.b("featureBeanParser", new y(i8, strE0, this));
            final boolean zN = s.n(strE0, "enable", true);
            final boolean zN2 = s.n(strE0, "disable", true);
            final String strA0 = w.a0(str, ",", str);
            i0.b("featureBeanParser", new Function0() { // from class: bm.g
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ServiceInfo.featureBeanParser$lambda$4$lambda$3(strA0, this, zN, zN2);
                }
            });
            if (zN) {
                arrayList.add(new h(strA0, true));
            } else if (zN2) {
                arrayList.add(new h(strA0, false));
            } else {
                i0.r("featureBeanParser", "enableString:" + strE0 + " error");
            }
        }
        return arrayList;
    }

    public final String getBrandCode() {
        return this.brandCode;
    }

    public final int getChannelType() {
        return this.channelType;
    }

    public final Integer getMinActiveUpdateInterval() {
        return this.minActiveUpdateInterval;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final String getPackageNameList() {
        return this.packageNameList;
    }

    public final int getServiceCategory() {
        return this.serviceCategory;
    }

    public final String getServiceId() {
        return this.serviceId;
    }

    public final String getSubDomain() {
        return this.subDomain;
    }

    public final Boolean getSupportActiveUpdate() {
        return this.supportActiveUpdate;
    }

    public final String getSupportFeatureControl() {
        return this.supportFeatureControl;
    }

    public final Integer getSupportType() {
        return this.supportType;
    }

    public final String getSwitchGroupId() {
        return this.switchGroupId;
    }

    public final int getUnPlatform() {
        return this.unPlatform;
    }

    public int hashCode() {
        int iA = i.a(this.channelType, i.a(this.serviceCategory, d.a(this.packageName, this.serviceId.hashCode() * 31, 31), 31), 31);
        Boolean bool = this.supportActiveUpdate;
        int iHashCode = (iA + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num = this.minActiveUpdateInterval;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.supportType;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.subDomain;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.brandCode;
        int iA2 = i.a(this.unPlatform, (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31, 31);
        String str3 = this.supportFeatureControl;
        int iHashCode5 = (iA2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.packageNameList;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.switchGroupId;
        return Boolean.hashCode(this.isPrivilege) + ((iHashCode6 + (str5 != null ? str5.hashCode() : 0)) * 31);
    }

    public final boolean isFilterSystemServiceInPad() {
        int i8 = this.unPlatform;
        return i8 != 0 && (i8 & 1) == 1;
    }

    public final boolean isFilterSystemServiceInPadOS16() {
        int i8 = this.unPlatform;
        return i8 != 0 && ((i8 >> 2) & 1) == 1;
    }

    public final boolean isFilterUnSystemUser() {
        int i8 = this.unPlatform;
        return i8 != 0 && ((i8 >> 1) & 1) == 1;
    }

    public final boolean isPrivilege() {
        return this.isPrivilege;
    }

    public final void setPackageName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.packageName = str;
    }

    public String toString() {
        String str = this.serviceId;
        String str2 = this.packageName;
        int i8 = this.serviceCategory;
        int i10 = this.channelType;
        Boolean bool = this.supportActiveUpdate;
        Integer num = this.minActiveUpdateInterval;
        Integer num2 = this.supportType;
        String str3 = this.subDomain;
        String str4 = this.brandCode;
        int i11 = this.unPlatform;
        String str5 = this.supportFeatureControl;
        String str6 = this.packageNameList;
        String str7 = this.switchGroupId;
        boolean z10 = this.isPrivilege;
        StringBuilder sbB = n.b("ServiceInfo(serviceId=", str, ", packageName=", str2, ", serviceCategory=");
        o.a(sbB, i8, ", channelType=", i10, ", supportActiveUpdate=");
        sbB.append(bool);
        sbB.append(", minActiveUpdateInterval=");
        sbB.append(num);
        sbB.append(", supportType=");
        com.oplus.advice.business.breenocall.trip.d.a(sbB, num2, ", subDomain=", str3, ", brandCode=");
        a.b(sbB, str4, ", unPlatform=", i11, ", supportFeatureControl=");
        t.a.a(sbB, str5, ", packageNameList=", str6, ", switchGroupId=");
        sbB.append(str7);
        sbB.append(", isPrivilege=");
        sbB.append(z10);
        sbB.append(")");
        return sbB.toString();
    }

    public /* synthetic */ ServiceInfo(String str, String str2, int i8, int i10, Boolean bool, Integer num, Integer num2, String str3, String str4, int i11, String str5, String str6, String str7, boolean z10, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, i8, i10, (i12 & 16) != 0 ? Boolean.FALSE : bool, (i12 & 32) != 0 ? -1 : num, (i12 & 64) != 0 ? null : num2, (i12 & 128) != 0 ? null : str3, (i12 & 256) != 0 ? null : str4, (i12 & 512) != 0 ? 0 : i11, (i12 & 1024) != 0 ? null : str5, (i12 & 2048) != 0 ? null : str6, (i12 & 4096) != 0 ? null : str7, (i12 & 8192) != 0 ? false : z10);
    }
}
