package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbah implements zzbak {

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public static zzbah f28907VOXoBRSAaYb;

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final zzbds f28908lCixm;

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public volatile boolean f28909xb13f1487;

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public volatile boolean f28910OXoBRS;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final zzfyx f28912VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final zzfyz f28913RSAaY;

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public final zzbbt f28914XoBRSAaYbLdHgw;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final Executor f28915zyhKqkFVO;

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public final zzbbk f28916eUzyhK;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final zzfyw f28917ZsNJMlCixm;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public final zzbcb f28919Cixm;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final zzfyq f28920EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final zzbbm f28922LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final zzfxg f28923jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Context f28924hKqkFVOX;

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public volatile long f28918OXoBRSAa = 0;

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public final Object f28921YbLdHgw = new Object();

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public final CountDownLatch f28911EcrQTnpuWeU = new CountDownLatch(1);

    public zzbah(Context context, zzfxg zzfxgVar, zzfyq zzfyqVar, zzfyx zzfyxVar, zzfyz zzfyzVar, zzbbm zzbbmVar, Executor executor, zzfxb zzfxbVar, zzbds zzbdsVar, zzbcb zzbcbVar, zzbbt zzbbtVar, zzbbk zzbbkVar) {
        this.f28909xb13f1487 = false;
        this.f28924hKqkFVOX = context;
        this.f28923jtfZsNJMlC = zzfxgVar;
        this.f28920EcrQTnpuWeUz = zzfyqVar;
        this.f28912VOXoBRSAa = zzfyxVar;
        this.f28913RSAaY = zzfyzVar;
        this.f28922LdHgwGPDjtfZsNJM = zzbbmVar;
        this.f28915zyhKqkFVO = executor;
        this.f28908lCixm = zzbdsVar;
        this.f28919Cixm = zzbcbVar;
        this.f28914XoBRSAaYbLdHgw = zzbbtVar;
        this.f28916eUzyhK = zzbbkVar;
        this.f28909xb13f1487 = false;
        this.f28917ZsNJMlCixm = new zzbaf(this, zzfxbVar);
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public static synchronized zzbah m30653DjtfZsNJMl(Context context, Executor executor, zzfxi zzfxiVar, boolean z) {
        try {
            if (f28907VOXoBRSAaYb == null) {
                zzfxg zzfxgVarM36486zyhKqkFVOX = zzfxg.m36486zyhKqkFVOX(context, executor, z);
                zzbav zzbavVarM30690zyhKqkFVOX = zzbav.m30690zyhKqkFVOX(context);
                zzbcb zzbcbVarM30794zyhKqkFVOX = zzbcb.m30794zyhKqkFVOX(context, executor);
                zzbbt zzbbtVar = new zzbbt();
                zzbbk zzbbkVar = new zzbbk();
                zzfxw zzfxwVarM36528zyhKqkFVOX = zzfxw.m36528zyhKqkFVOX(context, executor, zzfxgVarM36486zyhKqkFVOX, zzfxiVar);
                zzbbl zzbblVar = new zzbbl(context);
                zzbbm zzbbmVar = new zzbbm(zzfxiVar, zzfxwVarM36528zyhKqkFVOX, new zzbbz(context, zzbblVar), zzbblVar, zzbavVarM30690zyhKqkFVOX, zzbcbVarM30794zyhKqkFVOX, zzbbtVar, zzbbkVar);
                zzbds zzbdsVarM36546EcrQTnpuWeUzy = zzfyd.m36546EcrQTnpuWeUzy(context, zzfxgVarM36486zyhKqkFVOX);
                zzfxb zzfxbVar = new zzfxb();
                zzbah zzbahVar = new zzbah(context, zzfxgVarM36486zyhKqkFVOX, new zzfyq(context, zzbdsVarM36546EcrQTnpuWeUzy), new zzfyx(context, zzbdsVarM36546EcrQTnpuWeUzy, new zzbae(zzfxgVarM36486zyhKqkFVOX), ((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29995MlCixm)).booleanValue()), new zzfyz(context, zzbbmVar, zzfxgVarM36486zyhKqkFVOX, zzfxbVar, false), zzbbmVar, executor, zzfxbVar, zzbdsVarM36546EcrQTnpuWeUzy, zzbcbVarM30794zyhKqkFVOX, zzbbtVar, zzbbkVar);
                f28907VOXoBRSAaYb = zzbahVar;
                zzbahVar.m30660ixm();
                f28907VOXoBRSAaYb.m30658qkFVOXoB();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f28907VOXoBRSAaYb;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static synchronized zzbah m30654zyhKqkFVOX(Context context, zzawo zzawoVar, boolean z) {
        zzfxh zzfxhVarM36502puWeUzyhK;
        zzfxhVarM36502puWeUzyhK = zzfxi.m36502puWeUzyhK();
        zzfxhVarM36502puWeUzyhK.mo36498zyhKqkFVOX(zzawoVar.m30284SAaYbLdH());
        zzfxhVarM36502puWeUzyhK.mo36494EcrQTnpuWeUzy(zzawoVar.m30286zyhK());
        return m30653DjtfZsNJMl(context, Executors.newCachedThreadPool(), zzfxhVarM36502puWeUzyhK.mo36497puWeUzyhK(), z);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final synchronized boolean m30655EcrQTnpuWeUzy() {
        return this.f28909xb13f1487;
    }

    @Override // com.google.android.gms.internal.ads.zzbak
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public final String mo27360DjtfZs(Context context, View view, Activity activity) {
        this.f28919Cixm.m30795EcrQTnpuWeUzy();
        this.f28914XoBRSAaYbLdHgw.m30761EcrQTnpuWeUzy(context, view);
        m30658qkFVOXoB();
        zzfxj zzfxjVarM36590EcrQTnpuWeUzy = this.f28913RSAaY.m36590EcrQTnpuWeUzy();
        if (zzfxjVarM36590EcrQTnpuWeUzy == null) {
            return "";
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strMo36511RSAaYb = zzfxjVarM36590EcrQTnpuWeUzy.mo36511RSAaYb(context, null, view, activity);
        this.f28923jtfZsNJMlC.m36489RSAaYb(5002, System.currentTimeMillis() - jCurrentTimeMillis, strMo36511RSAaYb, null);
        return strMo36511RSAaYb;
    }

    @Override // com.google.android.gms.internal.ads.zzbak
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final void mo27361RSAaYb(int i, int i2, int i3) {
        DisplayMetrics displayMetrics;
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30165GPDjtfZsNJMl)).booleanValue() || (displayMetrics = this.f28924hKqkFVOX.getResources().getDisplayMetrics()) == null) {
            return;
        }
        float f = i;
        float f2 = displayMetrics.density;
        float f3 = i2;
        MotionEvent motionEventObtain = MotionEvent.obtain(0L, 0L, 0, f * f2, f3 * f2, 0.0f, 0.0f, 0, 0.0f, 0.0f, 0, 0);
        mo27376oBRSAaY(motionEventObtain);
        motionEventObtain.recycle();
        float f4 = displayMetrics.density;
        MotionEvent motionEventObtain2 = MotionEvent.obtain(0L, 0L, 2, f * f4, f3 * f4, 0.0f, 0.0f, 0, 0.0f, 0.0f, 0, 0);
        mo27376oBRSAaY(motionEventObtain2);
        motionEventObtain2.recycle();
        float f5 = displayMetrics.density;
        MotionEvent motionEventObtain3 = MotionEvent.obtain(0L, i3, 1, f * f5, f3 * f5, 0.0f, 0.0f, 0, 0.0f, 0.0f, 0, 0);
        mo27376oBRSAaY(motionEventObtain3);
        motionEventObtain3.recycle();
    }

    @Override // com.google.android.gms.internal.ads.zzbak
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
    public final void mo27362fZsNJMl(View view) {
        this.f28922LdHgwGPDjtfZsNJM.m30733zyhKqkFVOX(view);
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final /* synthetic */ Object m30656EcrQTnpuWeU() {
        return this.f28921YbLdHgw;
    }

    @Override // com.google.android.gms.internal.ads.zzbak
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public final String mo27364lCixm(Context context) {
        this.f28919Cixm.m30795EcrQTnpuWeUzy();
        this.f28914XoBRSAaYbLdHgw.m30767zyhKqkFVOX();
        m30658qkFVOXoB();
        zzfxj zzfxjVarM36590EcrQTnpuWeUzy = this.f28913RSAaY.m36590EcrQTnpuWeUzy();
        if (zzfxjVarM36590EcrQTnpuWeUzy == null) {
            return "";
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strMo36512ixm = zzfxjVarM36590EcrQTnpuWeUzy.mo36512ixm(context, null);
        this.f28923jtfZsNJMlC.m36489RSAaYb(5001, System.currentTimeMillis() - jCurrentTimeMillis, strMo36512ixm, null);
        return strMo36512ixm;
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final /* synthetic */ zzfxg m30657RSAaYbLdHgwGP() {
        return this.f28923jtfZsNJMlC;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final void m30658qkFVOXoB() {
        if (this.f28910OXoBRS) {
            return;
        }
        synchronized (this.f28921YbLdHgw) {
            try {
                if (!this.f28910OXoBRS) {
                    if ((System.currentTimeMillis() / 1000) - this.f28918OXoBRSAa < 3600) {
                        return;
                    }
                    zzfyp zzfypVarM36592ixm = this.f28913RSAaY.m36592ixm();
                    if ((zzfypVarM36592ixm == null || zzfypVarM36592ixm.m36566oBRSAaY(3600L)) && zzfyd.m36549zyhKqkFVOX(this.f28908lCixm)) {
                        this.f28915zyhKqkFVO.execute(new zzbag(this));
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final zzfyp m30659ixm(int i) {
        if (zzfyd.m36549zyhKqkFVOX(this.f28908lCixm)) {
            return ((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29778sNJMlC)).booleanValue() ? this.f28912VOXoBRSAa.m36583ixm(1) : this.f28920EcrQTnpuWeUz.m36567EcrQTnpuWeUzy(1);
        }
        return null;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final synchronized void m30660ixm() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        zzfyp zzfypVarM30659ixm = m30659ixm(1);
        if (zzfypVarM30659ixm == null) {
            this.f28923jtfZsNJMlC.mo36488EcrQTnpuWeUzy(4013, System.currentTimeMillis() - jCurrentTimeMillis);
        } else if (this.f28913RSAaY.m36593zyhKqkFVOX(zzfypVarM30659ixm)) {
            this.f28909xb13f1487 = true;
            this.f28911EcrQTnpuWeU.countDown();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbak
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public final void mo27369puWeUzyhK(StackTraceElement[] stackTraceElementArr) {
        this.f28916eUzyhK.m30728zyhKqkFVOX(Arrays.asList(stackTraceElementArr));
    }

    @Override // com.google.android.gms.internal.ads.zzbak
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public final String mo27371YbLdHgwGPDjtfZsN(Context context, String str, View view) {
        return mo27373jtfZsNJMlC(context, str, view, null);
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00d7 A[Catch: all -> 0x009f, zziet -> 0x00a2, TryCatch #1 {zziet -> 0x00a2, blocks: (B:6:0x0021, B:8:0x0032, B:12:0x0038, B:13:0x0044, B:15:0x0052, B:17:0x0060, B:20:0x006d, B:34:0x00a5, B:38:0x00be, B:44:0x00d7, B:45:0x00e4, B:47:0x00ea, B:49:0x00f2, B:50:0x00f4, B:41:0x00c8, B:42:0x00cf, B:23:0x0074, B:25:0x007a, B:27:0x008c, B:51:0x00fe, B:52:0x010b, B:53:0x0118), top: B:62:0x0021, outer: #2 }] */
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final /* synthetic */ void m30661zyhKq() {
        String str;
        String strM30896zyhK;
        int length;
        zzfyp zzfypVarM30659ixm;
        zzbeb zzbebVarM36565zyhKqkFVOX;
        boolean zM36570zyhKqkFVOX;
        long jCurrentTimeMillis = System.currentTimeMillis();
        zzfyp zzfypVarM30659ixm2 = m30659ixm(1);
        if (zzfypVarM30659ixm2 != null) {
            String strM30893SAaYbLdH = zzfypVarM30659ixm2.m36565zyhKqkFVOX().m30893SAaYbLdH();
            strM30896zyhK = zzfypVarM30659ixm2.m36565zyhKqkFVOX().m30896zyhK();
            str = strM30893SAaYbLdH;
        } else {
            str = null;
            strM30896zyhK = null;
        }
        try {
            try {
                Context context = this.f28924hKqkFVOX;
                zzbds zzbdsVar = this.f28908lCixm;
                zzfxg zzfxgVar = this.f28923jtfZsNJMlC;
                zzfyu zzfyuVarM36523zyhKqkFVOX = zzfxp.m36523zyhKqkFVOX(context, 1, zzbdsVar, str, strM30896zyhK, "1", zzfxgVar);
                byte[] bArr = zzfyuVarM36523zyhKqkFVOX.f40265EcrQTnpuWeUz;
                if (bArr == null || (length = bArr.length) == 0) {
                    zzfxgVar.mo36488EcrQTnpuWeUzy(5009, System.currentTimeMillis() - jCurrentTimeMillis);
                } else {
                    try {
                        zzbdu zzbduVarM30857RSAaYbLdHg = zzbdu.m30857RSAaYbLdHg(zzida.m39347LdHgwGPDjtfZsNJM(bArr, 0, length), zzido.m39543zyhKqkFVOX());
                        if (zzbduVarM30857RSAaYbLdHg.m30861SAaYbLdH().m30893SAaYbLdH().isEmpty() || zzbduVarM30857RSAaYbLdHg.m30861SAaYbLdH().m30896zyhK().isEmpty() || zzbduVarM30857RSAaYbLdHg.m30860Cixm().m39353ixm().length == 0 || ((zzfypVarM30659ixm = m30659ixm(1)) != null && (zzbebVarM36565zyhKqkFVOX = zzfypVarM30659ixm.m36565zyhKqkFVOX()) != null && zzbduVarM30857RSAaYbLdHg.m30861SAaYbLdH().m30893SAaYbLdH().equals(zzbebVarM36565zyhKqkFVOX.m30893SAaYbLdH()) && zzbduVarM30857RSAaYbLdHg.m30861SAaYbLdH().m30896zyhK().equals(zzbebVarM36565zyhKqkFVOX.m30896zyhK()))) {
                            this.f28923jtfZsNJMlC.mo36488EcrQTnpuWeUzy(5010, System.currentTimeMillis() - jCurrentTimeMillis);
                        } else {
                            zzfyw zzfywVar = this.f28917ZsNJMlCixm;
                            int i = zzfyuVarM36523zyhKqkFVOX.f40264VOXoBRSAa;
                            if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29778sNJMlC)).booleanValue()) {
                                zM36570zyhKqkFVOX = this.f28920EcrQTnpuWeUz.m36570zyhKqkFVOX(zzbduVarM30857RSAaYbLdHg, zzfywVar);
                            } else if (i == 3) {
                                zM36570zyhKqkFVOX = this.f28912VOXoBRSAa.m36579EcrQTnpuWeUzy(zzbduVarM30857RSAaYbLdHg);
                            } else if (i == 4) {
                                zM36570zyhKqkFVOX = this.f28912VOXoBRSAa.m36584zyhKqkFVOX(zzbduVarM30857RSAaYbLdHg, zzfywVar);
                            } else {
                                this.f28923jtfZsNJMlC.mo36488EcrQTnpuWeUzy(4009, System.currentTimeMillis() - jCurrentTimeMillis);
                            }
                            if (zM36570zyhKqkFVOX) {
                                zzfyp zzfypVarM30659ixm3 = m30659ixm(1);
                                if (zzfypVarM30659ixm3 != null) {
                                    if (this.f28913RSAaY.m36593zyhKqkFVOX(zzfypVarM30659ixm3)) {
                                        this.f28909xb13f1487 = true;
                                    }
                                    this.f28918OXoBRSAa = System.currentTimeMillis() / 1000;
                                }
                            } else {
                                this.f28923jtfZsNJMlC.mo36488EcrQTnpuWeUzy(4009, System.currentTimeMillis() - jCurrentTimeMillis);
                            }
                        }
                    } catch (NullPointerException unused) {
                        this.f28923jtfZsNJMlC.mo36488EcrQTnpuWeUzy(2030, System.currentTimeMillis() - jCurrentTimeMillis);
                    }
                }
            } catch (zziet e) {
                this.f28923jtfZsNJMlC.mo36490ixm(4002, System.currentTimeMillis() - jCurrentTimeMillis, e);
            }
        } finally {
            this.f28911EcrQTnpuWeU.countDown();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbak
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public final String mo27373jtfZsNJMlC(Context context, String str, View view, Activity activity) {
        this.f28919Cixm.m30795EcrQTnpuWeUzy();
        this.f28914XoBRSAaYbLdHgw.m30765ixm();
        m30658qkFVOXoB();
        zzfxj zzfxjVarM36590EcrQTnpuWeUzy = this.f28913RSAaY.m36590EcrQTnpuWeUzy();
        if (zzfxjVarM36590EcrQTnpuWeUzy == null) {
            return "";
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strMo36513zyhKqkFVOX = zzfxjVarM36590EcrQTnpuWeUzy.mo36513zyhKqkFVOX(context, null, str, view, activity);
        this.f28923jtfZsNJMlC.m36489RSAaYb(Sdk.SDKError.Reason.MEDIATION_ERROR_VALUE, System.currentTimeMillis() - jCurrentTimeMillis, strMo36513zyhKqkFVOX, null);
        return strMo36513zyhKqkFVOX;
    }

    @Override // com.google.android.gms.internal.ads.zzbak
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public final String mo27374qkFVOXoBRSAaY(Context context) {
        return "19";
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final /* synthetic */ void m30662OXoBRSAaYbL(boolean z) {
        this.f28910OXoBRS = z;
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final /* synthetic */ boolean m30663zyhKqkFVOX() {
        return this.f28910OXoBRS;
    }

    @Override // com.google.android.gms.internal.ads.zzbak
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public final void mo27376oBRSAaY(MotionEvent motionEvent) {
        zzfxj zzfxjVarM36590EcrQTnpuWeUzy = this.f28913RSAaY.m36590EcrQTnpuWeUzy();
        if (zzfxjVarM36590EcrQTnpuWeUzy != null) {
            try {
                zzfxjVarM36590EcrQTnpuWeUzy.mo36510EcrQTnpuWeUzy(null, motionEvent);
            } catch (zzfyy e) {
                this.f28923jtfZsNJMlC.mo36490ixm(e.m36589zyhKqkFVOX(), -1L, e);
            }
        }
    }
}
