package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import androidx.media3.exoplayer.source.usT.xcsxTCsNzokgj;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.ads.query.QueryInfoGenerationCallback;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbzs {

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static zzcem f31132oBRSAaY;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final AdFormat f31133EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final String f31134RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final com.google.android.gms.ads.internal.client.zzeh f31135ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Context f31136zyhKqkFVOX;

    public zzbzs(Context context, AdFormat adFormat, com.google.android.gms.ads.internal.client.zzeh zzehVar, String str) {
        this.f31136zyhKqkFVOX = context;
        this.f31133EcrQTnpuWeUzy = adFormat;
        this.f31135ixm = zzehVar;
        this.f31134RSAaYb = str;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static zzcem m32024zyhKqkFVOX(Context context) {
        zzcem zzcemVar;
        synchronized (zzbzs.class) {
            try {
                if (f31132oBRSAaY == null) {
                    f31132oBRSAaY = com.google.android.gms.ads.internal.client.zzay.m26556EcrQTnpuWeUzy().m26538lCixm(context, new zzbuy());
                }
                zzcemVar = f31132oBRSAaY;
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzcemVar;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m32025EcrQTnpuWeUzy(QueryInfoGenerationCallback queryInfoGenerationCallback) {
        com.google.android.gms.ads.internal.client.zzm zzmVarM26886zyhKqkFVOX;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Context context = this.f31136zyhKqkFVOX;
        zzcem zzcemVarM32024zyhKqkFVOX = m32024zyhKqkFVOX(context);
        if (zzcemVarM32024zyhKqkFVOX == null) {
            queryInfoGenerationCallback.mo27686zyhKqkFVOX("Internal Error, query info generator is null.");
            return;
        }
        IObjectWrapper iObjectWrapperM28858xa7fb02d5 = ObjectWrapper.m28858xa7fb02d5(context);
        com.google.android.gms.ads.internal.client.zzeh zzehVar = this.f31135ixm;
        if (zzehVar == null) {
            com.google.android.gms.ads.internal.client.zzn zznVar = new com.google.android.gms.ads.internal.client.zzn();
            zznVar.m26879lCixm(jCurrentTimeMillis);
            zzmVarM26886zyhKqkFVOX = zznVar.m26882zyhKqkFVOX();
        } else {
            zzehVar.m26773RSAaYbLdHgwGP(jCurrentTimeMillis);
            zzmVarM26886zyhKqkFVOX = com.google.android.gms.ads.internal.client.zzq.f24189zyhKqkFVOX.m26886zyhKqkFVOX(context, zzehVar);
        }
        try {
            zzcemVarM32024zyhKqkFVOX.mo27654DjtfZsNJMl(iObjectWrapperM28858xa7fb02d5, new zzceq(this.f31134RSAaYb, this.f31133EcrQTnpuWeUzy.name(), null, zzmVarM26886zyhKqkFVOX), new zzbzr(this, queryInfoGenerationCallback));
        } catch (RemoteException unused) {
            queryInfoGenerationCallback.mo27686zyhKqkFVOX(xcsxTCsNzokgj.cjz);
        }
    }
}
