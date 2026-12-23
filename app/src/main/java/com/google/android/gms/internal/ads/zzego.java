package com.google.android.gms.internal.ads;

import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zzego implements zzegq {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzhcg f37291EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzdfv f37292ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Map f37293zyhKqkFVOX;

    public zzego(Map map, zzhcg zzhcgVar, zzdfv zzdfvVar) {
        this.f37293zyhKqkFVOX = map;
        this.f37291EcrQTnpuWeUzy = zzhcgVar;
        this.f37292ixm = zzdfvVar;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final /* synthetic */ zzdfv m34754EcrQTnpuWeUzy() {
        return this.f37292ixm;
    }

    @Override // com.google.android.gms.internal.ads.zzegq
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final InterfaceFutureC0647g3 mo34717zyhKqkFVOX(final zzcbd zzcbdVar) {
        this.f37292ixm.mo33387qkFVOXoBRSAaY(zzcbdVar);
        InterfaceFutureC0647g3 interfaceFutureC0647g3M37805ixm = zzhbw.m37805ixm(new zzeed(3));
        for (String str : ((String) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30071RSAaYbLdH)).split(",")) {
            final zzinj zzinjVar = (zzinj) this.f37293zyhKqkFVOX.get(str.trim());
            if (zzinjVar != null) {
                interfaceFutureC0647g3M37805ixm = zzhbw.m37806puWeUzyhK(interfaceFutureC0647g3M37805ixm, zzeed.class, new zzhbe() { // from class: com.google.android.gms.internal.ads.zzegn
                    @Override // com.google.android.gms.internal.ads.zzhbe
                    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
                    public final /* synthetic */ InterfaceFutureC0647g3 mo27345RSAaYb(Object obj) {
                        return ((zzegq) zzinjVar.mo27186EcrQTnpuWeUzy()).mo34717zyhKqkFVOX(zzcbdVar);
                    }
                }, this.f37291EcrQTnpuWeUzy);
            }
        }
        zzhbw.m37812OXoBRSAaYbL(interfaceFutureC0647g3M37805ixm, new zzegm(this), zzcfr.f31540puWeUzyhK);
        return interfaceFutureC0647g3M37805ixm;
    }
}
