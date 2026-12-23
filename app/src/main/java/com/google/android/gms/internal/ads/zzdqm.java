package com.google.android.gms.internal.ads;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.media3.extractor.mkv.JBT.OinyKsWeRKQE;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdqm extends zzbmm implements ViewTreeObserver.OnGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener, zzdrq {

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public zzdpo f36054LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public zzbes f36055jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final WeakReference f36056hKqkFVOX;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final Map f36053EcrQTnpuWeUz = new HashMap();

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final Map f36051VOXoBRSAa = new HashMap();

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final Map f36052RSAaY = new HashMap();

    @Override // android.view.View.OnClickListener
    public final synchronized void onClick(View view) {
        zzdpo zzdpoVar = this.f36054LdHgwGPDjtfZsNJM;
        if (zzdpoVar != null) {
            zzdpoVar.m33970Cixm(view, mo34109xa7fb02d5(), mo34112YbLdHgwGPDjtfZsN(), mo34111puWeUzyhK(), true);
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final synchronized void onGlobalLayout() {
        zzdpo zzdpoVar = this.f36054LdHgwGPDjtfZsNJM;
        if (zzdpoVar != null) {
            zzdpoVar.m33962SAaYbLdH(mo34109xa7fb02d5(), mo34112YbLdHgwGPDjtfZsN(), mo34111puWeUzyhK(), zzdpo.m33942ixm(mo34109xa7fb02d5()));
        }
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final synchronized void onScrollChanged() {
        zzdpo zzdpoVar = this.f36054LdHgwGPDjtfZsNJM;
        if (zzdpoVar != null) {
            zzdpoVar.m33962SAaYbLdH(mo34109xa7fb02d5(), mo34112YbLdHgwGPDjtfZsN(), mo34111puWeUzyhK(), zzdpo.m33942ixm(mo34109xa7fb02d5()));
        }
    }

    @Override // android.view.View.OnTouchListener
    public final synchronized boolean onTouch(View view, MotionEvent motionEvent) {
        zzdpo zzdpoVar = this.f36054LdHgwGPDjtfZsNJM;
        if (zzdpoVar != null) {
            zzdpoVar.m33979MlCixm(view, motionEvent, mo34109xa7fb02d5());
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzbmn
    public final synchronized void zzc() {
        zzdpo zzdpoVar = this.f36054LdHgwGPDjtfZsNJM;
        if (zzdpoVar != null) {
            zzdpoVar.m33947(this);
            this.f36054LdHgwGPDjtfZsNJM = null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdrq
    /* JADX INFO: renamed from: ᄩÍ㗮k㟭FᓛV㧻çὓO㫋ÕᣦØẾX㵢Þ㥪ö㖬ÒᦜäệoㅁBዮíᎲüẩÎ㳦Ô㞔ý㠲RẦS㶫AᮊÑṲaᯛêㆃã㧟æ, reason: contains not printable characters */
    public final synchronized void mo34106kFVOXoBRSAa(String str, View view, boolean z) {
        this.f36052RSAaY.put(str, new WeakReference(view));
        if (!"1098".equals(str) && !"3011".equals(str)) {
            this.f36053EcrQTnpuWeUz.put(str, new WeakReference(view));
            view.setClickable(true);
            view.setOnClickListener(this);
            view.setOnTouchListener(this);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbmn
    /* JADX INFO: renamed from: ᒕlጋþ㵾ùቦòᗅÿㆼCᗫµⵯñᾰåゾiᖋxㄥm㸛Ë㕮ëᮝ㫲ᲈ㨂ᏽ㒌 */
    public final synchronized void mo31524lCixm(IObjectWrapper iObjectWrapper) {
        Object objM28859DjtfZsNJ = ObjectWrapper.m28859DjtfZsNJ(iObjectWrapper);
        if (!(objM28859DjtfZsNJ instanceof zzdpo)) {
            int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Not an instance of InternalNativeAd. This is most likely a transient error");
            return;
        }
        zzdpo zzdpoVar = this.f36054LdHgwGPDjtfZsNJM;
        if (zzdpoVar != null) {
            zzdpoVar.m33947(this);
        }
        zzdpo zzdpoVar2 = (zzdpo) objM28859DjtfZsNJ;
        if (!zzdpoVar2.m33960lCixm()) {
            int i2 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27055ixm("Your account must be enabled to use this feature. Talk to your account manager to request this feature for your account.");
        } else {
            this.f36054LdHgwGPDjtfZsNJM = zzdpoVar2;
            zzdpoVar2.m33943vIEcrQTnpuWeU(this);
            this.f36054LdHgwGPDjtfZsNJM.m33992hKqkFVOX(mo34109xa7fb02d5());
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdrq
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final synchronized Map mo34107fZsNJMl() {
        return this.f36051VOXoBRSAa;
    }

    @Override // com.google.android.gms.internal.ads.zzdrq
    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final synchronized JSONObject mo34108EcrQTnpuWeU() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzdrq
    /* JADX INFO: renamed from: ᘣR㪪S㿽AᗗÑᶣa㿟êᆰãၕæᎉY㹺ÐὈbιÓ㕴L㾲dᕮH㳜ìᵓg㻆w㜴á㽵GᕯPⵎD㓦jႭÇ㴘t㲏â㵗ÛᘇfኌÁᚮàဓZᆎèሴÙ㩢s, reason: contains not printable characters */
    public final View mo34109xa7fb02d5() {
        return (View) this.f36056hKqkFVOX.get();
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // com.google.android.gms.internal.ads.zzdrq
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final synchronized String mo34110qkFVOXoB() {
        return "1007";
    }

    @Override // com.google.android.gms.internal.ads.zzbmn
    /* JADX INFO: renamed from: ⱘx㯎m㮟Ë㠊ë㠢ㅻ㟡Ꮎᮃ㡙㚷㟉ᦍㆢ */
    public final synchronized void mo31525xm(IObjectWrapper iObjectWrapper) {
        try {
            if (this.f36054LdHgwGPDjtfZsNJM != null) {
                Object objM28859DjtfZsNJ = ObjectWrapper.m28859DjtfZsNJ(iObjectWrapper);
                if (!(objM28859DjtfZsNJ instanceof View)) {
                    int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                    com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Calling NativeAdViewHolderNonagonDelegate.setClickConfirmingView with wrong wrapped object");
                }
                this.f36054LdHgwGPDjtfZsNJM.m33944RSAaYbLdHg((View) objM28859DjtfZsNJ);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdrq
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final synchronized Map mo34111puWeUzyhK() {
        return this.f36053EcrQTnpuWeUz;
    }

    @Override // com.google.android.gms.internal.ads.zzdrq
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final synchronized Map mo34112YbLdHgwGPDjtfZsN() {
        return this.f36052RSAaY;
    }

    @Override // com.google.android.gms.internal.ads.zzdrq
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final synchronized IObjectWrapper mo34113zyhKq() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzdrq
    /* JADX INFO: renamed from: 㪞ÊㆍÜያÆჯª㔎ºᔤEᥤc㬑rᮋî㼍Q㯱øᚿTḠn㲬Ìⅹp㟕uᛑWᾷõᛰe㵨U㖃ÈᘯÉ㤩Úᇛzᜂû㵄y㴏Å, reason: contains not printable characters */
    public final FrameLayout mo34114EcrQTnpuWeUzy() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzdrq
    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final synchronized JSONObject mo34115OXoBRSAaYbL() {
        zzdpo zzdpoVar = this.f36054LdHgwGPDjtfZsNJM;
        if (zzdpoVar == null) {
            return null;
        }
        return zzdpoVar.m33950Cixm(mo34109xa7fb02d5(), mo34112YbLdHgwGPDjtfZsN(), mo34111puWeUzyhK());
    }

    @Override // com.google.android.gms.internal.ads.zzdrq
    /* JADX INFO: renamed from: 㬕þ㤬ùᜐòⅣÿ㜹C㿕µ㝣ñᒠå㺚iჴxᴂmḅËታë㓺㖶㜬㞆Ί㥷, reason: contains not printable characters */
    public final synchronized View mo34116Cixm(String str) {
        WeakReference weakReference = (WeakReference) this.f36052RSAaY.get(str);
        if (weakReference == null) {
            return null;
        }
        return (View) weakReference.get();
    }

    @Override // com.google.android.gms.internal.ads.zzdrq
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final zzbes mo34117oBRSAaY() {
        return this.f36055jtfZsNJMlC;
    }

    public zzdqm(View view, HashMap map, HashMap map2) {
        view.setOnTouchListener(this);
        view.setOnClickListener(this);
        com.google.android.gms.ads.internal.zzt.m27406ixm();
        zzcge.m32334zyhKqkFVOX(view, this);
        com.google.android.gms.ads.internal.zzt.m27406ixm();
        zzcge.m32333EcrQTnpuWeUzy(view, this);
        this.f36056hKqkFVOX = new WeakReference(view);
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            View view2 = (View) entry.getValue();
            if (view2 != null) {
                this.f36053EcrQTnpuWeUz.put(str, new WeakReference(view2));
                if (!"1098".equals(str) && !OinyKsWeRKQE.ZClhJzGUJl.equals(str)) {
                    view2.setOnTouchListener(this);
                    view2.setClickable(true);
                    view2.setOnClickListener(this);
                }
            }
        }
        this.f36052RSAaY.putAll(this.f36053EcrQTnpuWeUz);
        for (Map.Entry entry2 : map2.entrySet()) {
            View view3 = (View) entry2.getValue();
            if (view3 != null) {
                this.f36051VOXoBRSAa.put((String) entry2.getKey(), new WeakReference(view3));
                view3.setOnTouchListener(this);
                view3.setClickable(false);
            }
        }
        this.f36052RSAaY.putAll(this.f36051VOXoBRSAa);
        this.f36055jtfZsNJMlC = new zzbes(view.getContext(), view);
    }
}
