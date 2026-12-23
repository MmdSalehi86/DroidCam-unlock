package androidx.media3.exoplayer.audio;

import androidx.media3.common.audio.AudioProcessor;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.extractor.OpusUtil;
import com.dev47apps.obsdroidcam.Vo;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class OggOpusAudioPacketizer {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final byte[] f9661RSAaYb = {79, 103, 103, 83, 0, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 28, -43, -59, -9, 1, 19, 79, 112, 117, 115, 72, 101, 97, 100, 1, 2, 56, 1, -128, -69, 0, 0, 0, 0, 0};

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static final byte[] f9662oBRSAaY = {79, 103, 103, 83, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 11, -103, 87, 83, 1, 16, 79, 112, 117, 115, 84, 97, 103, 115, 0, 0, 0, 0, 0, 0, 0, 0};

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public ByteBuffer f9665zyhKqkFVOX = AudioProcessor.f7975zyhKqkFVOX;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public int f9664ixm = 0;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public int f9663EcrQTnpuWeUzy = 2;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final ByteBuffer m10065EcrQTnpuWeUzy(ByteBuffer byteBuffer, byte[] bArr) {
        int i;
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i2 = iLimit - iPosition;
        int i3 = (i2 + 255) / 255;
        int length = i3 + 27 + i2;
        if (this.f9663EcrQTnpuWeUzy == 2) {
            int length2 = bArr != null ? bArr.length + 28 : f9661RSAaYb.length;
            length += f9662oBRSAaY.length + length2;
            i = length2;
        } else {
            i = 0;
        }
        ByteBuffer byteBufferM10067ixm = m10067ixm(length);
        if (this.f9663EcrQTnpuWeUzy == 2) {
            if (bArr != null) {
                m10070oBRSAaY(byteBufferM10067ixm, bArr);
            } else {
                byteBufferM10067ixm.put(f9661RSAaYb);
            }
            byteBufferM10067ixm.put(f9662oBRSAaY);
        }
        int iM12184fZsNJMl = this.f9664ixm + OpusUtil.m12184fZsNJMl(byteBuffer);
        this.f9664ixm = iM12184fZsNJMl;
        m10069jtfZsNJMlC(byteBufferM10067ixm, iM12184fZsNJMl, this.f9663EcrQTnpuWeUzy, i3, false);
        for (int i4 = 0; i4 < i3; i4++) {
            if (i2 >= 255) {
                byteBufferM10067ixm.put((byte) -1);
                i2 -= 255;
            } else {
                byteBufferM10067ixm.put((byte) i2);
                i2 = 0;
            }
        }
        while (iPosition < iLimit) {
            byteBufferM10067ixm.put(byteBuffer.get(iPosition));
            iPosition++;
        }
        byteBuffer.position(byteBuffer.limit());
        byteBufferM10067ixm.flip();
        if (this.f9663EcrQTnpuWeUzy == 2) {
            byte[] bArrArray = byteBufferM10067ixm.array();
            int iArrayOffset = byteBufferM10067ixm.arrayOffset() + i;
            byte[] bArr2 = f9662oBRSAaY;
            byteBufferM10067ixm.putInt(i + bArr2.length + 22, Util.m8402AaYbLdHgwGPDjtfZ(bArrArray, iArrayOffset + bArr2.length, byteBufferM10067ixm.limit() - byteBufferM10067ixm.position(), 0));
        } else {
            byteBufferM10067ixm.putInt(22, Util.m8402AaYbLdHgwGPDjtfZ(byteBufferM10067ixm.array(), byteBufferM10067ixm.arrayOffset(), byteBufferM10067ixm.limit() - byteBufferM10067ixm.position(), 0));
        }
        this.f9663EcrQTnpuWeUzy++;
        return byteBufferM10067ixm;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public void m10066RSAaYb() {
        this.f9665zyhKqkFVOX = AudioProcessor.f7975zyhKqkFVOX;
        this.f9664ixm = 0;
        this.f9663EcrQTnpuWeUzy = 2;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final ByteBuffer m10067ixm(int i) {
        if (this.f9665zyhKqkFVOX.capacity() < i) {
            this.f9665zyhKqkFVOX = ByteBuffer.allocate(i).order(ByteOrder.LITTLE_ENDIAN);
        } else {
            this.f9665zyhKqkFVOX.clear();
        }
        return this.f9665zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public void m10068zyhKqkFVOX(DecoderInputBuffer decoderInputBuffer, List list) {
        Assertions.m8066oBRSAaY(decoderInputBuffer.f8649RSAaY);
        if (decoderInputBuffer.f8649RSAaY.limit() - decoderInputBuffer.f8649RSAaY.position() == 0) {
            return;
        }
        this.f9665zyhKqkFVOX = m10065EcrQTnpuWeUzy(decoderInputBuffer.f8649RSAaY, (this.f9663EcrQTnpuWeUzy == 2 && (list.size() == 1 || list.size() == 3)) ? (byte[]) list.get(0) : null);
        decoderInputBuffer.mo8780YbLdHgwGPDjtfZsN();
        decoderInputBuffer.m8798xm(this.f9665zyhKqkFVOX.remaining());
        decoderInputBuffer.f8649RSAaY.put(this.f9665zyhKqkFVOX);
        decoderInputBuffer.m8795sNJMlCixm();
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final void m10069jtfZsNJMlC(ByteBuffer byteBuffer, long j, int i, int i2, boolean z) {
        byteBuffer.put((byte) 79);
        byteBuffer.put((byte) 103);
        byteBuffer.put((byte) 103);
        byteBuffer.put((byte) 83);
        byteBuffer.put((byte) 0);
        byteBuffer.put(z ? (byte) 2 : (byte) 0);
        byteBuffer.putLong(j);
        byteBuffer.putInt(0);
        byteBuffer.putInt(i);
        byteBuffer.putInt(0);
        byteBuffer.put(Vo.m19246zyhKqkFVOX(i2));
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void m10070oBRSAaY(ByteBuffer byteBuffer, byte[] bArr) {
        m10069jtfZsNJMlC(byteBuffer, 0L, 0, 1, true);
        byteBuffer.put(Vo.m19246zyhKqkFVOX(bArr.length));
        byteBuffer.put(bArr);
        byteBuffer.putInt(22, Util.m8402AaYbLdHgwGPDjtfZ(byteBuffer.array(), byteBuffer.arrayOffset(), bArr.length + 28, 0));
        byteBuffer.position(bArr.length + 28);
    }
}
