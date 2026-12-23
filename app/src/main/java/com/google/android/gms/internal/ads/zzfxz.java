package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfxz extends zziee implements zzifq {
    private static final zzfxz zzf;
    private static volatile zzifx zzg;
    private int zza;
    private zziem zzb = zziee.m39602lCixm();
    private String zzc = "";
    private String zzd = "";
    private String zze = "";

    static {
        zzfxz zzfxzVar = new zzfxz();
        zzf = zzfxzVar;
        zziee.m39611ixm(zzfxz.class, zzfxzVar);
    }

    private zzfxz() {
    }

    /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì, reason: contains not printable characters */
    public static zzfxy m36535SAaYbLdH() {
        return (zzfxy) zzf.m39634VOXoBRSAaYb();
    }

    /* JADX INFO: renamed from: ᄀíẓü㗩ÎᴵÔᎼýⲱRᇰS㖓AᦤÑᚶa㾳êᯀã㤷æ㞉YᨸÐᙣb㩀Ó㾠LᗇdᇕHბìὥg, reason: contains not printable characters */
    public final /* synthetic */ void m36536RSAaYbLdHg(int i) {
        zziem zziemVar = this.zzb;
        if (!zziemVar.mo39294zyhKqkFVOX()) {
            this.zzb = zziee.m39613xm(zziemVar);
        }
        this.zzb.mo39640LdHgwGPDjtfZ(2);
    }

    @Override // com.google.android.gms.internal.ads.zziee
    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG */
    public final Object mo30285YbLdHgwG(zzied zziedVar, Object obj, Object obj2) {
        zzifx zzidzVar;
        int iOrdinal = zziedVar.ordinal();
        if (iOrdinal == 0) {
            return (byte) 1;
        }
        if (iOrdinal == 2) {
            return zziee.m39615Cixm(zzf, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001ࠞ\u0002ဈ\u0000\u0003ဈ\u0001\u0004ဈ\u0002", new Object[]{"zza", "zzb", zzfxx.f40233zyhKqkFVOX, "zzc", "zzd", "zze"});
        }
        if (iOrdinal == 3) {
            return new zzfxz();
        }
        byte[] bArr = null;
        if (iOrdinal == 4) {
            return new zzfxy(bArr);
        }
        if (iOrdinal == 5) {
            return zzf;
        }
        if (iOrdinal != 6) {
            throw null;
        }
        zzifx zzifxVar = zzg;
        if (zzifxVar != null) {
            return zzifxVar;
        }
        synchronized (zzfxz.class) {
            try {
                zzidzVar = zzg;
                if (zzidzVar == null) {
                    zzidzVar = new zzidz(zzf);
                    zzg = zzidzVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzidzVar;
    }

    /* JADX INFO: renamed from: 㓸Ú㔊zᢟû㢏y㲤ÅᵶÃ㴉Ä㾗ïᅠÝᕄhᣤô㥶KᣒÏ㷓Â, reason: contains not printable characters */
    public final /* synthetic */ void m36537zyhK(String str) {
        str.getClass();
        this.zza |= 1;
        this.zzc = str;
    }
}
