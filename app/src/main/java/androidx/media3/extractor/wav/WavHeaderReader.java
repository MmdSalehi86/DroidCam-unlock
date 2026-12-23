package androidx.media3.extractor.wav;

import android.util.Pair;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.ExtractorInput;

/* JADX INFO: loaded from: classes.dex */
final class WavHeaderReader {

    public static final class ChunkHeader {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final long f13471EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final int f13472zyhKqkFVOX;

        public ChunkHeader(int i, long j) {
            this.f13472zyhKqkFVOX = i;
            this.f13471EcrQTnpuWeUzy = j;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static ChunkHeader m13360zyhKqkFVOX(ExtractorInput extractorInput, ParsableByteArray parsableByteArray) {
            extractorInput.mo12092zyhKq(parsableByteArray.m8269oBRSAaY(), 0, 8);
            parsableByteArray.m8246x6428a58a(0);
            return new ChunkHeader(parsableByteArray.m8268zyhKqkFVOX(), parsableByteArray.m8263AaYbLdHgwGPDjtfZ());
        }
    }

    private WavHeaderReader() {
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static WavFormat m13355EcrQTnpuWeUzy(ExtractorInput extractorInput) throws ParserException {
        byte[] bArr;
        ParsableByteArray parsableByteArray = new ParsableByteArray(16);
        ChunkHeader chunkHeaderM13356RSAaYb = m13356RSAaYb(1718449184, extractorInput, parsableByteArray);
        Assertions.m8065qkFVOXoBRSAaY(chunkHeaderM13356RSAaYb.f13471EcrQTnpuWeUzy >= 16);
        extractorInput.mo12092zyhKq(parsableByteArray.m8269oBRSAaY(), 0, 16);
        parsableByteArray.m8246x6428a58a(0);
        int iM8255EcrQTnpuWeUz = parsableByteArray.m8255EcrQTnpuWeUz();
        int iM8255EcrQTnpuWeUz2 = parsableByteArray.m8255EcrQTnpuWeUz();
        int iM8274hKqkFVOX = parsableByteArray.m8274hKqkFVOX();
        int iM8274hKqkFVOX2 = parsableByteArray.m8274hKqkFVOX();
        int iM8255EcrQTnpuWeUz3 = parsableByteArray.m8255EcrQTnpuWeUz();
        int iM8255EcrQTnpuWeUz4 = parsableByteArray.m8255EcrQTnpuWeUz();
        int i = ((int) chunkHeaderM13356RSAaYb.f13471EcrQTnpuWeUzy) - 16;
        if (i > 0) {
            bArr = new byte[i];
            extractorInput.mo12092zyhKq(bArr, 0, i);
        } else {
            bArr = Util.f8242jtfZsNJMlC;
        }
        byte[] bArr2 = bArr;
        extractorInput.mo12091YbLdHgwGPDjtfZsN((int) (extractorInput.mo12093jtfZsNJMlC() - extractorInput.getPosition()));
        return new WavFormat(iM8255EcrQTnpuWeUz, iM8255EcrQTnpuWeUz2, iM8274hKqkFVOX, iM8274hKqkFVOX2, iM8255EcrQTnpuWeUz3, iM8255EcrQTnpuWeUz4, bArr2);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static ChunkHeader m13356RSAaYb(int i, ExtractorInput extractorInput, ParsableByteArray parsableByteArray) throws ParserException {
        ChunkHeader chunkHeaderM13360zyhKqkFVOX = ChunkHeader.m13360zyhKqkFVOX(extractorInput, parsableByteArray);
        while (chunkHeaderM13360zyhKqkFVOX.f13472zyhKqkFVOX != i) {
            Log.m8166puWeUzyhK("WavHeaderReader", "Ignoring unknown WAV chunk: " + chunkHeaderM13360zyhKqkFVOX.f13472zyhKqkFVOX);
            long j = chunkHeaderM13360zyhKqkFVOX.f13471EcrQTnpuWeUzy;
            long j2 = 8 + j;
            if (j % 2 != 0) {
                j2 = 9 + j;
            }
            if (j2 > 2147483647L) {
                throw ParserException.m7661ixm("Chunk is too large (~2GB+) to skip; id: " + chunkHeaderM13360zyhKqkFVOX.f13472zyhKqkFVOX);
            }
            extractorInput.mo12091YbLdHgwGPDjtfZsN((int) j2);
            chunkHeaderM13360zyhKqkFVOX = ChunkHeader.m13360zyhKqkFVOX(extractorInput, parsableByteArray);
        }
        return chunkHeaderM13360zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static long m13357ixm(ExtractorInput extractorInput) {
        ParsableByteArray parsableByteArray = new ParsableByteArray(8);
        ChunkHeader chunkHeaderM13360zyhKqkFVOX = ChunkHeader.m13360zyhKqkFVOX(extractorInput, parsableByteArray);
        if (chunkHeaderM13360zyhKqkFVOX.f13472zyhKqkFVOX != 1685272116) {
            extractorInput.mo12082fZsNJMl();
            return -1L;
        }
        extractorInput.mo12094qkFVOXoBRSAaY(8);
        parsableByteArray.m8246x6428a58a(0);
        extractorInput.mo12092zyhKq(parsableByteArray.m8269oBRSAaY(), 0, 8);
        long jM8265xm = parsableByteArray.m8265xm();
        extractorInput.mo12091YbLdHgwGPDjtfZsN(((int) chunkHeaderM13360zyhKqkFVOX.f13471EcrQTnpuWeUzy) + 8);
        return jM8265xm;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static boolean m13358zyhKqkFVOX(ExtractorInput extractorInput) {
        ParsableByteArray parsableByteArray = new ParsableByteArray(8);
        int i = ChunkHeader.m13360zyhKqkFVOX(extractorInput, parsableByteArray).f13472zyhKqkFVOX;
        if (i != 1380533830 && i != 1380333108) {
            return false;
        }
        extractorInput.mo12092zyhKq(parsableByteArray.m8269oBRSAaY(), 0, 4);
        parsableByteArray.m8246x6428a58a(0);
        int iM8268zyhKqkFVOX = parsableByteArray.m8268zyhKqkFVOX();
        if (iM8268zyhKqkFVOX == 1463899717) {
            return true;
        }
        Log.m8165ixm("WavHeaderReader", "Unsupported form type: " + iM8268zyhKqkFVOX);
        return false;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static Pair m13359oBRSAaY(ExtractorInput extractorInput) throws ParserException {
        extractorInput.mo12082fZsNJMl();
        ChunkHeader chunkHeaderM13356RSAaYb = m13356RSAaYb(1684108385, extractorInput, new ParsableByteArray(8));
        extractorInput.mo12091YbLdHgwGPDjtfZsN(8);
        return Pair.create(Long.valueOf(extractorInput.getPosition()), Long.valueOf(chunkHeaderM13356RSAaYb.f13471EcrQTnpuWeUzy));
    }
}
