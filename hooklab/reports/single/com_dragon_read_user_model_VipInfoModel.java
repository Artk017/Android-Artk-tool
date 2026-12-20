package com.dragon.read.user.model;

import com.bytedance.covode.number.Covode;
import com.dragon.read.rpc.model.VipCommonSubType;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: D:\download\Artk Projects\Android Artk tool\hooklab\reports\fanqie_dex\classes26.dex */
public class VipInfoModel implements Serializable {
    public static final /* synthetic */ int a = 0;

    @SerializedName("expire_time")
    public final String expireTime;

    @SerializedName("is_ad_vip")
    public final boolean isAdVip;

    @SerializedName("is_auto_charge")
    public final boolean isAutoCharge;

    @SerializedName("is_union_vip")
    public final boolean isUnionVip;

    @SerializedName("is_vip")
    public final String isVip;

    @SerializedName("left_time")
    public final String leftTime;

    @SerializedName("sub_type")
    public VipCommonSubType subType;

    @SerializedName("union_source")
    public final int unionSource;

    static {
        Covode.recordClassIndex(682798);
    }

    public final String toString() {
        return "VipInfoModel{expireTime='" + this.expireTime + "', isVip='" + this.isVip + "', leftTime='" + this.leftTime + "', subType='" + this.subType + "'}";
    }

    public VipInfoModel(String str, String str2, String str3, boolean z, boolean z2, int i, boolean z3, VipCommonSubType vipCommonSubType) {
        this.expireTime = str;
        this.isVip = str2;
        this.leftTime = str3;
        this.isAutoCharge = z;
        this.isUnionVip = z2;
        this.unionSource = i;
        this.isAdVip = z3;
        this.subType = vipCommonSubType;
    }
}
