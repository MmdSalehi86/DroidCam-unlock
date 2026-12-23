package com.google.android.gms.internal.ads;

import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;
import java.util.Arrays;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfez implements zzfck {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final boolean f38973EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzhcg f38974RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final ScheduledExecutorService f38975ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzcfd f38976zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final int f38977oBRSAaY;

    public zzfez(zzcfd zzcfdVar, boolean z, zzcet zzcetVar, zzhcg zzhcgVar, String str, ScheduledExecutorService scheduledExecutorService, int i) {
        this.f38976zyhKqkFVOX = zzcfdVar;
        this.f38973EcrQTnpuWeUzy = z;
        this.f38974RSAaYb = zzhcgVar;
        this.f38975ixm = scheduledExecutorService;
        this.f38977oBRSAaY = i;
    }

    @Override // com.google.android.gms.internal.ads.zzfck
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final int mo35223EcrQTnpuWeUzy() {
        return 50;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final /* synthetic */ zzffa m35453ixm(Exception exc) {
        this.f38976zyhKqkFVOX.m32265fZsNJMl(exc, "TrustlessTokenSignal");
        return new zzffa(null);
    }

    @Override // com.google.android.gms.internal.ads.zzfck
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final InterfaceFutureC0647g3 mo35224zyhKqkFVOX() {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29542aYbLdHgwGPDjtfZ)).booleanValue() && this.f38973EcrQTnpuWeUzy) {
            return zzhbw.m37807zyhKqkFVOX(new zzffa(null));
        }
        if (!Arrays.asList(((String) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30284ixm)).split(",")).contains(String.valueOf(this.f38977oBRSAaY))) {
            return zzhbw.m37807zyhKqkFVOX(new zzffa(null));
        }
        InterfaceFutureC0647g3 interfaceFutureC0647g3M37807zyhKqkFVOX = zzhbw.m37807zyhKqkFVOX(null);
        zzhcg zzhcgVar = this.f38974RSAaYb;
        return zzhbw.m37811qkFVOXoBRSAaY(zzhbw.m37800lCixm(zzhbw.m37808YbLdHgwGPDjtfZsN(interfaceFutureC0647g3M37807zyhKqkFVOX, new zzgta() { // from class: com.google.android.gms.internal.ads.zzfey
            @Override // com.google.android.gms.internal.ads.zzgta
            public final /* synthetic */ Object apply(Object obj) {
                return new zzffa((String) obj);
            }
        }, zzhcgVar), ((Long) zzblf.f30639EcrQTnpuWeUzy.m31482oBRSAaY()).longValue(), TimeUnit.MILLISECONDS, this.f38975ixm), Exception.class, new zzgta() { // from class: com.google.android.gms.internal.ads.zzfex
            @Override // com.google.android.gms.internal.ads.zzgta
            public final /* synthetic */ Object apply(Object obj) {
                return this.f38971zyhKqkFVOX.m35453ixm((Exception) obj);
            }
        }, zzhcgVar);
    }
}
