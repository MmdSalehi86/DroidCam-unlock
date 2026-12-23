package androidx.media3.extractor.metadata.scte35;

import androidx.media3.common.Metadata;
import androidx.media3.common.util.ParsableBitArray;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.TimestampAdjuster;
import androidx.media3.extractor.metadata.MetadataInputBuffer;
import androidx.media3.extractor.metadata.SimpleMetadataDecoder;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class SpliceInfoDecoder extends SimpleMetadataDecoder {

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public TimestampAdjuster f12163ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final ParsableByteArray f12164zyhKqkFVOX = new ParsableByteArray();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final ParsableBitArray f12162EcrQTnpuWeUzy = new ParsableBitArray();

    @Override // androidx.media3.extractor.metadata.SimpleMetadataDecoder
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public Metadata mo12330EcrQTnpuWeUzy(MetadataInputBuffer metadataInputBuffer, ByteBuffer byteBuffer) {
        Metadata.Entry spliceNullCommand;
        TimestampAdjuster timestampAdjuster = this.f12163ixm;
        if (timestampAdjuster == null || metadataInputBuffer.f12067EcrQTnpuWeU != timestampAdjuster.m8307jtfZsNJMlC()) {
            TimestampAdjuster timestampAdjuster2 = new TimestampAdjuster(metadataInputBuffer.f8654jtfZsNJMlC);
            this.f12163ixm = timestampAdjuster2;
            timestampAdjuster2.m8306zyhKqkFVOX(metadataInputBuffer.f8654jtfZsNJMlC - metadataInputBuffer.f12067EcrQTnpuWeU);
        }
        byte[] bArrArray = byteBuffer.array();
        int iLimit = byteBuffer.limit();
        this.f12164zyhKqkFVOX.m8248YbLdHgwGPDjtfZsN(bArrArray, iLimit);
        this.f12162EcrQTnpuWeUzy.m8214RSAaYbLdHgwGP(bArrArray, iLimit);
        this.f12162EcrQTnpuWeUzy.m8223OXoBRSAaYbL(39);
        long jM8217puWeUzyhK = (((long) this.f12162EcrQTnpuWeUzy.m8217puWeUzyhK(1)) << 32) | ((long) this.f12162EcrQTnpuWeUzy.m8217puWeUzyhK(32));
        this.f12162EcrQTnpuWeUzy.m8223OXoBRSAaYbL(20);
        int iM8217puWeUzyhK = this.f12162EcrQTnpuWeUzy.m8217puWeUzyhK(12);
        int iM8217puWeUzyhK2 = this.f12162EcrQTnpuWeUzy.m8217puWeUzyhK(8);
        this.f12164zyhKqkFVOX.m8261ixm(14);
        if (iM8217puWeUzyhK2 == 0) {
            spliceNullCommand = new SpliceNullCommand();
        } else if (iM8217puWeUzyhK2 == 255) {
            spliceNullCommand = PrivateCommand.m12414zyhKqkFVOX(this.f12164zyhKqkFVOX, iM8217puWeUzyhK, jM8217puWeUzyhK);
        } else if (iM8217puWeUzyhK2 == 4) {
            spliceNullCommand = SpliceScheduleCommand.m12424zyhKqkFVOX(this.f12164zyhKqkFVOX);
        } else if (iM8217puWeUzyhK2 != 5) {
            spliceNullCommand = iM8217puWeUzyhK2 != 6 ? null : TimeSignalCommand.m12438zyhKqkFVOX(this.f12164zyhKqkFVOX, jM8217puWeUzyhK, this.f12163ixm);
        } else {
            spliceNullCommand = SpliceInsertCommand.m12417zyhKqkFVOX(this.f12164zyhKqkFVOX, jM8217puWeUzyhK, this.f12163ixm);
        }
        return spliceNullCommand == null ? new Metadata(new Metadata.Entry[0]) : new Metadata(spliceNullCommand);
    }
}
