package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import com.inmobi.media.core.config.models.CrashConfig;

/* JADX INFO: loaded from: classes3.dex */
public final class Wa extends AbstractC0628fl implements InterfaceC1907DjtfZs {
    public int a;
    public final /* synthetic */ Xa b;
    public final /* synthetic */ C2645ba c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Wa(Xa xa, C2645ba c2645ba, vIEcrQTn viecrqtn) {
        super(1, viecrqtn);
        this.b = xa;
        this.c = c2645ba;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(vIEcrQTn viecrqtn) {
        return new Wa(this.b, this.c, viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs
    public final Object invoke(Object obj) {
        return new Wa(this.b, this.c, (vIEcrQTn) obj).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0074, code lost:
    
        if (com.inmobi.media.Xa.a(r6, r1, r5) == r0) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x009d, code lost:
    
        if (com.inmobi.media.Xa.a(r6, r1, r5) == r0) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00ca, code lost:
    
        if (com.inmobi.media.Xa.a(r6, r1, r5) == r0) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00cc, code lost:
    
        return r0;
     */
    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i = this.a;
        if (i == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            CrashConfig.ANRConfig anr = this.b.a.getAnr();
            if (!Hl.a(this.c)) {
                return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
            }
            if (this.c instanceof D1) {
                F5.a.getClass();
                if (F5.t() && anr.getAppExitReason().getUseForReporting() && this.b.c.d.a()) {
                    C2645ba c2645ba = this.c;
                    c2645ba.getClass();
                    com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("ANREvent", "<set-?>");
                    c2645ba.a = "ANREvent";
                    Xa xa = this.b;
                    C2645ba c2645ba2 = this.c;
                    this.a = 1;
                }
            }
            if ((this.c instanceof C3202wo) && anr.getWatchdog().getUseForReporting() && this.b.c.c.a()) {
                Xa xa2 = this.b;
                C2645ba c2645ba3 = this.c;
                this.a = 2;
            } else {
                if (!(this.c instanceof C2640b5)) {
                    return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                }
                if (this.b.a.getCrashConfig().getEnabled() && this.b.c.a.a()) {
                    Xa xa3 = this.b;
                    C2645ba c2645ba4 = this.c;
                    this.a = 3;
                }
            }
        } else {
            if (i != 1 && i != 2 && i != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        }
        this.b.a();
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
