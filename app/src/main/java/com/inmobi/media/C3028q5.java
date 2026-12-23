package com.inmobi.media;

import android.graphics.drawable.Drawable;
import androidx.core.content.ContextCompat;
import androidx.media3.extractor.mp4.HYC.SpZuYIVeht;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.dev47apps.obsdroidcam.vIEcrQTn;

/* JADX INFO: renamed from: com.inmobi.media.q5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3028q5 extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public /* synthetic */ Object a;
    public final /* synthetic */ C3053r5 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ int f;
    public final /* synthetic */ int g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3028q5(C3053r5 c3053r5, int i, int i2, int i3, int i4, int i5, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.b = c3053r5;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.f = i4;
        this.g = i5;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        C3028q5 c3028q5 = new C3028q5(this.b, this.c, this.d, this.e, this.f, this.g, viecrqtn);
        c3028q5.a = obj;
        return c3028q5;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        return ((C3028q5) create((InterfaceC2206gwGPDjtfZsNJM) obj, (vIEcrQTn) obj2)).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        Drawable drawableM4036oBRSAaY = ContextCompat.m4036oBRSAaY(this.b.getContext(), this.c);
        if (drawableM4036oBRSAaY == null) {
            C3053r5 c3053r5 = this.b;
            InterfaceC3213x9 interfaceC3213x9 = c3053r5.b;
            if (interfaceC3213x9 != null) {
                ((C3239y9) interfaceC3213x9).b(SpZuYIVeht.dXS, "CustomView drawable for " + ((int) c3053r5.a) + " cannot be created");
            }
            return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        }
        this.b.a(drawableM4036oBRSAaY, this.d, this.e, this.f, this.g);
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
