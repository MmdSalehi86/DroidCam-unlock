package com.google.android.gms.ads.query;

import android.content.Context;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.client.zzeh;
import com.google.android.gms.ads.internal.client.zzex;
import com.google.android.gms.ads.internal.util.client.zzb;
import com.google.android.gms.internal.ads.zzbiq;
import com.google.android.gms.internal.ads.zzbko;
import com.google.android.gms.internal.ads.zzbzs;

/* JADX INFO: loaded from: classes2.dex */
public class QueryInfo {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzex f25035zyhKqkFVOX;

    public QueryInfo(zzex zzexVar) {
        this.f25035zyhKqkFVOX = zzexVar;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static void m27761ixm(final Context context, final AdFormat adFormat, final AdRequest adRequest, final String str, final QueryInfoGenerationCallback queryInfoGenerationCallback) {
        zzbiq.m31383zyhKqkFVOX(context);
        if (((Boolean) zzbko.f30534fZsNJMl.m31482oBRSAaY()).booleanValue()) {
            if (((Boolean) zzba.m26568ixm().m31377RSAaYb(zzbiq.f29712XoBRSAaYbLdH)).booleanValue()) {
                zzb.f24343EcrQTnpuWeUzy.execute(new Runnable() { // from class: com.google.android.gms.ads.query.zza
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        AdRequest adRequest2 = adRequest;
                        zzeh zzehVarM26382zyhKqkFVOX = adRequest2 == null ? null : adRequest2.m26382zyhKqkFVOX();
                        new zzbzs(context, adFormat, zzehVarM26382zyhKqkFVOX, str).m32025EcrQTnpuWeUzy(queryInfoGenerationCallback);
                    }
                });
                return;
            }
        }
        new zzbzs(context, adFormat, adRequest == null ? null : adRequest.m26382zyhKqkFVOX(), str).m32025EcrQTnpuWeUzy(queryInfoGenerationCallback);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static void m27762zyhKqkFVOX(Context context, AdFormat adFormat, AdRequest adRequest, QueryInfoGenerationCallback queryInfoGenerationCallback) {
        m27761ixm(context, adFormat, adRequest, null, queryInfoGenerationCallback);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public String m27763EcrQTnpuWeUzy() {
        return this.f25035zyhKqkFVOX.m26833zyhKqkFVOX();
    }
}
