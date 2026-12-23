package androidx.media3.exoplayer.audio;

import androidx.media3.common.audio.AudioProcessor;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import com.inmobi.media.core.config.models.AdConfig;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class SilenceSkippingAudioProcessor extends androidx.media3.common.audio.BaseAudioProcessor {

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final long f9666DjtfZs;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final short f9667fZsNJMl;

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public int f9668EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final float f9669lCixm;

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public int f9670lCixm;

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public byte[] f9671DjtfZsNJMl;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public boolean f9672RSAaYbLdHgwGP;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final long f9673qkFVOXoB;

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public int f9674ixm;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final int f9675YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public int f9676zyhKq;

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public byte[] f9677xm;

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public int f9678OXoBRSAaYbL;

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public long f9679zyhKqkFVOX;

    public SilenceSkippingAudioProcessor() {
        this(100000L, 0.2f, 2000000L, 10, (short) 1024);
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public static int m10071lCixm(byte b, byte b2) {
        return (b << 8) | (b2 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public static void m10072LdHgwGPDjtfZsNJM(byte[] bArr, int i, int i2) {
        if (i2 >= 32767) {
            bArr[i] = -1;
            bArr[i + 1] = 127;
        } else if (i2 <= -32768) {
            bArr[i] = 0;
            bArr[i + 1] = -128;
        } else {
            bArr[i] = (byte) (i2 & 255);
            bArr[i + 1] = (byte) (i2 >> 8);
        }
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
    public void mo7967fZsNJMl() {
        if (this.f9670lCixm > 0) {
            m10083EcrQTnpuWeUz(true);
            this.f9678OXoBRSAaYbL = 0;
        }
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final int m10073EcrQTnpuWeU(int i, int i2) {
        return (((this.f9675YbLdHgwGPDjtfZsN - 100) * ((i * 1000) / i2)) / 1000) + 100;
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public void mo7968lCixm() {
        if (mo7957ixm()) {
            this.f9676zyhKq = this.f7982EcrQTnpuWeUzy.f7977EcrQTnpuWeUzy * 2;
            int iM10084zyhKq = m10084zyhKq(m10087OXoBRSAaYbL(this.f9666DjtfZs) / 2) * 2;
            if (this.f9671DjtfZsNJMl.length != iM10084zyhKq) {
                this.f9671DjtfZsNJMl = new byte[iM10084zyhKq];
                this.f9677xm = new byte[iM10084zyhKq];
            }
        }
        this.f9668EcrQTnpuWeU = 0;
        this.f9679zyhKqkFVOX = 0L;
        this.f9678OXoBRSAaYbL = 0;
        this.f9674ixm = 0;
        this.f9670lCixm = 0;
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final void m10074VOXoBRSAa(int i, int i2) {
        if (i == 0) {
            return;
        }
        Assertions.m8063zyhKqkFVOX(this.f9670lCixm >= i);
        if (i2 == 2) {
            int i3 = this.f9674ixm;
            int i4 = this.f9670lCixm;
            int i5 = i3 + i4;
            byte[] bArr = this.f9671DjtfZsNJMl;
            if (i5 <= bArr.length) {
                System.arraycopy(bArr, (i3 + i4) - i, this.f9677xm, 0, i);
            } else {
                int length = i4 - (bArr.length - i3);
                if (length >= i) {
                    System.arraycopy(bArr, length - i, this.f9677xm, 0, i);
                } else {
                    int i6 = i - length;
                    System.arraycopy(bArr, bArr.length - i6, this.f9677xm, 0, i6);
                    System.arraycopy(this.f9671DjtfZsNJMl, 0, this.f9677xm, i6, length);
                }
            }
        } else {
            int i7 = this.f9674ixm;
            int i8 = i7 + i;
            byte[] bArr2 = this.f9671DjtfZsNJMl;
            if (i8 <= bArr2.length) {
                System.arraycopy(bArr2, i7, this.f9677xm, 0, i);
            } else {
                int length2 = bArr2.length - i7;
                System.arraycopy(bArr2, i7, this.f9677xm, 0, length2);
                System.arraycopy(this.f9671DjtfZsNJMl, 0, this.f9677xm, length2, i - length2);
            }
        }
        Assertions.m8057EcrQTnpuWeUzy(i % this.f9676zyhKq == 0, "sizeToOutput is not aligned to frame size: " + i);
        Assertions.m8065qkFVOXoBRSAaY(this.f9674ixm < this.f9671DjtfZsNJMl.length);
        m10090hKqkFVOX(this.f9677xm, i, i2);
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final void m10075RSAaY(ByteBuffer byteBuffer) {
        int iLimit = byteBuffer.limit();
        byteBuffer.limit(Math.min(iLimit, byteBuffer.position() + this.f9671DjtfZsNJMl.length));
        int iM10079DjtfZsNJMl = m10079DjtfZsNJMl(byteBuffer);
        if (iM10079DjtfZsNJMl == byteBuffer.position()) {
            this.f9668EcrQTnpuWeU = 1;
        } else {
            byteBuffer.limit(Math.min(iM10079DjtfZsNJMl, byteBuffer.capacity()));
            m10085AaYbLdHgwGPDjtfZ(byteBuffer);
        }
        byteBuffer.limit(iLimit);
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final void m10076zyhKqkFVO(ByteBuffer byteBuffer) {
        int length;
        int i;
        Assertions.m8065qkFVOXoBRSAaY(this.f9674ixm < this.f9671DjtfZsNJMl.length);
        int iLimit = byteBuffer.limit();
        int iM10082ixm = m10082ixm(byteBuffer);
        int iPosition = iM10082ixm - byteBuffer.position();
        int i2 = this.f9674ixm;
        int i3 = this.f9670lCixm;
        int i4 = i2 + i3;
        byte[] bArr = this.f9671DjtfZsNJMl;
        if (i4 < bArr.length) {
            length = bArr.length - (i3 + i2);
            i = i2 + i3;
        } else {
            int length2 = i3 - (bArr.length - i2);
            length = i2 - length2;
            i = length2;
        }
        boolean z = iM10082ixm < iLimit;
        int iMin = Math.min(iPosition, length);
        byteBuffer.limit(byteBuffer.position() + iMin);
        byteBuffer.get(this.f9671DjtfZsNJMl, i, iMin);
        int i5 = this.f9670lCixm + iMin;
        this.f9670lCixm = i5;
        Assertions.m8065qkFVOXoBRSAaY(i5 <= this.f9671DjtfZsNJMl.length);
        boolean z2 = z && iPosition < length;
        m10083EcrQTnpuWeUz(z2);
        if (z2) {
            this.f9668EcrQTnpuWeU = 0;
            this.f9678OXoBRSAaYbL = 0;
        }
        byteBuffer.limit(iLimit);
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public long m10077lCixm() {
        return this.f9679zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public final void m10078sNJMlCixm(byte[] bArr, int i, int i2) {
        if (i2 == 3) {
            return;
        }
        for (int i3 = 0; i3 < i; i3 += 2) {
            m10072LdHgwGPDjtfZsNJM(bArr, i3, (m10071lCixm(bArr[i3 + 1], bArr[i3]) * (i2 == 0 ? m10073EcrQTnpuWeU(i3, i - 1) : i2 == 2 ? m10080RSAaYbLdHgwGP(i3, i - 1) : this.f9675YbLdHgwGPDjtfZsN)) / 100);
        }
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final int m10079DjtfZsNJMl(ByteBuffer byteBuffer) {
        for (int iLimit = byteBuffer.limit() - 1; iLimit >= byteBuffer.position(); iLimit -= 2) {
            if (m10086xm(byteBuffer.get(iLimit), byteBuffer.get(iLimit - 1))) {
                int i = this.f9676zyhKq;
                return ((iLimit / i) * i) + i;
            }
        }
        return byteBuffer.position();
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final int m10080RSAaYbLdHgwGP(int i, int i2) {
        int i3 = this.f9675YbLdHgwGPDjtfZsN;
        return i3 + ((((100 - i3) * (i * 1000)) / i2) / 1000);
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final int m10081qkFVOXoB(float f) {
        return m10084zyhKq((int) f);
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final int m10082ixm(ByteBuffer byteBuffer) {
        for (int iPosition = byteBuffer.position() + 1; iPosition < byteBuffer.limit(); iPosition += 2) {
            if (m10086xm(byteBuffer.get(iPosition), byteBuffer.get(iPosition - 1))) {
                int i = this.f9676zyhKq;
                return i * (iPosition / i);
            }
        }
        return byteBuffer.limit();
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor, androidx.media3.common.audio.AudioProcessor
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public boolean mo7957ixm() {
        return super.mo7957ixm() && this.f9672RSAaYbLdHgwGP;
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final void m10083EcrQTnpuWeUz(boolean z) {
        int length;
        int iM10088zyhKqkFVOX;
        int i = this.f9670lCixm;
        byte[] bArr = this.f9671DjtfZsNJMl;
        if (i == bArr.length || z) {
            if (this.f9678OXoBRSAaYbL == 0) {
                if (z) {
                    m10074VOXoBRSAa(i, 3);
                    length = i;
                } else {
                    Assertions.m8065qkFVOXoBRSAaY(i >= bArr.length / 2);
                    length = this.f9671DjtfZsNJMl.length / 2;
                    m10074VOXoBRSAa(length, 0);
                }
                iM10088zyhKqkFVOX = length;
            } else if (z) {
                int length2 = i - (bArr.length / 2);
                int length3 = (bArr.length / 2) + length2;
                int iM10088zyhKqkFVOX2 = m10088zyhKqkFVOX(length2) + (this.f9671DjtfZsNJMl.length / 2);
                m10074VOXoBRSAa(iM10088zyhKqkFVOX2, 2);
                iM10088zyhKqkFVOX = iM10088zyhKqkFVOX2;
                length = length3;
            } else {
                length = i - (bArr.length / 2);
                iM10088zyhKqkFVOX = m10088zyhKqkFVOX(length);
                m10074VOXoBRSAa(iM10088zyhKqkFVOX, 1);
            }
            Assertions.m8062puWeUzyhK(length % this.f9676zyhKq == 0, "bytesConsumed is not aligned to frame size: %s" + length);
            Assertions.m8065qkFVOXoBRSAaY(i >= iM10088zyhKqkFVOX);
            this.f9670lCixm -= length;
            int i2 = this.f9674ixm + length;
            this.f9674ixm = i2;
            this.f9674ixm = i2 % this.f9671DjtfZsNJMl.length;
            int i3 = this.f9678OXoBRSAaYbL;
            int i4 = this.f9676zyhKq;
            this.f9678OXoBRSAaYbL = i3 + (iM10088zyhKqkFVOX / i4);
            this.f9679zyhKqkFVOX += (long) ((length - iM10088zyhKqkFVOX) / i4);
        }
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public AudioProcessor.AudioFormat mo7969puWeUzyhK(AudioProcessor.AudioFormat audioFormat) throws AudioProcessor.UnhandledAudioFormatException {
        if (audioFormat.f7979ixm == 2) {
            return audioFormat.f7980zyhKqkFVOX == -1 ? AudioProcessor.AudioFormat.f7976oBRSAaY : audioFormat;
        }
        throw new AudioProcessor.UnhandledAudioFormatException(audioFormat);
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public void mo7971YbLdHgwGPDjtfZsN() {
        this.f9672RSAaYbLdHgwGP = false;
        byte[] bArr = Util.f8242jtfZsNJMlC;
        this.f9671DjtfZsNJMl = bArr;
        this.f9677xm = bArr;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final int m10084zyhKq(int i) {
        int i2 = this.f9676zyhKq;
        return (i / i2) * i2;
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public final void m10085AaYbLdHgwGPDjtfZ(ByteBuffer byteBuffer) {
        m7966DjtfZs(byteBuffer.remaining()).put(byteBuffer).flip();
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public final boolean m10086xm(byte b, byte b2) {
        return Math.abs(m10071lCixm(b, b2)) > this.f9667fZsNJMl;
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final int m10087OXoBRSAaYbL(long j) {
        return (int) ((j * ((long) this.f7982EcrQTnpuWeUzy.f7980zyhKqkFVOX)) / 1000000);
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final int m10088zyhKqkFVOX(int i) {
        int iM10087OXoBRSAaYbL = ((m10087OXoBRSAaYbL(this.f9673qkFVOXoB) - this.f9678OXoBRSAaYbL) * this.f9676zyhKq) - (this.f9671DjtfZsNJMl.length / 2);
        Assertions.m8065qkFVOXoBRSAaY(iM10087OXoBRSAaYbL >= 0);
        return m10081qkFVOXoB(Math.min((i * this.f9669lCixm) + 0.5f, iM10087OXoBRSAaYbL));
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public void mo7960oBRSAaY(ByteBuffer byteBuffer) {
        while (byteBuffer.hasRemaining() && !m7970zyhKqkFVOX()) {
            int i = this.f9668EcrQTnpuWeU;
            if (i == 0) {
                m10075RSAaY(byteBuffer);
            } else {
                if (i != 1) {
                    throw new IllegalStateException();
                }
                m10076zyhKqkFVO(byteBuffer);
            }
        }
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public void m10089jtfZsNJMlC(boolean z) {
        this.f9672RSAaYbLdHgwGP = z;
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final void m10090hKqkFVOX(byte[] bArr, int i, int i2) {
        Assertions.m8057EcrQTnpuWeUzy(i % this.f9676zyhKq == 0, "byteOutput size is not aligned to frame size " + i);
        m10078sNJMlCixm(bArr, i, i2);
        m7966DjtfZs(i).put(bArr, 0, i).flip();
    }

    public SilenceSkippingAudioProcessor(long j, float f, long j2, int i, short s) {
        boolean z = false;
        this.f9678OXoBRSAaYbL = 0;
        this.f9674ixm = 0;
        this.f9670lCixm = 0;
        if (f >= 0.0f && f <= 1.0f) {
            z = true;
        }
        Assertions.m8063zyhKqkFVOX(z);
        this.f9666DjtfZs = j;
        this.f9669lCixm = f;
        this.f9673qkFVOXoB = j2;
        this.f9675YbLdHgwGPDjtfZsN = i;
        this.f9667fZsNJMl = s;
        byte[] bArr = Util.f8242jtfZsNJMlC;
        this.f9671DjtfZsNJMl = bArr;
        this.f9677xm = bArr;
    }
}
