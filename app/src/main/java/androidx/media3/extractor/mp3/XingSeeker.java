package androidx.media3.extractor.mp3;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.MpegAudioUtil;
import androidx.media3.extractor.SeekMap;
import androidx.media3.extractor.SeekPoint;

/* JADX INFO: loaded from: classes.dex */
final class XingSeeker implements Seeker {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final int f12371EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final int f12372RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final long f12373ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final long f12374zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final long f12375jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final long[] f12376qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final long f12377oBRSAaY;

    public XingSeeker(long j, int i, long j2, int i2) {
        this(j, i, j2, i2, -1L, null);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static XingSeeker m12542zyhKqkFVOX(XingFrame xingFrame, long j) {
        long[] jArr;
        long jM12541zyhKqkFVOX = xingFrame.m12541zyhKqkFVOX();
        if (jM12541zyhKqkFVOX == -9223372036854775807L) {
            return null;
        }
        long j2 = xingFrame.f12367ixm;
        if (j2 == -1 || (jArr = xingFrame.f12369jtfZsNJMlC) == null) {
            MpegAudioUtil.Header header = xingFrame.f12368zyhKqkFVOX;
            return new XingSeeker(j, header.f11866ixm, jM12541zyhKqkFVOX, header.f11868jtfZsNJMlC);
        }
        MpegAudioUtil.Header header2 = xingFrame.f12368zyhKqkFVOX;
        return new XingSeeker(j, header2.f11866ixm, jM12541zyhKqkFVOX, header2.f11868jtfZsNJMlC, j2, jArr);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final long m12543EcrQTnpuWeUzy(int i) {
        return (this.f12373ixm * ((long) i)) / 100;
    }

    @Override // androidx.media3.extractor.mp3.Seeker
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public int mo12514DjtfZs() {
        return this.f12372RSAaYb;
    }

    @Override // androidx.media3.extractor.mp3.Seeker
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public long mo12515RSAaYb() {
        return this.f12375jtfZsNJMlC;
    }

    @Override // androidx.media3.extractor.SeekMap
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public long mo11026qkFVOXoB() {
        return this.f12373ixm;
    }

    @Override // androidx.media3.extractor.SeekMap
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public SeekMap.SeekPoints mo11321YbLdHgwGPDjtfZsN(long j) {
        if (!mo11322oBRSAaY()) {
            return new SeekMap.SeekPoints(new SeekPoint(0L, this.f12374zyhKqkFVOX + ((long) this.f12371EcrQTnpuWeUzy)));
        }
        long jM8414zyhKqkFVOX = Util.m8414zyhKqkFVOX(j, 0L, this.f12373ixm);
        double d = (jM8414zyhKqkFVOX * 100.0d) / this.f12373ixm;
        double d2 = 0.0d;
        if (d > 0.0d) {
            if (d >= 100.0d) {
                d2 = 256.0d;
            } else {
                int i = (int) d;
                long[] jArr = (long[]) Assertions.m8060lCixm(this.f12376qkFVOXoBRSAaY);
                double d3 = jArr[i];
                d2 = d3 + ((d - ((double) i)) * ((i == 99 ? 256.0d : jArr[i + 1]) - d3));
            }
        }
        return new SeekMap.SeekPoints(new SeekPoint(jM8414zyhKqkFVOX, this.f12374zyhKqkFVOX + Util.m8414zyhKqkFVOX(Math.round((d2 / 256.0d) * this.f12377oBRSAaY), this.f12371EcrQTnpuWeUzy, this.f12377oBRSAaY - 1)));
    }

    @Override // androidx.media3.extractor.mp3.Seeker
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public long mo12516jtfZsNJMlC(long j) {
        long j2 = j - this.f12374zyhKqkFVOX;
        if (!mo11322oBRSAaY() || j2 <= this.f12371EcrQTnpuWeUzy) {
            return 0L;
        }
        long[] jArr = (long[]) Assertions.m8060lCixm(this.f12376qkFVOXoBRSAaY);
        double d = (j2 * 256.0d) / this.f12377oBRSAaY;
        int iM8388puWeUzyhK = Util.m8388puWeUzyhK(jArr, (long) d, true, true);
        long jM12543EcrQTnpuWeUzy = m12543EcrQTnpuWeUzy(iM8388puWeUzyhK);
        long j3 = jArr[iM8388puWeUzyhK];
        int i = iM8388puWeUzyhK + 1;
        long jM12543EcrQTnpuWeUzy2 = m12543EcrQTnpuWeUzy(i);
        long j4 = iM8388puWeUzyhK == 99 ? 256L : jArr[i];
        return jM12543EcrQTnpuWeUzy + Math.round((j3 == j4 ? 0.0d : (d - j3) / (j4 - j3)) * (jM12543EcrQTnpuWeUzy2 - jM12543EcrQTnpuWeUzy));
    }

    @Override // androidx.media3.extractor.SeekMap
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public boolean mo11322oBRSAaY() {
        return this.f12376qkFVOXoBRSAaY != null;
    }

    public XingSeeker(long j, int i, long j2, int i2, long j3, long[] jArr) {
        this.f12374zyhKqkFVOX = j;
        this.f12371EcrQTnpuWeUzy = i;
        this.f12373ixm = j2;
        this.f12372RSAaYb = i2;
        this.f12377oBRSAaY = j3;
        this.f12376qkFVOXoBRSAaY = jArr;
        this.f12375jtfZsNJMlC = j3 != -1 ? j + j3 : -1L;
    }
}
