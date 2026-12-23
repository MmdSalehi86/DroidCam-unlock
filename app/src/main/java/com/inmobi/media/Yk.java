package com.inmobi.media;

import android.content.Context;
import com.dev47apps.obsdroidcam.AbstractC0399af;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes3.dex */
public abstract class Yk {
    public static C3205x1 a;

    public static void a() {
        try {
            c();
            b();
        } catch (Exception e) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("Yk", "TAG");
            e.getMessage();
        }
    }

    public static void b() {
        String str;
        try {
            C3205x1 c3205x1 = a;
            if (c3205x1 == null || (str = c3205x1.b) == null) {
                return;
            }
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("Yk", "TAG");
            Xb.a((byte) 2, "Yk", "Publisher device Id is " + str);
        } catch (Exception e) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("Yk", "TAG");
            e.getMessage();
        }
    }

    public static void c() {
        boolean z;
        boolean zBooleanValue;
        C3205x1 c3205x1;
        try {
            Context context = AbstractC2757fj.a;
            if (context != null) {
                C3205x1 c3205x2 = new C3205x1();
                try {
                    AbstractC0399af.m19654EcrQTnpuWeUzy(AdvertisingIdClient.class).mo17399RSAaYb();
                    try {
                        AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(context);
                        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(advertisingIdInfo, "getAdvertisingIdInfo(...)");
                        c3205x2.b = advertisingIdInfo.getId();
                        c3205x2.a(advertisingIdInfo.isLimitAdTrackingEnabled());
                        a = c3205x2;
                        Boolean bool = AbstractC2884kh.b;
                        if (bool == null) {
                            Context context2 = AbstractC2757fj.a;
                            z = false;
                            if (context2 != null) {
                                ConcurrentHashMap concurrentHashMap = Qa.b;
                                Qa qaA = Pa.a(context2, "user_info_store");
                                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("user_age_restricted", "key");
                                AbstractC2884kh.b = Boolean.valueOf(qaA.a.getBoolean("user_age_restricted", false));
                            }
                            Boolean bool2 = AbstractC2884kh.b;
                            if (bool2 != null) {
                                zBooleanValue = bool2.booleanValue();
                            }
                            if (z || (c3205x1 = a) == null) {
                                return;
                            }
                            c3205x1.b = null;
                            return;
                            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("Yk", "TAG");
                            e.getMessage();
                        }
                        zBooleanValue = bool.booleanValue();
                        z = zBooleanValue;
                        if (z) {
                            return;
                        } else {
                            return;
                        }
                    } catch (Throwable th) {
                        com.dev47apps.obsdroidcam.N.m18281oBRSAaY("Yk", "TAG");
                        th.getMessage();
                        return;
                    }
                } catch (NoClassDefFoundError unused) {
                    return;
                }
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("Yk", "TAG");
                e.getMessage();
            }
        } catch (Exception e) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("Yk", "TAG");
            e.getMessage();
        }
    }

    public static final void d() {
        c();
    }

    public static void a(boolean z) {
        C3205x1 c3205x1 = a;
        if (c3205x1 == null) {
            return;
        }
        if (z) {
            c3205x1.b = null;
        } else if (c3205x1.b == null) {
            Runnable runnable = new Runnable() { // from class: com.dev47apps.obsdroidcam.ys
                @Override // java.lang.Runnable
                public final void run() {
                    com.inmobi.media.Yk.d();
                }
            };
            Context context = AbstractC2757fj.a;
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(runnable, "runnable");
            AbstractC2757fj.g.submit(runnable);
        }
    }
}
