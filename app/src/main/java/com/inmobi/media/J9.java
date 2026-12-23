package com.inmobi.media;

import android.content.Context;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.AbstractC1779gwGPDjtfZ;
import com.dev47apps.obsdroidcam.AbstractC1972bLdHgwGPDjt;
import com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import com.google.ads.mediation.inmobi.rtb.dOZm.GbCuehJmsKna;
import com.inmobi.sdk.InMobiSdk;
import com.inmobi.sdk.SdkInitializationListener;
import com.inmobi.unifiedId.InMobiUnifiedIdService;
import java.io.File;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class J9 extends AbstractC0628fl implements InterfaceC1907DjtfZs {
    public int a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ String c;
    public final /* synthetic */ SdkInitializationListener d;
    public final /* synthetic */ long e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J9(Context context, String str, SdkInitializationListener sdkInitializationListener, long j, vIEcrQTn viecrqtn) {
        super(1, viecrqtn);
        this.b = context;
        this.c = str;
        this.d = sdkInitializationListener;
        this.e = j;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(vIEcrQTn viecrqtn) {
        return new J9(this.b, this.c, this.d, this.e, viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs
    public final Object invoke(Object obj) {
        return ((J9) create((vIEcrQTn) obj)).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i = this.a;
        try {
            if (i != 0) {
                if (i == 1) {
                    AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
                C3225xl.a(this.b);
                Context context = AbstractC2757fj.a;
                if (context != null) {
                    File file = new File(context.getFilesDir(), "im_cached_content");
                    if (file.mkdir() || !file.isDirectory()) {
                        com.dev47apps.obsdroidcam.N.m18281oBRSAaY("fj", "TAG");
                    } else {
                        com.dev47apps.obsdroidcam.N.m18281oBRSAaY("fj", "TAG");
                    }
                }
                AbstractC1779gwGPDjtfZ.m23452EcrQTnpuWeUzy(null, new C3199wl(null), 1, null);
                String str = this.c;
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, GbCuehJmsKna.bOGAAp);
                Context context2 = AbstractC2757fj.a;
                if (context2 != null) {
                    ConcurrentHashMap concurrentHashMap = Qa.b;
                    Pa.a(context2, "coppa_store").a("im_accid", str, false);
                }
                Context context3 = this.b;
                this.a = 1;
                if (AbstractC1779gwGPDjtfZ.m23452EcrQTnpuWeUzy(null, new C3173vl(context3, null), 1, null) == objM18390jtfZsNJMlC) {
                    return objM18390jtfZsNJMlC;
                }
            }
            AbstractC2757fj.i = 2;
            InMobiSdk inMobiSdk = InMobiSdk.INSTANCE;
            InMobiSdk.access$provideCallback(inMobiSdk, this.d, null);
            C2755fh.a.getClass();
            AbstractC1972bLdHgwGPDjt.m24308RSAaYb(L9.e, null, null, new C2652bh(null), 3, null);
            Map mapAccess$prepareTelemetryPayload = InMobiSdk.access$prepareTelemetryPayload(inMobiSdk, this.e);
            C3172vk c3172vk = C3172vk.a;
            C3172vk.b("SdkInitialized", mapAccess$prepareTelemetryPayload, EnumC3276zk.SDK);
            InMobiUnifiedIdService.push(C2823i7.b);
        } catch (Exception e) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(InMobiSdk.access$getTAG$p(), "access$getTAG$p(...)");
            e.getMessage();
            AbstractC2757fj.c = null;
            AbstractC2757fj.a = null;
            AbstractC2757fj.i = 3;
            InMobiSdk.access$provideCallback(InMobiSdk.INSTANCE, this.d, "SDK could not be initialized; an unexpected error was encountered.");
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
