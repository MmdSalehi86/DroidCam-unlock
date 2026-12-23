package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzhdh extends zziee implements zzifq {
    private static final zzhdh zzb;
    private static volatile zzifx zzc;
    private zzieq zza = zziee.m39616hKqkFVOX();

    static {
        zzhdh zzhdhVar = new zzhdh();
        zzb = zzhdhVar;
        zziee.m39611ixm(zzhdh.class, zzhdhVar);
    }

    private zzhdh() {
    }

    /* JADX INFO: renamed from: 㓸Ú㔊zᢟû㢏y㲤ÅᵶÃ㴉Ä㾗ïᅠÝᕄhᣤô㥶KᣒÏ㷓Â, reason: contains not printable characters */
    public static zzhde m37854zyhK() {
        return (zzhde) zzb.m39634VOXoBRSAaYb();
    }

    /* JADX INFO: renamed from: ᗰC㑍µ㗿ñᯚåᇞi㻢xὶmᱨË㩍ë㞎ⱼ㴀㗾ᦏᅀⵓㅸ㬟ₙቘḸᅉከⴽ㣕㠠㵆ሁᖣ, reason: contains not printable characters */
    public final /* synthetic */ void m37855Cixm(zzhdg zzhdgVar) {
        zzhdgVar.getClass();
        zzieq zzieqVar = this.zza;
        if (!zzieqVar.mo39294zyhKqkFVOX()) {
            this.zza = zziee.m39608EcrQTnpuWeUz(zzieqVar);
        }
        this.zza.add(zzhdgVar);
    }

    /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì, reason: contains not printable characters */
    public final int m37856SAaYbLdH() {
        return this.zza.size();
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
            return zziee.m39615Cixm(zzb, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zza", zzhdg.class});
        }
        if (iOrdinal == 3) {
            return new zzhdh();
        }
        byte[] bArr = null;
        if (iOrdinal == 4) {
            return new zzhde(bArr);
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
        synchronized (zzhdh.class) {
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
}
