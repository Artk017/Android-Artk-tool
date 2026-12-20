package top.hookvip.pro.core;

import java.util.ArrayList;
import top.hookvip.pro.common.utils.FixApkStr;

/* JADX INFO: renamed from: top.hookvip.pro.core.ᛱᛲᛳᛴᲀ, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-54b0e79b7b518b5af5e0a45040cdb6511c01af55393c24ab6c3ab6107e3ac7ea */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3234 {

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᛱ, reason: contains not printable characters */
    public static final FixApkStr f10965 = new FixApkStr();

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᛱ, reason: contains not printable characters */
    public static String m6206(byte[] bArr, byte[] bArr2) {
        FixApkStr fixApkStr = f10965;
        fixApkStr.getClass();
        byte[] bArr3 = FixApkStr.f1345;
        try {
            if (bArr2.length == 16 && bArr.length >= 16) {
                int i = 0;
                C0311 c0311 = new C0311(bArr2, AbstractC0344.m1334(bArr, 0, 16), EnumC0163.AES_CBC_PKCS5Padding);
                if (!((Boolean) fixApkStr.f1350.getValue()).booleanValue() && !((Boolean) fixApkStr.f1351.getValue()).booleanValue() && !((Boolean) fixApkStr.f1352.getValue()).booleanValue()) {
                    byte[] bArr4 = (byte[]) c0311.m1264(AbstractC0344.m1334(bArr, 16, bArr.length)).f8295;
                    bArr4.getClass();
                    ArrayList arrayList = new ArrayList(bArr4.length);
                    int length = bArr4.length;
                    while (i < length) {
                        arrayList.add(Byte.valueOf((byte) (bArr4[i] ^ AbstractC0344.m1340(bArr2))));
                        i++;
                    }
                    return new String(AbstractC0683.m2100(arrayList), AbstractC0608.f3103);
                }
                ArrayList arrayList2 = new ArrayList(21);
                for (int i2 = 0; i2 < 21; i2++) {
                    arrayList2.add(Byte.valueOf((byte) (bArr3[i2] ^ AbstractC0344.m1340(bArr2))));
                }
                byte[] bArr5 = (byte[]) c0311.m1266(AbstractC0957.m2607((byte[]) c0311.m1269(AbstractC0683.m2100(arrayList2)).f8295)).f8295;
                m6206(new byte[]{86, 61, -103, 111, 46, 48, 58, -52, -5, 68, -33, 21, -122, 2, -109, -40, -47, -20, -52, 4, -109, 113, -97, 111, -54, 17, -66, 35, -59, -13, -11, -70}, new byte[]{83, 103, 52, 77, 1, 117, 37, 93, -20, -34, 102, 55, 47, 15, -110, 103});
                bArr5.getClass();
                ArrayList arrayList3 = new ArrayList(bArr5.length);
                int length2 = bArr5.length;
                while (i < length2) {
                    arrayList3.add(Byte.valueOf((byte) (bArr5[i] ^ AbstractC0344.m1340(bArr2))));
                    i++;
                }
                return new String(AbstractC0683.m2100(arrayList3), AbstractC0608.f3103);
            }
            return "";
        } catch (Exception unused) {
            return AbstractC3251.m6237(bArr3);
        }
    }
}
