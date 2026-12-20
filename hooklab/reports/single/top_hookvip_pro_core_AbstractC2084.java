package top.hookvip.pro.core;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.Log;
import de.robv.android.xposed.XposedHelpers;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.lang.reflect.Constructor;
import java.lang.reflect.Executable;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.locks.Lock;
import org.luckypray.dexkit.DexKitBridge;

/* JADX INFO: renamed from: top.hookvip.pro.core.ᛱᛱᲀᛷᛵ, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-54b0e79b7b518b5af5e0a45040cdb6511c01af55393c24ab6c3ab6107e3ac7ea */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2084 {

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᛱ, reason: contains not printable characters */
    public static final C1113 f7319 = new C1113(13);

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᛲ, reason: contains not printable characters */
    public static final byte[] f7320 = {112, 114, 111, 0};

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᛳ, reason: contains not printable characters */
    public static final byte[] f7321 = {112, 114, 109, 0};

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᛴ, reason: contains not printable characters */
    public static String f7322 = null;

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᛵ, reason: contains not printable characters */
    public static boolean f7323 = false;

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᛱ, reason: contains not printable characters */
    public static final String m4703(Object[] objArr, int i, int i2, AbstractC0079 abstractC0079) {
        StringBuilder sb = new StringBuilder((i2 * 3) + 2);
        sb.append("[");
        for (int i3 = 0; i3 < i2; i3++) {
            if (i3 > 0) {
                sb.append(", ");
            }
            Object obj = objArr[i + i3];
            if (obj == abstractC0079) {
                sb.append("(this Collection)");
            } else {
                sb.append(obj);
            }
        }
        sb.append("]");
        return sb.toString();
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᛲ, reason: contains not printable characters */
    public static final Object m4704(Class cls, InterfaceC1535 interfaceC1535) {
        AbstractC3234.m6206(new byte[]{-44, -37, -49, 123, 64, -49, -127, 120, 14, -29, -56, 44, 87, 9, -122, -125, -90, -87, 123, -38, -85, 90, -103, -83, 68, -2, -94, -30, 34, -89, -6, -15}, new byte[]{-94, 25, -38, 41, -5, 112, -25, -43, 52, 100, -55, -65, 28, 59, 22, 125});
        AbstractC3234.m6206(new byte[]{125, 92, 94, 111, 55, -56, 60, -125, -52, 62, -122, -127, -3, 95, 118, 55, -49, 68, 63, -118, -59, 42, 65, -40, -45, -23, 92, 48, 8, 8, -59, 77}, new byte[]{9, -112, -64, -128, 45, 70, 63, 67, 59, -74, 11, -75, 22, 7, -89, 120});
        Object objM6782 = AbstractC3686.m6782(cls);
        interfaceC1535.invoke(objM6782);
        return objM6782;
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᛳ, reason: contains not printable characters */
    public static final Object m4705(Class cls, Object... objArr) {
        AbstractC3234.m6206(new byte[]{-120, 4, -75, -42, 44, 74, -59, 53, -29, 48, 2, 4, -103, 124, 40, 51, 121, -95, -24, -81, -120, -109, -30, 14, 100, 106, 27, -45, -21, 64, 119, 126}, new byte[]{-95, 3, 6, 100, 112, 126, -58, 121, -79, 68, -35, 39, -90, 31, -22, -20});
        cls.getClass();
        AbstractC3234.m6206(new byte[]{-59, -100, -71, -54, 85, -49, -60, 124, -102, 46, -76, 29, 90, -4, 91, 20, 106, -83, -18, 11, 75, -72, 98, -68, -10, -99, -99, -44, -10, -66, 106, -26}, new byte[]{-98, 0, 124, 64, -32, -91, -73, 29, 24, -69, -69, -113, 103, -26, 59, -80});
        Object objNewInstance = XposedHelpers.newInstance(cls, Arrays.copyOf(objArr, objArr.length));
        AbstractC3234.m6206(new byte[]{-116, 105, 113, 115, -111, 45, -124, 118, 51, -23, -106, 31, 91, -73, 87, -98, 96, -32, -3, 19, 63, 14, 5, -11, -121, 53, -3, -32, 51, 80, -2, -41, -107, -39, -109, 108, 26, -118, 53, -107, 63, -27, -93, -14, 105, -115, 25, 37}, new byte[]{-37, -89, 114, 38, -23, 64, 58, -27, -34, -15, -83, 118, 9, -33, 48, -105});
        objNewInstance.getClass();
        return objNewInstance;
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᛴ, reason: contains not printable characters */
    public static final Object m4706(Class cls, Object[] objArr, InterfaceC1535 interfaceC1535) {
        AbstractC3234.m6206(new byte[]{77, 63, -8, 37, -101, -82, 88, -117, 34, 14, -122, -96, -94, -50, 50, -23, 66, 39, 4, -68, 82, 10, -24, 115, -43, 23, -128, -66, -47, -81, -19, 64}, new byte[]{-126, -95, -123, 83, 49, 12, 68, 59, 11, 23, 122, 68, -15, -87, 80, -41});
        AbstractC3234.m6206(new byte[]{-128, -6, -65, -70, 74, 114, 9, -52, -50, -90, 112, 122, 114, -33, -111, 39, 77, 27, 127, -56, -97, 100, -58, -91, -13, -111, 64, 11, 43, 6, 87, 106}, new byte[]{48, 112, -25, -105, -63, 90, -78, -37, -36, -21, 41, 53, 110, 65, -124, -120});
        AbstractC3234.m6206(new byte[]{74, 123, 24, 115, 88, 84, -7, -64, 105, -76, -39, -120, -58, 49, -6, -30, 101, 103, 39, -123, -45, 90, 30, -98, 87, -24, -34, 99, 58, -46, -15, -48}, new byte[]{57, -66, 122, -94, 71, -31, 62, -125, -26, 31, -120, -52, -98, -79, 54, 25});
        Object objM4705 = m4705(cls, Arrays.copyOf(objArr, objArr.length));
        interfaceC1535.invoke(objM4705);
        return objM4705;
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᛵ, reason: contains not printable characters */
    public static final Object m4707(Object obj, String str, Object... objArr) {
        AbstractC3234.m6206(new byte[]{-30, 29, 114, -74, 23, 59, -83, -81, -86, 56, 100, -44, -65, -125, -66, 23, -101, 84, 79, 10, -69, 18, 65, 24, -37, 103, -45, 77, 69, -1, 113, 96}, new byte[]{10, -111, 110, -19, -82, 52, 126, 84, -121, -69, -60, -110, -112, 74, -98, -81});
        obj.getClass();
        AbstractC3234.m6206(new byte[]{106, 26, 45, -28, 70, -69, -83, -112, -83, 63, 74, -64, 68, 53, 79, 64, 115, -115, 7, -126, 124, -21, -105, -44, 98, -61, -126, -87, -72, -46, 74, -15}, new byte[]{64, -14, -116, 40, 112, -124, 16, -114, 104, -121, -49, 0, 34, -109, -100, -109});
        AbstractC3234.m6206(new byte[]{65, 45, 1, 79, 123, -101, 101, 33, -107, -89, -24, 56, 57, -62, -43, 88, -76, 119, 118, 123, 80, -81, -15, -85, -34, -58, 51, 24, -118, 46, -23, -52}, new byte[]{31, -113, 60, -39, -105, 127, -51, 109, -58, 24, 71, -106, 98, 27, 116, 22});
        return XposedHelpers.callMethod(obj, str, Arrays.copyOf(objArr, objArr.length));
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᛶ, reason: contains not printable characters */
    public static final Object m4708(Object obj, InterfaceC1535 interfaceC1535, Object... objArr) {
        AbstractC3234.m6206(new byte[]{-30, 14, 93, -93, -60, -73, 95, 9, 75, 85, 6, -61, -118, 40, -120, -65, -41, -14, -34, 105, -8, -115, 64, 119, 10, -23, -127, -127, 86, 90, 112, 2}, new byte[]{-42, -120, 38, 116, -38, -28, -72, 106, 71, -78, 24, 111, -34, 112, -37, 100});
        obj.getClass();
        AbstractC3234.m6206(new byte[]{-28, 77, 0, 105, 24, -95, 39, -32, -47, -3, -10, -4, -52, 79, -96, -31, -25, -69, -117, -112, 81, 23, 54, -39, -47, -24, -9, -67, 60, 7, 15, -96}, new byte[]{33, -64, 25, -86, 25, 88, 35, -104, 82, 113, -85, 111, -72, 108, 6, 95});
        AbstractC3234.m6206(new byte[]{21, -102, 103, 76, 100, 111, -75, 54, -28, 10, 56, 17, 19, -38, 34, -58, 2, 75, -36, 44, 65, 126, 16, 53, -18, 115, 118, -75, -126, -78, -83, -109}, new byte[]{-72, -110, 106, -41, 108, -82, -35, -112, 127, -15, -115, -39, -126, 24, 20, 103});
        C2373 c2373 = new C2373();
        c2373.f8194 = obj;
        c2373.m1462(obj.getClass());
        interfaceC1535.invoke(c2373);
        return c2373.m5225(Arrays.copyOf(objArr, objArr.length));
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᛷ, reason: contains not printable characters */
    public static final void m4709(Object obj, String str, Object... objArr) {
        AbstractC3234.m6206(new byte[]{126, 114, -3, -53, 29, 9, 107, 89, -30, 126, 35, -115, -76, -23, -24, 91, 8, 64, -41, -72, 104, -49, -16, -109, -76, 69, -60, 5, 101, -14, 73, 86}, new byte[]{-67, 52, 14, 71, -65, -31, 85, -60, 99, -82, -128, -116, 66, 9, 52, 107});
        AbstractC3234.m6206(new byte[]{-18, 54, 26, 54, 9, 46, 32, -113, 99, 84, 36, -86, -84, -17, 5, 88, 77, -112, 99, 76, -56, -30, -99, 5, 47, -34, 74, -52, 56, 38, -18, -92}, new byte[]{77, -114, -104, -71, -17, -70, 77, 41, -107, 66, 65, 39, -101, -40, -24, 91});
        AbstractC3234.m6206(new byte[]{77, 100, 26, 12, 9, 80, -117, -14, -3, -124, -114, 120, 96, 6, -125, -101, 50, 41, -61, -41, -92, 64, 12, 84, 79, 91, -112, 77, 76, -61, 21, -63}, new byte[]{26, 116, 64, 106, -30, 46, 30, 42, -85, -20, -46, 57, -79, 40, -103, 46});
        ArrayList arrayList = new ArrayList(objArr.length);
        int length = objArr.length;
        for (int i = 0; i < length; i++) {
            Object obj2 = objArr[i];
            arrayList.add(obj2 == null ? AbstractC1764.class : obj2.getClass());
        }
        C2373 c2373 = new C2373();
        c2373.f8194 = obj;
        c2373.m1462(obj.getClass());
        c2373.f8195 = str;
        Class[] clsArr = (Class[]) arrayList.toArray(new Class[0]);
        c2373.m5227((Class[]) Arrays.copyOf(clsArr, clsArr.length));
        Member memberM1461 = c2373.m1461();
        AbstractC3234.m6206(new byte[]{66, 60, 121, -105, 70, -119, -121, -20, 86, 54, -93, -10, 31, -115, -35, 88, -30, 50, 45, -112, -96, -55, -56, -76, -72, 17, 29, -97, 4, -43, -114, 12}, new byte[]{-79, -12, 120, 121, -102, 54, 99, 63, -122, -128, -114, 117, -90, -54, -30, -89});
        memberM1461.getClass();
        m4751(memberM1461, obj, Arrays.copyOf(objArr, objArr.length));
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᛸ, reason: contains not printable characters */
    public static final Object m4710(Class cls, String str, Object... objArr) {
        AbstractC3234.m6206(new byte[]{-14, 50, -67, -62, -18, 44, 19, 71, -2, -86, 27, -18, -30, 64, -23, 36, -104, 104, -41, 123, 51, -82, 67, 82, 101, -68, 116, -67, 20, 88, -105, -45}, new byte[]{-32, 61, -9, -69, -49, -69, -81, 107, -38, -74, 33, -23, 34, -94, 80, 71});
        cls.getClass();
        AbstractC3234.m6206(new byte[]{-56, -25, -81, -11, 86, 81, 72, 0, -14, -59, 121, -112, 5, 30, 29, -48, 95, -126, -29, -55, 46, 120, 87, 84, 111, -108, -27, -4, -59, -93, -125, -124}, new byte[]{33, -37, 89, -117, -90, -38, 83, 24, 28, -10, -47, -82, 116, 58, -56, 28});
        AbstractC3234.m6206(new byte[]{-47, -20, 62, 62, -7, -107, -11, 119, 61, -30, 15, 66, -112, 31, 66, 55, -14, 3, -51, -83, 8, -87, 84, -63, 62, 127, 125, -41, 35, 117, -81, -98}, new byte[]{96, -20, -98, -57, 48, -26, 85, 116, -126, 8, -50, -83, -51, 13, 24, -5});
        return XposedHelpers.callStaticMethod(cls, str, Arrays.copyOf(objArr, objArr.length));
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᤝ, reason: contains not printable characters */
    public static void m4711(SharedPreferencesC1298 sharedPreferencesC1298) {
        if (sharedPreferencesC1298.f5274 == 0) {
            try {
                m4773(sharedPreferencesC1298, sharedPreferencesC1298.f5271);
                m4773(sharedPreferencesC1298, sharedPreferencesC1298.f5272);
            } catch (Exception unused) {
                m4783(sharedPreferencesC1298);
            }
        }
        m4774(sharedPreferencesC1298);
        AbstractC1583.m3699(new File(sharedPreferencesC1298.f5251 + sharedPreferencesC1298.f5252));
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᤞ, reason: contains not printable characters */
    public static final void m4712(C1215 c1215, String str, String str2) {
        c1215.getClass();
        str.getClass();
        str2.getClass();
        ArrayList arrayList = c1215.f4911;
        arrayList.add(str);
        arrayList.add(AbstractC3244.m6235(str2).toString());
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᲀ, reason: contains not printable characters */
    public static final Constructor m4713(Class cls, InterfaceC1535 interfaceC1535) {
        AbstractC3234.m6206(new byte[]{-5, -25, -14, -82, 14, 17, -55, 96, -87, 51, -12, 125, 10, 65, -124, 28, -10, -116, -20, -36, 15, 24, 63, -71, 84, -33, 112, 68, 16, -42, -84, 91}, new byte[]{-43, 71, 126, -20, 53, 43, -67, 46, 46, -114, 69, 91, 51, -106, 57, 121});
        cls.getClass();
        AbstractC3234.m6206(new byte[]{-23, -58, -104, -83, -96, -74, 20, -46, -3, -14, 61, 66, -2, 123, -80, -18, 87, 105, -58, 24, 84, -126, 24, 103, 121, 58, -126, 75, -99, 16, -10, -57}, new byte[]{-67, -93, 22, -115, -102, -19, 53, -127, -38, -5, -13, 59, 10, -62, 94, 104});
        C0769 c0769 = new C0769();
        c0769.m1462(cls);
        interfaceC1535.invoke(c0769);
        Member memberM1461 = c0769.m1461();
        AbstractC3234.m6206(new byte[]{98, -43, -46, 124, -1, -84, 74, -50, -7, -91, 127, -5, 16, 63, 106, 120, -80, -119, -124, -87, -37, 8, -34, 68, 48, 83, 41, -104, 28, -40, 17, -109}, new byte[]{-53, -13, -69, -73, -118, 4, 105, 96, 50, 52, -118, 86, 72, -122, 33, -29});
        memberM1461.getClass();
        return (Constructor) memberM1461;
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᲁ, reason: contains not printable characters */
    public static C0438 m4714(InterfaceC0437 interfaceC0437, Drawable drawable, int i, int i2) {
        Bitmap bitmap;
        Drawable current = drawable.getCurrent();
        boolean z = false;
        if (current instanceof BitmapDrawable) {
            bitmap = ((BitmapDrawable) current).getBitmap();
        } else if (current instanceof Animatable) {
            bitmap = null;
        } else {
            if (i != Integer.MIN_VALUE || current.getIntrinsicWidth() > 0) {
                if (i2 != Integer.MIN_VALUE || current.getIntrinsicHeight() > 0) {
                    if (current.getIntrinsicWidth() > 0) {
                        i = current.getIntrinsicWidth();
                    }
                    if (current.getIntrinsicHeight() > 0) {
                        i2 = current.getIntrinsicHeight();
                    }
                    Lock lock = AbstractC3381.f11369;
                    lock.lock();
                    Bitmap bitmapMo1611 = interfaceC0437.mo1611(i, i2, Bitmap.Config.ARGB_8888);
                    try {
                        Canvas canvas = new Canvas(bitmapMo1611);
                        current.setBounds(0, 0, i, i2);
                        current.draw(canvas);
                        canvas.setBitmap(null);
                        lock.unlock();
                        bitmap = bitmapMo1611;
                    } catch (Throwable th) {
                        lock.unlock();
                        throw th;
                    }
                } else if (Log.isLoggable("DrawableToBitmap", 5)) {
                    Log.w("DrawableToBitmap", "Unable to draw " + current + " to Bitmap with Target.SIZE_ORIGINAL because the Drawable has no intrinsic height");
                }
                z = true;
            } else if (Log.isLoggable("DrawableToBitmap", 5)) {
                Log.w("DrawableToBitmap", "Unable to draw " + current + " to Bitmap with Target.SIZE_ORIGINAL because the Drawable has no intrinsic width");
            }
            bitmap = null;
            z = true;
        }
        if (!z) {
            interfaceC0437 = f7319;
        }
        return C0438.m1615(bitmap, interfaceC0437);
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᲇ, reason: contains not printable characters */
    public static void m4715(SharedPreferencesC1298 sharedPreferencesC1298, MappedByteBuffer mappedByteBuffer, MappedByteBuffer mappedByteBuffer2, int i) {
        if (mappedByteBuffer.capacity() != mappedByteBuffer2.capacity()) {
            MappedByteBuffer mappedByteBufferM4766 = m4766(mappedByteBuffer2 == sharedPreferencesC1298.f5272 ? sharedPreferencesC1298.f5270 : sharedPreferencesC1298.f5269, mappedByteBuffer.capacity());
            if (mappedByteBufferM4766 == null) {
                Log.e("FastKV", sharedPreferencesC1298.f5252, new Exception("map failed"));
                m4783(sharedPreferencesC1298);
                return;
            } else {
                if (mappedByteBuffer2 == sharedPreferencesC1298.f5272) {
                    sharedPreferencesC1298.f5272 = mappedByteBufferM4766;
                } else {
                    sharedPreferencesC1298.f5271 = mappedByteBufferM4766;
                }
                mappedByteBuffer2 = mappedByteBufferM4766;
            }
        }
        mappedByteBuffer.rewind();
        mappedByteBuffer2.rewind();
        mappedByteBuffer.limit(i);
        mappedByteBuffer2.put(mappedByteBuffer);
        mappedByteBuffer.limit(mappedByteBuffer.capacity());
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᲈ, reason: contains not printable characters */
    public static byte[] m4716(C1039[] c1039Arr, byte[] bArr) throws IOException {
        int i = 0;
        int length = 0;
        for (C1039 c1039 : c1039Arr) {
            length += ((((c1039.f4454 * 2) + 7) & (-8)) / 8) + (c1039.f4452 * 2) + m4721(c1039.f4448, c1039.f4449, bArr).getBytes(StandardCharsets.UTF_8).length + 16 + c1039.f4453;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(length);
        if (Arrays.equals(bArr, C2260.f7903)) {
            int length2 = c1039Arr.length;
            while (i < length2) {
                C1039 c10310 = c1039Arr[i];
                m4797(byteArrayOutputStream, c10310, m4721(c10310.f4448, c10310.f4449, bArr));
                m4796(byteArrayOutputStream, c10310);
                i++;
            }
        } else {
            for (C1039 c10311 : c1039Arr) {
                m4797(byteArrayOutputStream, c10311, m4721(c10311.f4448, c10311.f4449, bArr));
            }
            int length3 = c1039Arr.length;
            while (i < length3) {
                m4796(byteArrayOutputStream, c1039Arr[i]);
                i++;
            }
        }
        if (byteArrayOutputStream.size() == length) {
            return byteArrayOutputStream.toByteArray();
        }
        throw new IllegalStateException("The bytes saved do not match expectation. actual=" + byteArrayOutputStream.size() + " expected=" + length);
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛲᛱ, reason: contains not printable characters */
    public static void m4717(SharedPreferencesC1298 sharedPreferencesC1298) {
        String str = sharedPreferencesC1298.f5252;
        String str2 = sharedPreferencesC1298.f5251;
        try {
            AbstractC1583.m3699(new File(str2, str + ".kvc"));
            AbstractC1583.m3699(new File(str2, str + ".tmp"));
        } catch (Exception e) {
            Log.e("FastKV", str, e);
        }
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛲᛲ, reason: contains not printable characters */
    public static Method m4718(String str) throws NoSuchMethodException {
        ClassLoader classLoaderM3825 = C1678.m3825();
        AbstractC3234.m6206(new byte[]{92, -109, 122, -70, -4, 57, -71, 32, 105, 75, 17, -92, -13, -60, 30, 91, 66, 59, 120, -114, 50, -108, -126, 113, 6, -34, -3, 79, -118, -45, -33, -16}, new byte[]{-14, 54, -64, 41, 35, -92, -109, 115, -85, -42, -78, -93, 110, -46, 48, 41});
        AbstractC3234.m6206(new byte[]{-47, -79, 75, -28, 43, -103, -103, -32, 7, -61, 54, -11, -76, -38, 40, -92, 56, 87, -14, -12, -47, 77, 46, -99, -29, 94, -3, -21, 98, -79, -75, 95}, new byte[]{-7, 29, 122, -118, 46, 113, 10, -115, 47, 57, -32, -110, -5, 58, 39, -2});
        int i = C2373.f8193;
        Method methodInstance = new C1038(str).getMethodInstance(classLoaderM3825);
        methodInstance.setAccessible(true);
        AbstractC3234.m6206(new byte[]{-62, -3, 85, -47, 46, 120, 118, 124, -78, 119, -120, -62, 2, 12, -94, -81, -115, 73, 92, 23, -8, 122, -53, -9, -9, -104, -123, -26, -37, 18, 25, 120, 64, 35, -37, -33, 25, -59, 100, -124, 105, 20, 126, -45, -18, 18, -26, -119}, new byte[]{28, -26, -88, -9, -67, 121, 52, -44, -24, 112, 123, -121, -85, 114, -31, -65});
        return methodInstance;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x0166  */
    /* JADX INFO: renamed from: ᛱᛱᛱᛲᛳ, reason: contains not printable characters */
    public static C0201 m4719(DexKitBridge dexKitBridge, C0027 c0027) {
        Object objValueOf;
        Object objM888;
        dexKitBridge.getClass();
        ArrayList arrayList = new ArrayList();
        int iM6288 = c0027.m6288(4);
        int iM6292 = iM6288 != 0 ? c0027.m6292(iM6288) : 0;
        for (int i = 0; i < iM6292; i++) {
            C0026 c0026 = new C0026();
            int iM6289 = c0027.m6288(4);
            ByteBuffer byteBufferOrder = null;
            if (iM6289 != 0) {
                int iM6287 = c0027.m6287((i * 4) + c0027.m6291(iM6289));
                ByteBuffer byteBuffer = c0027.f11170;
                byteBuffer.getClass();
                c0026.m6289(iM6287, byteBuffer);
            } else {
                c0026 = null;
            }
            c0026.getClass();
            C0205 c0205 = EnumC0206.Companion;
            int iM62810 = c0026.m6288(6);
            byte b = iM62810 != 0 ? c0026.f11170.get(iM62810 + c0026.f11169) : (byte) 0;
            c0205.getClass();
            EnumC0206 enumC0206M977 = C0205.m977(b);
            switch (AbstractC0200.f1774[enumC0206M977.ordinal()]) {
                case C3103.tagSet /* 1 */:
                    AbstractC3294 abstractC3294M655 = c0026.m655(new C0033());
                    abstractC3294M655.getClass();
                    C0033 c0033 = (C0033) abstractC3294M655;
                    int iM62811 = c0033.m6288(4);
                    objValueOf = Byte.valueOf(iM62811 != 0 ? c0033.f11170.get(iM62811 + c0033.f11169) : (byte) 0);
                    break;
                case 2:
                    AbstractC3294 abstractC3294M656 = c0026.m655(new C0040());
                    abstractC3294M656.getClass();
                    C0040 c0040 = (C0040) abstractC3294M656;
                    int iM62812 = c0040.m6288(4);
                    objValueOf = Short.valueOf(iM62812 != 0 ? c0040.f11170.getShort(iM62812 + c0040.f11169) : (short) 0);
                    break;
                case 3:
                    AbstractC3294 abstractC3294M657 = c0026.m655(new C0034());
                    abstractC3294M657.getClass();
                    C0034 c0034 = (C0034) abstractC3294M657;
                    int iM62813 = c0034.m6288(4);
                    objValueOf = Short.valueOf(iM62813 != 0 ? c0034.f11170.getShort(iM62813 + c0034.f11169) : (short) 0);
                    break;
                case 4:
                    AbstractC3294 abstractC3294M658 = c0026.m655(new C0037());
                    abstractC3294M658.getClass();
                    C0037 c0037 = (C0037) abstractC3294M658;
                    int iM62814 = c0037.m6288(4);
                    objValueOf = Integer.valueOf(iM62814 != 0 ? c0037.f11170.getInt(iM62814 + c0037.f11169) : 0);
                    break;
                case 5:
                    AbstractC3294 abstractC3294M659 = c0026.m655(new C0038());
                    abstractC3294M659.getClass();
                    C0038 c0038 = (C0038) abstractC3294M659;
                    int iM62815 = c0038.m6288(4);
                    objValueOf = Long.valueOf(iM62815 != 0 ? c0038.f11170.getLong(iM62815 + c0038.f11169) : 0L);
                    break;
                case 6:
                    AbstractC3294 abstractC3294M6510 = c0026.m655(new C0036());
                    abstractC3294M6510.getClass();
                    C0036 c0036 = (C0036) abstractC3294M6510;
                    int iM62816 = c0036.m6288(4);
                    objValueOf = Float.valueOf(iM62816 != 0 ? c0036.f11170.getFloat(iM62816 + c0036.f11169) : 0.0f);
                    break;
                case 7:
                    AbstractC3294 abstractC3294M6511 = c0026.m655(new C0035());
                    abstractC3294M6511.getClass();
                    C0035 c0035 = (C0035) abstractC3294M6511;
                    int iM62817 = c0035.m6288(4);
                    objValueOf = Double.valueOf(iM62817 != 0 ? c0035.f11170.getDouble(iM62817 + c0035.f11169) : 0.0d);
                    break;
                case 8:
                    AbstractC3294 abstractC3294M6512 = c0026.m655(new C0041());
                    abstractC3294M6512.getClass();
                    C0041 c0041 = (C0041) abstractC3294M6512;
                    try {
                        try {
                            int iM62818 = c0041.m6288(4);
                            String strM6290 = iM62818 != 0 ? c0041.m6290(iM62818 + c0041.f11169) : null;
                            strM6290.getClass();
                            objValueOf = strM6290;
                        } catch (Throwable th) {
                            objM888 = AbstractC0146.m888(th);
                            if (C3032.m5967exceptionOrNullimpl(objM888) != null) {
                                objM888 = "";
                            }
                            objValueOf = (String) objM888;
                        }
                    } catch (IllegalArgumentException unused) {
                        int iM62819 = c0041.m6288(4);
                        if (iM62819 != 0) {
                            byteBufferOrder = c0041.f11170.duplicate().order(ByteOrder.LITTLE_ENDIAN);
                            int iM6291 = c0041.m6291(iM62819);
                            byteBufferOrder.position(iM6291);
                            byteBufferOrder.limit(c0041.m6292(iM62819) + iM6291);
                        }
                        byteBufferOrder.getClass();
                        objM888 = C3032.m5964constructorimpl(AbstractC1581.m3662(AbstractC2997.m5923(byteBufferOrder)));
                        if (C3032.m5967exceptionOrNullimpl(objM888) != null) {
                            objM888 = "";
                        }
                        objValueOf = (String) objM888;
                        objValueOf.getClass();
                        arrayList.add(new C0204(objValueOf, enumC0206M977));
                        break;
                    }
                    break;
                case 9:
                    AbstractC3294 abstractC3294M6513 = c0026.m655(new C0031());
                    abstractC3294M6513.getClass();
                    objValueOf = AbstractC0344.m1341(dexKitBridge, (C0031) abstractC3294M6513);
                    break;
                case 10:
                    AbstractC3294 abstractC3294M6514 = c0026.m655(new C0043());
                    abstractC3294M6514.getClass();
                    objValueOf = m4720(dexKitBridge, (C0043) abstractC3294M6514);
                    break;
                case 11:
                    AbstractC3294 abstractC3294M6515 = c0026.m655(new C0042());
                    abstractC3294M6515.getClass();
                    objValueOf = AbstractC1821.m4114(dexKitBridge, (C0042) abstractC3294M6515);
                    break;
                case 12:
                    AbstractC3294 abstractC3294M6516 = c0026.m655(new C0027());
                    abstractC3294M6516.getClass();
                    objValueOf = m4719(dexKitBridge, (C0027) abstractC3294M6516);
                    break;
                case 13:
                    AbstractC3294 abstractC3294M6517 = c0026.m655(new C0028());
                    abstractC3294M6517.getClass();
                    objValueOf = AbstractC1821.m4113(dexKitBridge, (C0028) abstractC3294M6517);
                    break;
                case 14:
                    AbstractC3294 abstractC3294M6518 = c0026.m655(new C0039());
                    abstractC3294M6518.getClass();
                    objValueOf = (C0039) abstractC3294M6518;
                    break;
                case 15:
                    AbstractC3294 abstractC3294M6519 = c0026.m655(new C0032());
                    abstractC3294M6519.getClass();
                    C0032 c0032 = (C0032) abstractC3294M6519;
                    int iM62820 = c0032.m6288(4);
                    objValueOf = Boolean.valueOf((iM62820 == 0 || c0032.f11170.get(iM62820 + c0032.f11169) == 0) ? false : true);
                    break;
                default:
                    throw new C2457();
            }
            objValueOf.getClass();
            arrayList.add(new C0204(objValueOf, enumC0206M977));
        }
        return new C0201(dexKitBridge, arrayList);
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛲᛴ, reason: contains not printable characters */
    public static C2368 m4720(DexKitBridge dexKitBridge, C0043 c0043) {
        dexKitBridge.getClass();
        int iM6288 = c0043.m6288(4);
        int i = iM6288 != 0 ? c0043.f11170.getInt(iM6288 + c0043.f11169) : 0;
        int iM6289 = c0043.m6288(6);
        int i2 = iM6289 != 0 ? c0043.f11170.getInt(iM6289 + c0043.f11169) : 0;
        int iM62810 = c0043.m6288(8);
        int i3 = iM62810 != 0 ? c0043.f11170.getInt(iM62810 + c0043.f11169) : 0;
        int iM62811 = c0043.m6288(10);
        int i4 = iM62811 != 0 ? c0043.f11170.getInt(iM62811 + c0043.f11169) : 0;
        int iM62812 = c0043.m6288(12);
        if (iM62812 != 0) {
            c0043.f11170.getInt(iM62812 + c0043.f11169);
        }
        int iM62813 = c0043.m6288(14);
        String strM6290 = iM62813 != 0 ? c0043.m6290(iM62813 + c0043.f11169) : null;
        if (strM6290 == null) {
            strM6290 = "";
        }
        String str = strM6290;
        int iM62814 = c0043.m6288(16);
        int i5 = iM62814 != 0 ? c0043.f11170.getInt(iM62814 + c0043.f11169) : 0;
        ArrayList arrayList = new ArrayList();
        int iM62815 = c0043.m6288(18);
        int iM6292 = iM62815 != 0 ? c0043.m6292(iM62815) : 0;
        for (int i6 = 0; i6 < iM6292; i6++) {
            int iM62816 = c0043.m6288(18);
            arrayList.add(Integer.valueOf(iM62816 != 0 ? c0043.f11170.getInt((i6 * 4) + c0043.m6291(iM62816)) : 0));
        }
        return new C2368(dexKitBridge, i, i2, i3, i4, str, i5, arrayList);
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛲᛵ, reason: contains not printable characters */
    public static String m4721(String str, String str2, byte[] bArr) {
        byte[] bArr2 = C2260.f7904;
        byte[] bArr3 = C2260.f7905;
        Object obj = (Arrays.equals(bArr, bArr3) || Arrays.equals(bArr, bArr2)) ? ":" : "!";
        if (str.length() <= 0) {
            if ("!".equals(obj)) {
                return str2.replace(":", "!");
            }
            if (":".equals(obj)) {
                return str2.replace("!", ":");
            }
        } else {
            if (str2.equals("classes.dex")) {
                return str;
            }
            if (str2.contains("!") || str2.contains(":")) {
                if ("!".equals(obj)) {
                    return str2.replace(":", "!");
                }
                if (":".equals(obj)) {
                    return str2.replace("!", ":");
                }
            } else if (!str2.endsWith(".apk")) {
                StringBuilder sb = new StringBuilder();
                sb.append(str);
                return AbstractC0146.m898(sb, (Arrays.equals(bArr, bArr3) || Arrays.equals(bArr, bArr2)) ? ":" : "!", str2);
            }
        }
        return str2;
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛲᛶ, reason: contains not printable characters */
    public static byte[] m4722(SharedPreferencesC1298 sharedPreferencesC1298, C0771 c0771, C2662 c2662) {
        String str = sharedPreferencesC1298.f5252;
        try {
            byte[] bArrM3705 = AbstractC1583.m3705(new File(sharedPreferencesC1298.f5251 + str, (String) c0771.f3871));
            if (bArrM3705 != null) {
                return c2662 != null ? c2662.m5585(bArrM3705) : bArrM3705;
            }
            return null;
        } catch (Exception e) {
            Log.e("FastKV", str, e);
            return null;
        }
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛲᛷ, reason: contains not printable characters */
    public static final int m4723(Integer num) {
        AbstractC3234.m6206(new byte[]{-22, -53, 19, -84, 55, 6, -103, -102, -109, 9, -103, -121, -42, -9, -69, 78, 93, 74, 82, 96, -82, -23, 99, -37, -25, 104, -48, 54, -89, 30, 101, -122}, new byte[]{-99, 42, 57, -36, 49, 115, -37, 88, -88, -47, -20, 27, -65, 64, 70, 81});
        return (int) ((num.floatValue() * Resources.getSystem().getDisplayMetrics().density) + 0.5f);
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛲᛸ, reason: contains not printable characters */
    public static int m4724(int i, int i2) {
        if (i2 >= 268435456) {
            C2479.m5392("data size out of limit");
            return 0;
        }
        int i3 = SharedPreferencesC1298.f5250;
        if (i2 <= i3) {
            return i3;
        }
        while (i < i2) {
            i <<= 1;
        }
        return i;
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛲᤝ, reason: contains not printable characters */
    public static final Object m4725(Object obj, InterfaceC1535 interfaceC1535) {
        AbstractC3234.m6206(new byte[]{-38, -88, -39, -87, 125, -55, 100, 8, 17, 45, -128, 44, 100, -47, -55, 105, -54, -10, -82, -94, 89, -69, -108, 9, 19, -1, 121, 106, -105, 64, -117, -42}, new byte[]{24, -10, 60, 72, -98, 76, -26, -66, -86, -82, -15, -86, 22, -25, 71, 8});
        obj.getClass();
        AbstractC3234.m6206(new byte[]{-87, 74, -103, 50, 59, -107, -54, -73, -93, -110, -83, -6, 59, -94, -51, 107, 76, 12, -17, 71, 81, 111, -64, -57, -8, 93, -75, 101, 107, 94, 89, -30}, new byte[]{-53, -124, -107, 104, 61, 75, 121, 24, 75, 85, 13, -111, -15, -21, -127, 98});
        C1367 c1367 = new C1367();
        c1367.f5446 = obj;
        c1367.m1462(obj.getClass());
        interfaceC1535.invoke(c1367);
        try {
            return ((Field) c1367.m1461()).get(c1367.f5446);
        } catch (IllegalAccessException e) {
            C1199.m2954(e);
            return null;
        }
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛲᤞ, reason: contains not printable characters */
    public static final Object m4726(String str, Object obj) {
        AbstractC3234.m6206(new byte[]{-93, 103, -83, -102, 22, 79, 19, 33, 11, -91, 108, -114, 73, 33, -45, -11, 83, -45, -69, 110, -109, 41, -39, 97, -45, 44, 81, -117, 58, -99, 14, 81}, new byte[]{-21, 113, -64, 73, -34, -32, -106, 1, -64, 91, -79, -33, 36, -116, -87, 119});
        obj.getClass();
        AbstractC3234.m6206(new byte[]{-18, -128, 22, -62, -28, -85, -127, -33, 44, 88, -90, 107, 27, 96, -64, 103, 12, 111, -99, 1, -50, -28, 74, 66, 112, 96, -37, -47, -55, 79, 116, -13}, new byte[]{18, 38, 91, 60, 58, 112, -95, -71, 69, -2, 100, -123, 92, -121, 38, -31});
        return XposedHelpers.getObjectField(obj, str);
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛲᲀ, reason: contains not printable characters */
    public static LinkedHashSet m4727(SharedPreferencesC1298 sharedPreferencesC1298, C0778 c0778, C2662 c2662) {
        String str = sharedPreferencesC1298.f5252;
        try {
            byte[] bArrM3705 = AbstractC1583.m3705(new File(sharedPreferencesC1298.f5251 + str, (String) c0778.f3871));
            if (bArrM3705 == null) {
                Log.w("FastKV", str, new Exception("Read object data failed"));
                return null;
            }
            if (c2662 != null) {
                bArrM3705 = c2662.m5585(bArrM3705);
            }
            int i = bArrM3705[0] & 255;
            String strM1149 = sharedPreferencesC1298.f5259.m1149(bArrM3705, 1, i);
            C3239 c3239 = (C3239) sharedPreferencesC1298.f5253.get(strM1149);
            if (c3239 == null) {
                Log.w("FastKV", str, new Exception("No encoder for tag:".concat(strM1149)));
                return null;
            }
            c0778.f3870 = c3239;
            int i2 = i + 1;
            return C3239.m6207(bArrM3705, i2, bArrM3705.length - i2);
        } catch (Exception e) {
            Log.e("FastKV", str, e);
            return null;
        }
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛲᲁ, reason: contains not printable characters */
    public static final Object m4728(String str, Class cls) {
        AbstractC3234.m6206(new byte[]{78, 24, 14, 66, 100, -98, 92, 96, 42, -92, -70, -10, 55, 68, 65, 112, -72, 45, 4, 14, 27, 92, -67, -40, 38, 58, 8, 96, 27, -52, -56, 25}, new byte[]{33, 116, -39, 9, 109, -82, 90, -64, 37, 47, -2, -126, -41, 90, -66, -128});
        AbstractC3234.m6206(new byte[]{-14, -6, -48, -84, 110, -108, 77, -67, 20, 53, 70, -33, 3, 30, -107, 102, -67, -124, -42, 87, -105, 94, 8, 117, -76, -90, 0, 5, -6, 86, -84, -62}, new byte[]{-17, 127, 64, 17, -47, 117, -21, 39, 51, 85, 34, 100, 61, -5, -3, 3});
        return XposedHelpers.getStaticObjectField(cls, str);
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛲᲇ, reason: contains not printable characters */
    public static String m4729(SharedPreferencesC1298 sharedPreferencesC1298, C0779 c0779, C2662 c2662) {
        String str = sharedPreferencesC1298.f5252;
        try {
            byte[] bArrM3705 = AbstractC1583.m3705(new File(sharedPreferencesC1298.f5251 + str, (String) c0779.f3871));
            if (bArrM3705 == null) {
                return null;
            }
            if (c2662 != null) {
                bArrM3705 = c2662.m5585(bArrM3705);
            }
            return new String(bArrM3705, StandardCharsets.UTF_8);
        } catch (Exception e) {
            Log.e("FastKV", str, e);
            return null;
        }
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛲᲈ, reason: contains not printable characters */
    public static final void m4730(String str) {
        str.getClass();
        if (str.length() <= 0) {
            C2479.m5388("name is empty");
            return;
        }
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if ('!' > cCharAt || cCharAt >= 127) {
                StringBuilder sb = new StringBuilder("Unexpected char 0x");
                AbstractC1241.m3000(16);
                String string = Integer.toString(cCharAt, 16);
                string.getClass();
                if (string.length() < 2) {
                    string = "0".concat(string);
                }
                sb.append(string);
                sb.append(" at ");
                sb.append(i);
                sb.append(" in header name: ");
                sb.append(str);
                throw new IllegalArgumentException(sb.toString().toString());
            }
        }
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛳᛱ, reason: contains not printable characters */
    public static final void m4731(String str, String str2) {
        str.getClass();
        str2.getClass();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt != '\t' && (' ' > cCharAt || cCharAt >= 127)) {
                StringBuilder sb = new StringBuilder("Unexpected char 0x");
                AbstractC1241.m3000(16);
                String string = Integer.toString(cCharAt, 16);
                string.getClass();
                if (string.length() < 2) {
                    string = "0".concat(string);
                }
                sb.append(string);
                sb.append(" at ");
                sb.append(i);
                sb.append(" in ");
                sb.append(str2);
                sb.append(" value");
                sb.append(AbstractC3714.m6814(str2) ? "" : ": ".concat(str));
                throw new IllegalArgumentException(sb.toString().toString());
            }
        }
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛳᛲ, reason: contains not printable characters */
    public static final C3465 m4732(Member member, int i, InterfaceC3675 interfaceC3675) {
        AbstractC3234.m6206(new byte[]{-16, 19, -115, -35, -88, -76, 50, -7, 24, 58, -116, -116, 93, 120, -13, -27, -40, -83, -67, -117, 102, -47, 64, 2, -116, 112, 53, -53, 88, 43, -83, 47}, new byte[]{104, -22, -77, 44, -84, 13, -9, -120, -91, -99, 84, 30, 21, 101, -47, 43});
        member.getClass();
        AbstractC3234.m6206(new byte[]{28, 49, 24, -117, -93, 90, 69, 63, -31, 44, 4, 2, 109, 110, 47, 19, 71, 88, -29, -116, -65, -106, 65, 3, -113, -101, -38, -45, -4, -30, -55, 110}, new byte[]{110, -57, -108, -61, -98, -94, 117, 60, 116, -81, -16, 107, 127, 36, -15, -125});
        interfaceC3675.getClass();
        return AbstractC3683.m6757(member, i, interfaceC3675);
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛳᛳ, reason: contains not printable characters */
    public static final void m4733(C0766 c0766, InterfaceC3675 interfaceC3675) {
        AbstractC3234.m6206(new byte[]{126, 125, 79, -105, 10, -88, 81, 90, 78, -122, -113, -49, -43, 77, 24, -87, 48, -46, 92, 41, 55, -96, -11, -109, -97, 3, 36, 21, 106, -102, -81, 106}, new byte[]{-74, 24, 70, 19, 113, 41, 57, 47, -8, 10, 21, -9, -55, -100, 127, 34});
        c0766.getClass();
        AbstractC3234.m6206(new byte[]{-23, 33, -100, -45, 29, -67, 39, -14, 53, -81, 111, 42, -81, 71, 42, 108, 23, 55, -29, 12, -48, 12, -106, -115, 97, 115, 89, 76, 65, 3, 89, -73}, new byte[]{5, 57, -51, 110, -34, 100, 79, -64, 21, 26, 86, -11, 8, -114, 117, 30});
        m4732(m4787(c0766), 50, interfaceC3675);
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛳᛴ, reason: contains not printable characters */
    public static final void m4734(C2371 c2371, InterfaceC3675 interfaceC3675) {
        AbstractC3234.m6206(new byte[]{-81, -113, 52, -24, -79, 93, -64, -99, -66, -106, -123, -112, 84, 87, -14, 56, -110, 15, -25, 87, -107, -16, 56, -122, -77, -105, 38, -12, 41, -33, -114, 94}, new byte[]{-116, 15, 119, -49, 24, 5, 127, -16, -110, -22, -96, 51, -123, 112, -69, -102});
        c2371.getClass();
        AbstractC3234.m6206(new byte[]{123, 9, -93, -119, 6, 122, 10, -29, -62, 95, -107, -65, -35, -128, -83, 62, -53, -108, -16, 84, -57, 103, 57, -83, -8, -63, 37, 56, -90, -43, 19, 90}, new byte[]{53, -62, 8, 70, 96, 124, 2, -3, 52, -95, 101, 81, 24, 114, -60, -92});
        m4732(m4791(c2371), 50, interfaceC3675);
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛳᛶ, reason: contains not printable characters */
    public static void m4736(Method method, InterfaceC1535 interfaceC1535, InterfaceC3675 interfaceC3675) {
        AbstractC3234.m6206(new byte[]{74, -5, 119, 118, 21, 77, 31, 35, 102, -40, -9, -71, -70, -31, 77, -123, -113, 59, 88, 102, -61, -75, -50, -117, -74, -12, -4, -38, 39, 103, 23, 88}, new byte[]{2, -5, -89, -59, 63, 50, -48, 31, -121, 98, -68, 79, -32, -60, -17, -12});
        AbstractC3234.m6206(new byte[]{3, 9, 120, -13, -87, -109, -128, -75, 63, 38, 110, 10, 54, -107, -124, -80, 57, 88, 40, 7, -114, 33, -74, -56, -13, 88, -13, -69, -5, -5, -47, -37}, new byte[]{-117, -115, 126, -1, -67, 90, 126, 22, -60, -64, -128, 2, 25, -20, -94, -50});
        AbstractC3234.m6206(new byte[]{-94, -123, 116, 20, 40, 92, -122, -41, -54, -88, -42, -38, 38, 91, -84, -50, -80, 63, -74, 52, 58, 32, 89, -10, -80, 16, 56, -22, -106, -67, -103, -37}, new byte[]{84, -102, -114, -122, 57, -23, -40, 48, -106, 108, -127, -109, 119, -77, 114, 0});
        AbstractC3683.m6757(method, 50, new C0359(interfaceC1535, interfaceC3675, 1));
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛳᛷ, reason: contains not printable characters */
    public static void m4737(List list, InterfaceC3675 interfaceC3675) {
        AbstractC3234.m6206(new byte[]{44, -85, 117, 73, 94, -61, 80, -123, -105, -40, 40, 74, 12, 66, -4, -55, 77, -32, 49, 72, -24, 105, -36, 8, -23, 21, 51, -49, -60, -119, -114, -18}, new byte[]{1, 107, 12, -30, -124, -89, -122, -39, 64, -62, -123, -22, 71, -37, 44, 36});
        list.getClass();
        AbstractC3234.m6206(new byte[]{47, 15, 110, 82, -29, 110, 115, -28, -108, -81, -47, 52, -18, -108, -111, 53, 94, 83, -103, -59, -126, 124, 71, 121, -57, -93, 63, -49, 7, -80, 15, -109}, new byte[]{-28, 105, -54, 32, 38, 74, -108, 16, 6, 80, -44, 108, 111, -69, 74, -30});
        Iterator it = list.iterator();
        while (it.hasNext()) {
            m4732((Member) it.next(), 50, interfaceC3675);
        }
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛳᛸ, reason: contains not printable characters */
    public static void m4738(C1037 c1037, InterfaceC3675 interfaceC3675) {
        AbstractC3234.m6206(new byte[]{40, -119, -40, -19, 29, 96, 117, 53, -21, -49, -14, -68, -30, -128, 27, -125, 67, -103, 35, -54, -54, -38, -11, 86, 111, -27, -86, -64, -6, 65, 68, 28}, new byte[]{69, 27, -97, 57, -21, -66, -95, 43, 48, -45, -41, -5, -91, 35, -85, -75});
        AbstractC3234.m6206(new byte[]{93, -2, 22, 35, -63, -30, 95, -112, -116, -112, -80, -127, 53, 24, 111, 49, -36, -88, 115, 32, -22, 55, 101, 18, 23, 114, 77, 100, -43, 19, -80, -49}, new byte[]{-66, -5, 87, 108, -2, 113, -18, -83, 3, -127, -89, -4, 86, -19, -5, 28});
        m4732(m4789(c1037), 50, interfaceC3675);
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛳᤝ, reason: contains not printable characters */
    public static void m4739(C2368 c2368, InterfaceC3675 interfaceC3675) {
        AbstractC3234.m6206(new byte[]{-100, 83, -74, 57, -56, 35, -100, -114, 70, -13, 114, 32, 16, -77, -108, -30, 5, -121, 5, 69, 126, 23, 25, -1, 68, -54, -66, -70, 67, -67, -8, 85}, new byte[]{-112, -47, -102, 82, -58, -51, 79, -126, -5, -9, 33, -78, 52, 33, 108, 48});
        c2368.getClass();
        AbstractC3234.m6206(new byte[]{-51, -78, -26, 61, -25, -113, -103, 8, -25, -119, -123, 80, -57, -111, -111, 22, 31, 6, 48, 15, 43, 104, -33, 100, -52, -118, 47, 28, -65, 126, 123, -45}, new byte[]{-8, -127, 120, 126, -3, 125, -115, -1, -39, -109, 18, -73, -78, -103, 13, -81});
        m4732(m4790(c2368), 50, interfaceC3675);
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛳᤞ, reason: contains not printable characters */
    public static void m4740(List list, InterfaceC3675 interfaceC3675) {
        AbstractC3234.m6206(new byte[]{9, -29, -17, 100, 96, 49, 13, -37, -61, -112, -66, 76, 2, 111, 15, -101, -88, -13, -59, 88, -93, -39, -67, -20, -75, 127, 54, -24, -58, -1, 106, -28}, new byte[]{-106, 45, 66, -18, 119, -29, -50, 4, 84, -21, -122, 121, 8, 96, -72, 98});
        list.getClass();
        AbstractC3234.m6206(new byte[]{-117, 18, 18, -56, -75, -65, 45, -98, -17, 62, -112, -52, 61, 1, 114, 120, 23, 113, 70, 46, -44, 82, 63, -116, 34, -28, -33, -31, 40, 123, -102, 2}, new byte[]{22, 18, 48, -63, 46, 105, -12, -97, -119, -29, 54, 33, 122, 94, -71, 23});
        Iterator it = list.iterator();
        while (it.hasNext()) {
            m4733((C0766) it.next(), interfaceC3675);
        }
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛳᲀ, reason: contains not printable characters */
    public static final C3465 m4741(Member member, int i, InterfaceC3676 interfaceC3676) {
        AbstractC3234.m6206(new byte[]{21, 24, 110, -21, -110, -14, -41, 37, -59, -116, -6, 24, -71, 113, -105, 126, 88, 5, -7, -81, 74, 3, 59, 41, -122, -30, -107, -2, -60, -99, 77, -69}, new byte[]{-50, 48, 119, 6, -90, -13, -69, -31, -76, -36, 109, 19, 99, -116, 36, -114});
        member.getClass();
        AbstractC3234.m6206(new byte[]{-8, 9, 10, -44, 126, -71, 73, -80, 67, 12, 67, 85, -75, 125, 40, -5, -54, 6, -82, -100, 124, -73, -89, 122, 7, 77, 3, 121, 22, -99, -121, -121}, new byte[]{33, -10, -69, 42, -96, 49, 48, 115, -57, -126, -5, 6, 45, -43, 45, 44});
        interfaceC3676.getClass();
        return AbstractC3683.m6760(member, i, interfaceC3676);
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛳᲁ, reason: contains not printable characters */
    public static final void m4742(C0766 c0766, InterfaceC3676 interfaceC3676) {
        AbstractC3234.m6206(new byte[]{-102, 84, -13, -98, 90, 21, -1, 100, -19, -51, 19, 46, 16, -100, 17, -13, -115, -42, 79, 123, -128, 79, 73, 115, 22, 35, 47, -96, 30, 97, 55, 7}, new byte[]{-97, 107, 64, -48, 51, -87, -32, 4, 70, 15, -46, 55, 85, 77, -32, 11});
        c0766.getClass();
        AbstractC3234.m6206(new byte[]{-66, 95, -68, 75, 43, 84, -112, -92, -43, 92, 118, -65, -33, -95, 123, 55, -29, 59, -77, -102, -55, -6, 77, -37, -84, 29, 110, 86, 126, 10, 5, -51}, new byte[]{-29, 40, 16, 113, -94, 70, -12, 55, 11, 62, 101, -10, -104, -18, 0, -120});
        m4741(m4787(c0766), 50, interfaceC3676);
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛳᲈ, reason: contains not printable characters */
    public static void m4744(List list, InterfaceC3676 interfaceC3676) {
        AbstractC3234.m6206(new byte[]{96, 97, 24, -15, -49, 71, -100, 51, -50, -32, -68, -56, -9, -120, -46, -94, -118, 85, -92, -113, -95, 45, 99, -10, 40, -65, 120, -38, -25, 89, 23, -27}, new byte[]{-65, 62, 2, -47, 123, 12, 71, 36, 72, -49, 28, 29, 91, 111, 36, -42});
        list.getClass();
        AbstractC3234.m6206(new byte[]{97, 22, -86, 6, 51, 74, 36, -20, 66, -126, -65, 10, -10, -107, -60, 11, 29, 62, -14, 117, 111, -14, 86, -68, -63, 97, 21, -79, -45, 12, -18, -124}, new byte[]{89, 28, -76, 120, -14, 32, 60, 16, -38, -102, 112, 35, 73, 90, 105, -74});
        Iterator it = list.iterator();
        while (it.hasNext()) {
            m4741((Member) it.next(), 50, interfaceC3676);
        }
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛴᛱ, reason: contains not printable characters */
    public static void m4745(C1037 c1037, InterfaceC3676 interfaceC3676) {
        AbstractC3234.m6206(new byte[]{-24, -85, -35, -13, 17, -25, -34, -22, 106, 45, 92, 18, 110, 44, -2, -28, 12, 24, 64, 60, -22, -83, -12, 35, -100, -30, 22, 40, -58, -40, -44, 114}, new byte[]{-82, -126, 119, -125, -75, -101, 45, 103, -123, 51, 108, 121, 85, 0, 121, -60});
        AbstractC3234.m6206(new byte[]{28, 20, 84, -62, -94, -71, 66, 108, -31, 97, 116, -94, 110, -64, -13, 36, 109, 99, -15, -21, -84, -110, -32, 96, -34, -80, -34, -57, 56, 32, -65, 37}, new byte[]{70, 94, -91, 110, 116, -85, -40, -51, -55, 77, -33, 24, 106, -41, 82, 57});
        m4741(m4789(c1037), 50, interfaceC3676);
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛴᛲ, reason: contains not printable characters */
    public static void m4746(C2368 c2368, InterfaceC3676 interfaceC3676) {
        AbstractC3234.m6206(new byte[]{-63, -60, 22, 65, -83, 117, 56, 125, -76, 12, -46, -103, -84, 4, 127, 28, 22, 111, 102, -30, -123, 76, 49, 21, 92, -14, -64, 17, -30, -78, 12, -122}, new byte[]{-18, 45, -76, -61, -108, -79, -78, -43, -34, 35, -17, -106, -112, 27, -85, 66});
        c2368.getClass();
        AbstractC3234.m6206(new byte[]{76, 109, -35, -117, -19, -26, 120, 69, 85, 69, 18, 68, 42, -7, 34, 11, -7, 108, -118, -16, 25, -123, -49, 54, 96, 36, -64, -53, -33, -46, 47, 7}, new byte[]{127, 28, -9, -90, -19, 85, -66, 45, -28, -43, -15, 23, -28, -97, 117, 88});
        m4741(m4790(c2368), 50, interfaceC3676);
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛴᛳ, reason: contains not printable characters */
    public static void m4747(Class cls, InterfaceC3676 interfaceC3676) {
        AbstractC3234.m6206(new byte[]{-106, -77, -82, -16, 46, -125, -49, 111, -11, 91, 121, 74, -48, 98, -121, 112, -128, 86, 58, -111, -27, -113, -87, 69, -6, -84, 124, -60, 42, -15, 32, -24}, new byte[]{-32, 6, -72, -62, -96, 24, -33, 24, 78, -29, 76, -101, 115, -44, -89, -23});
        cls.getClass();
        AbstractC3234.m6206(new byte[]{41, -77, -84, -55, 6, 57, 87, 79, -74, -95, 105, -65, 115, 121, -50, -37, 56, 12, 80, 26, -112, -74, 22, -123, -77, 50, -57, -15, 68, 50, 101, -84}, new byte[]{98, 44, 76, 34, 110, 112, -24, -20, -34, -91, -29, 121, -112, 97, 55, -6});
        AbstractC3683.m6763(cls, interfaceC3676);
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛴᛴ, reason: contains not printable characters */
    public static void m4748(Class cls, String str, InterfaceC3676 interfaceC3676) {
        AbstractC3234.m6206(new byte[]{-3, 60, 69, -47, -43, 7, 78, -109, 80, 7, 86, -102, 27, 65, -60, 95, 90, -49, 55, 28, 36, -13, -56, -7, 0, -72, -19, -53, -63, -53, 109, 121}, new byte[]{-91, 121, 126, 110, 65, -63, 99, 99, -108, -74, -108, 24, -20, -37, -89, -2});
        AbstractC3234.m6206(new byte[]{-32, -106, -71, -18, 67, -57, 22, 4, 99, -31, 22, 70, 96, 100, 127, 67, -85, -121, -106, -39, -81, 85, 36, 125, 68, 60, -12, 116, -15, -3, -124, -124}, new byte[]{-121, -1, -89, 120, -85, -50, -34, -82, -101, 25, -79, -50, 18, -101, -2, -65});
        AbstractC3234.m6206(new byte[]{34, 3, -112, -78, 62, -42, 27, -5, -9, 103, 118, 116, 102, -123, 126, -83, 77, 127, 71, -4, -102, 55, -57, -106, 117, -56, -41, 108, -107, 18, 84, -99}, new byte[]{81, 116, 36, 91, -37, -111, 28, -50, -34, -116, 51, 14, 125, 111, 65, -44});
        C2373 c2373M5224 = C2373.m5224(cls);
        c2373M5224.f8195 = str;
        c2373M5224.m1460();
        for (Method method : c2373M5224.f2428) {
            method.getClass();
            m4741(method, 50, interfaceC3676);
        }
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛴᛵ, reason: contains not printable characters */
    public static void m4749(Class cls, InterfaceC3676 interfaceC3676) {
        AbstractC3234.m6206(new byte[]{76, -61, -23, 58, -8, 89, -66, 106, -47, 73, -45, 47, -44, 3, -3, -9, -126, -92, -21, -33, -106, 59, 101, -109, 1, 82, -16, -15, 51, -34, 39, -44}, new byte[]{28, -8, -80, 68, -65, 82, -37, 69, -60, -95, -110, -22, -36, 3, 56, -76});
        AbstractC3234.m6206(new byte[]{-106, -36, 35, -67, 116, 41, 16, -23, 127, 124, -22, -116, -39, 118, -52, 21, -98, 33, -87, 78, 36, 8, -72, 83, 15, -95, -60, -74, 61, -92, 7, -88}, new byte[]{114, -28, 111, -44, -33, 72, -18, -39, 76, 6, -62, 46, -75, 49, -16, 93});
        Method[] declaredMethods = cls.getDeclaredMethods();
        AbstractC3234.m6206(new byte[]{-104, 114, 72, -28, 23, 9, -19, 92, -18, -16, -65, -92, -123, -80, -124, 35, -83, -78, -23, -42, 86, -94, 82, 111, -30, 100, -112, 11, -98, 21, 55, -11, 5, -9, 89, 32, 97, 96, 47, 42, -78, 6, -97, -125, -60, 119, -35, 117}, new byte[]{-92, -31, -68, -65, -62, -41, 58, 24, 113, -91, -58, -99, -91, 83, 116, 53});
        declaredMethods.getClass();
        ArrayList<Method> arrayList = new ArrayList();
        for (Method method : declaredMethods) {
            if (!Modifier.isAbstract(method.getModifiers()) && !Modifier.isInterface(method.getModifiers())) {
                arrayList.add(method);
            }
        }
        for (Method method2 : arrayList) {
            method2.getClass();
            m4741(method2, 50, interfaceC3676);
        }
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛴᛶ, reason: contains not printable characters */
    public static void m4750(ArrayList arrayList, InterfaceC3676 interfaceC3676) {
        AbstractC3234.m6206(new byte[]{33, 120, -69, -85, -119, -128, -109, 123, -123, -122, 62, -92, 127, 11, -104, -63, -46, 14, 29, -87, 124, -41, 94, -126, 122, -92, -95, -116, -74, -122, 99, -121}, new byte[]{-15, -18, 102, -29, 11, 6, -109, -97, 60, -106, -45, -41, 65, -35, -52, -106});
        AbstractC3234.m6206(new byte[]{-126, -90, -82, -45, 32, -73, -99, -59, 33, 114, 90, -33, 45, -10, 108, -35, 71, 37, 62, 27, 46, -43, 118, -69, -78, 78, 39, -6, 10, -5, 127, -90}, new byte[]{56, -40, 115, 113, -122, -8, 22, 116, -34, 113, -57, -62, -46, 106, 9, -60});
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C2371 c2371 = (C2371) it.next();
            AbstractC3234.m6206(new byte[]{-1, 37, -73, 91, 121, -114, 93, -2, 27, -25, 9, -91, -118, -64, -95, -73, -37, 61, -56, -65, -33, 102, -99, 45, -119, -57, 112, 90, -102, 103, 121, 16}, new byte[]{36, -127, -110, 27, 40, 27, 37, 25, -125, 16, 58, -90, 27, -103, 1, -40});
            c2371.getClass();
            AbstractC3234.m6206(new byte[]{-93, 55, -20, 95, -104, -67, -34, -54, 48, 58, -49, 77, 27, -103, -61, -32, 33, 44, 74, 52, 121, -52, 113, -112, -20, -3, 20, -41, -35, 75, 54, 122}, new byte[]{-42, 28, -67, -101, 102, 72, 41, -23, -56, 118, 11, 116, 41, -57, -74, 44});
            m4741(m4791(c2371), 50, interfaceC3676);
        }
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛴᛷ, reason: contains not printable characters */
    public static final Object m4751(Member member, Object obj, Object... objArr) {
        AbstractC3234.m6206(new byte[]{-97, -87, -113, 110, 19, 18, -60, -33, 10, 92, -64, 113, -110, 33, 19, 1, -7, 7, 72, -10, -102, -21, -33, -126, 124, -15, -51, -73, -86, 58, 102, -86}, new byte[]{59, 37, -128, 116, 51, -96, 68, -32, 108, -88, -79, -10, 30, -112, -88, -5});
        AbstractC3234.m6206(new byte[]{12, -43, -106, 109, -124, -53, 77, -40, -65, 75, 112, -55, -69, 61, -41, 99, -58, -15, 88, -102, -33, 14, -47, 81, 95, 53, 93, -105, 74, 59, -27, 61}, new byte[]{-105, 77, 82, -92, -89, 41, 20, 127, 99, 71, -45, 91, -83, -35, 3, 88});
        return AbstractC1758.m4031(member, obj, objArr);
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛴᛸ, reason: contains not printable characters */
    public static void m4752(SharedPreferencesC1298 sharedPreferencesC1298) {
        long j;
        String str = sharedPreferencesC1298.f5251;
        StringBuilder sb = new StringBuilder();
        String str2 = sharedPreferencesC1298.f5252;
        File file = new File(str, AbstractC0146.m898(sb, str2, ".kva"));
        File file2 = new File(str, str2 + ".kvb");
        try {
            if (AbstractC1583.m3710(file) && AbstractC1583.m3710(file2)) {
                RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
                RandomAccessFile randomAccessFile2 = new RandomAccessFile(file2, "rw");
                long length = randomAccessFile.length();
                long length2 = randomAccessFile2.length();
                sharedPreferencesC1298.f5269 = randomAccessFile.getChannel();
                sharedPreferencesC1298.f5270 = randomAccessFile2.getChannel();
                try {
                    FileChannel fileChannel = sharedPreferencesC1298.f5269;
                    FileChannel.MapMode mapMode = FileChannel.MapMode.READ_WRITE;
                    MappedByteBuffer map = fileChannel.map(mapMode, 0L, length > 0 ? length : SharedPreferencesC1298.f5250);
                    sharedPreferencesC1298.f5271 = map;
                    ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                    map.order(byteOrder);
                    FileChannel fileChannel2 = sharedPreferencesC1298.f5270;
                    if (length2 > 0) {
                        j = length2;
                    } else {
                        j = SharedPreferencesC1298.f5250;
                        fileChannel2 = fileChannel2;
                    }
                    MappedByteBuffer map2 = fileChannel2.map(mapMode, 0L, j);
                    sharedPreferencesC1298.f5272 = map2;
                    map2.order(byteOrder);
                    sharedPreferencesC1298.f5259 = new C0272(sharedPreferencesC1298.f5271.capacity());
                    if (length == 0 && length2 == 0) {
                        sharedPreferencesC1298.f5255 = 12;
                        return;
                    } else {
                        m4759(sharedPreferencesC1298, length, length2);
                        return;
                    }
                } catch (IOException e) {
                    Log.e("FastKV", str2, e);
                    m4783(sharedPreferencesC1298);
                    m4795(sharedPreferencesC1298, file, file2);
                    return;
                }
            }
            Log.e("FastKV", str2, new Exception("open file failed"));
            m4783(sharedPreferencesC1298);
        } catch (Exception e2) {
            Log.e("FastKV", str2, e2);
            m4774(sharedPreferencesC1298);
            m4783(sharedPreferencesC1298);
        }
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛴᤝ, reason: contains not printable characters */
    public static boolean m4753(SharedPreferencesC1298 sharedPreferencesC1298) {
        String str = sharedPreferencesC1298.f5251;
        StringBuilder sb = new StringBuilder();
        String str2 = sharedPreferencesC1298.f5252;
        File file = new File(str, AbstractC0146.m898(sb, str2, ".kvc"));
        File file2 = new File(str, str2 + ".tmp");
        boolean z = false;
        try {
            if (!file.exists()) {
                file = file2.exists() ? file2 : null;
            }
            if (file != null) {
                if (!m4754(sharedPreferencesC1298, file)) {
                    m4774(sharedPreferencesC1298);
                    m4717(sharedPreferencesC1298);
                    return false;
                }
                if (sharedPreferencesC1298.f5274 == 0) {
                    if (!m4800(sharedPreferencesC1298, sharedPreferencesC1298.f5259)) {
                        sharedPreferencesC1298.f5274 = 1;
                        return false;
                    }
                    C2260.m5082(sharedPreferencesC1298, "recover from c file");
                    try {
                        m4717(sharedPreferencesC1298);
                        return true;
                    } catch (Exception e) {
                        e = e;
                        z = true;
                        Log.e("FastKV", str2, e);
                        return z;
                    }
                }
            } else if (sharedPreferencesC1298.f5274 != 0) {
                File file3 = new File(str, str2 + ".kva");
                File file4 = new File(str, str2 + ".kvb");
                if (file3.exists() && file4.exists()) {
                    m4795(sharedPreferencesC1298, file3, file4);
                }
            }
            return false;
        } catch (Exception e2) {
            e = e2;
        }
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛴᤞ, reason: contains not printable characters */
    public static boolean m4754(SharedPreferencesC1298 sharedPreferencesC1298, File file) {
        long length = file.length();
        if (length != 0 && length < 268435456) {
            int i = (int) length;
            int iM4724 = m4724(SharedPreferencesC1298.f5250, i);
            C0272 c0272 = sharedPreferencesC1298.f5259;
            if (c0272 == null || ((byte[]) c0272.f2024).length != iM4724) {
                c0272 = new C0272(new byte[iM4724], 0);
                sharedPreferencesC1298.f5259 = c0272;
            } else {
                c0272.f2022 = 0;
            }
            AbstractC1583.m3712(file, (byte[]) c0272.f2024, i);
            int iM1151 = c0272.m1151();
            if (iM1151 >= 0) {
                int i2 = (-1073741825) & iM1151;
                boolean z = (iM1151 & 1073741824) != 0;
                long jM1153 = c0272.m1153();
                sharedPreferencesC1298.f5255 = i2 + 12;
                if (i2 >= 0 && i2 <= i - 12 && jM1153 == c0272.m1150(12, i2) && AbstractC0344.m1357(sharedPreferencesC1298, z)) {
                    sharedPreferencesC1298.f5256 = jM1153;
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛴᲀ, reason: contains not printable characters */
    public static final Method m4755(Class cls, String str, Class... clsArr) {
        AbstractC3234.m6206(new byte[]{-14, -122, -41, 55, 116, 73, -30, 3, 65, 93, -122, -26, 70, -128, -100, -81, 61, -22, 61, 0, -85, 90, 57, 15, 60, 65, 43, -20, 33, -115, -87, -45}, new byte[]{-37, 94, 44, 58, 38, 9, -63, -51, -17, -41, 69, -85, 103, 14, -103, -22});
        cls.getClass();
        AbstractC3234.m6206(new byte[]{72, 96, 121, 34, -19, 6, -7, 22, 48, -44, -98, -31, -4, 32, 29, -118, 127, 59, -73, -89, -84, -26, 33, -60, -89, -64, 0, -14, 17, 57, 115, 115}, new byte[]{121, 47, 125, 80, 48, -97, -46, -114, 69, -93, 108, -33, 6, 65, -72, -42});
        str.getClass();
        AbstractC3234.m6206(new byte[]{-65, -52, 93, 36, -10, 93, 33, -40, 45, 1, 118, -85, 102, 22, -87, 6, 101, -12, 80, 23, -56, 64, -109, 46, 89, 122, -55, 24, 42, 46, -66, -28}, new byte[]{-10, 62, -36, -40, 77, 106, 69, -35, 104, -53, 122, 44, -72, 120, -78, 46});
        C3684 c3684M3726 = AbstractC1584.m3726(cls);
        c3684M3726.f12041 = str;
        c3684M3726.m6779((Class[]) Arrays.copyOf(clsArr, clsArr.length));
        Method methodM6774 = c3684M3726.m6774();
        AbstractC3234.m6206(new byte[]{-54, -26, -8, 48, 105, 86, -13, 71, -61, -41, -48, 14, 76, 28, -38, -62, 36, -47, 91, -97, -78, 14, -65, 100, 101, 96, -122, 114, -71, -75, -114, -122}, new byte[]{115, 80, -71, 58, -6, 96, 73, 69, 0, 21, -91, 24, 2, -50, -38, 7});
        methodM6774.getClass();
        return methodM6774;
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛴᲁ, reason: contains not printable characters */
    public static final Method m4756(Class cls, InterfaceC1535 interfaceC1535) {
        AbstractC3234.m6206(new byte[]{-69, 8, -57, -78, 59, 33, -57, -23, -93, -114, -42, -7, 116, 52, 98, 45, 54, 56, 91, -85, -109, 70, 83, -82, -28, 83, 111, 12, -45, 88, -76, -100}, new byte[]{23, -100, -113, -48, -28, 55, -116, 20, 52, 115, 17, -24, 99, -107, -10, -51});
        cls.getClass();
        AbstractC3234.m6206(new byte[]{-62, -20, -65, -7, -115, 39, 83, -92, 47, 112, -93, 114, 111, 35, 108, 99, 102, 125, 113, 0, 96, -35, -78, 116, 44, -126, -2, -108, 16, 2, 117, 83}, new byte[]{13, 59, 6, 95, -82, 72, 8, -68, 60, -33, 121, -74, 43, -108, -84, -38});
        C2373 c2373M5224 = C2373.m5224(cls);
        interfaceC1535.invoke(c2373M5224);
        Member memberM1461 = c2373M5224.m1461();
        AbstractC3234.m6206(new byte[]{97, -53, 54, -31, 88, 28, -48, 113, -125, 78, -116, 34, 17, -66, 102, 53, -72, -102, 81, -79, 94, -106, 54, -106, -100, -55, -19, -72, -10, -43, 33, -7}, new byte[]{-76, -115, -113, -52, -23, 64, 81, -47, 126, 52, 119, 55, 30, -103, 118, -93});
        memberM1461.getClass();
        return (Method) memberM1461;
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛴᲇ, reason: contains not printable characters */
    public static final List m4757(Class cls, InterfaceC1535 interfaceC1535) {
        AbstractC3234.m6206(new byte[]{-70, -89, 45, 2, -48, -118, -5, -107, 87, -94, 97, 127, 83, 90, 91, 1, 83, -101, -57, -82, 71, -63, -60, -10, 60, 101, -15, 45, -67, -39, -65, -69}, new byte[]{-32, 63, -123, 91, 69, 2, 38, -81, 28, 57, -33, -77, 92, 91, 52, -104});
        cls.getClass();
        AbstractC3234.m6206(new byte[]{50, 32, -11, -52, -44, 66, -28, -54, 74, -104, 43, 120, 61, 38, -103, 1, -55, 110, -13, 35, -16, -26, -67, -68, 88, 125, 39, -11, 124, -35, 117, 119}, new byte[]{-75, 0, 54, -79, -59, 19, 16, 31, -4, 45, 57, 119, 103, -96, 85, -92});
        C2373 c2373M5224 = C2373.m5224(cls);
        interfaceC1535.invoke(c2373M5224);
        c2373M5224.m1460();
        List list = c2373M5224.f2428;
        AbstractC3234.m6206(new byte[]{99, 105, 44, 29, -4, 20, 61, 19, -42, 9, -78, -104, 10, 51, 94, -79, 3, 101, 53, -70, 111, 52, -18, 121, 99, 97, -14, -11, 126, 74, -77, 57}, new byte[]{122, 91, -33, 77, -118, 53, 96, 69, 39, 39, -57, 79, -79, -122, 101, -110});
        list.getClass();
        return list;
    }

    /* JADX WARN: Code duplicated, block: B:108:0x0064 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:109:0x006a A[EDGE_INSN: B:109:0x006a->B:22:0x006a BREAK  A[LOOP:2: B:16:0x004c->B:20:0x005d], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:15:0x0047  */
    /* JADX WARN: Code duplicated, block: B:17:0x004e  */
    /* JADX WARN: Code duplicated, block: B:20:0x005d A[LOOP:2: B:16:0x004c->B:20:0x005d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:51:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:54:0x0105  */
    /* JADX WARN: Code duplicated, block: B:56:0x010e  */
    /* JADX WARN: Code duplicated, block: B:58:0x0116  */
    /* JADX WARN: Code duplicated, block: B:59:0x011c  */
    /* JADX WARN: Code duplicated, block: B:61:0x0124  */
    /* JADX WARN: Code duplicated, block: B:63:0x012d  */
    /* JADX WARN: Code duplicated, block: B:65:0x0136  */
    /* JADX WARN: Code duplicated, block: B:66:0x013b  */
    /* JADX WARN: Code duplicated, block: B:68:0x0143  */
    /* JADX WARN: Code duplicated, block: B:69:0x0149  */
    /* JADX WARN: Code duplicated, block: B:71:0x0151  */
    /* JADX WARN: Code duplicated, block: B:72:0x0157  */
    /* JADX WARN: Code duplicated, block: B:74:0x015f  */
    /* JADX WARN: Code duplicated, block: B:75:0x0165  */
    /* JADX WARN: Code duplicated, block: B:77:0x016d  */
    /* JADX WARN: Code duplicated, block: B:78:0x0175  */
    /* JADX WARN: Code duplicated, block: B:80:0x017d  */
    /* JADX WARN: Code duplicated, block: B:81:0x0183  */
    /* JADX WARN: Code duplicated, block: B:83:0x018c  */
    /* JADX WARN: Code duplicated, block: B:84:0x0193  */
    /* JADX WARN: Code duplicated, block: B:86:0x019b  */
    /* JADX WARN: Code duplicated, block: B:87:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:89:0x01aa  */
    /* JADX INFO: renamed from: ᛱᛱᛱᛵᛴ, reason: contains not printable characters */
    public static C0541 m4758(C1634 c1634) {
        int i;
        int length;
        int length2;
        int i2;
        String string;
        String string2;
        C1634 c1635 = c1634;
        c1635.getClass();
        int size = c1635.size();
        int i3 = 0;
        boolean z = true;
        String str = null;
        boolean z2 = false;
        boolean z3 = false;
        int iM6817 = -1;
        int iM6818 = -1;
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
        int iM6819 = -1;
        int iM68110 = -1;
        boolean z7 = false;
        boolean z8 = false;
        boolean z9 = false;
        while (i3 < size) {
            String strM3788 = c1635.m3788(i3);
            String strM3790 = c1635.m3790(i3);
            if (strM3788.equalsIgnoreCase("Cache-Control")) {
                if (str == null) {
                    str = strM3790;
                }
                i = 0;
                while (i < strM3790.length()) {
                    length = strM3790.length();
                    length2 = i;
                    while (true) {
                        if (length2 < length) {
                            i2 = size;
                            length2 = strM3790.length();
                            break;
                        }
                        i2 = size;
                        if (AbstractC3244.m6217("=,;", strM3790.charAt(length2))) {
                            break;
                        }
                        length2++;
                        size = i2;
                    }
                    string = AbstractC3244.m6235(strM3790.substring(i, length2)).toString();
                    if (length2 != strM3790.length() || strM3790.charAt(length2) == ',' || strM3790.charAt(length2) == ';') {
                        i = length2 + 1;
                        string2 = null;
                    } else {
                        int length3 = length2 + 1;
                        byte[] bArr = AbstractC3714.f12097;
                        int length4 = strM3790.length();
                        while (true) {
                            if (length3 < length4) {
                                char cCharAt = strM3790.charAt(length3);
                                if (cCharAt != ' ' && cCharAt != '\t') {
                                    break;
                                }
                                length3++;
                            } else {
                                length3 = strM3790.length();
                                break;
                            }
                        }
                        if (length3 >= strM3790.length() || strM3790.charAt(length3) != '\"') {
                            int length5 = strM3790.length();
                            int length6 = length3;
                            while (true) {
                                if (length6 >= length5) {
                                    length6 = strM3790.length();
                                    break;
                                }
                                int i4 = length5;
                                if (AbstractC3244.m6217(",;", strM3790.charAt(length6))) {
                                    break;
                                }
                                length6++;
                                length5 = i4;
                            }
                            int i5 = length6;
                            string2 = AbstractC3244.m6235(strM3790.substring(length3, length6)).toString();
                            i = i5;
                        } else {
                            int i6 = length3 + 1;
                            int iM6220 = AbstractC3244.m6220('\"', i6, 4, strM3790);
                            string2 = strM3790.substring(i6, iM6220);
                            i = iM6220 + 1;
                        }
                    }
                    if ("no-cache".equalsIgnoreCase(string)) {
                        z2 = true;
                    } else if ("no-store".equalsIgnoreCase(string)) {
                        z3 = true;
                    } else if ("max-age".equalsIgnoreCase(string)) {
                        iM6817 = AbstractC3714.m6817(string2, -1);
                    } else if ("s-maxage".equalsIgnoreCase(string)) {
                        iM6818 = AbstractC3714.m6817(string2, -1);
                    } else if ("private".equalsIgnoreCase(string)) {
                        z4 = true;
                    } else if ("public".equalsIgnoreCase(string)) {
                        z5 = true;
                    } else if ("must-revalidate".equalsIgnoreCase(string)) {
                        z6 = true;
                    } else if ("max-stale".equalsIgnoreCase(string)) {
                        iM6819 = AbstractC3714.m6817(string2, Integer.MAX_VALUE);
                    } else if ("min-fresh".equalsIgnoreCase(string)) {
                        iM68110 = AbstractC3714.m6817(string2, -1);
                    } else if ("only-if-cached".equalsIgnoreCase(string)) {
                        z7 = true;
                    } else if ("no-transform".equalsIgnoreCase(string)) {
                        z8 = true;
                    } else if ("immutable".equalsIgnoreCase(string)) {
                        z9 = true;
                    }
                    size = i2;
                }
                i3++;
                c1635 = c1634;
                size = size;
            } else {
                if (strM3788.equalsIgnoreCase("Pragma")) {
                }
                i3++;
                c1635 = c1634;
                size = size;
            }
            z = false;
            i = 0;
            while (i < strM3790.length()) {
                length = strM3790.length();
                length2 = i;
                while (true) {
                    if (length2 < length) {
                        i2 = size;
                        length2 = strM3790.length();
                        break;
                    }
                    i2 = size;
                    if (AbstractC3244.m6217("=,;", strM3790.charAt(length2))) {
                        break;
                        break;
                    }
                    length2++;
                    size = i2;
                }
                string = AbstractC3244.m6235(strM3790.substring(i, length2)).toString();
                if (length2 != strM3790.length()) {
                    i = length2 + 1;
                    string2 = null;
                } else {
                    i = length2 + 1;
                    string2 = null;
                }
                if ("no-cache".equalsIgnoreCase(string)) {
                    z2 = true;
                } else if ("no-store".equalsIgnoreCase(string)) {
                    z3 = true;
                } else if ("max-age".equalsIgnoreCase(string)) {
                    iM6817 = AbstractC3714.m6817(string2, -1);
                } else if ("s-maxage".equalsIgnoreCase(string)) {
                    iM6818 = AbstractC3714.m6817(string2, -1);
                } else if ("private".equalsIgnoreCase(string)) {
                    z4 = true;
                } else if ("public".equalsIgnoreCase(string)) {
                    z5 = true;
                } else if ("must-revalidate".equalsIgnoreCase(string)) {
                    z6 = true;
                } else if ("max-stale".equalsIgnoreCase(string)) {
                    iM6819 = AbstractC3714.m6817(string2, Integer.MAX_VALUE);
                } else if ("min-fresh".equalsIgnoreCase(string)) {
                    iM68110 = AbstractC3714.m6817(string2, -1);
                } else if ("only-if-cached".equalsIgnoreCase(string)) {
                    z7 = true;
                } else if ("no-transform".equalsIgnoreCase(string)) {
                    z8 = true;
                } else if ("immutable".equalsIgnoreCase(string)) {
                    z9 = true;
                }
                size = i2;
            }
            i3++;
            c1635 = c1634;
            size = size;
        }
        return new C0541(z2, z3, iM6817, iM6818, z4, z5, z6, iM6819, iM68110, z7, z8, z9, !z ? null : str);
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛵᛵ, reason: contains not printable characters */
    public static void m4759(SharedPreferencesC1298 sharedPreferencesC1298, long j, long j2) {
        long j3;
        MappedByteBuffer mappedByteBuffer = sharedPreferencesC1298.f5271;
        String str = sharedPreferencesC1298.f5252;
        int i = mappedByteBuffer.getInt();
        int i2 = i & (-1073741825);
        boolean z = (i & 1073741824) != 0;
        long j4 = sharedPreferencesC1298.f5271.getLong();
        int i3 = sharedPreferencesC1298.f5272.getInt();
        int i4 = (-1073741825) & i3;
        boolean z2 = (1073741824 & i3) != 0;
        long j5 = sharedPreferencesC1298.f5272.getLong();
        if (i2 < 0) {
            j3 = 12;
        } else if (i2 <= j - 12) {
            sharedPreferencesC1298.f5255 = i2 + 12;
            sharedPreferencesC1298.f5271.rewind();
            j3 = 12;
            sharedPreferencesC1298.f5271.get((byte[]) sharedPreferencesC1298.f5259.f2024, 0, sharedPreferencesC1298.f5255);
            if (j4 == sharedPreferencesC1298.f5259.m1150(12, i2) && AbstractC0344.m1357(sharedPreferencesC1298, z)) {
                sharedPreferencesC1298.f5256 = j4;
                if (j == j2) {
                    byte[] bArr = new byte[sharedPreferencesC1298.f5255];
                    sharedPreferencesC1298.f5272.rewind();
                    sharedPreferencesC1298.f5272.get(bArr, 0, sharedPreferencesC1298.f5255);
                    byte[] bArr2 = (byte[]) sharedPreferencesC1298.f5259.f2024;
                    for (int i5 = 0; i5 < sharedPreferencesC1298.f5255; i5++) {
                        if (bArr2[i5] == bArr[i5]) {
                        }
                    }
                    return;
                }
                Log.w("FastKV", str, new Exception("B file error"));
                m4715(sharedPreferencesC1298, sharedPreferencesC1298.f5271, sharedPreferencesC1298.f5272, sharedPreferencesC1298.f5255);
                return;
            }
        } else {
            j3 = 12;
        }
        if (i4 >= 0 && i4 <= j2 - j3) {
            sharedPreferencesC1298.f5257.clear();
            sharedPreferencesC1298.f5265 = 0;
            sharedPreferencesC1298.f5266.clear();
            sharedPreferencesC1298.f5255 = i4 + 12;
            if (((byte[]) sharedPreferencesC1298.f5259.f2024).length != sharedPreferencesC1298.f5272.capacity()) {
                sharedPreferencesC1298.f5259 = new C0272(sharedPreferencesC1298.f5272.capacity());
            }
            sharedPreferencesC1298.f5272.rewind();
            sharedPreferencesC1298.f5272.get((byte[]) sharedPreferencesC1298.f5259.f2024, 0, sharedPreferencesC1298.f5255);
            if (j5 == sharedPreferencesC1298.f5259.m1150(12, i4) && AbstractC0344.m1357(sharedPreferencesC1298, z2)) {
                Log.w("FastKV", str, new Exception("A file error"));
                m4715(sharedPreferencesC1298, sharedPreferencesC1298.f5272, sharedPreferencesC1298.f5271, sharedPreferencesC1298.f5255);
                sharedPreferencesC1298.f5256 = j5;
                return;
            }
        }
        C2260.m5077(sharedPreferencesC1298, "both files error");
        m4711(sharedPreferencesC1298);
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛵᛶ, reason: contains not printable characters */
    public static int[] m4760(ByteArrayInputStream byteArrayInputStream, int i) {
        int[] iArr = new int[i];
        int iM3689 = 0;
        for (int i2 = 0; i2 < i; i2++) {
            iM3689 += (int) AbstractC1582.m3689(byteArrayInputStream, 2);
            iArr[i2] = iM3689;
        }
        return iArr;
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛵᛷ, reason: contains not printable characters */
    public static C1039[] m4761(FileInputStream fileInputStream, byte[] bArr, byte[] bArr2, C1039[] c1039Arr) throws IOException {
        byte[] bArr3 = C2260.f7906;
        if (!Arrays.equals(bArr, bArr3)) {
            if (!Arrays.equals(bArr, C2260.f7907)) {
                C2479.m5392("Unsupported meta version");
                return null;
            }
            int iM3689 = (int) AbstractC1582.m3689(fileInputStream, 2);
            byte[] bArrM3688 = AbstractC1582.m3688(fileInputStream, (int) AbstractC1582.m3689(fileInputStream, 4), (int) AbstractC1582.m3689(fileInputStream, 4));
            if (fileInputStream.read() > 0) {
                C2479.m5392("Content found after the end of file");
                return null;
            }
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrM3688);
            try {
                C1039[] c1039ArrM4763 = m4763(byteArrayInputStream, bArr2, iM3689, c1039Arr);
                byteArrayInputStream.close();
                return c1039ArrM4763;
            } catch (Throwable th) {
                try {
                    byteArrayInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        if (Arrays.equals(C2260.f7901, bArr2)) {
            C2479.m5392("Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher");
            return null;
        }
        if (!Arrays.equals(bArr, bArr3)) {
            C2479.m5392("Unsupported meta version");
            return null;
        }
        int iM36810 = (int) AbstractC1582.m3689(fileInputStream, 1);
        byte[] bArrM3689 = AbstractC1582.m3688(fileInputStream, (int) AbstractC1582.m3689(fileInputStream, 4), (int) AbstractC1582.m3689(fileInputStream, 4));
        if (fileInputStream.read() > 0) {
            C2479.m5392("Content found after the end of file");
            return null;
        }
        ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(bArrM3689);
        try {
            C1039[] c1039ArrM4762 = m4762(byteArrayInputStream2, iM36810, c1039Arr);
            byteArrayInputStream2.close();
            return c1039ArrM4762;
        } catch (Throwable th3) {
            try {
                byteArrayInputStream2.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛵᛸ, reason: contains not printable characters */
    public static C1039[] m4762(ByteArrayInputStream byteArrayInputStream, int i, C1039[] c1039Arr) {
        if (byteArrayInputStream.available() == 0) {
            return new C1039[0];
        }
        if (i != c1039Arr.length) {
            C2479.m5392("Mismatched number of dex files found in metadata");
            return null;
        }
        String[] strArr = new String[i];
        int[] iArr = new int[i];
        for (int i2 = 0; i2 < i; i2++) {
            int iM3689 = (int) AbstractC1582.m3689(byteArrayInputStream, 2);
            iArr[i2] = (int) AbstractC1582.m3689(byteArrayInputStream, 2);
            strArr[i2] = new String(AbstractC1582.m3687(byteArrayInputStream, iM3689), StandardCharsets.UTF_8);
        }
        for (int i3 = 0; i3 < i; i3++) {
            C1039 c1039 = c1039Arr[i3];
            if (!c1039.f4449.equals(strArr[i3])) {
                C2479.m5392("Order of dexfiles in metadata did not match baseline");
                return null;
            }
            int i4 = iArr[i3];
            c1039.f4452 = i4;
            c1039.f4455 = m4760(byteArrayInputStream, i4);
        }
        return c1039Arr;
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛵᤝ, reason: contains not printable characters */
    public static C1039[] m4763(ByteArrayInputStream byteArrayInputStream, byte[] bArr, int i, C1039[] c1039Arr) throws IOException {
        C1039 c1039;
        if (byteArrayInputStream.available() == 0) {
            return new C1039[0];
        }
        if (i != c1039Arr.length) {
            C2479.m5392("Mismatched number of dex files found in metadata");
            return null;
        }
        for (int i2 = 0; i2 < i; i2++) {
            AbstractC1582.m3689(byteArrayInputStream, 2);
            String str = new String(AbstractC1582.m3687(byteArrayInputStream, (int) AbstractC1582.m3689(byteArrayInputStream, 2)), StandardCharsets.UTF_8);
            long jM3689 = AbstractC1582.m3689(byteArrayInputStream, 4);
            int iM3689 = (int) AbstractC1582.m3689(byteArrayInputStream, 2);
            if (c1039Arr.length <= 0) {
                c1039 = null;
                break;
            }
            int iIndexOf = str.indexOf("!");
            if (iIndexOf < 0) {
                iIndexOf = str.indexOf(":");
            }
            String strSubstring = iIndexOf > 0 ? str.substring(iIndexOf + 1) : str;
            int i3 = 0;
            while (true) {
                if (i3 >= c1039Arr.length) {
                    c1039 = null;
                    break;
                }
                if (c1039Arr[i3].f4449.equals(strSubstring)) {
                    c1039 = c1039Arr[i3];
                    break;
                }
                i3++;
            }
            if (c1039 == null) {
                C2479.m5392("Missing profile key: ".concat(str));
                return null;
            }
            c1039.f4451 = jM3689;
            int[] iArrM4760 = m4760(byteArrayInputStream, iM3689);
            if (Arrays.equals(bArr, C2260.f7905)) {
                c1039.f4452 = iM3689;
                c1039.f4455 = iArrM4760;
            }
        }
        return c1039Arr;
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛵᤞ, reason: contains not printable characters */
    public static C1039[] m4764(FileInputStream fileInputStream, byte[] bArr, String str) throws IOException {
        if (!Arrays.equals(bArr, C2260.f7902)) {
            C2479.m5392("Unsupported version");
            return null;
        }
        int iM3689 = (int) AbstractC1582.m3689(fileInputStream, 1);
        byte[] bArrM3688 = AbstractC1582.m3688(fileInputStream, (int) AbstractC1582.m3689(fileInputStream, 4), (int) AbstractC1582.m3689(fileInputStream, 4));
        if (fileInputStream.read() > 0) {
            C2479.m5392("Content found after the end of file");
            return null;
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrM3688);
        try {
            C1039[] c1039ArrM4765 = m4765(byteArrayInputStream, str, iM3689);
            byteArrayInputStream.close();
            return c1039ArrM4765;
        } catch (Throwable th) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛵᲀ, reason: contains not printable characters */
    public static C1039[] m4765(ByteArrayInputStream byteArrayInputStream, String str, int i) throws IOException {
        int i2 = 0;
        if (byteArrayInputStream.available() == 0) {
            return new C1039[0];
        }
        C1039[] c1039Arr = new C1039[i];
        for (int i3 = 0; i3 < i; i3++) {
            int iM3689 = (int) AbstractC1582.m3689(byteArrayInputStream, 2);
            int iM36810 = (int) AbstractC1582.m3689(byteArrayInputStream, 2);
            c1039Arr[i3] = new C1039(str, new String(AbstractC1582.m3687(byteArrayInputStream, iM3689), StandardCharsets.UTF_8), AbstractC1582.m3689(byteArrayInputStream, 4), iM36810, (int) AbstractC1582.m3689(byteArrayInputStream, 4), (int) AbstractC1582.m3689(byteArrayInputStream, 4), new int[iM36810], new TreeMap());
        }
        int i4 = 0;
        while (i4 < i) {
            C1039 c1039 = c1039Arr[i4];
            int iAvailable = byteArrayInputStream.available();
            int i5 = c1039.f4453;
            int i6 = c1039.f4454;
            TreeMap treeMap = c1039.f4456;
            int i7 = iAvailable - i5;
            int iM36811 = i2;
            while (byteArrayInputStream.available() > i7) {
                iM36811 += (int) AbstractC1582.m3689(byteArrayInputStream, 2);
                treeMap.put(Integer.valueOf(iM36811), 1);
                int iM36812 = (int) AbstractC1582.m3689(byteArrayInputStream, 2);
                while (iM36812 > 0) {
                    AbstractC1582.m3689(byteArrayInputStream, 2);
                    int iM36813 = (int) AbstractC1582.m3689(byteArrayInputStream, 1);
                    if (iM36813 != 6 && iM36813 != 7) {
                        while (iM36813 > 0) {
                            AbstractC1582.m3689(byteArrayInputStream, 1);
                            int i8 = i2;
                            int i9 = i4;
                            for (int iM36814 = (int) AbstractC1582.m3689(byteArrayInputStream, 1); iM36814 > 0; iM36814--) {
                                AbstractC1582.m3689(byteArrayInputStream, 2);
                            }
                            iM36813--;
                            i2 = i8;
                            i4 = i9;
                        }
                    }
                    iM36812--;
                    i2 = i2;
                    i4 = i4;
                }
            }
            int i10 = i2;
            int i11 = i4;
            if (byteArrayInputStream.available() != i7) {
                C2479.m5392("Read too much data during profile line parse");
                return null;
            }
            c1039.f4455 = m4760(byteArrayInputStream, c1039.f4452);
            BitSet bitSetValueOf = BitSet.valueOf(AbstractC1582.m3687(byteArrayInputStream, (((i6 * 2) + 7) & (-8)) / 8));
            for (int i12 = i10; i12 < i6; i12++) {
                int i13 = bitSetValueOf.get(i12) ? 2 : i10;
                if (bitSetValueOf.get(i12 + i6)) {
                    i13 |= 4;
                }
                if (i13 != 0) {
                    Integer numValueOf = (Integer) treeMap.get(Integer.valueOf(i12));
                    if (numValueOf == null) {
                        numValueOf = Integer.valueOf(i10);
                    }
                    treeMap.put(Integer.valueOf(i12), Integer.valueOf(i13 | numValueOf.intValue()));
                }
            }
            i4 = i11 + 1;
            i2 = i10;
        }
        return c1039Arr;
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛵᲁ, reason: contains not printable characters */
    public static MappedByteBuffer m4766(FileChannel fileChannel, int i) {
        try {
            MappedByteBuffer map = fileChannel.map(FileChannel.MapMode.READ_WRITE, 0L, i);
            map.order(ByteOrder.LITTLE_ENDIAN);
            return map;
        } catch (IOException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛵᲇ, reason: contains not printable characters */
    public static final C3465 m4767(Member member, InterfaceC3677 interfaceC3677) {
        AbstractC3234.m6206(new byte[]{119, -57, 82, 126, 121, -12, 119, -92, -97, 64, 44, 14, 5, -9, -41, 99, -52, -117, 50, -13, 48, -120, -87, -31, 96, -32, 120, 13, 17, 11, 78, -115}, new byte[]{19, -97, -1, -63, -97, 110, -15, 102, -124, 56, 124, -71, 48, -1, 39, -104});
        member.getClass();
        AbstractC3234.m6206(new byte[]{-25, -27, 90, 28, -113, -96, -27, -87, -69, -77, 51, 40, -50, -79, 103, -8, 87, 86, 110, -101, 76, -125, 52, 23, 16, -67, 126, -5, 101, 101, 86, 5}, new byte[]{-35, 120, 104, 31, -42, -50, -2, -66, -44, -70, -51, -105, -23, -83, -21, -108});
        return AbstractC3683.m6766(member, interfaceC3677);
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛵᲈ, reason: contains not printable characters */
    public static final void m4768(C2371 c2371, InterfaceC3677 interfaceC3677) {
        AbstractC3234.m6206(new byte[]{91, -66, 83, 116, -85, -19, -51, -107, 45, -58, -104, 1, -26, -39, -107, 66, -11, 46, 19, -96, -109, 42, -92, -30, 49, 18, -50, 34, 93, -11, -2, 108}, new byte[]{-18, 0, 55, -74, -61, 81, 6, 23, -7, 111, 37, 87, 13, -23, 36, 19});
        c2371.getClass();
        AbstractC3234.m6206(new byte[]{5, -39, -95, -10, -122, -83, 70, -69, -53, 1, -5, 58, 76, 6, -91, 106, 7, -118, -24, -13, 50, -8, 109, 68, 21, -89, 15, -69, -68, -120, -11, -11}, new byte[]{104, 93, -56, 127, 114, 77, -44, -110, -91, -65, 111, 69, 3, 56, -8, 14});
        m4767(m4791(c2371), interfaceC3677);
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛶᛲ, reason: contains not printable characters */
    public static final C3465 m4770(Member member, Object obj) {
        AbstractC3234.m6206(new byte[]{-66, -103, 17, 120, -41, -70, -42, -111, 45, 127, -86, 108, -24, 40, -97, -111, 21, -28, 93, 124, -5, 36, -25, -91, -3, -91, 58, -30, -71, 48, -87, 21}, new byte[]{-98, -106, 123, -53, 57, 104, -90, 40, 60, 54, 55, 2, 70, -74, -12, -37});
        member.getClass();
        return AbstractC3683.m6768(member, obj);
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛶᛳ, reason: contains not printable characters */
    public static final C3465 m4771(Member member) {
        AbstractC3234.m6206(new byte[]{-116, 88, -103, -87, 93, -93, -87, -110, -30, -46, 94, -48, -64, 17, -104, -108, 120, -40, 10, -66, -50, 38, -22, 18, -8, -72, 21, 84, 114, 7, 17, -114}, new byte[]{-122, 76, 35, -65, -37, 46, -90, -21, 101, -87, 18, -15, -128, -90, 25, -121});
        member.getClass();
        return AbstractC3683.m6769(member);
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛶᛴ, reason: contains not printable characters */
    public static void m4772(ArrayList arrayList) {
        AbstractC3234.m6206(new byte[]{-82, -6, -56, -89, -83, -46, -112, 113, 8, 119, -118, 78, 2, -107, -114, 101, 6, 99, 18, -89, -103, 116, -102, 78, -55, 92, 46, -50, 65, -10, 67, -127}, new byte[]{-73, -97, -126, -44, -73, 124, -12, 15, -70, -6, 21, 101, 36, 96, -64, 80});
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            m4771((Member) it.next());
        }
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛶᛵ, reason: contains not printable characters */
    public static void m4773(SharedPreferencesC1298 sharedPreferencesC1298, MappedByteBuffer mappedByteBuffer) throws IOException {
        MappedByteBuffer mappedByteBufferM4766;
        int iCapacity = mappedByteBuffer.capacity();
        int i = SharedPreferencesC1298.f5250;
        if (iCapacity != i) {
            FileChannel fileChannel = mappedByteBuffer == sharedPreferencesC1298.f5271 ? sharedPreferencesC1298.f5269 : sharedPreferencesC1298.f5270;
            try {
                fileChannel.truncate(i);
                mappedByteBufferM4766 = m4766(fileChannel, i);
            } catch (IOException unused) {
                mappedByteBufferM4766 = null;
            }
            if (mappedByteBufferM4766 == null) {
                C1199.m2949("Failed to truncate and remap buffer");
                return;
            }
            if (mappedByteBuffer == sharedPreferencesC1298.f5271) {
                sharedPreferencesC1298.f5271 = mappedByteBufferM4766;
            } else {
                sharedPreferencesC1298.f5272 = mappedByteBufferM4766;
            }
            mappedByteBuffer = mappedByteBufferM4766;
        }
        mappedByteBuffer.putInt(0, sharedPreferencesC1298.f5254 != null ? 1073741824 : 0);
        mappedByteBuffer.putLong(4, 0L);
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛶᛶ, reason: contains not printable characters */
    public static void m4774(SharedPreferencesC1298 sharedPreferencesC1298) {
        sharedPreferencesC1298.f5255 = 12;
        sharedPreferencesC1298.f5256 = 0L;
        sharedPreferencesC1298.f5257.clear();
        sharedPreferencesC1298.f5265 = 0;
        sharedPreferencesC1298.f5266.clear();
        C0272 c0272 = sharedPreferencesC1298.f5259;
        if (c0272 == null || ((byte[]) c0272.f2024).length != SharedPreferencesC1298.f5250) {
            sharedPreferencesC1298.f5259 = new C0272(SharedPreferencesC1298.f5250);
        } else {
            c0272.m1164(4, 0L);
        }
        sharedPreferencesC1298.f5259.m1163(0, sharedPreferencesC1298.f5254 != null ? 1073741824 : 0);
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛶᛷ, reason: contains not printable characters */
    public static final void m4775(Object[] objArr, int i, int i2) {
        objArr.getClass();
        while (i < i2) {
            objArr[i] = null;
            i++;
        }
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛶᛸ, reason: contains not printable characters */
    public static void m4776(SharedPreferencesC1298 sharedPreferencesC1298) throws Throwable {
        File[] fileArrListFiles;
        MappedByteBuffer mappedByteBuffer;
        C3239 c3239;
        C3239[] c3239Arr = (C3239[]) sharedPreferencesC1298.f5253.values().toArray(new C3239[sharedPreferencesC1298.f5253.size()]);
        String str = "temp_" + sharedPreferencesC1298.f5252;
        SharedPreferencesC1298 sharedPreferencesC1299 = new SharedPreferencesC1298(sharedPreferencesC1298.f5251, str, c3239Arr, sharedPreferencesC1298.f5254, 2);
        synchronized (sharedPreferencesC1299) {
            sharedPreferencesC1299.f5275 = false;
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : sharedPreferencesC1298.f5257.entrySet()) {
            String str2 = (String) entry.getKey();
            Object value = entry.getValue();
            if (value instanceof C0779) {
                C0779 c0779 = (C0779) value;
                boolean z = c0779.f3874;
                Object obj = c0779.f3871;
                if (z) {
                    arrayList.add((String) obj);
                    String strM4729 = m4729(sharedPreferencesC1298, c0779, null);
                    if (strM4729 != null) {
                        sharedPreferencesC1299.putString(str2, strM4729);
                    }
                } else {
                    sharedPreferencesC1299.putString(str2, (String) obj);
                }
            } else if (value instanceof C0773) {
                sharedPreferencesC1299.putBoolean(str2, ((C0773) value).f3865);
            } else if (value instanceof C0776) {
                sharedPreferencesC1299.putInt(str2, ((C0776) value).f3868);
            } else if (value instanceof C0777) {
                sharedPreferencesC1299.putLong(str2, ((C0777) value).f3869);
            } else if (value instanceof C0775) {
                sharedPreferencesC1299.putFloat(str2, ((C0775) value).f3867);
            } else if (value instanceof C0774) {
                sharedPreferencesC1299.m3164(str2, ((C0774) value).f3866);
            } else if (value instanceof C0771) {
                C0771 c0771 = (C0771) value;
                boolean z2 = c0771.f3874;
                Object obj2 = c0771.f3871;
                if (z2) {
                    arrayList.add((String) obj2);
                    byte[] bArrM4722 = m4722(sharedPreferencesC1298, c0771, null);
                    if (bArrM4722 != null) {
                        sharedPreferencesC1299.m3163(str2, bArrM4722);
                    }
                } else {
                    sharedPreferencesC1299.m3163(str2, (byte[]) obj2);
                }
            } else if (value instanceof C0778) {
                C0778 c0778 = (C0778) value;
                if (c0778.f3874) {
                    arrayList.add((String) c0778.f3871);
                    LinkedHashSet linkedHashSetM4727 = m4727(sharedPreferencesC1298, c0778, null);
                    if (linkedHashSetM4727 != null && (c3239 = c0778.f3870) != null) {
                        sharedPreferencesC1299.m3165(str2, linkedHashSetM4727, c3239);
                    }
                } else {
                    C3239 c32310 = c0778.f3870;
                    if (c32310 != null) {
                        sharedPreferencesC1299.m3165(str2, c0778.f3871, c32310);
                    }
                }
            }
        }
        sharedPreferencesC1299.contains("");
        sharedPreferencesC1298.f5259 = sharedPreferencesC1299.f5259;
        sharedPreferencesC1298.f5256 = sharedPreferencesC1299.f5256;
        sharedPreferencesC1298.f5255 = sharedPreferencesC1299.f5255;
        sharedPreferencesC1298.f5265 = 0;
        sharedPreferencesC1298.f5266.clear();
        sharedPreferencesC1298.f5257.clear();
        sharedPreferencesC1298.f5257.putAll(sharedPreferencesC1299.f5257);
        C0272 c0272 = sharedPreferencesC1299.f5259;
        if (sharedPreferencesC1298.f5274 == 0) {
            int length = ((byte[]) c0272.f2024).length;
            MappedByteBuffer mappedByteBuffer2 = sharedPreferencesC1298.f5271;
            if (mappedByteBuffer2 != null && mappedByteBuffer2.capacity() == length && (mappedByteBuffer = sharedPreferencesC1298.f5272) != null && mappedByteBuffer.capacity() == length) {
                sharedPreferencesC1298.f5271.position(0);
                sharedPreferencesC1298.f5271.put((byte[]) c0272.f2024, 0, sharedPreferencesC1298.f5255);
                sharedPreferencesC1298.f5272.position(0);
                sharedPreferencesC1298.f5272.put((byte[]) c0272.f2024, 0, sharedPreferencesC1298.f5255);
            } else if (!m4800(sharedPreferencesC1298, c0272)) {
                sharedPreferencesC1298.f5274 = 1;
            }
        }
        if (sharedPreferencesC1298.f5274 != 0) {
            m4801(sharedPreferencesC1298);
        }
        File file = new File(sharedPreferencesC1298.f5251, str);
        String str3 = sharedPreferencesC1298.f5251 + sharedPreferencesC1298.f5252;
        if (file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                try {
                    AbstractC1583.m3711(file2, new File(str3, file2.getName()));
                } catch (Exception unused) {
                }
            }
        }
        AbstractC1583.m3699(file);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            AbstractC1583.m3699(new File(str3, (String) it.next()));
        }
        sharedPreferencesC1298.f5263 = false;
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛶᤝ, reason: contains not printable characters */
    public static final void m4777(Object obj, String str, InterfaceC1524 interfaceC1524) {
        AbstractC3234.m6206(new byte[]{-103, 64, 59, 75, 71, -26, 24, -57, -90, 22, 14, -111, -119, -12, -6, 108, -65, -111, 18, 36, 0, 50, 111, 11, 51, 90, 117, -84, 53, -108, -50, -120}, new byte[]{-65, 117, -60, 81, -93, -7, 67, -101, -41, -38, 50, -23, 9, -78, -123, 118});
        AbstractC3234.m6206(new byte[]{115, 0, 0, -106, 93, 100, -84, 98, 9, -74, -26, 13, 126, 94, -2, 120, 4, 104, -56, 26, 44, -86, -56, -38, 55, 14, 31, -79, -63, -41, -56, -120}, new byte[]{100, -62, -61, 121, -28, 62, 104, 8, 42, -26, -49, 124, -99, -93, -51, -101});
        AbstractC3234.m6206(new byte[]{64, -36, 71, 68, 110, -20, 111, -123, 123, 125, -6, -12, -78, 9, -30, 63, -125, 55, 107, 99, 112, -90, 1, -97, -112, -75, 69, -87, -27, -118, 119, -50}, new byte[]{81, -7, -11, -24, -127, 46, 111, 94, -68, -116, -86, -68, -25, -94, -33, -74});
        XposedHelpers.setObjectField(obj, str, interfaceC1524.invoke());
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛶᤞ, reason: contains not printable characters */
    public static final void m4778(Object obj, InterfaceC1535 interfaceC1535) {
        AbstractC3234.m6206(new byte[]{14, 117, -46, 45, 70, -14, 69, -63, 68, -47, -58, -5, 82, -9, 89, -48, -54, -62, -80, 43, -121, -59, -125, 21, 38, 16, -79, -72, -88, -96, 42, -13}, new byte[]{-111, 34, -65, -39, -121, -81, -123, -55, -93, 10, 47, -66, -23, -70, -45, 13});
        AbstractC3234.m6206(new byte[]{-59, 23, 29, -101, 71, -116, 114, -83, -24, -97, -15, -50, -115, -102, -105, -18, -87, -125, 62, -22, -32, 23, 6, -10, 67, -15, -40, 95, 101, 94, 52, 44}, new byte[]{105, 45, -111, -119, 108, -4, 30, 46, 94, -75, 104, 102, -57, 89, -97, 53});
        C1367 c1367 = new C1367();
        c1367.f5446 = obj;
        c1367.m1462(obj.getClass());
        interfaceC1535.invoke(c1367);
        try {
            ((Field) c1367.m1461()).set(c1367.f5446, 0);
        } catch (IllegalAccessException e) {
            C1199.m2954(e);
        }
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛶᲀ, reason: contains not printable characters */
    public static final void m4779(String str, Object obj, Object obj2) {
        AbstractC3234.m6206(new byte[]{-94, 37, -20, 110, 29, 88, -77, -117, 70, 16, 14, 51, 90, -40, 84, -79, -99, 31, -27, -39, 38, -31, -29, -73, -48, 97, -98, 70, 95, -87, 42, -81}, new byte[]{-83, 12, 14, 41, -104, 85, -80, 104, 36, 44, 49, 127, 102, 119, -120, 10});
        obj.getClass();
        AbstractC3234.m6206(new byte[]{37, 96, 44, -13, -109, -78, 88, -84, -78, 114, -3, 71, -75, -49, -53, -47, -109, -7, 98, 71, -43, 102, -72, -77, 111, 26, -46, -38, -67, -51, -37, -80}, new byte[]{-117, -56, -121, -70, 22, 68, 30, -117, 45, -32, -7, 109, -48, -23, 122, 91});
        str.getClass();
        XposedHelpers.setObjectField(obj, str, obj2);
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛶᲁ, reason: contains not printable characters */
    public static long m4780(int i, long j) {
        int i2 = (i & 7) << 3;
        return (j >>> (64 - i2)) | (j << i2);
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛶᲇ, reason: contains not printable characters */
    public static final void m4781(Constructor constructor) {
        AbstractC3234.m6206(new byte[]{14, -37, 32, -2, -125, -85, -38, -99, 26, -112, 63, -35, -128, 36, -41, 38, 118, -81, -52, 94, 2, -42, -23, -69, 82, -112, 6, -46, 120, 105, -76, -88}, new byte[]{48, -33, 90, -73, -124, 116, -57, -90, 58, -110, -96, -52, -60, -66, -10, -41});
        if (Modifier.isAbstract(constructor.getModifiers())) {
            return;
        }
        String name = constructor.getDeclaringClass().getName();
        if (name.startsWith(AbstractC3234.m6206(new byte[]{-56, 60, 33, 111, -99, 49, -51, -106, 2, -78, -97, -36, 119, -122, -79, -26, -81, 92, 85, -32, -9, 74, -28, -56, -16, -95, 56, -109, -10, 120, 40, -17}, new byte[]{-75, -69, 32, -66, -28, -110, 9, 38, -19, -67, 115, -66, 84, 54, 59, 126})) || name.startsWith(AbstractC3234.m6206(new byte[]{97, 109, -87, 84, 21, -13, 52, -26, 20, 21, -3, -70, -86, -71, 107, -31, 1, -35, 99, -94, 20, 54, -29, -46, 24, 4, -6, 103, -113, 71, -63, -98}, new byte[]{27, -56, -65, -46, -125, 127, -55, 118, -106, 70, -36, 36, 109, 113, 40, 71})) || name.startsWith(AbstractC3234.m6206(new byte[]{21, 98, -111, 9, 90, -99, -13, 29, 78, -34, 112, -110, 53, -10, 25, -5, 27, -13, -71, 94, -9, 25, 14, -91, -62, 19, 79, -128, -119, -30, 66, 7}, new byte[]{-18, 84, -111, -62, 68, 83, -45, 111, 84, 8, 49, -72, -95, 25, -46, 47})) || name.startsWith(AbstractC3234.m6206(new byte[]{61, -125, 124, 12, -57, 71, 115, -109, 2, 125, 26, 86, 91, 85, 34, -65, 123, -61, 123, -19, -87, 8, 60, 52, -36, 123, -71, 55, 56, -89, -51, 121}, new byte[]{94, 44, -82, 109, -108, 60, 93, -64, 5, 68, -101, 123, 62, 92, -31, -54})) || name.startsWith(AbstractC3234.m6206(new byte[]{110, 105, 1, -70, 120, 23, 106, -51, 12, -3, -90, 102, -61, -27, -61, 51, -60, -69, -37, -114, -6, -64, -83, -57, 1, -69, 20, 121, -61, -103, -11, 117}, new byte[]{49, 120, 62, -66, -21, -23, -52, -113, 34, 93, -14, 26, -48, -128, 93, -75})) || name.startsWith(AbstractC3234.m6206(new byte[]{-33, 120, 81, 112, 12, -29, 89, -90, 38, 49, -90, 87, -124, 127, 91, 31, -110, 7, 8, -52, 126, 78, 96, 45, 24, 113, -68, -68, 22, -10, -89, -104}, new byte[]{-55, 78, 52, 118, 58, -62, 83, -7, -116, 31, 53, -70, -94, -102, 1, -91}))) {
            return;
        }
        AbstractC3683.m6758(constructor, new C3159(25));
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛶᲈ, reason: contains not printable characters */
    public static void m4782(Member member, InterfaceC1535 interfaceC1535) {
        AbstractC3234.m6206(new byte[]{-98, -94, -60, 102, -88, 71, 110, 108, 82, -10, -64, -36, 27, 90, -58, -3, 37, 46, 92, 97, -10, 112, -88, 62, -5, 24, -46, -48, -80, 25, -60, 45}, new byte[]{120, 3, 23, -83, -25, -97, -5, 8, 19, -77, 111, -5, -65, -22, -11, -95});
        member.getClass();
        AbstractC3234.m6206(new byte[]{44, -3, 122, -29, 0, 68, 99, -66, 80, 54, 40, -100, -60, -62, -80, -71, 89, -62, 31, -87, 74, -40, 83, 58, 60, 115, -118, 38, -7, -26, -34, 18, -115, 39, 98, -85, -56, -56, -12, 101, -113, -9, -99, 30, 83, -127, 74, -75}, new byte[]{-126, 112, 3, 31, 108, -87, 37, -7, -43, -125, -95, -44, 77, 40, -13, 67});
        C3217 c3217 = new C3217();
        interfaceC1535.invoke(c3217);
        InterfaceC3676 interfaceC3676 = c3217.f10932;
        Object obj = AbstractC3683.f12035;
        if (interfaceC3676 == null) {
            return;
        }
        final C2683 c2683 = new C2683(interfaceC3676);
        AbstractC3234.m6206(new byte[]{-62, -46, 122, -8, 126, 32, -83, 98, 11, 90, 38, 117, -127, 77, 68, 84, 29, 95, 49, 85, -70, -76, -32, -125, -99, -42, 107, -66, 27, 79, 64, 3}, new byte[]{-78, 39, -107, -20, -83, -68, -1, -24, -8, 120, -86, -120, -77, -117, 56, 68});
        final int i = 0;
        final int i2 = 1;
        AbstractC3683.m6765(member, 50, new InterfaceC1535() { // from class: top.hookvip.pro.core.ᛱᛲᛵᛷᛸ
            @Override // top.hookvip.pro.core.InterfaceC1535
            public final Object invoke(Object obj2) {
                int i3 = i;
                C2683 c2684 = c2683;
                int iIntValue = ((Integer) obj2).intValue();
                switch (i3) {
                    case C3103.tagList /* 0 */:
                        return new C3680(iIntValue, 2, c2684);
                    default:
                        return new C3681(iIntValue, 4, c2684);
                }
            }
        }, new InterfaceC1535() { // from class: top.hookvip.pro.core.ᛱᛲᛵᛷᛸ
            @Override // top.hookvip.pro.core.InterfaceC1535
            public final Object invoke(Object obj2) {
                int i3 = i2;
                C2683 c2684 = c2683;
                int iIntValue = ((Integer) obj2).intValue();
                switch (i3) {
                    case C3103.tagList /* 0 */:
                        return new C3680(iIntValue, 2, c2684);
                    default:
                        return new C3681(iIntValue, 4, c2684);
                }
            }
        });
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛷᛱ, reason: contains not printable characters */
    public static void m4783(SharedPreferencesC1298 sharedPreferencesC1298) {
        sharedPreferencesC1298.f5274 = 1;
        AbstractC1583.m3696(sharedPreferencesC1298.f5269);
        AbstractC1583.m3696(sharedPreferencesC1298.f5270);
        sharedPreferencesC1298.f5269 = null;
        sharedPreferencesC1298.f5270 = null;
        sharedPreferencesC1298.f5271 = null;
        sharedPreferencesC1298.f5272 = null;
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛷᛲ, reason: contains not printable characters */
    public static final Class m4784(String str) {
        AbstractC3234.m6206(new byte[]{41, 36, 112, 19, -115, 100, -121, -17, 113, 42, 127, -110, -62, -7, 122, -29, 44, 120, -13, 36, -123, -22, -115, -101, 63, 55, -80, -8, -67, -59, 4, 43}, new byte[]{123, 78, 123, -53, -38, -1, -85, 20, -116, 52, 35, 59, 121, -84, 48, 100});
        str.getClass();
        Class clsM6748 = AbstractC3662.m6748(str);
        AbstractC3234.m6206(new byte[]{7, -80, -79, -101, 60, 116, 17, -67, -122, -44, -128, 27, 5, -86, -52, 117, 70, -35, 54, 29, -67, -109, -118, 120, -27, 71, 112, 40, -93, -16, 39, 105}, new byte[]{-10, 40, -7, -125, 124, -5, 77, -11, -68, 35, 57, 50, 109, -45, -43, -39});
        clsM6748.getClass();
        return clsM6748;
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛷᛳ, reason: contains not printable characters */
    public static final Class m4785(C0967 c0967) {
        AbstractC3234.m6206(new byte[]{64, -22, 51, -127, 90, 115, -115, -71, -73, 94, 127, -100, 45, 111, 57, 70, -100, -122, -2, -48, 62, 23, 67, -47, 67, -78, 68, -96, 14, 37, 70, -106}, new byte[]{-47, -83, -72, -121, 51, -53, -12, 57, -97, 104, -25, -27, -83, -37, 116, 49});
        c0967.getClass();
        try {
            ClassLoader classLoaderM3825 = C1678.m3825();
            C2410 c2410 = AbstractC1807.f6715;
            Class clsM4090 = AbstractC1807.m4090(c0967.f4411, classLoaderM3825);
            AbstractC3234.m6206(new byte[]{-69, 46, 80, 14, -4, -52, 80, 51, -41, 85, -80, 24, -46, 89, 2, -60, -85, -58, 84, -67, -123, 76, -96, -30, 90, 75, 65, -71, -38, 1, -76, -5}, new byte[]{7, 111, -121, -41, -11, 123, 68, -29, 87, 36, 41, -63, 50, 47, -53, 28});
            return clsM4090;
        } catch (ClassNotFoundException e) {
            C1199.m2954(e);
            return null;
        }
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛷᛴ, reason: contains not printable characters */
    public static final Class m4786(String str) {
        AbstractC3234.m6206(new byte[]{115, 118, 0, -28, -13, 53, -85, -127, 59, 56, 14, 96, 69, 82, 121, -52, 115, -54, 18, 28, 97, -116, 24, -59, -92, -56, 87, -43, -69, 23, -60, 36}, new byte[]{3, -86, 66, 29, 125, -66, 69, 89, -46, -17, -128, 25, -69, 75, 2, 9});
        try {
            return AbstractC3662.m6748(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛷᛵ, reason: contains not printable characters */
    public static final Constructor m4787(C0766 c0766) {
        AbstractC3234.m6206(new byte[]{-18, -21, -84, 71, -101, -108, -68, -24, 2, -29, -118, 10, 89, 4, -87, 53, -65, -106, -55, -113, -116, -78, 70, -11, 96, 6, -121, -118, -4, -49, -5, 126}, new byte[]{62, -99, -13, 55, -116, 72, 26, 114, 87, 114, 75, -117, -103, 47, -30, -3});
        c0766.getClass();
        return c0766.f3855;
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛷᛶ, reason: contains not printable characters */
    public static final Field m4788(C0969 c0969) {
        Field fieldFindField;
        AbstractC3234.m6206(new byte[]{74, -51, 95, 24, 34, -98, -113, 52, 48, 101, -91, -71, 96, 56, -66, 6, 86, 96, -60, 101, 100, 99, -15, 100, 47, -71, -31, 0, -9, -92, -20, -1}, new byte[]{33, 29, -64, 120, -77, 38, -72, -122, 9, -122, 27, -67, 109, 47, -50, -97});
        try {
            fieldFindField = c0969.m2646(C1678.m3825(), null);
        } catch (Throwable unused) {
            fieldFindField = XposedHelpers.findField(AbstractC3662.m6748(c0969.f4412), c0969.f4413);
        }
        AbstractC3234.m6206(new byte[]{-38, -53, -28, 91, -105, 46, -120, -106, 119, -128, -89, 68, -44, 15, -56, -72, 1, -48, -101, 111, 23, 55, -13, 17, 7, 122, 15, 57, -101, -118, -85, 63}, new byte[]{30, 95, -36, 56, -22, -115, -58, 63, -73, -33, -6, 120, -28, -61, -7, -1});
        fieldFindField.getClass();
        return fieldFindField;
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛷᛷ, reason: contains not printable characters */
    public static final Executable m4789(C1037 c1037) {
        AbstractC3234.m6206(new byte[]{-92, -46, -14, 1, -24, -25, -77, 52, -57, 6, 15, -32, 102, -5, -114, 49, 33, -22, 49, -94, -125, 69, 2, 78, -80, -102, -48, 59, -38, -110, -103, 0}, new byte[]{-75, -75, -76, -107, -83, 41, -44, -65, -96, 31, 56, -48, 80, -87, 19, 36});
        c1037.getClass();
        Executable executableM4044 = AbstractC1764.m4044(c1037);
        AbstractC3234.m6206(new byte[]{-15, -99, 101, 110, -77, -23, 19, 85, -61, 8, -95, -9, -50, 109, -110, -13, -33, -77, 92, 55, -83, 69, 124, -67, 25, -109, 124, 57, -118, -107, 14, 121}, new byte[]{68, 58, 13, -119, -118, 113, 5, -46, 0, -116, -70, -33, 60, -95, -90, -54});
        executableM4044.getClass();
        return executableM4044;
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛷᛸ, reason: contains not printable characters */
    public static final Executable m4790(C2368 c2368) {
        AbstractC3234.m6206(new byte[]{27, 41, 45, -68, -12, 112, -66, -28, -106, 40, -96, 84, -65, 95, 71, -70, 80, -14, -15, 66, 42, -87, 58, 89, -33, 77, -41, 10, -72, 79, -32, 80}, new byte[]{27, -19, 45, 70, 71, 61, 21, 2, 52, -70, -20, 52, -82, 74, 93, -80});
        c2368.getClass();
        Executable executableM4044 = AbstractC1764.m4044(new C1037(c2368.f8173));
        AbstractC3234.m6206(new byte[]{-24, -91, -123, -13, 114, -81, 127, -16, -112, -20, -2, -48, -79, -77, -76, -89, 110, -104, -4, -121, 21, -93, -16, -107, 3, -83, -104, 30, 44, 25, 13, -122}, new byte[]{77, -27, -109, -59, 92, 96, 108, -35, 66, -42, 121, -72, 32, 98, -25, 81});
        executableM4044.getClass();
        return executableM4044;
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛷᤝ, reason: contains not printable characters */
    public static final Method m4791(C2371 c2371) {
        AbstractC3234.m6206(new byte[]{-1, 107, 48, 98, -85, 47, 122, 30, -5, -38, -63, -78, -4, -53, 119, 112, 106, -47, -29, 6, -1, -5, 76, -57, -53, 94, 69, -118, -77, -69, 104, 104}, new byte[]{75, 97, 71, -114, -15, -47, 11, 63, 70, 124, -114, 100, 98, 76, 120, -26});
        c2371.getClass();
        return c2371.f8190;
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛷᤞ, reason: contains not printable characters */
    public static final Method m4792(List list) {
        AbstractC3234.m6206(new byte[]{-102, 17, 52, 11, 68, -62, -29, 103, 59, 36, 91, 68, 73, 3, 67, -40, 83, 77, 43, 94, 46, 19, 117, 89, 88, -45, -49, -90, 59, -55, -45, -70}, new byte[]{11, -80, -52, -100, -10, -76, -15, 42, -105, 84, -2, 5, -114, -29, -45, -47});
        list.getClass();
        return m4791((C2371) AbstractC0683.m2098(list));
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛷᲀ, reason: contains not printable characters */
    public static boolean m4793(ByteArrayOutputStream byteArrayOutputStream, byte[] bArr, C1039[] c1039Arr) throws IOException {
        int length;
        byte[] bArr2 = C2260.f7905;
        byte[] bArr3 = C2260.f7904;
        byte[] bArr4 = C2260.f7901;
        int i = 0;
        if (!Arrays.equals(bArr, bArr4)) {
            byte[] bArr5 = C2260.f7902;
            if (Arrays.equals(bArr, bArr5)) {
                byte[] bArrM4716 = m4716(c1039Arr, bArr5);
                AbstractC1582.m3692(byteArrayOutputStream, c1039Arr.length, 1);
                AbstractC1582.m3692(byteArrayOutputStream, bArrM4716.length, 4);
                byte[] bArrM3679 = AbstractC1582.m3679(bArrM4716);
                AbstractC1582.m3692(byteArrayOutputStream, bArrM3679.length, 4);
                byteArrayOutputStream.write(bArrM3679);
                return true;
            }
            if (Arrays.equals(bArr, bArr3)) {
                AbstractC1582.m3692(byteArrayOutputStream, c1039Arr.length, 1);
                for (C1039 c1039 : c1039Arr) {
                    int size = c1039.f4456.size() * 4;
                    String strM4721 = m4721(c1039.f4448, c1039.f4449, bArr3);
                    Charset charset = StandardCharsets.UTF_8;
                    AbstractC1582.m3693(byteArrayOutputStream, strM4721.getBytes(charset).length);
                    AbstractC1582.m3693(byteArrayOutputStream, c1039.f4455.length);
                    AbstractC1582.m3692(byteArrayOutputStream, size, 4);
                    AbstractC1582.m3692(byteArrayOutputStream, c1039.f4450, 4);
                    byteArrayOutputStream.write(strM4721.getBytes(charset));
                    Iterator it = c1039.f4456.keySet().iterator();
                    while (it.hasNext()) {
                        AbstractC1582.m3693(byteArrayOutputStream, ((Integer) it.next()).intValue());
                        AbstractC1582.m3693(byteArrayOutputStream, 0);
                    }
                    for (int i2 : c1039.f4455) {
                        AbstractC1582.m3693(byteArrayOutputStream, i2);
                    }
                }
                return true;
            }
            byte[] bArr6 = C2260.f7903;
            if (Arrays.equals(bArr, bArr6)) {
                byte[] bArrM4717 = m4716(c1039Arr, bArr6);
                AbstractC1582.m3692(byteArrayOutputStream, c1039Arr.length, 1);
                AbstractC1582.m3692(byteArrayOutputStream, bArrM4717.length, 4);
                byte[] bArrM36710 = AbstractC1582.m3679(bArrM4717);
                AbstractC1582.m3692(byteArrayOutputStream, bArrM36710.length, 4);
                byteArrayOutputStream.write(bArrM36710);
                return true;
            }
            if (!Arrays.equals(bArr, bArr2)) {
                return false;
            }
            AbstractC1582.m3693(byteArrayOutputStream, c1039Arr.length);
            for (C1039 c10310 : c1039Arr) {
                String str = c10310.f4448;
                TreeMap treeMap = c10310.f4456;
                String strM4722 = m4721(str, c10310.f4449, bArr2);
                Charset charset2 = StandardCharsets.UTF_8;
                AbstractC1582.m3693(byteArrayOutputStream, strM4722.getBytes(charset2).length);
                AbstractC1582.m3693(byteArrayOutputStream, treeMap.size());
                AbstractC1582.m3693(byteArrayOutputStream, c10310.f4455.length);
                AbstractC1582.m3692(byteArrayOutputStream, c10310.f4450, 4);
                byteArrayOutputStream.write(strM4722.getBytes(charset2));
                Iterator it2 = treeMap.keySet().iterator();
                while (it2.hasNext()) {
                    AbstractC1582.m3693(byteArrayOutputStream, ((Integer) it2.next()).intValue());
                }
                for (int i3 : c10310.f4455) {
                    AbstractC1582.m3693(byteArrayOutputStream, i3);
                }
            }
            return true;
        }
        ArrayList arrayList = new ArrayList(3);
        ArrayList arrayList2 = new ArrayList(3);
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
        try {
            AbstractC1582.m3693(byteArrayOutputStream2, c1039Arr.length);
            int i4 = 2;
            int i5 = 2;
            for (C1039 c10311 : c1039Arr) {
                AbstractC1582.m3692(byteArrayOutputStream2, c10311.f4450, 4);
                AbstractC1582.m3692(byteArrayOutputStream2, c10311.f4451, 4);
                AbstractC1582.m3692(byteArrayOutputStream2, c10311.f4454, 4);
                String strM4723 = m4721(c10311.f4448, c10311.f4449, bArr4);
                Charset charset3 = StandardCharsets.UTF_8;
                int length2 = strM4723.getBytes(charset3).length;
                AbstractC1582.m3693(byteArrayOutputStream2, length2);
                i5 = i5 + 14 + length2;
                byteArrayOutputStream2.write(strM4723.getBytes(charset3));
            }
            byte[] byteArray = byteArrayOutputStream2.toByteArray();
            if (i5 != byteArray.length) {
                throw new IllegalStateException("Expected size " + i5 + ", does not match actual size " + byteArray.length);
            }
            C3657 c3657 = new C3657(EnumC1426.DEX_FILES, byteArray, false);
            byteArrayOutputStream2.close();
            arrayList.add(c3657);
            ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
            int i6 = 0;
            for (int i7 = 0; i7 < c1039Arr.length; i7++) {
                try {
                    C1039 c10312 = c1039Arr[i7];
                    AbstractC1582.m3693(byteArrayOutputStream3, i7);
                    AbstractC1582.m3693(byteArrayOutputStream3, c10312.f4452);
                    i6 = i6 + 4 + (c10312.f4452 * i4);
                    int[] iArr = c10312.f4455;
                    int length3 = iArr.length;
                    int i8 = 0;
                    int i9 = 0;
                    while (i8 < length3) {
                        int i10 = iArr[i8];
                        AbstractC1582.m3693(byteArrayOutputStream3, i10 - i9);
                        i8++;
                        i4 = i4;
                        i9 = i10;
                    }
                } catch (Throwable th) {
                    try {
                        byteArrayOutputStream3.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        throw th;
                    }
                }
            }
            byte[] byteArray2 = byteArrayOutputStream3.toByteArray();
            if (i6 != byteArray2.length) {
                throw new IllegalStateException("Expected size " + i6 + ", does not match actual size " + byteArray2.length);
            }
            C3657 c3658 = new C3657(EnumC1426.CLASSES, byteArray2, true);
            byteArrayOutputStream3.close();
            arrayList.add(c3658);
            ByteArrayOutputStream byteArrayOutputStream4 = new ByteArrayOutputStream();
            int i11 = 0;
            int i12 = 0;
            while (i11 < c1039Arr.length) {
                try {
                    C1039 c10313 = c1039Arr[i11];
                    Iterator it3 = c10313.f4456.entrySet().iterator();
                    int iIntValue = i;
                    while (it3.hasNext()) {
                        iIntValue |= ((Integer) ((Map.Entry) it3.next()).getValue()).intValue();
                    }
                    ByteArrayOutputStream byteArrayOutputStream5 = new ByteArrayOutputStream();
                    try {
                        m4798(byteArrayOutputStream5, iIntValue, c10313);
                        byte[] byteArray3 = byteArrayOutputStream5.toByteArray();
                        byteArrayOutputStream5.close();
                        ByteArrayOutputStream byteArrayOutputStream6 = new ByteArrayOutputStream();
                        try {
                            m4799(byteArrayOutputStream6, c10313);
                            byte[] byteArray4 = byteArrayOutputStream6.toByteArray();
                            byteArrayOutputStream6.close();
                            AbstractC1582.m3693(byteArrayOutputStream4, i11);
                            int length4 = byteArray3.length + 2 + byteArray4.length;
                            int i13 = i12 + 6;
                            AbstractC1582.m3692(byteArrayOutputStream4, length4, 4);
                            AbstractC1582.m3693(byteArrayOutputStream4, iIntValue);
                            byteArrayOutputStream4.write(byteArray3);
                            byteArrayOutputStream4.write(byteArray4);
                            i12 = i13 + length4;
                            i11++;
                            i = 0;
                        } catch (Throwable th3) {
                            try {
                                byteArrayOutputStream6.close();
                                throw th3;
                            } catch (Throwable th4) {
                                th3.addSuppressed(th4);
                                throw th3;
                            }
                        }
                    } catch (Throwable th5) {
                        try {
                            byteArrayOutputStream5.close();
                            throw th5;
                        } catch (Throwable th6) {
                            th5.addSuppressed(th6);
                            throw th5;
                        }
                    }
                } catch (Throwable th7) {
                    try {
                        byteArrayOutputStream4.close();
                        throw th7;
                    } catch (Throwable th8) {
                        th7.addSuppressed(th8);
                        throw th7;
                    }
                }
            }
            byte[] byteArray5 = byteArrayOutputStream4.toByteArray();
            if (i12 != byteArray5.length) {
                throw new IllegalStateException("Expected size " + i12 + ", does not match actual size " + byteArray5.length);
            }
            C3657 c3659 = new C3657(EnumC1426.METHODS, byteArray5, true);
            byteArrayOutputStream4.close();
            arrayList.add(c3659);
            long size2 = 12 + ((long) (arrayList.size() * 16));
            AbstractC1582.m3692(byteArrayOutputStream, arrayList.size(), 4);
            for (int i14 = 0; i14 < arrayList.size(); i14++) {
                C3657 c36510 = (C3657) arrayList.get(i14);
                EnumC1426 enumC1426 = c36510.f12010;
                byte[] bArr7 = c36510.f12011;
                AbstractC1582.m3692(byteArrayOutputStream, enumC1426.getValue(), 4);
                AbstractC1582.m3692(byteArrayOutputStream, size2, 4);
                if (c36510.f12012) {
                    long length5 = bArr7.length;
                    byte[] bArrM36711 = AbstractC1582.m3679(bArr7);
                    arrayList2.add(bArrM36711);
                    AbstractC1582.m3692(byteArrayOutputStream, bArrM36711.length, 4);
                    AbstractC1582.m3692(byteArrayOutputStream, length5, 4);
                    length = bArrM36711.length;
                } else {
                    arrayList2.add(bArr7);
                    AbstractC1582.m3692(byteArrayOutputStream, bArr7.length, 4);
                    AbstractC1582.m3692(byteArrayOutputStream, 0L, 4);
                    length = bArr7.length;
                }
                size2 += (long) length;
            }
            for (int i15 = 0; i15 < arrayList2.size(); i15++) {
                byteArrayOutputStream.write((byte[]) arrayList2.get(i15));
            }
            return true;
        } catch (Throwable th9) {
            try {
                byteArrayOutputStream2.close();
                throw th9;
            } catch (Throwable th10) {
                th9.addSuppressed(th10);
                throw th9;
            }
        }
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛷᲁ, reason: contains not printable characters */
    public static RectF m4794(float[] fArr) {
        RectF rectF = new RectF(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);
        for (int i = 1; i < fArr.length; i += 2) {
            float fRound = Math.round(fArr[i - 1] * 10.0f) / 10.0f;
            float fRound2 = Math.round(fArr[i] * 10.0f) / 10.0f;
            float f = rectF.left;
            if (fRound < f) {
                f = fRound;
            }
            rectF.left = f;
            float f2 = rectF.top;
            if (fRound2 < f2) {
                f2 = fRound2;
            }
            rectF.top = f2;
            float f3 = rectF.right;
            if (fRound <= f3) {
                fRound = f3;
            }
            rectF.right = fRound;
            float f4 = rectF.bottom;
            if (fRound2 <= f4) {
                fRound2 = f4;
            }
            rectF.bottom = fRound2;
        }
        rectF.sort();
        return rectF;
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛷᲇ, reason: contains not printable characters */
    public static void m4795(SharedPreferencesC1298 sharedPreferencesC1298, File file, File file2) {
        String str = sharedPreferencesC1298.f5252;
        try {
            if (m4754(sharedPreferencesC1298, file)) {
                return;
            }
        } catch (IOException e) {
            Log.w("FastKV", str, e);
        }
        m4774(sharedPreferencesC1298);
        try {
            if (m4754(sharedPreferencesC1298, file2)) {
                return;
            }
        } catch (IOException e2) {
            Log.w("FastKV", str, e2);
        }
        m4774(sharedPreferencesC1298);
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛷᲈ, reason: contains not printable characters */
    public static void m4796(ByteArrayOutputStream byteArrayOutputStream, C1039 c1039) throws IOException {
        m4799(byteArrayOutputStream, c1039);
        int i = c1039.f4454;
        int[] iArr = c1039.f4455;
        int length = iArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            int i4 = iArr[i2];
            AbstractC1582.m3693(byteArrayOutputStream, i4 - i3);
            i2++;
            i3 = i4;
        }
        byte[] bArr = new byte[(((i * 2) + 7) & (-8)) / 8];
        for (Map.Entry entry : c1039.f4456.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            int iIntValue2 = ((Integer) entry.getValue()).intValue();
            if ((iIntValue2 & 2) != 0) {
                int i5 = iIntValue / 8;
                bArr[i5] = (byte) (bArr[i5] | (1 << (iIntValue % 8)));
            }
            if ((iIntValue2 & 4) != 0) {
                int i6 = iIntValue + i;
                int i7 = i6 / 8;
                bArr[i7] = (byte) ((1 << (i6 % 8)) | bArr[i7]);
            }
        }
        byteArrayOutputStream.write(bArr);
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛸᛱ, reason: contains not printable characters */
    public static void m4797(ByteArrayOutputStream byteArrayOutputStream, C1039 c1039, String str) throws IOException {
        Charset charset = StandardCharsets.UTF_8;
        AbstractC1582.m3693(byteArrayOutputStream, str.getBytes(charset).length);
        AbstractC1582.m3693(byteArrayOutputStream, c1039.f4452);
        AbstractC1582.m3692(byteArrayOutputStream, c1039.f4453, 4);
        AbstractC1582.m3692(byteArrayOutputStream, c1039.f4450, 4);
        AbstractC1582.m3692(byteArrayOutputStream, c1039.f4454, 4);
        byteArrayOutputStream.write(str.getBytes(charset));
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛸᛲ, reason: contains not printable characters */
    public static void m4798(ByteArrayOutputStream byteArrayOutputStream, int i, C1039 c1039) throws IOException {
        int i2 = c1039.f4454;
        byte[] bArr = new byte[(((Integer.bitCount(i & (-2)) * i2) + 7) & (-8)) / 8];
        for (Map.Entry entry : c1039.f4456.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            int iIntValue2 = ((Integer) entry.getValue()).intValue();
            int i3 = 0;
            for (int i4 = 1; i4 <= 4; i4 <<= 1) {
                if (i4 != 1 && (i4 & i) != 0) {
                    if ((i4 & iIntValue2) == i4) {
                        int i5 = (i3 * i2) + iIntValue;
                        int i6 = i5 / 8;
                        bArr[i6] = (byte) ((1 << (i5 % 8)) | bArr[i6]);
                    }
                    i3++;
                }
            }
        }
        byteArrayOutputStream.write(bArr);
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛸᛳ, reason: contains not printable characters */
    public static void m4799(ByteArrayOutputStream byteArrayOutputStream, C1039 c1039) throws IOException {
        int i = 0;
        for (Map.Entry entry : c1039.f4456.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            if ((((Integer) entry.getValue()).intValue() & 1) != 0) {
                AbstractC1582.m3693(byteArrayOutputStream, iIntValue - i);
                AbstractC1582.m3693(byteArrayOutputStream, 0);
                i = iIntValue;
            }
        }
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛸᛴ, reason: contains not printable characters */
    public static boolean m4800(SharedPreferencesC1298 sharedPreferencesC1298, C0272 c0272) {
        RandomAccessFile randomAccessFile;
        RandomAccessFile randomAccessFile2;
        String str = sharedPreferencesC1298.f5252;
        String str2 = sharedPreferencesC1298.f5251;
        try {
            int length = ((byte[]) c0272.f2024).length;
            File file = new File(str2, str + ".kva");
            File file2 = new File(str2, str + ".kvb");
            if (!AbstractC1583.m3710(file) || !AbstractC1583.m3710(file2)) {
                throw new Exception("open file failed");
            }
            randomAccessFile = new RandomAccessFile(file, "rw");
            long j = length;
            try {
                randomAccessFile.setLength(j);
                FileChannel channel = randomAccessFile.getChannel();
                sharedPreferencesC1298.f5269 = channel;
                FileChannel.MapMode mapMode = FileChannel.MapMode.READ_WRITE;
                MappedByteBuffer map = channel.map(mapMode, 0L, j);
                sharedPreferencesC1298.f5271 = map;
                ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                map.order(byteOrder);
                sharedPreferencesC1298.f5271.put((byte[]) c0272.f2024, 0, sharedPreferencesC1298.f5255);
                randomAccessFile2 = new RandomAccessFile(file2, "rw");
                try {
                    randomAccessFile2.setLength(j);
                    FileChannel channel2 = randomAccessFile2.getChannel();
                    sharedPreferencesC1298.f5270 = channel2;
                    MappedByteBuffer map2 = channel2.map(mapMode, 0L, j);
                    sharedPreferencesC1298.f5272 = map2;
                    map2.order(byteOrder);
                    sharedPreferencesC1298.f5272.put((byte[]) c0272.f2024, 0, sharedPreferencesC1298.f5255);
                    return true;
                } catch (Exception e) {
                    e = e;
                    AbstractC1583.m3696(randomAccessFile);
                    AbstractC1583.m3696(randomAccessFile2);
                    sharedPreferencesC1298.f5269 = null;
                    sharedPreferencesC1298.f5270 = null;
                    sharedPreferencesC1298.f5271 = null;
                    sharedPreferencesC1298.f5272 = null;
                    Log.e("FastKV", str, e);
                    return false;
                }
            } catch (Exception e2) {
                e = e2;
                randomAccessFile2 = null;
            }
        } catch (Exception e3) {
            e = e3;
            randomAccessFile = null;
            randomAccessFile2 = null;
        }
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛸᛵ, reason: contains not printable characters */
    public static boolean m4801(SharedPreferencesC1298 sharedPreferencesC1298) {
        String str = sharedPreferencesC1298.f5252;
        String str2 = sharedPreferencesC1298.f5251;
        try {
            File file = new File(str2, str + ".tmp");
            if (!AbstractC1583.m3710(file)) {
                return false;
            }
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
            try {
                randomAccessFile.setLength(sharedPreferencesC1298.f5255);
                randomAccessFile.write((byte[]) sharedPreferencesC1298.f5259.f2024, 0, sharedPreferencesC1298.f5255);
                randomAccessFile.getFD().sync();
                randomAccessFile.close();
                File file2 = new File(str2, str + ".kvc");
                if (!(file.renameTo(file2) || ((!file2.exists() || file2.delete()) && file.renameTo(file2)))) {
                    Log.w("FastKV", str, new Exception("rename failed"));
                    return false;
                }
                ArrayList arrayList = sharedPreferencesC1298.f5262;
                if (!arrayList.isEmpty()) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        AbstractC0344.m1343().execute(new RunnableC0245(sharedPreferencesC1298, (String) it.next(), 2));
                    }
                    arrayList.clear();
                }
                return true;
            } catch (Throwable th) {
                try {
                    randomAccessFile.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Exception e) {
            Log.e("FastKV", str, e);
            return false;
        }
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛴᲈ, reason: contains not printable characters */
    public abstract void mo4802();

    /* JADX INFO: renamed from: ᛱᛱᛱᛵᛱ */
    public abstract void mo1885(int i);

    /* JADX INFO: renamed from: ᛱᛱᛱᛵᛲ */
    public abstract void mo1886(Typeface typeface, boolean z);

    /* JADX INFO: renamed from: ᛱᛱᛱᛵᛳ, reason: contains not printable characters */
    public abstract void mo4803();
}
