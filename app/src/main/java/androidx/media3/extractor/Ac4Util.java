package androidx.media3.extractor;

import androidx.media3.common.DrmInitData;
import androidx.media3.common.Format;
import androidx.media3.common.util.ParsableBitArray;
import androidx.media3.common.util.ParsableByteArray;
import com.applovin.shadow.okhttp3.internal.ws.WebSocketProtocol;
import com.inmobi.media.core.config.models.AdConfig;
import com.vungle.ads.internal.protos.Sdk;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class Ac4Util {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final int[] f11712zyhKqkFVOX = {2002, 2000, 1920, 1601, 1600, WebSocketProtocol.CLOSE_CLIENT_GOING_AWAY, 1000, 960, 800, 800, 480, Sdk.SDKError.Reason.CONCURRENT_PLAYBACK_UNSUPPORTED_VALUE, Sdk.SDKError.Reason.CONCURRENT_PLAYBACK_UNSUPPORTED_VALUE, 2048};

    public static final class SyncFrameInfo {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final int f11713EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final int f11714RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final int f11715ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final int f11716zyhKqkFVOX;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final int f11717oBRSAaY;

        public SyncFrameInfo(int i, int i2, int i3, int i4, int i5) {
            this.f11716zyhKqkFVOX = i;
            this.f11715ixm = i2;
            this.f11713EcrQTnpuWeUzy = i3;
            this.f11714RSAaYb = i4;
            this.f11717oBRSAaY = i5;
        }
    }

    private Ac4Util() {
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static Format m12026EcrQTnpuWeUzy(ParsableByteArray parsableByteArray, String str, String str2, DrmInitData drmInitData) {
        parsableByteArray.m8261ixm(1);
        return new Format.Builder().m7440vIEcrQTnpuWeU(str).m7450AaYbLdH("audio/ac4").m7449OXoBRS(2).m7476oBRSAaYb(((parsableByteArray.m8236EcrQTnpuWeU() & 32) >> 5) == 1 ? 48000 : 44100).m7456x6428a58a(drmInitData).m7455SAaYbLdH(str2).m7454eUzyhK();
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0084  */
    /* JADX WARN: Code duplicated, block: B:44:0x008c  */
    /* JADX WARN: Code duplicated, block: B:47:0x0091  */
    /* JADX WARN: Code duplicated, block: B:48:0x0093  */
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static SyncFrameInfo m12027RSAaYb(ParsableBitArray parsableBitArray) {
        int i;
        int i2;
        int i3;
        int iM8217puWeUzyhK = parsableBitArray.m8217puWeUzyhK(16);
        int iM8217puWeUzyhK2 = parsableBitArray.m8217puWeUzyhK(16);
        if (iM8217puWeUzyhK2 == 65535) {
            iM8217puWeUzyhK2 = parsableBitArray.m8217puWeUzyhK(24);
            i = 7;
        } else {
            i = 4;
        }
        int i4 = iM8217puWeUzyhK2 + i;
        if (iM8217puWeUzyhK == 44097) {
            i4 += 2;
        }
        int i5 = i4;
        int iM8217puWeUzyhK3 = parsableBitArray.m8217puWeUzyhK(2);
        if (iM8217puWeUzyhK3 == 3) {
            iM8217puWeUzyhK3 += m12030jtfZsNJMlC(parsableBitArray, 2);
        }
        int i6 = iM8217puWeUzyhK3;
        int iM8217puWeUzyhK4 = parsableBitArray.m8217puWeUzyhK(10);
        if (parsableBitArray.m8222qkFVOXoBRSAaY() && parsableBitArray.m8217puWeUzyhK(3) > 0) {
            parsableBitArray.m8223OXoBRSAaYbL(2);
        }
        int i7 = 48000;
        if (!parsableBitArray.m8222qkFVOXoBRSAaY()) {
            i7 = 44100;
        }
        int iM8217puWeUzyhK5 = parsableBitArray.m8217puWeUzyhK(4);
        if (i7 != 44100 || iM8217puWeUzyhK5 != 13) {
            if (i7 == 48000) {
                int[] iArr = f11712zyhKqkFVOX;
                if (iM8217puWeUzyhK5 < iArr.length) {
                    int i8 = iArr[iM8217puWeUzyhK5];
                    int i9 = iM8217puWeUzyhK4 % 5;
                    if (i9 == 1) {
                        if (iM8217puWeUzyhK5 != 3 || iM8217puWeUzyhK5 == 8) {
                            i2 = i8 + 1;
                        } else {
                            i3 = i8;
                        }
                    } else if (i9 != 2) {
                        if (i9 == 3) {
                            if (iM8217puWeUzyhK5 != 3) {
                            }
                            i2 = i8 + 1;
                        } else if (i9 == 4 && (iM8217puWeUzyhK5 == 3 || iM8217puWeUzyhK5 == 8 || iM8217puWeUzyhK5 == 11)) {
                            i2 = i8 + 1;
                        } else {
                            i3 = i8;
                        }
                    } else if (iM8217puWeUzyhK5 == 8 || iM8217puWeUzyhK5 == 11) {
                        i2 = i8 + 1;
                    } else {
                        i3 = i8;
                    }
                } else {
                    i2 = 0;
                }
            } else {
                i2 = 0;
            }
            return new SyncFrameInfo(i6, 2, i7, i5, i3);
        }
        i2 = f11712zyhKqkFVOX[iM8217puWeUzyhK5];
        i3 = i2;
        return new SyncFrameInfo(i6, 2, i7, i5, i3);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static int m12028ixm(ByteBuffer byteBuffer) {
        byte[] bArr = new byte[16];
        int iPosition = byteBuffer.position();
        byteBuffer.get(bArr);
        byteBuffer.position(iPosition);
        return m12027RSAaYb(new ParsableBitArray(bArr)).f11717oBRSAaY;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static void m12029zyhKqkFVOX(int i, ParsableByteArray parsableByteArray) {
        parsableByteArray.m8251sNJMlCixm(7);
        byte[] bArrM8269oBRSAaY = parsableByteArray.m8269oBRSAaY();
        bArrM8269oBRSAaY[0] = -84;
        bArrM8269oBRSAaY[1] = 64;
        bArrM8269oBRSAaY[2] = -1;
        bArrM8269oBRSAaY[3] = -1;
        bArrM8269oBRSAaY[4] = (byte) ((i >> 16) & 255);
        bArrM8269oBRSAaY[5] = (byte) ((i >> 8) & 255);
        bArrM8269oBRSAaY[6] = (byte) (i & 255);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static int m12030jtfZsNJMlC(ParsableBitArray parsableBitArray, int i) {
        int i2 = 0;
        while (true) {
            int iM8217puWeUzyhK = i2 + parsableBitArray.m8217puWeUzyhK(i);
            if (!parsableBitArray.m8222qkFVOXoBRSAaY()) {
                return iM8217puWeUzyhK;
            }
            i2 = (iM8217puWeUzyhK + 1) << i;
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static int m12031oBRSAaY(byte[] bArr, int i) {
        int i2 = 7;
        if (bArr.length < 7) {
            return -1;
        }
        int i3 = ((bArr[2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | (bArr[3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
        if (i3 == 65535) {
            i3 = ((bArr[4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16) | ((bArr[5] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | (bArr[6] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
        } else {
            i2 = 4;
        }
        if (i == 44097) {
            i2 += 2;
        }
        return i3 + i2;
    }
}
