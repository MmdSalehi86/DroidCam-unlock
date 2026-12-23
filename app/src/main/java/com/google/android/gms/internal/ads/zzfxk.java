package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
final class zzfxk extends zzfxh {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public boolean f40194EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public long f40195RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public boolean f40196ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public String f40197zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public byte f40198jtfZsNJMlC;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public long f40199oBRSAaY;

    @Override // com.google.android.gms.internal.ads.zzfxh
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final zzfxh mo36494EcrQTnpuWeUzy(boolean z) {
        this.f40194EcrQTnpuWeUzy = z;
        this.f40198jtfZsNJMlC = (byte) (this.f40198jtfZsNJMlC | 1);
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzfxh
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final zzfxh mo36495RSAaYb(boolean z) {
        this.f40198jtfZsNJMlC = (byte) (this.f40198jtfZsNJMlC | 4);
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzfxh
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final zzfxh mo36496ixm(boolean z) {
        this.f40196ixm = true;
        this.f40198jtfZsNJMlC = (byte) (this.f40198jtfZsNJMlC | 2);
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzfxh
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public final zzfxi mo36497puWeUzyhK() {
        String str;
        if (this.f40198jtfZsNJMlC == 63 && (str = this.f40197zyhKqkFVOX) != null) {
            return new zzfxl(str, this.f40194EcrQTnpuWeUzy, this.f40196ixm, false, this.f40195RSAaYb, false, this.f40199oBRSAaY, null);
        }
        StringBuilder sb = new StringBuilder();
        if (this.f40197zyhKqkFVOX == null) {
            sb.append(" clientVersion");
        }
        if ((this.f40198jtfZsNJMlC & 1) == 0) {
            sb.append(" shouldGetAdvertisingId");
        }
        if ((this.f40198jtfZsNJMlC & 2) == 0) {
            sb.append(" isGooglePlayServicesAvailable");
        }
        if ((this.f40198jtfZsNJMlC & 4) == 0) {
            sb.append(" enableQuerySignalsTimeout");
        }
        if ((this.f40198jtfZsNJMlC & 8) == 0) {
            sb.append(" querySignalsTimeoutMs");
        }
        if ((this.f40198jtfZsNJMlC & 16) == 0) {
            sb.append(" enableQuerySignalsCache");
        }
        if ((this.f40198jtfZsNJMlC & 32) == 0) {
            sb.append(" querySignalsCacheTtlSeconds");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    @Override // com.google.android.gms.internal.ads.zzfxh
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final zzfxh mo36498zyhKqkFVOX(String str) {
        if (str == null) {
            throw new NullPointerException("Null clientVersion");
        }
        this.f40197zyhKqkFVOX = str;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzfxh
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public final zzfxh mo36499jtfZsNJMlC(boolean z) {
        this.f40198jtfZsNJMlC = (byte) (this.f40198jtfZsNJMlC | 16);
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzfxh
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public final zzfxh mo36500qkFVOXoBRSAaY(long j) {
        this.f40199oBRSAaY = 300L;
        this.f40198jtfZsNJMlC = (byte) (this.f40198jtfZsNJMlC | 32);
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzfxh
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public final zzfxh mo36501oBRSAaY(long j) {
        this.f40195RSAaYb = 100L;
        this.f40198jtfZsNJMlC = (byte) (this.f40198jtfZsNJMlC | 8);
        return this;
    }
}
