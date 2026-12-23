package androidx.media3.common.audio;

import androidx.media3.common.util.LongArray;
import androidx.media3.common.util.LongArrayQueue;
import androidx.media3.common.util.TimestampConsumer;
import androidx.media3.common.util.Util;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.util.Queue;

/* JADX INFO: loaded from: classes.dex */
public final class SpeedChangingAudioProcessor extends BaseAudioProcessor {

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final LongArrayQueue f8033DjtfZs;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final SpeedProvider f8034fZsNJMl;

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public long f8035EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final Object f8036lCixm;

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public boolean f8037lCixm;

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public float f8038DjtfZsNJMl;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public LongArray f8039RSAaYbLdHgwGP;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final Queue f8040qkFVOXoB;

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public long f8041ixm;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final SynchronizedSonicAudioProcessor f8042YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public LongArray f8043zyhKq;

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public long f8044OXoBRSAaYbL;

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public long f8045zyhKqkFVOX;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public static double m8009zyhKq(long j, long j2) {
        return j / j2;
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor, androidx.media3.common.audio.AudioProcessor
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public boolean mo7955EcrQTnpuWeUzy() {
        return super.mo7955EcrQTnpuWeUzy() && this.f8042YbLdHgwGPDjtfZsN.mo7955EcrQTnpuWeUzy();
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor, androidx.media3.common.audio.AudioProcessor
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public ByteBuffer mo7956RSAaYb() {
        ByteBuffer byteBufferMo7956RSAaYb = m8010EcrQTnpuWeU() ? this.f8042YbLdHgwGPDjtfZsN.mo7956RSAaYb() : super.mo7956RSAaYb();
        m8017zyhKqkFVOX();
        return byteBufferMo7956RSAaYb;
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
    public void mo7967fZsNJMl() {
        if (this.f8037lCixm) {
            return;
        }
        this.f8042YbLdHgwGPDjtfZsN.mo7958jtfZsNJMlC();
        this.f8037lCixm = true;
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final boolean m8010EcrQTnpuWeU() {
        boolean z;
        synchronized (this.f8036lCixm) {
            z = this.f8038DjtfZsNJMl != 1.0f;
        }
        return z;
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public void mo7968lCixm() {
        m8016OXoBRSAaYbL();
        this.f8042YbLdHgwGPDjtfZsN.flush();
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public final void m8011lCixm(long j) {
        LongArray longArray = this.f8039RSAaYbLdHgwGP;
        long jM8175EcrQTnpuWeUzy = longArray.m8175EcrQTnpuWeUzy(longArray.m8176ixm() - 1);
        LongArray longArray2 = this.f8043zyhKq;
        long jM8175EcrQTnpuWeUzy2 = j - longArray2.m8175EcrQTnpuWeUzy(longArray2.m8176ixm() - 1);
        this.f8043zyhKq.m8177zyhKqkFVOX(j);
        this.f8039RSAaYbLdHgwGP.m8177zyhKqkFVOX(jM8175EcrQTnpuWeUzy + m8013RSAaYbLdHgwGP(jM8175EcrQTnpuWeUzy2));
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final void m8012DjtfZsNJMl() {
        synchronized (this.f8036lCixm) {
            try {
                if (m8010EcrQTnpuWeU()) {
                    long jM8022puWeUzyhK = this.f8042YbLdHgwGPDjtfZsN.m8022puWeUzyhK();
                    AudioProcessor.AudioFormat audioFormat = this.f7982EcrQTnpuWeUzy;
                    long jM8361XoBRSAaYbLdH = Util.m8361XoBRSAaYbLdH(jM8022puWeUzyhK, 1000000L, ((long) audioFormat.f7978RSAaYb) * ((long) audioFormat.f7980zyhKqkFVOX));
                    LongArray longArray = this.f8043zyhKq;
                    this.f8035EcrQTnpuWeU = longArray.m8175EcrQTnpuWeUzy(longArray.m8176ixm() - 1) + jM8361XoBRSAaYbLdH;
                } else {
                    long j = this.f8041ixm;
                    AudioProcessor.AudioFormat audioFormat2 = this.f7982EcrQTnpuWeUzy;
                    this.f8035EcrQTnpuWeU = Util.m8361XoBRSAaYbLdH(j, 1000000L, ((long) audioFormat2.f7978RSAaYb) * ((long) audioFormat2.f7980zyhKqkFVOX));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final long m8013RSAaYbLdHgwGP(long j) {
        return m8010EcrQTnpuWeU() ? this.f8042YbLdHgwGPDjtfZsN.m8023zyhKqkFVOX(j) : j;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final long m8014qkFVOXoB(long j) {
        long jRound;
        int iM8176ixm = this.f8043zyhKq.m8176ixm() - 1;
        while (iM8176ixm > 0 && this.f8043zyhKq.m8175EcrQTnpuWeUzy(iM8176ixm) > j) {
            iM8176ixm--;
        }
        if (iM8176ixm == this.f8043zyhKq.m8176ixm() - 1) {
            if (this.f8045zyhKqkFVOX < this.f8043zyhKq.m8175EcrQTnpuWeUzy(iM8176ixm)) {
                this.f8045zyhKqkFVOX = this.f8043zyhKq.m8175EcrQTnpuWeUzy(iM8176ixm);
                this.f8044OXoBRSAaYbL = this.f8039RSAaYbLdHgwGP.m8175EcrQTnpuWeUzy(iM8176ixm);
            }
            jRound = m8013RSAaYbLdHgwGP(j - this.f8045zyhKqkFVOX);
        } else {
            int i = iM8176ixm + 1;
            jRound = Math.round((j - this.f8045zyhKqkFVOX) * m8009zyhKq(this.f8039RSAaYbLdHgwGP.m8175EcrQTnpuWeUzy(i) - this.f8039RSAaYbLdHgwGP.m8175EcrQTnpuWeUzy(iM8176ixm), this.f8043zyhKq.m8175EcrQTnpuWeUzy(i) - this.f8043zyhKq.m8175EcrQTnpuWeUzy(iM8176ixm)));
        }
        this.f8045zyhKqkFVOX = j;
        long j2 = this.f8044OXoBRSAaYbL + jRound;
        this.f8044OXoBRSAaYbL = j2;
        return j2;
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final void m8015ixm(float f, long j) {
        synchronized (this.f8036lCixm) {
            try {
                if (f != this.f8038DjtfZsNJMl) {
                    m8011lCixm(j);
                    this.f8038DjtfZsNJMl = f;
                    if (m8010EcrQTnpuWeU()) {
                        this.f8042YbLdHgwGPDjtfZsN.m8020fZsNJMl(f);
                        this.f8042YbLdHgwGPDjtfZsN.m8021lCixm(f);
                    }
                    this.f8042YbLdHgwGPDjtfZsN.flush();
                    this.f8037lCixm = false;
                    super.mo7956RSAaYb();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public AudioProcessor.AudioFormat mo7969puWeUzyhK(AudioProcessor.AudioFormat audioFormat) {
        return this.f8042YbLdHgwGPDjtfZsN.mo7959qkFVOXoBRSAaY(audioFormat);
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public void mo7971YbLdHgwGPDjtfZsN() {
        m8016OXoBRSAaYbL();
        this.f8042YbLdHgwGPDjtfZsN.reset();
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final void m8016OXoBRSAaYbL() {
        synchronized (this.f8036lCixm) {
            this.f8043zyhKq = new LongArray();
            this.f8039RSAaYbLdHgwGP = new LongArray();
            this.f8043zyhKq.m8177zyhKqkFVOX(0L);
            this.f8039RSAaYbLdHgwGP.m8177zyhKqkFVOX(0L);
            this.f8035EcrQTnpuWeU = 0L;
            this.f8045zyhKqkFVOX = 0L;
            this.f8044OXoBRSAaYbL = 0L;
            this.f8038DjtfZsNJMl = 1.0f;
        }
        this.f8041ixm = 0L;
        this.f8037lCixm = false;
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final void m8017zyhKqkFVOX() {
        synchronized (this.f8036lCixm) {
            while (!this.f8040qkFVOXoB.isEmpty() && (this.f8033DjtfZs.m8178EcrQTnpuWeUzy() <= this.f8035EcrQTnpuWeU || mo7955EcrQTnpuWeUzy())) {
                try {
                    ((TimestampConsumer) this.f8040qkFVOXoB.remove()).m8310zyhKqkFVOX(m8014qkFVOXoB(this.f8033DjtfZs.m8179RSAaYb()));
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public void mo7960oBRSAaY(ByteBuffer byteBuffer) {
        int iM8370RSAaYbLdHgwGPDjt;
        long j = this.f8041ixm;
        AudioProcessor.AudioFormat audioFormat = this.f7982EcrQTnpuWeUzy;
        long jM8361XoBRSAaYbLdH = Util.m8361XoBRSAaYbLdH(j, 1000000L, ((long) audioFormat.f7980zyhKqkFVOX) * ((long) audioFormat.f7978RSAaYb));
        m8015ixm(this.f8034fZsNJMl.m8019zyhKqkFVOX(jM8361XoBRSAaYbLdH), jM8361XoBRSAaYbLdH);
        int iLimit = byteBuffer.limit();
        long jM8018EcrQTnpuWeUzy = this.f8034fZsNJMl.m8018EcrQTnpuWeUzy(jM8361XoBRSAaYbLdH);
        if (jM8018EcrQTnpuWeUzy != -9223372036854775807L) {
            long j2 = jM8018EcrQTnpuWeUzy - jM8361XoBRSAaYbLdH;
            AudioProcessor.AudioFormat audioFormat2 = this.f7982EcrQTnpuWeUzy;
            iM8370RSAaYbLdHgwGPDjt = (int) Util.m8370RSAaYbLdHgwGPDjt(j2, ((long) audioFormat2.f7980zyhKqkFVOX) * ((long) audioFormat2.f7978RSAaYb), 1000000L, RoundingMode.CEILING);
            int i = this.f7982EcrQTnpuWeUzy.f7978RSAaYb;
            int i2 = i - (iM8370RSAaYbLdHgwGPDjt % i);
            if (i2 != i) {
                iM8370RSAaYbLdHgwGPDjt += i2;
            }
            byteBuffer.limit(Math.min(iLimit, byteBuffer.position() + iM8370RSAaYbLdHgwGPDjt));
        } else {
            iM8370RSAaYbLdHgwGPDjt = -1;
        }
        long jPosition = byteBuffer.position();
        if (m8010EcrQTnpuWeU()) {
            this.f8042YbLdHgwGPDjtfZsN.mo7960oBRSAaY(byteBuffer);
            if (iM8370RSAaYbLdHgwGPDjt != -1 && ((long) byteBuffer.position()) - jPosition == iM8370RSAaYbLdHgwGPDjt) {
                this.f8042YbLdHgwGPDjtfZsN.mo7958jtfZsNJMlC();
                this.f8037lCixm = true;
            }
        } else {
            ByteBuffer byteBufferM7966DjtfZs = m7966DjtfZs(byteBuffer.remaining());
            if (byteBuffer.hasRemaining()) {
                byteBufferM7966DjtfZs.put(byteBuffer);
            }
            byteBufferM7966DjtfZs.flip();
        }
        this.f8041ixm += ((long) byteBuffer.position()) - jPosition;
        m8012DjtfZsNJMl();
        byteBuffer.limit(iLimit);
    }
}
