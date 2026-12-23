package androidx.media3.extractor;

import androidx.media3.common.util.Assertions;

/* JADX INFO: loaded from: classes.dex */
public final class TrueHdSampleRechunker {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public boolean f11892EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public long f11893RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public int f11894ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final byte[] f11895zyhKqkFVOX = new byte[10];

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public int f11896jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public int f11897qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public int f11898oBRSAaY;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public void m12195EcrQTnpuWeUzy() {
        this.f11892EcrQTnpuWeUzy = false;
        this.f11894ixm = 0;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public void m12196RSAaYb(ExtractorInput extractorInput) {
        if (this.f11892EcrQTnpuWeUzy) {
            return;
        }
        extractorInput.mo12092zyhKq(this.f11895zyhKqkFVOX, 0, 10);
        extractorInput.mo12082fZsNJMl();
        if (Ac3Util.m12018fZsNJMl(this.f11895zyhKqkFVOX) == 0) {
            return;
        }
        this.f11892EcrQTnpuWeUzy = true;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public void m12197ixm(TrackOutput trackOutput, long j, int i, int i2, int i3, TrackOutput.CryptoData cryptoData) {
        Assertions.m8062puWeUzyhK(this.f11897qkFVOXoBRSAaY <= i2 + i3, "TrueHD chunk samples must be contiguous in the sample queue.");
        if (this.f11892EcrQTnpuWeUzy) {
            int i4 = this.f11894ixm;
            int i5 = i4 + 1;
            this.f11894ixm = i5;
            if (i4 == 0) {
                this.f11893RSAaYb = j;
                this.f11898oBRSAaY = i;
                this.f11896jtfZsNJMlC = 0;
            }
            this.f11896jtfZsNJMlC += i2;
            this.f11897qkFVOXoBRSAaY = i3;
            if (i5 >= 16) {
                m12198zyhKqkFVOX(trackOutput, cryptoData);
            }
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public void m12198zyhKqkFVOX(TrackOutput trackOutput, TrackOutput.CryptoData cryptoData) {
        if (this.f11894ixm > 0) {
            trackOutput.mo9274jtfZsNJMlC(this.f11893RSAaYb, this.f11898oBRSAaY, this.f11896jtfZsNJMlC, this.f11897qkFVOXoBRSAaY, cryptoData);
            this.f11894ixm = 0;
        }
    }
}
