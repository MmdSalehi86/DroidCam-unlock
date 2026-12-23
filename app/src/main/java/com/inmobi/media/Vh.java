package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.C0572ea;
import com.dev47apps.obsdroidcam.InterfaceC1049p2;
import com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class Vh extends AbstractC0628fl implements InterfaceC1907DjtfZs {
    public final /* synthetic */ Xh a;
    public final /* synthetic */ Nb b;
    public final /* synthetic */ JSONObject c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Vh(Xh xh, Nb nb, JSONObject jSONObject, vIEcrQTn viecrqtn) {
        super(1, viecrqtn);
        this.a = xh;
        this.b = nb;
        this.c = jSONObject;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(vIEcrQTn viecrqtn) {
        return new Vh(this.a, this.b, this.c, viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs
    public final Object invoke(Object obj) {
        return ((Vh) create((vIEcrQTn) obj)).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0047 A[Catch: Exception -> 0x002a, TRY_LEAVE, TryCatch #0 {Exception -> 0x002a, blocks: (B:3:0x0006, B:11:0x0025, B:16:0x002c, B:17:0x0031, B:18:0x0032, B:20:0x0036, B:23:0x003b, B:25:0x003f, B:27:0x0043, B:29:0x0047), top: B:34:0x0006 }] */
    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        try {
            Pb pb = this.a.e;
            Nb nb = this.b;
            pb.getClass();
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(nb, "eventLogLevel");
            int iOrdinal = pb.a.ordinal();
            if (iOrdinal == 0) {
                this.a.g.add(this.c);
            } else if (iOrdinal != 1) {
                if (iOrdinal != 2) {
                    if (iOrdinal != 3) {
                        throw new C0572ea();
                    }
                    if (nb == Nb.STATE) {
                        this.a.g.add(this.c);
                    }
                } else if (nb == Nb.ERROR || nb == Nb.STATE) {
                    this.a.g.add(this.c);
                }
            } else if (nb == Nb.DEBUG || nb == Nb.ERROR || nb == Nb.STATE) {
                this.a.g.add(this.c);
            }
        } catch (Exception e) {
            this.a.getClass();
            InterfaceC1049p2 interfaceC1049p2 = AbstractC2619aa.a;
            AbstractC3109t9.a(e);
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
