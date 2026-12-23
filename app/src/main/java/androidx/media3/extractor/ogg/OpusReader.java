package androidx.media3.extractor.ogg;

import androidx.media3.common.Format;
import androidx.media3.common.Metadata;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.extractor.OpusUtil;
import androidx.media3.extractor.VorbisUtil;
import com.dev47apps.obsdroidcam.TnpuWeUzyhK;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class OpusReader extends StreamReader {

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public boolean f12614zyhKq;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public static final byte[] f12613RSAaYbLdHgwGP = {79, 112, 117, 115, 72, 101, 97, 100};

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public static final byte[] f12612EcrQTnpuWeU = {79, 112, 117, 115, 84, 97, 103, 115};

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public static boolean m12744RSAaYbLdHgwGP(ParsableByteArray parsableByteArray) {
        return m12745zyhKq(parsableByteArray, f12613RSAaYbLdHgwGP);
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public static boolean m12745zyhKq(ParsableByteArray parsableByteArray, byte[] bArr) {
        if (parsableByteArray.m8258zyhKqkFVOX() < bArr.length) {
            return false;
        }
        int iM8264jtfZsNJMlC = parsableByteArray.m8264jtfZsNJMlC();
        byte[] bArr2 = new byte[bArr.length];
        parsableByteArray.m8227DjtfZs(bArr2, 0, bArr.length);
        parsableByteArray.m8246x6428a58a(iM8264jtfZsNJMlC);
        return Arrays.equals(bArr2, bArr);
    }

    @Override // androidx.media3.extractor.ogg.StreamReader
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public void mo12726DjtfZs(boolean z) {
        super.mo12726DjtfZs(z);
        if (z) {
            this.f12614zyhKq = false;
        }
    }

    @Override // androidx.media3.extractor.ogg.StreamReader
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public boolean mo12727puWeUzyhK(ParsableByteArray parsableByteArray, long j, StreamReader.SetupData setupData) {
        if (m12745zyhKq(parsableByteArray, f12613RSAaYbLdHgwGP)) {
            byte[] bArrCopyOf = Arrays.copyOf(parsableByteArray.m8269oBRSAaY(), parsableByteArray.m8266qkFVOXoBRSAaY());
            int iM12186ixm = OpusUtil.m12186ixm(bArrCopyOf);
            List listM12188zyhKqkFVOX = OpusUtil.m12188zyhKqkFVOX(bArrCopyOf);
            if (setupData.f12629zyhKqkFVOX != null) {
                return true;
            }
            setupData.f12629zyhKqkFVOX = new Format.Builder().m7450AaYbLdH("audio/opus").m7449OXoBRS(iM12186ixm).m7476oBRSAaYb(48000).m7445(listM12188zyhKqkFVOX).m7454eUzyhK();
            return true;
        }
        byte[] bArr = f12612EcrQTnpuWeU;
        if (!m12745zyhKq(parsableByteArray, bArr)) {
            Assertions.m8060lCixm(setupData.f12629zyhKqkFVOX);
            return false;
        }
        Assertions.m8060lCixm(setupData.f12629zyhKqkFVOX);
        if (this.f12614zyhKq) {
            return true;
        }
        this.f12614zyhKq = true;
        parsableByteArray.m8261ixm(bArr.length);
        Metadata metadataM12206RSAaYb = VorbisUtil.m12206RSAaYb(TnpuWeUzyhK.m22165ixm(VorbisUtil.m12214YbLdHgwGPDjtfZsN(parsableByteArray, false, false).f11903EcrQTnpuWeUzy));
        if (metadataM12206RSAaYb == null) {
            return true;
        }
        setupData.f12629zyhKqkFVOX = setupData.f12629zyhKqkFVOX.m7402zyhKqkFVOX().m7441RSAaYbLdHg(metadataM12206RSAaYb.m7634EcrQTnpuWeUzy(setupData.f12629zyhKqkFVOX.f7271YbLdHgwGPDjtfZsN)).m7454eUzyhK();
        return true;
    }

    @Override // androidx.media3.extractor.ogg.StreamReader
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public long mo12729jtfZsNJMlC(ParsableByteArray parsableByteArray) {
        return m12751ixm(OpusUtil.m12192oBRSAaY(parsableByteArray.m8269oBRSAaY()));
    }
}
