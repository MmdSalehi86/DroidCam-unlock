package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
final class zzchp implements Runnable {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public boolean f31705EcrQTnpuWeUz = false;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final zzchb f31706hKqkFVOX;

    public zzchp(zzchb zzchbVar) {
        this.f31706hKqkFVOX = zzchbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f31705EcrQTnpuWeUz) {
            return;
        }
        this.f31706hKqkFVOX.m32390EcrQTnpuWeU();
        m32511ixm();
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m32510EcrQTnpuWeUzy() {
        this.f31705EcrQTnpuWeUz = false;
        m32511ixm();
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m32511ixm() {
        zzgam zzgamVar = com.google.android.gms.ads.internal.util.zzs.f24569DjtfZs;
        zzgamVar.removeCallbacks(this);
        zzgamVar.postDelayed(this, 250L);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m32512zyhKqkFVOX() {
        this.f31705EcrQTnpuWeUz = true;
        this.f31706hKqkFVOX.m32390EcrQTnpuWeU();
    }
}
