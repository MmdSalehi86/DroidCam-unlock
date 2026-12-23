package androidx.media3.exoplayer.source.preload;

import android.os.Handler;
import androidx.media3.common.util.Assertions;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.source.preload.BasePreloadManager;
import java.util.Comparator;
import java.util.PriorityQueue;

/* JADX INFO: loaded from: classes.dex */
public abstract class BasePreloadManager<T> {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Comparator f10836EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final Handler f10837RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final TargetPreloadStatusControl f10838ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Object f10839zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public TargetPreloadStatusControl.PreloadStatus f10840jtfZsNJMlC;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final PriorityQueue f10841oBRSAaY;

    public static abstract class BuilderBase<T> {
    }

    public final class MediaSourceHolder implements Comparable<BasePreloadManager<T>.MediaSourceHolder> {

        /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
        public final long f10842VOXoBRSAa;

        /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
        public final /* synthetic */ BasePreloadManager f10843RSAaY;

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public final Object f10844EcrQTnpuWeUz;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final MediaSource f10845hKqkFVOX;

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public int compareTo(MediaSourceHolder mediaSourceHolder) {
            return this.f10843RSAaY.f10836EcrQTnpuWeUzy.compare(this.f10844EcrQTnpuWeUz, mediaSourceHolder.f10844EcrQTnpuWeUz);
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static /* synthetic */ void m11323zyhKqkFVOX(BasePreloadManager basePreloadManager, MediaSource mediaSource) {
        synchronized (basePreloadManager.f10839zyhKqkFVOX) {
            try {
                if (!basePreloadManager.f10841oBRSAaY.isEmpty() && ((MediaSourceHolder) Assertions.m8066oBRSAaY((MediaSourceHolder) basePreloadManager.f10841oBRSAaY.peek())).f10845hKqkFVOX == mediaSource) {
                    do {
                        basePreloadManager.f10841oBRSAaY.poll();
                        if (basePreloadManager.f10841oBRSAaY.isEmpty()) {
                            break;
                        }
                    } while (!basePreloadManager.m11325RSAaYb());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public abstract void mo11324EcrQTnpuWeUzy(MediaSource mediaSource);

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final boolean m11325RSAaYb() {
        if (!m11328qkFVOXoBRSAaY()) {
            return false;
        }
        MediaSourceHolder mediaSourceHolder = (MediaSourceHolder) Assertions.m8066oBRSAaY((MediaSourceHolder) this.f10841oBRSAaY.peek());
        TargetPreloadStatusControl.PreloadStatus preloadStatusM11376zyhKqkFVOX = this.f10838ixm.m11376zyhKqkFVOX(mediaSourceHolder.f10844EcrQTnpuWeUz);
        this.f10840jtfZsNJMlC = preloadStatusM11376zyhKqkFVOX;
        if (preloadStatusM11376zyhKqkFVOX != null) {
            mo11327jtfZsNJMlC(mediaSourceHolder.f10845hKqkFVOX, mediaSourceHolder.f10842VOXoBRSAa);
            return true;
        }
        mo11324EcrQTnpuWeUzy(mediaSourceHolder.f10845hKqkFVOX);
        return false;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final TargetPreloadStatusControl.PreloadStatus m11326ixm(MediaSource mediaSource) {
        synchronized (this.f10839zyhKqkFVOX) {
            try {
                if (!this.f10841oBRSAaY.isEmpty() && ((MediaSourceHolder) Assertions.m8066oBRSAaY((MediaSourceHolder) this.f10841oBRSAaY.peek())).f10845hKqkFVOX == mediaSource) {
                    return this.f10840jtfZsNJMlC;
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public abstract void mo11327jtfZsNJMlC(MediaSource mediaSource, long j);

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public boolean m11328qkFVOXoBRSAaY() {
        return true;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void m11329oBRSAaY(final MediaSource mediaSource) {
        this.f10837RSAaYb.post(new Runnable() { // from class: com.dev47apps.obsdroidcam.㱝Ô㯟ýᚋRㆆS㩙AᑃÑ㞴a㐂êⳋãᲑæ㴤Y㐻Ð㪂bㅠÓᄮLぼdⱅHᛏìጷgảwႎá㧺GⲧPᔞD㦈j㗘Ç㚦tᏊâ
            @Override // java.lang.Runnable
            public final void run() {
                BasePreloadManager.m11323zyhKqkFVOX(this.f23314hKqkFVOX, mediaSource);
            }
        });
    }
}
