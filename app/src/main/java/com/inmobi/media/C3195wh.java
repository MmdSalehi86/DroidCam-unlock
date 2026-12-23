package com.inmobi.media;

import android.content.Context;
import com.android.billingclient.api.ixm;
import com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs;
import com.dev47apps.obsdroidcam.InterfaceC1920RSAaYbLdHgwGPDjt;
import com.inmobi.media.C3195wh;
import java.util.Objects;

/* JADX INFO: renamed from: com.inmobi.media.wh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3195wh implements InterfaceC1920RSAaYbLdHgwGPDjt {
    public final /* synthetic */ Ah a;
    public final /* synthetic */ InterfaceC1907DjtfZs b;

    public C3195wh(InterfaceC1907DjtfZs interfaceC1907DjtfZs, Ah ah) {
        this.a = ah;
        this.b = interfaceC1907DjtfZs;
    }

    public static final void a(InterfaceC1907DjtfZs interfaceC1907DjtfZs, AbstractC3169vh abstractC3169vh) {
        interfaceC1907DjtfZs.invoke(abstractC3169vh);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1920RSAaYbLdHgwGPDjt
    public final void onBillingServiceDisconnected() {
        this.a.getClass();
        final InterfaceC1907DjtfZs interfaceC1907DjtfZs = this.b;
        final Ah ah = this.a;
        Runnable runnable = new Runnable() { // from class: com.dev47apps.obsdroidcam.mD
            @Override // java.lang.Runnable
            public final void run() {
                C3195wh.a(interfaceC1907DjtfZs, ah);
            }
        };
        Context context = AbstractC2757fj.a;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(runnable, "runnable");
        AbstractC2757fj.g.submit(runnable);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1920RSAaYbLdHgwGPDjt
    public final void onBillingSetupFinished(ixm ixmVar) {
        final AbstractC3169vh c3117th;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(ixmVar, "billingResult");
        this.a.getClass();
        Objects.toString(ixmVar);
        if (ixmVar.m16222ixm() == 0) {
            c3117th = C3143uh.a;
        } else {
            int iM16222ixm = ixmVar.m16222ixm();
            String strM16223zyhKqkFVOX = ixmVar.m16223zyhKqkFVOX();
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(strM16223zyhKqkFVOX, "getDebugMessage(...)");
            c3117th = new C3117th(strM16223zyhKqkFVOX, iM16222ixm);
        }
        final InterfaceC1907DjtfZs interfaceC1907DjtfZs = this.b;
        Runnable runnable = new Runnable() { // from class: com.dev47apps.obsdroidcam.nD
            @Override // java.lang.Runnable
            public final void run() {
                C3195wh.a(interfaceC1907DjtfZs, c3117th);
            }
        };
        Context context = AbstractC2757fj.a;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(runnable, "runnable");
        AbstractC2757fj.g.submit(runnable);
    }

    public static final void a(InterfaceC1907DjtfZs interfaceC1907DjtfZs, Ah ah) {
        ah.getClass();
        interfaceC1907DjtfZs.invoke(new C3117th("Billing Service Disconnected", -1));
    }
}
