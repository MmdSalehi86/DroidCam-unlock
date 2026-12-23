package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes2.dex */
public class zzfu {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public volatile zzeg f47165EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public volatile boolean f47166ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public volatile zzgj f47167zyhKqkFVOX;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzfu)) {
            return false;
        }
        zzfu zzfuVar = (zzfu) obj;
        zzgj zzgjVar = this.f47167zyhKqkFVOX;
        zzgj zzgjVar2 = zzfuVar.f47167zyhKqkFVOX;
        if (zzgjVar == null && zzgjVar2 == null) {
            return m44262EcrQTnpuWeUzy().equals(zzfuVar.m44262EcrQTnpuWeUzy());
        }
        if (zzgjVar != null && zzgjVar2 != null) {
            return zzgjVar.equals(zzgjVar2);
        }
        if (zzgjVar != null) {
            zzfuVar.m44263RSAaYb(zzgjVar.mo44243puWeUzyhK());
            return zzgjVar.equals(zzfuVar.f47167zyhKqkFVOX);
        }
        m44263RSAaYb(zzgjVar2.mo44243puWeUzyhK());
        return this.f47167zyhKqkFVOX.equals(zzgjVar2);
    }

    public int hashCode() {
        return 1;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzeg m44262EcrQTnpuWeUzy() {
        if (this.f47165EcrQTnpuWeUzy != null) {
            return this.f47165EcrQTnpuWeUzy;
        }
        synchronized (this) {
            try {
                if (this.f47165EcrQTnpuWeUzy != null) {
                    return this.f47165EcrQTnpuWeUzy;
                }
                if (this.f47167zyhKqkFVOX == null) {
                    this.f47165EcrQTnpuWeUzy = zzeg.f47059EcrQTnpuWeUz;
                } else {
                    this.f47165EcrQTnpuWeUzy = this.f47167zyhKqkFVOX.mo44068jtfZsNJMlC();
                }
                return this.f47165EcrQTnpuWeUzy;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m44263RSAaYb(zzgj zzgjVar) {
        if (this.f47167zyhKqkFVOX != null) {
            return;
        }
        synchronized (this) {
            if (this.f47167zyhKqkFVOX != null) {
                return;
            }
            try {
                this.f47167zyhKqkFVOX = zzgjVar;
                this.f47165EcrQTnpuWeUzy = zzeg.f47059EcrQTnpuWeUz;
            } catch (zzfo unused) {
                this.f47166ixm = true;
                this.f47167zyhKqkFVOX = zzgjVar;
                this.f47165EcrQTnpuWeUzy = zzeg.f47059EcrQTnpuWeUz;
            }
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzgj m44264ixm(zzgj zzgjVar) {
        zzgj zzgjVar2 = this.f47167zyhKqkFVOX;
        this.f47165EcrQTnpuWeUzy = null;
        this.f47167zyhKqkFVOX = zzgjVar;
        return zzgjVar2;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final int m44265zyhKqkFVOX() {
        if (this.f47165EcrQTnpuWeUzy != null) {
            return this.f47165EcrQTnpuWeUzy.mo44102qkFVOXoBRSAaY();
        }
        if (this.f47167zyhKqkFVOX != null) {
            return this.f47167zyhKqkFVOX.mo44239lCixm();
        }
        return 0;
    }
}
