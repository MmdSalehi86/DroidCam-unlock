package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.dev47apps.obsdroidcam.C1451y;
import com.dev47apps.obsdroidcam.EcrQTnpu;
import com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import com.inmobi.media.ads.network.common.model.AdResponse;
import java.util.Objects;

/* JADX INFO: renamed from: com.inmobi.media.yo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3254yo extends S0 {
    public final Ze b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3254yo(Ze ze, C3239y9 c3239y9) {
        super(c3239y9);
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(ze, "networkRequest");
        this.b = ze;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.inmobi.media.S0
    public final Object a(vIEcrQTn viecrqtn) throws Throwable {
        C3228xo c3228xo;
        if (viecrqtn instanceof C3228xo) {
            c3228xo = (C3228xo) viecrqtn;
            int i = c3228xo.c;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                c3228xo.c = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                c3228xo = new C3228xo(this, (AbstractC1771ixm) viecrqtn);
            }
        } else {
            c3228xo = new C3228xo(this, (AbstractC1771ixm) viecrqtn);
        }
        Object objA = c3228xo.a;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i2 = c3228xo.c;
        if (i2 == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA);
            C3074s0 c3074s0 = C3074s0.a;
            Ze ze = this.b;
            c3228xo.c = 1;
            objA = c3074s0.a(ze, c3228xo);
            if (objA == objM18390jtfZsNJMlC) {
                return objM18390jtfZsNJMlC;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA);
        }
        InterfaceC2650bf interfaceC2650bf = (InterfaceC2650bf) objA;
        C1451y c1451y = AbstractC2779gf.a;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(interfaceC2650bf, "<this>");
        return interfaceC2650bf.d().mo20790RSAaY(EcrQTnpu.f22756EcrQTnpuWeUzy);
    }

    @Override // com.inmobi.media.S0
    public final com.dev47apps.obsdroidcam.Ho a(AdResponse adResponse, InterfaceC1907DjtfZs interfaceC1907DjtfZs) {
        Objects.toString(adResponse);
        W0.a(adResponse, this.a, interfaceC1907DjtfZs);
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
