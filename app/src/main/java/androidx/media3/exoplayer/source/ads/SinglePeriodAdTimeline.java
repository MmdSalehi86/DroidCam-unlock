package androidx.media3.exoplayer.source.ads;

import androidx.media3.common.AdPlaybackState;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Assertions;
import androidx.media3.exoplayer.source.ForwardingTimeline;

/* JADX INFO: loaded from: classes.dex */
public final class SinglePeriodAdTimeline extends ForwardingTimeline {

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final AdPlaybackState f10711jtfZsNJMlC;

    public SinglePeriodAdTimeline(Timeline timeline, AdPlaybackState adPlaybackState) {
        super(timeline);
        Assertions.m8065qkFVOXoBRSAaY(timeline.mo7775lCixm() == 1);
        Assertions.m8065qkFVOXoBRSAaY(timeline.mo7774EcrQTnpuWeU() == 1);
        this.f10711jtfZsNJMlC = adPlaybackState;
    }

    @Override // androidx.media3.exoplayer.source.ForwardingTimeline, androidx.media3.common.Timeline
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public Timeline.Period mo7781qkFVOXoBRSAaY(int i, Timeline.Period period, boolean z) {
        this.f10350oBRSAaY.mo7781qkFVOXoBRSAaY(i, period, z);
        long j = period.f7795RSAaYb;
        if (j == -9223372036854775807L) {
            j = this.f10711jtfZsNJMlC.f7113RSAaYb;
        }
        period.m7865xm(period.f7797zyhKqkFVOX, period.f7794EcrQTnpuWeUzy, period.f7796ixm, j, period.m7853EcrQTnpuWeU(), this.f10711jtfZsNJMlC, period.f7798jtfZsNJMlC);
        return period;
    }
}
