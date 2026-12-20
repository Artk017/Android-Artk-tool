package com.oplus.ums.content.intent;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import com.oplus.smartenginehelper.ParserTag;
import com.oplus.ums.common.utils.o0;
import h0.g;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import zs.d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 (2\u00020\u0001:\u0001(B\u0007¢\u0006\u0004\b&\u0010'J\u001a\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002J\b\u0010\b\u001a\u00020\u0007H\u0016JQ\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\n\u001a\u00020\t2\u0010\u0010\f\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0002\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u00022\u0010\u0010\u000e\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0002\u0018\u00010\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u00022\u0006\u0010\n\u001a\u00020\tH\u0016J\u001c\u0010\u0017\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0014\u001a\u00020\t2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016J.\u0010\u001a\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0017J3\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u00022\u0010\u0010\r\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0002\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ=\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u00152\b\u0010\r\u001a\u0004\u0018\u00010\u00022\u0010\u0010\u000e\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0002\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u001b\u0010%\u001a\u00020 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$¨\u0006)"}, d2 = {"Lcom/oplus/ums/content/intent/IntentProvider;", "Landroid/content/ContentProvider;", "", "method", "Landroid/os/Bundle;", "extras", "querySupport", "", "onCreate", "Landroid/net/Uri;", "p0", "", "p1", "p2", "p3", "p4", "Landroid/database/Cursor;", "query", "(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;", "getType", ParserTag.TAG_URI, "Landroid/content/ContentValues;", "values", "insert", "authority", "arg", "call", "", "delete", "(Landroid/net/Uri;Ljava/lang/String;[Ljava/lang/String;)I", "update", "(Landroid/net/Uri;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I", "Lcom/oplus/ums/content/intent/SupportHelper;", "supportHelper$delegate", "Lzs/d;", "getSupportHelper", "()Lcom/oplus/ums/content/intent/SupportHelper;", "supportHelper", "<init>", "()V", "Companion", "StaticAndDecisionSdk_ballFullDomesticAallRelease"}, k = 1, mv = {2, 0, 0})
public final class IntentProvider extends ContentProvider {
    public static final String KEY_CALL_RESULT = "result";
    private static final String KEY_FLUID_CLOUD_SUPPORT = "is_fluid_cloud_support";
    private static final String KEY_SEEDLING_SUPPORT = "is_seedling_support";
    private static final String KEY_SERVICE_IDS = "key_service_ids";
    private static final String KEY_SYSTEM_INTENT_SUPPORT = "is_system_send_intent_support";
    private static final String METHOD_FLUID_CLOUD_SUPPORT = "isFluidCloudSupport";
    public static final String METHOD_INTENT_CANCEL = "cancel_intents";
    public static final int METHOD_INTENT_ERROR = 0;
    public static final int METHOD_INTENT_OK = 1;
    public static final String METHOD_INTENT_RECEIVED = "start_intents";
    private static final String METHOD_MULTI_INSTANCE_SUPPORT = "isUmsSupportMultiInstance";
    private static final String METHOD_SEEDLING_SUPPORT = "isSeedlingSupport";
    private static final String METHOD_SERVICE_MULTI_INSTANCE_SUPPORT = "isServiceSupportMultiInstance";
    private static final String METHOD_SYSTEM_INTENT_SUPPORT = "isSystemSendIntentSupport";
    private static final String TAG = "IntentProvider";

    /* JADX INFO: renamed from: supportHelper$delegate, reason: from kotlin metadata */
    private final d supportHelper = kotlin.a.c(new com.oplus.advice.component.ability.appswitch.frameworks.drivers.schedule.a(5));

    private final SupportHelper getSupportHelper() {
        return (SupportHelper) this.supportHelper.getValue();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:34:0x0106  */
    private final Bundle querySupport(String method, Bundle extras) {
        Bundle bundle = new Bundle();
        switch (method) {
            case "isFluidCloudSupport":
                boolean zIsSupportFluidCloud = getSupportHelper().isSupportFluidCloud();
                com.oplus.ums.common.logger.b.C0275b c0275b = com.oplus.ums.common.logger.b.f27315a;
                com.oplus.ums.common.logger.b.a.h(10, TAG, "querySupport, isFluidCloudSupport = " + zIsSupportFluidCloud);
                bundle.putBoolean(KEY_FLUID_CLOUD_SUPPORT, zIsSupportFluidCloud);
            case "isServiceSupportMultiInstance":
                if (extras == null) {
                    com.oplus.ums.common.logger.b.C0275b c0275b2 = com.oplus.ums.common.logger.b.f27315a;
                    com.oplus.ums.common.logger.b.a.q(TAG, "querySupport isServiceSupportMultiInstance extras is null");
                } else {
                    Serializable serializable = extras.getSerializable(KEY_SERVICE_IDS);
                    ArrayList arrayList = serializable instanceof ArrayList ? (ArrayList) serializable : null;
                    if (arrayList == null || arrayList.isEmpty()) {
                        com.oplus.ums.common.logger.b.C0275b c0275b3 = com.oplus.ums.common.logger.b.f27315a;
                        com.oplus.ums.common.logger.b.a.q(TAG, "querySupport isServiceSupportMultiInstance serviceIdList is null or empty");
                    } else {
                        com.oplus.ums.common.logger.b.C0275b c0275b4 = com.oplus.ums.common.logger.b.f27315a;
                        com.oplus.ums.common.logger.b.a.h(10, TAG, "querySupport isServiceSupportMultiInstance serviceIdList = " + arrayList);
                        HashMap<String, Boolean> mapIsServiceSupportMultiInstance = getSupportHelper().isServiceSupportMultiInstance(arrayList);
                        com.oplus.ums.common.logger.b.a.h(10, TAG, "querySupport isServiceSupportMultiInstance = " + mapIsServiceSupportMultiInstance);
                        bundle.putSerializable(METHOD_SERVICE_MULTI_INSTANCE_SUPPORT, mapIsServiceSupportMultiInstance);
                    }
                }
            case "isSeedlingSupport":
                boolean zIsSeedlingSupport = getSupportHelper().isSeedlingSupport();
                com.oplus.ums.common.logger.b.C0275b c0275b5 = com.oplus.ums.common.logger.b.f27315a;
                com.oplus.ums.common.logger.b.a.h(10, TAG, "querySupport, isSeedlingSupport = " + zIsSeedlingSupport);
                bundle.putBoolean(KEY_SEEDLING_SUPPORT, zIsSeedlingSupport);
            case "isUmsSupportMultiInstance":
                boolean zIsSupportMultiInstance = getSupportHelper().isSupportMultiInstance();
                com.oplus.ums.common.logger.b.C0275b c0275b6 = com.oplus.ums.common.logger.b.f27315a;
                com.oplus.ums.common.logger.b.a.h(10, TAG, "querySupport isMultiInstanceSupport = " + zIsSupportMultiInstance);
                bundle.putBoolean(METHOD_MULTI_INSTANCE_SUPPORT, zIsSupportMultiInstance);
            case "isSystemSendIntentSupport":
                boolean zIsSystemSendIntentSupport = getSupportHelper().isSystemSendIntentSupport();
                com.oplus.ums.common.logger.b.C0275b c0275b7 = com.oplus.ums.common.logger.b.f27315a;
                com.oplus.ums.common.logger.b.a.h(10, TAG, "querySupport, isSystemIntentSupport = " + zIsSystemSendIntentSupport);
                bundle.putBoolean(KEY_SYSTEM_INTENT_SUPPORT, zIsSystemSendIntentSupport);
            default:
                com.oplus.ums.common.logger.b.C0275b c0275b8 = com.oplus.ums.common.logger.b.f27315a;
                com.oplus.ums.common.logger.b.a.h(10, TAG, "querySupport, else");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SupportHelper supportHelper_delegate$lambda$0() {
        return new SupportHelper();
    }

    @Override // android.content.ContentProvider
    public Bundle call(String authority, String method, String arg, Bundle extras) {
        Intrinsics.checkNotNullParameter(authority, "authority");
        Intrinsics.checkNotNullParameter(method, "method");
        if (extras != null) {
            extras.setClassLoader(IntentProvider.class.getClassLoader());
        }
        if (Intrinsics.areEqual(method, METHOD_INTENT_RECEIVED)) {
            String callingPackage = getCallingPackage();
            com.oplus.ums.common.logger.b.C0275b c0275b = com.oplus.ums.common.logger.b.f27315a;
            com.oplus.ums.common.logger.b.a.h(10, TAG, g.a("start call method:", method, ", callingPackage=", o0.b(callingPackage)));
            return IntentProviderManager.INSTANCE.getInstance().handleReceivedIntent(callingPackage, method, extras);
        }
        if (Intrinsics.areEqual(method, METHOD_INTENT_CANCEL)) {
            String callingPackage2 = getCallingPackage();
            com.oplus.ums.common.logger.b.C0275b c0275b2 = com.oplus.ums.common.logger.b.f27315a;
            com.oplus.ums.common.logger.b.a.h(10, TAG, g.a("start call method:", method, ", callingPackage=", o0.b(callingPackage2)));
            return IntentProviderManager.INSTANCE.getInstance().cancelIntent(callingPackage2, method, extras);
        }
        String callingPackage3 = getCallingPackage();
        com.oplus.ums.common.logger.b.C0275b c0275b3 = com.oplus.ums.common.logger.b.f27315a;
        com.oplus.ums.common.logger.b.a.h(10, TAG, g.a("start call method:", method, ", callingPackage=", o0.b(callingPackage3)));
        return querySupport(method, extras);
    }

    @Override // android.content.ContentProvider
    public int delete(Uri p10, String p11, String[] p12) throws RemoteException {
        throw com.oplus.pantanal.seedling.a.a(p10, "p0", "Permission denied: not allowed to call delete");
    }

    @Override // android.content.ContentProvider
    public String getType(Uri p10) throws RemoteException {
        throw com.oplus.pantanal.seedling.a.a(p10, "p0", "Permission denied: not allowed to call getType");
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues values) throws RemoteException {
        throw com.oplus.pantanal.seedling.a.a(uri, ParserTag.TAG_URI, "Permission denied: not allowed to call insert");
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        com.oplus.ums.common.logger.b.C0275b c0275b = com.oplus.ums.common.logger.b.f27315a;
        com.oplus.ums.common.logger.b.a.a(TAG, "Created");
        return true;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri p10, String[] p11, String p12, String[] p13, String p14) throws RemoteException {
        throw com.oplus.pantanal.seedling.a.a(p10, "p0", "Permission denied: not allowed to call query");
    }

    @Override // android.content.ContentProvider
    public int update(Uri p10, ContentValues p11, String p12, String[] p13) throws RemoteException {
        throw com.oplus.pantanal.seedling.a.a(p10, "p0", "Permission denied: not allowed to call update");
    }
}
