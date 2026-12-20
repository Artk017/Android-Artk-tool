package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-cf89afa351cca096e61139791438dfa47412c45d39a649674060c98ee6c0e959 */
/* JADX INFO: loaded from: classes.dex */
public class ep0 {
    public final v21 a;
    public final vr0 b;
    public final p42 c;
    public final si3 d;
    public final HashMap e = new HashMap();
    public final Set f = new HashSet();
    public final sg0 g = new sg0();

    /* JADX INFO: compiled from: r8-map-id-cf89afa351cca096e61139791438dfa47412c45d39a649674060c98ee6c0e959 */
    public class a implements Comparator {
        public a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(rp0 rp0Var, rp0 rp0Var2) {
            if (rp0Var.q() != rp0Var2.q()) {
                return rp0Var.q() > rp0Var2.q() ? 1 : -1;
            }
            if (rp0Var.b() != rp0Var2.b()) {
                return rp0Var.b() < rp0Var2.b() ? 1 : -1;
            }
            return 0;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cf89afa351cca096e61139791438dfa47412c45d39a649674060c98ee6c0e959 */
    public final class b implements Callable {
        public final rp0 c;
        public final ri3 e;

        /* JADX INFO: compiled from: r8-map-id-cf89afa351cca096e61139791438dfa47412c45d39a649674060c98ee6c0e959 */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                b bVar = b.this;
                ep0.this.h(bVar);
            }
        }

        public b(rp0 rp0Var, ri3 ri3Var) {
            this.c = rp0Var;
            this.e = ri3Var;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public op0 call() {
            try {
                return (op0) this.e.call();
            } finally {
                ep0.this.a.a().execute(new a());
            }
        }
    }

    public ep0(si3 si3Var, v21 v21Var, vr0 vr0Var, p42 p42Var) {
        this.d = si3Var;
        this.a = v21Var;
        this.b = vr0Var;
        this.c = p42Var;
    }

    public boolean c(long j) {
        if (this.e.containsKey(Long.valueOf(j))) {
            i(j);
        }
        if (this.b.l(j) == null) {
            return true;
        }
        this.b.m(j);
        this.b.f(j);
        return true;
    }

    public ri3 d(rp0 rp0Var) {
        return this.d.b(rp0Var);
    }

    public long e(rp0 rp0Var) {
        String strT = rp0Var.t();
        if (tg0.e(strT)) {
            rp0Var.T(null);
        }
        long jK = this.b.k(rp0Var);
        if (jK <= 0) {
            rp0Var.T(strT);
            return 0L;
        }
        rp0Var.H(jK);
        if (rp0Var.t() == null && strT != null) {
            this.g.a(jK, strT);
            rp0Var.T(strT);
        }
        n();
        return jK;
    }

    public boolean f() {
        return this.b.h(new int[]{90, 95});
    }

    public boolean g() {
        if (!this.f.isEmpty()) {
            return true;
        }
        Iterator it = this.e.values().iterator();
        boolean z = false;
        while (it.hasNext()) {
            int iQ = ((b) it.next()).c.q();
            if (!qp0.a(iQ) && !qp0.c(iQ) && !qp0.f(iQ)) {
                return true;
            }
            z |= !qp0.f(iQ);
        }
        if (z) {
            Iterator it2 = this.b.e(new int[]{90, 95}).iterator();
            while (it2.hasNext()) {
                if (!this.e.containsKey(Long.valueOf(((rp0) it2.next()).j()))) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void h(b bVar) {
        rp0 rp0Var = bVar.c;
        long j = rp0Var.j();
        if (this.e.get(Long.valueOf(j)) != bVar) {
            return;
        }
        this.e.remove(Long.valueOf(j));
        if (this.f.remove(Long.valueOf(j))) {
            if (k(j)) {
                return;
            }
            g53.d("DownloadQueue", "Could not restart task: " + j);
        }
        this.g.c(j);
        if (qp0.a(rp0Var.q()) || qp0.c(rp0Var.q())) {
            n();
        }
    }

    public boolean i(long j) {
        this.f.remove(Long.valueOf(j));
        b bVar = (b) this.e.get(Long.valueOf(j));
        if (bVar != null) {
            bVar.e.a();
            return true;
        }
        rp0 rp0VarL = this.b.l(j);
        if (rp0VarL != null && !qp0.a(rp0VarL.q())) {
            int iQ = rp0VarL.q();
            rp0VarL.Q(80);
            this.b.b(rp0VarL);
            this.c.b(rp0VarL, iQ, 80);
        }
        return true;
    }

    public boolean j() {
        this.f.clear();
        List<rp0> listA = this.b.a();
        ArrayList arrayList = new ArrayList();
        for (rp0 rp0Var : listA) {
            if (!this.e.containsKey(Long.valueOf(rp0Var.j())) && qp0.d(rp0Var.q())) {
                rp0Var.Q(80);
                arrayList.add(rp0Var);
            }
        }
        if (arrayList.size() > 0) {
            this.b.d(arrayList);
        }
        Iterator it = this.e.values().iterator();
        while (it.hasNext()) {
            ((b) it.next()).e.a();
        }
        return true;
    }

    public boolean k(long j) {
        b bVar = (b) this.e.get(Long.valueOf(j));
        if (bVar != null) {
            if (this.f.add(Long.valueOf(j))) {
                bVar.e.a();
            }
            return true;
        }
        rp0 rp0VarL = this.b.l(j);
        if (rp0VarL == null) {
            return false;
        }
        rp0VarL.w("ETag", null);
        rp0VarL.F(false);
        rp0VarL.x(8);
        return this.b.b(rp0VarL) && this.b.m(j) && l(j);
    }

    public boolean l(long j) {
        if (this.e.containsKey(Long.valueOf(j))) {
            return true;
        }
        rp0 rp0VarL = this.b.l(j);
        if (rp0VarL == null) {
            return false;
        }
        int iQ = rp0VarL.q();
        if (iQ != 90 && iQ != 95) {
            rp0VarL.Q(90);
            this.b.b(rp0VarL);
            this.c.b(rp0VarL, iQ, 90);
        }
        n();
        return true;
    }

    public boolean m() {
        return n() > 0;
    }

    public final int n() {
        int size = this.e.size();
        if (size >= 3) {
            return size;
        }
        List<rp0> listE = this.b.e(new int[]{95, 90});
        Collections.sort(listE, new a());
        for (rp0 rp0Var : listE) {
            if (!this.e.containsKey(Long.valueOf(rp0Var.j()))) {
                if (rp0Var.t() == null) {
                    rp0Var.T(this.g.b(rp0Var.j()));
                }
                b bVar = new b(rp0Var, this.d.a(rp0Var));
                this.e.put(Long.valueOf(rp0Var.j()), bVar);
                this.a.b().submit(bVar);
                size++;
                if (size >= 3) {
                    break;
                }
            }
        }
        return size;
    }
}
