package com.luckyzyx.luckytool.hook.utils;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.view.View;
import androidx.core.app.NotificationCompat;
import com.luckyzyx.luckytool.utils.FuncUtilsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: VolumeBarPercent.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a4\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000b¨\u0006\f"}, d2 = {"drawVolumeBarPercent", "", "Landroid/view/View;", "canvas", "Landroid/graphics/Canvas;", NotificationCompat.CATEGORY_PROGRESS, "", "max", "barRect", "Landroid/graphics/Rect;", "color", "", "app"}, k = 2, mv = {2, 4, 0}, xi = 48)
public final class VolumeBarPercentKt {
    public static final void drawVolumeBarPercent(View view, Canvas canvas, int i, int i2, Rect rect, String color) {
        float width;
        float height;
        float f;
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(color, "color");
        if (i2 <= 0 || view.getWidth() <= 0 || view.getHeight() <= 0) {
            return;
        }
        int i3 = (i * 100) / i2;
        TextPaint textPaint = new TextPaint();
        textPaint.setAntiAlias(true);
        textPaint.setColor(Color.parseColor(color));
        textPaint.setTextSize(FuncUtilsKt.getDp(12.0f));
        textPaint.setTextAlign(Paint.Align.CENTER);
        textPaint.setTypeface(Typeface.DEFAULT_BOLD);
        if (rect != null) {
            width = rect.exactCenterX();
            f = rect.top;
            height = rect.height();
        } else {
            width = view.getWidth() / 2.0f;
            height = view.getHeight();
            f = 0.0f;
        }
        float f2 = (f + (height * 0.25f)) - (view.getResources().getDisplayMetrics().density * 10.0f);
        float textSize = textPaint.getTextSize();
        canvas.drawText(i3 + "%", width, RangesKt.coerceIn(f2, textSize, RangesKt.coerceAtLeast(view.getHeight() - (textPaint.getTextSize() * 0.25f), textSize)), textPaint);
    }
}
