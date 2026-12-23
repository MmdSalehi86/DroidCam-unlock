package androidx.media3.exoplayer.source;

import androidx.media3.common.MediaItem;
import androidx.media3.common.Timeline;

/* JADX INFO: loaded from: classes.dex */
public final class TimelineWithUpdatedMediaItem extends ForwardingTimeline {

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final MediaItem f10645jtfZsNJMlC;

    public TimelineWithUpdatedMediaItem(Timeline timeline, MediaItem mediaItem) {
        super(timeline);
        this.f10645jtfZsNJMlC = mediaItem;
    }

    @Override // androidx.media3.exoplayer.source.ForwardingTimeline, androidx.media3.common.Timeline
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP */
    public Timeline.Window mo7776RSAaYbLdHgwGP(int i, Timeline.Window window, long j) {
        super.mo7776RSAaYbLdHgwGP(i, window, j);
        MediaItem mediaItem = this.f10645jtfZsNJMlC;
        window.f7829ixm = mediaItem;
        MediaItem.LocalConfiguration localConfiguration = mediaItem.f7356EcrQTnpuWeUzy;
        window.f7821EcrQTnpuWeUzy = localConfiguration != null ? localConfiguration.f7456lCixm : null;
        return window;
    }
}
