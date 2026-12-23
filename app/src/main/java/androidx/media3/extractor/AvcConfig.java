package androidx.media3.extractor;

import androidx.media3.common.ParserException;
import androidx.media3.common.util.CodecSpecificDataUtil;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.container.NalUnitUtil;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class AvcConfig {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final int f11718EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final String f11719DjtfZs;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final int f11720RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final int f11721fZsNJMl;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final int f11722lCixm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final int f11723ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final int f11724puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final List f11725zyhKqkFVOX;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final float f11726YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final int f11727jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final int f11728qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final int f11729oBRSAaY;

    public AvcConfig(List list, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, float f, String str) {
        this.f11725zyhKqkFVOX = list;
        this.f11718EcrQTnpuWeUzy = i;
        this.f11723ixm = i2;
        this.f11720RSAaYb = i3;
        this.f11729oBRSAaY = i4;
        this.f11727jtfZsNJMlC = i5;
        this.f11728qkFVOXoBRSAaY = i6;
        this.f11724puWeUzyhK = i7;
        this.f11722lCixm = i8;
        this.f11721fZsNJMl = i9;
        this.f11726YbLdHgwGPDjtfZsN = f;
        this.f11719DjtfZs = str;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static AvcConfig m12032EcrQTnpuWeUzy(ParsableByteArray parsableByteArray) throws ParserException {
        String strM8083zyhKqkFVOX;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        float f;
        int i7;
        int i8;
        try {
            parsableByteArray.m8261ixm(4);
            int iM8236EcrQTnpuWeU = (parsableByteArray.m8236EcrQTnpuWeU() & 3) + 1;
            if (iM8236EcrQTnpuWeU == 3) {
                throw new IllegalStateException();
            }
            ArrayList arrayList = new ArrayList();
            int iM8236EcrQTnpuWeU2 = parsableByteArray.m8236EcrQTnpuWeU() & 31;
            for (int i9 = 0; i9 < iM8236EcrQTnpuWeU2; i9++) {
                arrayList.add(m12033zyhKqkFVOX(parsableByteArray));
            }
            int iM8236EcrQTnpuWeU3 = parsableByteArray.m8236EcrQTnpuWeU();
            for (int i10 = 0; i10 < iM8236EcrQTnpuWeU3; i10++) {
                arrayList.add(m12033zyhKqkFVOX(parsableByteArray));
            }
            if (iM8236EcrQTnpuWeU2 > 0) {
                NalUnitUtil.SpsData spsDataM8445DjtfZs = NalUnitUtil.m8445DjtfZs((byte[]) arrayList.get(0), iM8236EcrQTnpuWeU, ((byte[]) arrayList.get(0)).length);
                int i11 = spsDataM8445DjtfZs.f8295jtfZsNJMlC;
                int i12 = spsDataM8445DjtfZs.f8296qkFVOXoBRSAaY;
                int i13 = spsDataM8445DjtfZs.f8285lCixm + 8;
                int i14 = spsDataM8445DjtfZs.f8283fZsNJMl + 8;
                int i15 = spsDataM8445DjtfZs.f8298zyhKqkFVOX;
                int i16 = spsDataM8445DjtfZs.f8297OXoBRSAaYbL;
                int i17 = spsDataM8445DjtfZs.f8286DjtfZsNJMl;
                int i18 = spsDataM8445DjtfZs.f8289ixm;
                float f2 = spsDataM8445DjtfZs.f8291puWeUzyhK;
                strM8083zyhKqkFVOX = CodecSpecificDataUtil.m8083zyhKqkFVOX(spsDataM8445DjtfZs.f8292zyhKqkFVOX, spsDataM8445DjtfZs.f8280EcrQTnpuWeUzy, spsDataM8445DjtfZs.f8290ixm);
                i5 = i17;
                i6 = i18;
                f = f2;
                i4 = i14;
                i7 = i15;
                i8 = i16;
                i = i11;
                i2 = i12;
                i3 = i13;
            } else {
                strM8083zyhKqkFVOX = null;
                i = -1;
                i2 = -1;
                i3 = -1;
                i4 = -1;
                i5 = -1;
                i6 = 16;
                f = 1.0f;
                i7 = -1;
                i8 = -1;
            }
            return new AvcConfig(arrayList, iM8236EcrQTnpuWeU, i, i2, i3, i4, i7, i8, i5, i6, f, strM8083zyhKqkFVOX);
        } catch (ArrayIndexOutOfBoundsException e) {
            throw ParserException.m7662zyhKqkFVOX("Error parsing AVC config", e);
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static byte[] m12033zyhKqkFVOX(ParsableByteArray parsableByteArray) {
        int iM8233OXoBRS = parsableByteArray.m8233OXoBRS();
        int iM8264jtfZsNJMlC = parsableByteArray.m8264jtfZsNJMlC();
        parsableByteArray.m8261ixm(iM8233OXoBRS);
        return CodecSpecificDataUtil.m8081RSAaYb(parsableByteArray.m8269oBRSAaY(), iM8264jtfZsNJMlC, iM8233OXoBRS);
    }
}
