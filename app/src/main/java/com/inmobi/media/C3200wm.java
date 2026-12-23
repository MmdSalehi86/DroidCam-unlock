package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC1972bLdHgwGPDjt;
import com.dev47apps.obsdroidcam.C2350wGPDjtfZsNJMl;
import com.dev47apps.obsdroidcam.InterfaceC0912m0;
import com.dev47apps.obsdroidcam.InterfaceC2025vIEcrQTnpuWeUzy;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.dev47apps.obsdroidcam.jtfZsNJMl;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.inmobi.media.wm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3200wm implements InterfaceC2025vIEcrQTnpuWeUzy {
    public final /* synthetic */ Nm a;

    public C3200wm(InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM, Nm nm) {
        this.a = nm;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC2025vIEcrQTnpuWeUzy
    public final Object emit(Object obj, vIEcrQTn viecrqtn) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        C3239y9 c3239y9 = this.a.e;
        if (c3239y9 != null) {
            c3239y9.a("VideoExperienceManager", "attachWindowLifecycleObserver - window visibility changed: " + zBooleanValue);
        }
        if (zBooleanValue) {
            Nm nm = this.a;
            C3239y9 c3239y10 = nm.e;
            if (c3239y10 != null) {
                c3239y10.a("VideoExperienceManager", "handleOnWindowVisible called - starting media player and setting up observers");
            }
            InterfaceC3060rc interfaceC3060rc = nm.h;
            if (interfaceC3060rc == null) {
                com.dev47apps.obsdroidcam.N.m18280zyhKqkFVOX("mediaPlayer");
                interfaceC3060rc = null;
            }
            C2778ge c2778ge = (C2778ge) interfaceC3060rc;
            On on = c2778ge.m;
            on.d.set(true);
            Ng ng = (Ng) on.i.d.getValue();
            ng.b.setValue(EnumC2943mo.HIDDEN);
            ng.f.set(true);
            P6.a(ng.e);
            ng.e = null;
            Ng ng2 = (Ng) on.i.d.getValue();
            ng2.a();
            InterfaceC0912m0 interfaceC0912m0M24308RSAaYb = AbstractC1972bLdHgwGPDjt.m24308RSAaYb(on.a, C2350wGPDjtfZsNJMl.m25590ixm(), null, new Mn(new C3149un(ng2.b), null, on), 2, null);
            ArrayList arrayList = on.e;
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(interfaceC0912m0M24308RSAaYb, "<this>");
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(arrayList, "activeJobs");
            arrayList.add(interfaceC0912m0M24308RSAaYb);
            on.a();
            InterfaceC0912m0 interfaceC0912m0M24308RSAaYb2 = AbstractC1972bLdHgwGPDjt.m24308RSAaYb(c2778ge.a, null, null, new Yd(new C2649be(c2778ge.o), null, c2778ge), 3, null);
            ArrayList arrayList2 = c2778ge.d;
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(interfaceC0912m0M24308RSAaYb2, "<this>");
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(arrayList2, "activeJobs");
            arrayList2.add(interfaceC0912m0M24308RSAaYb2);
            c2778ge.l.b();
            C3239y9 c3239y11 = nm.e;
            if (c3239y11 != null) {
                c3239y11.a("VideoExperienceManager", "observeMediaEvents - setting up media event observers");
            }
            InterfaceC3060rc interfaceC3060rc2 = nm.h;
            if (interfaceC3060rc2 == null) {
                com.dev47apps.obsdroidcam.N.m18280zyhKqkFVOX("mediaPlayer");
                interfaceC3060rc2 = null;
            }
            InterfaceC0912m0 interfaceC0912m0M22699zyhKqkFVOX = jtfZsNJMl.m22699zyhKqkFVOX(jtfZsNJMl.m22689ixm(new Hm(jtfZsNJMl.m22689ixm(((C2778ge) interfaceC3060rc2).o, new Im(nm, null))), new Jm(nm, null)), nm.b);
            ArrayList arrayList3 = nm.f;
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(interfaceC0912m0M22699zyhKqkFVOX, "<this>");
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(arrayList3, "activeJobs");
            arrayList3.add(interfaceC0912m0M22699zyhKqkFVOX);
            X4.a(nm.b, new Mm(nm, null));
            nm.c();
        } else {
            this.a.b();
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
