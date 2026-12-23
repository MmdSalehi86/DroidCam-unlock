package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
final class zzalh implements zzald {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final int f27288EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public int f27289RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final int f27290ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzet f27291zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public int f27292oBRSAaY;

    public zzalh(zzfy zzfyVar) {
        zzet zzetVar = zzfyVar.f40234EcrQTnpuWeUzy;
        this.f27291zyhKqkFVOX = zzetVar;
        zzetVar.m35156ZsNJMlCixm(12);
        this.f27290ixm = zzetVar.m35170puWeUzyhK() & 255;
        this.f27288EcrQTnpuWeUzy = zzetVar.m35170puWeUzyhK();
    }

    @Override // com.google.android.gms.internal.ads.zzald
    public final int zzc() {
        int i = this.f27290ixm;
        if (i == 8) {
            return this.f27291zyhKqkFVOX.m35147zyhKq();
        }
        if (i == 16) {
            return this.f27291zyhKqkFVOX.m35161YbLdHgwGPDjtfZsN();
        }
        int i2 = this.f27289RSAaYb;
        this.f27289RSAaYb = i2 + 1;
        if (i2 % 2 != 0) {
            return this.f27292oBRSAaY & 15;
        }
        int iM35147zyhKq = this.f27291zyhKqkFVOX.m35147zyhKq();
        this.f27292oBRSAaY = iM35147zyhKq;
        return (iM35147zyhKq & 240) >> 4;
    }

    @Override // com.google.android.gms.internal.ads.zzald
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final int mo29611EcrQTnpuWeUzy() {
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.zzald
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final int mo29612zyhKqkFVOX() {
        return this.f27288EcrQTnpuWeUzy;
    }
}
