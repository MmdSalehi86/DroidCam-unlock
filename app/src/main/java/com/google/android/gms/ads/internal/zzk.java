package com.google.android.gms.ads.internal;

import android.app.Activity;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import com.google.android.gms.ads.internal.client.zzay;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.internal.ads.zzawn;
import com.google.android.gms.internal.ads.zzawo;
import com.google.android.gms.internal.ads.zzbad;
import com.google.android.gms.internal.ads.zzbah;
import com.google.android.gms.internal.ads.zzbak;
import com.google.android.gms.internal.ads.zzbao;
import com.google.android.gms.internal.ads.zzbiq;
import com.google.android.gms.internal.ads.zzcfr;
import com.google.android.gms.internal.ads.zzfxg;
import com.google.android.gms.internal.ads.zzfyd;
import com.google.android.gms.internal.ads.zzfyx;
import com.google.android.gms.internal.ads.zzhbw;
import java.util.List;
import java.util.Vector;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class zzk implements Runnable, zzbak {

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public static final long f24601OXoBRS = System.currentTimeMillis();

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final zzfxg f24602lCixm;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public final Context f24603EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public boolean f24605RSAaY;

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public final VersionInfoParcel f24606XoBRSAaYbLdHgw;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final Executor f24607zyhKqkFVO;

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public final boolean f24608eUzyhK;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public Context f24609ZsNJMlCixm;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public VersionInfoParcel f24611Cixm;

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public int f24613YbLdHgw;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final boolean f24614LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final boolean f24615jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final List f24616hKqkFVOX = new Vector();

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final AtomicReference f24612EcrQTnpuWeUz = new AtomicReference();

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final AtomicReference f24604VOXoBRSAa = new AtomicReference();

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public final CountDownLatch f24610OXoBRSAa = new CountDownLatch(1);

    public zzk(Context context, VersionInfoParcel versionInfoParcel) {
        this.f24609ZsNJMlCixm = context;
        this.f24603EcrQTnpuWeU = context;
        this.f24611Cixm = versionInfoParcel;
        this.f24606XoBRSAaYbLdHgw = versionInfoParcel;
        ExecutorService executorServiceNewCachedThreadPool = Executors.newCachedThreadPool();
        this.f24607zyhKqkFVO = executorServiceNewCachedThreadPool;
        boolean zBooleanValue = ((Boolean) zzba.m26568ixm().m31377RSAaYb(zzbiq.f30051YbLdHgw)).booleanValue();
        this.f24608eUzyhK = zBooleanValue;
        this.f24602lCixm = zzfxg.m36486zyhKqkFVOX(context, executorServiceNewCachedThreadPool, zBooleanValue);
        this.f24614LdHgwGPDjtfZsNJM = ((Boolean) zzba.m26568ixm().m31377RSAaYb(zzbiq.f29531hKqkFVOX)).booleanValue();
        this.f24615jtfZsNJMlC = ((Boolean) zzba.m26568ixm().m31377RSAaYb(zzbiq.f30281vIEcrQTnpuWeUzy)).booleanValue();
        if (((Boolean) zzba.m26568ixm().m31377RSAaYb(zzbiq.f29627GPDjtfZsNJ)).booleanValue()) {
            this.f24613YbLdHgw = 2;
        } else {
            this.f24613YbLdHgw = 1;
        }
        if (!((Boolean) zzba.m26568ixm().m31377RSAaYb(zzbiq.f29685SAaYbLdHgwGPDjt)).booleanValue()) {
            this.f24605RSAaY = m27367qkFVOXoB();
        }
        if (((Boolean) zzba.m26568ixm().m31377RSAaYb(zzbiq.f29535GPDjtfZsNJMl)).booleanValue()) {
            zzcfr.f31541zyhKqkFVOX.execute(this);
            return;
        }
        zzay.m26560zyhKqkFVOX();
        if (com.google.android.gms.ads.internal.util.client.zzf.m26992EcrQTnpuWeUzy()) {
            zzcfr.f31541zyhKqkFVOX.execute(this);
        } else {
            run();
        }
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public static final zzbah m27356lCixm(Context context, VersionInfoParcel versionInfoParcel, boolean z, boolean z2) {
        zzawn zzawnVarM30280kFVOXoBRSAaY = zzawo.m30280kFVOXoBRSAaY();
        zzawnVarM30280kFVOXoBRSAaY.m30277XoBRSAaYbLdHgw(z);
        zzawnVarM30280kFVOXoBRSAaY.m30278Cixm(versionInfoParcel.f24340hKqkFVOX);
        return zzbah.m30654zyhKqkFVOX(m27357ixm(context), (zzawo) zzawnVarM30280kFVOXoBRSAaY.m39587LdHgwGPDjtfZsNJM(), z2);
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public static final Context m27357ixm(Context context) {
        Context applicationContext = context.getApplicationContext();
        return applicationContext == null ? context : applicationContext;
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    private final void m27358OXoBRSAaYbL(boolean z) {
        String str = this.f24611Cixm.f24340hKqkFVOX;
        Context contextM27357ixm = m27357ixm(this.f24609ZsNJMlCixm);
        zzawn zzawnVarM30280kFVOXoBRSAaY = zzawo.m30280kFVOXoBRSAaY();
        zzawnVarM30280kFVOXoBRSAaY.m30277XoBRSAaYbLdHgw(z);
        zzawnVarM30280kFVOXoBRSAaY.m30278Cixm(str);
        this.f24612EcrQTnpuWeUz.set(zzbao.m30682AaYbLdHgwGPDjtfZ(contextM27357ixm, (zzawo) zzawnVarM30280kFVOXoBRSAaY.m39587LdHgwGPDjtfZsNJM()));
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            if (((Boolean) zzba.m26568ixm().m31377RSAaYb(zzbiq.f29685SAaYbLdHgwGPDjt)).booleanValue()) {
                this.f24605RSAaY = m27367qkFVOXoB();
            }
            boolean z = this.f24611Cixm.f24337RSAaY;
            final boolean z2 = false;
            if (!((Boolean) zzba.m26568ixm().m31377RSAaYb(zzbiq.f30088bLdHgwGPD)).booleanValue() && z) {
                z2 = true;
            }
            if (m27363EcrQTnpuWeU() == 1) {
                m27358OXoBRSAaYbL(z2);
                if (this.f24613YbLdHgw == 2) {
                    this.f24607zyhKqkFVO.execute(new Runnable() { // from class: com.google.android.gms.ads.internal.zzi
                        @Override // java.lang.Runnable
                        public final /* synthetic */ void run() {
                            this.f24598hKqkFVOX.m27372zyhKq(z2);
                        }
                    });
                }
            } else {
                long jCurrentTimeMillis = System.currentTimeMillis();
                try {
                    zzbah zzbahVarM27356lCixm = m27356lCixm(this.f24609ZsNJMlCixm, this.f24611Cixm, z2, this.f24608eUzyhK);
                    this.f24604VOXoBRSAa.set(zzbahVarM27356lCixm);
                    if (this.f24615jtfZsNJMlC && !zzbahVarM27356lCixm.m30655EcrQTnpuWeUzy()) {
                        this.f24613YbLdHgw = 1;
                        m27358OXoBRSAaYbL(z2);
                    }
                } catch (NullPointerException e) {
                    this.f24613YbLdHgw = 1;
                    m27358OXoBRSAaYbL(z2);
                    this.f24602lCixm.mo36490ixm(2031, System.currentTimeMillis() - jCurrentTimeMillis, e);
                }
            }
            this.f24610OXoBRSAa.countDown();
            this.f24609ZsNJMlCixm = null;
            this.f24611Cixm = null;
        } catch (Throwable th) {
            this.f24610OXoBRSAa.countDown();
            this.f24609ZsNJMlCixm = null;
            this.f24611Cixm = null;
            throw th;
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final String m27359EcrQTnpuWeUzy(Context context, byte[] bArr) {
        zzbak zzbakVarM27365DjtfZsNJMl;
        if (!m27370zyhKqkFVOX() || (zzbakVarM27365DjtfZsNJMl = m27365DjtfZsNJMl()) == null) {
            return "";
        }
        m27375zyhKqkFVOX();
        try {
            return zzbakVarM27365DjtfZsNJMl.mo27364lCixm(m27357ixm(context));
        } catch (NullPointerException unused) {
            return "";
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbak
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final String mo27360DjtfZs(Context context, View view, Activity activity) {
        try {
            if (!((Boolean) zzba.m26568ixm().m31377RSAaYb(zzbiq.f29528YbLdHgwGP)).booleanValue()) {
                zzbak zzbakVarM27365DjtfZsNJMl = m27365DjtfZsNJMl();
                if (((Boolean) zzba.m26568ixm().m31377RSAaYb(zzbiq.f29959zyhKqkFV)).booleanValue()) {
                    zzt.m27416qkFVOXoBRSAaY();
                    com.google.android.gms.ads.internal.util.zzs.m27292qkFVOXoB(view, 2, null);
                }
                return zzbakVarM27365DjtfZsNJMl != null ? zzbakVarM27365DjtfZsNJMl.mo27360DjtfZs(context, view, activity) : "";
            }
            if (!m27370zyhKqkFVOX()) {
                return "";
            }
            zzbak zzbakVarM27365DjtfZsNJMl2 = m27365DjtfZsNJMl();
            if (((Boolean) zzba.m26568ixm().m31377RSAaYb(zzbiq.f29959zyhKqkFV)).booleanValue()) {
                zzt.m27416qkFVOXoBRSAaY();
                com.google.android.gms.ads.internal.util.zzs.m27292qkFVOXoB(view, 2, null);
            }
            return zzbakVarM27365DjtfZsNJMl2 != null ? zzbakVarM27365DjtfZsNJMl2.mo27360DjtfZs(context, view, activity) : "";
        } catch (NullPointerException unused) {
            return "";
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbak
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void mo27361RSAaYb(int i, int i2, int i3) {
        zzbak zzbakVarM27365DjtfZsNJMl = m27365DjtfZsNJMl();
        if (zzbakVarM27365DjtfZsNJMl == null) {
            this.f24616hKqkFVOX.add(new Object[]{Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)});
            return;
        }
        m27375zyhKqkFVOX();
        try {
            zzbakVarM27365DjtfZsNJMl.mo27361RSAaYb(i, i2, i3);
        } catch (NullPointerException unused) {
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbak
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final void mo27362fZsNJMl(View view) {
        zzbak zzbakVarM27365DjtfZsNJMl = m27365DjtfZsNJMl();
        if (zzbakVarM27365DjtfZsNJMl != null) {
            try {
                zzbakVarM27365DjtfZsNJMl.mo27362fZsNJMl(view);
            } catch (NullPointerException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final int m27363EcrQTnpuWeU() {
        if (!this.f24614LdHgwGPDjtfZsNJM || this.f24605RSAaY) {
            return this.f24613YbLdHgw;
        }
        return 1;
    }

    @Override // com.google.android.gms.internal.ads.zzbak
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final String mo27364lCixm(Context context) {
        return m27359EcrQTnpuWeUzy(context, null);
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final zzbak m27365DjtfZsNJMl() {
        return m27363EcrQTnpuWeU() == 2 ? (zzbak) this.f24604VOXoBRSAa.get() : (zzbak) this.f24612EcrQTnpuWeUz.get();
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final /* synthetic */ zzfxg m27366RSAaYbLdHgwGP() {
        return this.f24602lCixm;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final boolean m27367qkFVOXoB() {
        Context context = this.f24609ZsNJMlCixm;
        zzh zzhVar = new zzh(this);
        zzfxg zzfxgVar = this.f24602lCixm;
        return new zzfyx(this.f24609ZsNJMlCixm, zzfyd.m36546EcrQTnpuWeUzy(context, zzfxgVar), zzhVar, ((Boolean) zzba.m26568ixm().m31377RSAaYb(zzbiq.f29995MlCixm)).booleanValue()).m36580RSAaYb(1);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final String m27368ixm() {
        int i = this.f24613YbLdHgw;
        int i2 = i - 1;
        if (i != 0) {
            return i2 != 0 ? "2" : "1";
        }
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzbak
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final void mo27369puWeUzyhK(StackTraceElement[] stackTraceElementArr) {
        zzbak zzbakVarM27365DjtfZsNJMl;
        zzbak zzbakVarM27365DjtfZsNJMl2;
        if (((Boolean) zzba.m26568ixm().m31377RSAaYb(zzbiq.f29845vIEcr)).booleanValue()) {
            if (this.f24610OXoBRSAa.getCount() != 0 || (zzbakVarM27365DjtfZsNJMl2 = m27365DjtfZsNJMl()) == null) {
                return;
            }
            try {
                zzbakVarM27365DjtfZsNJMl2.mo27369puWeUzyhK(stackTraceElementArr);
                return;
            } catch (NullPointerException unused) {
                return;
            }
        }
        if (!m27370zyhKqkFVOX() || (zzbakVarM27365DjtfZsNJMl = m27365DjtfZsNJMl()) == null) {
            return;
        }
        try {
            zzbakVarM27365DjtfZsNJMl.mo27369puWeUzyhK(stackTraceElementArr);
        } catch (NullPointerException unused2) {
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final boolean m27370zyhKqkFVOX() {
        try {
            this.f24610OXoBRSAa.await();
            return true;
        } catch (InterruptedException e) {
            int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27059qkFVOXoBRSAaY("Interrupted during GADSignals creation.", e);
            return false;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbak
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final String mo27371YbLdHgwGPDjtfZsN(Context context, String str, View view) {
        return mo27373jtfZsNJMlC(context, str, view, null);
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final /* synthetic */ void m27372zyhKq(boolean z) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            m27356lCixm(this.f24603EcrQTnpuWeU, this.f24606XoBRSAaYbLdHgw, z, this.f24608eUzyhK).m30658qkFVOXoB();
        } catch (NullPointerException e) {
            this.f24602lCixm.mo36490ixm(2027, System.currentTimeMillis() - jCurrentTimeMillis, e);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbak
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final String mo27373jtfZsNJMlC(Context context, String str, View view, Activity activity) {
        if (!m27370zyhKqkFVOX()) {
            return "";
        }
        zzbak zzbakVarM27365DjtfZsNJMl = m27365DjtfZsNJMl();
        if (((Boolean) zzba.m26568ixm().m31377RSAaYb(zzbiq.f29959zyhKqkFV)).booleanValue()) {
            zzt.m27416qkFVOXoBRSAaY();
            com.google.android.gms.ads.internal.util.zzs.m27292qkFVOXoB(view, 4, null);
        }
        if (zzbakVarM27365DjtfZsNJMl == null) {
            return "";
        }
        m27375zyhKqkFVOX();
        try {
            return zzbakVarM27365DjtfZsNJMl.mo27373jtfZsNJMlC(m27357ixm(context), str, view, activity);
        } catch (NullPointerException unused) {
            return "";
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbak
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final String mo27374qkFVOXoBRSAaY(final Context context) {
        try {
            return (String) zzhbw.m37797RSAaYb(new Callable() { // from class: com.google.android.gms.ads.internal.zzj
                @Override // java.util.concurrent.Callable
                public final /* synthetic */ Object call() {
                    return this.f24600zyhKqkFVOX.m27359EcrQTnpuWeUzy(context, null);
                }
            }, this.f24607zyhKqkFVO).get(((Integer) zzba.m26568ixm().m31377RSAaYb(zzbiq.f29884x4ee7de3e)).intValue(), TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException unused) {
            return Integer.toString(17);
        } catch (TimeoutException unused2) {
            return zzbad.m30651zyhKqkFVOX(context, this.f24606XoBRSAaYbLdHgw.f24340hKqkFVOX, f24601OXoBRS, true);
        }
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final void m27375zyhKqkFVOX() {
        List<Object[]> list = this.f24616hKqkFVOX;
        zzbak zzbakVarM27365DjtfZsNJMl = m27365DjtfZsNJMl();
        if (list.isEmpty() || zzbakVarM27365DjtfZsNJMl == null) {
            return;
        }
        for (Object[] objArr : list) {
            try {
                int length = objArr.length;
                if (length == 1) {
                    zzbakVarM27365DjtfZsNJMl.mo27376oBRSAaY((MotionEvent) objArr[0]);
                } else if (length == 3) {
                    zzbakVarM27365DjtfZsNJMl.mo27361RSAaYb(((Integer) objArr[0]).intValue(), ((Integer) objArr[1]).intValue(), ((Integer) objArr[2]).intValue());
                }
            } catch (NullPointerException unused) {
            }
        }
        this.f24616hKqkFVOX.clear();
    }

    @Override // com.google.android.gms.internal.ads.zzbak
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void mo27376oBRSAaY(MotionEvent motionEvent) {
        zzbak zzbakVarM27365DjtfZsNJMl = m27365DjtfZsNJMl();
        if (zzbakVarM27365DjtfZsNJMl == null) {
            this.f24616hKqkFVOX.add(new Object[]{motionEvent});
            return;
        }
        m27375zyhKqkFVOX();
        try {
            zzbakVarM27365DjtfZsNJMl.mo27376oBRSAaY(motionEvent);
        } catch (NullPointerException unused) {
        }
    }
}
