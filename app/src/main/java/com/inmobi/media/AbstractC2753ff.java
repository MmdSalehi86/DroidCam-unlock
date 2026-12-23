package com.inmobi.media;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.PowerManager;
import android.os.SystemClock;
import androidx.constraintlayout.core.WsgW.JmghxPSwNM;
import androidx.media3.extractor.mp4.HYC.SpZuYIVeht;
import com.dev47apps.obsdroidcam.AbstractC1972bLdHgwGPDjt;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.inmobi.media.core.config.models.AdConfig;
import com.inmobi.media.core.config.models.CrashConfig;
import com.vungle.ads.internal.util.fsu.Rmgpdv;

/* JADX INFO: renamed from: com.inmobi.media.ff, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2753ff {
    /* JADX WARN: Code duplicated, block: B:36:0x0084  */
    /* JADX WARN: Code duplicated, block: B:38:0x0092  */
    /* JADX WARN: Code duplicated, block: B:40:0x009f  */
    /* JADX WARN: Code duplicated, block: B:42:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:43:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:50:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:52:0x00c8  */
    public static EnumC2822i6 a(ConnectivityManager connectivityManager) {
        long jElapsedRealtime;
        AdConfig.CustomNetworkValidation customNetworkValidationA;
        long nonValidatedExpiry;
        AdConfig.CustomNetworkValidation customNetworkValidationA2;
        Network activeNetwork = connectivityManager.getActiveNetwork();
        if (activeNetwork == null) {
            return EnumC2822i6.j;
        }
        NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork);
        if (networkCapabilities == null) {
            return EnumC2822i6.j;
        }
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY("ff", SpZuYIVeht.BZt);
        networkCapabilities.toString();
        if (!networkCapabilities.hasCapability(12)) {
            return EnumC2822i6.j;
        }
        C3027q4 c3027q4 = AbstractC2768g4.a;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(AdConfig.class, "clazz");
        if (((AdConfig) AbstractC2768g4.a.a(AdConfig.class)).getSkipNetworkValidationFeatureEnabled() || networkCapabilities.hasCapability(16)) {
            return null;
        }
        Network network = C2821i5.a;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(activeNetwork, "network");
        AdConfig.CustomNetworkValidation customNetworkValidationA3 = C2821i5.a();
        if (!(customNetworkValidationA3 != null ? customNetworkValidationA3.getEnabled() : false)) {
            return EnumC2822i6.j;
        }
        long j = C2821i5.d;
        if (j != 0) {
            InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM = Hl.a;
            long jElapsedRealtime2 = SystemClock.elapsedRealtime() - j;
            AdConfig.CustomNetworkValidation customNetworkValidationA4 = C2821i5.a();
            if (jElapsedRealtime2 >= (customNetworkValidationA4 != null ? customNetworkValidationA4.getRefreshDebounceTime() : 1000L)) {
                C2821i5.d = SystemClock.elapsedRealtime();
                if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(C2821i5.a, activeNetwork)) {
                    long j2 = C2821i5.c;
                    InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM2 = Hl.a;
                    jElapsedRealtime = SystemClock.elapsedRealtime() - j2;
                    if (C2821i5.b) {
                        customNetworkValidationA2 = C2821i5.a();
                        if (customNetworkValidationA2 != null) {
                            nonValidatedExpiry = customNetworkValidationA2.getValidatedExpiry();
                        } else {
                            nonValidatedExpiry = 120000;
                        }
                    } else {
                        customNetworkValidationA = C2821i5.a();
                        if (customNetworkValidationA != null) {
                            nonValidatedExpiry = customNetworkValidationA.getNonValidatedExpiry();
                        } else {
                            nonValidatedExpiry = CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL;
                        }
                    }
                    if (jElapsedRealtime > nonValidatedExpiry) {
                        if (C2821i5.e.compareAndSet(false, true)) {
                            AbstractC1972bLdHgwGPDjt.m24308RSAaYb(L9.d, null, null, new C2795h5(activeNetwork, null), 3, null);
                        }
                    }
                } else if (C2821i5.e.compareAndSet(false, true)) {
                    AbstractC1972bLdHgwGPDjt.m24308RSAaYb(L9.d, null, null, new C2795h5(activeNetwork, null), 3, null);
                }
            }
        } else {
            C2821i5.d = SystemClock.elapsedRealtime();
            if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(C2821i5.a, activeNetwork)) {
                long j3 = C2821i5.c;
                InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM3 = Hl.a;
                jElapsedRealtime = SystemClock.elapsedRealtime() - j3;
                if (C2821i5.b) {
                    customNetworkValidationA2 = C2821i5.a();
                    if (customNetworkValidationA2 != null) {
                        nonValidatedExpiry = customNetworkValidationA2.getValidatedExpiry();
                    } else {
                        nonValidatedExpiry = 120000;
                    }
                } else {
                    customNetworkValidationA = C2821i5.a();
                    if (customNetworkValidationA != null) {
                        nonValidatedExpiry = customNetworkValidationA.getNonValidatedExpiry();
                    } else {
                        nonValidatedExpiry = CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL;
                    }
                }
                if (jElapsedRealtime > nonValidatedExpiry) {
                    if (C2821i5.e.compareAndSet(false, true)) {
                        AbstractC1972bLdHgwGPDjt.m24308RSAaYb(L9.d, null, null, new C2795h5(activeNetwork, null), 3, null);
                    }
                }
            } else if (C2821i5.e.compareAndSet(false, true)) {
                AbstractC1972bLdHgwGPDjt.m24308RSAaYb(L9.d, null, null, new C2795h5(activeNetwork, null), 3, null);
            }
        }
        if (C2821i5.b) {
            return null;
        }
        return EnumC2822i6.o;
    }

    public static boolean b() {
        Context context = AbstractC2757fj.a;
        if (context == null) {
            return false;
        }
        try {
            Object systemService = context.getSystemService(Rmgpdv.RqiAd);
            PowerManager powerManager = systemService instanceof PowerManager ? (PowerManager) systemService : null;
            if (powerManager != null) {
                return powerManager.isDeviceIdleMode();
            }
            return false;
        } catch (Exception e) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("ff", JmghxPSwNM.nWRLXAhXwgVNXr);
            e.getMessage();
            return false;
        }
    }

    public static EnumC2822i6 a() {
        EnumC2822i6 enumC2822i6A;
        Context context = AbstractC2757fj.a;
        if (context != null) {
            try {
                Object systemService = context.getSystemService("connectivity");
                com.dev47apps.obsdroidcam.N.m18267RSAaYb(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
                enumC2822i6A = a((ConnectivityManager) systemService);
            } catch (Exception e) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("ff", "TAG");
                e.getMessage();
                enumC2822i6A = EnumC2822i6.l;
            }
            if (enumC2822i6A != null) {
                return enumC2822i6A;
            }
            if (b()) {
                return EnumC2822i6.i;
            }
            return null;
        }
        return EnumC2822i6.h;
    }
}
