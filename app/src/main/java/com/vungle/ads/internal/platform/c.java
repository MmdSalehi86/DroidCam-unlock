package com.vungle.ads.internal.platform;

import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.PackageManager;
import android.media.AudioManager;
import android.os.Build;
import android.os.Environment;
import android.os.PowerManager;
import android.os.SystemClock;
import android.provider.Settings;
import androidx.core.util.Consumer;
import androidx.media3.database.KFkI.NSeizlmZ;
import androidx.media3.exoplayer.source.usT.xcsxTCsNzokgj;
import com.dev47apps.obsdroidcam.A2;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC1274u2;
import com.dev47apps.obsdroidcam.C0227Gf;
import com.dev47apps.obsdroidcam.InterfaceC1049p2;
import com.dev47apps.obsdroidcam.Mk;
import com.dev47apps.obsdroidcam.N;
import com.dev47apps.obsdroidcam.Pk;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.appset.AppSet;
import com.google.android.gms.appset.AppSetIdClient;
import com.google.android.gms.appset.AppSetIdInfo;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.iab.omid.library.vungle.internal.l;
import com.vungle.ads.internal.executor.j;
import com.vungle.ads.internal.model.i0;
import com.vungle.ads.internal.network.w;
import com.vungle.ads.internal.persistence.FilePreferences;
import com.vungle.ads.internal.util.t;
import com.vungle.ads.internal.util.u;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements f {
    public final Context a;
    public final j b;
    public final PowerManager c;
    public final AudioManager d;
    public Long e;
    public String f;
    public Integer g;
    public i0 h;
    public String i;

    public c(Context context, j jVar, PowerManager powerManager, AudioManager audioManager) {
        N.m18278jtfZsNJMlC(context, "context");
        N.m18278jtfZsNJMlC(jVar, "uaExecutor");
        N.m18278jtfZsNJMlC(powerManager, "powerManager");
        N.m18278jtfZsNJMlC(audioManager, "audioManager");
        this.a = context;
        this.b = jVar;
        this.c = powerManager;
        this.d = audioManager;
        q();
    }

    public final void a(final w wVar) {
        N.m18278jtfZsNJMlC(wVar, "consumer");
        this.b.execute(new Runnable() { // from class: com.dev47apps.obsdroidcam.nu
            @Override // java.lang.Runnable
            public final void run() {
                com.vungle.ads.internal.platform.c.a(this.f19636hKqkFVOX, wVar);
            }
        });
    }

    public final String b() {
        return this.f;
    }

    public final Integer c() {
        return this.g;
    }

    public final long d() {
        return Build.TIME;
    }

    public final String e() {
        String strA = a.a(this.a);
        N.m18281oBRSAaY(strA, "getCarrierName(context)");
        return strA;
    }

    public final String f() {
        String str = this.i;
        if (str != null) {
            return str;
        }
        try {
            String str2 = (Build.VERSION.SDK_INT >= 33 ? this.a.getPackageManager().getPackageInfo("com.android.vending", PackageManager.PackageInfoFlags.of(0L)) : this.a.getPackageManager().getPackageInfo("com.android.vending", 0)).versionName;
            this.i = str2;
            return str2;
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    public final long g() {
        return System.currentTimeMillis() - SystemClock.elapsedRealtime();
    }

    public final long h() {
        Object objM17575EcrQTnpuWeUzy;
        try {
            C0227Gf.zyhKqkFVOX zyhkqkfvox = C0227Gf.f16917EcrQTnpuWeUz;
            objM17575EcrQTnpuWeUzy = C0227Gf.m17575EcrQTnpuWeUzy(Long.valueOf((Build.VERSION.SDK_INT >= 33 ? this.a.getPackageManager().getPackageInfo("android", PackageManager.PackageInfoFlags.of(0L)) : this.a.getPackageManager().getPackageInfo("android", 0)).firstInstallTime));
        } catch (Throwable th) {
            C0227Gf.zyhKqkFVOX zyhkqkfvox2 = C0227Gf.f16917EcrQTnpuWeUz;
            objM17575EcrQTnpuWeUzy = C0227Gf.m17575EcrQTnpuWeUzy(AbstractC0235Hf.m17633zyhKqkFVOX(th));
        }
        Throwable thM17583oBRSAaY = C0227Gf.m17583oBRSAaY(objM17575EcrQTnpuWeUzy);
        if (thM17583oBRSAaY != null) {
            if (thM17583oBRSAaY instanceof PackageManager.NameNotFoundException) {
                boolean z = u.a;
                StringBuilder sbA = l.a("Error getting OS installation time: ");
                sbA.append(((PackageManager.NameNotFoundException) thM17583oBRSAaY).getLocalizedMessage());
                t.b("AndroidPlatform", sbA.toString());
            }
            objM17575EcrQTnpuWeUzy = -1L;
        }
        return ((Number) objM17575EcrQTnpuWeUzy).longValue();
    }

    public final long i() {
        InterfaceC1049p2 interfaceC1049p2M21560EcrQTnpuWeUzy = AbstractC1274u2.m21560EcrQTnpuWeUzy(A2.SYNCHRONIZED, new b(this.a));
        Long l = this.e;
        if (l != null) {
            return l.longValue();
        }
        long jA = ((FilePreferences) interfaceC1049p2M21560EcrQTnpuWeUzy.getValue()).a("sit", 0L);
        if (jA == 0) {
            jA = System.currentTimeMillis();
            ((FilePreferences) interfaceC1049p2M21560EcrQTnpuWeUzy.getValue()).b("sit", jA).b();
        }
        this.e = Long.valueOf(jA);
        return jA;
    }

    public final String j() {
        return System.getProperty("http.agent");
    }

    public final float k() {
        try {
            float streamVolume = this.d.getStreamVolume(3) / this.d.getStreamMaxVolume(3);
            if (!Float.isNaN(streamVolume) && !Float.isInfinite(streamVolume) && streamVolume >= 0.0f) {
                if (streamVolume > 1.0f) {
                    return 1.0f;
                }
                return streamVolume;
            }
        } catch (Exception unused) {
        }
        return 0.0f;
    }

    public final boolean l() {
        return this.c.isPowerSaveMode();
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0038  */
    /* JADX WARN: Code duplicated, block: B:6:0x0011  */
    public final boolean m() {
        String lowerCase;
        boolean z;
        String str = Build.HARDWARE;
        if (str != null) {
            lowerCase = str.toLowerCase(Locale.ROOT);
            N.m18281oBRSAaY(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
            if (lowerCase == null) {
                lowerCase = "";
            }
        } else {
            lowerCase = "";
        }
        if (Pk.m18505zyhKq(lowerCase, "exynos", false, 2, null)) {
            if (Build.VERSION.SDK_INT >= 31) {
                String str2 = Build.SOC_MANUFACTURER;
                N.m18281oBRSAaY(str2, "SOC_MANUFACTURER");
                if (!Pk.m18540VOXoBRSAaYb(str2, "samsung", true)) {
                    z = false;
                }
            }
            z = true;
        } else {
            z = false;
        }
        boolean z2 = Pk.m18505zyhKq(lowerCase, "mali", false, 2, null) || z;
        int i = Build.VERSION.SDK_INT;
        return z2 && (29 <= i && i < 34);
    }

    public final boolean n() {
        try {
            return N.m18265EcrQTnpuWeUzy(Environment.getExternalStorageState(), "mounted");
        } catch (Exception e) {
            boolean z = u.a;
            t.a("AndroidPlatform", "Acquiring external storage state failed", e);
            return false;
        }
    }

    public final boolean o() {
        try {
            return this.d.getRingerMode() == 0 || this.d.getRingerMode() == 1;
        } catch (Exception unused) {
            return false;
        }
    }

    public final boolean p() {
        try {
            return this.d.getStreamVolume(3) > 0;
        } catch (Exception unused) {
            return true;
        }
    }

    public final void q() {
        String str = this.f;
        if (str == null || str.length() == 0) {
            try {
                AppSetIdClient client = AppSet.getClient(this.a);
                N.m18281oBRSAaY(client, "getClient(context)");
                Task<AppSetIdInfo> appSetIdInfo = client.getAppSetIdInfo();
                N.m18281oBRSAaY(appSetIdInfo, "client.appSetIdInfo");
                appSetIdInfo.addOnSuccessListener(new OnSuccessListener() { // from class: com.dev47apps.obsdroidcam.pu
                    @Override // com.google.android.gms.tasks.OnSuccessListener
                    public final void onSuccess(Object obj) {
                        com.vungle.ads.internal.platform.c.a(this.f19833zyhKqkFVOX, (AppSetIdInfo) obj);
                    }
                });
            } catch (Exception e) {
                boolean z = u.a;
                StringBuilder sbA = l.a("Error getting AppSetID: ");
                sbA.append(e.getLocalizedMessage());
                t.b("AndroidPlatform", sbA.toString());
            } catch (NoClassDefFoundError e2) {
                boolean z2 = u.a;
                StringBuilder sbA2 = l.a("Required libs to get AppSetID Not available: ");
                sbA2.append(e2.getLocalizedMessage());
                t.b("AndroidPlatform", sbA2.toString());
            }
        }
    }

    public static final void a(c cVar, Consumer consumer) {
        N.m18278jtfZsNJMlC(cVar, "this$0");
        N.m18278jtfZsNJMlC(consumer, "$consumer");
        g.a(cVar.a, consumer);
    }

    public final i0 a() {
        i0 i0Var;
        String strA;
        i0 i0Var2 = this.h;
        if (i0Var2 != null && (strA = i0Var2.a()) != null && strA.length() != 0) {
            return i0Var2;
        }
        boolean z = true;
        if (Mk.m18205EcrQTnpuWeUz(Build.MANUFACTURER, "Amazon", true)) {
            i0Var = new i0();
            try {
                ContentResolver contentResolver = this.a.getContentResolver();
                if (Settings.Secure.getInt(contentResolver, "limit_ad_tracking") != 1) {
                    z = false;
                }
                i0Var.b = z;
                i0Var.a = Settings.Secure.getString(contentResolver, "advertising_id");
            } catch (Settings.SettingNotFoundException e) {
                boolean z2 = u.a;
                t.a("AndroidPlatform", "Error getting Amazon advertising info: Setting not found.", e);
            } catch (Exception e2) {
                boolean z3 = u.a;
                t.a("AndroidPlatform", "Error getting Amazon advertising info", e2);
            }
        } else {
            i0 i0Var3 = new i0();
            try {
                AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(this.a);
                N.m18281oBRSAaY(advertisingIdInfo, NSeizlmZ.koLsGJAt);
                i0Var3.a(advertisingIdInfo.getId());
                i0Var3.a(advertisingIdInfo.isLimitAdTrackingEnabled());
            } catch (GooglePlayServicesNotAvailableException e3) {
                boolean z4 = u.a;
                StringBuilder sbA = l.a("Play services Not available: ");
                sbA.append(e3.getLocalizedMessage());
                t.b("AndroidPlatform", sbA.toString());
            } catch (Exception e4) {
                boolean z5 = u.a;
                StringBuilder sbA2 = l.a("Error getting Google advertising info: ");
                sbA2.append(e4.getLocalizedMessage());
                t.b("AndroidPlatform", sbA2.toString());
            } catch (NoClassDefFoundError e5) {
                boolean z6 = u.a;
                StringBuilder sbA3 = l.a("Play services Not available: ");
                sbA3.append(e5.getLocalizedMessage());
                t.b("AndroidPlatform", sbA3.toString());
                i0Var3.a(Settings.Secure.getString(this.a.getContentResolver(), "advertising_id"));
            }
            i0Var = i0Var3;
        }
        this.h = i0Var;
        return i0Var;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ c(Context context, j jVar) {
        Object systemService = context.getSystemService("power");
        N.m18267RSAaYb(systemService, xcsxTCsNzokgj.nXJJzg);
        Object systemService2 = context.getSystemService("audio");
        N.m18267RSAaYb(systemService2, "null cannot be cast to non-null type android.media.AudioManager");
        this(context, jVar, (PowerManager) systemService, (AudioManager) systemService2);
    }

    public static final void a(c cVar, AppSetIdInfo appSetIdInfo) {
        N.m18278jtfZsNJMlC(cVar, "this$0");
        if (appSetIdInfo != null) {
            cVar.f = appSetIdInfo.getId();
            cVar.g = Integer.valueOf(appSetIdInfo.getScope());
        }
    }
}
