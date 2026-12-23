package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzihz extends zziee implements zzifq {
    private static final zzihz zzb;
    private static volatile zzifx zzc;
    private zzieq zza = zziee.m39616hKqkFVOX();

    static {
        zzihz zzihzVar = new zzihz();
        zzb = zzihzVar;
        zziee.m39611ixm(zzihz.class, zzihzVar);
    }

    private zzihz() {
    }

    /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì, reason: contains not printable characters */
    public static zzihy m39914SAaYbLdH() {
        return (zzihy) zzb.m39634VOXoBRSAaYb();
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
            return zziee.m39615Cixm(zzb, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zza", zzihx.class});
        }
        if (iOrdinal == 3) {
            return new zzihz();
        }
        byte[] bArr = null;
        if (iOrdinal == 4) {
            return new zzihy(bArr);
        }
        if (iOrdinal == 5) {
            return zzb;
        }
        if (iOrdinal != 6) {
            throw null;
        }
        zzifx zzifxVar = zzc;
        if (zzifxVar != null) {
            return zzifxVar;
        }
        synchronized (zzihz.class) {
            try {
                zzidzVar = zzc;
                if (zzidzVar == null) {
                    zzidzVar = new zzidz(zzb);
                    zzc = zzidzVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzidzVar;
    }

    /* JADX INFO: renamed from: 㓸Ú㔊zᢟû㢏y㲤ÅᵶÃ㴉Ä㾗ïᅠÝᕄhᣤô㥶KᣒÏ㷓Â, reason: contains not printable characters */
    public final /* synthetic */ void m39915zyhK(zzihx zzihxVar) {
        zzihxVar.getClass();
        zzieq zzieqVar = this.zza;
        if (!zzieqVar.mo39294zyhKqkFVOX()) {
            this.zza = zziee.m39608EcrQTnpuWeUz(zzieqVar);
        }
        this.zza.add(zzihxVar);
    }
}
