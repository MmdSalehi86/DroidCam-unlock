package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
final class zzcfc {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Object f31480zyhKqkFVOX = new Object();

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public volatile int f31479ixm = 1;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public volatile long f31478EcrQTnpuWeUzy = 0;

    private zzcfc() {
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m32261zyhKqkFVOX() {
        long jMo28736zyhKqkFVOX = com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28736zyhKqkFVOX();
        synchronized (this.f31480zyhKqkFVOX) {
            try {
                if (this.f31479ixm == 3) {
                    if (this.f31478EcrQTnpuWeUzy + ((Long) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29840x8c2bc7ca)).longValue() <= jMo28736zyhKqkFVOX) {
                        this.f31479ixm = 1;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        long jMo28736zyhKqkFVOX2 = com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28736zyhKqkFVOX();
        synchronized (this.f31480zyhKqkFVOX) {
            try {
                if (this.f31479ixm != 2) {
                    return;
                }
                this.f31479ixm = 3;
                if (this.f31479ixm == 3) {
                    this.f31478EcrQTnpuWeUzy = jMo28736zyhKqkFVOX2;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public /* synthetic */ zzcfc(byte[] bArr) {
    }
}
