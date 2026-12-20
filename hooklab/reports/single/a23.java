package defpackage;

import android.app.ApplicationExitInfo;
import android.content.Context;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.SortedSet;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-cf89afa351cca096e61139791438dfa47412c45d39a649674060c98ee6c0e959 */
/* JADX INFO: loaded from: classes.dex */
public class a23 {
    public final wc0 a;
    public final jd0 b;
    public final rg0 c;
    public final ju1 d;
    public final ps3 e;

    public a23(wc0 wc0Var, jd0 jd0Var, rg0 rg0Var, ju1 ju1Var, ps3 ps3Var) {
        this.a = wc0Var;
        this.b = jd0Var;
        this.c = rg0Var;
        this.d = ju1Var;
        this.e = ps3Var;
    }

    public static vc0.a e(ApplicationExitInfo applicationExitInfo) {
        String strF = null;
        try {
            InputStream traceInputStream = applicationExitInfo.getTraceInputStream();
            if (traceInputStream != null) {
                strF = f(traceInputStream);
            }
        } catch (IOException e) {
            qu1.f().k("Could not get input trace in application exit info: " + applicationExitInfo.toString() + " Error: " + e);
        }
        return vc0.a.a().c(applicationExitInfo.getImportance()).e(applicationExitInfo.getProcessName()).g(applicationExitInfo.getReason()).i(applicationExitInfo.getTimestamp()).d(applicationExitInfo.getPid()).f(applicationExitInfo.getPss()).h(applicationExitInfo.getRss()).j(strF).a();
    }

    public static String f(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[8192];
        while (true) {
            int i = inputStream.read(bArr);
            if (i == -1) {
                return byteArrayOutputStream.toString(StandardCharsets.UTF_8.name());
            }
            byteArrayOutputStream.write(bArr, 0, i);
        }
    }

    public static a23 g(Context context, jk1 jk1Var, z51 z51Var, i6 i6Var, ju1 ju1Var, ps3 ps3Var, za3 za3Var, s23 s23Var, d42 d42Var) {
        return new a23(new wc0(context, jk1Var, i6Var, za3Var, s23Var), new jd0(z51Var, s23Var), rg0.b(context, s23Var, d42Var), ju1Var, ps3Var);
    }

    public static List k(Map map) {
        ArrayList arrayList = new ArrayList();
        arrayList.ensureCapacity(map.size());
        for (Map.Entry entry : map.entrySet()) {
            arrayList.add(vc0.c.a().b((String) entry.getKey()).c((String) entry.getValue()).a());
        }
        Collections.sort(arrayList, new Comparator() { // from class: y13
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return ((vc0.c) obj).b().compareTo(((vc0.c) obj2).b());
            }
        });
        return arrayList;
    }

    public final vc0.e.d c(vc0.e.d dVar) {
        return d(dVar, this.d, this.e);
    }

    public final vc0.e.d d(vc0.e.d dVar, ju1 ju1Var, ps3 ps3Var) {
        vc0.e.d.b bVarG = dVar.g();
        String strC = ju1Var.c();
        if (strC != null) {
            bVarG.d(vc0.e.d.AbstractC0063d.a().b(strC).a());
        } else {
            qu1.f().i("No log data to include with this event.");
        }
        List listK = k(ps3Var.d());
        List listK2 = k(ps3Var.e());
        if (!listK.isEmpty() || !listK2.isEmpty()) {
            bVarG.b(dVar.b().g().c(kl1.c(listK)).e(kl1.c(listK2)).a());
        }
        return bVarG.a();
    }

    public void h(String str, List list, vc0.a aVar) {
        qu1.f().b("SessionReportingCoordinator#finalizeSessionWithNativeEvent");
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            vc0.d.b bVarC = ((yy1) it.next()).c();
            if (bVarC != null) {
                arrayList.add(bVarC);
            }
        }
        this.b.l(str, vc0.d.a().b(kl1.c(arrayList)).a(), aVar);
    }

    public void i(long j, String str) {
        this.b.k(str, j);
    }

    public final ApplicationExitInfo j(String str, List list) {
        long jQ = this.b.q(str);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ApplicationExitInfo applicationExitInfoA = o13.a(it.next());
            if (applicationExitInfoA.getTimestamp() < jQ) {
                return null;
            }
            if (applicationExitInfoA.getReason() == 6) {
                return applicationExitInfoA;
            }
        }
        return null;
    }

    public boolean l() {
        return this.b.r();
    }

    public SortedSet m() {
        return this.b.p();
    }

    public void n(String str, long j) {
        this.b.x(this.a.e(str, j));
    }

    public final boolean o(ni3 ni3Var) {
        if (!ni3Var.k()) {
            qu1.f().l("Crashlytics report could not be enqueued to DataTransport", ni3Var.g());
            return false;
        }
        kd0 kd0Var = (kd0) ni3Var.h();
        qu1.f().b("Crashlytics report successfully enqueued to DataTransport: " + kd0Var.d());
        File fileC = kd0Var.c();
        if (fileC.delete()) {
            qu1.f().b("Deleted report file: " + fileC.getPath());
            return true;
        }
        qu1.f().k("Crashlytics could not delete report file: " + fileC.getPath());
        return true;
    }

    public final void p(Throwable th, Thread thread, String str, String str2, long j, boolean z) {
        this.b.w(c(this.a.d(th, thread, str2, j, 4, 8, z)), str, str2.equals("crash"));
    }

    public void q(Throwable th, Thread thread, String str, long j) {
        qu1.f().i("Persisting fatal event for session " + str);
        p(th, thread, str, "crash", j, true);
    }

    public void r(String str, List list, ju1 ju1Var, ps3 ps3Var) {
        ApplicationExitInfo applicationExitInfoJ = j(str, list);
        if (applicationExitInfoJ == null) {
            qu1.f().i("No relevant ApplicationExitInfo occurred during session: " + str);
            return;
        }
        vc0.e.d dVarC = this.a.c(e(applicationExitInfoJ));
        qu1.f().b("Persisting anr for session " + str);
        this.b.w(d(dVarC, ju1Var, ps3Var), str, true);
    }

    public void s() {
        this.b.i();
    }

    public ni3 t(Executor executor) {
        return u(executor, null);
    }

    public ni3 u(Executor executor, String str) {
        List<kd0> listU = this.b.u();
        ArrayList arrayList = new ArrayList();
        for (kd0 kd0Var : listU) {
            if (str == null || str.equals(kd0Var.d())) {
                arrayList.add(this.c.c(kd0Var, str != null).e(executor, new m50() { // from class: z13
                    @Override // defpackage.m50
                    public final Object a(ni3 ni3Var) {
                        return Boolean.valueOf(this.a.o(ni3Var));
                    }
                }));
            }
        }
        return ti3.f(arrayList);
    }
}
