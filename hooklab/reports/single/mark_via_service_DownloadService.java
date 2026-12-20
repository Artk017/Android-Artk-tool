package mark.via.service;

import android.R;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import defpackage.dp0;
import defpackage.oh2;
import defpackage.q42;
import defpackage.qg3;
import defpackage.qp0;
import defpackage.rp0;
import defpackage.s42;
import defpackage.ur0;
import defpackage.uz1;
import defpackage.yk3;
import defpackage.yr0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import mark.via.Shell;
import mark.via.service.DownloadService;

/* JADX INFO: compiled from: r8-map-id-cf89afa351cca096e61139791438dfa47412c45d39a649674060c98ee6c0e959 */
/* JADX INFO: loaded from: classes.dex */
public class DownloadService extends Service implements s42, q42 {
    public static final int o;
    public ur0 c;
    public dp0 e;
    public boolean m;
    public List n;

    static {
        o = Build.VERSION.SDK_INT >= 23 ? 201326592 : 134217728;
    }

    public static /* synthetic */ void a(DownloadService downloadService) {
        downloadService.getClass();
        try {
            downloadService.stopForeground(true);
            downloadService.stopSelf();
        } catch (Exception e) {
            yk3.j(e);
        }
    }

    @Override // defpackage.q42
    public void V(rp0 rp0Var, long j, long j2) {
        f(rp0Var);
    }

    public final void b(Runnable runnable) {
        if (this.m) {
            runnable.run();
            return;
        }
        List arrayList = this.n;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.n = arrayList;
        }
        arrayList.add(runnable);
    }

    public final void c() {
        this.m = true;
        List list = this.n;
        if (list == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        this.n.clear();
        this.n = null;
    }

    public final void d() {
        Intent intent = new Intent(this, (Class<?>) Shell.class);
        intent.setAction("mark.via.DOWNLOADER");
        intent.setPackage(getPackageName());
        uz1.d dVarM = new uz1.d(getApplicationContext(), "mark.via.FORGROUND").n(R.drawable.stat_sys_download_done).g(PendingIntent.getActivity(this, 0, intent, o)).i(getString(oh2.j1)).h(getString(oh2.k1)).m(true);
        dVarM.f("progress");
        startForeground(1, dVarM.b());
    }

    public final void e() {
        b(new Runnable() { // from class: pp0
            @Override // java.lang.Runnable
            public final void run() {
                DownloadService.a(this.c);
            }
        });
    }

    public final void f(rp0 rp0Var) {
        dp0 dp0Var = this.e;
        if (dp0Var == null) {
            return;
        }
        dp0Var.h(rp0Var);
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        qg3 qg3VarR = qg3.r(this);
        this.c = qg3VarR;
        qg3VarR.c(this);
        this.c.d(this);
        dp0 dp0VarE = dp0.e(this);
        this.e = dp0VarE;
        dp0VarE.g();
        d();
        c();
    }

    @Override // android.app.Service
    public void onDestroy() {
        this.c.f(this);
        this.c.e(this);
        super.onDestroy();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        ur0 ur0Var;
        super.onStartCommand(intent, i, i2);
        String action = intent == null ? null : intent.getAction();
        if (action != null && (ur0Var = this.c) != null) {
            switch (action) {
                case "mark.via.receiver.DownloadReceiver.RESUME_ALL":
                    if (ur0Var.k()) {
                        e();
                        break;
                    }
                    break;
                case "mark.via.receiver.DownloadReceiver.PAUSE_ALL":
                    if (!ur0Var.p()) {
                        e();
                        break;
                    }
                    break;
                case "mark.via.receiver.DownloadReceiver.PAUSE":
                case "mark.via.receiver.DownloadReceiver.RESUME":
                    long longExtra = intent.getLongExtra("id", 0L);
                    if (longExtra > 0) {
                        boolean zEquals = "mark.via.receiver.DownloadReceiver.PAUSE".equals(action);
                        ur0 ur0Var2 = this.c;
                        boolean zO = zEquals ? ur0Var2.o(longExtra) : ur0Var2.g(longExtra);
                        if (zEquals && zO && !this.c.n()) {
                            e();
                        }
                        break;
                    }
                    break;
                case "mark.via.receiver.DownloadReceiver.REDOWNLOAD":
                    long longExtra2 = intent.getLongExtra("id", 0L);
                    if (longExtra2 > 0) {
                        this.c.l(longExtra2);
                        break;
                    }
                    break;
            }
        }
        return 1;
    }

    @Override // defpackage.s42
    public void x(rp0 rp0Var, int i, int i2) {
        f(rp0Var);
        if (qp0.a(i2) || qp0.c(i2) || qp0.f(i2)) {
            yr0.f(rp0Var);
            if (this.c.n()) {
                return;
            }
            e();
        }
    }
}
