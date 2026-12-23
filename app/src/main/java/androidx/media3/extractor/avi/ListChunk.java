package androidx.media3.extractor.avi;

import androidx.media3.common.util.ParsableByteArray;
import com.dev47apps.obsdroidcam.Oo;
import com.dev47apps.obsdroidcam.TnpuWeUzyhK;

/* JADX INFO: loaded from: classes.dex */
final class ListChunk implements AviChunk {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final int f11984EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final TnpuWeUzyhK f11985zyhKqkFVOX;

    public ListChunk(int i, TnpuWeUzyhK tnpuWeUzyhK) {
        this.f11984EcrQTnpuWeUzy = i;
        this.f11985zyhKqkFVOX = tnpuWeUzyhK;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static ListChunk m12266ixm(int i, ParsableByteArray parsableByteArray) {
        TnpuWeUzyhK.zyhKqkFVOX zyhkqkfvox = new TnpuWeUzyhK.zyhKqkFVOX();
        int iM8266qkFVOXoBRSAaY = parsableByteArray.m8266qkFVOXoBRSAaY();
        int iM12249EcrQTnpuWeUzy = -2;
        while (parsableByteArray.m8258zyhKqkFVOX() > 8) {
            int iM8241lCixm = parsableByteArray.m8241lCixm();
            int iM8264jtfZsNJMlC = parsableByteArray.m8264jtfZsNJMlC() + parsableByteArray.m8241lCixm();
            parsableByteArray.m8271Cixm(iM8264jtfZsNJMlC);
            AviChunk aviChunkM12266ixm = iM8241lCixm == 1414744396 ? m12266ixm(parsableByteArray.m8241lCixm(), parsableByteArray) : m12267zyhKqkFVOX(iM8241lCixm, iM12249EcrQTnpuWeUzy, parsableByteArray);
            if (aviChunkM12266ixm != null) {
                if (aviChunkM12266ixm.getType() == 1752331379) {
                    iM12249EcrQTnpuWeUzy = ((AviStreamHeaderChunk) aviChunkM12266ixm).m12249EcrQTnpuWeUzy();
                }
                zyhkqkfvox.mo22182zyhKqkFVOX(aviChunkM12266ixm);
            }
            parsableByteArray.m8246x6428a58a(iM8264jtfZsNJMlC);
            parsableByteArray.m8271Cixm(iM8266qkFVOXoBRSAaY);
        }
        return new ListChunk(i, zyhkqkfvox.m22183YbLdHgwGPDjtfZsN());
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static AviChunk m12267zyhKqkFVOX(int i, int i2, ParsableByteArray parsableByteArray) {
        switch (i) {
            case 1718776947:
                return StreamFormatChunk.m12270RSAaYb(i2, parsableByteArray);
            case 1751742049:
                return AviMainHeaderChunk.m12246EcrQTnpuWeUzy(parsableByteArray);
            case 1752331379:
                return AviStreamHeaderChunk.m12248ixm(parsableByteArray);
            case 1852994675:
                return StreamNameChunk.m12274zyhKqkFVOX(parsableByteArray);
            default:
                return null;
        }
    }

    @Override // androidx.media3.extractor.avi.AviChunk
    public int getType() {
        return this.f11984EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public AviChunk m12268EcrQTnpuWeUzy(Class cls) {
        Oo it = this.f11985zyhKqkFVOX.iterator();
        while (it.hasNext()) {
            AviChunk aviChunk = (AviChunk) it.next();
            if (aviChunk.getClass() == cls) {
                return aviChunk;
            }
        }
        return null;
    }
}
