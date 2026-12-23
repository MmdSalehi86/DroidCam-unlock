package com.google.android.gms.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.client.zzay;
import com.google.android.gms.ads.internal.client.zzch;
import com.google.android.gms.internal.ads.zzbuy;

/* JADX INFO: loaded from: classes2.dex */
public final class zzb {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static volatile zzch f25061zyhKqkFVOX;

    private zzb() {
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static zzch m27773zyhKqkFVOX(Context context) {
        if (f25061zyhKqkFVOX == null) {
            synchronized (zzb.class) {
                try {
                    if (f25061zyhKqkFVOX == null) {
                        f25061zyhKqkFVOX = zzay.m26556EcrQTnpuWeUzy().m26535RSAaYb(context, new zzbuy());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f25061zyhKqkFVOX;
    }
}
