package androidx.media3.extractor;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;

/* JADX INFO: loaded from: classes.dex */
public final class FlacSeekTableSeekMap implements SeekMap {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final long f11819EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final FlacStreamMetadata f11820zyhKqkFVOX;

    public FlacSeekTableSeekMap(FlacStreamMetadata flacStreamMetadata, long j) {
        this.f11820zyhKqkFVOX = flacStreamMetadata;
        this.f11819EcrQTnpuWeUzy = j;
    }

    @Override // androidx.media3.extractor.SeekMap
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public long mo11026qkFVOXoB() {
        return this.f11820zyhKqkFVOX.m12161jtfZsNJMlC();
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final SeekPoint m12152zyhKqkFVOX(long j, long j2) {
        return new SeekPoint((j * 1000000) / ((long) this.f11820zyhKqkFVOX.f11832oBRSAaY), this.f11819EcrQTnpuWeUzy + j2);
    }

    @Override // androidx.media3.extractor.SeekMap
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public SeekMap.SeekPoints mo11321YbLdHgwGPDjtfZsN(long j) {
        Assertions.m8060lCixm(this.f11820zyhKqkFVOX.f11829YbLdHgwGPDjtfZsN);
        FlacStreamMetadata flacStreamMetadata = this.f11820zyhKqkFVOX;
        FlacStreamMetadata.SeekTable seekTable = flacStreamMetadata.f11829YbLdHgwGPDjtfZsN;
        long[] jArr = seekTable.f11834zyhKqkFVOX;
        long[] jArr2 = seekTable.f11833EcrQTnpuWeUzy;
        int iM8388puWeUzyhK = Util.m8388puWeUzyhK(jArr, flacStreamMetadata.m12157lCixm(j), true, false);
        SeekPoint seekPointM12152zyhKqkFVOX = m12152zyhKqkFVOX(iM8388puWeUzyhK == -1 ? 0L : jArr[iM8388puWeUzyhK], iM8388puWeUzyhK != -1 ? jArr2[iM8388puWeUzyhK] : 0L);
        if (seekPointM12152zyhKqkFVOX.f11878zyhKqkFVOX == j || iM8388puWeUzyhK == jArr.length - 1) {
            return new SeekMap.SeekPoints(seekPointM12152zyhKqkFVOX);
        }
        int i = iM8388puWeUzyhK + 1;
        return new SeekMap.SeekPoints(seekPointM12152zyhKqkFVOX, m12152zyhKqkFVOX(jArr[i], jArr2[i]));
    }

    @Override // androidx.media3.extractor.SeekMap
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public boolean mo11322oBRSAaY() {
        return true;
    }
}
