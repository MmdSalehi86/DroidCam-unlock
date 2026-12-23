package androidx.media3.extractor.avi;

import androidx.media3.common.util.ParsableByteArray;

/* JADX INFO: loaded from: classes.dex */
final class AviMainHeaderChunk implements AviChunk {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final int f11962EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final int f11963RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final int f11964ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final int f11965zyhKqkFVOX;

    public AviMainHeaderChunk(int i, int i2, int i3, int i4) {
        this.f11965zyhKqkFVOX = i;
        this.f11962EcrQTnpuWeUzy = i2;
        this.f11964ixm = i3;
        this.f11963RSAaYb = i4;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static AviMainHeaderChunk m12246EcrQTnpuWeUzy(ParsableByteArray parsableByteArray) {
        int iM8241lCixm = parsableByteArray.m8241lCixm();
        parsableByteArray.m8261ixm(8);
        int iM8241lCixm2 = parsableByteArray.m8241lCixm();
        int iM8241lCixm3 = parsableByteArray.m8241lCixm();
        parsableByteArray.m8261ixm(4);
        int iM8241lCixm4 = parsableByteArray.m8241lCixm();
        parsableByteArray.m8261ixm(12);
        return new AviMainHeaderChunk(iM8241lCixm, iM8241lCixm2, iM8241lCixm3, iM8241lCixm4);
    }

    @Override // androidx.media3.extractor.avi.AviChunk
    public int getType() {
        return 1751742049;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public boolean m12247zyhKqkFVOX() {
        return (this.f11962EcrQTnpuWeUzy & 16) == 16;
    }
}
