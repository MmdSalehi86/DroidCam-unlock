package androidx.media3.extractor;

import androidx.media3.common.DataReader;
import androidx.media3.common.MediaLibraryInfo;
import androidx.media3.common.util.Util;
import com.applovin.shadow.okio.internal.Buffer;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class DefaultExtractorInput implements ExtractorInput {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final DataReader f11766EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public long f11767RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final long f11768ixm;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public int f11770jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public int f11771qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public byte[] f11772oBRSAaY = new byte[65536];

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final byte[] f11769zyhKqkFVOX = new byte[Buffer.SEGMENTING_THRESHOLD];

    static {
        MediaLibraryInfo.m7558zyhKqkFVOX("media3.extractor");
    }

    public DefaultExtractorInput(DataReader dataReader, long j, long j2) {
        this.f11766EcrQTnpuWeUzy = dataReader;
        this.f11767RSAaYb = j;
        this.f11768ixm = j2;
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public long getLength() {
        return this.f11768ixm;
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public long getPosition() {
        return this.f11767RSAaYb;
    }

    @Override // androidx.media3.extractor.ExtractorInput, androidx.media3.common.DataReader
    public int read(byte[] bArr, int i, int i2) throws EOFException, InterruptedIOException {
        int iM12096zyhKqkFVOX = m12096zyhKqkFVOX(bArr, i, i2);
        if (iM12096zyhKqkFVOX == 0) {
            iM12096zyhKqkFVOX = m12095OXoBRSAaYbL(bArr, i, i2, 0, true);
        }
        m12086RSAaYbLdHgwGP(iM12096zyhKqkFVOX);
        return iM12096zyhKqkFVOX;
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public void readFully(byte[] bArr, int i, int i2) throws EOFException, InterruptedIOException {
        mo12088ixm(bArr, i, i2, false);
    }

    @Override // androidx.media3.extractor.ExtractorInput
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public boolean mo12081DjtfZs(int i, boolean z) throws EOFException, InterruptedIOException {
        m12083EcrQTnpuWeU(i);
        int iM12095OXoBRSAaYbL = this.f11771qkFVOXoBRSAaY - this.f11770jtfZsNJMlC;
        while (iM12095OXoBRSAaYbL < i) {
            int i2 = i;
            boolean z2 = z;
            iM12095OXoBRSAaYbL = m12095OXoBRSAaYbL(this.f11772oBRSAaY, this.f11770jtfZsNJMlC, i2, iM12095OXoBRSAaYbL, z2);
            if (iM12095OXoBRSAaYbL == -1) {
                return false;
            }
            this.f11771qkFVOXoBRSAaY = this.f11770jtfZsNJMlC + iM12095OXoBRSAaYbL;
            i = i2;
            z = z2;
        }
        this.f11770jtfZsNJMlC += i;
        return true;
    }

    @Override // androidx.media3.extractor.ExtractorInput
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public void mo12082fZsNJMl() {
        this.f11770jtfZsNJMlC = 0;
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final void m12083EcrQTnpuWeU(int i) {
        int i2 = this.f11770jtfZsNJMlC + i;
        byte[] bArr = this.f11772oBRSAaY;
        if (i2 > bArr.length) {
            this.f11772oBRSAaY = Arrays.copyOf(this.f11772oBRSAaY, Util.m8332EcrQTnpuWeU(bArr.length * 2, 65536 + i2, i2 + 524288));
        }
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public final void m12084lCixm(int i) {
        int i2 = this.f11771qkFVOXoBRSAaY - i;
        this.f11771qkFVOXoBRSAaY = i2;
        this.f11770jtfZsNJMlC = 0;
        byte[] bArr = this.f11772oBRSAaY;
        byte[] bArr2 = i2 < bArr.length - 524288 ? new byte[65536 + i2] : bArr;
        System.arraycopy(bArr, i, bArr2, 0, i2);
        this.f11772oBRSAaY = bArr2;
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final int m12085DjtfZsNJMl(int i) {
        int iMin = Math.min(this.f11771qkFVOXoBRSAaY, i);
        m12084lCixm(iMin);
        return iMin;
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final void m12086RSAaYbLdHgwGP(int i) {
        if (i != -1) {
            this.f11767RSAaYb += (long) i;
        }
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public boolean m12087ixm(int i, boolean z) throws EOFException, InterruptedIOException {
        int iM12085DjtfZsNJMl = m12085DjtfZsNJMl(i);
        while (iM12085DjtfZsNJMl < i && iM12085DjtfZsNJMl != -1) {
            iM12085DjtfZsNJMl = m12095OXoBRSAaYbL(this.f11769zyhKqkFVOX, -iM12085DjtfZsNJMl, Math.min(i, this.f11769zyhKqkFVOX.length + iM12085DjtfZsNJMl), iM12085DjtfZsNJMl, z);
        }
        m12086RSAaYbLdHgwGP(iM12085DjtfZsNJMl);
        return iM12085DjtfZsNJMl != -1;
    }

    @Override // androidx.media3.extractor.ExtractorInput
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public boolean mo12088ixm(byte[] bArr, int i, int i2, boolean z) throws EOFException, InterruptedIOException {
        int iM12096zyhKqkFVOX = m12096zyhKqkFVOX(bArr, i, i2);
        while (iM12096zyhKqkFVOX < i2 && iM12096zyhKqkFVOX != -1) {
            iM12096zyhKqkFVOX = m12095OXoBRSAaYbL(bArr, i, i2, iM12096zyhKqkFVOX, z);
        }
        m12086RSAaYbLdHgwGP(iM12096zyhKqkFVOX);
        return iM12096zyhKqkFVOX != -1;
    }

    @Override // androidx.media3.extractor.ExtractorInput
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public int mo12089puWeUzyhK(byte[] bArr, int i, int i2) throws EOFException, InterruptedIOException {
        DefaultExtractorInput defaultExtractorInput;
        int iMin;
        m12083EcrQTnpuWeU(i2);
        int i3 = this.f11771qkFVOXoBRSAaY;
        int i4 = this.f11770jtfZsNJMlC;
        int i5 = i3 - i4;
        if (i5 == 0) {
            defaultExtractorInput = this;
            iMin = defaultExtractorInput.m12095OXoBRSAaYbL(this.f11772oBRSAaY, i4, i2, 0, true);
            if (iMin == -1) {
                return -1;
            }
            defaultExtractorInput.f11771qkFVOXoBRSAaY += iMin;
        } else {
            defaultExtractorInput = this;
            iMin = Math.min(i2, i5);
        }
        System.arraycopy(defaultExtractorInput.f11772oBRSAaY, defaultExtractorInput.f11770jtfZsNJMlC, bArr, i, iMin);
        defaultExtractorInput.f11770jtfZsNJMlC += iMin;
        return iMin;
    }

    @Override // androidx.media3.extractor.ExtractorInput
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public int mo12090zyhKqkFVOX(int i) throws EOFException, InterruptedIOException {
        int iM12085DjtfZsNJMl = m12085DjtfZsNJMl(i);
        if (iM12085DjtfZsNJMl == 0) {
            byte[] bArr = this.f11769zyhKqkFVOX;
            iM12085DjtfZsNJMl = m12095OXoBRSAaYbL(bArr, 0, Math.min(i, bArr.length), 0, true);
        }
        m12086RSAaYbLdHgwGP(iM12085DjtfZsNJMl);
        return iM12085DjtfZsNJMl;
    }

    @Override // androidx.media3.extractor.ExtractorInput
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public void mo12091YbLdHgwGPDjtfZsN(int i) throws EOFException, InterruptedIOException {
        m12087ixm(i, false);
    }

    @Override // androidx.media3.extractor.ExtractorInput
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public void mo12092zyhKq(byte[] bArr, int i, int i2) {
        mo12097oBRSAaY(bArr, i, i2, false);
    }

    @Override // androidx.media3.extractor.ExtractorInput
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public long mo12093jtfZsNJMlC() {
        return this.f11767RSAaYb + ((long) this.f11770jtfZsNJMlC);
    }

    @Override // androidx.media3.extractor.ExtractorInput
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public void mo12094qkFVOXoBRSAaY(int i) throws EOFException, InterruptedIOException {
        mo12081DjtfZs(i, false);
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final int m12095OXoBRSAaYbL(byte[] bArr, int i, int i2, int i3, boolean z) throws EOFException, InterruptedIOException {
        if (Thread.interrupted()) {
            throw new InterruptedIOException();
        }
        int i4 = this.f11766EcrQTnpuWeUzy.read(bArr, i + i3, i2 - i3);
        if (i4 != -1) {
            return i3 + i4;
        }
        if (i3 == 0 && z) {
            return -1;
        }
        throw new EOFException();
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final int m12096zyhKqkFVOX(byte[] bArr, int i, int i2) {
        int i3 = this.f11771qkFVOXoBRSAaY;
        if (i3 == 0) {
            return 0;
        }
        int iMin = Math.min(i3, i2);
        System.arraycopy(this.f11772oBRSAaY, 0, bArr, i, iMin);
        m12084lCixm(iMin);
        return iMin;
    }

    @Override // androidx.media3.extractor.ExtractorInput
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public boolean mo12097oBRSAaY(byte[] bArr, int i, int i2, boolean z) {
        if (!mo12081DjtfZs(i2, z)) {
            return false;
        }
        System.arraycopy(this.f11772oBRSAaY, this.f11770jtfZsNJMlC - i2, bArr, i, i2);
        return true;
    }
}
