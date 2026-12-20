package com.oplus.systemui.statusbar.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Dumpable;
import android.view.View;
import android.widget.TextView;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.biometrics.BiometricMessageDeferral$$ExternalSyntheticOutline0;
import com.android.systemui.broadcast.ActionReceiver$$ExternalSyntheticOutline1;
import com.android.systemui.res.R$styleable;
import com.android.systemui.statusbar.policy.Clock;
import com.android.systemui.util.ColorUtilKt;
import com.oplus.systemui.statusbar.pipeline.shared.ui.binder.StatClockViewBinding;
import com.oplus.systemui.statusbar.seeding.anim.CoordAnimIcon;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: go/retraceme ac85d5f01262ee281400f29579dd7f85ac886d644225340b0a4f3cb558028215 */
/* JADX INFO: loaded from: classes4.dex */
public final class StatClock extends Clock implements CoordAnimIcon, Dumpable {
    public static final Companion Companion = new Companion();
    private static final String TAG = "StatClock";
    private static final String VISILILITY_FROM_MODEL = "visibility_from_model";
    private StatClockViewBinding binding;
    public int cachedMinutesLayoutWidth;
    public boolean clockVisibleByModel;
    public float darkIntensity;
    public boolean hideSecBySeeding;
    private String lastSecondsText;
    public int layoutLeft;
    public int paddingEnd;
    public final boolean showDark;
    public int tint;
    private final ArrayList<Rect> tmpRectList;
    public float transXForCoord;

    /* JADX INFO: compiled from: go/retraceme ac85d5f01262ee281400f29579dd7f85ac886d644225340b0a4f3cb558028215 */
    public final class Companion {
    }

    public StatClock(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.tmpRectList = new ArrayList<>();
        this.layoutLeft = -1;
        this.clockVisibleByModel = true;
        this.cachedMinutesLayoutWidth = -1;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R$styleable.Clock, 0, 0);
        try {
            this.showDark = typedArrayObtainStyledAttributes.getBoolean(1, true);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // android.util.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("StatClock state: ");
        printWriter.println("  view: " + this);
        printWriter.println("  location: " + getLocationOnScreen()[0]);
        printWriter.println("  transXForCoord: " + getTransXForCoord());
        printWriter.println("  paddingStart: " + getPaddingStart() + ", paddingEnd: " + this.paddingEnd);
        BiometricMessageDeferral$$ExternalSyntheticOutline0.m("  secondsFixedWidth: ", getSecondsFixedWidth(), printWriter);
        printWriter.println("  cachedMinutesLayoutWidth: " + this.cachedMinutesLayoutWidth);
        BiometricMessageDeferral$$ExternalSyntheticOutline0.m("  measuredWidth: ", getMeasuredWidth(), printWriter);
        printWriter.println("  showSeconds: " + this.mShowSeconds);
        printWriter.println("  text: " + ((Object) getText()));
        OplusLockIconView$$ExternalSyntheticOutline0.m(printWriter, "  hideSecBySeeding: ", this.hideSecBySeeding);
        printWriter.println("  lastSecondsText: " + this.lastSecondsText);
        ActionReceiver$$ExternalSyntheticOutline1.m("  tint: ", ColorUtilKt.hexColorString(Integer.valueOf(getCurrentTextColor())), printWriter);
    }

    public final StatClockViewBinding getBinding() {
        return this.binding;
    }

    @Override // com.android.systemui.statusbar.policy.Clock
    public int getSecondsWidthExtraPadding() {
        return getPaddingStart() + this.paddingEnd;
    }

    @Override // com.oplus.systemui.statusbar.seeding.anim.CoordAnimIcon
    public float getTransXForCoord() {
        return this.transXForCoord;
    }

    @Override // com.android.systemui.statusbar.policy.Clock, android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        this.paddingEnd = getContext().getResources().getDimensionPixelSize(R.dimen.status_bar_clock_padding_end);
        super.onAttachedToWindow();
    }

    @Override // com.android.systemui.statusbar.policy.Clock, android.widget.TextView, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        updateConfigurationChanged(configuration);
    }

    @Override // com.android.systemui.statusbar.policy.Clock, com.android.systemui.plugins.DarkIconDispatcher.DarkReceiver
    public void onDarkChanged(ArrayList<Rect> arrayList, float f, int i) {
        this.darkIntensity = f;
        if (this.showDark) {
            this.tmpRectList.clear();
            this.tmpRectList.addAll(arrayList);
            this.tint = i;
            super.onDarkChanged(arrayList, f, i);
        }
    }

    @Override // com.android.systemui.statusbar.policy.Clock, android.view.View
    public final void onDetachedFromWindow() {
        this.binding = null;
        super.onDetachedFromWindow();
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        if (getTransXForCoord() == 0.0f) {
            super.onDraw(canvas);
            return;
        }
        canvas.save();
        canvas.translate(getTransXForCoord(), 0.0f);
        super.onDraw(canvas);
        canvas.restore();
    }

    @Override // android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int width;
        super.onLayout(z, i, i2, i3, i4);
        int[] locationOnScreen = getLocationOnScreen();
        if (locationOnScreen != null) {
            if (!(locationOnScreen.length == 0)) {
                int i5 = this.layoutLeft;
                int i6 = locationOnScreen[0];
                if (i5 != i6) {
                    this.layoutLeft = i6;
                    onDarkChanged((ArrayList) CollectionsKt___CollectionsKt.toMutableList((Collection) this.tmpRectList), this.darkIntensity, this.tint);
                }
            }
        }
        StatClockViewBinding statClockViewBinding = this.binding;
        if (statClockViewBinding != null) {
            int i7 = getLocationOnScreen()[0];
            if (getSecondsFixedWidth() > 0) {
                width = getSecondsFixedWidth();
            } else if (this.mShowSeconds) {
                width = computeSecondsFixedLayoutWidth();
            } else {
                width = this.cachedMinutesLayoutWidth;
                if (width <= 0) {
                    width = getWidth();
                }
            }
            statClockViewBinding.onLayoutAreasChanged(TuplesKt.to(Integer.valueOf(i7), Integer.valueOf(this.cachedMinutesLayoutWidth + i7)), TuplesKt.to(Integer.valueOf(i7), Integer.valueOf(i7 + width)));
        }
    }

    @Override // com.android.systemui.statusbar.policy.Clock, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        if (this.mShowSeconds) {
            super.onMeasure(i, i2);
            return;
        }
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.stat_clock_size);
        String string = getText().toString();
        TextPaint paint = getPaint();
        paint.setTextSize(dimensionPixelSize);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(getPaddingStart() + this.paddingEnd + ((int) paint.measureText(string)), 1073741824), i2);
    }

    @Override // com.android.systemui.statusbar.policy.Clock, android.widget.TextView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        Bundle bundle = parcelable instanceof Bundle ? (Bundle) parcelable : null;
        if (bundle != null && bundle.containsKey(VISILILITY_FROM_MODEL)) {
            this.clockVisibleByModel = bundle.getBoolean(VISILILITY_FROM_MODEL);
        }
        super.onRestoreInstanceState(parcelable);
    }

    @Override // com.android.systemui.statusbar.policy.Clock, android.widget.TextView, android.view.View
    public Bundle onSaveInstanceState() {
        Bundle bundle = (Bundle) super.onSaveInstanceState();
        bundle.putBoolean(VISILILITY_FROM_MODEL, this.clockVisibleByModel);
        return bundle;
    }

    @Override // com.android.systemui.statusbar.policy.Clock
    public final void refreshWidth() {
        CharSequence text = getText();
        String string = text != null ? text.toString() : null;
        if (string == null) {
            string = "";
        }
        String strStripSecondsFromClockText = Clock.stripSecondsFromClockText(string);
        if (strStripSecondsFromClockText.length() == 0) {
            strStripSecondsFromClockText = "00:00";
        }
        this.cachedMinutesLayoutWidth = getSecondsWidthExtraPadding() + ((int) getPaint().measureText(strStripSecondsFromClockText));
        super.refreshWidth();
    }

    @Override // com.android.systemui.statusbar.policy.Clock
    public final void reloadDimens() {
        reloadStatClockDimens();
    }

    public final void reloadStatClockDimens() {
        setTextSize(0, getContext().getResources().getDimensionPixelSize(R.dimen.stat_clock_size));
        this.paddingEnd = getContext().getResources().getDimensionPixelSize(R.dimen.status_bar_clock_padding_end);
        refreshWidth();
    }

    public final void setBinding(StatClockViewBinding statClockViewBinding) {
        this.binding = statClockViewBinding;
    }

    public final void setHideSecBySeeding(boolean z) {
        CharSequence charSequence;
        CharSequence text;
        String string;
        if (this.hideSecBySeeding == z) {
            return;
        }
        this.hideSecBySeeding = z;
        if (z && this.mShowSeconds && (text = getText()) != null && (string = text.toString()) != null) {
            String strStripSecondsFromClockText = Clock.stripSecondsFromClockText(string);
            if (strStripSecondsFromClockText.length() != 0 && !TextUtils.equals(strStripSecondsFromClockText, getText())) {
                super.setText(strStripSecondsFromClockText, TextView.BufferType.NORMAL);
            }
        }
        refreshWidth();
        if (z || !this.mShowSeconds || (charSequence = this.lastSecondsText) == null) {
            return;
        }
        setText(charSequence);
    }

    @Override // android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        String string;
        if (this.mShowSeconds && charSequence != null) {
            this.lastSecondsText = charSequence.toString();
        }
        if (this.hideSecBySeeding && this.mShowSeconds && charSequence != null && (string = charSequence.toString()) != null) {
            charSequence = Clock.stripSecondsFromClockText(string);
        }
        if (TextUtils.equals(charSequence, getText())) {
            return;
        }
        super.setText(charSequence, bufferType);
    }

    @Override // com.oplus.systemui.statusbar.seeding.anim.CoordAnimIcon
    public void setTransXForCoord(float f) {
        if (this.transXForCoord == f) {
            return;
        }
        this.transXForCoord = f;
        invalidate();
    }

    public void updateConfigurationChanged(Configuration configuration) {
        Clock.refreshCachedIntegerFormat();
        reloadStatClockDimens();
    }

    public StatClock(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    public /* synthetic */ StatClock(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public StatClock(Context context) {
        this(context, null, 0, 6, null);
    }
}
