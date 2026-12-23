package androidx.media3.extractor.text.cea;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.media3.decoder.DecoderOutputBuffer;
import androidx.media3.extractor.text.Subtitle;
import androidx.media3.extractor.text.SubtitleDecoder;
import androidx.media3.extractor.text.SubtitleInputBuffer;
import androidx.media3.extractor.text.SubtitleOutputBuffer;
import java.util.ArrayDeque;
import java.util.PriorityQueue;

/* JADX INFO: loaded from: classes.dex */
abstract class CeaDecoder implements SubtitleDecoder {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final ArrayDeque f12772EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public CeaInputBuffer f12773RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final PriorityQueue f12774ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final ArrayDeque f12775zyhKqkFVOX = new ArrayDeque();

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public long f12776jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public long f12777qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public long f12778oBRSAaY;

    public static final class CeaInputBuffer extends SubtitleInputBuffer implements Comparable<CeaInputBuffer> {

        /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
        public long f12779Cixm;

        private CeaInputBuffer() {
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public int compareTo(CeaInputBuffer ceaInputBuffer) {
            if (m8776EcrQTnpuWeU() != ceaInputBuffer.m8776EcrQTnpuWeU()) {
                return m8776EcrQTnpuWeU() ? 1 : -1;
            }
            long j = this.f8654jtfZsNJMlC - ceaInputBuffer.f8654jtfZsNJMlC;
            if (j == 0) {
                j = this.f12779Cixm - ceaInputBuffer.f12779Cixm;
                if (j == 0) {
                    return 0;
                }
            }
            return j > 0 ? 1 : -1;
        }
    }

    public static final class CeaOutputBuffer extends SubtitleOutputBuffer {

        /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
        public DecoderOutputBuffer.Owner f12780zyhKqkFVO;

        public CeaOutputBuffer(DecoderOutputBuffer.Owner owner) {
            this.f12780zyhKqkFVO = owner;
        }

        @Override // androidx.media3.decoder.DecoderOutputBuffer
        /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿 */
        public final void mo8799lCixm() {
            this.f12780zyhKqkFVO.mo8800zyhKqkFVOX(this);
        }
    }

    public CeaDecoder() {
        for (int i = 0; i < 10; i++) {
            this.f12775zyhKqkFVOX.add(new CeaInputBuffer());
        }
        this.f12772EcrQTnpuWeUzy = new ArrayDeque();
        for (int i2 = 0; i2 < 2; i2++) {
            this.f12772EcrQTnpuWeUzy.add(new CeaOutputBuffer(new DecoderOutputBuffer.Owner() { // from class: androidx.media3.extractor.text.cea.ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý
                @Override // androidx.media3.decoder.DecoderOutputBuffer.Owner
                /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
                public final void mo8800zyhKqkFVOX(DecoderOutputBuffer decoderOutputBuffer) {
                    this.f12782zyhKqkFVOX.m12893zyhKqkFVOX((CeaDecoder.CeaOutputBuffer) decoderOutputBuffer);
                }
            }));
        }
        this.f12774ixm = new PriorityQueue();
        this.f12777qkFVOXoBRSAaY = -9223372036854775807L;
    }

    @Override // androidx.media3.decoder.Decoder
    public void flush() {
        this.f12776jtfZsNJMlC = 0L;
        this.f12778oBRSAaY = 0L;
        while (!this.f12774ixm.isEmpty()) {
            m12891EcrQTnpuWeU((CeaInputBuffer) Util.m8338lCixm((CeaInputBuffer) this.f12774ixm.poll()));
        }
        CeaInputBuffer ceaInputBuffer = this.f12773RSAaYb;
        if (ceaInputBuffer != null) {
            m12891EcrQTnpuWeU(ceaInputBuffer);
            this.f12773RSAaYb = null;
        }
    }

    @Override // androidx.media3.decoder.Decoder
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final void mo8788EcrQTnpuWeUzy(long j) {
        this.f12777qkFVOXoBRSAaY = j;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final SubtitleOutputBuffer m12890DjtfZs() {
        return (SubtitleOutputBuffer) this.f12772EcrQTnpuWeUzy.pollFirst();
    }

    @Override // androidx.media3.extractor.text.SubtitleDecoder
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public void mo12777RSAaYb(long j) {
        this.f12778oBRSAaY = j;
    }

    @Override // androidx.media3.decoder.Decoder
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: merged with bridge method [inline-methods] */
    public SubtitleInputBuffer mo8792oBRSAaY() {
        Assertions.m8065qkFVOXoBRSAaY(this.f12773RSAaYb == null);
        if (this.f12775zyhKqkFVOX.isEmpty()) {
            return null;
        }
        CeaInputBuffer ceaInputBuffer = (CeaInputBuffer) this.f12775zyhKqkFVOX.pollFirst();
        this.f12773RSAaYb = ceaInputBuffer;
        return ceaInputBuffer;
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final void m12891EcrQTnpuWeU(CeaInputBuffer ceaInputBuffer) {
        ceaInputBuffer.mo8780YbLdHgwGPDjtfZsN();
        this.f12775zyhKqkFVOX.add(ceaInputBuffer);
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public abstract void mo12823lCixm(SubtitleInputBuffer subtitleInputBuffer);

    @Override // androidx.media3.decoder.Decoder
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: merged with bridge method [inline-methods] */
    public void mo8791qkFVOXoBRSAaY(SubtitleInputBuffer subtitleInputBuffer) {
        Assertions.m8063zyhKqkFVOX(subtitleInputBuffer == this.f12773RSAaYb);
        CeaInputBuffer ceaInputBuffer = (CeaInputBuffer) subtitleInputBuffer;
        long j = this.f12777qkFVOXoBRSAaY;
        if (j == -9223372036854775807L || ceaInputBuffer.f8654jtfZsNJMlC >= j) {
            long j2 = this.f12776jtfZsNJMlC;
            this.f12776jtfZsNJMlC = 1 + j2;
            ceaInputBuffer.f12779Cixm = j2;
            this.f12774ixm.add(ceaInputBuffer);
        } else {
            m12891EcrQTnpuWeU(ceaInputBuffer);
        }
        this.f12773RSAaYb = null;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final long m12892qkFVOXoB() {
        return this.f12778oBRSAaY;
    }

    @Override // androidx.media3.decoder.Decoder
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public void mo8789ixm() {
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public abstract Subtitle mo12833puWeUzyhK();

    @Override // androidx.media3.decoder.Decoder
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: merged with bridge method [inline-methods] */
    public SubtitleOutputBuffer mo8790zyhKqkFVOX() {
        if (this.f12772EcrQTnpuWeUzy.isEmpty()) {
            return null;
        }
        while (!this.f12774ixm.isEmpty() && ((CeaInputBuffer) Util.m8338lCixm((CeaInputBuffer) this.f12774ixm.peek())).f8654jtfZsNJMlC <= this.f12778oBRSAaY) {
            CeaInputBuffer ceaInputBuffer = (CeaInputBuffer) Util.m8338lCixm((CeaInputBuffer) this.f12774ixm.poll());
            if (ceaInputBuffer.m8776EcrQTnpuWeU()) {
                SubtitleOutputBuffer subtitleOutputBuffer = (SubtitleOutputBuffer) Util.m8338lCixm((SubtitleOutputBuffer) this.f12772EcrQTnpuWeUzy.pollFirst());
                subtitleOutputBuffer.m8775fZsNJMl(4);
                m12891EcrQTnpuWeU(ceaInputBuffer);
                return subtitleOutputBuffer;
            }
            mo12823lCixm(ceaInputBuffer);
            if (mo12835zyhKq()) {
                Subtitle subtitleMo12833puWeUzyhK = mo12833puWeUzyhK();
                SubtitleOutputBuffer subtitleOutputBuffer2 = (SubtitleOutputBuffer) Util.m8338lCixm((SubtitleOutputBuffer) this.f12772EcrQTnpuWeUzy.pollFirst());
                subtitleOutputBuffer2.m12791xm(ceaInputBuffer.f8654jtfZsNJMlC, subtitleMo12833puWeUzyhK, Long.MAX_VALUE);
                m12891EcrQTnpuWeU(ceaInputBuffer);
                return subtitleOutputBuffer2;
            }
            m12891EcrQTnpuWeU(ceaInputBuffer);
        }
        return null;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q */
    public abstract boolean mo12835zyhKq();

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public void m12893zyhKqkFVOX(SubtitleOutputBuffer subtitleOutputBuffer) {
        subtitleOutputBuffer.mo8780YbLdHgwGPDjtfZsN();
        this.f12772EcrQTnpuWeUzy.add(subtitleOutputBuffer);
    }
}
