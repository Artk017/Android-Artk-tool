package defpackage;

/* JADX INFO: compiled from: r8-map-id-cf89afa351cca096e61139791438dfa47412c45d39a649674060c98ee6c0e959 */
/* JADX INFO: loaded from: classes.dex */
public abstract class qp0 {
    public static boolean a(int i) {
        return e(i) || b(i);
    }

    public static boolean b(int i) {
        return i >= 200 && i < 300;
    }

    public static boolean c(int i) {
        return i == 80;
    }

    public static boolean d(int i) {
        return i > 0 && i < 100 && !c(i);
    }

    public static boolean e(int i) {
        return i >= 100 && i < 200;
    }

    public static boolean f(int i) {
        return i == 95;
    }
}
