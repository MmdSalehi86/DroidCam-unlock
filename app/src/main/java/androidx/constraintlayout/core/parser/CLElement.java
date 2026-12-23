package androidx.constraintlayout.core.parser;

/* JADX INFO: loaded from: classes.dex */
public class CLElement {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public long f2937VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public long f2938EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final char[] f2939hKqkFVOX;

    public String toString() {
        long j = this.f2938EcrQTnpuWeUz;
        long j2 = this.f2937VOXoBRSAa;
        if (j > j2 || j2 == Long.MAX_VALUE) {
            return getClass() + " (INVALID, " + this.f2938EcrQTnpuWeUz + "-" + this.f2937VOXoBRSAa + ")";
        }
        return m2509ixm() + " (" + this.f2938EcrQTnpuWeUz + " : " + this.f2937VOXoBRSAa + ") <<" + new String(this.f2939hKqkFVOX).substring((int) this.f2938EcrQTnpuWeUz, ((int) this.f2937VOXoBRSAa) + 1) + ">>";
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public String m2509ixm() {
        String string = getClass().toString();
        return string.substring(string.lastIndexOf(46) + 1);
    }
}
