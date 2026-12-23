package androidx.media3.extractor.metadata.emsg;

import androidx.media3.common.Metadata;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.extractor.metadata.MetadataInputBuffer;
import androidx.media3.extractor.metadata.SimpleMetadataDecoder;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class EventMessageDecoder extends SimpleMetadataDecoder {
    @Override // androidx.media3.extractor.metadata.SimpleMetadataDecoder
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public Metadata mo12330EcrQTnpuWeUzy(MetadataInputBuffer metadataInputBuffer, ByteBuffer byteBuffer) {
        return new Metadata(m12336ixm(new ParsableByteArray(byteBuffer.array(), byteBuffer.limit())));
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public EventMessage m12336ixm(ParsableByteArray parsableByteArray) {
        return new EventMessage((String) Assertions.m8066oBRSAaY(parsableByteArray.m8238RSAaY()), (String) Assertions.m8066oBRSAaY(parsableByteArray.m8238RSAaY()), parsableByteArray.m8237VOXoBRSAa(), parsableByteArray.m8237VOXoBRSAa(), Arrays.copyOfRange(parsableByteArray.m8269oBRSAaY(), parsableByteArray.m8264jtfZsNJMlC(), parsableByteArray.m8266qkFVOXoBRSAaY()));
    }
}
