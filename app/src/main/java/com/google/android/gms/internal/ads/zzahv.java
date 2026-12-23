package com.google.android.gms.internal.ads;

import java.math.RoundingMode;

/* JADX INFO: loaded from: classes2.dex */
final class zzahv implements zzahq {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final int f26863EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final int f26864RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final int f26865ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final int f26866zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final int f26867jtfZsNJMlC;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final int f26868oBRSAaY;

    public zzahv(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        this.f26866zyhKqkFVOX = i;
        this.f26863EcrQTnpuWeUzy = i3;
        this.f26865ixm = i4;
        this.f26864RSAaYb = i5;
        this.f26868oBRSAaY = i6;
        this.f26867jtfZsNJMlC = i7;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static zzahv m29472EcrQTnpuWeUzy(zzet zzetVar) {
        int iM35167ixm = zzetVar.m35167ixm();
        zzetVar.m35152XoBRSAaYbLdHgw(12);
        int iM35167ixm2 = zzetVar.m35167ixm();
        int iM35167ixm3 = zzetVar.m35167ixm();
        int iM35167ixm4 = zzetVar.m35167ixm();
        zzetVar.m35152XoBRSAaYbLdHgw(4);
        int iM35167ixm5 = zzetVar.m35167ixm();
        int iM35167ixm6 = zzetVar.m35167ixm();
        zzetVar.m35152XoBRSAaYbLdHgw(4);
        return new zzahv(iM35167ixm, iM35167ixm2, iM35167ixm3, iM35167ixm4, iM35167ixm5, iM35167ixm6, zzetVar.m35167ixm());
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final long m29473RSAaYb() {
        return zzfl.m35691x6428a58a(this.f26864RSAaYb, ((long) this.f26863EcrQTnpuWeUzy) * 1000000, this.f26865ixm, RoundingMode.DOWN);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final int m29474ixm() {
        int i = this.f26866zyhKqkFVOX;
        if (i == 1935960438) {
            return 2;
        }
        if (i == 1935963489) {
            return 1;
        }
        if (i == 1937012852) {
            return 3;
        }
        zzeg.m34738ixm("AviStreamHeaderChunk", "Found unsupported streamType fourCC: ".concat(String.valueOf(Integer.toHexString(i))));
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.zzahq
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final int mo29467zyhKqkFVOX() {
        return 1752331379;
    }
}
