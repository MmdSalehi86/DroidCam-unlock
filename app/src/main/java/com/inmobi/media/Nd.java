package com.inmobi.media;

import android.view.View;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.AbstractC1865OXoBRSA;
import com.dev47apps.obsdroidcam.AbstractC1972bLdHgwGPDjt;
import com.dev47apps.obsdroidcam.C0572ea;
import com.dev47apps.obsdroidcam.C2350wGPDjtfZsNJMl;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.dev47apps.obsdroidcam.InterfaceC2437x288c8471;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import com.inmobi.media.ads.network.inmobiJson.model.JsonAssetObject;
import com.inmobi.media.ads.network.inmobiJson.model.NativeMedia;

/* JADX INFO: loaded from: classes3.dex */
public final class Nd extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public C2622ad a;
    public int b;
    public /* synthetic */ Object c;
    public final /* synthetic */ Qd d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Nd(Qd qd, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.d = qd;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        Nd nd = new Nd(this.d, viecrqtn);
        nd.c = obj;
        return nd;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        Nd nd = new Nd(this.d, (vIEcrQTn) obj2);
        nd.c = (InterfaceC2206gwGPDjtfZsNJM) obj;
        return nd.invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:39:0x00da  */
    /* JADX WARN: Code duplicated, block: B:41:0x0100  */
    /* JADX WARN: Code duplicated, block: B:43:0x0106  */
    /* JADX WARN: Code duplicated, block: B:45:0x010e  */
    /* JADX WARN: Code duplicated, block: B:47:0x013e  */
    /* JADX WARN: Code duplicated, block: B:49:0x0142  */
    /* JADX WARN: Code duplicated, block: B:51:0x014a  */
    /* JADX WARN: Code duplicated, block: B:55:0x019b  */
    /* JADX WARN: Code duplicated, block: B:58:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:62:0x01a9  */
    /* JADX WARN: Instruction removed from duplicated block: B:39:0x00da, please report this as an issue */
    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        E6 c3174vm;
        InterfaceC2437x288c8471 interfaceC2437x288c8471M24307EcrQTnpuWeUzy;
        NativeMedia media;
        View view;
        K6 k6;
        InterfaceC3213x9 interfaceC3213x9L;
        C2622ad c2622ad;
        Object objM23873qkFVOXoBRSAaY;
        C2622ad c2622ad2;
        InterfaceC3213x9 interfaceC3213x9L2;
        InterfaceC3213x9 interfaceC3213x9L3;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i = this.b;
        if (i == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM = (InterfaceC2206gwGPDjtfZsNJM) this.c;
            InterfaceC3213x9 interfaceC3213x9L4 = this.d.l();
            if (interfaceC3213x9L4 != null) {
                ((C3239y9) interfaceC3213x9L4).a("NativeLoadingState", "loadMediaViews - building experience loader");
            }
            Qd qd = this.d;
            Rc rc = qd.b;
            AbstractC2739f1 abstractC2739f1 = qd.d;
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(rc, "nativeAdUnitComponent");
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(abstractC2739f1, "adSessionManager");
            JsonAssetObject assetsObject = rc.b.getAssetsObject();
            String type = (assetsObject == null || (media = assetsObject.getMedia()) == null) ? null : media.getType();
            if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(type, "static")) {
                c3174vm = new Oj(rc, abstractC2739f1);
            } else {
                c3174vm = com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(type, "video") ? new C3174vm(rc, abstractC2739f1) : new C2630al(rc, abstractC2739f1);
            }
            interfaceC2437x288c8471M24307EcrQTnpuWeUzy = AbstractC1972bLdHgwGPDjt.m24307EcrQTnpuWeUzy(interfaceC2206gwGPDjtfZsNJM, null, null, new Md(c3174vm, null), 3, null);
            InterfaceC2437x288c8471 interfaceC2437x288c8471M24307EcrQTnpuWeUzy2 = AbstractC1972bLdHgwGPDjt.m24307EcrQTnpuWeUzy(interfaceC2206gwGPDjtfZsNJM, null, null, new Ld(this.d, null), 3, null);
            Qd qd2 = this.d;
            this.c = interfaceC2437x288c8471M24307EcrQTnpuWeUzy;
            this.b = 1;
            obj = qd2.a(interfaceC2437x288c8471M24307EcrQTnpuWeUzy2, this);
            if (obj != objM18390jtfZsNJMlC) {
            }
            return objM18390jtfZsNJMlC;
        }
        if (i == 1) {
            interfaceC2437x288c8471M24307EcrQTnpuWeUzy = (InterfaceC2437x288c8471) this.c;
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        } else {
            if (i == 2) {
                view = (View) this.c;
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
                k6 = (K6) obj;
                if (k6 instanceof H6) {
                    interfaceC3213x9L3 = this.d.l();
                    if (interfaceC3213x9L3 != null) {
                        ((C3239y9) interfaceC3213x9L3).a("NativeLoadingState", "Experience Result Failure - errorCode: " + ((int) ((H6) k6).a));
                    }
                    this.d.a(((H6) k6).a);
                } else {
                    if (!(k6 instanceof I6)) {
                        if (k6 instanceof J6) {
                            throw new C0572ea();
                        }
                        interfaceC3213x9L = this.d.l();
                        if (interfaceC3213x9L != null) {
                            ((C3239y9) interfaceC3213x9L).a("NativeLoadingState", "Experience Result UnAvailable - no media view");
                        }
                        Qd qd3 = this.d;
                        Jl jl = ((J6) k6).a;
                        C2661c0 c2661c0 = qd3.a.a.d;
                        Rc rc2 = qd3.b;
                        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(rc2, "<this>");
                        c2622ad = new C2622ad(jl, c2661c0, new Ri(rc2.a.b.g));
                        C3242yc c3242yc = (C3242yc) this.d.b.g.getValue();
                        this.c = view;
                        this.a = c2622ad;
                        this.b = 3;
                        c3242yc.getClass();
                        objM23873qkFVOXoBRSAaY = AbstractC1865OXoBRSA.m23873qkFVOXoBRSAaY(C2350wGPDjtfZsNJMl.m25590ixm(), new C3190wc(c3242yc, null), this);
                        if (objM23873qkFVOXoBRSAaY != com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC()) {
                            objM23873qkFVOXoBRSAaY = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                        }
                        if (objM23873qkFVOXoBRSAaY != objM18390jtfZsNJMlC) {
                            c2622ad2 = c2622ad;
                        }
                        return objM18390jtfZsNJMlC;
                    }
                    interfaceC3213x9L2 = this.d.l();
                    if (interfaceC3213x9L2 != null) {
                        ((C3239y9) interfaceC3213x9L2).a("NativeLoadingState", "Experience Result Success - mediaView loaded");
                    }
                    Qd qd4 = this.d;
                    I6 i6 = (I6) k6;
                    Jl jl2 = i6.b;
                    C2661c0 c2661c1 = qd4.a.a.d;
                    Rc rc3 = qd4.b;
                    com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(rc3, "<this>");
                    this.d.a(i6.a, view, new C2622ad(jl2, c2661c1, new Ri(rc3.a.b.g)));
                }
                return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
            }
            if (i != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c2622ad2 = this.a;
            view = (View) this.c;
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        }
        this.d.a(null, view, c2622ad2);
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        View view2 = (View) obj;
        this.c = view2;
        this.b = 2;
        Object objMo22120RSAaY = interfaceC2437x288c8471M24307EcrQTnpuWeUzy.mo22120RSAaY(this);
        if (objMo22120RSAaY != objM18390jtfZsNJMlC) {
            view = view2;
            obj = objMo22120RSAaY;
            k6 = (K6) obj;
            if (k6 instanceof H6) {
                interfaceC3213x9L3 = this.d.l();
                if (interfaceC3213x9L3 != null) {
                    ((C3239y9) interfaceC3213x9L3).a("NativeLoadingState", "Experience Result Failure - errorCode: " + ((int) ((H6) k6).a));
                }
                this.d.a(((H6) k6).a);
            } else if (!(k6 instanceof I6)) {
                interfaceC3213x9L2 = this.d.l();
                if (interfaceC3213x9L2 != null) {
                    ((C3239y9) interfaceC3213x9L2).a("NativeLoadingState", "Experience Result Success - mediaView loaded");
                }
                Qd qd5 = this.d;
                I6 i7 = (I6) k6;
                Jl jl3 = i7.b;
                C2661c0 c2661c2 = qd5.a.a.d;
                Rc rc4 = qd5.b;
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(rc4, "<this>");
                this.d.a(i7.a, view, new C2622ad(jl3, c2661c2, new Ri(rc4.a.b.g)));
            } else {
                if (k6 instanceof J6) {
                    throw new C0572ea();
                }
                interfaceC3213x9L = this.d.l();
                if (interfaceC3213x9L != null) {
                    ((C3239y9) interfaceC3213x9L).a("NativeLoadingState", "Experience Result UnAvailable - no media view");
                }
                Qd qd6 = this.d;
                Jl jl4 = ((J6) k6).a;
                C2661c0 c2661c3 = qd6.a.a.d;
                Rc rc5 = qd6.b;
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(rc5, "<this>");
                c2622ad = new C2622ad(jl4, c2661c3, new Ri(rc5.a.b.g));
                C3242yc c3242yc2 = (C3242yc) this.d.b.g.getValue();
                this.c = view;
                this.a = c2622ad;
                this.b = 3;
                c3242yc2.getClass();
                objM23873qkFVOXoBRSAaY = AbstractC1865OXoBRSA.m23873qkFVOXoBRSAaY(C2350wGPDjtfZsNJMl.m25590ixm(), new C3190wc(c3242yc2, null), this);
                if (objM23873qkFVOXoBRSAaY != com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC()) {
                    objM23873qkFVOXoBRSAaY = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                }
                if (objM23873qkFVOXoBRSAaY != objM18390jtfZsNJMlC) {
                    c2622ad2 = c2622ad;
                    this.d.a(null, view, c2622ad2);
                }
            }
            return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        }
        return objM18390jtfZsNJMlC;
    }
}
