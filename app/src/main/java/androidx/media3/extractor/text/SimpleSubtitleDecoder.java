package androidx.media3.extractor.text;

import androidx.media3.common.util.Assertions;
import androidx.media3.decoder.SimpleDecoder;
import com.applovin.shadow.okio.Segment;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public abstract class SimpleSubtitleDecoder extends SimpleDecoder<SubtitleInputBuffer, SubtitleOutputBuffer, SubtitleDecoderException> implements SubtitleDecoder {

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final String f12648RSAaYbLdHgwGP;

    public SimpleSubtitleDecoder(String str) {
        super(new SubtitleInputBuffer[2], new SubtitleOutputBuffer[2]);
        this.f12648RSAaYbLdHgwGP = str;
        m8814AaYbLdHgwGPDjtfZ(Segment.SHARE_MINIMUM);
    }

    @Override // androidx.media3.decoder.Decoder
    public final String getName() {
        return this.f12648RSAaYbLdHgwGP;
    }

    @Override // androidx.media3.extractor.text.SubtitleDecoder
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public void mo12777RSAaYb(long j) {
    }

    @Override // androidx.media3.decoder.SimpleDecoder
    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final SubtitleOutputBuffer mo8812YbLdHgwGPDjtfZsN() {
        return new SubtitleOutputBuffer() { // from class: androidx.media3.extractor.text.SimpleSubtitleDecoder.1
            @Override // androidx.media3.decoder.DecoderOutputBuffer
            /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿 */
            public void mo8799lCixm() {
                SimpleSubtitleDecoder.this.m8806lCixm(this);
            }
        };
    }

    @Override // androidx.media3.decoder.SimpleDecoder
    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final SubtitleDecoderException mo8802DjtfZs(Throwable th) {
        return new SubtitleDecoderException("Unexpected decode error", th);
    }

    @Override // androidx.media3.decoder.SimpleDecoder
    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final SubtitleInputBuffer mo8803fZsNJMl() {
        return new SubtitleInputBuffer();
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé */
    public abstract Subtitle mo11382LdHgwGPDjtfZsNJM(byte[] bArr, int i, boolean z);

    @Override // androidx.media3.decoder.SimpleDecoder
    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final SubtitleDecoderException mo8810qkFVOXoB(SubtitleInputBuffer subtitleInputBuffer, SubtitleOutputBuffer subtitleOutputBuffer, boolean z) {
        try {
            ByteBuffer byteBuffer = (ByteBuffer) Assertions.m8066oBRSAaY(subtitleInputBuffer.f8649RSAaY);
            subtitleOutputBuffer.m12791xm(subtitleInputBuffer.f8654jtfZsNJMlC, mo11382LdHgwGPDjtfZsNJM(byteBuffer.array(), byteBuffer.limit(), z), subtitleInputBuffer.f12663EcrQTnpuWeU);
            subtitleOutputBuffer.f8658RSAaY = false;
            return null;
        } catch (SubtitleDecoderException e) {
            return e;
        }
    }
}
