package androidx.media3.extractor.mp3;

import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.MpegAudioUtil;
import androidx.media3.extractor.SeekMap;
import androidx.media3.extractor.SeekPoint;

/* JADX INFO: loaded from: classes.dex */
final class VbriSeeker implements Seeker {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final long[] f12360EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final long f12361RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final long f12362ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final long[] f12363zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final int f12364oBRSAaY;

    public VbriSeeker(long[] jArr, long[] jArr2, long j, long j2, int i) {
        this.f12363zyhKqkFVOX = jArr;
        this.f12360EcrQTnpuWeUzy = jArr2;
        this.f12362ixm = j;
        this.f12361RSAaYb = j2;
        this.f12364oBRSAaY = i;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static VbriSeeker m12539zyhKqkFVOX(long j, long j2, MpegAudioUtil.Header header, ParsableByteArray parsableByteArray) {
        int iM8236EcrQTnpuWeU;
        ParsableByteArray parsableByteArray2 = parsableByteArray;
        parsableByteArray2.m8261ixm(10);
        int iM8268zyhKqkFVOX = parsableByteArray2.m8268zyhKqkFVOX();
        VbriSeeker vbriSeeker = null;
        if (iM8268zyhKqkFVOX <= 0) {
            return null;
        }
        int i = header.f11865RSAaYb;
        long jM8361XoBRSAaYbLdH = Util.m8361XoBRSAaYbLdH(iM8268zyhKqkFVOX, ((long) (i >= 32000 ? 1152 : 576)) * 1000000, i);
        int iM8233OXoBRS = parsableByteArray2.m8233OXoBRS();
        int iM8233OXoBRS2 = parsableByteArray2.m8233OXoBRS();
        int iM8233OXoBRS3 = parsableByteArray2.m8233OXoBRS();
        parsableByteArray2.m8261ixm(2);
        long j3 = j2 + ((long) header.f11866ixm);
        long[] jArr = new long[iM8233OXoBRS];
        long[] jArr2 = new long[iM8233OXoBRS];
        int i2 = 0;
        long j4 = j2;
        while (i2 < iM8233OXoBRS) {
            VbriSeeker vbriSeeker2 = vbriSeeker;
            int i3 = iM8233OXoBRS2;
            long j5 = j3;
            jArr[i2] = (((long) i2) * jM8361XoBRSAaYbLdH) / ((long) iM8233OXoBRS);
            jArr2[i2] = Math.max(j4, j5);
            if (iM8233OXoBRS3 == 1) {
                iM8236EcrQTnpuWeU = parsableByteArray2.m8236EcrQTnpuWeU();
            } else if (iM8233OXoBRS3 == 2) {
                iM8236EcrQTnpuWeU = parsableByteArray2.m8233OXoBRS();
            } else if (iM8233OXoBRS3 == 3) {
                iM8236EcrQTnpuWeU = parsableByteArray2.m8242eUzyhK();
            } else {
                if (iM8233OXoBRS3 != 4) {
                    return vbriSeeker2;
                }
                iM8236EcrQTnpuWeU = parsableByteArray2.m8247OXoBRSAa();
            }
            j4 += ((long) iM8236EcrQTnpuWeU) * ((long) i3);
            i2++;
            parsableByteArray2 = parsableByteArray;
            j3 = j5;
            iM8233OXoBRS2 = i3;
            vbriSeeker = vbriSeeker2;
            iM8233OXoBRS = iM8233OXoBRS;
        }
        if (j != -1 && j != j4) {
            Log.m8166puWeUzyhK("VbriSeeker", "VBRI data size mismatch: " + j + ", " + j4);
        }
        return new VbriSeeker(jArr, jArr2, jM8361XoBRSAaYbLdH, j4, header.f11868jtfZsNJMlC);
    }

    @Override // androidx.media3.extractor.mp3.Seeker
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public int mo12514DjtfZs() {
        return this.f12364oBRSAaY;
    }

    @Override // androidx.media3.extractor.mp3.Seeker
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public long mo12515RSAaYb() {
        return this.f12361RSAaYb;
    }

    @Override // androidx.media3.extractor.SeekMap
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public long mo11026qkFVOXoB() {
        return this.f12362ixm;
    }

    @Override // androidx.media3.extractor.SeekMap
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public SeekMap.SeekPoints mo11321YbLdHgwGPDjtfZsN(long j) {
        int iM8388puWeUzyhK = Util.m8388puWeUzyhK(this.f12363zyhKqkFVOX, j, true, true);
        SeekPoint seekPoint = new SeekPoint(this.f12363zyhKqkFVOX[iM8388puWeUzyhK], this.f12360EcrQTnpuWeUzy[iM8388puWeUzyhK]);
        if (seekPoint.f11878zyhKqkFVOX >= j || iM8388puWeUzyhK == this.f12363zyhKqkFVOX.length - 1) {
            return new SeekMap.SeekPoints(seekPoint);
        }
        int i = iM8388puWeUzyhK + 1;
        return new SeekMap.SeekPoints(seekPoint, new SeekPoint(this.f12363zyhKqkFVOX[i], this.f12360EcrQTnpuWeUzy[i]));
    }

    @Override // androidx.media3.extractor.mp3.Seeker
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public long mo12516jtfZsNJMlC(long j) {
        return this.f12363zyhKqkFVOX[Util.m8388puWeUzyhK(this.f12360EcrQTnpuWeUzy, j, true, true)];
    }

    @Override // androidx.media3.extractor.SeekMap
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public boolean mo11322oBRSAaY() {
        return true;
    }
}
