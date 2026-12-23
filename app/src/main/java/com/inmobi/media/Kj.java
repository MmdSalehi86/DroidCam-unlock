package com.inmobi.media;

import android.graphics.Bitmap;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.AbstractC2253ZsNJMlC;
import com.dev47apps.obsdroidcam.C0227Gf;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import com.squareup.picasso.Picasso;

/* JADX INFO: loaded from: classes3.dex */
public final class Kj extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public /* synthetic */ Object a;
    public final /* synthetic */ C2655bk b;
    public final /* synthetic */ Mj c;
    public final /* synthetic */ String d;
    public final /* synthetic */ Bitmap.Config e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Kj(C2655bk c2655bk, Mj mj, String str, Bitmap.Config config, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.b = c2655bk;
        this.c = mj;
        this.d = str;
        this.e = config;
    }

    public static final void a(C2655bk c2655bk, Bitmap bitmap) {
        c2655bk.setImageBitmap(bitmap);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        Kj kj = new Kj(this.b, this.c, this.d, this.e, viecrqtn);
        kj.a = obj;
        return kj;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        return ((Kj) create((InterfaceC2206gwGPDjtfZsNJM) obj, (vIEcrQTn) obj2)).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objM17575EcrQTnpuWeUzy;
        C3239y9 c3239y9;
        com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        Mj mj = this.c;
        String str = this.d;
        Bitmap.Config config = this.e;
        try {
            C0227Gf.zyhKqkFVOX zyhkqkfvox = C0227Gf.f16917EcrQTnpuWeUz;
            Picasso picasso = C2780gg.a;
            objM17575EcrQTnpuWeUzy = C0227Gf.m17575EcrQTnpuWeUzy(C2780gg.b(mj.a).load(str).tag(mj.c).transform(new C2651bg(config)).get());
        } catch (Throwable th) {
            C0227Gf.zyhKqkFVOX zyhkqkfvox2 = C0227Gf.f16917EcrQTnpuWeUz;
            objM17575EcrQTnpuWeUzy = C0227Gf.m17575EcrQTnpuWeUzy(AbstractC0235Hf.m17633zyhKqkFVOX(th));
        }
        Mj mj2 = this.c;
        Throwable thM17583oBRSAaY = C0227Gf.m17583oBRSAaY(objM17575EcrQTnpuWeUzy);
        if (thM17583oBRSAaY != null && (c3239y9 = mj2.b) != null) {
            c3239y9.b("StaticCompanionLoader", "Companion Load Exception: " + thM17583oBRSAaY.getMessage());
        }
        if (C0227Gf.m17582qkFVOXoBRSAaY(objM17575EcrQTnpuWeUzy)) {
            objM17575EcrQTnpuWeUzy = null;
        }
        final Bitmap bitmap = (Bitmap) objM17575EcrQTnpuWeUzy;
        if (bitmap == null) {
            throw new C3009pc("Companion Load Error");
        }
        final C2655bk c2655bk = this.b;
        return AbstractC2253ZsNJMlC.m25400zyhKqkFVOX(c2655bk.post(new Runnable() { // from class: com.dev47apps.obsdroidcam.f2
            @Override // java.lang.Runnable
            public final void run() {
                com.inmobi.media.Kj.a(c2655bk, bitmap);
            }
        }));
    }
}
