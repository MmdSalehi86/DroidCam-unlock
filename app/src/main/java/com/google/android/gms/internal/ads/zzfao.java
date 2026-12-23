package com.google.android.gms.internal.ads;

import android.content.Context;
import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfao implements zzfck {

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static String f38697ixm;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Context f38698EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzhcg f38699zyhKqkFVOX;

    public zzfao(zzhcg zzhcgVar, Context context) {
        this.f38699zyhKqkFVOX = zzhcgVar;
        this.f38698EcrQTnpuWeUzy = context;
    }

    @Override // com.google.android.gms.internal.ads.zzfck
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final int mo35223EcrQTnpuWeUzy() {
        return 27;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final /* synthetic */ zzfap m35358ixm() {
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30314Cixm)).booleanValue()) {
            return new zzfap(null);
        }
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29916oBRSAaYbLdH)).booleanValue()) {
            return new zzfap(com.google.android.gms.ads.internal.zzt.m27421hKqkFVOX().mo34907lCixm(this.f38698EcrQTnpuWeUzy));
        }
        if (f38697ixm == null) {
            f38697ixm = com.google.android.gms.ads.internal.zzt.m27421hKqkFVOX().mo34907lCixm(this.f38698EcrQTnpuWeUzy);
        }
        return new zzfap(f38697ixm);
    }

    @Override // com.google.android.gms.internal.ads.zzfck
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final InterfaceFutureC0647g3 mo35224zyhKqkFVOX() {
        return this.f38699zyhKqkFVOX.mo37761MlCixm(new Callable() { // from class: com.google.android.gms.internal.ads.zzfan
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.f38696zyhKqkFVOX.m35358ixm();
            }
        });
    }
}
