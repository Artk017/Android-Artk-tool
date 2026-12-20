package com.oplus.pantanal.seedling.bean;

import _COROUTINE.CoroutineDebuggingKt$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import com.oplus.pantanal.seedling.convertor.ConvertorFactory;
import com.oplus.pantanal.seedling.convertor.WidgetCodeToSeedlingCardConvertor;
import com.oplus.pantanal.seedling.util.ExtsKt;
import com.oplus.pantanal.seedling.util.UtilsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* JADX INFO: compiled from: go/retraceme ac85d5f01262ee281400f29579dd7f85ac886d644225340b0a4f3cb558028215 */
/* JADX INFO: loaded from: classes3.dex */
public final class SeedlingCard {
    public static final Companion Companion = new Companion(null);
    private static final String FLAG_SK = "_sk=";
    private final int cardId;
    private final int cardIndex;
    private String cardUniqueKey;
    private String clientName;
    private JSONObject extraData;
    private final SeedlingHostEnum host;
    private final int hostId;
    private final String pageId;
    private final String serviceId;
    private String serviceInstanceId;
    private final SeedlingCardSizeEnum size;
    private final SeedlingSubscribeTypeEnum subscribeType;
    private String updateRandomKey;
    private final long upkVersionCode;
    private final String widgetCode;

    public SeedlingCard(String str, int i, int i2, int i3, SeedlingHostEnum seedlingHostEnum, SeedlingSubscribeTypeEnum seedlingSubscribeTypeEnum, SeedlingCardSizeEnum seedlingCardSizeEnum, String str2, long j, String str3) {
        this.serviceId = str;
        this.cardId = i;
        this.cardIndex = i2;
        this.hostId = i3;
        this.host = seedlingHostEnum;
        this.subscribeType = seedlingSubscribeTypeEnum;
        this.size = seedlingCardSizeEnum;
        this.pageId = str2;
        this.upkVersionCode = j;
        this.serviceInstanceId = str3;
        this.clientName = "";
        this.widgetCode = ExtsKt.formatSeedlingCard(Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3));
        this.extraData = new JSONObject();
        this.cardUniqueKey = "";
        this.updateRandomKey = "";
    }

    public static final SeedlingCard build(String str) {
        return Companion.build(str);
    }

    public static /* synthetic */ SeedlingCard copy$default(SeedlingCard seedlingCard, String str, int i, int i2, int i3, SeedlingHostEnum seedlingHostEnum, SeedlingSubscribeTypeEnum seedlingSubscribeTypeEnum, SeedlingCardSizeEnum seedlingCardSizeEnum, String str2, long j, String str3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = seedlingCard.serviceId;
        }
        if ((i4 & 2) != 0) {
            i = seedlingCard.cardId;
        }
        if ((i4 & 4) != 0) {
            i2 = seedlingCard.cardIndex;
        }
        if ((i4 & 8) != 0) {
            i3 = seedlingCard.hostId;
        }
        if ((i4 & 16) != 0) {
            seedlingHostEnum = seedlingCard.host;
        }
        if ((i4 & 32) != 0) {
            seedlingSubscribeTypeEnum = seedlingCard.subscribeType;
        }
        if ((i4 & 64) != 0) {
            seedlingCardSizeEnum = seedlingCard.size;
        }
        if ((i4 & 128) != 0) {
            str2 = seedlingCard.pageId;
        }
        if ((i4 & 256) != 0) {
            j = seedlingCard.upkVersionCode;
        }
        if ((i4 & 512) != 0) {
            str3 = seedlingCard.serviceInstanceId;
        }
        String str4 = str3;
        long j2 = j;
        SeedlingCardSizeEnum seedlingCardSizeEnum2 = seedlingCardSizeEnum;
        String str5 = str2;
        SeedlingHostEnum seedlingHostEnum2 = seedlingHostEnum;
        SeedlingSubscribeTypeEnum seedlingSubscribeTypeEnum2 = seedlingSubscribeTypeEnum;
        return seedlingCard.copy(str, i, i2, i3, seedlingHostEnum2, seedlingSubscribeTypeEnum2, seedlingCardSizeEnum2, str5, j2, str4);
    }

    public static /* synthetic */ String getCardUniqueKey$seedling_support_manualRelease$default(SeedlingCard seedlingCard, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return seedlingCard.getCardUniqueKey$seedling_support_manualRelease(z);
    }

    public static /* synthetic */ String getPrintKey$seedling_support_manualRelease$default(SeedlingCard seedlingCard, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return seedlingCard.getPrintKey$seedling_support_manualRelease(z);
    }

    public static /* synthetic */ SeedlingCard update$default(SeedlingCard seedlingCard, SeedlingHostEnum seedlingHostEnum, String str, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            seedlingHostEnum = seedlingCard.host;
        }
        if ((i & 2) != 0) {
            str = seedlingCard.pageId;
        }
        if ((i & 4) != 0) {
            j = seedlingCard.upkVersionCode;
        }
        return seedlingCard.update(seedlingHostEnum, str, j);
    }

    public final String component1() {
        return this.serviceId;
    }

    public final String component10() {
        return this.serviceInstanceId;
    }

    public final int component2() {
        return this.cardId;
    }

    public final int component3() {
        return this.cardIndex;
    }

    public final int component4$seedling_support_manualRelease() {
        return this.hostId;
    }

    public final SeedlingHostEnum component5() {
        return this.host;
    }

    public final SeedlingSubscribeTypeEnum component6() {
        return this.subscribeType;
    }

    public final SeedlingCardSizeEnum component7() {
        return this.size;
    }

    public final String component8() {
        return this.pageId;
    }

    public final long component9() {
        return this.upkVersionCode;
    }

    public final SeedlingCard copy(String str, int i, int i2, int i3, SeedlingHostEnum seedlingHostEnum, SeedlingSubscribeTypeEnum seedlingSubscribeTypeEnum, SeedlingCardSizeEnum seedlingCardSizeEnum, String str2, long j, String str3) {
        return new SeedlingCard(str, i, i2, i3, seedlingHostEnum, seedlingSubscribeTypeEnum, seedlingCardSizeEnum, str2, j, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!SeedlingCard.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        SeedlingCard seedlingCard = (SeedlingCard) obj;
        return Intrinsics.areEqual(this.serviceId, seedlingCard.serviceId) && this.cardId == seedlingCard.cardId && this.cardIndex == seedlingCard.cardIndex && this.hostId == seedlingCard.hostId && this.host == seedlingCard.host && Intrinsics.areEqual(this.serviceInstanceId, seedlingCard.serviceInstanceId);
    }

    public final int getCardId() {
        return this.cardId;
    }

    public final int getCardIndex() {
        return this.cardIndex;
    }

    public final String getCardUniqueKey$seedling_support_manualRelease(boolean z) {
        if (this.cardUniqueKey.length() != 0) {
            String str = this.cardUniqueKey;
            if (z) {
                return str;
            }
            int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str, FLAG_SK, 0, false, 6);
            String str2 = this.cardUniqueKey;
            return iIndexOf$default != -1 ? CoroutineDebuggingKt$$ExternalSyntheticOutline0.m(str2.substring(0, iIndexOf$default), FLAG_SK, this.updateRandomKey) : CoroutineDebuggingKt$$ExternalSyntheticOutline0.m(str2, FLAG_SK, this.updateRandomKey);
        }
        return (this.cardId + WidgetCodeToSeedlingCardConvertor.CARD_SPLIT + this.cardIndex + WidgetCodeToSeedlingCardConvertor.CARD_SPLIT + this.hostId) + "_sid=" + this.serviceId + "_rk=_sk=" + this.updateRandomKey;
    }

    public final String getClientName$seedling_support_manualRelease() {
        return this.clientName;
    }

    public final JSONObject getExtraData() {
        return this.extraData;
    }

    public final SeedlingHostEnum getHost() {
        return this.host;
    }

    public final int getHostId$seedling_support_manualRelease() {
        return this.hostId;
    }

    public final String getPageId() {
        return this.pageId;
    }

    public final String getPrintKey$seedling_support_manualRelease(boolean z) {
        return Bundler$$ExternalSyntheticOutline0.m("[", getCardUniqueKey$seedling_support_manualRelease(z), "]");
    }

    public final String getSeedlingCardId() {
        return (String) ConvertorFactory.INSTANCE.get(WidgetCodeToSeedlingCardConvertor.class).from(this);
    }

    public final String getServiceId() {
        return this.serviceId;
    }

    public final String getServiceInstanceId() {
        return this.serviceInstanceId;
    }

    public final SeedlingCardSizeEnum getSize() {
        return this.size;
    }

    public final SeedlingSubscribeTypeEnum getSubscribeType() {
        return this.subscribeType;
    }

    public final String getUpdateRandomKey$seedling_support_manualRelease() {
        return this.updateRandomKey;
    }

    public final long getUpkVersionCode() {
        return this.upkVersionCode;
    }

    public final String getWidgetCode() {
        return this.widgetCode;
    }

    public int hashCode() {
        return this.serviceInstanceId.hashCode() + ((this.host.hashCode() + (((((((this.serviceId.hashCode() * 31) + this.cardId) * 31) + this.cardIndex) * 31) + this.hostId) * 31)) * 31);
    }

    public final void initRandomKey$seedling_support_manualRelease() {
        this.updateRandomKey = UtilsKt.generateShortUUID();
    }

    public final void setCardUniqueKey$seedling_support_manualRelease(String str) {
        this.cardUniqueKey = str;
    }

    public final void setClientName$seedling_support_manualRelease(String str) {
        this.clientName = str;
    }

    public final void setExtraData(JSONObject jSONObject) {
        this.extraData = jSONObject;
    }

    public final void setServiceInstanceId(String str) {
        this.serviceInstanceId = str;
    }

    public final void setUpdateRandomKey$seedling_support_manualRelease(String str) {
        this.updateRandomKey = str;
    }

    public String toString() {
        String str = this.serviceId;
        int i = this.cardId;
        int i2 = this.cardIndex;
        int i3 = this.hostId;
        SeedlingHostEnum seedlingHostEnum = this.host;
        SeedlingSubscribeTypeEnum seedlingSubscribeTypeEnum = this.subscribeType;
        SeedlingCardSizeEnum seedlingCardSizeEnum = this.size;
        String str2 = this.pageId;
        long j = this.upkVersionCode;
        String str3 = this.serviceInstanceId;
        StringBuilder sbM4621m = ConstraintSet$$ExternalSyntheticOutline0.m4621m(i, "SeedlingCard(serviceId=", str, ", cardId=", ", cardIndex=");
        RectList$$ExternalSyntheticOutline0.m(i2, i3, ", hostId=", ", host=", sbM4621m);
        sbM4621m.append(seedlingHostEnum);
        sbM4621m.append(", subscribeType=");
        sbM4621m.append(seedlingSubscribeTypeEnum);
        sbM4621m.append(", size=");
        sbM4621m.append(seedlingCardSizeEnum);
        sbM4621m.append(", pageId=");
        sbM4621m.append(str2);
        sbM4621m.append(", upkVersionCode=");
        sbM4621m.append(j);
        sbM4621m.append(", serviceInstanceId=");
        sbM4621m.append(str3);
        sbM4621m.append(")");
        return sbM4621m.toString();
    }

    public final SeedlingCard update(SeedlingHostEnum seedlingHostEnum, String str, long j) {
        SeedlingCard seedlingCard = new SeedlingCard(this.serviceId, this.cardId, this.cardIndex, this.hostId, seedlingHostEnum, this.subscribeType, this.size, str, j, this.serviceInstanceId);
        seedlingCard.cardUniqueKey = this.cardUniqueKey;
        seedlingCard.extraData = this.extraData;
        seedlingCard.clientName = this.clientName;
        return seedlingCard;
    }

    /* JADX INFO: compiled from: go/retraceme ac85d5f01262ee281400f29579dd7f85ac886d644225340b0a4f3cb558028215 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final SeedlingCard build(String str) {
            return (SeedlingCard) ConvertorFactory.INSTANCE.get(WidgetCodeToSeedlingCardConvertor.class).to(str);
        }

        private Companion() {
        }
    }

    public SeedlingCard(String str, int i, int i2, int i3, SeedlingHostEnum seedlingHostEnum, SeedlingSubscribeTypeEnum seedlingSubscribeTypeEnum, SeedlingCardSizeEnum seedlingCardSizeEnum, String str2, long j) {
        this(str, i, i2, i3, seedlingHostEnum, seedlingSubscribeTypeEnum, seedlingCardSizeEnum, str2, j, null, 512, null);
    }

    public /* synthetic */ SeedlingCard(String str, int i, int i2, int i3, SeedlingHostEnum seedlingHostEnum, SeedlingSubscribeTypeEnum seedlingSubscribeTypeEnum, SeedlingCardSizeEnum seedlingCardSizeEnum, String str2, long j, String str3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, i2, i3, seedlingHostEnum, seedlingSubscribeTypeEnum, seedlingCardSizeEnum, str2, j, (i4 & 512) != 0 ? "" : str3);
    }

    public final String getCardUniqueKey$seedling_support_manualRelease() {
        return this.cardUniqueKey;
    }
}
