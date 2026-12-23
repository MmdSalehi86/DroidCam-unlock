package com.inmobi.media;

import android.content.Context;
import android.view.TextureView;
import android.view.View;

/* JADX INFO: renamed from: com.inmobi.media.p5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3002p5 extends TextureView {
    public float a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3002p5(Context context) {
        super(context);
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(context, "context");
        this.a = 1.0f;
        setFocusable(true);
        setFocusableInTouchMode(true);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        if (size != 0 && size2 != 0) {
            float f = this.a;
            if (f > 0.0f) {
                int i3 = (int) (size / f);
                if (i3 <= size2) {
                    setMeasuredDimension(size, i3);
                    return;
                } else {
                    setMeasuredDimension((int) (size2 * f), size2);
                    return;
                }
            }
        }
        super.onMeasure(i, i2);
    }

    public final void setAspectRatio(float f) {
        if (this.a <= 0.0f) {
            return;
        }
        this.a = f;
        requestLayout();
    }
}
