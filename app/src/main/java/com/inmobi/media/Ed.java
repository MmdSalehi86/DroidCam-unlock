package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0450bl;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.AbstractC1865OXoBRSA;
import com.dev47apps.obsdroidcam.AbstractC1972bLdHgwGPDjt;
import com.dev47apps.obsdroidcam.C2350wGPDjtfZsNJMl;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import com.inmobi.media.ads.network.inmobiJson.model.JsonAssetObject;
import com.inmobi.media.ads.network.inmobiJson.model.NativeMedia;

/* JADX INFO: loaded from: classes3.dex */
public final class Ed extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public int a;
    public final /* synthetic */ Qd b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Ed(Qd qd, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.b = qd;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        return new Ed(this.b, viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        return new Ed(this.b, (vIEcrQTn) obj2).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0077  */
    /* JADX WARN: Code duplicated, block: B:24:0x007c  */
    /* JADX WARN: Code duplicated, block: B:26:0x007f  */
    /* JADX WARN: Code duplicated, block: B:28:0x0085  */
    /* JADX WARN: Code duplicated, block: B:29:0x008d  */
    /* JADX WARN: Code duplicated, block: B:31:0x0093  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d0  */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00d2, code lost:
    
        if (r14 == r0) goto L38;
     */
    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        Qd qd;
        JsonAssetObject assetsObject;
        NativeMedia media;
        InterfaceC3213x9 interfaceC3213x9L;
        Object objM19723ixm;
        InterfaceC3213x9 interfaceC3213x9L2;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i = this.a;
        if (i == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            Qd qd2 = this.b;
            InterfaceC3213x9 interfaceC3213x9L3 = qd2.l();
            if (interfaceC3213x9L3 != null) {
                ((C3239y9) interfaceC3213x9L3).a("NativeLoadingState", "fireAdLoadCalledBeacons - firing ad load called beacons");
            }
            ((Aj) qd2.g.getValue()).a(C2805hf.a);
            Qd qd3 = this.b;
            this.a = 1;
            qd3.getClass();
            if (AbstractC1865OXoBRSA.m23873qkFVOXoBRSAaY(C2350wGPDjtfZsNJMl.m25590ixm(), new Fd(qd3, null), this) != objM18390jtfZsNJMlC) {
            }
            return objM18390jtfZsNJMlC;
        }
        if (i == 1) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        } else if (i == 2) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            qd = this.b;
            assetsObject = qd.b.b.getAssetsObject();
            if (assetsObject != null) {
                media = assetsObject.getMedia();
            } else {
                media = null;
            }
            if (media == null) {
                interfaceC3213x9L2 = qd.l();
                if (interfaceC3213x9L2 != null) {
                    ((C3239y9) interfaceC3213x9L2).a("NativeLoadingState", "listenToVideoLoadAndErrorEvents - no media assets, skipping");
                }
            } else {
                interfaceC3213x9L = qd.l();
                if (interfaceC3213x9L != null) {
                    ((C3239y9) interfaceC3213x9L).a("NativeLoadingState", "listenToVideoLoadAndErrorEvents - media assets found, setting up listener");
                }
                AbstractC1972bLdHgwGPDjt.m24308RSAaYb(qd.e, null, null, new Hd(new Kd(((C3242yc) qd.b.g.getValue()).e), null, qd), 3, null);
            }
            Qd qd4 = this.b;
            this.a = 3;
            qd4.getClass();
            objM19723ixm = AbstractC0450bl.m19723ixm(new Nd(qd4, null), this);
            if (objM19723ixm != com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC()) {
                objM19723ixm = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
            }
        } else {
            if (i != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        Df df = Df.a;
        this.a = 2;
        if (df.a(this) != objM18390jtfZsNJMlC) {
            qd = this.b;
            assetsObject = qd.b.b.getAssetsObject();
            if (assetsObject != null) {
                media = assetsObject.getMedia();
            } else {
                media = null;
            }
            if (media == null) {
                interfaceC3213x9L2 = qd.l();
                if (interfaceC3213x9L2 != null) {
                    ((C3239y9) interfaceC3213x9L2).a("NativeLoadingState", "listenToVideoLoadAndErrorEvents - no media assets, skipping");
                }
            } else {
                interfaceC3213x9L = qd.l();
                if (interfaceC3213x9L != null) {
                    ((C3239y9) interfaceC3213x9L).a("NativeLoadingState", "listenToVideoLoadAndErrorEvents - media assets found, setting up listener");
                }
                AbstractC1972bLdHgwGPDjt.m24308RSAaYb(qd.e, null, null, new Hd(new Kd(((C3242yc) qd.b.g.getValue()).e), null, qd), 3, null);
            }
            Qd qd5 = this.b;
            this.a = 3;
            qd5.getClass();
            objM19723ixm = AbstractC0450bl.m19723ixm(new Nd(qd5, null), this);
            if (objM19723ixm != com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC()) {
                objM19723ixm = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
            }
        }
        return objM18390jtfZsNJMlC;
    }
}
