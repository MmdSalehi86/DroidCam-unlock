package com.google.android.gms.ads.internal.util;

import android.content.Context;
import android.provider.Settings;
import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;
import com.google.android.gms.internal.ads.zzbkm;
import com.google.android.gms.internal.ads.zzcfr;
import com.google.android.gms.internal.ads.zzcfu;

/* JADX INFO: loaded from: classes2.dex */
public final class zzd {
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static void m27206zyhKqkFVOX(Context context) {
        Object obj = com.google.android.gms.ads.internal.util.client.zzl.f24364EcrQTnpuWeUzy;
        if (((Boolean) zzbkm.f30510zyhKqkFVOX.m31482oBRSAaY()).booleanValue()) {
            try {
                if (Settings.Global.getInt(context.getContentResolver(), "development_settings_enabled", 0) == 0 || com.google.android.gms.ads.internal.util.client.zzl.m27029lCixm()) {
                    return;
                }
                InterfaceFutureC0647g3 interfaceFutureC0647g3Mo27124EcrQTnpuWeUzy = new zzc(context).mo27124EcrQTnpuWeUzy();
                int i = zze.f24516EcrQTnpuWeUzy;
                com.google.android.gms.ads.internal.util.client.zzo.m27060oBRSAaY("Updating ad debug logging enablement.");
                zzcfu.m32320zyhKqkFVOX(interfaceFutureC0647g3Mo27124EcrQTnpuWeUzy, "AdDebugLogUpdater.updateEnablement", zzcfr.f31540puWeUzyhK);
            } catch (Exception e) {
                com.google.android.gms.ads.internal.util.client.zzo.m27059qkFVOXoBRSAaY("Fail to determine debug setting.", e);
            }
        }
    }
}
