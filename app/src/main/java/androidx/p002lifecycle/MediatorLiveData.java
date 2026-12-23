package androidx.p002lifecycle;

import androidx.arch.core.internal.SafeIterableMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class MediatorLiveData<T> extends MutableLiveData<T> {

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public SafeIterableMap f6922DjtfZs = new SafeIterableMap();

    public static class Source<V> implements Observer<V> {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final Observer f6923EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public int f6924ixm = -1;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final LiveData f6925zyhKqkFVOX;

        public Source(LiveData liveData, Observer observer) {
            this.f6925zyhKqkFVOX = liveData;
            this.f6923EcrQTnpuWeUzy = observer;
        }

        @Override // androidx.p002lifecycle.Observer
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public void mo6468EcrQTnpuWeUzy(Object obj) {
            if (this.f6924ixm != this.f6925zyhKqkFVOX.m7130qkFVOXoBRSAaY()) {
                this.f6924ixm = this.f6925zyhKqkFVOX.m7130qkFVOXoBRSAaY();
                this.f6923EcrQTnpuWeUzy.mo6468EcrQTnpuWeUzy(obj);
            }
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public void m7138ixm() {
            this.f6925zyhKqkFVOX.mo7128zyhKq(this);
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public void m7139zyhKqkFVOX() {
            this.f6925zyhKqkFVOX.m7122fZsNJMl(this);
        }
    }

    @Override // androidx.p002lifecycle.LiveData
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public void mo7120DjtfZs() {
        Iterator it = this.f6922DjtfZs.iterator();
        while (it.hasNext()) {
            ((Source) ((Map.Entry) it.next()).getValue()).m7138ixm();
        }
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public void m7136EcrQTnpuWeU(LiveData liveData, Observer observer) {
        if (liveData == null) {
            throw new NullPointerException("source cannot be null");
        }
        Source source = new Source(liveData, observer);
        Source source2 = (Source) this.f6922DjtfZs.mo1647qkFVOXoB(liveData, source);
        if (source2 != null && source2.f6923EcrQTnpuWeUzy != observer) {
            throw new IllegalArgumentException("This source was already added with the different observer");
        }
        if (source2 == null && m7127puWeUzyhK()) {
            source.m7139zyhKqkFVOX();
        }
    }

    @Override // androidx.p002lifecycle.LiveData
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public void mo7064YbLdHgwGPDjtfZsN() {
        Iterator it = this.f6922DjtfZs.iterator();
        while (it.hasNext()) {
            ((Source) ((Map.Entry) it.next()).getValue()).m7139zyhKqkFVOX();
        }
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public void m7137zyhKqkFVOX(LiveData liveData) {
        Source source = (Source) this.f6922DjtfZs.mo1648zyhKq(liveData);
        if (source != null) {
            source.m7138ixm();
        }
    }
}
