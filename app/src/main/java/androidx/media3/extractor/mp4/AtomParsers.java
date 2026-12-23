package androidx.media3.extractor.mp4;

import android.util.Pair;
import androidx.media3.common.ColorInfo;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.Format;
import androidx.media3.common.Metadata;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.CodecSpecificDataUtil;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableBitArray;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.container.MdtaMetadataEntry;
import androidx.media3.container.Mp4LocationData;
import androidx.media3.container.Mp4TimestampData;
import androidx.media3.extractor.AacUtil;
import androidx.media3.extractor.Ac3Util;
import androidx.media3.extractor.Ac4Util;
import androidx.media3.extractor.AvcConfig;
import androidx.media3.extractor.DolbyVisionConfig;
import androidx.media3.extractor.ExtractorUtil;
import androidx.media3.extractor.GaplessInfoHolder;
import androidx.media3.extractor.HevcConfig;
import androidx.media3.extractor.OpusUtil;
import androidx.media3.extractor.VorbisUtil;
import com.dev47apps.obsdroidcam.InterfaceC1631oBRSAaYbLdHgw;
import com.dev47apps.obsdroidcam.Q;
import com.dev47apps.obsdroidcam.TnpuWeUzyhK;
import com.google.android.gms.ads.interstitial.Yoo.NucPvexsjct;
import com.google.firebase.concurrent.kpcL.wOsbJFEvz;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class AtomParsers {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final byte[] f12383zyhKqkFVOX = Util.m8377xm("OpusHead");

    public static final class ChunkIterator {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public int f12384EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public long f12385RSAaYb;

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public int f12386lCixm;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public int f12387ixm;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public int f12388puWeUzyhK;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final int f12389zyhKqkFVOX;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public final ParsableByteArray f12390jtfZsNJMlC;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public final ParsableByteArray f12391qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final boolean f12392oBRSAaY;

        public ChunkIterator(ParsableByteArray parsableByteArray, ParsableByteArray parsableByteArray2, boolean z) throws ParserException {
            this.f12391qkFVOXoBRSAaY = parsableByteArray;
            this.f12390jtfZsNJMlC = parsableByteArray2;
            this.f12392oBRSAaY = z;
            parsableByteArray2.m8246x6428a58a(12);
            this.f12389zyhKqkFVOX = parsableByteArray2.m8247OXoBRSAa();
            parsableByteArray.m8246x6428a58a(12);
            this.f12386lCixm = parsableByteArray.m8247OXoBRSAa();
            ExtractorUtil.m12130zyhKqkFVOX(parsableByteArray.m8268zyhKqkFVOX() == 1, "first_chunk must be 1");
            this.f12384EcrQTnpuWeUzy = -1;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public boolean m12583zyhKqkFVOX() {
            int i = this.f12384EcrQTnpuWeUzy + 1;
            this.f12384EcrQTnpuWeUzy = i;
            if (i == this.f12389zyhKqkFVOX) {
                return false;
            }
            this.f12385RSAaYb = this.f12392oBRSAaY ? this.f12390jtfZsNJMlC.m8256YbLdHgw() : this.f12390jtfZsNJMlC.m8239XoBRSAaYbLdHgw();
            if (this.f12384EcrQTnpuWeUzy == this.f12388puWeUzyhK) {
                this.f12387ixm = this.f12391qkFVOXoBRSAaY.m8247OXoBRSAa();
                this.f12391qkFVOXoBRSAaY.m8261ixm(4);
                int i2 = this.f12386lCixm - 1;
                this.f12386lCixm = i2;
                this.f12388puWeUzyhK = i2 > 0 ? this.f12391qkFVOXoBRSAaY.m8247OXoBRSAa() - 1 : -1;
            }
            return true;
        }
    }

    public static final class EsdsData {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final byte[] f12393EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final long f12394RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final long f12395ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final String f12396zyhKqkFVOX;

        public EsdsData(String str, byte[] bArr, long j, long j2) {
            this.f12396zyhKqkFVOX = str;
            this.f12393EcrQTnpuWeUzy = bArr;
            this.f12395ixm = j;
            this.f12394RSAaYb = j2;
        }
    }

    public interface SampleSizeBox {
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        int mo12588EcrQTnpuWeUzy();

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        int mo12589ixm();

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        int mo12590zyhKqkFVOX();
    }

    public static final class StsdData {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public Format f12397EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public int f12398RSAaYb = 0;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public int f12399ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final TrackEncryptionBox[] f12400zyhKqkFVOX;

        public StsdData(int i) {
            this.f12400zyhKqkFVOX = new TrackEncryptionBox[i];
        }
    }

    public static final class StszSampleSizeBox implements SampleSizeBox {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final int f12401EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final ParsableByteArray f12402ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final int f12403zyhKqkFVOX;

        public StszSampleSizeBox(Atom.LeafAtom leafAtom, Format format) {
            ParsableByteArray parsableByteArray = leafAtom.f12382EcrQTnpuWeUzy;
            this.f12402ixm = parsableByteArray;
            parsableByteArray.m8246x6428a58a(12);
            int iM8247OXoBRSAa = parsableByteArray.m8247OXoBRSAa();
            if ("audio/raw".equals(format.f7273zyhKq)) {
                int iM8334Cixm = Util.m8334Cixm(format.f7281jtfZsNJMlC, format.f7254RSAaY);
                if (iM8247OXoBRSAa == 0 || iM8247OXoBRSAa % iM8334Cixm != 0) {
                    Log.m8166puWeUzyhK("AtomParsers", "Audio sample size mismatch. stsd sample size: " + iM8334Cixm + ", stsz sample size: " + iM8247OXoBRSAa);
                    iM8247OXoBRSAa = iM8334Cixm;
                }
            }
            this.f12403zyhKqkFVOX = iM8247OXoBRSAa == 0 ? -1 : iM8247OXoBRSAa;
            this.f12401EcrQTnpuWeUzy = parsableByteArray.m8247OXoBRSAa();
        }

        @Override // androidx.media3.extractor.mp4.AtomParsers.SampleSizeBox
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public int mo12588EcrQTnpuWeUzy() {
            return this.f12401EcrQTnpuWeUzy;
        }

        @Override // androidx.media3.extractor.mp4.AtomParsers.SampleSizeBox
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        public int mo12589ixm() {
            int i = this.f12403zyhKqkFVOX;
            return i == -1 ? this.f12402ixm.m8247OXoBRSAa() : i;
        }

        @Override // androidx.media3.extractor.mp4.AtomParsers.SampleSizeBox
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public int mo12590zyhKqkFVOX() {
            return this.f12403zyhKqkFVOX;
        }
    }

    public static final class Stz2SampleSizeBox implements SampleSizeBox {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final int f12404EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public int f12405RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final int f12406ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final ParsableByteArray f12407zyhKqkFVOX;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public int f12408oBRSAaY;

        public Stz2SampleSizeBox(Atom.LeafAtom leafAtom) {
            ParsableByteArray parsableByteArray = leafAtom.f12382EcrQTnpuWeUzy;
            this.f12407zyhKqkFVOX = parsableByteArray;
            parsableByteArray.m8246x6428a58a(12);
            this.f12406ixm = parsableByteArray.m8247OXoBRSAa() & 255;
            this.f12404EcrQTnpuWeUzy = parsableByteArray.m8247OXoBRSAa();
        }

        @Override // androidx.media3.extractor.mp4.AtomParsers.SampleSizeBox
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public int mo12588EcrQTnpuWeUzy() {
            return this.f12404EcrQTnpuWeUzy;
        }

        @Override // androidx.media3.extractor.mp4.AtomParsers.SampleSizeBox
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        public int mo12589ixm() {
            int i = this.f12406ixm;
            if (i == 8) {
                return this.f12407zyhKqkFVOX.m8236EcrQTnpuWeU();
            }
            if (i == 16) {
                return this.f12407zyhKqkFVOX.m8233OXoBRS();
            }
            int i2 = this.f12405RSAaYb;
            this.f12405RSAaYb = i2 + 1;
            if (i2 % 2 != 0) {
                return this.f12408oBRSAaY & 15;
            }
            int iM8236EcrQTnpuWeU = this.f12407zyhKqkFVOX.m8236EcrQTnpuWeU();
            this.f12408oBRSAaY = iM8236EcrQTnpuWeU;
            return (iM8236EcrQTnpuWeU & 240) >> 4;
        }

        @Override // androidx.media3.extractor.mp4.AtomParsers.SampleSizeBox
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public int mo12590zyhKqkFVOX() {
            return -1;
        }
    }

    public static final class TkhdData {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final long f12409EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final int f12410ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final int f12411zyhKqkFVOX;

        public TkhdData(int i, long j, int i2) {
            this.f12411zyhKqkFVOX = i;
            this.f12409EcrQTnpuWeUzy = j;
            this.f12410ixm = i2;
        }
    }

    private AtomParsers() {
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static boolean m12551EcrQTnpuWeUzy(long[] jArr, long j, long j2, long j3) {
        int length = jArr.length - 1;
        return jArr[0] <= j2 && j2 < jArr[Util.m8332EcrQTnpuWeU(4, 0, length)] && jArr[Util.m8332EcrQTnpuWeU(jArr.length - 4, 0, length)] < j3 && j3 <= j;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static int m12552DjtfZs(ParsableByteArray parsableByteArray) {
        int iM8236EcrQTnpuWeU = parsableByteArray.m8236EcrQTnpuWeU();
        int i = iM8236EcrQTnpuWeU & 127;
        while ((iM8236EcrQTnpuWeU & 128) == 128) {
            iM8236EcrQTnpuWeU = parsableByteArray.m8236EcrQTnpuWeU();
            i = (i << 7) | (iM8236EcrQTnpuWeU & 127);
        }
        return i;
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public static Metadata m12553lCixm(ParsableByteArray parsableByteArray) {
        short sM8272jtfZsNJMlC = parsableByteArray.m8272jtfZsNJMlC();
        parsableByteArray.m8261ixm(2);
        String strM8240zyhKqkFVO = parsableByteArray.m8240zyhKqkFVO(sM8272jtfZsNJMlC);
        int iMax = Math.max(strM8240zyhKqkFVO.lastIndexOf(43), strM8240zyhKqkFVO.lastIndexOf(45));
        try {
            return new Metadata(new Mp4LocationData(Float.parseFloat(strM8240zyhKqkFVO.substring(0, iMax)), Float.parseFloat(strM8240zyhKqkFVO.substring(iMax, strM8240zyhKqkFVO.length() - 1))));
        } catch (IndexOutOfBoundsException | NumberFormatException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static int m12554RSAaYb(ParsableByteArray parsableByteArray, int i, int i2, int i3) throws ParserException {
        int iM8264jtfZsNJMlC = parsableByteArray.m8264jtfZsNJMlC();
        ExtractorUtil.m12130zyhKqkFVOX(iM8264jtfZsNJMlC >= i2, null);
        while (iM8264jtfZsNJMlC - i2 < i3) {
            parsableByteArray.m8246x6428a58a(iM8264jtfZsNJMlC);
            int iM8268zyhKqkFVOX = parsableByteArray.m8268zyhKqkFVOX();
            ExtractorUtil.m12130zyhKqkFVOX(iM8268zyhKqkFVOX > 0, "childAtomSize must be positive");
            if (parsableByteArray.m8268zyhKqkFVOX() == i) {
                return iM8264jtfZsNJMlC;
            }
            iM8264jtfZsNJMlC += iM8268zyhKqkFVOX;
        }
        return -1;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static Pair m12555fZsNJMl(Atom.ContainerAtom containerAtom) {
        Atom.LeafAtom leafAtomM12549qkFVOXoBRSAaY = containerAtom.m12549qkFVOXoBRSAaY(1701606260);
        if (leafAtomM12549qkFVOXoBRSAaY == null) {
            return null;
        }
        ParsableByteArray parsableByteArray = leafAtomM12549qkFVOXoBRSAaY.f12382EcrQTnpuWeUzy;
        parsableByteArray.m8246x6428a58a(8);
        int iM12545ixm = Atom.m12545ixm(parsableByteArray.m8268zyhKqkFVOX());
        int iM8247OXoBRSAa = parsableByteArray.m8247OXoBRSAa();
        long[] jArr = new long[iM8247OXoBRSAa];
        long[] jArr2 = new long[iM8247OXoBRSAa];
        for (int i = 0; i < iM8247OXoBRSAa; i++) {
            jArr[i] = iM12545ixm == 1 ? parsableByteArray.m8256YbLdHgw() : parsableByteArray.m8239XoBRSAaYbLdHgw();
            jArr2[i] = iM12545ixm == 1 ? parsableByteArray.m8237VOXoBRSAa() : parsableByteArray.m8268zyhKqkFVOX();
            if (parsableByteArray.m8272jtfZsNJMlC() != 1) {
                throw new IllegalArgumentException("Unsupported media rate.");
            }
            parsableByteArray.m8261ixm(2);
        }
        return Pair.create(jArr, jArr2);
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public static Metadata m12556EcrQTnpuWeU(Atom.ContainerAtom containerAtom) {
        Atom.LeafAtom leafAtomM12549qkFVOXoBRSAaY = containerAtom.m12549qkFVOXoBRSAaY(1751411826);
        Atom.LeafAtom leafAtomM12549qkFVOXoBRSAaY2 = containerAtom.m12549qkFVOXoBRSAaY(1801812339);
        Atom.LeafAtom leafAtomM12549qkFVOXoBRSAaY3 = containerAtom.m12549qkFVOXoBRSAaY(1768715124);
        if (leafAtomM12549qkFVOXoBRSAaY == null || leafAtomM12549qkFVOXoBRSAaY2 == null || leafAtomM12549qkFVOXoBRSAaY3 == null || m12565qkFVOXoB(leafAtomM12549qkFVOXoBRSAaY.f12382EcrQTnpuWeUzy) != 1835299937) {
            return null;
        }
        ParsableByteArray parsableByteArray = leafAtomM12549qkFVOXoBRSAaY2.f12382EcrQTnpuWeUzy;
        parsableByteArray.m8246x6428a58a(12);
        int iM8268zyhKqkFVOX = parsableByteArray.m8268zyhKqkFVOX();
        String[] strArr = new String[iM8268zyhKqkFVOX];
        for (int i = 0; i < iM8268zyhKqkFVOX; i++) {
            int iM8268zyhKqkFVOX2 = parsableByteArray.m8268zyhKqkFVOX();
            parsableByteArray.m8261ixm(4);
            strArr[i] = parsableByteArray.m8240zyhKqkFVO(iM8268zyhKqkFVOX2 - 8);
        }
        ParsableByteArray parsableByteArray2 = leafAtomM12549qkFVOXoBRSAaY3.f12382EcrQTnpuWeUzy;
        parsableByteArray2.m8246x6428a58a(8);
        ArrayList arrayList = new ArrayList();
        while (parsableByteArray2.m8258zyhKqkFVOX() > 8) {
            int iM8264jtfZsNJMlC = parsableByteArray2.m8264jtfZsNJMlC();
            int iM8268zyhKqkFVOX3 = parsableByteArray2.m8268zyhKqkFVOX();
            int iM8268zyhKqkFVOX4 = parsableByteArray2.m8268zyhKqkFVOX() - 1;
            if (iM8268zyhKqkFVOX4 < 0 || iM8268zyhKqkFVOX4 >= iM8268zyhKqkFVOX) {
                Log.m8166puWeUzyhK("AtomParsers", "Skipped metadata with unknown key index: " + iM8268zyhKqkFVOX4);
            } else {
                MdtaMetadataEntry mdtaMetadataEntryM12653puWeUzyhK = MetadataUtil.m12653puWeUzyhK(parsableByteArray2, iM8264jtfZsNJMlC + iM8268zyhKqkFVOX3, strArr[iM8268zyhKqkFVOX4]);
                if (mdtaMetadataEntryM12653puWeUzyhK != null) {
                    arrayList.add(mdtaMetadataEntryM12653puWeUzyhK);
                }
            }
            parsableByteArray2.m8246x6428a58a(iM8264jtfZsNJMlC + iM8268zyhKqkFVOX3);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new Metadata(arrayList);
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static Pair m12557lCixm(ParsableByteArray parsableByteArray, int i, int i2) throws ParserException {
        int i3 = i + 8;
        int i4 = -1;
        int i5 = 0;
        String strM8240zyhKqkFVO = null;
        Integer numValueOf = null;
        while (i3 - i < i2) {
            parsableByteArray.m8246x6428a58a(i3);
            int iM8268zyhKqkFVOX = parsableByteArray.m8268zyhKqkFVOX();
            int iM8268zyhKqkFVOX2 = parsableByteArray.m8268zyhKqkFVOX();
            if (iM8268zyhKqkFVOX2 == 1718775137) {
                numValueOf = Integer.valueOf(parsableByteArray.m8268zyhKqkFVOX());
            } else if (iM8268zyhKqkFVOX2 == 1935894637) {
                parsableByteArray.m8261ixm(4);
                strM8240zyhKqkFVO = parsableByteArray.m8240zyhKqkFVO(4);
            } else if (iM8268zyhKqkFVOX2 == 1935894633) {
                i4 = i3;
                i5 = iM8268zyhKqkFVOX;
            }
            i3 += iM8268zyhKqkFVOX;
        }
        if (!"cenc".equals(strM8240zyhKqkFVO) && !"cbc1".equals(strM8240zyhKqkFVO) && !"cens".equals(strM8240zyhKqkFVO) && !"cbcs".equals(strM8240zyhKqkFVO)) {
            return null;
        }
        ExtractorUtil.m12130zyhKqkFVOX(numValueOf != null, "frma atom is mandatory");
        ExtractorUtil.m12130zyhKqkFVOX(i4 != -1, "schi atom is mandatory");
        TrackEncryptionBox trackEncryptionBoxM12576xm = m12576xm(parsableByteArray, i4, i5, strM8240zyhKqkFVO);
        ExtractorUtil.m12130zyhKqkFVOX(trackEncryptionBoxM12576xm != null, "tenc atom is mandatory");
        return Pair.create(numValueOf, (TrackEncryptionBox) Util.m8338lCixm(trackEncryptionBoxM12576xm));
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public static Track m12558VOXoBRSAa(Atom.ContainerAtom containerAtom, Atom.LeafAtom leafAtom, long j, DrmInitData drmInitData, boolean z, boolean z2) throws ParserException {
        long[] jArr;
        long[] jArr2;
        Atom.ContainerAtom containerAtomM12548jtfZsNJMlC;
        Pair pairM12555fZsNJMl;
        Atom.ContainerAtom containerAtom2 = (Atom.ContainerAtom) Assertions.m8066oBRSAaY(containerAtom.m12548jtfZsNJMlC(1835297121));
        int iM12580oBRSAaY = m12580oBRSAaY(m12565qkFVOXoB(((Atom.LeafAtom) Assertions.m8066oBRSAaY(containerAtom2.m12549qkFVOXoBRSAaY(1751411826))).f12382EcrQTnpuWeUzy));
        if (iM12580oBRSAaY == -1) {
            return null;
        }
        TkhdData tkhdDataM12568EcrQTnpuWeUz = m12568EcrQTnpuWeUz(((Atom.LeafAtom) Assertions.m8066oBRSAaY(containerAtom.m12549qkFVOXoBRSAaY(1953196132))).f12382EcrQTnpuWeUzy);
        long j2 = j == -9223372036854775807L ? tkhdDataM12568EcrQTnpuWeUz.f12409EcrQTnpuWeUzy : j;
        long j3 = m12578OXoBRSAaYbL(leafAtom.f12382EcrQTnpuWeUzy).f8253VOXoBRSAa;
        long jM8361XoBRSAaYbLdH = j2 != -9223372036854775807L ? Util.m8361XoBRSAaYbLdH(j2, 1000000L, j3) : -9223372036854775807L;
        Atom.ContainerAtom containerAtom3 = (Atom.ContainerAtom) Assertions.m8066oBRSAaY(((Atom.ContainerAtom) Assertions.m8066oBRSAaY(containerAtom2.m12548jtfZsNJMlC(1835626086))).m12548jtfZsNJMlC(1937007212));
        Pair pairM12564RSAaYbLdHgwGP = m12564RSAaYbLdHgwGP(((Atom.LeafAtom) Assertions.m8066oBRSAaY(containerAtom2.m12549qkFVOXoBRSAaY(1835296868))).f12382EcrQTnpuWeUzy);
        Atom.LeafAtom leafAtomM12549qkFVOXoBRSAaY = containerAtom3.m12549qkFVOXoBRSAaY(1937011556);
        if (leafAtomM12549qkFVOXoBRSAaY == null) {
            throw ParserException.m7662zyhKqkFVOX("Malformed sample table (stbl) missing sample description (stsd)", null);
        }
        StsdData stsdDataM12574AaYbLdHgwGPDjtfZ = m12574AaYbLdHgwGPDjtfZ(leafAtomM12549qkFVOXoBRSAaY.f12382EcrQTnpuWeUzy, tkhdDataM12568EcrQTnpuWeUz.f12411zyhKqkFVOX, tkhdDataM12568EcrQTnpuWeUz.f12410ixm, (String) pairM12564RSAaYbLdHgwGP.second, drmInitData, z2);
        if (z || (containerAtomM12548jtfZsNJMlC = containerAtom.m12548jtfZsNJMlC(1701082227)) == null || (pairM12555fZsNJMl = m12555fZsNJMl(containerAtomM12548jtfZsNJMlC)) == null) {
            jArr = null;
            jArr2 = null;
        } else {
            long[] jArr3 = (long[]) pairM12555fZsNJMl.first;
            jArr2 = (long[]) pairM12555fZsNJMl.second;
            jArr = jArr3;
        }
        if (stsdDataM12574AaYbLdHgwGPDjtfZ.f12397EcrQTnpuWeUzy == null) {
            return null;
        }
        return new Track(tkhdDataM12568EcrQTnpuWeUz.f12411zyhKqkFVOX, iM12580oBRSAaY, ((Long) pairM12564RSAaYbLdHgwGP.first).longValue(), j3, jM8361XoBRSAaYbLdH, stsdDataM12574AaYbLdHgwGPDjtfZ.f12397EcrQTnpuWeUzy, stsdDataM12574AaYbLdHgwGPDjtfZ.f12398RSAaYb, stsdDataM12574AaYbLdHgwGPDjtfZ.f12400zyhKqkFVOX, stsdDataM12574AaYbLdHgwGPDjtfZ.f12399ixm, jArr, jArr2);
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public static List m12559RSAaY(Atom.ContainerAtom containerAtom, GaplessInfoHolder gaplessInfoHolder, long j, DrmInitData drmInitData, boolean z, boolean z2, InterfaceC1631oBRSAaYbLdHgw interfaceC1631oBRSAaYbLdHgw) {
        Track track;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < containerAtom.f12380RSAaYb.size(); i++) {
            Atom.ContainerAtom containerAtom2 = (Atom.ContainerAtom) containerAtom.f12380RSAaYb.get(i);
            if (containerAtom2.f12378zyhKqkFVOX == 1953653099 && (track = (Track) interfaceC1631oBRSAaYbLdHgw.apply(m12558VOXoBRSAa(containerAtom2, (Atom.LeafAtom) Assertions.m8066oBRSAaY(containerAtom.m12549qkFVOXoBRSAaY(1836476516)), j, drmInitData, z, z2))) != null) {
                arrayList.add(m12562sNJMlCixm(track, (Atom.ContainerAtom) Assertions.m8066oBRSAaY(((Atom.ContainerAtom) Assertions.m8066oBRSAaY(((Atom.ContainerAtom) Assertions.m8066oBRSAaY(containerAtom2.m12548jtfZsNJMlC(1835297121))).m12548jtfZsNJMlC(1835626086))).m12548jtfZsNJMlC(1937007212)), gaplessInfoHolder));
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public static void m12560zyhKqkFVO(ParsableByteArray parsableByteArray, int i, int i2, int i3, int i4, int i5, DrmInitData drmInitData, StsdData stsdData, int i6) throws ParserException {
        String str;
        int i7;
        int i8;
        int i9;
        int i10 = i2;
        int i11 = i3;
        DrmInitData drmInitDataM7375ixm = drmInitData;
        StsdData stsdData2 = stsdData;
        parsableByteArray.m8246x6428a58a(i10 + 16);
        parsableByteArray.m8261ixm(16);
        int iM8233OXoBRS = parsableByteArray.m8233OXoBRS();
        int iM8233OXoBRS2 = parsableByteArray.m8233OXoBRS();
        parsableByteArray.m8261ixm(50);
        int iM8264jtfZsNJMlC = parsableByteArray.m8264jtfZsNJMlC();
        int iIntValue = i;
        if (iIntValue == 1701733238) {
            Pair pairM12561lCixm = m12561lCixm(parsableByteArray, i10, i11);
            if (pairM12561lCixm != null) {
                iIntValue = ((Integer) pairM12561lCixm.first).intValue();
                drmInitDataM7375ixm = drmInitDataM7375ixm == null ? null : drmInitDataM7375ixm.m7375ixm(((TrackEncryptionBox) pairM12561lCixm.second).f12540EcrQTnpuWeUzy);
                stsdData2.f12400zyhKqkFVOX[i6] = (TrackEncryptionBox) pairM12561lCixm.second;
            }
            parsableByteArray.m8246x6428a58a(iM8264jtfZsNJMlC);
        }
        String str2 = "video/3gpp";
        if (iIntValue == 1831958048) {
            str = "video/mpeg";
        } else {
            str = iIntValue == 1211250227 ? "video/3gpp" : null;
        }
        float fM12563DjtfZsNJMl = 1.0f;
        int i12 = 8;
        int i13 = 8;
        List listM22172hKqkFVOX = null;
        String str3 = null;
        byte[] bArrM12566ixm = null;
        int i14 = -1;
        int i15 = -1;
        int iM7349fZsNJMl = -1;
        int i16 = -1;
        int iM7352YbLdHgwGPDjtfZsN = -1;
        ByteBuffer byteBufferM12570zyhKqkFVOX = null;
        EsdsData esdsDataM12571YbLdHgwGPDjtfZsN = null;
        boolean z = false;
        while (iM8264jtfZsNJMlC - i10 < i11) {
            parsableByteArray.m8246x6428a58a(iM8264jtfZsNJMlC);
            int iM8264jtfZsNJMlC2 = parsableByteArray.m8264jtfZsNJMlC();
            int iM8268zyhKqkFVOX = parsableByteArray.m8268zyhKqkFVOX();
            if (iM8268zyhKqkFVOX == 0 && parsableByteArray.m8264jtfZsNJMlC() - i10 == i11) {
                break;
            }
            ExtractorUtil.m12130zyhKqkFVOX(iM8268zyhKqkFVOX > 0, "childAtomSize must be positive");
            int iM8268zyhKqkFVOX2 = parsableByteArray.m8268zyhKqkFVOX();
            if (iM8268zyhKqkFVOX2 == 1635148611) {
                ExtractorUtil.m12130zyhKqkFVOX(str == null, null);
                parsableByteArray.m8246x6428a58a(iM8264jtfZsNJMlC2 + 8);
                AvcConfig avcConfigM12032EcrQTnpuWeUzy = AvcConfig.m12032EcrQTnpuWeUzy(parsableByteArray);
                List list = avcConfigM12032EcrQTnpuWeUzy.f11725zyhKqkFVOX;
                stsdData2.f12399ixm = avcConfigM12032EcrQTnpuWeUzy.f11718EcrQTnpuWeUzy;
                if (!z) {
                    fM12563DjtfZsNJMl = avcConfigM12032EcrQTnpuWeUzy.f11726YbLdHgwGPDjtfZsN;
                }
                String str4 = avcConfigM12032EcrQTnpuWeUzy.f11719DjtfZs;
                int i17 = avcConfigM12032EcrQTnpuWeUzy.f11721fZsNJMl;
                int i18 = avcConfigM12032EcrQTnpuWeUzy.f11728qkFVOXoBRSAaY;
                int i19 = avcConfigM12032EcrQTnpuWeUzy.f11724puWeUzyhK;
                int i20 = avcConfigM12032EcrQTnpuWeUzy.f11722lCixm;
                int i21 = avcConfigM12032EcrQTnpuWeUzy.f11729oBRSAaY;
                drmInitDataM7375ixm = drmInitDataM7375ixm;
                iM8264jtfZsNJMlC = iM8264jtfZsNJMlC;
                iIntValue = iIntValue;
                str2 = str2;
                i15 = i17;
                iM7349fZsNJMl = i18;
                i16 = i19;
                iM7352YbLdHgwGPDjtfZsN = i20;
                i13 = avcConfigM12032EcrQTnpuWeUzy.f11727jtfZsNJMlC;
                i12 = i21;
                listM22172hKqkFVOX = list;
                str = "video/avc";
                str3 = str4;
            } else if (iM8268zyhKqkFVOX2 == 1752589123) {
                ExtractorUtil.m12130zyhKqkFVOX(str == null, null);
                parsableByteArray.m8246x6428a58a(iM8264jtfZsNJMlC2 + 8);
                HevcConfig hevcConfigM12166zyhKqkFVOX = HevcConfig.m12166zyhKqkFVOX(parsableByteArray);
                List list2 = hevcConfigM12166zyhKqkFVOX.f11847zyhKqkFVOX;
                stsdData2.f12399ixm = hevcConfigM12166zyhKqkFVOX.f11840EcrQTnpuWeUzy;
                if (!z) {
                    fM12563DjtfZsNJMl = hevcConfigM12166zyhKqkFVOX.f11843fZsNJMl;
                }
                int i22 = hevcConfigM12166zyhKqkFVOX.f11848YbLdHgwGPDjtfZsN;
                String str5 = hevcConfigM12166zyhKqkFVOX.f11841DjtfZs;
                int i23 = hevcConfigM12166zyhKqkFVOX.f11850qkFVOXoBRSAaY;
                drmInitDataM7375ixm = drmInitDataM7375ixm;
                iM8264jtfZsNJMlC = iM8264jtfZsNJMlC;
                i15 = i22;
                iIntValue = iIntValue;
                str2 = str2;
                iM7349fZsNJMl = i23;
                i16 = hevcConfigM12166zyhKqkFVOX.f11846puWeUzyhK;
                iM7352YbLdHgwGPDjtfZsN = hevcConfigM12166zyhKqkFVOX.f11844lCixm;
                str = "video/hevc";
                i12 = hevcConfigM12166zyhKqkFVOX.f11851oBRSAaY;
                str3 = str5;
                listM22172hKqkFVOX = list2;
                i13 = hevcConfigM12166zyhKqkFVOX.f11849jtfZsNJMlC;
            } else {
                if (iM8268zyhKqkFVOX2 == 1685480259 || iM8268zyhKqkFVOX2 == 1685485123) {
                    drmInitDataM7375ixm = drmInitDataM7375ixm;
                    iM8264jtfZsNJMlC = iM8264jtfZsNJMlC;
                    iIntValue = iIntValue;
                    str2 = str2;
                    i7 = i12;
                    i8 = iM7349fZsNJMl;
                    i9 = iM7352YbLdHgwGPDjtfZsN;
                    DolbyVisionConfig dolbyVisionConfigM12113zyhKqkFVOX = DolbyVisionConfig.m12113zyhKqkFVOX(parsableByteArray);
                    if (dolbyVisionConfigM12113zyhKqkFVOX != null) {
                        str = "video/dolby-vision";
                        str3 = dolbyVisionConfigM12113zyhKqkFVOX.f11797ixm;
                    }
                } else if (iM8268zyhKqkFVOX2 == 1987076931) {
                    ExtractorUtil.m12130zyhKqkFVOX(str == null, null);
                    String str6 = iIntValue == 1987063864 ? "video/x-vnd.on2.vp8" : "video/x-vnd.on2.vp9";
                    parsableByteArray.m8246x6428a58a(iM8264jtfZsNJMlC2 + 12);
                    parsableByteArray.m8261ixm(2);
                    int iM8236EcrQTnpuWeU = parsableByteArray.m8236EcrQTnpuWeU();
                    int i24 = iM8236EcrQTnpuWeU >> 4;
                    boolean z2 = (iM8236EcrQTnpuWeU & 1) != 0;
                    int iM8236EcrQTnpuWeU2 = parsableByteArray.m8236EcrQTnpuWeU();
                    int iM8236EcrQTnpuWeU3 = parsableByteArray.m8236EcrQTnpuWeU();
                    iM7349fZsNJMl = ColorInfo.m7349fZsNJMl(iM8236EcrQTnpuWeU2);
                    i16 = z2 ? 1 : 2;
                    iM7352YbLdHgwGPDjtfZsN = ColorInfo.m7352YbLdHgwGPDjtfZsN(iM8236EcrQTnpuWeU3);
                    drmInitDataM7375ixm = drmInitDataM7375ixm;
                    iM8264jtfZsNJMlC = iM8264jtfZsNJMlC;
                    i12 = i24;
                    i13 = i12;
                    iIntValue = iIntValue;
                    str2 = str2;
                    str = str6;
                } else if (iM8268zyhKqkFVOX2 == 1635135811) {
                    int i25 = iM8268zyhKqkFVOX - 8;
                    byte[] bArr = new byte[i25];
                    parsableByteArray.m8227DjtfZs(bArr, 0, i25);
                    listM22172hKqkFVOX = TnpuWeUzyhK.m22172hKqkFVOX(bArr);
                    parsableByteArray.m8246x6428a58a(iM8264jtfZsNJMlC2 + 8);
                    ColorInfo colorInfoM12569puWeUzyhK = m12569puWeUzyhK(parsableByteArray);
                    int i26 = colorInfoM12569puWeUzyhK.f7178oBRSAaY;
                    int i27 = colorInfoM12569puWeUzyhK.f7176jtfZsNJMlC;
                    int i28 = colorInfoM12569puWeUzyhK.f7175zyhKqkFVOX;
                    int i29 = colorInfoM12569puWeUzyhK.f7172EcrQTnpuWeUzy;
                    iM7352YbLdHgwGPDjtfZsN = colorInfoM12569puWeUzyhK.f7174ixm;
                    drmInitDataM7375ixm = drmInitDataM7375ixm;
                    iM8264jtfZsNJMlC = iM8264jtfZsNJMlC;
                    iIntValue = iIntValue;
                    str2 = str2;
                    iM7349fZsNJMl = i28;
                    i16 = i29;
                    str = "video/av01";
                    i12 = i26;
                    i13 = i27;
                } else if (iM8268zyhKqkFVOX2 == 1668050025) {
                    if (byteBufferM12570zyhKqkFVOX == null) {
                        byteBufferM12570zyhKqkFVOX = m12570zyhKqkFVOX();
                    }
                    ByteBuffer byteBuffer = byteBufferM12570zyhKqkFVOX;
                    byteBuffer.position(21);
                    byteBuffer.putShort(parsableByteArray.m8272jtfZsNJMlC());
                    byteBuffer.putShort(parsableByteArray.m8272jtfZsNJMlC());
                    byteBufferM12570zyhKqkFVOX = byteBuffer;
                } else if (iM8268zyhKqkFVOX2 == 1835295606) {
                    if (byteBufferM12570zyhKqkFVOX == null) {
                        byteBufferM12570zyhKqkFVOX = m12570zyhKqkFVOX();
                    }
                    ByteBuffer byteBuffer2 = byteBufferM12570zyhKqkFVOX;
                    short sM8272jtfZsNJMlC = parsableByteArray.m8272jtfZsNJMlC();
                    short sM8272jtfZsNJMlC2 = parsableByteArray.m8272jtfZsNJMlC();
                    short sM8272jtfZsNJMlC3 = parsableByteArray.m8272jtfZsNJMlC();
                    short sM8272jtfZsNJMlC4 = parsableByteArray.m8272jtfZsNJMlC();
                    short sM8272jtfZsNJMlC5 = parsableByteArray.m8272jtfZsNJMlC();
                    short sM8272jtfZsNJMlC6 = parsableByteArray.m8272jtfZsNJMlC();
                    short sM8272jtfZsNJMlC7 = parsableByteArray.m8272jtfZsNJMlC();
                    int i30 = i12;
                    short sM8272jtfZsNJMlC8 = parsableByteArray.m8272jtfZsNJMlC();
                    long jM8239XoBRSAaYbLdHgw = parsableByteArray.m8239XoBRSAaYbLdHgw();
                    long jM8239XoBRSAaYbLdHgw2 = parsableByteArray.m8239XoBRSAaYbLdHgw();
                    byteBuffer2.position(1);
                    byteBuffer2.putShort(sM8272jtfZsNJMlC5);
                    byteBuffer2.putShort(sM8272jtfZsNJMlC6);
                    byteBuffer2.putShort(sM8272jtfZsNJMlC);
                    byteBuffer2.putShort(sM8272jtfZsNJMlC2);
                    byteBuffer2.putShort(sM8272jtfZsNJMlC3);
                    byteBuffer2.putShort(sM8272jtfZsNJMlC4);
                    byteBuffer2.putShort(sM8272jtfZsNJMlC7);
                    byteBuffer2.putShort(sM8272jtfZsNJMlC8);
                    byteBuffer2.putShort((short) (jM8239XoBRSAaYbLdHgw / 10000));
                    byteBuffer2.putShort((short) (jM8239XoBRSAaYbLdHgw2 / 10000));
                    byteBufferM12570zyhKqkFVOX = byteBuffer2;
                    i12 = i30;
                } else {
                    drmInitDataM7375ixm = drmInitDataM7375ixm;
                    iM8264jtfZsNJMlC = iM8264jtfZsNJMlC;
                    iIntValue = iIntValue;
                    str2 = str2;
                    i7 = i12;
                    if (iM8268zyhKqkFVOX2 == 1681012275) {
                        ExtractorUtil.m12130zyhKqkFVOX(str == null, null);
                        str = str2;
                    } else if (iM8268zyhKqkFVOX2 == 1702061171) {
                        ExtractorUtil.m12130zyhKqkFVOX(str == null, null);
                        esdsDataM12571YbLdHgwGPDjtfZsN = m12571YbLdHgwGPDjtfZsN(parsableByteArray, iM8264jtfZsNJMlC2);
                        String str7 = esdsDataM12571YbLdHgwGPDjtfZsN.f12396zyhKqkFVOX;
                        byte[] bArr2 = esdsDataM12571YbLdHgwGPDjtfZsN.f12393EcrQTnpuWeUzy;
                        if (bArr2 != null) {
                            listM22172hKqkFVOX = TnpuWeUzyhK.m22172hKqkFVOX(bArr2);
                        }
                        str = str7;
                    } else if (iM8268zyhKqkFVOX2 == 1885434736) {
                        fM12563DjtfZsNJMl = m12563DjtfZsNJMl(parsableByteArray, iM8264jtfZsNJMlC2);
                        i12 = i7;
                        z = true;
                    } else if (iM8268zyhKqkFVOX2 == 1937126244) {
                        bArrM12566ixm = m12566ixm(parsableByteArray, iM8264jtfZsNJMlC2, iM8268zyhKqkFVOX);
                    } else if (iM8268zyhKqkFVOX2 == 1936995172) {
                        int iM8236EcrQTnpuWeU4 = parsableByteArray.m8236EcrQTnpuWeU();
                        parsableByteArray.m8261ixm(3);
                        if (iM8236EcrQTnpuWeU4 == 0) {
                            int iM8236EcrQTnpuWeU5 = parsableByteArray.m8236EcrQTnpuWeU();
                            if (iM8236EcrQTnpuWeU5 == 0) {
                                i14 = 0;
                            } else if (iM8236EcrQTnpuWeU5 == 1) {
                                i14 = 1;
                            } else if (iM8236EcrQTnpuWeU5 == 2) {
                                i14 = 2;
                            } else if (iM8236EcrQTnpuWeU5 == 3) {
                                i14 = 3;
                            }
                        }
                    } else {
                        i8 = iM7349fZsNJMl;
                        if (iM8268zyhKqkFVOX2 == 1668246642) {
                            i9 = iM7352YbLdHgwGPDjtfZsN;
                            if (i8 == -1 && i9 == -1) {
                                int iM8268zyhKqkFVOX3 = parsableByteArray.m8268zyhKqkFVOX();
                                if (iM8268zyhKqkFVOX3 == 1852009592 || iM8268zyhKqkFVOX3 == 1852009571) {
                                    int iM8233OXoBRS3 = parsableByteArray.m8233OXoBRS();
                                    int iM8233OXoBRS4 = parsableByteArray.m8233OXoBRS();
                                    parsableByteArray.m8261ixm(2);
                                    boolean z3 = iM8268zyhKqkFVOX == 19 && (parsableByteArray.m8236EcrQTnpuWeU() & 128) != 0;
                                    iM7349fZsNJMl = ColorInfo.m7349fZsNJMl(iM8233OXoBRS3);
                                    i16 = z3 ? 1 : 2;
                                    iM7352YbLdHgwGPDjtfZsN = ColorInfo.m7352YbLdHgwGPDjtfZsN(iM8233OXoBRS4);
                                } else {
                                    Log.m8166puWeUzyhK("AtomParsers", "Unsupported color type: " + Atom.m12546zyhKqkFVOX(iM8268zyhKqkFVOX3));
                                }
                            }
                            i12 = i7;
                        } else {
                            i9 = iM7352YbLdHgwGPDjtfZsN;
                        }
                    }
                    i12 = i7;
                }
                iM7352YbLdHgwGPDjtfZsN = i9;
                iM7349fZsNJMl = i8;
                i12 = i7;
            }
            iM8264jtfZsNJMlC += iM8268zyhKqkFVOX;
            i10 = i2;
            i11 = i3;
            stsdData2 = stsdData;
            iIntValue = iIntValue;
            str2 = str2;
            drmInitDataM7375ixm = drmInitDataM7375ixm;
        }
        DrmInitData drmInitData2 = drmInitDataM7375ixm;
        int i31 = i12;
        int i32 = iM7349fZsNJMl;
        int i33 = iM7352YbLdHgwGPDjtfZsN;
        if (str == null) {
            return;
        }
        Format.Builder builderM7471VOXoBRSAaYb = new Format.Builder().m7463YbLdHgwG(i4).m7450AaYbLdH(str).m7447xb13f1487(str3).m7475oBRSAaYbLdHgwGPD(iM8233OXoBRS).m7474tfZsNJMlCixm(iM8233OXoBRS2).m7444EcrQTnpuW(fM12563DjtfZsNJMl).m7446x30d4d93a(i5).m7442hKqkFVOXoB(bArrM12566ixm).m7464qkFVOXoB(i14).m7445(listM22172hKqkFVOX).m7448Cixm(i15).m7456x6428a58a(drmInitData2).m7471VOXoBRSAaYb(new ColorInfo.Builder().m7360RSAaYb(i32).m7361ixm(i16).m7365oBRSAaY(i33).m7363jtfZsNJMlC(byteBufferM12570zyhKqkFVOX != null ? byteBufferM12570zyhKqkFVOX.array() : null).m7364qkFVOXoBRSAaY(i31).m7359EcrQTnpuWeUzy(i13).m7362zyhKqkFVOX());
        if (esdsDataM12571YbLdHgwGPDjtfZsN != null) {
            builderM7471VOXoBRSAaYb.m7465YbLdHgw(Q.m18591DjtfZs(esdsDataM12571YbLdHgwGPDjtfZsN.f12395ixm)).m7470JMlC(Q.m18591DjtfZs(esdsDataM12571YbLdHgwGPDjtfZsN.f12394RSAaYb));
        }
        stsdData.f12397EcrQTnpuWeUzy = builderM7471VOXoBRSAaYb.m7454eUzyhK();
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public static Pair m12561lCixm(ParsableByteArray parsableByteArray, int i, int i2) throws ParserException {
        Pair pairM12557lCixm;
        int iM8264jtfZsNJMlC = parsableByteArray.m8264jtfZsNJMlC();
        while (iM8264jtfZsNJMlC - i < i2) {
            parsableByteArray.m8246x6428a58a(iM8264jtfZsNJMlC);
            int iM8268zyhKqkFVOX = parsableByteArray.m8268zyhKqkFVOX();
            ExtractorUtil.m12130zyhKqkFVOX(iM8268zyhKqkFVOX > 0, "childAtomSize must be positive");
            if (parsableByteArray.m8268zyhKqkFVOX() == 1936289382 && (pairM12557lCixm = m12557lCixm(parsableByteArray, iM8264jtfZsNJMlC, iM8268zyhKqkFVOX)) != null) {
                return pairM12557lCixm;
            }
            iM8264jtfZsNJMlC += iM8268zyhKqkFVOX;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v15, types: [int] */
    /* JADX WARN: Type inference failed for: r11v29 */
    /* JADX WARN: Type inference failed for: r11v30 */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v15, types: [int] */
    /* JADX WARN: Type inference failed for: r12v16, types: [int] */
    /* JADX WARN: Type inference failed for: r12v44 */
    /* JADX WARN: Type inference failed for: r12v45 */
    /* JADX WARN: Type inference failed for: r12v46 */
    /* JADX WARN: Type inference failed for: r38v2 */
    /* JADX WARN: Type inference failed for: r38v3 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7, types: [int] */
    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public static TrackSampleTable m12562sNJMlCixm(Track track, Atom.ContainerAtom containerAtom, GaplessInfoHolder gaplessInfoHolder) throws ParserException {
        SampleSizeBox stz2SampleSizeBox;
        boolean z;
        int iM8247OXoBRSAa;
        int iM8247OXoBRSAa2;
        int iM8247OXoBRSAa3;
        boolean z2;
        long j;
        long[] jArrCopyOf;
        int i;
        int i2;
        long j2;
        boolean z3;
        int[] iArr;
        long[] jArr;
        ?? r4;
        int[] iArr2;
        int[] iArr3;
        long j3;
        int[] iArr4;
        int i3;
        boolean z4;
        int i4;
        int i5;
        Atom.LeafAtom leafAtomM12549qkFVOXoBRSAaY = containerAtom.m12549qkFVOXoBRSAaY(1937011578);
        if (leafAtomM12549qkFVOXoBRSAaY != null) {
            stz2SampleSizeBox = new StszSampleSizeBox(leafAtomM12549qkFVOXoBRSAaY, track.f12537jtfZsNJMlC);
        } else {
            Atom.LeafAtom leafAtomM12549qkFVOXoBRSAaY2 = containerAtom.m12549qkFVOXoBRSAaY(1937013298);
            if (leafAtomM12549qkFVOXoBRSAaY2 == null) {
                throw ParserException.m7662zyhKqkFVOX("Track has no sample table size information", null);
            }
            stz2SampleSizeBox = new Stz2SampleSizeBox(leafAtomM12549qkFVOXoBRSAaY2);
        }
        int iMo12588EcrQTnpuWeUzy = stz2SampleSizeBox.mo12588EcrQTnpuWeUzy();
        if (iMo12588EcrQTnpuWeUzy == 0) {
            return new TrackSampleTable(track, new long[0], new int[0], 0, new long[0], new int[0], 0L);
        }
        Atom.LeafAtom leafAtomM12549qkFVOXoBRSAaY3 = containerAtom.m12549qkFVOXoBRSAaY(1937007471);
        if (leafAtomM12549qkFVOXoBRSAaY3 == null) {
            leafAtomM12549qkFVOXoBRSAaY3 = (Atom.LeafAtom) Assertions.m8066oBRSAaY(containerAtom.m12549qkFVOXoBRSAaY(1668232756));
            z = true;
        } else {
            z = false;
        }
        ParsableByteArray parsableByteArray = leafAtomM12549qkFVOXoBRSAaY3.f12382EcrQTnpuWeUzy;
        ParsableByteArray parsableByteArray2 = ((Atom.LeafAtom) Assertions.m8066oBRSAaY(containerAtom.m12549qkFVOXoBRSAaY(1937011555))).f12382EcrQTnpuWeUzy;
        ParsableByteArray parsableByteArray3 = ((Atom.LeafAtom) Assertions.m8066oBRSAaY(containerAtom.m12549qkFVOXoBRSAaY(1937011827))).f12382EcrQTnpuWeUzy;
        Atom.LeafAtom leafAtomM12549qkFVOXoBRSAaY4 = containerAtom.m12549qkFVOXoBRSAaY(1937011571);
        ParsableByteArray parsableByteArray4 = leafAtomM12549qkFVOXoBRSAaY4 != null ? leafAtomM12549qkFVOXoBRSAaY4.f12382EcrQTnpuWeUzy : null;
        Atom.LeafAtom leafAtomM12549qkFVOXoBRSAaY5 = containerAtom.m12549qkFVOXoBRSAaY(1668576371);
        ParsableByteArray parsableByteArray5 = leafAtomM12549qkFVOXoBRSAaY5 != null ? leafAtomM12549qkFVOXoBRSAaY5.f12382EcrQTnpuWeUzy : null;
        ChunkIterator chunkIterator = new ChunkIterator(parsableByteArray2, parsableByteArray, z);
        parsableByteArray3.m8246x6428a58a(12);
        int iM8247OXoBRSAa4 = parsableByteArray3.m8247OXoBRSAa() - 1;
        int iM8247OXoBRSAa5 = parsableByteArray3.m8247OXoBRSAa();
        int iM8247OXoBRSAa6 = parsableByteArray3.m8247OXoBRSAa();
        if (parsableByteArray5 != null) {
            parsableByteArray5.m8246x6428a58a(12);
            iM8247OXoBRSAa = parsableByteArray5.m8247OXoBRSAa();
        } else {
            iM8247OXoBRSAa = 0;
        }
        if (parsableByteArray4 != null) {
            parsableByteArray4.m8246x6428a58a(12);
            iM8247OXoBRSAa3 = parsableByteArray4.m8247OXoBRSAa();
            if (iM8247OXoBRSAa3 > 0) {
                iM8247OXoBRSAa2 = parsableByteArray4.m8247OXoBRSAa() - 1;
                z2 = false;
            } else {
                iM8247OXoBRSAa2 = -1;
                z2 = false;
                parsableByteArray4 = null;
            }
        } else {
            iM8247OXoBRSAa2 = -1;
            iM8247OXoBRSAa3 = 0;
            z2 = false;
        }
        int iMo12590zyhKqkFVOX = stz2SampleSizeBox.mo12590zyhKqkFVOX();
        String str = track.f12537jtfZsNJMlC.f7273zyhKq;
        boolean z5 = (iMo12590zyhKqkFVOX == -1 || !(("audio/raw".equals(str) || "audio/g711-mlaw".equals(str) || "audio/g711-alaw".equals(str)) && iM8247OXoBRSAa4 == 0 && iM8247OXoBRSAa == 0 && iM8247OXoBRSAa3 == 0)) ? z2 ? 1 : 0 : true;
        SampleSizeBox sampleSizeBox = stz2SampleSizeBox;
        if (z5) {
            int i6 = chunkIterator.f12389zyhKqkFVOX;
            long[] jArr2 = new long[i6];
            int[] iArr5 = new int[i6];
            while (chunkIterator.m12583zyhKqkFVOX()) {
                int i7 = chunkIterator.f12384EcrQTnpuWeUzy;
                jArr2[i7] = chunkIterator.f12385RSAaYb;
                iArr5[i7] = chunkIterator.f12387ixm;
            }
            FixedSampleSizeRechunker.Results resultsM12594zyhKqkFVOX = FixedSampleSizeRechunker.m12594zyhKqkFVOX(iMo12590zyhKqkFVOX, jArr2, iArr5, iM8247OXoBRSAa6);
            long[] jArr3 = resultsM12594zyhKqkFVOX.f12422zyhKqkFVOX;
            iArr = resultsM12594zyhKqkFVOX.f12419EcrQTnpuWeUzy;
            int i8 = resultsM12594zyhKqkFVOX.f12421ixm;
            long[] jArr4 = resultsM12594zyhKqkFVOX.f12420RSAaYb;
            int[] iArr6 = resultsM12594zyhKqkFVOX.f12424oBRSAaY;
            j2 = resultsM12594zyhKqkFVOX.f12423jtfZsNJMlC;
            jArr = jArr3;
            r4 = i8;
            jArrCopyOf = jArr4;
            iArr2 = iArr6;
            j = 0;
        } else {
            long[] jArr5 = new long[iMo12588EcrQTnpuWeUzy];
            j = 0;
            int[] iArrCopyOf = new int[iMo12588EcrQTnpuWeUzy];
            jArrCopyOf = new long[iMo12588EcrQTnpuWeUzy];
            ParsableByteArray parsableByteArray6 = parsableByteArray5;
            int[] iArrCopyOf2 = new int[iMo12588EcrQTnpuWeUzy];
            ParsableByteArray parsableByteArray7 = parsableByteArray4;
            int iM8247OXoBRSAa7 = iM8247OXoBRSAa2;
            int i9 = z2 ? 1 : 0;
            int iM8268zyhKqkFVOX = i9;
            int i10 = iM8268zyhKqkFVOX == true ? 1 : 0;
            int i11 = i10;
            long j4 = 0;
            long j5 = 0;
            int i12 = iM8247OXoBRSAa;
            int iM8268zyhKqkFVOX2 = iM8247OXoBRSAa6;
            int i13 = iM8247OXoBRSAa5;
            int i14 = iM8247OXoBRSAa4;
            int i15 = i11 == true ? 1 : 0;
            while (true) {
                if (i9 >= iMo12588EcrQTnpuWeUzy) {
                    boolean z6 = iMo12588EcrQTnpuWeUzy == true ? 1 : 0;
                    i = i13;
                    i2 = i10;
                    break;
                }
                long j6 = j5;
                int i16 = i10;
                boolean zM12583zyhKqkFVOX = true;
                while (i16 == 0) {
                    zM12583zyhKqkFVOX = chunkIterator.m12583zyhKqkFVOX();
                    if (!zM12583zyhKqkFVOX) {
                        break;
                    }
                    int i17 = i13;
                    long j7 = chunkIterator.f12385RSAaYb;
                    i16 = chunkIterator.f12387ixm;
                    j6 = j7;
                    i13 = i17;
                    iM8268zyhKqkFVOX2 = iM8268zyhKqkFVOX2;
                    iMo12588EcrQTnpuWeUzy = iMo12588EcrQTnpuWeUzy == true ? 1 : 0;
                }
                int i18 = iMo12588EcrQTnpuWeUzy;
                i = i13;
                int i19 = iM8268zyhKqkFVOX2;
                if (!zM12583zyhKqkFVOX) {
                    Log.m8166puWeUzyhK("AtomParsers", "Unexpected end of chunk data");
                    long[] jArrCopyOf2 = Arrays.copyOf(jArr5, i9);
                    iArrCopyOf = Arrays.copyOf(iArrCopyOf, i9);
                    jArrCopyOf = Arrays.copyOf(jArrCopyOf, i9);
                    iArrCopyOf2 = Arrays.copyOf(iArrCopyOf2, i9);
                    jArr5 = jArrCopyOf2;
                    iMo12588EcrQTnpuWeUzy = i9;
                    i2 = i16;
                    break;
                }
                if (parsableByteArray6 != null) {
                    int iM8247OXoBRSAa8 = i11 == true ? 1 : 0;
                    while (iM8247OXoBRSAa8 == 0 && i12 > 0) {
                        iM8247OXoBRSAa8 = parsableByteArray6.m8247OXoBRSAa();
                        iM8268zyhKqkFVOX = parsableByteArray6.m8268zyhKqkFVOX();
                        i12--;
                    }
                    i11 = iM8247OXoBRSAa8 - 1;
                }
                jArr5[i9] = j6;
                int iMo12589ixm = sampleSizeBox.mo12589ixm();
                iArrCopyOf[i9] = iMo12589ixm;
                if (iMo12589ixm > i15) {
                    i15 = iMo12589ixm;
                }
                jArrCopyOf[i9] = j4 + ((long) iM8268zyhKqkFVOX);
                iArrCopyOf2[i9] = parsableByteArray7 == null ? 1 : z2 ? 1 : 0;
                if (i9 == iM8247OXoBRSAa7) {
                    iArrCopyOf2[i9] = 1;
                    iM8247OXoBRSAa3--;
                    if (iM8247OXoBRSAa3 > 0) {
                        iM8247OXoBRSAa7 = ((ParsableByteArray) Assertions.m8066oBRSAaY(parsableByteArray7)).m8247OXoBRSAa() - 1;
                    }
                }
                j4 += (long) i19;
                int iM8247OXoBRSAa9 = i - 1;
                if (iM8247OXoBRSAa9 != 0 || i14 <= 0) {
                    iM8268zyhKqkFVOX2 = i19;
                } else {
                    iM8247OXoBRSAa9 = parsableByteArray3.m8247OXoBRSAa();
                    i14--;
                    iM8268zyhKqkFVOX2 = parsableByteArray3.m8268zyhKqkFVOX();
                }
                i13 = iM8247OXoBRSAa9;
                long j8 = j6 + ((long) iArrCopyOf[i9]);
                i10 = i16 - 1;
                i9++;
                j5 = j8;
                iMo12588EcrQTnpuWeUzy = i18 == true ? 1 : 0;
            }
            j2 = j4 + ((long) iM8268zyhKqkFVOX);
            if (parsableByteArray6 == null) {
                z3 = true;
                break;
            }
            while (true) {
                if (i12 <= 0) {
                    z3 = true;
                    break;
                }
                if (parsableByteArray6.m8247OXoBRSAa() != 0) {
                    z3 = z2 ? 1 : 0;
                    break;
                }
                parsableByteArray6.m8268zyhKqkFVOX();
                i12--;
            }
            if (iM8247OXoBRSAa3 != 0 || i != 0 || i2 != 0 || i14 != 0 || i11 != 0 || !z3) {
                StringBuilder sb = new StringBuilder();
                sb.append("Inconsistent stbl box for track ");
                sb.append(track.f12535zyhKqkFVOX);
                sb.append(": remainingSynchronizationSamples ");
                sb.append(iM8247OXoBRSAa3);
                sb.append(", remainingSamplesAtTimestampDelta ");
                sb.append(i);
                sb.append(", remainingSamplesInChunk ");
                sb.append(i2);
                sb.append(", remainingTimestampDeltaChanges ");
                sb.append(i14);
                sb.append(", remainingSamplesAtTimestampOffset ");
                sb.append(i11 == true ? 1 : 0 ? 1 : 0);
                sb.append(!z3 ? ", ctts invalid" : "");
                Log.m8166puWeUzyhK("AtomParsers", sb.toString());
            }
            iArr = iArrCopyOf;
            jArr = jArr5;
            r4 = i15 == true ? 1 : 0;
            iArr2 = iArrCopyOf2;
        }
        long j9 = j2;
        long jM8361XoBRSAaYbLdH = Util.m8361XoBRSAaYbLdH(j9, 1000000L, track.f12533ixm);
        long[] jArr6 = track.f12534puWeUzyhK;
        if (jArr6 == null) {
            Util.m8379qkFVOXoBRSAaY(jArrCopyOf, 1000000L, track.f12533ixm);
            return new TrackSampleTable(track, jArr, iArr, r4 == true ? 1 : 0, jArrCopyOf, iArr2, jM8361XoBRSAaYbLdH);
        }
        int[] iArr7 = iArr;
        int i20 = iMo12588EcrQTnpuWeUzy;
        int[] iArr8 = iArr7;
        int[] iArr9 = iArr8;
        if (jArr6.length == 1) {
            iArr9 = iArr8;
            if (track.f12529EcrQTnpuWeUzy == 1) {
                iArr9 = iArr8;
                if (jArrCopyOf.length >= 2) {
                    long j10 = ((long[]) Assertions.m8066oBRSAaY(track.f12532lCixm))[z2 ? 1 : 0];
                    long jM8361XoBRSAaYbLdH2 = Util.m8361XoBRSAaYbLdH(track.f12534puWeUzyhK[z2 ? 1 : 0], track.f12533ixm, track.f12530RSAaYb) + j10;
                    long[] jArr7 = jArr;
                    long[] jArr8 = jArrCopyOf;
                    boolean zM12551EcrQTnpuWeUzy = m12551EcrQTnpuWeUzy(jArr8, j9, j10, jM8361XoBRSAaYbLdH2);
                    jArrCopyOf = jArr8;
                    j9 = j9;
                    if (zM12551EcrQTnpuWeUzy) {
                        long jM8361XoBRSAaYbLdH3 = Util.m8361XoBRSAaYbLdH(j10 - jArrCopyOf[z2 ? 1 : 0], track.f12537jtfZsNJMlC.f7272LdHgwGPDjtfZsNJM, track.f12533ixm);
                        long jM8361XoBRSAaYbLdH4 = Util.m8361XoBRSAaYbLdH(j9 - jM8361XoBRSAaYbLdH2, track.f12537jtfZsNJMlC.f7272LdHgwGPDjtfZsNJM, track.f12533ixm);
                        if ((jM8361XoBRSAaYbLdH3 != j || jM8361XoBRSAaYbLdH4 != j) && jM8361XoBRSAaYbLdH3 <= 2147483647L && jM8361XoBRSAaYbLdH4 <= 2147483647L) {
                            gaplessInfoHolder.f11839zyhKqkFVOX = (int) jM8361XoBRSAaYbLdH3;
                            gaplessInfoHolder.f11838EcrQTnpuWeUzy = (int) jM8361XoBRSAaYbLdH4;
                            Util.m8379qkFVOXoBRSAaY(jArrCopyOf, 1000000L, track.f12533ixm);
                            return new TrackSampleTable(track, jArr7, iArr8, r4 == true ? 1 : 0, jArrCopyOf, iArr2, Util.m8361XoBRSAaYbLdH(track.f12534puWeUzyhK[z2 ? 1 : 0], 1000000L, track.f12530RSAaYb));
                        }
                    }
                    jArr = jArr7;
                    iArr9 = iArr8;
                }
            }
        }
        long[] jArr9 = track.f12534puWeUzyhK;
        if (jArr9.length == 1 && jArr9[z2 ? 1 : 0] == j) {
            long j11 = ((long[]) Assertions.m8066oBRSAaY(track.f12532lCixm))[z2 ? 1 : 0];
            for (int i21 = z2 ? 1 : 0; i21 < jArrCopyOf.length; i21++) {
                jArrCopyOf[i21] = Util.m8361XoBRSAaYbLdH(jArrCopyOf[i21] - j11, 1000000L, track.f12533ixm);
            }
            return new TrackSampleTable(track, jArr, iArr9, r4 == true ? 1 : 0, jArrCopyOf, iArr2, Util.m8361XoBRSAaYbLdH(j9 - j11, 1000000L, track.f12533ixm));
        }
        boolean z7 = track.f12529EcrQTnpuWeUzy == 1 ? true : z2 ? 1 : 0;
        int[] iArr10 = new int[jArr9.length];
        int[] iArr11 = new int[jArr9.length];
        long[] jArr10 = (long[]) Assertions.m8066oBRSAaY(track.f12532lCixm);
        int i22 = z2 ? 1 : 0;
        boolean z8 = i22 == true ? 1 : 0;
        int i23 = z8 ? 1 : 0;
        int i24 = i23;
        boolean z9 = z8;
        while (true) {
            long[] jArr11 = track.f12534puWeUzyhK;
            iArr3 = iArr11;
            if (i22 >= jArr11.length) {
                break;
            }
            int[] iArr12 = iArr10;
            long[] jArr12 = jArr10;
            long j12 = jArr12[i22];
            if (j12 != -1) {
                long j13 = jArr11[i22];
                i3 = i22;
                boolean z10 = z9 ? 1 : 0;
                long jM8361XoBRSAaYbLdH5 = Util.m8361XoBRSAaYbLdH(j13, track.f12533ixm, track.f12530RSAaYb);
                iArr4 = iArr12;
                iArr4[i3 == true ? 1 : 0] = Util.m8388puWeUzyhK(jArrCopyOf, j12, true, true);
                long j14 = j12 + jM8361XoBRSAaYbLdH5;
                z4 = z2;
                iArr3[i3 == true ? 1 : 0] = Util.m8326RSAaYb(jArrCopyOf, j14, z7, z4);
                while (true) {
                    i4 = iArr4[i3 == true ? 1 : 0];
                    i5 = iArr3[i3 == true ? 1 : 0];
                    if (i4 >= i5 || (iArr2[i4] & 1) != 0) {
                        break;
                    }
                    iArr4[i3 == true ? 1 : 0] = i4 + 1;
                }
                i23 += i5 - i4;
                z9 = (z10 ? 1 : 0) | (i24 != i4 ? true : z4 ? 1 : 0);
                i24 = i5;
            } else {
                iArr4 = iArr12;
                i3 = i22;
                boolean z11 = z9 ? 1 : 0;
                z4 = z2;
            }
            jArr10 = jArr12;
            z2 = z4;
            iArr11 = iArr3;
            i22 = i3 + 1;
            iArr10 = iArr4;
            z9 = z9;
        }
        int[] iArr13 = iArr10;
        boolean z12 = z2;
        boolean z13 = (z9 ? 1 : 0 ? 1 : 0) | (i23 != i20 ? true : z12);
        long[] jArr13 = z13 != 0 ? new long[i23] : jArr;
        int[] iArr14 = z13 != 0 ? new int[i23] : iArr9;
        if (z13 != 0) {
            r4 = z12;
        }
        int[] iArr15 = z13 != 0 ? new int[i23] : iArr2;
        long[] jArr14 = new long[i23];
        ?? r12 = z12;
        long j15 = j;
        boolean z14 = z13;
        int[] iArr16 = iArr9;
        ?? r5 = r4;
        ?? r11 = z12;
        while (r11 < track.f12534puWeUzyhK.length) {
            long j16 = track.f12532lCixm[r11];
            int i25 = iArr13[r11];
            boolean z15 = z14;
            int i26 = iArr3[r11];
            ?? r38 = r5;
            if (z15 != 0) {
                int i27 = i26 - i25;
                System.arraycopy(jArr, i25, jArr13, r12, i27);
                System.arraycopy(iArr16, i25, iArr14, r12, i27);
                System.arraycopy(iArr2, i25, iArr15, r12, i27);
            }
            int i28 = r38 == true ? 1 : 0;
            int[] iArr17 = iArr16;
            ?? r13 = r12;
            while (i25 < i26) {
                long[] jArr15 = jArr;
                int[] iArr18 = iArr17;
                long jM8361XoBRSAaYbLdH6 = Util.m8361XoBRSAaYbLdH(j15, 1000000L, track.f12530RSAaYb);
                long jM8361XoBRSAaYbLdH7 = Util.m8361XoBRSAaYbLdH(jArrCopyOf[i25] - j16, 1000000L, track.f12533ixm);
                int i29 = i26;
                long[] jArr16 = jArrCopyOf;
                if (m12567ixm(track.f12529EcrQTnpuWeUzy)) {
                    j3 = j;
                    jM8361XoBRSAaYbLdH7 = Math.max(j3, jM8361XoBRSAaYbLdH7);
                } else {
                    j3 = j;
                }
                jArr14[r13] = jM8361XoBRSAaYbLdH6 + jM8361XoBRSAaYbLdH7;
                if (z15 != 0 && iArr14[r13] > i28) {
                    i28 = iArr18[i25];
                }
                i25++;
                j = j3;
                jArr = jArr15;
                iArr17 = iArr18;
                jArrCopyOf = jArr16;
                iArr2 = iArr2;
                i26 = i29;
                i28 = i28;
                r13++;
            }
            j15 += track.f12534puWeUzyhK[r11];
            jArr = jArr;
            jArrCopyOf = jArrCopyOf;
            iArr2 = iArr2;
            z14 = z15;
            iArr16 = iArr17;
            r5 = i28;
            r11++;
            r12 = r13;
        }
        return new TrackSampleTable(track, jArr13, iArr14, r5, jArr14, iArr15, Util.m8361XoBRSAaYbLdH(j15, 1000000L, track.f12530RSAaYb));
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public static float m12563DjtfZsNJMl(ParsableByteArray parsableByteArray, int i) {
        parsableByteArray.m8246x6428a58a(i + 8);
        return parsableByteArray.m8247OXoBRSAa() / parsableByteArray.m8247OXoBRSAa();
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public static Pair m12564RSAaYbLdHgwGP(ParsableByteArray parsableByteArray) {
        parsableByteArray.m8246x6428a58a(8);
        int iM12545ixm = Atom.m12545ixm(parsableByteArray.m8268zyhKqkFVOX());
        parsableByteArray.m8261ixm(iM12545ixm == 0 ? 8 : 16);
        long jM8239XoBRSAaYbLdHgw = parsableByteArray.m8239XoBRSAaYbLdHgw();
        parsableByteArray.m8261ixm(iM12545ixm == 0 ? 4 : 8);
        int iM8233OXoBRS = parsableByteArray.m8233OXoBRS();
        return Pair.create(Long.valueOf(jM8239XoBRSAaYbLdHgw), "" + ((char) (((iM8233OXoBRS >> 10) & 31) + 96)) + ((char) (((iM8233OXoBRS >> 5) & 31) + 96)) + ((char) ((iM8233OXoBRS & 31) + 96)));
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static int m12565qkFVOXoB(ParsableByteArray parsableByteArray) {
        parsableByteArray.m8246x6428a58a(16);
        return parsableByteArray.m8268zyhKqkFVOX();
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public static byte[] m12566ixm(ParsableByteArray parsableByteArray, int i, int i2) {
        int i3 = i + 8;
        while (i3 - i < i2) {
            parsableByteArray.m8246x6428a58a(i3);
            int iM8268zyhKqkFVOX = parsableByteArray.m8268zyhKqkFVOX();
            if (parsableByteArray.m8268zyhKqkFVOX() == 1886547818) {
                return Arrays.copyOfRange(parsableByteArray.m8269oBRSAaY(), i3, iM8268zyhKqkFVOX + i3);
            }
            i3 += iM8268zyhKqkFVOX;
        }
        return null;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static boolean m12567ixm(int i) {
        return i != 1;
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public static TkhdData m12568EcrQTnpuWeUz(ParsableByteArray parsableByteArray) {
        long j;
        parsableByteArray.m8246x6428a58a(8);
        int iM12545ixm = Atom.m12545ixm(parsableByteArray.m8268zyhKqkFVOX());
        parsableByteArray.m8261ixm(iM12545ixm == 0 ? 8 : 16);
        int iM8268zyhKqkFVOX = parsableByteArray.m8268zyhKqkFVOX();
        parsableByteArray.m8261ixm(4);
        int iM8264jtfZsNJMlC = parsableByteArray.m8264jtfZsNJMlC();
        int i = iM12545ixm == 0 ? 4 : 8;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            j = -9223372036854775807L;
            if (i3 >= i) {
                parsableByteArray.m8261ixm(i);
                break;
            }
            if (parsableByteArray.m8269oBRSAaY()[iM8264jtfZsNJMlC + i3] != -1) {
                long jM8239XoBRSAaYbLdHgw = iM12545ixm == 0 ? parsableByteArray.m8239XoBRSAaYbLdHgw() : parsableByteArray.m8256YbLdHgw();
                if (jM8239XoBRSAaYbLdHgw == 0) {
                    break;
                }
                j = jM8239XoBRSAaYbLdHgw;
                break;
            }
            i3++;
        }
        parsableByteArray.m8261ixm(16);
        int iM8268zyhKqkFVOX2 = parsableByteArray.m8268zyhKqkFVOX();
        int iM8268zyhKqkFVOX3 = parsableByteArray.m8268zyhKqkFVOX();
        parsableByteArray.m8261ixm(4);
        int iM8268zyhKqkFVOX4 = parsableByteArray.m8268zyhKqkFVOX();
        int iM8268zyhKqkFVOX5 = parsableByteArray.m8268zyhKqkFVOX();
        if (iM8268zyhKqkFVOX2 == 0 && iM8268zyhKqkFVOX3 == 65536 && iM8268zyhKqkFVOX4 == -65536 && iM8268zyhKqkFVOX5 == 0) {
            i2 = 90;
        } else if (iM8268zyhKqkFVOX2 == 0 && iM8268zyhKqkFVOX3 == -65536 && iM8268zyhKqkFVOX4 == 65536 && iM8268zyhKqkFVOX5 == 0) {
            i2 = 270;
        } else if (iM8268zyhKqkFVOX2 == -65536 && iM8268zyhKqkFVOX3 == 0 && iM8268zyhKqkFVOX4 == 0 && iM8268zyhKqkFVOX5 == -65536) {
            i2 = 180;
        }
        return new TkhdData(iM8268zyhKqkFVOX, j, i2);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static ByteBuffer m12570zyhKqkFVOX() {
        return ByteBuffer.allocate(25).order(ByteOrder.LITTLE_ENDIAN);
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static EsdsData m12571YbLdHgwGPDjtfZsN(ParsableByteArray parsableByteArray, int i) {
        parsableByteArray.m8246x6428a58a(i + 12);
        parsableByteArray.m8261ixm(1);
        m12552DjtfZs(parsableByteArray);
        parsableByteArray.m8261ixm(2);
        int iM8236EcrQTnpuWeU = parsableByteArray.m8236EcrQTnpuWeU();
        if ((iM8236EcrQTnpuWeU & 128) != 0) {
            parsableByteArray.m8261ixm(2);
        }
        if ((iM8236EcrQTnpuWeU & 64) != 0) {
            parsableByteArray.m8261ixm(parsableByteArray.m8236EcrQTnpuWeU());
        }
        if ((iM8236EcrQTnpuWeU & 32) != 0) {
            parsableByteArray.m8261ixm(2);
        }
        parsableByteArray.m8261ixm(1);
        m12552DjtfZs(parsableByteArray);
        String strM7658oBRSAaY = MimeTypes.m7658oBRSAaY(parsableByteArray.m8236EcrQTnpuWeU());
        if ("audio/mpeg".equals(strM7658oBRSAaY) || "audio/vnd.dts".equals(strM7658oBRSAaY) || "audio/vnd.dts.hd".equals(strM7658oBRSAaY)) {
            return new EsdsData(strM7658oBRSAaY, null, -1L, -1L);
        }
        parsableByteArray.m8261ixm(4);
        long jM8239XoBRSAaYbLdHgw = parsableByteArray.m8239XoBRSAaYbLdHgw();
        long jM8239XoBRSAaYbLdHgw2 = parsableByteArray.m8239XoBRSAaYbLdHgw();
        parsableByteArray.m8261ixm(1);
        int iM12552DjtfZs = m12552DjtfZs(parsableByteArray);
        long j = jM8239XoBRSAaYbLdHgw2;
        byte[] bArr = new byte[iM12552DjtfZs];
        parsableByteArray.m8227DjtfZs(bArr, 0, iM12552DjtfZs);
        if (j <= 0) {
            j = -1;
        }
        return new EsdsData(strM7658oBRSAaY, bArr, j, jM8239XoBRSAaYbLdHgw > 0 ? jM8239XoBRSAaYbLdHgw : -1L);
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public static Metadata m12572LdHgwGPDjtfZsNJM(Atom.LeafAtom leafAtom) {
        ParsableByteArray parsableByteArray = leafAtom.f12382EcrQTnpuWeUzy;
        parsableByteArray.m8246x6428a58a(8);
        Metadata metadata = new Metadata(new Metadata.Entry[0]);
        while (parsableByteArray.m8258zyhKqkFVOX() >= 8) {
            int iM8264jtfZsNJMlC = parsableByteArray.m8264jtfZsNJMlC();
            int iM8268zyhKqkFVOX = parsableByteArray.m8268zyhKqkFVOX();
            int iM8268zyhKqkFVOX2 = parsableByteArray.m8268zyhKqkFVOX();
            if (iM8268zyhKqkFVOX2 == 1835365473) {
                parsableByteArray.m8246x6428a58a(iM8264jtfZsNJMlC);
                metadata = metadata.m7634EcrQTnpuWeUzy(m12581jtfZsNJMlC(parsableByteArray, iM8264jtfZsNJMlC + iM8268zyhKqkFVOX));
            } else if (iM8268zyhKqkFVOX2 == 1936553057) {
                parsableByteArray.m8246x6428a58a(iM8264jtfZsNJMlC);
                metadata = metadata.m7634EcrQTnpuWeUzy(SmtaAtomUtil.m12696EcrQTnpuWeUzy(parsableByteArray, iM8264jtfZsNJMlC + iM8268zyhKqkFVOX));
            } else if (iM8268zyhKqkFVOX2 == -1451722374) {
                metadata = metadata.m7634EcrQTnpuWeUzy(m12553lCixm(parsableByteArray));
            }
            parsableByteArray.m8246x6428a58a(iM8264jtfZsNJMlC + iM8268zyhKqkFVOX);
        }
        return metadata;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public static Metadata m12573zyhKq(ParsableByteArray parsableByteArray, int i) {
        parsableByteArray.m8261ixm(8);
        ArrayList arrayList = new ArrayList();
        while (parsableByteArray.m8264jtfZsNJMlC() < i) {
            Metadata.Entry entryM12652ixm = MetadataUtil.m12652ixm(parsableByteArray);
            if (entryM12652ixm != null) {
                arrayList.add(entryM12652ixm);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new Metadata(arrayList);
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public static StsdData m12574AaYbLdHgwGPDjtfZ(ParsableByteArray parsableByteArray, int i, int i2, String str, DrmInitData drmInitData, boolean z) throws ParserException {
        parsableByteArray.m8246x6428a58a(12);
        int iM8268zyhKqkFVOX = parsableByteArray.m8268zyhKqkFVOX();
        StsdData stsdData = new StsdData(iM8268zyhKqkFVOX);
        int i3 = 0;
        while (i3 < iM8268zyhKqkFVOX) {
            int iM8264jtfZsNJMlC = parsableByteArray.m8264jtfZsNJMlC();
            int iM8268zyhKqkFVOX2 = parsableByteArray.m8268zyhKqkFVOX();
            ExtractorUtil.m12130zyhKqkFVOX(iM8268zyhKqkFVOX2 > 0, "childAtomSize must be positive");
            int iM8268zyhKqkFVOX3 = parsableByteArray.m8268zyhKqkFVOX();
            if (iM8268zyhKqkFVOX3 == 1635148593 || iM8268zyhKqkFVOX3 == 1635148595 || iM8268zyhKqkFVOX3 == 1701733238 || iM8268zyhKqkFVOX3 == 1831958048 || iM8268zyhKqkFVOX3 == 1836070006 || iM8268zyhKqkFVOX3 == 1752589105 || iM8268zyhKqkFVOX3 == 1751479857 || iM8268zyhKqkFVOX3 == 1932670515 || iM8268zyhKqkFVOX3 == 1211250227 || iM8268zyhKqkFVOX3 == 1987063864 || iM8268zyhKqkFVOX3 == 1987063865 || iM8268zyhKqkFVOX3 == 1635135537 || iM8268zyhKqkFVOX3 == 1685479798 || iM8268zyhKqkFVOX3 == 1685479729 || iM8268zyhKqkFVOX3 == 1685481573 || iM8268zyhKqkFVOX3 == 1685481521) {
                StsdData stsdData2 = stsdData;
                int i4 = i3;
                m12560zyhKqkFVO(parsableByteArray, iM8268zyhKqkFVOX3, iM8264jtfZsNJMlC, iM8268zyhKqkFVOX2, i, i2, drmInitData, stsdData2, i4);
                stsdData = stsdData2;
                i3 = i4;
            } else if (iM8268zyhKqkFVOX3 == 1836069985 || iM8268zyhKqkFVOX3 == 1701733217 || iM8268zyhKqkFVOX3 == 1633889587 || iM8268zyhKqkFVOX3 == 1700998451 || iM8268zyhKqkFVOX3 == 1633889588 || iM8268zyhKqkFVOX3 == 1835823201 || iM8268zyhKqkFVOX3 == 1685353315 || iM8268zyhKqkFVOX3 == 1685353317 || iM8268zyhKqkFVOX3 == 1685353320 || iM8268zyhKqkFVOX3 == 1685353324 || iM8268zyhKqkFVOX3 == 1685353336 || iM8268zyhKqkFVOX3 == 1935764850 || iM8268zyhKqkFVOX3 == 1935767394 || iM8268zyhKqkFVOX3 == 1819304813 || iM8268zyhKqkFVOX3 == 1936684916 || iM8268zyhKqkFVOX3 == 1953984371 || iM8268zyhKqkFVOX3 == 778924082 || iM8268zyhKqkFVOX3 == 778924083 || iM8268zyhKqkFVOX3 == 1835557169 || iM8268zyhKqkFVOX3 == 1835560241 || iM8268zyhKqkFVOX3 == 1634492771 || iM8268zyhKqkFVOX3 == 1634492791 || iM8268zyhKqkFVOX3 == 1970037111 || iM8268zyhKqkFVOX3 == 1332770163 || iM8268zyhKqkFVOX3 == 1716281667) {
                StsdData stsdData3 = stsdData;
                m12577qkFVOXoBRSAaY(parsableByteArray, iM8268zyhKqkFVOX3, iM8264jtfZsNJMlC, iM8268zyhKqkFVOX2, i, str, z, drmInitData, stsdData3, i3);
                stsdData = stsdData3;
            } else if (iM8268zyhKqkFVOX3 == 1414810956 || iM8268zyhKqkFVOX3 == 1954034535 || iM8268zyhKqkFVOX3 == 2004251764 || iM8268zyhKqkFVOX3 == 1937010800 || iM8268zyhKqkFVOX3 == 1664495672) {
                m12582hKqkFVOX(parsableByteArray, iM8268zyhKqkFVOX3, iM8264jtfZsNJMlC, iM8268zyhKqkFVOX2, i, str, stsdData);
            } else if (iM8268zyhKqkFVOX3 == 1835365492) {
                m12579zyhKqkFVOX(parsableByteArray, iM8268zyhKqkFVOX3, iM8264jtfZsNJMlC, i, stsdData);
            } else if (iM8268zyhKqkFVOX3 == 1667329389) {
                stsdData.f12397EcrQTnpuWeUzy = new Format.Builder().m7463YbLdHgwG(i).m7450AaYbLdH("application/x-camera-motion").m7454eUzyhK();
            }
            parsableByteArray.m8246x6428a58a(iM8264jtfZsNJMlC + iM8268zyhKqkFVOX2);
            i3++;
        }
        return stsdData;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static void m12575jtfZsNJMlC(ParsableByteArray parsableByteArray) {
        int iM8264jtfZsNJMlC = parsableByteArray.m8264jtfZsNJMlC();
        parsableByteArray.m8261ixm(4);
        if (parsableByteArray.m8268zyhKqkFVOX() != 1751411826) {
            iM8264jtfZsNJMlC += 4;
        }
        parsableByteArray.m8246x6428a58a(iM8264jtfZsNJMlC);
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public static TrackEncryptionBox m12576xm(ParsableByteArray parsableByteArray, int i, int i2, String str) {
        int i3;
        int i4;
        int i5 = i + 8;
        while (true) {
            byte[] bArr = null;
            if (i5 - i >= i2) {
                return null;
            }
            parsableByteArray.m8246x6428a58a(i5);
            int iM8268zyhKqkFVOX = parsableByteArray.m8268zyhKqkFVOX();
            if (parsableByteArray.m8268zyhKqkFVOX() == 1952804451) {
                int iM12545ixm = Atom.m12545ixm(parsableByteArray.m8268zyhKqkFVOX());
                parsableByteArray.m8261ixm(1);
                if (iM12545ixm == 0) {
                    parsableByteArray.m8261ixm(1);
                    i4 = 0;
                    i3 = 0;
                } else {
                    int iM8236EcrQTnpuWeU = parsableByteArray.m8236EcrQTnpuWeU();
                    i3 = iM8236EcrQTnpuWeU & 15;
                    i4 = (iM8236EcrQTnpuWeU & 240) >> 4;
                }
                boolean z = parsableByteArray.m8236EcrQTnpuWeU() == 1;
                int iM8236EcrQTnpuWeU2 = parsableByteArray.m8236EcrQTnpuWeU();
                byte[] bArr2 = new byte[16];
                parsableByteArray.m8227DjtfZs(bArr2, 0, 16);
                if (z && iM8236EcrQTnpuWeU2 == 0) {
                    int iM8236EcrQTnpuWeU3 = parsableByteArray.m8236EcrQTnpuWeU();
                    bArr = new byte[iM8236EcrQTnpuWeU3];
                    parsableByteArray.m8227DjtfZs(bArr, 0, iM8236EcrQTnpuWeU3);
                }
                return new TrackEncryptionBox(z, str, iM8236EcrQTnpuWeU2, bArr2, i4, i3, bArr);
            }
            i5 += iM8268zyhKqkFVOX;
        }
    }

    /* JADX WARN: Code duplicated, block: B:131:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:133:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:135:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:138:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:140:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:141:0x0208  */
    /* JADX WARN: Code duplicated, block: B:144:0x0226  */
    /* JADX WARN: Code duplicated, block: B:146:0x022c  */
    /* JADX WARN: Code duplicated, block: B:150:0x0246  */
    /* JADX WARN: Code duplicated, block: B:152:0x024b  */
    /* JADX WARN: Code duplicated, block: B:154:0x0256  */
    /* JADX WARN: Code duplicated, block: B:156:0x0260  */
    /* JADX WARN: Code duplicated, block: B:157:0x0265  */
    /* JADX WARN: Code duplicated, block: B:158:0x0270  */
    /* JADX WARN: Code duplicated, block: B:163:0x027e  */
    /* JADX WARN: Code duplicated, block: B:198:0x03c0  */
    /* JADX WARN: Code duplicated, block: B:200:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:202:0x03ca  */
    /* JADX WARN: Code duplicated, block: B:204:0x03d8  */
    /* JADX WARN: Code duplicated, block: B:206:0x03e0  */
    /* JADX WARN: Code duplicated, block: B:207:0x03e5  */
    /* JADX WARN: Code duplicated, block: B:209:0x03ed  */
    /* JADX WARN: Code duplicated, block: B:227:0x03fd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:228:0x03fd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x0097  */
    /* JADX WARN: Code duplicated, block: B:88:0x0147  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static void m12577qkFVOXoBRSAaY(ParsableByteArray parsableByteArray, int i, int i2, int i3, int i4, String str, boolean z, DrmInitData drmInitData, StsdData stsdData, int i5) throws ParserException {
        int iM8233OXoBRS;
        int i6;
        int i7;
        int iM8233OXoBRS2;
        int iM8252Cixm;
        int iM8268zyhKqkFVOX;
        int i8;
        String str2;
        String str3;
        int i9;
        String str4;
        List listM22172hKqkFVOX;
        String str5;
        EsdsData esdsDataM12571YbLdHgwGPDjtfZsN;
        int iM8268zyhKqkFVOX2;
        boolean z2;
        int iM8268zyhKqkFVOX3;
        String str6;
        int iM12554RSAaYb;
        byte[] bArr;
        char c;
        int iM8236EcrQTnpuWeU;
        byte[] bArr2;
        int iM8236EcrQTnpuWeU2;
        String str7;
        byte[] bArr3;
        int i10;
        TnpuWeUzyhK tnpuWeUzyhKM22161VOXoBRSAa;
        int i11 = i3;
        DrmInitData drmInitDataM7375ixm = drmInitData;
        parsableByteArray.m8246x6428a58a(i2 + 16);
        if (z) {
            iM8233OXoBRS = parsableByteArray.m8233OXoBRS();
            parsableByteArray.m8261ixm(6);
        } else {
            parsableByteArray.m8261ixm(8);
            iM8233OXoBRS = 0;
        }
        if (iM8233OXoBRS == 0 || iM8233OXoBRS == 1) {
            i6 = 2;
            i7 = 0;
            iM8233OXoBRS2 = parsableByteArray.m8233OXoBRS();
            parsableByteArray.m8261ixm(6);
            iM8252Cixm = parsableByteArray.m8252Cixm();
            parsableByteArray.m8246x6428a58a(parsableByteArray.m8264jtfZsNJMlC() - 4);
            iM8268zyhKqkFVOX = parsableByteArray.m8268zyhKqkFVOX();
            if (iM8233OXoBRS == 1) {
                parsableByteArray.m8261ixm(16);
            }
            i8 = -1;
        } else {
            if (iM8233OXoBRS != 2) {
                return;
            }
            parsableByteArray.m8261ixm(16);
            i7 = 0;
            iM8252Cixm = (int) Math.round(parsableByteArray.m8249RSAaYbLdHgwGP());
            iM8233OXoBRS2 = parsableByteArray.m8247OXoBRSAa();
            parsableByteArray.m8261ixm(4);
            int iM8247OXoBRSAa = parsableByteArray.m8247OXoBRSAa();
            int iM8247OXoBRSAa2 = parsableByteArray.m8247OXoBRSAa();
            boolean z3 = (iM8247OXoBRSAa2 & 1) != 0;
            boolean z4 = (iM8247OXoBRSAa2 & 2) != 0;
            i6 = 2;
            if (z3) {
                if (iM8247OXoBRSAa == 32) {
                    i8 = 4;
                } else {
                    i8 = -1;
                }
            } else if (iM8247OXoBRSAa == 8) {
                i8 = 3;
            } else if (iM8247OXoBRSAa == 16) {
                i8 = z4 ? 268435456 : 2;
            } else if (iM8247OXoBRSAa == 24) {
                i8 = z4 ? 1342177280 : 21;
            } else if (iM8247OXoBRSAa == 32) {
                i8 = z4 ? 1610612736 : 22;
            } else {
                i8 = -1;
            }
            parsableByteArray.m8261ixm(8);
            iM8268zyhKqkFVOX = 0;
        }
        int iM8264jtfZsNJMlC = parsableByteArray.m8264jtfZsNJMlC();
        int iIntValue = i;
        if (iIntValue == 1701733217) {
            Pair pairM12561lCixm = m12561lCixm(parsableByteArray, i2, i11);
            if (pairM12561lCixm != null) {
                iIntValue = ((Integer) pairM12561lCixm.first).intValue();
                drmInitDataM7375ixm = drmInitDataM7375ixm == null ? null : drmInitDataM7375ixm.m7375ixm(((TrackEncryptionBox) pairM12561lCixm.second).f12540EcrQTnpuWeUzy);
                stsdData.f12400zyhKqkFVOX[i5] = (TrackEncryptionBox) pairM12561lCixm.second;
            }
            parsableByteArray.m8246x6428a58a(iM8264jtfZsNJMlC);
        }
        String str8 = "audio/mhm1";
        if (iIntValue == 1633889587) {
            str2 = "audio/ac3";
        } else if (iIntValue == 1700998451) {
            str2 = "audio/eac3";
        } else if (iIntValue == 1633889588) {
            str2 = wOsbJFEvz.oRSPuTCBfv;
        } else if (iIntValue == 1685353315) {
            str2 = "audio/vnd.dts";
        } else if (iIntValue == 1685353320 || iIntValue == 1685353324) {
            str2 = "audio/vnd.dts.hd";
        } else if (iIntValue == 1685353317) {
            str2 = "audio/vnd.dts.hd;profile=lbr";
        } else if (iIntValue == 1685353336) {
            str2 = "audio/vnd.dts.uhd;profile=p2";
        } else if (iIntValue == 1935764850) {
            str2 = "audio/3gpp";
        } else {
            if (iIntValue != 1935767394) {
                str3 = "audio/raw";
                if (iIntValue == 1936684916) {
                    i9 = i6;
                } else if (iIntValue == 1953984371) {
                    i9 = 268435456;
                } else if (iIntValue == 1819304813) {
                    if (i8 == -1) {
                        i9 = i6;
                    } else {
                        i9 = i8;
                    }
                } else if (iIntValue == 778924082 || iIntValue == 778924083) {
                    str2 = "audio/mpeg";
                } else if (iIntValue == 1835557169) {
                    str2 = "audio/mha1";
                } else if (iIntValue == 1835560241) {
                    i9 = i8;
                    str3 = "audio/mhm1";
                } else if (iIntValue == 1634492771) {
                    str2 = "audio/alac";
                } else if (iIntValue == 1634492791) {
                    str2 = "audio/g711-alaw";
                } else if (iIntValue == 1970037111) {
                    str2 = "audio/g711-mlaw";
                } else if (iIntValue == 1332770163) {
                    str2 = "audio/opus";
                } else if (iIntValue == 1716281667) {
                    str2 = "audio/flac";
                } else if (iIntValue == 1835823201) {
                    str2 = "audio/true-hd";
                } else {
                    i9 = i8;
                    str3 = null;
                }
                str4 = str3;
                listM22172hKqkFVOX = null;
                str5 = null;
                esdsDataM12571YbLdHgwGPDjtfZsN = null;
                while (iM8264jtfZsNJMlC - i2 < i11) {
                    parsableByteArray.m8246x6428a58a(iM8264jtfZsNJMlC);
                    iM8268zyhKqkFVOX2 = parsableByteArray.m8268zyhKqkFVOX();
                    if (iM8268zyhKqkFVOX2 > 0) {
                        z2 = 1;
                    } else {
                        z2 = i7;
                    }
                    int i12 = i9;
                    ExtractorUtil.m12130zyhKqkFVOX(z2, "childAtomSize must be positive");
                    iM8268zyhKqkFVOX3 = parsableByteArray.m8268zyhKqkFVOX();
                    if (iM8268zyhKqkFVOX3 == 1835557187) {
                        parsableByteArray.m8246x6428a58a(iM8264jtfZsNJMlC + 8);
                        parsableByteArray.m8261ixm(1);
                        iM8236EcrQTnpuWeU2 = parsableByteArray.m8236EcrQTnpuWeU();
                        parsableByteArray.m8261ixm(1);
                        if (Objects.equals(str4, str8)) {
                            Object[] objArr = new Object[1];
                            objArr[i7] = Integer.valueOf(iM8236EcrQTnpuWeU2);
                            str7 = String.format("mhm1.%02X", objArr);
                        } else {
                            Object[] objArr2 = new Object[1];
                            objArr2[i7] = Integer.valueOf(iM8236EcrQTnpuWeU2);
                            str7 = String.format("mha1.%02X", objArr2);
                        }
                        int iM8233OXoBRS3 = parsableByteArray.m8233OXoBRS();
                        bArr3 = new byte[iM8233OXoBRS3];
                        String str9 = str7;
                        i10 = i7;
                        parsableByteArray.m8227DjtfZs(bArr3, i10, iM8233OXoBRS3);
                        if (listM22172hKqkFVOX == null) {
                            tnpuWeUzyhKM22161VOXoBRSAa = TnpuWeUzyhK.m22172hKqkFVOX(bArr3);
                        } else {
                            tnpuWeUzyhKM22161VOXoBRSAa = TnpuWeUzyhK.m22161VOXoBRSAa(bArr3, (byte[]) listM22172hKqkFVOX.get(i10));
                        }
                        listM22172hKqkFVOX = tnpuWeUzyhKM22161VOXoBRSAa;
                        str5 = str9;
                    } else {
                        if (iM8268zyhKqkFVOX3 == 1835557200) {
                            parsableByteArray.m8246x6428a58a(iM8264jtfZsNJMlC + 8);
                            iM8236EcrQTnpuWeU = parsableByteArray.m8236EcrQTnpuWeU();
                            if (iM8236EcrQTnpuWeU > 0) {
                                bArr2 = new byte[iM8236EcrQTnpuWeU];
                                str6 = str8;
                                parsableByteArray.m8227DjtfZs(bArr2, 0, iM8236EcrQTnpuWeU);
                                if (listM22172hKqkFVOX == null) {
                                    listM22172hKqkFVOX = TnpuWeUzyhK.m22172hKqkFVOX(bArr2);
                                } else {
                                    listM22172hKqkFVOX = TnpuWeUzyhK.m22161VOXoBRSAa((byte[]) listM22172hKqkFVOX.get(0), bArr2);
                                }
                            }
                        } else {
                            str6 = str8;
                            if (iM8268zyhKqkFVOX3 != 1702061171 || (z && iM8268zyhKqkFVOX3 == 2002876005)) {
                                i7 = 0;
                                if (iM8268zyhKqkFVOX3 == 1702061171) {
                                    iM12554RSAaYb = iM8264jtfZsNJMlC;
                                } else {
                                    iM12554RSAaYb = m12554RSAaYb(parsableByteArray, 1702061171, iM8264jtfZsNJMlC, iM8268zyhKqkFVOX2);
                                }
                                if (iM12554RSAaYb != -1) {
                                    esdsDataM12571YbLdHgwGPDjtfZsN = m12571YbLdHgwGPDjtfZsN(parsableByteArray, iM12554RSAaYb);
                                    str4 = esdsDataM12571YbLdHgwGPDjtfZsN.f12396zyhKqkFVOX;
                                    bArr = esdsDataM12571YbLdHgwGPDjtfZsN.f12393EcrQTnpuWeUzy;
                                    if (bArr != null) {
                                        if ("audio/vorbis".equals(str4)) {
                                            listM22172hKqkFVOX = VorbisUtil.m12218oBRSAaY(bArr);
                                        } else {
                                            if ("audio/mp4a-latm".equals(str4)) {
                                                AacUtil.Config configM12015oBRSAaY = AacUtil.m12015oBRSAaY(bArr);
                                                int i13 = configM12015oBRSAaY.f11698zyhKqkFVOX;
                                                int i14 = configM12015oBRSAaY.f11696EcrQTnpuWeUzy;
                                                str5 = configM12015oBRSAaY.f11697ixm;
                                                iM8252Cixm = i13;
                                                iM8233OXoBRS2 = i14;
                                            }
                                            listM22172hKqkFVOX = TnpuWeUzyhK.m22172hKqkFVOX(bArr);
                                        }
                                    }
                                }
                            } else {
                                if (iM8268zyhKqkFVOX3 == 1684103987) {
                                    parsableByteArray.m8246x6428a58a(iM8264jtfZsNJMlC + 8);
                                    stsdData.f12397EcrQTnpuWeUzy = Ac3Util.m12017RSAaYb(parsableByteArray, Integer.toString(i4), str, drmInitDataM7375ixm);
                                } else if (iM8268zyhKqkFVOX3 == 1684366131) {
                                    parsableByteArray.m8246x6428a58a(iM8264jtfZsNJMlC + 8);
                                    stsdData.f12397EcrQTnpuWeUzy = Ac3Util.m12021puWeUzyhK(parsableByteArray, Integer.toString(i4), str, drmInitDataM7375ixm);
                                } else if (iM8268zyhKqkFVOX3 == 1684103988) {
                                    parsableByteArray.m8246x6428a58a(iM8264jtfZsNJMlC + 8);
                                    stsdData.f12397EcrQTnpuWeUzy = Ac4Util.m12026EcrQTnpuWeUzy(parsableByteArray, Integer.toString(i4), str, drmInitDataM7375ixm);
                                } else if (iM8268zyhKqkFVOX3 == 1684892784) {
                                    if (iM8268zyhKqkFVOX <= 0) {
                                        throw ParserException.m7662zyhKqkFVOX("Invalid sample rate for Dolby TrueHD MLP stream: " + iM8268zyhKqkFVOX, null);
                                    }
                                    iM8252Cixm = iM8268zyhKqkFVOX;
                                    iM8233OXoBRS2 = i6;
                                } else if (iM8268zyhKqkFVOX3 == 1684305011 || iM8268zyhKqkFVOX3 == 1969517683) {
                                    c = 24931;
                                    i7 = 0;
                                    stsdData.f12397EcrQTnpuWeUzy = new Format.Builder().m7463YbLdHgwG(i4).m7450AaYbLdH(str4).m7449OXoBRS(iM8233OXoBRS2).m7476oBRSAaYb(iM8252Cixm).m7456x6428a58a(drmInitDataM7375ixm).m7455SAaYbLdH(str).m7454eUzyhK();
                                } else if (iM8268zyhKqkFVOX3 == 1682927731) {
                                    int i15 = iM8268zyhKqkFVOX2 - 8;
                                    byte[] bArr4 = f12383zyhKqkFVOX;
                                    byte[] bArrCopyOf = Arrays.copyOf(bArr4, bArr4.length + i15);
                                    parsableByteArray.m8246x6428a58a(iM8264jtfZsNJMlC + 8);
                                    parsableByteArray.m8227DjtfZs(bArrCopyOf, bArr4.length, i15);
                                    listM22172hKqkFVOX = OpusUtil.m12188zyhKqkFVOX(bArrCopyOf);
                                } else if (iM8268zyhKqkFVOX3 == 1684425825) {
                                    byte[] bArr5 = new byte[iM8268zyhKqkFVOX2 - 8];
                                    bArr5[0] = 102;
                                    bArr5[1] = 76;
                                    bArr5[i6] = 97;
                                    bArr5[3] = 67;
                                    parsableByteArray.m8246x6428a58a(iM8264jtfZsNJMlC + 12);
                                    parsableByteArray.m8227DjtfZs(bArr5, 4, iM8268zyhKqkFVOX2 - 12);
                                    listM22172hKqkFVOX = TnpuWeUzyhK.m22172hKqkFVOX(bArr5);
                                    i7 = 0;
                                } else {
                                    c = 24931;
                                    if (iM8268zyhKqkFVOX3 == 1634492771) {
                                        int i16 = iM8268zyhKqkFVOX2 - 12;
                                        byte[] bArr6 = new byte[i16];
                                        parsableByteArray.m8246x6428a58a(iM8264jtfZsNJMlC + 12);
                                        parsableByteArray.m8227DjtfZs(bArr6, 0, i16);
                                        Pair pairM8085oBRSAaY = CodecSpecificDataUtil.m8085oBRSAaY(bArr6);
                                        int iIntValue2 = ((Integer) pairM8085oBRSAaY.first).intValue();
                                        int iIntValue3 = ((Integer) pairM8085oBRSAaY.second).intValue();
                                        listM22172hKqkFVOX = TnpuWeUzyhK.m22172hKqkFVOX(bArr6);
                                        iM8252Cixm = iIntValue2;
                                        i7 = 0;
                                        iM8233OXoBRS2 = iIntValue3;
                                    } else {
                                        i7 = 0;
                                    }
                                }
                                c = 24931;
                                i7 = 0;
                            }
                            iM8264jtfZsNJMlC += iM8268zyhKqkFVOX2;
                            i11 = i3;
                            i9 = i12;
                            str8 = str6;
                        }
                        i7 = 0;
                        iM8264jtfZsNJMlC += iM8268zyhKqkFVOX2;
                        i11 = i3;
                        i9 = i12;
                        str8 = str6;
                    }
                    str6 = str8;
                    i7 = 0;
                    iM8264jtfZsNJMlC += iM8268zyhKqkFVOX2;
                    i11 = i3;
                    i9 = i12;
                    str8 = str6;
                }
                int i17 = i9;
                if (stsdData.f12397EcrQTnpuWeUzy == null || str4 == null) {
                }
                Format.Builder builderM7455SAaYbLdH = new Format.Builder().m7463YbLdHgwG(i4).m7450AaYbLdH(str4).m7447xb13f1487(str5).m7449OXoBRS(iM8233OXoBRS2).m7476oBRSAaYb(iM8252Cixm).m7453kFVOXoBRSAaY(i17).m7445(listM22172hKqkFVOX).m7456x6428a58a(drmInitDataM7375ixm).m7455SAaYbLdH(str);
                if (esdsDataM12571YbLdHgwGPDjtfZsN != null) {
                    builderM7455SAaYbLdH.m7465YbLdHgw(Q.m18591DjtfZs(esdsDataM12571YbLdHgwGPDjtfZsN.f12395ixm)).m7470JMlC(Q.m18591DjtfZs(esdsDataM12571YbLdHgwGPDjtfZsN.f12394RSAaYb));
                }
                stsdData.f12397EcrQTnpuWeUzy = builderM7455SAaYbLdH.m7454eUzyhK();
                return;
            }
            str2 = "audio/amr-wb";
        }
        str3 = str2;
        i9 = i8;
        str4 = str3;
        listM22172hKqkFVOX = null;
        str5 = null;
        esdsDataM12571YbLdHgwGPDjtfZsN = null;
        while (iM8264jtfZsNJMlC - i2 < i11) {
            parsableByteArray.m8246x6428a58a(iM8264jtfZsNJMlC);
            iM8268zyhKqkFVOX2 = parsableByteArray.m8268zyhKqkFVOX();
            if (iM8268zyhKqkFVOX2 > 0) {
                z2 = 1;
            } else {
                z2 = i7;
            }
            int i18 = i9;
            ExtractorUtil.m12130zyhKqkFVOX(z2, "childAtomSize must be positive");
            iM8268zyhKqkFVOX3 = parsableByteArray.m8268zyhKqkFVOX();
            if (iM8268zyhKqkFVOX3 == 1835557187) {
                parsableByteArray.m8246x6428a58a(iM8264jtfZsNJMlC + 8);
                parsableByteArray.m8261ixm(1);
                iM8236EcrQTnpuWeU2 = parsableByteArray.m8236EcrQTnpuWeU();
                parsableByteArray.m8261ixm(1);
                if (Objects.equals(str4, str8)) {
                    Object[] objArr3 = new Object[1];
                    objArr3[i7] = Integer.valueOf(iM8236EcrQTnpuWeU2);
                    str7 = String.format("mhm1.%02X", objArr3);
                } else {
                    Object[] objArr4 = new Object[1];
                    objArr4[i7] = Integer.valueOf(iM8236EcrQTnpuWeU2);
                    str7 = String.format("mha1.%02X", objArr4);
                }
                int iM8233OXoBRS4 = parsableByteArray.m8233OXoBRS();
                bArr3 = new byte[iM8233OXoBRS4];
                String str10 = str7;
                i10 = i7;
                parsableByteArray.m8227DjtfZs(bArr3, i10, iM8233OXoBRS4);
                if (listM22172hKqkFVOX == null) {
                    tnpuWeUzyhKM22161VOXoBRSAa = TnpuWeUzyhK.m22172hKqkFVOX(bArr3);
                } else {
                    tnpuWeUzyhKM22161VOXoBRSAa = TnpuWeUzyhK.m22161VOXoBRSAa(bArr3, (byte[]) listM22172hKqkFVOX.get(i10));
                }
                listM22172hKqkFVOX = tnpuWeUzyhKM22161VOXoBRSAa;
                str5 = str10;
            } else {
                if (iM8268zyhKqkFVOX3 == 1835557200) {
                    parsableByteArray.m8246x6428a58a(iM8264jtfZsNJMlC + 8);
                    iM8236EcrQTnpuWeU = parsableByteArray.m8236EcrQTnpuWeU();
                    if (iM8236EcrQTnpuWeU > 0) {
                        bArr2 = new byte[iM8236EcrQTnpuWeU];
                        str6 = str8;
                        parsableByteArray.m8227DjtfZs(bArr2, 0, iM8236EcrQTnpuWeU);
                        if (listM22172hKqkFVOX == null) {
                            listM22172hKqkFVOX = TnpuWeUzyhK.m22172hKqkFVOX(bArr2);
                        } else {
                            listM22172hKqkFVOX = TnpuWeUzyhK.m22161VOXoBRSAa((byte[]) listM22172hKqkFVOX.get(0), bArr2);
                        }
                    }
                } else {
                    str6 = str8;
                    if (iM8268zyhKqkFVOX3 != 1702061171) {
                        i7 = 0;
                        if (iM8268zyhKqkFVOX3 == 1702061171) {
                            iM12554RSAaYb = iM8264jtfZsNJMlC;
                        } else {
                            iM12554RSAaYb = m12554RSAaYb(parsableByteArray, 1702061171, iM8264jtfZsNJMlC, iM8268zyhKqkFVOX2);
                        }
                        if (iM12554RSAaYb != -1) {
                            esdsDataM12571YbLdHgwGPDjtfZsN = m12571YbLdHgwGPDjtfZsN(parsableByteArray, iM12554RSAaYb);
                            str4 = esdsDataM12571YbLdHgwGPDjtfZsN.f12396zyhKqkFVOX;
                            bArr = esdsDataM12571YbLdHgwGPDjtfZsN.f12393EcrQTnpuWeUzy;
                            if (bArr != null) {
                                if ("audio/vorbis".equals(str4)) {
                                    listM22172hKqkFVOX = VorbisUtil.m12218oBRSAaY(bArr);
                                } else {
                                    if ("audio/mp4a-latm".equals(str4)) {
                                        AacUtil.Config configM12015oBRSAaY2 = AacUtil.m12015oBRSAaY(bArr);
                                        int i19 = configM12015oBRSAaY2.f11698zyhKqkFVOX;
                                        int i110 = configM12015oBRSAaY2.f11696EcrQTnpuWeUzy;
                                        str5 = configM12015oBRSAaY2.f11697ixm;
                                        iM8252Cixm = i19;
                                        iM8233OXoBRS2 = i110;
                                    }
                                    listM22172hKqkFVOX = TnpuWeUzyhK.m22172hKqkFVOX(bArr);
                                }
                            }
                        }
                    } else {
                        i7 = 0;
                        if (iM8268zyhKqkFVOX3 == 1702061171) {
                            iM12554RSAaYb = iM8264jtfZsNJMlC;
                        } else {
                            iM12554RSAaYb = m12554RSAaYb(parsableByteArray, 1702061171, iM8264jtfZsNJMlC, iM8268zyhKqkFVOX2);
                        }
                        if (iM12554RSAaYb != -1) {
                            esdsDataM12571YbLdHgwGPDjtfZsN = m12571YbLdHgwGPDjtfZsN(parsableByteArray, iM12554RSAaYb);
                            str4 = esdsDataM12571YbLdHgwGPDjtfZsN.f12396zyhKqkFVOX;
                            bArr = esdsDataM12571YbLdHgwGPDjtfZsN.f12393EcrQTnpuWeUzy;
                            if (bArr != null) {
                                if ("audio/vorbis".equals(str4)) {
                                    listM22172hKqkFVOX = VorbisUtil.m12218oBRSAaY(bArr);
                                } else {
                                    if ("audio/mp4a-latm".equals(str4)) {
                                        AacUtil.Config configM12015oBRSAaY3 = AacUtil.m12015oBRSAaY(bArr);
                                        int i111 = configM12015oBRSAaY3.f11698zyhKqkFVOX;
                                        int i112 = configM12015oBRSAaY3.f11696EcrQTnpuWeUzy;
                                        str5 = configM12015oBRSAaY3.f11697ixm;
                                        iM8252Cixm = i111;
                                        iM8233OXoBRS2 = i112;
                                    }
                                    listM22172hKqkFVOX = TnpuWeUzyhK.m22172hKqkFVOX(bArr);
                                }
                            }
                        }
                    }
                    iM8264jtfZsNJMlC += iM8268zyhKqkFVOX2;
                    i11 = i3;
                    i9 = i18;
                    str8 = str6;
                }
                i7 = 0;
                iM8264jtfZsNJMlC += iM8268zyhKqkFVOX2;
                i11 = i3;
                i9 = i18;
                str8 = str6;
            }
            str6 = str8;
            i7 = 0;
            iM8264jtfZsNJMlC += iM8268zyhKqkFVOX2;
            i11 = i3;
            i9 = i18;
            str8 = str6;
        }
        int i113 = i9;
        if (stsdData.f12397EcrQTnpuWeUzy == null) {
        }
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public static Mp4TimestampData m12578OXoBRSAaYbL(ParsableByteArray parsableByteArray) {
        long jM8237VOXoBRSAa;
        long jM8237VOXoBRSAa2;
        parsableByteArray.m8246x6428a58a(8);
        if (Atom.m12545ixm(parsableByteArray.m8268zyhKqkFVOX()) == 0) {
            jM8237VOXoBRSAa = parsableByteArray.m8239XoBRSAaYbLdHgw();
            jM8237VOXoBRSAa2 = parsableByteArray.m8239XoBRSAaYbLdHgw();
        } else {
            jM8237VOXoBRSAa = parsableByteArray.m8237VOXoBRSAa();
            jM8237VOXoBRSAa2 = parsableByteArray.m8237VOXoBRSAa();
        }
        return new Mp4TimestampData(jM8237VOXoBRSAa, jM8237VOXoBRSAa2, parsableByteArray.m8239XoBRSAaYbLdHgw());
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public static void m12579zyhKqkFVOX(ParsableByteArray parsableByteArray, int i, int i2, int i3, StsdData stsdData) {
        parsableByteArray.m8246x6428a58a(i2 + 16);
        if (i == 1835365492) {
            parsableByteArray.m8238RSAaY();
            String strM8238RSAaY = parsableByteArray.m8238RSAaY();
            if (strM8238RSAaY != null) {
                stsdData.f12397EcrQTnpuWeUzy = new Format.Builder().m7463YbLdHgwG(i3).m7450AaYbLdH(strM8238RSAaY).m7454eUzyhK();
            }
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static int m12580oBRSAaY(int i) {
        if (i == 1936684398) {
            return 1;
        }
        if (i == 1986618469) {
            return 2;
        }
        if (i == 1952807028 || i == 1935832172 || i == 1937072756 || i == 1668047728) {
            return 3;
        }
        return i == 1835365473 ? 5 : -1;
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public static Metadata m12581jtfZsNJMlC(ParsableByteArray parsableByteArray, int i) {
        parsableByteArray.m8261ixm(8);
        m12575jtfZsNJMlC(parsableByteArray);
        while (parsableByteArray.m8264jtfZsNJMlC() < i) {
            int iM8264jtfZsNJMlC = parsableByteArray.m8264jtfZsNJMlC();
            int iM8268zyhKqkFVOX = parsableByteArray.m8268zyhKqkFVOX();
            if (parsableByteArray.m8268zyhKqkFVOX() == 1768715124) {
                parsableByteArray.m8246x6428a58a(iM8264jtfZsNJMlC);
                return m12573zyhKq(parsableByteArray, iM8264jtfZsNJMlC + iM8268zyhKqkFVOX);
            }
            parsableByteArray.m8246x6428a58a(iM8264jtfZsNJMlC + iM8268zyhKqkFVOX);
        }
        return null;
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public static void m12582hKqkFVOX(ParsableByteArray parsableByteArray, int i, int i2, int i3, int i4, String str, StsdData stsdData) {
        parsableByteArray.m8246x6428a58a(i2 + 16);
        String str2 = "application/ttml+xml";
        TnpuWeUzyhK tnpuWeUzyhKM22172hKqkFVOX = null;
        long j = Long.MAX_VALUE;
        if (i != 1414810956) {
            if (i == 1954034535) {
                int i5 = i3 - 16;
                byte[] bArr = new byte[i5];
                parsableByteArray.m8227DjtfZs(bArr, 0, i5);
                tnpuWeUzyhKM22172hKqkFVOX = TnpuWeUzyhK.m22172hKqkFVOX(bArr);
                str2 = "application/x-quicktime-tx3g";
            } else if (i == 2004251764) {
                str2 = "application/x-mp4-vtt";
            } else if (i == 1937010800) {
                j = 0;
            } else {
                if (i != 1664495672) {
                    throw new IllegalStateException();
                }
                stsdData.f12398RSAaYb = 1;
                str2 = "application/x-mp4-cea-608";
            }
        }
        stsdData.f12397EcrQTnpuWeUzy = new Format.Builder().m7463YbLdHgwG(i4).m7450AaYbLdH(str2).m7455SAaYbLdH(str).m7443fZsNJMlCixm(j).m7445(tnpuWeUzyhKM22172hKqkFVOX).m7454eUzyhK();
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static ColorInfo m12569puWeUzyhK(ParsableByteArray parsableByteArray) {
        ColorInfo.Builder builder = new ColorInfo.Builder();
        ParsableBitArray parsableBitArray = new ParsableBitArray(parsableByteArray.m8269oBRSAaY());
        parsableBitArray.m8211EcrQTnpuWeU(parsableByteArray.m8264jtfZsNJMlC() * 8);
        parsableBitArray.m8213DjtfZsNJMl(1);
        int iM8217puWeUzyhK = parsableBitArray.m8217puWeUzyhK(3);
        parsableBitArray.m8223OXoBRSAaYbL(6);
        boolean zM8222qkFVOXoBRSAaY = parsableBitArray.m8222qkFVOXoBRSAaY();
        boolean zM8222qkFVOXoBRSAaY2 = parsableBitArray.m8222qkFVOXoBRSAaY();
        if (iM8217puWeUzyhK == 2 && zM8222qkFVOXoBRSAaY) {
            builder.m7364qkFVOXoBRSAaY(zM8222qkFVOXoBRSAaY2 ? 12 : 10);
            builder.m7359EcrQTnpuWeUzy(zM8222qkFVOXoBRSAaY2 ? 12 : 10);
        } else if (iM8217puWeUzyhK <= 2) {
            builder.m7364qkFVOXoBRSAaY(zM8222qkFVOXoBRSAaY ? 10 : 8);
            builder.m7359EcrQTnpuWeUzy(zM8222qkFVOXoBRSAaY ? 10 : 8);
        }
        parsableBitArray.m8223OXoBRSAaYbL(13);
        parsableBitArray.m8224zyhKqkFVOX();
        int iM8217puWeUzyhK2 = parsableBitArray.m8217puWeUzyhK(4);
        if (iM8217puWeUzyhK2 != 1) {
            Log.m8168jtfZsNJMlC("AtomParsers", "Unsupported obu_type: " + iM8217puWeUzyhK2);
            return builder.m7362zyhKqkFVOX();
        }
        if (parsableBitArray.m8222qkFVOXoBRSAaY()) {
            Log.m8168jtfZsNJMlC("AtomParsers", "Unsupported obu_extension_flag");
            return builder.m7362zyhKqkFVOX();
        }
        boolean zM8222qkFVOXoBRSAaY3 = parsableBitArray.m8222qkFVOXoBRSAaY();
        parsableBitArray.m8224zyhKqkFVOX();
        if (zM8222qkFVOXoBRSAaY3 && parsableBitArray.m8217puWeUzyhK(8) > 127) {
            Log.m8168jtfZsNJMlC("AtomParsers", "Excessive obu_size");
            return builder.m7362zyhKqkFVOX();
        }
        int iM8217puWeUzyhK3 = parsableBitArray.m8217puWeUzyhK(3);
        parsableBitArray.m8224zyhKqkFVOX();
        if (parsableBitArray.m8222qkFVOXoBRSAaY()) {
            Log.m8168jtfZsNJMlC("AtomParsers", NucPvexsjct.lzFtV);
            return builder.m7362zyhKqkFVOX();
        }
        if (parsableBitArray.m8222qkFVOXoBRSAaY()) {
            Log.m8168jtfZsNJMlC("AtomParsers", "Unsupported timing_info_present_flag");
            return builder.m7362zyhKqkFVOX();
        }
        if (parsableBitArray.m8222qkFVOXoBRSAaY()) {
            Log.m8168jtfZsNJMlC("AtomParsers", "Unsupported initial_display_delay_present_flag");
            return builder.m7362zyhKqkFVOX();
        }
        int iM8217puWeUzyhK4 = parsableBitArray.m8217puWeUzyhK(5);
        boolean z = false;
        for (int i = 0; i <= iM8217puWeUzyhK4; i++) {
            parsableBitArray.m8223OXoBRSAaYbL(12);
            if (parsableBitArray.m8217puWeUzyhK(5) > 7) {
                parsableBitArray.m8224zyhKqkFVOX();
            }
        }
        int iM8217puWeUzyhK5 = parsableBitArray.m8217puWeUzyhK(4);
        int iM8217puWeUzyhK6 = parsableBitArray.m8217puWeUzyhK(4);
        parsableBitArray.m8223OXoBRSAaYbL(iM8217puWeUzyhK5 + 1);
        parsableBitArray.m8223OXoBRSAaYbL(iM8217puWeUzyhK6 + 1);
        if (parsableBitArray.m8222qkFVOXoBRSAaY()) {
            parsableBitArray.m8223OXoBRSAaYbL(7);
        }
        parsableBitArray.m8223OXoBRSAaYbL(7);
        boolean zM8222qkFVOXoBRSAaY4 = parsableBitArray.m8222qkFVOXoBRSAaY();
        if (zM8222qkFVOXoBRSAaY4) {
            parsableBitArray.m8223OXoBRSAaYbL(2);
        }
        if ((parsableBitArray.m8222qkFVOXoBRSAaY() ? 2 : parsableBitArray.m8217puWeUzyhK(1)) > 0 && !parsableBitArray.m8222qkFVOXoBRSAaY()) {
            parsableBitArray.m8223OXoBRSAaYbL(1);
        }
        if (zM8222qkFVOXoBRSAaY4) {
            parsableBitArray.m8223OXoBRSAaYbL(3);
        }
        parsableBitArray.m8223OXoBRSAaYbL(3);
        boolean zM8222qkFVOXoBRSAaY5 = parsableBitArray.m8222qkFVOXoBRSAaY();
        if (iM8217puWeUzyhK3 == 2 && zM8222qkFVOXoBRSAaY5) {
            parsableBitArray.m8224zyhKqkFVOX();
        }
        if (iM8217puWeUzyhK3 != 1 && parsableBitArray.m8222qkFVOXoBRSAaY()) {
            z = true;
        }
        if (parsableBitArray.m8222qkFVOXoBRSAaY()) {
            int iM8217puWeUzyhK7 = parsableBitArray.m8217puWeUzyhK(8);
            int iM8217puWeUzyhK8 = parsableBitArray.m8217puWeUzyhK(8);
            builder.m7360RSAaYb(ColorInfo.m7349fZsNJMl(iM8217puWeUzyhK7)).m7361ixm(((z || iM8217puWeUzyhK7 != 1 || iM8217puWeUzyhK8 != 13 || parsableBitArray.m8217puWeUzyhK(8) != 0) ? parsableBitArray.m8217puWeUzyhK(1) : 1) != 1 ? 2 : 1).m7365oBRSAaY(ColorInfo.m7352YbLdHgwGPDjtfZsN(iM8217puWeUzyhK8));
        }
        return builder.m7362zyhKqkFVOX();
    }
}
