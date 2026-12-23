package androidx.media3.exoplayer.source.preload;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.source.MediaSource;
import com.dev47apps.obsdroidcam.InterfaceC0363Yc;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public final class DefaultPreloadManager extends BasePreloadManager<Integer> {

    public static final class RankingDataComparator implements Comparator<Integer> {

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public int f10846hKqkFVOX = -1;

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public int compare(Integer num, Integer num2) {
            return Integer.compare(Math.abs(num.intValue() - this.f10846hKqkFVOX), Math.abs(num2.intValue() - this.f10846hKqkFVOX));
        }
    }

    public final class SourcePreloadControl implements PreloadMediaSource.PreloadControl {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final /* synthetic */ DefaultPreloadManager f10847zyhKqkFVOX;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public static /* synthetic */ boolean m11332puWeUzyhK(Status status) {
            return status.m11342zyhKqkFVOX() > 0;
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public static /* synthetic */ boolean m11333jtfZsNJMlC(long j, Status status) {
            return status.m11342zyhKqkFVOX() == 2 && status.m11341EcrQTnpuWeUzy() > Util.m8357npuWeUzy(j);
        }

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public static /* synthetic */ boolean m11334qkFVOXoBRSAaY(Status status) {
            return status.m11342zyhKqkFVOX() > 1;
        }

        @Override // androidx.media3.exoplayer.source.preload.PreloadMediaSource.PreloadControl
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public void mo11335EcrQTnpuWeUzy(PreloadMediaSource preloadMediaSource) {
            this.f10847zyhKqkFVOX.m11329oBRSAaY(preloadMediaSource);
        }

        @Override // androidx.media3.exoplayer.source.preload.PreloadMediaSource.PreloadControl
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public boolean mo11336RSAaYb(PreloadMediaSource preloadMediaSource) {
            return m11337lCixm(preloadMediaSource, new InterfaceC0363Yc() { // from class: androidx.media3.exoplayer.source.preload.㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò
                @Override // com.dev47apps.obsdroidcam.InterfaceC0363Yc
                public final boolean apply(Object obj) {
                    return DefaultPreloadManager.SourcePreloadControl.m11334qkFVOXoBRSAaY((DefaultPreloadManager.Status) obj);
                }
            }, false);
        }

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public final boolean m11337lCixm(PreloadMediaSource preloadMediaSource, InterfaceC0363Yc interfaceC0363Yc, boolean z) {
            TargetPreloadStatusControl.PreloadStatus preloadStatusM11326ixm = this.f10847zyhKqkFVOX.m11326ixm(preloadMediaSource);
            if (preloadStatusM11326ixm != null) {
                if (interfaceC0363Yc.apply((Status) Assertions.m8066oBRSAaY((Status) preloadStatusM11326ixm))) {
                    return true;
                }
                if (z) {
                    this.f10847zyhKqkFVOX.mo11324EcrQTnpuWeUzy(preloadMediaSource);
                }
            }
            this.f10847zyhKqkFVOX.m11329oBRSAaY(preloadMediaSource);
            return false;
        }

        @Override // androidx.media3.exoplayer.source.preload.PreloadMediaSource.PreloadControl
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public boolean mo11338ixm(PreloadMediaSource preloadMediaSource) {
            return m11337lCixm(preloadMediaSource, new InterfaceC0363Yc() { // from class: androidx.media3.exoplayer.source.preload.ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý
                @Override // com.dev47apps.obsdroidcam.InterfaceC0363Yc
                public final boolean apply(Object obj) {
                    return DefaultPreloadManager.SourcePreloadControl.m11332puWeUzyhK((DefaultPreloadManager.Status) obj);
                }
            }, true);
        }

        @Override // androidx.media3.exoplayer.source.preload.PreloadMediaSource.PreloadControl
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public void mo11339zyhKqkFVOX(PreloadMediaSource preloadMediaSource) {
            this.f10847zyhKqkFVOX.m11329oBRSAaY(preloadMediaSource);
        }

        @Override // androidx.media3.exoplayer.source.preload.PreloadMediaSource.PreloadControl
        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public boolean mo11340oBRSAaY(PreloadMediaSource preloadMediaSource, final long j) {
            return m11337lCixm(preloadMediaSource, new InterfaceC0363Yc() { // from class: androidx.media3.exoplayer.source.preload.Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛
                @Override // com.dev47apps.obsdroidcam.InterfaceC0363Yc
                public final boolean apply(Object obj) {
                    return DefaultPreloadManager.SourcePreloadControl.m11333jtfZsNJMlC(j, (DefaultPreloadManager.Status) obj);
                }
            }, false);
        }
    }

    public static class Status implements TargetPreloadStatusControl.PreloadStatus {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final long f10848EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final int f10849zyhKqkFVOX;

        @Target({ElementType.TYPE_USE})
        @Documented
        @Retention(RetentionPolicy.SOURCE)
        public @interface Stage {
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public long m11341EcrQTnpuWeUzy() {
            return this.f10848EcrQTnpuWeUzy;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public int m11342zyhKqkFVOX() {
            return this.f10849zyhKqkFVOX;
        }
    }

    @Override // androidx.media3.exoplayer.source.preload.BasePreloadManager
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public void mo11324EcrQTnpuWeUzy(MediaSource mediaSource) {
        Assertions.m8063zyhKqkFVOX(mediaSource instanceof PreloadMediaSource);
        ((PreloadMediaSource) mediaSource).m11366RSAaYbLdHgwGPDjt();
    }

    @Override // androidx.media3.exoplayer.source.preload.BasePreloadManager
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public void mo11327jtfZsNJMlC(MediaSource mediaSource, long j) {
        Assertions.m8063zyhKqkFVOX(mediaSource instanceof PreloadMediaSource);
        ((PreloadMediaSource) mediaSource).m11368sNJMlCixm(j);
    }
}
