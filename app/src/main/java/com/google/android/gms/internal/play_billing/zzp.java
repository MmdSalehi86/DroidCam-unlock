package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes2.dex */
public final class zzp {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public zzt f47444EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public boolean f47445RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public zzv f47446ixm = zzv.m44583puWeUzyhK();

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public Object f47447zyhKqkFVOX;

    public final void finalize() {
        zzv zzvVar;
        zzt zztVar = this.f47444EcrQTnpuWeUzy;
        if (zztVar != null && !zztVar.isDone()) {
            zztVar.m44580EcrQTnpuWeUzy(new zzq("The completer object was garbage collected - this future would otherwise never complete. The tag was: ".concat(String.valueOf(this.f47447zyhKqkFVOX))));
        }
        if (this.f47445RSAaYb || (zzvVar = this.f47446ixm) == null) {
            return;
        }
        zzvVar.mo44575ixm(null);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final boolean m44578EcrQTnpuWeUzy(Object obj) {
        this.f47445RSAaYb = true;
        zzt zztVar = this.f47444EcrQTnpuWeUzy;
        boolean z = zztVar != null && zztVar.m44581zyhKqkFVOX(obj);
        if (z) {
            this.f47447zyhKqkFVOX = null;
            this.f47444EcrQTnpuWeUzy = null;
            this.f47446ixm = null;
        }
        return z;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m44579zyhKqkFVOX() {
        this.f47447zyhKqkFVOX = null;
        this.f47444EcrQTnpuWeUzy = null;
        this.f47446ixm.mo44575ixm(null);
    }
}
