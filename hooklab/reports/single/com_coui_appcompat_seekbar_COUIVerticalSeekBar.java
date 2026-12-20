package com.coui.appcompat.seekbar;

import android.animation.Animator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.Interpolator;
import android.widget.AbsSeekBar;
import androidx.appcompat.graphics.drawable.DrawerArrowDrawable$$ExternalSyntheticOutline0;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.slice.widget.RowView$$ExternalSyntheticOutline0;
import com.android.mechanics.effects.VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.coui.appcompat.animation.COUIMoveEaseInterpolator;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.log.COUILog;
import com.coui.appcompat.roundcorner.RoundCornerUtil;
import com.coui.appcompat.version.COUIVersionUtil;
import com.coui.appcompat.vibrateutil.VibrateUtils;
import com.facebook.rebound.Spring;
import com.facebook.rebound.SpringConfig;
import com.facebook.rebound.SpringListener;
import com.facebook.rebound.SpringSystem;
import com.oplus.graphics.OplusCanvas;
import com.oplus.graphics.OplusPath;
import com.oplus.graphics.OplusPathAdapter;
import com.oplus.os.LinearmotorVibrator;
import com.oplus.physicsengine.engine.AnimationListener;
import com.oplus.physicsengine.engine.AnimationUpdateListener;
import com.oplus.physicsengine.engine.BaseBehavior;
import com.oplus.physicsengine.engine.FlingBehavior;
import com.oplus.physicsengine.engine.FloatValueHolder;
import com.oplus.physicsengine.engine.PhysicalAnimator;
import com.oplus.systemui.volume.OplusVolumeSeekBar;
import com.support.seekbar.R$styleable;
import java.lang.invoke.VarHandle;
import java.text.NumberFormat;
import java.util.LinkedList;
import java.util.Locale;
import java.util.Queue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: go/retraceme ac85d5f01262ee281400f29579dd7f85ac886d644225340b0a4f3cb558028215 */
/* JADX INFO: loaded from: classes3.dex */
public class COUIVerticalSeekBar extends AbsSeekBar implements AnimationListener, AnimationUpdateListener {
    public int mBackgroundColor;
    public ColorStateList mBackgroundColorStateList;
    public float mBackgroundEnlargeScale;
    public final Paint mBackgroundPaint;
    public final Path mBackgroundPath;
    public OplusPathAdapter mBackgroundPathAdapter;
    public float mBackgroundRadius;
    public final float mBackgroundRadiusEnlargeScale;
    public final Rect mBackgroundRect;
    public float mBackgroundRoundCornerWeight;
    public float mBackgroundWidth;
    public ValueAnimator mButtonDeformationAnimator;
    public Locale mCachedLocale;
    public ValueAnimator mClickAnimator;
    public final Path mClipProgressPath;
    public final Rect mClipProgressRect;
    public float mCurBackgroundRadius;
    public float mCurBackgroundWidth;
    public float mCurBottomDeformationValue;
    public float mCurPaddingVertical;
    public float mCurProgressRadius;
    public float mCurProgressWidth;
    public float mCurTopDeformationValue;
    public float mCustomProgressAnimDuration;
    public Interpolator mCustomProgressAnimInterpolator;
    public float mDamping;
    public final float mDefaultPaddingVertical;
    public boolean mEnableAdaptiveVibrator;
    public boolean mEnableCustomEnlarge;
    public boolean mEnableVibrator;
    public ValueAnimator mEnlargeAnimator;
    public float mFastMoveScaleOffsetY;
    public Spring mFastMoveSpring;
    public final SpringConfig mFastMoveSpringConfig;
    public FlingBehavior mFlingBehavior;
    public final float mFlingDampingRatio;
    public final float mFlingFrequency;
    public float mFlingLinearDamping;
    public FloatValueHolder mFlingValueHolder;
    public float mFlingVelocity;
    public final Paint.FontMetricsInt mFmi;
    public boolean mHasEnlarge;
    public boolean mHasMotorVibrator;
    public float mHeightBottomDeformedDownValue;
    public float mHeightBottomDeformedUpValue;
    public float mHeightTopDeformedDownValue;
    public float mHeightTopDeformedUpValue;
    public boolean mHistoryLogEnable;
    public final Queue mHistoryLogQueue;
    public float mHistorySeekBarHeight;
    public Drawable mInactiveTrackDrawable;
    public int mIncrement;
    public boolean mIsDragging;
    public boolean mIsPhysicsEnable;
    public final boolean mIsProgressFull;
    public boolean mIsSupportDeformation;
    public final boolean mIsSupportSmoothRoundCorner;
    public float mLastPixelPhysicalSize;
    public int mLastProgress;
    public float mLastY;
    public Object mLinearMotorVibrator;
    public int mMax;
    public float mMaxBottomHeightDeformedValue;
    public int mMaxBottomMovingDistance;
    public final int mMaxHeight;
    public float mMaxTopHeightDeformedValue;
    public int mMaxTopMovingDistance;
    public float mMaxWidthDeformedValue;
    public int mMin;
    public int mMoveType;
    public int mOldProgress;
    public OnDeformedListener mOnDeformedListener;
    public OnSeekBarChangeListener mOnSeekBarChangeListener;
    public float mPaddingVertical;
    public NumberFormat mPercentFormat;
    public PhysicalAnimator mPhysicalAnimator;
    public float mPixPerProgress;
    public int mProgress;
    public int mProgressColor;
    public ColorStateList mProgressColorStateList;
    public float mProgressEnlargeScale;
    public OplusPathAdapter mProgressInnerPathAdapter;
    public final Path mProgressInnerSmoothPath;
    public final Paint mProgressPaint;
    public OplusPathAdapter mProgressPathAdapter;
    public float mProgressRadius;
    public float mProgressRadiusEnlargeScale;
    public final Rect mProgressRect;
    public float mProgressRoundCornerWeight;
    public float mProgressWidth;
    public int mRealProgress;
    public final int mRefreshStyle;
    public ValueAnimator mReleaseAnimator;
    public float mScale;
    public final String mSeekBarRoleDescription;
    public final int mSeekbarMinWidth;
    public boolean mShowProgress;
    public boolean mShowText;
    public boolean mShowTextShadow;
    public final boolean mShowThumb;
    public final int mSmoothStyleType;
    public boolean mStartDragging;
    public int mTextColor;
    public String mTextContent;
    public final TextDrawable mTextDrawable;
    public float mTextMarginTop;
    public final TextPaint mTextPaint;
    public Bitmap mThumbBitmap;
    public int mThumbColor;
    public ColorStateList mThumbColorStateList;
    public float mThumbOutRadius;
    public float mThumbOutRoundCornerWeight;
    public float mThumbOutWidth;
    public final Paint mThumbPaint;
    public OplusPathAdapter mThumbPathAdapter;
    public float mThumbPosition;
    public final Path mThumbSmoothPath;
    public final RectF mTmpRectF;
    public float mTouchDownY;
    public ValueAnimator mTouchEnlargeAnimator;
    public ValueAnimator mTouchReleaseAnimator;
    public final int mTouchSlop;
    public VelocityTracker mVelocityTracker;
    public float mVerticalPaddingScale;
    public ExecutorService mVibratorExecutor;
    public float mWidthDeformedValue;
    public static final COUIMoveEaseInterpolator THUMB_ANIMATE_INTERPOLATOR = new COUIMoveEaseInterpolator();
    public static final COUIEaseInterpolator PROGRESS_SCALE_INTERPOLATOR = new COUIEaseInterpolator();

    /* JADX INFO: renamed from: com.coui.appcompat.seekbar.COUIVerticalSeekBar$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme ac85d5f01262ee281400f29579dd7f85ac886d644225340b0a4f3cb558028215 */
    public final class AnonymousClass2 implements SpringListener {
        public /* synthetic */ COUIVerticalSeekBar this$0;

        @Override // com.facebook.rebound.SpringListener
        public final void onSpringActivate(Spring spring) {
        }

        @Override // com.facebook.rebound.SpringListener
        public final void onSpringAtRest(Spring spring) {
        }

        @Override // com.facebook.rebound.SpringListener
        public final void onSpringEndStateChange(Spring spring) {
        }

        @Override // com.facebook.rebound.SpringListener
        public final void onSpringUpdate(Spring spring) {
            COUIVerticalSeekBar cOUIVerticalSeekBar = this.this$0;
            if (cOUIVerticalSeekBar.mFastMoveScaleOffsetY != spring.getEndValue()) {
                if (cOUIVerticalSeekBar.isEnabled()) {
                    cOUIVerticalSeekBar.mFastMoveScaleOffsetY = (float) spring.getCurrentValue();
                } else {
                    cOUIVerticalSeekBar.mFastMoveScaleOffsetY = 0.0f;
                }
                cOUIVerticalSeekBar.invalidate();
            }
        }
    }

    /* JADX INFO: renamed from: com.coui.appcompat.seekbar.COUIVerticalSeekBar$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme ac85d5f01262ee281400f29579dd7f85ac886d644225340b0a4f3cb558028215 */
    public final class AnonymousClass3 implements Animator.AnimatorListener {
        public /* synthetic */ COUIVerticalSeekBar this$0;
        public /* synthetic */ boolean val$isFromUser;

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            COUIVerticalSeekBar cOUIVerticalSeekBar = this.this$0;
            OnSeekBarChangeListener onSeekBarChangeListener = cOUIVerticalSeekBar.mOnSeekBarChangeListener;
            if (onSeekBarChangeListener != null) {
                onSeekBarChangeListener.onProgressChanged(cOUIVerticalSeekBar, cOUIVerticalSeekBar.mRealProgress, this.val$isFromUser);
            }
            COUIVerticalSeekBar cOUIVerticalSeekBar2 = this.this$0;
            if (this.val$isFromUser) {
                cOUIVerticalSeekBar2.mIsDragging = false;
                cOUIVerticalSeekBar2.mStartDragging = false;
                OnSeekBarChangeListener onSeekBarChangeListener2 = cOUIVerticalSeekBar2.mOnSeekBarChangeListener;
                if (onSeekBarChangeListener2 != null) {
                    onSeekBarChangeListener2.onStopTrackingTouch(cOUIVerticalSeekBar2);
                }
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            COUIVerticalSeekBar cOUIVerticalSeekBar = this.this$0;
            OnSeekBarChangeListener onSeekBarChangeListener = cOUIVerticalSeekBar.mOnSeekBarChangeListener;
            if (onSeekBarChangeListener != null) {
                onSeekBarChangeListener.onProgressChanged(cOUIVerticalSeekBar, cOUIVerticalSeekBar.mRealProgress, this.val$isFromUser);
            }
            COUIVerticalSeekBar cOUIVerticalSeekBar2 = this.this$0;
            if (this.val$isFromUser) {
                cOUIVerticalSeekBar2.mIsDragging = false;
                cOUIVerticalSeekBar2.mStartDragging = false;
                OnSeekBarChangeListener onSeekBarChangeListener2 = cOUIVerticalSeekBar2.mOnSeekBarChangeListener;
                if (onSeekBarChangeListener2 != null) {
                    onSeekBarChangeListener2.onStopTrackingTouch(cOUIVerticalSeekBar2);
                }
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            COUIVerticalSeekBar cOUIVerticalSeekBar = this.this$0;
            if (this.val$isFromUser) {
                cOUIVerticalSeekBar.mIsDragging = true;
                cOUIVerticalSeekBar.mStartDragging = true;
                OnSeekBarChangeListener onSeekBarChangeListener = cOUIVerticalSeekBar.mOnSeekBarChangeListener;
                if (onSeekBarChangeListener != null) {
                    onSeekBarChangeListener.onStartTrackingTouch(cOUIVerticalSeekBar);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.coui.appcompat.seekbar.COUIVerticalSeekBar$4, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme ac85d5f01262ee281400f29579dd7f85ac886d644225340b0a4f3cb558028215 */
    public final class AnonymousClass4 implements Animator.AnimatorListener {
        public /* synthetic */ OplusVolumeSeekBar this$0;

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            this.this$0.mHasEnlarge = true;
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
        }
    }

    /* JADX INFO: renamed from: com.coui.appcompat.seekbar.COUIVerticalSeekBar$5, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme ac85d5f01262ee281400f29579dd7f85ac886d644225340b0a4f3cb558028215 */
    public final class AnonymousClass5 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ COUIVerticalSeekBar this$0;

        public /* synthetic */ AnonymousClass5(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    COUIVerticalSeekBar cOUIVerticalSeekBar = this.this$0;
                    if (cOUIVerticalSeekBar.mIsDragging) {
                        cOUIVerticalSeekBar.performHapticFeedback(305, 0);
                    }
                    break;
                default:
                    COUIVerticalSeekBar cOUIVerticalSeekBar2 = this.this$0;
                    if (cOUIVerticalSeekBar2.mIsDragging) {
                        LinearmotorVibrator linearmotorVibrator = (LinearmotorVibrator) cOUIVerticalSeekBar2.mLinearMotorVibrator;
                        int i = cOUIVerticalSeekBar2.mProgress;
                        int i2 = cOUIVerticalSeekBar2.mMin;
                        VibrateUtils.setLinearMotorVibratorStrength(linearmotorVibrator, 152, i - i2, cOUIVerticalSeekBar2.mMax - i2, 200, 2000);
                    }
                    break;
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme ac85d5f01262ee281400f29579dd7f85ac886d644225340b0a4f3cb558028215 */
    public interface OnDeformedListener {
        void onHeightDeformedChanged(float f, float f2);

        default void onScaleChanged(DeformedValueBean deformedValueBean) {
        }
    }

    /* JADX INFO: compiled from: go/retraceme ac85d5f01262ee281400f29579dd7f85ac886d644225340b0a4f3cb558028215 */
    public interface OnSeekBarChangeListener {
        void onProgressChanged(COUIVerticalSeekBar cOUIVerticalSeekBar, int i, boolean z);

        void onStartTrackingTouch(COUIVerticalSeekBar cOUIVerticalSeekBar);

        void onStopTrackingTouch(COUIVerticalSeekBar cOUIVerticalSeekBar);
    }

    /* JADX INFO: compiled from: go/retraceme ac85d5f01262ee281400f29579dd7f85ac886d644225340b0a4f3cb558028215 */
    public final class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new AnonymousClass1();
        public int mSaveProgress;

        /* JADX INFO: renamed from: com.coui.appcompat.seekbar.COUIVerticalSeekBar$SavedState$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme ac85d5f01262ee281400f29579dd7f85ac886d644225340b0a4f3cb558028215 */
        public final class AnonymousClass1 implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                SavedState savedState = new SavedState(parcel);
                savedState.mSaveProgress = parcel.readInt();
                return savedState;
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i) {
                return new SavedState[i];
            }
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.mSaveProgress);
        }
    }

    public static /* synthetic */ void $r8$lambda$62iRjWsF06s8u09LDk0zqg1Pjic(COUIVerticalSeekBar cOUIVerticalSeekBar, ValueAnimator valueAnimator) {
        cOUIVerticalSeekBar.setTouchScale(((Float) valueAnimator.getAnimatedValue("HOLDER_SCALE")).floatValue());
        cOUIVerticalSeekBar.setLocalProgress(cOUIVerticalSeekBar.getProgressLimit$1(Math.round((cOUIVerticalSeekBar.mMax - cOUIVerticalSeekBar.mMin) * cOUIVerticalSeekBar.mScale) + cOUIVerticalSeekBar.mMin));
        cOUIVerticalSeekBar.invalidate();
    }

    public COUIVerticalSeekBar(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.mSeekBarRoleDescription = getResources().getString(R.string.coui_seek_bar_role_description);
        this.mMax = 100;
        this.mMin = 0;
        this.mOldProgress = 0;
        this.mLastProgress = 0;
        this.mProgress = 0;
        this.mTouchSlop = 0;
        this.mCustomProgressAnimDuration = -1.0f;
        this.mScale = 0.0f;
        this.mShowProgress = false;
        this.mShowThumb = false;
        this.mEnableAdaptiveVibrator = true;
        this.mEnableVibrator = true;
        this.mHasMotorVibrator = true;
        this.mIsDragging = false;
        this.mIsSupportSmoothRoundCorner = false;
        this.mSmoothStyleType = RoundCornerUtil.getSmoothStyleType();
        this.mBackgroundColorStateList = null;
        this.mProgressColorStateList = null;
        this.mThumbColorStateList = null;
        this.mLinearMotorVibrator = null;
        this.mClipProgressPath = new Path();
        this.mClipProgressRect = new Rect();
        this.mProgressRect = new Rect();
        new Rect();
        this.mBackgroundRect = new Rect();
        this.mHasEnlarge = false;
        this.mIsProgressFull = false;
        this.mShowTextShadow = true;
        this.mCustomProgressAnimInterpolator = null;
        this.mIncrement = 1;
        this.mStartDragging = false;
        this.mMoveType = 1;
        this.mFastMoveSpringConfig = SpringConfig.fromOrigamiTensionAndFriction(500.0d, 30.0d);
        this.mDamping = 0.0f;
        this.mThumbPosition = 0.0f;
        this.mIsPhysicsEnable = false;
        this.mFlingVelocity = 0.0f;
        this.mFlingFrequency = 2.8f;
        this.mFlingDampingRatio = 1.0f;
        this.mFlingLinearDamping = 15.0f;
        this.mMaxTopMovingDistance = 30;
        this.mMaxBottomMovingDistance = 30;
        this.mMaxTopHeightDeformedValue = 28.5f;
        this.mMaxBottomHeightDeformedValue = 28.5f;
        this.mMaxWidthDeformedValue = 4.7f;
        this.mBackgroundPath = new Path();
        this.mTmpRectF = new RectF();
        this.mThumbSmoothPath = new Path();
        this.mProgressInnerSmoothPath = new Path();
        this.mHistoryLogQueue = new LinkedList();
        this.mHistoryLogEnable = true;
        if (attributeSet != null) {
            this.mRefreshStyle = attributeSet.getStyleAttribute();
        }
        if (this.mRefreshStyle == 0) {
            this.mRefreshStyle = i;
        }
        setForceDarkAllowed(false);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIVerticalSeekBar, i, i2);
        this.mEnableVibrator = typedArrayObtainStyledAttributes.getBoolean(9, true);
        this.mEnableAdaptiveVibrator = typedArrayObtainStyledAttributes.getBoolean(0, false);
        this.mIsPhysicsEnable = typedArrayObtainStyledAttributes.getBoolean(12, true);
        this.mShowProgress = typedArrayObtainStyledAttributes.getBoolean(22, true);
        this.mShowThumb = typedArrayObtainStyledAttributes.getBoolean(24, true);
        this.mIsProgressFull = typedArrayObtainStyledAttributes.getBoolean(15, false);
        this.mShowText = typedArrayObtainStyledAttributes.getBoolean(23, false);
        this.mIsSupportDeformation = typedArrayObtainStyledAttributes.getBoolean(8, false);
        this.mBackgroundColorStateList = typedArrayObtainStyledAttributes.getColorStateList(3);
        this.mProgressColorStateList = typedArrayObtainStyledAttributes.getColorStateList(13);
        this.mThumbColorStateList = typedArrayObtainStyledAttributes.getColorStateList(28);
        this.mTextColor = typedArrayObtainStyledAttributes.getColor(26, getResources().getColor(R.color.coui_seekbar_text_color));
        this.mBackgroundRadius = typedArrayObtainStyledAttributes.getDimension(5, getResources().getDimension(R.dimen.coui_seekbar_background_radius));
        this.mProgressRadius = typedArrayObtainStyledAttributes.getDimension(17, getResources().getDimension(R.dimen.coui_seekbar_progress_radius));
        this.mBackgroundRoundCornerWeight = typedArrayObtainStyledAttributes.getFloat(6, 0.0f);
        this.mProgressRoundCornerWeight = typedArrayObtainStyledAttributes.getFloat(19, 0.0f);
        float dimension = getResources().getDimension(R.dimen.coui_vertical_seekbar_progress_padding_vertical);
        this.mDefaultPaddingVertical = dimension;
        float dimension2 = typedArrayObtainStyledAttributes.getDimension(16, dimension);
        this.mPaddingVertical = dimension2;
        if (dimension2 == 0.0f) {
            this.mPaddingVertical = dimension;
        }
        this.mBackgroundWidth = typedArrayObtainStyledAttributes.getDimensionPixelSize(7, (int) (this.mBackgroundRadius * 2.0f));
        this.mProgressWidth = typedArrayObtainStyledAttributes.getDimensionPixelSize(21, (int) (this.mProgressRadius * 2.0f));
        this.mSeekbarMinWidth = typedArrayObtainStyledAttributes.getDimensionPixelOffset(11, getResources().getDimensionPixelSize(R.dimen.coui_vertical_seekbar_view_min_width));
        this.mMaxHeight = typedArrayObtainStyledAttributes.getDimensionPixelSize(10, 0);
        this.mBackgroundEnlargeScale = typedArrayObtainStyledAttributes.getFloat(1, 6.0f);
        this.mProgressEnlargeScale = typedArrayObtainStyledAttributes.getFloat(14, 4.0f);
        this.mBackgroundRadiusEnlargeScale = typedArrayObtainStyledAttributes.getFloat(2, this.mBackgroundEnlargeScale);
        this.mProgressRadiusEnlargeScale = typedArrayObtainStyledAttributes.getFloat(18, this.mProgressEnlargeScale);
        this.mTextContent = typedArrayObtainStyledAttributes.getString(25);
        this.mTextMarginTop = typedArrayObtainStyledAttributes.getDimension(27, getResources().getDimension(R.dimen.coui_vertical_seekbar_text_padding_top));
        typedArrayObtainStyledAttributes.recycle();
        this.mTextDrawable = new TextDrawable(getContext());
        this.mHasMotorVibrator = VibrateUtils.isLinearMotorVersion();
        this.mIsSupportSmoothRoundCorner = RoundCornerUtil.isVersionSupport();
        this.mBackgroundColor = getColor(this, this.mBackgroundColorStateList, getContext().getColor(R.color.coui_seekbar_background_color_normal));
        this.mProgressColor = getColor(this, this.mProgressColorStateList, getContext().getColor(R.color.coui_seekbar_progress_color_normal));
        this.mThumbColor = getColor(this, this.mThumbColorStateList, getContext().getColor(R.color.coui_seekbar_progress_color_normal));
        this.mTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        ViewCompat.setAccessibilityDelegate(this, new AccessibilityDelegateCompat() { // from class: com.coui.appcompat.seekbar.COUIVerticalSeekBar.1
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
                accessibilityNodeInfoCompat.addAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SET_PROGRESS);
                COUIVerticalSeekBar cOUIVerticalSeekBar = COUIVerticalSeekBar.this;
                accessibilityNodeInfoCompat.setRangeInfo(new AccessibilityNodeInfoCompat.RangeInfoCompat(AccessibilityNodeInfo.RangeInfo.obtain(1, cOUIVerticalSeekBar.getMin(), cOUIVerticalSeekBar.getMax(), cOUIVerticalSeekBar.getProgress())));
                accessibilityNodeInfoCompat.setRoleDescription(cOUIVerticalSeekBar.mSeekBarRoleDescription);
                accessibilityNodeInfoCompat.setStateDescription(COUIVerticalSeekBar.access$100(cOUIVerticalSeekBar, cOUIVerticalSeekBar.getProgress()));
                if (cOUIVerticalSeekBar.isEnabled()) {
                    int progress = cOUIVerticalSeekBar.getProgress();
                    if (progress > cOUIVerticalSeekBar.getMin()) {
                        accessibilityNodeInfoCompat.addAction(8192);
                    }
                    if (progress < cOUIVerticalSeekBar.getMax()) {
                        accessibilityNodeInfoCompat.addAction(4096);
                    }
                }
            }

            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final boolean performAccessibilityAction(View view, int i3, Bundle bundle) {
                COUIVerticalSeekBar cOUIVerticalSeekBar = COUIVerticalSeekBar.this;
                if (!cOUIVerticalSeekBar.isEnabled()) {
                    return false;
                }
                if (i3 == 4096) {
                    cOUIVerticalSeekBar.setProgress(cOUIVerticalSeekBar.getProgress() + cOUIVerticalSeekBar.mIncrement, false, true);
                    cOUIVerticalSeekBar.announceForAccessibility(COUIVerticalSeekBar.access$100(cOUIVerticalSeekBar, cOUIVerticalSeekBar.getProgress()));
                    return true;
                }
                if (i3 != 8192) {
                    return super.performAccessibilityAction(view, i3, bundle);
                }
                cOUIVerticalSeekBar.setProgress(cOUIVerticalSeekBar.getProgress() - cOUIVerticalSeekBar.mIncrement, false, true);
                cOUIVerticalSeekBar.announceForAccessibility(COUIVerticalSeekBar.access$100(cOUIVerticalSeekBar, cOUIVerticalSeekBar.getProgress()));
                return true;
            }
        });
        Paint paint = new Paint(1);
        paint.setDither(true);
        this.mBackgroundPaint = paint;
        Paint paint2 = new Paint(1);
        paint2.setDither(true);
        this.mProgressPaint = paint2;
        Paint paint3 = new Paint(1);
        paint3.setDither(true);
        this.mThumbPaint = paint3;
        TextPaint textPaint = new TextPaint(1);
        this.mTextPaint = textPaint;
        textPaint.setTextSize(getResources().getDimensionPixelSize(R.dimen.coui_seekbar_text_size));
        refreshTextColor();
        this.mTextPaint.setTypeface(Typeface.DEFAULT_BOLD);
        this.mFmi = this.mTextPaint.getFontMetricsInt();
        setThumbBitmap();
        ensureSize();
    }

    public static String access$100(COUIVerticalSeekBar cOUIVerticalSeekBar, int i) {
        Locale locale = cOUIVerticalSeekBar.getResources().getConfiguration().getLocales().get(0);
        if (locale != null && !locale.equals(cOUIVerticalSeekBar.mCachedLocale)) {
            cOUIVerticalSeekBar.mCachedLocale = locale;
            cOUIVerticalSeekBar.mPercentFormat = NumberFormat.getPercentInstance(locale);
        }
        NumberFormat numberFormat = cOUIVerticalSeekBar.mPercentFormat;
        if (numberFormat == null) {
            return Integer.toString(i);
        }
        float max = cOUIVerticalSeekBar.getMax();
        float min = cOUIVerticalSeekBar.getMin();
        float f = max - min;
        return numberFormat.format(f > 0.0f ? Math.max(0.0f, Math.min(1.0f, (i - min) / f)) : 0.0f);
    }

    public static void addOs16SmoothRoundRectToPath(OplusPathAdapter oplusPathAdapter, RectF rectF, float f, float f2, float f3) {
        if (COUIVersionUtil.getOSVersionCode() > 37) {
            oplusPathAdapter.addSmoothRoundRect(rectF, f, f, f3, Path.Direction.CCW);
        } else {
            oplusPathAdapter.addSmoothRoundRect(rectF, f, f2, Path.Direction.CCW);
        }
    }

    public static void cancelAnim(ValueAnimator valueAnimator) {
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            return;
        }
        valueAnimator.cancel();
    }

    public static float computeValue(double d, float f) {
        return (int) ((1.0d - Math.exp(d * (-11.5d))) * ((double) f));
    }

    private ValueAnimator getButtonDeformationAnimator() {
        ValueAnimator valueAnimator = new ValueAnimator();
        COUIVerticalSeekBar$$ExternalSyntheticLambda0 cOUIVerticalSeekBar$$ExternalSyntheticLambda0 = new COUIVerticalSeekBar$$ExternalSyntheticLambda0(0);
        cOUIVerticalSeekBar$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        valueAnimator.addUpdateListener(cOUIVerticalSeekBar$$ExternalSyntheticLambda0);
        return valueAnimator;
    }

    private float getDeformationFlingScale() {
        float f = this.mScale;
        if (f > 1.0f) {
            return ChangeSize$$ExternalSyntheticOutline0.m(f, 1.0f, 5.0f, 1.0f);
        }
        return f < 0.0f ? f / 5.0f : f;
    }

    private Spring getFastMoveSpring() {
        Spring spring = this.mFastMoveSpring;
        if (spring == null && spring == null) {
            SpringSystem springSystemCreate = SpringSystem.create();
            Spring spring2 = new Spring(springSystemCreate);
            springSystemCreate.registerSpring(spring2);
            this.mFastMoveSpring = spring2;
            spring2.setSpringConfig(this.mFastMoveSpringConfig);
            Spring spring3 = this.mFastMoveSpring;
            AnonymousClass2 anonymousClass2 = new AnonymousClass2();
            anonymousClass2.this$0 = this;
            VarHandle.storeStoreFence();
            spring3.addListener(anonymousClass2);
        }
        return this.mFastMoveSpring;
    }

    private float getHeightBottomDeformedValue() {
        return this.mHeightBottomDeformedDownValue - this.mHeightBottomDeformedUpValue;
    }

    private float getHeightTopDeformedValue() {
        return this.mHeightTopDeformedDownValue - this.mHeightTopDeformedUpValue;
    }

    private int getNormalSeekBarHeight() {
        return (int) getNormalSeekBarHeightFloat();
    }

    private float getNormalSeekBarHeightFloat() {
        return ((getHeight() - getPaddingTop()) - getPaddingBottom()) - (this.mPaddingVertical * 2.0f);
    }

    private void setBackgroundRect(int i) {
        float paddingTop = (getPaddingTop() + this.mCurPaddingVertical) - this.mCurBackgroundRadius;
        float height = ((getHeight() - getPaddingBottom()) - this.mCurPaddingVertical) + this.mCurBackgroundRadius;
        Rect rect = this.mBackgroundRect;
        float f = i;
        float f2 = this.mCurBackgroundWidth;
        float f3 = this.mWidthDeformedValue;
        rect.set((int) (f - ((f2 / 2.0f) - f3)), (int) ((paddingTop - this.mHeightTopDeformedUpValue) + this.mHeightTopDeformedDownValue), (int) (((f2 / 2.0f) - f3) + f), (int) ((height - this.mHeightBottomDeformedUpValue) + this.mHeightBottomDeformedDownValue));
    }

    private void setDeformationScale(float f) {
        if (f > 1.0f) {
            f = DrawerArrowDrawable$$ExternalSyntheticOutline0.m(f, 1.0f, 5.0f, 1.0f);
        } else if (f < 0.0f) {
            f *= 5.0f;
        }
        this.mScale = Math.max(-1.0f, Math.min(f, 2.0f));
    }

    private void setDrawableBounds(Drawable drawable) {
        if (drawable != null) {
            if (!this.mIsSupportDeformation) {
                drawable.setBounds(0, 0, getWidth(), getHeight());
                return;
            }
            drawable.setBounds(0, -(this.mMaxTopMovingDistance + ((int) Math.ceil(this.mMaxTopHeightDeformedValue))), getWidth(), getHeight() + this.mMaxBottomMovingDistance + ((int) Math.ceil(this.mMaxBottomHeightDeformedValue)));
        }
    }

    private void setEnlargeAnimatorValues(ValueAnimator valueAnimator) {
        valueAnimator.setValues(PropertyValuesHolder.ofFloat("progressRadius", this.mCurProgressRadius, this.mProgressRadius * this.mProgressRadiusEnlargeScale), PropertyValuesHolder.ofFloat("backgroundRadius", this.mCurBackgroundRadius, this.mBackgroundRadius * this.mBackgroundRadiusEnlargeScale), PropertyValuesHolder.ofFloat("progressWidth", this.mCurProgressWidth, this.mProgressWidth * this.mProgressEnlargeScale), PropertyValuesHolder.ofFloat("backgroundWidth", this.mCurBackgroundWidth, this.mBackgroundWidth * this.mBackgroundEnlargeScale), PropertyValuesHolder.ofFloat("animatePadding", this.mCurPaddingVertical, this.mPaddingVertical * this.mVerticalPaddingScale));
    }

    private void setFlingScale(float f) {
        if (!this.mIsSupportDeformation) {
            this.mScale = Math.max(0.0f, Math.min(f, 1.0f));
            return;
        }
        if (f > 1.0f) {
            double d = f - 1.0f;
            this.mHeightBottomDeformedUpValue = computeValue(d, this.mMaxBottomMovingDistance);
            this.mHeightTopDeformedUpValue = computeValue(d, this.mMaxTopMovingDistance + this.mMaxTopHeightDeformedValue);
            this.mWidthDeformedValue = computeValue(d, this.mMaxWidthDeformedValue);
            heightDeformedChanged();
        } else if (f < 0.0f) {
            double dAbs = Math.abs(f);
            this.mHeightTopDeformedDownValue = computeValue(dAbs, this.mMaxTopMovingDistance);
            this.mHeightBottomDeformedDownValue = computeValue(dAbs, this.mMaxBottomMovingDistance + this.mMaxBottomHeightDeformedValue);
            this.mWidthDeformedValue = computeValue(dAbs, this.mMaxWidthDeformedValue);
            heightDeformedChanged();
        } else {
            resetDeformationValue$1();
        }
        setDeformationScale(f);
        if (this.mOnDeformedListener != null) {
            DeformedValueBean deformedValueBean = new DeformedValueBean(this.mProgress, this.mHeightBottomDeformedUpValue, this.mHeightTopDeformedUpValue, this.mWidthDeformedValue, this.mHeightBottomDeformedDownValue, this.mHeightTopDeformedDownValue);
            deformedValueBean.setScale(this.mScale);
            this.mOnDeformedListener.onScaleChanged(deformedValueBean);
        }
    }

    private void setReleaseAnimatorValues(ValueAnimator valueAnimator) {
        valueAnimator.setValues(PropertyValuesHolder.ofFloat("progressRadius", this.mCurProgressRadius, this.mProgressRadius), PropertyValuesHolder.ofFloat("backgroundRadius", this.mCurBackgroundRadius, this.mBackgroundRadius), PropertyValuesHolder.ofFloat("progressWidth", this.mCurProgressWidth, this.mProgressWidth), PropertyValuesHolder.ofFloat("backgroundWidth", this.mCurBackgroundWidth, this.mBackgroundWidth), PropertyValuesHolder.ofFloat("animatePadding", this.mCurPaddingVertical, this.mPaddingVertical));
    }

    private void setTouchScale(float f) {
        if (!this.mIsSupportDeformation) {
            this.mScale = Math.max(0.0f, Math.min(f, 1.0f));
            return;
        }
        float fMax = Math.max(-1.0f, Math.min(f, 2.0f));
        this.mScale = fMax;
        if (fMax >= 1.0f) {
            double d = (fMax - 1.0f) / 5.0f;
            this.mHeightBottomDeformedUpValue = computeValue(d, this.mMaxBottomMovingDistance);
            this.mHeightTopDeformedUpValue = computeValue(d, this.mMaxTopMovingDistance + this.mMaxTopHeightDeformedValue);
            this.mWidthDeformedValue = computeValue(d, this.mMaxWidthDeformedValue);
            heightDeformedChanged();
        } else if (fMax <= 0.0f) {
            double dAbs = Math.abs(fMax) / 5.0f;
            this.mHeightTopDeformedDownValue = computeValue(dAbs, this.mMaxTopMovingDistance);
            this.mHeightBottomDeformedDownValue = computeValue(dAbs, this.mMaxBottomMovingDistance + this.mMaxBottomHeightDeformedValue);
            this.mWidthDeformedValue = computeValue(dAbs, this.mMaxWidthDeformedValue);
            heightDeformedChanged();
        }
        if (this.mOnDeformedListener != null) {
            DeformedValueBean deformedValueBean = new DeformedValueBean(this.mProgress, this.mHeightBottomDeformedUpValue, this.mHeightTopDeformedUpValue, this.mWidthDeformedValue, this.mHeightBottomDeformedDownValue, this.mHeightTopDeformedDownValue);
            deformedValueBean.setScale(this.mScale);
            this.mOnDeformedListener.onScaleChanged(deformedValueBean);
        }
    }

    @Override // android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        return super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        float f;
        float f2;
        float f3;
        float f4;
        int seekBarCenterX = getSeekBarCenterX();
        float seekBarHeightFloat = getSeekBarHeightFloat();
        boolean z = this.mShowThumb;
        float f5 = this.mCurPaddingVertical;
        if (z) {
            float f6 = this.mThumbOutWidth;
            float f7 = this.mThumbOutRadius;
            float f8 = ((f6 / 2.0f) - f7) + f5;
            f = seekBarHeightFloat - (f6 - (f7 * 2.0f));
            float f9 = this.mCurProgressRadius;
            f2 = seekBarHeightFloat + (f9 * 2.0f);
            f3 = f5 - f9;
            f4 = f8;
        } else {
            float f10 = this.mCurProgressRadius;
            f4 = f5 - f10;
            f = (f10 * 2.0f) + seekBarHeightFloat;
            f2 = f;
            f3 = f4;
        }
        Rect rect = this.mClipProgressRect;
        float f11 = seekBarCenterX;
        float f12 = this.mCurProgressWidth;
        float f13 = this.mWidthDeformedValue;
        rect.left = (int) ((f11 - (f12 / 2.0f)) + f13);
        rect.right = (int) (((f12 / 2.0f) + f11) - f13);
        float paddingTop = getPaddingTop() + f4 + f;
        float fMax = paddingTop - (Math.max(0.0f, Math.min(this.mScale, 1.0f)) * f);
        this.mThumbPosition = fMax;
        float paddingTop2 = getPaddingTop() + f3;
        float f14 = this.mHeightTopDeformedDownValue;
        float f15 = this.mHeightTopDeformedUpValue;
        float f16 = (paddingTop2 + f14) - f15;
        Rect rect2 = this.mClipProgressRect;
        rect2.top = (int) f16;
        rect2.bottom = (int) (((((f16 + f2) + f15) - this.mHeightBottomDeformedUpValue) + this.mHeightBottomDeformedDownValue) - f14);
        setBackgroundRect(seekBarCenterX);
        Rect rect3 = this.mProgressRect;
        float f17 = (this.mCurProgressWidth / 2.0f) - this.mWidthDeformedValue;
        float f18 = fMax - this.mHeightTopDeformedUpValue;
        float f19 = this.mHeightBottomDeformedDownValue;
        rect3.set((int) (f11 - f17), (int) (f18 + f19), (int) (f17 + f11), (int) ((paddingTop - this.mHeightBottomDeformedUpValue) + f19));
        super.draw(canvas);
    }

    public void drawActiveTrack(Canvas canvas) {
        Bitmap bitmap;
        if (this.mShowProgress) {
            boolean z = this.mIsSupportSmoothRoundCorner && this.mProgressRoundCornerWeight != 0.0f;
            this.mProgressPaint.setColor(this.mProgressColor);
            this.mClipProgressPath.reset();
            if (z) {
                int i = this.mSmoothStyleType;
                if (i == 0) {
                    OplusPath oplusPath = new OplusPath(this.mClipProgressPath);
                    Rect rect = this.mClipProgressRect;
                    float f = rect.left;
                    float f2 = rect.top;
                    float f3 = rect.right;
                    float f4 = rect.bottom;
                    float f5 = this.mCurProgressRadius;
                    oplusPath.addSmoothRoundRect(f, f2, f3, f4, f5, f5, this.mProgressRoundCornerWeight, Path.Direction.CCW);
                } else if (i == 1) {
                    if (this.mProgressPathAdapter == null) {
                        this.mProgressPathAdapter = new OplusPathAdapter(this.mClipProgressPath, this.mSmoothStyleType);
                    }
                    OplusPathAdapter oplusPathAdapter = this.mProgressPathAdapter;
                    Rect rect2 = this.mClipProgressRect;
                    float f6 = this.mCurProgressRadius;
                    float f7 = this.mProgressRoundCornerWeight;
                    this.mTmpRectF.set(rect2);
                    addOs16SmoothRoundRectToPath(oplusPathAdapter, this.mTmpRectF, f6, f6, f7);
                } else {
                    Path path = this.mClipProgressPath;
                    Rect rect3 = this.mClipProgressRect;
                    float f8 = rect3.left;
                    float f9 = rect3.top;
                    float f10 = rect3.right;
                    float f11 = rect3.bottom;
                    float f12 = this.mCurProgressRadius;
                    path.addRoundRect(f8, f9, f10, f11, f12, f12, Path.Direction.CCW);
                }
            } else {
                Path path2 = this.mClipProgressPath;
                Rect rect4 = this.mClipProgressRect;
                float f13 = rect4.left;
                float f14 = rect4.top;
                float f15 = rect4.right;
                float f16 = rect4.bottom;
                float f17 = this.mCurProgressRadius;
                path2.addRoundRect(f13, f14, f15, f16, f17, f17, Path.Direction.CCW);
            }
            canvas.save();
            canvas.clipPath(this.mClipProgressPath);
            boolean z2 = this.mShowThumb;
            Rect rect5 = this.mProgressRect;
            if (z2) {
                float f18 = rect5.top;
                float f19 = this.mThumbOutWidth / 2.0f;
                rect5.top = (int) (f18 - f19);
                rect5.bottom = (int) (f19 + rect5.bottom);
                this.mTmpRectF.set(rect5);
                if (z) {
                    int i2 = this.mSmoothStyleType;
                    if (i2 == 0) {
                        OplusCanvas oplusCanvas = new OplusCanvas(canvas);
                        RectF rectF = this.mTmpRectF;
                        float f20 = this.mCurProgressRadius;
                        oplusCanvas.drawSmoothRoundRect(rectF, f20, f20, this.mProgressPaint, this.mProgressRoundCornerWeight);
                    } else if (i2 == 1) {
                        if (this.mProgressInnerPathAdapter == null) {
                            this.mProgressInnerPathAdapter = new OplusPathAdapter(this.mProgressInnerSmoothPath, this.mSmoothStyleType);
                        }
                        this.mProgressInnerSmoothPath.reset();
                        OplusPathAdapter oplusPathAdapter2 = this.mProgressInnerPathAdapter;
                        RectF rectF2 = this.mTmpRectF;
                        float f21 = this.mCurProgressRadius;
                        addOs16SmoothRoundRectToPath(oplusPathAdapter2, rectF2, f21, f21, this.mProgressRoundCornerWeight);
                        canvas.drawPath(this.mProgressInnerSmoothPath, this.mProgressPaint);
                    } else {
                        RectF rectF3 = this.mTmpRectF;
                        float f22 = this.mCurProgressRadius;
                        canvas.drawRoundRect(rectF3, f22, f22, this.mProgressPaint);
                    }
                } else {
                    RectF rectF4 = this.mTmpRectF;
                    float f23 = this.mCurProgressRadius;
                    canvas.drawRoundRect(rectF4, f23, f23, this.mProgressPaint);
                }
            } else {
                canvas.drawRect(rect5, this.mProgressPaint);
            }
            canvas.restore();
        }
        if (this.mShowThumb) {
            float f24 = this.mThumbPosition;
            float f25 = this.mThumbOutWidth / 2.0f;
            float f26 = f24 - f25;
            float f27 = f25 + f24;
            int seekBarCenterX = getSeekBarCenterX();
            if (getThumb() == null || (bitmap = this.mThumbBitmap) == null) {
                RectF rectF5 = this.mTmpRectF;
                float f28 = seekBarCenterX;
                float f29 = this.mThumbOutWidth / 2.0f;
                rectF5.set(f28 - f29, f26, f29 + f28, f27);
                this.mThumbPaint.setColor(this.mThumbColor);
                if (!this.mIsSupportSmoothRoundCorner || this.mThumbOutRoundCornerWeight == 0.0f) {
                    RectF rectF6 = this.mTmpRectF;
                    float f30 = this.mThumbOutRadius;
                    canvas.drawRoundRect(rectF6, f30, f30, this.mThumbPaint);
                } else {
                    int i3 = this.mSmoothStyleType;
                    if (i3 == 0) {
                        OplusCanvas oplusCanvas2 = new OplusCanvas(canvas);
                        RectF rectF7 = this.mTmpRectF;
                        float f31 = this.mThumbOutRadius;
                        oplusCanvas2.drawSmoothRoundRect(rectF7, f31, f31, this.mThumbPaint, this.mThumbOutRoundCornerWeight);
                    } else if (i3 == 1) {
                        if (this.mThumbPathAdapter == null) {
                            this.mThumbPathAdapter = new OplusPathAdapter(this.mThumbSmoothPath, this.mSmoothStyleType);
                        }
                        this.mThumbSmoothPath.reset();
                        OplusPathAdapter oplusPathAdapter3 = this.mThumbPathAdapter;
                        RectF rectF8 = this.mTmpRectF;
                        float f32 = this.mThumbOutRadius;
                        addOs16SmoothRoundRectToPath(oplusPathAdapter3, rectF8, f32, f32, this.mThumbOutRoundCornerWeight);
                        canvas.drawPath(this.mThumbSmoothPath, this.mThumbPaint);
                    } else {
                        RectF rectF9 = this.mTmpRectF;
                        float f33 = this.mThumbOutRadius;
                        canvas.drawRoundRect(rectF9, f33, f33, this.mThumbPaint);
                    }
                }
            } else {
                canvas.drawBitmap(bitmap, seekBarCenterX - (this.mThumbOutWidth / 2.0f), f26, this.mThumbPaint);
            }
        }
        if (!this.mShowText || TextUtils.isEmpty(this.mTextContent)) {
            return;
        }
        canvas.drawText(this.mTextContent, (getWidth() - this.mTextPaint.measureText(this.mTextContent)) / 2.0f, ((this.mTextMarginTop - this.mFmi.ascent) + this.mHeightTopDeformedDownValue) - this.mHeightTopDeformedUpValue, this.mTextPaint);
    }

    public void endCustomDeformation() {
        cancelAnim(this.mButtonDeformationAnimator);
        setTouchScale(Math.max(0.0f, Math.min(this.mScale, 1.0f)));
        setLocalProgress(getProgressLimit$1(Math.round((this.mMax - this.mMin) * this.mScale) + this.mMin));
        invalidate();
    }

    public final void ensureSize() {
        if (this.mIsProgressFull) {
            this.mProgressRadius = this.mBackgroundRadius;
            this.mProgressRoundCornerWeight = this.mBackgroundRoundCornerWeight;
            this.mProgressWidth = this.mBackgroundWidth;
            this.mProgressEnlargeScale = this.mBackgroundEnlargeScale;
            this.mProgressRadiusEnlargeScale = this.mBackgroundRadiusEnlargeScale;
        }
        float dimensionPixelSize = 1.0f;
        if (this.mBackgroundEnlargeScale != 1.0f) {
            dimensionPixelSize = ((this.mBackgroundRadius * this.mBackgroundRadiusEnlargeScale) + getResources().getDimensionPixelSize(R.dimen.coui_vertical_seekbar_progress_pressed_padding_vertical)) / this.mPaddingVertical;
        }
        this.mVerticalPaddingScale = dimensionPixelSize;
        float f = this.mProgressRadius;
        this.mCurProgressRadius = f;
        this.mCurBackgroundRadius = this.mBackgroundRadius;
        this.mThumbOutRadius = f * this.mProgressRadiusEnlargeScale;
        this.mThumbOutRoundCornerWeight = this.mProgressRoundCornerWeight;
        float f2 = this.mProgressWidth;
        this.mCurProgressWidth = f2;
        this.mCurBackgroundWidth = this.mBackgroundWidth;
        this.mThumbOutWidth = f2 * this.mProgressEnlargeScale;
        this.mCurPaddingVertical = this.mPaddingVertical;
        COUILog.i("COUIVerticalSeekBar", "COUIVerticalSeekBar ensureSize : mIsProgressFull:" + this.mIsProgressFull + ",mBackgroundRadius:" + this.mBackgroundRadius + ",mBackgroundWidth:" + this.mBackgroundWidth + ",mBackgroundEnlargeScale" + this.mBackgroundEnlargeScale + ",mProgressRadius:" + this.mProgressRadius + ",mProgressWidth:" + this.mProgressWidth + ",mProgressEnlargeScale" + this.mProgressEnlargeScale + ",mPaddingVertical" + this.mPaddingVertical);
        updateBehavior();
        updatePixPerProgress();
        ValueAnimator valueAnimator = this.mTouchEnlargeAnimator;
        if (valueAnimator == null) {
            COUIEaseInterpolator cOUIEaseInterpolator = PROGRESS_SCALE_INTERPOLATOR;
            ValueAnimator valueAnimator2 = new ValueAnimator();
            valueAnimator2.setDuration(183L);
            valueAnimator2.setInterpolator(cOUIEaseInterpolator);
            COUIVerticalSeekBar$$ExternalSyntheticLambda0 cOUIVerticalSeekBar$$ExternalSyntheticLambda0 = new COUIVerticalSeekBar$$ExternalSyntheticLambda0(2);
            cOUIVerticalSeekBar$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            valueAnimator2.addUpdateListener(cOUIVerticalSeekBar$$ExternalSyntheticLambda0);
            this.mTouchEnlargeAnimator = valueAnimator2;
        } else {
            cancelAnim(valueAnimator);
        }
        setEnlargeAnimatorValues(this.mTouchEnlargeAnimator);
    }

    public Paint getBackgroundPaint() {
        return this.mBackgroundPaint;
    }

    public final int getColor(View view, ColorStateList colorStateList, int i) {
        return colorStateList == null ? i : colorStateList.getColorForState(view.getDrawableState(), i);
    }

    public final void getCurAnimatorValues(ValueAnimator valueAnimator) {
        this.mCurProgressRadius = (int) ((Float) valueAnimator.getAnimatedValue("progressRadius")).floatValue();
        this.mCurBackgroundRadius = (int) ((Float) valueAnimator.getAnimatedValue("backgroundRadius")).floatValue();
        this.mCurProgressWidth = (int) ((Float) valueAnimator.getAnimatedValue("progressWidth")).floatValue();
        this.mCurBackgroundWidth = (int) ((Float) valueAnimator.getAnimatedValue("backgroundWidth")).floatValue();
        this.mCurPaddingVertical = ((Float) valueAnimator.getAnimatedValue("animatePadding")).floatValue();
    }

    public boolean getHasEnlarge() {
        return this.mHasEnlarge;
    }

    public int getLabelHeight() {
        return this.mTextDrawable.getIntrinsicHeight();
    }

    @Override // android.widget.ProgressBar
    public int getMax() {
        return this.mMax;
    }

    @Override // android.widget.ProgressBar
    public int getMin() {
        return this.mMin;
    }

    public float getMoveDamping() {
        return this.mDamping;
    }

    public int getMoveType() {
        return this.mMoveType;
    }

    @Override // android.widget.ProgressBar
    public int getProgress() {
        return this.mRealProgress;
    }

    public final int getProgressLimit$1(int i) {
        int i2 = this.mMax;
        int i3 = this.mMin;
        int i4 = i2 - i3;
        return Math.max(i3 - i4, Math.min(i, i2 + i4));
    }

    public Paint getProgressPaint() {
        return this.mProgressPaint;
    }

    public int getSeekBarCenterX() {
        return getPaddingStart() + (((getWidth() - getPaddingStart()) - getPaddingEnd()) >> 1);
    }

    public int getSeekBarHeight() {
        return (int) getSeekBarHeightFloat();
    }

    public float getSeekBarHeightFloat() {
        return ((getHeight() - getPaddingTop()) - getPaddingBottom()) - (this.mCurPaddingVertical * 2.0f);
    }

    public Paint getThumbPaint() {
        return this.mThumbPaint;
    }

    public final void handleMotionEventUp(MotionEvent motionEvent) {
        float f;
        OnSeekBarChangeListener onSeekBarChangeListener;
        getFastMoveSpring().setEndValue(0.0d);
        if (!this.mIsDragging) {
            if (isEnabled()) {
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                if (x < 0.0f || x > getWidth() || y < getPaddingTop() || y > getHeight() - getPaddingBottom() || this.mMoveType == 2) {
                    return;
                }
                float y2 = motionEvent.getY();
                float seekBarHeightFloat = getSeekBarHeightFloat();
                float f2 = this.mCurProgressRadius;
                float f3 = (2.0f * f2) + seekBarHeightFloat;
                startTransitionAnim(getProgressLimit$1(Math.round(((f3 > 0.0f ? (((getHeight() - getPaddingBottom()) - (this.mCurPaddingVertical - f2)) - y2) / f3 : 0.0f) * (getMax() - getMin())) + getMin())), true);
                return;
            }
            return;
        }
        this.mIsDragging = false;
        this.mStartDragging = false;
        COUILog.i("COUIVerticalSeekBar", "handleMotionEventUp mFlingVelocity = " + this.mFlingVelocity);
        if (!this.mIsPhysicsEnable || Math.abs(this.mFlingVelocity) < 100.0f) {
            float f4 = this.mScale;
            if (f4 >= 0.0f && f4 <= 1.0f && (onSeekBarChangeListener = this.mOnSeekBarChangeListener) != null) {
                onSeekBarChangeListener.onStopTrackingTouch(this);
            }
            if (this.mFlingValueHolder != null && this.mFlingBehavior != null && this.mIsSupportDeformation) {
                float f5 = this.mScale;
                if (f5 > 1.0f || f5 < 0.0f) {
                    this.mLastProgress = 0;
                    float normalSeekBarHeightFloat = getNormalSeekBarHeightFloat();
                    int i = this.mMax - this.mMin;
                    f = i > 0 ? normalSeekBarHeightFloat / i : 0.0f;
                    float deformationFlingScale = getDeformationFlingScale();
                    float f6 = i * deformationFlingScale * f;
                    this.mFlingValueHolder.setStartValue(f6);
                    this.mFlingBehavior.start();
                    COUILog.i("COUIVerticalSeekBar", "flingBehaviorAfterDeformationDrag ** range = " + i + " height = " + normalSeekBarHeightFloat + " pixPerProgress = " + f + " scale = " + deformationFlingScale + " startValue = " + f6);
                }
            }
        } else {
            float f7 = this.mFlingVelocity;
            if (this.mFlingValueHolder != null && this.mFlingBehavior != null) {
                this.mLastProgress = 0;
                float normalSeekBarHeightFloat2 = getNormalSeekBarHeightFloat();
                int i2 = this.mMax;
                int i3 = this.mMin;
                int i4 = i2 - i3;
                f = i4 > 0 ? normalSeekBarHeightFloat2 / i4 : 0.0f;
                if (this.mIsSupportDeformation) {
                    float deformationFlingScale2 = getDeformationFlingScale();
                    float f8 = i4 * deformationFlingScale2 * f;
                    this.mFlingValueHolder.setStartValue(f8);
                    StringBuilder sb = new StringBuilder("flingBehaviorAfterEndDrag ** range = ");
                    sb.append(i4);
                    sb.append(" height = ");
                    VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sb, normalSeekBarHeightFloat2, " pixPerProgress = ", f, " scale = ");
                    VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sb, deformationFlingScale2, " startValue = ", f8, " velocity = ");
                    sb.append(f7);
                    sb.append(" mMax = ");
                    sb.append(this.mMax);
                    sb.append(" mMin = ");
                    sb.append(this.mMin);
                    COUILog.i("COUIVerticalSeekBar", sb.toString());
                } else {
                    float f9 = (this.mProgress - i3) * f;
                    this.mFlingValueHolder.setStartValue(f9);
                    StringBuilder sb2 = new StringBuilder("flingBehaviorAfterEndDrag ** range = ");
                    sb2.append(i4);
                    sb2.append(" height = ");
                    VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sb2, normalSeekBarHeightFloat2, " pixPerProgress = ", f, " startValue = ");
                    VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sb2, f9, " velocity = ", f7, " mMax = ");
                    sb2.append(this.mMax);
                    sb2.append(" mMin = ");
                    sb2.append(this.mMin);
                    COUILog.i("COUIVerticalSeekBar", sb2.toString());
                }
                this.mFlingBehavior.start(-f7);
            }
        }
        setPressed(false);
        if (this.mEnableCustomEnlarge) {
            return;
        }
        cancelAnim(this.mTouchEnlargeAnimator);
        ValueAnimator valueAnimator = this.mTouchReleaseAnimator;
        if (valueAnimator == null) {
            COUIEaseInterpolator cOUIEaseInterpolator = PROGRESS_SCALE_INTERPOLATOR;
            ValueAnimator valueAnimator2 = new ValueAnimator();
            valueAnimator2.setDuration(183L);
            valueAnimator2.setInterpolator(cOUIEaseInterpolator);
            COUIVerticalSeekBar$$ExternalSyntheticLambda0 cOUIVerticalSeekBar$$ExternalSyntheticLambda0 = new COUIVerticalSeekBar$$ExternalSyntheticLambda0(3);
            cOUIVerticalSeekBar$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            valueAnimator2.addUpdateListener(cOUIVerticalSeekBar$$ExternalSyntheticLambda0);
            this.mTouchReleaseAnimator = valueAnimator2;
        } else {
            cancelAnim(valueAnimator);
        }
        setReleaseAnimatorValues(this.mTouchReleaseAnimator);
        this.mTouchReleaseAnimator.start();
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0018  */
    public final void heightDeformedChanged() {
        boolean z;
        if (this.mOnDeformedListener != null) {
            boolean z2 = false;
            if (this.mIsSupportDeformation) {
                float heightTopDeformedValue = getHeightTopDeformedValue();
                if (this.mCurTopDeformationValue != heightTopDeformedValue) {
                    this.mCurTopDeformationValue = heightTopDeformedValue;
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            if (this.mIsSupportDeformation) {
                float heightBottomDeformedValue = getHeightBottomDeformedValue();
                if (this.mCurBottomDeformationValue != heightBottomDeformedValue) {
                    this.mCurBottomDeformationValue = heightBottomDeformedValue;
                    z2 = true;
                }
            }
            if (z || z2) {
                this.mOnDeformedListener.onHeightDeformedChanged(this.mCurTopDeformationValue, this.mCurBottomDeformationValue);
            }
        }
    }

    @Override // android.widget.ProgressBar, android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        if (this.mInactiveTrackDrawable != null) {
            Rect dirtyBounds = drawable.getDirtyBounds();
            invalidate(dirtyBounds.left, dirtyBounds.top, dirtyBounds.right, dirtyBounds.bottom);
        }
    }

    public final boolean isDeformationFling() {
        PhysicalAnimator physicalAnimator;
        if (!this.mIsSupportDeformation) {
            return false;
        }
        float f = this.mScale;
        return (f > 1.0f || f < 0.0f) && (physicalAnimator = this.mPhysicalAnimator) != null && physicalAnimator.mIsAnimatorRunning;
    }

    public final boolean isLayoutRtl() {
        return getLayoutDirection() == 1;
    }

    @Override // com.oplus.physicsengine.engine.AnimationListener
    public final void onAnimationCancel(BaseBehavior baseBehavior) {
        this.mIsDragging = false;
        this.mStartDragging = false;
        OnSeekBarChangeListener onSeekBarChangeListener = this.mOnSeekBarChangeListener;
        if (onSeekBarChangeListener != null) {
            onSeekBarChangeListener.onStopTrackingTouch(this);
        }
    }

    @Override // com.oplus.physicsengine.engine.AnimationListener
    public final void onAnimationEnd(BaseBehavior baseBehavior) {
        Object animatedValue = baseBehavior.getAnimatedValue();
        if (animatedValue != null) {
            float fFloatValue = ((Float) animatedValue).floatValue();
            float normalSeekBarHeightFloat = getNormalSeekBarHeightFloat();
            float f = normalSeekBarHeightFloat > 0.0f ? fFloatValue / normalSeekBarHeightFloat : 0.0f;
            StringBuilder sbM = MonoSpline$$ExternalSyntheticOutline0.m("logOnAnimationEnd ** flingValue = ", fFloatValue, " height = ", normalSeekBarHeightFloat, " scale = ");
            sbM.append(f);
            sbM.append(" mScale = ");
            sbM.append(this.mScale);
            sbM.append(" mClipProgressRect = ");
            sbM.append(this.mClipProgressRect.toString());
            sbM.append(" mBackgroundRect = ");
            sbM.append(this.mBackgroundRect.toString());
            sbM.append(" mProgressRect = ");
            sbM.append(this.mProgressRect.toString());
            sbM.append(" mLastProgress = ");
            sbM.append(this.mLastProgress);
            sbM.append(" Behavior = ");
            sbM.append(baseBehavior);
            COUILog.i("COUIVerticalSeekBar", sbM.toString());
            if (this.mHistoryLogQueue.isEmpty()) {
                Log.d("COUIVerticalSeekBar", "No parameter history available.");
            } else {
                StringBuilder sb = new StringBuilder("Parameter Log History:\n");
                for (Object obj : this.mHistoryLogQueue) {
                    sb.append("-> ");
                    sb.append(obj);
                    sb.append('\n');
                }
                COUILog.i("COUIVerticalSeekBar", sb.toString());
            }
        }
        OnSeekBarChangeListener onSeekBarChangeListener = this.mOnSeekBarChangeListener;
        if (onSeekBarChangeListener != null) {
            onSeekBarChangeListener.onStopTrackingTouch(this);
        }
    }

    @Override // com.oplus.physicsengine.engine.AnimationUpdateListener
    public final void onAnimationUpdate(BaseBehavior baseBehavior) {
        int i;
        Object animatedValue = baseBehavior.getAnimatedValue();
        if (animatedValue == null) {
            return;
        }
        float fFloatValue = ((Float) animatedValue).floatValue();
        float normalSeekBarHeightFloat = getNormalSeekBarHeightFloat();
        setFlingScale(normalSeekBarHeightFloat > 0.0f ? fFloatValue / normalSeekBarHeightFloat : 0.0f);
        float f = this.mProgress;
        int i2 = this.mRealProgress;
        setLocalProgress(getProgressLimit$1(Math.round((this.mMax - this.mMin) * this.mScale) + this.mMin));
        invalidate();
        if (f != this.mProgress) {
            this.mLastY = (getHeight() - getPaddingBottom()) - fFloatValue;
            OnSeekBarChangeListener onSeekBarChangeListener = this.mOnSeekBarChangeListener;
            if (onSeekBarChangeListener == null || i2 == (i = this.mRealProgress)) {
                return;
            }
            onSeekBarChangeListener.onProgressChanged(this, i, true);
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        VibrateUtils.registerHapticObserver(getContext());
    }

    @Override // android.widget.ProgressBar, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        stopPhysicsMove();
        Context context = VibrateUtils.sContext;
        if (context != null) {
            context.getContentResolver().unregisterContentObserver(VibrateUtils.mHapticObserver);
            VibrateUtils.sContext = null;
        }
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public void onDraw(Canvas canvas) {
        boolean z = this.mIsSupportSmoothRoundCorner && this.mBackgroundRoundCornerWeight != 0.0f;
        if (this.mInactiveTrackDrawable != null) {
            this.mBackgroundPath.reset();
            if (z) {
                int i = this.mSmoothStyleType;
                if (i == 0) {
                    OplusPath oplusPath = new OplusPath(this.mBackgroundPath);
                    Rect rect = this.mBackgroundRect;
                    float f = rect.left;
                    float f2 = rect.top;
                    float f3 = rect.right;
                    float f4 = rect.bottom;
                    float f5 = this.mCurBackgroundRadius;
                    oplusPath.addSmoothRoundRect(f, f2, f3, f4, f5, f5, this.mBackgroundRoundCornerWeight, Path.Direction.CCW);
                } else if (i == 1) {
                    if (this.mBackgroundPathAdapter == null) {
                        this.mBackgroundPathAdapter = new OplusPathAdapter(this.mBackgroundPath, this.mSmoothStyleType);
                    }
                    OplusPathAdapter oplusPathAdapter = this.mBackgroundPathAdapter;
                    Rect rect2 = this.mBackgroundRect;
                    float f6 = this.mCurBackgroundRadius;
                    float f7 = this.mBackgroundRoundCornerWeight;
                    this.mTmpRectF.set(rect2);
                    addOs16SmoothRoundRectToPath(oplusPathAdapter, this.mTmpRectF, f6, f6, f7);
                } else {
                    Path path = this.mBackgroundPath;
                    Rect rect3 = this.mBackgroundRect;
                    float f8 = rect3.left;
                    float f9 = rect3.top;
                    float f10 = rect3.right;
                    float f11 = rect3.bottom;
                    float f12 = this.mCurBackgroundRadius;
                    path.addRoundRect(f8, f9, f10, f11, f12, f12, Path.Direction.CCW);
                }
            } else {
                Path path2 = this.mBackgroundPath;
                Rect rect4 = this.mBackgroundRect;
                float f13 = rect4.left;
                float f14 = rect4.top;
                float f15 = rect4.right;
                float f16 = rect4.bottom;
                float f17 = this.mCurBackgroundRadius;
                path2.addRoundRect(f13, f14, f15, f16, f17, f17, Path.Direction.CCW);
            }
            canvas.save();
            canvas.clipPath(this.mBackgroundPath);
            this.mInactiveTrackDrawable.draw(canvas);
            canvas.restore();
        } else {
            this.mBackgroundPaint.setColor(this.mBackgroundColor);
            if (z) {
                int i2 = this.mSmoothStyleType;
                if (i2 == 0) {
                    OplusCanvas oplusCanvas = new OplusCanvas(canvas);
                    Rect rect5 = this.mBackgroundRect;
                    float f18 = rect5.left;
                    float f19 = rect5.top;
                    float f20 = rect5.right;
                    float f21 = rect5.bottom;
                    float f22 = this.mCurBackgroundRadius;
                    oplusCanvas.drawSmoothRoundRect(f18, f19, f20, f21, f22, f22, this.mBackgroundPaint, this.mBackgroundRoundCornerWeight);
                } else if (i2 == 1) {
                    if (this.mBackgroundPathAdapter == null) {
                        this.mBackgroundPathAdapter = new OplusPathAdapter(this.mBackgroundPath, this.mSmoothStyleType);
                    }
                    this.mBackgroundPath.reset();
                    OplusPathAdapter oplusPathAdapter2 = this.mBackgroundPathAdapter;
                    Rect rect6 = this.mBackgroundRect;
                    float f23 = this.mCurBackgroundRadius;
                    float f24 = this.mBackgroundRoundCornerWeight;
                    this.mTmpRectF.set(rect6);
                    addOs16SmoothRoundRectToPath(oplusPathAdapter2, this.mTmpRectF, f23, f23, f24);
                    canvas.drawPath(this.mBackgroundPath, this.mBackgroundPaint);
                } else {
                    Rect rect7 = this.mBackgroundRect;
                    float f25 = rect7.left;
                    float f26 = rect7.top;
                    float f27 = rect7.right;
                    float f28 = rect7.bottom;
                    float f29 = this.mCurBackgroundRadius;
                    canvas.drawRoundRect(f25, f26, f27, f28, f29, f29, this.mBackgroundPaint);
                }
            } else {
                Rect rect8 = this.mBackgroundRect;
                float f30 = rect8.left;
                float f31 = rect8.top;
                float f32 = rect8.right;
                float f33 = rect8.bottom;
                float f34 = this.mCurBackgroundRadius;
                canvas.drawRoundRect(f30, f31, f32, f33, f34, f34, this.mBackgroundPaint);
            }
        }
        drawActiveTrack(canvas);
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int paddingEnd = getPaddingEnd() + getPaddingStart() + this.mSeekbarMinWidth;
        if (1073741824 != mode || size < paddingEnd) {
            size = paddingEnd;
        }
        int i3 = this.mMaxHeight;
        if (i3 > 0 && size2 > i3) {
            size2 = i3;
        }
        setMeasuredDimension(size, size2);
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            SavedState savedState = (SavedState) parcelable;
            super.onRestoreInstanceState(savedState.getSuperState());
            setProgress(savedState.mSaveProgress);
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.mSaveProgress = this.mProgress;
        return savedState;
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.mStartDragging = false;
        setDrawableBounds(this.mInactiveTrackDrawable);
        stopPhysicsMove();
        updateBehavior();
        updatePixPerProgress();
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0094  */
    /* JADX WARN: Code duplicated, block: B:55:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:57:0x0104  */
    /* JADX WARN: Code duplicated, block: B:65:0x013a  */
    /* JADX WARN: Code duplicated, block: B:67:0x0140  */
    /* JADX WARN: Code duplicated, block: B:69:0x0144  */
    /* JADX WARN: Code duplicated, block: B:73:0x014e  */
    /* JADX WARN: Code duplicated, block: B:75:0x0169  */
    /* JADX WARN: Code duplicated, block: B:77:0x017a  */
    /* JADX WARN: Code duplicated, block: B:83:0x018e  */
    /* JADX WARN: Code duplicated, block: B:85:0x0194  */
    /* JADX WARN: Code duplicated, block: B:91:0x01a8  */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0029, code lost:
    
        if (r0 != 3) goto L124;
     */
    @Override // android.widget.AbsSeekBar, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(android.view.MotionEvent r10) {
        /*
            Method dump skipped, instruction units count: 932
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.seekbar.COUIVerticalSeekBar.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void performFeedback() {
        if (this.mEnableVibrator) {
            int i = 0;
            if (this.mHasMotorVibrator && this.mEnableAdaptiveVibrator) {
                int i2 = 1;
                if (this.mLinearMotorVibrator == null) {
                    LinearmotorVibrator linearMotorVibrator = VibrateUtils.getLinearMotorVibrator(getContext());
                    this.mLinearMotorVibrator = linearMotorVibrator;
                    this.mHasMotorVibrator = linearMotorVibrator != null;
                }
                if (this.mLinearMotorVibrator != null) {
                    if (this.mRealProgress == getMax() || this.mRealProgress == getMin()) {
                        LinearmotorVibrator linearmotorVibrator = (LinearmotorVibrator) this.mLinearMotorVibrator;
                        int i3 = this.mRealProgress;
                        int i4 = this.mMin;
                        VibrateUtils.setLinearMotorVibratorStrength(linearmotorVibrator, 154, i3 - i4, this.mMax - i4, 800, 1200);
                        return;
                    }
                    if (this.mVibratorExecutor == null) {
                        this.mVibratorExecutor = Executors.newSingleThreadExecutor();
                    }
                    ExecutorService executorService = this.mVibratorExecutor;
                    AnonymousClass5 anonymousClass5 = new AnonymousClass5(i2);
                    anonymousClass5.this$0 = this;
                    VarHandle.storeStoreFence();
                    executorService.execute(anonymousClass5);
                    return;
                }
            }
            if (this.mRealProgress == getMax() || this.mRealProgress == getMin()) {
                performHapticFeedback(306, 0);
                return;
            }
            if (this.mVibratorExecutor == null) {
                this.mVibratorExecutor = Executors.newSingleThreadExecutor();
            }
            ExecutorService executorService2 = this.mVibratorExecutor;
            AnonymousClass5 anonymousClass6 = new AnonymousClass5(i);
            anonymousClass6.this$0 = this;
            VarHandle.storeStoreFence();
            executorService2.execute(anonymousClass6);
        }
    }

    public final void refreshTextColor() {
        this.mTextPaint.setColor(this.mTextColor);
        boolean z = this.mShowTextShadow;
        TextPaint textPaint = this.mTextPaint;
        if (z) {
            textPaint.setShadowLayer(25.0f, 0.0f, 8.0f, this.mTextColor);
        } else {
            textPaint.clearShadowLayer();
        }
    }

    public final void resetDeformationValue$1() {
        if (this.mIsSupportDeformation) {
            this.mHeightTopDeformedUpValue = 0.0f;
            this.mHeightBottomDeformedUpValue = 0.0f;
            this.mWidthDeformedValue = 0.0f;
            this.mHeightTopDeformedDownValue = 0.0f;
            this.mHeightBottomDeformedDownValue = 0.0f;
            heightDeformedChanged();
        }
    }

    public void setBackgroundEnlargeScale(float f) {
        this.mBackgroundEnlargeScale = f;
        ensureSize();
        invalidate();
    }

    public void setBackgroundRadius(float f) {
        this.mBackgroundRadius = f;
        ensureSize();
        invalidate();
    }

    public void setBackgroundRoundCornerWeight(float f) {
        this.mBackgroundRoundCornerWeight = f;
        invalidate();
    }

    public void setBackgroundWidth(float f) {
        this.mBackgroundWidth = f;
        ensureSize();
        invalidate();
    }

    public void setCustomProgressAnimDuration(float f) {
        if (f <= 0.0f) {
            return;
        }
        this.mCustomProgressAnimDuration = f;
    }

    public void setCustomProgressAnimInterpolator(Interpolator interpolator) {
        this.mCustomProgressAnimInterpolator = interpolator;
    }

    public void setDeformedListener(OnDeformedListener onDeformedListener) {
        this.mOnDeformedListener = onDeformedListener;
    }

    public void setDeformedParams(DeformedValueBean deformedValueBean) {
        this.mScale = deformedValueBean.getScale();
        this.mProgress = deformedValueBean.getProgress();
        this.mHeightBottomDeformedUpValue = deformedValueBean.getHeightBottomDeformedUpValue();
        this.mHeightTopDeformedUpValue = deformedValueBean.getHeightTopDeformedUpValue();
        this.mWidthDeformedValue = deformedValueBean.getWidthDeformedValue();
        this.mHeightBottomDeformedDownValue = deformedValueBean.getHeightBottomDeformedDownValue();
        this.mHeightTopDeformedDownValue = deformedValueBean.getHeightTopDeformedDownValue();
        invalidate();
    }

    public void setEnableAdaptiveVibrator(boolean z) {
        this.mEnableAdaptiveVibrator = z;
    }

    public void setEnableCustomEnlarge(boolean z) {
        this.mEnableCustomEnlarge = z;
    }

    public void setEnableVibrator(boolean z) {
        this.mEnableVibrator = z;
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        this.mProgressColor = getColor(this, this.mProgressColorStateList, getContext().getColor(R.color.coui_seekbar_progress_color_normal));
        this.mBackgroundColor = getColor(this, this.mBackgroundColorStateList, getContext().getColor(R.color.coui_seekbar_background_color_normal));
        this.mThumbColor = getColor(this, this.mThumbColorStateList, getContext().getColor(R.color.coui_seekbar_progress_color_normal));
    }

    public void setFlingLinearDamping(float f) {
        FlingBehavior flingBehavior;
        if (this.mIsPhysicsEnable) {
            this.mFlingLinearDamping = f;
            if (this.mPhysicalAnimator == null || (flingBehavior = this.mFlingBehavior) == null) {
                return;
            }
            flingBehavior.setLinearDamping(f);
        }
    }

    public void setInactiveTrackDrawable(Drawable drawable) {
        Drawable drawable2 = this.mInactiveTrackDrawable;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.mInactiveTrackDrawable = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            setDrawableBounds(this.mInactiveTrackDrawable);
        }
        invalidate();
    }

    public void setIncrement(int i) {
        this.mIncrement = Math.abs(i);
    }

    public void setLocalMax(int i) {
        this.mMax = i;
        updatePixPerProgress();
        updateScale();
        super.setMax(i);
    }

    public void setLocalMin(int i) {
        this.mMin = i;
        updatePixPerProgress();
        updateScale();
        super.setMin(i);
    }

    public void setLocalProgress(int i) {
        this.mProgress = i;
        this.mRealProgress = Math.max(this.mMin, Math.min(i, this.mMax));
        super.setProgress(i);
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar
    public void setMax(int i) {
        if (i < getMin()) {
            int min = getMin();
            StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(i, "setMax : the input params is lower than min. (inputMax:", ",mMin:");
            sbM.append(this.mMin);
            sbM.append(")");
            Log.e("COUIVerticalSeekBar", sbM.toString());
            i = min;
        }
        if (i != this.mMax) {
            setLocalMax(i);
            if (this.mProgress > i) {
                setProgress(i);
            }
        }
        invalidate();
    }

    public void setMaxHeightDeformed(float f) {
        this.mMaxTopHeightDeformedValue = f;
        this.mMaxBottomHeightDeformedValue = f;
    }

    public void setMaxMovingDistance(int i) {
        this.mMaxTopMovingDistance = i;
        this.mMaxBottomMovingDistance = i;
    }

    public void setMaxWidthDeformed(float f) {
        this.mMaxWidthDeformedValue = f;
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar
    public void setMin(int i) {
        int max = i < 0 ? 0 : i;
        if (i > getMax()) {
            max = getMax();
            StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(i, "setMin : the input params is greater than max. (inputMin:", ",mMax:");
            sbM.append(this.mMax);
            sbM.append(")");
            Log.e("COUIVerticalSeekBar", sbM.toString());
        }
        if (max != this.mMin) {
            setLocalMin(max);
            if (this.mProgress < max) {
                setProgress(max);
            }
        }
        invalidate();
    }

    public void setMoveDamping(float f) {
        this.mDamping = f;
    }

    public void setMoveType(int i) {
        this.mMoveType = i;
    }

    public void setOnSeekBarChangeListener(OnSeekBarChangeListener onSeekBarChangeListener) {
        this.mOnSeekBarChangeListener = onSeekBarChangeListener;
    }

    public void setPaddingVertical(float f) {
        String str = "setPaddingVertical * paddingVertical = " + f + ",hashCode = " + hashCode() + ",time = " + System.currentTimeMillis();
        COUILog.i("COUIVerticalSeekBar", str);
        updateParameter(str);
        if (f == 0.0f) {
            this.mPaddingVertical = this.mDefaultPaddingVertical;
        } else {
            this.mPaddingVertical = f;
        }
        ensureSize();
        invalidate();
    }

    public void setPhysicalEnabled(boolean z) {
        if (z == this.mIsPhysicsEnable) {
            return;
        }
        StringBuilder sbM = RowView$$ExternalSyntheticOutline0.m("setPhysicalEnabled * isEnable = ", ",hashCode = ", z);
        sbM.append(hashCode());
        sbM.append(",time = ");
        sbM.append(System.currentTimeMillis());
        COUILog.i("COUIVerticalSeekBar", sbM.toString());
        if (z) {
            this.mIsPhysicsEnable = true;
            updateBehavior();
        } else {
            stopPhysicsMove();
            this.mIsPhysicsEnable = false;
        }
    }

    public final void setProgress(int i, boolean z, boolean z2) {
        this.mOldProgress = this.mProgress;
        int iMax = Math.max(this.mMin, Math.min(i, this.mMax));
        this.mLastProgress = iMax;
        if (this.mOldProgress != iMax) {
            if (z) {
                startTransitionAnim(iMax, z2);
            } else {
                setLocalProgress(iMax);
                this.mOldProgress = iMax;
                updateScale();
                OnSeekBarChangeListener onSeekBarChangeListener = this.mOnSeekBarChangeListener;
                if (onSeekBarChangeListener != null) {
                    onSeekBarChangeListener.onProgressChanged(this, this.mRealProgress, z2);
                }
                invalidate();
            }
            resetDeformationValue$1();
        }
    }

    public void setProgressColor(ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.mProgressColorStateList = colorStateList;
            this.mProgressColor = getColor(this, colorStateList, getContext().getColor(R.color.coui_seekbar_progress_color_normal));
            invalidate();
        }
    }

    public void setProgressContentDescription(String str) {
    }

    public void setProgressEnlargeScale(float f) {
        this.mProgressEnlargeScale = f;
        ensureSize();
        invalidate();
    }

    public void setProgressRadius(float f) {
        this.mProgressRadius = f;
        ensureSize();
        invalidate();
    }

    public void setProgressRoundCornerWeight(float f) {
        this.mProgressRoundCornerWeight = f;
        ensureSize();
        invalidate();
    }

    public void setProgressWidth(float f) {
        this.mProgressWidth = f;
        ensureSize();
        invalidate();
    }

    public void setSeekBarBackgroundColor(ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.mBackgroundColorStateList = colorStateList;
            this.mBackgroundColor = getColor(this, colorStateList, getContext().getColor(R.color.coui_seekbar_background_color_normal));
            invalidate();
        }
    }

    public void setSupportDeformation(boolean z) {
        this.mIsSupportDeformation = z;
    }

    public void setText(String str) {
        this.mTextContent = str;
        invalidate();
    }

    public void setTextColor(int i) {
        if (this.mTextColor != i) {
            this.mTextColor = i;
            refreshTextColor();
            invalidate();
        }
    }

    public void setTextMarginTop(float f) {
        if (this.mTextMarginTop != f) {
            this.mTextMarginTop = f;
            invalidate();
        }
    }

    public void setTextShadowEnabled(boolean z) {
        if (this.mShowTextShadow != z) {
            this.mShowTextShadow = z;
            refreshTextColor();
            invalidate();
        }
    }

    public void setTextTypeface(Typeface typeface) {
        if (typeface == null || typeface.equals(this.mTextPaint.getTypeface())) {
            return;
        }
        this.mTextPaint.setTypeface(typeface);
        invalidate();
    }

    @Override // android.widget.AbsSeekBar
    public void setThumb(Drawable drawable) {
        super.setThumb(drawable);
        setThumbBitmap();
    }

    public final void setThumbBitmap() {
        Bitmap bitmap;
        if (getThumb() != null) {
            Drawable thumb = getThumb();
            if (thumb instanceof BitmapDrawable) {
                bitmap = ((BitmapDrawable) thumb).getBitmap();
            } else {
                int iMax = Math.max(1, thumb.getIntrinsicHeight());
                int iMax2 = Math.max(1, thumb.getIntrinsicWidth());
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iMax2, iMax, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                thumb.setBounds(0, 0, iMax2, iMax);
                thumb.draw(canvas);
                bitmap = bitmapCreateBitmap;
            }
            this.mThumbBitmap = bitmap;
        }
    }

    public void setThumbColor(ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.mThumbColorStateList = colorStateList;
            this.mThumbColor = getColor(this, colorStateList, getContext().getColor(R.color.coui_seekbar_progress_color_normal));
            invalidate();
        }
    }

    public final void startCustomDeformation(float f, Interpolator interpolator) {
        if (this.mIsSupportDeformation) {
            float f2 = this.mScale;
            if ((f2 < 1.0f || f < 1.0f) && (f2 > 0.0f || f > 0.0f)) {
                return;
            }
            ValueAnimator valueAnimator = this.mButtonDeformationAnimator;
            if (valueAnimator == null) {
                this.mButtonDeformationAnimator = getButtonDeformationAnimator();
            } else {
                cancelAnim(valueAnimator);
            }
            this.mButtonDeformationAnimator.setValues(PropertyValuesHolder.ofFloat("HOLDER_SCALE", this.mScale, f));
            this.mButtonDeformationAnimator.setInterpolator(interpolator);
            this.mButtonDeformationAnimator.setDuration(450L);
            this.mButtonDeformationAnimator.start();
        }
    }

    public final void startEnlargeAnim(int i, long j, Interpolator interpolator) {
        cancelAnim(this.mReleaseAnimator);
        cancelAnim(this.mEnlargeAnimator);
        if (i != 1) {
            if (i == 0) {
                if (this.mReleaseAnimator == null) {
                    ValueAnimator valueAnimator = new ValueAnimator();
                    valueAnimator.setDuration(j);
                    valueAnimator.setInterpolator(interpolator);
                    COUIVerticalSeekBar$$ExternalSyntheticLambda0 cOUIVerticalSeekBar$$ExternalSyntheticLambda0 = new COUIVerticalSeekBar$$ExternalSyntheticLambda0(3);
                    cOUIVerticalSeekBar$$ExternalSyntheticLambda0.f$0 = this;
                    VarHandle.storeStoreFence();
                    valueAnimator.addUpdateListener(cOUIVerticalSeekBar$$ExternalSyntheticLambda0);
                    this.mReleaseAnimator = valueAnimator;
                }
                setReleaseAnimatorValues(this.mReleaseAnimator);
                this.mHasEnlarge = false;
                this.mReleaseAnimator.start();
                return;
            }
            return;
        }
        if (this.mEnlargeAnimator == null) {
            ValueAnimator valueAnimator2 = new ValueAnimator();
            valueAnimator2.setDuration(j);
            valueAnimator2.setInterpolator(interpolator);
            COUIVerticalSeekBar$$ExternalSyntheticLambda0 cOUIVerticalSeekBar$$ExternalSyntheticLambda1 = new COUIVerticalSeekBar$$ExternalSyntheticLambda0(2);
            cOUIVerticalSeekBar$$ExternalSyntheticLambda1.f$0 = this;
            VarHandle.storeStoreFence();
            valueAnimator2.addUpdateListener(cOUIVerticalSeekBar$$ExternalSyntheticLambda1);
            this.mEnlargeAnimator = valueAnimator2;
            AnonymousClass4 anonymousClass4 = new AnonymousClass4();
            anonymousClass4.this$0 = (OplusVolumeSeekBar) this;
            VarHandle.storeStoreFence();
            valueAnimator2.addListener(anonymousClass4);
        }
        setEnlargeAnimatorValues(this.mEnlargeAnimator);
        this.mEnlargeAnimator.start();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x004e  */
    /* JADX WARN: Code duplicated, block: B:18:0x0055  */
    /* JADX WARN: Code duplicated, block: B:19:0x005f  */
    /* JADX WARN: Code duplicated, block: B:22:0x006b  */
    public void startTransitionAnim(int i, boolean z) {
        int i2;
        float fAbs;
        long j;
        Interpolator interpolator;
        int i3 = this.mProgress;
        ValueAnimator valueAnimator = this.mClickAnimator;
        int i4 = 1;
        if (valueAnimator == null) {
            ValueAnimator valueAnimator2 = new ValueAnimator();
            if (z || (interpolator = this.mCustomProgressAnimInterpolator) == null) {
                valueAnimator2.setInterpolator(THUMB_ANIMATE_INTERPOLATOR);
            } else {
                valueAnimator2.setInterpolator(interpolator);
            }
            COUIVerticalSeekBar$$ExternalSyntheticLambda0 cOUIVerticalSeekBar$$ExternalSyntheticLambda0 = new COUIVerticalSeekBar$$ExternalSyntheticLambda0(i4);
            cOUIVerticalSeekBar$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            valueAnimator2.addUpdateListener(cOUIVerticalSeekBar$$ExternalSyntheticLambda0);
            AnonymousClass3 anonymousClass3 = new AnonymousClass3();
            anonymousClass3.this$0 = this;
            anonymousClass3.val$isFromUser = z;
            VarHandle.storeStoreFence();
            valueAnimator2.addListener(anonymousClass3);
            this.mClickAnimator = valueAnimator2;
        } else {
            cancelAnim(valueAnimator);
        }
        if (z) {
            i2 = this.mMax - this.mMin;
            if (i2 > 0) {
                fAbs = Math.abs(i - i3) / i2;
            } else {
                fAbs = 0.0f;
            }
            j = (long) (fAbs * 483.0f);
            if (j < 150) {
                j = 150;
            }
            this.mClickAnimator.setDuration(j);
        } else {
            float f = this.mCustomProgressAnimDuration;
            if (f != -1.0f) {
                this.mClickAnimator.setDuration((long) f);
            } else {
                i2 = this.mMax - this.mMin;
                if (i2 > 0) {
                    fAbs = Math.abs(i - i3) / i2;
                } else {
                    fAbs = 0.0f;
                }
                j = (long) (fAbs * 483.0f);
                if (j < 150) {
                    j = 150;
                }
                this.mClickAnimator.setDuration(j);
            }
        }
        float f2 = i3;
        float f3 = this.mPixPerProgress;
        this.mClickAnimator.setValues(PropertyValuesHolder.ofFloat("progressLength", f2 * f3, i * f3));
        this.mClickAnimator.start();
    }

    public final void stopPhysicsMove() {
        FlingBehavior flingBehavior;
        if (!this.mIsPhysicsEnable || this.mPhysicalAnimator == null || (flingBehavior = this.mFlingBehavior) == null) {
            return;
        }
        flingBehavior.stopBehavior();
    }

    public final void updateBehavior() {
        FlingBehavior flingBehavior;
        float normalSeekBarHeightFloat = getNormalSeekBarHeightFloat();
        String str = "updateBehavior * normalSeekBarHeight = " + normalSeekBarHeightFloat + ",mPaddingVertical = " + this.mPaddingVertical + ",mIsPhysicsEnable = " + this.mIsPhysicsEnable + ",mPhysicalAnimator = " + this.mPhysicalAnimator + ",mFlingBehavior = " + this.mFlingBehavior + ",Thread_name = " + Thread.currentThread().getName() + ",hashCode = " + hashCode() + ",time = " + System.currentTimeMillis();
        COUILog.i("COUIVerticalSeekBar", str);
        updateParameter(str);
        if (!this.mIsPhysicsEnable || this.mPhysicalAnimator == null || (flingBehavior = this.mFlingBehavior) == null) {
            return;
        }
        this.mHistorySeekBarHeight = normalSeekBarHeightFloat;
        flingBehavior.setActiveFrame(new RectF(0.0f, 0.0f, normalSeekBarHeightFloat, normalSeekBarHeightFloat));
    }

    public final void updateParameter(String str) {
        if (this.mHistoryLogEnable) {
            ((LinkedList) this.mHistoryLogQueue).offer(str);
            while (((LinkedList) this.mHistoryLogQueue).size() > 20) {
            }
        }
    }

    public final void updatePixPerProgress() {
        float seekBarHeightFloat = getSeekBarHeightFloat();
        int i = this.mMax - this.mMin;
        this.mPixPerProgress = i > 0 ? seekBarHeightFloat / i : 0.0f;
    }

    public final void updateScale() {
        int i = this.mMax;
        int i2 = this.mMin;
        int i3 = i - i2;
        this.mScale = i3 > 0 ? (this.mProgress - i2) / i3 : 0.0f;
    }

    @Override // android.widget.ProgressBar
    public void setProgress(int i, boolean z) {
        setProgress(i, z, false);
    }

    @Override // android.widget.ProgressBar
    public void setProgress(int i) {
        setProgress(i, false);
    }

    public COUIVerticalSeekBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.couiVerticalSeekBarStyle);
    }

    public COUIVerticalSeekBar(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, COUIContextUtil.isCOUIDarkTheme(context) ? R.style.COUIVerticalSeekBar_Dark : R.style.COUIVerticalSeekBar);
    }

    public COUIVerticalSeekBar(Context context) {
        this(context, null);
    }
}
