package com.google.android.gms.internal.ads;

import androidx.media3.database.KFkI.NSeizlmZ;
import com.applovin.shadow.okio.Segment;
import com.applovin.shadow.okio.internal.Buffer;

/* JADX INFO: loaded from: classes2.dex */
public final class zzawq extends zziee implements zzifq {
    private static final zzawq zzu;
    private static volatile zzifx zzv;
    private int zza;
    private long zzc;
    private int zzg;
    private long zzi;
    private long zzl;
    private long zzm;
    private int zzo;
    private int zzp;
    private zzieq zzb = zziee.m39616hKqkFVOX();
    private String zzd = "";
    private String zze = "";
    private String zzf = "";
    private String zzh = "";
    private String zzj = "";
    private String zzk = "";
    private zziem zzn = zziee.m39602lCixm();

    static {
        zzawq zzawqVar = new zzawq();
        zzu = zzawqVar;
        zziee.m39611ixm(zzawq.class, zzawqVar);
    }

    private zzawq() {
    }

    /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì, reason: contains not printable characters */
    public static zzawp m30305SAaYbLdH() {
        return (zzawp) zzu.m39634VOXoBRSAaYb();
    }

    /* JADX INFO: renamed from: ᄀíẓü㗩ÎᴵÔᎼýⲱRᇰS㖓AᦤÑᚶa㾳êᯀã㤷æ㞉YᨸÐᙣb㩀Ó㾠LᗇdᇕHბìὥg, reason: contains not printable characters */
    public final /* synthetic */ void m30306RSAaYbLdHg(long j) {
        this.zza |= 1;
        this.zzc = j;
    }

    /* JADX INFO: renamed from: ኗÃᏀÄ㛮ï㚪Ýᮅh㸳ô㗂K㱳ÏᢘÂናq㬅Í㡍kᣄFᡰV㦬çᘶO㮷ÕẞØᛷX㯼ÞᵿöㆄÒⶰä㳚oፒB㭙íᅮü㪢Î, reason: contains not printable characters */
    public final /* synthetic */ void m30307hKqkFVOXoB(String str) {
        str.getClass();
        this.zza |= 32;
        this.zzh = str;
    }

    /* JADX INFO: renamed from: ፓÊ㔑Ü㞈ÆችªタºᡥE㨲cリr㻠îᓤQႥø㬜TᘸnኳÌ㻯pᇷu㽜Wᡵõ, reason: contains not printable characters */
    public final /* synthetic */ void m30308EcrQTnpuW(String str) {
        str.getClass();
        this.zza |= 8;
        this.zzf = str;
    }

    /* JADX INFO: renamed from: ᑭÅᄑÃᗢÄᘽïₖÝⲇh㔗ô㧯K㯋Ï㩣Âᥞq㜠Í㣒kᇑF㖌V㼐çᔑOᣑÕᆚØᰉXỖÞ㓠ö㫤ÒỹäẋoᠬBጚíᐁüᗤÎ㠯Ôᝏý㐐RዷS, reason: contains not printable characters */
    public final /* synthetic */ void m30309x30d4d93a(String str) {
        str.getClass();
        this.zza |= 128;
        this.zzj = str;
    }

    /* JADX INFO: renamed from: ᗰC㑍µ㗿ñᯚåᇞi㻢xὶmᱨË㩍ë㞎ⱼ㴀㗾ᦏᅀⵓㅸ㬟ₙቘḸᅉከⴽ㣕㠠㵆ሁᖣ, reason: contains not printable characters */
    public final /* synthetic */ void m30310Cixm() {
        this.zzb = zziee.m39616hKqkFVOX();
    }

    /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H, reason: contains not printable characters */
    public final /* synthetic */ void m30311AaYbLdH(String str) {
        str.getClass();
        this.zza |= 256;
        this.zzk = str;
    }

    /* JADX INFO: renamed from: ᥑÍ㿎k㴓FᑓVὡçⵒOᖠÕᮔØᤋX㦾Þⴅö㢯Ò㳬äₗoᎳB㓼í㷤üᙑÎ㿄Ô㸘ýᏪRᏒSᗝAỵÑ㒟aᘤêⴔãᛘæႁY, reason: contains not printable characters */
    public final /* synthetic */ void m30312kFVOXoBRSAaY(String str) {
        str.getClass();
        this.zza |= 2;
        this.zzd = str;
    }

    /* JADX INFO: renamed from: ⰎHᯙìᐉg㼑w㲅áᾞGᬰPᇵDΩjᒾÇ㹵tⲗâᡚÛ㣷f, reason: contains not printable characters */
    public final /* synthetic */ void m30313HgwGPDjtf(int i) {
        this.zzo = zzbdv.m30864zyhKqkFVOX(i);
        this.zza |= 2048;
    }

    /* JADX INFO: renamed from: ⱘx㯎m㮟Ë㠊ë㠢ㅻ㟡Ꮎᮃ㡙㚷㟉ᦍㆢ, reason: contains not printable characters */
    public final /* synthetic */ void m30314xm(long j) {
        this.zza |= Segment.SHARE_MINIMUM;
        this.zzm = j;
    }

    /* JADX INFO: renamed from: ふÂᶂqᖪÍ㼆k㽩F㯲Vⴠç㷠OᡂÕ㞒ØᗯXᶳÞ㑒ö㭿Ò㜼ä㿻oᨴB〳íጢüợÎ, reason: contains not printable characters */
    public final /* synthetic */ void m30315qkFVOXoB(Iterable iterable) {
        zziem zziemVar = this.zzn;
        if (!zziemVar.mo39294zyhKqkFVOX()) {
            this.zzn = zziee.m39613xm(zziemVar);
        }
        zzicj.m39280RSAaYbLdHgwGP(iterable, this.zzn);
    }

    /* JADX INFO: renamed from: 㓸Ú㔊zᢟû㢏y㲤ÅᵶÃ㴉Ä㾗ïᅠÝᕄhᣤô㥶KᣒÏ㷓Â, reason: contains not printable characters */
    public final /* synthetic */ void m30316zyhK(zzaxi zzaxiVar) {
        zzaxiVar.getClass();
        zzieq zzieqVar = this.zzb;
        if (!zzieqVar.mo39294zyhKqkFVOX()) {
            this.zzb = zziee.m39608EcrQTnpuWeUz(zzieqVar);
        }
        this.zzb.add(zzaxiVar);
    }

    /* JADX INFO: renamed from: 㘎s㜥N㙇JↈÀᴅð㕞MᘈéᙪúⰠlⰻþⴾùᲘòᓡÿ㦻C, reason: contains not printable characters */
    public final /* synthetic */ void m30317sNJMlC(int i) {
        this.zzg = i - 1;
        this.zza |= 16;
    }

    /* JADX INFO: renamed from: 㬾JሷÀ㸂ð㳽Mፊé㧼úᳵlᅈþ㹓ùⴴò㤽ÿổC, reason: contains not printable characters */
    public final /* synthetic */ void m30318JMlC(String str) {
        str.getClass();
        this.zza |= 4;
        this.zze = str;
    }

    /* JADX INFO: renamed from: 㺨ä㮑oጊB㨭íᦈü㼙ÎḓÔ㸚ý㗗R㴩SᇋA㣑Ñᠵa㯅ê㿌ã㴊æ㠌YᓉÐᗚbᕛÓᴠL㟎d㬚H㔿ìᇒgᏑwឰáᨧGᨀP㑹D, reason: contains not printable characters */
    public final /* synthetic */ void m30319oBRSAaYbLdHgwGPD(int i) {
        this.zzp = 1;
        this.zza |= Buffer.SEGMENTING_THRESHOLD;
    }

    /* JADX INFO: renamed from: 㺴o㑼Bᙌíᇤü㿰Î㕗ÔὌýᖨRᨓSニAᾕÑ㓷aᙬêᙽã㣦æ㚋YỼÐᲬb, reason: contains not printable characters */
    public final /* synthetic */ void m30320oBRSAaYb(long j) {
        this.zza |= 512;
        this.zzl = j;
    }

    /* JADX INFO: renamed from: 㼙jḓÇ㸚t㗗â㴩Ûᇋf㣑Áᠵà㯅Z㿌è㴊Ù㠌sᓉNᗚJᕛÀᴠð㟎M㬚é㔿úᇒl, reason: contains not printable characters */
    public final /* synthetic */ void m30321jtfZsNJMl(long j) {
        this.zza |= 64;
        this.zzi = j;
    }

    @Override // com.google.android.gms.internal.ads.zziee
    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG */
    public final Object mo30285YbLdHgwG(zzied zziedVar, Object obj, Object obj2) {
        zzifx zzidzVar;
        int iOrdinal = zziedVar.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    byte[] bArr = null;
                    if (iOrdinal != 4) {
                        if (iOrdinal != 5) {
                            if (iOrdinal == 6) {
                                zzifx zzifxVar = zzv;
                                if (zzifxVar == null) {
                                    synchronized (zzawq.class) {
                                        try {
                                            zzidzVar = zzv;
                                            if (zzidzVar == null) {
                                                zzidzVar = new zzidz(zzu);
                                                zzv = zzidzVar;
                                            }
                                        } catch (Throwable th) {
                                            throw th;
                                        }
                                    }
                                    return zzidzVar;
                                }
                                return zzifxVar;
                            }
                            throw null;
                        }
                        return zzu;
                    }
                    return new zzawp(bArr);
                }
                return new zzawq();
            }
            return zziee.m39615Cixm(zzu, "\u0004\u000f\u0000\u0001\bB\u000f\u0000\u0002\u0000\b\u001b\u0015ဂ\u0000\u0016ဈ\u0001\u0017ဈ\u0002\u0018ဈ\u0003\u0019᠌\u0004(ဈ\u0005)ဂ\u0006<ဈ\u0007=ဈ\b>ဂ\t?ဂ\n@'Aဌ\u000bBဌ\f", new Object[]{"zza", "zzb", zzaxi.class, "zzc", "zzd", "zze", "zzf", "zzg", zzaxg.f28658zyhKqkFVOX, "zzh", "zzi", NSeizlmZ.NFva, "zzk", "zzl", "zzm", "zzn", "zzo", "zzp"});
        }
        return (byte) 1;
    }
}
