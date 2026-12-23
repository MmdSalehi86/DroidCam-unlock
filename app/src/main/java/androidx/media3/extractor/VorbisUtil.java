package androidx.media3.extractor;

import android.util.Base64;
import androidx.media3.common.Metadata;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.metadata.flac.PictureFrame;
import androidx.media3.extractor.metadata.vorbis.VorbisComment;
import com.dev47apps.obsdroidcam.TnpuWeUzyhK;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class VorbisUtil {

    public static final class CommentHeader {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final String[] f11903EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final int f11904ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final String f11905zyhKqkFVOX;

        public CommentHeader(String str, String[] strArr, int i) {
            this.f11905zyhKqkFVOX = str;
            this.f11903EcrQTnpuWeUzy = strArr;
            this.f11904ixm = i;
        }
    }

    public static final class Mode {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final int f11906EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final int f11907RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final int f11908ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final boolean f11909zyhKqkFVOX;

        public Mode(boolean z, int i, int i2, int i3) {
            this.f11909zyhKqkFVOX = z;
            this.f11906EcrQTnpuWeUzy = i;
            this.f11908ixm = i2;
            this.f11907RSAaYb = i3;
        }
    }

    public static final class VorbisIdHeader {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final int f11910EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final int f11911RSAaYb;

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public final byte[] f11912fZsNJMl;

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public final boolean f11913lCixm;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final int f11914ixm;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public final int f11915puWeUzyhK;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final int f11916zyhKqkFVOX;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public final int f11917jtfZsNJMlC;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public final int f11918qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final int f11919oBRSAaY;

        public VorbisIdHeader(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z, byte[] bArr) {
            this.f11916zyhKqkFVOX = i;
            this.f11910EcrQTnpuWeUzy = i2;
            this.f11914ixm = i3;
            this.f11911RSAaYb = i4;
            this.f11919oBRSAaY = i5;
            this.f11917jtfZsNJMlC = i6;
            this.f11918qkFVOXoBRSAaY = i7;
            this.f11915puWeUzyhK = i8;
            this.f11913lCixm = z;
            this.f11912fZsNJMl = bArr;
        }
    }

    private VorbisUtil() {
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static int m12204EcrQTnpuWeUzy(int i) {
        int i2 = 0;
        while (i > 0) {
            i2++;
            i >>>= 1;
        }
        return i2;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static VorbisIdHeader m12205DjtfZs(ParsableByteArray parsableByteArray) throws ParserException {
        m12209RSAaYbLdHgwGP(1, parsableByteArray, false);
        int iM8274hKqkFVOX = parsableByteArray.m8274hKqkFVOX();
        int iM8236EcrQTnpuWeU = parsableByteArray.m8236EcrQTnpuWeU();
        int iM8274hKqkFVOX2 = parsableByteArray.m8274hKqkFVOX();
        int iM8241lCixm = parsableByteArray.m8241lCixm();
        if (iM8241lCixm <= 0) {
            iM8241lCixm = -1;
        }
        int iM8241lCixm2 = parsableByteArray.m8241lCixm();
        if (iM8241lCixm2 <= 0) {
            iM8241lCixm2 = -1;
        }
        int iM8241lCixm3 = parsableByteArray.m8241lCixm();
        if (iM8241lCixm3 <= 0) {
            iM8241lCixm3 = -1;
        }
        int iM8236EcrQTnpuWeU2 = parsableByteArray.m8236EcrQTnpuWeU();
        return new VorbisIdHeader(iM8274hKqkFVOX, iM8236EcrQTnpuWeU, iM8274hKqkFVOX2, iM8241lCixm, iM8241lCixm2, iM8241lCixm3, (int) Math.pow(2.0d, iM8236EcrQTnpuWeU2 & 15), (int) Math.pow(2.0d, (iM8236EcrQTnpuWeU2 & 240) >> 4), (parsableByteArray.m8236EcrQTnpuWeU() & 1) > 0, Arrays.copyOf(parsableByteArray.m8269oBRSAaY(), parsableByteArray.m8266qkFVOXoBRSAaY()));
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static Metadata m12206RSAaYb(List list) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            String str = (String) list.get(i);
            String[] strArrM8407sNJMlCi = Util.m8407sNJMlCi(str, "=");
            if (strArrM8407sNJMlCi.length != 2) {
                Log.m8166puWeUzyhK("VorbisUtil", "Failed to parse Vorbis comment: " + str);
            } else if (strArrM8407sNJMlCi[0].equals("METADATA_BLOCK_PICTURE")) {
                try {
                    arrayList.add(PictureFrame.m12339zyhKqkFVOX(new ParsableByteArray(Base64.decode(strArrM8407sNJMlCi[1], 0))));
                } catch (RuntimeException e) {
                    Log.m8164lCixm("VorbisUtil", "Failed to parse vorbis picture", e);
                }
            } else {
                arrayList.add(new VorbisComment(strArrM8407sNJMlCi[0], strArrM8407sNJMlCi[1]));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new Metadata(arrayList);
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static CommentHeader m12207fZsNJMl(ParsableByteArray parsableByteArray) {
        return m12214YbLdHgwGPDjtfZsN(parsableByteArray, true, true);
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static void m12208lCixm(VorbisBitArray vorbisBitArray) throws ParserException {
        int iM12200RSAaYb = vorbisBitArray.m12200RSAaYb(6) + 1;
        for (int i = 0; i < iM12200RSAaYb; i++) {
            if (vorbisBitArray.m12200RSAaYb(16) > 2) {
                throw ParserException.m7662zyhKqkFVOX("residueType greater than 2 is not decodable", null);
            }
            vorbisBitArray.m12203oBRSAaY(24);
            vorbisBitArray.m12203oBRSAaY(24);
            vorbisBitArray.m12203oBRSAaY(24);
            int iM12200RSAaYb2 = vorbisBitArray.m12200RSAaYb(6) + 1;
            vorbisBitArray.m12203oBRSAaY(8);
            int[] iArr = new int[iM12200RSAaYb2];
            for (int i2 = 0; i2 < iM12200RSAaYb2; i2++) {
                iArr[i2] = ((vorbisBitArray.m12201ixm() ? vorbisBitArray.m12200RSAaYb(5) : 0) * 8) + vorbisBitArray.m12200RSAaYb(3);
            }
            for (int i3 = 0; i3 < iM12200RSAaYb2; i3++) {
                for (int i4 = 0; i4 < 8; i4++) {
                    if ((iArr[i3] & (1 << i4)) != 0) {
                        vorbisBitArray.m12203oBRSAaY(8);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public static boolean m12209RSAaYbLdHgwGP(int i, ParsableByteArray parsableByteArray, boolean z) throws ParserException {
        if (parsableByteArray.m8258zyhKqkFVOX() < 7) {
            if (z) {
                return false;
            }
            throw ParserException.m7662zyhKqkFVOX("too short header: " + parsableByteArray.m8258zyhKqkFVOX(), null);
        }
        if (parsableByteArray.m8236EcrQTnpuWeU() != i) {
            if (z) {
                return false;
            }
            throw ParserException.m7662zyhKqkFVOX("expected header type " + Integer.toHexString(i), null);
        }
        if (parsableByteArray.m8236EcrQTnpuWeU() == 118 && parsableByteArray.m8236EcrQTnpuWeU() == 111 && parsableByteArray.m8236EcrQTnpuWeU() == 114 && parsableByteArray.m8236EcrQTnpuWeU() == 98 && parsableByteArray.m8236EcrQTnpuWeU() == 105 && parsableByteArray.m8236EcrQTnpuWeU() == 115) {
            return true;
        }
        if (z) {
            return false;
        }
        throw ParserException.m7662zyhKqkFVOX("expected characters 'vorbis'", null);
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static Mode[] m12210qkFVOXoB(ParsableByteArray parsableByteArray, int i) throws ParserException {
        m12209RSAaYbLdHgwGP(5, parsableByteArray, false);
        int iM8236EcrQTnpuWeU = parsableByteArray.m8236EcrQTnpuWeU() + 1;
        VorbisBitArray vorbisBitArray = new VorbisBitArray(parsableByteArray.m8269oBRSAaY());
        vorbisBitArray.m12203oBRSAaY(parsableByteArray.m8264jtfZsNJMlC() * 8);
        for (int i2 = 0; i2 < iM8236EcrQTnpuWeU; i2++) {
            m12215zyhKq(vorbisBitArray);
        }
        int iM12200RSAaYb = vorbisBitArray.m12200RSAaYb(6) + 1;
        for (int i3 = 0; i3 < iM12200RSAaYb; i3++) {
            if (vorbisBitArray.m12200RSAaYb(16) != 0) {
                throw ParserException.m7662zyhKqkFVOX("placeholder of time domain transforms not zeroed out", null);
            }
        }
        m12216jtfZsNJMlC(vorbisBitArray);
        m12208lCixm(vorbisBitArray);
        m12217qkFVOXoBRSAaY(i, vorbisBitArray);
        Mode[] modeArrM12212puWeUzyhK = m12212puWeUzyhK(vorbisBitArray);
        if (vorbisBitArray.m12201ixm()) {
            return modeArrM12212puWeUzyhK;
        }
        throw ParserException.m7662zyhKqkFVOX("framing bit after modes not set as expected", null);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static long m12211ixm(long j, long j2) {
        return (long) Math.floor(Math.pow(j, 1.0d / j2));
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static Mode[] m12212puWeUzyhK(VorbisBitArray vorbisBitArray) {
        int iM12200RSAaYb = vorbisBitArray.m12200RSAaYb(6) + 1;
        Mode[] modeArr = new Mode[iM12200RSAaYb];
        for (int i = 0; i < iM12200RSAaYb; i++) {
            modeArr[i] = new Mode(vorbisBitArray.m12201ixm(), vorbisBitArray.m12200RSAaYb(16), vorbisBitArray.m12200RSAaYb(16), vorbisBitArray.m12200RSAaYb(8));
        }
        return modeArr;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static int[] m12213zyhKqkFVOX(int i) {
        if (i == 3) {
            return new int[]{0, 2, 1};
        }
        if (i == 5) {
            return new int[]{0, 2, 1, 3, 4};
        }
        if (i == 6) {
            return new int[]{0, 2, 1, 5, 3, 4};
        }
        if (i == 7) {
            return new int[]{0, 2, 1, 6, 5, 3, 4};
        }
        if (i != 8) {
            return null;
        }
        return new int[]{0, 2, 1, 7, 5, 6, 3, 4};
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static CommentHeader m12214YbLdHgwGPDjtfZsN(ParsableByteArray parsableByteArray, boolean z, boolean z2) throws ParserException {
        if (z) {
            m12209RSAaYbLdHgwGP(3, parsableByteArray, false);
        }
        String strM8240zyhKqkFVO = parsableByteArray.m8240zyhKqkFVO((int) parsableByteArray.m8263AaYbLdHgwGPDjtfZ());
        int length = strM8240zyhKqkFVO.length();
        long jM8263AaYbLdHgwGPDjtfZ = parsableByteArray.m8263AaYbLdHgwGPDjtfZ();
        String[] strArr = new String[(int) jM8263AaYbLdHgwGPDjtfZ];
        int length2 = length + 15;
        for (int i = 0; i < jM8263AaYbLdHgwGPDjtfZ; i++) {
            String strM8240zyhKqkFVO2 = parsableByteArray.m8240zyhKqkFVO((int) parsableByteArray.m8263AaYbLdHgwGPDjtfZ());
            strArr[i] = strM8240zyhKqkFVO2;
            length2 = length2 + 4 + strM8240zyhKqkFVO2.length();
        }
        if (z2 && (parsableByteArray.m8236EcrQTnpuWeU() & 1) == 0) {
            throw ParserException.m7662zyhKqkFVOX("framing bit expected to be set", null);
        }
        return new CommentHeader(strM8240zyhKqkFVO, strArr, length2 + 1);
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public static void m12215zyhKq(VorbisBitArray vorbisBitArray) throws ParserException {
        long jM12211ixm;
        if (vorbisBitArray.m12200RSAaYb(24) != 5653314) {
            throw ParserException.m7662zyhKqkFVOX("expected code book to start with [0x56, 0x43, 0x42] at " + vorbisBitArray.m12199EcrQTnpuWeUzy(), null);
        }
        int iM12200RSAaYb = vorbisBitArray.m12200RSAaYb(16);
        int iM12200RSAaYb2 = vorbisBitArray.m12200RSAaYb(24);
        int iM12200RSAaYb3 = 0;
        if (vorbisBitArray.m12201ixm()) {
            vorbisBitArray.m12203oBRSAaY(5);
            while (iM12200RSAaYb3 < iM12200RSAaYb2) {
                iM12200RSAaYb3 += vorbisBitArray.m12200RSAaYb(m12204EcrQTnpuWeUzy(iM12200RSAaYb2 - iM12200RSAaYb3));
            }
        } else {
            boolean zM12201ixm = vorbisBitArray.m12201ixm();
            while (iM12200RSAaYb3 < iM12200RSAaYb2) {
                if (!zM12201ixm) {
                    vorbisBitArray.m12203oBRSAaY(5);
                } else if (vorbisBitArray.m12201ixm()) {
                    vorbisBitArray.m12203oBRSAaY(5);
                }
                iM12200RSAaYb3++;
            }
        }
        int iM12200RSAaYb4 = vorbisBitArray.m12200RSAaYb(4);
        if (iM12200RSAaYb4 > 2) {
            throw ParserException.m7662zyhKqkFVOX("lookup type greater than 2 not decodable: " + iM12200RSAaYb4, null);
        }
        if (iM12200RSAaYb4 == 1 || iM12200RSAaYb4 == 2) {
            vorbisBitArray.m12203oBRSAaY(32);
            vorbisBitArray.m12203oBRSAaY(32);
            int iM12200RSAaYb5 = vorbisBitArray.m12200RSAaYb(4) + 1;
            vorbisBitArray.m12203oBRSAaY(1);
            if (iM12200RSAaYb4 == 1) {
                jM12211ixm = iM12200RSAaYb != 0 ? m12211ixm(iM12200RSAaYb2, iM12200RSAaYb) : 0L;
            } else {
                jM12211ixm = ((long) iM12200RSAaYb) * ((long) iM12200RSAaYb2);
            }
            vorbisBitArray.m12203oBRSAaY((int) (jM12211ixm * ((long) iM12200RSAaYb5)));
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static void m12216jtfZsNJMlC(VorbisBitArray vorbisBitArray) throws ParserException {
        int iM12200RSAaYb = vorbisBitArray.m12200RSAaYb(6) + 1;
        for (int i = 0; i < iM12200RSAaYb; i++) {
            int iM12200RSAaYb2 = vorbisBitArray.m12200RSAaYb(16);
            if (iM12200RSAaYb2 == 0) {
                vorbisBitArray.m12203oBRSAaY(8);
                vorbisBitArray.m12203oBRSAaY(16);
                vorbisBitArray.m12203oBRSAaY(16);
                vorbisBitArray.m12203oBRSAaY(6);
                vorbisBitArray.m12203oBRSAaY(8);
                int iM12200RSAaYb3 = vorbisBitArray.m12200RSAaYb(4) + 1;
                for (int i2 = 0; i2 < iM12200RSAaYb3; i2++) {
                    vorbisBitArray.m12203oBRSAaY(8);
                }
            } else {
                if (iM12200RSAaYb2 != 1) {
                    throw ParserException.m7662zyhKqkFVOX("floor type greater than 1 not decodable: " + iM12200RSAaYb2, null);
                }
                int iM12200RSAaYb4 = vorbisBitArray.m12200RSAaYb(5);
                int[] iArr = new int[iM12200RSAaYb4];
                int i3 = -1;
                for (int i4 = 0; i4 < iM12200RSAaYb4; i4++) {
                    int iM12200RSAaYb5 = vorbisBitArray.m12200RSAaYb(4);
                    iArr[i4] = iM12200RSAaYb5;
                    if (iM12200RSAaYb5 > i3) {
                        i3 = iM12200RSAaYb5;
                    }
                }
                int i5 = i3 + 1;
                int[] iArr2 = new int[i5];
                for (int i6 = 0; i6 < i5; i6++) {
                    iArr2[i6] = vorbisBitArray.m12200RSAaYb(3) + 1;
                    int iM12200RSAaYb6 = vorbisBitArray.m12200RSAaYb(2);
                    if (iM12200RSAaYb6 > 0) {
                        vorbisBitArray.m12203oBRSAaY(8);
                    }
                    for (int i7 = 0; i7 < (1 << iM12200RSAaYb6); i7++) {
                        vorbisBitArray.m12203oBRSAaY(8);
                    }
                }
                vorbisBitArray.m12203oBRSAaY(2);
                int iM12200RSAaYb7 = vorbisBitArray.m12200RSAaYb(4);
                int i8 = 0;
                int i9 = 0;
                for (int i10 = 0; i10 < iM12200RSAaYb4; i10++) {
                    i8 += iArr2[iArr[i10]];
                    while (i9 < i8) {
                        vorbisBitArray.m12203oBRSAaY(iM12200RSAaYb7);
                        i9++;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static void m12217qkFVOXoBRSAaY(int i, VorbisBitArray vorbisBitArray) throws ParserException {
        int iM12200RSAaYb = vorbisBitArray.m12200RSAaYb(6) + 1;
        for (int i2 = 0; i2 < iM12200RSAaYb; i2++) {
            int iM12200RSAaYb2 = vorbisBitArray.m12200RSAaYb(16);
            if (iM12200RSAaYb2 != 0) {
                Log.m8165ixm("VorbisUtil", "mapping type other than 0 not supported: " + iM12200RSAaYb2);
            } else {
                int iM12200RSAaYb3 = vorbisBitArray.m12201ixm() ? vorbisBitArray.m12200RSAaYb(4) + 1 : 1;
                if (vorbisBitArray.m12201ixm()) {
                    int iM12200RSAaYb4 = vorbisBitArray.m12200RSAaYb(8) + 1;
                    for (int i3 = 0; i3 < iM12200RSAaYb4; i3++) {
                        int i4 = i - 1;
                        vorbisBitArray.m12203oBRSAaY(m12204EcrQTnpuWeUzy(i4));
                        vorbisBitArray.m12203oBRSAaY(m12204EcrQTnpuWeUzy(i4));
                    }
                }
                if (vorbisBitArray.m12200RSAaYb(2) != 0) {
                    throw ParserException.m7662zyhKqkFVOX("to reserved bits must be zero after mapping coupling steps", null);
                }
                if (iM12200RSAaYb3 > 1) {
                    for (int i5 = 0; i5 < i; i5++) {
                        vorbisBitArray.m12203oBRSAaY(4);
                    }
                }
                for (int i6 = 0; i6 < iM12200RSAaYb3; i6++) {
                    vorbisBitArray.m12203oBRSAaY(8);
                    vorbisBitArray.m12203oBRSAaY(8);
                    vorbisBitArray.m12203oBRSAaY(8);
                }
            }
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static TnpuWeUzyhK m12218oBRSAaY(byte[] bArr) {
        ParsableByteArray parsableByteArray = new ParsableByteArray(bArr);
        parsableByteArray.m8261ixm(1);
        int i = 0;
        while (parsableByteArray.m8258zyhKqkFVOX() > 0 && parsableByteArray.m8230fZsNJMl() == 255) {
            i += 255;
            parsableByteArray.m8261ixm(1);
        }
        int iM8236EcrQTnpuWeU = i + parsableByteArray.m8236EcrQTnpuWeU();
        int i2 = 0;
        while (parsableByteArray.m8258zyhKqkFVOX() > 0 && parsableByteArray.m8230fZsNJMl() == 255) {
            i2 += 255;
            parsableByteArray.m8261ixm(1);
        }
        int iM8236EcrQTnpuWeU2 = i2 + parsableByteArray.m8236EcrQTnpuWeU();
        byte[] bArr2 = new byte[iM8236EcrQTnpuWeU];
        int iM8264jtfZsNJMlC = parsableByteArray.m8264jtfZsNJMlC();
        System.arraycopy(bArr, iM8264jtfZsNJMlC, bArr2, 0, iM8236EcrQTnpuWeU);
        int i3 = iM8264jtfZsNJMlC + iM8236EcrQTnpuWeU + iM8236EcrQTnpuWeU2;
        int length = bArr.length - i3;
        byte[] bArr3 = new byte[length];
        System.arraycopy(bArr, i3, bArr3, 0, length);
        return TnpuWeUzyhK.m22161VOXoBRSAa(bArr2, bArr3);
    }
}
