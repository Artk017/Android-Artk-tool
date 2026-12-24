package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;

/* JADX INFO: loaded from: classes.dex */
public abstract class he0 {
    public static PackageManager a;

    static {
        String str = p7.a;
    }

    public static int a(Context context, String str) {
        int i = -1;
        try {
            PackageManager packageManager = a;
            if (packageManager == null && context != null) {
                packageManager = context.getApplicationContext().getPackageManager();
                a = packageManager;
            }
            if (packageManager != null && !q20.D(str)) {
                try {
                    i = packageManager.getPackageInfo(str, 0).versionCode;
                } catch (PackageManager.NameNotFoundException e) {
                    vl.D("PkgMgrTool", "getAppVerCode", e);
                }
            }
        } catch (Exception e2) {
            vl.s0("PkgMgrTool", "", e2);
        }
        StringBuilder sb = new StringBuilder("getAppVerCode pkgName=");
        if (str == null) {
            str = "null";
        }
        sb.append(str);
        sb.append(",appVerCode=");
        sb.append(i);
        vl.C("PkgMgrTool", sb.toString());
        return i;
    }
}
