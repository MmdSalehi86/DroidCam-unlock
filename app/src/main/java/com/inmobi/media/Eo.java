package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.AbstractC2253ZsNJMlC;
import com.dev47apps.obsdroidcam.C0100;
import com.dev47apps.obsdroidcam.C1451y;
import com.dev47apps.obsdroidcam.EcrQTnpu;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.InterfaceC2437x288c8471;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes3.dex */
public final class Eo extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public int a;
    public final /* synthetic */ String b;
    public final /* synthetic */ InterfaceC3213x9 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Eo(String str, InterfaceC3213x9 interfaceC3213x9, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.b = str;
        this.c = interfaceC3213x9;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        return new Eo(this.b, this.c, viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        return new Eo(this.b, this.c, (vIEcrQTn) obj2).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        Bo bo;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i = this.a;
        if (i == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            Io io = Io.a;
            InterfaceC2437x288c8471 interfaceC2437x288c8471A = Io.a(this.b, this.c);
            this.a = 1;
            obj = interfaceC2437x288c8471A.mo22120RSAaY(this);
            if (obj == objM18390jtfZsNJMlC) {
                return objM18390jtfZsNJMlC;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        }
        InterfaceC2650bf interfaceC2650bf = (InterfaceC2650bf) obj;
        Io io2 = Io.a;
        if (interfaceC2650bf != null && Fl.a(interfaceC2650bf)) {
            C0100 c0100D = interfaceC2650bf.d();
            Charset charset = EcrQTnpu.f22756EcrQTnpuWeUzy;
            if (c0100D.mo20790RSAaY(charset).length() > 0 && (bo = Io.c) != null) {
                String str = this.b;
                C1451y c1451y = AbstractC2779gf.a;
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(interfaceC2650bf, "<this>");
                String strMo20790RSAaY = interfaceC2650bf.d().mo20790RSAaY(charset);
                InterfaceC3213x9 interfaceC3213x9 = this.c;
                String str2 = this.b;
                if (interfaceC3213x9 != null) {
                    ((C3239y9) interfaceC3213x9).c("WebResourceHandler", "downloadResourceAndSaveToCache() response received: " + str2);
                }
                com.dev47apps.obsdroidcam.Ho ho = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                AbstractC2253ZsNJMlC.m25400zyhKqkFVOX(bo.a(str, strMo20790RSAaY, this.c));
            }
        }
        return interfaceC2650bf;
    }
}
