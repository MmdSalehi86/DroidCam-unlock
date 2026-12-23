package com.inmobi.media;

import android.content.Context;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.C1451y;
import com.dev47apps.obsdroidcam.EcrQTnpu;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class Cc extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public int a;
    public final /* synthetic */ Dc b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Cc(Dc dc, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.b = dc;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        return new Cc(this.b, viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        return new Cc(this.b, (vIEcrQTn) obj2).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objA;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i = this.a;
        if (i == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            Dc dc = this.b;
            String str = dc.a;
            int i2 = dc.b;
            int i3 = dc.c;
            C1451y c1451y = AbstractC2779gf.a;
            dc.g = new Xe(str, null, null, null, new Vi(i2, i3 * 1000, 0), false, 46);
            Dc dc2 = this.b;
            Xe xe = dc2.g;
            Context context = AbstractC2757fj.a;
            if (context != null) {
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(context, "context");
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("mraid_js_store", "sharePrefFile");
                ConcurrentHashMap concurrentHashMap = Qa.b;
                Qa qaA = Pa.a(context, "mraid_js_store");
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("last_ts", "key");
                if ((System.currentTimeMillis() / ((long) 1000)) - qaA.a.getLong("last_ts", 0L) > dc2.d && xe != null) {
                    F9 f9 = (F9) Ve.c.getValue();
                    this.a = 1;
                    objA = f9.a.a(xe, this);
                    if (objA == objM18390jtfZsNJMlC) {
                        return objM18390jtfZsNJMlC;
                    }
                }
            }
            return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        objA = obj;
        InterfaceC2650bf interfaceC2650bf = (InterfaceC2650bf) objA;
        Context context2 = AbstractC2757fj.a;
        if (!Fl.a(interfaceC2650bf)) {
            Dc dc3 = this.b;
            InterfaceC3213x9 interfaceC3213x9 = dc3.e;
            if (interfaceC3213x9 != null) {
                String str2 = dc3.f;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "access$getTAG$p(...)");
                ((C3239y9) interfaceC3213x9).b(str2, "Getting MRAID Js from server failed.");
            }
        } else if (context2 != null) {
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(context2, "context");
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("mraid_js_store", "sharePrefFile");
            ConcurrentHashMap concurrentHashMap2 = Qa.b;
            Qa qaA2 = Pa.a(context2, "mraid_js_store");
            C1451y c1451y2 = AbstractC2779gf.a;
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(interfaceC2650bf, "<this>");
            String strMo20790RSAaY = interfaceC2650bf.d().mo20790RSAaY(EcrQTnpu.f22756EcrQTnpuWeUzy);
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("mraid_js_string", "key");
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(strMo20790RSAaY, "value");
            qaA2.a("mraid_js_string", strMo20790RSAaY, false);
            qaA2.a("last_ts", System.currentTimeMillis() / ((long) 1000), false);
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
