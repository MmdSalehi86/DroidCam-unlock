package androidx.media3.datasource.cache;

import androidx.media3.datasource.cache.CacheSpan;
import androidx.media3.datasource.cache.LeastRecentlyUsedCacheEvictor;
import java.util.Comparator;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes.dex */
public final class LeastRecentlyUsedCacheEvictor implements CacheEvictor {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final TreeSet f8613EcrQTnpuWeUzy = new TreeSet(new Comparator() { // from class: com.dev47apps.obsdroidcam.D2
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return LeastRecentlyUsedCacheEvictor.m8744puWeUzyhK((CacheSpan) obj, (CacheSpan) obj2);
        }
    });

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public long f8614ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final long f8615zyhKqkFVOX;

    public LeastRecentlyUsedCacheEvictor(long j) {
        this.f8615zyhKqkFVOX = j;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static int m8744puWeUzyhK(CacheSpan cacheSpan, CacheSpan cacheSpan2) {
        long j = cacheSpan.f8571jtfZsNJMlC;
        long j2 = cacheSpan2.f8571jtfZsNJMlC;
        if (j - j2 == 0) {
            return cacheSpan.compareTo(cacheSpan2);
        }
        return j < j2 ? -1 : 1;
    }

    @Override // androidx.media3.datasource.cache.CacheEvictor
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public void mo8651EcrQTnpuWeUzy(Cache cache, String str, long j, long j2) {
        if (j2 != -1) {
            m8746lCixm(cache, j2);
        }
    }

    @Override // androidx.media3.datasource.cache.Cache.Listener
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public void mo8619RSAaYb(Cache cache, CacheSpan cacheSpan) {
        this.f8613EcrQTnpuWeUzy.remove(cacheSpan);
        this.f8614ixm -= cacheSpan.f8567VOXoBRSAa;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final void m8746lCixm(Cache cache, long j) {
        while (this.f8614ixm + j > this.f8615zyhKqkFVOX && !this.f8613EcrQTnpuWeUzy.isEmpty()) {
            cache.mo8618oBRSAaY((CacheSpan) this.f8613EcrQTnpuWeUzy.first());
        }
    }

    @Override // androidx.media3.datasource.cache.Cache.Listener
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public void mo8620ixm(Cache cache, CacheSpan cacheSpan) {
        this.f8613EcrQTnpuWeUzy.add(cacheSpan);
        this.f8614ixm += cacheSpan.f8567VOXoBRSAa;
        m8746lCixm(cache, 0L);
    }

    @Override // androidx.media3.datasource.cache.Cache.Listener
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public void mo8621zyhKqkFVOX(Cache cache, CacheSpan cacheSpan, CacheSpan cacheSpan2) {
        mo8619RSAaYb(cache, cacheSpan);
        mo8620ixm(cache, cacheSpan2);
    }

    @Override // androidx.media3.datasource.cache.CacheEvictor
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public boolean mo8652jtfZsNJMlC() {
        return true;
    }

    @Override // androidx.media3.datasource.cache.CacheEvictor
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public void mo8653oBRSAaY() {
    }
}
