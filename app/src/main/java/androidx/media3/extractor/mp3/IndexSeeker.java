package androidx.media3.extractor.mp3;

import androidx.media3.common.util.LongArray;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.SeekMap;
import androidx.media3.extractor.SeekPoint;
import java.math.RoundingMode;

/* JADX INFO: loaded from: classes.dex */
final class IndexSeeker implements Seeker {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final LongArray f12330EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final int f12331RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final LongArray f12332ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final long f12333zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public long f12334oBRSAaY;

    public IndexSeeker(long j, long j2, long j3) {
        this.f12334oBRSAaY = j;
        this.f12333zyhKqkFVOX = j3;
        LongArray longArray = new LongArray();
        this.f12330EcrQTnpuWeUzy = longArray;
        LongArray longArray2 = new LongArray();
        this.f12332ixm = longArray2;
        longArray.m8177zyhKqkFVOX(0L);
        longArray2.m8177zyhKqkFVOX(j2);
        int i = -2147483647;
        if (j == -9223372036854775807L) {
            this.f12331RSAaYb = -2147483647;
            return;
        }
        long jM8370RSAaYbLdHgwGPDjt = Util.m8370RSAaYbLdHgwGPDjt(j2 - j3, 8L, j, RoundingMode.HALF_UP);
        if (jM8370RSAaYbLdHgwGPDjt > 0 && jM8370RSAaYbLdHgwGPDjt <= 2147483647L) {
            i = (int) jM8370RSAaYbLdHgwGPDjt;
        }
        this.f12331RSAaYb = i;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public void m12517EcrQTnpuWeUzy(long j, long j2) {
        if (m12519zyhKqkFVOX(j)) {
            return;
        }
        this.f12330EcrQTnpuWeUzy.m8177zyhKqkFVOX(j);
        this.f12332ixm.m8177zyhKqkFVOX(j2);
    }

    @Override // androidx.media3.extractor.mp3.Seeker
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public int mo12514DjtfZs() {
        return this.f12331RSAaYb;
    }

    @Override // androidx.media3.extractor.mp3.Seeker
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public long mo12515RSAaYb() {
        return this.f12333zyhKqkFVOX;
    }

    @Override // androidx.media3.extractor.SeekMap
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public long mo11026qkFVOXoB() {
        return this.f12334oBRSAaY;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public void m12518ixm(long j) {
        this.f12334oBRSAaY = j;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public boolean m12519zyhKqkFVOX(long j) {
        LongArray longArray = this.f12330EcrQTnpuWeUzy;
        return j - longArray.m8175EcrQTnpuWeUzy(longArray.m8176ixm() - 1) < 100000;
    }

    @Override // androidx.media3.extractor.SeekMap
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public SeekMap.SeekPoints mo11321YbLdHgwGPDjtfZsN(long j) {
        int iM8415oBRSAaY = Util.m8415oBRSAaY(this.f12330EcrQTnpuWeUzy, j, true, true);
        SeekPoint seekPoint = new SeekPoint(this.f12330EcrQTnpuWeUzy.m8175EcrQTnpuWeUzy(iM8415oBRSAaY), this.f12332ixm.m8175EcrQTnpuWeUzy(iM8415oBRSAaY));
        if (seekPoint.f11878zyhKqkFVOX == j || iM8415oBRSAaY == this.f12330EcrQTnpuWeUzy.m8176ixm() - 1) {
            return new SeekMap.SeekPoints(seekPoint);
        }
        int i = iM8415oBRSAaY + 1;
        return new SeekMap.SeekPoints(seekPoint, new SeekPoint(this.f12330EcrQTnpuWeUzy.m8175EcrQTnpuWeUzy(i), this.f12332ixm.m8175EcrQTnpuWeUzy(i)));
    }

    @Override // androidx.media3.extractor.mp3.Seeker
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public long mo12516jtfZsNJMlC(long j) {
        return this.f12330EcrQTnpuWeUzy.m8175EcrQTnpuWeUzy(Util.m8415oBRSAaY(this.f12332ixm, j, true, true));
    }

    @Override // androidx.media3.extractor.SeekMap
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public boolean mo11322oBRSAaY() {
        return true;
    }
}
