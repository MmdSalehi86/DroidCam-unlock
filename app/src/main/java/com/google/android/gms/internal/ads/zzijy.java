package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzijy extends zziee implements zzifq {
    private static final zzijy zzl;
    private static volatile zzifx zzm;
    private int zza;
    private int zzb;
    private zziiz zzd;
    private zzijd zze;
    private int zzf;
    private int zzi;
    private byte zzk = 2;
    private String zzc = "";
    private zziem zzg = zziee.m39602lCixm();
    private String zzh = "";
    private zzieq zzj = zziee.m39616hKqkFVOX();

    static {
        zzijy zzijyVar = new zzijy();
        zzl = zzijyVar;
        zziee.m39611ixm(zzijy.class, zzijyVar);
    }

    private zzijy() {
    }

    /* JADX INFO: renamed from: ᗰC㑍µ㗿ñᯚåᇞi㻢xὶmᱨË㩍ë㞎ⱼ㴀㗾ᦏᅀⵓㅸ㬟ₙቘḸᅉከⴽ㣕㠠㵆ሁᖣ, reason: contains not printable characters */
    public static zzijx m39974Cixm() {
        return (zzijx) zzl.m39634VOXoBRSAaYb();
    }

    /* JADX INFO: renamed from: ᄀíẓü㗩ÎᴵÔᎼýⲱRᇰS㖓AᦤÑᚶa㾳êᯀã㤷æ㞉YᨸÐᙣb㩀Ó㾠LᗇdᇕHბìὥg, reason: contains not printable characters */
    public final /* synthetic */ void m39975RSAaYbLdHg(int i) {
        this.zza |= 1;
        this.zzb = i;
    }

    /* JADX INFO: renamed from: ፓÊ㔑Ü㞈ÆችªタºᡥE㨲cリr㻠îᓤQႥø㬜TᘸnኳÌ㻯pᇷu㽜Wᡵõ, reason: contains not printable characters */
    public final /* synthetic */ void m39976EcrQTnpuW(String str) {
        str.getClass();
        zzieq zzieqVar = this.zzj;
        if (!zzieqVar.mo39294zyhKqkFVOX()) {
            this.zzj = zziee.m39608EcrQTnpuWeUz(zzieqVar);
        }
        this.zzj.add(str);
    }

    /* JADX INFO: renamed from: ᥑÍ㿎k㴓FᑓVὡçⵒOᖠÕᮔØᤋX㦾Þⴅö㢯Ò㳬äₗoᎳB㓼í㷤üᙑÎ㿄Ô㸘ýᏪRᏒSᗝAỵÑ㒟aᘤêⴔãᛘæႁY, reason: contains not printable characters */
    public final /* synthetic */ void m39977kFVOXoBRSAaY(String str) {
        str.getClass();
        this.zza |= 2;
        this.zzc = str;
    }

    /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì, reason: contains not printable characters */
    public final String m39978SAaYbLdH() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zziee
    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG */
    public final Object mo30285YbLdHgwG(zzied zziedVar, Object obj, Object obj2) {
        zzifx zzidzVar;
        byte[] bArr = null;
        switch (zziedVar) {
            case GET_MEMOIZED_IS_INITIALIZED:
                return Byte.valueOf(this.zzk);
            case SET_MEMOIZED_IS_INITIALIZED:
                this.zzk = obj == null ? (byte) 0 : (byte) 1;
                return null;
            case BUILD_MESSAGE_INFO:
                return zziee.m39615Cixm(zzl, "\u0001\t\u0000\u0001\u0001\t\t\u0000\u0002\u0003\u0001ᔄ\u0000\u0002ဈ\u0001\u0003ᐉ\u0002\u0004ᐉ\u0003\u0005င\u0004\u0006\u0016\u0007ဈ\u0005\b᠌\u0006\t\u001a", new Object[]{"zza", "zzb", "zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", zzijv.f43645zyhKqkFVOX, "zzj"});
            case NEW_MUTABLE_INSTANCE:
                return new zzijy();
            case NEW_BUILDER:
                return new zzijx(bArr);
            case GET_DEFAULT_INSTANCE:
                return zzl;
            case GET_PARSER:
                zzifx zzifxVar = zzm;
                if (zzifxVar != null) {
                    return zzifxVar;
                }
                synchronized (zzijy.class) {
                    try {
                        zzidzVar = zzm;
                        if (zzidzVar == null) {
                            zzidzVar = new zzidz(zzl);
                            zzm = zzidzVar;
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
    public final int m39979zyhK() {
        return this.zzj.size();
    }

    /* JADX INFO: renamed from: 㬾JሷÀ㸂ð㳽Mፊé㧼úᳵlᅈþ㹓ùⴴò㤽ÿổC, reason: contains not printable characters */
    public final /* synthetic */ void m39980JMlC(zziiz zziizVar) {
        zziizVar.getClass();
        this.zzd = zziizVar;
        this.zza |= 4;
    }

    /* JADX INFO: renamed from: 㼙jḓÇ㸚t㗗â㴩Ûᇋf㣑Áᠵà㯅Z㿌è㴊Ù㠌sᓉNᗚJᕛÀᴠð㟎M㬚é㔿úᇒl, reason: contains not printable characters */
    public final /* synthetic */ void m39981jtfZsNJMl(int i) {
        this.zzi = i - 1;
        this.zza |= 64;
    }
}
