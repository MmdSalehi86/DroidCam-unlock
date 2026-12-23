package androidx.media3.extractor.ogg;

import androidx.media3.common.Format;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.extractor.VorbisUtil;
import com.dev47apps.obsdroidcam.TnpuWeUzyhK;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
final class VorbisReader extends StreamReader {

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public boolean f12630EcrQTnpuWeU;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public int f12631RSAaYbLdHgwGP;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public VorbisSetup f12632zyhKq;

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public VorbisUtil.CommentHeader f12633OXoBRSAaYbL;

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public VorbisUtil.VorbisIdHeader f12634zyhKqkFVOX;

    public static final class VorbisSetup {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final VorbisUtil.CommentHeader f12635EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final VorbisUtil.Mode[] f12636RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final byte[] f12637ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final VorbisUtil.VorbisIdHeader f12638zyhKqkFVOX;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final int f12639oBRSAaY;

        public VorbisSetup(VorbisUtil.VorbisIdHeader vorbisIdHeader, VorbisUtil.CommentHeader commentHeader, byte[] bArr, VorbisUtil.Mode[] modeArr, int i) {
            this.f12638zyhKqkFVOX = vorbisIdHeader;
            this.f12635EcrQTnpuWeUzy = commentHeader;
            this.f12637ixm = bArr;
            this.f12636RSAaYb = modeArr;
            this.f12639oBRSAaY = i;
        }
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public static int m12756EcrQTnpuWeU(byte b, int i, int i2) {
        return (b >> i2) & (255 >>> (8 - i));
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public static int m12757RSAaYbLdHgwGP(byte b, VorbisSetup vorbisSetup) {
        return !vorbisSetup.f12636RSAaYb[m12756EcrQTnpuWeU(b, vorbisSetup.f12639oBRSAaY, 1)].f11909zyhKqkFVOX ? vorbisSetup.f12638zyhKqkFVOX.f11918qkFVOXoBRSAaY : vorbisSetup.f12638zyhKqkFVOX.f11915puWeUzyhK;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public static void m12758zyhKq(ParsableByteArray parsableByteArray, long j) {
        if (parsableByteArray.m8226EcrQTnpuWeUzy() < parsableByteArray.m8266qkFVOXoBRSAaY() + 4) {
            parsableByteArray.m8235zyhKq(Arrays.copyOf(parsableByteArray.m8269oBRSAaY(), parsableByteArray.m8266qkFVOXoBRSAaY() + 4));
        } else {
            parsableByteArray.m8271Cixm(parsableByteArray.m8266qkFVOXoBRSAaY() + 4);
        }
        byte[] bArrM8269oBRSAaY = parsableByteArray.m8269oBRSAaY();
        bArrM8269oBRSAaY[parsableByteArray.m8266qkFVOXoBRSAaY() - 4] = (byte) (j & 255);
        bArrM8269oBRSAaY[parsableByteArray.m8266qkFVOXoBRSAaY() - 3] = (byte) ((j >>> 8) & 255);
        bArrM8269oBRSAaY[parsableByteArray.m8266qkFVOXoBRSAaY() - 2] = (byte) ((j >>> 16) & 255);
        bArrM8269oBRSAaY[parsableByteArray.m8266qkFVOXoBRSAaY() - 1] = (byte) ((j >>> 24) & 255);
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public static boolean m12759OXoBRSAaYbL(ParsableByteArray parsableByteArray) {
        try {
            return VorbisUtil.m12209RSAaYbLdHgwGP(1, parsableByteArray, true);
        } catch (ParserException unused) {
            return false;
        }
    }

    @Override // androidx.media3.extractor.ogg.StreamReader
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public void mo12726DjtfZs(boolean z) {
        super.mo12726DjtfZs(z);
        if (z) {
            this.f12632zyhKq = null;
            this.f12634zyhKqkFVOX = null;
            this.f12633OXoBRSAaYbL = null;
        }
        this.f12631RSAaYbLdHgwGP = 0;
        this.f12630EcrQTnpuWeU = false;
    }

    @Override // androidx.media3.extractor.ogg.StreamReader
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public boolean mo12727puWeUzyhK(ParsableByteArray parsableByteArray, long j, StreamReader.SetupData setupData) throws ParserException {
        if (this.f12632zyhKq != null) {
            Assertions.m8066oBRSAaY(setupData.f12629zyhKqkFVOX);
            return false;
        }
        VorbisSetup vorbisSetupM12760zyhKqkFVOX = m12760zyhKqkFVOX(parsableByteArray);
        this.f12632zyhKq = vorbisSetupM12760zyhKqkFVOX;
        if (vorbisSetupM12760zyhKqkFVOX == null) {
            return true;
        }
        VorbisUtil.VorbisIdHeader vorbisIdHeader = vorbisSetupM12760zyhKqkFVOX.f12638zyhKqkFVOX;
        ArrayList arrayList = new ArrayList();
        arrayList.add(vorbisIdHeader.f11912fZsNJMl);
        arrayList.add(vorbisSetupM12760zyhKqkFVOX.f12637ixm);
        setupData.f12629zyhKqkFVOX = new Format.Builder().m7450AaYbLdH("audio/vorbis").m7465YbLdHgw(vorbisIdHeader.f11919oBRSAaY).m7470JMlC(vorbisIdHeader.f11911RSAaYb).m7449OXoBRS(vorbisIdHeader.f11910EcrQTnpuWeUzy).m7476oBRSAaYb(vorbisIdHeader.f11914ixm).m7445(arrayList).m7441RSAaYbLdHg(VorbisUtil.m12206RSAaYb(TnpuWeUzyhK.m22165ixm(vorbisSetupM12760zyhKqkFVOX.f12635EcrQTnpuWeUzy.f11903EcrQTnpuWeUzy))).m7454eUzyhK();
        return true;
    }

    @Override // androidx.media3.extractor.ogg.StreamReader
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public long mo12729jtfZsNJMlC(ParsableByteArray parsableByteArray) {
        if ((parsableByteArray.m8269oBRSAaY()[0] & 1) == 1) {
            return -1L;
        }
        int iM12757RSAaYbLdHgwGP = m12757RSAaYbLdHgwGP(parsableByteArray.m8269oBRSAaY()[0], (VorbisSetup) Assertions.m8060lCixm(this.f12632zyhKq));
        long j = this.f12630EcrQTnpuWeU ? (this.f12631RSAaYbLdHgwGP + iM12757RSAaYbLdHgwGP) / 4 : 0;
        m12758zyhKq(parsableByteArray, j);
        this.f12630EcrQTnpuWeU = true;
        this.f12631RSAaYbLdHgwGP = iM12757RSAaYbLdHgwGP;
        return j;
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public VorbisSetup m12760zyhKqkFVOX(ParsableByteArray parsableByteArray) throws ParserException {
        VorbisUtil.VorbisIdHeader vorbisIdHeader = this.f12634zyhKqkFVOX;
        if (vorbisIdHeader == null) {
            this.f12634zyhKqkFVOX = VorbisUtil.m12205DjtfZs(parsableByteArray);
            return null;
        }
        VorbisUtil.CommentHeader commentHeader = this.f12633OXoBRSAaYbL;
        if (commentHeader == null) {
            this.f12633OXoBRSAaYbL = VorbisUtil.m12207fZsNJMl(parsableByteArray);
            return null;
        }
        byte[] bArr = new byte[parsableByteArray.m8266qkFVOXoBRSAaY()];
        System.arraycopy(parsableByteArray.m8269oBRSAaY(), 0, bArr, 0, parsableByteArray.m8266qkFVOXoBRSAaY());
        VorbisUtil.Mode[] modeArrM12210qkFVOXoB = VorbisUtil.m12210qkFVOXoB(parsableByteArray, vorbisIdHeader.f11910EcrQTnpuWeUzy);
        return new VorbisSetup(vorbisIdHeader, commentHeader, bArr, modeArrM12210qkFVOXoB, VorbisUtil.m12204EcrQTnpuWeUzy(modeArrM12210qkFVOXoB.length - 1));
    }

    @Override // androidx.media3.extractor.ogg.StreamReader
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public void mo12755oBRSAaY(long j) {
        super.mo12755oBRSAaY(j);
        this.f12630EcrQTnpuWeU = j != 0;
        VorbisUtil.VorbisIdHeader vorbisIdHeader = this.f12634zyhKqkFVOX;
        this.f12631RSAaYbLdHgwGP = vorbisIdHeader != null ? vorbisIdHeader.f11918qkFVOXoBRSAaY : 0;
    }
}
