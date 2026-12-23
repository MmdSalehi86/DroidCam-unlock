package com.google.android.gms.security;

import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import android.util.Log;
import androidx.media3.exoplayer.source.usT.xcsxTCsNzokgj;
import androidx.media3.extractor.text.cea.UNsV.wpHIHuNE;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import com.google.android.gms.common.GooglePlayServicesUtilLight;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.internal.common.zzh;
import com.google.android.gms.internal.common.zzi;
import com.google.android.gms.internal.common.zzj;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes2.dex */
public class ProviderInstaller {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final GoogleApiAvailabilityLight f48912zyhKqkFVOX = GoogleApiAvailabilityLight.m27849puWeUzyhK();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final Object f48909EcrQTnpuWeUzy = new Object();

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static Method f48911ixm = null;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static boolean f48910RSAaYb = false;

    public interface ProviderInstallListener {
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        void m45670EcrQTnpuWeUzy(int i, Intent intent);

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        void m45671zyhKqkFVOX();
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static void m45668ixm(Context context, Context context2, String str) throws GooglePlayServicesNotAvailableException {
        try {
            if (f48911ixm == null) {
                f48911ixm = context.getClassLoader().loadClass(str).getMethod("insertProvider", Context.class);
            }
            f48911ixm.invoke(null, context);
        } catch (Exception e) {
            Throwable cause = e.getCause();
            if (Log.isLoggable("ProviderInstaller", 6)) {
                Log.e("ProviderInstaller", "Failed to install provider: ".concat(String.valueOf(cause == null ? e.toString() : cause.toString())));
            }
            throw new GooglePlayServicesNotAvailableException(8);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0052  */
    /* JADX WARN: Code duplicated, block: B:20:0x0053 A[Catch: all -> 0x0028, TRY_LEAVE, TryCatch #1 {, blocks: (B:4:0x0014, B:7:0x001b, B:14:0x0041, B:15:0x0046, B:12:0x002c, B:17:0x0048, B:28:0x0093, B:29:0x0098, B:31:0x009a, B:32:0x00a8, B:20:0x0053, B:22:0x0058, B:25:0x0083), top: B:37:0x0014, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x0093 A[Catch: all -> 0x0028, TryCatch #1 {, blocks: (B:4:0x0014, B:7:0x001b, B:14:0x0041, B:15:0x0046, B:12:0x002c, B:17:0x0048, B:28:0x0093, B:29:0x0098, B:31:0x009a, B:32:0x00a8, B:20:0x0053, B:22:0x0058, B:25:0x0083), top: B:37:0x0014, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x009a A[Catch: all -> 0x0028, TryCatch #1 {, blocks: (B:4:0x0014, B:7:0x001b, B:14:0x0041, B:15:0x0046, B:12:0x002c, B:17:0x0048, B:28:0x0093, B:29:0x0098, B:31:0x009a, B:32:0x00a8, B:20:0x0053, B:22:0x0058, B:25:0x0083), top: B:37:0x0014, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x0058 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static void m45669zyhKqkFVOX(Context context) throws GooglePlayServicesRepairableException, GooglePlayServicesNotAvailableException {
        boolean z;
        Context contextM27871oBRSAaY;
        Context contextM28872EcrQTnpuWeUzy;
        Preconditions.m28489zyhKq(context, "Context must not be null");
        f48912zyhKqkFVOX.m27855zyhKq(context, 11925000);
        long jUptimeMillis = SystemClock.uptimeMillis();
        synchronized (f48909EcrQTnpuWeUzy) {
            Context context2 = null;
            if (f48910RSAaYb) {
                z = f48910RSAaYb;
                contextM27871oBRSAaY = GooglePlayServicesUtilLight.m27871oBRSAaY(context);
                if (contextM27871oBRSAaY == null) {
                    f48910RSAaYb = true;
                    if (!z) {
                        zzj.m41472EcrQTnpuWeUzy("com.google.android.gms.common.security.ProviderInstallerImpl", xcsxTCsNzokgj.WroJpmwHSMg, contextM27871oBRSAaY.getClassLoader(), zzi.m41469zyhKqkFVOX(Context.class, context), zzh.m41468RSAaYb(jUptimeMillis), zzh.m41468RSAaYb(SystemClock.uptimeMillis()));
                    }
                    context2 = contextM27871oBRSAaY;
                }
                if (context2 != null) {
                    m45668ixm(context2, context, "com.google.android.gms.common.security.ProviderInstallerImpl");
                    return;
                } else {
                    Log.e("ProviderInstaller", "Failed to get remote context");
                    throw new GooglePlayServicesNotAvailableException(8);
                }
            }
            try {
                contextM28872EcrQTnpuWeUzy = DynamiteModule.m28871oBRSAaY(context, DynamiteModule.f26150jtfZsNJMlC, "com.google.android.gms.providerinstaller.dynamite").m28872EcrQTnpuWeUzy();
            } catch (DynamiteModule.LoadingException e) {
                Log.w(wpHIHuNE.IHNFyBUfuSaswe, "Failed to load providerinstaller module: ".concat(String.valueOf(e.getMessage())));
                contextM28872EcrQTnpuWeUzy = null;
            }
            if (contextM28872EcrQTnpuWeUzy != null) {
                m45668ixm(contextM28872EcrQTnpuWeUzy, context, "com.google.android.gms.providerinstaller.ProviderInstallerImpl");
                return;
            }
            z = f48910RSAaYb;
            contextM27871oBRSAaY = GooglePlayServicesUtilLight.m27871oBRSAaY(context);
            if (contextM27871oBRSAaY == null) {
                f48910RSAaYb = true;
                if (!z) {
                    try {
                        zzj.m41472EcrQTnpuWeUzy("com.google.android.gms.common.security.ProviderInstallerImpl", xcsxTCsNzokgj.WroJpmwHSMg, contextM27871oBRSAaY.getClassLoader(), zzi.m41469zyhKqkFVOX(Context.class, context), zzh.m41468RSAaYb(jUptimeMillis), zzh.m41468RSAaYb(SystemClock.uptimeMillis()));
                    } catch (Exception e2) {
                        Log.w("ProviderInstaller", "Failed to report request stats: ".concat(e2.toString()));
                    }
                }
                context2 = contextM27871oBRSAaY;
            }
            if (context2 != null) {
                m45668ixm(context2, context, "com.google.android.gms.common.security.ProviderInstallerImpl");
                return;
            } else {
                Log.e("ProviderInstaller", "Failed to get remote context");
                throw new GooglePlayServicesNotAvailableException(8);
            }
            throw th;
        }
    }
}
