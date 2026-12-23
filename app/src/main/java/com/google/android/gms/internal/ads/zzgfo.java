package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgfo extends zziee implements zzifq {
    private static final zzgfo zzf;
    private static volatile zzifx zzg;
    private int zza;
    private zzgfq zzb;
    private zzida zzc;
    private zzida zzd;
    private int zze;

    static {
        zzgfo zzgfoVar = new zzgfo();
        zzf = zzgfoVar;
        zziee.m39611ixm(zzgfo.class, zzgfoVar);
    }

    private zzgfo() {
        zzida zzidaVar = zzida.f43338EcrQTnpuWeUz;
        this.zzc = zzidaVar;
        this.zzd = zzidaVar;
    }

    /* JADX INFO: renamed from: ᄀíẓü㗩ÎᴵÔᎼýⲱRᇰS㖓AᦤÑᚶa㾳êᯀã㤷æ㞉YᨸÐᙣb㩀Ó㾠LᗇdᇕHბìὥg, reason: contains not printable characters */
    public static zzgfn m36947RSAaYbLdHg() {
        return (zzgfn) zzf.m39634VOXoBRSAaYb();
    }

    /* JADX INFO: renamed from: ፓÊ㔑Ü㞈ÆችªタºᡥE㨲cリr㻠îᓤQႥø㬜TᘸnኳÌ㻯pᇷu㽜Wᡵõ, reason: contains not printable characters */
    public final /* synthetic */ void m36949EcrQTnpuW(zzida zzidaVar) {
        zzidaVar.getClass();
        this.zza |= 4;
        this.zzd = zzidaVar;
    }

    /* JADX INFO: renamed from: ᑭÅᄑÃᗢÄᘽïₖÝⲇh㔗ô㧯K㯋Ï㩣Âᥞq㜠Í㣒kᇑF㖌V㼐çᔑOᣑÕᆚØᰉXỖÞ㓠ö㫤ÒỹäẋoᠬBጚíᐁüᗤÎ㠯Ôᝏý㐐RዷS, reason: contains not printable characters */
    public final /* synthetic */ void m36950x30d4d93a(int i) {
        this.zze = i - 1;
        this.zza |= 8;
    }

    /* JADX INFO: renamed from: ᗰC㑍µ㗿ñᯚåᇞi㻢xὶmᱨË㩍ë㞎ⱼ㴀㗾ᦏᅀⵓㅸ㬟ₙቘḸᅉከⴽ㣕㠠㵆ሁᖣ, reason: contains not printable characters */
    public final zzida m36951Cixm() {
        return this.zzd;
    }

    /* JADX INFO: renamed from: ᥑÍ㿎k㴓FᑓVὡçⵒOᖠÕᮔØᤋX㦾Þⴅö㢯Ò㳬äₗoᎳB㓼í㷤üᙑÎ㿄Ô㸘ýᏪRᏒSᗝAỵÑ㒟aᘤêⴔãᛘæႁY, reason: contains not printable characters */
    public final /* synthetic */ void m36952kFVOXoBRSAaY(zzgfq zzgfqVar) {
        zzgfqVar.getClass();
        this.zzb = zzgfqVar;
        this.zza |= 1;
    }

    /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì, reason: contains not printable characters */
    public final zzgfq m36953SAaYbLdH() {
        zzgfq zzgfqVar = this.zzb;
        return zzgfqVar == null ? zzgfq.m36961EcrQTnpuW() : zzgfqVar;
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
            return zziee.m39615Cixm(zzf, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002ည\u0001\u0003ည\u0002\u0004᠌\u0003", new Object[]{"zza", "zzb", "zzc", "zzd", "zze", zzgge.f40754zyhKqkFVOX});
        }
        if (iOrdinal == 3) {
            return new zzgfo();
        }
        byte[] bArr = null;
        if (iOrdinal == 4) {
            return new zzgfn(bArr);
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
        synchronized (zzgfo.class) {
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
    public final zzida m36954zyhK() {
        return this.zzc;
    }

    /* JADX INFO: renamed from: 㬾JሷÀ㸂ð㳽Mፊé㧼úᳵlᅈþ㹓ùⴴò㤽ÿổC, reason: contains not printable characters */
    public final /* synthetic */ void m36955JMlC(zzida zzidaVar) {
        zzidaVar.getClass();
        this.zza |= 2;
        this.zzc = zzidaVar;
    }

    /* JADX INFO: renamed from: 㼙jḓÇ㸚t㗗â㴩Ûᇋf㣑Áᠵà㯅Z㿌è㴊Ù㠌sᓉNᗚJᕛÀᴠð㟎M㬚é㔿úᇒl, reason: contains not printable characters */
    public final int m36956jtfZsNJMl() {
        int iM36995zyhKqkFVOX = zzggf.m36995zyhKqkFVOX(this.zze);
        if (iM36995zyhKqkFVOX == 0) {
            return 1;
        }
        return iM36995zyhKqkFVOX;
    }
}
