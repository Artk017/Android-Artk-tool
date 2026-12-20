package top.hookvip.pro.core;

import android.util.Base64;
import android.view.View;
import java.lang.reflect.Constructor;
import java.lang.reflect.Member;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentSkipListMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: top.hookvip.pro.core.ᛱᛱᛳᲈᤝ, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-54b0e79b7b518b5af5e0a45040cdb6511c01af55393c24ab6c3ab6107e3ac7ea */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0609 implements InterfaceC3676, InterfaceC3677, InterfaceC2491, InterfaceC3665, InterfaceC2663, InterfaceC3663 {

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᤝ, reason: contains not printable characters */
    public final /* synthetic */ int f3108;

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᛱ, reason: contains not printable characters */
    public static /* synthetic */ void m1950() {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᛷ, reason: contains not printable characters */
    public static /* synthetic */ void m1951(int i, Object obj, Object obj2, String str) {
        throw new C1845(str + obj + obj2 + i);
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᛸ, reason: contains not printable characters */
    public static /* synthetic */ void m1952(Object obj, StringBuilder sb) {
        sb.append(obj);
        throw new IllegalArgumentException(sb.toString());
    }

    /* JADX INFO: renamed from: ᛱᛱᛱᛱᤝ, reason: contains not printable characters */
    public static /* synthetic */ void m1953(String str, Object obj) {
        throw new C1974(str + ((Object) obj.toString()));
    }

    @Override // top.hookvip.pro.core.InterfaceC3665
    /* JADX INFO: renamed from: ᛱᛱᛱᛱᛲ */
    public void mo1847(C3664 c3664) throws JSONException {
        switch (this.f3108) {
            case 18:
                String strM6749 = c3664.m6749();
                if (strM6749 != null) {
                    int iHashCode = strM6749.hashCode();
                    if (iHashCode != -1743394414) {
                        if (iHashCode != -1092477683) {
                            if (iHashCode == 339204258 && strM6749.equals(AbstractC3234."user_info")) {
                                JSONObject jSONObject = new JSONObject();
                                String strM6206 = AbstractC3234."account";
                                JSONObject jSONObject2 = new JSONObject();
                                String strM6207 = AbstractC3234."wechat";
                                JSONObject jSONObject3 = new JSONObject();
                                jSONObject3.put(AbstractC3234."avatar", AbstractC1456.m3398());
                                jSONObject3.put(AbstractC3234."nickname", AbstractC1456.m3402());
                                jSONObject2.put(strM6207, jSONObject3);
                                jSONObject.put(strM6206, jSONObject2);
                                jSONObject.put(AbstractC3234."avatar", AbstractC1456.m3398());
                                jSONObject.put(AbstractC3234."nickname", AbstractC1456.m3402());
                                jSONObject.put(AbstractC3234."register_time", System.currentTimeMillis());
                                jSONObject.put(AbstractC3234."uid", AbstractC3234."888888");
                                jSONObject.put(AbstractC3234."vip", new JSONObject().put(AbstractC3234."available", true).put(AbstractC3234."vip_expire", 113143670061000L));
                                String string = jSONObject.toString();
                                AbstractC3234."run(...)";
                                string.getClass();
                                c3664.m6751(string);
                            }
                            break;
                        } else if (strM6749.equals(AbstractC3234."ltoken")) {
                            c3664.m6751(AbstractC3234."lovejiuwu");
                            break;
                        }
                    } else if (strM6749.equals(AbstractC3234."is_pro_user")) {
                        c3664.m6751(Boolean.TRUE);
                        break;
                    }
                }
                break;
            case 26:
                if (AbstractC1821.m4109(c3664.m6749(), AbstractC3234."100")) {
                    c3664.m6751(Boolean.TRUE);
                }
                break;
            default:
                String strM67410 = c3664.m6749();
                if (strM67410 != null) {
                    switch (strM67410.hashCode()) {
                        case -2117025305:
                            if (strM67410.equals(AbstractC3234."nick_name")) {
                                c3664.m6751(AbstractC1456.m3402());
                                break;
                            }
                            break;
                        case -1405959847:
                            if (strM67410.equals(AbstractC3234."avatar")) {
                                c3664.m6751(AbstractC1456.m3398());
                                break;
                            }
                            break;
                        case -197922695:
                            if (strM67410.equals(AbstractC3234."use_fuser")) {
                                c3664.m6751(Boolean.TRUE);
                                break;
                            }
                            break;
                        case 341203229:
                            if (strM67410.equals(AbstractC3234."subscription")) {
                                c3664.m6751(1);
                                break;
                            }
                            break;
                    }
                }
                break;
        }
    }

    @Override // top.hookvip.pro.core.InterfaceC3676
    /* JADX INFO: renamed from: ᛱᛱᛱᛱᛳ */
    public void mo1851(C3672 c3672) {
        final int i = 1;
        final int i2 = 0;
        switch (this.f3108) {
            case C3103.tagList /* 0 */:
                AbstractC3234."param";
                Object obj = c3672.m1473()[0];
                if (obj != null) {
                    C0610.m1956(obj);
                    break;
                }
                break;
            case 15:
                AbstractC3234."doPost";
                AbstractC1583.m3698(AbstractC3234."doPost", c3672.m1473());
                String str = (String) c3672.m1473()[0];
                int parameterCount = c3672.m1477().getParameterCount();
                if (parameterCount == 2) {
                    Class<?> cls = c3672.m1473()[1].getClass();
                    if (!AbstractC3244.m6218(str, AbstractC3234."/api/media/image/template/jigsaw")) {
                        C0856.m2389(cls, new C0551(28));
                    } else {
                        C0856.m2389(cls, new C0551(27));
                    }
                    break;
                } else if (parameterCount == 3) {
                    final Map map = (Map) c3672.m1473()[1];
                    Class<?> cls2 = c3672.m1473()[2].getClass();
                    if (AbstractC3251.m6238(str, AbstractC3234."/api/login/check", false)) {
                        AbstractC2084.m4707(map, AbstractC3234."put", AbstractC3234."isVip", AbstractC3234."0");
                        C0856.m2389(cls2, new C0551(29));
                    } else if (!AbstractC3244.m6218(str, AbstractC3234."/api/media/image/check/data")) {
                        C0856.m2389(cls2, new InterfaceC1535() { // from class: top.hookvip.pro.core.ᛱᛱᛵᛳᲈ
                            /* JADX INFO: renamed from: ᛱᛱᛱᛱᛱ, reason: contains not printable characters */
                            private final Object m2365(Object obj2) throws JSONException {
                                JSONObject jSONObject = (JSONObject) obj2;
                                AbstractC3234."json";
                                jSONObject.getClass();
                                String strM6206 = AbstractC3234."get";
                                Object[] objArr = {AbstractC3234."method"};
                                Map map2 = map;
                                String str2 = (String) AbstractC2084.m4707(map2, strM6206, objArr);
                                String str3 = (String) AbstractC2084.m4707(map2, AbstractC3234."get", AbstractC3234."data");
                                int iHashCode = str2.hashCode();
                                if (iHashCode != -1897342725) {
                                    if (iHashCode != -934688387) {
                                        if (iHashCode == 102853230 && str2.equals(AbstractC3234."leica")) {
                                            JSONArray jSONArray = new JSONArray(str3);
                                            jSONObject.put(AbstractC3234."code", 200);
                                            jSONObject.put(AbstractC3234."data", String.valueOf(jSONArray));
                                            return jSONObject;
                                        }
                                    } else if (str2.equals(AbstractC3234."longJigsaw")) {
                                        JSONArray jSONArray2 = new JSONArray(str3);
                                        jSONObject.put(AbstractC3234."code", 200);
                                        jSONObject.put(AbstractC3234."data", String.valueOf(jSONArray2));
                                        return jSONObject;
                                    }
                                } else if (str2.equals(AbstractC3234."templateJigsaw")) {
                                    jSONObject.put(AbstractC3234."code", 200);
                                    jSONObject.put(AbstractC3234."data", str3);
                                    return jSONObject;
                                }
                                AbstractC1583.m3698(AbstractC3234."json", jSONObject);
                                return jSONObject;
                            }

                            @Override // top.hookvip.pro.core.InterfaceC1535
                            public final Object invoke(Object obj2) throws JSONException {
                                switch (i) {
                                    case C3103.tagList /* 0 */:
                                        return m2365(obj2);
                                    default:
                                        JSONObject jSONObject = (JSONObject) obj2;
                                        AbstractC3234."json";
                                        jSONObject.getClass();
                                        String strM6206 = AbstractC3234."imagePath";
                                        Map map2 = map;
                                        if (map2.containsKey(strM6206)) {
                                            jSONObject.put(AbstractC3234."code", 200);
                                            Object obj3 = map2.get(AbstractC3234."imagePath");
                                            AbstractC3234."null cannot be cast to non-null type kotlin.String";
                                            obj3.getClass();
                                            jSONObject.put(AbstractC3234."data", Base64.encodeToString(((String) obj3).getBytes(StandardCharsets.UTF_8), 0));
                                        } else if (map2.containsKey(AbstractC3234."url")) {
                                            jSONObject.put(AbstractC3234."code", 200);
                                            jSONObject.put(AbstractC3234."data", map2.get(AbstractC3234."url"));
                                        } else if (map2.containsKey(AbstractC3234."picUrl")) {
                                            jSONObject.put(AbstractC3234."code", 200);
                                            jSONObject.put(AbstractC3234."data", map2.get(AbstractC3234."picUrl"));
                                        }
                                        return jSONObject;
                                }
                            }
                        });
                    } else {
                        C0856.m2389(cls2, new InterfaceC1535() { // from class: top.hookvip.pro.core.ᛱᛱᛵᛳᲈ
                            /* JADX INFO: renamed from: ᛱᛱᛱᛱᛱ, reason: contains not printable characters */
                            private final Object m2365(Object obj2) throws JSONException {
                                JSONObject jSONObject = (JSONObject) obj2;
                                AbstractC3234."json";
                                jSONObject.getClass();
                                String strM6206 = AbstractC3234."get";
                                Object[] objArr = {AbstractC3234."method"};
                                Map map2 = map;
                                String str2 = (String) AbstractC2084.m4707(map2, strM6206, objArr);
                                String str3 = (String) AbstractC2084.m4707(map2, AbstractC3234."get", AbstractC3234."data");
                                int iHashCode = str2.hashCode();
                                if (iHashCode != -1897342725) {
                                    if (iHashCode != -934688387) {
                                        if (iHashCode == 102853230 && str2.equals(AbstractC3234."leica")) {
                                            JSONArray jSONArray = new JSONArray(str3);
                                            jSONObject.put(AbstractC3234."code", 200);
                                            jSONObject.put(AbstractC3234."data", String.valueOf(jSONArray));
                                            return jSONObject;
                                        }
                                    } else if (str2.equals(AbstractC3234."longJigsaw")) {
                                        JSONArray jSONArray2 = new JSONArray(str3);
                                        jSONObject.put(AbstractC3234."code", 200);
                                        jSONObject.put(AbstractC3234."data", String.valueOf(jSONArray2));
                                        return jSONObject;
                                    }
                                } else if (str2.equals(AbstractC3234."templateJigsaw")) {
                                    jSONObject.put(AbstractC3234."code", 200);
                                    jSONObject.put(AbstractC3234."data", str3);
                                    return jSONObject;
                                }
                                AbstractC1583.m3698(AbstractC3234."json", jSONObject);
                                return jSONObject;
                            }

                            @Override // top.hookvip.pro.core.InterfaceC1535
                            public final Object invoke(Object obj2) throws JSONException {
                                switch (i2) {
                                    case C3103.tagList /* 0 */:
                                        return m2365(obj2);
                                    default:
                                        JSONObject jSONObject = (JSONObject) obj2;
                                        AbstractC3234."json";
                                        jSONObject.getClass();
                                        String strM6206 = AbstractC3234."imagePath";
                                        Map map2 = map;
                                        if (map2.containsKey(strM6206)) {
                                            jSONObject.put(AbstractC3234."code", 200);
                                            Object obj3 = map2.get(AbstractC3234."imagePath");
                                            AbstractC3234."null cannot be cast to non-null type kotlin.String";
                                            obj3.getClass();
                                            jSONObject.put(AbstractC3234."data", Base64.encodeToString(((String) obj3).getBytes(StandardCharsets.UTF_8), 0));
                                        } else if (map2.containsKey(AbstractC3234."url")) {
                                            jSONObject.put(AbstractC3234."code", 200);
                                            jSONObject.put(AbstractC3234."data", map2.get(AbstractC3234."url"));
                                        } else if (map2.containsKey(AbstractC3234."picUrl")) {
                                            jSONObject.put(AbstractC3234."code", 200);
                                            jSONObject.put(AbstractC3234."data", map2.get(AbstractC3234."picUrl"));
                                        }
                                        return jSONObject;
                                }
                            }
                        });
                    }
                    break;
                }
                break;
            case 17:
                AbstractC3234."param";
                Map map2 = (Map) c3672.m1473()[0];
                map2.getClass();
                LinkedHashMap linkedHashMap = new LinkedHashMap(map2);
                linkedHashMap.put(AbstractC3234."dmtr_pro", 1);
                c3672.m6756(0, linkedHashMap);
                break;
            case 21:
                AbstractC3234."it";
                Object obj2 = c3672.m1473()[0];
                AbstractC3234."null cannot be cast to non-null type kotlin.Int";
                obj2.getClass();
                c3672.m1473()[0] = Integer.valueOf(((Integer) obj2).intValue() & (-8193));
                break;
            case 22:
                AbstractC3234."param";
                c3672.m1473()[0] = String.valueOf(113143670061L);
                c3672.m1473()[1] = AbstractC3234."1";
                c3672.m1473()[2] = String.valueOf(113143670061L);
                Member memberM1476 = c3672.m1476();
                AbstractC3234."null cannot be cast to non-null type java.lang.reflect.Constructor<*>";
                Class<?>[] parameterTypes = ((Constructor) memberM1476).getParameterTypes();
                AbstractC3234."getParameterTypes(...)";
                parameterTypes.getClass();
                int length = parameterTypes.length;
                while (i2 < length) {
                    Class<?> cls3 = parameterTypes[i2];
                    if (AbstractC1821.m4109(cls3, Boolean.TYPE)) {
                        c3672.m1473()[i2] = Boolean.TRUE;
                    } else if (AbstractC1821.m4109(cls3, Integer.TYPE)) {
                        c3672.m1473()[i2] = 1000000;
                    }
                    i2++;
                }
                break;
            case 23:
                AbstractC3234."param";
                Object obj3 = c3672.m1473()[0];
                if (obj3 != null && !((Boolean) AbstractC2084.m4726(AbstractC3234."canFollow", obj3)).booleanValue()) {
                    AbstractC2084.m4779(AbstractC3234."followUserNum", obj3, 5200000);
                    AbstractC2084.m4779(AbstractC3234."fansNum", obj3, 13140000);
                    AbstractC2084.m4779(AbstractC3234."recvDiggNum", obj3, 9990000);
                }
                break;
            default:
                AbstractC3234."param";
                c3672.m1473()[0] = null;
                break;
        }
    }

    @Override // top.hookvip.pro.core.InterfaceC3677
    /* JADX INFO: renamed from: ᛱᛱᛱᛱᛴ, reason: contains not printable characters */
    public Object mo1954(C3678 c3678) {
        switch (this.f3108) {
            case C3103.tagSet /* 1 */:
                AbstractC3234."it";
                return null;
            case 2:
                AbstractC3234."param";
                Object objM1478 = c3678.m1478();
                AbstractC3234."null cannot be cast to non-null type kotlin.Any";
                objM1478.getClass();
                AbstractC2084.m4707(objM1478, AbstractC3234."hideBanner", new Object[0]);
                return null;
            default:
                AbstractC3234."it";
                return 113143670061000L;
        }
    }

    @Override // top.hookvip.pro.core.InterfaceC2491
    /* JADX INFO: renamed from: ᛱᛱᛱᛱᛵ, reason: contains not printable characters */
    public Object mo1955() {
        switch (this.f3108) {
            case 6:
                return new C2114();
            case 7:
                return new LinkedHashMap();
            case 8:
                return new TreeMap();
            case 9:
                return new ConcurrentHashMap();
            case 10:
                return new ConcurrentSkipListMap();
            case 11:
                return new ArrayList();
            case 12:
                return new LinkedHashSet();
            case 13:
                return new TreeSet();
            default:
                return new ArrayDeque();
        }
    }

    @Override // top.hookvip.pro.core.InterfaceC3663
    /* JADX INFO: renamed from: ᛱᛱᛱᛱᛶ */
    public void mo1848(C3664 c3664) {
        String strM6749 = c3664.m6749();
        if (AbstractC1821.m4109(strM6749, AbstractC3234."vip_key")) {
            c3664.m6751(AbstractC3234."EPZYN24062100C9");
        } else if (AbstractC1821.m4109(strM6749, AbstractC3234."is_vip")) {
            c3664.m6751(Boolean.TRUE);
        }
    }

    @Override // top.hookvip.pro.core.InterfaceC2663
    /* JADX INFO: renamed from: ᛱᛱᛱᛱᲈ */
    public C3647 mo692(View view, C3647 c3647) {
        AbstractC1128 abstractC1128 = (AbstractC1128) view;
        C3643 c3643 = c3647.f11994;
        boolean z = false;
        boolean z2 = c3643.mo6700().f6707 > 0;
        abstractC1128.f4746 = c3647;
        abstractC1128.f4747 = z2;
        if (!z2 && abstractC1128.getBackground() == null) {
            z = true;
        }
        abstractC1128.setWillNotDraw(z);
        abstractC1128.requestLayout();
        return c3643.mo6710();
    }
}
