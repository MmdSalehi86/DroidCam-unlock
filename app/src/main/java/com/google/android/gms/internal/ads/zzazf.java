package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzazf extends zziee implements zzifq {
    private static final zzazf zzf;
    private static volatile zzifx zzg;
    private int zza;
    private zzieq zzb = zziee.m39616hKqkFVOX();
    private zzida zzc = zzida.f43338EcrQTnpuWeUz;
    private int zzd = 1;
    private int zze = 1;

    static {
        zzazf zzazfVar = new zzazf();
        zzf = zzazfVar;
        zziee.m39611ixm(zzazf.class, zzazfVar);
    }

    private zzazf() {
    }

    /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì, reason: contains not printable characters */
    public static zzaze m30628SAaYbLdH() {
        return (zzaze) zzf.m39634VOXoBRSAaYb();
    }

    /* JADX INFO: renamed from: ᗰC㑍µ㗿ñᯚåᇞi㻢xὶmᱨË㩍ë㞎ⱼ㴀㗾ᦏᅀⵓㅸ㬟ₙቘḸᅉከⴽ㣕㠠㵆ሁᖣ, reason: contains not printable characters */
    public final /* synthetic */ void m30629Cixm(zzida zzidaVar) {
        zzidaVar.getClass();
        this.zza |= 1;
        this.zzc = zzidaVar;
    }

    /* JADX INFO: renamed from: ᥑÍ㿎k㴓FᑓVὡçⵒOᖠÕᮔØᤋX㦾Þⴅö㢯Ò㳬äₗoᎳB㓼í㷤üᙑÎ㿄Ô㸘ýᏪRᏒSᗝAỵÑ㒟aᘤêⴔãᛘæႁY, reason: contains not printable characters */
    public final /* synthetic */ void m30630kFVOXoBRSAaY(int i) {
        this.zzd = 4;
        this.zza |= 2;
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
            return zziee.m39615Cixm(zzf, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001\u001c\u0002ည\u0000\u0003᠌\u0001\u0004᠌\u0002", new Object[]{"zza", "zzb", "zzc", "zzd", zzayz.f28669zyhKqkFVOX, "zze", zzayv.f28667zyhKqkFVOX});
        }
        if (iOrdinal == 3) {
            return new zzazf();
        }
        byte[] bArr = null;
        if (iOrdinal == 4) {
            return new zzaze(bArr);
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
        synchronized (zzazf.class) {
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
    public final /* synthetic */ void m30631zyhK(zzida zzidaVar) {
        zzidaVar.getClass();
        zzieq zzieqVar = this.zzb;
        if (!zzieqVar.mo39294zyhKqkFVOX()) {
            this.zzb = zziee.m39608EcrQTnpuWeUz(zzieqVar);
        }
        this.zzb.add(zzidaVar);
    }

    /* JADX INFO: renamed from: 㬾JሷÀ㸂ð㳽Mፊé㧼úᳵlᅈþ㹓ùⴴò㤽ÿổC, reason: contains not printable characters */
    public final /* synthetic */ void m30632JMlC(int i) {
        this.zze = i - 1;
        this.zza |= 4;
    }
}
