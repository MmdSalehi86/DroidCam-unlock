package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zziiz extends zziee implements zzifq {
    private static final zziiz zzh;
    private static volatile zzifx zzi;
    private int zza;
    private zziiy zzb;
    private zzida zzd;
    private zzida zze;
    private int zzf;
    private byte zzg = 2;
    private zzieq zzc = zziee.m39616hKqkFVOX();

    static {
        zziiz zziizVar = new zziiz();
        zzh = zziizVar;
        zziee.m39611ixm(zziiz.class, zziizVar);
    }

    private zziiz() {
        zzida zzidaVar = zzida.f43338EcrQTnpuWeUz;
        this.zzd = zzidaVar;
        this.zze = zzidaVar;
    }

    /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì, reason: contains not printable characters */
    public static zziiw m39948SAaYbLdH() {
        return (zziiw) zzh.m39634VOXoBRSAaYb();
    }

    @Override // com.google.android.gms.internal.ads.zziee
    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG */
    public final Object mo30285YbLdHgwG(zzied zziedVar, Object obj, Object obj2) {
        zzifx zzidzVar;
        byte[] bArr = null;
        switch (zziedVar) {
            case GET_MEMOIZED_IS_INITIALIZED:
                return Byte.valueOf(this.zzg);
            case SET_MEMOIZED_IS_INITIALIZED:
                this.zzg = obj == null ? (byte) 0 : (byte) 1;
                return null;
            case BUILD_MESSAGE_INFO:
                return zziee.m39615Cixm(zzh, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0001\u0001\u0001ဉ\u0000\u0002Л\u0003ည\u0001\u0004ည\u0002\u0005င\u0003", new Object[]{"zza", "zzb", "zzc", zziiv.class, "zzd", "zze", "zzf"});
            case NEW_MUTABLE_INSTANCE:
                return new zziiz();
            case NEW_BUILDER:
                return new zziiw(bArr);
            case GET_DEFAULT_INSTANCE:
                return zzh;
            case GET_PARSER:
                zzifx zzifxVar = zzi;
                if (zzifxVar != null) {
                    return zzifxVar;
                }
                synchronized (zziiz.class) {
                    try {
                        zzidzVar = zzi;
                        if (zzidzVar == null) {
                            zzidzVar = new zzidz(zzh);
                            zzi = zzidzVar;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return zzidzVar;
            default:
                throw null;
        }
    }

    /* JADX INFO: renamed from: 㓸Ú㔊zᢟû㢏y㲤ÅᵶÃ㴉Ä㾗ïᅠÝᕄhᣤô㥶KᣒÏ㷓Â, reason: contains not printable characters */
    public final /* synthetic */ void m39949zyhK(zziiv zziivVar) {
        zziivVar.getClass();
        zzieq zzieqVar = this.zzc;
        if (!zzieqVar.mo39294zyhKqkFVOX()) {
            this.zzc = zziee.m39608EcrQTnpuWeUz(zzieqVar);
        }
        this.zzc.add(zziivVar);
    }
}
