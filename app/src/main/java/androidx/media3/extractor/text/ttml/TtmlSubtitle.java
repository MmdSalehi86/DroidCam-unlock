package androidx.media3.extractor.text.ttml;

import androidx.media3.common.util.Util;
import androidx.media3.extractor.text.Subtitle;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class TtmlSubtitle implements Subtitle {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final Map f12960VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final Map f12961RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final long[] f12962EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final Map f12963LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final TtmlNode f12964hKqkFVOX;

    public TtmlSubtitle(TtmlNode ttmlNode, Map map, Map map2, Map map3) {
        this.f12964hKqkFVOX = ttmlNode;
        this.f12961RSAaY = map2;
        this.f12963LdHgwGPDjtfZsNJM = map3;
        this.f12960VOXoBRSAa = map != null ? Collections.unmodifiableMap(map) : Collections.EMPTY_MAP;
        this.f12962EcrQTnpuWeUz = ttmlNode.m12966fZsNJMl();
    }

    @Override // androidx.media3.extractor.text.Subtitle
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public int mo12766RSAaYb(long j) {
        int iM8326RSAaYb = Util.m8326RSAaYb(this.f12962EcrQTnpuWeUz, j, false, false);
        if (iM8326RSAaYb < this.f12962EcrQTnpuWeUz.length) {
            return iM8326RSAaYb;
        }
        return -1;
    }

    @Override // androidx.media3.extractor.text.Subtitle
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public int mo12767lCixm() {
        return this.f12962EcrQTnpuWeUz.length;
    }

    @Override // androidx.media3.extractor.text.Subtitle
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public List mo12768puWeUzyhK(long j) {
        return this.f12964hKqkFVOX.m12971puWeUzyhK(j, this.f12960VOXoBRSAa, this.f12961RSAaY, this.f12963LdHgwGPDjtfZsNJM);
    }

    @Override // androidx.media3.extractor.text.Subtitle
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public long mo12769oBRSAaY(int i) {
        return this.f12962EcrQTnpuWeUz[i];
    }
}
