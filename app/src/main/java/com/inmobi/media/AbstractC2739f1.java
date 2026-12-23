package com.inmobi.media;

import android.util.Log;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.iab.omid.library.inmobi.adsession.AdEvents;
import com.iab.omid.library.inmobi.adsession.AdSession;
import com.iab.omid.library.inmobi.adsession.AdSessionConfiguration;
import com.iab.omid.library.inmobi.adsession.AdSessionContext;
import com.iab.omid.library.inmobi.adsession.media.InteractionType;
import com.iab.omid.library.inmobi.adsession.media.MediaEvents;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.inmobi.media.f1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2739f1 implements InterfaceC2715e3, InterfaceC2863jm {
    public static final String f;
    public final InterfaceC2206gwGPDjtfZsNJM a;
    public final InterfaceC3213x9 b;
    public AdSession c;
    public MediaEvents d;
    public AdEvents e;

    static {
        String simpleName = AbstractC2739f1.class.getSimpleName();
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(simpleName, "getSimpleName(...)");
        f = simpleName;
    }

    public AbstractC2739f1(InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM, InterfaceC3213x9 interfaceC3213x9) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(interfaceC2206gwGPDjtfZsNJM, "coroutineScope");
        this.a = interfaceC2206gwGPDjtfZsNJM;
        this.b = interfaceC3213x9;
    }

    public void a() {
    }

    public abstract void a(String str, List list, Map map, String str2, String str3, boolean z);

    public final void b() {
        InterfaceC3213x9 interfaceC3213x9 = this.b;
        if (interfaceC3213x9 != null) {
            ((C3239y9) interfaceC3213x9).a(f, "initAdEvents");
        }
        try {
            this.e = AdEvents.createAdEvents(this.c);
        } catch (IllegalArgumentException e) {
            InterfaceC3213x9 interfaceC3213x10 = this.b;
            if (interfaceC3213x10 != null) {
                ((C3239y9) interfaceC3213x10).a(f, "Failure initAdEvents: " + Log.getStackTraceString(e));
            }
        }
    }

    public final void c() {
        InterfaceC3213x9 interfaceC3213x9 = this.b;
        if (interfaceC3213x9 != null) {
            ((C3239y9) interfaceC3213x9).a(f, "initMediaAdEvents");
        }
        try {
            this.d = MediaEvents.createMediaEvents(this.c);
        } catch (IllegalArgumentException e) {
            InterfaceC3213x9 interfaceC3213x10 = this.b;
            if (interfaceC3213x10 != null) {
                ((C3239y9) interfaceC3213x10).a(f, "Failure initMediaAdEvents: " + Log.getStackTraceString(e));
            }
        }
    }

    public void a(boolean z) {
    }

    public void a(AbstractC3045qm abstractC3045qm) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(abstractC3045qm, "videoEvent");
    }

    public final void a(InteractionType interactionType) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(interactionType, "type");
        if (this.d == null) {
            InterfaceC3213x9 interfaceC3213x9 = this.b;
            if (interfaceC3213x9 != null) {
                ((C3239y9) interfaceC3213x9).a(f, "Failed to register adUserInteractionEvent with type: " + interactionType);
                return;
            }
            return;
        }
        InterfaceC3213x9 interfaceC3213x10 = this.b;
        if (interfaceC3213x10 != null) {
            ((C3239y9) interfaceC3213x10).a(f, "trackAdUserInteractionEvent with type: " + interactionType);
        }
        X4.a(this.a, new C2713e1(this, interactionType, null));
    }

    public final void a(AdSessionConfiguration adSessionConfiguration, AdSessionContext adSessionContext) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(adSessionConfiguration, "adSessionConfiguration");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(adSessionContext, "adSessionContext");
        if (this.c != null) {
            InterfaceC3213x9 interfaceC3213x9 = this.b;
            if (interfaceC3213x9 != null) {
                ((C3239y9) interfaceC3213x9).a(f, "initAdSession: adSession is already created");
                return;
            }
            return;
        }
        InterfaceC3213x9 interfaceC3213x10 = this.b;
        if (interfaceC3213x10 != null) {
            ((C3239y9) interfaceC3213x10).a(f, "initAdSession");
        }
        try {
            this.c = AdSession.createAdSession(adSessionConfiguration, adSessionContext);
        } catch (Exception e) {
            InterfaceC3213x9 interfaceC3213x11 = this.b;
            if (interfaceC3213x11 != null) {
                ((C3239y9) interfaceC3213x11).a(f, "AdSession creation failed. " + e);
            }
        }
    }
}
