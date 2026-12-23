package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.AbstractC2104HgwGPDjtfZsNJMl;
import com.dev47apps.obsdroidcam.C0365Ye;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.InterfaceC2025vIEcrQTnpuWeUzy;
import com.dev47apps.obsdroidcam.crQTnpuWeUzyh;
import com.dev47apps.obsdroidcam.jtfZsNJMl;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import com.inmobi.media.core.config.models.RootConfig;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class Lh extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public String a;
    public C0365Ye b;
    public int c;
    public /* synthetic */ Object d;
    public final /* synthetic */ Mh e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Lh(Mh mh, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.e = mh;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        Lh lh = new Lh(this.e, viecrqtn);
        lh.d = obj;
        return lh;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        Lh lh = new Lh(this.e, (vIEcrQTn) obj2);
        lh.d = (InterfaceC2025vIEcrQTnpuWeUzy) obj;
        return lh.invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        InterfaceC2025vIEcrQTnpuWeUzy interfaceC2025vIEcrQTnpuWeUzy;
        String str;
        C0365Ye c0365Ye;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i = this.c;
        if (i == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            interfaceC2025vIEcrQTnpuWeUzy = (InterfaceC2025vIEcrQTnpuWeUzy) this.d;
            str = AbstractC2757fj.c;
            if (str == null) {
                return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
            }
            c0365Ye = new C0365Ye();
            c0365Ye.f18220hKqkFVOX = Mh.a(this.e);
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c0365Ye = this.b;
            str = this.a;
            interfaceC2025vIEcrQTnpuWeUzy = (InterfaceC2025vIEcrQTnpuWeUzy) this.d;
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        }
        String str2 = str;
        InterfaceC2025vIEcrQTnpuWeUzy interfaceC2025vIEcrQTnpuWeUzy2 = interfaceC2025vIEcrQTnpuWeUzy;
        while (!((Collection) c0365Ye.f18220hKqkFVOX).isEmpty()) {
            List list = (List) c0365Ye.f18220hKqkFVOX;
            c0365Ye.f18220hKqkFVOX = AbstractC2104HgwGPDjtfZsNJMl.m24801fZsNJMl();
            Sh sh = (Sh) this.e.b.getValue();
            C3027q4 c3027q4 = AbstractC2768g4.a;
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(RootConfig.class, "clazz");
            RootConfig rootConfig = (RootConfig) AbstractC2768g4.a.a(RootConfig.class);
            sh.getClass();
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str2, "accountId");
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(rootConfig, "rootConfig");
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(list, "configRequestContexts");
            crQTnpuWeUzyh crqtnpuweuzyhM22680RSAaYb = jtfZsNJMl.m22680RSAaYb(new Ph(list, sh, str2, rootConfig, null));
            Kh kh = new Kh(this.e, interfaceC2025vIEcrQTnpuWeUzy2, c0365Ye);
            this.d = interfaceC2025vIEcrQTnpuWeUzy2;
            this.a = str2;
            this.b = c0365Ye;
            this.c = 1;
            if (crqtnpuweuzyhM22680RSAaYb.collect(kh, this) == objM18390jtfZsNJMlC) {
                return objM18390jtfZsNJMlC;
            }
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
