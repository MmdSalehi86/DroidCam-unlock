package androidx.emoji2.text;

import androidx.emoji2.text.flatbuffer.MetadataList;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes.dex */
class MetadataListReader {

    public static class ByteBufferReader implements OpenTypeReader {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final ByteBuffer f6102zyhKqkFVOX;

        public ByteBufferReader(ByteBuffer byteBuffer) {
            this.f6102zyhKqkFVOX = byteBuffer;
            byteBuffer.order(ByteOrder.BIG_ENDIAN);
        }

        @Override // androidx.emoji2.text.MetadataListReader.OpenTypeReader
        public long getPosition() {
            return this.f6102zyhKqkFVOX.position();
        }

        @Override // androidx.emoji2.text.MetadataListReader.OpenTypeReader
        public int readUnsignedShort() {
            return MetadataListReader.m6151RSAaYb(this.f6102zyhKqkFVOX.getShort());
        }

        @Override // androidx.emoji2.text.MetadataListReader.OpenTypeReader
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public int mo6154EcrQTnpuWeUzy() {
            return this.f6102zyhKqkFVOX.getInt();
        }

        @Override // androidx.emoji2.text.MetadataListReader.OpenTypeReader
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public long mo6155ixm() {
            return MetadataListReader.m6152ixm(this.f6102zyhKqkFVOX.getInt());
        }

        @Override // androidx.emoji2.text.MetadataListReader.OpenTypeReader
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public void mo6156zyhKqkFVOX(int i) {
            ByteBuffer byteBuffer = this.f6102zyhKqkFVOX;
            byteBuffer.position(byteBuffer.position() + i);
        }
    }

    public static class InputStreamOpenTypeReader implements OpenTypeReader {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final ByteBuffer f6103EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public long f6104RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final InputStream f6105ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final byte[] f6106zyhKqkFVOX;

        @Override // androidx.emoji2.text.MetadataListReader.OpenTypeReader
        public long getPosition() {
            return this.f6104RSAaYb;
        }

        @Override // androidx.emoji2.text.MetadataListReader.OpenTypeReader
        public int readUnsignedShort() throws IOException {
            this.f6103EcrQTnpuWeUzy.position(0);
            m6157RSAaYb(2);
            return MetadataListReader.m6151RSAaYb(this.f6103EcrQTnpuWeUzy.getShort());
        }

        @Override // androidx.emoji2.text.MetadataListReader.OpenTypeReader
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public int mo6154EcrQTnpuWeUzy() throws IOException {
            this.f6103EcrQTnpuWeUzy.position(0);
            m6157RSAaYb(4);
            return this.f6103EcrQTnpuWeUzy.getInt();
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final void m6157RSAaYb(int i) throws IOException {
            if (this.f6105ixm.read(this.f6106zyhKqkFVOX, 0, i) != i) {
                throw new IOException("read failed");
            }
            this.f6104RSAaYb += (long) i;
        }

        @Override // androidx.emoji2.text.MetadataListReader.OpenTypeReader
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        public long mo6155ixm() throws IOException {
            this.f6103EcrQTnpuWeUzy.position(0);
            m6157RSAaYb(4);
            return MetadataListReader.m6152ixm(this.f6103EcrQTnpuWeUzy.getInt());
        }

        @Override // androidx.emoji2.text.MetadataListReader.OpenTypeReader
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public void mo6156zyhKqkFVOX(int i) throws IOException {
            while (i > 0) {
                int iSkip = (int) this.f6105ixm.skip(i);
                if (iSkip < 1) {
                    throw new IOException("Skip didn't move at least 1 byte forward");
                }
                i -= iSkip;
                this.f6104RSAaYb += (long) iSkip;
            }
        }
    }

    public static class OffsetInfo {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final long f6107EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final long f6108zyhKqkFVOX;

        public OffsetInfo(long j, long j2) {
            this.f6108zyhKqkFVOX = j;
            this.f6107EcrQTnpuWeUzy = j2;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public long m6158zyhKqkFVOX() {
            return this.f6108zyhKqkFVOX;
        }
    }

    public interface OpenTypeReader {
        long getPosition();

        int readUnsignedShort();

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        int mo6154EcrQTnpuWeUzy();

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        long mo6155ixm();

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        void mo6156zyhKqkFVOX(int i);
    }

    private MetadataListReader() {
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static MetadataList m6150EcrQTnpuWeUzy(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
        byteBufferDuplicate.position((int) m6153zyhKqkFVOX(new ByteBufferReader(byteBufferDuplicate)).m6158zyhKqkFVOX());
        return MetadataList.m6263lCixm(byteBufferDuplicate);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static int m6151RSAaYb(short s) {
        return s & 65535;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static long m6152ixm(int i) {
        return ((long) i) & 4294967295L;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static OffsetInfo m6153zyhKqkFVOX(OpenTypeReader openTypeReader) throws IOException {
        long jMo6155ixm;
        openTypeReader.mo6156zyhKqkFVOX(4);
        int unsignedShort = openTypeReader.readUnsignedShort();
        if (unsignedShort > 100) {
            throw new IOException("Cannot read metadata.");
        }
        openTypeReader.mo6156zyhKqkFVOX(6);
        int i = 0;
        while (true) {
            if (i >= unsignedShort) {
                jMo6155ixm = -1;
                break;
            }
            int iMo6154EcrQTnpuWeUzy = openTypeReader.mo6154EcrQTnpuWeUzy();
            openTypeReader.mo6156zyhKqkFVOX(4);
            jMo6155ixm = openTypeReader.mo6155ixm();
            openTypeReader.mo6156zyhKqkFVOX(4);
            if (1835365473 == iMo6154EcrQTnpuWeUzy) {
                break;
            }
            i++;
        }
        if (jMo6155ixm != -1) {
            openTypeReader.mo6156zyhKqkFVOX((int) (jMo6155ixm - openTypeReader.getPosition()));
            openTypeReader.mo6156zyhKqkFVOX(12);
            long jMo6155ixm2 = openTypeReader.mo6155ixm();
            for (int i2 = 0; i2 < jMo6155ixm2; i2++) {
                int iMo6154EcrQTnpuWeUzy2 = openTypeReader.mo6154EcrQTnpuWeUzy();
                long jMo6155ixm3 = openTypeReader.mo6155ixm();
                long jMo6155ixm4 = openTypeReader.mo6155ixm();
                if (1164798569 == iMo6154EcrQTnpuWeUzy2 || 1701669481 == iMo6154EcrQTnpuWeUzy2) {
                    return new OffsetInfo(jMo6155ixm3 + jMo6155ixm, jMo6155ixm4);
                }
            }
        }
        throw new IOException("Cannot read metadata.");
    }
}
