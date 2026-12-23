package androidx.media3.extractor.metadata.dvbsi;

import androidx.media3.common.Metadata;
import androidx.media3.common.util.ParsableBitArray;
import androidx.media3.extractor.metadata.MetadataInputBuffer;
import androidx.media3.extractor.metadata.SimpleMetadataDecoder;
import com.dev47apps.obsdroidcam.AbstractC2498yhKqkFVOX;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class AppInfoTableDecoder extends SimpleMetadataDecoder {
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static Metadata m12333ixm(ParsableBitArray parsableBitArray) {
        parsableBitArray.m8223OXoBRSAaYbL(12);
        int iM8209RSAaYb = (parsableBitArray.m8209RSAaYb() + parsableBitArray.m8217puWeUzyhK(12)) - 4;
        parsableBitArray.m8223OXoBRSAaYbL(44);
        parsableBitArray.m8213DjtfZsNJMl(parsableBitArray.m8217puWeUzyhK(12));
        parsableBitArray.m8223OXoBRSAaYbL(16);
        ArrayList arrayList = new ArrayList();
        while (true) {
            String strM8208DjtfZs = null;
            if (parsableBitArray.m8209RSAaYb() >= iM8209RSAaYb) {
                break;
            }
            parsableBitArray.m8223OXoBRSAaYbL(48);
            int iM8217puWeUzyhK = parsableBitArray.m8217puWeUzyhK(8);
            parsableBitArray.m8223OXoBRSAaYbL(4);
            int iM8209RSAaYb2 = parsableBitArray.m8209RSAaYb() + parsableBitArray.m8217puWeUzyhK(12);
            String strM8208DjtfZs2 = null;
            while (parsableBitArray.m8209RSAaYb() < iM8209RSAaYb2) {
                int iM8217puWeUzyhK2 = parsableBitArray.m8217puWeUzyhK(8);
                int iM8217puWeUzyhK3 = parsableBitArray.m8217puWeUzyhK(8);
                int iM8209RSAaYb3 = parsableBitArray.m8209RSAaYb() + iM8217puWeUzyhK3;
                if (iM8217puWeUzyhK2 == 2) {
                    int iM8217puWeUzyhK4 = parsableBitArray.m8217puWeUzyhK(16);
                    parsableBitArray.m8223OXoBRSAaYbL(8);
                    if (iM8217puWeUzyhK4 == 3) {
                        while (parsableBitArray.m8209RSAaYb() < iM8209RSAaYb3) {
                            strM8208DjtfZs = parsableBitArray.m8208DjtfZs(parsableBitArray.m8217puWeUzyhK(8), AbstractC2498yhKqkFVOX.f23470zyhKqkFVOX);
                            int iM8217puWeUzyhK5 = parsableBitArray.m8217puWeUzyhK(8);
                            for (int i = 0; i < iM8217puWeUzyhK5; i++) {
                                parsableBitArray.m8213DjtfZsNJMl(parsableBitArray.m8217puWeUzyhK(8));
                            }
                        }
                    }
                } else if (iM8217puWeUzyhK2 == 21) {
                    strM8208DjtfZs2 = parsableBitArray.m8208DjtfZs(iM8217puWeUzyhK3, AbstractC2498yhKqkFVOX.f23470zyhKqkFVOX);
                }
                parsableBitArray.m8211EcrQTnpuWeU(iM8209RSAaYb3 * 8);
            }
            parsableBitArray.m8211EcrQTnpuWeU(iM8209RSAaYb2 * 8);
            if (strM8208DjtfZs != null && strM8208DjtfZs2 != null) {
                arrayList.add(new AppInfoTable(iM8217puWeUzyhK, strM8208DjtfZs + strM8208DjtfZs2));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new Metadata(arrayList);
    }

    @Override // androidx.media3.extractor.metadata.SimpleMetadataDecoder
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public Metadata mo12330EcrQTnpuWeUzy(MetadataInputBuffer metadataInputBuffer, ByteBuffer byteBuffer) {
        if (byteBuffer.get() == 116) {
            return m12333ixm(new ParsableBitArray(byteBuffer.array(), byteBuffer.limit()));
        }
        return null;
    }
}
