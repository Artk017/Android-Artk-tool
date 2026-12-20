package com.oplus.systemui.common.clock;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.BidiFormatter;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import android.widget.TextView;
import com.android.systemui.R;
import com.android.systemui.common.clock.OplusClockEx;
import com.android.systemui.statusbar.policy.RedOneStyleObserver;
import com.oplus.systemui.R$styleable;
import com.oplusos.systemui.util.OpUtils;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.Locale;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: go/retraceme ac85d5f01262ee281400f29579dd7f85ac886d644225340b0a4f3cb558028215 */
/* JADX INFO: loaded from: classes3.dex */
public final class OplusClockExImpl extends OplusClockEx {
    private static final String COLON_FONT_CENTER = "ss01";
    public static final Companion Companion = new Companion();
    private static final String LOCALE_LANGUAGE_AR = "ar";
    public boolean mIsDateTimePanel;

    /* JADX INFO: compiled from: go/retraceme ac85d5f01262ee281400f29579dd7f85ac886d644225340b0a4f3cb558028215 */
    public final class Companion {
    }

    /* JADX INFO: renamed from: com.oplus.systemui.common.clock.OplusClockExImpl$setTextWithRedOneStyle$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme ac85d5f01262ee281400f29579dd7f85ac886d644225340b0a4f3cb558028215 */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ TextView $clock;
        public /* synthetic */ CharSequence $time;

        @Override // java.lang.Runnable
        public final void run() {
            this.$clock.setText(this.$time);
        }
    }

    public OplusClockExImpl(Context context) {
    }

    @Override // com.android.systemui.common.clock.OplusClockEx
    public void init(Context context, AttributeSet attributeSet, int i) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.OplusQSClock, i, 0);
        this.mIsDateTimePanel = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // com.android.systemui.common.clock.OplusClockEx
    public boolean setTextWithRedOneStyle(TextView textView, CharSequence charSequence, boolean z) {
        boolean z2 = RedOneStyleObserver.Companion.getInstance().isRedOneStyle;
        if (!this.mIsDateTimePanel || !z2 || OpUtils.isPacManVersion()) {
            if (!TextUtils.equals(textView.getText(), charSequence)) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                anonymousClass1.$clock = textView;
                anonymousClass1.$time = charSequence;
                VarHandle.storeStoreFence();
                textView.post(anonymousClass1);
            }
            if (OpUtils.isPacManVersion()) {
                Context context = textView.getContext();
                textView.setTextColor(context.getColor(OpUtils.isGoogleDarkTheme(context) ? R.color.op_pm_turquoise : R.color.op_pm_tint_color));
            }
            return false;
        }
        StringBuilder sb = new StringBuilder(charSequence);
        if (LOCALE_LANGUAGE_AR.equals(StringsKt__StringsKt.trim(Locale.getDefault().getLanguage()).toString())) {
            Iterator it = CollectionsKt___CollectionsKt.minus(StringsKt__StringsKt.getIndices(charSequence), 1).iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                if (sb.charAt(iIntValue) == ':') {
                    sb = sb.replace(iIntValue, iIntValue + 1, "\u200e∶");
                    break;
                }
            }
        }
        SpannableString spannableString = new SpannableString(sb);
        for (int i = 0; i < 2; i++) {
            if (sb.charAt(i) == '1') {
                spannableString.setSpan(new ForegroundColorSpan(textView.getContext().getColor(R.color.red_clock_hour_color)), i, i + 1, 0);
            }
        }
        textView.setFontFeatureSettings(COLON_FONT_CENTER);
        textView.setText(BidiFormatter.getInstance().unicodeWrap(spannableString), TextView.BufferType.SPANNABLE);
        return true;
    }
}
