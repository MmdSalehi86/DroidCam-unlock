package androidx.media3.exoplayer.mediacodec;

import androidx.media3.common.util.Assertions;
import androidx.media3.decoder.DecoderInputBuffer;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
final class BatchBuffer extends DecoderInputBuffer {

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public long f9903EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public int f9904XoBRSAaYbLdHgw;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public int f9905Cixm;

    public BatchBuffer() {
        super(2);
        this.f9904XoBRSAaYbLdHgw = 32;
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public boolean m10365lCixm() {
        return this.f9905Cixm > 0;
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public boolean m10366VOXoBRSAa(DecoderInputBuffer decoderInputBuffer) {
        Assertions.m8063zyhKqkFVOX(!decoderInputBuffer.m8797AaYbLdHgwGPDjtfZ());
        Assertions.m8063zyhKqkFVOX(!decoderInputBuffer.m8778qkFVOXoB());
        Assertions.m8063zyhKqkFVOX(!decoderInputBuffer.m8776EcrQTnpuWeU());
        if (!m10367RSAaY(decoderInputBuffer)) {
            return false;
        }
        int i = this.f9905Cixm;
        this.f9905Cixm = i + 1;
        if (i == 0) {
            this.f8654jtfZsNJMlC = decoderInputBuffer.f8654jtfZsNJMlC;
            if (decoderInputBuffer.m8781OXoBRSAaYbL()) {
                m8779ixm(1);
            }
        }
        ByteBuffer byteBuffer = decoderInputBuffer.f8649RSAaY;
        if (byteBuffer != null) {
            m8798xm(byteBuffer.remaining());
            this.f8649RSAaY.put(byteBuffer);
        }
        this.f9903EcrQTnpuWeU = decoderInputBuffer.f8654jtfZsNJMlC;
        return true;
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final boolean m10367RSAaY(DecoderInputBuffer decoderInputBuffer) {
        ByteBuffer byteBuffer;
        if (!m10365lCixm()) {
            return true;
        }
        if (this.f9905Cixm >= this.f9904XoBRSAaYbLdHgw) {
            return false;
        }
        ByteBuffer byteBuffer2 = decoderInputBuffer.f8649RSAaY;
        return byteBuffer2 == null || (byteBuffer = this.f8649RSAaY) == null || byteBuffer.position() + byteBuffer2.remaining() <= 3072000;
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public int m10368zyhKqkFVO() {
        return this.f9905Cixm;
    }

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public void m10369ZsNJMlCixm(int i) {
        Assertions.m8063zyhKqkFVOX(i > 0);
        this.f9904XoBRSAaYbLdHgw = i;
    }

    @Override // androidx.media3.decoder.DecoderInputBuffer, androidx.media3.decoder.Buffer
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public void mo8780YbLdHgwGPDjtfZsN() {
        super.mo8780YbLdHgwGPDjtfZsN();
        this.f9905Cixm = 0;
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public long m10370LdHgwGPDjtfZsNJM() {
        return this.f8654jtfZsNJMlC;
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public long m10371jtfZsNJMlC() {
        return this.f9903EcrQTnpuWeU;
    }
}
