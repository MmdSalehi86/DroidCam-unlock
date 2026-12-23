package androidx.media3.extractor.text;

import androidx.media3.common.util.Assertions;
import androidx.media3.decoder.DecoderOutputBuffer;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class SubtitleOutputBuffer extends DecoderOutputBuffer implements Subtitle {

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public Subtitle f12664LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public long f12665jtfZsNJMlC;

    @Override // androidx.media3.extractor.text.Subtitle
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public int mo12766RSAaYb(long j) {
        return ((Subtitle) Assertions.m8066oBRSAaY(this.f12664LdHgwGPDjtfZsNJM)).mo12766RSAaYb(j - this.f12665jtfZsNJMlC);
    }

    @Override // androidx.media3.extractor.text.Subtitle
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public int mo12767lCixm() {
        return ((Subtitle) Assertions.m8066oBRSAaY(this.f12664LdHgwGPDjtfZsNJM)).mo12767lCixm();
    }

    @Override // androidx.media3.extractor.text.Subtitle
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public List mo12768puWeUzyhK(long j) {
        return ((Subtitle) Assertions.m8066oBRSAaY(this.f12664LdHgwGPDjtfZsNJM)).mo12768puWeUzyhK(j - this.f12665jtfZsNJMlC);
    }

    @Override // androidx.media3.decoder.DecoderOutputBuffer, androidx.media3.decoder.Buffer
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public void mo8780YbLdHgwGPDjtfZsN() {
        super.mo8780YbLdHgwGPDjtfZsN();
        this.f12664LdHgwGPDjtfZsNJM = null;
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public void m12791xm(long j, Subtitle subtitle, long j2) {
        this.f8659EcrQTnpuWeUz = j;
        this.f12664LdHgwGPDjtfZsNJM = subtitle;
        if (j2 != Long.MAX_VALUE) {
            j = j2;
        }
        this.f12665jtfZsNJMlC = j;
    }

    @Override // androidx.media3.extractor.text.Subtitle
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public long mo12769oBRSAaY(int i) {
        return ((Subtitle) Assertions.m8066oBRSAaY(this.f12664LdHgwGPDjtfZsNJM)).mo12769oBRSAaY(i) + this.f12665jtfZsNJMlC;
    }
}
