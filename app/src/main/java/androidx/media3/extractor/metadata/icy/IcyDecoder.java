package androidx.media3.extractor.metadata.icy;

import androidx.media3.common.Metadata;
import androidx.media3.extractor.metadata.MetadataInputBuffer;
import androidx.media3.extractor.metadata.SimpleMetadataDecoder;
import com.dev47apps.obsdroidcam.AbstractC2286hKqkFVOXoB;
import com.dev47apps.obsdroidcam.AbstractC2498yhKqkFVOX;
import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CharsetDecoder;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class IcyDecoder extends SimpleMetadataDecoder {

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final Pattern f12090ixm = Pattern.compile("(.+?)='(.*?)';", 32);

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final CharsetDecoder f12092zyhKqkFVOX = AbstractC2498yhKqkFVOX.f23469ixm.newDecoder();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final CharsetDecoder f12091EcrQTnpuWeUzy = AbstractC2498yhKqkFVOX.f23467EcrQTnpuWeUzy.newDecoder();

    @Override // androidx.media3.extractor.metadata.SimpleMetadataDecoder
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public Metadata mo12330EcrQTnpuWeUzy(MetadataInputBuffer metadataInputBuffer, ByteBuffer byteBuffer) {
        String strM12344ixm = m12344ixm(byteBuffer);
        byte[] bArr = new byte[byteBuffer.limit()];
        byteBuffer.get(bArr);
        String str = null;
        if (strM12344ixm == null) {
            return new Metadata(new IcyInfo(bArr, null, null));
        }
        Matcher matcher = f12090ixm.matcher(strM12344ixm);
        String str2 = null;
        for (int iEnd = 0; matcher.find(iEnd); iEnd = matcher.end()) {
            String strGroup = matcher.group(1);
            String strGroup2 = matcher.group(2);
            if (strGroup != null) {
                String strM25456oBRSAaY = AbstractC2286hKqkFVOXoB.m25456oBRSAaY(strGroup);
                strM25456oBRSAaY.getClass();
                if (strM25456oBRSAaY.equals("streamurl")) {
                    str2 = strGroup2;
                } else if (strM25456oBRSAaY.equals("streamtitle")) {
                    str = strGroup2;
                }
            }
        }
        return new Metadata(new IcyInfo(bArr, str, str2));
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final String m12344ixm(ByteBuffer byteBuffer) {
        try {
            String string = this.f12092zyhKqkFVOX.decode(byteBuffer).toString();
            this.f12092zyhKqkFVOX.reset();
            byteBuffer.rewind();
            return string;
        } catch (CharacterCodingException unused) {
            this.f12092zyhKqkFVOX.reset();
            byteBuffer.rewind();
            try {
                return this.f12091EcrQTnpuWeUzy.decode(byteBuffer).toString();
            } catch (CharacterCodingException unused2) {
                return null;
            } finally {
                this.f12091EcrQTnpuWeUzy.reset();
                byteBuffer.rewind();
            }
        } catch (Throwable th) {
            this.f12092zyhKqkFVOX.reset();
            byteBuffer.rewind();
            throw th;
        }
    }
}
