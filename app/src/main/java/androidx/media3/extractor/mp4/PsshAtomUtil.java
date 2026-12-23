package androidx.media3.extractor.mp4;

import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import com.applovin.shadow.okhttp3.internal.http2.Http2Connection;
import com.iab.omid.library.inmobi.internal.RmA.IYMZFCeqcg;
import java.nio.ByteBuffer;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public final class PsshAtomUtil {

    public static final class PsshAtom {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final int f12516EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final UUID[] f12517RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final byte[] f12518ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final UUID f12519zyhKqkFVOX;

        public PsshAtom(UUID uuid, int i, byte[] bArr, UUID[] uuidArr) {
            this.f12519zyhKqkFVOX = uuid;
            this.f12516EcrQTnpuWeUzy = i;
            this.f12518ixm = bArr;
            this.f12517RSAaYb = uuidArr;
        }
    }

    private PsshAtomUtil() {
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static byte[] m12682EcrQTnpuWeUzy(UUID uuid, UUID[] uuidArr, byte[] bArr) {
        int length = (bArr != null ? bArr.length : 0) + 32;
        if (uuidArr != null) {
            length += (uuidArr.length * 16) + 4;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length);
        byteBufferAllocate.putInt(length);
        byteBufferAllocate.putInt(1886614376);
        byteBufferAllocate.putInt(uuidArr != null ? Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE : 0);
        byteBufferAllocate.putLong(uuid.getMostSignificantBits());
        byteBufferAllocate.putLong(uuid.getLeastSignificantBits());
        if (uuidArr != null) {
            byteBufferAllocate.putInt(uuidArr.length);
            for (UUID uuid2 : uuidArr) {
                byteBufferAllocate.putLong(uuid2.getMostSignificantBits());
                byteBufferAllocate.putLong(uuid2.getLeastSignificantBits());
            }
        }
        if (bArr == null || bArr.length == 0) {
            byteBufferAllocate.putInt(0);
        } else {
            byteBufferAllocate.putInt(bArr.length);
            byteBufferAllocate.put(bArr);
        }
        return byteBufferAllocate.array();
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static boolean m12684ixm(byte[] bArr) {
        return m12683RSAaYb(bArr) != null;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static byte[] m12685zyhKqkFVOX(UUID uuid, byte[] bArr) {
        return m12682EcrQTnpuWeUzy(uuid, null, bArr);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static UUID m12686jtfZsNJMlC(byte[] bArr) {
        PsshAtom psshAtomM12683RSAaYb = m12683RSAaYb(bArr);
        if (psshAtomM12683RSAaYb == null) {
            return null;
        }
        return psshAtomM12683RSAaYb.f12519zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static int m12687qkFVOXoBRSAaY(byte[] bArr) {
        PsshAtom psshAtomM12683RSAaYb = m12683RSAaYb(bArr);
        if (psshAtomM12683RSAaYb == null) {
            return -1;
        }
        return psshAtomM12683RSAaYb.f12516EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static byte[] m12688oBRSAaY(byte[] bArr, UUID uuid) {
        PsshAtom psshAtomM12683RSAaYb = m12683RSAaYb(bArr);
        if (psshAtomM12683RSAaYb == null) {
            return null;
        }
        if (uuid.equals(psshAtomM12683RSAaYb.f12519zyhKqkFVOX)) {
            return psshAtomM12683RSAaYb.f12518ixm;
        }
        Log.m8166puWeUzyhK("PsshAtomUtil", "UUID mismatch. Expected: " + uuid + ", got: " + psshAtomM12683RSAaYb.f12519zyhKqkFVOX + ".");
        return null;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static PsshAtom m12683RSAaYb(byte[] bArr) {
        UUID[] uuidArr;
        ParsableByteArray parsableByteArray = new ParsableByteArray(bArr);
        if (parsableByteArray.m8266qkFVOXoBRSAaY() < 32) {
            return null;
        }
        parsableByteArray.m8246x6428a58a(0);
        int iM8258zyhKqkFVOX = parsableByteArray.m8258zyhKqkFVOX();
        int iM8268zyhKqkFVOX = parsableByteArray.m8268zyhKqkFVOX();
        if (iM8268zyhKqkFVOX != iM8258zyhKqkFVOX) {
            Log.m8166puWeUzyhK("PsshAtomUtil", "Advertised atom size (" + iM8268zyhKqkFVOX + IYMZFCeqcg.OQMqrNRAqm + iM8258zyhKqkFVOX);
            return null;
        }
        int iM8268zyhKqkFVOX2 = parsableByteArray.m8268zyhKqkFVOX();
        if (iM8268zyhKqkFVOX2 != 1886614376) {
            Log.m8166puWeUzyhK("PsshAtomUtil", "Atom type is not pssh: " + iM8268zyhKqkFVOX2);
            return null;
        }
        int iM12545ixm = Atom.m12545ixm(parsableByteArray.m8268zyhKqkFVOX());
        if (iM12545ixm > 1) {
            Log.m8166puWeUzyhK("PsshAtomUtil", "Unsupported pssh version: " + iM12545ixm);
            return null;
        }
        UUID uuid = new UUID(parsableByteArray.m8237VOXoBRSAa(), parsableByteArray.m8237VOXoBRSAa());
        if (iM12545ixm == 1) {
            int iM8247OXoBRSAa = parsableByteArray.m8247OXoBRSAa();
            uuidArr = new UUID[iM8247OXoBRSAa];
            for (int i = 0; i < iM8247OXoBRSAa; i++) {
                uuidArr[i] = new UUID(parsableByteArray.m8237VOXoBRSAa(), parsableByteArray.m8237VOXoBRSAa());
            }
        } else {
            uuidArr = null;
        }
        int iM8247OXoBRSAa2 = parsableByteArray.m8247OXoBRSAa();
        int iM8258zyhKqkFVOX2 = parsableByteArray.m8258zyhKqkFVOX();
        if (iM8247OXoBRSAa2 == iM8258zyhKqkFVOX2) {
            byte[] bArr2 = new byte[iM8247OXoBRSAa2];
            parsableByteArray.m8227DjtfZs(bArr2, 0, iM8247OXoBRSAa2);
            return new PsshAtom(uuid, iM12545ixm, bArr2, uuidArr);
        }
        Log.m8166puWeUzyhK("PsshAtomUtil", "Atom data size (" + iM8247OXoBRSAa2 + ") does not match the bytes left: " + iM8258zyhKqkFVOX2);
        return null;
    }
}
