package androidx.media3.datasource.cache;

import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class CacheSpan implements Comparable<CacheSpan> {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final long f8567VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final boolean f8568RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final long f8569EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final File f8570LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final long f8571jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final String f8572hKqkFVOX;

    public CacheSpan(String str, long j, long j2, long j3, File file) {
        this.f8572hKqkFVOX = str;
        this.f8569EcrQTnpuWeUz = j;
        this.f8567VOXoBRSAa = j2;
        this.f8568RSAaY = file != null;
        this.f8570LdHgwGPDjtfZsNJM = file;
        this.f8571jtfZsNJMlC = j3;
    }

    public String toString() {
        return "[" + this.f8569EcrQTnpuWeUz + ", " + this.f8567VOXoBRSAa + "]";
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public int compareTo(CacheSpan cacheSpan) {
        if (!this.f8572hKqkFVOX.equals(cacheSpan.f8572hKqkFVOX)) {
            return this.f8572hKqkFVOX.compareTo(cacheSpan.f8572hKqkFVOX);
        }
        long j = this.f8569EcrQTnpuWeUz - cacheSpan.f8569EcrQTnpuWeUz;
        if (j == 0) {
            return 0;
        }
        return j < 0 ? -1 : 1;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public boolean m8664puWeUzyhK() {
        return this.f8567VOXoBRSAa == -1;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public boolean m8665oBRSAaY() {
        return !this.f8568RSAaY;
    }
}
