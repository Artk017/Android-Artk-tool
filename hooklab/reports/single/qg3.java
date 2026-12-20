package defpackage;

import android.content.Context;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cf89afa351cca096e61139791438dfa47412c45d39a649674060c98ee6c0e959 */
/* JADX INFO: loaded from: classes.dex */
public class qg3 implements ur0 {
    public static volatile qg3 d;
    public final ep0 a;
    public final vr0 b;
    public final p42 c;

    public qg3(Context context) {
        dj0 dj0VarF = dj0.f();
        dj0VarF.g(context);
        p42 p42VarC = dj0VarF.c();
        this.c = p42VarC;
        vr0 vr0VarA = dj0VarF.a();
        this.b = vr0VarA;
        this.a = new ep0(new pl0(), dj0VarF.e(), vr0VarA, p42VarC);
    }

    public static qg3 r(Context context) {
        if (d == null) {
            synchronized (qg3.class) {
                try {
                    if (d == null) {
                        d = new qg3(context.getApplicationContext());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return d;
    }

    @Override // defpackage.ur0
    public List a() {
        return this.b.a();
    }

    @Override // defpackage.ur0
    public boolean b(rp0 rp0Var) {
        return this.b.b(rp0Var);
    }

    @Override // defpackage.ur0
    public void c(q42 q42Var) {
        this.c.c(q42Var);
    }

    @Override // defpackage.ur0
    public void d(s42 s42Var) {
        this.c.d(s42Var);
    }

    @Override // defpackage.ur0
    public void e(q42 q42Var) {
        this.c.e(q42Var);
    }

    @Override // defpackage.ur0
    public void f(s42 s42Var) {
        this.c.f(s42Var);
    }

    @Override // defpackage.ur0
    public boolean g(long j) {
        return this.a.l(j);
    }

    @Override // defpackage.ur0
    public long h(rp0 rp0Var) {
        return this.a.e(rp0Var);
    }

    @Override // defpackage.ur0
    public rp0 i(long j) {
        return this.b.l(j);
    }

    @Override // defpackage.ur0
    public boolean j() {
        return this.a.f();
    }

    @Override // defpackage.ur0
    public boolean k() {
        return this.a.j();
    }

    @Override // defpackage.ur0
    public boolean l(long j) {
        return this.a.k(j);
    }

    @Override // defpackage.ur0
    public boolean m(long j) {
        return this.a.c(j);
    }

    @Override // defpackage.ur0
    public boolean n() {
        return this.a.g();
    }

    @Override // defpackage.ur0
    public boolean o(long j) {
        return this.a.i(j);
    }

    @Override // defpackage.ur0
    public boolean p() {
        return this.a.m();
    }

    public ri3 q(rp0 rp0Var) {
        return this.a.d(rp0Var);
    }
}
