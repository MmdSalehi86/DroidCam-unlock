package com.dev47apps.obsdroidcam;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᎎhሰôᬋKᵧÏ㓂ÂᥛqᕾÍጬkⱥFᦘV㻲ç㨓O㼹ÕῺØ㯔X㽕Þ㳻ö㧬Ò㫽äᥠoᄒBᛨíᏅüⅼÎ㴱ÔឬýℇR㣅S, reason: invalid class name */
/* JADX INFO: loaded from: classes3.dex */
public class hKqkFVOXoBRS {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f20782EcrQTnpuWeUzy = AtomicIntegerFieldUpdater.newUpdater(hKqkFVOXoBRS.class, "_handled$volatile");
    public volatile /* synthetic */ int _handled$volatile;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Throwable f20783zyhKqkFVOX;

    public hKqkFVOXoBRS(Throwable th, boolean z) {
        this.f20783zyhKqkFVOX = th;
        this._handled$volatile = z ? 1 : 0;
    }

    public String toString() {
        return hKqkFVO.m23260zyhKqkFVOX(this) + '[' + this.f20783zyhKqkFVOX + ']';
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final boolean m22568ixm() {
        return f20782EcrQTnpuWeUzy.compareAndSet(this, 0, 1);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final boolean m22569zyhKqkFVOX() {
        return f20782EcrQTnpuWeUzy.get(this) == 1;
    }

    public /* synthetic */ hKqkFVOXoBRS(Throwable th, boolean z, int i, AbstractC2384x95afd76d abstractC2384x95afd76d) {
        this(th, (i & 2) != 0 ? false : z);
    }
}
