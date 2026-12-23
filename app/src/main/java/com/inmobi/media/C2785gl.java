package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.C0100;
import com.dev47apps.obsdroidcam.C1451y;
import com.dev47apps.obsdroidcam.EcrQTnpu;
import com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs;
import com.dev47apps.obsdroidcam.InterfaceC2437x288c8471;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import com.inmobi.media.core.config.models.SignalsConfig;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Objects;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.inmobi.media.gl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2785gl extends AbstractC0628fl implements InterfaceC1907DjtfZs {
    public int a;
    public final /* synthetic */ SignalsConfig.UnifiedIdServiceConfig b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2785gl(SignalsConfig.UnifiedIdServiceConfig unifiedIdServiceConfig, vIEcrQTn viecrqtn) {
        super(1, viecrqtn);
        this.b = unifiedIdServiceConfig;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(vIEcrQTn viecrqtn) {
        return new C2785gl(this.b, viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs
    public final Object invoke(Object obj) {
        return new C2785gl(this.b, (vIEcrQTn) obj).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x00ca, code lost:
    
        if (r2.a(r4, r12) == r0) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00df, code lost:
    
        if (r1.a(r3, r13, r12) == r0) goto L26;
     */
    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i = this.a;
        if (i != 0) {
            if (i == 1) {
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            } else {
                if (i != 2 && i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            }
            return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        }
        AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        String url = this.b.getUrl();
        Hh hh = AbstractC3223xj.a;
        C3027q4 c3027q4 = AbstractC2768g4.a;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(SignalsConfig.class, "clazz");
        Ze zeA = new C3018pl(url, new Zk(((SignalsConfig) AbstractC2768g4.a.a(SignalsConfig.class)).getIncludeIds()), AbstractC2757fj.c, this.b.getMaxRetries(), this.b.getRetryInterval(), this.b.getTimeout()).a();
        HashMap map = new HashMap();
        C3172vk c3172vk = C3172vk.a;
        C3172vk.b("UnifiedIdNetworkCallRequested", map, EnumC3276zk.SDK);
        InterfaceC2437x288c8471 interfaceC2437x288c8471A = ((F9) Ve.i.getValue()).a(zeA);
        C2836il.d = interfaceC2437x288c8471A;
        this.a = 1;
        obj = interfaceC2437x288c8471A.mo22120RSAaY(this);
        if (obj != objM18390jtfZsNJMlC) {
        }
        return objM18390jtfZsNJMlC;
        InterfaceC2650bf interfaceC2650bf = (InterfaceC2650bf) obj;
        Objects.toString(interfaceC2650bf);
        C1451y c1451y = AbstractC2779gf.a;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(interfaceC2650bf, "<this>");
        C0100 c0100D = interfaceC2650bf.d();
        Charset charset = EcrQTnpu.f22756EcrQTnpuWeUzy;
        c0100D.mo20790RSAaY(charset);
        C2836il c2836il = C2836il.a;
        C2836il.e = new C2914ll(interfaceC2650bf, C2836il.c);
        if (Fl.a(interfaceC2650bf)) {
            C2914ll c2914ll = C2836il.e;
            if (c2914ll != null) {
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(interfaceC2650bf, "<this>");
                JSONObject jSONObject = new JSONObject(interfaceC2650bf.d().mo20790RSAaY(charset));
                this.a = 2;
            }
            return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        }
        C2914ll c2914ll2 = C2836il.e;
        if (c2914ll2 != null) {
            int iC = interfaceC2650bf.c();
            String strE = interfaceC2650bf.e();
            this.a = 3;
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
