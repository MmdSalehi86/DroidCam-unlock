package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
final class zzfxl extends zzfxi {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final boolean f40200EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final long f40201RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final boolean f40202ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final String f40203zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final long f40204oBRSAaY;

    public /* synthetic */ zzfxl(String str, boolean z, boolean z2, boolean z3, long j, boolean z4, long j2, byte[] bArr) {
        this.f40203zyhKqkFVOX = str;
        this.f40200EcrQTnpuWeUzy = z;
        this.f40202ixm = z2;
        this.f40201RSAaYb = j;
        this.f40204oBRSAaY = j2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzfxi) {
            zzfxi zzfxiVar = (zzfxi) obj;
            if (this.f40203zyhKqkFVOX.equals(zzfxiVar.mo36506zyhKqkFVOX()) && this.f40200EcrQTnpuWeUzy == zzfxiVar.mo36503EcrQTnpuWeUzy() && this.f40202ixm == zzfxiVar.mo36505ixm()) {
                zzfxiVar.mo36504RSAaYb();
                if (this.f40201RSAaYb == zzfxiVar.mo36509oBRSAaY()) {
                    zzfxiVar.mo36507jtfZsNJMlC();
                    if (this.f40204oBRSAaY == zzfxiVar.mo36508qkFVOXoBRSAaY()) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((((((this.f40203zyhKqkFVOX.hashCode() ^ 1000003) * 1000003) ^ (true != this.f40200EcrQTnpuWeUzy ? 1237 : 1231)) * 1000003) ^ (true != this.f40202ixm ? 1237 : 1231)) * 1000003) ^ 1237) * 1000003) ^ ((int) this.f40201RSAaYb)) * 1000003) ^ 1237) * 1000003) ^ ((int) this.f40204oBRSAaY);
    }

    public final String toString() {
        boolean z = this.f40200EcrQTnpuWeUzy;
        int length = String.valueOf(z).length();
        boolean z2 = this.f40202ixm;
        int length2 = String.valueOf(z2).length();
        long j = this.f40201RSAaYb;
        int length3 = String.valueOf(j).length();
        long j2 = this.f40204oBRSAaY;
        int length4 = String.valueOf(j2).length();
        String str = this.f40203zyhKqkFVOX;
        StringBuilder sb = new StringBuilder(str.length() + 56 + length + 32 + length2 + 57 + length3 + 61 + length4 + 1);
        sb.append("AdShield2Options{clientVersion=");
        sb.append(str);
        sb.append(", shouldGetAdvertisingId=");
        sb.append(z);
        sb.append(", isGooglePlayServicesAvailable=");
        sb.append(z2);
        sb.append(", enableQuerySignalsTimeout=false, querySignalsTimeoutMs=");
        sb.append(j);
        sb.append(", enableQuerySignalsCache=false, querySignalsCacheTtlSeconds=");
        sb.append(j2);
        sb.append("}");
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzfxi
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final boolean mo36503EcrQTnpuWeUzy() {
        return this.f40200EcrQTnpuWeUzy;
    }

    @Override // com.google.android.gms.internal.ads.zzfxi
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final boolean mo36504RSAaYb() {
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzfxi
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final boolean mo36505ixm() {
        return this.f40202ixm;
    }

    @Override // com.google.android.gms.internal.ads.zzfxi
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final String mo36506zyhKqkFVOX() {
        return this.f40203zyhKqkFVOX;
    }

    @Override // com.google.android.gms.internal.ads.zzfxi
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public final boolean mo36507jtfZsNJMlC() {
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzfxi
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public final long mo36508qkFVOXoBRSAaY() {
        return this.f40204oBRSAaY;
    }

    @Override // com.google.android.gms.internal.ads.zzfxi
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public final long mo36509oBRSAaY() {
        return this.f40201RSAaYb;
    }
}
