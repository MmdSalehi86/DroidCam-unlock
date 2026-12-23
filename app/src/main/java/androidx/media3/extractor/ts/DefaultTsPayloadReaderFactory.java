package androidx.media3.extractor.ts;

import android.util.SparseArray;
import androidx.media3.common.Format;
import androidx.media3.common.util.CodecSpecificDataUtil;
import androidx.media3.common.util.ParsableByteArray;
import com.applovin.shadow.okio.internal.Buffer;
import com.dev47apps.obsdroidcam.TnpuWeUzyhK;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class DefaultTsPayloadReaderFactory implements TsPayloadReader.Factory {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final List f13101EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final int f13102zyhKqkFVOX;

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface Flags {
    }

    public DefaultTsPayloadReaderFactory() {
        this(0);
    }

    @Override // androidx.media3.extractor.ts.TsPayloadReader.Factory
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public SparseArray mo13163EcrQTnpuWeUzy() {
        return new SparseArray();
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final UserDataReader m13164RSAaYb(TsPayloadReader.EsInfo esInfo) {
        return new UserDataReader(m13168oBRSAaY(esInfo));
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final SeiReader m13165ixm(TsPayloadReader.EsInfo esInfo) {
        return new SeiReader(m13168oBRSAaY(esInfo));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:38:0x0057  */
    @Override // androidx.media3.extractor.ts.TsPayloadReader.Factory
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public TsPayloadReader mo13166zyhKqkFVOX(int i, TsPayloadReader.EsInfo esInfo) {
        if (i != 2) {
            if (i == 3 || i == 4) {
                return new PesReader(new MpegAudioReader(esInfo.f13422EcrQTnpuWeUzy, esInfo.m13328zyhKqkFVOX()));
            }
            if (i == 21) {
                return new PesReader(new Id3Reader());
            }
            if (i == 27) {
                if (m13167jtfZsNJMlC(4)) {
                    return null;
                }
                return new PesReader(new H264Reader(m13165ixm(esInfo), m13167jtfZsNJMlC(1), m13167jtfZsNJMlC(8)));
            }
            if (i == 36) {
                return new PesReader(new H265Reader(m13165ixm(esInfo)));
            }
            if (i == 45) {
                return new PesReader(new MpeghReader());
            }
            if (i == 89) {
                return new PesReader(new DvbSubtitleReader(esInfo.f13423RSAaYb));
            }
            if (i == 172) {
                return new PesReader(new Ac4Reader(esInfo.f13422EcrQTnpuWeUzy, esInfo.m13328zyhKqkFVOX()));
            }
            if (i == 257) {
                return new SectionReader(new PassthroughSectionPayloadReader("application/vnd.dvb.ait"));
            }
            if (i != 138) {
                if (i == 139) {
                    return new PesReader(new DtsReader(esInfo.f13422EcrQTnpuWeUzy, esInfo.m13328zyhKqkFVOX(), 5408));
                }
                switch (i) {
                    case 15:
                        if (m13167jtfZsNJMlC(2)) {
                            return null;
                        }
                        return new PesReader(new AdtsReader(false, esInfo.f13422EcrQTnpuWeUzy, esInfo.m13328zyhKqkFVOX()));
                    case 16:
                        return new PesReader(new H263Reader(m13164RSAaYb(esInfo)));
                    case 17:
                        if (m13167jtfZsNJMlC(2)) {
                            return null;
                        }
                        return new PesReader(new LatmReader(esInfo.f13422EcrQTnpuWeUzy, esInfo.m13328zyhKqkFVOX()));
                    default:
                        switch (i) {
                            case 128:
                                break;
                            case EMPTY_TPAT_ERROR_VALUE:
                                return new PesReader(new Ac3Reader(esInfo.f13422EcrQTnpuWeUzy, esInfo.m13328zyhKqkFVOX()));
                            case MRAID_DOWNLOAD_JS_ERROR_VALUE:
                                if (!m13167jtfZsNJMlC(64)) {
                                    return null;
                                }
                                break;
                            default:
                                switch (i) {
                                    case STORE_REGION_CODE_ERROR_VALUE:
                                        if (m13167jtfZsNJMlC(16)) {
                                            return null;
                                        }
                                        return new SectionReader(new PassthroughSectionPayloadReader("application/x-scte35"));
                                    case INVALID_CONFIG_RESPONSE_VALUE:
                                        return new PesReader(new Ac3Reader(esInfo.f13422EcrQTnpuWeUzy, esInfo.m13328zyhKqkFVOX()));
                                    case PRIVACY_URL_ERROR_VALUE:
                                        break;
                                    default:
                                        return null;
                                }
                                break;
                        }
                        break;
                }
            }
            return new PesReader(new DtsReader(esInfo.f13422EcrQTnpuWeUzy, esInfo.m13328zyhKqkFVOX(), Buffer.SEGMENTING_THRESHOLD));
        }
        return new PesReader(new H262Reader(m13164RSAaYb(esInfo)));
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final boolean m13167jtfZsNJMlC(int i) {
        return (i & this.f13102zyhKqkFVOX) != 0;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final List m13168oBRSAaY(TsPayloadReader.EsInfo esInfo) {
        String str;
        int i;
        if (m13167jtfZsNJMlC(32)) {
            return this.f13101EcrQTnpuWeUzy;
        }
        ParsableByteArray parsableByteArray = new ParsableByteArray(esInfo.f13426oBRSAaY);
        List arrayList = this.f13101EcrQTnpuWeUzy;
        while (parsableByteArray.m8258zyhKqkFVOX() > 0) {
            int iM8236EcrQTnpuWeU = parsableByteArray.m8236EcrQTnpuWeU();
            int iM8264jtfZsNJMlC = parsableByteArray.m8264jtfZsNJMlC() + parsableByteArray.m8236EcrQTnpuWeU();
            if (iM8236EcrQTnpuWeU == 134) {
                arrayList = new ArrayList();
                int iM8236EcrQTnpuWeU2 = parsableByteArray.m8236EcrQTnpuWeU() & 31;
                for (int i2 = 0; i2 < iM8236EcrQTnpuWeU2; i2++) {
                    String strM8240zyhKqkFVO = parsableByteArray.m8240zyhKqkFVO(3);
                    int iM8236EcrQTnpuWeU3 = parsableByteArray.m8236EcrQTnpuWeU();
                    boolean z = (iM8236EcrQTnpuWeU3 & 128) != 0;
                    if (z) {
                        i = iM8236EcrQTnpuWeU3 & 63;
                        str = "application/cea-708";
                    } else {
                        str = "application/cea-608";
                        i = 1;
                    }
                    byte bM8236EcrQTnpuWeU = (byte) parsableByteArray.m8236EcrQTnpuWeU();
                    parsableByteArray.m8261ixm(1);
                    arrayList.add(new Format.Builder().m7450AaYbLdH(str).m7455SAaYbLdH(strM8240zyhKqkFVO).m7457OXoBRSAa(i).m7445(z ? CodecSpecificDataUtil.m8080EcrQTnpuWeUzy((bM8236EcrQTnpuWeU & 64) != 0) : null).m7454eUzyhK());
                }
            }
            parsableByteArray.m8246x6428a58a(iM8264jtfZsNJMlC);
        }
        return arrayList;
    }

    public DefaultTsPayloadReaderFactory(int i) {
        this(i, TnpuWeUzyhK.m22168AaYbLdHgwGPDjtfZ());
    }

    public DefaultTsPayloadReaderFactory(int i, List list) {
        this.f13102zyhKqkFVOX = i;
        this.f13101EcrQTnpuWeUzy = list;
    }
}
