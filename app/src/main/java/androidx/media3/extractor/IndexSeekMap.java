package androidx.media3.extractor;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;

/* JADX INFO: loaded from: classes.dex */
public final class IndexSeekMap implements SeekMap {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final long[] f11853EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final boolean f11854RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final long f11855ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final long[] f11856zyhKqkFVOX;

    public IndexSeekMap(long[] jArr, long[] jArr2, long j) {
        Assertions.m8063zyhKqkFVOX(jArr.length == jArr2.length);
        int length = jArr2.length;
        boolean z = length > 0;
        this.f11854RSAaYb = z;
        if (!z || jArr2[0] <= 0) {
            this.f11856zyhKqkFVOX = jArr;
            this.f11853EcrQTnpuWeUzy = jArr2;
        } else {
            int i = length + 1;
            long[] jArr3 = new long[i];
            this.f11856zyhKqkFVOX = jArr3;
            long[] jArr4 = new long[i];
            this.f11853EcrQTnpuWeUzy = jArr4;
            System.arraycopy(jArr, 0, jArr3, 1, length);
            System.arraycopy(jArr2, 0, jArr4, 1, length);
        }
        this.f11855ixm = j;
    }

    @Override // androidx.media3.extractor.SeekMap
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public long mo11026qkFVOXoB() {
        return this.f11855ixm;
    }

    @Override // androidx.media3.extractor.SeekMap
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public SeekMap.SeekPoints mo11321YbLdHgwGPDjtfZsN(long j) {
        if (!this.f11854RSAaYb) {
            return new SeekMap.SeekPoints(SeekPoint.f11876ixm);
        }
        int iM8388puWeUzyhK = Util.m8388puWeUzyhK(this.f11853EcrQTnpuWeUzy, j, true, true);
        SeekPoint seekPoint = new SeekPoint(this.f11853EcrQTnpuWeUzy[iM8388puWeUzyhK], this.f11856zyhKqkFVOX[iM8388puWeUzyhK]);
        if (seekPoint.f11878zyhKqkFVOX == j || iM8388puWeUzyhK == this.f11853EcrQTnpuWeUzy.length - 1) {
            return new SeekMap.SeekPoints(seekPoint);
        }
        int i = iM8388puWeUzyhK + 1;
        return new SeekMap.SeekPoints(seekPoint, new SeekPoint(this.f11853EcrQTnpuWeUzy[i], this.f11856zyhKqkFVOX[i]));
    }

    @Override // androidx.media3.extractor.SeekMap
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public boolean mo11322oBRSAaY() {
        return this.f11854RSAaYb;
    }
}
