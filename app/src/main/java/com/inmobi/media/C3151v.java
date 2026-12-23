package com.inmobi.media;

import android.graphics.Bitmap;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.AbstractC1987vIEcrQTnp;
import com.dev47apps.obsdroidcam.C2502rQTnpuWeU;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import com.squareup.picasso.Picasso;

/* JADX INFO: renamed from: com.inmobi.media.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3151v extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public int a;
    public final /* synthetic */ C3177w b;
    public final /* synthetic */ String c;
    public final /* synthetic */ C2655bk d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3151v(C3177w c3177w, String str, C2655bk c2655bk, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.b = c3177w;
        this.c = str;
        this.d = c2655bk;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        return new C3151v(this.b, this.c, this.d, viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        return ((C3151v) create((InterfaceC2206gwGPDjtfZsNJM) obj, (vIEcrQTn) obj2)).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i = this.a;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            return obj;
        }
        AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        C3177w c3177w = this.b;
        String str = this.c;
        C2655bk c2655bk = this.d;
        this.a = 1;
        C2502rQTnpuWeU c2502rQTnpuWeU = new C2502rQTnpuWeU(com.dev47apps.obsdroidcam.O.m18337ixm(this), 1);
        c2502rQTnpuWeU.m25895ZsNJMlCixm();
        c2502rQTnpuWeU.mo19477lCixm(new C3099t(c3177w));
        Picasso picasso = C2780gg.a;
        C2780gg.b(c3177w.a).load(str).tag(c3177w.e).transform(new C2651bg(Bitmap.Config.RGB_565)).into(c2655bk, new C3125u(c3177w, c2502rQTnpuWeU));
        Object objM25889VOXoBRSAa = c2502rQTnpuWeU.m25889VOXoBRSAa();
        if (objM25889VOXoBRSAa == com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC()) {
            AbstractC1987vIEcrQTnp.m24393ixm(this);
        }
        return objM25889VOXoBRSAa == objM18390jtfZsNJMlC ? objM18390jtfZsNJMlC : objM25889VOXoBRSAa;
    }
}
