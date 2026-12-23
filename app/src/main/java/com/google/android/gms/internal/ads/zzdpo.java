package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import androidx.collection.ArrayMap;
import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdpo extends zzcxt {

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public static final zzgwm f35942XoBRSAaYbLdHgw = zzgwm.m37555lCixm("3010", "3008", "1005", "1009", "2011", "2007");

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final Executor f35943DjtfZs;

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final zzdpq f35944lCixm;

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final zzdpy f35945EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public final Map f35946EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public boolean f35947VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final zzcdw f35948RSAaY;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final Context f35949zyhKqkFVO;

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public final zzimo f35950lCixm;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final zzetf f35951ZsNJMlCixm;

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public zzdrq f35952sNJMlCixm;

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final zzimo f35953DjtfZsNJMl;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final zzdqs f35954RSAaYbLdHgwGP;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final zzdpt f35955qkFVOXoB;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public final List f35956Cixm;

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final zzimo f35957ixm;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public boolean f35958EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final zzbap f35959LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final zzdqb f35960zyhKq;

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public boolean f35961AaYbLdHgwGPDjtfZ;

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public final zzimo f35962xm;

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final zzimo f35963OXoBRSAaYbL;

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final zzdqd f35964zyhKqkFVOX;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final VersionInfoParcel f35965jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public boolean f35966hKqkFVOX;

    public zzdpo(zzcxs zzcxsVar, Executor executor, zzdpt zzdptVar, zzdqb zzdqbVar, zzdqs zzdqsVar, zzdpy zzdpyVar, zzdqd zzdqdVar, zzimo zzimoVar, zzimo zzimoVar2, zzimo zzimoVar3, zzimo zzimoVar4, zzimo zzimoVar5, zzcdw zzcdwVar, zzbap zzbapVar, VersionInfoParcel versionInfoParcel, Context context, zzdpq zzdpqVar, zzetf zzetfVar, zzbet zzbetVar) {
        super(zzcxsVar);
        this.f35943DjtfZs = executor;
        this.f35955qkFVOXoB = zzdptVar;
        this.f35960zyhKq = zzdqbVar;
        this.f35954RSAaYbLdHgwGP = zzdqsVar;
        this.f35945EcrQTnpuWeU = zzdpyVar;
        this.f35964zyhKqkFVOX = zzdqdVar;
        this.f35963OXoBRSAaYbL = zzimoVar;
        this.f35953DjtfZsNJMl = zzimoVar2;
        this.f35957ixm = zzimoVar3;
        this.f35950lCixm = zzimoVar4;
        this.f35962xm = zzimoVar5;
        this.f35948RSAaY = zzcdwVar;
        this.f35959LdHgwGPDjtfZsNJM = zzbapVar;
        this.f35965jtfZsNJMlC = versionInfoParcel;
        this.f35949zyhKqkFVO = context;
        this.f35944lCixm = zzdpqVar;
        this.f35951ZsNJMlCixm = zzetfVar;
        this.f35946EcrQTnpuWeU = new HashMap();
        this.f35956Cixm = new ArrayList();
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public static boolean m33942ixm(View view) {
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29517vIEc)).booleanValue()) {
            return view.isShown() && view.getGlobalVisibleRect(new Rect(), new Point());
        }
        com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
        long jM27311JMlC = com.google.android.gms.ads.internal.util.zzs.m27311JMlC(view);
        if (view.isShown() && view.getGlobalVisibleRect(new Rect(), new Point())) {
            if (jM27311JMlC >= ((Integer) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30019OXoB)).intValue()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzcxt
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final void mo33303EcrQTnpuWeUzy() {
        Runnable runnable = new Runnable() { // from class: com.google.android.gms.internal.ads.zzdpm
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f35940hKqkFVOX.m33989jtfZsNJMlC();
            }
        };
        Executor executor = this.f35943DjtfZs;
        executor.execute(runnable);
        if (this.f35955qkFVOXoB.m34011EcrQTnpuW() != 7) {
            final zzdqb zzdqbVar = this.f35960zyhKq;
            Objects.requireNonNull(zzdqbVar);
            executor.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzdpn
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    zzdqbVar.mo33885EcrQTnpuWeU();
                }
            });
        }
        super.mo33303EcrQTnpuWeUzy();
    }

    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú, reason: contains not printable characters */
    public final synchronized void m33943vIEcrQTnpuWeU(final zzdrq zzdrqVar) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30256Cixm)).booleanValue()) {
            com.google.android.gms.ads.internal.util.zzs.f24569DjtfZs.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzdph
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f35929hKqkFVOX.m33946lCixm(zzdrqVar);
                }
            });
        } else {
            m33946lCixm(zzdrqVar);
        }
    }

    /* JADX INFO: renamed from: ᄀíẓü㗩ÎᴵÔᎼýⲱRᇰS㖓AᦤÑᚶa㾳êᯀã㤷æ㞉YᨸÐᙣb㩀Ó㾠LᗇdᇕHბìὥg, reason: contains not printable characters */
    public final synchronized void m33944RSAaYbLdHg(View view) {
        this.f35960zyhKq.mo33881RSAaYb(view);
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final synchronized void m33945DjtfZs(com.google.android.gms.ads.internal.client.zzdc zzdcVar) {
        this.f35960zyhKq.mo33884lCixm(zzdcVar);
    }

    /* JADX INFO: renamed from: ᐂë㒩ᇶⴷ㬊㲯㖼ᙼᡙᑸᘒㄤⳚ㘙㽌㲪, reason: contains not printable characters */
    public final synchronized void m33947(final zzdrq zzdrqVar) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30256Cixm)).booleanValue()) {
            com.google.android.gms.ads.internal.util.zzs.f24569DjtfZs.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzdpi
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f35931hKqkFVOX.m33963ZsNJMlCixm(zzdrqVar);
                }
            });
        } else {
            m33963ZsNJMlCixm(zzdrqVar);
        }
    }

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final synchronized void m33946lCixm(zzdrq zzdrqVar) {
        Iterator<String> itKeys;
        View view;
        zzbak zzbakVarM30683EcrQTnpuWeUzy;
        try {
            if (!this.f35961AaYbLdHgwGPDjtfZ) {
                this.f35952sNJMlCixm = zzdrqVar;
                this.f35954RSAaYbLdHgwGP.m34128zyhKqkFVOX(zzdrqVar);
                this.f35960zyhKq.mo33877EcrQTnpuWeUzy(zzdrqVar.mo34109xa7fb02d5(), zzdrqVar.mo34111puWeUzyhK(), zzdrqVar.mo34107fZsNJMl(), zzdrqVar, zzdrqVar);
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29582m)).booleanValue() && (zzbakVarM30683EcrQTnpuWeUzy = this.f35959LdHgwGPDjtfZsNJM.m30683EcrQTnpuWeUzy()) != null) {
                    zzbakVarM30683EcrQTnpuWeUzy.mo27362fZsNJMl(zzdrqVar.mo34109xa7fb02d5());
                }
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30339x6fab2f24)).booleanValue()) {
                    zzfkf zzfkfVar = this.f35138EcrQTnpuWeUzy;
                    if (zzfkfVar.f39293EcrQTnpuW && (itKeys = zzfkfVar.f39356JMlC.keys()) != null) {
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            zzdrq zzdrqVar2 = this.f35952sNJMlCixm;
                            WeakReference weakReference = zzdrqVar2 == null ? null : (WeakReference) zzdrqVar2.mo34112YbLdHgwGPDjtfZsN().get(next);
                            this.f35946EcrQTnpuWeU.put(next, Boolean.FALSE);
                            if (weakReference != null && (view = (View) weakReference.get()) != null) {
                                zzbes zzbesVar = new zzbes(this.f35949zyhKqkFVO, view);
                                this.f35956Cixm.add(zzbesVar);
                                zzbesVar.m30938zyhKqkFVOX(new zzdpd(this, next));
                            }
                        }
                    }
                }
                if (zzdrqVar.mo34117oBRSAaY() != null) {
                    zzdrqVar.mo34117oBRSAaY().m30938zyhKqkFVOX(this.f35948RSAaY);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final synchronized void m33949EcrQTnpuWeU(final View view, final int i) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29579xc5994df8)).booleanValue()) {
            zzdrq zzdrqVar = this.f35952sNJMlCixm;
            if (zzdrqVar == null) {
                int i2 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("Ad should be associated with an ad view before calling performClickForCustomGesture()");
            } else {
                final boolean z = zzdrqVar instanceof zzdqm;
                this.f35943DjtfZs.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzdpk
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        this.f35937hKqkFVOX.m33972Cixm(view, z, i);
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: ᗰC㑍µ㗿ñᯚåᇞi㻢xὶmᱨË㩍ë㞎ⱼ㴀㗾ᦏᅀⵓㅸ㬟ₙቘḸᅉከⴽ㣕㠠㵆ሁᖣ, reason: contains not printable characters */
    public final synchronized JSONObject m33950Cixm(View view, Map map, Map map2) {
        return this.f35960zyhKq.mo33895qkFVOXoB(view, map, map2, m33988Cixm());
    }

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public final /* synthetic */ Map m33951OXoBRS() {
        return this.f35946EcrQTnpuWeU;
    }

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public final synchronized void m33952zyhKq(View view, Map map, Map map2) {
        View viewM33968YbLdHgwGPDjtfZsN;
        if (!this.f35958EcrQTnpuWeUz && (viewM33968YbLdHgwGPDjtfZsN = m33968YbLdHgwGPDjtfZsN(map)) != null) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30254fZsNJMl)).booleanValue()) {
                Rect rect = new Rect();
                if (viewM33968YbLdHgwGPDjtfZsN.getGlobalVisibleRect(rect, new Point()) && viewM33968YbLdHgwGPDjtfZsN.getHeight() == rect.height() && viewM33968YbLdHgwGPDjtfZsN.getWidth() == rect.width()) {
                    this.f35960zyhKq.mo33909OXoBRSAaYbL(view, map, map2, m33988Cixm());
                    this.f35958EcrQTnpuWeUz = true;
                }
            } else if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29761tfZsN)).booleanValue()) {
                zzbih zzbihVar = zzbiq.f29587x1f5a4c25;
                if (((Float) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbihVar)).floatValue() > 0.0d) {
                    double dFloatValue = ((Float) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbihVar)).floatValue();
                    Rect rect2 = new Rect();
                    if (viewM33968YbLdHgwGPDjtfZsN.getGlobalVisibleRect(rect2, new Point())) {
                        if (rect2.height() * rect2.width() >= ((double) (viewM33968YbLdHgwGPDjtfZsN.getHeight() * viewM33968YbLdHgwGPDjtfZsN.getWidth())) * (dFloatValue / 100.0d)) {
                            this.f35960zyhKq.mo33909OXoBRSAaYbL(view, map, map2, m33988Cixm());
                            this.f35958EcrQTnpuWeUz = true;
                        }
                    }
                }
            } else if (m33942ixm(viewM33968YbLdHgwGPDjtfZsN)) {
                this.f35960zyhKq.mo33909OXoBRSAaYbL(view, map, map2, m33988Cixm());
                this.f35958EcrQTnpuWeUz = true;
            }
        }
    }

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public final /* synthetic */ void m33953EcrQTnpuWeU(boolean z) {
        zzdrq zzdrqVar = this.f35952sNJMlCixm;
        if (zzdrqVar != null) {
            this.f35960zyhKq.mo33894RSAaYbLdHgwGP(null, zzdrqVar.mo34109xa7fb02d5(), this.f35952sNJMlCixm.mo34112YbLdHgwGPDjtfZsN(), this.f35952sNJMlCixm.mo34111puWeUzyhK(), z, m33988Cixm(), 0);
        } else {
            int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("Ad should be associated with an ad view before calling recordCustomClickGesture()");
        }
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final zzdpq m33954VOXoBRSAa() {
        return this.f35944lCixm;
    }

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public final synchronized void m33955LdHgwGPDjtfZ(Bundle bundle) {
        this.f35960zyhKq.mo33878RSAaYbLdHg(bundle);
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final synchronized void m33956RSAaY(com.google.android.gms.ads.internal.client.zzdq zzdqVar) {
        this.f35951ZsNJMlCixm.m35196EcrQTnpuWeUzy(zzdqVar);
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final /* synthetic */ void m33958zyhKqkFVO() {
        this.f35960zyhKq.mo33903LdHgwGPDjtfZsNJM();
        this.f35955qkFVOXoB.m34010lCixm();
    }

    /* JADX INFO: renamed from: ᥑÍ㿎k㴓FᑓVὡçⵒOᖠÕᮔØᤋX㦾Þⴅö㢯Ò㳬äₗoᎳB㓼í㷤üᙑÎ㿄Ô㸘ýᏪRᏒSᗝAỵÑ㒟aᘤêⴔãᛘæႁY, reason: contains not printable characters */
    public final synchronized void m33959kFVOXoBRSAaY(zzbns zzbnsVar) {
        this.f35960zyhKq.mo33902YbLdHgwGPDjtfZsN(zzbnsVar);
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public final boolean m33960lCixm() {
        return this.f35945EcrQTnpuWeU.mo34064ixm();
    }

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public final /* synthetic */ zzdpt m33961eUzyhK() {
        return this.f35955qkFVOXoB;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x004a A[Catch: all -> 0x000a, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0005, B:10:0x000d, B:12:0x001f, B:14:0x0025, B:15:0x002f, B:17:0x0035, B:21:0x004a, B:24:0x005e, B:25:0x0066, B:27:0x006c, B:29:0x0080, B:31:0x0086, B:36:0x008d), top: B:41:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x006c A[Catch: all -> 0x000a, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0005, B:10:0x000d, B:12:0x001f, B:14:0x0025, B:15:0x002f, B:17:0x0035, B:21:0x004a, B:24:0x005e, B:25:0x0066, B:27:0x006c, B:29:0x0080, B:31:0x0086, B:36:0x008d), top: B:41:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x008d A[Catch: all -> 0x000a, TRY_ENTER, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0005, B:10:0x000d, B:12:0x001f, B:14:0x0025, B:15:0x002f, B:17:0x0035, B:21:0x004a, B:24:0x005e, B:25:0x0066, B:27:0x006c, B:29:0x0080, B:31:0x0086, B:36:0x008d), top: B:41:0x0001 }] */
    /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì, reason: contains not printable characters */
    public final synchronized void m33962SAaYbLdH(View view, Map map, Map map2, boolean z) {
        Iterator it;
        View view2;
        if (this.f35966hKqkFVOX) {
            m33952zyhKq(view, map, map2);
            return;
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30339x6fab2f24)).booleanValue() && this.f35138EcrQTnpuWeUzy.f39293EcrQTnpuW) {
            Map map3 = this.f35946EcrQTnpuWeU;
            Iterator it2 = map3.keySet().iterator();
            while (it2.hasNext()) {
                if (!((Boolean) map3.get((String) it2.next())).booleanValue()) {
                }
            }
            if (!z) {
                m33971sNJMlCixm(view, map, map2);
                m33952zyhKq(view, map, map2);
                return;
            }
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29660LdHgwGPDjtfZ)).booleanValue()) {
                it = map.entrySet().iterator();
                while (it.hasNext()) {
                    view2 = (View) ((WeakReference) ((Map.Entry) it.next()).getValue()).get();
                    if (view2 == null) {
                    }
                }
            }
        } else {
            if (!z) {
                m33971sNJMlCixm(view, map, map2);
                m33952zyhKq(view, map, map2);
                return;
            }
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29660LdHgwGPDjtfZ)).booleanValue() && map != null) {
                it = map.entrySet().iterator();
                while (it.hasNext()) {
                    view2 = (View) ((WeakReference) ((Map.Entry) it.next()).getValue()).get();
                    if (view2 == null && m33942ixm(view2)) {
                        m33971sNJMlCixm(view, map, map2);
                        return;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public final zzeln m33964sNJMlCixm(String str, boolean z) {
        boolean z2;
        String str2;
        zzelj zzeljVar;
        zzelk zzelkVar;
        String str3;
        zzdpy zzdpyVar = this.f35945EcrQTnpuWeU;
        if (zzdpyVar.mo34063RSAaYb() && !TextUtils.isEmpty(str)) {
            zzdpt zzdptVar = this.f35955qkFVOXoB;
            zzcku zzckuVarM34027sNJMlCixm = zzdptVar.m34027sNJMlCixm();
            zzcku zzckuVarM34035ixm = zzdptVar.m34035ixm();
            if (zzckuVarM34027sNJMlCixm == null && zzckuVarM34035ixm == null) {
                int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Omid display and video webview are null. Skipping initialization.");
                return null;
            }
            zzdpyVar.mo34067qkFVOXoBRSAaY();
            int iM35723ixm = zzdpyVar.mo34067qkFVOXoBRSAaY().m35723ixm();
            int i2 = iM35723ixm - 1;
            boolean z3 = false;
            if (i2 != 0) {
                if (i2 != 1) {
                    if (iM35723ixm != 1) {
                        str3 = iM35723ixm != 2 ? "UNKNOWN" : "DISPLAY";
                    } else {
                        str3 = "VIDEO";
                    }
                    StringBuilder sb = new StringBuilder(str3.length() + 49);
                    sb.append("Unknown omid media type: ");
                    sb.append(str3);
                    sb.append(". Not initializing Omid.");
                    String string = sb.toString();
                    int i3 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                    com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC(string);
                    return null;
                }
                if (zzckuVarM34027sNJMlCixm == null) {
                    int i4 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                    com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Omid media type was display but there was no display webview.");
                    return null;
                }
                z2 = false;
                z3 = true;
            } else if (zzckuVarM34035ixm != null) {
                z2 = true;
            } else {
                int i5 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Omid media type was video but there was no video webview.");
            }
            if (z3) {
                str2 = null;
            } else if (z2) {
                str2 = "javascript";
                zzckuVarM34027sNJMlCixm = zzckuVarM34035ixm;
            } else {
                zzckuVarM34027sNJMlCixm = null;
                str2 = null;
            }
            if (zzckuVarM34027sNJMlCixm == null) {
                int i6 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Webview is null in InternalNativeAd");
                return null;
            }
            if (!com.google.android.gms.ads.internal.zzt.m27421hKqkFVOX().mo34908Cixm(this.f35949zyhKqkFVO)) {
                int i7 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Failed to initialize omid in InternalNativeAd");
                return null;
            }
            VersionInfoParcel versionInfoParcel = this.f35965jtfZsNJMlC;
            int i8 = versionInfoParcel.f24338EcrQTnpuWeUz;
            int i9 = versionInfoParcel.f24336VOXoBRSAa;
            StringBuilder sb2 = new StringBuilder(String.valueOf(i8).length() + 1 + String.valueOf(i9).length());
            sb2.append(i8);
            sb2.append(".");
            sb2.append(i9);
            String string2 = sb2.toString();
            if (z2) {
                zzeljVar = zzelj.VIDEO;
                zzelkVar = zzelk.DEFINED_BY_JAVASCRIPT;
            } else {
                zzeljVar = zzelj.NATIVE_DISPLAY;
                zzelkVar = zzdptVar.m34011EcrQTnpuW() == 3 ? zzelk.UNSPECIFIED : zzelk.ONE_PIXEL;
            }
            zzeln zzelnVarMo34913qkFVOXoBRSAaY = com.google.android.gms.ads.internal.zzt.m27421hKqkFVOX().mo34913qkFVOXoBRSAaY(string2, zzckuVarM34027sNJMlCixm.mo32702Cixm(), "", "javascript", str2, str, zzelkVar, zzeljVar, this.f35138EcrQTnpuWeUzy.f39290hKqkFVOXoB);
            if (zzelnVarMo34913qkFVOXoBRSAaY == null) {
                int i10 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Failed to create omid session in InternalNativeAd");
                return null;
            }
            zzdptVar.m34044MlCixm(zzelnVarMo34913qkFVOXoBRSAaY);
            zzckuVarM34027sNJMlCixm.mo32726oBRSAaYb(zzelnVarMo34913qkFVOXoBRSAaY);
            if (z2) {
                zzfuk zzfukVarM34923zyhKqkFVOX = zzelnVarMo34913qkFVOXoBRSAaY.m34923zyhKqkFVOX();
                if (zzckuVarM34035ixm != null) {
                    com.google.android.gms.ads.internal.zzt.m27421hKqkFVOX().mo34909ixm(zzfukVarM34923zyhKqkFVOX, zzckuVarM34035ixm.mo32711ixm());
                }
                this.f35947VOXoBRSAa = true;
            }
            if (z) {
                com.google.android.gms.ads.internal.zzt.m27421hKqkFVOX().mo34910puWeUzyhK(zzelnVarMo34913qkFVOXoBRSAaY.m34923zyhKqkFVOX());
                zzckuVarM34027sNJMlCixm.mo31706XoBRSAaYbLdH("onSdkLoaded", new ArrayMap());
            }
            return zzelnVarMo34913qkFVOXoBRSAaY;
        }
        return null;
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final synchronized boolean m33965DjtfZsNJMl() {
        return this.f35960zyhKq.mo33886VOXoBRSAa();
    }

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public final void m33966x6428a58a(String str, boolean z) {
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30124ZsNJMlC)).booleanValue()) {
            m33964sNJMlCixm("Google", true);
            return;
        }
        InterfaceFutureC0647g3 interfaceFutureC0647g3M34047AaYbLdHgwGPDjtfZ = this.f35955qkFVOXoB.m34047AaYbLdHgwGPDjtfZ();
        if (interfaceFutureC0647g3M34047AaYbLdHgwGPDjtfZ == null) {
            return;
        }
        zzhbw.m37812OXoBRSAaYbL(interfaceFutureC0647g3M34047AaYbLdHgwGPDjtfZ, new zzdpe(this, "Google", true), this.f35943DjtfZs);
    }

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public final synchronized void m33967OXoBRSAa(String str) {
        this.f35960zyhKq.mo33880EcrQTnpuW(str);
    }

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public final synchronized View m33968YbLdHgwGPDjtfZsN(Map map) {
        if (map != null) {
            zzgwm zzgwmVar = f35942XoBRSAaYbLdHgw;
            int size = zzgwmVar.size();
            int i = 0;
            while (i < size) {
                WeakReference weakReference = (WeakReference) map.get((String) zzgwmVar.get(i));
                i++;
                if (weakReference != null) {
                    return (View) weakReference.get();
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final synchronized void m33969RSAaYbLdHgwGP() {
        zzdrq zzdrqVar = this.f35952sNJMlCixm;
        if (zzdrqVar == null) {
            int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("Ad should be associated with an ad view before calling recordCustomClickGesture()");
        } else {
            final boolean z = zzdrqVar instanceof zzdqm;
            this.f35943DjtfZs.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzdpj
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f35933hKqkFVOX.m33953EcrQTnpuWeU(z);
                }
            });
        }
    }

    /* JADX INFO: renamed from: ℸù㜷ò㢗ÿ㫱CἩµ㒏ñᲫåဨiẫx㪺mᡪË㡶ëዒ㭩㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾ, reason: contains not printable characters */
    public final synchronized void m33970Cixm(View view, View view2, Map map, Map map2, boolean z) {
        zzcku zzckuVarM34035ixm;
        this.f35954RSAaYbLdHgwGP.m34124EcrQTnpuWeUzy(this.f35952sNJMlCixm);
        this.f35960zyhKq.mo33882fZsNJMl(view, view2, map, map2, z, m33988Cixm());
        if (this.f35947VOXoBRSAa) {
            zzdpt zzdptVar = this.f35955qkFVOXoB;
            if (zzdptVar.m34035ixm() != null && (zzckuVarM34035ixm = zzdptVar.m34035ixm()) != null) {
                zzckuVarM34035ixm.mo31706XoBRSAaYbLdH("onSdkAdUserInteractionClick", new ArrayMap());
            }
        }
    }

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public final synchronized void m33971sNJMlCixm(View view, Map map, Map map2) {
        this.f35954RSAaYbLdHgwGP.m34127ixm(this.f35952sNJMlCixm);
        this.f35960zyhKq.mo33897ixm(view, map, map2, m33988Cixm());
        this.f35966hKqkFVOX = true;
    }

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public final /* synthetic */ void m33972Cixm(View view, boolean z, int i) {
        zzdrq zzdrqVar = this.f35952sNJMlCixm;
        if (zzdrqVar != null) {
            this.f35960zyhKq.mo33894RSAaYbLdHgwGP(view, zzdrqVar.mo34109xa7fb02d5(), this.f35952sNJMlCixm.mo34112YbLdHgwGPDjtfZsN(), this.f35952sNJMlCixm.mo34111puWeUzyhK(), z, m33988Cixm(), i);
        } else {
            int i2 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("Ad should be associated with an ad view before calling performClickForCustomGesture()");
        }
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final void m33973EcrQTnpuWeUz(View view) {
        zzeln zzelnVarM34037EcrQTnpuWeUz = this.f35955qkFVOXoB.m34037EcrQTnpuWeUz();
        if (!this.f35945EcrQTnpuWeU.mo34063RSAaYb() || zzelnVarM34037EcrQTnpuWeUz == null || view == null) {
            return;
        }
        com.google.android.gms.ads.internal.zzt.m27421hKqkFVOX().mo34904EcrQTnpuWeUzy(zzelnVarM34037EcrQTnpuWeUz.m34923zyhKqkFVOX(), view);
    }

    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
    public final synchronized void m33974YbLdHgwG(Bundle bundle) {
        this.f35960zyhKq.mo33883EcrQTnpuWeU(bundle);
    }

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public final /* synthetic */ zzdrq m33975YbLdHgw() {
        return this.f35952sNJMlCixm;
    }

    @Override // com.google.android.gms.internal.ads.zzcxt
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final synchronized void mo33285zyhKqkFVOX() {
        this.f35961AaYbLdHgwGPDjtfZ = true;
        this.f35943DjtfZs.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzdpg
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f35927hKqkFVOX.m33958zyhKqkFVO();
            }
        });
        super.mo33285zyhKqkFVOX();
    }

    /* JADX INFO: renamed from: 㓸Ú㔊zᢟû㢏y㲤ÅᵶÃ㴉Ä㾗ïᅠÝᕄhᣤô㥶KᣒÏ㷓Â, reason: contains not printable characters */
    public final synchronized JSONObject m33976zyhK(View view, Map map, Map map2) {
        return this.f35960zyhKq.mo33900puWeUzyhK(view, map, map2, m33988Cixm());
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final synchronized void m33977YbLdHgwGPDjtfZsN(com.google.android.gms.ads.internal.client.zzdg zzdgVar) {
        this.f35960zyhKq.mo33908qkFVOXoBRSAaY(zzdgVar);
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final void m33978LdHgwGPDjtfZsNJM(Bundle bundle) {
        final zzcku zzckuVarM34035ixm = this.f35955qkFVOXoB.m34035ixm();
        if (zzckuVarM34035ixm == null) {
            int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27055ixm("Video webview is null");
            return;
        }
        try {
            final JSONObject jSONObject = new JSONObject();
            for (String str : bundle.keySet()) {
                jSONObject.put(str, bundle.get(str));
            }
            this.f35943DjtfZs.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzdpl
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    zzgwm zzgwmVar = zzdpo.f35942XoBRSAaYbLdHgw;
                    zzckuVarM34035ixm.mo31707zyhKqkFVOX("onVideoEvent", jSONObject);
                }
            });
        } catch (JSONException e) {
            int i2 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("Error reading event signals", e);
        }
    }

    /* JADX INFO: renamed from: 㞸ðፉM㛹é㤮úᶛlሂþᡑùᏼò㣠ÿ㗪Cⲟµ㠭ñᑩå㝂i㓚xㄵm㮶Ëᢙëᜎ㥔Ⱳᜱ㒱㣩㛴ዉᅒ㞂㬐㶶ㄸ㼺㙚ᚴ㛋, reason: contains not printable characters */
    public final synchronized void m33979MlCixm(View view, MotionEvent motionEvent, View view2) {
        this.f35960zyhKq.mo33901zyhKqkFVOX(view, motionEvent, view2);
    }

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final void m33957XoBRSAaYbLdHgw(View view, zzeln zzelnVar) {
        zzcku zzckuVarM34027sNJMlCixm = this.f35955qkFVOXoB.m34027sNJMlCixm();
        if (!this.f35945EcrQTnpuWeU.mo34063RSAaYb() || zzelnVar == null || zzckuVarM34027sNJMlCixm == null || view == null) {
            return;
        }
        com.google.android.gms.ads.internal.zzt.m27421hKqkFVOX().mo34909ixm(zzelnVar.m34923zyhKqkFVOX(), view);
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final synchronized void m33981zyhKq() {
        this.f35960zyhKq.mo33911oBRSAaY();
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public final boolean m33982AaYbLdHgwGPDjtfZ() {
        return this.f35945EcrQTnpuWeU.mo34063RSAaYb();
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public final String m33983xm() {
        return this.f35945EcrQTnpuWeU.mo34066jtfZsNJMlC();
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final synchronized int m33984OXoBRSAaYbL() {
        return this.f35960zyhKq.mo33893DjtfZsNJMl();
    }

    /* JADX INFO: renamed from: 㬾JሷÀ㸂ð㳽Mፊé㧼úᳵlᅈþ㹓ùⴴò㤽ÿổC, reason: contains not printable characters */
    public final synchronized void m33985JMlC() {
        this.f35960zyhKq.mo33879DjtfZs();
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final synchronized boolean m33986zyhKqkFVOX() {
        return this.f35960zyhKq.mo33906jtfZsNJMlC();
    }

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final void m33963ZsNJMlCixm(zzdrq zzdrqVar) {
        this.f35960zyhKq.mo33898ixm(zzdrqVar.mo34109xa7fb02d5(), zzdrqVar.mo34112YbLdHgwGPDjtfZsN());
        if (zzdrqVar.mo34114EcrQTnpuWeUzy() != null) {
            zzdrqVar.mo34114EcrQTnpuWeUzy().setClickable(false);
            zzdrqVar.mo34114EcrQTnpuWeUzy().removeAllViews();
        }
        if (zzdrqVar.mo34117oBRSAaY() != null) {
            zzdrqVar.mo34117oBRSAaY().m30930EcrQTnpuWeUzy(this.f35948RSAaY);
        }
        this.f35952sNJMlCixm = null;
    }

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public final synchronized ImageView.ScaleType m33988Cixm() {
        zzdrq zzdrqVar = this.f35952sNJMlCixm;
        if (zzdrqVar == null) {
            int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("Ad should be associated with an ad view before calling getMediaviewScaleType()");
            return null;
        }
        IObjectWrapper iObjectWrapperMo34113zyhKq = zzdrqVar.mo34113zyhKq();
        if (iObjectWrapperMo34113zyhKq != null) {
            return (ImageView.ScaleType) ObjectWrapper.m28859DjtfZsNJ(iObjectWrapperMo34113zyhKq);
        }
        return zzdqs.f36079YbLdHgwGPDjtfZsN;
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final /* synthetic */ void m33989jtfZsNJMlC() {
        try {
            zzdpt zzdptVar = this.f35955qkFVOXoB;
            int iM34011EcrQTnpuW = zzdptVar.m34011EcrQTnpuW();
            if (iM34011EcrQTnpuW == 1) {
                zzbnc zzbncVarM34092zyhKqkFVOX = this.f35964zyhKqkFVOX.m34092zyhKqkFVOX();
                if (zzbncVarM34092zyhKqkFVOX != null) {
                    m33966x6428a58a("Google", true);
                    zzbncVarM34092zyhKqkFVOX.mo31581xb6bb1db6((zzbms) this.f35963OXoBRSAaYbL.m40042EcrQTnpuWeUzy());
                    return;
                }
                return;
            }
            if (iM34011EcrQTnpuW == 2) {
                zzbmz zzbmzVarM34087EcrQTnpuWeUzy = this.f35964zyhKqkFVOX.m34087EcrQTnpuWeUzy();
                if (zzbmzVarM34087EcrQTnpuWeUzy != null) {
                    m33966x6428a58a("Google", true);
                    zzbmzVarM34087EcrQTnpuWeUzy.mo31577eUzyhKqkFVOX((zzbmq) this.f35953DjtfZsNJMl.m40042EcrQTnpuWeUzy());
                    return;
                }
                return;
            }
            if (iM34011EcrQTnpuW == 3) {
                zzbni zzbniVarM34093jtfZsNJMlC = this.f35964zyhKqkFVOX.m34093jtfZsNJMlC(zzdptVar.m34028DjtfZsNJMl());
                if (zzbniVarM34093jtfZsNJMlC != null) {
                    if (zzdptVar.m34035ixm() != null) {
                        m33964sNJMlCixm("Google", true);
                    }
                    zzbniVarM34093jtfZsNJMlC.mo31585npuWeUzy((zzbmv) this.f35962xm.m40042EcrQTnpuWeUzy());
                    return;
                }
                return;
            }
            if (iM34011EcrQTnpuW == 6) {
                zzbnp zzbnpVarM34090ixm = this.f35964zyhKqkFVOX.m34090ixm();
                if (zzbnpVarM34090ixm != null) {
                    m33966x6428a58a("Google", true);
                    zzbnpVarM34090ixm.mo31590eUzyhKq((zzbnv) this.f35957ixm.m40042EcrQTnpuWeUzy());
                    return;
                }
                return;
            }
            if (iM34011EcrQTnpuW != 7) {
                int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                com.google.android.gms.ads.internal.util.client.zzo.m27055ixm("Wrong native template id!");
            } else {
                zzbsk zzbskVarM34095oBRSAaY = this.f35964zyhKqkFVOX.m34095oBRSAaY();
                if (zzbskVarM34095oBRSAaY != null) {
                    zzbskVarM34095oBRSAaY.mo31701EcrQTnpuWeUzy((zzbse) this.f35950lCixm.m40042EcrQTnpuWeUzy());
                }
            }
        } catch (RemoteException e) {
            int i2 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("RemoteException when notifyAdLoad is called", e);
        }
    }

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public final synchronized void m33990Cixm() {
        if (this.f35966hKqkFVOX) {
            return;
        }
        this.f35960zyhKq.mo33904zyhKq();
    }

    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public final synchronized boolean m33991tfZsNJMlCixm(Bundle bundle) {
        if (this.f35966hKqkFVOX) {
            return true;
        }
        boolean zMo33890lCixm = this.f35960zyhKq.mo33890lCixm(bundle);
        this.f35966hKqkFVOX = zMo33890lCixm;
        return zMo33890lCixm;
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final void m33992hKqkFVOX(View view) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30124ZsNJMlC)).booleanValue()) {
            zzdpt zzdptVar = this.f35955qkFVOXoB;
            if (zzdptVar.m34011EcrQTnpuW() != 3) {
                zzcfw zzcfwVarM34061hKqkFVOX = zzdptVar.m34061hKqkFVOX();
                if (zzcfwVarM34061hKqkFVOX == null) {
                    return;
                }
                zzhbw.m37812OXoBRSAaYbL(zzcfwVarM34061hKqkFVOX, new zzdpf(this, view), this.f35943DjtfZs);
                return;
            }
        }
        m33957XoBRSAaYbLdHgw(view, this.f35955qkFVOXoB.m34037EcrQTnpuWeUz());
    }
}
