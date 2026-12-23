package androidx.media3.common.util;

import android.media.MediaFormat;
import androidx.media3.common.ColorInfo;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class MediaFormatUtil {
    private MediaFormatUtil() {
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static ColorInfo m8182EcrQTnpuWeUzy(MediaFormat mediaFormat) {
        return m8187ixm(mediaFormat, false);
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static void m8183DjtfZs(MediaFormat mediaFormat, List list) {
        for (int i = 0; i < list.size(); i++) {
            mediaFormat.setByteBuffer("csd-" + i, ByteBuffer.wrap((byte[]) list.get(i)));
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static int m8184RSAaYb(MediaFormat mediaFormat, String str, int i) {
        return mediaFormat.containsKey(str) ? mediaFormat.getInteger(str) : i;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static void m8185fZsNJMl(MediaFormat mediaFormat, String str, float f) {
        if (f != -1.0f) {
            mediaFormat.setFloat(str, f);
        }
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static void m8186lCixm(MediaFormat mediaFormat, ColorInfo colorInfo) {
        if (colorInfo != null) {
            m8190YbLdHgwGPDjtfZsN(mediaFormat, "color-transfer", colorInfo.f7174ixm);
            m8190YbLdHgwGPDjtfZsN(mediaFormat, "color-standard", colorInfo.f7175zyhKqkFVOX);
            m8190YbLdHgwGPDjtfZsN(mediaFormat, "color-range", colorInfo.f7172EcrQTnpuWeUzy);
            m8188puWeUzyhK(mediaFormat, "hdr-static-info", colorInfo.f7173RSAaYb);
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static ColorInfo m8187ixm(MediaFormat mediaFormat, boolean z) {
        if (Util.f8239zyhKqkFVOX < 24) {
            return null;
        }
        int iM8184RSAaYb = m8184RSAaYb(mediaFormat, "color-standard", -1);
        int iM8184RSAaYb2 = m8184RSAaYb(mediaFormat, "color-range", -1);
        int iM8184RSAaYb3 = m8184RSAaYb(mediaFormat, "color-transfer", -1);
        ByteBuffer byteBuffer = mediaFormat.getByteBuffer("hdr-static-info");
        byte[] bArrM8189zyhKqkFVOX = byteBuffer != null ? m8189zyhKqkFVOX(byteBuffer) : null;
        if (!z) {
            if (!m8191jtfZsNJMlC(iM8184RSAaYb)) {
                iM8184RSAaYb = -1;
            }
            if (!m8193oBRSAaY(iM8184RSAaYb2)) {
                iM8184RSAaYb2 = -1;
            }
            if (!m8192qkFVOXoBRSAaY(iM8184RSAaYb3)) {
                iM8184RSAaYb3 = -1;
            }
        }
        if (iM8184RSAaYb == -1 && iM8184RSAaYb2 == -1 && iM8184RSAaYb3 == -1 && bArrM8189zyhKqkFVOX == null) {
            return null;
        }
        return new ColorInfo.Builder().m7360RSAaYb(iM8184RSAaYb).m7361ixm(iM8184RSAaYb2).m7365oBRSAaY(iM8184RSAaYb3).m7363jtfZsNJMlC(bArrM8189zyhKqkFVOX).m7362zyhKqkFVOX();
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static void m8188puWeUzyhK(MediaFormat mediaFormat, String str, byte[] bArr) {
        if (bArr != null) {
            mediaFormat.setByteBuffer(str, ByteBuffer.wrap(bArr));
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static byte[] m8189zyhKqkFVOX(ByteBuffer byteBuffer) {
        byte[] bArr = new byte[byteBuffer.remaining()];
        byteBuffer.get(bArr);
        return bArr;
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static void m8190YbLdHgwGPDjtfZsN(MediaFormat mediaFormat, String str, int i) {
        if (i != -1) {
            mediaFormat.setInteger(str, i);
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static boolean m8191jtfZsNJMlC(int i) {
        return i == 2 || i == 1 || i == 6 || i == -1;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static boolean m8192qkFVOXoBRSAaY(int i) {
        return i == 1 || i == 3 || i == 6 || i == 7 || i == -1;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static boolean m8193oBRSAaY(int i) {
        return i == 2 || i == 1 || i == -1;
    }
}
