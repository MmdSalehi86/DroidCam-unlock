package com.inmobi.media;

import android.content.Context;
import android.telephony.TelephonyManager;
import com.dev47apps.obsdroidcam.AbstractC0361Ya;
import com.dev47apps.obsdroidcam.AbstractC1393wn;
import com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs;
import com.inmobi.media.C3115tf;
import com.inmobi.media.core.config.models.SignalsConfig;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

/* JADX INFO: renamed from: com.inmobi.media.tf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3115tf {
    public final Context a;
    public final C3239y9 b;
    public String c;
    public boolean d;
    public final SignalsConfig.NovatiqConfig e;

    public C3115tf(Context context, C3239y9 c3239y9) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(context, "context");
        this.a = context;
        this.b = c3239y9;
        this.c = "";
        C3027q4 c3027q4 = AbstractC2768g4.a;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(SignalsConfig.class, "clazz");
        this.e = ((SignalsConfig) AbstractC2768g4.a.a(SignalsConfig.class)).getNovatiqConfig();
        b();
    }

    public final C3063rf a() {
        if (this.d) {
            return new C3063rf(com.dev47apps.obsdroidcam.V4.m19185qkFVOXoBRSAaY(AbstractC1393wn.m21734zyhKqkFVOX("n-h-id", this.c)));
        }
        C3239y9 c3239y9 = this.b;
        if (c3239y9 != null) {
            c3239y9.a("NovatiqDataHandler", "Novatiq disabled. skip");
        }
        return new C3063rf(com.dev47apps.obsdroidcam.V4.m19188oBRSAaY());
    }

    public final void b() {
        String networkOperatorName;
        Context context = this.a;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(context, "context");
        if (this.e.getIsNovatiqEnabled()) {
            Object systemService = context.getSystemService("phone");
            TelephonyManager telephonyManager = systemService instanceof TelephonyManager ? (TelephonyManager) systemService : null;
            if (telephonyManager == null || (networkOperatorName = telephonyManager.getNetworkOperatorName()) == null) {
                networkOperatorName = "";
            }
            List<String> carrierNames = this.e.getCarrierNames();
            if (!AbstractC0361Ya.m19411zyhKqkFVOX(carrierNames) || !carrierNames.isEmpty()) {
                Iterator<T> it = carrierNames.iterator();
                while (it.hasNext()) {
                    if (com.dev47apps.obsdroidcam.Pk.m18540VOXoBRSAaYb(networkOperatorName, (String) it.next(), true)) {
                        try {
                            String strA = a(this.a);
                            this.d = true;
                            StringBuilder sb = new StringBuilder();
                            Random random = new Random();
                            for (int i = 0; i < 40; i++) {
                                char cCharAt = "xxxxxxxx-xxxx-xxxx-xxxx-xxxxxxxxxxxxxxxx".charAt(i);
                                if (cCharAt == 'x') {
                                    sb.append(Character.forDigit(random.nextInt(16), 16));
                                } else {
                                    sb.append(cCharAt);
                                }
                            }
                            String string = sb.toString();
                            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(string, "toString(...)");
                            this.c = string;
                            ((F9) Ve.c.getValue()).a(new C3141uf(this.e, new C3089sf(string, strA), this.b).a()).mo20341vIEcrQTnpuWeU(new InterfaceC1907DjtfZs() { // from class: com.dev47apps.obsdroidcam.LB
                                @Override // com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs
                                public final Object invoke(Object obj) {
                                    return C3115tf.a(this.f17208hKqkFVOX, (Throwable) obj);
                                }
                            });
                            return;
                        } catch (Exception unused) {
                            return;
                        }
                    }
                }
            }
        }
        C3239y9 c3239y9 = this.b;
        if (c3239y9 != null) {
            c3239y9.a("NovatiqDataHandler", "Novatiq disabled.. skipping");
        }
    }

    public static final com.dev47apps.obsdroidcam.Ho a(C3115tf c3115tf, Throwable th) {
        if (th == null) {
            C3239y9 c3239y9 = c3115tf.b;
            if (c3239y9 != null) {
                c3239y9.a("NovatiqDataHandler", "Novatiq data sync successful");
            }
        } else {
            C3239y9 c3239y10 = c3115tf.b;
            if (c3239y10 != null) {
                c3239y10.a("NovatiqDataHandler", "Error: " + th);
            }
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    public static String a(Context context) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(context, "context");
        return com.dev47apps.obsdroidcam.Mk.m18201ZsNJMlCixm(context.getPackageManager().getApplicationLabel(context.getApplicationInfo()).toString(), ' ', '_', false, 4, null) + "_app";
    }
}
