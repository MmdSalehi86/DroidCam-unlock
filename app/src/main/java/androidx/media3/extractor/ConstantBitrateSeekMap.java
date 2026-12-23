package androidx.media3.extractor;

/* JADX INFO: loaded from: classes.dex */
public class ConstantBitrateSeekMap implements SeekMap {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final long f11759EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final long f11760RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final int f11761ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final long f11762zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final long f11763jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final boolean f11764qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final int f11765oBRSAaY;

    public ConstantBitrateSeekMap(long j, long j2, int i, int i2, boolean z) {
        this.f11762zyhKqkFVOX = j;
        this.f11759EcrQTnpuWeUzy = j2;
        this.f11761ixm = i2 == -1 ? 1 : i2;
        this.f11765oBRSAaY = i;
        this.f11764qkFVOXoBRSAaY = z;
        if (j == -1) {
            this.f11760RSAaYb = -1L;
            this.f11763jtfZsNJMlC = -9223372036854775807L;
        } else {
            this.f11760RSAaYb = j - j2;
            this.f11763jtfZsNJMlC = m12078ixm(j, j2, i);
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static long m12078ixm(long j, long j2, int i) {
        return (Math.max(0L, j - j2) * 8000000) / ((long) i);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public long m12079EcrQTnpuWeUzy(long j) {
        return m12078ixm(j, this.f11759EcrQTnpuWeUzy, this.f11765oBRSAaY);
    }

    @Override // androidx.media3.extractor.SeekMap
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public long mo11026qkFVOXoB() {
        return this.f11763jtfZsNJMlC;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final long m12080zyhKqkFVOX(long j) {
        long j2 = (j * ((long) this.f11765oBRSAaY)) / 8000000;
        int i = this.f11761ixm;
        long jMin = (j2 / ((long) i)) * ((long) i);
        long j3 = this.f11760RSAaYb;
        if (j3 != -1) {
            jMin = Math.min(jMin, j3 - ((long) i));
        }
        return this.f11759EcrQTnpuWeUzy + Math.max(jMin, 0L);
    }

    @Override // androidx.media3.extractor.SeekMap
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public SeekMap.SeekPoints mo11321YbLdHgwGPDjtfZsN(long j) {
        if (this.f11760RSAaYb == -1 && !this.f11764qkFVOXoBRSAaY) {
            return new SeekMap.SeekPoints(new SeekPoint(0L, this.f11759EcrQTnpuWeUzy));
        }
        long jM12080zyhKqkFVOX = m12080zyhKqkFVOX(j);
        long jM12079EcrQTnpuWeUzy = m12079EcrQTnpuWeUzy(jM12080zyhKqkFVOX);
        SeekPoint seekPoint = new SeekPoint(jM12079EcrQTnpuWeUzy, jM12080zyhKqkFVOX);
        if (this.f11760RSAaYb != -1 && jM12079EcrQTnpuWeUzy < j) {
            int i = this.f11761ixm;
            if (((long) i) + jM12080zyhKqkFVOX < this.f11762zyhKqkFVOX) {
                long j2 = jM12080zyhKqkFVOX + ((long) i);
                return new SeekMap.SeekPoints(seekPoint, new SeekPoint(m12079EcrQTnpuWeUzy(j2), j2));
            }
        }
        return new SeekMap.SeekPoints(seekPoint);
    }

    @Override // androidx.media3.extractor.SeekMap
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public boolean mo11322oBRSAaY() {
        return this.f11760RSAaYb != -1 || this.f11764qkFVOXoBRSAaY;
    }
}
