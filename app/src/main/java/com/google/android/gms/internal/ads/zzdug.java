package com.google.android.gms.internal.ads;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.collection.ArrayMap;
import androidx.collection.SimpleArrayMap;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdug extends zzbmu {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public zzdqs f36385VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public zzdpo f36386RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final zzdpt f36387EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Context f36388hKqkFVOX;

    public zzdug(Context context, zzdpt zzdptVar, zzdqs zzdqsVar, zzdpo zzdpoVar) {
        this.f36388hKqkFVOX = context;
        this.f36387EcrQTnpuWeUz = zzdptVar;
        this.f36385VOXoBRSAa = zzdqsVar;
        this.f36386RSAaY = zzdpoVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbmv
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
    public final com.google.android.gms.ads.internal.client.zzea mo31563fZsNJMl() {
        return this.f36387EcrQTnpuWeUz.m34009hKqkFVOXoB();
    }

    @Override // com.google.android.gms.internal.ads.zzbmv
    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ */
    public final boolean mo31564EcrQTnpuWeU() {
        zzdpo zzdpoVar = this.f36386RSAaY;
        if (zzdpoVar != null && !zzdpoVar.m33982AaYbLdHgwGPDjtfZ()) {
            return false;
        }
        zzdpt zzdptVar = this.f36387EcrQTnpuWeUz;
        return zzdptVar.m34027sNJMlCixm() != null && zzdptVar.m34035ixm() == null;
    }

    @Override // com.google.android.gms.internal.ads.zzbmv
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public final void mo31565lCixm() {
        zzdpo zzdpoVar = this.f36386RSAaY;
        if (zzdpoVar != null) {
            zzdpoVar.mo33285zyhKqkFVOX();
        }
        this.f36386RSAaY = null;
        this.f36385VOXoBRSAa = null;
    }

    @Override // com.google.android.gms.internal.ads.zzbmv
    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿 */
    public final void mo31566lCixm() {
        try {
            String strM34057jtfZsNJMlC = this.f36387EcrQTnpuWeUz.m34057jtfZsNJMlC();
            if (Objects.equals(strM34057jtfZsNJMlC, "Google")) {
                int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Illegal argument specified for omid partner name.");
            } else if (TextUtils.isEmpty(strM34057jtfZsNJMlC)) {
                int i2 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Not starting OMID session. OM partner name has not been configured.");
            } else {
                zzdpo zzdpoVar = this.f36386RSAaY;
                if (zzdpoVar != null) {
                    zzdpoVar.m33964sNJMlCixm(strM34057jtfZsNJMlC, false);
                }
            }
        } catch (NullPointerException e) {
            com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32265fZsNJMl(e, "InternalNativeCustomTemplateAdShim.initializeDisplayOpenMeasurement");
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbmv
    /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì */
    public final boolean mo31558SAaYbLdH(IObjectWrapper iObjectWrapper) {
        zzdqs zzdqsVar;
        Object objM28859DjtfZsNJ = ObjectWrapper.m28859DjtfZsNJ(iObjectWrapper);
        if (!(objM28859DjtfZsNJ instanceof ViewGroup) || (zzdqsVar = this.f36385VOXoBRSAa) == null || !zzdqsVar.m34125RSAaYb((ViewGroup) objM28859DjtfZsNJ)) {
            return false;
        }
        this.f36387EcrQTnpuWeUz.m34035ixm().mo32687AaYbLdH(new zzduf(this, "_videoMediaView"));
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzbmv
    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ */
    public final String mo31567sNJMlCixm(String str) {
        return (String) this.f36387EcrQTnpuWeUz.m34023zyhKqkFVO().get(str);
    }

    @Override // com.google.android.gms.internal.ads.zzbmv
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP */
    public final zzbmb mo31568RSAaYbLdHgwGP() {
        try {
            return this.f36386RSAaY.m33954VOXoBRSAa().m33995zyhKqkFVOX();
        } catch (NullPointerException e) {
            com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32265fZsNJMl(e, "InternalNativeCustomTemplateAdShim.getMediaContent");
            return null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbmv
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public final IObjectWrapper mo31559qkFVOXoB() {
        return ObjectWrapper.m28858xa7fb02d5(this.f36388hKqkFVOX);
    }

    @Override // com.google.android.gms.internal.ads.zzbmv
    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾 */
    public final zzbme mo31569ixm(String str) {
        return (zzbme) this.f36387EcrQTnpuWeUz.m34022RSAaY().get(str);
    }

    @Override // com.google.android.gms.internal.ads.zzbmv
    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG */
    public final void mo31570YbLdHgwG(String str) {
        zzdpo zzdpoVar = this.f36386RSAaY;
        if (zzdpoVar != null) {
            zzdpoVar.m33967OXoBRSAa(str);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbmv
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public final void mo31571puWeUzyhK() {
        zzdpo zzdpoVar = this.f36386RSAaY;
        if (zzdpoVar != null) {
            zzdpoVar.m33990Cixm();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbmv
    /* JADX INFO: renamed from: 㘎s㜥N㙇JↈÀᴅð㕞MᘈéᙪúⰠlⰻþⴾùᲘòᓡÿ㦻C */
    public final boolean mo31560sNJMlC(IObjectWrapper iObjectWrapper) {
        zzdqs zzdqsVar;
        Object objM28859DjtfZsNJ = ObjectWrapper.m28859DjtfZsNJ(iObjectWrapper);
        if (!(objM28859DjtfZsNJ instanceof ViewGroup) || (zzdqsVar = this.f36385VOXoBRSAa) == null || !zzdqsVar.m34131oBRSAaY((ViewGroup) objM28859DjtfZsNJ)) {
            return false;
        }
        this.f36387EcrQTnpuWeUz.m34025lCixm().mo32687AaYbLdH(new zzduf(this, "_videoMediaView"));
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzbmv
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public final String mo31561jtfZsNJMlC() {
        return this.f36387EcrQTnpuWeUz.m34028DjtfZsNJMl();
    }

    @Override // com.google.android.gms.internal.ads.zzbmv
    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L */
    public final boolean mo31572OXoBRSAaYbL() {
        zzdpt zzdptVar = this.f36387EcrQTnpuWeUz;
        zzeln zzelnVarM34037EcrQTnpuWeUz = zzdptVar.m34037EcrQTnpuWeUz();
        if (zzelnVarM34037EcrQTnpuWeUz == null) {
            int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Trying to start OMID session before creation.");
            return false;
        }
        com.google.android.gms.ads.internal.zzt.m27421hKqkFVOX().mo34910puWeUzyhK(zzelnVarM34037EcrQTnpuWeUz.m34923zyhKqkFVOX());
        if (zzdptVar.m34027sNJMlCixm() == null) {
            return true;
        }
        zzdptVar.m34027sNJMlCixm().mo31706XoBRSAaYbLdH("onSdkLoaded", new ArrayMap());
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzbmv
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public final List mo31573oBRSAaY() {
        try {
            zzdpt zzdptVar = this.f36387EcrQTnpuWeUz;
            SimpleArrayMap simpleArrayMapM34022RSAaY = zzdptVar.m34022RSAaY();
            SimpleArrayMap simpleArrayMapM34023zyhKqkFVO = zzdptVar.m34023zyhKqkFVO();
            String[] strArr = new String[simpleArrayMapM34022RSAaY.getSize() + simpleArrayMapM34023zyhKqkFVO.getSize()];
            int i = 0;
            for (int i2 = 0; i2 < simpleArrayMapM34022RSAaY.getSize(); i2++) {
                strArr[i] = (String) simpleArrayMapM34022RSAaY.m2209jtfZsNJMlC(i2);
                i++;
            }
            for (int i3 = 0; i3 < simpleArrayMapM34023zyhKqkFVO.getSize(); i3++) {
                strArr[i] = (String) simpleArrayMapM34023zyhKqkFVO.m2209jtfZsNJMlC(i3);
                i++;
            }
            return Arrays.asList(strArr);
        } catch (NullPointerException e) {
            com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32265fZsNJMl(e, "InternalNativeCustomTemplateAdShim.getAvailableAssetNames");
            return new ArrayList();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbmv
    /* JADX INFO: renamed from: 㺫Ýᢸh㗏ôᗩK㺪ÏᄈÂᩁqᎴÍⱞkጸF㛟VṈç */
    public final void mo31574hKqkFV(IObjectWrapper iObjectWrapper) {
        zzdpo zzdpoVar;
        Object objM28859DjtfZsNJ = ObjectWrapper.m28859DjtfZsNJ(iObjectWrapper);
        if (!(objM28859DjtfZsNJ instanceof View) || this.f36387EcrQTnpuWeUz.m34037EcrQTnpuWeUz() == null || (zzdpoVar = this.f36386RSAaY) == null) {
            return;
        }
        zzdpoVar.m33992hKqkFVOX((View) objM28859DjtfZsNJ);
    }

    /* JADX INFO: renamed from: 㿭g㒺wᇨá㟛GჭP㧪DᣴjᤔÇウt㴳â㲶ÛᨩfᎥÁᰜà㐁Zᖝè㓓Ù㸱sይNẤJḾÀㆮð㦴Mṗéᩀúᔩlⵢþ, reason: contains not printable characters */
    public final /* synthetic */ zzdpo m34244gwGPDjtfZsNJMl() {
        return this.f36386RSAaY;
    }
}
