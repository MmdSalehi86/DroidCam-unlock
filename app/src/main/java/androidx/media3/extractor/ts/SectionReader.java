package androidx.media3.extractor.ts;

import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.TimestampAdjuster;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.ExtractorOutput;

/* JADX INFO: loaded from: classes.dex */
public final class SectionReader implements TsPayloadReader {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final ParsableByteArray f13369EcrQTnpuWeUzy = new ParsableByteArray(32);

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public int f13370RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public int f13371ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final SectionPayloadReader f13372zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public boolean f13373jtfZsNJMlC;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public boolean f13374oBRSAaY;

    public SectionReader(SectionPayloadReader sectionPayloadReader) {
        this.f13372zyhKqkFVOX = sectionPayloadReader;
    }

    @Override // androidx.media3.extractor.ts.TsPayloadReader
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public void mo13263EcrQTnpuWeUzy(ParsableByteArray parsableByteArray, int i) {
        int iM8264jtfZsNJMlC;
        boolean z = (i & 1) != 0;
        if (z) {
            iM8264jtfZsNJMlC = parsableByteArray.m8264jtfZsNJMlC() + parsableByteArray.m8236EcrQTnpuWeU();
        } else {
            iM8264jtfZsNJMlC = -1;
        }
        if (this.f13373jtfZsNJMlC) {
            if (!z) {
                return;
            }
            this.f13373jtfZsNJMlC = false;
            parsableByteArray.m8246x6428a58a(iM8264jtfZsNJMlC);
            this.f13370RSAaYb = 0;
        }
        while (parsableByteArray.m8258zyhKqkFVOX() > 0) {
            int i2 = this.f13370RSAaYb;
            if (i2 < 3) {
                if (i2 == 0) {
                    int iM8236EcrQTnpuWeU = parsableByteArray.m8236EcrQTnpuWeU();
                    parsableByteArray.m8246x6428a58a(parsableByteArray.m8264jtfZsNJMlC() - 1);
                    if (iM8236EcrQTnpuWeU == 255) {
                        this.f13373jtfZsNJMlC = true;
                        return;
                    }
                }
                int iMin = Math.min(parsableByteArray.m8258zyhKqkFVOX(), 3 - this.f13370RSAaYb);
                parsableByteArray.m8227DjtfZs(this.f13369EcrQTnpuWeUzy.m8269oBRSAaY(), this.f13370RSAaYb, iMin);
                int i3 = this.f13370RSAaYb + iMin;
                this.f13370RSAaYb = i3;
                if (i3 == 3) {
                    this.f13369EcrQTnpuWeUzy.m8246x6428a58a(0);
                    this.f13369EcrQTnpuWeUzy.m8271Cixm(3);
                    this.f13369EcrQTnpuWeUzy.m8261ixm(1);
                    int iM8236EcrQTnpuWeU2 = this.f13369EcrQTnpuWeUzy.m8236EcrQTnpuWeU();
                    int iM8236EcrQTnpuWeU3 = this.f13369EcrQTnpuWeUzy.m8236EcrQTnpuWeU();
                    this.f13374oBRSAaY = (iM8236EcrQTnpuWeU2 & 128) != 0;
                    this.f13371ixm = (((iM8236EcrQTnpuWeU2 & 15) << 8) | iM8236EcrQTnpuWeU3) + 3;
                    int iM8226EcrQTnpuWeUzy = this.f13369EcrQTnpuWeUzy.m8226EcrQTnpuWeUzy();
                    int i4 = this.f13371ixm;
                    if (iM8226EcrQTnpuWeUzy < i4) {
                        this.f13369EcrQTnpuWeUzy.m8254ixm(Math.min(4098, Math.max(i4, this.f13369EcrQTnpuWeUzy.m8226EcrQTnpuWeUzy() * 2)));
                    }
                }
            } else {
                int iMin2 = Math.min(parsableByteArray.m8258zyhKqkFVOX(), this.f13371ixm - this.f13370RSAaYb);
                parsableByteArray.m8227DjtfZs(this.f13369EcrQTnpuWeUzy.m8269oBRSAaY(), this.f13370RSAaYb, iMin2);
                int i5 = this.f13370RSAaYb + iMin2;
                this.f13370RSAaYb = i5;
                int i6 = this.f13371ixm;
                if (i5 != i6) {
                    continue;
                } else {
                    if (!this.f13374oBRSAaY) {
                        this.f13369EcrQTnpuWeUzy.m8271Cixm(i6);
                    } else {
                        if (Util.m8402AaYbLdHgwGPDjtfZ(this.f13369EcrQTnpuWeUzy.m8269oBRSAaY(), 0, this.f13371ixm, -1) != 0) {
                            this.f13373jtfZsNJMlC = true;
                            return;
                        }
                        this.f13369EcrQTnpuWeUzy.m8271Cixm(this.f13371ixm - 4);
                    }
                    this.f13369EcrQTnpuWeUzy.m8246x6428a58a(0);
                    this.f13372zyhKqkFVOX.mo13260EcrQTnpuWeUzy(this.f13369EcrQTnpuWeUzy);
                    this.f13370RSAaYb = 0;
                }
            }
        }
    }

    @Override // androidx.media3.extractor.ts.TsPayloadReader
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public void mo13265ixm(TimestampAdjuster timestampAdjuster, ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        this.f13372zyhKqkFVOX.mo13261ixm(timestampAdjuster, extractorOutput, trackIdGenerator);
        this.f13373jtfZsNJMlC = true;
    }

    @Override // androidx.media3.extractor.ts.TsPayloadReader
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public void mo13267zyhKqkFVOX() {
        this.f13373jtfZsNJMlC = true;
    }
}
