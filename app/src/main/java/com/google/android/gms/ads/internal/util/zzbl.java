package com.google.android.gms.ads.internal.util;

import android.content.Context;
import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;
import com.google.android.gms.common.util.ClientLibraryUtils;
import com.google.android.gms.internal.ads.zzasm;
import com.google.android.gms.internal.ads.zzath;
import com.google.android.gms.internal.ads.zzauj;
import com.google.android.gms.internal.ads.zzbiq;
import com.google.android.gms.internal.ads.zzcfw;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbl {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final Object f24474EcrQTnpuWeUzy = new Object();

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static zzath f24475zyhKqkFVOX;

    /* JADX WARN: Code duplicated, block: B:16:0x0036 A[Catch: all -> 0x0034, TryCatch #0 {all -> 0x0034, blocks: (B:7:0x0010, B:9:0x0014, B:11:0x001d, B:13:0x002f, B:17:0x003b, B:16:0x0036, B:18:0x003d), top: B:22:0x0010 }] */
    public zzbl(Context context) {
        zzath zzathVarM30198zyhKqkFVOX;
        context = context.getApplicationContext() != null ? context.getApplicationContext() : context;
        synchronized (f24474EcrQTnpuWeUzy) {
            try {
                if (f24475zyhKqkFVOX == null) {
                    zzbiq.m31383zyhKqkFVOX(context);
                    if (ClientLibraryUtils.m28734zyhKqkFVOX()) {
                        zzathVarM30198zyhKqkFVOX = zzauj.m30198zyhKqkFVOX(context, null);
                    } else {
                        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29653yhKqkFVO)).booleanValue()) {
                            zzathVarM30198zyhKqkFVOX = zzay.m27121EcrQTnpuWeUzy(context);
                        } else {
                            zzathVarM30198zyhKqkFVOX = zzauj.m30198zyhKqkFVOX(context, null);
                        }
                    }
                    f24475zyhKqkFVOX = zzathVarM30198zyhKqkFVOX;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final InterfaceFutureC0647g3 m27143EcrQTnpuWeUzy(int i, String str, Map map, byte[] bArr) {
        zzbi zzbiVar = new zzbi(null);
        zzbg zzbgVar = new zzbg(this, str, zzbiVar);
        com.google.android.gms.ads.internal.util.client.zzl zzlVar = new com.google.android.gms.ads.internal.util.client.zzl(null);
        zzbh zzbhVar = new zzbh(this, i, str, zzbiVar, zzbgVar, bArr, map, zzlVar);
        if (com.google.android.gms.ads.internal.util.client.zzl.m27027fZsNJMl()) {
            try {
                zzlVar.m27034EcrQTnpuWeUzy(str, "GET", zzbhVar.mo27138DjtfZsNJMl(), zzbhVar.mo27139ixm());
            } catch (zzasm e) {
                String message = e.getMessage();
                int i2 = zze.f24516EcrQTnpuWeUzy;
                com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC(message);
            }
        }
        f24475zyhKqkFVOX.m30153EcrQTnpuWeUzy(zzbhVar);
        return zzbiVar;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final InterfaceFutureC0647g3 m27144zyhKqkFVOX(String str) {
        zzcfw zzcfwVar = new zzcfw();
        f24475zyhKqkFVOX.m30153EcrQTnpuWeUzy(new zzbk(str, null, zzcfwVar));
        return zzcfwVar;
    }
}
