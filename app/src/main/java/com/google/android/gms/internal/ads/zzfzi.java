package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
final class zzfzi extends zzfzo {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public byte f40289EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public int f40290RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public int f40291ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public String f40292zyhKqkFVOX;

    @Override // com.google.android.gms.internal.ads.zzfzo
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzfzp mo36607EcrQTnpuWeUzy() {
        if (this.f40289EcrQTnpuWeUzy == 1 && this.f40292zyhKqkFVOX != null && this.f40291ixm != 0 && this.f40290RSAaYb != 0) {
            return new zzfzj(this.f40292zyhKqkFVOX, false, this.f40291ixm, null, this.f40290RSAaYb, null);
        }
        StringBuilder sb = new StringBuilder();
        if (this.f40292zyhKqkFVOX == null) {
            sb.append(" fileOwner");
        }
        if (this.f40289EcrQTnpuWeUzy == 0) {
            sb.append(" hasDifferentDmaOwner");
        }
        if (this.f40291ixm == 0) {
            sb.append(" fileChecks");
        }
        if (this.f40290RSAaYb == 0) {
            sb.append(" filePurpose");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    @Override // com.google.android.gms.internal.ads.zzfzo
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzfzo mo36608RSAaYb(int i) {
        this.f40290RSAaYb = 1;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzfzo
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzfzo mo36609ixm(int i) {
        this.f40291ixm = i;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzfzo
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzfzo mo36610zyhKqkFVOX(boolean z) {
        this.f40289EcrQTnpuWeUzy = (byte) 1;
        return this;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final zzfzo m36611oBRSAaY(String str) {
        this.f40292zyhKqkFVOX = "";
        return this;
    }
}
