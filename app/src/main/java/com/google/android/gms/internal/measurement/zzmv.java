package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes2.dex */
public class zzmv {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public volatile zzlg f46641EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public volatile boolean f46642ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public volatile zznl f46643zyhKqkFVOX;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzmv)) {
            return false;
        }
        zzmv zzmvVar = (zzmv) obj;
        zznl zznlVar = this.f46643zyhKqkFVOX;
        zznl zznlVar2 = zzmvVar.f46643zyhKqkFVOX;
        if (zznlVar == null && zznlVar2 == null) {
            return m43439ixm().equals(zzmvVar.m43439ixm());
        }
        if (zznlVar != null && zznlVar2 != null) {
            return zznlVar.equals(zznlVar2);
        }
        if (zznlVar != null) {
            zzmvVar.m43438RSAaYb(zznlVar.mo43418qkFVOXoBRSAaY());
            return zznlVar.equals(zzmvVar.f46643zyhKqkFVOX);
        }
        m43438RSAaYb(zznlVar2.mo43418qkFVOXoBRSAaY());
        return this.f46643zyhKqkFVOX.equals(zznlVar2);
    }

    public int hashCode() {
        return 1;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final int m43437EcrQTnpuWeUzy() {
        if (this.f46641EcrQTnpuWeUzy != null) {
            return ((zzlf) this.f46641EcrQTnpuWeUzy).f46533VOXoBRSAa.length;
        }
        if (this.f46643zyhKqkFVOX != null) {
            return this.f46643zyhKqkFVOX.mo43415zyhKqkFVOX();
        }
        return 0;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m43438RSAaYb(zznl zznlVar) {
        if (this.f46643zyhKqkFVOX != null) {
            return;
        }
        synchronized (this) {
            if (this.f46643zyhKqkFVOX != null) {
                return;
            }
            try {
                this.f46643zyhKqkFVOX = zznlVar;
                this.f46641EcrQTnpuWeUzy = zzlg.f46534EcrQTnpuWeUz;
            } catch (zzmq unused) {
                this.f46642ixm = true;
                this.f46643zyhKqkFVOX = zznlVar;
                this.f46641EcrQTnpuWeUzy = zzlg.f46534EcrQTnpuWeUz;
            }
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzlg m43439ixm() {
        if (this.f46641EcrQTnpuWeUzy != null) {
            return this.f46641EcrQTnpuWeUzy;
        }
        synchronized (this) {
            try {
                if (this.f46641EcrQTnpuWeUzy != null) {
                    return this.f46641EcrQTnpuWeUzy;
                }
                if (this.f46643zyhKqkFVOX == null) {
                    this.f46641EcrQTnpuWeUzy = zzlg.f46534EcrQTnpuWeUz;
                } else {
                    this.f46641EcrQTnpuWeUzy = this.f46643zyhKqkFVOX.mo43227jtfZsNJMlC();
                }
                return this.f46641EcrQTnpuWeUzy;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zznl m43440zyhKqkFVOX(zznl zznlVar) {
        zznl zznlVar2 = this.f46643zyhKqkFVOX;
        this.f46641EcrQTnpuWeUzy = null;
        this.f46643zyhKqkFVOX = zznlVar;
        return zznlVar2;
    }
}
