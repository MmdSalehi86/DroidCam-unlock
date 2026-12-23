package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes2.dex */
final class zzbt extends zzbz {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public byte f46228EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public int f46229RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public int f46230ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public String f46231zyhKqkFVOX;

    @Override // com.google.android.gms.internal.measurement.zzbz
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzca mo42325EcrQTnpuWeUzy() {
        if (this.f46228EcrQTnpuWeUzy == 1 && this.f46231zyhKqkFVOX != null && this.f46230ixm != 0 && this.f46229RSAaYb != 0) {
            return new zzbu(this.f46231zyhKqkFVOX, false, this.f46230ixm, null, null, this.f46229RSAaYb, null);
        }
        StringBuilder sb = new StringBuilder();
        if (this.f46231zyhKqkFVOX == null) {
            sb.append(" fileOwner");
        }
        if (this.f46228EcrQTnpuWeUzy == 0) {
            sb.append(" hasDifferentDmaOwner");
        }
        if (this.f46230ixm == 0) {
            sb.append(" fileChecks");
        }
        if (this.f46229RSAaYb == 0) {
            sb.append(" filePurpose");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    @Override // com.google.android.gms.internal.measurement.zzbz
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzbz mo42326RSAaYb(int i) {
        this.f46229RSAaYb = 1;
        return this;
    }

    @Override // com.google.android.gms.internal.measurement.zzbz
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzbz mo42327ixm(int i) {
        this.f46230ixm = i;
        return this;
    }

    @Override // com.google.android.gms.internal.measurement.zzbz
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzbz mo42328zyhKqkFVOX(boolean z) {
        this.f46228EcrQTnpuWeUzy = (byte) 1;
        return this;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final zzbz m42329oBRSAaY(String str) {
        this.f46231zyhKqkFVOX = "";
        return this;
    }
}
