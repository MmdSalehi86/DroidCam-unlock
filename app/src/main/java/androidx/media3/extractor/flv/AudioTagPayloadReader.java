package androidx.media3.extractor.flv;

import androidx.media3.common.Format;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.extractor.AacUtil;
import androidx.media3.extractor.TrackOutput;
import androidx.media3.extractor.flv.ME.GTuSOo;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
final class AudioTagPayloadReader extends TagPayloadReader {

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static final int[] f12009oBRSAaY = {5512, 11025, 22050, 44100};

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public boolean f12010EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public int f12011RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public boolean f12012ixm;

    public AudioTagPayloadReader(TrackOutput trackOutput) {
        super(trackOutput);
    }

    @Override // androidx.media3.extractor.flv.TagPayloadReader
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public boolean mo12288ixm(ParsableByteArray parsableByteArray, long j) {
        if (this.f12011RSAaYb == 2) {
            int iM8258zyhKqkFVOX = parsableByteArray.m8258zyhKqkFVOX();
            this.f12033zyhKqkFVOX.mo11070RSAaYb(parsableByteArray, iM8258zyhKqkFVOX);
            this.f12033zyhKqkFVOX.mo9274jtfZsNJMlC(j, 1, iM8258zyhKqkFVOX, 0, null);
            return true;
        }
        int iM8236EcrQTnpuWeU = parsableByteArray.m8236EcrQTnpuWeU();
        if (iM8236EcrQTnpuWeU != 0 || this.f12012ixm) {
            if (this.f12011RSAaYb == 10 && iM8236EcrQTnpuWeU != 1) {
                return false;
            }
            int iM8258zyhKqkFVOX2 = parsableByteArray.m8258zyhKqkFVOX();
            this.f12033zyhKqkFVOX.mo11070RSAaYb(parsableByteArray, iM8258zyhKqkFVOX2);
            this.f12033zyhKqkFVOX.mo9274jtfZsNJMlC(j, 1, iM8258zyhKqkFVOX2, 0, null);
            return true;
        }
        int iM8258zyhKqkFVOX3 = parsableByteArray.m8258zyhKqkFVOX();
        byte[] bArr = new byte[iM8258zyhKqkFVOX3];
        parsableByteArray.m8227DjtfZs(bArr, 0, iM8258zyhKqkFVOX3);
        AacUtil.Config configM12015oBRSAaY = AacUtil.m12015oBRSAaY(bArr);
        this.f12033zyhKqkFVOX.mo11108oBRSAaY(new Format.Builder().m7450AaYbLdH("audio/mp4a-latm").m7447xb13f1487(configM12015oBRSAaY.f11697ixm).m7449OXoBRS(configM12015oBRSAaY.f11696EcrQTnpuWeUzy).m7476oBRSAaYb(configM12015oBRSAaY.f11698zyhKqkFVOX).m7445(Collections.singletonList(bArr)).m7454eUzyhK());
        this.f12012ixm = true;
        return false;
    }

    @Override // androidx.media3.extractor.flv.TagPayloadReader
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public boolean mo12287EcrQTnpuWeUzy(ParsableByteArray parsableByteArray) throws TagPayloadReader.UnsupportedFormatException {
        if (this.f12010EcrQTnpuWeUzy) {
            parsableByteArray.m8261ixm(1);
        } else {
            int iM8236EcrQTnpuWeU = parsableByteArray.m8236EcrQTnpuWeU();
            int i = (iM8236EcrQTnpuWeU >> 4) & 15;
            this.f12011RSAaYb = i;
            if (i == 2) {
                this.f12033zyhKqkFVOX.mo11108oBRSAaY(new Format.Builder().m7450AaYbLdH("audio/mpeg").m7449OXoBRS(1).m7476oBRSAaYb(f12009oBRSAaY[(iM8236EcrQTnpuWeU >> 2) & 3]).m7454eUzyhK());
                this.f12012ixm = true;
            } else if (i == 7 || i == 8) {
                this.f12033zyhKqkFVOX.mo11108oBRSAaY(new Format.Builder().m7450AaYbLdH(i == 7 ? "audio/g711-alaw" : GTuSOo.QTktK).m7449OXoBRS(1).m7476oBRSAaYb(8000).m7454eUzyhK());
                this.f12012ixm = true;
            } else if (i != 10) {
                throw new TagPayloadReader.UnsupportedFormatException("Audio format not supported: " + this.f12011RSAaYb);
            }
            this.f12010EcrQTnpuWeUzy = true;
        }
        return true;
    }
}
