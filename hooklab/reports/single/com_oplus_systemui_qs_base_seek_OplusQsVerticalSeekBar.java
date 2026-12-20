package com.oplus.systemui.qs.base.seek;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.widget.AbsSeekBar;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.plugins.qs.IQSSpotLightConfig;
import com.android.systemui.statusbar.pipeline.mobile.data.MobileInputLogger$$ExternalSyntheticOutline0;
import com.coui.appcompat.seekbar.COUIVerticalSeekBar;
import com.oplus.graphics.OplusPathAdapter;
import com.oplus.keyguard.KeyguardVFXController$$ExternalSyntheticOutline0;
import com.oplus.posteffect.util.OplusPathAdapterCompatUtils;
import com.oplus.systemui.qs.base.res.BaseQSResPool;
import com.oplus.systemui.qs.base.spotlight.SharedSpotLightEffect;
import com.oplus.systemui.qs.base.util.QsColorUtil;
import com.oplus.systemui.qs.base.util.QsSeekBarBlurManager;
import com.oplusos.systemui.common.blurability.ViewBlurProxy;
import com.oplusos.systemui.common.blurability.drawable.AutoBlurDrawable;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.ScrimUtil;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.ranges.RangesKt___RangesKt;

/* JADX INFO: compiled from: go/retraceme ac85d5f01262ee281400f29579dd7f85ac886d644225340b0a4f3cb558028215 */
/* JADX INFO: loaded from: classes4.dex */
public final class OplusQsVerticalSeekBar extends COUIVerticalSeekBar implements IQSSpotLightConfig {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusQsVerticalSeekBar";
    private Drawable activeMixColorDrawable;
    private Integer backgroundColorInTheme;
    private Rect backgroundRect;
    private Drawable baseMixColorDrawable;
    private final RectF clipProgressRect;
    private Drawable inactiveThemeDrawable;
    private Integer inactiveThemeRes;
    public boolean isDetailToggle;
    public boolean isDrawingWithMixColor;
    public boolean isSupportMixColor;
    public boolean isSupportStroke;
    public boolean isThemeDisabled;
    public float lastPaddingVertical;
    private OplusFluidGlassSeekBarProxy lightOsProxy;
    public float mirrorScaleValue;
    private final OplusPathAdapter oplusPathAdapter;
    public int progressColorInTheme;
    private final OnSeekBarChangeListenerWrapper seekBarChangeListenerWrapper;
    public boolean showBackgroundStroke;
    private final float[] smoothCornerRadii;
    private final Lazy strokePaint$delegate;
    private final Path tempDiffOpPath;
    private final RectF tempRectFForOp;

    /* JADX INFO: compiled from: go/retraceme ac85d5f01262ee281400f29579dd7f85ac886d644225340b0a4f3cb558028215 */
    public final class Companion {
    }

    public static Paint $r8$lambda$7CUKLV54gFdScYwpdXdPyCPFfcI(OplusQsVerticalSeekBar oplusQsVerticalSeekBar) {
        Paint paint = new Paint(1);
        paint.setDither(true);
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(oplusQsVerticalSeekBar.getContext().getResources().getDimension(R.dimen.qs_toggle_view_background_stroke));
        paint.setColor(((AbsSeekBar) oplusQsVerticalSeekBar).mContext.getColor(R.color.WhiteOpacity30));
        return paint;
    }

    public OplusQsVerticalSeekBar(Context context) {
        super(context);
        this.isDrawingWithMixColor = this.isSupportMixColor;
        this.mirrorScaleValue = 1.0f;
        OplusQsVerticalSeekBar$$ExternalSyntheticLambda0 oplusQsVerticalSeekBar$$ExternalSyntheticLambda0 = new OplusQsVerticalSeekBar$$ExternalSyntheticLambda0();
        oplusQsVerticalSeekBar$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.strokePaint$delegate = LazyKt__LazyJVMKt.lazy(oplusQsVerticalSeekBar$$ExternalSyntheticLambda0);
        this.seekBarChangeListenerWrapper = new OnSeekBarChangeListenerWrapper();
        this.oplusPathAdapter = new OplusPathAdapter(this.mClipProgressPath, 1);
        this.clipProgressRect = new RectF(this.mClipProgressRect);
        this.smoothCornerRadii = new float[8];
        this.tempRectFForOp = new RectF();
        this.tempDiffOpPath = new Path();
        this.inactiveThemeRes = Integer.valueOf(R.drawable.quicksettings_slider_bg);
        this.progressColorInTheme = R.color.status_bar_qs_brightness_slider_progress_color;
        this.backgroundRect = new Rect();
    }

    private final Paint getStrokePaint() {
        return (Paint) this.strokePaint$delegate.getValue();
    }

    private final void setInactiveDrawableBounds(Drawable drawable) {
        float dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.qs_slider_max_height_deformed);
        double d = dimensionPixelSize;
        drawable.setBounds(0, -((int) (((float) Math.ceil(d)) + dimensionPixelSize)), getWidth(), getHeight() + ((int) (dimensionPixelSize + ((float) Math.ceil(d)))));
    }

    public final void addOnSeekBarChangeListener(COUIVerticalSeekBar.OnSeekBarChangeListener onSeekBarChangeListener) {
        this.seekBarChangeListenerWrapper.addListener(onSeekBarChangeListener);
        if (this.seekBarChangeListenerWrapper.isEmpty()) {
            return;
        }
        setOnSeekBarChangeListener(this.seekBarChangeListenerWrapper);
    }

    public final void applyFluidGlassColor$vendor__oplus__packages__apps__systemui__oplus_qs_base__android_common__OplusSystemUIQSBaseLib(ColorStateList colorStateList, ColorStateList colorStateList2) {
        setSeekBarBackgroundColor(colorStateList);
        setProgressColor(colorStateList2);
    }

    public final void attachLightOsProxy() {
        if (this.lightOsProxy != null) {
            return;
        }
        this.lightOsProxy = new OplusFluidGlassSeekBarProxy(this);
    }

    public final void detachLightOsProxy() {
        if (this.lightOsProxy != null) {
            this.lightOsProxy = null;
        }
    }

    @Override // android.view.View
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        SharedSpotLightEffect.draw(this, canvas);
    }

    @Override // com.coui.appcompat.seekbar.COUIVerticalSeekBar, android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.mBackgroundRect.equals(this.backgroundRect)) {
            return;
        }
        SharedSpotLightEffect.updateBounds(this, this.mBackgroundRect.width(), this.mBackgroundRect.height());
        this.backgroundRect.set(this.mBackgroundRect);
        updateBaseMixColorDrawableRadius(this.mCurProgressRadius);
    }

    public final void drawActiveMixColorTrack(Canvas canvas) {
        OplusQsVerticalSeekBar oplusQsVerticalSeekBar;
        Drawable seekBarActiveDrawable = this.activeMixColorDrawable;
        if (seekBarActiveDrawable == null) {
            oplusQsVerticalSeekBar = this;
            seekBarActiveDrawable = QsSeekBarBlurManager.INSTANCE.getSeekBarActiveDrawable(oplusQsVerticalSeekBar, this.mClipProgressRect, this.mCurProgressRadius, this.mBackgroundRoundCornerWeight, this.isSupportStroke, this.isDetailToggle, this.mirrorScaleValue);
            oplusQsVerticalSeekBar.activeMixColorDrawable = seekBarActiveDrawable;
        } else {
            oplusQsVerticalSeekBar = this;
        }
        seekBarActiveDrawable.setBounds(oplusQsVerticalSeekBar.mClipProgressRect);
        int iSave = canvas.save();
        try {
            Rect rect = oplusQsVerticalSeekBar.mBackgroundRect;
            int i = rect.left;
            Rect rect2 = oplusQsVerticalSeekBar.mProgressRect;
            canvas.clipRect(i, rect2.top, rect2.right, rect.bottom);
            seekBarActiveDrawable.draw(canvas);
        } finally {
            canvas.restoreToCount(iSave);
        }
    }

    public final Integer getBackgroundColorInTheme() {
        return this.backgroundColorInTheme;
    }

    public final float getBackgroundCornerWeight() {
        return this.mBackgroundRoundCornerWeight;
    }

    public final float getBackgroundRadius() {
        return this.mBackgroundRadius;
    }

    public final Rect getBackgroundRect() {
        return this.mBackgroundRect;
    }

    public final Rect getClipProgressRect$vendor__oplus__packages__apps__systemui__oplus_qs_base__android_common__OplusSystemUIQSBaseLib() {
        return this.mClipProgressRect;
    }

    public final float getCurProgressRadius$vendor__oplus__packages__apps__systemui__oplus_qs_base__android_common__OplusSystemUIQSBaseLib() {
        return this.mCurProgressRadius;
    }

    public final Drawable getInactiveThemeDrawable() {
        return this.inactiveThemeDrawable;
    }

    public final Integer getInactiveThemeRes() {
        return this.inactiveThemeRes;
    }

    public final int getProgressColorInTheme() {
        return this.progressColorInTheme;
    }

    @Override // com.android.systemui.plugins.qs.IQSSpotLightConfig
    public int getSpotLightType() {
        return 2;
    }

    @Override // com.coui.appcompat.seekbar.COUIVerticalSeekBar, android.widget.ProgressBar, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        updateColor(this.isSupportMixColor, false);
    }

    @Override // com.coui.appcompat.seekbar.COUIVerticalSeekBar, android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public void onDraw(Canvas canvas) {
        boolean z = this.mIsSupportSmoothRoundCorner && this.mBackgroundRoundCornerWeight != 0.0f;
        if (this.isDrawingWithMixColor && isAttachedToWindow()) {
            if (getWidth() <= 0 || getHeight() <= 0) {
                return;
            }
            if (this.baseMixColorDrawable == null) {
                this.baseMixColorDrawable = QsSeekBarBlurManager.INSTANCE.getSeekBarBackground(this, this.mClipProgressRect, this.mCurProgressRadius, this.mBackgroundRoundCornerWeight, this.isSupportStroke, this.isDetailToggle, this.mirrorScaleValue);
            }
            Drawable drawable = this.baseMixColorDrawable;
            if (drawable != null) {
                drawable.setBounds(this.mClipProgressRect);
            }
            Drawable drawable2 = this.baseMixColorDrawable;
            if (drawable2 != null) {
                drawable2.draw(canvas);
            }
            drawActiveMixColorTrack(canvas);
            return;
        }
        super.onDraw(canvas);
        OplusFluidGlassSeekBarProxy oplusFluidGlassSeekBarProxy = this.lightOsProxy;
        if (oplusFluidGlassSeekBarProxy != null) {
            oplusFluidGlassSeekBarProxy.draw(canvas, z);
        }
        if (this.showBackgroundStroke) {
            this.mClipProgressPath.reset();
            this.clipProgressRect.set(this.mClipProgressRect);
            if (z) {
                float[] fArr = this.smoothCornerRadii;
                ArraysKt___ArraysJvmKt.fill(fArr, this.mCurProgressRadius, 0, fArr.length);
                OplusPathAdapterCompatUtils.INSTANCE.addSmoothRoundRect(this.oplusPathAdapter, this.clipProgressRect, this.smoothCornerRadii, Path.Direction.CW, this.mBackgroundRoundCornerWeight);
            } else {
                Path path = this.mClipProgressPath;
                Rect rect = this.mClipProgressRect;
                float f = rect.left;
                float f2 = rect.top;
                float f3 = rect.right;
                float f4 = rect.bottom;
                float f5 = this.mCurProgressRadius;
                path.addRoundRect(f, f2, f3, f4, f5, f5, Path.Direction.CCW);
            }
            RectF rectF = this.tempRectFForOp;
            Rect rect2 = this.mProgressRect;
            rectF.set(rect2.left, rect2.top, rect2.right, rect2.bottom);
            this.tempDiffOpPath.reset();
            this.tempDiffOpPath.addRect(this.tempRectFForOp, Path.Direction.CCW);
            if (!this.mClipProgressPath.op(this.tempDiffOpPath, Path.Op.DIFFERENCE)) {
                LogUtil.e$default(8, LogUtil.TAG_QS, TAG, "drawMixColorInactiveTrack: fail to op");
            }
            int iSave = canvas.save();
            try {
                canvas.drawPath(this.mClipProgressPath, getStrokePaint());
            } finally {
                canvas.restoreToCount(iSave);
            }
        }
    }

    @Override // com.coui.appcompat.seekbar.COUIVerticalSeekBar, android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setBackgroundWidth(getMeasuredWidth());
    }

    @Override // com.coui.appcompat.seekbar.COUIVerticalSeekBar, android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        Drawable drawable;
        setMoveDamping();
        if (i2 != getMeasuredHeight()) {
            return;
        }
        super.onSizeChanged(i, i2, i3, i4);
        if (!BaseQSResPool.globalThemeApplied() || this.isThemeDisabled || (drawable = this.inactiveThemeDrawable) == null) {
            return;
        }
        setInactiveDrawableBounds(drawable);
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final void onVisibilityAggregated(boolean z) {
        ViewBlurProxy viewBlurProxy;
        ViewBlurProxy viewBlurProxy2;
        super.onVisibilityAggregated(z);
        Drawable drawable = this.baseMixColorDrawable;
        AutoBlurDrawable autoBlurDrawable = drawable instanceof AutoBlurDrawable ? (AutoBlurDrawable) drawable : null;
        if (autoBlurDrawable != null && (viewBlurProxy2 = autoBlurDrawable.getViewBlurProxy()) != null) {
            viewBlurProxy2.onVisibilityAggregated(z);
        }
        Drawable drawable2 = this.activeMixColorDrawable;
        AutoBlurDrawable autoBlurDrawable2 = drawable2 instanceof AutoBlurDrawable ? (AutoBlurDrawable) drawable2 : null;
        if (autoBlurDrawable2 == null || (viewBlurProxy = autoBlurDrawable2.getViewBlurProxy()) == null) {
            return;
        }
        viewBlurProxy.onVisibilityAggregated(z);
    }

    public final void removeOnSeekBarChangeListener(COUIVerticalSeekBar.OnSeekBarChangeListener onSeekBarChangeListener) {
        this.seekBarChangeListenerWrapper.removeListener(onSeekBarChangeListener);
        if (this.seekBarChangeListenerWrapper.isEmpty()) {
            setOnSeekBarChangeListener(null);
        }
    }

    public final void setBackgroundColorInTheme(Integer num) {
        this.backgroundColorInTheme = num;
    }

    public final void setDetailToggle(boolean z) {
        this.isDetailToggle = z;
    }

    public final void setInactiveThemeDrawable(Drawable drawable) {
        this.inactiveThemeDrawable = drawable;
    }

    public final void setInactiveThemeRes(Integer num) {
        this.inactiveThemeRes = num;
    }

    public final void setMirrorBlurScaleValue(float f) {
        this.mirrorScaleValue = f;
    }

    public final void setMoveDamping() {
        float seekBarHeightFloat = getSeekBarHeightFloat();
        float f = this.lastPaddingVertical;
        float f2 = this.mCurPaddingVertical;
        if (f != f2 && seekBarHeightFloat > 0.0f && f2 > 0.0f) {
            this.lastPaddingVertical = f2;
            float f3 = (seekBarHeightFloat / ((2.0f * f2) + seekBarHeightFloat)) / 0.7759499f;
            setMoveDamping(RangesKt___RangesKt.coerceIn(f3, 0.5f, 1.3f));
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                KeyguardVFXController$$ExternalSyntheticOutline0.m(MonoSpline$$ExternalSyntheticOutline0.m("setMoveDamping:", f3, " seekBarHeight:", seekBarHeightFloat, " mCurPaddingVertical:"), this.mCurPaddingVertical, "OplusQsVerticalSeekBar-->", "SystemUi--QuickSettings");
            }
        }
    }

    @Override // com.coui.appcompat.seekbar.COUIVerticalSeekBar, android.widget.ProgressBar
    public final void setProgress(int i, boolean z) {
        ValueAnimator valueAnimator;
        if (!z && (valueAnimator = this.mClickAnimator) != null && valueAnimator.isRunning()) {
            valueAnimator.cancel();
        }
        setProgress(i, z, false);
    }

    public final void setProgressColorInTheme(int i) {
        this.progressColorInTheme = i;
    }

    public final void setSupportStroke(boolean z) {
        this.isSupportStroke = z;
    }

    @Override // com.coui.appcompat.seekbar.COUIVerticalSeekBar
    public final void startTransitionAnim(int i, boolean z) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", MobileInputLogger$$ExternalSyntheticOutline0.m("startTransitionAnim: progress=", i, " isFromUser=", "OplusQsVerticalSeekBar-->", z));
        }
        super.startTransitionAnim(i, z);
    }

    public final void updateBaseMixColorDrawableRadius(float f) {
        Drawable drawable = this.baseMixColorDrawable;
        AutoBlurDrawable autoBlurDrawable = drawable instanceof AutoBlurDrawable ? (AutoBlurDrawable) drawable : null;
        if (autoBlurDrawable != null) {
            QsSeekBarBlurManager.INSTANCE.applySeekBarBgBlurConfig(((AbsSeekBar) this).mContext, this.mClipProgressRect, f, this.mBackgroundRoundCornerWeight, autoBlurDrawable, this.isSupportStroke, this.isDetailToggle, this.mirrorScaleValue);
        }
        Drawable drawable2 = this.activeMixColorDrawable;
        AutoBlurDrawable autoBlurDrawable2 = drawable2 instanceof AutoBlurDrawable ? (AutoBlurDrawable) drawable2 : null;
        if (autoBlurDrawable2 != null) {
            QsSeekBarBlurManager.INSTANCE.applySeekBarActiveBlurConfig(this, this.mClipProgressRect, f, this.mBackgroundRoundCornerWeight, autoBlurDrawable2, this.isDetailToggle, this.mirrorScaleValue, this.isSupportStroke);
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:63:0x010b  */
    /* JADX WARN: Code duplicated, block: B:95:0x01b8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:96:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:97:0x01c4  */
    public final void updateColor(boolean z, boolean z2) {
        OplusQsVerticalSeekBar oplusQsVerticalSeekBar;
        Integer num;
        boolean z3 = BaseQSResPool.globalThemeApplied() && !this.isThemeDisabled;
        this.isSupportMixColor = z;
        this.isDrawingWithMixColor = z && !z3;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m(" ", "OplusQsVerticalSeekBar-->", TextFieldImplKt$$ExternalSyntheticOutline0.m("updateColor: isSupportMixColor=", " ", " ", z, this.isDrawingWithMixColor), isAttachedToWindow(), z3));
        }
        if (this.isDrawingWithMixColor && isAttachedToWindow()) {
            Drawable drawable = this.baseMixColorDrawable;
            AutoBlurDrawable autoBlurDrawable = drawable instanceof AutoBlurDrawable ? (AutoBlurDrawable) drawable : null;
            if (autoBlurDrawable != null) {
                QsSeekBarBlurManager.INSTANCE.applySeekBarBgBlurConfig(((AbsSeekBar) this).mContext, this.mClipProgressRect, this.mCurProgressRadius, this.mBackgroundRoundCornerWeight, autoBlurDrawable, this.isSupportStroke, this.isDetailToggle, this.mirrorScaleValue);
            }
            Drawable drawable2 = this.activeMixColorDrawable;
            AutoBlurDrawable autoBlurDrawable2 = drawable2 instanceof AutoBlurDrawable ? (AutoBlurDrawable) drawable2 : null;
            if (autoBlurDrawable2 != null) {
                oplusQsVerticalSeekBar = this;
                QsSeekBarBlurManager.INSTANCE.applySeekBarActiveBlurConfig(oplusQsVerticalSeekBar, this.mClipProgressRect, this.mCurProgressRadius, this.mBackgroundRoundCornerWeight, autoBlurDrawable2, this.isDetailToggle, this.mirrorScaleValue, this.isSupportStroke);
            } else {
                oplusQsVerticalSeekBar = this;
            }
        } else {
            oplusQsVerticalSeekBar = this;
            if (z3) {
                Integer num2 = oplusQsVerticalSeekBar.inactiveThemeRes;
                if (num2 != null) {
                    Drawable drawable3 = ((AbsSeekBar) oplusQsVerticalSeekBar).mContext.getDrawable(num2.intValue());
                    if (drawable3 != null) {
                        oplusQsVerticalSeekBar.inactiveThemeDrawable = drawable3;
                        oplusQsVerticalSeekBar.setInactiveTrackDrawable(drawable3);
                        oplusQsVerticalSeekBar.setInactiveDrawableBounds(drawable3);
                    } else {
                        num = oplusQsVerticalSeekBar.backgroundColorInTheme;
                        if (num != null) {
                            oplusQsVerticalSeekBar.setSeekBarBackgroundColor(ColorStateList.valueOf(((AbsSeekBar) oplusQsVerticalSeekBar).mContext.getColor(num.intValue())));
                        }
                    }
                } else {
                    num = oplusQsVerticalSeekBar.backgroundColorInTheme;
                    if (num != null) {
                        oplusQsVerticalSeekBar.setSeekBarBackgroundColor(ColorStateList.valueOf(((AbsSeekBar) oplusQsVerticalSeekBar).mContext.getColor(num.intValue())));
                    }
                }
            } else {
                oplusQsVerticalSeekBar.setInactiveTrackDrawable(null);
                oplusQsVerticalSeekBar.inactiveThemeDrawable = null;
            }
        }
        if (oplusQsVerticalSeekBar.isDrawingWithMixColor) {
            return;
        }
        OplusFluidGlassSeekBarProxy oplusFluidGlassSeekBarProxy = oplusQsVerticalSeekBar.lightOsProxy;
        if (oplusFluidGlassSeekBarProxy != null) {
            oplusFluidGlassSeekBarProxy.updateColor();
            return;
        }
        if (QsColorUtil.isNeedDarkThemeColor(oplusQsVerticalSeekBar.getContext(), oplusQsVerticalSeekBar.isThemeDisabled)) {
            if (ScrimUtil.isLowGaussianLevel(oplusQsVerticalSeekBar.getContext(), false)) {
                QsColorUtil.INSTANCE.getClass();
                if (QsColorUtil.isSuperPowerSaveState) {
                    oplusQsVerticalSeekBar.setSeekBarBackgroundColor(ColorStateList.valueOf(((AbsSeekBar) oplusQsVerticalSeekBar).mContext.getColor(R.color.qs_sep_seekbar_bg_color)));
                } else if (!z2 || BaseQSResPool.globalThemeApplied()) {
                    oplusQsVerticalSeekBar.setSeekBarBackgroundColor(ColorStateList.valueOf(QsColorUtil.LIGHT_OS_BRIGHTNESS_SLIDER_DARK_BG_COLOR));
                } else {
                    oplusQsVerticalSeekBar.setSeekBarBackgroundColor(ColorStateList.valueOf(QsColorUtil.DRAG_MODE_BG_COLOR));
                }
            } else {
                oplusQsVerticalSeekBar.setSeekBarBackgroundColor(ColorStateList.valueOf(((AbsSeekBar) oplusQsVerticalSeekBar).mContext.getColor(R.color.qs_sep_seekbar_bg_color)));
            }
            oplusQsVerticalSeekBar.setProgressColor(ColorStateList.valueOf(QsColorUtil.QS_TILE_BG_INACTIVE_COLOR));
            return;
        }
        Context context = ((AbsSeekBar) oplusQsVerticalSeekBar).mContext;
        if (z3) {
            oplusQsVerticalSeekBar.setProgressColor(ColorStateList.valueOf(context.getColor(oplusQsVerticalSeekBar.progressColorInTheme)));
            return;
        }
        if (QsColorUtil.isIconNeedUseLightColor(context, oplusQsVerticalSeekBar.isThemeDisabled) || QsColorUtil.isLowGaussianLevelColor(((AbsSeekBar) oplusQsVerticalSeekBar).mContext, oplusQsVerticalSeekBar.isThemeDisabled)) {
            if (!z2) {
                oplusQsVerticalSeekBar.setSeekBarBackgroundColor(ColorStateList.valueOf(QsColorUtil.BRIGHTNESS_SLIDER_BG_COLOR));
            } else if (QsColorUtil.isLowGaussianLevelColor(((AbsSeekBar) oplusQsVerticalSeekBar).mContext, oplusQsVerticalSeekBar.isThemeDisabled)) {
                oplusQsVerticalSeekBar.setSeekBarBackgroundColor(ColorStateList.valueOf(QsColorUtil.DRAG_MODE_BG_LIGHT_COLOR));
            } else {
                oplusQsVerticalSeekBar.setSeekBarBackgroundColor(ColorStateList.valueOf(QsColorUtil.DRAG_MODE_BG_COLOR));
            }
            oplusQsVerticalSeekBar.setProgressColor(ColorStateList.valueOf(QsColorUtil.QS_TILE_BG_INACTIVE_COLOR));
            return;
        }
        if (!QsColorUtil.isIconNeedUseLightColorWhenDarkMode(((AbsSeekBar) oplusQsVerticalSeekBar).mContext, oplusQsVerticalSeekBar.isThemeDisabled) && !QsColorUtil.isLowGaussianLevelColorWhenDarkMode(((AbsSeekBar) oplusQsVerticalSeekBar).mContext, oplusQsVerticalSeekBar.isThemeDisabled)) {
            int color = ((AbsSeekBar) oplusQsVerticalSeekBar).mContext.getColor(!oplusQsVerticalSeekBar.isThemeDisabled ? R.color.status_bar_qs_brightness_slider_bg_color : R.color.status_bar_qs_brightness_slider_bg_color_default);
            int color2 = ((AbsSeekBar) oplusQsVerticalSeekBar).mContext.getColor(R.color.status_bar_qs_brightness_slider_progress_color);
            oplusQsVerticalSeekBar.setSeekBarBackgroundColor(ColorStateList.valueOf(color));
            oplusQsVerticalSeekBar.setProgressColor(ColorStateList.valueOf(color2));
            return;
        }
        if (ScrimUtil.isLowGaussianLevel(oplusQsVerticalSeekBar.getContext(), false)) {
            QsColorUtil.INSTANCE.getClass();
            if (QsColorUtil.isSuperPowerSaveState || ScrimUtil.isWallpaperBlurDisable()) {
                if (z2) {
                    oplusQsVerticalSeekBar.setSeekBarBackgroundColor(ColorStateList.valueOf(QsColorUtil.DRAG_MODE_BG_DARK_COLOR));
                } else {
                    oplusQsVerticalSeekBar.setSeekBarBackgroundColor(ColorStateList.valueOf(QsColorUtil.QS_TILE_BG_INACTIVE_DARK_COLOR));
                }
            } else if (z2) {
                oplusQsVerticalSeekBar.setSeekBarBackgroundColor(ColorStateList.valueOf(QsColorUtil.DRAG_MODE_BG_COLOR));
            } else {
                oplusQsVerticalSeekBar.setSeekBarBackgroundColor(ColorStateList.valueOf(QsColorUtil.LIGHT_OS_BRIGHTNESS_SLIDER_DARK_BG_COLOR));
            }
        } else if (z2) {
            oplusQsVerticalSeekBar.setSeekBarBackgroundColor(ColorStateList.valueOf(QsColorUtil.DRAG_MODE_BG_DARK_COLOR));
        } else {
            oplusQsVerticalSeekBar.setSeekBarBackgroundColor(ColorStateList.valueOf(QsColorUtil.QS_TILE_BG_INACTIVE_DARK_COLOR));
        }
        oplusQsVerticalSeekBar.setProgressColor(ColorStateList.valueOf(QsColorUtil.QS_TILE_BG_INACTIVE_COLOR));
    }

    @Override // com.android.systemui.plugins.qs.IQSSpotLightConfig
    public void updateSpotLightPath(Path path, Object obj) {
        if (obj instanceof OplusPathAdapter) {
            ((OplusPathAdapter) obj).addSmoothRoundRect(new RectF(getBackgroundRect()), getBackgroundRadius(), getBackgroundRadius(), Path.Direction.CW);
        } else {
            path.addRoundRect(new RectF(getBackgroundRect()), getBackgroundRadius(), getBackgroundRadius(), Path.Direction.CW);
        }
    }

    public OplusQsVerticalSeekBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.isDrawingWithMixColor = this.isSupportMixColor;
        this.mirrorScaleValue = 1.0f;
        OplusQsVerticalSeekBar$$ExternalSyntheticLambda0 oplusQsVerticalSeekBar$$ExternalSyntheticLambda0 = new OplusQsVerticalSeekBar$$ExternalSyntheticLambda0();
        oplusQsVerticalSeekBar$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.strokePaint$delegate = LazyKt__LazyJVMKt.lazy(oplusQsVerticalSeekBar$$ExternalSyntheticLambda0);
        this.seekBarChangeListenerWrapper = new OnSeekBarChangeListenerWrapper();
        this.oplusPathAdapter = new OplusPathAdapter(this.mClipProgressPath, 1);
        this.clipProgressRect = new RectF(this.mClipProgressRect);
        this.smoothCornerRadii = new float[8];
        this.tempRectFForOp = new RectF();
        this.tempDiffOpPath = new Path();
        this.inactiveThemeRes = Integer.valueOf(R.drawable.quicksettings_slider_bg);
        this.progressColorInTheme = R.color.status_bar_qs_brightness_slider_progress_color;
        this.backgroundRect = new Rect();
    }

    public OplusQsVerticalSeekBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.isDrawingWithMixColor = this.isSupportMixColor;
        this.mirrorScaleValue = 1.0f;
        OplusQsVerticalSeekBar$$ExternalSyntheticLambda0 oplusQsVerticalSeekBar$$ExternalSyntheticLambda0 = new OplusQsVerticalSeekBar$$ExternalSyntheticLambda0();
        oplusQsVerticalSeekBar$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.strokePaint$delegate = LazyKt__LazyJVMKt.lazy(oplusQsVerticalSeekBar$$ExternalSyntheticLambda0);
        this.seekBarChangeListenerWrapper = new OnSeekBarChangeListenerWrapper();
        this.oplusPathAdapter = new OplusPathAdapter(this.mClipProgressPath, 1);
        this.clipProgressRect = new RectF(this.mClipProgressRect);
        this.smoothCornerRadii = new float[8];
        this.tempRectFForOp = new RectF();
        this.tempDiffOpPath = new Path();
        this.inactiveThemeRes = Integer.valueOf(R.drawable.quicksettings_slider_bg);
        this.progressColorInTheme = R.color.status_bar_qs_brightness_slider_progress_color;
        this.backgroundRect = new Rect();
    }

    public OplusQsVerticalSeekBar(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.isDrawingWithMixColor = this.isSupportMixColor;
        this.mirrorScaleValue = 1.0f;
        OplusQsVerticalSeekBar$$ExternalSyntheticLambda0 oplusQsVerticalSeekBar$$ExternalSyntheticLambda0 = new OplusQsVerticalSeekBar$$ExternalSyntheticLambda0();
        oplusQsVerticalSeekBar$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.strokePaint$delegate = LazyKt__LazyJVMKt.lazy(oplusQsVerticalSeekBar$$ExternalSyntheticLambda0);
        this.seekBarChangeListenerWrapper = new OnSeekBarChangeListenerWrapper();
        this.oplusPathAdapter = new OplusPathAdapter(this.mClipProgressPath, 1);
        this.clipProgressRect = new RectF(this.mClipProgressRect);
        this.smoothCornerRadii = new float[8];
        this.tempRectFForOp = new RectF();
        this.tempDiffOpPath = new Path();
        this.inactiveThemeRes = Integer.valueOf(R.drawable.quicksettings_slider_bg);
        this.progressColorInTheme = R.color.status_bar_qs_brightness_slider_progress_color;
        this.backgroundRect = new Rect();
    }
}
