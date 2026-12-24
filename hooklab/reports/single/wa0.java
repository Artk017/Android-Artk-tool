package defpackage;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.AppOpsManager;
import android.app.usage.StorageStats;
import android.app.usage.StorageStatsManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageInstaller;
import android.content.pm.PackageManager;
import android.content.pm.PackageParser;
import android.content.pm.ResolveInfo;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Process;
import android.os.SystemProperties;
import android.os.UserHandle;
import android.provider.MediaStore;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import android.view.Window;
import com.android.packageinstaller.b;
import com.android.packageinstaller.oplus.OPlusPackageInstallerActivity;
import com.android.packageinstaller.oplus.common.ApkInfo;
import com.android.packageinstaller.oplus.common.BaseActivity;
import com.android.packageinstaller.oplus.service.AppInstallerService;
import com.oplus.anim.EffectiveAnimationView;
import com.oplus.util.OplusUnitConversionUtils;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public abstract class wa0 {
    public static final /* synthetic */ int a = 0;

    static {
        Uri.parse("content://com.oppo.notification_center/powers");
    }

    public static ApkInfo A(OPlusPackageInstallerActivity oPlusPackageInstallerActivity, String str) {
        ApplicationInfo applicationInfo;
        CharSequence text;
        if (str != null) {
            try {
                PackageInfo packageArchiveInfo = oPlusPackageInstallerActivity.getPackageManager().getPackageArchiveInfo(str, 1);
                if (packageArchiveInfo != null && (applicationInfo = packageArchiveInfo.applicationInfo) != null) {
                    Resources resources = oPlusPackageInstallerActivity.getResources();
                    AssetManager assetManager = new AssetManager();
                    assetManager.addAssetPath(str);
                    Resources resources2 = new Resources(assetManager, resources.getDisplayMetrics(), resources.getConfiguration());
                    int i = applicationInfo.labelRes;
                    if (i != 0) {
                        try {
                            text = resources2.getText(i);
                        } catch (Resources.NotFoundException unused) {
                            text = null;
                        }
                    } else {
                        text = null;
                    }
                    if (text == null && (text = applicationInfo.nonLocalizedLabel) == null) {
                        text = applicationInfo.packageName;
                    }
                    String str2 = packageArchiveInfo.versionName;
                    int i2 = packageArchiveInfo.versionCode;
                    String str3 = packageArchiveInfo.packageName;
                    assetManager.close();
                    if (!TextUtils.isEmpty(str3)) {
                        return new ApkInfo(applicationInfo.icon, str, text.toString(), str2, i2, str3, new File(str).length());
                    }
                }
            } catch (Exception e) {
                jc0.d("OPlusPackageUtil", e.getMessage());
                return null;
            }
        }
        return null;
    }

    public static boolean B(XmlResourceParser xmlResourceParser) throws XmlPullParserException, IOException {
        int depth = xmlResourceParser.getDepth();
        ArrayList arrayList = new ArrayList();
        while (true) {
            int next = xmlResourceParser.next();
            if (next == 1) {
                return false;
            }
            if (next == 3 && xmlResourceParser.getDepth() <= depth) {
                return false;
            }
            if (next != 3 && next != 4) {
                String name = xmlResourceParser.getName();
                if ("action".equals(name) || "category".equals(name)) {
                    arrayList.add(xmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", "name"));
                }
                if (arrayList.contains("android.intent.action.MAIN") && arrayList.contains("android.intent.category.LAUNCHER")) {
                    return true;
                }
            }
        }
    }

    public static void C(Context context, List list) {
        PackageInstaller packageInstaller = context.getPackageManager().getPackageInstaller();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            PackageInstaller.SessionInfo sessionInfo = (PackageInstaller.SessionInfo) it.next();
            int sessionId = sessionInfo.getSessionId();
            if (sessionId == -1 || System.currentTimeMillis() - sessionInfo.createdMillis < 600000) {
                jc0.b("OPlusPackageUtil", sessionId + " was created in 600000ms");
            } else {
                try {
                    jc0.b("OPlusPackageUtil", "start to abandon session " + sessionId);
                    packageInstaller.abandonSession(sessionId);
                } catch (Exception unused) {
                }
            }
        }
    }

    public static void D(Activity activity, String str, boolean z, int i, boolean z2) {
        HashMap map = new HashMap();
        String[] strArrM = m();
        map.put("date", strArrM[0]);
        map.put("time", strArrM[1]);
        map.put("caller_pkg", str);
        map.put("is_install", String.valueOf(z2));
        map.put("is_backup_process", String.valueOf(z));
        map.put("redirect_to_appdetail", String.valueOf(i));
        u30.K(activity, "PI_appdetail_proxy", map);
    }

    public static void E(Activity activity) {
        Window window = activity.getWindow();
        window.addFlags(Integer.MIN_VALUE);
        window.setStatusBarColor(0);
        if (Settings.Secure.getInt(activity.getApplicationContext().getContentResolver(), "navigation_mode", 0) == 2) {
            window.setNavigationBarColor(0);
        } else {
            window.setNavigationBarContrastEnforced(false);
        }
        window.getDecorView().setSystemUiVisibility(32 == (activity.getResources().getConfiguration().uiMode & 48) ? 1280 : 9472);
    }

    public static String F(String str) {
        String strTrim = str.trim();
        while (strTrim.startsWith(" ")) {
            strTrim = strTrim.substring(1, strTrim.length()).trim();
        }
        while (strTrim.endsWith(" ")) {
            strTrim = strTrim.substring(0, strTrim.length() - 1).trim();
        }
        return strTrim;
    }

    public static String a(BaseActivity baseActivity, long j) {
        return j <= 0 ? "" : new OplusUnitConversionUtils(baseActivity).getUnitValue(j);
    }

    public static long b(Context context, String str, boolean z, int i) {
        try {
            StorageStats storageStatsQueryStatsForPackage = ((StorageStatsManager) context.getSystemService(StorageStatsManager.class)).queryStatsForPackage(context.getPackageManager().getApplicationInfo(str, 0).storageUuid, str, z ? UserHandle.getUserHandleForUid(i) : UserHandle.getUserHandleForUid(UserHandle.myUserId()));
            return storageStatsQueryStatsForPackage.getAppBytes() + storageStatsQueryStatsForPackage.getCacheBytes() + storageStatsQueryStatsForPackage.getDataBytes();
        } catch (PackageManager.NameNotFoundException | IOException e) {
            jc0.e("OPlusPackageUtil", "Cannot determine amount of size for " + str, e);
            return 0L;
        }
    }

    public static boolean c(Context context) {
        AppOpsManager appOpsManager;
        try {
            appOpsManager = (AppOpsManager) context.getSystemService(AppOpsManager.class);
        } catch (Exception e) {
            e.printStackTrace();
            jc0.d("OPlusPackageUtil", "checkPermissionManageExternalStorage error ");
            appOpsManager = null;
        }
        return d(context, appOpsManager);
    }

    public static boolean d(Context context, AppOpsManager appOpsManager) {
        int iIntValue = -1;
        try {
            iIntValue = ((Integer) Class.forName("android.app.AppOpsManager").getDeclaredMethod("noteOpNoThrow", String.class, Integer.TYPE, String.class, String.class, String.class).invoke(appOpsManager, "android:manage_external_storage", Integer.valueOf(Process.myUid()), "com.android.packageinstaller", null, null)).intValue();
            if (iIntValue == 3) {
                return AppOpsManager.opToPermission("android:manage_external_storage") != null && context.checkSelfPermission("android.permission.MANAGE_EXTERNAL_STORAGE") == 0;
            }
        } catch (Exception e) {
            e.printStackTrace();
            jc0.d("OPlusPackageUtil", "checkPermissionManageExternalStorage error ");
        }
        jc0.b("OPlusPackageUtil", "checkPermissionManageExternalStorage mode: " + iIntValue);
        return iIntValue == 0;
    }

    public static void e(AppInstallerService appInstallerService, File file) {
        if (!file.delete()) {
            Log.d("OPlusPackageUtil", "delete file failed: " + file.getPath());
            return;
        }
        String path = file.getPath();
        if (TextUtils.isEmpty(path)) {
            return;
        }
        try {
            Uri contentUri = MediaStore.Files.getContentUri("external");
            String[] strArr = {path};
            if (TextUtils.isEmpty(path) || appInstallerService.getContentResolver().delete(contentUri, "_data=?", strArr) != -1) {
                return;
            }
            jc0.g("OPlusPackageUtil", "remove file InMediaStore failed: " + path);
        } catch (Exception unused) {
            jc0.g("OPlusPackageUtil", "remove " + path + " exception ");
        }
    }

    public static void f(File[] fileArr, long j) {
        for (File file : fileArr) {
            if (file.getAbsolutePath().endsWith(".apk")) {
                if (j <= file.lastModified()) {
                    jc0.b("OPlusPackageUtil", file.getAbsolutePath() + " was created before onBoot broadcast");
                } else if (!file.delete()) {
                    jc0.b("OPlusPackageUtil", file.getAbsolutePath() + " delete error");
                }
            }
        }
    }

    public static void g(File[] fileArr) {
        if (fileArr != null) {
            for (File file : fileArr) {
                if (file.getAbsolutePath().endsWith(".apk")) {
                    if (System.currentTimeMillis() - file.lastModified() < 600000) {
                        jc0.b("OPlusPackageUtil", file.getAbsolutePath() + " was created in 600000ms");
                    } else if (!file.delete()) {
                        jc0.b("OPlusPackageUtil", file.getAbsolutePath() + " delete failed");
                    }
                }
            }
        }
    }

    public static byte[] h(Drawable drawable) {
        if (drawable == null) {
            return null;
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        jc0.b("OPlusPackageUtil", "w = " + intrinsicWidth + " && h = " + intrinsicHeight);
        if (intrinsicWidth > 660 && intrinsicHeight > 660) {
            intrinsicWidth = 660;
            intrinsicHeight = 660;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, drawable.getOpacity() != -1 ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
        drawable.draw(canvas);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmapCreateBitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
        jc0.b("OPlusPackageUtil", "baos.toByteArray().length = " + byteArrayOutputStream.toByteArray().length);
        return byteArrayOutputStream.toByteArray();
    }

    public static String i() {
        try {
            String str = Build.VERSION.RELEASE;
            return !TextUtils.isEmpty(str) ? str : "0";
        } catch (Exception e) {
            e.printStackTrace();
            return "0";
        }
    }

    public static ApkInfo j(BaseActivity baseActivity, String str, long j) throws PackageManager.NameNotFoundException {
        ApplicationInfo applicationInfo;
        PackageManager packageManager = baseActivity.getPackageManager();
        try {
            applicationInfo = packageManager.getApplicationInfo(str, 8192);
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            applicationInfo = null;
        }
        if (applicationInfo == null) {
            jc0.c("Invalid packageName: " + str);
            return null;
        }
        String string = applicationInfo.loadLabel(packageManager).toString();
        String str2 = "";
        int i = 0;
        try {
            PackageInfo packageInfo = packageManager.getPackageInfo(str, 0);
            str2 = packageInfo.versionName;
            i = packageInfo.versionCode;
        } catch (Exception e2) {
            jc0.c(e2.getMessage());
        }
        ApkInfo apkInfo = new ApkInfo(applicationInfo.icon, "", F(string), str2, i, str, 0L);
        apkInfo.l = j;
        return apkInfo;
    }

    public static Drawable k(Context context, ApkInfo apkInfo) {
        PackageManager packageManager;
        PackageInfo packageArchiveInfo;
        ApplicationInfo applicationInfo;
        Resources resources = context.getResources();
        AssetManager assetManager = new AssetManager();
        String str = apkInfo.g;
        Drawable applicationIcon = null;
        if (TextUtils.isEmpty(str)) {
            String str2 = apkInfo.j;
            if (str2 != null) {
                try {
                    applicationIcon = context.getPackageManager().getApplicationIcon(str2);
                } catch (PackageManager.NameNotFoundException e) {
                    e.printStackTrace();
                }
            }
        } else {
            assetManager.addAssetPath(str);
            Resources resources2 = new Resources(assetManager, resources.getDisplayMetrics(), resources.getConfiguration());
            int i = apkInfo.f;
            if (i != 0) {
                try {
                    applicationIcon = resources2.getDrawable(i);
                } catch (Resources.NotFoundException e2) {
                    e2.printStackTrace();
                }
                if ((applicationIcon instanceof BitmapDrawable) && (packageArchiveInfo = (packageManager = context.getPackageManager()).getPackageArchiveInfo(str, 1)) != null && (applicationInfo = packageArchiveInfo.applicationInfo) != null) {
                    applicationInfo.sourceDir = str;
                    applicationInfo.publicSourceDir = str;
                    applicationIcon = applicationInfo.loadIcon(packageManager);
                }
            }
        }
        if (applicationIcon == null) {
            applicationIcon = context.getPackageManager().getDefaultActivityIcon();
        }
        assetManager.close();
        return applicationIcon;
    }

    public static String l() {
        try {
            return SystemProperties.get("ro.build.version.oplusrom", "0");
        } catch (Exception e) {
            e.printStackTrace();
            return "0";
        }
    }

    public static String[] m() {
        Date date = new Date();
        return new String[]{new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(date), new SimpleDateFormat("HH:mm:ss", Locale.getDefault()).format(date)};
    }

    public static Intent n(BaseActivity baseActivity, Intent intent) {
        PackageInfo packageInfo;
        List<ResolveInfo> listQueryIntentServices = baseActivity.getPackageManager().queryIntentServices(intent, 0);
        if (listQueryIntentServices != null && listQueryIntentServices.size() > 0) {
            for (ResolveInfo resolveInfo : listQueryIntentServices) {
                String str = resolveInfo.serviceInfo.packageName;
                try {
                    packageInfo = baseActivity.getPackageManager().getPackageInfo(str, 8192);
                } catch (PackageManager.NameNotFoundException unused) {
                    packageInfo = null;
                }
                if (packageInfo == null) {
                    jc0.g("OPlusPackageUtil", "packageInfo = null");
                } else {
                    int i = packageInfo.applicationInfo.flags;
                    if ((i & 1) != 0 || (i & 128) != 0) {
                        ComponentName componentName = new ComponentName(str, resolveInfo.serviceInfo.name);
                        Intent intent2 = new Intent(intent);
                        intent2.setComponent(componentName);
                        return intent2;
                    }
                }
            }
        }
        return null;
    }

    public static PackageParser.Package o(File file) {
        if (file.exists()) {
            return new PackageParser().parsePackage(file, 0);
        }
        return null;
    }

    public static String p(Context context, String str) {
        if (str == null) {
            return "";
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            return packageManager.getPackageInfo(str, 0).applicationInfo.loadLabel(packageManager).toString().trim();
        } catch (PackageManager.NameNotFoundException e) {
            jc0.d("OPlusPackageUtil", "getPackageLabel:" + e.getMessage());
            return "";
        } catch (Exception e2) {
            e2.printStackTrace();
            return "";
        }
    }

    public static String q(Activity activity, int i, String str) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) activity.getSystemService("activity")).getRunningAppProcesses();
        int size = runningAppProcesses == null ? 0 : runningAppProcesses.size();
        if (size > 0) {
            for (int i2 = 0; i2 < size; i2++) {
                ActivityManager.RunningAppProcessInfo runningAppProcessInfo = runningAppProcesses.get(i2);
                if (runningAppProcessInfo.uid == i) {
                    String str2 = runningAppProcessInfo.pkgList[0];
                    if (TextUtils.isEmpty(str2)) {
                        break;
                    }
                    return str2.split(":")[0];
                }
            }
        }
        return str;
    }

    public static String r(OPlusPackageInstallerActivity oPlusPackageInstallerActivity, String str) {
        if (oPlusPackageInstallerActivity == null || str == null) {
            return "";
        }
        try {
            return oPlusPackageInstallerActivity.getPackageManager().getPackageInfo(str, 0).versionName;
        } catch (PackageManager.NameNotFoundException e) {
            jc0.d("OPlusPackageUtil", e.getMessage());
            return "";
        } catch (Exception e2) {
            e2.printStackTrace();
            return "";
        }
    }

    public static String s(Context context, String str, String str2) {
        String string = "";
        try {
            string = context.getString(ck0.uninstall_panel_system_app_sub_title, str2);
            Context contextCreatePackageContext = context.createPackageContext(str, 3);
            if (contextCreatePackageContext == null) {
                return string;
            }
            return contextCreatePackageContext.getResources().getString(contextCreatePackageContext.getResources().getIdentifier("uninstall_action_retain_info", "string", str));
        } catch (Exception e) {
            jc0.d("OPlusPackageUtil", "getRetainInfoFromApp: " + e.toString());
            return string;
        }
    }

    public static int t(BaseActivity baseActivity, String str) {
        try {
            PackageInfo packageInfo = baseActivity.getPackageManager().getPackageInfo(str, 0);
            if (packageInfo != null) {
                return packageInfo.versionCode;
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return 0;
    }

    public static void u(EffectiveAnimationView effectiveAnimationView, BaseActivity baseActivity) {
        effectiveAnimationView.clearAnimation();
        if (32 == (baseActivity.getResources().getConfiguration().uiMode & 48)) {
            effectiveAnimationView.setImageAssetsFolder("images_night");
            effectiveAnimationView.setAnimation("loading_night.json");
        } else {
            effectiveAnimationView.setImageAssetsFolder("images");
            effectiveAnimationView.setAnimation("loading.json");
        }
        effectiveAnimationView.d();
    }

    public static boolean v(Context context, String str) {
        if (!TextUtils.isEmpty(str) && context != null) {
            try {
                if (context.getPackageManager().getPackageInfo(str, 8192) != null) {
                    return true;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x008b A[Catch: all -> 0x0068, Exception -> 0x006d, TryCatch #5 {Exception -> 0x006d, all -> 0x0068, blocks: (B:9:0x001a, B:11:0x0020, B:17:0x0052, B:18:0x0058, B:22:0x0061, B:33:0x0077, B:35:0x0083, B:41:0x009e, B:44:0x00a8, B:37:0x008b, B:49:0x00bc), top: B:73:0x001a }] */
    /* JADX WARN: Code duplicated, block: B:39:0x009b  */
    /* JADX WARN: Code duplicated, block: B:40:0x009d  */
    /* JADX WARN: Code duplicated, block: B:65:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:67:0x00f8  */
    public static boolean w(String str) throws Throwable {
        if (str == null || !new File(str).exists()) {
            jc0.c("isPackageLauncherOnScreen. The file is not exist !");
            return false;
        }
        AssetManager assetManager = null;
        XmlResourceParser xmlResourceParser = null;
        assetManager = null;
        try {
            AssetManager assetManager2 = new AssetManager();
            try {
                int iAddAssetPath = assetManager2.addAssetPath(str);
                if (iAddAssetPath == 0) {
                    jc0.a("isPackageLauncherOnScreen. Failed adding asset path: ".concat(str));
                    assetManager2.close();
                    return false;
                }
                assetManager2.setConfiguration(0, 0, null, null, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, Build.VERSION.RESOURCES_SDK_INT);
                XmlResourceParser xmlResourceParserOpenXmlResourceParser = assetManager2.openXmlResourceParser(iAddAssetPath, "AndroidManifest.xml");
                if (xmlResourceParserOpenXmlResourceParser == null) {
                    assetManager2.close();
                    if (xmlResourceParserOpenXmlResourceParser != null) {
                        xmlResourceParserOpenXmlResourceParser.close();
                    }
                    return false;
                }
                int depth = xmlResourceParserOpenXmlResourceParser.getDepth();
                boolean z = true;
                while (true) {
                    int next = xmlResourceParserOpenXmlResourceParser.next();
                    if (next == 1 || (next == 3 && xmlResourceParserOpenXmlResourceParser.getDepth() <= depth)) {
                        break;
                    }
                    if (next != 3 && next != 4) {
                        String name = xmlResourceParserOpenXmlResourceParser.getName();
                        if (!"activity-alias".equals(name)) {
                            z = z;
                            if ("activity".equals(name)) {
                                if ("false".equals(xmlResourceParserOpenXmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", "enabled"))) {
                                    z = false;
                                } else {
                                    z = true;
                                }
                            }
                        } else if ("false".equals(xmlResourceParserOpenXmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", "enabled"))) {
                            z = false;
                        } else {
                            z = true;
                        }
                        if ("intent-filter".equals(name) && z && B(xmlResourceParserOpenXmlResourceParser)) {
                            assetManager2.close();
                            xmlResourceParserOpenXmlResourceParser.close();
                            return true;
                        }
                    }
                }
                assetManager2.close();
                xmlResourceParserOpenXmlResourceParser.close();
                jc0.a("isPackageLauncherOnScreen -- the APK will not dispaly in launcher!");
                return false;
            } catch (Exception e) {
                e = e;
                assetManager = assetManager2;
                try {
                    jc0.c("isPackageLauncherOnScreen. e " + e);
                    if (assetManager != null) {
                        assetManager.close();
                    }
                    if (assetManager != 0) {
                        assetManager.close();
                    }
                } catch (Throwable th) {
                    th = th;
                    if (assetManager != null) {
                        assetManager.close();
                    }
                    if (xmlResourceParser != null) {
                        xmlResourceParser.close();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                xmlResourceParser = null;
                assetManager = assetManager2;
                if (assetManager != null) {
                    assetManager.close();
                }
                if (xmlResourceParser != null) {
                    xmlResourceParser.close();
                }
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
        } catch (Throwable th3) {
            th = th3;
            xmlResourceParser = null;
        }
    }

    public static boolean x(String str) {
        try {
            Class<?> cls = Class.forName("android.content.pm.OplusPackageManager");
            return ((Boolean) cls.getDeclaredMethod("inUninstallableAppConfig", Integer.TYPE, String.class).invoke(cls.getDeclaredConstructor(null).newInstance(null), 8, str)).booleanValue();
        } catch (Throwable th) {
            jc0.d("OPlusPackageUtil", th.toString());
            return false;
        }
    }

    public static boolean y(PackageManager packageManager, String str) {
        try {
            return ((Boolean) packageManager.getClass().getMethod("isSecurePayApp", String.class).invoke(packageManager, str)).booleanValue();
        } catch (IllegalAccessException unused) {
            jc0.h("Getmethod failed IllegalAccessException");
            return false;
        } catch (NoSuchMethodException unused2) {
            jc0.h("Getmethod failed NoSuchMethodException");
            return false;
        } catch (InvocationTargetException unused3) {
            jc0.h("Getmethod failed InvocationTargetException");
            return false;
        } catch (Exception unused4) {
            jc0.h("Getmethod failed Exception");
            return false;
        }
    }

    public static Drawable z(PackageManager packageManager, Resources resources, AppInstallerService appInstallerService, String str) {
        File file = new File(str);
        PackageInfo packageInfoE = b.e(appInstallerService, file, 0);
        Drawable drawable = null;
        if (packageInfoE == null) {
            Log.w("OPlusPackageUtil", "Parse error when parsing manifest. Discontinuing installation");
            return null;
        }
        ApplicationInfo applicationInfo = packageInfoE.applicationInfo;
        String absolutePath = file.getAbsolutePath();
        AssetManager assetManager = new AssetManager();
        assetManager.addAssetPath(absolutePath);
        Resources resources2 = new Resources(assetManager, resources.getDisplayMetrics(), resources.getConfiguration());
        try {
            try {
                int i = applicationInfo.icon;
                if (i != 0) {
                    try {
                        drawable = resources2.getDrawable(i);
                    } catch (Resources.NotFoundException e) {
                        Log.e("OPlusPackageUtil", "parseApkIcon: " + e.getMessage());
                    }
                }
                if (drawable == null) {
                    drawable = packageManager.getDefaultActivityIcon();
                }
            } catch (OutOfMemoryError e2) {
                Log.i("OPlusPackageUtil", "Could not load app icon", e2);
            }
            return drawable;
        } finally {
            assetManager.close();
        }
    }
}
