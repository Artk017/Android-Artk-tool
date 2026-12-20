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
        AbstractC3234."<this>";
        AbstractC3234."after";
        Object objM6782 = AbstractC3686.m6782(cls);
        interfaceC1535.invoke(objM6782);
        return objM6782;
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᛳ, reason: contains not printable characters */
    public static final Object m4705(Class cls, Object... objArr) {
        AbstractC3234."<this>";
        cls.getClass();
        AbstractC3234."args";
        Object objNewInstance = XposedHelpers.newInstance(cls, Arrays.copyOf(objArr, objArr.length));
        AbstractC3234."newInstance(...)";
        objNewInstance.getClass();
        return objNewInstance;
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᛴ, reason: contains not printable characters */
    public static final Object m4706(Class cls, Object[] objArr, InterfaceC1535 interfaceC1535) {
        AbstractC3234."<this>";
        AbstractC3234."args";
        AbstractC3234."after";
        Object objM4705 = m4705(cls, Arrays.copyOf(objArr, objArr.length));
        interfaceC1535.invoke(objM4705);
        return objM4705;
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᛵ, reason: contains not printable characters */
    public static final Object m4707(Object obj, String str, Object... objArr) {
        AbstractC3234."<this>";
        obj.getClass();
        AbstractC3234."name";
        AbstractC3234."args";
        return XposedHelpers.callMethod(obj, str, Arrays.copyOf(objArr, objArr.length));
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᛶ, reason: contains not printable characters */
    public static final Object m4708(Object obj, InterfaceC1535 interfaceC1535, Object... objArr) {
        AbstractC3234."<this>";
        obj.getClass();
        AbstractC3234."filter";
        AbstractC3234."args";
        C2373 c2373 = new C2373();
        c2373.f8194 = obj;
        c2373.m1462(obj.getClass());
        interfaceC1535.invoke(c2373);
        return c2373.m5225(Arrays.copyOf(objArr, objArr.length));
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᛷ, reason: contains not printable characters */
    public static final void m4709(Object obj, String str, Object... objArr) {
        AbstractC3234."<this>";
        AbstractC3234."name";
        AbstractC3234."args";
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
        AbstractC3234."first(...)";
        memberM1461.getClass();
        m4751(memberM1461, obj, Arrays.copyOf(objArr, objArr.length));
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᛸ, reason: contains not printable characters */
    public static final Object m4710(Class cls, String str, Object... objArr) {
        AbstractC3234."<this>";
        cls.getClass();
        AbstractC3234."name";
        AbstractC3234."args";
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
        AbstractC3234."<this>";
        cls.getClass();
        AbstractC3234."filter";
        C0769 c0769 = new C0769();
        c0769.m1462(cls);
        interfaceC1535.invoke(c0769);
        Member memberM1461 = c0769.m1461();
        AbstractC3234."first(...)";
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
        AbstractC3234."<this>";
        AbstractC3234."classLoader";
        int i = C2373.f8193;
        Method methodInstance = new C1038(str).getMethodInstance(classLoaderM3825);
        methodInstance.setAccessible(true);
        AbstractC3234."getMethodByDescriptor(...)";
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
        AbstractC3234."<this>";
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
        AbstractC3234."<this>";
        obj.getClass();
        AbstractC3234."filter";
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
        AbstractC3234."<this>";
        obj.getClass();
        AbstractC3234."name";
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
        AbstractC3234."<this>";
        AbstractC3234."name";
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
        AbstractC3234."<this>";
        member.getClass();
        AbstractC3234."callback";
        interfaceC3675.getClass();
        return AbstractC3683.m6757(member, i, interfaceC3675);
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛳᛳ, reason: contains not printable characters */
    public static final void m4733(C0766 c0766, InterfaceC3675 interfaceC3675) {
        AbstractC3234."<this>";
        c0766.getClass();
        AbstractC3234."callback";
        m4732(m4787(c0766), 50, interfaceC3675);
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛳᛴ, reason: contains not printable characters */
    public static final void m4734(C2371 c2371, InterfaceC3675 interfaceC3675) {
        AbstractC3234."<this>";
        c2371.getClass();
        AbstractC3234."callback";
        m4732(m4791(c2371), 50, interfaceC3675);
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛳᛶ, reason: contains not printable characters */
    public static void m4736(Method method, InterfaceC1535 interfaceC1535, InterfaceC3675 interfaceC3675) {
        AbstractC3234."<this>";
        AbstractC3234."whence";
        AbstractC3234."callback";
        AbstractC3683.m6757(method, 50, new C0359(interfaceC1535, interfaceC3675, 1));
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛳᛷ, reason: contains not printable characters */
    public static void m4737(List list, InterfaceC3675 interfaceC3675) {
        AbstractC3234."<this>";
        list.getClass();
        AbstractC3234."callback";
        Iterator it = list.iterator();
        while (it.hasNext()) {
            m4732((Member) it.next(), 50, interfaceC3675);
        }
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛳᛸ, reason: contains not printable characters */
    public static void m4738(C1037 c1037, InterfaceC3675 interfaceC3675) {
        AbstractC3234."<this>";
        AbstractC3234."callback";
        m4732(m4789(c1037), 50, interfaceC3675);
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛳᤝ, reason: contains not printable characters */
    public static void m4739(C2368 c2368, InterfaceC3675 interfaceC3675) {
        AbstractC3234."<this>";
        c2368.getClass();
        AbstractC3234."callback";
        m4732(m4790(c2368), 50, interfaceC3675);
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛳᤞ, reason: contains not printable characters */
    public static void m4740(List list, InterfaceC3675 interfaceC3675) {
        AbstractC3234."<this>";
        list.getClass();
        AbstractC3234."callback";
        Iterator it = list.iterator();
        while (it.hasNext()) {
            m4733((C0766) it.next(), interfaceC3675);
        }
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛳᲀ, reason: contains not printable characters */
    public static final C3465 m4741(Member member, int i, InterfaceC3676 interfaceC3676) {
        AbstractC3234."<this>";
        member.getClass();
        AbstractC3234."callback";
        interfaceC3676.getClass();
        return AbstractC3683.m6760(member, i, interfaceC3676);
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛳᲁ, reason: contains not printable characters */
    public static final void m4742(C0766 c0766, InterfaceC3676 interfaceC3676) {
        AbstractC3234."<this>";
        c0766.getClass();
        AbstractC3234."callback";
        m4741(m4787(c0766), 50, interfaceC3676);
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛳᲈ, reason: contains not printable characters */
    public static void m4744(List list, InterfaceC3676 interfaceC3676) {
        AbstractC3234."<this>";
        list.getClass();
        AbstractC3234."callback";
        Iterator it = list.iterator();
        while (it.hasNext()) {
            m4741((Member) it.next(), 50, interfaceC3676);
        }
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛴᛱ, reason: contains not printable characters */
    public static void m4745(C1037 c1037, InterfaceC3676 interfaceC3676) {
        AbstractC3234."<this>";
        AbstractC3234."callback";
        m4741(m4789(c1037), 50, interfaceC3676);
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛴᛲ, reason: contains not printable characters */
    public static void m4746(C2368 c2368, InterfaceC3676 interfaceC3676) {
        AbstractC3234."<this>";
        c2368.getClass();
        AbstractC3234."callback";
        m4741(m4790(c2368), 50, interfaceC3676);
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛴᛳ, reason: contains not printable characters */
    public static void m4747(Class cls, InterfaceC3676 interfaceC3676) {
        AbstractC3234."<this>";
        cls.getClass();
        AbstractC3234."callback";
        AbstractC3683.m6763(cls, interfaceC3676);
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛴᛴ, reason: contains not printable characters */
    public static void m4748(Class cls, String str, InterfaceC3676 interfaceC3676) {
        AbstractC3234."<this>";
        AbstractC3234."name";
        AbstractC3234."callback";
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
        AbstractC3234."<this>";
        AbstractC3234."callback";
        Method[] declaredMethods = cls.getDeclaredMethods();
        AbstractC3234."getDeclaredMethods(...)";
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
        AbstractC3234."<this>";
        AbstractC3234."callback";
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C2371 c2371 = (C2371) it.next();
            AbstractC3234."<this>";
            c2371.getClass();
            AbstractC3234."callback";
            m4741(m4791(c2371), 50, interfaceC3676);
        }
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛴᛷ, reason: contains not printable characters */
    public static final Object m4751(Member member, Object obj, Object... objArr) {
        AbstractC3234."<this>";
        AbstractC3234."args";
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
        AbstractC3234."<this>";
        cls.getClass();
        AbstractC3234."name";
        str.getClass();
        AbstractC3234."paramTypes";
        C3684 c3684M3726 = AbstractC1584.m3726(cls);
        c3684M3726.f12041 = str;
        c3684M3726.m6779((Class[]) Arrays.copyOf(clsArr, clsArr.length));
        Method methodM6774 = c3684M3726.m6774();
        AbstractC3234."getApi(...)";
        methodM6774.getClass();
        return methodM6774;
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛴᲁ, reason: contains not printable characters */
    public static final Method m4756(Class cls, InterfaceC1535 interfaceC1535) {
        AbstractC3234."<this>";
        cls.getClass();
        AbstractC3234."filter";
        C2373 c2373M5224 = C2373.m5224(cls);
        interfaceC1535.invoke(c2373M5224);
        Member memberM1461 = c2373M5224.m1461();
        AbstractC3234."first(...)";
        memberM1461.getClass();
        return (Method) memberM1461;
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛴᲇ, reason: contains not printable characters */
    public static final List m4757(Class cls, InterfaceC1535 interfaceC1535) {
        AbstractC3234."<this>";
        cls.getClass();
        AbstractC3234."filter";
        C2373 c2373M5224 = C2373.m5224(cls);
        interfaceC1535.invoke(c2373M5224);
        c2373M5224.m1460();
        List list = c2373M5224.f2428;
        AbstractC3234."getResult(...)";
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
        AbstractC3234."<this>";
        member.getClass();
        AbstractC3234."callback";
        return AbstractC3683.m6766(member, interfaceC3677);
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛵᲈ, reason: contains not printable characters */
    public static final void m4768(C2371 c2371, InterfaceC3677 interfaceC3677) {
        AbstractC3234."<this>";
        c2371.getClass();
        AbstractC3234."callback";
        m4767(m4791(c2371), interfaceC3677);
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛶᛲ, reason: contains not printable characters */
    public static final C3465 m4770(Member member, Object obj) {
        AbstractC3234."<this>";
        member.getClass();
        return AbstractC3683.m6768(member, obj);
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛶᛳ, reason: contains not printable characters */
    public static final C3465 m4771(Member member) {
        AbstractC3234."<this>";
        member.getClass();
        return AbstractC3683.m6769(member);
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛶᛴ, reason: contains not printable characters */
    public static void m4772(ArrayList arrayList) {
        AbstractC3234."<this>";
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
        AbstractC3234."<this>";
        AbstractC3234."name";
        AbstractC3234."value";
        XposedHelpers.setObjectField(obj, str, interfaceC1524.invoke());
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛶᤞ, reason: contains not printable characters */
    public static final void m4778(Object obj, InterfaceC1535 interfaceC1535) {
        AbstractC3234."<this>";
        AbstractC3234."filter";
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
        AbstractC3234."<this>";
        obj.getClass();
        AbstractC3234."name";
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
        AbstractC3234."<this>";
        if (Modifier.isAbstract(constructor.getModifiers())) {
            return;
        }
        String name = constructor.getDeclaringClass().getName();
        if (name.startsWith(AbstractC3234."java.") || name.startsWith(AbstractC3234."android.") || name.startsWith(AbstractC3234."javax.") || name.startsWith(AbstractC3234."org.w3c.") || name.startsWith(AbstractC3234."kotlin.") || name.startsWith(AbstractC3234."androidx.")) {
            return;
        }
        AbstractC3683.m6758(constructor, new C3159(25));
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛶᲈ, reason: contains not printable characters */
    public static void m4782(Member member, InterfaceC1535 interfaceC1535) {
        AbstractC3234."<this>";
        member.getClass();
        AbstractC3234."startHookHandler";
        C3217 c3217 = new C3217();
        interfaceC1535.invoke(c3217);
        InterfaceC3676 interfaceC3676 = c3217.f10932;
        Object obj = AbstractC3683.f12035;
        if (interfaceC3676 == null) {
            return;
        }
        final C2683 c2683 = new C2683(interfaceC3676);
        AbstractC3234."callback";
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
        AbstractC3234."<this>";
        str.getClass();
        Class clsM6748 = AbstractC3662.m6748(str);
        AbstractC3234."loadEx(...)";
        clsM6748.getClass();
        return clsM6748;
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛷᛳ, reason: contains not printable characters */
    public static final Class m4785(C0967 c0967) {
        AbstractC3234."<this>";
        c0967.getClass();
        try {
            ClassLoader classLoaderM3825 = C1678.m3825();
            C2410 c2410 = AbstractC1807.f6715;
            Class clsM4090 = AbstractC1807.m4090(c0967.f4411, classLoaderM3825);
            AbstractC3234."findClass(...)";
            return clsM4090;
        } catch (ClassNotFoundException e) {
            C1199.m2954(e);
            return null;
        }
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛷᛴ, reason: contains not printable characters */
    public static final Class m4786(String str) {
        AbstractC3234."<this>";
        try {
            return AbstractC3662.m6748(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛷᛵ, reason: contains not printable characters */
    public static final Constructor m4787(C0766 c0766) {
        AbstractC3234."<this>";
        c0766.getClass();
        return c0766.f3855;
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛷᛶ, reason: contains not printable characters */
    public static final Field m4788(C0969 c0969) {
        Field fieldFindField;
        AbstractC3234."<this>";
        try {
            fieldFindField = c0969.m2646(C1678.m3825(), null);
        } catch (Throwable unused) {
            fieldFindField = XposedHelpers.findField(AbstractC3662.m6748(c0969.f4412), c0969.f4413);
        }
        AbstractC3234."findField(...)";
        fieldFindField.getClass();
        return fieldFindField;
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛷᛷ, reason: contains not printable characters */
    public static final Executable m4789(C1037 c1037) {
        AbstractC3234."<this>";
        c1037.getClass();
        Executable executableM4044 = AbstractC1764.m4044(c1037);
        AbstractC3234."findMember(...)";
        executableM4044.getClass();
        return executableM4044;
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛷᛸ, reason: contains not printable characters */
    public static final Executable m4790(C2368 c2368) {
        AbstractC3234."<this>";
        c2368.getClass();
        Executable executableM4044 = AbstractC1764.m4044(new C1037(c2368.f8173));
        AbstractC3234."findMember(...)";
        executableM4044.getClass();
        return executableM4044;
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛷᤝ, reason: contains not printable characters */
    public static final Method m4791(C2371 c2371) {
        AbstractC3234."<this>";
        c2371.getClass();
        return c2371.f8190;
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛷᤞ, reason: contains not printable characters */
    public static final Method m4792(List list) {
        AbstractC3234."<this>";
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
