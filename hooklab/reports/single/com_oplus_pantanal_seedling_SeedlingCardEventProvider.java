package com.oplus.pantanal.seedling;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.settingslib.bluetooth.BluetoothUtils$$ExternalSyntheticOutline0;
import com.oplus.pantanal.seedling.bean.CardCreateErrorBean;
import com.oplus.pantanal.seedling.constants.Constants;
import com.oplus.pantanal.seedling.update.SeedlingUpdateManager;
import com.oplus.pantanal.seedling.util.Logger;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import okio.Path$$ExternalSyntheticBUOutline0;
import org.json.JSONObject;

/* JADX INFO: compiled from: go/retraceme ac85d5f01262ee281400f29579dd7f85ac886d644225340b0a4f3cb558028215 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class SeedlingCardEventProvider extends ContentProvider {
    public static final Companion Companion = new Companion();
    private static final int INVALID_ENTRY = -1;
    private static final String KEY_DISABLE_ENTRY = "disableEntry";
    private static final String KEY_ENTRANCE_NAME = "entranceName";
    private static final String KEY_ENTRANCE_TYPE = "entranceType";
    private static final String KEY_ERROR_CODE = "errorCode";
    private static final String KEY_ERROR_MSG = "errorMsg";
    private static final String KEY_INSTANCE_ID = "instanceId";
    private static final String KEY_SERVICE_CLOSE_REASON = "reason";
    private static final String KEY_SERVICE_EXTRA = "extra";
    private static final String KEY_SERVICE_ID = "serviceId";
    private static final String KEY_SERVICE_INSTANCE_ID = "serviceInstanceId";
    private static final String METHOD_CARD_EXCEPTION = "cardException";
    private static final String METHOD_NOTIFY_DISABLE_ENTRY_CHANGE = "notifyDisableEntryChange";
    private static final String METHOD_SERVICE_CLOSE = "serviceClose";
    private static final String TAG = "SeedlingCardEventProvider";

    /* JADX INFO: compiled from: go/retraceme ac85d5f01262ee281400f29579dd7f85ac886d644225340b0a4f3cb558028215 */
    public final class Companion {
    }

    /* JADX INFO: renamed from: com.oplus.pantanal.seedling.SeedlingCardEventProvider$call$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme ac85d5f01262ee281400f29579dd7f85ac886d644225340b0a4f3cb558028215 */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ Bundle $extras;
        final /* synthetic */ String $method;
        int label;
        final /* synthetic */ SeedlingCardEventProvider this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, SeedlingCardEventProvider seedlingCardEventProvider, Bundle bundle, Continuation continuation) {
            super(2, continuation);
            this.$method = str;
            this.this$0 = seedlingCardEventProvider;
            this.$extras = bundle;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$method, this.this$0, this.$extras, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10811constructorimpl;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            String str = this.$method;
            SeedlingCardEventProvider seedlingCardEventProvider = this.this$0;
            Bundle bundle = this.$extras;
            try {
                int iHashCode = str.hashCode();
                if (iHashCode != -1320884449) {
                    if (iHashCode != -479657501) {
                        if (iHashCode == 333975619 && str.equals(SeedlingCardEventProvider.METHOD_SERVICE_CLOSE)) {
                            seedlingCardEventProvider.serviceClose(bundle);
                        }
                    } else if (str.equals(SeedlingCardEventProvider.METHOD_NOTIFY_DISABLE_ENTRY_CHANGE)) {
                        seedlingCardEventProvider.saveDisableEntry(bundle);
                    }
                } else if (str.equals(SeedlingCardEventProvider.METHOD_CARD_EXCEPTION)) {
                    seedlingCardEventProvider.cardException(bundle);
                }
                objM10811constructorimpl = Result.m10811constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                objM10811constructorimpl = Result.m10811constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM10812exceptionOrNullimpl = Result.m10812exceptionOrNullimpl(objM10811constructorimpl);
            if (thM10812exceptionOrNullimpl != null) {
                SeedlingCardEventProvider$call$1$$ExternalSyntheticOutline0.m("call error, msg: ", thM10812exceptionOrNullimpl.getMessage(), Logger.INSTANCE, SeedlingCardEventProvider.TAG);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void cardException(Bundle bundle) {
        if (bundle != null) {
            int i = bundle.getInt(KEY_ENTRANCE_TYPE);
            String string = bundle.getString(KEY_ENTRANCE_NAME);
            int i2 = bundle.getInt(KEY_ERROR_CODE);
            String string2 = bundle.getString(KEY_ERROR_MSG);
            String string3 = bundle.getString("serviceId");
            long j = bundle.getLong(KEY_INSTANCE_ID);
            Logger logger = Logger.INSTANCE;
            StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m(i2, "errorCode ", ", errorMsg ", string2, ", entranceType ");
            BluetoothUtils$$ExternalSyntheticOutline0.m(i, ", entranceName ", string, ", serviceId ", sbM);
            sbM.append(string3);
            sbM.append(", instanceId ");
            sbM.append(j);
            logger.i(TAG, sbM.toString());
            onCardCreateErrorInfo(new CardCreateErrorBean(j, string3, i, string, i2, string2, null, 64, null));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void saveDisableEntry(Bundle bundle) {
        if (bundle != null) {
            String string = bundle.getString("serviceId");
            int i = bundle.getInt(KEY_DISABLE_ENTRY, -1);
            String string2 = bundle.getString(KEY_SERVICE_INSTANCE_ID);
            Logger logger = Logger.INSTANCE;
            StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("saveDisableEntry serviceId=", string, " serviceInstanceId=", string2, " disableEntry=");
            sbM.append(i);
            logger.i(TAG, sbM.toString());
            if (string == null || string.length() == 0 || i == -1 || string2 == null || string2.length() == 0) {
                return;
            }
            SeedlingUpdateManager.Companion.getINSTANCE().saveDisableEntry(string, i, string2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void serviceClose(Bundle bundle) {
        if (bundle != null) {
            String string = bundle.getString("serviceId");
            String string2 = bundle.getString("reason");
            String string3 = bundle.getString("extra");
            String strOptString = new JSONObject(string3).optString(KEY_SERVICE_INSTANCE_ID);
            Logger.INSTANCE.i(TAG, Fragment$5$$ExternalSyntheticOutline0.m(strOptString, ", extra ", string3, ExifInterface$$ExternalSyntheticOutline1.m("serviceId ", string, ", reason ", string2, ", instanceId ")));
            onServiceClose(string, string2, strOptString, string3);
        }
    }

    @Override // android.content.ContentProvider
    public Bundle call(String str, String str2, Bundle bundle) {
        Context context = getContext();
        if (context == null || context.checkCallingPermission(Constants.ASSISTANT_PERMISSION) != 0) {
            Logger.INSTANCE.i(TAG, "permission denial missing assistant permission");
        } else {
            Logger logger = Logger.INSTANCE;
            StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("call method ", str, ", arg ", str2, ", extras ");
            sbM.append(bundle);
            logger.i(TAG, sbM.toString());
            BuildersKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new AnonymousClass1(str, this, bundle, null), 3);
        }
        return super.call(str, str2, bundle);
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) throws RemoteException {
        throw new RemoteException("Permission denied: not allowed to call delete");
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) throws RemoteException {
        throw new RemoteException("Permission denied: not allowed to call getType");
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) throws RemoteException {
        throw new RemoteException("Permission denied: not allowed to call insert");
    }

    public abstract void onCardCreateErrorInfo(CardCreateErrorBean cardCreateErrorBean);

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return true;
    }

    public abstract void onServiceClose(String str, String str2, String str3, String str4);

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) throws RemoteException {
        throw new RemoteException("Permission denied: not allowed to call query");
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) throws RemoteException {
        throw new RemoteException("Permission denied: not allowed to call update");
    }
}
