package androidx.media3.extractor;

import androidx.media3.common.DrmInitData;
import androidx.media3.common.Format;
import androidx.media3.common.util.ParsableBitArray;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import com.applovin.shadow.okio.Utf8;
import com.inmobi.media.core.config.models.AdConfig;
import com.vungle.ads.internal.protos.Sdk;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class Ac3Util {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final int[] f11702zyhKqkFVOX = {1, 2, 3, 6};

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final int[] f11699EcrQTnpuWeUzy = {48000, 44100, 32000};

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final int[] f11701ixm = {24000, 22050, 16000};

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final int[] f11700RSAaYb = {2, 1, 2, 3, 3, 4, 4, 5};

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static final int[] f11704oBRSAaY = {32, 40, 48, 56, 64, 80, 96, 112, 128, 160, 192, Sdk.SDKError.Reason.AD_LOAD_FAIL_EMPTY_BID_PAYLOAD_VALUE, 256, Sdk.SDKError.Reason.WEBVIEW_ERROR_VALUE, 384, 448, 512, 576, 640};

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static final int[] f11703jtfZsNJMlC = {69, 87, 104, 121, 139, 174, Sdk.SDKError.Reason.INVALID_BID_PAYLOAD_VALUE, 243, 278, 348, 417, 487, 557, 696, 835, 975, 1114, 1253, 1393};

    public static final class SyncFrameInfo {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final int f11705EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final int f11706RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final int f11707ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final String f11708zyhKqkFVOX;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public final int f11709jtfZsNJMlC;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public final int f11710qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final int f11711oBRSAaY;

        @Target({ElementType.TYPE_USE})
        @Documented
        @Retention(RetentionPolicy.SOURCE)
        public @interface StreamType {
        }

        public SyncFrameInfo(String str, int i, int i2, int i3, int i4, int i5, int i6) {
            this.f11708zyhKqkFVOX = str;
            this.f11705EcrQTnpuWeUzy = i;
            this.f11706RSAaYb = i2;
            this.f11707ixm = i3;
            this.f11711oBRSAaY = i4;
            this.f11709jtfZsNJMlC = i5;
            this.f11710qkFVOXoBRSAaY = i6;
        }
    }

    private Ac3Util() {
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static int m12016EcrQTnpuWeUzy(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit() - 10;
        for (int i = iPosition; i <= iLimit; i++) {
            if ((Util.m8416VOXoBRSAaYb(byteBuffer, i + 4) & (-2)) == -126718022) {
                return i - iPosition;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static Format m12017RSAaYb(ParsableByteArray parsableByteArray, String str, String str2, DrmInitData drmInitData) {
        ParsableBitArray parsableBitArray = new ParsableBitArray();
        parsableBitArray.m8215qkFVOXoB(parsableByteArray);
        int i = f11699EcrQTnpuWeUzy[parsableBitArray.m8217puWeUzyhK(2)];
        parsableBitArray.m8223OXoBRSAaYbL(8);
        int i2 = f11700RSAaYb[parsableBitArray.m8217puWeUzyhK(3)];
        if (parsableBitArray.m8217puWeUzyhK(1) != 0) {
            i2++;
        }
        int i3 = f11704oBRSAaY[parsableBitArray.m8217puWeUzyhK(5)] * 1000;
        parsableBitArray.m8216ixm();
        parsableByteArray.m8246x6428a58a(parsableBitArray.m8209RSAaYb());
        return new Format.Builder().m7440vIEcrQTnpuWeU(str).m7450AaYbLdH("audio/ac3").m7449OXoBRS(i2).m7476oBRSAaYb(i).m7456x6428a58a(drmInitData).m7455SAaYbLdH(str2).m7465YbLdHgw(i3).m7470JMlC(i3).m7454eUzyhK();
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static int m12018fZsNJMl(byte[] bArr) {
        if (bArr[4] == -8 && bArr[5] == 114 && bArr[6] == 111) {
            byte b = bArr[7];
            if ((b & 254) == 186) {
                return 40 << ((bArr[(b & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) == 187 ? '\t' : '\b'] >> 4) & 7);
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static int m12019lCixm(ByteBuffer byteBuffer, int i) {
        return 40 << ((byteBuffer.get((byteBuffer.position() + i) + ((byteBuffer.get((byteBuffer.position() + i) + 7) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) == 187 ? 9 : 8)) >> 4) & 7);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static int m12020ixm(int i, int i2) {
        int i3 = i2 / 2;
        if (i < 0) {
            return -1;
        }
        int[] iArr = f11699EcrQTnpuWeUzy;
        if (i >= iArr.length || i2 < 0) {
            return -1;
        }
        int[] iArr2 = f11703jtfZsNJMlC;
        if (i3 >= iArr2.length) {
            return -1;
        }
        int i4 = iArr[i];
        if (i4 == 44100) {
            return (iArr2[i3] + (i2 % 2)) * 2;
        }
        int i5 = f11704oBRSAaY[i3];
        return i4 == 32000 ? i5 * 6 : i5 * 4;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0062  */
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static Format m12021puWeUzyhK(ParsableByteArray parsableByteArray, String str, String str2, DrmInitData drmInitData) {
        String str3;
        ParsableBitArray parsableBitArray = new ParsableBitArray();
        parsableBitArray.m8215qkFVOXoB(parsableByteArray);
        int iM8217puWeUzyhK = parsableBitArray.m8217puWeUzyhK(13) * 1000;
        parsableBitArray.m8223OXoBRSAaYbL(3);
        int i = f11699EcrQTnpuWeUzy[parsableBitArray.m8217puWeUzyhK(2)];
        parsableBitArray.m8223OXoBRSAaYbL(10);
        int i2 = f11700RSAaYb[parsableBitArray.m8217puWeUzyhK(3)];
        if (parsableBitArray.m8217puWeUzyhK(1) != 0) {
            i2++;
        }
        parsableBitArray.m8223OXoBRSAaYbL(3);
        int iM8217puWeUzyhK2 = parsableBitArray.m8217puWeUzyhK(4);
        parsableBitArray.m8223OXoBRSAaYbL(1);
        if (iM8217puWeUzyhK2 > 0) {
            parsableBitArray.m8223OXoBRSAaYbL(6);
            if (parsableBitArray.m8217puWeUzyhK(1) != 0) {
                i2 += 2;
            }
            parsableBitArray.m8223OXoBRSAaYbL(1);
        }
        if (parsableBitArray.m8207EcrQTnpuWeUzy() > 7) {
            parsableBitArray.m8223OXoBRSAaYbL(7);
            if (parsableBitArray.m8217puWeUzyhK(1) != 0) {
                str3 = "audio/eac3-joc";
            } else {
                str3 = "audio/eac3";
            }
        } else {
            str3 = "audio/eac3";
        }
        parsableBitArray.m8216ixm();
        parsableByteArray.m8246x6428a58a(parsableBitArray.m8209RSAaYb());
        return new Format.Builder().m7440vIEcrQTnpuWeU(str).m7450AaYbLdH(str3).m7449OXoBRS(i2).m7476oBRSAaYb(i).m7456x6428a58a(drmInitData).m7455SAaYbLdH(str2).m7470JMlC(iM8217puWeUzyhK).m7454eUzyhK();
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static int m12022zyhKqkFVOX(int i, int i2, int i3) {
        return (i * i2) / (i3 * 32);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static SyncFrameInfo m12023jtfZsNJMlC(ParsableBitArray parsableBitArray) {
        int iM12020ixm;
        int i;
        int i2;
        int i3;
        String str;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int iM8225oBRSAaY = parsableBitArray.m8225oBRSAaY();
        parsableBitArray.m8223OXoBRSAaYbL(40);
        boolean z = parsableBitArray.m8217puWeUzyhK(5) > 10;
        parsableBitArray.m8211EcrQTnpuWeU(iM8225oBRSAaY);
        int i10 = -1;
        if (z) {
            parsableBitArray.m8223OXoBRSAaYbL(16);
            int iM8217puWeUzyhK = parsableBitArray.m8217puWeUzyhK(2);
            if (iM8217puWeUzyhK == 0) {
                i10 = 0;
            } else if (iM8217puWeUzyhK == 1) {
                i10 = 1;
            } else if (iM8217puWeUzyhK == 2) {
                i10 = 2;
            }
            parsableBitArray.m8223OXoBRSAaYbL(3);
            iM12020ixm = (parsableBitArray.m8217puWeUzyhK(11) + 1) * 2;
            int iM8217puWeUzyhK2 = parsableBitArray.m8217puWeUzyhK(2);
            if (iM8217puWeUzyhK2 == 3) {
                i = f11701ixm[parsableBitArray.m8217puWeUzyhK(2)];
                i5 = 3;
                i6 = 6;
            } else {
                int iM8217puWeUzyhK3 = parsableBitArray.m8217puWeUzyhK(2);
                int i11 = f11702zyhKqkFVOX[iM8217puWeUzyhK3];
                i5 = iM8217puWeUzyhK3;
                i = f11699EcrQTnpuWeUzy[iM8217puWeUzyhK2];
                i6 = i11;
            }
            i3 = i6 * 256;
            int iM12022zyhKqkFVOX = m12022zyhKqkFVOX(iM12020ixm, i, i6);
            int iM8217puWeUzyhK4 = parsableBitArray.m8217puWeUzyhK(3);
            boolean zM8222qkFVOXoBRSAaY = parsableBitArray.m8222qkFVOXoBRSAaY();
            i2 = f11700RSAaYb[iM8217puWeUzyhK4] + (zM8222qkFVOXoBRSAaY ? 1 : 0);
            parsableBitArray.m8223OXoBRSAaYbL(10);
            if (parsableBitArray.m8222qkFVOXoBRSAaY()) {
                parsableBitArray.m8223OXoBRSAaYbL(8);
            }
            if (iM8217puWeUzyhK4 == 0) {
                parsableBitArray.m8223OXoBRSAaYbL(5);
                if (parsableBitArray.m8222qkFVOXoBRSAaY()) {
                    parsableBitArray.m8223OXoBRSAaYbL(8);
                }
            }
            if (i10 == 1 && parsableBitArray.m8222qkFVOXoBRSAaY()) {
                parsableBitArray.m8223OXoBRSAaYbL(16);
            }
            if (parsableBitArray.m8222qkFVOXoBRSAaY()) {
                if (iM8217puWeUzyhK4 > 2) {
                    parsableBitArray.m8223OXoBRSAaYbL(2);
                }
                if ((iM8217puWeUzyhK4 & 1) == 0 || iM8217puWeUzyhK4 <= 2) {
                    i8 = 6;
                } else {
                    i8 = 6;
                    parsableBitArray.m8223OXoBRSAaYbL(6);
                }
                if ((iM8217puWeUzyhK4 & 4) != 0) {
                    parsableBitArray.m8223OXoBRSAaYbL(i8);
                }
                if (zM8222qkFVOXoBRSAaY && parsableBitArray.m8222qkFVOXoBRSAaY()) {
                    parsableBitArray.m8223OXoBRSAaYbL(5);
                }
                if (i10 == 0) {
                    if (parsableBitArray.m8222qkFVOXoBRSAaY()) {
                        i9 = 6;
                        parsableBitArray.m8223OXoBRSAaYbL(6);
                    } else {
                        i9 = 6;
                    }
                    if (iM8217puWeUzyhK4 == 0 && parsableBitArray.m8222qkFVOXoBRSAaY()) {
                        parsableBitArray.m8223OXoBRSAaYbL(i9);
                    }
                    if (parsableBitArray.m8222qkFVOXoBRSAaY()) {
                        parsableBitArray.m8223OXoBRSAaYbL(i9);
                    }
                    int iM8217puWeUzyhK5 = parsableBitArray.m8217puWeUzyhK(2);
                    if (iM8217puWeUzyhK5 == 1) {
                        parsableBitArray.m8223OXoBRSAaYbL(5);
                    } else if (iM8217puWeUzyhK5 == 2) {
                        parsableBitArray.m8223OXoBRSAaYbL(12);
                    } else if (iM8217puWeUzyhK5 == 3) {
                        int iM8217puWeUzyhK6 = parsableBitArray.m8217puWeUzyhK(5);
                        if (parsableBitArray.m8222qkFVOXoBRSAaY()) {
                            parsableBitArray.m8223OXoBRSAaYbL(5);
                            if (parsableBitArray.m8222qkFVOXoBRSAaY()) {
                                parsableBitArray.m8223OXoBRSAaYbL(4);
                            }
                            if (parsableBitArray.m8222qkFVOXoBRSAaY()) {
                                parsableBitArray.m8223OXoBRSAaYbL(4);
                            }
                            if (parsableBitArray.m8222qkFVOXoBRSAaY()) {
                                parsableBitArray.m8223OXoBRSAaYbL(4);
                            }
                            if (parsableBitArray.m8222qkFVOXoBRSAaY()) {
                                parsableBitArray.m8223OXoBRSAaYbL(4);
                            }
                            if (parsableBitArray.m8222qkFVOXoBRSAaY()) {
                                parsableBitArray.m8223OXoBRSAaYbL(4);
                            }
                            if (parsableBitArray.m8222qkFVOXoBRSAaY()) {
                                parsableBitArray.m8223OXoBRSAaYbL(4);
                            }
                            if (parsableBitArray.m8222qkFVOXoBRSAaY()) {
                                parsableBitArray.m8223OXoBRSAaYbL(4);
                            }
                            if (parsableBitArray.m8222qkFVOXoBRSAaY()) {
                                if (parsableBitArray.m8222qkFVOXoBRSAaY()) {
                                    parsableBitArray.m8223OXoBRSAaYbL(4);
                                }
                                if (parsableBitArray.m8222qkFVOXoBRSAaY()) {
                                    parsableBitArray.m8223OXoBRSAaYbL(4);
                                }
                            }
                        }
                        if (parsableBitArray.m8222qkFVOXoBRSAaY()) {
                            parsableBitArray.m8223OXoBRSAaYbL(5);
                            if (parsableBitArray.m8222qkFVOXoBRSAaY()) {
                                parsableBitArray.m8223OXoBRSAaYbL(7);
                                if (parsableBitArray.m8222qkFVOXoBRSAaY()) {
                                    parsableBitArray.m8223OXoBRSAaYbL(8);
                                }
                            }
                        }
                        parsableBitArray.m8223OXoBRSAaYbL((iM8217puWeUzyhK6 + 2) * 8);
                        parsableBitArray.m8216ixm();
                    }
                    if (iM8217puWeUzyhK4 < 2) {
                        if (parsableBitArray.m8222qkFVOXoBRSAaY()) {
                            parsableBitArray.m8223OXoBRSAaYbL(14);
                        }
                        if (iM8217puWeUzyhK4 == 0 && parsableBitArray.m8222qkFVOXoBRSAaY()) {
                            parsableBitArray.m8223OXoBRSAaYbL(14);
                        }
                    }
                    if (parsableBitArray.m8222qkFVOXoBRSAaY()) {
                        if (i5 == 0) {
                            parsableBitArray.m8223OXoBRSAaYbL(5);
                        } else {
                            for (int i12 = 0; i12 < i6; i12++) {
                                if (parsableBitArray.m8222qkFVOXoBRSAaY()) {
                                    parsableBitArray.m8223OXoBRSAaYbL(5);
                                }
                            }
                        }
                    }
                }
            }
            if (parsableBitArray.m8222qkFVOXoBRSAaY()) {
                parsableBitArray.m8223OXoBRSAaYbL(5);
                if (iM8217puWeUzyhK4 == 2) {
                    parsableBitArray.m8223OXoBRSAaYbL(4);
                }
                if (iM8217puWeUzyhK4 >= 6) {
                    parsableBitArray.m8223OXoBRSAaYbL(2);
                }
                if (parsableBitArray.m8222qkFVOXoBRSAaY()) {
                    parsableBitArray.m8223OXoBRSAaYbL(8);
                }
                if (iM8217puWeUzyhK4 == 0 && parsableBitArray.m8222qkFVOXoBRSAaY()) {
                    parsableBitArray.m8223OXoBRSAaYbL(8);
                }
                if (iM8217puWeUzyhK2 < 3) {
                    parsableBitArray.m8224zyhKqkFVOX();
                }
            }
            if (i10 == 0 && i5 != 3) {
                parsableBitArray.m8224zyhKqkFVOX();
            }
            if (i10 == 2 && (i5 == 3 || parsableBitArray.m8222qkFVOXoBRSAaY())) {
                i7 = 6;
                parsableBitArray.m8223OXoBRSAaYbL(6);
            } else {
                i7 = 6;
            }
            str = (parsableBitArray.m8222qkFVOXoBRSAaY() && parsableBitArray.m8217puWeUzyhK(i7) == 1 && parsableBitArray.m8217puWeUzyhK(8) == 1) ? "audio/eac3-joc" : "audio/eac3";
            i4 = iM12022zyhKqkFVOX;
        } else {
            parsableBitArray.m8223OXoBRSAaYbL(32);
            int iM8217puWeUzyhK7 = parsableBitArray.m8217puWeUzyhK(2);
            String str2 = iM8217puWeUzyhK7 == 3 ? null : "audio/ac3";
            int iM8217puWeUzyhK8 = parsableBitArray.m8217puWeUzyhK(6);
            int i13 = f11704oBRSAaY[iM8217puWeUzyhK8 / 2] * 1000;
            iM12020ixm = m12020ixm(iM8217puWeUzyhK7, iM8217puWeUzyhK8);
            parsableBitArray.m8223OXoBRSAaYbL(8);
            int iM8217puWeUzyhK9 = parsableBitArray.m8217puWeUzyhK(3);
            if ((iM8217puWeUzyhK9 & 1) != 0 && iM8217puWeUzyhK9 != 1) {
                parsableBitArray.m8223OXoBRSAaYbL(2);
            }
            if ((iM8217puWeUzyhK9 & 4) != 0) {
                parsableBitArray.m8223OXoBRSAaYbL(2);
            }
            if (iM8217puWeUzyhK9 == 2) {
                parsableBitArray.m8223OXoBRSAaYbL(2);
            }
            int[] iArr = f11699EcrQTnpuWeUzy;
            i = iM8217puWeUzyhK7 < iArr.length ? iArr[iM8217puWeUzyhK7] : -1;
            i2 = f11700RSAaYb[iM8217puWeUzyhK9] + (parsableBitArray.m8222qkFVOXoBRSAaY() ? 1 : 0);
            i3 = 1536;
            str = str2;
            i4 = i13;
        }
        return new SyncFrameInfo(str, i10, i2, i, iM12020ixm, i3, i4);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static int m12024qkFVOXoBRSAaY(byte[] bArr) {
        if (bArr.length < 6) {
            return -1;
        }
        if (((bArr[5] & 248) >> 3) > 10) {
            return (((bArr[3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((bArr[2] & 7) << 8)) + 1) * 2;
        }
        byte b = bArr[4];
        return m12020ixm((b & 192) >> 6, b & Utf8.REPLACEMENT_BYTE);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static int m12025oBRSAaY(ByteBuffer byteBuffer) {
        if (((byteBuffer.get(byteBuffer.position() + 5) & 248) >> 3) > 10) {
            return f11702zyhKqkFVOX[((byteBuffer.get(byteBuffer.position() + 4) & 192) >> 6) != 3 ? (byteBuffer.get(byteBuffer.position() + 4) & 48) >> 4 : 3] * 256;
        }
        return 1536;
    }
}
