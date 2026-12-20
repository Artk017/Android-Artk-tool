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
                AbstractC3234."$this$findMethod";
                c1433.getClass();
                c1433.m3326(new C1111(this.f4686, 1));
                break;
            default:
                C2370 c2370 = (C2370) obj;
                AbstractC3234."$this$matcher";
                c2370.getClass();
                AbstractC3234."<this>";
                Constructor constructor = this.f4686;
                int i = C0769.f3861;
                String descriptor = new C1038((Constructor<?>) constructor).getDescriptor();
                AbstractC3234."getDescriptor(...)";
                descriptor.getClass();
                c2370.m5208(descriptor);
                break;
        }
        return C3469.f11594;
    }
}
