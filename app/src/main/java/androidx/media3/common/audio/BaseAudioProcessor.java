package androidx.media3.common.audio;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes.dex */
public abstract class BaseAudioProcessor implements AudioProcessor {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public AudioProcessor.AudioFormat f7982EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public AudioProcessor.AudioFormat f7983RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public AudioProcessor.AudioFormat f7984ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public boolean f7985puWeUzyhK;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public ByteBuffer f7986jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public ByteBuffer f7987qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public AudioProcessor.AudioFormat f7988oBRSAaY;

    public BaseAudioProcessor() {
        ByteBuffer byteBuffer = AudioProcessor.f7975zyhKqkFVOX;
        this.f7986jtfZsNJMlC = byteBuffer;
        this.f7987qkFVOXoBRSAaY = byteBuffer;
        AudioProcessor.AudioFormat audioFormat = AudioProcessor.AudioFormat.f7976oBRSAaY;
        this.f7983RSAaYb = audioFormat;
        this.f7988oBRSAaY = audioFormat;
        this.f7982EcrQTnpuWeUzy = audioFormat;
        this.f7984ixm = audioFormat;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final void flush() {
        this.f7987qkFVOXoBRSAaY = AudioProcessor.f7975zyhKqkFVOX;
        this.f7985puWeUzyhK = false;
        this.f7982EcrQTnpuWeUzy = this.f7983RSAaYb;
        this.f7984ixm = this.f7988oBRSAaY;
        mo7968lCixm();
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final void reset() {
        flush();
        this.f7986jtfZsNJMlC = AudioProcessor.f7975zyhKqkFVOX;
        AudioProcessor.AudioFormat audioFormat = AudioProcessor.AudioFormat.f7976oBRSAaY;
        this.f7983RSAaYb = audioFormat;
        this.f7988oBRSAaY = audioFormat;
        this.f7982EcrQTnpuWeUzy = audioFormat;
        this.f7984ixm = audioFormat;
        mo7971YbLdHgwGPDjtfZsN();
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public boolean mo7955EcrQTnpuWeUzy() {
        return this.f7985puWeUzyhK && this.f7987qkFVOXoBRSAaY == AudioProcessor.f7975zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final ByteBuffer m7966DjtfZs(int i) {
        if (this.f7986jtfZsNJMlC.capacity() < i) {
            this.f7986jtfZsNJMlC = ByteBuffer.allocateDirect(i).order(ByteOrder.nativeOrder());
        } else {
            this.f7986jtfZsNJMlC.clear();
        }
        ByteBuffer byteBuffer = this.f7986jtfZsNJMlC;
        this.f7987qkFVOXoBRSAaY = byteBuffer;
        return byteBuffer;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public ByteBuffer mo7956RSAaYb() {
        ByteBuffer byteBuffer = this.f7987qkFVOXoBRSAaY;
        this.f7987qkFVOXoBRSAaY = AudioProcessor.f7975zyhKqkFVOX;
        return byteBuffer;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public void mo7967fZsNJMl() {
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public void mo7968lCixm() {
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public boolean mo7957ixm() {
        return this.f7988oBRSAaY != AudioProcessor.AudioFormat.f7976oBRSAaY;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public AudioProcessor.AudioFormat mo7969puWeUzyhK(AudioProcessor.AudioFormat audioFormat) {
        return AudioProcessor.AudioFormat.f7976oBRSAaY;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final boolean m7970zyhKqkFVOX() {
        return this.f7987qkFVOXoBRSAaY.hasRemaining();
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public void mo7971YbLdHgwGPDjtfZsN() {
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public final void mo7958jtfZsNJMlC() {
        this.f7985puWeUzyhK = true;
        mo7967fZsNJMl();
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public final AudioProcessor.AudioFormat mo7959qkFVOXoBRSAaY(AudioProcessor.AudioFormat audioFormat) {
        this.f7983RSAaYb = audioFormat;
        this.f7988oBRSAaY = mo7969puWeUzyhK(audioFormat);
        return mo7957ixm() ? this.f7988oBRSAaY : AudioProcessor.AudioFormat.f7976oBRSAaY;
    }
}
