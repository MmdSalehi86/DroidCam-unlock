package com.google.android.gms.internal.ads;

import android.app.Activity;

/* JADX INFO: loaded from: classes2.dex */
final class zzejw extends zzeks {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public com.google.android.gms.ads.internal.overlay.zzm f37468EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public String f37469RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public String f37470ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public Activity f37471zyhKqkFVOX;

    @Override // com.google.android.gms.internal.ads.zzeks
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzeks mo34856EcrQTnpuWeUzy(com.google.android.gms.ads.internal.overlay.zzm zzmVar) {
        this.f37468EcrQTnpuWeUzy = zzmVar;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzeks
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzeks mo34857RSAaYb(String str) {
        this.f37469RSAaYb = str;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzeks
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzeks mo34858ixm(String str) {
        this.f37470ixm = str;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzeks
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzeks mo34859zyhKqkFVOX(Activity activity) {
        if (activity == null) {
            throw new NullPointerException("Null activity");
        }
        this.f37471zyhKqkFVOX = activity;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzeks
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final zzekt mo34860oBRSAaY() {
        Activity activity = this.f37471zyhKqkFVOX;
        if (activity != null) {
            return new zzejx(activity, this.f37468EcrQTnpuWeUzy, this.f37470ixm, this.f37469RSAaYb, null);
        }
        throw new IllegalStateException("Missing required properties: activity");
    }
}
