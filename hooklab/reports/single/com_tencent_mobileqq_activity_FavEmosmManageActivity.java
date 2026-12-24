package com.tencent.mobileqq.activity;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.view.MotionEvent;
import com.tencent.common.app.business.BaseQQAppInterface;
import com.tencent.common.config.AppSetting;
import com.tencent.mobileqq.R;
import com.tencent.mobileqq.activity.fling.FlingGestureHandler;
import com.tencent.mobileqq.activity.fling.FlingHandler;
import com.tencent.mobileqq.activity.fling.TopGestureLayout;
import com.tencent.mobileqq.app.QIphoneTitleBarActivity;
import com.tencent.mobileqq.app.RouterConstants;
import com.tencent.mobileqq.app.activitymodule.GestureActivityModule;
import com.tencent.mobileqq.emosm.BaseEmosmStrategy;
import com.tencent.mobileqq.emosm.CameraRoamingStrategy;
import com.tencent.mobileqq.emosm.FavRoamingStrategy;
import com.tencent.mobileqq.emoticonview.api.IEmosmService;
import com.tencent.mobileqq.qfix.redirect.IPatchRedirector;
import com.tencent.mobileqq.qroute.QRoute;
import com.tencent.mobileqq.qroute.route.annotation.RoutePage;
import com.tencent.mobileqq.statistics.ReportController;
import com.tencent.qphone.base.util.QLog;
import com.tencent.qqlive.module.videoreport.collect.EventCollector;
import java.util.ArrayList;
import p025mqq.app.MobileQQ;

/* JADX INFO: compiled from: P */
/* JADX INFO: loaded from: classes33.dex */
@RoutePage(desc = "收藏/自拍表情管理页", path = RouterConstants.UI_ROUTE_FAV_EMOSM_ACTVITY)
public class FavEmosmManageActivity extends QIphoneTitleBarActivity implements com.tencent.mobileqq.emosm.o.d {
    static IPatchRedirector $redirector_ = null;
    public static final String TAG = "FavEmosmManageActivity";
    private BaseQQAppInterface app;
    private BaseEmosmStrategy emosmStrategy;
    private com.tencent.mobileqq.emosm.o favEmosmView;
    BroadcastReceiver mFunnyPicUpdateReceiver;
    private com.tencent.mobileqq.activity.emogroupstore.s sdkEmotionSettingManager;

    /* JADX INFO: compiled from: P */
    class a extends BroadcastReceiver {
        static IPatchRedirector $redirector_;

        a() {
            IPatchRedirector iPatchRedirector = $redirector_;
            if (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 1)) {
                return;
            }
            iPatchRedirector.redirect((short) 1, (Object) this, (Object) FavEmosmManageActivity.this);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            IPatchRedirector iPatchRedirector = $redirector_;
            if (iPatchRedirector != null && iPatchRedirector.hasPatch((short) 2)) {
                iPatchRedirector.redirect((short) 2, (Object) this, (Object) context, (Object) intent);
            } else if (FavEmosmManageActivity.this.emosmStrategy != null) {
                FavEmosmManageActivity.this.emosmStrategy.k(context, intent);
            }
        }
    }

    public FavEmosmManageActivity() {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 1)) {
            this.mFunnyPicUpdateReceiver = new a();
        } else {
            iPatchRedirector.redirect((short) 1, (Object) this);
        }
    }

    private void sdkSetEmotion() {
        Intent intent = getIntent();
        if (intent == null) {
            if (QLog.isColorLevel()) {
                QLog.d(TAG, 2, "SDKEmotionSettingManager not init ");
                return;
            }
            return;
        }
        boolean booleanExtra = intent.getBooleanExtra("key_from_sdk_set_emotion", false);
        if (QLog.isColorLevel()) {
            QLog.d(TAG, 2, "initParam fromSdkSetAvatar =  " + booleanExtra);
        }
        if (booleanExtra) {
            com.tencent.mobileqq.activity.emogroupstore.s sVarCreateSDKEmotionSettingManager = ((IEmosmService) QRoute.api(IEmosmService.class)).createSDKEmotionSettingManager(this);
            this.sdkEmotionSettingManager = sVarCreateSDKEmotionSettingManager;
            sVarCreateSDKEmotionSettingManager.a(intent);
            this.sdkEmotionSettingManager.start();
        }
    }

    public static void uploadEmotion(Context context, ArrayList<String> arrayList) {
        if (arrayList == null || arrayList.size() <= 0) {
            if (QLog.isColorLevel()) {
                QLog.d(TAG, 2, "uploadEmotion pathList is empty");
            }
        } else {
            Intent intent = new Intent("com.tencent.mobileqq.action.upload.emotiom");
            intent.setPackage(context.getPackageName());
            intent.putStringArrayListExtra("PhotoConst.SELECTED_PATHS", arrayList);
            context.sendBroadcast(intent);
        }
    }

    @Override // com.tencent.mobileqq.app.QIphoneTitleBarActivity, com.tencent.mobileqq.app.QBaseActivity, p025mqq.app.AppActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        EventCollector.getInstance().onActivityDispatchTouchEvent(this, motionEvent, false, true);
        boolean zDispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        EventCollector.getInstance().onActivityDispatchTouchEvent(this, motionEvent, zDispatchTouchEvent, false);
        return zDispatchTouchEvent;
    }

    @Override // com.tencent.mobileqq.app.QBaseActivity, p025mqq.app.AppActivity
    protected boolean doOnCreate(Bundle bundle) {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector != null && iPatchRedirector.hasPatch((short) 2)) {
            return ((Boolean) iPatchRedirector.redirect((short) 2, (Object) this, (Object) bundle)).booleanValue();
        }
        super.doOnCreate(bundle);
        super.setContentView(R.layout.g6t);
        this.app = (BaseQQAppInterface) MobileQQ.sMobileQQ.waitAppRuntime(null);
        int intExtra = getIntent().getIntExtra("camera_emo_mode", 0);
        com.tencent.mobileqq.emosm.o oVar = new com.tencent.mobileqq.emosm.o(this.app, this);
        this.favEmosmView = oVar;
        oVar.t(this);
        BaseQQAppInterface baseQQAppInterface = this.app;
        com.tencent.mobileqq.emosm.o oVar2 = this.favEmosmView;
        BaseEmosmStrategy favRoamingStrategy = (intExtra == 0 || intExtra != 1) ? new FavRoamingStrategy(baseQQAppInterface, oVar2) : new CameraRoamingStrategy(baseQQAppInterface, oVar2);
        this.emosmStrategy = favRoamingStrategy;
        this.favEmosmView.l(favRoamingStrategy);
        if (this.mFunnyPicUpdateReceiver != null) {
            IntentFilter intentFilter = new IntentFilter("com.tencent.mobileqq.action.update.emotiom");
            intentFilter.addAction("com.tencent.mobileqq.action.refresh.emotiom");
            intentFilter.addAction("com.tencent.mobileqq.action.upload.emotiom");
            if (AppSetting.k() < 33 || Build.VERSION.SDK_INT < 33) {
                getApplicationContext().registerReceiver(this.mFunnyPicUpdateReceiver, intentFilter);
            } else {
                getApplicationContext().registerReceiver(this.mFunnyPicUpdateReceiver, intentFilter, 4);
            }
        }
        sdkSetEmotion();
        this.emosmStrategy.i();
        this.emosmStrategy.d();
        return true;
    }

    @Override // com.tencent.mobileqq.app.QBaseActivity, p025mqq.app.AppActivity
    protected void doOnDestroy() {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector != null && iPatchRedirector.hasPatch((short) 7)) {
            iPatchRedirector.redirect((short) 7, (Object) this);
            return;
        }
        super.doOnDestroy();
        if (this.mFunnyPicUpdateReceiver != null) {
            getApplicationContext().unregisterReceiver(this.mFunnyPicUpdateReceiver);
            this.mFunnyPicUpdateReceiver = null;
        }
        if (this.emosmStrategy.f231965f) {
            Intent intent = new Intent("com.tencent.mobileqq.action.update.emotiom");
            intent.setPackage(getApplicationContext().getPackageName());
            getApplicationContext().sendBroadcast(intent);
        }
        com.tencent.mobileqq.activity.emogroupstore.s sVar = this.sdkEmotionSettingManager;
        if (sVar != null) {
            sVar.onDestory();
        }
        this.emosmStrategy.j();
    }

    @Override // com.tencent.mobileqq.app.QBaseActivity, p025mqq.app.AppActivity
    protected void doOnNewIntent(Intent intent) {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector != null && iPatchRedirector.hasPatch((short) 4)) {
            iPatchRedirector.redirect((short) 4, (Object) this, (Object) intent);
            return;
        }
        super.doOnNewIntent(intent);
        com.tencent.mobileqq.activity.emogroupstore.s sVar = this.sdkEmotionSettingManager;
        if (sVar != null) {
            sVar.onNewIntent(intent);
        } else {
            setIntent(intent);
            sdkSetEmotion();
        }
    }

    @Override // com.tencent.mobileqq.app.QBaseActivity, p025mqq.app.AppActivity
    protected void doOnPause() {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector != null && iPatchRedirector.hasPatch((short) 6)) {
            iPatchRedirector.redirect((short) 6, (Object) this);
        } else {
            super.doOnPause();
            this.favEmosmView.p();
        }
    }

    @Override // com.tencent.mobileqq.app.QBaseActivity, p025mqq.app.AppActivity
    protected void doOnResume() {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector != null && iPatchRedirector.hasPatch((short) 5)) {
            iPatchRedirector.redirect((short) 5, (Object) this);
        } else {
            super.doOnResume();
            this.favEmosmView.q();
        }
    }

    @Override // com.tencent.mobileqq.app.QBaseActivity, p025mqq.app.AppActivity
    protected void doOnStart() {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 3)) {
            super.doOnStart();
        } else {
            iPatchRedirector.redirect((short) 3, (Object) this);
        }
    }

    @Override // com.tencent.mobileqq.app.QBaseActivity
    protected boolean isWrapContent() {
        IPatchRedirector iPatchRedirector = $redirector_;
        return (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 8)) ? super.isWrapContent() : ((Boolean) iPatchRedirector.redirect((short) 8, (Object) this)).booleanValue();
    }

    @Override // p025mqq.app.AppActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i16, int i17, Intent intent) {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector != null && iPatchRedirector.hasPatch((short) 10)) {
            iPatchRedirector.redirect((short) 10, this, Integer.valueOf(i16), Integer.valueOf(i17), intent);
            return;
        }
        BaseEmosmStrategy baseEmosmStrategy = this.emosmStrategy;
        if (baseEmosmStrategy != null) {
            baseEmosmStrategy.h(i16, i17, intent);
        }
        super.onActivityResult(i16, i17, intent);
    }

    @Override // com.tencent.mobileqq.app.QIphoneTitleBarActivity, com.tencent.mobileqq.app.QBaseActivity
    protected boolean onBackEvent() {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector != null && iPatchRedirector.hasPatch((short) 9)) {
            return ((Boolean) iPatchRedirector.redirect((short) 9, (Object) this)).booleanValue();
        }
        ReportController.j(this.app, "CliOper", "", "", "ep_mall", "0X80057D4", 0, 0, "", "", "", "");
        com.tencent.mobileqq.activity.emogroupstore.s sVar = this.sdkEmotionSettingManager;
        if (sVar != null) {
            sVar.onBackEvent();
        }
        com.tencent.mobileqq.emosm.o oVar = this.favEmosmView;
        if (oVar != null) {
            oVar.o();
        }
        return super.onBackEvent();
    }

    @Override // com.tencent.mobileqq.app.QIphoneTitleBarActivity, com.tencent.mobileqq.app.QBaseActivity, p025mqq.app.AppActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        EventCollector.getInstance().onActivityConfigurationChanged(this, configuration);
    }

    @Override // com.tencent.mobileqq.emosm.o.d
    public void onEditModeChanged(boolean z16) {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 12)) {
            setGuestureInterceptRLEnable(!z16);
        } else {
            iPatchRedirector.redirect((short) 12, (Object) this, z16);
        }
    }

    public void setGuestureInterceptRLEnable(boolean z16) {
        TopGestureLayout topGestureLayout;
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector != null && iPatchRedirector.hasPatch((short) 11)) {
            iPatchRedirector.redirect((short) 11, (Object) this, z16);
            return;
        }
        FlingHandler flingHandler = GestureActivityModule.getFlingHandler(this);
        if (flingHandler == null || !(flingHandler instanceof FlingGestureHandler) || (topGestureLayout = ((FlingGestureHandler) flingHandler).mTopLayout) == null) {
            return;
        }
        topGestureLayout.setInterceptScrollLRFlag(false);
    }
}
