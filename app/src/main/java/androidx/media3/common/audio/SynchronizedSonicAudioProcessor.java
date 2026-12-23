package androidx.media3.common.audio;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
class SynchronizedSonicAudioProcessor implements AudioProcessor {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Object f8046EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final SonicAudioProcessor f8047ixm;

    @Override // androidx.media3.common.audio.AudioProcessor
    public final void flush() {
        synchronized (this.f8046EcrQTnpuWeUzy) {
            this.f8047ixm.flush();
        }
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final void reset() {
        synchronized (this.f8046EcrQTnpuWeUzy) {
            this.f8047ixm.reset();
        }
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final boolean mo7955EcrQTnpuWeUzy() {
        boolean zMo7955EcrQTnpuWeUzy;
        synchronized (this.f8046EcrQTnpuWeUzy) {
            zMo7955EcrQTnpuWeUzy = this.f8047ixm.mo7955EcrQTnpuWeUzy();
        }
        return zMo7955EcrQTnpuWeUzy;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final ByteBuffer mo7956RSAaYb() {
        ByteBuffer byteBufferMo7956RSAaYb;
        synchronized (this.f8046EcrQTnpuWeUzy) {
            byteBufferMo7956RSAaYb = this.f8047ixm.mo7956RSAaYb();
        }
        return byteBufferMo7956RSAaYb;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final void m8020fZsNJMl(float f) {
        synchronized (this.f8046EcrQTnpuWeUzy) {
            this.f8047ixm.m8008YbLdHgwGPDjtfZsN(f);
        }
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final void m8021lCixm(float f) {
        synchronized (this.f8046EcrQTnpuWeUzy) {
            this.f8047ixm.m8004fZsNJMl(f);
        }
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final boolean mo7957ixm() {
        boolean zMo7957ixm;
        synchronized (this.f8046EcrQTnpuWeUzy) {
            zMo7957ixm = this.f8047ixm.mo7957ixm();
        }
        return zMo7957ixm;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final long m8022puWeUzyhK() {
        long jM8005lCixm;
        synchronized (this.f8046EcrQTnpuWeUzy) {
            jM8005lCixm = this.f8047ixm.m8005lCixm();
        }
        return jM8005lCixm;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final long m8023zyhKqkFVOX(long j) {
        long jM8006puWeUzyhK;
        synchronized (this.f8046EcrQTnpuWeUzy) {
            jM8006puWeUzyhK = this.f8047ixm.m8006puWeUzyhK(j);
        }
        return jM8006puWeUzyhK;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public final void mo7958jtfZsNJMlC() {
        synchronized (this.f8046EcrQTnpuWeUzy) {
            this.f8047ixm.mo7958jtfZsNJMlC();
        }
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public final AudioProcessor.AudioFormat mo7959qkFVOXoBRSAaY(AudioProcessor.AudioFormat audioFormat) {
        AudioProcessor.AudioFormat audioFormatMo7959qkFVOXoBRSAaY;
        synchronized (this.f8046EcrQTnpuWeUzy) {
            audioFormatMo7959qkFVOXoBRSAaY = this.f8047ixm.mo7959qkFVOXoBRSAaY(audioFormat);
        }
        return audioFormatMo7959qkFVOXoBRSAaY;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public final void mo7960oBRSAaY(ByteBuffer byteBuffer) {
        synchronized (this.f8046EcrQTnpuWeUzy) {
            this.f8047ixm.mo7960oBRSAaY(byteBuffer);
        }
    }
}
