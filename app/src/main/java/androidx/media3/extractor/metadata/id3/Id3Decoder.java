package androidx.media3.extractor.metadata.id3;

import android.os.Parcelable;
import androidx.media3.common.Metadata;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableBitArray;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.metadata.MetadataInputBuffer;
import androidx.media3.extractor.metadata.SimpleMetadataDecoder;
import androidx.media3.extractor.metadata.id3.Id3Decoder;
import com.dev47apps.obsdroidcam.AbstractC2286hKqkFVOXoB;
import com.dev47apps.obsdroidcam.AbstractC2498yhKqkFVOX;
import com.dev47apps.obsdroidcam.TnpuWeUzyhK;
import com.inmobi.media.core.config.models.AdConfig;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class Id3Decoder extends SimpleMetadataDecoder {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final FramePredicate f12125EcrQTnpuWeUzy = new FramePredicate() { // from class: com.dev47apps.obsdroidcam.ⳕÇῖt㨃â㛩Û㕽fႿÁᔌà㬶Z㪩èᘑÙ㦧sᖉNⲯJ㷥ÀᏙð㱉M㢳é㾐úᛵl㑗þ㫃ù㠣ò㾩ÿጌC
        @Override // androidx.media3.extractor.metadata.id3.Id3Decoder.FramePredicate
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public final boolean mo12388zyhKqkFVOX(int i, int i2, int i3, int i4, int i5) {
            return Id3Decoder.m12375ixm(i, i2, i3, i4, i5);
        }
    };

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final FramePredicate f12126zyhKqkFVOX;

    public interface FramePredicate {
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        boolean mo12388zyhKqkFVOX(int i, int i2, int i3, int i4, int i5);
    }

    public static final class Id3Header {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final boolean f12127EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final int f12128ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final int f12129zyhKqkFVOX;

        public Id3Header(int i, boolean z, int i2) {
            this.f12129zyhKqkFVOX = i;
            this.f12127EcrQTnpuWeUzy = z;
            this.f12128ixm = i2;
        }
    }

    public Id3Decoder() {
        this(null);
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static GeobFrame m12362DjtfZs(ParsableByteArray parsableByteArray, int i) {
        int iM8236EcrQTnpuWeU = parsableByteArray.m8236EcrQTnpuWeU();
        Charset charsetM12370sNJMlCixm = m12370sNJMlCixm(iM8236EcrQTnpuWeU);
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        parsableByteArray.m8227DjtfZs(bArr, 0, i2);
        int iM12376EcrQTnpuWeUz = m12376EcrQTnpuWeUz(bArr, 0);
        String strM7649RSAaYbLdHgwGP = MimeTypes.m7649RSAaYbLdHgwGP(new String(bArr, 0, iM12376EcrQTnpuWeUz, AbstractC2498yhKqkFVOX.f23467EcrQTnpuWeUzy));
        int i3 = iM12376EcrQTnpuWeUz + 1;
        int iM12386hKqkFVOX = m12386hKqkFVOX(bArr, i3, iM8236EcrQTnpuWeU);
        String strM12365EcrQTnpuWeU = m12365EcrQTnpuWeU(bArr, i3, iM12386hKqkFVOX, charsetM12370sNJMlCixm);
        int iM12382xm = iM12386hKqkFVOX + m12382xm(iM8236EcrQTnpuWeU);
        int iM12386hKqkFVOX2 = m12386hKqkFVOX(bArr, iM12382xm, iM8236EcrQTnpuWeU);
        return new GeobFrame(strM7649RSAaYbLdHgwGP, strM12365EcrQTnpuWeU, m12365EcrQTnpuWeU(bArr, iM12382xm, iM12386hKqkFVOX2, charsetM12370sNJMlCixm), m12363RSAaYb(bArr, iM12386hKqkFVOX2 + m12382xm(iM8236EcrQTnpuWeU), i2));
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static byte[] m12363RSAaYb(byte[] bArr, int i, int i2) {
        return i2 <= i ? Util.f8242jtfZsNJMlC : Arrays.copyOfRange(bArr, i, i2);
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static CommentFrame m12364fZsNJMl(ParsableByteArray parsableByteArray, int i) {
        if (i < 4) {
            return null;
        }
        int iM8236EcrQTnpuWeU = parsableByteArray.m8236EcrQTnpuWeU();
        Charset charsetM12370sNJMlCixm = m12370sNJMlCixm(iM8236EcrQTnpuWeU);
        byte[] bArr = new byte[3];
        parsableByteArray.m8227DjtfZs(bArr, 0, 3);
        String str = new String(bArr, 0, 3);
        int i2 = i - 4;
        byte[] bArr2 = new byte[i2];
        parsableByteArray.m8227DjtfZs(bArr2, 0, i2);
        int iM12386hKqkFVOX = m12386hKqkFVOX(bArr2, 0, iM8236EcrQTnpuWeU);
        String str2 = new String(bArr2, 0, iM12386hKqkFVOX, charsetM12370sNJMlCixm);
        int iM12382xm = iM12386hKqkFVOX + m12382xm(iM8236EcrQTnpuWeU);
        return new CommentFrame(str, str2, m12365EcrQTnpuWeU(bArr2, iM12382xm, m12386hKqkFVOX(bArr2, iM12382xm, iM8236EcrQTnpuWeU), charsetM12370sNJMlCixm));
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public static String m12365EcrQTnpuWeU(byte[] bArr, int i, int i2, Charset charset) {
        return (i2 <= i || i2 > bArr.length) ? "" : new String(bArr, i, i2 - i, charset);
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static ChapterTocFrame m12366lCixm(ParsableByteArray parsableByteArray, int i, int i2, boolean z, int i3, FramePredicate framePredicate) throws Throwable {
        int iM8264jtfZsNJMlC = parsableByteArray.m8264jtfZsNJMlC();
        int iM12376EcrQTnpuWeUz = m12376EcrQTnpuWeUz(parsableByteArray.m8269oBRSAaY(), iM8264jtfZsNJMlC);
        String str = new String(parsableByteArray.m8269oBRSAaY(), iM8264jtfZsNJMlC, iM12376EcrQTnpuWeUz - iM8264jtfZsNJMlC, AbstractC2498yhKqkFVOX.f23467EcrQTnpuWeUzy);
        parsableByteArray.m8246x6428a58a(iM12376EcrQTnpuWeUz + 1);
        int iM8236EcrQTnpuWeU = parsableByteArray.m8236EcrQTnpuWeU();
        boolean z2 = (iM8236EcrQTnpuWeU & 2) != 0;
        boolean z3 = (iM8236EcrQTnpuWeU & 1) != 0;
        int iM8236EcrQTnpuWeU2 = parsableByteArray.m8236EcrQTnpuWeU();
        String[] strArr = new String[iM8236EcrQTnpuWeU2];
        for (int i4 = 0; i4 < iM8236EcrQTnpuWeU2; i4++) {
            int iM8264jtfZsNJMlC2 = parsableByteArray.m8264jtfZsNJMlC();
            int iM12376EcrQTnpuWeUz2 = m12376EcrQTnpuWeUz(parsableByteArray.m8269oBRSAaY(), iM8264jtfZsNJMlC2);
            strArr[i4] = new String(parsableByteArray.m8269oBRSAaY(), iM8264jtfZsNJMlC2, iM12376EcrQTnpuWeUz2 - iM8264jtfZsNJMlC2, AbstractC2498yhKqkFVOX.f23467EcrQTnpuWeUzy);
            parsableByteArray.m8246x6428a58a(iM12376EcrQTnpuWeUz2 + 1);
        }
        ArrayList arrayList = new ArrayList();
        int i5 = iM8264jtfZsNJMlC + i;
        while (parsableByteArray.m8264jtfZsNJMlC() < i5) {
            Id3Frame id3FrameM12378YbLdHgwGPDjtfZsN = m12378YbLdHgwGPDjtfZsN(i2, parsableByteArray, z, i3, framePredicate);
            if (id3FrameM12378YbLdHgwGPDjtfZsN != null) {
                arrayList.add(id3FrameM12378YbLdHgwGPDjtfZsN);
            }
        }
        return new ChapterTocFrame(str, z2, z3, strArr, (Id3Frame[]) arrayList.toArray(new Id3Frame[0]));
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public static int m12367VOXoBRSAa(ParsableByteArray parsableByteArray, int i) {
        byte[] bArrM8269oBRSAaY = parsableByteArray.m8269oBRSAaY();
        int iM8264jtfZsNJMlC = parsableByteArray.m8264jtfZsNJMlC();
        int i2 = iM8264jtfZsNJMlC;
        while (true) {
            int i3 = i2 + 1;
            if (i3 >= iM8264jtfZsNJMlC + i) {
                return i;
            }
            if ((bArrM8269oBRSAaY[i2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) == 255 && bArrM8269oBRSAaY[i3] == 0) {
                System.arraycopy(bArrM8269oBRSAaY, i2 + 2, bArrM8269oBRSAaY, i3, (i - (i2 - iM8264jtfZsNJMlC)) - 2);
                i--;
            }
            i2 = i3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x007c A[PHI: r3
  0x007c: PHI (r3v16 int) = (r3v5 int), (r3v19 int) binds: [B:42:0x0089, B:33:0x0079] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public static boolean m12368RSAaY(ParsableByteArray parsableByteArray, int i, int i2, boolean z) {
        int iM8242eUzyhK;
        long jM8242eUzyhK;
        int iM8233OXoBRS;
        int i3;
        int iM8264jtfZsNJMlC = parsableByteArray.m8264jtfZsNJMlC();
        while (true) {
            try {
                boolean z2 = true;
                if (parsableByteArray.m8258zyhKqkFVOX() < i2) {
                    parsableByteArray.m8246x6428a58a(iM8264jtfZsNJMlC);
                    return true;
                }
                if (i >= 3) {
                    iM8242eUzyhK = parsableByteArray.m8268zyhKqkFVOX();
                    jM8242eUzyhK = parsableByteArray.m8239XoBRSAaYbLdHgw();
                    iM8233OXoBRS = parsableByteArray.m8233OXoBRS();
                } else {
                    iM8242eUzyhK = parsableByteArray.m8242eUzyhK();
                    jM8242eUzyhK = parsableByteArray.m8242eUzyhK();
                    iM8233OXoBRS = 0;
                }
                if (iM8242eUzyhK == 0 && jM8242eUzyhK == 0 && iM8233OXoBRS == 0) {
                    parsableByteArray.m8246x6428a58a(iM8264jtfZsNJMlC);
                    return true;
                }
                if (i == 4 && !z) {
                    if ((8421504 & jM8242eUzyhK) != 0) {
                        parsableByteArray.m8246x6428a58a(iM8264jtfZsNJMlC);
                        return false;
                    }
                    jM8242eUzyhK = (((jM8242eUzyhK >> 24) & 255) << 21) | (jM8242eUzyhK & 255) | (((jM8242eUzyhK >> 8) & 255) << 7) | (((jM8242eUzyhK >> 16) & 255) << 14);
                }
                if (i == 4) {
                    i3 = (iM8233OXoBRS & 64) != 0 ? 1 : 0;
                    if ((iM8233OXoBRS & 1) == 0) {
                        z2 = false;
                    }
                } else if (i == 3) {
                    i3 = (iM8233OXoBRS & 32) != 0 ? 1 : 0;
                    if ((iM8233OXoBRS & 128) == 0) {
                        z2 = false;
                    }
                } else {
                    i3 = 0;
                    z2 = false;
                }
                if (z2) {
                    i3 += 4;
                }
                if (jM8242eUzyhK < i3) {
                    parsableByteArray.m8246x6428a58a(iM8264jtfZsNJMlC);
                    return false;
                }
                if (parsableByteArray.m8258zyhKqkFVOX() < jM8242eUzyhK) {
                    parsableByteArray.m8246x6428a58a(iM8264jtfZsNJMlC);
                    return false;
                }
                parsableByteArray.m8261ixm((int) jM8242eUzyhK);
            } catch (Throwable th) {
                parsableByteArray.m8246x6428a58a(iM8264jtfZsNJMlC);
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public static UrlLinkFrame m12369lCixm(ParsableByteArray parsableByteArray, int i) {
        if (i < 1) {
            return null;
        }
        int iM8236EcrQTnpuWeU = parsableByteArray.m8236EcrQTnpuWeU();
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        parsableByteArray.m8227DjtfZs(bArr, 0, i2);
        int iM12386hKqkFVOX = m12386hKqkFVOX(bArr, 0, iM8236EcrQTnpuWeU);
        String str = new String(bArr, 0, iM12386hKqkFVOX, m12370sNJMlCixm(iM8236EcrQTnpuWeU));
        int iM12382xm = iM12386hKqkFVOX + m12382xm(iM8236EcrQTnpuWeU);
        return new UrlLinkFrame("WXXX", str, m12365EcrQTnpuWeU(bArr, iM12382xm, m12376EcrQTnpuWeUz(bArr, iM12382xm), AbstractC2498yhKqkFVOX.f23467EcrQTnpuWeUzy));
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public static Charset m12370sNJMlCixm(int i) {
        if (i == 1) {
            return AbstractC2498yhKqkFVOX.f23471jtfZsNJMlC;
        }
        if (i != 2) {
            return i != 3 ? AbstractC2498yhKqkFVOX.f23467EcrQTnpuWeUzy : AbstractC2498yhKqkFVOX.f23469ixm;
        }
        return AbstractC2498yhKqkFVOX.f23468RSAaYb;
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public static TextInformationFrame m12371DjtfZsNJMl(ParsableByteArray parsableByteArray, int i) {
        if (i < 1) {
            return null;
        }
        int iM8236EcrQTnpuWeU = parsableByteArray.m8236EcrQTnpuWeU();
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        parsableByteArray.m8227DjtfZs(bArr, 0, i2);
        int iM12386hKqkFVOX = m12386hKqkFVOX(bArr, 0, iM8236EcrQTnpuWeU);
        return new TextInformationFrame("TXXX", new String(bArr, 0, iM12386hKqkFVOX, m12370sNJMlCixm(iM8236EcrQTnpuWeU)), m12384OXoBRSAaYbL(bArr, iM8236EcrQTnpuWeU, iM12386hKqkFVOX + m12382xm(iM8236EcrQTnpuWeU)));
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public static PrivFrame m12372RSAaYbLdHgwGP(ParsableByteArray parsableByteArray, int i) {
        byte[] bArr = new byte[i];
        parsableByteArray.m8227DjtfZs(bArr, 0, i);
        int iM12376EcrQTnpuWeUz = m12376EcrQTnpuWeUz(bArr, 0);
        return new PrivFrame(new String(bArr, 0, iM12376EcrQTnpuWeUz, AbstractC2498yhKqkFVOX.f23467EcrQTnpuWeUzy), m12363RSAaYb(bArr, iM12376EcrQTnpuWeUz + 1, i));
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static Id3Header m12373qkFVOXoB(ParsableByteArray parsableByteArray) {
        if (parsableByteArray.m8258zyhKqkFVOX() < 10) {
            Log.m8166puWeUzyhK("Id3Decoder", "Data too short to be an ID3 tag");
            return null;
        }
        int iM8242eUzyhK = parsableByteArray.m8242eUzyhK();
        boolean z = false;
        if (iM8242eUzyhK != 4801587) {
            Log.m8166puWeUzyhK("Id3Decoder", "Unexpected first three bytes of ID3 tag header: 0x" + String.format("%06X", Integer.valueOf(iM8242eUzyhK)));
            return null;
        }
        int iM8236EcrQTnpuWeU = parsableByteArray.m8236EcrQTnpuWeU();
        parsableByteArray.m8261ixm(1);
        int iM8236EcrQTnpuWeU2 = parsableByteArray.m8236EcrQTnpuWeU();
        int iM8243ZsNJMlCixm = parsableByteArray.m8243ZsNJMlCixm();
        if (iM8236EcrQTnpuWeU == 2) {
            if ((iM8236EcrQTnpuWeU2 & 64) != 0) {
                Log.m8166puWeUzyhK("Id3Decoder", "Skipped ID3 tag with majorVersion=2 and undefined compression scheme");
                return null;
            }
        } else if (iM8236EcrQTnpuWeU == 3) {
            if ((iM8236EcrQTnpuWeU2 & 64) != 0) {
                int iM8268zyhKqkFVOX = parsableByteArray.m8268zyhKqkFVOX();
                parsableByteArray.m8261ixm(iM8268zyhKqkFVOX);
                iM8243ZsNJMlCixm -= iM8268zyhKqkFVOX + 4;
            }
        } else {
            if (iM8236EcrQTnpuWeU != 4) {
                Log.m8166puWeUzyhK("Id3Decoder", "Skipped ID3 tag with unsupported majorVersion=" + iM8236EcrQTnpuWeU);
                return null;
            }
            if ((iM8236EcrQTnpuWeU2 & 64) != 0) {
                int iM8243ZsNJMlCixm2 = parsableByteArray.m8243ZsNJMlCixm();
                parsableByteArray.m8261ixm(iM8243ZsNJMlCixm2 - 4);
                iM8243ZsNJMlCixm -= iM8243ZsNJMlCixm2;
            }
            if ((iM8236EcrQTnpuWeU2 & 16) != 0) {
                iM8243ZsNJMlCixm -= 10;
            }
        }
        if (iM8236EcrQTnpuWeU < 4 && (iM8236EcrQTnpuWeU2 & 128) != 0) {
            z = true;
        }
        return new Id3Header(iM8236EcrQTnpuWeU, z, iM8243ZsNJMlCixm);
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public static UrlLinkFrame m12374ixm(ParsableByteArray parsableByteArray, int i, String str) {
        byte[] bArr = new byte[i];
        parsableByteArray.m8227DjtfZs(bArr, 0, i);
        return new UrlLinkFrame(str, null, new String(bArr, 0, m12376EcrQTnpuWeUz(bArr, 0), AbstractC2498yhKqkFVOX.f23467EcrQTnpuWeUzy));
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static /* synthetic */ boolean m12375ixm(int i, int i2, int i3, int i4, int i5) {
        return false;
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public static int m12376EcrQTnpuWeUz(byte[] bArr, int i) {
        while (i < bArr.length) {
            if (bArr[i] == 0) {
                return i;
            }
            i++;
        }
        return bArr.length;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static ChapterFrame m12377puWeUzyhK(ParsableByteArray parsableByteArray, int i, int i2, boolean z, int i3, FramePredicate framePredicate) throws Throwable {
        int iM8264jtfZsNJMlC = parsableByteArray.m8264jtfZsNJMlC();
        int iM12376EcrQTnpuWeUz = m12376EcrQTnpuWeUz(parsableByteArray.m8269oBRSAaY(), iM8264jtfZsNJMlC);
        String str = new String(parsableByteArray.m8269oBRSAaY(), iM8264jtfZsNJMlC, iM12376EcrQTnpuWeUz - iM8264jtfZsNJMlC, AbstractC2498yhKqkFVOX.f23467EcrQTnpuWeUzy);
        parsableByteArray.m8246x6428a58a(iM12376EcrQTnpuWeUz + 1);
        int iM8268zyhKqkFVOX = parsableByteArray.m8268zyhKqkFVOX();
        int iM8268zyhKqkFVOX2 = parsableByteArray.m8268zyhKqkFVOX();
        long jM8239XoBRSAaYbLdHgw = parsableByteArray.m8239XoBRSAaYbLdHgw();
        if (jM8239XoBRSAaYbLdHgw == 4294967295L) {
            jM8239XoBRSAaYbLdHgw = -1;
        }
        long jM8239XoBRSAaYbLdHgw2 = parsableByteArray.m8239XoBRSAaYbLdHgw();
        long j = jM8239XoBRSAaYbLdHgw2 == 4294967295L ? -1L : jM8239XoBRSAaYbLdHgw2;
        ArrayList arrayList = new ArrayList();
        int i4 = iM8264jtfZsNJMlC + i;
        while (parsableByteArray.m8264jtfZsNJMlC() < i4) {
            Id3Frame id3FrameM12378YbLdHgwGPDjtfZsN = m12378YbLdHgwGPDjtfZsN(i2, parsableByteArray, z, i3, framePredicate);
            if (id3FrameM12378YbLdHgwGPDjtfZsN != null) {
                arrayList.add(id3FrameM12378YbLdHgwGPDjtfZsN);
            }
        }
        return new ChapterFrame(str, iM8268zyhKqkFVOX, iM8268zyhKqkFVOX2, jM8239XoBRSAaYbLdHgw, j, (Id3Frame[]) arrayList.toArray(new Id3Frame[0]));
    }

    /* JADX WARN: Code duplicated, block: B:192:0x0240  */
    /* JADX WARN: Instruction removed from duplicated block: B:192:0x0240, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2, types: [androidx.media3.extractor.metadata.id3.Id3Frame] */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10, types: [androidx.media3.common.util.ParsableByteArray] */
    /* JADX WARN: Type inference failed for: r1v11, types: [androidx.media3.common.util.ParsableByteArray] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v2, types: [int] */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v29, types: [androidx.media3.common.util.ParsableByteArray] */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r1v33 */
    /* JADX WARN: Type inference failed for: r1v34 */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r1v36 */
    /* JADX WARN: Type inference failed for: r1v37 */
    /* JADX WARN: Type inference failed for: r1v38 */
    /* JADX WARN: Type inference failed for: r1v39 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v40 */
    /* JADX WARN: Type inference failed for: r1v41 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12, types: [int] */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14, types: [int] */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v25 */
    /* JADX WARN: Type inference failed for: r8v26 */
    /* JADX WARN: Type inference failed for: r8v27 */
    /* JADX WARN: Type inference failed for: r8v28 */
    /* JADX WARN: Type inference failed for: r8v29 */
    /* JADX WARN: Type inference failed for: r8v30 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static Id3Frame m12378YbLdHgwGPDjtfZsN(int i, ParsableByteArray parsableByteArray, boolean z, int i2, FramePredicate framePredicate) throws Throwable {
        int iM8247OXoBRSAa;
        ?? r1;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        ?? r8;
        Throwable th;
        ?? r2;
        int i3;
        ?? r9;
        ?? r3;
        ?? r12;
        ?? r10;
        Parcelable parcelableM12383qkFVOXoBRSAaY;
        int i4 = i;
        ParsableByteArray parsableByteArray2 = parsableByteArray;
        int iM8236EcrQTnpuWeU = parsableByteArray2.m8236EcrQTnpuWeU();
        int iM8236EcrQTnpuWeU2 = parsableByteArray2.m8236EcrQTnpuWeU();
        int iM8236EcrQTnpuWeU3 = parsableByteArray2.m8236EcrQTnpuWeU();
        boolean z6 = false;
        int iM8236EcrQTnpuWeU4 = i4 >= 3 ? parsableByteArray2.m8236EcrQTnpuWeU() : 0;
        if (i4 == 4) {
            iM8247OXoBRSAa = parsableByteArray2.m8247OXoBRSAa();
            if (!z) {
                iM8247OXoBRSAa = (((iM8247OXoBRSAa >> 24) & 255) << 21) | (iM8247OXoBRSAa & 255) | (((iM8247OXoBRSAa >> 8) & 255) << 7) | (((iM8247OXoBRSAa >> 16) & 255) << 14);
            }
        } else {
            iM8247OXoBRSAa = i4 == 3 ? parsableByteArray2.m8247OXoBRSAa() : parsableByteArray2.m8242eUzyhK();
        }
        int iM12367VOXoBRSAa = iM8247OXoBRSAa;
        int iM8233OXoBRS = i4 >= 3 ? parsableByteArray2.m8233OXoBRS() : 0;
        if (iM8236EcrQTnpuWeU == 0 && iM8236EcrQTnpuWeU2 == 0 && iM8236EcrQTnpuWeU3 == 0 && iM8236EcrQTnpuWeU4 == 0 && iM12367VOXoBRSAa == 0 && iM8233OXoBRS == 0) {
            parsableByteArray2.m8246x6428a58a(parsableByteArray2.m8266qkFVOXoBRSAaY());
            return null;
        }
        int iM8264jtfZsNJMlC = parsableByteArray2.m8264jtfZsNJMlC() + iM12367VOXoBRSAa;
        if (iM8264jtfZsNJMlC > parsableByteArray2.m8266qkFVOXoBRSAaY()) {
            Log.m8166puWeUzyhK("Id3Decoder", "Frame size exceeds remaining tag data");
            parsableByteArray2.m8246x6428a58a(parsableByteArray2.m8266qkFVOXoBRSAaY());
            return null;
        }
        if (framePredicate != null) {
            boolean zMo12388zyhKqkFVOX = framePredicate.mo12388zyhKqkFVOX(i4, iM8236EcrQTnpuWeU, iM8236EcrQTnpuWeU2, iM8236EcrQTnpuWeU3, iM8236EcrQTnpuWeU4);
            i4 = i4;
            r1 = iM8236EcrQTnpuWeU;
            iM12367VOXoBRSAa = iM8236EcrQTnpuWeU2;
            if (!zMo12388zyhKqkFVOX) {
                parsableByteArray2.m8246x6428a58a(iM8264jtfZsNJMlC);
                return null;
            }
        } else {
            iM12367VOXoBRSAa = iM8236EcrQTnpuWeU2;
            r1 = iM8236EcrQTnpuWeU;
        }
        if (i4 == 3) {
            z2 = (iM8233OXoBRS & 128) != 0;
            z4 = (iM8233OXoBRS & 64) != 0;
            z3 = (iM8233OXoBRS & 32) != 0;
            z5 = false;
            z6 = z2;
        } else if (i4 == 4) {
            boolean z7 = (iM8233OXoBRS & 64) != 0;
            boolean z8 = (iM8233OXoBRS & 8) != 0;
            boolean z9 = (iM8233OXoBRS & 4) != 0;
            z5 = (iM8233OXoBRS & 2) != 0;
            z6 = (iM8233OXoBRS & 1) != 0;
            z3 = z7;
            z2 = z6;
            z6 = z8;
            z4 = z9;
        } else {
            z2 = false;
            z3 = false;
            z4 = false;
            z5 = false;
        }
        if (z6 || z4) {
            Log.m8166puWeUzyhK("Id3Decoder", "Skipping unsupported compressed or encrypted frame");
            parsableByteArray2.m8246x6428a58a(iM8264jtfZsNJMlC);
            return null;
        }
        if (z3) {
            iM12367VOXoBRSAa--;
            parsableByteArray2.m8261ixm(1);
        }
        if (z2) {
            iM12367VOXoBRSAa -= 4;
            parsableByteArray2.m8261ixm(4);
        }
        if (z5) {
            iM12367VOXoBRSAa = m12367VOXoBRSAa(parsableByteArray2, iM12367VOXoBRSAa);
        }
        try {
            try {
                if (r1 == 84 && iM12367VOXoBRSAa == 88 && iM8236EcrQTnpuWeU3 == 88 && (i4 == 2 || iM8236EcrQTnpuWeU4 == 88)) {
                    parcelableM12383qkFVOXoBRSAaY = m12371DjtfZsNJMl(parsableByteArray2, iM12367VOXoBRSAa);
                } else if (r1 == 84) {
                    parcelableM12383qkFVOXoBRSAaY = m12385zyhKqkFVOX(parsableByteArray2, iM12367VOXoBRSAa, m12380AaYbLdHgwGPDjtfZ(i4, r1, iM12367VOXoBRSAa, iM8236EcrQTnpuWeU3, iM8236EcrQTnpuWeU4));
                } else if (r1 == 87 && iM12367VOXoBRSAa == 88 && iM8236EcrQTnpuWeU3 == 88 && (i4 == 2 || iM8236EcrQTnpuWeU4 == 88)) {
                    parcelableM12383qkFVOXoBRSAaY = m12369lCixm(parsableByteArray2, iM12367VOXoBRSAa);
                } else if (r1 == 87) {
                    parcelableM12383qkFVOXoBRSAaY = m12374ixm(parsableByteArray2, iM12367VOXoBRSAa, m12380AaYbLdHgwGPDjtfZ(i4, r1, iM12367VOXoBRSAa, iM8236EcrQTnpuWeU3, iM8236EcrQTnpuWeU4));
                } else {
                    if (r1 != 80 || iM12367VOXoBRSAa != 82 || iM8236EcrQTnpuWeU3 != 73 || iM8236EcrQTnpuWeU4 != 86) {
                        if (r1 == 71 && iM12367VOXoBRSAa == 69 && iM8236EcrQTnpuWeU3 == 79 && (iM8236EcrQTnpuWeU4 == 66 || i4 == 2)) {
                            parcelableM12383qkFVOXoBRSAaY = m12362DjtfZs(parsableByteArray2, iM12367VOXoBRSAa);
                        } else {
                            th = null;
                            try {
                                if (i4 != 2 ? r1 == 65 && iM12367VOXoBRSAa == 80 && iM8236EcrQTnpuWeU3 == 73 && iM8236EcrQTnpuWeU4 == 67 : r1 == 80 && iM12367VOXoBRSAa == 73 && iM8236EcrQTnpuWeU3 == 67) {
                                    parcelableM12383qkFVOXoBRSAaY = m12381jtfZsNJMlC(parsableByteArray2, iM12367VOXoBRSAa, i4);
                                } else {
                                    if (r1 != 67 || iM12367VOXoBRSAa != 79 || iM8236EcrQTnpuWeU3 != 77 || (iM8236EcrQTnpuWeU4 != 77 && i4 != 2)) {
                                        if (r1 == 67 && iM12367VOXoBRSAa == 72 && iM8236EcrQTnpuWeU3 == 65 && iM8236EcrQTnpuWeU4 == 80) {
                                            r1 = r1;
                                            iM12367VOXoBRSAa = iM12367VOXoBRSAa;
                                            iM8236EcrQTnpuWeU4 = iM8236EcrQTnpuWeU4;
                                            iM12367VOXoBRSAa = iM12367VOXoBRSAa;
                                            i3 = iM8236EcrQTnpuWeU3;
                                            try {
                                                parcelableM12383qkFVOXoBRSAaY = m12377puWeUzyhK(parsableByteArray2, iM12367VOXoBRSAa, i4, z, i2, framePredicate);
                                                i4 = i;
                                                r1 = parsableByteArray;
                                            } catch (Exception e) {
                                                e = e;
                                                i4 = i;
                                                r3 = parsableByteArray;
                                                r9 = r1;
                                                r3.m8246x6428a58a(iM8264jtfZsNJMlC);
                                                r12 = th;
                                                r10 = r9;
                                            } catch (OutOfMemoryError e2) {
                                                e = e2;
                                                i4 = i;
                                                r3 = parsableByteArray;
                                                r9 = r1;
                                                r3.m8246x6428a58a(iM8264jtfZsNJMlC);
                                                r12 = th;
                                                r10 = r9;
                                            } catch (Throwable th2) {
                                                th = th2;
                                                r2 = parsableByteArray;
                                                r2.m8246x6428a58a(iM8264jtfZsNJMlC);
                                                throw th;
                                            }
                                        } else {
                                            r1 = r1;
                                            iM12367VOXoBRSAa = iM12367VOXoBRSAa;
                                            iM8236EcrQTnpuWeU4 = iM8236EcrQTnpuWeU4;
                                            iM12367VOXoBRSAa = iM12367VOXoBRSAa;
                                            i3 = iM8236EcrQTnpuWeU3;
                                            try {
                                                if (r1 == 67 && iM12367VOXoBRSAa == 84 && i3 == 79 && iM8236EcrQTnpuWeU4 == 67) {
                                                    i4 = i;
                                                    ParsableByteArray parsableByteArray3 = parsableByteArray;
                                                    parcelableM12383qkFVOXoBRSAaY = m12366lCixm(parsableByteArray3, iM12367VOXoBRSAa, i4, z, i2, framePredicate);
                                                    r1 = parsableByteArray3;
                                                } else {
                                                    i4 = i;
                                                    ParsableByteArray parsableByteArray4 = parsableByteArray;
                                                    if (r1 == 77 && iM12367VOXoBRSAa == 76 && i3 == 76 && iM8236EcrQTnpuWeU4 == 84) {
                                                        parcelableM12383qkFVOXoBRSAaY = m12379zyhKq(parsableByteArray4, iM12367VOXoBRSAa);
                                                        r1 = parsableByteArray4;
                                                    } else {
                                                        parcelableM12383qkFVOXoBRSAaY = m12383qkFVOXoBRSAaY(parsableByteArray4, iM12367VOXoBRSAa, m12380AaYbLdHgwGPDjtfZ(i4, r1, iM12367VOXoBRSAa, i3, iM8236EcrQTnpuWeU4));
                                                        r1 = parsableByteArray4;
                                                    }
                                                }
                                            } catch (Exception e3) {
                                                e = e3;
                                                r3 = r1;
                                                r9 = r1;
                                                r3.m8246x6428a58a(iM8264jtfZsNJMlC);
                                                r12 = th;
                                                r10 = r9;
                                            } catch (OutOfMemoryError e4) {
                                                e = e4;
                                                r3 = r1;
                                                r9 = r1;
                                                r3.m8246x6428a58a(iM8264jtfZsNJMlC);
                                                r12 = th;
                                                r10 = r9;
                                            } catch (Throwable th3) {
                                                th = th3;
                                                r2 = r1;
                                                r2.m8246x6428a58a(iM8264jtfZsNJMlC);
                                                throw th;
                                            }
                                        }
                                        if (r12 == 0) {
                                            Log.m8164lCixm("Id3Decoder", "Failed to decode frame: id=" + m12380AaYbLdHgwGPDjtfZ(i4, r10, iM12367VOXoBRSAa, i3, iM8236EcrQTnpuWeU4) + ", frameSize=" + iM12367VOXoBRSAa, e);
                                        }
                                        return r12;
                                    }
                                    parcelableM12383qkFVOXoBRSAaY = m12364fZsNJMl(parsableByteArray2, iM12367VOXoBRSAa);
                                }
                                r1 = parsableByteArray2;
                                iM12367VOXoBRSAa = iM12367VOXoBRSAa;
                                r1 = r1;
                                i3 = iM8236EcrQTnpuWeU3;
                            } catch (Exception e5) {
                                e = e5;
                                r8 = r1;
                                iM12367VOXoBRSAa = iM12367VOXoBRSAa;
                                i3 = iM8236EcrQTnpuWeU3;
                                r3 = parsableByteArray2;
                                r9 = r8;
                                r3.m8246x6428a58a(iM8264jtfZsNJMlC);
                                r12 = th;
                                r10 = r9;
                                if (r12 == 0) {
                                    Log.m8164lCixm("Id3Decoder", "Failed to decode frame: id=" + m12380AaYbLdHgwGPDjtfZ(i4, r10, iM12367VOXoBRSAa, i3, iM8236EcrQTnpuWeU4) + ", frameSize=" + iM12367VOXoBRSAa, e);
                                }
                                return r12;
                            } catch (OutOfMemoryError e6) {
                                e = e6;
                                r8 = r1;
                                iM12367VOXoBRSAa = iM12367VOXoBRSAa;
                                i3 = iM8236EcrQTnpuWeU3;
                                r3 = parsableByteArray2;
                                r9 = r8;
                                r3.m8246x6428a58a(iM8264jtfZsNJMlC);
                                r12 = th;
                                r10 = r9;
                                if (r12 == 0) {
                                    Log.m8164lCixm("Id3Decoder", "Failed to decode frame: id=" + m12380AaYbLdHgwGPDjtfZ(i4, r10, iM12367VOXoBRSAa, i3, iM8236EcrQTnpuWeU4) + ", frameSize=" + iM12367VOXoBRSAa, e);
                                }
                                return r12;
                            }
                        }
                        r1.m8246x6428a58a(iM8264jtfZsNJMlC);
                        r12 = parcelableM12383qkFVOXoBRSAaY;
                        e = th;
                        r10 = r1;
                        if (r12 == 0) {
                            Log.m8164lCixm("Id3Decoder", "Failed to decode frame: id=" + m12380AaYbLdHgwGPDjtfZ(i4, r10, iM12367VOXoBRSAa, i3, iM8236EcrQTnpuWeU4) + ", frameSize=" + iM12367VOXoBRSAa, e);
                        }
                        return r12;
                    }
                    parcelableM12383qkFVOXoBRSAaY = m12372RSAaYbLdHgwGP(parsableByteArray2, iM12367VOXoBRSAa);
                }
                r1 = parsableByteArray2;
                iM12367VOXoBRSAa = iM12367VOXoBRSAa;
                th = null;
                r1 = r1;
                i3 = iM8236EcrQTnpuWeU3;
                r1.m8246x6428a58a(iM8264jtfZsNJMlC);
                r12 = parcelableM12383qkFVOXoBRSAaY;
                e = th;
                r10 = r1;
            } catch (Throwable th4) {
                th = th4;
                r2 = parsableByteArray2;
            }
        } catch (Exception e7) {
            e = e7;
            r8 = r1;
            iM12367VOXoBRSAa = iM12367VOXoBRSAa;
            th = null;
            i3 = iM8236EcrQTnpuWeU3;
            r3 = parsableByteArray2;
            r9 = r8;
            r3.m8246x6428a58a(iM8264jtfZsNJMlC);
            r12 = th;
            r10 = r9;
            if (r12 == 0) {
                Log.m8164lCixm("Id3Decoder", "Failed to decode frame: id=" + m12380AaYbLdHgwGPDjtfZ(i4, r10, iM12367VOXoBRSAa, i3, iM8236EcrQTnpuWeU4) + ", frameSize=" + iM12367VOXoBRSAa, e);
            }
            return r12;
        } catch (OutOfMemoryError e8) {
            e = e8;
            r8 = r1;
            iM12367VOXoBRSAa = iM12367VOXoBRSAa;
            th = null;
            i3 = iM8236EcrQTnpuWeU3;
            r3 = parsableByteArray2;
            r9 = r8;
            r3.m8246x6428a58a(iM8264jtfZsNJMlC);
            r12 = th;
            r10 = r9;
            if (r12 == 0) {
                Log.m8164lCixm("Id3Decoder", "Failed to decode frame: id=" + m12380AaYbLdHgwGPDjtfZ(i4, r10, iM12367VOXoBRSAa, i3, iM8236EcrQTnpuWeU4) + ", frameSize=" + iM12367VOXoBRSAa, e);
            }
            return r12;
        }
        if (r12 == 0) {
            Log.m8164lCixm("Id3Decoder", "Failed to decode frame: id=" + m12380AaYbLdHgwGPDjtfZ(i4, r10, iM12367VOXoBRSAa, i3, iM8236EcrQTnpuWeU4) + ", frameSize=" + iM12367VOXoBRSAa, e);
        }
        return r12;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public static MlltFrame m12379zyhKq(ParsableByteArray parsableByteArray, int i) {
        int iM8233OXoBRS = parsableByteArray.m8233OXoBRS();
        int iM8242eUzyhK = parsableByteArray.m8242eUzyhK();
        int iM8242eUzyhK2 = parsableByteArray.m8242eUzyhK();
        int iM8236EcrQTnpuWeU = parsableByteArray.m8236EcrQTnpuWeU();
        int iM8236EcrQTnpuWeU2 = parsableByteArray.m8236EcrQTnpuWeU();
        ParsableBitArray parsableBitArray = new ParsableBitArray();
        parsableBitArray.m8215qkFVOXoB(parsableByteArray);
        int i2 = ((i - 10) * 8) / (iM8236EcrQTnpuWeU + iM8236EcrQTnpuWeU2);
        int[] iArr = new int[i2];
        int[] iArr2 = new int[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            int iM8217puWeUzyhK = parsableBitArray.m8217puWeUzyhK(iM8236EcrQTnpuWeU);
            int iM8217puWeUzyhK2 = parsableBitArray.m8217puWeUzyhK(iM8236EcrQTnpuWeU2);
            iArr[i3] = iM8217puWeUzyhK;
            iArr2[i3] = iM8217puWeUzyhK2;
        }
        return new MlltFrame(iM8233OXoBRS, iM8242eUzyhK, iM8242eUzyhK2, iArr, iArr2);
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public static String m12380AaYbLdHgwGPDjtfZ(int i, int i2, int i3, int i4, int i5) {
        return i == 2 ? String.format(Locale.US, "%c%c%c", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)) : String.format(Locale.US, "%c%c%c%c", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5));
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static ApicFrame m12381jtfZsNJMlC(ParsableByteArray parsableByteArray, int i, int i2) {
        int iM12376EcrQTnpuWeUz;
        String str;
        int iM8236EcrQTnpuWeU = parsableByteArray.m8236EcrQTnpuWeU();
        Charset charsetM12370sNJMlCixm = m12370sNJMlCixm(iM8236EcrQTnpuWeU);
        int i3 = i - 1;
        byte[] bArr = new byte[i3];
        parsableByteArray.m8227DjtfZs(bArr, 0, i3);
        if (i2 == 2) {
            str = "image/" + AbstractC2286hKqkFVOXoB.m25456oBRSAaY(new String(bArr, 0, 3, AbstractC2498yhKqkFVOX.f23467EcrQTnpuWeUzy));
            if ("image/jpg".equals(str)) {
                str = "image/jpeg";
            }
            iM12376EcrQTnpuWeUz = 2;
        } else {
            iM12376EcrQTnpuWeUz = m12376EcrQTnpuWeUz(bArr, 0);
            String strM25456oBRSAaY = AbstractC2286hKqkFVOXoB.m25456oBRSAaY(new String(bArr, 0, iM12376EcrQTnpuWeUz, AbstractC2498yhKqkFVOX.f23467EcrQTnpuWeUzy));
            if (strM25456oBRSAaY.indexOf(47) == -1) {
                str = "image/" + strM25456oBRSAaY;
            } else {
                str = strM25456oBRSAaY;
            }
        }
        int i4 = bArr[iM12376EcrQTnpuWeUz + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int i5 = iM12376EcrQTnpuWeUz + 2;
        int iM12386hKqkFVOX = m12386hKqkFVOX(bArr, i5, iM8236EcrQTnpuWeU);
        return new ApicFrame(str, new String(bArr, i5, iM12386hKqkFVOX - i5, charsetM12370sNJMlCixm), i4, m12363RSAaYb(bArr, iM12386hKqkFVOX + m12382xm(iM8236EcrQTnpuWeU), i3));
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public static int m12382xm(int i) {
        return (i == 0 || i == 3) ? 1 : 2;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static BinaryFrame m12383qkFVOXoBRSAaY(ParsableByteArray parsableByteArray, int i, String str) {
        byte[] bArr = new byte[i];
        parsableByteArray.m8227DjtfZs(bArr, 0, i);
        return new BinaryFrame(str, bArr);
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public static TnpuWeUzyhK m12384OXoBRSAaYbL(byte[] bArr, int i, int i2) {
        if (i2 >= bArr.length) {
            return TnpuWeUzyhK.m22172hKqkFVOX("");
        }
        TnpuWeUzyhK.zyhKqkFVOX zyhkqkfvoxM22160EcrQTnpuWeU = TnpuWeUzyhK.m22160EcrQTnpuWeU();
        int iM12386hKqkFVOX = m12386hKqkFVOX(bArr, i2, i);
        while (i2 < iM12386hKqkFVOX) {
            zyhkqkfvoxM22160EcrQTnpuWeU.mo22182zyhKqkFVOX(new String(bArr, i2, iM12386hKqkFVOX - i2, m12370sNJMlCixm(i)));
            i2 = m12382xm(i) + iM12386hKqkFVOX;
            iM12386hKqkFVOX = m12386hKqkFVOX(bArr, i2, i);
        }
        TnpuWeUzyhK tnpuWeUzyhKM22183YbLdHgwGPDjtfZsN = zyhkqkfvoxM22160EcrQTnpuWeU.m22183YbLdHgwGPDjtfZsN();
        return tnpuWeUzyhKM22183YbLdHgwGPDjtfZsN.isEmpty() ? TnpuWeUzyhK.m22172hKqkFVOX("") : tnpuWeUzyhKM22183YbLdHgwGPDjtfZsN;
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public static TextInformationFrame m12385zyhKqkFVOX(ParsableByteArray parsableByteArray, int i, String str) {
        if (i < 1) {
            return null;
        }
        int iM8236EcrQTnpuWeU = parsableByteArray.m8236EcrQTnpuWeU();
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        parsableByteArray.m8227DjtfZs(bArr, 0, i2);
        return new TextInformationFrame(str, null, m12384OXoBRSAaYbL(bArr, iM8236EcrQTnpuWeU, 0));
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public static int m12386hKqkFVOX(byte[] bArr, int i, int i2) {
        int iM12376EcrQTnpuWeUz = m12376EcrQTnpuWeUz(bArr, i);
        if (i2 == 0 || i2 == 3) {
            return iM12376EcrQTnpuWeUz;
        }
        while (iM12376EcrQTnpuWeUz < bArr.length - 1) {
            if ((iM12376EcrQTnpuWeUz - i) % 2 == 0 && bArr[iM12376EcrQTnpuWeUz + 1] == 0) {
                return iM12376EcrQTnpuWeUz;
            }
            iM12376EcrQTnpuWeUz = m12376EcrQTnpuWeUz(bArr, iM12376EcrQTnpuWeUz + 1);
        }
        return bArr.length;
    }

    @Override // androidx.media3.extractor.metadata.SimpleMetadataDecoder
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public Metadata mo12330EcrQTnpuWeUzy(MetadataInputBuffer metadataInputBuffer, ByteBuffer byteBuffer) {
        return m12387oBRSAaY(byteBuffer.array(), byteBuffer.limit());
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public Metadata m12387oBRSAaY(byte[] bArr, int i) throws Throwable {
        ArrayList arrayList = new ArrayList();
        ParsableByteArray parsableByteArray = new ParsableByteArray(bArr, i);
        Id3Header id3HeaderM12373qkFVOXoB = m12373qkFVOXoB(parsableByteArray);
        if (id3HeaderM12373qkFVOXoB == null) {
            return null;
        }
        int iM8264jtfZsNJMlC = parsableByteArray.m8264jtfZsNJMlC();
        int i2 = id3HeaderM12373qkFVOXoB.f12129zyhKqkFVOX == 2 ? 6 : 10;
        int iM12367VOXoBRSAa = id3HeaderM12373qkFVOXoB.f12128ixm;
        if (id3HeaderM12373qkFVOXoB.f12127EcrQTnpuWeUzy) {
            iM12367VOXoBRSAa = m12367VOXoBRSAa(parsableByteArray, id3HeaderM12373qkFVOXoB.f12128ixm);
        }
        parsableByteArray.m8271Cixm(iM8264jtfZsNJMlC + iM12367VOXoBRSAa);
        boolean z = false;
        if (!m12368RSAaY(parsableByteArray, id3HeaderM12373qkFVOXoB.f12129zyhKqkFVOX, i2, false)) {
            if (id3HeaderM12373qkFVOXoB.f12129zyhKqkFVOX != 4 || !m12368RSAaY(parsableByteArray, 4, i2, true)) {
                Log.m8166puWeUzyhK("Id3Decoder", "Failed to validate ID3 tag with majorVersion=" + id3HeaderM12373qkFVOXoB.f12129zyhKqkFVOX);
                return null;
            }
            z = true;
        }
        while (parsableByteArray.m8258zyhKqkFVOX() >= i2) {
            Id3Frame id3FrameM12378YbLdHgwGPDjtfZsN = m12378YbLdHgwGPDjtfZsN(id3HeaderM12373qkFVOXoB.f12129zyhKqkFVOX, parsableByteArray, z, i2, this.f12126zyhKqkFVOX);
            if (id3FrameM12378YbLdHgwGPDjtfZsN != null) {
                arrayList.add(id3FrameM12378YbLdHgwGPDjtfZsN);
            }
        }
        return new Metadata(arrayList);
    }

    public Id3Decoder(FramePredicate framePredicate) {
        this.f12126zyhKqkFVOX = framePredicate;
    }
}
