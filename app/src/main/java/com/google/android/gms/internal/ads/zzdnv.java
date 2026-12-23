package com.google.android.gms.internal.ads;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class zzdnv implements zzcxw {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Map f35804EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzinj f35805RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Map f35806ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Map f35807zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final zzdqd f35808oBRSAaY;

    public zzdnv(Map map, Map map2, Map map3, zzinj zzinjVar, zzdqd zzdqdVar) {
        this.f35807zyhKqkFVOX = map;
        this.f35804EcrQTnpuWeUzy = map2;
        this.f35806ixm = map3;
        this.f35805RSAaYb = zzinjVar;
        this.f35808oBRSAaY = zzdqdVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcxw
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final zzels mo33419zyhKqkFVOX(int i, String str) {
        zzels zzelsVarMo33419zyhKqkFVOX;
        zzels zzelsVar = (zzels) this.f35807zyhKqkFVOX.get(str);
        if (zzelsVar != null) {
            return zzelsVar;
        }
        if (i != 1) {
            if (i != 4) {
                return null;
            }
            zzeny zzenyVar = (zzeny) this.f35806ixm.get(str);
            if (zzenyVar != null) {
                return zzcyb.m33422zyhKqkFVOX(zzenyVar);
            }
            zzelsVarMo33419zyhKqkFVOX = (zzels) this.f35804EcrQTnpuWeUzy.get(str);
            if (zzelsVarMo33419zyhKqkFVOX == null) {
                return null;
            }
        } else if (this.f35808oBRSAaY.m34088RSAaYb() == null || (zzelsVarMo33419zyhKqkFVOX = ((zzcxw) this.f35805RSAaYb.mo27186EcrQTnpuWeUzy()).mo33419zyhKqkFVOX(i, str)) == null) {
            return null;
        }
        return zzcyb.m33421EcrQTnpuWeUzy(zzelsVarMo33419zyhKqkFVOX);
    }
}
