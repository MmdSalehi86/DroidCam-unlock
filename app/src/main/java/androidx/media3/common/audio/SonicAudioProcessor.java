package androidx.media3.common.audio;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import com.applovin.shadow.okhttp3.internal.ws.RealWebSocket;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;

/* JADX INFO: loaded from: classes.dex */
public class SonicAudioProcessor implements AudioProcessor {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public int f8018EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public ShortBuffer f8019DjtfZs;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public Sonic f8021fZsNJMl;

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public boolean f8022EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public boolean f8023lCixm;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public long f8024RSAaYbLdHgwGP;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public ByteBuffer f8025qkFVOXoB;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public AudioProcessor.AudioFormat f8027puWeUzyhK;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public ByteBuffer f8028YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public long f8029zyhKq;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public AudioProcessor.AudioFormat f8030jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public AudioProcessor.AudioFormat f8031qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public AudioProcessor.AudioFormat f8032oBRSAaY;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public float f8026ixm = 1.0f;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public float f8020RSAaYb = 1.0f;

    public SonicAudioProcessor() {
        AudioProcessor.AudioFormat audioFormat = AudioProcessor.AudioFormat.f7976oBRSAaY;
        this.f8032oBRSAaY = audioFormat;
        this.f8030jtfZsNJMlC = audioFormat;
        this.f8031qkFVOXoBRSAaY = audioFormat;
        this.f8027puWeUzyhK = audioFormat;
        ByteBuffer byteBuffer = AudioProcessor.f7975zyhKqkFVOX;
        this.f8028YbLdHgwGPDjtfZsN = byteBuffer;
        this.f8019DjtfZs = byteBuffer.asShortBuffer();
        this.f8025qkFVOXoB = byteBuffer;
        this.f8018EcrQTnpuWeUzy = -1;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final void flush() {
        if (mo7957ixm()) {
            AudioProcessor.AudioFormat audioFormat = this.f8032oBRSAaY;
            this.f8031qkFVOXoBRSAaY = audioFormat;
            AudioProcessor.AudioFormat audioFormat2 = this.f8030jtfZsNJMlC;
            this.f8027puWeUzyhK = audioFormat2;
            if (this.f8023lCixm) {
                this.f8021fZsNJMl = new Sonic(audioFormat.f7980zyhKqkFVOX, audioFormat.f7977EcrQTnpuWeUzy, this.f8026ixm, this.f8020RSAaYb, audioFormat2.f7980zyhKqkFVOX);
            } else {
                Sonic sonic = this.f8021fZsNJMl;
                if (sonic != null) {
                    sonic.m7986lCixm();
                }
            }
        }
        this.f8025qkFVOXoB = AudioProcessor.f7975zyhKqkFVOX;
        this.f8029zyhKq = 0L;
        this.f8024RSAaYbLdHgwGP = 0L;
        this.f8022EcrQTnpuWeU = false;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final void reset() {
        this.f8026ixm = 1.0f;
        this.f8020RSAaYb = 1.0f;
        AudioProcessor.AudioFormat audioFormat = AudioProcessor.AudioFormat.f7976oBRSAaY;
        this.f8032oBRSAaY = audioFormat;
        this.f8030jtfZsNJMlC = audioFormat;
        this.f8031qkFVOXoBRSAaY = audioFormat;
        this.f8027puWeUzyhK = audioFormat;
        ByteBuffer byteBuffer = AudioProcessor.f7975zyhKqkFVOX;
        this.f8028YbLdHgwGPDjtfZsN = byteBuffer;
        this.f8019DjtfZs = byteBuffer.asShortBuffer();
        this.f8025qkFVOXoB = byteBuffer;
        this.f8018EcrQTnpuWeUzy = -1;
        this.f8023lCixm = false;
        this.f8021fZsNJMl = null;
        this.f8029zyhKq = 0L;
        this.f8024RSAaYbLdHgwGP = 0L;
        this.f8022EcrQTnpuWeU = false;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final boolean mo7955EcrQTnpuWeUzy() {
        if (!this.f8022EcrQTnpuWeU) {
            return false;
        }
        Sonic sonic = this.f8021fZsNJMl;
        return sonic == null || sonic.m7996YbLdHgwGPDjtfZsN() == 0;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final ByteBuffer mo7956RSAaYb() {
        int iM7996YbLdHgwGPDjtfZsN;
        Sonic sonic = this.f8021fZsNJMl;
        if (sonic != null && (iM7996YbLdHgwGPDjtfZsN = sonic.m7996YbLdHgwGPDjtfZsN()) > 0) {
            if (this.f8028YbLdHgwGPDjtfZsN.capacity() < iM7996YbLdHgwGPDjtfZsN) {
                ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(iM7996YbLdHgwGPDjtfZsN).order(ByteOrder.nativeOrder());
                this.f8028YbLdHgwGPDjtfZsN = byteBufferOrder;
                this.f8019DjtfZs = byteBufferOrder.asShortBuffer();
            } else {
                this.f8028YbLdHgwGPDjtfZsN.clear();
                this.f8019DjtfZs.clear();
            }
            sonic.m7985fZsNJMl(this.f8019DjtfZs);
            this.f8024RSAaYbLdHgwGP += (long) iM7996YbLdHgwGPDjtfZsN;
            this.f8028YbLdHgwGPDjtfZsN.limit(iM7996YbLdHgwGPDjtfZsN);
            this.f8025qkFVOXoB = this.f8028YbLdHgwGPDjtfZsN;
        }
        ByteBuffer byteBuffer = this.f8025qkFVOXoB;
        this.f8025qkFVOXoB = AudioProcessor.f7975zyhKqkFVOX;
        return byteBuffer;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final void m8004fZsNJMl(float f) {
        if (this.f8020RSAaYb != f) {
            this.f8020RSAaYb = f;
            this.f8023lCixm = true;
        }
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final long m8005lCixm() {
        return this.f8029zyhKq - ((long) ((Sonic) Assertions.m8066oBRSAaY(this.f8021fZsNJMl)).m7983DjtfZs());
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final boolean mo7957ixm() {
        if (this.f8030jtfZsNJMlC.f7980zyhKqkFVOX != -1) {
            return Math.abs(this.f8026ixm - 1.0f) >= 1.0E-4f || Math.abs(this.f8020RSAaYb - 1.0f) >= 1.0E-4f || this.f8030jtfZsNJMlC.f7980zyhKqkFVOX != this.f8032oBRSAaY.f7980zyhKqkFVOX;
        }
        return false;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final long m8006puWeUzyhK(long j) {
        if (this.f8024RSAaYbLdHgwGP < RealWebSocket.DEFAULT_MINIMUM_DEFLATE_SIZE) {
            return (long) (j / ((double) this.f8026ixm));
        }
        long jM7983DjtfZs = this.f8029zyhKq - ((long) ((Sonic) Assertions.m8066oBRSAaY(this.f8021fZsNJMl)).m7983DjtfZs());
        int i = this.f8027puWeUzyhK.f7980zyhKqkFVOX;
        int i2 = this.f8031qkFVOXoBRSAaY.f7980zyhKqkFVOX;
        return i == i2 ? Util.m8361XoBRSAaYbLdH(j, this.f8024RSAaYbLdHgwGP, jM7983DjtfZs) : Util.m8361XoBRSAaYbLdH(j, this.f8024RSAaYbLdHgwGP * ((long) i2), jM7983DjtfZs * ((long) i));
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final long m8007zyhKqkFVOX(long j) {
        if (this.f8024RSAaYbLdHgwGP < RealWebSocket.DEFAULT_MINIMUM_DEFLATE_SIZE) {
            return (long) (((double) this.f8026ixm) * j);
        }
        long jM7983DjtfZs = this.f8029zyhKq - ((long) ((Sonic) Assertions.m8066oBRSAaY(this.f8021fZsNJMl)).m7983DjtfZs());
        int i = this.f8027puWeUzyhK.f7980zyhKqkFVOX;
        int i2 = this.f8031qkFVOXoBRSAaY.f7980zyhKqkFVOX;
        return i == i2 ? Util.m8361XoBRSAaYbLdH(j, jM7983DjtfZs, this.f8024RSAaYbLdHgwGP) : Util.m8361XoBRSAaYbLdH(j, jM7983DjtfZs * ((long) i), this.f8024RSAaYbLdHgwGP * ((long) i2));
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final void m8008YbLdHgwGPDjtfZsN(float f) {
        if (this.f8026ixm != f) {
            this.f8026ixm = f;
            this.f8023lCixm = true;
        }
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public final void mo7958jtfZsNJMlC() {
        Sonic sonic = this.f8021fZsNJMl;
        if (sonic != null) {
            sonic.m7989DjtfZsNJMl();
        }
        this.f8022EcrQTnpuWeU = true;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public final AudioProcessor.AudioFormat mo7959qkFVOXoBRSAaY(AudioProcessor.AudioFormat audioFormat) throws AudioProcessor.UnhandledAudioFormatException {
        if (audioFormat.f7979ixm != 2) {
            throw new AudioProcessor.UnhandledAudioFormatException(audioFormat);
        }
        int i = this.f8018EcrQTnpuWeUzy;
        if (i == -1) {
            i = audioFormat.f7980zyhKqkFVOX;
        }
        this.f8032oBRSAaY = audioFormat;
        AudioProcessor.AudioFormat audioFormat2 = new AudioProcessor.AudioFormat(i, audioFormat.f7977EcrQTnpuWeUzy, 2);
        this.f8030jtfZsNJMlC = audioFormat2;
        this.f8023lCixm = true;
        return audioFormat2;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public final void mo7960oBRSAaY(ByteBuffer byteBuffer) {
        if (byteBuffer.hasRemaining()) {
            Sonic sonic = (Sonic) Assertions.m8066oBRSAaY(this.f8021fZsNJMl);
            ShortBuffer shortBufferAsShortBuffer = byteBuffer.asShortBuffer();
            int iRemaining = byteBuffer.remaining();
            this.f8029zyhKq += (long) iRemaining;
            sonic.m7992ixm(shortBufferAsShortBuffer);
            byteBuffer.position(byteBuffer.position() + iRemaining);
        }
    }
}
