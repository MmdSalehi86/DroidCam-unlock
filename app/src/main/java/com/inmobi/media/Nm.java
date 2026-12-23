package com.inmobi.media;

import android.content.Context;
import android.view.ViewGroup;
import android.webkit.URLUtil;
import android.widget.FrameLayout;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC1456y4;
import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.AbstractC1865OXoBRSA;
import com.dev47apps.obsdroidcam.AbstractC1972bLdHgwGPDjt;
import com.dev47apps.obsdroidcam.AbstractC2145VOXoBRSAa;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.dev47apps.obsdroidcam.C2350wGPDjtfZsNJMl;
import com.dev47apps.obsdroidcam.InterfaceC0912m0;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.dev47apps.obsdroidcam.RSAaYbLdHgwGPDjtfZ;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class Nm extends AbstractC2973o2 {
    public final InterfaceC2206gwGPDjtfZsNJM b;
    public final Om c;
    public final com.dev47apps.obsdroidcam.S8 d;
    public final C3239y9 e;
    public final ArrayList f;
    public final ArrayList g;
    public InterfaceC3060rc h;
    public S3 i;
    public ViewGroup j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Nm(Context context, InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM, Om om, com.dev47apps.obsdroidcam.S8 s8, C3239y9 c3239y9) {
        super(context);
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(context, "context");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(interfaceC2206gwGPDjtfZsNJM, "coroutineScope");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(om, "videoExperienceModel");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(s8, "mediaEventFlow");
        this.b = interfaceC2206gwGPDjtfZsNJM;
        this.c = om;
        this.d = s8;
        this.e = c3239y9;
        this.f = new ArrayList();
        this.g = new ArrayList();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0081, code lost:
    
        if (b(r0) == r1) goto L25;
     */
    @Override // com.inmobi.media.AbstractC2973o2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(AbstractC1771ixm abstractC1771ixm) throws Throwable {
        Am am;
        Nm nm;
        if (abstractC1771ixm instanceof Am) {
            am = (Am) abstractC1771ixm;
            int i = am.d;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                am.d = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                am = new Am(this, abstractC1771ixm);
            }
        } else {
            am = new Am(this, abstractC1771ixm);
        }
        Object objM23873qkFVOXoBRSAaY = am.b;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i2 = am.d;
        if (i2 != 0) {
            if (i2 == 1) {
                nm = am.a;
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(objM23873qkFVOXoBRSAaY);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(objM23873qkFVOXoBRSAaY);
            }
            return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        }
        AbstractC0235Hf.m17632EcrQTnpuWeUzy(objM23873qkFVOXoBRSAaY);
        C3239y9 c3239y9 = this.e;
        if (c3239y9 != null) {
            c3239y9.a("VideoExperienceManager", "load Called - mediaFiles count: " + this.c.c.size());
        }
        AbstractC1456y4 abstractC1456y4M25590ixm = C2350wGPDjtfZsNJMl.m25590ixm();
        Bm bm = new Bm(this, null);
        am.a = this;
        am.d = 1;
        objM23873qkFVOXoBRSAaY = AbstractC1865OXoBRSA.m23873qkFVOXoBRSAaY(abstractC1456y4M25590ixm, bm, am);
        if (objM23873qkFVOXoBRSAaY != objM18390jtfZsNJMlC) {
            nm = this;
        }
        return objM18390jtfZsNJMlC;
        nm.h = (InterfaceC3060rc) objM23873qkFVOXoBRSAaY;
        am.a = null;
        am.d = 2;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00de  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(AbstractC1771ixm abstractC1771ixm) throws Throwable {
        Cm cm;
        Nm nm;
        C3239y9 c3239y9;
        if (abstractC1771ixm instanceof Cm) {
            cm = (Cm) abstractC1771ixm;
            int i = cm.d;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                cm.d = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                cm = new Cm(this, abstractC1771ixm);
            }
        } else {
            cm = new Cm(this, abstractC1771ixm);
        }
        Object objM25057RSAaYb = cm.b;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i2 = cm.d;
        if (i2 != 0) {
            if (i2 == 1) {
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(objM25057RSAaYb);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                nm = cm.a;
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(objM25057RSAaYb);
            }
            nm.j = (ViewGroup) objM25057RSAaYb;
            c3239y9 = this.e;
            if (c3239y9 != null) {
                c3239y9.a("VideoExperienceManager", "Video Experience Load Success");
            }
            return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        }
        AbstractC0235Hf.m17632EcrQTnpuWeUzy(objM25057RSAaYb);
        C3239y9 c3239y10 = this.e;
        if (c3239y10 != null) {
            c3239y10.a("VideoExperienceManager", "loadVideoExperience - getting sorted media files");
        }
        cm.d = 1;
        ArrayList arrayList = this.c.c;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(arrayList, "mediaFiles");
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            Ol ol = (Ol) obj;
            if (URLUtil.isHttpUrl(ol.c) || URLUtil.isHttpsUrl(ol.c)) {
                arrayList2.add(obj);
            }
        }
        objM25057RSAaYb = AbstractC2145VOXoBRSAa.m25057RSAaYb(new Um(arrayList2, ((double) AbstractC2837im.a(this.c.a)) / ((double) 1000), this.c.d, null), cm);
        if (objM25057RSAaYb != objM18390jtfZsNJMlC) {
        }
        return objM18390jtfZsNJMlC;
        List list = (List) objM25057RSAaYb;
        ArrayList arrayList3 = new ArrayList(RSAaYbLdHgwGPDjtfZ.m24611ixm(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList3.add(((Ol) it.next()).c);
        }
        InterfaceC3060rc interfaceC3060rc = this.h;
        if (interfaceC3060rc == null) {
            com.dev47apps.obsdroidcam.N.m18280zyhKqkFVOX("mediaPlayer");
            interfaceC3060rc = null;
        }
        cm.a = this;
        cm.d = 2;
        objM25057RSAaYb = ((C2778ge) interfaceC3060rc).a(arrayList3, cm);
        if (objM25057RSAaYb != objM18390jtfZsNJMlC) {
            nm = this;
            nm.j = (ViewGroup) objM25057RSAaYb;
            c3239y9 = this.e;
            if (c3239y9 != null) {
                c3239y9.a("VideoExperienceManager", "Video Experience Load Success");
            }
            return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        }
        return objM18390jtfZsNJMlC;
    }

    public final void c() {
        com.dev47apps.obsdroidcam.S8 s8;
        InterfaceC0912m0 interfaceC0912m0M24308RSAaYb;
        C3239y9 c3239y9 = this.e;
        if (c3239y9 != null) {
            c3239y9.a("VideoExperienceManager", "observeCompanionAdEvents - setting up companion ad event observers");
        }
        if (this.c.b.isEmpty()) {
            return;
        }
        C3239y9 c3239y10 = this.e;
        if (c3239y10 != null) {
            c3239y10.a("VideoExperienceManager", "observeCompanionAdEvents - collecting companion ad events");
        }
        S3 s3 = this.i;
        if (s3 != null && (s8 = s3.d) != null && (interfaceC0912m0M24308RSAaYb = AbstractC1972bLdHgwGPDjt.m24308RSAaYb(this.b, null, null, new Em(s8, null, this), 3, null)) != null) {
            ArrayList arrayList = this.f;
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(interfaceC0912m0M24308RSAaYb, "<this>");
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(arrayList, "activeJobs");
            arrayList.add(interfaceC0912m0M24308RSAaYb);
        }
        C3239y9 c3239y11 = this.e;
        if (c3239y11 != null) {
            c3239y11.a("VideoExperienceManager", "observeCompanionAdEvents - companion ad event observer setup complete");
        }
    }

    @Override // com.inmobi.media.AbstractC2973o2
    public final Object a(FrameLayout frameLayout, C3216xc c3216xc) {
        Object objM23873qkFVOXoBRSAaY = AbstractC1865OXoBRSA.m23873qkFVOXoBRSAaY(C2350wGPDjtfZsNJMl.m25590ixm(), new C3278zm(this, frameLayout, null), c3216xc);
        return objM23873qkFVOXoBRSAaY == com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC() ? objM23873qkFVOXoBRSAaY : com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    @Override // com.inmobi.media.AbstractC2973o2
    public final void a(com.dev47apps.obsdroidcam.T8 t8) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(t8, "windowFlow");
        InterfaceC0912m0 interfaceC0912m0M24308RSAaYb = AbstractC1972bLdHgwGPDjt.m24308RSAaYb(this.b, null, null, new C3226xm(t8, null, this), 3, null);
        ArrayList arrayList = this.g;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(interfaceC0912m0M24308RSAaYb, "<this>");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(arrayList, "activeJobs");
        arrayList.add(interfaceC0912m0M24308RSAaYb);
    }

    @Override // com.inmobi.media.AbstractC2973o2
    public final void a() {
        C3239y9 c3239y9 = this.e;
        if (c3239y9 != null) {
            c3239y9.a("VideoExperienceManager", "destroy");
        }
        b();
        InterfaceC3060rc interfaceC3060rc = this.h;
        if (interfaceC3060rc != null) {
            ((C2778ge) interfaceC3060rc).a();
        }
        X4.a(this.g);
        S3 s3 = this.i;
        if (s3 != null) {
            s3.a();
        }
    }

    @Override // com.inmobi.media.AbstractC2973o2
    public final void b() {
        X4.a(this.b, new C3252ym(this, null));
        InterfaceC3060rc interfaceC3060rc = this.h;
        if (interfaceC3060rc == null) {
            com.dev47apps.obsdroidcam.N.m18280zyhKqkFVOX("mediaPlayer");
            interfaceC3060rc = null;
        }
        C2778ge c2778ge = (C2778ge) interfaceC3060rc;
        c2778ge.l.c();
        On on = c2778ge.m;
        InterfaceC2810hk interfaceC2810hk = on.h;
        if (interfaceC2810hk != null) {
            interfaceC2810hk.b();
        }
        on.d.set(false);
        Ng ng = (Ng) on.i.d.getValue();
        ng.f.set(true);
        P6.a(ng.e);
        ng.e = null;
        X4.a(on.e);
        X4.a(c2778ge.d);
        X4.a(this.f);
    }
}
