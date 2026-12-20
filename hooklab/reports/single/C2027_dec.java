package top.hookvip.pro.core;

import android.os.Build;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import top.hookvip.pro.common.utils.FixApkStr;

/* JADX INFO: renamed from: top.hookvip.pro.core.ᛱᛱᲀᛳᛴ, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-54b0e79b7b518b5af5e0a45040cdb6511c01af55393c24ab6c3ab6107e3ac7ea */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2027 implements InterfaceC1524 {

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᤝ, reason: contains not printable characters */
    public final /* synthetic */ int f7248;

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᛱ, reason: contains not printable characters */
    private final Object m4656() {
        return AbstractC2084.m4784(AbstractC3234."com.xs.fm.rpc.model.VipInfo");
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᛲ, reason: contains not printable characters */
    private final Object m4657() {
        return AbstractC2084.m4784(AbstractC3234."com.dragon.read.admodule.adfm.pay.PrivilegeManager");
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᛳ, reason: contains not printable characters */
    private final Object m4658() {
        return AbstractC2084.m4784(AbstractC3234."com.everimaging.fotorsdk.entity.SubscribeStateResp");
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᛴ, reason: contains not printable characters */
    private final Object m4659() {
        return AbstractC2084.m4784(AbstractC3234."com.everimaging.fotorsdk.entity.SubscribeStateResp$SubscribeStateInfo");
    }

    @Override // top.hookvip.pro.core.InterfaceC1524
    public final Object invoke() throws IOException {
        switch (this.f7248) {
            case C3103.tagList /* 0 */:
                Object value = AbstractC2028.f7249.getValue();
                AbstractC3234."getValue(...)";
                value.getClass();
                return (InterfaceC2026) ((C3034) value).m5974(InterfaceC2026.class);
            case C3103.tagSet /* 1 */:
                return AbstractC2084.m4784(AbstractC3234."com.tapuniverse.aiartgenerator.ui.main.MainActivity");
            case 2:
                String str = Build.VERSION.RELEASE;
                return str == null ? "" : str;
            case 3:
                return Integer.valueOf(Build.VERSION.SDK_INT);
            case 4:
                return AbstractC2084.m4784(AbstractC3234."com.wangxu.commondata.bean.BaseUser");
            case 5:
                return AbstractC2084.m4784(AbstractC3234."com.wangxu.commondata.bean.VipInfo");
            case 6:
                C0646 c0646 = new C0646(5);
                c0646.m2018(AbstractC3234."https://hookvip.top/");
                ((ArrayList) c0646.f3257).add(new C1602(new C1601()));
                return c0646.m2019();
            case 7:
                return AbstractC3234."pro";
            case 8:
                int i = C0355.f2284;
                return Boolean.TRUE;
            case 9:
                int i2 = C0355.f2284;
                return 113143670061000L;
            case 10:
                return Long.valueOf(System.currentTimeMillis() + 94608000000L);
            case 11:
                return C1678.f6299.m3843(AbstractC3234."pas");
            case 12:
                String strM3835 = C1678.f6299.m3835(AbstractC3234."%s(%s)");
                ArrayList arrayListM3586 = new C1566(AbstractC3234."https://flowus.cn/api/docs/1273738b-0673-4307-a629-9fc360e939f7", 24).m3586();
                AbstractC3234."getDataList(...)";
                C1857 c1857M4153 = InterfaceC1834.m4153((String) AbstractC0683.m2098(arrayListM3586));
                AbstractC3234."parseObject(...)";
                c1857M4153.getClass();
                Map mapM5014 = AbstractC2216.m5014(c1857M4153);
                Object orDefault = mapM5014.getOrDefault(strM3835, AbstractC0683.m2103(mapM5014.values()).get(mapM5014.keySet().size() - 1));
                AbstractC3234."null cannot be cast to non-null type kotlin.String";
                orDefault.getClass();
                return (String) orDefault;
            case 13:
                return AbstractC2084.m4784(AbstractC3234."com.tencent.mmkv.MMKV");
            case 14:
                return Long.valueOf(System.currentTimeMillis());
            case 15:
                return InterfaceC3488.m6483();
            case 16:
                return AbstractC2084.m4784(AbstractC3234."com.chan.cwallpaper.model.bean.Pic");
            case 17:
                return AbstractC2084.m4784(AbstractC3234."com.meitu.library.mtsub.bean.VipInfoData");
            case 18:
                C1678 c1678 = C1678.f6299;
                String strM6206 = AbstractC3234."common";
                c1678.getClass();
                return C1678.m3827(strM6206);
            case 19:
                C1265 c1265 = C1265.f5086;
                EnumC2170 enumC2170 = EnumC2170.DEFAULT;
                EnumC1322 enumC1322 = EnumC1322.IDENTITY;
                HashMap map = new HashMap();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                C1476 c1476 = C1601.f6155;
                EnumC3351 enumC3351 = C1601.f6157;
                EnumC3351 enumC3352 = C1601.f6158;
                ArrayDeque arrayDeque = new ArrayDeque();
                C0964 c0964 = new C0964();
                C1265 c1265Clone = c1265.clone();
                ArrayList arrayList3 = new ArrayList(c1265.f5087);
                c1265Clone.f5087 = arrayList3;
                arrayList3.add(c0964);
                ArrayList arrayList4 = new ArrayList(arrayList2.size() + arrayList.size() + 3);
                arrayList4.addAll(arrayList);
                Collections.reverse(arrayList4);
                ArrayList arrayList5 = new ArrayList(arrayList2);
                Collections.reverse(arrayList5);
                arrayList4.addAll(arrayList5);
                boolean z = AbstractC3205.f10851;
                HashMap map2 = new HashMap(map);
                new ArrayList(arrayList);
                new ArrayList(arrayList2);
                return new C1601(c1265Clone, enumC1322, map2, c1476, enumC2170, arrayList4, enumC3351, enumC3352, new ArrayList(arrayDeque));
            case 20:
                return C1678.f6299.m3843(AbstractC3234."cache");
            case 21:
                return C0972.m2647();
            case 22:
                int i3 = C0972.f4418;
                return AbstractC1584.m3722(C1678.m3825());
            case 23:
                return m4656();
            case 24:
                return m4657();
            case 25:
                ClassLoader classLoader = FixApkStr.class.getClassLoader();
                classLoader.getClass();
                return classLoader;
            case 26:
                int i4 = C1449.f5630;
                return Boolean.TRUE;
            case 27:
                return m4658();
            case 28:
                return m4659();
            default:
                return AbstractC2084.m4706(AbstractC2084.m4784(AbstractC3234."com.stone.app.model.NewUserVipInfo"), new Object[0], new C1448(6));
        }
    }
}
