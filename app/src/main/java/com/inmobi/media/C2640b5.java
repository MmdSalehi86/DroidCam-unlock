package com.inmobi.media;

import com.google.android.gms.ads.interstitial.Yoo.NucPvexsjct;
import java.util.UUID;

/* JADX INFO: renamed from: com.inmobi.media.b5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2640b5 extends C2645ba {
    public final StackTraceElement[] g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2640b5(Thread thread, Throwable th) {
        super("crashReporting", "CrashEvent", Hl.a(thread, th));
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(thread, NucPvexsjct.QlQjbR);
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(th, "error");
        this.g = th.getStackTrace();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C2640b5(String str) {
        String string = UUID.randomUUID().toString();
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(string, "toString(...)");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("crashReporting", "component");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("CatchEvent", "eventType");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(string, "eventId");
        super(string, "crashReporting", "CatchEvent", str);
    }
}
