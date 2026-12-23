package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public class zziez {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public volatile zzida f43496EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public volatile boolean f43497ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public volatile zzifp f43498zyhKqkFVOX;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zziez)) {
            return false;
        }
        zziez zziezVar = (zziez) obj;
        zzifp zzifpVar = this.f43498zyhKqkFVOX;
        zzifp zzifpVar2 = zziezVar.f43498zyhKqkFVOX;
        if (zzifpVar == null && zzifpVar2 == null) {
            return m39658ixm().equals(zziezVar.m39658ixm());
        }
        if (zzifpVar != null && zzifpVar2 != null) {
            return zzifpVar.equals(zzifpVar2);
        }
        if (zzifpVar != null) {
            zziezVar.m39657RSAaYb(zzifpVar.mo39618RSAaYb());
            return zzifpVar.equals(zziezVar.f43498zyhKqkFVOX);
        }
        m39657RSAaYb(zzifpVar2.mo39618RSAaYb());
        return this.f43498zyhKqkFVOX.equals(zzifpVar2);
    }

    public int hashCode() {
        return 1;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final int m39656EcrQTnpuWeUzy() {
        if (this.f43496EcrQTnpuWeUzy != null) {
            return this.f43496EcrQTnpuWeUzy.mo39329qkFVOXoB();
        }
        if (this.f43498zyhKqkFVOX != null) {
            return this.f43498zyhKqkFVOX.mo39617EcrQTnpuWeUzy();
        }
        return 0;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m39657RSAaYb(zzifp zzifpVar) {
        if (this.f43498zyhKqkFVOX != null) {
            return;
        }
        synchronized (this) {
            if (this.f43498zyhKqkFVOX != null) {
                return;
            }
            try {
                this.f43498zyhKqkFVOX = zzifpVar;
                this.f43496EcrQTnpuWeUzy = zzida.f43338EcrQTnpuWeUz;
            } catch (zziet unused) {
                this.f43497ixm = true;
                this.f43498zyhKqkFVOX = zzifpVar;
                this.f43496EcrQTnpuWeUzy = zzida.f43338EcrQTnpuWeUz;
            }
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzida m39658ixm() {
        if (this.f43496EcrQTnpuWeUzy != null) {
            return this.f43496EcrQTnpuWeUzy;
        }
        synchronized (this) {
            try {
                if (this.f43496EcrQTnpuWeUzy != null) {
                    return this.f43496EcrQTnpuWeUzy;
                }
                if (this.f43498zyhKqkFVOX == null) {
                    this.f43496EcrQTnpuWeUzy = zzida.f43338EcrQTnpuWeUz;
                } else {
                    this.f43496EcrQTnpuWeUzy = this.f43498zyhKqkFVOX.mo39285zyhKqkFVOX();
                }
                return this.f43496EcrQTnpuWeUzy;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzifp m39659zyhKqkFVOX(zzifp zzifpVar) {
        zzifp zzifpVar2 = this.f43498zyhKqkFVOX;
        this.f43496EcrQTnpuWeUzy = null;
        this.f43498zyhKqkFVOX = zzifpVar;
        return zzifpVar2;
    }
}
