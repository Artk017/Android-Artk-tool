package com.tencent.mm.ui.chatting.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import com.tencent.mm.R;

/* JADX INFO: loaded from: classes5.dex */
public class FoldableChatTextItemView extends LinearLayout {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public o3.q f249641d;

    public FoldableChatTextItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    private void setTagObject(MotionEvent motionEvent) {
        setTag(R.id.ohu, new int[]{(int) motionEvent.getRawX(), (int) motionEvent.getRawY()});
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i17, int i18) {
        super.onMeasure(i17, i18);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        setTagObject(motionEvent);
        o3.q qVar = this.f249641d;
        if (qVar != null) {
            qVar.a(motionEvent);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setFoldTextListener(f0 f0Var) {
    }

    public void setMaxHeight(int i17) {
    }

    public void setOnGestureListener(GestureDetector.OnGestureListener onGestureListener) {
        this.f249641d = new o3.q(getContext(), onGestureListener);
    }

    public FoldableChatTextItemView(Context context, AttributeSet attributeSet, int i17) {
        super(context, attributeSet, i17);
    }
}
