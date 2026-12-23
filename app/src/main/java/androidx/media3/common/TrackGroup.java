package androidx.media3.common;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.png.rRMJ.SqRlGGiSd;
import com.applovin.shadow.okhttp3.internal.http2.Http2;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class TrackGroup {

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static final String f7837jtfZsNJMlC = Util.m8424oBRSAaYbLdHgwGPD(0);

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static final String f7838qkFVOXoBRSAaY = Util.m8424oBRSAaYbLdHgwGPD(1);

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final String f7839EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final Format[] f7840RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final int f7841ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final int f7842zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public int f7843oBRSAaY;

    public TrackGroup(Format... formatArr) {
        this("", formatArr);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static String m7877RSAaYb(String str) {
        return (str == null || str.equals("und")) ? "" : str;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static int m7879oBRSAaY(int i) {
        return i | Http2.INITIAL_MAX_FRAME_SIZE;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && TrackGroup.class == obj.getClass()) {
            TrackGroup trackGroup = (TrackGroup) obj;
            if (this.f7839EcrQTnpuWeUzy.equals(trackGroup.f7839EcrQTnpuWeUzy) && Arrays.equals(this.f7840RSAaYb, trackGroup.f7840RSAaYb)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        if (this.f7843oBRSAaY == 0) {
            this.f7843oBRSAaY = ((527 + this.f7839EcrQTnpuWeUzy.hashCode()) * 31) + Arrays.hashCode(this.f7840RSAaYb);
        }
        return this.f7843oBRSAaY;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public int m7880EcrQTnpuWeUzy(Format format) {
        int i = 0;
        while (true) {
            Format[] formatArr = this.f7840RSAaYb;
            if (i >= formatArr.length) {
                return -1;
            }
            if (format == formatArr[i]) {
                return i;
            }
            i++;
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public Format m7881zyhKqkFVOX(int i) {
        return this.f7840RSAaYb[i];
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final void m7882jtfZsNJMlC() {
        String strM7877RSAaYb = m7877RSAaYb(this.f7840RSAaYb[0].f7248RSAaYb);
        int iM7879oBRSAaY = m7879oBRSAaY(this.f7840RSAaYb[0].f7275jtfZsNJMlC);
        int i = 1;
        while (true) {
            Format[] formatArr = this.f7840RSAaYb;
            if (i >= formatArr.length) {
                return;
            }
            if (!strM7877RSAaYb.equals(m7877RSAaYb(formatArr[i].f7248RSAaYb))) {
                Format[] formatArr2 = this.f7840RSAaYb;
                m7878ixm("languages", formatArr2[0].f7248RSAaYb, formatArr2[i].f7248RSAaYb, i);
                return;
            } else {
                if (iM7879oBRSAaY != m7879oBRSAaY(this.f7840RSAaYb[i].f7275jtfZsNJMlC)) {
                    m7878ixm("role flags", Integer.toBinaryString(this.f7840RSAaYb[0].f7275jtfZsNJMlC), Integer.toBinaryString(this.f7840RSAaYb[i].f7275jtfZsNJMlC), i);
                    return;
                }
                i++;
            }
        }
    }

    public TrackGroup(String str, Format... formatArr) {
        Assertions.m8063zyhKqkFVOX(formatArr.length > 0);
        this.f7839EcrQTnpuWeUzy = str;
        this.f7840RSAaYb = formatArr;
        this.f7842zyhKqkFVOX = formatArr.length;
        int iM7652puWeUzyhK = MimeTypes.m7652puWeUzyhK(formatArr[0].f7273zyhKq);
        this.f7841ixm = iM7652puWeUzyhK == -1 ? MimeTypes.m7652puWeUzyhK(formatArr[0].f7264qkFVOXoB) : iM7652puWeUzyhK;
        m7882jtfZsNJMlC();
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static void m7878ixm(String str, String str2, String str3, int i) {
        Log.m8163RSAaYb("TrackGroup", "", new IllegalStateException("Different " + str + SqRlGGiSd.WelzZFHWLhFElf + str2 + "' (track 0) and '" + str3 + "' (track " + i + ")"));
    }
}
