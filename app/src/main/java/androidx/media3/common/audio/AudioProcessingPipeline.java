package androidx.media3.common.audio;

import androidx.media3.common.util.Assertions;
import com.dev47apps.obsdroidcam.TnpuWeUzyhK;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class AudioProcessingPipeline {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public AudioProcessor.AudioFormat f7970RSAaYb;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final TnpuWeUzyhK f7972zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public boolean f7973jtfZsNJMlC;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public AudioProcessor.AudioFormat f7974oBRSAaY;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final List f7969EcrQTnpuWeUzy = new ArrayList();

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public ByteBuffer[] f7971ixm = new ByteBuffer[0];

    public AudioProcessingPipeline(TnpuWeUzyhK tnpuWeUzyhK) {
        this.f7972zyhKqkFVOX = tnpuWeUzyhK;
        AudioProcessor.AudioFormat audioFormat = AudioProcessor.AudioFormat.f7976oBRSAaY;
        this.f7970RSAaYb = audioFormat;
        this.f7974oBRSAaY = audioFormat;
        this.f7973jtfZsNJMlC = false;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AudioProcessingPipeline)) {
            return false;
        }
        AudioProcessingPipeline audioProcessingPipeline = (AudioProcessingPipeline) obj;
        if (this.f7972zyhKqkFVOX.size() != audioProcessingPipeline.f7972zyhKqkFVOX.size()) {
            return false;
        }
        for (int i = 0; i < this.f7972zyhKqkFVOX.size(); i++) {
            if (this.f7972zyhKqkFVOX.get(i) != audioProcessingPipeline.f7972zyhKqkFVOX.get(i)) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        return this.f7972zyhKqkFVOX.hashCode();
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public void m7945EcrQTnpuWeUzy() {
        this.f7969EcrQTnpuWeUzy.clear();
        this.f7970RSAaYb = this.f7974oBRSAaY;
        this.f7973jtfZsNJMlC = false;
        for (int i = 0; i < this.f7972zyhKqkFVOX.size(); i++) {
            AudioProcessor audioProcessor = (AudioProcessor) this.f7972zyhKqkFVOX.get(i);
            audioProcessor.flush();
            if (audioProcessor.mo7957ixm()) {
                this.f7969EcrQTnpuWeUzy.add(audioProcessor);
            }
        }
        this.f7971ixm = new ByteBuffer[this.f7969EcrQTnpuWeUzy.size()];
        for (int i2 = 0; i2 <= m7949ixm(); i2++) {
            this.f7971ixm[i2] = ((AudioProcessor) this.f7969EcrQTnpuWeUzy.get(i2)).mo7956RSAaYb();
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public ByteBuffer m7946RSAaYb() {
        if (!m7952jtfZsNJMlC()) {
            return AudioProcessor.f7975zyhKqkFVOX;
        }
        ByteBuffer byteBuffer = this.f7971ixm[m7949ixm()];
        if (byteBuffer.hasRemaining()) {
            return byteBuffer;
        }
        m7953qkFVOXoBRSAaY(AudioProcessor.f7975zyhKqkFVOX);
        return this.f7971ixm[m7949ixm()];
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public void m7947fZsNJMl() {
        for (int i = 0; i < this.f7972zyhKqkFVOX.size(); i++) {
            AudioProcessor audioProcessor = (AudioProcessor) this.f7972zyhKqkFVOX.get(i);
            audioProcessor.flush();
            audioProcessor.reset();
        }
        this.f7971ixm = new ByteBuffer[0];
        AudioProcessor.AudioFormat audioFormat = AudioProcessor.AudioFormat.f7976oBRSAaY;
        this.f7970RSAaYb = audioFormat;
        this.f7974oBRSAaY = audioFormat;
        this.f7973jtfZsNJMlC = false;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public void m7948lCixm(ByteBuffer byteBuffer) {
        if (!m7952jtfZsNJMlC() || this.f7973jtfZsNJMlC) {
            return;
        }
        m7953qkFVOXoBRSAaY(byteBuffer);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final int m7949ixm() {
        return this.f7971ixm.length - 1;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public void m7950puWeUzyhK() {
        if (!m7952jtfZsNJMlC() || this.f7973jtfZsNJMlC) {
            return;
        }
        this.f7973jtfZsNJMlC = true;
        ((AudioProcessor) this.f7969EcrQTnpuWeUzy.get(0)).mo7958jtfZsNJMlC();
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public AudioProcessor.AudioFormat m7951zyhKqkFVOX(AudioProcessor.AudioFormat audioFormat) throws AudioProcessor.UnhandledAudioFormatException {
        if (audioFormat.equals(AudioProcessor.AudioFormat.f7976oBRSAaY)) {
            throw new AudioProcessor.UnhandledAudioFormatException(audioFormat);
        }
        for (int i = 0; i < this.f7972zyhKqkFVOX.size(); i++) {
            AudioProcessor audioProcessor = (AudioProcessor) this.f7972zyhKqkFVOX.get(i);
            AudioProcessor.AudioFormat audioFormatMo7959qkFVOXoBRSAaY = audioProcessor.mo7959qkFVOXoBRSAaY(audioFormat);
            if (audioProcessor.mo7957ixm()) {
                Assertions.m8065qkFVOXoBRSAaY(!audioFormatMo7959qkFVOXoBRSAaY.equals(AudioProcessor.AudioFormat.f7976oBRSAaY));
                audioFormat = audioFormatMo7959qkFVOXoBRSAaY;
            }
        }
        this.f7974oBRSAaY = audioFormat;
        return audioFormat;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public boolean m7952jtfZsNJMlC() {
        return !this.f7969EcrQTnpuWeUzy.isEmpty();
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void m7953qkFVOXoBRSAaY(ByteBuffer byteBuffer) {
        boolean z;
        for (boolean z2 = true; z2; z2 = z) {
            z = false;
            for (int i = 0; i <= m7949ixm(); i++) {
                if (!this.f7971ixm[i].hasRemaining()) {
                    AudioProcessor audioProcessor = (AudioProcessor) this.f7969EcrQTnpuWeUzy.get(i);
                    if (!audioProcessor.mo7955EcrQTnpuWeUzy()) {
                        ByteBuffer byteBuffer2 = i > 0 ? this.f7971ixm[i - 1] : byteBuffer.hasRemaining() ? byteBuffer : AudioProcessor.f7975zyhKqkFVOX;
                        long jRemaining = byteBuffer2.remaining();
                        audioProcessor.mo7960oBRSAaY(byteBuffer2);
                        this.f7971ixm[i] = audioProcessor.mo7956RSAaYb();
                        z |= jRemaining - ((long) byteBuffer2.remaining()) > 0 || this.f7971ixm[i].hasRemaining();
                    } else if (!this.f7971ixm[i].hasRemaining() && i < m7949ixm()) {
                        ((AudioProcessor) this.f7969EcrQTnpuWeUzy.get(i + 1)).mo7958jtfZsNJMlC();
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public boolean m7954oBRSAaY() {
        return this.f7973jtfZsNJMlC && ((AudioProcessor) this.f7969EcrQTnpuWeUzy.get(m7949ixm())).mo7955EcrQTnpuWeUzy() && !this.f7971ixm[m7949ixm()].hasRemaining();
    }
}
