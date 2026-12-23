package com.vungle.ads.internal.network;

import com.dev47apps.obsdroidcam.AbstractC0195Cf;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.C0187Bf;
import com.dev47apps.obsdroidcam.C0227Gf;
import com.dev47apps.obsdroidcam.HgwGPDjtfZsNJM;
import com.dev47apps.obsdroidcam.Ho;
import com.dev47apps.obsdroidcam.InterfaceC2377fZsNJMl;
import com.dev47apps.obsdroidcam.N;
import com.dev47apps.obsdroidcam.oBRSAaYbLdH;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes3.dex */
public final class m {
    public final InterfaceC2377fZsNJMl a;
    public final com.vungle.ads.internal.network.converters.a b;

    static {
        new h();
    }

    public m(InterfaceC2377fZsNJMl interfaceC2377fZsNJMl, com.vungle.ads.internal.network.converters.a aVar) {
        N.m18278jtfZsNJMlC(interfaceC2377fZsNJMl, "rawCall");
        N.m18278jtfZsNJMlC(aVar, "responseConverter");
        this.a = interfaceC2377fZsNJMl;
        this.b = aVar;
    }

    public final void a(a aVar) {
        InterfaceC2377fZsNJMl interfaceC2377fZsNJMl;
        N.m18278jtfZsNJMlC(aVar, "callback");
        synchronized (this) {
            interfaceC2377fZsNJMl = this.a;
            Ho ho = Ho.f16996zyhKqkFVOX;
        }
        interfaceC2377fZsNJMl.mo18467EcrQTnpuWeUz(new l(this, aVar));
    }

    public final o a() {
        InterfaceC2377fZsNJMl interfaceC2377fZsNJMl;
        Object objM17575EcrQTnpuWeUzy;
        synchronized (this) {
            interfaceC2377fZsNJMl = this.a;
            Ho ho = Ho.f16996zyhKqkFVOX;
        }
        try {
            C0227Gf.zyhKqkFVOX zyhkqkfvox = C0227Gf.f16917EcrQTnpuWeUz;
            objM17575EcrQTnpuWeUzy = C0227Gf.m17575EcrQTnpuWeUzy(a(interfaceC2377fZsNJMl.execute()));
        } catch (Throwable th) {
            C0227Gf.zyhKqkFVOX zyhkqkfvox2 = C0227Gf.f16917EcrQTnpuWeUz;
            objM17575EcrQTnpuWeUzy = C0227Gf.m17575EcrQTnpuWeUzy(AbstractC0235Hf.m17633zyhKqkFVOX(th));
        }
        Throwable thM17583oBRSAaY = C0227Gf.m17583oBRSAaY(objM17575EcrQTnpuWeUzy);
        if (thM17583oBRSAaY != null) {
            boolean z = com.vungle.ads.internal.util.u.a;
            StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("[execute] Failed to parse response:  ");
            sbA.append(thM17583oBRSAaY.getLocalizedMessage());
            com.vungle.ads.internal.util.t.b("OkHttpCall", sbA.toString());
        }
        if (C0227Gf.m17582qkFVOXoBRSAaY(objM17575EcrQTnpuWeUzy)) {
            objM17575EcrQTnpuWeUzy = null;
        }
        return (o) objM17575EcrQTnpuWeUzy;
    }

    public final o a(C0187Bf c0187Bf) throws IllegalAccessException, IOException, InvocationTargetException {
        AbstractC0195Cf abstractC0195CfM17025zyhKqkFVOX = c0187Bf.m17025zyhKqkFVOX();
        if (abstractC0195CfM17025zyhKqkFVOX == null) {
            return null;
        }
        C0187Bf c0187BfM17046ixm = c0187Bf.m17021YbLdHgwGPDjtfZsN().m17030EcrQTnpuWeUzy(new k(abstractC0195CfM17025zyhKqkFVOX.contentType(), abstractC0195CfM17025zyhKqkFVOX.contentLength())).m17046ixm();
        int iM17015lCixm = c0187BfM17046ixm.m17015lCixm();
        if (iM17015lCixm >= 200 && iM17015lCixm < 300) {
            if (iM17015lCixm != 204 && iM17015lCixm != 205) {
                j jVar = new j(abstractC0195CfM17025zyhKqkFVOX);
                try {
                    return n.a(this.b.a(jVar), c0187BfM17046ixm);
                } catch (Throwable th) {
                    jVar.a();
                    throw th;
                }
            }
            abstractC0195CfM17025zyhKqkFVOX.close();
            return n.a(null, c0187BfM17046ixm);
        }
        try {
            oBRSAaYbLdH obrsaaybldh = new oBRSAaYbLdH();
            abstractC0195CfM17025zyhKqkFVOX.source().mo18357VOXoBRSAaYb(obrsaaybldh);
            AbstractC0195Cf.Companion.m17186zyhKqkFVOX(obrsaaybldh, abstractC0195CfM17025zyhKqkFVOX.contentType(), abstractC0195CfM17025zyhKqkFVOX.contentLength());
            o oVarA = n.a(c0187BfM17046ixm);
            HgwGPDjtfZsNJM.m23358zyhKqkFVOX(abstractC0195CfM17025zyhKqkFVOX, null);
            return oVarA;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                HgwGPDjtfZsNJM.m23358zyhKqkFVOX(abstractC0195CfM17025zyhKqkFVOX, th2);
                throw th3;
            }
        }
    }
}
