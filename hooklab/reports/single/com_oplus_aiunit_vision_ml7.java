package com.oplus.aiunit.vision;

import android.content.res.Resources;
import android.os.CountDownTimer;
import android.widget.Button;

/* JADX INFO: loaded from: classes18.dex */
public final class ml7 extends CountDownTimer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Button f24558a;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Resources f24559c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ml7(Button button, String str, Resources resources) {
        super(3000L, 1000L);
        this.f24558a = button;
        this.b = str;
        this.f24559c = resources;
    }

    @Override // android.os.CountDownTimer
    public final void onFinish() {
        String str = this.b;
        Button button = this.f24558a;
        button.setText(str);
        button.setTextColor(this.f24559c.getColor(com.support.dialog.R.color.coui_bottom_alert_dialog_button_warning_color, null));
        button.setEnabled(true);
    }

    @Override // android.os.CountDownTimer
    public final void onTick(long j) {
        StringBuilder sb = new StringBuilder(this.b);
        sb.append(" (" + ((j / 1000) + 1) + ")");
        this.f24558a.setText(sb.toString());
    }
}
