package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzzn {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final zzzn f45287RSAaYb = new zzzn(new zzbg[0]);

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzgwm f45288EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public int f45289ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final int f45290zyhKqkFVOX;

    static {
        String str = zzfl.f39469zyhKqkFVOX;
        Integer.toString(0, 36);
    }

    public zzzn(zzbg... zzbgVarArr) {
        this.f45288EcrQTnpuWeUzy = zzgwm.m37564hKqkFVOX(zzbgVarArr);
        this.f45290zyhKqkFVOX = zzbgVarArr.length;
        int i = 0;
        while (i < this.f45288EcrQTnpuWeUzy.size()) {
            int i2 = i + 1;
            for (int i3 = i2; i3 < this.f45288EcrQTnpuWeUzy.size(); i3++) {
                if (((zzbg) this.f45288EcrQTnpuWeUzy.get(i)).equals(this.f45288EcrQTnpuWeUzy.get(i3))) {
                    zzeg.m34740jtfZsNJMlC("TrackGroupArray", "", new IllegalArgumentException("Multiple identical TrackGroups added to one TrackGroupArray."));
                }
            }
            i = i2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzzn.class == obj.getClass()) {
            zzzn zzznVar = (zzzn) obj;
            if (this.f45290zyhKqkFVOX == zzznVar.f45290zyhKqkFVOX && this.f45288EcrQTnpuWeUzy.equals(zzznVar.f45288EcrQTnpuWeUzy)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.f45289ixm;
        if (i != 0) {
            return i;
        }
        int iHashCode = this.f45288EcrQTnpuWeUzy.hashCode();
        this.f45289ixm = iHashCode;
        return iHashCode;
    }

    public final String toString() {
        return this.f45288EcrQTnpuWeUzy.toString();
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final int m41384EcrQTnpuWeUzy(zzbg zzbgVar) {
        int iIndexOf = this.f45288EcrQTnpuWeUzy.indexOf(zzbgVar);
        if (iIndexOf >= 0) {
            return iIndexOf;
        }
        return -1;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzgwm m41385ixm() {
        return zzgwm.m37560AaYbLdHgwGPDjtfZ(zzgxm.m37615ixm(this.f45288EcrQTnpuWeUzy, new zzgta() { // from class: com.google.android.gms.internal.ads.zzzm
            @Override // com.google.android.gms.internal.ads.zzgta
            public final /* synthetic */ Object apply(Object obj) {
                zzzn zzznVar = zzzn.f45287RSAaYb;
                return Integer.valueOf(((zzbg) obj).f29291ixm);
            }
        }));
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzbg m41386zyhKqkFVOX(int i) {
        return (zzbg) this.f45288EcrQTnpuWeUzy.get(i);
    }
}
