package com.tencent.mobileqq.emoticonview;

import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.tencent.common.app.business.BaseQQAppInterface;
import com.tencent.common.config.AppSetting;
import com.tencent.image.URLDrawable;
import com.tencent.image.URLImageView;
import com.tencent.libra.LoadState;
import com.tencent.libra.request.Option;
import com.tencent.mobileqq.AIODepend.IPanelInteractionListener;
import com.tencent.mobileqq.R;
import com.tencent.mobileqq.activity.FavEmosmManageActivity;
import com.tencent.mobileqq.aio.utils.AIODTReportUtil;
import com.tencent.mobileqq.apollo.utils.api.IApolloUtil;
import com.tencent.mobileqq.app.FunnyPicHelperConstant;
import com.tencent.mobileqq.app.HardCodeUtil;
import com.tencent.mobileqq.app.ThreadManagerV2;
import com.tencent.mobileqq.data.CustomEmotionData;
import com.tencent.mobileqq.data.Emoticon;
import com.tencent.mobileqq.data.EmoticonPackage;
import com.tencent.mobileqq.emosm.CustomEmotionRoamingDBManagerBase;
import com.tencent.mobileqq.emosm.api.IEmoticonManagerService;
import com.tencent.mobileqq.emosm.api.IFavroamingDBManagerService;
import com.tencent.mobileqq.emosm.api.IVipComicMqqManagerService;
import com.tencent.mobileqq.emoticon.EmoticonOperateReport;
import com.tencent.mobileqq.emoticon.StickerFrameLayout;
import com.tencent.mobileqq.emoticon.data.MarketFaceConstants;
import com.tencent.mobileqq.emoticonview.aiavatar.AIAvatarEmoticonInfo;
import com.tencent.mobileqq.emoticonview.api.IEmosmService;
import com.tencent.mobileqq.emoticonview.ipc.QQEmoticonMainPanelApp;
import com.tencent.mobileqq.emoticonview.ipc.proxy.EmoticonManagerServiceProxy;
import com.tencent.mobileqq.hotpic.api.IHotPicApi;
import com.tencent.mobileqq.pad.SplitViewState;
import com.tencent.mobileqq.pic.api.IPicAIOApi;
import com.tencent.mobileqq.qfix.redirect.IPatchRedirector;
import com.tencent.mobileqq.qfix.redirect.PatchRedirectCenter;
import com.tencent.mobileqq.qqaudio.audioplayer.AudioPlayer;
import com.tencent.mobileqq.qroute.QRoute;
import com.tencent.mobileqq.simpleui.SimpleUIUtil;
import com.tencent.mobileqq.statistics.ReportController;
import com.tencent.mobileqq.unitedconfig_android.api.IUnitedConfigManager;
import com.tencent.mobileqq.utils.FileUtils;
import com.tencent.mobileqq.utils.NetworkUtil;
import com.tencent.mobileqq.utils.VasVipUtils;
import com.tencent.mobileqq.utils.ViewUtils;
import com.tencent.mobileqq.vas.webview.util.VasWebviewUtil;
import com.tencent.mobileqq.webview.swift.injector.IReport;
import com.tencent.open.base.ToastUtil;
import com.tencent.qcircle.weseevideo.common.constants.QzoneCameraConst;
import com.tencent.qphone.base.util.BaseApplication;
import com.tencent.qphone.base.util.QLog;
import com.tencent.qqlive.module.videoreport.collect.EventCollector;
import com.tencent.qqnt.emotion.widget.TemplateType;
import com.tencent.qqnt.emotion.widget.UniPopupAction;
import com.tencent.qqnt.emotion.widget.UniPopupHelper;
import com.tencent.qqnt.emotion.widget.UniPopupPresets;
import com.tencent.qqnt.emotion.widget.UniPreviewType;
import com.tencent.util.Pair;
import com.tencent.widget.immersive.ImmersiveUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import p025mqq.app.AppRuntime;
import p025mqq.app.MobileQQ;

/* JADX INFO: loaded from: classes8.dex */
public class QQEmoticonPanelLinearLayoutHelper implements View.OnClickListener, PopupWindow.OnDismissListener, IEmoticonPanelLinearLayoutHelper {
    static IPatchRedirector $redirector_ = null;
    public static final String TAG = "EmotionPanelLinearLayout";
    private static final int VALID_EMO_INDEX = 2;
    private static Rect tmp;
    private int businessType;
    private EmoticonCallback callback;
    Context context;
    private int currentChatPieType;
    private IFavroamingDBManagerService dbManager;
    float density;
    protected boolean enablePasteSticker;
    private boolean hasReportPressMove;
    private boolean haveRemovedWindowContent;
    boolean isDiyEmotion;
    private boolean isPreviewShowPoping;
    boolean isSelfieFaceEmotion;
    boolean isSoundEmotion;
    volatile long lastJumpCameraTime;
    float lastRelativeTouchX;
    float lastRelativeTouchY;
    float lastTouchX;
    float lastTouchY;
    private QQEmoticonMainPanelApp mApp;
    private ImageView mArrowImageView;
    private IEmoticonPanelLinearLayoutHelper.OnClickListener mClickListener;
    private EmoticonPanelLinearLayout mCurrentView;
    private TextView mEmoTitleTv;
    private EmoticonInfo mEmocInfo;
    boolean mHasPerformedLongPress;
    private IPanelInteractionListener mInteractionListener;
    CheckForLongPress mPendingCheckForLongPress;
    private EmoticonInfo mPointInfo;
    View mPointView;
    protected com.tencent.mobileqq.popanim.c mPopOutEmoticonGesture;
    public StickerFrameLayout mPopupEmo;
    private URLImageView mPopupEmoImage;
    private PopupWindow mPopupWindow;
    private ViewGroup mRootView;
    private int mSessionType;
    private RelativeLayout mShowEmoRlyt;
    private ImageView mStickerCancel;
    private ImageView mStickerConfirm;
    private PopupWindow mTipsPopupWindow;
    private FrameLayout mWindowContent;
    private int panelType;
    private AudioPlayer player;
    protected boolean popOutEmoAnimMode;
    private EmoticonReportCallback reportCallback;
    float screenHeight;
    float screenWidth;
    private boolean showDescribeInPreview;
    private boolean showSticker;
    private boolean showing;
    private boolean stickerMode;

    class CheckForLongPress implements Runnable {
        static IPatchRedirector $redirector_;
        int mOriginalWindowAttachCount;
        SparseIntArray mReportSparseArray;

        public CheckForLongPress(MotionEvent motionEvent) {
            IPatchRedirector iPatchRedirector = $redirector_;
            if (iPatchRedirector != null && iPatchRedirector.hasPatch((short) 1)) {
                iPatchRedirector.redirect((short) 1, (Object) this, (Object) QQEmoticonPanelLinearLayoutHelper.this, (Object) motionEvent);
                return;
            }
            SparseIntArray sparseIntArray = new SparseIntArray(10);
            this.mReportSparseArray = sparseIntArray;
            sparseIntArray.put(7, 1);
            this.mReportSparseArray.put(1, 1);
            this.mReportSparseArray.put(2, 1);
            this.mReportSparseArray.put(4, 2);
            this.mReportSparseArray.put(5, 2);
            this.mReportSparseArray.put(11, 3);
            this.mReportSparseArray.put(6, 4);
            this.mReportSparseArray.put(9, 4);
            this.mReportSparseArray.put(10, 5);
        }

        private void reportShowPopupEmoEvent(EmoticonInfo emoticonInfo) {
            int i16;
            if (QQEmoticonPanelLinearLayoutHelper.this.mInteractionListener == null || (i16 = this.mReportSparseArray.get(emoticonInfo.type, -1)) == -1) {
                return;
            }
            ReportController.j(QQEmoticonPanelLinearLayoutHelper.this.mApp.getAppRuntime(), IReport.TAG_898, "", "", "0X800AEEC", "0X800AEEC", i16, 0, "", "", "", "");
        }

        public void rememberWindowAttachCount() {
            IPatchRedirector iPatchRedirector = $redirector_;
            if (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 3)) {
                this.mOriginalWindowAttachCount = QQEmoticonPanelLinearLayoutHelper.this.mCurrentView.getWindowAttachCount();
            } else {
                iPatchRedirector.redirect((short) 3, (Object) this);
            }
        }

        /* JADX WARN: Code duplicated, block: B:48:0x00f8  */
        @Override // java.lang.Runnable
        public void run() {
            View view;
            EmoticonInfo emoticonInfo;
            boolean z16;
            IPatchRedirector iPatchRedirector = $redirector_;
            if (iPatchRedirector != null && iPatchRedirector.hasPatch((short) 2)) {
                iPatchRedirector.redirect((short) 2, (Object) this);
                return;
            }
            if (!QQEmoticonPanelLinearLayoutHelper.this.mCurrentView.isAttachedToWindow()) {
                QLog.w("EmotionPanelLinearLayout", 1, "[CheckForLongPress] not attach View, return.");
                return;
            }
            if (QQEmoticonPanelLinearLayoutHelper.this.mCurrentView.getParent() == null || this.mOriginalWindowAttachCount != QQEmoticonPanelLinearLayoutHelper.this.mCurrentView.getWindowAttachCount() || (view = QQEmoticonPanelLinearLayoutHelper.this.mPointView) == null || (emoticonInfo = (EmoticonInfo) view.getTag()) == null) {
                return;
            }
            if (QQEmoticonPanelLinearLayoutHelper.this.callback != null && QQEmoticonPanelLinearLayoutHelper.this.callback.onLongClick(emoticonInfo)) {
                QQEmoticonPanelLinearLayoutHelper.this.mPointView = null;
                return;
            }
            QQEmoticonPanelLinearLayoutHelper qQEmoticonPanelLinearLayoutHelper = QQEmoticonPanelLinearLayoutHelper.this;
            qQEmoticonPanelLinearLayoutHelper.mHasPerformedLongPress = true;
            qQEmoticonPanelLinearLayoutHelper.mCurrentView.getParent().requestDisallowInterceptTouchEvent(true);
            QQEmoticonPanelLinearLayoutHelper.this.mCurrentView.sendAccessibilityEvent(2);
            QQEmoticonPanelLinearLayoutHelper qQEmoticonPanelLinearLayoutHelper2 = QQEmoticonPanelLinearLayoutHelper.this;
            qQEmoticonPanelLinearLayoutHelper2.handleLongClick(qQEmoticonPanelLinearLayoutHelper2.mPointView, emoticonInfo);
            if (QQEmoticonPanelLinearLayoutHelper.this.needShowPopUpEmo(emoticonInfo)) {
                QQEmoticonPanelLinearLayoutHelper qQEmoticonPanelLinearLayoutHelper3 = QQEmoticonPanelLinearLayoutHelper.this;
                qQEmoticonPanelLinearLayoutHelper3.showPopupEmo(qQEmoticonPanelLinearLayoutHelper3.mPointView, emoticonInfo);
                reportShowPopupEmoEvent(emoticonInfo);
                if (QQEmoticonPanelLinearLayoutHelper.this.mInteractionListener == null) {
                    QQEmoticonPanelLinearLayoutHelper.this.popOutEmoAnimMode = false;
                    return;
                }
                int curType = QQEmoticonPanelLinearLayoutHelper.this.mInteractionListener.getCurType();
                QQEmoticonPanelLinearLayoutHelper qQEmoticonPanelLinearLayoutHelper4 = QQEmoticonPanelLinearLayoutHelper.this;
                int i16 = qQEmoticonPanelLinearLayoutHelper4.panelType;
                EmoticonInfo emoticonInfo2 = QQEmoticonPanelLinearLayoutHelper.this.mEmocInfo;
                SparseArray<String> sparseArray = com.tencent.mobileqq.popanim.util.a.f327905a;
                if (emoticonInfo2 != null) {
                    boolean z17 = curType == 0;
                    boolean z18 = i16 == 0;
                    if (QLog.isColorLevel()) {
                        QLog.d("PopOutEmoticonUtil", 4, "supportPopOutEmoticon isC2C=" + z17 + " emoPanelType=" + i16);
                    }
                    if (z17 && z18) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                } else {
                    z16 = false;
                }
                qQEmoticonPanelLinearLayoutHelper4.popOutEmoAnimMode = z16;
                QQEmoticonPanelLinearLayoutHelper qQEmoticonPanelLinearLayoutHelper5 = QQEmoticonPanelLinearLayoutHelper.this;
                if (qQEmoticonPanelLinearLayoutHelper5.popOutEmoAnimMode) {
                    if (qQEmoticonPanelLinearLayoutHelper5.mPopOutEmoticonGesture == null) {
                        qQEmoticonPanelLinearLayoutHelper5.mPopOutEmoticonGesture = new com.tencent.mobileqq.popanim.c();
                        QQEmoticonPanelLinearLayoutHelper qQEmoticonPanelLinearLayoutHelper6 = QQEmoticonPanelLinearLayoutHelper.this;
                        com.tencent.mobileqq.popanim.c cVar = qQEmoticonPanelLinearLayoutHelper6.mPopOutEmoticonGesture;
                        ViewGroup viewGroup = qQEmoticonPanelLinearLayoutHelper6.mRootView;
                        EmoticonPanelLinearLayout emoticonPanelLinearLayout = QQEmoticonPanelLinearLayoutHelper.this.mCurrentView;
                        QQEmoticonPanelLinearLayoutHelper qQEmoticonPanelLinearLayoutHelper7 = QQEmoticonPanelLinearLayoutHelper.this;
                        cVar.b(viewGroup, emoticonPanelLinearLayout, qQEmoticonPanelLinearLayoutHelper7, qQEmoticonPanelLinearLayoutHelper7.mInteractionListener);
                    }
                    QQEmoticonPanelLinearLayoutHelper.this.mPopOutEmoticonGesture.h(emoticonInfo);
                    QQEmoticonPanelLinearLayoutHelper.this.hasReportPressMove = false;
                    boolean z19 = (emoticonInfo instanceof SystemAndEmojiEmoticonInfo) && ((SystemAndEmojiEmoticonInfo) emoticonInfo).emotionType == 2;
                    com.tencent.mobileqq.popanim.view.a.d(z19 ? "0X800BC21" : "0X800BB9E", emoticonInfo, z19);
                }
            }
        }
    }

    static {
        IPatchRedirector redirector = PatchRedirectCenter.getRedirector(77461);
        $redirector_ = redirector;
        if (redirector == null || !redirector.hasPatch((short) 33)) {
            tmp = new Rect();
        } else {
            redirector.redirect((short) 33);
        }
    }

    public QQEmoticonPanelLinearLayoutHelper(Context context, IPanelInteractionListener iPanelInteractionListener) {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector != null && iPatchRedirector.hasPatch((short) 2)) {
            iPatchRedirector.redirect((short) 2, (Object) this, (Object) context, (Object) iPanelInteractionListener);
            return;
        }
        this.businessType = 0;
        this.isDiyEmotion = false;
        this.isSelfieFaceEmotion = false;
        this.isSoundEmotion = false;
        this.lastTouchX = 0.0f;
        this.lastTouchY = 0.0f;
        this.lastRelativeTouchX = 0.0f;
        this.lastRelativeTouchY = 0.0f;
        this.lastJumpCameraTime = 0L;
        this.showSticker = false;
        this.haveRemovedWindowContent = true;
        this.panelType = -1;
        this.showing = false;
        this.stickerMode = false;
        this.isPreviewShowPoping = false;
        this.showDescribeInPreview = false;
        initHelper(context);
        this.mInteractionListener = iPanelInteractionListener;
        if (iPanelInteractionListener != null) {
            this.currentChatPieType = iPanelInteractionListener.getPanelChatPieType();
            this.mRootView = this.mInteractionListener.getAIORootView();
            this.mSessionType = this.mInteractionListener.getCurType();
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private void addEmoTitleLayout(EmoticonInfo emoticonInfo, float f16) {
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        this.mShowEmoRlyt = new RelativeLayout(getContext());
        this.mPopupEmo.addView(linearLayout);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        layoutParams.weight = 1.0f;
        linearLayout.addView(this.mShowEmoRlyt, layoutParams);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(2, R.id.zm7);
        this.mShowEmoRlyt.addView(this.mPopupEmoImage, layoutParams2);
        fillPopEmoLayout(this.mShowEmoRlyt);
        this.mEmoTitleTv = getEmoTitleTv(emoticonInfo);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams3.addRule(14);
        layoutParams3.addRule(12);
        layoutParams3.bottomMargin = (int) (19.0f * f16);
        int i16 = (int) (f16 * 12.0f);
        layoutParams3.leftMargin = i16;
        layoutParams3.rightMargin = i16;
        this.mShowEmoRlyt.addView(this.mEmoTitleTv, layoutParams3);
        ImageView imageView = new ImageView(getContext());
        this.mArrowImageView = imageView;
        imageView.setImageDrawable(this.mCurrentView.getResources().getDrawable(R.drawable.bjz));
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(ViewUtils.dip2px(18.0f), ViewUtils.dip2px(12.0f));
        layoutParams4.topMargin = -ViewUtils.dip2px(9.5f);
        layoutParams4.gravity = 1;
        linearLayout.addView(this.mArrowImageView, layoutParams4);
    }

    private void addToCustomEmotionForPic(String str) {
        ((IEmosmService) QRoute.api(IEmosmService.class)).addToCustomEmotionForPic(getContext(), str, true, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doDelEmotionHandleVipComic(IVipComicMqqManagerService iVipComicMqqManagerService, Object obj) {
        ThreadManagerV2.post(new Runnable(obj, iVipComicMqqManagerService) { // from class: com.tencent.mobileqq.emoticonview.QQEmoticonPanelLinearLayoutHelper.11
            static IPatchRedirector $redirector_;
            final /* synthetic */ Object val$obj;
            final /* synthetic */ IVipComicMqqManagerService val$vipComicMqqManager;

            {
                this.val$obj = obj;
                this.val$vipComicMqqManager = iVipComicMqqManagerService;
                IPatchRedirector iPatchRedirector = $redirector_;
                if (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 1)) {
                    return;
                }
                iPatchRedirector.redirect((short) 1, this, QQEmoticonPanelLinearLayoutHelper.this, obj, iVipComicMqqManagerService);
            }

            @Override // java.lang.Runnable
            public void run() {
                IPatchRedirector iPatchRedirector = $redirector_;
                if (iPatchRedirector != null && iPatchRedirector.hasPatch((short) 2)) {
                    iPatchRedirector.redirect((short) 2, (Object) this);
                    return;
                }
                ArrayList<CustomEmotionData> arrayList = new ArrayList();
                if (QLog.isColorLevel()) {
                    QLog.i("EmotionPanelLinearLayout", 2, "doDelEmotionHandleVipComic Call getEmoticonDataList-2 from doDelete.");
                }
                if (QQEmoticonPanelLinearLayoutHelper.this.getDBManager() == null) {
                    return;
                }
                List<T> emoticonDataList = QQEmoticonPanelLinearLayoutHelper.this.getDBManager().getEmoticonDataList();
                if (emoticonDataList != 0 && emoticonDataList.size() > 0) {
                    for (T t16 : emoticonDataList) {
                        if (t16 != null) {
                            Object obj2 = this.val$obj;
                            if (obj2 instanceof PicEmoticonInfo) {
                                Emoticon emoticon = ((PicEmoticonInfo) obj2).emoticon;
                                if (!TextUtils.isEmpty(t16.eId) && emoticon != null && t16.eId.equals(emoticon.eId)) {
                                    arrayList.add(t16);
                                }
                            } else if (obj2 instanceof FavoriteEmoticonInfo) {
                                String str = ((FavoriteEmoticonInfo) obj2).path;
                                if (!TextUtils.isEmpty(t16.emoPath) && t16.emoPath.equals(str)) {
                                    arrayList.add(t16);
                                }
                                if (TextUtils.isEmpty(t16.emoPath) && "init".equals(t16.RomaingType)) {
                                    QLog.e("EmotionPanelLinearLayout", 2, "doDelEmotionHandleVipComic delete failed, path is null, state is init. data: " + t16);
                                }
                            }
                        }
                    }
                }
                if (arrayList.size() <= 0) {
                    QLog.e("EmotionPanelLinearLayout", 1, "doDelEmotionHandleVipComic delete failed, not find original emotion data");
                    return;
                }
                ArrayList arrayList2 = new ArrayList();
                for (CustomEmotionData customEmotionData : arrayList) {
                    if (TextUtils.isEmpty(customEmotionData.resid)) {
                        if (QLog.isColorLevel()) {
                            QLog.d("EmotionPanelLinearLayout", 2, "doDelEmotionHandleVipComic delete from local, Roma Type: " + customEmotionData.RomaingType);
                        }
                        QQEmoticonPanelLinearLayoutHelper.this.getDBManager().deleteCustomEmotion(customEmotionData);
                        if (!TextUtils.isEmpty(customEmotionData.md5)) {
                            arrayList2.add(customEmotionData.md5);
                        }
                    } else {
                        customEmotionData.RomaingType = "needDel";
                        QQEmoticonPanelLinearLayoutHelper.this.getDBManager().updateCustomEmotion(customEmotionData);
                        if (!TextUtils.isEmpty(customEmotionData.md5)) {
                            arrayList2.add(customEmotionData.md5);
                        }
                    }
                }
                if (arrayList2.size() > 0) {
                    this.val$vipComicMqqManager.delComicEmoticonList(arrayList2);
                }
            }
        }, 5, null, false);
    }

    private void fillPopEmoLayout(RelativeLayout relativeLayout) {
        ImageView imageView = new ImageView(getContext());
        this.mStickerCancel = imageView;
        imageView.setId(R.id.mih);
        float f16 = this.density;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int) (f16 * 20.0f), (int) (f16 * 20.0f));
        layoutParams.addRule(11);
        layoutParams.addRule(10);
        relativeLayout.addView(this.mStickerCancel, layoutParams);
        this.mStickerCancel.setImageDrawable(this.mCurrentView.getResources().getDrawable(R.drawable.fon));
        this.mStickerCancel.setVisibility(4);
        ImageView imageView2 = new ImageView(getContext());
        this.mStickerConfirm = imageView2;
        imageView2.setId(R.id.mii);
        float f17 = this.density;
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams((int) (f17 * 20.0f), (int) (f17 * 20.0f));
        layoutParams2.addRule(11);
        layoutParams2.addRule(12);
        relativeLayout.addView(this.mStickerConfirm, layoutParams2);
        this.mStickerConfirm.setVisibility(4);
        this.mStickerConfirm.setImageDrawable(this.mCurrentView.getResources().getDrawable(R.drawable.bvz));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getChildViewIndex(View view) {
        int childCount = this.mCurrentView.getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            if (this.mCurrentView.getChildAt(i16) == view) {
                return i16;
            }
        }
        return -1;
    }

    private Pair<String, String> getEmojiInfo(EmoticonInfo emoticonInfo) {
        String str;
        String str2;
        Emoticon emoticon;
        if (!(emoticonInfo instanceof PicEmoticonInfo) || (emoticon = ((PicEmoticonInfo) emoticonInfo).getEmoticon()) == null) {
            str = "";
            str2 = "";
        } else {
            str = emoticon.eId;
            str2 = emoticon.epId;
        }
        return new Pair<>(str, str2);
    }

    private String getEmojiMd5(EmoticonInfo emoticonInfo) {
        return emoticonInfo instanceof FavoriteEmoticonInfo ? ((FavoriteEmoticonInfo) emoticonInfo).emojiMd5 : "";
    }

    private int getEmoticonReportType(EmoticonInfo emoticonInfo) {
        switch (emoticonInfo.type) {
            case 1:
            case 2:
            case 7:
                return 1;
            case 3:
            case 8:
            default:
                return 7;
            case 4:
            case 5:
                return 5;
            case 6:
                if (this.isDiyEmotion) {
                    return 3;
                }
                return this.isSoundEmotion ? 6 : -1;
            case 9:
                return 4;
            case 10:
                return 2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleLongClick(View view, EmoticonInfo emoticonInfo) {
        if (view == null || emoticonInfo == null) {
            QLog.e("EmotionPanelLinearLayout", 4, "handleLongClick pointView or info is null.");
            return;
        }
        if (this.panelType == 6 && (emoticonInfo instanceof HotPicSearchEmoticonInfo) && this.mApp.getQQAppInterface() != null && !isUniPopSwitchOn()) {
            reportHotPicSearchAddFav((HotPicSearchEmoticonInfo) emoticonInfo, false);
            showAddCustomFacePop(view, emoticonInfo);
        }
        if (this.panelType == 5 && (emoticonInfo instanceof CameraEmoticonInfo) && this.mApp.getQQAppInterface() != null) {
            showAddCustomFacePop(view, emoticonInfo);
            ReportController.j(null, IReport.TAG_898, "", "", "0X800C3C1", "0X800C3C1", 0, 0, "", "", "", "");
        }
    }

    private boolean isInvokeSticker(float f16, float f17, float f18, float f19) {
        float f26 = f16 - f18;
        float f27 = f17 - f19;
        return Math.sqrt((double) ((f26 * f26) + (f27 * f27))) > 50.0d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$showPopupEmo$2(LoadState loadState, Option option) {
        if (loadState.isFinishSuccess()) {
            if (option.getAnimatable() instanceof uo1.b) {
                ((uo1.b) option.getAnimatable()).start();
            }
        } else if (loadState == LoadState.STATE_DOWNLOAD_FAILED || loadState == LoadState.STATE_DECODE_FAILED) {
            QLog.e("EmotionPanelLinearLayout", 1, "loadImage  state:" + loadState + ", listenerOption:" + option);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$showUniPopupEmo$0(LoadState loadState, Option option) {
        if (loadState.isFinishSuccess()) {
            if (option.getAnimatable() instanceof uo1.b) {
                ((uo1.b) option.getAnimatable()).start();
            }
        } else if (loadState == LoadState.STATE_DOWNLOAD_FAILED || loadState == LoadState.STATE_DECODE_FAILED) {
            QLog.e("EmotionPanelLinearLayout", 1, "showUniPopupEmo loadImage  state:" + loadState + ", listenerOption:" + option);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$showUniPopupEmo$1(LoadState loadState, Option option) {
        if (loadState.isFinishSuccess()) {
            if (option.getAnimatable() instanceof uo1.b) {
                ((uo1.b) option.getAnimatable()).start();
            }
        } else if (loadState == LoadState.STATE_DOWNLOAD_FAILED || loadState == LoadState.STATE_DECODE_FAILED) {
            QLog.e("EmotionPanelLinearLayout", 1, "showUniPopupEmo loadImage  state:" + loadState + ", listenerOption:" + option);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean needShowPopUpEmo(EmoticonInfo emoticonInfo) {
        int i16;
        if ("delete".equals(emoticonInfo.action) || "setting".equals(emoticonInfo.action) || "add".equals(emoticonInfo.action) || EmoticonInfo.CAMERA_JUMP_ACTION.equals(emoticonInfo.action) || EmoticonInfo.CAMERA_EDIT_ACTION.equals(emoticonInfo.action) || EmoticonInfo.AI_EDIT_ACTION.equals(emoticonInfo.action) || EmoticonInfo.MORE_ENTRY_ACTION.equals(emoticonInfo.action) || (i16 = this.panelType) == 5) {
            return false;
        }
        if (i16 == 6) {
            return isUniPopSwitchOn();
        }
        if (!(emoticonInfo instanceof CameraEmoticonInfo)) {
            return true;
        }
        CameraEmoticonInfo cameraEmoticonInfo = (CameraEmoticonInfo) emoticonInfo;
        return (cameraEmoticonInfo.roamingType.equals("failed") || cameraEmoticonInfo.roamingType.equals("needUpload") || cameraEmoticonInfo.roamingType.equals("needDel")) ? false : true;
    }

    private void onFavEditClick() {
        this.context.startActivity(new Intent(this.context, (Class<?>) FavEmosmManageActivity.class));
        ReportController.j(this.mApp.getQQAppInterface(), "CliOper", "", "", "ep_mall", "0X800579E", 0, 0, "", "", "", "");
        ReportController.j(this.mApp.getQQAppInterface(), IReport.TAG_898, "", "", "0X800B8B8", "0X800B8B8", 0, 0, "", "", "", "");
        reportQQClick("em_bas_aio_bottom_emoji_added");
    }

    private void onFunnyPicClick(View view) {
        int i16 = 0;
        if (AppSetting.f106212j.equals("7.3.5")) {
            SharedPreferences.Editor editorEdit = this.context.getSharedPreferences(FunnyPicHelperConstant.SP_FUNNY_PIC_INFO, 0).edit();
            editorEdit.putBoolean("group_emo_red_show_sp_key_" + this.mApp.getCurrentAccountUin(), false);
            editorEdit.apply();
            View viewFindViewById = view.findViewById(R.id.f180764c32);
            if (viewFindViewById != null && viewFindViewById.getVisibility() == 0) {
                viewFindViewById.setVisibility(8);
                i16 = 1;
            }
        }
        ((IEmosmService) QRoute.api(IEmosmService.class)).startEmoticonGroupStoreFragment(this.context);
        ReportController.j(this.mApp.getQQAppInterface(), IReport.TAG_898, "", "", "0x800a56f", "0x800a56f", 0, 0, "", "", "", "");
        VasWebviewUtil.reportCommercialDrainage("", "QLbq", "ClickQLin", "0", 1, 0, i16, "", "", "", "", "", "", "", 0, 0, 0, 0);
        reportQQClick("em_bas_aio_bottom_emoji_group_chat_emojis");
    }

    private void reportHotPicSearchAddFav(HotPicSearchEmoticonInfo hotPicSearchEmoticonInfo, boolean z16) {
        String str;
        int i16;
        String str2;
        int i17 = hotPicSearchEmoticonInfo.mPageType;
        if (i17 == 1) {
            String str3 = z16 ? "0X800B535" : "0X800B534";
            if (TextUtils.isEmpty(hotPicSearchEmoticonInfo.mSearchWord)) {
                str2 = str3;
                i16 = 1;
            } else {
                str2 = str3;
                i16 = 2;
            }
        } else {
            if (i17 == 2) {
                str = z16 ? "0X800B537" : "0X800B536";
            } else {
                str = "";
            }
            i16 = 0;
            str2 = str;
        }
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        ReportController.j(null, IReport.TAG_898, "", "", str2, str2, i16, 0, "", "", "", "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void reportLongPressEmoji(UniPopupAction uniPopupAction, View view) {
        int childViewIndex = getChildViewIndex(view);
        if (childViewIndex < 2) {
            if (QLog.isColorLevel()) {
                QLog.i(EmotionReportDtImpl.LOG_TAG, 2, "reportLongPressEmoji, input params error, emotionOrder:" + childViewIndex);
                return;
            }
            return;
        }
        String emojiMd5 = getEmojiMd5(this.mPointInfo);
        Pair<String, String> emojiInfo = getEmojiInfo(this.mPointInfo);
        String str = emojiInfo.first;
        String str2 = emojiInfo.second;
        Object[] objArr = new Object[8];
        objArr[0] = "reportLongPressEmoji emotionOrder:";
        objArr[1] = Integer.valueOf(childViewIndex);
        objArr[2] = " emojiMd5:";
        objArr[3] = emojiMd5 == null ? "" : emojiMd5;
        objArr[4] = " emojiId:";
        objArr[5] = str == null ? "" : str;
        objArr[6] = " emojiPackageId:";
        objArr[7] = str2 != null ? str2 : "";
        QLog.d("EmotionPanelLinearLayout", 4, objArr);
        HashMap map = new HashMap();
        map.put("function_name", Integer.valueOf(uniPopupAction.getValue()));
        map.put(EmotionReportDtImpl.ORDER_IN_FAVORITES_STICKERS, String.valueOf(childViewIndex - 2));
        if (!TextUtils.isEmpty(emojiMd5)) {
            map.put(QzoneCameraConst.Tag.ARG_PARAM_STICKER_ID, emojiMd5);
        }
        if (!TextUtils.isEmpty(str)) {
            map.put("emojiId", str);
        }
        if (!TextUtils.isEmpty(str2)) {
            map.put("emojiPackageId", str2);
        }
        AIODTReportUtil.n("em_bas_long_press_emoji", map);
    }

    private void reportQQClick(String str) {
        HashMap map = new HashMap();
        map.put(EmotionReportDtImpl.CURRENT_TAB, HardCodeUtil.qqStr(R.string.m7j));
        AIODTReportUtil.n(str, map);
    }

    private static void showToast(Context context, String str) {
        Toast.makeText(context, str, 0).show();
    }

    private void updateArrowLayout(View view, float f16, int i16, int i17, ViewGroup.MarginLayoutParams marginLayoutParams) {
        if (this.mArrowImageView != null) {
            Rect rect = tmp;
            marginLayoutParams.topMargin = (rect.top - i17) - ((int) (f16 * 30.0f));
            int width = (int) (((int) (rect.left + (view.getWidth() / 2.0f))) - (marginLayoutParams.leftMargin + (i16 / 2.0f)));
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.mArrowImageView.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.leftMargin = width;
                this.mArrowImageView.setLayoutParams(layoutParams);
            }
        }
    }

    private void updatePointViewAlpha(float f16) {
        if (this.panelType != 6 || this.mPointView == null || isUniPopSwitchOn()) {
            return;
        }
        this.mPointView.setAlpha(f16);
    }

    private void updatePopupEmoLayout(int i16, ViewGroup.MarginLayoutParams marginLayoutParams) {
        Rect rect = tmp;
        int iWidth = rect.left - ((i16 - rect.width()) / 2);
        marginLayoutParams.leftMargin = iWidth;
        float f16 = iWidth + i16;
        float f17 = this.screenWidth;
        if (f16 >= f17) {
            marginLayoutParams.leftMargin = ((int) f17) - i16;
        } else if (iWidth <= 0) {
            marginLayoutParams.leftMargin = 0;
        }
    }

    @Override // com.tencent.mobileqq.emoticonview.IEmoticonPanelLinearLayoutHelper
    public void attachCurrentView(EmoticonPanelLinearLayout emoticonPanelLinearLayout) {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector != null && iPatchRedirector.hasPatch((short) 13)) {
            iPatchRedirector.redirect((short) 13, (Object) this, (Object) emoticonPanelLinearLayout);
            return;
        }
        this.mCurrentView = emoticonPanelLinearLayout;
        emoticonPanelLinearLayout.setClickable(true);
        emoticonPanelLinearLayout.setLongClickable(true);
        emoticonPanelLinearLayout.setOrientation(0);
    }

    public void checkAndAddToCustomEmotionForPic(EmoticonInfo emoticonInfo) {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector != null && iPatchRedirector.hasPatch((short) 23)) {
            iPatchRedirector.redirect((short) 23, (Object) this, (Object) emoticonInfo);
            return;
        }
        if (emoticonInfo == null) {
            return;
        }
        if (!NetworkUtil.isNetworkAvailable()) {
            showNetworkAlert();
            return;
        }
        if (emoticonInfo instanceof HotPicSearchEmoticonInfo) {
            HotPicSearchEmoticonInfo hotPicSearchEmoticonInfo = (HotPicSearchEmoticonInfo) emoticonInfo;
            if (hotPicSearchEmoticonInfo.mSearchItem != null) {
                File diskFile = ((IHotPicApi) QRoute.api(IHotPicApi.class)).getDiskFile(hotPicSearchEmoticonInfo.mSearchItem.originalUrl);
                if (diskFile == null || !FileUtils.fileExistsAndNotEmpty(diskFile.getAbsolutePath())) {
                    addToCustomEmotionForPic(hotPicSearchEmoticonInfo.mSearchItem.url);
                } else {
                    addToCustomEmotionForPic(hotPicSearchEmoticonInfo.mSearchItem.originalUrl);
                }
                reportHotPicSearchAddFav(hotPicSearchEmoticonInfo, true);
            }
        }
        if (emoticonInfo instanceof CameraEmoticonInfo) {
            CameraEmoticonInfo cameraEmoticonInfo = (CameraEmoticonInfo) emoticonInfo;
            if (cameraEmoticonInfo.url != null) {
                ((IEmosmService) QRoute.api(IEmosmService.class)).addToDiyEmotionForPic(this.context, cameraEmoticonInfo.url);
                ReportController.j(null, IReport.TAG_898, "", "", "0X800C3C2", "0X800C3C2", 0, 0, "", "", "", "");
            }
        }
        if (emoticonInfo instanceof PicEmoticonInfo) {
            PicEmoticonInfo picEmoticonInfo = (PicEmoticonInfo) emoticonInfo;
            if (picEmoticonInfo.getBigImagePath() != null) {
                ((IEmosmService) QRoute.api(IEmosmService.class)).addToCustomEmotionForPic(getContext(), picEmoticonInfo.getBigImagePath(), false, 0);
            }
        }
    }

    public void closeUniPopUpPreviewIfNeed() {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector != null && iPatchRedirector.hasPatch((short) 19)) {
            iPatchRedirector.redirect((short) 19, (Object) this);
            return;
        }
        if (isUniPopSwitchOn()) {
            stopSoundEmotionIfNeed();
            UniPopupHelper uniPopupHelper = UniPopupHelper.f444236a;
            if (uniPopupHelper.j()) {
                QLog.i("EmotionPanelLinearLayout", 1, "closeUniPopUpPreviewIfNeed");
                uniPopupHelper.f();
            }
        }
    }

    View findPointChild(float f16, float f17) {
        for (int childCount = this.mCurrentView.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = this.mCurrentView.getChildAt(childCount);
            float scrollX = (this.mCurrentView.getScrollX() + f16) - childAt.getLeft();
            float scrollY = (this.mCurrentView.getScrollY() + f17) - childAt.getTop();
            if (scrollX >= 0.0f && scrollX <= childAt.getWidth() && scrollY >= 0.0f && scrollY < childAt.getHeight()) {
                return childAt;
            }
        }
        return null;
    }

    boolean getChildRect(View view, Rect rect) {
        if (view == null) {
            return false;
        }
        view.getDrawingRect(rect);
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        rect.offset(view.getLeft() - viewGroup.getScrollX(), view.getTop() - viewGroup.getScrollY());
        return true;
    }

    @Override // com.tencent.mobileqq.emoticonview.IEmoticonPanelLinearLayoutHelper
    public Context getContext() {
        IPatchRedirector iPatchRedirector = $redirector_;
        return (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 11)) ? this.context : (Context) iPatchRedirector.redirect((short) 11, (Object) this);
    }

    public int getCurrentPointViewIndex() {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector != null && iPatchRedirector.hasPatch((short) 32)) {
            return ((Integer) iPatchRedirector.redirect((short) 32, (Object) this)).intValue();
        }
        View view = this.mPointView;
        if (view != null) {
            return getChildViewIndex(view);
        }
        return -1;
    }

    public CustomEmotionRoamingDBManagerBase<CustomEmotionData> getDBManager() {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector != null && iPatchRedirector.hasPatch((short) 1)) {
            return (CustomEmotionRoamingDBManagerBase) iPatchRedirector.redirect((short) 1, (Object) this);
        }
        if (this.dbManager == null) {
            AppRuntime appRuntimePeekAppRuntime = MobileQQ.sMobileQQ.peekAppRuntime();
            if (!(appRuntimePeekAppRuntime instanceof BaseQQAppInterface)) {
                return null;
            }
            this.dbManager = (IFavroamingDBManagerService) ((BaseQQAppInterface) appRuntimePeekAppRuntime).getRuntimeService(IFavroamingDBManagerService.class);
        }
        return (CustomEmotionRoamingDBManagerBase) this.dbManager;
    }

    protected TextView getEmoTitleTv(EmoticonInfo emoticonInfo) {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector != null && iPatchRedirector.hasPatch((short) 28)) {
            return (TextView) iPatchRedirector.redirect((short) 28, (Object) this, (Object) emoticonInfo);
        }
        TextView textView = new TextView(getContext());
        textView.setText(EmoticonUtils.getSystemAndEmojiEmoticonName(emoticonInfo));
        textView.setId(R.id.zm7);
        textView.setTextColor(getContext().getResources().getColorStateList(R.color.qui_common_text_primary));
        textView.setGravity(17);
        textView.setSingleLine();
        textView.setLines(1);
        textView.setTextSize(SimpleUIUtil.isNowElderMode() ? 18.0f : 12.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        return textView;
    }

    public int getNavigateWidth() {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector != null && iPatchRedirector.hasPatch((short) 24)) {
            return ((Integer) iPatchRedirector.redirect((short) 24, (Object) this)).intValue();
        }
        EmoticonPanelLinearLayout emoticonPanelLinearLayout = this.mCurrentView;
        if (emoticonPanelLinearLayout == null) {
            return 0;
        }
        return (int) (this.screenWidth - emoticonPanelLinearLayout.getWidth());
    }

    public void hidePopupWindow() {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector != null && iPatchRedirector.hasPatch((short) 27)) {
            iPatchRedirector.redirect((short) 27, (Object) this);
            return;
        }
        closeUniPopUpPreviewIfNeed();
        if (this.mRootView != null && !this.isDiyEmotion && this.stickerMode && ((IEmosmService) QRoute.api(IEmosmService.class)).getEmojiStickerSwitch(this.mSessionType)) {
            if (this.isPreviewShowPoping) {
                return;
            }
            this.mRootView.post(new Runnable() { // from class: com.tencent.mobileqq.emoticonview.QQEmoticonPanelLinearLayoutHelper.12
                static IPatchRedirector $redirector_;

                {
                    IPatchRedirector iPatchRedirector2 = $redirector_;
                    if (iPatchRedirector2 == null || !iPatchRedirector2.hasPatch((short) 1)) {
                        return;
                    }
                    iPatchRedirector2.redirect((short) 1, (Object) this, (Object) QQEmoticonPanelLinearLayoutHelper.this);
                }

                @Override // java.lang.Runnable
                public void run() {
                    IPatchRedirector iPatchRedirector2 = $redirector_;
                    if (iPatchRedirector2 == null || !iPatchRedirector2.hasPatch((short) 2)) {
                        QQEmoticonPanelLinearLayoutHelper.this.mRootView.removeView(QQEmoticonPanelLinearLayoutHelper.this.mPopupEmo);
                    } else {
                        iPatchRedirector2.redirect((short) 2, (Object) this);
                    }
                }
            });
            ((IEmosmService) QRoute.api(IEmosmService.class)).setEmojiStickerMode(false);
            return;
        }
        if (this.mPopupEmo == null || !this.showing || this.mWindowContent == null || this.haveRemovedWindowContent) {
            return;
        }
        this.haveRemovedWindowContent = true;
        PopupWindow popupWindow = this.mPopupWindow;
        if (popupWindow != null) {
            popupWindow.dismiss();
            this.mPopupWindow = null;
        }
        AudioPlayer audioPlayer = this.player;
        if (audioPlayer != null) {
            audioPlayer.stop();
        }
        EmoticonCallback emoticonCallback = this.callback;
        if (emoticonCallback != null) {
            emoticonCallback.onHidePopup(this.mPointInfo);
        }
        this.showing = false;
    }

    @Override // com.tencent.mobileqq.emoticonview.IEmoticonPanelLinearLayoutHelper
    public void initHelper(Context context) {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector != null && iPatchRedirector.hasPatch((short) 5)) {
            iPatchRedirector.redirect((short) 5, (Object) this, (Object) context);
            return;
        }
        this.context = context;
        this.density = context.getResources().getDisplayMetrics().density;
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        this.screenHeight = displayMetrics.heightPixels;
        this.screenWidth = displayMetrics.widthPixels;
        this.mApp = new QQEmoticonMainPanelApp();
        this.enablePasteSticker = true;
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            if (activity.getIntent() != null) {
                this.enablePasteSticker = !activity.getIntent().getBooleanExtra("KEY_OPEN_MINI_CHAT", false);
            }
        }
    }

    public boolean isSplitViewModeAndLand(Context context) {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 25)) {
            return context != null && AppSetting.r(context) && context.getResources().getConfiguration().orientation == 2;
        }
        return ((Boolean) iPatchRedirector.redirect((short) 25, (Object) this, (Object) context)).booleanValue();
    }

    public boolean isUniPopSwitchOn() {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector != null && iPatchRedirector.hasPatch((short) 18)) {
            return ((Boolean) iPatchRedirector.redirect((short) 18, (Object) this)).booleanValue();
        }
        com.tencent.util.AppSetting.getBranchName();
        return ((IUnitedConfigManager) QRoute.api(IUnitedConfigManager.class)).isSwitchOn("106496", false);
    }

    @Override // com.tencent.mobileqq.emoticonview.IEmoticonPanelLinearLayoutHelper
    public void onAttachedToWindow() {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 9)) {
            return;
        }
        iPatchRedirector.redirect((short) 9, (Object) this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        EventCollector.getInstance().onViewClickedBefore(view);
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector != null && iPatchRedirector.hasPatch((short) 31)) {
            iPatchRedirector.redirect((short) 31, (Object) this, (Object) view);
        } else if (view.getId() == R.id.f179345i0) {
            if (QLog.isColorLevel()) {
                QLog.d("EmotionPanelLinearLayout", 4, " add_to_custom_face ");
            }
            PopupWindow popupWindow = this.mTipsPopupWindow;
            if (popupWindow != null && popupWindow.isShowing()) {
                checkAndAddToCustomEmotionForPic((EmoticonInfo) view.getTag());
                this.mTipsPopupWindow.dismiss();
            }
        }
        EventCollector.getInstance().onViewClicked(view);
    }

    @Override // com.tencent.mobileqq.emoticonview.IEmoticonPanelLinearLayoutHelper
    public void onDetachedFromWindow() {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector != null && iPatchRedirector.hasPatch((short) 10)) {
            iPatchRedirector.redirect((short) 10, (Object) this);
            return;
        }
        closeUniPopUpPreviewIfNeed();
        PopupWindow popupWindow = this.mTipsPopupWindow;
        if (popupWindow == null || !popupWindow.isShowing()) {
            return;
        }
        this.mTipsPopupWindow.dismiss();
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 29)) {
            this.mTipsPopupWindow = null;
        } else {
            iPatchRedirector.redirect((short) 29, (Object) this);
        }
    }

    @Override // com.tencent.mobileqq.emoticonview.IEmoticonPanelLinearLayoutHelper
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 12)) {
            return true;
        }
        return ((Boolean) iPatchRedirector.redirect((short) 12, (Object) this, (Object) motionEvent)).booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:63:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:71:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:86:0x0137  */
    /* JADX WARN: Code duplicated, block: B:88:0x013b  */
    @Override // com.tencent.mobileqq.emoticonview.IEmoticonPanelLinearLayoutHelper
    public boolean onTouchEvent(MotionEvent motionEvent) {
        CheckForLongPress checkForLongPress;
        View view;
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector != null && iPatchRedirector.hasPatch((short) 15)) {
            return ((Boolean) iPatchRedirector.redirect((short) 15, (Object) this, (Object) motionEvent)).booleanValue();
        }
        int action = motionEvent.getAction();
        boolean z16 = false;
        if (action == 0) {
            this.lastTouchX = motionEvent.getRawX();
            this.lastTouchY = motionEvent.getRawY();
            this.lastRelativeTouchX = motionEvent.getX();
            this.lastRelativeTouchY = motionEvent.getY();
            this.mHasPerformedLongPress = false;
            View viewFindPointChild = findPointChild(motionEvent.getX(), motionEvent.getY());
            this.mPointView = viewFindPointChild;
            if (viewFindPointChild != null) {
                updatePointViewAlpha(0.2f);
                if (this.mPendingCheckForLongPress == null) {
                    this.mPendingCheckForLongPress = new CheckForLongPress(motionEvent);
                }
                this.mPendingCheckForLongPress.rememberWindowAttachCount();
                this.mCurrentView.postDelayed(this.mPendingCheckForLongPress, ViewConfiguration.getLongPressTimeout());
            }
        } else if (action == 1) {
            if (!this.mHasPerformedLongPress && (checkForLongPress = this.mPendingCheckForLongPress) != null) {
                this.mCurrentView.removeCallbacks(checkForLongPress);
            }
            updatePointViewAlpha(1.0f);
            View view2 = this.mPointView;
            this.mPointView = null;
            if (view2 != null && !this.mHasPerformedLongPress) {
                performClick(view2);
                view2.callOnClick();
            }
            if (!this.showSticker && !isUniPopSwitchOn()) {
                hidePopupWindow();
            }
            com.tencent.mobileqq.popanim.c cVar = this.mPopOutEmoticonGesture;
            if (cVar != null && cVar.c()) {
                this.mPopOutEmoticonGesture.f(motionEvent);
            } else if (this.mRootView != null && !this.isDiyEmotion && this.enablePasteSticker && ((IEmosmService) QRoute.api(IEmosmService.class)).getEmojiStickerSwitch(this.mSessionType) && !this.isPreviewShowPoping) {
                this.mRootView.onTouchEvent(motionEvent);
            }
            if (!UniPopupHelper.f444236a.h()) {
                closeUniPopUpPreviewIfNeed();
            }
        } else if (action != 2) {
            if (action == 3) {
                this.mCurrentView.setPressed(false);
                CheckForLongPress checkForLongPress2 = this.mPendingCheckForLongPress;
                if (checkForLongPress2 != null) {
                    this.mCurrentView.removeCallbacks(checkForLongPress2);
                }
                if (!this.showSticker && !isUniPopSwitchOn()) {
                    hidePopupWindow();
                }
                updatePointViewAlpha(1.0f);
                this.mPointView = null;
                com.tencent.mobileqq.popanim.c cVar2 = this.mPopOutEmoticonGesture;
                if (cVar2 != null && cVar2.c()) {
                    this.mPopOutEmoticonGesture.f(motionEvent);
                }
            }
        } else if (this.mHasPerformedLongPress) {
            float rawX = motionEvent.getRawX();
            float rawY = motionEvent.getRawY();
            boolean z17 = this.mPopupEmo != null;
            boolean zIsInvokeSticker = isInvokeSticker(this.lastTouchX, this.lastTouchY, rawX, rawY);
            com.tencent.mobileqq.popanim.c cVar3 = this.mPopOutEmoticonGesture;
            boolean z18 = cVar3 != null && cVar3.c();
            if (this.popOutEmoAnimMode) {
                if (z18 && z17 && zIsInvokeSticker) {
                    if (this.mPointView == null) {
                        this.mPointView = findPointChild(this.lastRelativeTouchX, this.lastRelativeTouchY);
                    }
                    this.mPopOutEmoticonGesture.f(motionEvent);
                    if (!this.hasReportPressMove) {
                        this.hasReportPressMove = true;
                        EmoticonInfo emoticonInfo = this.mEmocInfo;
                        SparseArray<String> sparseArray = com.tencent.mobileqq.popanim.util.a.f327905a;
                        if (emoticonInfo != null && (emoticonInfo instanceof SystemAndEmojiEmoticonInfo) && ((SystemAndEmojiEmoticonInfo) emoticonInfo).emotionType == 2) {
                            z16 = true;
                        }
                        com.tencent.mobileqq.popanim.view.a.d(z16 ? "0X800BC22" : "0X800BB9F", emoticonInfo, z16);
                    }
                }
            } else if ((this.showSticker && this.mWindowContent != null) || !((IEmosmService) QRoute.api(IEmosmService.class)).getEmojiStickerSwitch(this.mSessionType)) {
                if (!this.mHasPerformedLongPress && (!getChildRect(this.mPointView, tmp) || !tmp.contains((int) motionEvent.getX(), (int) motionEvent.getY()))) {
                    if (this.mPointView != null) {
                        updatePointViewAlpha(1.0f);
                    }
                    View viewFindPointChild2 = findPointChild(motionEvent.getX(), motionEvent.getY());
                    this.mPointView = viewFindPointChild2;
                    if (viewFindPointChild2 == null || viewFindPointChild2.getTag() == null) {
                        hidePopupWindow();
                    } else {
                        EmoticonInfo emoticonInfo2 = (EmoticonInfo) this.mPointView.getTag();
                        if (needShowPopUpEmo(emoticonInfo2)) {
                            showPopupEmo(this.mPointView, emoticonInfo2);
                        }
                    }
                } else if (!this.mHasPerformedLongPress && (view = this.mPointView) != null && (!getChildRect(view, tmp) || !tmp.contains((int) motionEvent.getX(), (int) motionEvent.getY()))) {
                    this.mPointView = null;
                }
            }
        } else if (this.showSticker) {
            if (!this.mHasPerformedLongPress) {
                if (!this.mHasPerformedLongPress) {
                    this.mPointView = null;
                }
            } else if (!this.mHasPerformedLongPress) {
                this.mPointView = null;
            }
        } else if (!this.mHasPerformedLongPress) {
            if (!this.mHasPerformedLongPress) {
                this.mPointView = null;
            }
        } else if (!this.mHasPerformedLongPress) {
            this.mPointView = null;
        }
        return true;
    }

    void performClick(View view) {
        if (view.getAlpha() != 1.0f) {
            return;
        }
        Object tag = view.getTag();
        EmoticonInfo emoticonInfo = (tag == null || !(tag instanceof EmoticonInfo)) ? null : (EmoticonInfo) tag;
        if (emoticonInfo == null) {
            QLog.e("EmotionPanelLinearLayout", 1, "performclick info = null");
            return;
        }
        IEmoticonPanelLinearLayoutHelper.OnClickListener onClickListener = this.mClickListener;
        if (onClickListener == null || !onClickListener.shouldInterceptClickEvent(view, emoticonInfo)) {
            if (QLog.isColorLevel()) {
                QLog.e("EmotionPanelLinearLayout", 2, "[performClick] action=", emoticonInfo.action);
            }
            this.mCurrentView.sendAccessibilityEvent(1);
            this.mCurrentView.playSoundEffect(0);
            if ("delete".equals(emoticonInfo.action) || this.callback == null) {
                QLog.e("EmotionPanelLinearLayout", 1, "performclick callback = null");
            } else if ("setting".equals(emoticonInfo.action)) {
                this.callback.setting();
            } else if ("add".equals(emoticonInfo.action)) {
                this.callback.emoticonMall();
                ReportController.j(this.mApp.getQQAppInterface(), "CliOper", "", "", "ep_mall", "0X800579C", 0, 0, "", "", "", "");
            } else if (EmoticonInfo.MORE_ENTRY_ACTION.equals(emoticonInfo.action)) {
                this.callback.redirectToAniStickerTab();
            } else if (EmoticonInfo.CAMERA_JUMP_ACTION.equals(emoticonInfo.action)) {
                if (this.mInteractionListener == null) {
                    QLog.e("EmotionPanelLinearLayout", 1, "baseChatPie is null.");
                    return;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - this.lastJumpCameraTime > 1000) {
                    this.lastJumpCameraTime = jCurrentTimeMillis;
                    this.mInteractionListener.launchAECameraUnit();
                    ReportController.j(this.mApp.getQQAppInterface(), IReport.TAG_898, "", "", "0X800A36E", "0X800A36E", 0, 0, "", "", "", "");
                    ReportController.j(this.mApp.getQQAppInterface(), IReport.TAG_898, "", "", "0x800a570", "0x800a570", 0, 0, "", "", "", "");
                }
            } else if (EmoticonInfo.CAMERA_EDIT_ACTION.equals(emoticonInfo.action)) {
                Intent intent = new Intent(this.context, (Class<?>) FavEmosmManageActivity.class);
                intent.putExtra("camera_emo_mode", 1);
                this.context.startActivity(intent);
                ReportController.j(this.mApp.getQQAppInterface(), IReport.TAG_898, "", "", "0X800A36F", "0X800A36F", 0, 0, "", "", "", "");
            } else if (EmoticonInfo.FAV_EDIT_ACTION.equals(emoticonInfo.action)) {
                onFavEditClick();
            } else if ("funny_pic".equals(emoticonInfo.action)) {
                onFunnyPicClick(view);
            } else if ("push".equals(emoticonInfo.action)) {
                ((IEmosmService) QRoute.api(IEmosmService.class)).gotoEmoMallPage(this.callback);
                ReportController.j(this.mApp.getQQAppInterface(), IReport.TAG_898, "", "", "0x800a571", "0x800a571", 0, 0, "", "", "", "");
                ReportController.j(this.mApp.getQQAppInterface(), "CliOper", "", "", "ep_mall", "0X800579B", 0, 0, "", "", "", "");
                SharedPreferences sharedPreferences = this.context.getSharedPreferences("mobileQQ", 0);
                String currentAccountUin = this.mApp.getCurrentAccountUin();
                if (!sharedPreferences.getBoolean("magic_promotion_is_new_content_" + currentAccountUin, false)) {
                    return;
                }
                ImageView imageView = (ImageView) view.findViewById(R.id._3l5_res_0x7f0a826e);
                if (QLog.isColorLevel()) {
                    QLog.d("EmotionPanelLinearLayout", 2, "emoticonImg:" + imageView);
                }
                URLDrawable.URLDrawableOptions uRLDrawableOptionsObtain = URLDrawable.URLDrawableOptions.obtain();
                uRLDrawableOptionsObtain.mLoadingDrawable = this.context.getResources().getDrawable(R.drawable.fnm);
                URLDrawable drawable = URLDrawable.getDrawable(sharedPreferences.getString("magic_promotion_imgUrl", ""), uRLDrawableOptionsObtain);
                if (imageView != null && drawable != null) {
                    imageView.setImageDrawable(drawable);
                }
                sharedPreferences.edit().putBoolean("magic_promotion_is_new_content_" + currentAccountUin, false).apply();
            } else if (com.tencent.mobileqq.esemoticonservice.panel.helper.t.d(emoticonInfo)) {
                if (QLog.isColorLevel()) {
                    QLog.d("EmotionPanelLinearLayout", 2, "[performClick] market resource missing, retry download instead of send.");
                }
                com.tencent.mobileqq.esemoticonservice.panel.helper.t.g(emoticonInfo);
            } else if (emoticonInfo instanceof PicEmoticonInfo) {
                if (QLog.isColorLevel()) {
                    QLog.e("EmotionPanelLinearLayout", 2, "[performClick] send PicEmoticonInfo.");
                }
                PicEmoticonInfo picEmoticonInfo = (PicEmoticonInfo) emoticonInfo;
                picEmoticonInfo.stickerInfo = null;
                Emoticon emoticon = picEmoticonInfo.emoticon;
                ((EmoticonManagerServiceProxy) this.mApp.getRuntimeService(IEmoticonManagerService.class)).asyncFindEmoticonPackage(emoticon.epId, this.businessType, new QueryCallback<EmoticonPackage>(emoticon, emoticonInfo, picEmoticonInfo) { // from class: com.tencent.mobileqq.emoticonview.QQEmoticonPanelLinearLayoutHelper.13
                    static IPatchRedirector $redirector_;
                    final /* synthetic */ Emoticon val$emoticon;
                    final /* synthetic */ PicEmoticonInfo val$emoticonInfo;
                    final /* synthetic */ EmoticonInfo val$infoFinal;

                    {
                        this.val$emoticon = emoticon;
                        this.val$infoFinal = emoticonInfo;
                        this.val$emoticonInfo = picEmoticonInfo;
                        IPatchRedirector iPatchRedirector = $redirector_;
                        if (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 1)) {
                            return;
                        }
                        iPatchRedirector.redirect((short) 1, this, QQEmoticonPanelLinearLayoutHelper.this, emoticon, emoticonInfo, picEmoticonInfo);
                    }

                    @Override // com.tencent.mobileqq.emoticonview.QueryCallback
                    public void postQuery(EmoticonPackage emoticonPackage) {
                        IPatchRedirector iPatchRedirector = $redirector_;
                        if (iPatchRedirector != null && iPatchRedirector.hasPatch((short) 2)) {
                            iPatchRedirector.redirect((short) 2, (Object) this, (Object) emoticonPackage);
                            return;
                        }
                        if (emoticonPackage == null) {
                            if (QLog.isColorLevel()) {
                                QLog.d("EmotionPanelLinearLayout", 2, "package is null, epId: " + this.val$emoticon.epId);
                                return;
                            }
                            return;
                        }
                        if (QLog.isColorLevel()) {
                            QLog.e("EmotionPanelLinearLayout", 2, "[performClick] send PicEmoticonInfo, asyncFindEmoticonPackage result success. callback=", QQEmoticonPanelLinearLayoutHelper.this.callback);
                        }
                        EmoticonCallback emoticonCallback = QQEmoticonPanelLinearLayoutHelper.this.callback;
                        int i16 = this.val$emoticon.jobType;
                        if (i16 == 2 || i16 == 4) {
                            if (QLog.isColorLevel()) {
                                QLog.w("EmotionPanelLinearLayout", 2, "[performClick] send PicEmoticonInfo return, magic face is offline.");
                            }
                        } else if (emoticonCallback != null) {
                            emoticonCallback.send(this.val$infoFinal);
                        }
                        if (this.val$emoticonInfo.srcType == 2) {
                            if (emoticonPackage.jobType == 0 && emoticonPackage.subType == 4) {
                                ReportController.j(QQEmoticonPanelLinearLayoutHelper.this.mApp.getQQAppInterface(), "CliOper", "", "", "ep_mall", "0X800579F", 0, 0, "", "", "3", "");
                                return;
                            }
                            ReportController.j(QQEmoticonPanelLinearLayoutHelper.this.mApp.getQQAppInterface(), "CliOper", "", "", "ep_mall", "0X800579F", 0, 0, "", "", "2", "");
                            com.tencent.mobileqq.config.business.t tVarA = com.tencent.mobileqq.config.business.v.f230049a.a();
                            Emoticon emoticon2 = this.val$emoticon;
                            if (tVarA.a(emoticon2.epId, emoticon2.eId)) {
                                BaseQQAppInterface qQAppInterface = QQEmoticonPanelLinearLayoutHelper.this.mApp.getQQAppInterface();
                                Emoticon emoticon3 = this.val$emoticon;
                                ReportController.j(qQAppInterface, IReport.TAG_898, "", "", "0X800C28A", "0X800C28A", 0, 0, "", "", emoticon3.epId, emoticon3.eId);
                            }
                        }
                    }
                });
            } else {
                if (QLog.isColorLevel()) {
                    QLog.e("EmotionPanelLinearLayout", 2, "[performClick] send. callback=", this.callback);
                }
                EmoticonCallback emoticonCallback = this.callback;
                if (emoticonCallback instanceof EmoticonCallbackWithView) {
                    ((EmoticonCallbackWithView) emoticonCallback).send(emoticonInfo, view);
                } else {
                    emoticonCallback.send(emoticonInfo);
                    EmoticonReportCallback emoticonReportCallback = this.reportCallback;
                    if (emoticonReportCallback != null) {
                        emoticonReportCallback.report(emoticonInfo);
                    }
                }
            }
            if (view instanceof EmoticonImageView) {
                EmoticonImageView emoticonImageView = (EmoticonImageView) view;
                if (emoticonImageView.isNewIconVisible()) {
                    if (emoticonInfo instanceof SystemAndEmojiEmoticonInfo) {
                        ((IApolloUtil) QRoute.api(IApolloUtil.class)).onNewEmoticonClick(((SystemAndEmojiEmoticonInfo) emoticonInfo).code);
                    }
                    emoticonImageView.setNewIconVisible(false);
                    if (EmoticonImageView.isNewIconDisable()) {
                        return;
                    }
                    EmoticonImageView.disableNewIcon(true);
                    EmoticonMainPanel emoticonMainPanel = (EmoticonMainPanel) ((IEmosmService) QRoute.api(IEmosmService.class)).tryGetEmoticonMainPanel(this.mInteractionListener);
                    if (emoticonMainPanel != null) {
                        emoticonMainPanel.updateSystemAndEmojiPanel();
                    }
                }
            }
        }
    }

    public PopupWindow popupFullScreen(View view, Context context, View view2, Drawable drawable) {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector != null && iPatchRedirector.hasPatch((short) 26)) {
            return (PopupWindow) iPatchRedirector.redirect((short) 26, this, view, context, view2, drawable);
        }
        PopupWindow popupWindow = new PopupWindow(context);
        popupWindow.setWindowLayoutMode(-1, -1);
        popupWindow.setFocusable(true);
        if (view2.getParent() != null) {
            ((ViewGroup) view2.getParent()).removeView(view2);
        }
        popupWindow.setBackgroundDrawable(drawable);
        popupWindow.setContentView(view2);
        if (this.mSessionType == 10014) {
            popupWindow.showAtLocation(view, 0, 0, 0);
        } else {
            popupWindow.showAtLocation(new View(context), 0, 0, 0);
        }
        return popupWindow;
    }

    public void removeStickerMaskOnPanel() {
        View view;
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector != null && iPatchRedirector.hasPatch((short) 17)) {
            iPatchRedirector.redirect((short) 17, (Object) this);
            return;
        }
        EmoticonMainPanel emoticonMainPanel = (EmoticonMainPanel) ((IEmosmService) QRoute.api(IEmosmService.class)).tryGetEmoticonMainPanel(this.mInteractionListener);
        if (emoticonMainPanel == null || (view = emoticonMainPanel.stickerMaskLayout) == null) {
            return;
        }
        emoticonMainPanel.removeView(view);
    }

    @Override // com.tencent.mobileqq.emoticonview.IEmoticonPanelLinearLayoutHelper
    public void setBusinessType(int i16) {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 14)) {
            this.businessType = i16;
        } else {
            iPatchRedirector.redirect((short) 14, (Object) this, i16);
        }
    }

    @Override // com.tencent.mobileqq.emoticonview.IEmoticonPanelLinearLayoutHelper
    public void setCallBack(EmoticonCallback emoticonCallback) {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 6)) {
            this.callback = emoticonCallback;
        } else {
            iPatchRedirector.redirect((short) 6, (Object) this, (Object) emoticonCallback);
        }
    }

    @Override // com.tencent.mobileqq.emoticonview.IEmoticonPanelLinearLayoutHelper
    public void setInterceptListener(IEmoticonPanelLinearLayoutHelper.OnClickListener onClickListener) {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 8)) {
            this.mClickListener = onClickListener;
        } else {
            iPatchRedirector.redirect((short) 8, (Object) this, (Object) onClickListener);
        }
    }

    @Override // com.tencent.mobileqq.emoticonview.IEmoticonPanelLinearLayoutHelper
    public void setPanelType(int i16) {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 3)) {
            this.panelType = i16;
        } else {
            iPatchRedirector.redirect((short) 3, (Object) this, i16);
        }
    }

    @Override // com.tencent.mobileqq.emoticonview.IEmoticonPanelLinearLayoutHelper
    public void setReportCallback(EmoticonReportCallback emoticonReportCallback) {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 7)) {
            this.reportCallback = emoticonReportCallback;
        } else {
            iPatchRedirector.redirect((short) 7, (Object) this, (Object) emoticonReportCallback);
        }
    }

    @Override // com.tencent.mobileqq.emoticonview.IEmoticonPanelLinearLayoutHelper
    public void setShowDescribeInPreview(boolean z16) {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 4)) {
            this.showDescribeInPreview = z16;
        } else {
            iPatchRedirector.redirect((short) 4, (Object) this, z16);
        }
    }

    public void showAddCustomFacePop(View view, EmoticonInfo emoticonInfo) {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector != null && iPatchRedirector.hasPatch((short) 30)) {
            iPatchRedirector.redirect((short) 30, (Object) this, (Object) view, (Object) emoticonInfo);
            return;
        }
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        TextView textView = new TextView(getContext());
        textView.setId(R.id.f179345i0);
        textView.setTag(emoticonInfo);
        textView.setOnClickListener(this);
        textView.setTextColor(getContext().getResources().getColor(R.color.f174452al3));
        textView.setTextSize(14.0f);
        textView.setGravity(17);
        textView.setText(getContext().getResources().getString(R.string._53b_res_0x7f12499c));
        textView.setBackgroundResource(R.drawable.cay);
        linearLayout.addView(textView, new LinearLayout.LayoutParams(ViewUtils.dip2px(65.0f), ViewUtils.dip2px(46.0f)));
        ImageView imageView = new ImageView(getContext());
        imageView.setImageDrawable(getContext().getResources().getDrawable(R.drawable.cau));
        linearLayout.addView(imageView, new LinearLayout.LayoutParams(ViewUtils.dip2px(20.0f), ViewUtils.dip2px(10.0f)));
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) imageView.getLayoutParams();
        layoutParams.topMargin = -com.tencent.mobileqq.EmotionUtils.a(7.0f, getContext().getResources());
        layoutParams.bottomMargin = com.tencent.mobileqq.EmotionUtils.a(3.0f, getContext().getResources());
        imageView.setLayoutParams(layoutParams);
        PopupWindow popupWindow = new PopupWindow(linearLayout, -2, -2);
        this.mTipsPopupWindow = popupWindow;
        popupWindow.setBackgroundDrawable(new ColorDrawable(0));
        this.mTipsPopupWindow.setOutsideTouchable(true);
        this.mTipsPopupWindow.setFocusable(true);
        this.mTipsPopupWindow.setOnDismissListener(this);
        linearLayout.measure(0, 0);
        view.post(new Runnable(view, linearLayout) { // from class: com.tencent.mobileqq.emoticonview.QQEmoticonPanelLinearLayoutHelper.14
            static IPatchRedirector $redirector_;
            final /* synthetic */ LinearLayout val$linearLayout;
            final /* synthetic */ View val$view;

            {
                this.val$view = view;
                this.val$linearLayout = linearLayout;
                IPatchRedirector iPatchRedirector2 = $redirector_;
                if (iPatchRedirector2 == null || !iPatchRedirector2.hasPatch((short) 1)) {
                    return;
                }
                iPatchRedirector2.redirect((short) 1, this, QQEmoticonPanelLinearLayoutHelper.this, view, linearLayout);
            }

            @Override // java.lang.Runnable
            public void run() {
                IPatchRedirector iPatchRedirector2 = $redirector_;
                if (iPatchRedirector2 != null && iPatchRedirector2.hasPatch((short) 2)) {
                    iPatchRedirector2.redirect((short) 2, (Object) this);
                    return;
                }
                if (!(QQEmoticonPanelLinearLayoutHelper.this.getContext() instanceof Activity) || ((Activity) QQEmoticonPanelLinearLayoutHelper.this.getContext()).isFinishing()) {
                    return;
                }
                int[] iArr = new int[2];
                this.val$view.getLocationInWindow(iArr);
                int iDip2px = 0;
                if (QLog.isColorLevel()) {
                    QLog.d("EmotionPanelLinearLayout", 4, " getLocationInWindow [x,y]= [" + iArr[0] + "," + iArr[1] + "]");
                }
                int measuredWidth = this.val$view.getMeasuredWidth();
                if (com.tencent.mobileqq.pad.e.a() == SplitViewState.STATE_FLAT) {
                    QQEmoticonPanelLinearLayoutHelper.this.mTipsPopupWindow.showAtLocation(this.val$view, 0, (iArr[0] + (measuredWidth / 2)) - (this.val$linearLayout.getMeasuredWidth() / 2), iArr[1] - this.val$linearLayout.getMeasuredHeight());
                    return;
                }
                int childViewIndex = QQEmoticonPanelLinearLayoutHelper.this.getChildViewIndex(this.val$view);
                if (childViewIndex >= 0) {
                    iDip2px = childViewIndex <= 1 ? -((int) (((1 - childViewIndex) * measuredWidth) + (measuredWidth / 2.0f) + ViewUtils.dip2px(3.0f))) : (int) ((((childViewIndex - 2) * measuredWidth) + (measuredWidth / 2.0f)) - ViewUtils.dip2px(1.0f));
                }
                QQEmoticonPanelLinearLayoutHelper.this.mTipsPopupWindow.showAtLocation(this.val$view, 48, iDip2px, iArr[1] - this.val$linearLayout.getMeasuredHeight());
            }
        });
    }

    public void showNetworkAlert() {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 22)) {
            ToastUtil.a().d("网络异常，请稍后再试", 0);
        } else {
            iPatchRedirector.redirect((short) 22, (Object) this);
        }
    }

    void showPopupEmo(View view, EmoticonInfo emoticonInfo) {
        int i16;
        int i17;
        int i18;
        TextView textView;
        int width;
        int navigateWidth;
        AudioPlayer audioPlayer;
        EmoticonManagerServiceProxy emoticonManagerServiceProxy;
        EmoticonPackage emoticonPackageSyncFindEmoticonPackageById;
        if (isUniPopSwitchOn()) {
            showUniPopupEmo(view, emoticonInfo);
            return;
        }
        if (view == null || emoticonInfo == null) {
            QLog.e("EmotionPanelLinearLayout", 1, "showpoupemo view or info = null");
            return;
        }
        float f16 = getContext().getResources().getDisplayMetrics().density;
        this.isDiyEmotion = false;
        this.isSoundEmotion = false;
        this.stickerMode = false;
        this.showSticker = false;
        this.mEmocInfo = emoticonInfo;
        boolean z16 = emoticonInfo instanceof PicEmoticonInfo;
        if (z16) {
            PicEmoticonInfo picEmoticonInfo = (PicEmoticonInfo) emoticonInfo;
            if (picEmoticonInfo.emoticon != null && (emoticonManagerServiceProxy = (EmoticonManagerServiceProxy) this.mApp.getRuntimeService(IEmoticonManagerService.class)) != null && (emoticonPackageSyncFindEmoticonPackageById = emoticonManagerServiceProxy.syncFindEmoticonPackageById(picEmoticonInfo.emoticon.epId)) != null) {
                int i19 = emoticonPackageSyncFindEmoticonPackageById.subType;
                if (i19 == 4) {
                    this.isDiyEmotion = true;
                } else if (i19 == 1) {
                    this.isSoundEmotion = true;
                }
            }
            if (QLog.isColorLevel()) {
                QLog.i("EmotionPanelLinearLayout", 2, "showPopupEmo, PicEmoticonInfo isDiyEmotion = " + this.isDiyEmotion + " isSoundEmotion = " + this.isSoundEmotion);
            }
        }
        int i26 = (int) (110.0f * f16);
        Drawable drawableI = com.tencent.mobileqq.esemoticonservice.panel.helper.t.i(this.context, this.density, emoticonInfo, i26, i26);
        if (emoticonInfo instanceof CameraEmoticonInfo) {
            this.isSelfieFaceEmotion = true;
        }
        if (drawableI == null) {
            QLog.e("EmotionPanelLinearLayout", 1, "showpoupemo drawable = null");
            return;
        }
        view.getGlobalVisibleRect(tmp);
        int i27 = emoticonInfo.type;
        if (this.mRootView == null || this.isDiyEmotion || this.isSelfieFaceEmotion || !((IEmosmService) QRoute.api(IEmosmService.class)).getEmojiStickerSwitch(this.mSessionType)) {
            if (this.mWindowContent == null) {
                this.mWindowContent = new FrameLayout(getContext());
                StickerFrameLayout stickerFrameLayout = new StickerFrameLayout(getContext());
                this.mPopupEmo = stickerFrameLayout;
                stickerFrameLayout.setTag(emoticonInfo);
                URLImageView uRLImageView = new URLImageView(getContext());
                this.mPopupEmoImage = uRLImageView;
                uRLImageView.setAdjustViewBounds(false);
                this.mPopupEmoImage.setScaleType(ImageView.ScaleType.FIT_CENTER);
                IPanelInteractionListener iPanelInteractionListener = this.mInteractionListener;
                if (iPanelInteractionListener == null || !iPanelInteractionListener.isShowEmoTitleInPreview(emoticonInfo, this.showDescribeInPreview)) {
                    this.mPopupEmo.addView(this.mPopupEmoImage);
                    this.mEmoTitleTv = null;
                    this.mArrowImageView = null;
                } else {
                    addEmoTitleLayout(emoticonInfo, f16);
                }
                this.mWindowContent.addView(this.mPopupEmo);
            }
            TextView textView2 = this.mEmoTitleTv;
            if (textView2 != null) {
                textView2.setText(EmoticonUtils.getSystemAndEmojiEmoticonName(emoticonInfo));
            }
        } else {
            if (this.mRootView.findViewById(R.id.gne) != null) {
                this.isPreviewShowPoping = true;
                return;
            }
            this.isPreviewShowPoping = false;
            StickerFrameLayout stickerFrameLayout2 = new StickerFrameLayout(getContext());
            this.mPopupEmo = stickerFrameLayout2;
            stickerFrameLayout2.setId(R.id.gne);
            this.mPopupEmo.setTag(emoticonInfo);
            this.mPopupEmo.setTag(R.id.god, Integer.valueOf(this.panelType));
            URLImageView uRLImageView2 = new URLImageView(getContext());
            this.mPopupEmoImage = uRLImageView2;
            uRLImageView2.setId(R.id.mij);
            this.mPopupEmoImage.setAdjustViewBounds(false);
            this.mPopupEmoImage.setScaleType(ImageView.ScaleType.FIT_CENTER);
            drawableI.setCallback(this.mPopupEmoImage);
            IPanelInteractionListener iPanelInteractionListener2 = this.mInteractionListener;
            if (iPanelInteractionListener2 == null || !iPanelInteractionListener2.isShowEmoTitleInPreview(emoticonInfo, this.showDescribeInPreview)) {
                this.mPopupEmo.addView(this.mPopupEmoImage);
                fillPopEmoLayout(this.mPopupEmo);
                this.mEmoTitleTv = null;
                this.mArrowImageView = null;
            } else {
                addEmoTitleLayout(emoticonInfo, f16);
            }
            this.mRootView.addView(this.mPopupEmo);
            this.stickerMode = true;
            URLImageView uRLImageView3 = this.mPopupEmoImage;
            if (uRLImageView3 != null) {
                uRLImageView3.setRotation(0.0f);
                this.mPopupEmoImage.setScaleX(1.0f);
                this.mPopupEmoImage.setScaleY(1.0f);
            }
            ImageView imageView = this.mStickerCancel;
            if (imageView != null) {
                imageView.setVisibility(4);
            }
            ImageView imageView2 = this.mStickerConfirm;
            if (imageView2 != null) {
                imageView2.setVisibility(4);
            }
            this.mWindowContent = null;
            this.showing = false;
            ((IEmosmService) QRoute.api(IEmosmService.class)).setEmojiStickerMode(true);
        }
        if (this.mPopupEmo == null) {
            return;
        }
        if ((emoticonInfo instanceof FavoriteEmoticonInfo) || (emoticonInfo instanceof AIEmoticonInfo)) {
            Option option = emoticonInfo.getOption();
            if (option != null) {
                option.setTargetView(this.mPopupEmoImage);
                ((IPicAIOApi) QRoute.api(IPicAIOApi.class)).loadPic(option, new ao());
            }
        } else {
            this.mPopupEmoImage.setImageDrawable(drawableI);
        }
        int i28 = (int) (5.0f * f16);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.mPopupEmoImage.getLayoutParams();
        if (i27 == 1 || i27 == 2 || i27 == 7 || i27 == 10) {
            IPanelInteractionListener iPanelInteractionListener3 = this.mInteractionListener;
            if (iPanelInteractionListener3 == null || !iPanelInteractionListener3.isShowEmoTitleInPreview(emoticonInfo, this.showDescribeInPreview)) {
                int i29 = (int) (28.0f * f16);
                layoutParams.width = i29;
                layoutParams.height = i29;
                this.mPopupEmo.setPadding(i28, i28, i28, i28);
                this.mPopupEmo.setBackgroundResource(R.drawable.nta);
                i16 = (int) (64.0f * f16);
                i17 = (int) (71.0f * f16);
            } else {
                i16 = (int) (81.0f * f16);
                i17 = (int) (92.0f * f16);
                int i35 = (int) (30.0f * f16);
                layoutParams.width = i35;
                layoutParams.height = i35;
                if (this.mShowEmoRlyt != null && (textView = this.mEmoTitleTv) != null && this.mArrowImageView != null) {
                    textView.setVisibility(0);
                    this.mArrowImageView.setVisibility(0);
                    this.mShowEmoRlyt.setBackgroundResource(R.drawable.bjy);
                    if (QLog.isColorLevel()) {
                        QLog.d("EmotionPanelLinearLayout", 4, "emo title is visible");
                    }
                }
            }
            layoutParams.bottomMargin = (int) (4.0f * f16);
            layoutParams.addRule(14);
            layoutParams.addRule(15);
            i18 = i16;
            i26 = i17;
        } else {
            this.mPopupEmo.setBackgroundResource(R.drawable.nt_);
            this.mPopupEmo.setPadding(i28, i28, i28, i28);
            layoutParams.bottomMargin = 0;
            int i36 = (int) (100.0f * f16);
            layoutParams.width = i36;
            layoutParams.height = i36;
            ReportController.j(null, "CliOper", "", "", "ep_mall", "ep_preview", 0, 0, "", "", "", "");
            i18 = i26;
        }
        if (this.mRootView == null || this.isDiyEmotion || !this.stickerMode || !((IEmosmService) QRoute.api(IEmosmService.class)).getEmojiStickerSwitch(this.mSessionType)) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.mPopupEmo.getLayoutParams();
            layoutParams2.gravity = 51;
            if (com.tencent.mobileqq.pad.e.a() == SplitViewState.STATE_FLAT) {
                Rect rect = tmp;
                width = (rect.left + i18) - ((int) this.screenWidth);
                navigateWidth = (rect.right - i18) - getNavigateWidth();
            } else {
                width = (tmp.left + i18) - this.mCurrentView.getWidth();
                navigateWidth = tmp.right - i18;
            }
            IPanelInteractionListener iPanelInteractionListener4 = this.mInteractionListener;
            if (iPanelInteractionListener4 != null && iPanelInteractionListener4.isShowEmoTitleInPreview(emoticonInfo, this.showDescribeInPreview)) {
                updatePopupEmoLayout(i18, layoutParams2);
            } else if (width > 0) {
                Rect rect2 = tmp;
                layoutParams2.leftMargin = (rect2.left - ((i18 - rect2.width()) / 2)) - (width / 2);
            } else if (navigateWidth < 0) {
                Rect rect3 = tmp;
                layoutParams2.leftMargin = (rect3.left - ((i18 - rect3.width()) / 2)) - (navigateWidth / 2);
            } else {
                Rect rect4 = tmp;
                layoutParams2.leftMargin = rect4.left - ((i18 - rect4.width()) / 2);
            }
            layoutParams2.topMargin = (tmp.top - i26) - ImmersiveUtils.getStatusBarHeight(view.getContext());
            layoutParams2.width = i18;
            layoutParams2.height = i26;
            updateArrowLayout(view, f16, i18, i26, layoutParams2);
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.mPopupEmo.getLayoutParams();
            int navigateWidth2 = com.tencent.mobileqq.pad.e.a() == SplitViewState.STATE_FLAT ? (tmp.right - i18) - getNavigateWidth() : tmp.right - i18;
            IPanelInteractionListener iPanelInteractionListener5 = this.mInteractionListener;
            if (iPanelInteractionListener5 != null && iPanelInteractionListener5.isShowEmoTitleInPreview(emoticonInfo, this.showDescribeInPreview)) {
                updatePopupEmoLayout(i18, marginLayoutParams);
            } else if (navigateWidth2 < 0) {
                Rect rect5 = tmp;
                marginLayoutParams.leftMargin = (rect5.left - ((i18 - rect5.width()) / 2)) - (navigateWidth2 / 2);
            } else {
                Rect rect6 = tmp;
                marginLayoutParams.leftMargin = rect6.left - ((i18 - rect6.width()) / 2);
            }
            marginLayoutParams.topMargin = (tmp.top - i26) - ((int) (15.0f * f16));
            marginLayoutParams.width = i18;
            marginLayoutParams.height = i26;
            updateArrowLayout(view, f16, i18, i26, marginLayoutParams);
        }
        if (this.showing) {
            this.mPopupEmo.requestLayout();
        } else if (this.mWindowContent != null) {
            PopupWindow popupWindow = this.mPopupWindow;
            if (popupWindow != null && popupWindow.isShowing()) {
                this.mPopupWindow.dismiss();
            }
            if (!this.mCurrentView.isAttachedToWindow()) {
                QLog.w("EmotionPanelLinearLayout", 1, "[popupFullScreen] not attach View, return.");
                return;
            }
            try {
                this.mPopupWindow = popupFullScreen(view, this.context, this.mWindowContent, new ColorDrawable(0));
                this.haveRemovedWindowContent = false;
                this.showing = true;
            } catch (Throwable th5) {
                QLog.e("EmotionPanelLinearLayout", 1, "[popupFullScreen] error. stack=", th5);
                return;
            }
        }
        EmoticonInfo emoticonInfo2 = this.mPointInfo;
        this.mPointInfo = emoticonInfo;
        if (emoticonInfo2 != null && emoticonInfo2.type == 6 && (emoticonInfo2 instanceof PicEmoticonInfo) && (audioPlayer = this.player) != null) {
            audioPlayer.stop();
        }
        if (emoticonInfo.type == 6 && z16 && (drawableI instanceof URLDrawable)) {
            PicEmoticonInfo picEmoticonInfo2 = (PicEmoticonInfo) emoticonInfo;
            if (picEmoticonInfo2.isSound()) {
                String strReplace = MarketFaceConstants.emoticonSoundPath.replace("[epId]", picEmoticonInfo2.emoticon.epId).replace("[eId]", picEmoticonInfo2.emoticon.eId);
                if (this.player == null) {
                    this.player = new AudioPlayer(getContext(), null);
                }
                this.player.B(5);
                this.player.u(strReplace);
                EmotionUtils.startSoundDrawablePlay((URLDrawable) drawableI);
            }
            Emoticon emoticon = picEmoticonInfo2.emoticon;
            if (2 == emoticon.jobType) {
                ReportController.j(null, "CliOper", "", "", "MbYulan", "MbChangan", 0, 0, emoticon.epId, "", "", "");
            }
            if (picEmoticonInfo2.isNewSoundType()) {
                Emoticon emoticon2 = picEmoticonInfo2.emoticon;
                EmoticonOperateReport.reportNewSoundEvent(null, "0X800A938", -1, emoticon2 != null ? emoticon2.epId : "");
            }
        }
        if (emoticonInfo instanceof SystemAndEmojiEmoticonInfo) {
            SystemAndEmojiEmoticonInfo systemAndEmojiEmoticonInfo = (SystemAndEmojiEmoticonInfo) emoticonInfo;
            if (BaseApplication.getContext() != null) {
                AppRuntime appRuntimePeekAppRuntime = MobileQQ.sMobileQQ.peekAppRuntime();
                if (appRuntimePeekAppRuntime instanceof BaseQQAppInterface) {
                    BaseQQAppInterface baseQQAppInterface = (BaseQQAppInterface) appRuntimePeekAppRuntime;
                    if (com.tencent.mobileqq.text.TextUtils.isApolloEmoticon(systemAndEmojiEmoticonInfo.code)) {
                        IPanelInteractionListener iPanelInteractionListener6 = this.mInteractionListener;
                        VasVipUtils.reportClickEventTo644(baseQQAppInterface, "cmshow", "Apollo", "0X800812D", iPanelInteractionListener6 != null ? iPanelInteractionListener6.getCurType() : -1, 0, String.valueOf(systemAndEmojiEmoticonInfo.code), "0");
                    }
                }
            }
        }
        EmoticonCallback emoticonCallback = this.callback;
        if (emoticonCallback != null) {
            emoticonCallback.onShowPopup(emoticonInfo2, emoticonInfo, drawableI);
        }
    }

    public void showStickerMaskOnPanel() {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector != null && iPatchRedirector.hasPatch((short) 16)) {
            iPatchRedirector.redirect((short) 16, (Object) this);
            return;
        }
        EmoticonMainPanel emoticonMainPanel = (EmoticonMainPanel) ((IEmosmService) QRoute.api(IEmosmService.class)).tryGetEmoticonMainPanel(this.mInteractionListener);
        if (emoticonMainPanel == null) {
            return;
        }
        if (emoticonMainPanel.stickerMaskLayout == null) {
            LinearLayout linearLayout = new LinearLayout(getContext());
            linearLayout.setBackgroundColor(-1);
            linearLayout.getBackground().setAlpha(0);
            linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            emoticonMainPanel.stickerMaskLayout = linearLayout;
        }
        if (emoticonMainPanel.stickerMaskLayout.getParent() != emoticonMainPanel) {
            emoticonMainPanel.addView(emoticonMainPanel.stickerMaskLayout);
        }
        ObjectAnimator.ofPropertyValuesHolder(emoticonMainPanel.stickerMaskLayout.getBackground(), PropertyValuesHolder.ofInt(com.tencent.luggage.wxa.j7.c.f147673x, 0, 178)).setDuration(500L).start();
    }

    public void showUniPopUpPreview(Context context, View view, com.tencent.qqnt.emotion.widget.x xVar, Integer num) {
        com.tencent.qqnt.emotion.widget.b bVar;
        com.tencent.qqnt.emotion.widget.s sVar;
        com.tencent.qqnt.emotion.widget.s sVarD;
        com.tencent.qqnt.emotion.widget.s sVarB;
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector != null && iPatchRedirector.hasPatch((short) 21)) {
            iPatchRedirector.redirect((short) 21, this, context, view, xVar, num);
            return;
        }
        QLog.i("EmotionPanelLinearLayout", 1, "showUniPopUpPreview start handling");
        closeUniPopUpPreviewIfNeed();
        TemplateType templateTypeD = xVar.d();
        if (templateTypeD != TemplateType.A) {
            TemplateType templateType = TemplateType.B;
            if (templateTypeD == templateType) {
                int iA = com.tencent.mobileqq.EmotionUtils.a(164.0f, context.getResources());
                int iA2 = com.tencent.mobileqq.EmotionUtils.a(210.0f, context.getResources());
                if (TextUtils.isEmpty(xVar.b())) {
                    sVarB = UniPopupPresets.f444243a.b(xVar, true, new Function0<Unit>(xVar) { // from class: com.tencent.mobileqq.emoticonview.QQEmoticonPanelLinearLayoutHelper.5
                        static IPatchRedirector $redirector_;
                        final /* synthetic */ com.tencent.qqnt.emotion.widget.x val$preview;

                        {
                            this.val$preview = xVar;
                            IPatchRedirector iPatchRedirector2 = $redirector_;
                            if (iPatchRedirector2 == null || !iPatchRedirector2.hasPatch((short) 1)) {
                                return;
                            }
                            iPatchRedirector2.redirect((short) 1, (Object) this, (Object) QQEmoticonPanelLinearLayoutHelper.this, (Object) xVar);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public Unit invoke() {
                            IPatchRedirector iPatchRedirector2 = $redirector_;
                            if (iPatchRedirector2 != null && iPatchRedirector2.hasPatch((short) 2)) {
                                return (Unit) iPatchRedirector2.redirect((short) 2, (Object) this);
                            }
                            if (this.val$preview.c() instanceof EmoticonInfo) {
                                QLog.i("EmotionPanelLinearLayout", 1, "showUniPopUpPreview B onSave");
                                QQEmoticonPanelLinearLayoutHelper.this.checkAndAddToCustomEmotionForPic((EmoticonInfo) this.val$preview.c());
                            }
                            return Unit.INSTANCE;
                        }
                    });
                } else {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(new com.tencent.qqnt.emotion.widget.c("desc", xVar.b(), null, null, false, null, null, null));
                    sVarB = new com.tencent.qqnt.emotion.widget.s(templateType, xVar, null, null, null, arrayList, new Function2<String, Boolean, Unit>() { // from class: com.tencent.mobileqq.emoticonview.QQEmoticonPanelLinearLayoutHelper.4
                        static IPatchRedirector $redirector_;

                        {
                            IPatchRedirector iPatchRedirector2 = $redirector_;
                            if (iPatchRedirector2 == null || !iPatchRedirector2.hasPatch((short) 1)) {
                                return;
                            }
                            iPatchRedirector2.redirect((short) 1, (Object) this, (Object) QQEmoticonPanelLinearLayoutHelper.this);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                        public Unit mo4invoke(String str, Boolean bool) {
                            IPatchRedirector iPatchRedirector2 = $redirector_;
                            return (iPatchRedirector2 == null || !iPatchRedirector2.hasPatch((short) 2)) ? Unit.INSTANCE : (Unit) iPatchRedirector2.redirect((short) 2, (Object) this, (Object) str, (Object) bool);
                        }
                    }, null);
                    iA = com.tencent.mobileqq.EmotionUtils.a(164.0f, context.getResources());
                    iA2 = (SimpleUIUtil.isNowElderMode() || UniPopupHelper.f444236a.i()) ? com.tencent.mobileqq.EmotionUtils.a(192.0f, context.getResources()) : com.tencent.mobileqq.EmotionUtils.a(188.0f, context.getResources());
                }
                bVar = new com.tencent.qqnt.emotion.widget.b(null, null, null, null, null, null, null, null, null, null, Integer.valueOf(iA), Integer.valueOf(iA2), null, null);
                sVar = sVarB;
            } else {
                TemplateType templateType2 = TemplateType.C;
                if (templateTypeD == templateType2) {
                    ArrayList arrayList2 = new ArrayList();
                    if (!TextUtils.isEmpty(xVar.b())) {
                        arrayList2.add(new com.tencent.qqnt.emotion.widget.c("desc", xVar.b(), null, null, false, null, null, null));
                    }
                    com.tencent.qqnt.emotion.widget.s sVar2 = new com.tencent.qqnt.emotion.widget.s(templateType2, xVar, null, null, null, arrayList2, new Function2<String, Boolean, Unit>() { // from class: com.tencent.mobileqq.emoticonview.QQEmoticonPanelLinearLayoutHelper.6
                        static IPatchRedirector $redirector_;

                        {
                            IPatchRedirector iPatchRedirector2 = $redirector_;
                            if (iPatchRedirector2 == null || !iPatchRedirector2.hasPatch((short) 1)) {
                                return;
                            }
                            iPatchRedirector2.redirect((short) 1, (Object) this, (Object) QQEmoticonPanelLinearLayoutHelper.this);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                        public Unit mo4invoke(String str, Boolean bool) {
                            IPatchRedirector iPatchRedirector2 = $redirector_;
                            return (iPatchRedirector2 == null || !iPatchRedirector2.hasPatch((short) 2)) ? Unit.INSTANCE : (Unit) iPatchRedirector2.redirect((short) 2, (Object) this, (Object) str, (Object) bool);
                        }
                    }, Integer.valueOf(com.tencent.mobileqq.EmotionUtils.a(21.0f, context.getResources())));
                    bVar = new com.tencent.qqnt.emotion.widget.b(null, null, null, null, null, null, null, null, null, null, Integer.valueOf(com.tencent.mobileqq.EmotionUtils.a(84.0f, context.getResources())), Integer.valueOf(com.tencent.mobileqq.EmotionUtils.a(95.0f, context.getResources())), null, null);
                    sVar = sVar2;
                } else if (templateTypeD == TemplateType.D) {
                    sVarD = UniPopupPresets.f444243a.c(xVar);
                    bVar = new com.tencent.qqnt.emotion.widget.b(null, null, null, null, null, null, null, null, null, null, Integer.valueOf(com.tencent.mobileqq.EmotionUtils.a(164.0f, context.getResources())), Integer.valueOf(com.tencent.mobileqq.EmotionUtils.a(164.0f, context.getResources())), null, null);
                } else if (templateTypeD == TemplateType.E) {
                    sVarD = UniPopupPresets.f444243a.d(xVar, xVar.b(), new Function0<Unit>() { // from class: com.tencent.mobileqq.emoticonview.QQEmoticonPanelLinearLayoutHelper.7
                        static IPatchRedirector $redirector_;

                        {
                            IPatchRedirector iPatchRedirector2 = $redirector_;
                            if (iPatchRedirector2 == null || !iPatchRedirector2.hasPatch((short) 1)) {
                                return;
                            }
                            iPatchRedirector2.redirect((short) 1, (Object) this, (Object) QQEmoticonPanelLinearLayoutHelper.this);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public Unit invoke() {
                            IPatchRedirector iPatchRedirector2 = $redirector_;
                            return (iPatchRedirector2 == null || !iPatchRedirector2.hasPatch((short) 2)) ? Unit.INSTANCE : (Unit) iPatchRedirector2.redirect((short) 2, (Object) this);
                        }
                    }, new Function0<Unit>() { // from class: com.tencent.mobileqq.emoticonview.QQEmoticonPanelLinearLayoutHelper.8
                        static IPatchRedirector $redirector_;

                        {
                            IPatchRedirector iPatchRedirector2 = $redirector_;
                            if (iPatchRedirector2 == null || !iPatchRedirector2.hasPatch((short) 1)) {
                                return;
                            }
                            iPatchRedirector2.redirect((short) 1, (Object) this, (Object) QQEmoticonPanelLinearLayoutHelper.this);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public Unit invoke() {
                            IPatchRedirector iPatchRedirector2 = $redirector_;
                            return (iPatchRedirector2 == null || !iPatchRedirector2.hasPatch((short) 2)) ? Unit.INSTANCE : (Unit) iPatchRedirector2.redirect((short) 2, (Object) this);
                        }
                    }, new Function0<Unit>() { // from class: com.tencent.mobileqq.emoticonview.QQEmoticonPanelLinearLayoutHelper.9
                        static IPatchRedirector $redirector_;

                        {
                            IPatchRedirector iPatchRedirector2 = $redirector_;
                            if (iPatchRedirector2 == null || !iPatchRedirector2.hasPatch((short) 1)) {
                                return;
                            }
                            iPatchRedirector2.redirect((short) 1, (Object) this, (Object) QQEmoticonPanelLinearLayoutHelper.this);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public Unit invoke() {
                            IPatchRedirector iPatchRedirector2 = $redirector_;
                            return (iPatchRedirector2 == null || !iPatchRedirector2.hasPatch((short) 2)) ? Unit.INSTANCE : (Unit) iPatchRedirector2.redirect((short) 2, (Object) this);
                        }
                    });
                    bVar = new com.tencent.qqnt.emotion.widget.b(null, null, null, null, null, null, null, null, null, null, Integer.valueOf(com.tencent.mobileqq.EmotionUtils.a(164.0f, context.getResources())), Integer.valueOf(com.tencent.mobileqq.EmotionUtils.a(242.0f, context.getResources())), null, null);
                } else {
                    bVar = null;
                    sVar = null;
                }
            }
            QLog.i("EmotionPanelLinearLayout", 1, "showUniPopUpPreview start did showType:" + templateTypeD + " panelType:" + this.panelType);
            UniPopupHelper.f444236a.l(context, view, bVar, sVar, false, num, true, new Function0<Unit>() { // from class: com.tencent.mobileqq.emoticonview.QQEmoticonPanelLinearLayoutHelper.10
                static IPatchRedirector $redirector_;

                {
                    IPatchRedirector iPatchRedirector2 = $redirector_;
                    if (iPatchRedirector2 == null || !iPatchRedirector2.hasPatch((short) 1)) {
                        return;
                    }
                    iPatchRedirector2.redirect((short) 1, (Object) this, (Object) QQEmoticonPanelLinearLayoutHelper.this);
                }

                @Override // kotlin.jvm.functions.Function0
                public Unit invoke() {
                    IPatchRedirector iPatchRedirector2 = $redirector_;
                    if (iPatchRedirector2 != null && iPatchRedirector2.hasPatch((short) 2)) {
                        return (Unit) iPatchRedirector2.redirect((short) 2, (Object) this);
                    }
                    QLog.i("EmotionPanelLinearLayout", 1, "showUniPopUpPreview did dismiss");
                    QQEmoticonPanelLinearLayoutHelper.this.stopSoundEmotionIfNeed();
                    return Unit.INSTANCE;
                }
            });
        }
        sVarD = UniPopupPresets.f444243a.a(xVar, new Function0<Unit>(view, xVar) { // from class: com.tencent.mobileqq.emoticonview.QQEmoticonPanelLinearLayoutHelper.1
            static IPatchRedirector $redirector_;
            final /* synthetic */ View val$anchor;
            final /* synthetic */ com.tencent.qqnt.emotion.widget.x val$preview;

            {
                this.val$anchor = view;
                this.val$preview = xVar;
                IPatchRedirector iPatchRedirector2 = $redirector_;
                if (iPatchRedirector2 == null || !iPatchRedirector2.hasPatch((short) 1)) {
                    return;
                }
                iPatchRedirector2.redirect((short) 1, this, QQEmoticonPanelLinearLayoutHelper.this, view, xVar);
            }

            @Override // kotlin.jvm.functions.Function0
            public Unit invoke() {
                IPatchRedirector iPatchRedirector2 = $redirector_;
                if (iPatchRedirector2 != null && iPatchRedirector2.hasPatch((short) 2)) {
                    return (Unit) iPatchRedirector2.redirect((short) 2, (Object) this);
                }
                QLog.i("EmotionPanelLinearLayout", 1, "showUniPopUpPreview A onMoveToFront");
                QQEmoticonPanelLinearLayoutHelper.this.reportLongPressEmoji(UniPopupAction.MOVE_TO_FRONT, this.val$anchor);
                if (!NetworkUtil.isNetworkAvailable()) {
                    QQEmoticonPanelLinearLayoutHelper.this.showNetworkAlert();
                    return Unit.INSTANCE;
                }
                EmoticonMainPanel emoticonMainPanel = (EmoticonMainPanel) ((IEmosmService) QRoute.api(IEmosmService.class)).tryGetEmoticonMainPanel(QQEmoticonPanelLinearLayoutHelper.this.mInteractionListener);
                if (emoticonMainPanel == null) {
                    return Unit.INSTANCE;
                }
                if (emoticonMainPanel.isShown() && (this.val$preview.c() instanceof EmoticonInfo)) {
                    AppRuntime appRuntimePeekAppRuntime = MobileQQ.sMobileQQ.peekAppRuntime();
                    if (!(appRuntimePeekAppRuntime instanceof BaseQQAppInterface)) {
                        return Unit.INSTANCE;
                    }
                    BaseQQAppInterface baseQQAppInterface = (BaseQQAppInterface) appRuntimePeekAppRuntime;
                    List<CustomEmotionData> emoticonDataList = ((IFavroamingDBManagerService) baseQQAppInterface.getRuntimeService(IFavroamingDBManagerService.class)).getEmoticonDataList();
                    EmoticonInfo emoticonInfo = (EmoticonInfo) this.val$preview.c();
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList arrayList4 = new ArrayList();
                    if (emoticonDataList != null) {
                        for (CustomEmotionData customEmotionData : emoticonDataList) {
                            if (customEmotionData.emoId == emoticonInfo.emoId) {
                                if (!TextUtils.isEmpty(customEmotionData.resid)) {
                                    arrayList3.add(customEmotionData.resid);
                                }
                                arrayList4.add(customEmotionData);
                                break;
                            }
                        }
                    }
                    if (arrayList3.isEmpty()) {
                        return Unit.INSTANCE;
                    }
                    emoticonMainPanel.tryToMoveEmotion(arrayList3);
                    IFavroamingDBManagerService iFavroamingDBManagerService = (IFavroamingDBManagerService) baseQQAppInterface.getRuntimeService(IFavroamingDBManagerService.class);
                    int size = arrayList4.size();
                    Iterator<CustomEmotionData> it = emoticonDataList.iterator();
                    int i16 = 1;
                    while (it.hasNext()) {
                        int i17 = it.next().emoId;
                        if (i16 < i17) {
                            i16 = i17;
                        }
                    }
                    if (size > 0) {
                        for (int i18 = size - 1; i18 >= 0; i18--) {
                            CustomEmotionData customEmotionData2 = (CustomEmotionData) arrayList4.get(i18);
                            iFavroamingDBManagerService.deleteCustomEmotion(customEmotionData2);
                            CustomEmotionData customEmotionDataCloneEmotionData = customEmotionData2.cloneEmotionData(customEmotionData2);
                            i16++;
                            customEmotionDataCloneEmotionData.emoId = i16;
                            iFavroamingDBManagerService.insertCustomEmotion(customEmotionDataCloneEmotionData);
                        }
                        iFavroamingDBManagerService.trimCache();
                    }
                }
                return Unit.INSTANCE;
            }
        }, new Function0<Unit>(view) { // from class: com.tencent.mobileqq.emoticonview.QQEmoticonPanelLinearLayoutHelper.2
            static IPatchRedirector $redirector_;
            final /* synthetic */ View val$anchor;

            {
                this.val$anchor = view;
                IPatchRedirector iPatchRedirector2 = $redirector_;
                if (iPatchRedirector2 == null || !iPatchRedirector2.hasPatch((short) 1)) {
                    return;
                }
                iPatchRedirector2.redirect((short) 1, (Object) this, (Object) QQEmoticonPanelLinearLayoutHelper.this, (Object) view);
            }

            @Override // kotlin.jvm.functions.Function0
            public Unit invoke() {
                IPatchRedirector iPatchRedirector2 = $redirector_;
                if (iPatchRedirector2 != null && iPatchRedirector2.hasPatch((short) 2)) {
                    return (Unit) iPatchRedirector2.redirect((short) 2, (Object) this);
                }
                QQEmoticonPanelLinearLayoutHelper.this.reportLongPressEmoji(UniPopupAction.PENDING_DELETE, this.val$anchor);
                return Unit.INSTANCE;
            }
        }, new Function0<Unit>(view, xVar) { // from class: com.tencent.mobileqq.emoticonview.QQEmoticonPanelLinearLayoutHelper.3
            static IPatchRedirector $redirector_;
            final /* synthetic */ View val$anchor;
            final /* synthetic */ com.tencent.qqnt.emotion.widget.x val$preview;

            {
                this.val$anchor = view;
                this.val$preview = xVar;
                IPatchRedirector iPatchRedirector2 = $redirector_;
                if (iPatchRedirector2 == null || !iPatchRedirector2.hasPatch((short) 1)) {
                    return;
                }
                iPatchRedirector2.redirect((short) 1, this, QQEmoticonPanelLinearLayoutHelper.this, view, xVar);
            }

            @Override // kotlin.jvm.functions.Function0
            public Unit invoke() {
                IPatchRedirector iPatchRedirector2 = $redirector_;
                if (iPatchRedirector2 != null && iPatchRedirector2.hasPatch((short) 2)) {
                    return (Unit) iPatchRedirector2.redirect((short) 2, (Object) this);
                }
                QLog.i("EmotionPanelLinearLayout", 1, "showUniPopUpPreview A onConfirmDelete");
                QQEmoticonPanelLinearLayoutHelper.this.reportLongPressEmoji(UniPopupAction.CONFIRM_DELETE, this.val$anchor);
                if (!NetworkUtil.isNetworkAvailable()) {
                    QQEmoticonPanelLinearLayoutHelper.this.showNetworkAlert();
                    return Unit.INSTANCE;
                }
                AppRuntime appRuntimePeekAppRuntime = MobileQQ.sMobileQQ.peekAppRuntime();
                if (!(appRuntimePeekAppRuntime instanceof BaseQQAppInterface)) {
                    return Unit.INSTANCE;
                }
                BaseQQAppInterface baseQQAppInterface = (BaseQQAppInterface) appRuntimePeekAppRuntime;
                List<CustomEmotionData> emoticonDataList = ((IFavroamingDBManagerService) baseQQAppInterface.getRuntimeService(IFavroamingDBManagerService.class)).getEmoticonDataList();
                EmoticonInfo emoticonInfo = (EmoticonInfo) this.val$preview.c();
                ArrayList arrayList3 = new ArrayList();
                if (emoticonDataList != null) {
                    for (CustomEmotionData customEmotionData : emoticonDataList) {
                        if (customEmotionData.emoId == emoticonInfo.emoId) {
                            if (!TextUtils.isEmpty(customEmotionData.resid)) {
                                arrayList3.add(customEmotionData.resid);
                                break;
                            }
                            break;
                        }
                    }
                }
                if (arrayList3.isEmpty()) {
                    return Unit.INSTANCE;
                }
                EmoticonMainPanel emoticonMainPanel = (EmoticonMainPanel) ((IEmosmService) QRoute.api(IEmosmService.class)).tryGetEmoticonMainPanel(QQEmoticonPanelLinearLayoutHelper.this.mInteractionListener);
                if (emoticonMainPanel == null) {
                    return Unit.INSTANCE;
                }
                emoticonMainPanel.tryToDeleteEmotion(arrayList3);
                QLog.d("EmotionPanelLinearLayout", 2, "showUniPopUpPreview start delfavdelResid=" + arrayList3.toString());
                QQEmoticonPanelLinearLayoutHelper.this.doDelEmotionHandleVipComic((IVipComicMqqManagerService) baseQQAppInterface.getRuntimeService(IVipComicMqqManagerService.class), emoticonInfo);
                return Unit.INSTANCE;
            }
        });
        bVar = new com.tencent.qqnt.emotion.widget.b(null, null, null, null, null, null, null, null, null, null, Integer.valueOf(com.tencent.mobileqq.EmotionUtils.a(164.0f, context.getResources())), Integer.valueOf(com.tencent.mobileqq.EmotionUtils.a(210.0f, context.getResources())), null, null);
        sVar = sVarD;
        QLog.i("EmotionPanelLinearLayout", 1, "showUniPopUpPreview start did showType:" + templateTypeD + " panelType:" + this.panelType);
        UniPopupHelper.f444236a.l(context, view, bVar, sVar, false, num, true, new Function0<Unit>() { // from class: com.tencent.mobileqq.emoticonview.QQEmoticonPanelLinearLayoutHelper.10
            static IPatchRedirector $redirector_;

            {
                IPatchRedirector iPatchRedirector2 = $redirector_;
                if (iPatchRedirector2 == null || !iPatchRedirector2.hasPatch((short) 1)) {
                    return;
                }
                iPatchRedirector2.redirect((short) 1, (Object) this, (Object) QQEmoticonPanelLinearLayoutHelper.this);
            }

            @Override // kotlin.jvm.functions.Function0
            public Unit invoke() {
                IPatchRedirector iPatchRedirector2 = $redirector_;
                if (iPatchRedirector2 != null && iPatchRedirector2.hasPatch((short) 2)) {
                    return (Unit) iPatchRedirector2.redirect((short) 2, (Object) this);
                }
                QLog.i("EmotionPanelLinearLayout", 1, "showUniPopUpPreview did dismiss");
                QQEmoticonPanelLinearLayoutHelper.this.stopSoundEmotionIfNeed();
                return Unit.INSTANCE;
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:68:0x0193  */
    void showUniPopupEmo(View view, EmoticonInfo emoticonInfo) {
        TextView textView;
        EmoticonManagerServiceProxy emoticonManagerServiceProxy;
        EmoticonPackage emoticonPackageSyncFindEmoticonPackageById;
        if (view == null || emoticonInfo == null) {
            QLog.e("EmotionPanelLinearLayout", 1, "showUniPopupEmo view or info = null");
            return;
        }
        QLog.i("EmotionPanelLinearLayout", 1, "showUniPopupEmo start preparing");
        float f16 = getContext().getResources().getDisplayMetrics().density;
        this.isDiyEmotion = false;
        this.isSoundEmotion = false;
        this.stickerMode = false;
        this.showSticker = false;
        this.mEmocInfo = emoticonInfo;
        boolean z16 = emoticonInfo instanceof PicEmoticonInfo;
        if (z16) {
            PicEmoticonInfo picEmoticonInfo = (PicEmoticonInfo) emoticonInfo;
            if (picEmoticonInfo.emoticon != null && (emoticonManagerServiceProxy = (EmoticonManagerServiceProxy) this.mApp.getRuntimeService(IEmoticonManagerService.class)) != null && (emoticonPackageSyncFindEmoticonPackageById = emoticonManagerServiceProxy.syncFindEmoticonPackageById(picEmoticonInfo.emoticon.epId)) != null) {
                int i16 = emoticonPackageSyncFindEmoticonPackageById.subType;
                if (i16 == 4) {
                    this.isDiyEmotion = true;
                } else if (i16 == 1) {
                    this.isSoundEmotion = true;
                }
            }
            if (QLog.isColorLevel()) {
                QLog.i("EmotionPanelLinearLayout", 2, "showUniPopupEmo, PicEmoticonInfo isDiyEmotion = " + this.isDiyEmotion + " isSoundEmotion = " + this.isSoundEmotion);
            }
        }
        int i17 = (int) (110.0f * f16);
        Drawable drawableI = com.tencent.mobileqq.esemoticonservice.panel.helper.t.i(this.context, this.density, emoticonInfo, i17, i17);
        if (emoticonInfo instanceof CameraEmoticonInfo) {
            this.isSelfieFaceEmotion = true;
        }
        if (drawableI == null) {
            QLog.e("EmotionPanelLinearLayout", 1, "showUniPopupEmo drawable = null");
            return;
        }
        view.getGlobalVisibleRect(tmp);
        int i18 = emoticonInfo.type;
        if (this.mRootView == null || this.isDiyEmotion || this.isSelfieFaceEmotion || !((IEmosmService) QRoute.api(IEmosmService.class)).getEmojiStickerSwitch(this.mSessionType)) {
            if (this.mWindowContent == null) {
                this.mWindowContent = new FrameLayout(getContext());
                StickerFrameLayout stickerFrameLayout = new StickerFrameLayout(getContext());
                this.mPopupEmo = stickerFrameLayout;
                stickerFrameLayout.setTag(emoticonInfo);
                URLImageView uRLImageView = new URLImageView(getContext());
                this.mPopupEmoImage = uRLImageView;
                uRLImageView.setAdjustViewBounds(false);
                this.mPopupEmoImage.setScaleType(ImageView.ScaleType.FIT_CENTER);
                IPanelInteractionListener iPanelInteractionListener = this.mInteractionListener;
                if (iPanelInteractionListener == null || !iPanelInteractionListener.isShowEmoTitleInPreview(emoticonInfo, this.showDescribeInPreview)) {
                    this.mPopupEmo.addView(this.mPopupEmoImage);
                    this.mEmoTitleTv = null;
                    this.mArrowImageView = null;
                } else {
                    addEmoTitleLayout(emoticonInfo, f16);
                }
                this.mWindowContent.addView(this.mPopupEmo);
            }
            TextView textView2 = this.mEmoTitleTv;
            if (textView2 != null) {
                textView2.setText(EmoticonUtils.getSystemAndEmojiEmoticonName(emoticonInfo));
            }
        } else if (this.mRootView.findViewById(R.id.gne) != null) {
            this.isPreviewShowPoping = true;
            return;
        }
        if (this.mPopupEmo == null) {
            QLog.e("EmotionPanelLinearLayout", 1, "showUniPopupEmo mPopupEmo = null");
            return;
        }
        if (emoticonInfo instanceof FavoriteEmoticonInfo) {
            Option option = emoticonInfo.getOption();
            if (option != null) {
                option.setTargetView(this.mPopupEmoImage);
                ((IPicAIOApi) QRoute.api(IPicAIOApi.class)).loadPic(option, new ap());
            }
            if (emoticonInfo instanceof FavoriteLottieEmoticonInfo) {
                FavoriteLottieEmoticonInfo favoriteLottieEmoticonInfo = (FavoriteLottieEmoticonInfo) emoticonInfo;
                if (TextUtils.equals(favoriteLottieEmoticonInfo.getEid(), FavoriteEmotionAdapter.LOTTIE_MAGIC_FACE_DICE_EMO_ID) || TextUtils.equals(favoriteLottieEmoticonInfo.getEid(), FavoriteEmotionAdapter.LOTTIE_MAGIC_FACE_RTH_EMO_ID)) {
                    showUniPopUpPreview(this.context, view, new com.tencent.qqnt.emotion.widget.x(UniPreviewType.IMAGE, TemplateType.D, drawableI, "收藏表情", emoticonInfo), 0);
                } else {
                    showUniPopUpPreview(this.context, view, new com.tencent.qqnt.emotion.widget.x(UniPreviewType.IMAGE, TemplateType.A, drawableI, "收藏表情", emoticonInfo), null);
                }
            } else {
                showUniPopUpPreview(this.context, view, new com.tencent.qqnt.emotion.widget.x(UniPreviewType.IMAGE, TemplateType.A, drawableI, "收藏表情", emoticonInfo), null);
            }
            ReportController.j(null, "CliOper", "", "", "ep_mall", "ep_preview", 0, 0, "", "", "", "");
        } else if (emoticonInfo instanceof AIEmoticonInfo) {
            Option option2 = emoticonInfo.getOption();
            if (option2 != null) {
                option2.setTargetView(this.mPopupEmoImage);
                ((IPicAIOApi) QRoute.api(IPicAIOApi.class)).loadPic(option2, new aq());
            }
            showUniPopUpPreview(this.context, view, new com.tencent.qqnt.emotion.widget.x(UniPreviewType.IMAGE, TemplateType.D, drawableI, "AI表情", emoticonInfo), 0);
            ReportController.j(null, "CliOper", "", "", "ep_mall", "ep_preview", 0, 0, "", "", "", "");
        } else if (z16) {
            if (emoticonInfo.srcType == 2) {
                showUniPopUpPreview(this.context, view, new com.tencent.qqnt.emotion.widget.x(UniPreviewType.IMAGE, TemplateType.A, drawableI, "收藏表情", emoticonInfo), null);
            } else {
                showUniPopUpPreview(this.context, view, TextUtils.isEmpty(emoticonInfo.getName()) ? new com.tencent.qqnt.emotion.widget.x(UniPreviewType.IMAGE, TemplateType.D, drawableI, "", emoticonInfo) : new com.tencent.qqnt.emotion.widget.x(UniPreviewType.IMAGE, TemplateType.B, drawableI, emoticonInfo.getName(), emoticonInfo), null);
                ReportController.j(null, "CliOper", "", "", "ep_mall", "ep_preview", 0, 0, "", "", "", "");
            }
        } else if (emoticonInfo instanceof HotPicSearchEmoticonInfo) {
            showUniPopUpPreview(this.context, view, new com.tencent.qqnt.emotion.widget.x(UniPreviewType.IMAGE, TemplateType.B, drawableI, "", emoticonInfo), null);
        } else if (emoticonInfo instanceof ExtAniStickerEmoticonInfo) {
            showUniPopUpPreview(this.context, view, new com.tencent.qqnt.emotion.widget.x(UniPreviewType.IMAGE, TemplateType.B, drawableI, EmoticonUtils.getSystemAndEmojiEmoticonName(emoticonInfo), emoticonInfo), 0);
        } else if (emoticonInfo instanceof AIAvatarEmoticonInfo) {
            Option option3 = emoticonInfo.getOption();
            showUniPopUpPreview(this.context, view, new com.tencent.qqnt.emotion.widget.x(UniPreviewType.IMAGE, TemplateType.D, option3 != null ? option3 : drawableI, "虚拟形象动作表情", emoticonInfo), 0);
        } else {
            this.mPopupEmoImage.setImageDrawable(drawableI);
            int i19 = (int) (5.0f * f16);
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.mPopupEmoImage.getLayoutParams();
            if (i18 == 1 || i18 == 2 || i18 == 7 || i18 == 10) {
                IPanelInteractionListener iPanelInteractionListener2 = this.mInteractionListener;
                if (iPanelInteractionListener2 == null || !iPanelInteractionListener2.isShowEmoTitleInPreview(emoticonInfo, this.showDescribeInPreview)) {
                    int i26 = (int) (28.0f * f16);
                    layoutParams.width = i26;
                    layoutParams.height = i26;
                    this.mPopupEmo.setPadding(i19, i19, i19, i19);
                    this.mPopupEmo.setBackgroundResource(R.drawable.nta);
                } else {
                    int i27 = (int) (30.0f * f16);
                    layoutParams.width = i27;
                    layoutParams.height = i27;
                    if (this.mShowEmoRlyt != null && (textView = this.mEmoTitleTv) != null && this.mArrowImageView != null) {
                        textView.setVisibility(0);
                        this.mArrowImageView.setVisibility(0);
                        this.mShowEmoRlyt.setBackgroundResource(R.drawable.bjy);
                        if (QLog.isColorLevel()) {
                            QLog.d("EmotionPanelLinearLayout", 4, "emo title is visible");
                        }
                    }
                }
                layoutParams.bottomMargin = (int) (f16 * 4.0f);
                layoutParams.addRule(14);
                layoutParams.addRule(15);
                showUniPopUpPreview(this.context, view, new com.tencent.qqnt.emotion.widget.x(UniPreviewType.EMOJI, TemplateType.C, drawableI, EmoticonUtils.getSystemAndEmojiEmoticonName(emoticonInfo), emoticonInfo), 0);
            } else {
                showUniPopUpPreview(this.context, view, new com.tencent.qqnt.emotion.widget.x(UniPreviewType.IMAGE, TemplateType.D, drawableI, "", emoticonInfo), null);
                ReportController.j(null, "CliOper", "", "", "ep_mall", "ep_preview", 0, 0, "", "", "", "");
            }
        }
        EmoticonInfo emoticonInfo2 = this.mPointInfo;
        this.mPointInfo = emoticonInfo;
        if (emoticonInfo2 != null && emoticonInfo2.type == 6 && (emoticonInfo2 instanceof PicEmoticonInfo) && this.player != null) {
            stopSoundEmotionIfNeed();
        }
        if (emoticonInfo.type == 6 && z16 && (drawableI instanceof URLDrawable)) {
            PicEmoticonInfo picEmoticonInfo2 = (PicEmoticonInfo) emoticonInfo;
            if (picEmoticonInfo2.isSound()) {
                String strReplace = MarketFaceConstants.emoticonSoundPath.replace("[epId]", picEmoticonInfo2.emoticon.epId).replace("[eId]", picEmoticonInfo2.emoticon.eId);
                if (this.player == null) {
                    this.player = new AudioPlayer(getContext(), null);
                }
                this.player.B(5);
                this.player.u(strReplace);
                EmotionUtils.startSoundDrawablePlay((URLDrawable) drawableI);
            }
            Emoticon emoticon = picEmoticonInfo2.emoticon;
            if (2 == emoticon.jobType) {
                ReportController.j(null, "CliOper", "", "", "MbYulan", "MbChangan", 0, 0, emoticon.epId, "", "", "");
            }
            if (picEmoticonInfo2.isNewSoundType()) {
                Emoticon emoticon2 = picEmoticonInfo2.emoticon;
                EmoticonOperateReport.reportNewSoundEvent(null, "0X800A938", -1, emoticon2 != null ? emoticon2.epId : "");
            }
        }
        if (emoticonInfo instanceof SystemAndEmojiEmoticonInfo) {
            SystemAndEmojiEmoticonInfo systemAndEmojiEmoticonInfo = (SystemAndEmojiEmoticonInfo) emoticonInfo;
            if (BaseApplication.getContext() != null) {
                AppRuntime appRuntimePeekAppRuntime = MobileQQ.sMobileQQ.peekAppRuntime();
                if (appRuntimePeekAppRuntime instanceof BaseQQAppInterface) {
                    BaseQQAppInterface baseQQAppInterface = (BaseQQAppInterface) appRuntimePeekAppRuntime;
                    if (com.tencent.mobileqq.text.TextUtils.isApolloEmoticon(systemAndEmojiEmoticonInfo.code)) {
                        IPanelInteractionListener iPanelInteractionListener3 = this.mInteractionListener;
                        VasVipUtils.reportClickEventTo644(baseQQAppInterface, "cmshow", "Apollo", "0X800812D", iPanelInteractionListener3 != null ? iPanelInteractionListener3.getCurType() : -1, 0, String.valueOf(systemAndEmojiEmoticonInfo.code), "0");
                    }
                }
            }
        }
        EmoticonCallback emoticonCallback = this.callback;
        if (emoticonCallback != null) {
            emoticonCallback.onShowPopup(emoticonInfo2, emoticonInfo, drawableI);
        }
    }

    public void stopSoundEmotionIfNeed() {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector != null && iPatchRedirector.hasPatch((short) 20)) {
            iPatchRedirector.redirect((short) 20, (Object) this);
        } else {
            if (this.player == null) {
                return;
            }
            QLog.i("EmotionPanelLinearLayout", 1, "stopSoundEmotionIfNeed");
            this.player.stop();
        }
    }
}
