package com.vungle.ads.internal;

import android.content.Context;
import com.applovin.shadow.okio.Segment;
import com.dev47apps.obsdroidcam.A0;
import com.dev47apps.obsdroidcam.A2;
import com.dev47apps.obsdroidcam.AbstractC0399af;
import com.dev47apps.obsdroidcam.AbstractC1274u2;
import com.dev47apps.obsdroidcam.InterfaceC1049p2;
import com.dev47apps.obsdroidcam.Mk;
import com.dev47apps.obsdroidcam.N;
import com.dev47apps.obsdroidcam.S1;
import com.dev47apps.obsdroidcam.Th;
import com.vungle.ads.NetworkUnreachable;
import com.vungle.ads.internal.model.i3;
import com.vungle.ads.internal.network.VungleApiClient;
import com.vungle.ads.internal.persistence.FilePreferences;
import com.vungle.ads.internal.privacy.PrivacyManager;
import java.net.UnknownHostException;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(bv = {}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0004\u001a\u00020\u0002¨\u0006\r²\u0006\f\u0010\b\u001a\u00020\u00078\nX\u008a\u0084\u0002²\u0006\f\u0010\n\u001a\u00020\t8\nX\u008a\u0084\u0002²\u0006\f\u0010\n\u001a\u00020\t8\nX\u008a\u0084\u0002²\u0006\f\u0010\b\u001a\u00020\u00078\nX\u008a\u0084\u0002²\u0006\f\u0010\f\u001a\u00020\u000b8\nX\u008a\u0084\u0002"}, d2 = {"Lcom/vungle/ads/internal/ConfigManager;", "", "", "getAdsEndpoint", "getConfigExtension", "<init>", "()V", "Lcom/vungle/ads/internal/network/VungleApiClient;", "vungleApiClient", "Lcom/vungle/ads/internal/persistence/FilePreferences;", "filePreferences", "Lcom/vungle/ads/internal/executor/a;", "sdkExecutors", "vungle-ads_release"}, k = 1, mv = {1, 7, 1})
public final class ConfigManager {
    public static com.vungle.ads.internal.model.v2 a;
    public static com.vungle.ads.internal.model.h2 b;
    public static List c;
    public static String d;
    public static String f;
    public static final ConfigManager INSTANCE = new ConfigManager();
    public static final InterfaceC1049p2 e = AbstractC1274u2.m21560EcrQTnpuWeUzy(A2.SYNCHRONIZED, w0.a);

    private ConfigManager() {
    }

    public static void a(Context context, String str) {
        N.m18278jtfZsNJMlC(context, "context");
        N.m18278jtfZsNJMlC(str, "ext");
        d = str;
        ((FilePreferences) AbstractC1274u2.m21560EcrQTnpuWeUzy(A2.SYNCHRONIZED, new x0(context)).getValue()).a("config_extension", str).b();
    }

    public static void b(String str) {
        N.m18278jtfZsNJMlC(str, "applicationId");
        f = str;
    }

    public static String c() {
        com.vungle.ads.internal.model.h2 h2Var = b;
        String str = null;
        String str2 = h2Var != null ? h2Var.e : null;
        if (str2 != null && str2.length() != 0) {
            str = str2;
        }
        return str == null ? Constants.a : str;
    }

    public static int d() {
        com.vungle.ads.internal.model.a2 a2Var;
        Integer num;
        com.vungle.ads.internal.model.v2 v2Var = a;
        if (v2Var == null || (a2Var = v2Var.a) == null || (num = a2Var.b) == null) {
            return 3;
        }
        return num.intValue();
    }

    public static long e() {
        com.vungle.ads.internal.model.a2 a2Var;
        Long l;
        com.vungle.ads.internal.model.v2 v2Var = a;
        if (v2Var == null || (a2Var = v2Var.a) == null || (l = a2Var.a) == null) {
            return 1048576000L;
        }
        long jLongValue = l.longValue();
        long j = Segment.SHARE_MINIMUM;
        return jLongValue * j * j;
    }

    public static String f() {
        com.vungle.ads.internal.model.h2 h2Var = b;
        String str = null;
        String str2 = h2Var != null ? h2Var.c : null;
        if (str2 != null && str2.length() != 0) {
            str = str2;
        }
        return str == null ? Constants.b : str;
    }

    public static String g() {
        com.vungle.ads.internal.model.u2 u2Var;
        com.vungle.ads.internal.model.k2 k2Var;
        com.vungle.ads.internal.model.v2 v2Var = a;
        if (v2Var == null || (u2Var = v2Var.f) == null || (k2Var = u2Var.a) == null) {
            return null;
        }
        return k2Var.e;
    }

    public static String h() {
        com.vungle.ads.internal.model.u2 u2Var;
        com.vungle.ads.internal.model.k2 k2Var;
        com.vungle.ads.internal.model.v2 v2Var = a;
        if (v2Var == null || (u2Var = v2Var.f) == null || (k2Var = u2Var.a) == null) {
            return null;
        }
        return k2Var.f;
    }

    public static String i() {
        com.vungle.ads.internal.model.u2 u2Var;
        com.vungle.ads.internal.model.k2 k2Var;
        com.vungle.ads.internal.model.v2 v2Var = a;
        if (v2Var == null || (u2Var = v2Var.f) == null || (k2Var = u2Var.a) == null) {
            return null;
        }
        return k2Var.c;
    }

    public static String j() {
        com.vungle.ads.internal.model.u2 u2Var;
        com.vungle.ads.internal.model.k2 k2Var;
        com.vungle.ads.internal.model.v2 v2Var = a;
        if (v2Var == null || (u2Var = v2Var.f) == null || (k2Var = u2Var.a) == null) {
            return null;
        }
        return k2Var.b;
    }

    public static boolean k() {
        com.vungle.ads.internal.model.u2 u2Var;
        com.vungle.ads.internal.model.k2 k2Var;
        Boolean bool;
        com.vungle.ads.internal.model.v2 v2Var = a;
        if (v2Var == null || (u2Var = v2Var.f) == null || (k2Var = u2Var.a) == null || (bool = k2Var.a) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public static String l() {
        com.vungle.ads.internal.model.h2 h2Var = b;
        String str = null;
        String str2 = h2Var != null ? h2Var.d : null;
        if (str2 != null && str2.length() != 0) {
            str = str2;
        }
        return str == null ? Constants.c : str;
    }

    public static String m() {
        com.vungle.ads.internal.model.h2 h2Var = b;
        if (h2Var != null) {
            return h2Var.b;
        }
        return null;
    }

    public static com.vungle.ads.internal.model.n2 n() {
        com.vungle.ads.internal.model.u2 u2Var;
        com.vungle.ads.internal.model.o2 o2Var;
        LinkedHashMap linkedHashMap = com.vungle.ads.internal.model.n2.b;
        com.vungle.ads.internal.model.v2 v2Var = a;
        return (com.vungle.ads.internal.model.n2) com.vungle.ads.internal.model.n2.b.get((v2Var == null || (u2Var = v2Var.f) == null || (o2Var = u2Var.b) == null) ? null : o2Var.a);
    }

    public static boolean o() {
        Boolean bool;
        com.vungle.ads.internal.model.v2 v2Var = a;
        if (v2Var == null || (bool = v2Var.i) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public static boolean p() {
        Boolean bool;
        com.vungle.ads.internal.model.v2 v2Var = a;
        if (v2Var == null || (bool = v2Var.r) == null) {
            return true;
        }
        return bool.booleanValue();
    }

    public static boolean q() {
        Boolean bool;
        com.vungle.ads.internal.model.v2 v2Var = a;
        if (v2Var == null || (bool = v2Var.o) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public static boolean r() {
        Boolean bool;
        com.vungle.ads.internal.model.v2 v2Var = a;
        if (v2Var == null || (bool = v2Var.m) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public final String getAdsEndpoint() {
        com.vungle.ads.internal.model.h2 h2Var = b;
        String str = null;
        String str2 = h2Var != null ? h2Var.a : null;
        if (str2 != null && str2.length() != 0) {
            str = str2;
        }
        return str == null ? Constants.DEFAULT_ADS_ENDPOINT : str;
    }

    public final String getConfigExtension() {
        String str = d;
        return str == null ? "" : str;
    }

    public static boolean b() {
        Boolean bool;
        com.vungle.ads.internal.model.v2 v2Var = a;
        if (v2Var == null || (bool = v2Var.n) == null) {
            return true;
        }
        return bool.booleanValue();
    }

    public static i3 a(String str) {
        List list = c;
        Object obj = null;
        if (list == null) {
            return null;
        }
        for (Object obj2 : list) {
            if (N.m18265EcrQTnpuWeUzy(((i3) obj2).b(), str)) {
                obj = obj2;
                break;
            }
        }
        return (i3) obj;
    }

    public static long a() {
        Long l;
        com.vungle.ads.internal.model.v2 v2Var = a;
        if (v2Var == null || (l = v2Var.p) == null) {
            return -1L;
        }
        return l.longValue();
    }

    public static com.vungle.ads.internal.model.v2 a(FilePreferences filePreferences, String str) {
        Long lA;
        N.m18278jtfZsNJMlC(filePreferences, "filePreferences");
        N.m18278jtfZsNJMlC(str, "appId");
        try {
            String string = filePreferences.getString("config_app_id");
            if (string != null && string.length() != 0 && Mk.m18205EcrQTnpuWeUz(string, str, true)) {
                String string2 = filePreferences.getString("config_response");
                if (string2 == null) {
                    return null;
                }
                long jA = filePreferences.a("config_update_time", 0L);
                INSTANCE.getClass();
                A0 a0 = (A0) e.getValue();
                S1 s1M18910EcrQTnpuWeUzy = Th.m18910EcrQTnpuWeUzy(a0.mo16915zyhKqkFVOX(), AbstractC0399af.m19657fZsNJMl(com.vungle.ads.internal.model.v2.class));
                N.m18267RSAaYb(s1M18910EcrQTnpuWeUzy, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
                com.vungle.ads.internal.model.v2 v2Var = (com.vungle.ads.internal.model.v2) a0.mo16914ixm(s1M18910EcrQTnpuWeUzy, string2);
                com.vungle.ads.internal.model.e2 e2VarC = v2Var.c();
                if (((e2VarC == null || (lA = e2VarC.a()) == null) ? -1L : lA.longValue()) + jA < System.currentTimeMillis()) {
                    boolean z = com.vungle.ads.internal.util.u.a;
                    com.vungle.ads.internal.util.t.c("ConfigManager", "cache config expired. re-config");
                    return null;
                }
                boolean z2 = com.vungle.ads.internal.util.u.a;
                com.vungle.ads.internal.util.t.c("ConfigManager", "use cache config.");
                return v2Var;
            }
            boolean z3 = com.vungle.ads.internal.util.u.a;
            com.vungle.ads.internal.util.t.c("ConfigManager", "app id mismatch, re-config");
            return null;
        } catch (Exception e2) {
            boolean z4 = com.vungle.ads.internal.util.u.a;
            StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("Error while parsing cached config: ");
            sbA.append(e2.getMessage());
            com.vungle.ads.internal.util.t.b("ConfigManager", sbA.toString());
            return null;
        }
    }

    public static void a(com.vungle.ads.internal.model.v2 v2Var, FilePreferences filePreferences) {
        N.m18278jtfZsNJMlC(v2Var, "config");
        N.m18278jtfZsNJMlC(filePreferences, "filePreferences");
        try {
            String str = f;
            if (str == null) {
                N.m18280zyhKqkFVOX("applicationId");
                str = null;
            }
            filePreferences.a("config_app_id", str);
            filePreferences.b("config_update_time", System.currentTimeMillis());
            A0 a0 = (A0) e.getValue();
            S1 s1M18910EcrQTnpuWeUzy = Th.m18910EcrQTnpuWeUzy(a0.mo16915zyhKqkFVOX(), AbstractC0399af.m19657fZsNJMl(com.vungle.ads.internal.model.v2.class));
            N.m18267RSAaYb(s1M18910EcrQTnpuWeUzy, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
            filePreferences.a("config_response", a0.mo16912EcrQTnpuWeUzy(s1M18910EcrQTnpuWeUzy, v2Var));
            filePreferences.b();
        } catch (Exception e2) {
            boolean z = com.vungle.ads.internal.util.u.a;
            StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("Exception: ");
            sbA.append(e2.getMessage());
            sbA.append(" for updating cached config");
            com.vungle.ads.internal.util.t.b("ConfigManager", sbA.toString());
        }
    }

    public static void a(Context context, q2 q2Var) {
        N.m18278jtfZsNJMlC(context, "context");
        N.m18278jtfZsNJMlC(q2Var, "onComplete");
        try {
            com.vungle.ads.internal.network.m mVarA = ((VungleApiClient) AbstractC1274u2.m21560EcrQTnpuWeUzy(A2.SYNCHRONIZED, new q0(context)).getValue()).a();
            if (mVarA != null) {
                mVarA.a(new r0(context, q2Var));
            }
        } catch (Throwable th) {
            if (th instanceof UnknownHostException ? true : th instanceof SecurityException) {
                StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("Config unknown: ");
                sbA.append(th.getMessage());
                new NetworkUnreachable(sbA.toString()).logErrorNoReturnValue$vungle_ads_release();
            } else {
                StringBuilder sbA2 = com.iab.omid.library.vungle.internal.l.a("Config: ");
                sbA2.append(th.getMessage());
                new NetworkUnreachable(sbA2.toString()).logErrorNoReturnValue$vungle_ads_release();
            }
            q2Var.invoke(Boolean.FALSE);
        }
    }

    public final synchronized void a(Context context, com.vungle.ads.internal.model.v2 v2Var, boolean z, m2 m2Var) {
        Long l;
        char c2;
        Boolean bool;
        com.vungle.ads.internal.model.r2 r2Var;
        Boolean bool2;
        com.vungle.ads.internal.model.r2 r2Var2;
        Integer num;
        try {
            N.m18278jtfZsNJMlC(context, "context");
            try {
                A2 a2 = A2.SYNCHRONIZED;
                InterfaceC1049p2 interfaceC1049p2M21560EcrQTnpuWeUzy = AbstractC1274u2.m21560EcrQTnpuWeUzy(a2, new s0(context));
                boolean zBooleanValue = false;
                boolean zBooleanValue2 = true;
                if (v2Var == null || (l = v2Var.p) == null || l.longValue() == -1) {
                    c2 = 0;
                } else {
                    c2 = v2Var.c == null ? (char) 1 : (char) 2;
                }
                if (c2 == 0) {
                    boolean z2 = com.vungle.ads.internal.util.u.a;
                    com.vungle.ads.internal.util.t.b("ConfigManager", "Config is not available.");
                    return;
                }
                if (c2 == 1) {
                    if (!z && v2Var != null) {
                        Long lB = v2Var.b();
                        long jLongValue = lB != null ? lB.longValue() : -1L;
                        com.vungle.ads.internal.model.v2 v2Var2 = a;
                        if (v2Var2 != null) {
                            v2Var2.a(Long.valueOf(jLongValue));
                        }
                        com.vungle.ads.internal.model.v2 v2Var3 = a;
                        if (v2Var3 != null) {
                            ConfigManager configManager = INSTANCE;
                            FilePreferences filePreferences = (FilePreferences) interfaceC1049p2M21560EcrQTnpuWeUzy.getValue();
                            configManager.getClass();
                            a(v2Var3, filePreferences);
                        }
                    }
                    return;
                }
                a = v2Var;
                b = v2Var != null ? v2Var.d() : null;
                c = v2Var != null ? v2Var.e() : null;
                com.vungle.ads.internal.model.v2 v2Var4 = a;
                int iIntValue = (v2Var4 == null || (r2Var2 = v2Var4.d) == null || (num = r2Var2.a) == null) ? 1 : num.intValue();
                com.vungle.ads.internal.model.v2 v2Var5 = a;
                if (v2Var5 != null && (r2Var = v2Var5.d) != null && (bool2 = r2Var.b) != null) {
                    zBooleanValue = bool2.booleanValue();
                }
                InterfaceC1049p2 interfaceC1049p2M21560EcrQTnpuWeUzy2 = AbstractC1274u2.m21560EcrQTnpuWeUzy(a2, new t0(context));
                InterfaceC1049p2 interfaceC1049p2M21560EcrQTnpuWeUzy3 = AbstractC1274u2.m21560EcrQTnpuWeUzy(a2, new u0(context));
                AnalyticsClient analyticsClient = AnalyticsClient.INSTANCE;
                analyticsClient.a((VungleApiClient) interfaceC1049p2M21560EcrQTnpuWeUzy2.getValue(), ((com.vungle.ads.internal.executor.d) ((com.vungle.ads.internal.executor.a) interfaceC1049p2M21560EcrQTnpuWeUzy3.getValue())).e(), iIntValue, zBooleanValue);
                if (!z && v2Var != null) {
                    a(v2Var, (FilePreferences) interfaceC1049p2M21560EcrQTnpuWeUzy.getValue());
                    String strA = v2Var.a();
                    if (strA != null) {
                        INSTANCE.getClass();
                        a(context, strA);
                    }
                }
                if (m2Var != null) {
                    AnalyticsClient.a(analyticsClient, m2Var, (com.vungle.ads.internal.util.s) null, 6);
                }
                PrivacyManager privacyManager = PrivacyManager.INSTANCE;
                com.vungle.ads.internal.model.v2 v2Var6 = a;
                if (v2Var6 != null && (bool = v2Var6.h) != null) {
                    zBooleanValue2 = bool.booleanValue();
                }
                privacyManager.getClass();
                PrivacyManager.a(zBooleanValue2);
            } catch (Exception e2) {
                boolean z3 = com.vungle.ads.internal.util.u.a;
                StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("Error while validating config: ");
                sbA.append(e2.getMessage());
                com.vungle.ads.internal.util.t.b("ConfigManager", sbA.toString());
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
