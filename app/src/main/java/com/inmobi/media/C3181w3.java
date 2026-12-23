package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs;
import com.dev47apps.obsdroidcam.vIEcrQTn;

/* JADX INFO: renamed from: com.inmobi.media.w3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3181w3 extends AbstractC0628fl implements InterfaceC1907DjtfZs {
    public int a;
    public final /* synthetic */ String b;
    public final /* synthetic */ C3239y9 c;
    public final /* synthetic */ C2609a0 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3181w3(String str, C3239y9 c3239y9, C2609a0 c2609a0, vIEcrQTn viecrqtn) {
        super(1, viecrqtn);
        this.b = str;
        this.c = c3239y9;
        this.d = c2609a0;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(vIEcrQTn viecrqtn) {
        return new C3181w3(this.b, this.c, this.d, viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs
    public final Object invoke(Object obj) {
        return ((C3181w3) create((vIEcrQTn) obj)).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i = this.a;
        try {
            if (i == 0) {
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
                E3 e3 = E3.a;
                if (E3.e()) {
                    int maxRetries = E3.c().getMaxRetries();
                    String str = this.b;
                    Z2 z2 = new Z2(str, true, false, maxRetries + 1, 197);
                    C3239y9 c3239y9 = this.c;
                    if (c3239y9 != null) {
                        com.dev47apps.obsdroidcam.N.m18281oBRSAaY("E3", "access$getTAG$p(...)");
                        c3239y9.a("E3", "Received click (" + str + ") for pinging over HTTP");
                    }
                    C2609a0 c2609a0 = this.d;
                    C3239y9 c3239y10 = this.c;
                    this.a = 1;
                    if (e3.a(z2, c2609a0, c3239y10, this) == objM18390jtfZsNJMlC) {
                        return objM18390jtfZsNJMlC;
                    }
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            }
        } catch (Exception e) {
            C3239y9 c3239y11 = this.c;
            if (c3239y11 != null) {
                E3 e4 = E3.a;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("E3", "access$getTAG$p(...)");
                c3239y11.b("E3", "SDK encountered unexpected error in pinging click; " + e.getMessage());
            }
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
