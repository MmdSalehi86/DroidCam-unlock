package androidx.media3.extractor;

import androidx.media3.common.ParserException;
import androidx.media3.common.util.CodecSpecificDataUtil;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.container.NalUnitUtil;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class HevcConfig {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final int f11840EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final String f11841DjtfZs;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final int f11842RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final float f11843fZsNJMl;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final int f11844lCixm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final int f11845ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final int f11846puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final List f11847zyhKqkFVOX;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final int f11848YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final int f11849jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final int f11850qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final int f11851oBRSAaY;

    public HevcConfig(List list, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, float f, int i9, String str) {
        this.f11847zyhKqkFVOX = list;
        this.f11840EcrQTnpuWeUzy = i;
        this.f11845ixm = i2;
        this.f11842RSAaYb = i3;
        this.f11851oBRSAaY = i4;
        this.f11849jtfZsNJMlC = i5;
        this.f11850qkFVOXoBRSAaY = i6;
        this.f11846puWeUzyhK = i7;
        this.f11844lCixm = i8;
        this.f11843fZsNJMl = f;
        this.f11848YbLdHgwGPDjtfZsN = i9;
        this.f11841DjtfZs = str;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static HevcConfig m12166zyhKqkFVOX(ParsableByteArray parsableByteArray) throws ParserException {
        boolean z;
        try {
            parsableByteArray.m8261ixm(21);
            int iM8236EcrQTnpuWeU = parsableByteArray.m8236EcrQTnpuWeU() & 3;
            int iM8236EcrQTnpuWeU2 = parsableByteArray.m8236EcrQTnpuWeU();
            int iM8264jtfZsNJMlC = parsableByteArray.m8264jtfZsNJMlC();
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            while (true) {
                z = true;
                if (i2 >= iM8236EcrQTnpuWeU2) {
                    break;
                }
                parsableByteArray.m8261ixm(1);
                int iM8233OXoBRS = parsableByteArray.m8233OXoBRS();
                for (int i4 = 0; i4 < iM8233OXoBRS; i4++) {
                    int iM8233OXoBRS2 = parsableByteArray.m8233OXoBRS();
                    i3 += iM8233OXoBRS2 + 4;
                    parsableByteArray.m8261ixm(iM8233OXoBRS2);
                }
                i2++;
            }
            parsableByteArray.m8246x6428a58a(iM8264jtfZsNJMlC);
            byte[] bArr = new byte[i3];
            int i5 = -1;
            int i6 = -1;
            int i7 = -1;
            int i8 = -1;
            int i9 = -1;
            int i10 = -1;
            int i11 = -1;
            int i12 = -1;
            float f = 1.0f;
            String strM8082ixm = null;
            int i13 = 0;
            int i14 = 0;
            while (i13 < iM8236EcrQTnpuWeU2) {
                int iM8236EcrQTnpuWeU3 = parsableByteArray.m8236EcrQTnpuWeU() & 63;
                int iM8233OXoBRS3 = parsableByteArray.m8233OXoBRS();
                int i15 = i;
                while (i15 < iM8233OXoBRS3) {
                    int iM8233OXoBRS4 = parsableByteArray.m8233OXoBRS();
                    boolean z2 = z;
                    byte[] bArr2 = NalUnitUtil.f8259zyhKqkFVOX;
                    int i16 = iM8236EcrQTnpuWeU;
                    System.arraycopy(bArr2, i, bArr, i14, bArr2.length);
                    int length = i14 + bArr2.length;
                    System.arraycopy(parsableByteArray.m8269oBRSAaY(), parsableByteArray.m8264jtfZsNJMlC(), bArr, length, iM8233OXoBRS4);
                    if (iM8236EcrQTnpuWeU3 == 33 && i15 == 0) {
                        NalUnitUtil.H265SpsData h265SpsDataM8453puWeUzyhK = NalUnitUtil.m8453puWeUzyhK(bArr, length, length + iM8233OXoBRS4);
                        i5 = h265SpsDataM8453puWeUzyhK.f8271YbLdHgwGPDjtfZsN;
                        i6 = h265SpsDataM8453puWeUzyhK.f8261DjtfZs;
                        i7 = h265SpsDataM8453puWeUzyhK.f8273jtfZsNJMlC + 8;
                        i8 = h265SpsDataM8453puWeUzyhK.f8274qkFVOXoBRSAaY + 8;
                        int i17 = h265SpsDataM8453puWeUzyhK.f8266RSAaYbLdHgwGP;
                        int i18 = h265SpsDataM8453puWeUzyhK.f8264EcrQTnpuWeU;
                        int i19 = h265SpsDataM8453puWeUzyhK.f8275zyhKqkFVOX;
                        float f2 = h265SpsDataM8453puWeUzyhK.f8267qkFVOXoB;
                        int i20 = h265SpsDataM8453puWeUzyhK.f8272zyhKq;
                        strM8082ixm = CodecSpecificDataUtil.m8082ixm(h265SpsDataM8453puWeUzyhK.f8270zyhKqkFVOX, h265SpsDataM8453puWeUzyhK.f8260EcrQTnpuWeUzy, h265SpsDataM8453puWeUzyhK.f8268ixm, h265SpsDataM8453puWeUzyhK.f8262RSAaYb, h265SpsDataM8453puWeUzyhK.f8269puWeUzyhK, h265SpsDataM8453puWeUzyhK.f8265lCixm);
                        f = f2;
                        i12 = i20;
                        i10 = i18;
                        i11 = i19;
                        i9 = i17;
                    }
                    i14 = length + iM8233OXoBRS4;
                    parsableByteArray.m8261ixm(iM8233OXoBRS4);
                    i15++;
                    z = z2;
                    iM8236EcrQTnpuWeU = i16;
                    iM8236EcrQTnpuWeU2 = iM8236EcrQTnpuWeU2;
                    i = 0;
                }
                i13++;
                i = 0;
            }
            return new HevcConfig(i3 == 0 ? Collections.EMPTY_LIST : Collections.singletonList(bArr), iM8236EcrQTnpuWeU + 1, i5, i6, i7, i8, i9, i10, i11, f, i12, strM8082ixm);
        } catch (ArrayIndexOutOfBoundsException e) {
            throw ParserException.m7662zyhKqkFVOX("Error parsing HEVC config", e);
        }
    }
}
