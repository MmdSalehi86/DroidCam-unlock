package com.inmobi.media;

import android.net.Network;
import android.os.SystemClock;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.InterfaceC1049p2;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import com.inmobi.media.core.config.models.AdConfig;
import java.net.InetAddress;

/* JADX INFO: renamed from: com.inmobi.media.h5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2795h5 extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public final /* synthetic */ Network a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2795h5(Network network, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.a = network;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        return new C2795h5(this.a, viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        return new C2795h5(this.a, (vIEcrQTn) obj2).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0030  */
    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        boolean z;
        String urlDomain;
        com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        try {
            try {
                AdConfig.CustomNetworkValidation customNetworkValidationA = C2821i5.a();
                if (customNetworkValidationA == null || (urlDomain = customNetworkValidationA.getUrlDomain()) == null) {
                    z = false;
                } else {
                    if (urlDomain.length() <= 0) {
                        urlDomain = null;
                    }
                    if (urlDomain != null) {
                        z = !com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(InetAddress.getByName(urlDomain).toString(), "");
                    } else {
                        z = false;
                    }
                }
            } catch (Exception unused) {
            }
            try {
                C2821i5.b = z;
                C2821i5.a = this.a;
                C2821i5.c = SystemClock.elapsedRealtime();
                Network network = C2821i5.a;
            } catch (Exception e) {
                InterfaceC1049p2 interfaceC1049p2 = AbstractC2619aa.a;
                AbstractC2619aa.a(new Q2(e));
            }
            C2821i5.e.set(false);
            return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        } catch (Throwable th) {
            C2821i5.e.set(false);
            throw th;
        }
    }
}
