package com.inmobi.media;

import android.content.Context;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.AbstractC1865OXoBRSA;
import com.dev47apps.obsdroidcam.C0227Gf;
import com.dev47apps.obsdroidcam.C1451y;
import com.dev47apps.obsdroidcam.C2350wGPDjtfZsNJMl;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import com.inmobi.media.core.config.models.AdConfig;

/* JADX INFO: loaded from: classes3.dex */
public final class Af extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public int a;
    public /* synthetic */ Object b;
    public final /* synthetic */ AdConfig.OmidConfig c;
    public final /* synthetic */ Context d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Af(AdConfig.OmidConfig omidConfig, Context context, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.c = omidConfig;
        this.d = context;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        Af af = new Af(this.c, this.d, viecrqtn);
        af.b = obj;
        return af;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        return ((Af) create((InterfaceC2206gwGPDjtfZsNJM) obj, (vIEcrQTn) obj2)).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x00b3, code lost:
    
        if (r15 == r1) goto L33;
     */
    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objM17575EcrQTnpuWeUzy;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i = this.a;
        try {
            if (i != 0) {
                if (i == 1) {
                    AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
                }
                return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
            }
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            AdConfig.OmidConfig omidConfig = this.c;
            C0227Gf.zyhKqkFVOX zyhkqkfvox = C0227Gf.f16917EcrQTnpuWeUz;
            this.a = 1;
            String url = omidConfig.getUrl();
            int maxRetries = omidConfig.getMaxRetries();
            int retryInterval = omidConfig.getRetryInterval();
            C1451y c1451y = AbstractC2779gf.a;
            obj = AbstractC1865OXoBRSA.m23873qkFVOXoBRSAaY(C2350wGPDjtfZsNJMl.m25589EcrQTnpuWeUzy(), new Hf(new Xe(url, null, null, null, new Vi(maxRetries, retryInterval * 1000, 0), false, 46), null), this);
            if (obj == objM18390jtfZsNJMlC) {
            }
            return objM18390jtfZsNJMlC;
            objM17575EcrQTnpuWeUzy = C0227Gf.m17575EcrQTnpuWeUzy((String) obj);
        } catch (Throwable th) {
            C0227Gf.zyhKqkFVOX zyhkqkfvox2 = C0227Gf.f16917EcrQTnpuWeUz;
            objM17575EcrQTnpuWeUzy = C0227Gf.m17575EcrQTnpuWeUzy(AbstractC0235Hf.m17633zyhKqkFVOX(th));
        }
        if (C0227Gf.m17583oBRSAaY(objM17575EcrQTnpuWeUzy) != null) {
            Df.b.set(0);
        }
        Context context = this.d;
        if (C0227Gf.m17579puWeUzyhK(objM17575EcrQTnpuWeUzy)) {
            String str = (String) objM17575EcrQTnpuWeUzy;
            Df.b.set(1);
            Gf gf = Df.c;
            if (gf == null) {
                gf = new Gf(context);
                Df.c = gf;
            }
            this.b = objM17575EcrQTnpuWeUzy;
            this.a = 2;
            Object objM23873qkFVOXoBRSAaY = AbstractC1865OXoBRSA.m23873qkFVOXoBRSAaY(C2350wGPDjtfZsNJMl.m25589EcrQTnpuWeUzy(), new Ff(gf, str, null), this);
            if (objM23873qkFVOXoBRSAaY != com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC()) {
                objM23873qkFVOXoBRSAaY = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
            }
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
