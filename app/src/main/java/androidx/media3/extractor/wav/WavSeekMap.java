package androidx.media3.extractor.wav;

import androidx.media3.common.util.Util;
import androidx.media3.extractor.SeekMap;
import androidx.media3.extractor.SeekPoint;

/* JADX INFO: loaded from: classes.dex */
final class WavSeekMap implements SeekMap {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final int f13473EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final long f13474RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final long f13475ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final WavFormat f13476zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final long f13477oBRSAaY;

    public WavSeekMap(WavFormat wavFormat, int i, long j, long j2) {
        this.f13476zyhKqkFVOX = wavFormat;
        this.f13473EcrQTnpuWeUzy = i;
        this.f13475ixm = j;
        long j3 = (j2 - j) / ((long) wavFormat.f13470oBRSAaY);
        this.f13474RSAaYb = j3;
        this.f13477oBRSAaY = m13361zyhKqkFVOX(j3);
    }

    @Override // androidx.media3.extractor.SeekMap
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public long mo11026qkFVOXoB() {
        return this.f13477oBRSAaY;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final long m13361zyhKqkFVOX(long j) {
        return Util.m8361XoBRSAaYbLdH(j * ((long) this.f13473EcrQTnpuWeUzy), 1000000L, this.f13476zyhKqkFVOX.f13466ixm);
    }

    @Override // androidx.media3.extractor.SeekMap
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public SeekMap.SeekPoints mo11321YbLdHgwGPDjtfZsN(long j) {
        long jM8414zyhKqkFVOX = Util.m8414zyhKqkFVOX((((long) this.f13476zyhKqkFVOX.f13466ixm) * j) / (((long) this.f13473EcrQTnpuWeUzy) * 1000000), 0L, this.f13474RSAaYb - 1);
        long j2 = this.f13475ixm + (((long) this.f13476zyhKqkFVOX.f13470oBRSAaY) * jM8414zyhKqkFVOX);
        long jM13361zyhKqkFVOX = m13361zyhKqkFVOX(jM8414zyhKqkFVOX);
        SeekPoint seekPoint = new SeekPoint(jM13361zyhKqkFVOX, j2);
        if (jM13361zyhKqkFVOX >= j || jM8414zyhKqkFVOX == this.f13474RSAaYb - 1) {
            return new SeekMap.SeekPoints(seekPoint);
        }
        long j3 = jM8414zyhKqkFVOX + 1;
        return new SeekMap.SeekPoints(seekPoint, new SeekPoint(m13361zyhKqkFVOX(j3), this.f13475ixm + (((long) this.f13476zyhKqkFVOX.f13470oBRSAaY) * j3)));
    }

    @Override // androidx.media3.extractor.SeekMap
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public boolean mo11322oBRSAaY() {
        return true;
    }
}
