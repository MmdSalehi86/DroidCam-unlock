package com.inmobi.media;

import android.transition.TransitionManager;
import android.widget.RelativeLayout;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import com.inmobi.media.videoPlayer.model.VideoViewPosition;

/* JADX INFO: loaded from: classes3.dex */
public final class U7 extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public final /* synthetic */ V7 a;
    public final /* synthetic */ VideoViewPosition b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U7(vIEcrQTn viecrqtn, V7 v7, VideoViewPosition videoViewPosition) {
        super(2, viecrqtn);
        this.a = v7;
        this.b = videoViewPosition;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        return new U7(viecrqtn, this.a, this.b);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        return new U7((vIEcrQTn) obj2, this.a, this.b).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        TransitionManager.beginDelayedTransition(this.a.n);
        this.a.e.setVideoViewPosition(this.b);
        int iB = (int) (R5.b() * this.b.getWidth());
        int iB2 = (int) (R5.b() * this.b.getHeight());
        K1 k1 = this.a.n;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(iB, iB2);
        if (this.a.e.getVideoViewPosition() != null) {
            layoutParams.setMargins((int) (R5.b() * this.b.getX()), (int) (R5.b() * this.b.getY()), 0, 0);
        }
        k1.setLayoutParams(layoutParams);
        if (this.a.i > 0 && this.a.j > 0) {
            V7 v7 = this.a;
            K1 k2 = v7.n;
            int i = v7.i;
            int i2 = this.a.j;
            k2.getClass();
            if (i > 0 && i2 > 0) {
                k2.a = i / i2;
                k2.requestLayout();
            }
        }
        this.a.n.requestLayout();
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
