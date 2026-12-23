package androidx.media3.exoplayer.upstream;

import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.cache.Cache;
import androidx.media3.datasource.cache.CacheSpan;
import androidx.media3.extractor.ChunkIndex;
import java.util.Arrays;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes.dex */
public final class CachedRegionTracker implements Cache.Listener {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final TreeSet f11124EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final ChunkIndex f11125zyhKqkFVOX;

    public static class Region implements Comparable<Region> {

        /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
        public int f11126VOXoBRSAa;

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public long f11127EcrQTnpuWeUz;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public long f11128hKqkFVOX;

        public Region(long j, long j2) {
            this.f11128hKqkFVOX = j;
            this.f11127EcrQTnpuWeUz = j2;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public int compareTo(Region region) {
            return Util.m8399zyhKq(this.f11128hKqkFVOX, region.f11128hKqkFVOX);
        }
    }

    @Override // androidx.media3.datasource.cache.Cache.Listener
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public synchronized void mo8619RSAaYb(Cache cache, CacheSpan cacheSpan) {
        long j = cacheSpan.f8569EcrQTnpuWeUz;
        Region region = new Region(j, cacheSpan.f8567VOXoBRSAa + j);
        Region region2 = (Region) this.f11124EcrQTnpuWeUzy.floor(region);
        if (region2 == null) {
            Log.m8165ixm("CachedRegionTracker", "Removed a span we were not aware of");
            return;
        }
        this.f11124EcrQTnpuWeUzy.remove(region2);
        long j2 = region2.f11128hKqkFVOX;
        long j3 = region.f11128hKqkFVOX;
        if (j2 < j3) {
            Region region3 = new Region(j2, j3);
            int iBinarySearch = Arrays.binarySearch(this.f11125zyhKqkFVOX.f11755ixm, region3.f11127EcrQTnpuWeUz);
            if (iBinarySearch < 0) {
                iBinarySearch = (-iBinarySearch) - 2;
            }
            region3.f11126VOXoBRSAa = iBinarySearch;
            this.f11124EcrQTnpuWeUzy.add(region3);
        }
        long j4 = region2.f11127EcrQTnpuWeUz;
        long j5 = region.f11127EcrQTnpuWeUz;
        if (j4 > j5) {
            Region region4 = new Region(j5 + 1, j4);
            region4.f11126VOXoBRSAa = region2.f11126VOXoBRSAa;
            this.f11124EcrQTnpuWeUzy.add(region4);
        }
    }

    @Override // androidx.media3.datasource.cache.Cache.Listener
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public synchronized void mo8620ixm(Cache cache, CacheSpan cacheSpan) {
        m11564qkFVOXoBRSAaY(cacheSpan);
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final boolean m11563puWeUzyhK(Region region, Region region2) {
        return (region == null || region2 == null || region.f11127EcrQTnpuWeUz != region2.f11128hKqkFVOX) ? false : true;
    }

    @Override // androidx.media3.datasource.cache.Cache.Listener
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public void mo8621zyhKqkFVOX(Cache cache, CacheSpan cacheSpan, CacheSpan cacheSpan2) {
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void m11564qkFVOXoBRSAaY(CacheSpan cacheSpan) {
        long j = cacheSpan.f8569EcrQTnpuWeUz;
        Region region = new Region(j, cacheSpan.f8567VOXoBRSAa + j);
        Region region2 = (Region) this.f11124EcrQTnpuWeUzy.floor(region);
        Region region3 = (Region) this.f11124EcrQTnpuWeUzy.ceiling(region);
        boolean zM11563puWeUzyhK = m11563puWeUzyhK(region2, region);
        if (m11563puWeUzyhK(region, region3)) {
            if (zM11563puWeUzyhK) {
                region2.f11127EcrQTnpuWeUz = region3.f11127EcrQTnpuWeUz;
                region2.f11126VOXoBRSAa = region3.f11126VOXoBRSAa;
            } else {
                region.f11127EcrQTnpuWeUz = region3.f11127EcrQTnpuWeUz;
                region.f11126VOXoBRSAa = region3.f11126VOXoBRSAa;
                this.f11124EcrQTnpuWeUzy.add(region);
            }
            this.f11124EcrQTnpuWeUzy.remove(region3);
            return;
        }
        if (!zM11563puWeUzyhK) {
            int iBinarySearch = Arrays.binarySearch(this.f11125zyhKqkFVOX.f11755ixm, region.f11127EcrQTnpuWeUz);
            if (iBinarySearch < 0) {
                iBinarySearch = (-iBinarySearch) - 2;
            }
            region.f11126VOXoBRSAa = iBinarySearch;
            this.f11124EcrQTnpuWeUzy.add(region);
            return;
        }
        region2.f11127EcrQTnpuWeUz = region.f11127EcrQTnpuWeUz;
        int i = region2.f11126VOXoBRSAa;
        while (true) {
            ChunkIndex chunkIndex = this.f11125zyhKqkFVOX;
            if (i >= chunkIndex.f11756zyhKqkFVOX - 1) {
                break;
            }
            int i2 = i + 1;
            if (chunkIndex.f11755ixm[i2] > region2.f11127EcrQTnpuWeUz) {
                break;
            } else {
                i = i2;
            }
        }
        region2.f11126VOXoBRSAa = i;
    }
}
