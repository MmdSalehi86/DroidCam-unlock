package androidx.media3.extractor.avi;

import androidx.media3.common.Format;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import com.dev47apps.obsdroidcam.TnpuWeUzyhK;

/* JADX INFO: loaded from: classes.dex */
final class StreamFormatChunk implements AviChunk {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Format f11986zyhKqkFVOX;

    public StreamFormatChunk(Format format) {
        this.f11986zyhKqkFVOX = format;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static String m12269EcrQTnpuWeUzy(int i) {
        if (i == 1) {
            return "audio/raw";
        }
        if (i == 85) {
            return "audio/mpeg";
        }
        if (i == 255) {
            return "audio/mp4a-latm";
        }
        if (i == 8192) {
            return "audio/ac3";
        }
        if (i != 8193) {
            return null;
        }
        return "audio/vnd.dts";
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static AviChunk m12270RSAaYb(int i, ParsableByteArray parsableByteArray) {
        if (i == 2) {
            return m12271ixm(parsableByteArray);
        }
        if (i == 1) {
            return m12273oBRSAaY(parsableByteArray);
        }
        Log.m8166puWeUzyhK("StreamFormatChunk", "Ignoring strf box for unsupported track type: " + Util.m8425oBRSAaYb(i));
        return null;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static AviChunk m12271ixm(ParsableByteArray parsableByteArray) {
        parsableByteArray.m8261ixm(4);
        int iM8241lCixm = parsableByteArray.m8241lCixm();
        int iM8241lCixm2 = parsableByteArray.m8241lCixm();
        parsableByteArray.m8261ixm(4);
        int iM8241lCixm3 = parsableByteArray.m8241lCixm();
        String strM12272zyhKqkFVOX = m12272zyhKqkFVOX(iM8241lCixm3);
        if (strM12272zyhKqkFVOX != null) {
            Format.Builder builder = new Format.Builder();
            builder.m7475oBRSAaYbLdHgwGPD(iM8241lCixm).m7474tfZsNJMlCixm(iM8241lCixm2).m7450AaYbLdH(strM12272zyhKqkFVOX);
            return new StreamFormatChunk(builder.m7454eUzyhK());
        }
        Log.m8166puWeUzyhK("StreamFormatChunk", "Ignoring track with unsupported compression " + iM8241lCixm3);
        return null;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static String m12272zyhKqkFVOX(int i) {
        switch (i) {
            case 808802372:
            case 877677894:
            case 1145656883:
            case 1145656920:
            case 1482049860:
            case 1684633208:
            case 2021026148:
                return "video/mp4v-es";
            case 826496577:
            case 828601953:
            case 875967048:
                return "video/avc";
            case 842289229:
                return "video/mp42";
            case 859066445:
                return "video/mp43";
            case 1196444237:
            case 1735420525:
                return "video/mjpeg";
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static AviChunk m12273oBRSAaY(ParsableByteArray parsableByteArray) {
        int iM8255EcrQTnpuWeUz = parsableByteArray.m8255EcrQTnpuWeUz();
        String strM12269EcrQTnpuWeUzy = m12269EcrQTnpuWeUzy(iM8255EcrQTnpuWeUz);
        if (strM12269EcrQTnpuWeUzy == null) {
            Log.m8166puWeUzyhK("StreamFormatChunk", "Ignoring track with unsupported format tag " + iM8255EcrQTnpuWeUz);
            return null;
        }
        int iM8255EcrQTnpuWeUz2 = parsableByteArray.m8255EcrQTnpuWeUz();
        int iM8241lCixm = parsableByteArray.m8241lCixm();
        parsableByteArray.m8261ixm(6);
        int iM8356SAaYbLdH = Util.m8356SAaYbLdH(parsableByteArray.m8255EcrQTnpuWeUz());
        int iM8255EcrQTnpuWeUz3 = parsableByteArray.m8258zyhKqkFVOX() > 0 ? parsableByteArray.m8255EcrQTnpuWeUz() : 0;
        byte[] bArr = new byte[iM8255EcrQTnpuWeUz3];
        parsableByteArray.m8227DjtfZs(bArr, 0, iM8255EcrQTnpuWeUz3);
        Format.Builder builder = new Format.Builder();
        builder.m7450AaYbLdH(strM12269EcrQTnpuWeUzy).m7449OXoBRS(iM8255EcrQTnpuWeUz2).m7476oBRSAaYb(iM8241lCixm);
        if ("audio/raw".equals(strM12269EcrQTnpuWeUzy) && iM8356SAaYbLdH != 0) {
            builder.m7453kFVOXoBRSAaY(iM8356SAaYbLdH);
        }
        if ("audio/mp4a-latm".equals(strM12269EcrQTnpuWeUzy) && iM8255EcrQTnpuWeUz3 > 0) {
            builder.m7445(TnpuWeUzyhK.m22172hKqkFVOX(bArr));
        }
        return new StreamFormatChunk(builder.m7454eUzyhK());
    }

    @Override // androidx.media3.extractor.avi.AviChunk
    public int getType() {
        return 1718776947;
    }
}
