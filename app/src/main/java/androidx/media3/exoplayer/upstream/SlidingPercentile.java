package androidx.media3.exoplayer.upstream;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public class SlidingPercentile {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final int f11212zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public int f11213jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public int f11214qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public int f11215oBRSAaY;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static final Comparator f11208puWeUzyhK = new Comparator() { // from class: androidx.media3.exoplayer.upstream.ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return SlidingPercentile.m11607EcrQTnpuWeUzy((SlidingPercentile.Sample) obj, (SlidingPercentile.Sample) obj2);
        }
    };

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static final Comparator f11207lCixm = new Comparator() { // from class: androidx.media3.exoplayer.upstream.Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return Float.compare(((SlidingPercentile.Sample) obj).f11217ixm, ((SlidingPercentile.Sample) obj2).f11217ixm);
        }
    };

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Sample[] f11211ixm = new Sample[5];

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final ArrayList f11209EcrQTnpuWeUzy = new ArrayList();

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public int f11210RSAaYb = -1;

    public static class Sample {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public int f11216EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public float f11217ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public int f11218zyhKqkFVOX;

        private Sample() {
        }
    }

    public SlidingPercentile(int i) {
        this.f11212zyhKqkFVOX = i;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static /* synthetic */ int m11607EcrQTnpuWeUzy(Sample sample, Sample sample2) {
        return sample.f11218zyhKqkFVOX - sample2.f11218zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m11609RSAaYb() {
        if (this.f11210RSAaYb != 1) {
            Collections.sort(this.f11209EcrQTnpuWeUzy, f11208puWeUzyhK);
            this.f11210RSAaYb = 1;
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public void m11610ixm(int i, float f) {
        Sample sample;
        m11609RSAaYb();
        int i2 = this.f11214qkFVOXoBRSAaY;
        if (i2 > 0) {
            Sample[] sampleArr = this.f11211ixm;
            int i3 = i2 - 1;
            this.f11214qkFVOXoBRSAaY = i3;
            sample = sampleArr[i3];
        } else {
            sample = new Sample();
        }
        int i4 = this.f11215oBRSAaY;
        this.f11215oBRSAaY = i4 + 1;
        sample.f11218zyhKqkFVOX = i4;
        sample.f11216EcrQTnpuWeUzy = i;
        sample.f11217ixm = f;
        this.f11209EcrQTnpuWeUzy.add(sample);
        this.f11213jtfZsNJMlC += i;
        while (true) {
            int i5 = this.f11213jtfZsNJMlC;
            int i6 = this.f11212zyhKqkFVOX;
            if (i5 <= i6) {
                return;
            }
            int i7 = i5 - i6;
            Sample sample2 = (Sample) this.f11209EcrQTnpuWeUzy.get(0);
            int i8 = sample2.f11216EcrQTnpuWeUzy;
            if (i8 <= i7) {
                this.f11213jtfZsNJMlC -= i8;
                this.f11209EcrQTnpuWeUzy.remove(0);
                int i9 = this.f11214qkFVOXoBRSAaY;
                if (i9 < 5) {
                    Sample[] sampleArr2 = this.f11211ixm;
                    this.f11214qkFVOXoBRSAaY = i9 + 1;
                    sampleArr2[i9] = sample2;
                }
            } else {
                sample2.f11216EcrQTnpuWeUzy = i8 - i7;
                this.f11213jtfZsNJMlC -= i7;
            }
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public float m11611jtfZsNJMlC(float f) {
        m11613oBRSAaY();
        float f2 = f * this.f11213jtfZsNJMlC;
        int i = 0;
        for (int i2 = 0; i2 < this.f11209EcrQTnpuWeUzy.size(); i2++) {
            Sample sample = (Sample) this.f11209EcrQTnpuWeUzy.get(i2);
            i += sample.f11216EcrQTnpuWeUzy;
            if (i >= f2) {
                return sample.f11217ixm;
            }
        }
        if (this.f11209EcrQTnpuWeUzy.isEmpty()) {
            return Float.NaN;
        }
        ArrayList arrayList = this.f11209EcrQTnpuWeUzy;
        return ((Sample) arrayList.get(arrayList.size() - 1)).f11217ixm;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public void m11612qkFVOXoBRSAaY() {
        this.f11209EcrQTnpuWeUzy.clear();
        this.f11210RSAaYb = -1;
        this.f11215oBRSAaY = 0;
        this.f11213jtfZsNJMlC = 0;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void m11613oBRSAaY() {
        if (this.f11210RSAaYb != 0) {
            Collections.sort(this.f11209EcrQTnpuWeUzy, f11207lCixm);
            this.f11210RSAaYb = 0;
        }
    }
}
