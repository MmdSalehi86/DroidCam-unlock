package com.google.android.gms.internal.ads;

import android.content.Context;
import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfbu implements zzfck {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzhcg f38788EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Context f38789ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzcdz f38790zyhKqkFVOX;

    public zzfbu(zzcdz zzcdzVar, zzhcg zzhcgVar, Context context) {
        this.f38790zyhKqkFVOX = zzcdzVar;
        this.f38788EcrQTnpuWeUzy = zzhcgVar;
        this.f38789ixm = context;
    }

    @Override // com.google.android.gms.internal.ads.zzfck
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final int mo35223EcrQTnpuWeUzy() {
        return 34;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final /* synthetic */ zzfbv m35381ixm() {
        zzcdz zzcdzVar = this.f38790zyhKqkFVOX;
        Context context = this.f38789ixm;
        if (!zzcdzVar.m32206zyhKqkFVOX(context)) {
            return new zzfbv(null, null, null, null, null);
        }
        String strM32205puWeUzyhK = zzcdzVar.m32205puWeUzyhK(context);
        String str = strM32205puWeUzyhK == null ? "" : strM32205puWeUzyhK;
        String strM32197lCixm = zzcdzVar.m32197lCixm(context);
        String str2 = strM32197lCixm == null ? "" : strM32197lCixm;
        String strM32195fZsNJMl = zzcdzVar.m32195fZsNJMl(context);
        String str3 = strM32195fZsNJMl == null ? "" : strM32195fZsNJMl;
        boolean zM32206zyhKqkFVOX = zzcdzVar.m32206zyhKqkFVOX(context);
        Long l = null;
        String str4 = true != zM32206zyhKqkFVOX ? null : "fa";
        if ("TIME_OUT".equals(str2)) {
            l = (Long) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30140);
        }
        return new zzfbv(str, str2, str3, str4 == null ? "" : str4, l);
    }

    @Override // com.google.android.gms.internal.ads.zzfck
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final InterfaceFutureC0647g3 mo35224zyhKqkFVOX() {
        return this.f38788EcrQTnpuWeUzy.mo37761MlCixm(new Callable() { // from class: com.google.android.gms.internal.ads.zzfbt
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.f38787zyhKqkFVOX.m35381ixm();
            }
        });
    }
}
