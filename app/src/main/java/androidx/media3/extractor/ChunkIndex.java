package androidx.media3.extractor;

import androidx.media3.common.util.Util;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class ChunkIndex implements SeekMap {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final int[] f11753EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final long[] f11754RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final long[] f11755ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final int f11756zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final long f11757jtfZsNJMlC;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final long[] f11758oBRSAaY;

    public ChunkIndex(int[] iArr, long[] jArr, long[] jArr2, long[] jArr3) {
        this.f11753EcrQTnpuWeUzy = iArr;
        this.f11755ixm = jArr;
        this.f11754RSAaYb = jArr2;
        this.f11758oBRSAaY = jArr3;
        int length = iArr.length;
        this.f11756zyhKqkFVOX = length;
        if (length > 0) {
            this.f11757jtfZsNJMlC = jArr2[length - 1] + jArr3[length - 1];
        } else {
            this.f11757jtfZsNJMlC = 0L;
        }
    }

    public String toString() {
        return "ChunkIndex(length=" + this.f11756zyhKqkFVOX + ", sizes=" + Arrays.toString(this.f11753EcrQTnpuWeUzy) + ", offsets=" + Arrays.toString(this.f11755ixm) + ", timeUs=" + Arrays.toString(this.f11758oBRSAaY) + ", durationsUs=" + Arrays.toString(this.f11754RSAaYb) + ")";
    }

    @Override // androidx.media3.extractor.SeekMap
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public long mo11026qkFVOXoB() {
        return this.f11757jtfZsNJMlC;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public int m12077zyhKqkFVOX(long j) {
        return Util.m8388puWeUzyhK(this.f11758oBRSAaY, j, true, true);
    }

    @Override // androidx.media3.extractor.SeekMap
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public SeekMap.SeekPoints mo11321YbLdHgwGPDjtfZsN(long j) {
        int iM12077zyhKqkFVOX = m12077zyhKqkFVOX(j);
        SeekPoint seekPoint = new SeekPoint(this.f11758oBRSAaY[iM12077zyhKqkFVOX], this.f11755ixm[iM12077zyhKqkFVOX]);
        if (seekPoint.f11878zyhKqkFVOX >= j || iM12077zyhKqkFVOX == this.f11756zyhKqkFVOX - 1) {
            return new SeekMap.SeekPoints(seekPoint);
        }
        int i = iM12077zyhKqkFVOX + 1;
        return new SeekMap.SeekPoints(seekPoint, new SeekPoint(this.f11758oBRSAaY[i], this.f11755ixm[i]));
    }

    @Override // androidx.media3.extractor.SeekMap
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public boolean mo11322oBRSAaY() {
        return true;
    }
}
