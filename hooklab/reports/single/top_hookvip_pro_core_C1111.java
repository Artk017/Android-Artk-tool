package top.hookvip.pro.core;

import java.lang.reflect.Constructor;

/* JADX INFO: renamed from: top.hookvip.pro.core.ᛱᛱᛶᛸᛵ, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-54b0e79b7b518b5af5e0a45040cdb6511c01af55393c24ab6c3ab6107e3ac7ea */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1111 implements InterfaceC1535 {

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᤝ, reason: contains not printable characters */
    public final /* synthetic */ int f4685;

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᤞ, reason: contains not printable characters */
    public final /* synthetic */ Constructor f4686;

    public /* synthetic */ C1111(Constructor constructor, int i) {
        this.f4685 = i;
        this.f4686 = constructor;
    }

    @Override // top.hookvip.pro.core.InterfaceC1535
    public final Object invoke(Object obj) {
        switch (this.f4685) {
            case C3103.tagList /* 0 */:
                C1433 c1433 = (C1433) obj;
                AbstractC3234.m6206(new byte[]{114, 55, 24, 46, -52, -14, -66, -63, 33, 75, -97, -96, -123, -62, -79, 84, -46, -61, 90, -57, 16, -23, -54, 119, -19, -52, -64, 60, 10, 39, -106, 40, -51, -27, -11, 9, -1, -85, -55, -53, 79, -90, -56, -80, 74, 101, -14, -59}, new byte[]{-88, 25, -65, -128, -125, 119, -9, 105, -46, -99, 68, -10, 78, 9, -49, 115});
                c1433.getClass();
                c1433.m3326(new C1111(this.f4686, 1));
                break;
            default:
                C2370 c2370 = (C2370) obj;
                AbstractC3234.m6206(new byte[]{-30, -94, 78, -34, -78, -45, -50, 68, -117, -114, -19, -122, -50, -41, -2, 17, -7, -62, 44, -29, -33, 58, -36, -3, 25, 65, -28, -109, -12, -13, 124, -116}, new byte[]{0, 42, 65, 113, 63, 89, 74, 59, -98, -92, 76, -24, -110, -27, 4, -20});
                c2370.getClass();
                AbstractC3234.m6206(new byte[]{-84, -102, 80, -118, -108, 58, -121, -58, -102, -72, -103, 46, 70, -58, -104, -16, 58, -92, -58, 114, -4, 121, -52, -78, 101, 104, -28, 73, 1, 54, -53, 15}, new byte[]{87, -22, -75, 117, -21, 6, -89, 78, 15, -90, 89, -75, 46, 103, -48, -53});
                Constructor constructor = this.f4686;
                int i = C0769.f3861;
                String descriptor = new C1038((Constructor<?>) constructor).getDescriptor();
                AbstractC3234.m6206(new byte[]{18, 93, -38, 51, -120, -69, 40, -67, -92, 46, 99, -122, 36, 57, 43, 35, 5, 118, 88, -85, -41, 77, -82, 33, -123, -126, -124, -61, -7, -61, 104, -5, -105, 0, 23, -47, 121, 68, -48, -30, -22, -43, -114, -30, 67, 63, -90, -7}, new byte[]{99, -124, -1, 28, -119, 119, -123, 31, -121, 90, 16, -86, 4, 93, -77, 2});
                descriptor.getClass();
                c2370.m5208(descriptor);
                break;
        }
        return C3469.f11594;
    }
}
