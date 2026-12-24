package o61;

import android.content.SharedPreferences;
import android.os.Looper;
import ci5.ba5;
import ci5.ca5;
import ci5.da5;
import ci5.tf4;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mars.xlog.Log;
import com.tencent.mm.autogen.events.GlobalAlertEvent;
import com.tencent.mm.autogen.events.KickOfflineEvent;
import com.tencent.mm.autogen.events.NotifyGroupToolsResetEvent;
import com.tencent.mm.autogen.events.ReceiveAANewXmlEvent;
import com.tencent.mm.autogen.events.RevokeMsgEvent;
import com.tencent.mm.plugin.account.bind.ui.BindMobilePolicyUI;
import com.tencent.mm.plugin.messenger.foundation.PluginMessengerFoundation;
import com.tencent.mm.pointers.PByteArray;
import com.tencent.mm.protocal.MMProtocalJni;
import com.tencent.thumbplayer.core.common.TPMediaCodecProfileLevel;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URLDecoder;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import qm.cq;
import qm.ii;
import qm.ls;
import zh5.dg;
import zh5.si;

/* JADX INFO: loaded from: classes10.dex */
public class u implements gt3.v4 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static s f411648f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f411649d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinkedHashMap f411650e;

    public u() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.f411650e = linkedHashMap;
        linkedHashMap.put("qy_revoke_msg", new c0());
    }

    /* JADX WARN: Code duplicated, block: B:58:0x0090 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x008b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:? A[SYNTHETIC] */
    public static String a(String str, long j17, long j18) throws Throwable {
        ZipFile zipFile;
        InputStream inputStreamF;
        int i17;
        InputStream inputStream = null;
        try {
            if (str.startsWith("@")) {
                zipFile = new ZipFile(com.tencent.mm.sdk.platformtools.y2.f238693a.getApplicationInfo().sourceDir);
                try {
                    try {
                        inputStreamF = zipFile.getInputStream(zipFile.getEntry(str.substring(1)));
                    } catch (Exception e17) {
                        e = e17;
                        Log.printErrStackTrace("MicroMsg.BigBallSysCmdMsgConsumer", e, "", new Object[0]);
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (IOException unused) {
                            }
                        }
                        if (zipFile != null) {
                            try {
                                zipFile.close();
                            } catch (IOException unused2) {
                            }
                        }
                        return "";
                    }
                } catch (Throwable th7) {
                    th = th7;
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (IOException unused3) {
                        }
                    }
                    if (zipFile != null) {
                        throw th;
                    }
                    try {
                        zipFile.close();
                        throw th;
                    } catch (IOException unused4) {
                        throw th;
                    }
                }
            } else {
                inputStreamF = com.tencent.mm.vfs.d7.F(str);
                zipFile = null;
            }
            inputStream = inputStreamF;
            while (j17 > 0) {
                j17 -= inputStream.skip(j17);
            }
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            byte[] bArr = new byte[2048];
            while (j18 > 0 && (i17 = inputStream.read(bArr, 0, (int) Math.min(2048L, j18))) != -1) {
                messageDigest.update(bArr, 0, i17);
                j18 -= (long) i17;
            }
            String strK = com.tencent.mm.sdk.platformtools.d9.k(messageDigest.digest());
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException unused5) {
                }
            }
            if (zipFile != null) {
                try {
                    zipFile.close();
                } catch (IOException unused6) {
                }
            }
            return strK;
        } catch (Exception e18) {
            e = e18;
            zipFile = null;
        } catch (Throwable th8) {
            th = th8;
            zipFile = null;
            if (inputStream != null) {
                inputStream.close();
            }
            if (zipFile != null) {
                throw th;
            }
            zipFile.close();
            throw th;
        }
    }

    public static long b(String str) throws Throwable {
        if (!str.startsWith("@")) {
            return com.tencent.mm.vfs.d7.k(str);
        }
        ZipFile zipFile = null;
        try {
            try {
                ZipFile zipFile2 = new ZipFile(com.tencent.mm.sdk.platformtools.y2.f238693a.getApplicationInfo().sourceDir);
                try {
                    ZipEntry entry = zipFile2.getEntry(str.substring(1));
                    if (entry == null) {
                        try {
                            zipFile2.close();
                        } catch (IOException unused) {
                        }
                        return -1L;
                    }
                    long size = entry.getSize();
                    try {
                        zipFile2.close();
                    } catch (IOException unused2) {
                    }
                    return size;
                } catch (IOException e17) {
                    e = e17;
                    zipFile = zipFile2;
                    Log.printErrStackTrace("MicroMsg.BigBallSysCmdMsgConsumer", e, "", new Object[0]);
                    if (zipFile != null) {
                        try {
                            zipFile.close();
                        } catch (IOException unused3) {
                        }
                    }
                    return -1L;
                } catch (Throwable th7) {
                    th = th7;
                    zipFile = zipFile2;
                    if (zipFile != null) {
                        try {
                            zipFile.close();
                        } catch (IOException unused4) {
                        }
                    }
                    throw th;
                }
            } catch (IOException e18) {
                e = e18;
            }
        } catch (Throwable th8) {
            th = th8;
        }
    }

    public static String f(Object... objArr) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            for (Object obj : objArr) {
                if (obj instanceof String) {
                    byteArrayOutputStream.write(((String) obj).getBytes());
                } else if (obj instanceof Integer) {
                    int iIntValue = ((Integer) obj).intValue();
                    for (int i17 = 0; i17 < 4; i17++) {
                        byteArrayOutputStream.write(iIntValue & 255);
                        iIntValue >>= 8;
                    }
                } else if (obj instanceof Long) {
                    long jLongValue = ((Long) obj).longValue();
                    for (int i18 = 0; i18 < 8; i18++) {
                        byteArrayOutputStream.write((int) (255 & jLongValue));
                        jLongValue >>= 8;
                    }
                } else {
                    if (!(obj instanceof Boolean)) {
                        Log.e("MicroMsg.BigBallSysCmdMsgConsumer", "Invalid object class: %s", obj);
                        return "";
                    }
                    byteArrayOutputStream.write(((Boolean) obj).booleanValue() ? 1 : 0);
                }
            }
            return com.tencent.mm.sdk.platformtools.d9.k(MessageDigest.getInstance("MD5").digest(byteArrayOutputStream.toByteArray()));
        } catch (Exception e17) {
            Log.printErrStackTrace("MicroMsg.BigBallSysCmdMsgConsumer", e17, "", new Object[0]);
            return "";
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0060  */
    @Override // gt3.v4
    public com.tencent.mm.modelbase.q0 B7(String str, Map map, com.tencent.mm.modelbase.p0 p0Var) {
        com.tencent.mm.modelbase.q0 q0VarF;
        String str2;
        com.tencent.mm.modelbase.q0 q0Var;
        String str3;
        com.tencent.mm.modelbase.q0 q0VarF2;
        u uVar;
        ci5.k4 k4Var;
        String str4;
        boolean z17;
        byte[] bArrT;
        String str5;
        ci5.k4 k4Var2;
        long j17;
        t tVar;
        Map map2 = map;
        ci5.k4 k4Var3 = p0Var.f105997a;
        String strG = mc1.j1.g(k4Var3.f43736h);
        if (str != null && (tVar = (t) this.f411650e.get(str)) != null) {
            try {
                ((c0) tVar).a(str, map2, p0Var);
                return null;
            } catch (Throwable th7) {
                Log.printErrStackTrace("MicroMsg.BigBallSysCmdMsgConsumer", th7, "consumeNewXml dispatch handle subType [%s] error", str);
            }
        }
        if (str == null || !str.equals("addcontact")) {
            q0VarF = null;
        } else {
            k4Var3.f43736h = mc1.j1.i((String) map2.get(".sysmsg.addcontact.content"));
            k4Var3.f43735g = 1;
            com.tencent.mm.modelbase.t0 t0VarA = com.tencent.mm.modelbase.s0.a(1);
            if (t0VarA == null) {
                q0VarF = null;
            } else {
                q0VarF = t0VarA.f(p0Var);
            }
        }
        Class<lf5.e> cls = lf5.e.class;
        if (str != null && str.equals("dynacfg")) {
            ((com.tencent.mm.plugin.zero.a) ((lf5.e) jr0.i1.v(cls))).b().h(strG, map2, false);
            if (((com.tencent.mm.plugin.zero.a) ((lf5.e) jr0.i1.v(cls))).a().i() == 2) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(10879, "");
            }
            Integer.toString(com.tencent.mm.sdk.platformtools.d9.O(((com.tencent.mm.plugin.zero.a) ((lf5.e) jr0.i1.v(cls))).b().e("MuteRoomDisable"), 0));
        }
        if (str != null && str.equals("dynacfg_split")) {
            ((com.tencent.mm.plugin.zero.a) ((lf5.e) jr0.i1.v(cls))).b().h(strG, map2, true);
        }
        if (str != null && str.equals("sns")) {
            com.tencent.mm.plugin.zero.a aVar = (com.tencent.mm.plugin.zero.a) ((lf5.e) jr0.i1.v(cls));
            aVar.getClass();
            jr0.i1.j();
            jr0.i1.b().c();
            aVar.f233455f.d(strG);
        }
        if (str == null || !str.equals("banner")) {
            str2 = "";
            q0Var = q0VarF;
            cls = cls;
        } else {
            String str6 = (String) map2.get(".sysmsg.mainframebanner.$type");
            String str7 = (String) map2.get(".sysmsg.mainframebanner.showtype");
            String str8 = (String) map2.get(".sysmsg.mainframebanner.data");
            if (str6 == null || str6.length() <= 0) {
                q0Var = q0VarF;
            } else {
                try {
                    q0Var = q0VarF;
                    try {
                        y9.e().g(new v9(com.tencent.mm.sdk.platformtools.d9.O(str6, 0), com.tencent.mm.sdk.platformtools.d9.O(str7, 0), str8));
                    } catch (Exception e17) {
                        e = e17;
                        Log.e("MicroMsg.BigBallSysCmdMsgConsumer", e.toString());
                    }
                } catch (Exception e18) {
                    e = e18;
                    q0Var = q0VarF;
                }
            }
            String str9 = (String) map2.get(".sysmsg.friendrecommand.fromuser");
            String str10 = (String) map2.get(".sysmsg.friendrecommand.touser");
            if (str9 != null && str10 != null) {
                try {
                    i9.b().o().g(str10, true, null);
                } catch (Exception e19) {
                    Log.e("MicroMsg.BigBallSysCmdMsgConsumer", e19.toString());
                }
            }
            String str11 = (String) map2.get(".sysmsg.banner.securitybanner.chatname");
            String str12 = (String) map2.get(".sysmsg.banner.securitybanner.wording");
            String str13 = (String) map2.get(".sysmsg.banner.securitybanner.linkname");
            String str14 = (String) map2.get(".sysmsg.banner.securitybanner.linksrc");
            String str15 = (String) map2.get(".sysmsg.banner.securitybanner.showtype");
            long jU = com.tencent.mm.sdk.platformtools.d9.U((String) map2.get(".sysmsg.banner.securitybanner.expiretime"), 0L);
            if (com.tencent.mm.sdk.platformtools.d9.J0(str11) || com.tencent.mm.sdk.platformtools.d9.J0(str15)) {
                str2 = "";
                cls = cls;
            } else {
                try {
                    q61.f fVarP = i9.b().p();
                    boolean z18 = str15.equals("1") || str15.equals("2") || str15.equals("3");
                    try {
                        boolean zEquals = "2".equals(fVarP.c(str11, "showtype"));
                        str2 = "";
                        try {
                            if (str15.equals("4") && fVarP.f(str11) && !zEquals) {
                                Log.i("MicroMsg.BigBallSysCmdMsgConsumer", "SubShowType_ClearIfNotForce [%b],[%b],[%b]", Boolean.valueOf(z18), Boolean.valueOf(fVarP.f(str11)), Boolean.valueOf("2".equals(fVarP.c(str11, "showtype"))));
                                fVarP.b(str11);
                            } else if (!zEquals || str15.equals("2")) {
                                fVarP.g(str11, z18, new String[]{str12, str13, str14, str15, String.valueOf(jU)});
                            } else {
                                Log.i("MicroMsg.BigBallSysCmdMsgConsumer", "isBanNow !! :".concat(str15));
                            }
                        } catch (Exception e27) {
                            e = e27;
                            Log.e("MicroMsg.BigBallSysCmdMsgConsumer", "[oneliang]" + e.toString());
                        }
                    } catch (Exception e28) {
                        e = e28;
                        str2 = "";
                    }
                } catch (Exception e29) {
                    e = e29;
                    str2 = "";
                    cls = cls;
                }
            }
            map2 = map;
            i9.b().n().e(k4Var3.f43732d, map2);
        }
        if (com.tencent.mm.sdk.platformtools.d9.J0(str)) {
            str3 = str;
        } else {
            str3 = str;
            if (str3.equals("midinfo")) {
                Log.e("MicroMsg.BigBallSysCmdMsgConsumer", "midinfo has been deprecated, bye bye!");
            }
        }
        if (str3 == null || !str3.equals("revokemsg")) {
            if (str3 != null && str3.equals("clouddelmsg")) {
                Log.i("MicroMsg.BigBallSysCmdMsgConsumer", "mm hit MM_DATA_SYSCMD_NEWXML_CLOUD_DEL_MSG");
                String str16 = (String) map2.get(".sysmsg.clouddelmsg.delcommand");
                String str17 = (String) map2.get(".sysmsg.clouddelmsg.msgid");
                String str18 = (String) map2.get(".sysmsg.clouddelmsg.fromuser");
                int iIndexOf = strG.indexOf("<msg>");
                int iIndexOf2 = strG.indexOf("</msg>");
                String strB = (iIndexOf == -1 || iIndexOf2 == -1) ? str2 : com.tencent.mm.sdk.platformtools.z7.b(com.tencent.mm.sdk.platformtools.la.d(strG.substring(iIndexOf, iIndexOf2 + 6), "msg", null));
                Log.i("MicroMsg.BigBallSysCmdMsgConsumer", "[hakon][clouddelmsg], delcommand:%s, msgid:%s, fromuser:%s, sysmsgcontent:%s", str16, str17, str18, strB);
                try {
                    LinkedList<com.tencent.mm.storage.i9> linkedListH3 = ((com.tencent.mm.storage.j9) i9.b().v()).H3(str18, str17);
                    if (linkedListH3 != null && linkedListH3.size() > 0) {
                        for (com.tencent.mm.storage.i9 i9Var : linkedListH3) {
                            if (i9Var == null) {
                                Log.e("MicroMsg.BigBallSysCmdMsgConsumer", "[hakon][clouddelmsg], msgInfo == null");
                            } else if (i9Var.G0() < 0) {
                                Log.e("MicroMsg.BigBallSysCmdMsgConsumer", "[hakon][clouddelmsg], invalid msgInfo.msgId = %s, srvId = %s", Long.valueOf(i9Var.getMsgId()), Long.valueOf(i9Var.G0()));
                            } else {
                                Log.i("MicroMsg.BigBallSysCmdMsgConsumer", "[hakon][clouddelmsg], msgInfo.msgId = %s, srvId = %s", Long.valueOf(i9Var.getMsgId()), Long.valueOf(i9Var.G0()));
                                com.tencent.mm.storage.i9 i9VarA1 = com.tencent.mm.storage.i9.A1(i9Var);
                                int iO = com.tencent.mm.sdk.platformtools.d9.O(str16, 0);
                                if (iO == 1) {
                                    ((com.tencent.mm.storage.j9) i9.b().v()).I1(i9Var.N0(), i9Var.G0());
                                } else if (iO == 2 && i9Var.v2()) {
                                    i9Var.Y0(strB);
                                    ba.q(i9Var, p0Var);
                                    ((com.tencent.mm.storage.j9) i9.b().v()).ne(i9Var.G0(), i9Var);
                                    com.tencent.mm.storage.m4 m4VarQ = ((com.tencent.mm.storage.n4) i9.b().s()).q(i9Var.N0());
                                    if (m4VarQ != null && m4VarQ.Y0() > 0 && m4VarQ.Y0() >= ((com.tencent.mm.storage.j9) i9.b().v()).ib(i9Var)) {
                                        m4VarQ.Y1(m4VarQ.Y0() - 1);
                                        ((com.tencent.mm.storage.n4) i9.b().s()).Z(m4VarQ, m4VarQ.e1());
                                    }
                                }
                                RevokeMsgEvent revokeMsgEvent = new RevokeMsgEvent();
                                ls lsVar = revokeMsgEvent.f88787g;
                                lsVar.f438920a = i9Var.getMsgId();
                                lsVar.f438921b = strB;
                                lsVar.f438922c = i9Var;
                                revokeMsgEvent.e();
                                if (bo.m0.a(i9VarA1)) {
                                    NotifyGroupToolsResetEvent notifyGroupToolsResetEvent = new NotifyGroupToolsResetEvent();
                                    notifyGroupToolsResetEvent.f88621g.f437942a = i9VarA1;
                                    notifyGroupToolsResetEvent.e();
                                }
                            }
                        }
                        return null;
                    }
                    Log.e("MicroMsg.BigBallSysCmdMsgConsumer", "get null by getByBizClientMsgId");
                    return null;
                } catch (Exception e37) {
                    Log.printErrStackTrace("MicroMsg.BigBallSysCmdMsgConsumer", e37, "[hakon][clouddelmsg], BizClientMsgId:%s,error:%s", str17, e37.toString());
                    return null;
                }
            }
            if (str3 == null || !str3.equals("updatepackage")) {
                q0VarF2 = q0Var;
            } else {
                com.tencent.mm.modelbase.t0 t0VarA2 = com.tencent.mm.modelbase.s0.a(-1879048175);
                q0VarF2 = t0VarA2 == null ? null : t0VarA2.f(p0Var);
            }
            if (str3 != null && str3.equals("deletepackage")) {
                com.tencent.mm.modelbase.t0 t0VarA3 = com.tencent.mm.modelbase.s0.a(-1879048174);
                q0VarF2 = t0VarA3 == null ? null : t0VarA3.f(p0Var);
            }
            if (str3 != null && str3.equals("delchatroommember")) {
                String strG2 = mc1.j1.g(k4Var3.f43733e);
                com.tencent.mm.storage.i9 i9VarS3 = ((com.tencent.mm.storage.j9) i9.b().v()).S3(strG2, k4Var3.f43743r);
                boolean z19 = i9VarS3.getMsgId() > 0;
                i9VarS3.n1(k4Var3.f43743r);
                if (!p0Var.f105998b || !p0Var.f106000d) {
                    i9VarS3.a1(ba.p(strG2, k4Var3.f43740o));
                }
                i9VarS3.setType(10002);
                i9VarS3.Y0(strG);
                i9VarS3.i1(0);
                i9VarS3.r1(strG2);
                i9VarS3.u3(k4Var3.f43741p);
                ba.q(i9VarS3, p0Var);
                if (z19) {
                    ((com.tencent.mm.storage.j9) i9.b().v()).ne(k4Var3.f43743r, i9VarS3);
                } else {
                    ba.A(i9VarS3);
                }
            }
            if (str3 == null || !str3.equals("WakenPush")) {
                uVar = this;
            } else {
                uVar = this;
                long j18 = uVar.f411649d;
                long j19 = k4Var3.f43743r;
                if (j18 != j19) {
                    uVar.f411649d = j19;
                    Log.i("MicroMsg.BigBallSysCmdMsgConsumer", "dzmonster[subType wakenpush]");
                    new ee(map2).a();
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(405L, 31L, 1L, true);
                    q0VarF2 = null;
                }
            }
            String str19 = ",";
            if (str3 == null || !str3.equals("DisasterNotice")) {
                k4Var = k4Var3;
                strG = strG;
            } else {
                String str20 = (String) map2.get(".sysmsg.NoticeId");
                String str21 = (String) map2.get(".sysmsg.Content");
                Log.i("MicroMsg.BigBallSysCmdMsgConsumer", "disaster noticeID:%s, content:%s", str20, str21);
                SharedPreferences sharedPreferences = com.tencent.mm.sdk.platformtools.y2.c().getSharedPreferences("disaster_pref", 4);
                String str22 = str2;
                String string = sharedPreferences.getString("disaster_noticeid_list_key", str22);
                if (string.contains(str20)) {
                    k4Var3 = k4Var3;
                    str2 = str22;
                } else {
                    String[] strArrSplit = string.split(";");
                    if (strArrSplit != null) {
                        str2 = str22;
                        if (strArrSplit.length > 10) {
                            int length = strArrSplit.length;
                            str5 = str2;
                            int i17 = 0;
                            while (i17 < length) {
                                String[] strArrSplit2 = strArrSplit[i17].split(",");
                                String[] strArr = strArrSplit;
                                try {
                                    k4Var2 = k4Var3;
                                    try {
                                        if (com.tencent.mm.sdk.platformtools.d9.H1(com.tencent.mm.sdk.platformtools.d9.U(strArrSplit2[0], 0L)) < 1296000) {
                                            str5 = str5 + strArrSplit2[0] + "," + strArrSplit2[1] + ";";
                                        }
                                    } catch (Exception e38) {
                                        e = e38;
                                        Log.e("MicroMsg.BigBallSysCmdMsgConsumer", "MM_DATA_SYSCMD_NEWXML_DISASTER_NOTICE parseLong error:%s", e);
                                    }
                                } catch (Exception e39) {
                                    e = e39;
                                    k4Var2 = k4Var3;
                                }
                                i17++;
                                strArrSplit = strArr;
                                k4Var3 = k4Var2;
                            }
                            k4Var3 = k4Var3;
                        }
                        String str23 = str5 + com.tencent.mm.sdk.platformtools.d9.i1() + "," + str20 + ";";
                        Log.i("MicroMsg.BigBallSysCmdMsgConsumer", "update noticeIdList %s -> %s", string, str23);
                        sharedPreferences.edit().putString("disaster_noticeid_list_key", str23).commit();
                    } else {
                        str2 = str22;
                    }
                    str5 = string;
                    String str24 = str5 + com.tencent.mm.sdk.platformtools.d9.i1() + "," + str20 + ";";
                    Log.i("MicroMsg.BigBallSysCmdMsgConsumer", "update noticeIdList %s -> %s", string, str24);
                    sharedPreferences.edit().putString("disaster_noticeid_list_key", str24).commit();
                }
                new com.tencent.mm.sdk.platformtools.o3(Looper.getMainLooper()).post(new p(uVar, str20));
                k4Var = k4Var3;
                k4Var.f43736h = mc1.j1.i(str21);
                k4Var.f43735g = 1;
                com.tencent.mm.modelbase.t0 t0VarA4 = com.tencent.mm.modelbase.s0.a(1);
                q0VarF2 = t0VarA4 == null ? null : t0VarA4.f(p0Var);
            }
            if (str != 0 && str.equals("EmotionKv")) {
                String str25 = (String) map.get(".sysmsg.EmotionKv.K");
                String str26 = (String) map.get(".sysmsg.EmotionKv.I");
                String str27 = str25 == null ? str2 : str25;
                Log.i("MicroMsg.BigBallSysCmdMsgConsumer", "summercck emotionkv pcKeyStr len:%d, content[%s] pcId[%s]", Integer.valueOf(str27.length()), str27, str26);
                byte[] bytes = si.d().b().getBytes();
                byte[] bytes2 = si.d().c().getBytes();
                try {
                    bArrT = i9.e().k().I().t();
                } catch (Exception e47) {
                    Log.e("MicroMsg.BigBallSysCmdMsgConsumer", "DISASTER_NOTICE :%s ", com.tencent.mm.sdk.platformtools.d9.M1(e47));
                    bArrT = null;
                }
                if (com.tencent.mm.sdk.platformtools.d9.L0(bArrT)) {
                    Log.e("MicroMsg.BigBallSysCmdMsgConsumer", "DISASTER_NOTICE  ecdh  is null .");
                    return null;
                }
                byte[] bArrB = dg.b();
                if (com.tencent.mm.sdk.platformtools.d9.L0(bArrB)) {
                    Log.e("MicroMsg.BigBallSysCmdMsgConsumer", "DISASTER_NOTICE  newECDH  is null .");
                    return null;
                }
                PByteArray pByteArray = new PByteArray();
                if (com.tencent.mm.sdk.platformtools.d9.J0(str27) || com.tencent.mm.sdk.platformtools.d9.L0(bytes2) || com.tencent.mm.sdk.platformtools.d9.L0(bytes) || com.tencent.mm.sdk.platformtools.d9.L0(bArrT) || com.tencent.mm.sdk.platformtools.d9.L0(bArrB)) {
                    Object[] objArr = new Object[5];
                    objArr[0] = Integer.valueOf(str27.length());
                    objArr[1] = Integer.valueOf(bytes2 == null ? -1 : bytes2.length);
                    objArr[2] = Integer.valueOf(bytes == null ? -1 : bytes.length);
                    objArr[3] = Integer.valueOf(bArrT == null ? -1 : bArrT.length);
                    objArr[4] = Integer.valueOf(bArrB == null ? -1 : bArrB.length);
                    Log.w("MicroMsg.BigBallSysCmdMsgConsumer", "summercck emotionkv param len err pcKeylen:%d, keynlen:%d, keyelen:%d, ecdhlen:%d newECDH:%d", objArr);
                } else {
                    MMProtocalJni.genClientCheckKVRes(i9.b().D(), str27, bytes, bytes2, bArrT, bArrB, pByteArray);
                }
                byte[] bArr = pByteArray.value;
                tf4 tf4Var = new tf4();
                byte[] bArr2 = pByteArray.value;
                if (bArr2 != null) {
                    tf4Var.f51521d = new String(bArr2);
                } else {
                    tf4Var.f51521d = str2;
                }
                Object[] objArr2 = new Object[3];
                objArr2[0] = Integer.valueOf(bArr == null ? -1 : bArr.length);
                objArr2[1] = Integer.valueOf(tf4Var.f51521d.length());
                objArr2[2] = al.k.g(tf4Var.f51521d.getBytes());
                Log.i("MicroMsg.BigBallSysCmdMsgConsumer", "summercck emotionkv res len:%d val len:%d, content[%s]", objArr2);
                tf4Var.f51522e = str26;
                ((q81.z0) i9.b().x()).e(new it3.p0(59, tf4Var));
                return null;
            }
            String str28 = str2;
            if (str != 0 && str.equals("globalalert")) {
                String str29 = (String) map.get(".sysmsg.uuid");
                int iO2 = com.tencent.mm.sdk.platformtools.d9.O((String) map.get(".sysmsg.id"), -1);
                int iO3 = com.tencent.mm.sdk.platformtools.d9.O((String) map.get(".sysmsg.important"), -1);
                if (com.tencent.mm.sdk.platformtools.d9.J0(str29) || iO2 < 0 || iO3 < 0) {
                    Log.i("MicroMsg.BigBallSysCmdMsgConsumer", "summeralert uuid[%s], id[%d], important[%d] is illegal ret", str29, Integer.valueOf(iO2), Integer.valueOf(iO3));
                    return null;
                }
                String str30 = (String) map.get(".sysmsg.title");
                String str31 = (String) map.get(".sysmsg.msg");
                if (com.tencent.mm.sdk.platformtools.d9.J0(str30) && com.tencent.mm.sdk.platformtools.d9.J0(str31)) {
                    Log.i("MicroMsg.BigBallSysCmdMsgConsumer", "summeralert title[%s], msg[%s] is illegal ret", str30, str31);
                    return null;
                }
                String str32 = (String) map.get(".sysmsg.btnlist.btn.$title");
                int iO4 = com.tencent.mm.sdk.platformtools.d9.O((String) map.get(".sysmsg.btnlist.btn.$id"), -1);
                int iO5 = com.tencent.mm.sdk.platformtools.d9.O((String) map.get(".sysmsg.btnlist.btn.$actiontype"), -1);
                String str33 = (String) map.get(".sysmsg.btnlist.btn");
                if (com.tencent.mm.sdk.platformtools.d9.J0(str32) || iO4 < 0 || iO5 < 0) {
                    Log.i("MicroMsg.BigBallSysCmdMsgConsumer", "summeralert first btn btnStr[%s], btnId[%d] btnActionType[%d] is illegal ret", str32, Integer.valueOf(iO4), Integer.valueOf(iO5));
                    return null;
                }
                String str34 = (String) map.get(".sysmsg.btnlist.btn1.$title");
                int iO6 = com.tencent.mm.sdk.platformtools.d9.O((String) map.get(".sysmsg.btnlist.btn1.$id"), -1);
                int iO7 = com.tencent.mm.sdk.platformtools.d9.O((String) map.get(".sysmsg.btnlist.btn1.$actiontype"), -1);
                String str35 = (String) map.get(".sysmsg.btnlist.btn1");
                if (com.tencent.mm.sdk.platformtools.d9.J0(str34) || iO6 < 0 || iO7 < 0) {
                    Log.i("MicroMsg.BigBallSysCmdMsgConsumer", "summeralert sec btn btnStr[%s], btnId[%d] btnActionType[%d] is illegal only one btn", str32, Integer.valueOf(iO4), Integer.valueOf(iO5));
                    z17 = false;
                } else {
                    z17 = true;
                }
                GlobalAlertEvent globalAlertEvent = new GlobalAlertEvent();
                bi5.b bVar = new bi5.b();
                globalAlertEvent.f88497g.f438412a = bVar;
                bVar.f21519d = iO2;
                bVar.f21520e = str30;
                bVar.f21521f = str31;
                bVar.f21523h = com.tencent.mm.sdk.platformtools.d9.O((String) map.get(".sysmsg.btnlist.$autoSelectBtnIdx"), -1);
                bVar.f21522g = new LinkedList();
                bi5.a aVar2 = new bi5.a();
                aVar2.f21515d = iO4;
                aVar2.f21516e = iO5;
                aVar2.f21517f = str32;
                aVar2.f21518g = str33;
                bVar.f21522g.add(aVar2);
                if (z17) {
                    bi5.a aVar3 = new bi5.a();
                    aVar3.f21515d = iO6;
                    aVar3.f21516e = iO7;
                    aVar3.f21517f = str34;
                    aVar3.f21518g = str35;
                    bVar.f21522g.add(aVar3);
                }
                Log.i("MicroMsg.BigBallSysCmdMsgConsumer", "summeralert uuid[%s], id[%d], important[%d], title[%s], msg[%s], twoBtn[%b], publish[%b]", str29, Integer.valueOf(iO2), Integer.valueOf(iO3), str30, str31, Boolean.valueOf(z17), Boolean.valueOf(globalAlertEvent.e()));
                return null;
            }
            if (str != 0 && str.equals("yybsigcheck")) {
                com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                g0Var.idkeyStat(322L, 14L, 1L, false);
                long jCurrentTimeMillis = System.currentTimeMillis();
                String str36 = (String) map.get(".sysmsg.yybsigcheck.yybsig.nocheckmarket");
                String str37 = (String) map.get(".sysmsg.yybsigcheck.yybsig.wording");
                String str38 = (String) map.get(".sysmsg.yybsigcheck.yybsig.url");
                Log.i("MicroMsg.BigBallSysCmdMsgConsumer", "summertoken newxml nocheckmarket[%s], wording[%s], url[%s]", str36, str37, str38);
                g0Var.d(11098, 4014, String.format("%s|%s|%s", str36, str37, str38));
                if (com.tencent.mm.sdk.platformtools.d9.J0(str36)) {
                    Log.w("MicroMsg.BigBallSysCmdMsgConsumer", "summertoken newxml nocheckmarket is nil and return");
                    g0Var.idkeyStat(322L, 15L, 1L, false);
                    g0Var.d(11098, 4015, String.format("%s|%s", str37, str38));
                    return null;
                }
                String[] strArrSplit3 = str36.split(";");
                if (strArrSplit3 == null || strArrSplit3.length == 0) {
                    g0Var.idkeyStat(322L, 16L, 1L, false);
                    g0Var.d(11098, 4016, str36);
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                int i18 = 0;
                while (i18 < strArrSplit3.length) {
                    String str39 = strArrSplit3[i18];
                    if (com.tencent.mm.sdk.platformtools.d9.J0(str39)) {
                        Log.i("MicroMsg.BigBallSysCmdMsgConsumer", "summertoken newxml infoStr is nil index:%d, continue", Integer.valueOf(i18));
                        str4 = str19;
                    } else {
                        String[] strArrSplit4 = str39.split(str19);
                        if (strArrSplit4 == null || strArrSplit4.length != 3) {
                            str4 = str19;
                            Log.i("MicroMsg.BigBallSysCmdMsgConsumer", "summertoken newxml fields len is invalid index:%d, continue", Integer.valueOf(i18));
                        } else {
                            try {
                                str4 = str19;
                                try {
                                    try {
                                        arrayList.add(new mc1.w1(strArrSplit4[0], com.tencent.mm.sdk.platformtools.d9.O(strArrSplit4[1], 0), strArrSplit4[2]));
                                    } catch (Exception e48) {
                                        e = e48;
                                        Log.w("MicroMsg.BigBallSysCmdMsgConsumer", "summertoken newxml parse info index:%d, e:%s", Integer.valueOf(i18), e.getMessage());
                                        com.tencent.mm.plugin.report.service.g0 g0Var2 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                                        g0Var2.idkeyStat(322L, 17L, 1L, false);
                                        g0Var2.d(11098, 4017, str39);
                                    }
                                } catch (Exception e49) {
                                    e = e49;
                                    Log.w("MicroMsg.BigBallSysCmdMsgConsumer", "summertoken newxml parse info index:%d, e:%s", Integer.valueOf(i18), e.getMessage());
                                    com.tencent.mm.plugin.report.service.g0 g0Var3 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                                    g0Var3.idkeyStat(322L, 17L, 1L, false);
                                    g0Var3.d(11098, 4017, str39);
                                    i18++;
                                    str19 = str4;
                                }
                            } catch (Exception e57) {
                                e = e57;
                                str4 = str19;
                            }
                        }
                    }
                    i18++;
                    str19 = str4;
                }
                if (arrayList.size() == 0) {
                    Log.w("MicroMsg.BigBallSysCmdMsgConsumer", "summertoken newxml marketList size is 0 and return");
                    com.tencent.mm.plugin.report.service.g0 g0Var4 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                    g0Var4.idkeyStat(322L, 18L, 1L, false);
                    g0Var4.d(11098, 4018, String.format("%s|%s|%s", str36, str37, str38));
                    return null;
                }
                boolean z27 = com.tencent.mm.sdk.platformtools.d9.O(((com.tencent.mm.plugin.zero.a) ((lf5.e) jr0.i1.v(cls))).b().e("YYBVerifyMarketUseSystemApi"), 0) != 0;
                boolean zA = mc1.x1.a(com.tencent.mm.sdk.platformtools.y2.c(), arrayList, z27);
                Log.i("MicroMsg.BigBallSysCmdMsgConsumer", "summertoken newxml marketList size[%d], usesSystemApi[%b], containLowerMarket[%b], take[%d]ms", Integer.valueOf(arrayList.size()), Boolean.valueOf(z27), Boolean.valueOf(zA), Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                if (zA) {
                    i9.g().g(46, 0);
                    com.tencent.mm.plugin.report.service.g0 g0Var5 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                    g0Var5.idkeyStat(322L, 19L, 1L, true);
                    g0Var5.d(11098, 4019, String.format("%s|%s|%s", str36, str37, str38));
                    return null;
                }
                i9.g().g(46, 4);
                KickOfflineEvent kickOfflineEvent = new KickOfflineEvent();
                ii iiVar = kickOfflineEvent.f88525g;
                iiVar.f438615a = str37;
                iiVar.f438616b = str38;
                kickOfflineEvent.e();
                com.tencent.mm.plugin.report.service.g0 g0Var6 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                g0Var6.idkeyStat(322L, 20L, 1L, true);
                g0Var6.d(11098, 4020, String.format("%s|%s|%s", str36, str37, str38));
                return null;
            }
            if (str != 0 && str.equals("qy_status_notify")) {
                String str40 = (String) map.get(".sysmsg.chat_id");
                String str41 = (String) map.get(".sysmsg.brand_username");
                long jG = e71.r.g(str40);
                if (jG == -1) {
                    Log.i("MicroMsg.BigBallSysCmdMsgConsumer", "qy_status_notify bizLocalId == -1,%s", str40);
                    return null;
                }
                int i19 = d71.o3.gk().N1(jG).field_newUnReadCount;
                d71.o3.gk().K2(jG);
                e71.h hVarE1 = d71.o3.dk().E1(jG);
                com.tencent.mm.storage.m4 m4VarQ2 = ((com.tencent.mm.storage.n4) i9.b().s()).q(str41);
                if (m4VarQ2 == null) {
                    Log.w("MicroMsg.BigBallSysCmdMsgConsumer", "qy_status_notify cvs == null:%s", str41);
                    return null;
                }
                if (hVarE1.m0(1)) {
                    if (m4VarQ2.d1() > i19) {
                        m4VarQ2.b2(m4VarQ2.d1() - i19);
                        ((com.tencent.mm.storage.n4) i9.b().s()).Z(m4VarQ2, str41);
                        return null;
                    }
                    m4VarQ2.b2(0);
                    ((com.tencent.mm.storage.n4) i9.b().s()).Z(m4VarQ2, str41);
                    ((com.tencent.mm.booter.notification.x) i9.f()).h(str41);
                    return null;
                }
                if (m4VarQ2.Y0() <= i19) {
                    ((com.tencent.mm.storage.n4) i9.b().s()).e0(str41);
                    ((com.tencent.mm.booter.notification.x) i9.f()).h(str41);
                    return null;
                }
                m4VarQ2.h1(0);
                m4VarQ2.Z1(0);
                m4VarQ2.Y1(m4VarQ2.Y0() - i19);
                ((com.tencent.mm.storage.n4) i9.b().s()).Z(m4VarQ2, str41);
                return null;
            }
            if (str != 0 && str.equals("qy_chat_update")) {
                e71.r.q((String) map.get(".sysmsg.brand_username"), (String) map.get(".sysmsg.chat_id"), (String) map.get(".sysmsg.ver"));
            }
            f86.i iVar = f86.i.f302212a;
            if (str != 0 && str.equals("bindmobiletip")) {
                int iO8 = com.tencent.mm.sdk.platformtools.d9.O((String) map.get(".sysmsg.bindmobiletip.forcebind"), 0);
                String strS1 = com.tencent.mm.sdk.platformtools.d9.s1((String) map.get(".sysmsg.bindmobiletip.deviceid"));
                String strS2 = com.tencent.mm.sdk.platformtools.d9.s1((String) map.get(".sysmsg.bindmobiletip.wording"));
                Log.i("MicroMsg.BigBallSysCmdMsgConsumer", "bindmobiletip onNewXmlReceived, forceBind:%d,woridingStr[%s]", Integer.valueOf(iO8), strS2);
                if (!iVar.a(strS1, np.w0.j(), "bindmobiletip", false)) {
                    return null;
                }
                i9.b().q().A(com.tencent.mm.storage.v3.USERINFO_BIND_MOBILE_XML_TIP_BOOLEAN, Boolean.TRUE);
                i9.b().q().A(com.tencent.mm.storage.v3.USERINFO_BIND_MOBILE_XML_FORCE_BIND_BOOLEAN, Boolean.valueOf(iO8 == 1));
                i9.b().q().A(com.tencent.mm.storage.v3.USERINFO_BIND_MOBILE_XML_WORDING_STRING, strS2);
                return null;
            }
            if (str != 0 && "BindPhoneGuidance".equals(str)) {
                String str42 = (String) map.get(".sysmsg.BindPhoneGuidance.deviceid");
                String str43 = (String) map.get(".sysmsg.BindPhoneGuidance.forceShow");
                if ((!com.tencent.mm.sdk.platformtools.d9.J0((String) i9.b().q().n(6, str28)) && !"yes".equals(str43)) || !iVar.a(str42, np.w0.j(), "BindPhoneGuidance", false)) {
                    return null;
                }
                BindMobilePolicyUI.o8(strG);
                return null;
            }
            lz3.q qVar = lz3.q.INSTANCE;
            if (str != 0 && str.equals("ClientCheckConsistency")) {
                ba5 ba5Var = new ba5();
                ba5Var.f35790d = (String) map.get(".sysmsg.ClientCheckConsistency.clientcheck.fullpathfilename");
                ba5Var.f35791e = com.tencent.mm.sdk.platformtools.d9.O((String) map.get(".sysmsg.ClientCheckConsistency.clientcheck.fileoffset"), 0);
                ba5Var.f35792f = com.tencent.mm.sdk.platformtools.d9.O((String) map.get(".sysmsg.ClientCheckConsistency.clientcheck.checkbuffersize"), 0);
                ba5Var.f35793g = com.tencent.mm.sdk.platformtools.d9.O((String) map.get(".sysmsg.ClientCheckConsistency.clientcheck.seq"), 0);
                ba5Var.f35794h = a(ba5Var.f35790d, ba5Var.f35791e, ba5Var.f35792f);
                ba5Var.f35795i = (int) b(ba5Var.f35790d);
                ba5Var.f35796m = qVar.K6() ? 1 : 0;
                ba5Var.f35797n = np.p1.a();
                ba5Var.f35798o = f(ba5Var.f35790d, Integer.valueOf(ba5Var.f35791e), Integer.valueOf(ba5Var.f35792f), Integer.valueOf(ba5Var.f35793g), ba5Var.f35794h, Integer.valueOf(ba5Var.f35795i), Integer.valueOf(ba5Var.f35796m), Integer.valueOf(ba5Var.f35797n));
                ((q81.z0) i9.b().x()).e(new it3.p0(61, ba5Var));
            }
            if (str != 0 && str.equals("ClientCheckHook")) {
                da5 da5Var = new da5();
                da5Var.f37730d = com.tencent.mm.sdk.platformtools.d9.O((String) map.get(".sysmsg.ClientCheckHook.clientcheck.seq"), 0);
                da5Var.f37731e = qVar.ic(false);
                da5Var.f37732f = qVar.K6() ? 1 : 0;
                da5Var.f37733g = np.p1.a();
                da5Var.f37734h = f(Integer.valueOf(da5Var.f37730d), da5Var.f37731e, Integer.valueOf(da5Var.f37732f), Integer.valueOf(da5Var.f37733g));
                ((q81.z0) i9.b().x()).e(new it3.p0(62, da5Var));
            }
            if (str != 0 && str.equals("ClientCheckGetAppList")) {
                ca5 ca5Var = new ca5();
                ca5Var.f36766d = com.tencent.mm.sdk.platformtools.d9.O((String) map.get(".sysmsg.ClientCheckGetAppList.clientcheck.seq"), 0);
                ca5Var.f36767e = qVar.Ug();
                ca5Var.f36768f = qVar.K6() ? 1 : 0;
                ca5Var.f36769g = np.p1.a();
                ca5Var.f36770h = f(Integer.valueOf(ca5Var.f36766d), ca5Var.f36767e, Integer.valueOf(ca5Var.f36768f), Integer.valueOf(ca5Var.f36769g));
                ((q81.z0) i9.b().x()).e(new it3.p0(63, ca5Var));
            }
            if (str != 0 && str.equals("ClientCheckGetExtInfo")) {
                ll5.d.f383401a.a(new q(this, map), "syscmd_rpt_cc", true);
            }
            if (str != 0 && str.equals("ClientCheckSensorCollect")) {
                int iO9 = com.tencent.mm.sdk.platformtools.d9.O((String) map.get(".sysmsg.ClientCheckSensorCollect.SensorScene"), 0);
                String str44 = (String) map.get(".sysmsg.ClientCheckSensorCollect.BehaviorID");
                if (com.tencent.mm.sdk.platformtools.d9.J0(str44) || com.tencent.mm.sdk.platformtools.d9.J0(str44.trim())) {
                    return null;
                }
                qVar.i2(str44.trim(), iO9);
            }
            if (!com.tencent.mm.sdk.platformtools.d9.J0(str) && str.equals("functionmsg")) {
                ((hk.z) ((gl.y7) dn5.n0.c(gl.y7.class))).Rj();
                us.a.f507894a.b(k4Var, map, "newSync");
            }
            if (!com.tencent.mm.sdk.platformtools.d9.J0(str) && str.equals("paymsg")) {
                int iO10 = com.tencent.mm.sdk.platformtools.d9.O((String) map.get(".sysmsg.paymsg.PayMsgType"), 0);
                long jU2 = com.tencent.mm.sdk.platformtools.d9.U((String) map.get(".sysmsg.paymsg.msgsvrid"), 0L);
                String str45 = (String) map.get(".sysmsg.paymsg.appmsgcontent");
                String str46 = (String) map.get(".sysmsg.paymsg.fromusername");
                String str47 = (String) map.get(".sysmsg.paymsg.tousername");
                String str48 = (String) map.get(".sysmsg.paymsg.paymsgid");
                try {
                    String strDecode = URLDecoder.decode(str45, rv.f66517c);
                    if (!com.tencent.mm.sdk.platformtools.d9.J0(strDecode)) {
                        ReceiveAANewXmlEvent receiveAANewXmlEvent = new ReceiveAANewXmlEvent();
                        cq cqVar = receiveAANewXmlEvent.f88726g;
                        cqVar.f438036a = iO10;
                        cqVar.f438037b = strDecode;
                        cqVar.f438038c = str46;
                        cqVar.f438039d = str47;
                        cqVar.f438040e = str48;
                        cqVar.f438041f = jU2;
                        receiveAANewXmlEvent.e();
                    }
                } catch (Exception e58) {
                    Log.printErrStackTrace("MicroMsg.BigBallSysCmdMsgConsumer", e58, str28, new Object[0]);
                    e58.getMessage();
                }
            }
            return q0VarF2;
        }
        Log.i("MicroMsg.BigBallSysCmdMsgConsumer", "mm hit MM_DATA_SYSCMD_NEWXML_SUBTYPE_REVOKE");
        String str49 = (String) map2.get(".sysmsg.revokemsg.session");
        String str50 = (String) map2.get(".sysmsg.revokemsg.newmsgid");
        String str51 = (String) map2.get(".sysmsg.revokemsg.replacemsg");
        String str52 = (String) map2.get(".sysmsg.revokemsg.announcement_id");
        Log.i("MicroMsg.BigBallSysCmdMsgConsumer", "ashutest::[oneliang][xml parse] ,msgId:%s, replaceMsg:%s, announcementId", str50, str51, str52);
        try {
            long jU3 = com.tencent.mm.sdk.platformtools.d9.U(str50, 0L);
            try {
                d(str49, jU3, p0Var, str51, str52, "MicroMsg.BigBallSysCmdMsgConsumer");
                return null;
            } catch (Exception e59) {
                e = e59;
                j17 = jU3;
                Log.printErrStackTrace("MicroMsg.BigBallSysCmdMsgConsumer", e, "[oneliang][revokeMsg] msgId:%d,error:%s", Long.valueOf(j17), e.toString());
                return null;
            }
        } catch (Exception e67) {
            e = e67;
            j17 = 0;
        }
    }

    public void d(String str, long j17, com.tencent.mm.modelbase.p0 p0Var, String str2, String str3, String str4) {
        com.tencent.mm.storage.i9 i9Var;
        com.tencent.mm.storage.m4 m4Var;
        vm5.a aVarE1;
        Log.i("MicroMsg.BigBallSysCmdMsgConsumer", "doRevokeMsg xmlSrvMsgId=%d talker=%s isGet=%s", Long.valueOf(j17), str, Boolean.valueOf(p0Var.f105998b));
        com.tencent.mm.storage.i9 i9VarS3 = ((com.tencent.mm.plugin.messenger.foundation.h2) ((gt3.c4) jr0.i1.v(gt3.c4.class))).ik().S3(str, j17);
        com.tencent.mm.storage.i9 i9VarA1 = com.tencent.mm.storage.i9.A1(i9VarS3);
        com.tencent.mm.storage.m4 m4VarQ = ((com.tencent.mm.storage.n4) i9.b().s()).q(str);
        if (p0Var.f105998b) {
            ci5.k4 k4Var = p0Var.f105997a;
            String strG = mc1.j1.g(k4Var.f43736h);
            com.tencent.mm.storage.z7 z7Var = new com.tencent.mm.storage.z7();
            z7Var.field_originSvrId = j17;
            if (i9VarS3.getMsgId() == 0) {
                Log.i(str4, "summerbadcr get a revoke but msg id is 0 originSvrId[%d]", Long.valueOf(j17));
                z7Var.field_content = strG;
                z7Var.field_createTime = k4Var.f43740o;
                z7Var.field_flag = ba.t(p0Var);
                z7Var.field_fromUserName = mc1.j1.g(k4Var.f43733e);
                z7Var.field_toUserName = mc1.j1.g(k4Var.f43734f);
                z7Var.field_newMsgId = k4Var.f43743r;
                Log.i(str4, "summerbadcr insert ret[%b], systemRowid[%d]", Boolean.valueOf(((i81.x1) dn5.n0.c(i81.x1.class)).Sj().insert(z7Var)), Long.valueOf(z7Var.systemRowid));
                return;
            }
            Log.i(str4, "summerbadcr get a revoke and has done delete info, originSvrId[%d]", Long.valueOf(j17));
            ((i81.x1) dn5.n0.c(i81.x1.class)).Sj().delete(z7Var, true, new String[0]);
            if (m4VarQ != null && m4VarQ.O0() == k4Var.f43744s) {
                Log.i(str4, "summerbadcr get a revoke and fix fault lastseq[%s], firstUnDeliverSeq[%s]", Long.valueOf(m4VarQ.O0()), Long.valueOf(m4VarQ.E0()));
                com.tencent.mm.storage.i9 i9VarD8 = ((com.tencent.mm.storage.j9) i9.b().v()).D8(m4VarQ.e1());
                if (i9VarD8 != null) {
                    m4VarQ.E1(i9VarD8.E0());
                    Log.i(str4, "summerbadcr get a revoke and fix fault by [%s, %s] lastseq[%s], firstUnDeliverSeq[%s], update[%s]", Long.valueOf(i9VarD8.G0()), Long.valueOf(i9VarD8.E0()), Long.valueOf(m4VarQ.O0()), Long.valueOf(m4VarQ.E0()), Integer.valueOf(((com.tencent.mm.storage.n4) i9.b().s()).b0(m4VarQ, m4VarQ.e1(), true, true)));
                }
            }
        }
        if (i9VarS3.getMsgId() != 0 || (aVarE1 = ((PluginMessengerFoundation) dn5.n0.c(PluginMessengerFoundation.class)).Rj().E1(j17)) == null) {
            i9Var = i9VarA1;
            m4Var = m4VarQ;
        } else {
            i9Var = i9VarA1;
            m4Var = m4VarQ;
            if (aVarE1.field_msgSvrId != 0) {
                i9VarS3 = ((com.tencent.mm.plugin.messenger.foundation.h2) ((gt3.c4) jr0.i1.v(gt3.c4.class))).ik().S3(str, aVarE1.field_msgSvrId);
            }
        }
        if (i9VarS3.getMsgId() == 0) {
            if (((r04.r) dn5.n0.c(r04.r.class)).Tj(j17) != null) {
                ((r04.l) ((s04.j) dn5.n0.c(s04.j.class))).Yj(str, j17);
                return;
            } else {
                Log.i(str4, "summerbadcr get a revoke newxml, but original msg has not been found, originSvrId[%d]", Long.valueOf(j17));
                ((com.tencent.mm.storage.j9) i9.b().v()).f239722s.a(0, j17, 0L, false);
                return;
            }
        }
        if (i9VarS3.getType() == 922746929) {
            ((r04.l) ((s04.j) dn5.n0.c(s04.j.class))).Yj(str, j17);
            return;
        }
        int i17 = i9VarS3.F & 4;
        if (i17 != 4) {
            Log.i("MicroMsg.BigBallSysCmdMsgConsumer", "doRevokeMsg revokeFlag=%d msgId=%s talker=%s type=%d revokeMsgSvrId=%d", Integer.valueOf(i17), Long.valueOf(i9VarS3.getMsgId()), str, Integer.valueOf(i9VarS3.getType()), Long.valueOf(j17));
            if (i9VarS3.M2() || i9VarS3.isVideo()) {
                af5.f fVarI = com.tencent.mm.modelsimple.e1.I(i9VarS3);
                i9VarS3.Y0(str2);
                i9VarS3.setType(285222674);
                ff5.h hVar = new ff5.h();
                ff5.e eVar = new ff5.e();
                ff5.d dVar = new ff5.d();
                dVar.s(pd.a() / 1000);
                dVar.v(str2);
                dVar.u("revokemsgcontent");
                eVar.k(dVar);
                hVar.o("revokemsgcontent");
                eVar.l(str2);
                hVar.n(eVar);
                if (fVarI != null) {
                    af5.d dVar2 = new af5.d();
                    dVar2.p(fVarI);
                    hVar.l(dVar2);
                }
                i9VarS3.x3(hVar.toXml());
            } else {
                i9VarS3.Y0(str2);
                i9VarS3.x3(str2);
                i9VarS3.setType(268445456);
            }
            i9VarS3.o1("");
            ba.q(i9VarS3, p0Var);
            ((com.tencent.mm.storage.j9) i9.b().v()).ke(i9VarS3.getMsgId(), i9VarS3, true);
        }
        RevokeMsgEvent revokeMsgEvent = new RevokeMsgEvent();
        long msgId = i9VarS3.getMsgId();
        ls lsVar = revokeMsgEvent.f88787g;
        lsVar.f438920a = msgId;
        lsVar.f438921b = str2;
        lsVar.f438922c = i9VarS3;
        com.tencent.mm.storage.i9 i9Var2 = i9Var;
        lsVar.f438923d = i9Var2;
        lsVar.f438924e = j17;
        lsVar.f438925f = str3;
        revokeMsgEvent.e();
        if (i9Var2 != null) {
            jr0.i1.f().i(new r(this, i9Var2));
        }
        if (i9Var2 != null) {
            iq5.e.f345496a.c(i9Var2, 2);
        }
        lv3.e eVar2 = (lv3.e) ((he0.e) dn5.n0.c(he0.e.class));
        ov3.b bVarI1 = eVar2.Yj().I1(str, j17);
        if (bVarI1 == null) {
            Log.e("MicroMsg.msgquote.PluginMsgQuote", "handleRevokeMsgBySvrId msgSvrId:%s, msgQuote is null", Long.valueOf(j17));
        } else if (bVarI1.field_status == 1) {
            Log.i("MicroMsg.msgquote.PluginMsgQuote", "handleRevokeMsgBySvrId msgSvrId:%s revoked!!", Long.valueOf(j17));
        } else {
            bVarI1.field_status = 1;
            Log.i("MicroMsg.msgquote.PluginMsgQuote", "handleRevokeMsgBySelf() msgSvrId:%s result:%s", Long.valueOf(j17), Boolean.valueOf(eVar2.Yj().U1(bVarI1)));
        }
        if (m4Var != null && m4Var.Y0() > 0) {
            if (m4Var.Y0() >= ((com.tencent.mm.storage.j9) i9.b().v()).ib(i9VarS3)) {
                com.tencent.mm.storage.m4 m4Var2 = m4Var;
                m4Var2.Y1(m4Var.Y0() - 1);
                if (m4Var2.m0() > 0) {
                    if (i9VarS3.u2(z1.u())) {
                        m4Var2.h1(m4Var2.m0() - 1);
                    } else if (i9VarS3.A2()) {
                        m4Var2.h1(m4Var2.m0() - 4096);
                    } else if (i9VarS3.t2()) {
                        m4Var2.h1(m4Var2.m0() - TPMediaCodecProfileLevel.HEVCMainTierLevel62);
                    }
                }
                ((com.tencent.mm.storage.n4) i9.b().s()).Z(m4Var2, m4Var2.e1());
            }
        }
        if (bo.m0.a(i9Var2)) {
            NotifyGroupToolsResetEvent notifyGroupToolsResetEvent = new NotifyGroupToolsResetEvent();
            notifyGroupToolsResetEvent.f88621g.f437942a = i9Var2;
            notifyGroupToolsResetEvent.e();
        }
    }
}
