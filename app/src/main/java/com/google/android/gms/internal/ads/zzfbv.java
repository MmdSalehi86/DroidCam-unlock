package com.google.android.gms.internal.ads;

import android.os.Bundle;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfbv implements zzfci {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final String f38791EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final String f38792RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final String f38793ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final String f38794zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final Long f38795oBRSAaY;

    public zzfbv(String str, String str2, String str3, String str4, Long l) {
        this.f38794zyhKqkFVOX = str;
        this.f38791EcrQTnpuWeUzy = str2;
        this.f38793ixm = str3;
        this.f38792RSAaYb = str4;
        this.f38795oBRSAaY = l;
    }

    @Override // com.google.android.gms.internal.ads.zzfci
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final /* bridge */ /* synthetic */ void mo35225RSAaYb(Object obj) {
        Bundle bundle = (Bundle) obj;
        zzfln.m35743oBRSAaY(bundle, "gmp_app_id", this.f38794zyhKqkFVOX);
        zzfln.m35743oBRSAaY(bundle, "fbs_aiid", this.f38791EcrQTnpuWeUzy);
        zzfln.m35743oBRSAaY(bundle, "fbs_aeid", this.f38793ixm);
        zzfln.m35743oBRSAaY(bundle, "apm_id_origin", this.f38792RSAaYb);
        Long l = this.f38795oBRSAaY;
        if (l != null) {
            bundle.putLong("sai_timeout", l.longValue());
        }
    }
}
