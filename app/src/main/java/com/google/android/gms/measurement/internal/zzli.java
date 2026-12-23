package com.google.android.gms.measurement.internal;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseArray;
import androidx.collection.ArrayMap;
import androidx.privacysandbox.ads.adservices.java.measurement.MeasurementManagerFutures;
import com.dev47apps.obsdroidcam.AbstractC0077;
import com.dev47apps.obsdroidcam.AbstractC1801Cixm;
import com.dev47apps.obsdroidcam.AbstractC1985TnpuWeUzyhK;
import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;
import com.dev47apps.obsdroidcam.Oo;
import com.dev47apps.obsdroidcam.RG;
import com.dev47apps.obsdroidcam.SG;
import com.dev47apps.obsdroidcam.TG;
import com.dev47apps.obsdroidcam.TnpuWeUzyhK;
import com.google.ads.mediation.inmobi.rtb.dOZm.GbCuehJmsKna;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.CollectionUtils;
import com.google.android.gms.common.util.Strings;
import com.google.android.gms.internal.measurement.zzql;
import com.google.firebase.analytics.connector.internal.fGs.bSkeQy;
import com.iab.omid.library.inmobi.processor.kw.xBrkh;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.PriorityQueue;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Function;

/* JADX INFO: loaded from: classes2.dex */
public final class zzli extends zzg {

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public zzay f48484DjtfZs;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public zzjo f48485RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public int f48486fZsNJMl;

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final AtomicLong f48487EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public boolean f48488lCixm;

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public SharedPreferences.OnSharedPreferenceChangeListener f48489lCixm;

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public final zzpn f48490sNJMlCixm;

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public boolean f48491DjtfZsNJMl;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public zzjk f48492RSAaYbLdHgwGP;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public PriorityQueue f48493qkFVOXoB;

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public zzay f48494ixm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public zzkx f48495ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final Object f48496puWeUzyhK;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public zzay f48497YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public boolean f48498zyhKq;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public boolean f48499jtfZsNJMlC;

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public zzay f48500xm;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final AtomicReference f48501qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final zzx f48502OXoBRSAaYbL;

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public long f48503zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final Set f48504oBRSAaY;

    public zzli(zzib zzibVar) {
        super(zzibVar);
        this.f48504oBRSAaY = new CopyOnWriteArraySet();
        this.f48496puWeUzyhK = new Object();
        this.f48488lCixm = false;
        this.f48486fZsNJMl = 1;
        this.f48491DjtfZsNJMl = true;
        this.f48490sNJMlCixm = new zzkm(this);
        this.f48501qkFVOXoBRSAaY = new AtomicReference();
        this.f48492RSAaYbLdHgwGP = zzjk.f48363ixm;
        this.f48503zyhKqkFVOX = -1L;
        this.f48487EcrQTnpuWeU = new AtomicLong(0L);
        this.f48502OXoBRSAaYbL = new zzx(zzibVar);
    }

    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú, reason: contains not printable characters */
    public final /* synthetic */ void m45216vIEcrQTnpuWeU(int i) {
        this.f48486fZsNJMl = i;
    }

    /* JADX INFO: renamed from: ᄀíẓü㗩ÎᴵÔᎼýⲱRᇰS㖓AᦤÑᚶa㾳êᯀã㤷æ㞉YᨸÐᙣb㩀Ó㾠LᗇdᇕHბìὥg, reason: contains not printable characters */
    public final Boolean m45217RSAaYbLdHg() {
        AtomicReference atomicReference = new AtomicReference();
        return (Boolean) this.f48345zyhKqkFVOX.mo45126EcrQTnpuWeUzy().m45105lCixm(atomicReference, 15000L, "boolean test flag value", new zzkd(this, atomicReference));
    }

    /* JADX INFO: renamed from: ᄳûᛶy㦶ÅᖸÃṩÄ㙺ï㧰Ýᵁh㚐ô㬬K㨹Ï㨋Âᦻq㣁Í㩇kᙿFᐝVᶔç㿩OᶰÕ㧥Ø㦎XⱝÞⴋö㞩Òᒇäↆo㓝Bᢃíᕞü, reason: contains not printable characters */
    public final void m45218yhKqkFVOXoB() {
        zzog zzogVar;
        mo44836puWeUzyhK();
        this.f48498zyhKq = false;
        if (m45273oBRSAaYbLdHgwGPD().isEmpty() || this.f48488lCixm || (zzogVar = (zzog) m45273oBRSAaYbLdHgwGPD().poll()) == null) {
            return;
        }
        zzib zzibVar = this.f48345zyhKqkFVOX;
        MeasurementManagerFutures measurementManagerFuturesM45613EcrQTnpuWeU = zzibVar.m45152LdHgwGPDjtfZsNJM().m45613EcrQTnpuWeU();
        if (measurementManagerFuturesM45613EcrQTnpuWeU != null) {
            this.f48488lCixm = true;
            zzgr zzgrVarM44922sNJMlCixm = zzibVar.mo45150zyhKqkFVOX().m44922sNJMlCixm();
            String str = zzogVar.f48731hKqkFVOX;
            zzgrVarM44922sNJMlCixm.m44908EcrQTnpuWeUzy("Registering trigger URI", str);
            InterfaceFutureC0647g3 interfaceFutureC0647g3Mo13522RSAaYb = measurementManagerFuturesM45613EcrQTnpuWeU.mo13522RSAaYb(Uri.parse(str));
            if (interfaceFutureC0647g3Mo13522RSAaYb != null) {
                AbstractC0077.m24176zyhKqkFVOX(interfaceFutureC0647g3Mo13522RSAaYb, new zzjv(this, zzogVar), new zzju(this));
            } else {
                this.f48488lCixm = false;
                m45273oBRSAaYbLdHgwGPD().add(zzogVar);
            }
        }
    }

    /* JADX INFO: renamed from: ኗÃᏀÄ㛮ï㚪Ýᮅh㸳ô㗂K㱳ÏᢘÂናq㬅Í㡍kᣄFᡰV㦬çᘶO㮷ÕẞØᛷX㯼ÞᵿöㆄÒⶰä㳚oፒB㭙íᅮü㪢Î, reason: contains not printable characters */
    public final Double m45219hKqkFVOXoB() {
        AtomicReference atomicReference = new AtomicReference();
        return (Double) this.f48345zyhKqkFVOX.mo45126EcrQTnpuWeUzy().m45105lCixm(atomicReference, 15000L, "double test flag value", new zzkq(this, atomicReference));
    }

    /* JADX INFO: renamed from: ጊf㨭Áᦈà㼙Zḓè㸚Ù㗗s㴩NᇋJ㣑Àᠵð㯅M㿌é㴊ú㠌lᓉþᗚùᕛòᴠÿ㟎C㬚µ㔿ñᇒåᏑiឰxᨧmᨀË㑹ëᤙ, reason: contains not printable characters */
    public final void m45220fZsNJMlCixm() {
        mo44836puWeUzyhK();
        zzay zzayVar = this.f48484DjtfZs;
        if (zzayVar != null) {
            zzayVar.m44790RSAaYb();
        }
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final void m45221lCixm() {
        mo44836puWeUzyhK();
        zzib zzibVar = this.f48345zyhKqkFVOX;
        if (zzibVar.m45154AaYbLdHgwGPDjtfZ().f48157lCixm.m45032zyhKqkFVOX()) {
            zzibVar.mo45150zyhKqkFVOX().m44927xm().m44911zyhKqkFVOX("Deferred Deep Link already retrieved. Not fetching again.");
            return;
        }
        long jM45036zyhKqkFVOX = zzibVar.m45154AaYbLdHgwGPDjtfZ().f48170xm.m45036zyhKqkFVOX();
        zzibVar.m45154AaYbLdHgwGPDjtfZ().f48170xm.m45035EcrQTnpuWeUzy(1 + jM45036zyhKqkFVOX);
        zzibVar.m45141sNJMlCixm();
        if (jM45036zyhKqkFVOX >= 5) {
            zzibVar.mo45150zyhKqkFVOX().m44928OXoBRSAaYbL().m44911zyhKqkFVOX("Permanently failed to retrieve Deferred Deep Link. Reached maximum retries.");
            zzibVar.m45154AaYbLdHgwGPDjtfZ().f48157lCixm.m45031EcrQTnpuWeUzy(true);
        } else {
            if (this.f48494ixm == null) {
                this.f48494ixm = new zzkf(this, this.f48345zyhKqkFVOX);
            }
            this.f48494ixm.m44789EcrQTnpuWeUzy(0L);
        }
    }

    /* JADX INFO: renamed from: ፓÊ㔑Ü㞈ÆችªタºᡥE㨲cリr㻠îᓤQႥø㬜TᘸnኳÌ㻯pᇷu㽜Wᡵõ, reason: contains not printable characters */
    public final Integer m45222EcrQTnpuW() {
        AtomicReference atomicReference = new AtomicReference();
        return (Integer) this.f48345zyhKqkFVOX.mo45126EcrQTnpuWeUzy().m45105lCixm(atomicReference, 15000L, "int test flag value", new zzkp(this, atomicReference));
    }

    /* JADX INFO: renamed from: ᐂë㒩ᇶⴷ㬊㲯㖼ᙼᡙᑸᘒㄤⳚ㘙㽌㲪, reason: contains not printable characters */
    public final /* synthetic */ zzay m45223() {
        return this.f48494ixm;
    }

    /* JADX INFO: renamed from: ᑭÅᄑÃᗢÄᘽïₖÝⲇh㔗ô㧯K㯋Ï㩣Âᥞq㜠Í㣒kᇑF㖌V㼐çᔑOᣑÕᆚØᰉXỖÞ㓠ö㫤ÒỹäẋoᠬBጚíᐁüᗤÎ㠯Ôᝏý㐐RዷS, reason: contains not printable characters */
    public final void m45224x30d4d93a(Bundle bundle, int i, long j) {
        Object obj;
        String string;
        m44865fZsNJMl();
        zzjk zzjkVar = zzjk.f48363ixm;
        zzjj[] zzjjVarArrM45183oBRSAaY = zzji.STORAGE.m45183oBRSAaY();
        int length = zzjjVarArrM45183oBRSAaY.length;
        int i2 = 0;
        while (true) {
            obj = null;
            if (i2 >= length) {
                break;
            }
            String str = zzjjVarArrM45183oBRSAaY[i2].f48362hKqkFVOX;
            if (bundle.containsKey(str) && (string = bundle.getString(str)) != null) {
                if (string.equals("granted")) {
                    obj = Boolean.TRUE;
                } else if (string.equals("denied")) {
                    obj = Boolean.FALSE;
                }
                if (obj == null) {
                    obj = string;
                    break;
                }
            }
            i2++;
        }
        if (obj != null) {
            zzib zzibVar = this.f48345zyhKqkFVOX;
            zzibVar.mo45150zyhKqkFVOX().m44925ixm().m44908EcrQTnpuWeUzy("Ignoring invalid consent setting", obj);
            zzibVar.mo45150zyhKqkFVOX().m44925ixm().m44911zyhKqkFVOX("Valid consent values are 'granted', 'denied'");
        }
        boolean zM45102EcrQTnpuWeU = this.f48345zyhKqkFVOX.mo45126EcrQTnpuWeUzy().m45102EcrQTnpuWeU();
        zzjk zzjkVarM45193oBRSAaY = zzjk.m45193oBRSAaY(bundle, i);
        if (zzjkVarM45193oBRSAaY.m45200ixm()) {
            m45274oBRSAaYb(zzjkVarM45193oBRSAaY, zM45102EcrQTnpuWeU);
        }
        zzaz zzazVarM44796puWeUzyhK = zzaz.m44796puWeUzyhK(bundle, i);
        if (zzazVarM44796puWeUzyhK.m44801RSAaYb()) {
            m45229AaYbLdH(zzazVarM44796puWeUzyhK, zM45102EcrQTnpuWeU);
        }
        Boolean boolM44795lCixm = zzaz.m44795lCixm(bundle);
        if (boolM44795lCixm != null) {
            String str2 = i == -30 ? "tcf" : "app";
            if (zM45102EcrQTnpuWeU) {
                m45234RSAaY(str2, "allow_personalized_ads", boolM44795lCixm.toString(), j);
            } else {
                m45254EcrQTnpuWeUz(str2, "allow_personalized_ads", boolM44795lCixm.toString(), false, j);
            }
        }
    }

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public final void m45225xb13f1487(String str, String str2, Bundle bundle) {
        zzib zzibVar = this.f48345zyhKqkFVOX;
        long jMo28736zyhKqkFVOX = zzibVar.mo45155jtfZsNJMlC().mo28736zyhKqkFVOX();
        Preconditions.m28491qkFVOXoBRSAaY(str);
        Bundle bundle2 = new Bundle();
        bundle2.putString("name", str);
        bundle2.putLong("creation_timestamp", jMo28736zyhKqkFVOX);
        if (str2 != null) {
            bundle2.putString("expired_event_name", str2);
            bundle2.putBundle("expired_event_params", bundle);
        }
        zzibVar.mo45126EcrQTnpuWeUzy().m45109ixm(new zzki(this, bundle2));
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final void m45226EcrQTnpuWeU(String str, String str2, Bundle bundle) {
        m45267zyhKqkFVOX(str, str2, bundle, true, true, this.f48345zyhKqkFVOX.mo45155jtfZsNJMlC().mo28736zyhKqkFVOX());
    }

    /* JADX INFO: renamed from: ᗰC㑍µ㗿ñᯚåᇞi㻢xὶmᱨË㩍ë㞎ⱼ㴀㗾ᦏᅀⵓㅸ㬟ₙቘḸᅉከⴽ㣕㠠㵆ሁᖣ, reason: contains not printable characters */
    public final void m45227Cixm() {
        zzib zzibVar = this.f48345zyhKqkFVOX;
        if (!(zzibVar.mo45158oBRSAaY().getApplicationContext() instanceof Application) || this.f48495ixm == null) {
            return;
        }
        ((Application) zzibVar.mo45158oBRSAaY().getApplicationContext()).unregisterActivityLifecycleCallbacks(this.f48495ixm);
    }

    /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H, reason: contains not printable characters */
    public final void m45229AaYbLdH(zzaz zzazVar, boolean z) {
        zzks zzksVar = new zzks(this, zzazVar);
        if (!z) {
            this.f48345zyhKqkFVOX.mo45126EcrQTnpuWeUzy().m45109ixm(zzksVar);
        } else {
            mo44836puWeUzyhK();
            zzksVar.run();
        }
    }

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public final String m45230zyhKq() {
        zzlt zzltVarM45293lCixm = this.f48345zyhKqkFVOX.m45145Cixm().m45293lCixm();
        if (zzltVarM45293lCixm != null) {
            return zzltVarM45293lCixm.f48531EcrQTnpuWeUzy;
        }
        return null;
    }

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public final void m45231EcrQTnpuWeU() {
        mo44836puWeUzyhK();
        m44865fZsNJMl();
        if (this.f48345zyhKqkFVOX.m45144qkFVOXoB()) {
            zzib zzibVar = this.f48345zyhKqkFVOX;
            zzal zzalVarM45141sNJMlCixm = zzibVar.m45141sNJMlCixm();
            zzalVarM45141sNJMlCixm.f48345zyhKqkFVOX.mo45146ixm();
            Boolean boolM44676XoBRSAaYbLdHgw = zzalVarM45141sNJMlCixm.m44676XoBRSAaYbLdHgw("google_analytics_deferred_deep_link_enabled");
            if (boolM44676XoBRSAaYbLdHgw != null && boolM44676XoBRSAaYbLdHgw.booleanValue()) {
                zzibVar.mo45150zyhKqkFVOX().m44927xm().m44911zyhKqkFVOX("Deferred Deep Link feature enabled.");
                zzibVar.mo45126EcrQTnpuWeUzy().m45109ixm(new Runnable() { // from class: com.google.android.gms.measurement.internal.zzlg
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        this.f48481hKqkFVOX.m45221lCixm();
                    }
                });
            }
            this.f48345zyhKqkFVOX.m45137XoBRSAaYbLdHgw().m45335DjtfZsNJMl();
            this.f48491DjtfZsNJMl = false;
            zzhg zzhgVarM45154AaYbLdHgwGPDjtfZ = zzibVar.m45154AaYbLdHgwGPDjtfZ();
            zzhgVarM45154AaYbLdHgwGPDjtfZ.mo44836puWeUzyhK();
            String string = zzhgVarM45154AaYbLdHgwGPDjtfZ.m45044EcrQTnpuWeU().getString("previous_os_version", null);
            zzhgVarM45154AaYbLdHgwGPDjtfZ.f48345zyhKqkFVOX.m45139eUzyhK().m45176DjtfZs();
            String str = Build.VERSION.RELEASE;
            if (!TextUtils.isEmpty(str) && !str.equals(string)) {
                SharedPreferences.Editor editorEdit = zzhgVarM45154AaYbLdHgwGPDjtfZ.m45044EcrQTnpuWeU().edit();
                editorEdit.putString("previous_os_version", str);
                editorEdit.apply();
            }
            if (TextUtils.isEmpty(string)) {
                return;
            }
            zzibVar.m45139eUzyhK().m45176DjtfZs();
            if (string.equals(str)) {
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("_po", string);
            m45253ixm("auto", "_ou", bundle);
        }
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final void m45232VOXoBRSAa(String str, String str2, long j, Object obj) {
        this.f48345zyhKqkFVOX.mo45126EcrQTnpuWeUzy().m45109ixm(new zzkc(this, str, str2, obj, j));
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0053 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:18:0x0055  */
    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final void m45234RSAaY(String str, String str2, Object obj, long j) {
        Preconditions.m28491qkFVOXoBRSAaY(str);
        Preconditions.m28491qkFVOXoBRSAaY(str2);
        mo44836puWeUzyhK();
        m44865fZsNJMl();
        Object obj2 = obj;
        if ("allow_personalized_ads".equals(str2)) {
            if (obj instanceof String) {
                String str3 = (String) obj;
                if (!TextUtils.isEmpty(str3)) {
                    long j2 = true != "false".equals(str3.toLowerCase(Locale.ENGLISH)) ? 0L : 1L;
                    zzib zzibVar = this.f48345zyhKqkFVOX;
                    Long lValueOf = Long.valueOf(j2);
                    zzibVar.m45154AaYbLdHgwGPDjtfZ().f48167zyhKq.m45041EcrQTnpuWeUzy(lValueOf.longValue() == 1 ? "true" : "false");
                    obj = lValueOf;
                } else if (obj == null) {
                    this.f48345zyhKqkFVOX.m45154AaYbLdHgwGPDjtfZ().f48167zyhKq.m45041EcrQTnpuWeUzy("unset");
                    obj = obj;
                }
                str2 = "_npa";
            } else if (obj == null) {
                this.f48345zyhKqkFVOX.m45154AaYbLdHgwGPDjtfZ().f48167zyhKq.m45041EcrQTnpuWeUzy("unset");
                obj = obj;
                str2 = "_npa";
            }
            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44910ixm("Setting user property(FE)", "non_personalized_ads(_npa)", obj);
            obj2 = obj;
        }
        String str4 = str2;
        Object obj3 = obj2;
        zzib zzibVar2 = this.f48345zyhKqkFVOX;
        if (!zzibVar2.m45157qkFVOXoBRSAaY()) {
            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44911zyhKqkFVOX("User property not set since app measurement is disabled");
        } else if (zzibVar2.m45144qkFVOXoB()) {
            this.f48345zyhKqkFVOX.m45137XoBRSAaYbLdHgw().m45338RSAaYbLdHgwGP(new zzpk(str4, j, obj3, str));
        }
    }

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public final void m45235XoBRSAaYbLdHgw(zzjp zzjpVar) {
        m44865fZsNJMl();
        Preconditions.m28484qkFVOXoB(zzjpVar);
        if (this.f48504oBRSAaY.add(zzjpVar)) {
            return;
        }
        this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44928OXoBRSAaYbL().m44911zyhKqkFVOX("OnEventListener already registered");
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final void m45236zyhKqkFVO(String str) {
        this.f48501qkFVOXoBRSAaY.set(str);
    }

    /* JADX INFO: renamed from: ᥑÍ㿎k㴓FᑓVὡçⵒOᖠÕᮔØᤋX㦾Þⴅö㢯Ò㳬äₗoᎳB㓼í㷤üᙑÎ㿄Ô㸘ýᏪRᏒSᗝAỵÑ㒟aᘤêⴔãᛘæႁY, reason: contains not printable characters */
    public final String m45237kFVOXoBRSAaY() {
        AtomicReference atomicReference = new AtomicReference();
        return (String) this.f48345zyhKqkFVOX.mo45126EcrQTnpuWeUzy().m45105lCixm(atomicReference, 15000L, "String test flag value", new zzkn(this, atomicReference));
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public final void m45238lCixm(String str, String str2, long j, Bundle bundle) {
        mo44836puWeUzyhK();
        boolean z = true;
        if (this.f48485RSAaYb != null && !zzpo.m45593OXoBRS(str2)) {
            z = false;
        }
        m45264xm(str, str2, j, bundle, true, z, true, null);
    }

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public final void m45239eUzyhK(zzjp zzjpVar) {
        m44865fZsNJMl();
        Preconditions.m28484qkFVOXoB(zzjpVar);
        if (this.f48504oBRSAaY.remove(zzjpVar)) {
            return;
        }
        this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44928OXoBRSAaYbL().m44911zyhKqkFVOX("OnEventListener had not been registered");
    }

    /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì, reason: contains not printable characters */
    public final void m45240SAaYbLdH(Boolean bool, boolean z) {
        mo44836puWeUzyhK();
        m44865fZsNJMl();
        zzib zzibVar = this.f48345zyhKqkFVOX;
        zzibVar.mo45150zyhKqkFVOX().m44927xm().m44908EcrQTnpuWeUzy("Setting app measurement enabled (FE)", bool);
        zzibVar.m45154AaYbLdHgwGPDjtfZ().m45048DjtfZsNJMl(bool);
        if (z) {
            zzhg zzhgVarM45154AaYbLdHgwGPDjtfZ = zzibVar.m45154AaYbLdHgwGPDjtfZ();
            zzib zzibVar2 = zzhgVarM45154AaYbLdHgwGPDjtfZ.f48345zyhKqkFVOX;
            zzhgVarM45154AaYbLdHgwGPDjtfZ.mo44836puWeUzyhK();
            SharedPreferences.Editor editorEdit = zzhgVarM45154AaYbLdHgwGPDjtfZ.m45044EcrQTnpuWeU().edit();
            if (bool != null) {
                editorEdit.putBoolean("measurement_enabled_from_api", bool.booleanValue());
            } else {
                editorEdit.remove("measurement_enabled_from_api");
            }
            editorEdit.apply();
        }
        if (this.f48345zyhKqkFVOX.m45130fZsNJMl() || !(bool == null || bool.booleanValue())) {
            m45233LdHgwGPDjtfZ();
        }
    }

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final void m45241ZsNJMlCixm(long j) {
        this.f48501qkFVOXoBRSAaY.set(null);
        this.f48345zyhKqkFVOX.mo45126EcrQTnpuWeUzy().m45109ixm(new zzkg(this, j));
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public final void m45242sNJMlCixm(String str, String str2, Bundle bundle, String str3) {
        zzib.m45125zyhKqkFVOX();
        m45263AaYbLdHgwGPDjtfZ("auto", str2, this.f48345zyhKqkFVOX.mo45155jtfZsNJMlC().mo28736zyhKqkFVOX(), bundle, false, true, true, str3);
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final void m45243DjtfZsNJMl() {
        mo44836puWeUzyhK();
        zzib zzibVar = this.f48345zyhKqkFVOX;
        zzibVar.mo45150zyhKqkFVOX().m44927xm().m44911zyhKqkFVOX("Register tcfPrefChangeListener.");
        if (this.f48489lCixm == null) {
            this.f48500xm = new zzka(this, this.f48345zyhKqkFVOX);
            this.f48489lCixm = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: com.google.android.gms.measurement.internal.zzld
                @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                public final /* synthetic */ void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
                    this.f48476hKqkFVOX.m45246YbLdHgwGPDjtfZsN(sharedPreferences, str);
                }
            };
        }
        zzibVar.m45154AaYbLdHgwGPDjtfZ().m45055zyhKqkFVOX().registerOnSharedPreferenceChangeListener(this.f48489lCixm);
    }

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public final /* synthetic */ void m45244x6428a58a(int i) {
        if (this.f48497YbLdHgwGPDjtfZsN == null) {
            this.f48497YbLdHgwGPDjtfZsN = new zzjw(this, this.f48345zyhKqkFVOX);
        }
        this.f48497YbLdHgwGPDjtfZsN.m44789EcrQTnpuWeUzy(((long) i) * 1000);
    }

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public final int m45245OXoBRSAa(String str) {
        Preconditions.m28491qkFVOXoBRSAaY(str);
        this.f48345zyhKqkFVOX.m45141sNJMlCixm();
        return 25;
    }

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public final /* synthetic */ void m45246YbLdHgwGPDjtfZsN(SharedPreferences sharedPreferences, String str) {
        zzib zzibVar = this.f48345zyhKqkFVOX;
        if (!zzibVar.m45141sNJMlCixm().m44673EcrQTnpuWeU(null, zzfx.f47989DjtfZsNJ)) {
            if (Objects.equals(str, "IABTCF_TCString")) {
                zzibVar.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44911zyhKqkFVOX("IABTCF_TCString change picked up in listener.");
                ((zzay) Preconditions.m28484qkFVOXoB(this.f48500xm)).m44789EcrQTnpuWeUzy(500L);
                return;
            }
            return;
        }
        if (Objects.equals(str, "IABTCF_TCString") || Objects.equals(str, "IABTCF_gdprApplies") || Objects.equals(str, "IABTCF_EnableAdvertiserConsentMode")) {
            zzibVar.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44911zyhKqkFVOX("IABTCF_TCString change picked up in listener.");
            ((zzay) Preconditions.m28484qkFVOXoB(this.f48500xm)).m44789EcrQTnpuWeUzy(500L);
        }
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final void m45247RSAaYbLdHgwGP(zzjk zzjkVar) {
        mo44836puWeUzyhK();
        boolean z = (zzjkVar.m45198RSAaYbLdHgwGP(zzjj.ANALYTICS_STORAGE) && zzjkVar.m45198RSAaYbLdHgwGP(zzjj.AD_STORAGE)) || this.f48345zyhKqkFVOX.m45137XoBRSAaYbLdHgw().m45347LdHgwGPDjtfZsNJM();
        zzib zzibVar = this.f48345zyhKqkFVOX;
        if (z != zzibVar.m45130fZsNJMl()) {
            zzibVar.m45133lCixm(z);
            zzhg zzhgVarM45154AaYbLdHgwGPDjtfZ = this.f48345zyhKqkFVOX.m45154AaYbLdHgwGPDjtfZ();
            zzib zzibVar2 = zzhgVarM45154AaYbLdHgwGPDjtfZ.f48345zyhKqkFVOX;
            zzhgVarM45154AaYbLdHgwGPDjtfZ.mo44836puWeUzyhK();
            Boolean boolValueOf = zzhgVarM45154AaYbLdHgwGPDjtfZ.m45044EcrQTnpuWeU().contains("measurement_enabled_from_api") ? Boolean.valueOf(zzhgVarM45154AaYbLdHgwGPDjtfZ.m45044EcrQTnpuWeU().getBoolean("measurement_enabled_from_api", true)) : null;
            if (!z || boolValueOf == null || boolValueOf.booleanValue()) {
                m45240SAaYbLdH(Boolean.valueOf(z), false);
            }
        }
    }

    /* JADX INFO: renamed from: ℸù㜷ò㢗ÿ㫱CἩµ㒏ñᲫåဨiẫx㪺mᡪË㡶ëዒ㭩㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾ, reason: contains not printable characters */
    public final /* synthetic */ int m45248Cixm(Throwable th) {
        String message = th.getMessage();
        this.f48498zyhKq = false;
        if (message == null) {
            return 2;
        }
        if (!(th instanceof IllegalStateException) && !message.contains("garbage collected") && !th.getClass().getSimpleName().equals("ServiceUnavailableException")) {
            return (!(th instanceof SecurityException) || message.endsWith("READ_DEVICE_CONFIG")) ? 2 : 3;
        }
        if (!message.contains("Background")) {
            return 1;
        }
        this.f48498zyhKq = true;
        return 1;
    }

    @Override // com.google.android.gms.measurement.internal.zzg
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public final boolean mo44867qkFVOXoB() {
        return false;
    }

    /* JADX INFO: renamed from: ⰎHᯙìᐉg㼑w㲅áᾞGᬰPᇵDΩjᒾÇ㹵tⲗâᡚÛ㣷f, reason: contains not printable characters */
    public final boolean m45249HgwGPDjtf() {
        return this.f48498zyhKq;
    }

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public final String m45250sNJMlCixm() {
        zzlt zzltVarM45293lCixm = this.f48345zyhKqkFVOX.m45145Cixm().m45293lCixm();
        if (zzltVarM45293lCixm != null) {
            return zzltVarM45293lCixm.f48534zyhKqkFVOX;
        }
        return null;
    }

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public final void m45251Cixm(zzjo zzjoVar) {
        zzjo zzjoVar2;
        mo44836puWeUzyhK();
        m44865fZsNJMl();
        if (zzjoVar != null && zzjoVar != (zzjoVar2 = this.f48485RSAaYb)) {
            Preconditions.m28492OXoBRSAaYbL(zzjoVar2 == null, "EventInterceptor already set.");
        }
        this.f48485RSAaYb = zzjoVar;
    }

    /* JADX INFO: renamed from: ⱘx㯎m㮟Ë㠊ë㠢ㅻ㟡Ꮎᮃ㡙㚷㟉ᦍㆢ, reason: contains not printable characters */
    public final void m45252xm(Runnable runnable) {
        m44865fZsNJMl();
        zzib zzibVar = this.f48345zyhKqkFVOX;
        if (zzibVar.mo45126EcrQTnpuWeUzy().m45102EcrQTnpuWeU()) {
            zzibVar.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44911zyhKqkFVOX("Cannot retrieve and upload batches from analytics worker thread");
            return;
        }
        if (zzibVar.mo45126EcrQTnpuWeUzy().m45116zyhKqkFVOX()) {
            zzibVar.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44911zyhKqkFVOX("Cannot retrieve and upload batches from analytics network thread");
            return;
        }
        zzibVar.mo45146ixm();
        if (zzae.m44659zyhKqkFVOX()) {
            zzibVar.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44911zyhKqkFVOX("Cannot retrieve and upload batches from main thread");
            return;
        }
        zzibVar.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44911zyhKqkFVOX("[sgtm] Started client-side batch upload work.");
        boolean z = false;
        int size = 0;
        int i = 0;
        while (!z) {
            zzibVar.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44911zyhKqkFVOX("[sgtm] Getting upload batches from service (FE)");
            final AtomicReference atomicReference = new AtomicReference();
            zzibVar.mo45126EcrQTnpuWeUzy().m45105lCixm(atomicReference, 10000L, "[sgtm] Getting upload batches", new Runnable() { // from class: com.google.android.gms.measurement.internal.zzlh
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f48483hKqkFVOX.f48345zyhKqkFVOX.m45137XoBRSAaYbLdHgw().m45316EcrQTnpuW(atomicReference, zzon.m45417x30d4d93a(zzlr.SGTM_CLIENT));
                }
            });
            zzop zzopVar = (zzop) atomicReference.get();
            if (zzopVar == null) {
                break;
            }
            List list = zzopVar.f48745hKqkFVOX;
            if (!list.isEmpty()) {
                zzibVar.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44908EcrQTnpuWeUzy("[sgtm] Retrieved upload batches. count", Integer.valueOf(list.size()));
                size += list.size();
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = false;
                        break;
                    }
                    zzlq zzlqVarM45261MlCixm = m45261MlCixm((zzol) it.next());
                    if (zzlqVarM45261MlCixm == zzlq.SUCCESS) {
                        i++;
                    } else if (zzlqVarM45261MlCixm == zzlq.BACKOFF) {
                        z = true;
                        break;
                    }
                }
            } else {
                break;
            }
        }
        zzibVar.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44910ixm("[sgtm] Completed client-side batch upload work. total, success", Integer.valueOf(size), Integer.valueOf(i));
        runnable.run();
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final void m45253ixm(String str, String str2, Bundle bundle) {
        mo44836puWeUzyhK();
        m45238lCixm(str, str2, this.f48345zyhKqkFVOX.mo45155jtfZsNJMlC().mo28736zyhKqkFVOX(), bundle);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0044  */
    /* JADX WARN: Code duplicated, block: B:20:0x0053  */
    /* JADX WARN: Code duplicated, block: B:23:0x0067 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x0069  */
    /* JADX WARN: Code duplicated, block: B:25:0x006c  */
    /* JADX WARN: Code duplicated, block: B:27:0x0070  */
    /* JADX WARN: Code duplicated, block: B:29:0x007c  */
    /* JADX WARN: Code duplicated, block: B:35:0x0092  */
    /* JADX WARN: Code duplicated, block: B:38:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:40:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:42:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:44:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x0026  */
    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final void m45254EcrQTnpuWeUz(String str, String str2, Object obj, boolean z, long j) {
        int i;
        int iM45602yhKqkFVOX;
        String str3;
        zzib zzibVar;
        int iM45656hKqkFVOX;
        Object objM45635EcrQTnpuWeUz;
        if (!z) {
            zzpo zzpoVarM45152LdHgwGPDjtfZsNJM = this.f48345zyhKqkFVOX.m45152LdHgwGPDjtfZsNJM();
            if (!zzpoVarM45152LdHgwGPDjtfZsNJM.m45639sNJMlC("user property", str2)) {
                i = 6;
            } else if (zzpoVarM45152LdHgwGPDjtfZsNJM.m45654oBRSAaYbLdHgwGPD("user property", zzjn.f48375zyhKqkFVOX, null, str2)) {
                zzpoVarM45152LdHgwGPDjtfZsNJM.f48345zyhKqkFVOX.m45141sNJMlCixm();
                if (zzpoVarM45152LdHgwGPDjtfZsNJM.m45603yhKqkFVOXoB("user property", 24, str2)) {
                    i = 0;
                } else {
                    i = 6;
                }
            } else {
                iM45602yhKqkFVOX = 15;
            }
            if (i != 0) {
                zzib zzibVar2 = this.f48345zyhKqkFVOX;
                zzpo zzpoVarM45152LdHgwGPDjtfZsNJM2 = zzibVar2.m45152LdHgwGPDjtfZsNJM();
                zzibVar2.m45141sNJMlCixm();
                this.f48345zyhKqkFVOX.m45152LdHgwGPDjtfZsNJM().m45617RSAaY(this.f48490sNJMlCixm, null, i, "_ev", zzpoVarM45152LdHgwGPDjtfZsNJM2.m45649zyhKqkFVOX(str2, 24, true), str2 != null ? str2.length() : 0);
                return;
            }
            if (str == null) {
                str3 = "app";
            } else {
                str3 = str;
            }
            if (obj != null) {
                m45232VOXoBRSAa(str3, str2, j, null);
                return;
            }
            zzibVar = this.f48345zyhKqkFVOX;
            iM45656hKqkFVOX = zzibVar.m45152LdHgwGPDjtfZsNJM().m45656hKqkFVOX(str2, obj);
            if (iM45656hKqkFVOX != 0) {
                objM45635EcrQTnpuWeUz = zzibVar.m45152LdHgwGPDjtfZsNJM().m45635EcrQTnpuWeUz(str2, obj);
                if (objM45635EcrQTnpuWeUz != null) {
                    m45232VOXoBRSAa(str3, str2, j, objM45635EcrQTnpuWeUz);
                    return;
                }
                return;
            }
            zzpo zzpoVarM45152LdHgwGPDjtfZsNJM3 = zzibVar.m45152LdHgwGPDjtfZsNJM();
            zzibVar.m45141sNJMlCixm();
            this.f48345zyhKqkFVOX.m45152LdHgwGPDjtfZsNJM().m45617RSAaY(this.f48490sNJMlCixm, null, iM45656hKqkFVOX, "_ev", zzpoVarM45152LdHgwGPDjtfZsNJM3.m45649zyhKqkFVOX(str2, 24, true), (!(obj instanceof String) || (obj instanceof CharSequence)) ? obj.toString().length() : 0);
        }
        iM45602yhKqkFVOX = this.f48345zyhKqkFVOX.m45152LdHgwGPDjtfZsNJM().m45602yhKqkFVOX(str2);
        i = iM45602yhKqkFVOX;
        if (i != 0) {
            zzib zzibVar3 = this.f48345zyhKqkFVOX;
            zzpo zzpoVarM45152LdHgwGPDjtfZsNJM4 = zzibVar3.m45152LdHgwGPDjtfZsNJM();
            zzibVar3.m45141sNJMlCixm();
            if (str2 != null) {
            }
            this.f48345zyhKqkFVOX.m45152LdHgwGPDjtfZsNJM().m45617RSAaY(this.f48490sNJMlCixm, null, i, "_ev", zzpoVarM45152LdHgwGPDjtfZsNJM4.m45649zyhKqkFVOX(str2, 24, true), str2 != null ? str2.length() : 0);
            return;
        }
        if (str == null) {
            str3 = "app";
        } else {
            str3 = str;
        }
        if (obj != null) {
            m45232VOXoBRSAa(str3, str2, j, null);
            return;
        }
        zzibVar = this.f48345zyhKqkFVOX;
        iM45656hKqkFVOX = zzibVar.m45152LdHgwGPDjtfZsNJM().m45656hKqkFVOX(str2, obj);
        if (iM45656hKqkFVOX != 0) {
            objM45635EcrQTnpuWeUz = zzibVar.m45152LdHgwGPDjtfZsNJM().m45635EcrQTnpuWeUz(str2, obj);
            if (objM45635EcrQTnpuWeUz != null) {
                m45232VOXoBRSAa(str3, str2, j, objM45635EcrQTnpuWeUz);
                return;
            }
            return;
        }
        zzpo zzpoVarM45152LdHgwGPDjtfZsNJM5 = zzibVar.m45152LdHgwGPDjtfZsNJM();
        zzibVar.m45141sNJMlCixm();
        this.f48345zyhKqkFVOX.m45152LdHgwGPDjtfZsNJM().m45617RSAaY(this.f48490sNJMlCixm, null, iM45656hKqkFVOX, "_ev", zzpoVarM45152LdHgwGPDjtfZsNJM5.m45649zyhKqkFVOX(str2, 24, true), (!(obj instanceof String) || (obj instanceof CharSequence)) ? obj.toString().length() : 0);
    }

    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
    public final /* synthetic */ int m45255YbLdHgwG() {
        return this.f48486fZsNJMl;
    }

    /* JADX INFO: renamed from: ふÂᶂqᖪÍ㼆k㽩F㯲Vⴠç㷠OᡂÕ㞒ØᗯXᶳÞ㑒ö㭿Ò㜼ä㿻oᨴB〳íጢüợÎ, reason: contains not printable characters */
    public final void m45256qkFVOXoB(long j) {
        mo44836puWeUzyhK();
        if (this.f48484DjtfZs == null) {
            this.f48484DjtfZs = new zzjt(this, this.f48345zyhKqkFVOX);
        }
        this.f48484DjtfZs.m44789EcrQTnpuWeUzy(j);
    }

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public final void m45257YbLdHgw(Bundle bundle) {
        m45228OXoBRS(bundle, this.f48345zyhKqkFVOX.mo45155jtfZsNJMlC().mo28736zyhKqkFVOX());
    }

    /* JADX INFO: renamed from: 㓸Ú㔊zᢟû㢏y㲤ÅᵶÃ㴉Ä㾗ïᅠÝᕄhᣤô㥶KᣒÏ㷓Â, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final void m45233LdHgwGPDjtfZ() {
        zzli zzliVar;
        mo44836puWeUzyhK();
        zzib zzibVar = this.f48345zyhKqkFVOX;
        String strM45042zyhKqkFVOX = zzibVar.m45154AaYbLdHgwGPDjtfZ().f48167zyhKq.m45042zyhKqkFVOX();
        if (strM45042zyhKqkFVOX == null) {
            zzliVar = this;
        } else if ("unset".equals(strM45042zyhKqkFVOX)) {
            zzliVar = this;
            zzliVar.m45234RSAaY("app", "_npa", null, zzibVar.mo45155jtfZsNJMlC().mo28736zyhKqkFVOX());
        } else {
            m45234RSAaY("app", "_npa", Long.valueOf(true != "true".equals(strM45042zyhKqkFVOX) ? 0L : 1L), zzibVar.mo45155jtfZsNJMlC().mo28736zyhKqkFVOX());
            zzliVar = this;
        }
        if (!zzliVar.f48345zyhKqkFVOX.m45157qkFVOXoBRSAaY() || !zzliVar.f48491DjtfZsNJMl) {
            zzibVar.mo45150zyhKqkFVOX().m44927xm().m44911zyhKqkFVOX("Updating Scion state (FE)");
            zzliVar.f48345zyhKqkFVOX.m45137XoBRSAaYbLdHgw().m45325LdHgwGPDjtfZ();
        } else {
            zzibVar.mo45150zyhKqkFVOX().m44927xm().m44911zyhKqkFVOX("Recording app launch after enabling measurement for the first time (FE)");
            m45231EcrQTnpuWeU();
            zzliVar.f48345zyhKqkFVOX.m45147EcrQTnpuWeUz().f48719oBRSAaY.m45384zyhKqkFVOX();
            zzibVar.mo45126EcrQTnpuWeUzy().m45109ixm(new zzjy(this));
        }
    }

    /* JADX INFO: renamed from: 㘎s㜥N㙇JↈÀᴅð㕞MᘈéᙪúⰠlⰻþⴾùᲘòᓡÿ㦻C, reason: contains not printable characters */
    public final void m45259sNJMlC() {
        zzql.m43856zyhKqkFVOX();
        zzib zzibVar = this.f48345zyhKqkFVOX;
        if (zzibVar.m45141sNJMlCixm().m44673EcrQTnpuWeU(null, zzfx.f47969npuWeUzy)) {
            if (zzibVar.mo45126EcrQTnpuWeUzy().m45102EcrQTnpuWeU()) {
                zzibVar.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44911zyhKqkFVOX("Cannot get trigger URIs from analytics worker thread");
                return;
            }
            zzibVar.mo45146ixm();
            if (zzae.m44659zyhKqkFVOX()) {
                zzibVar.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44911zyhKqkFVOX("Cannot get trigger URIs from main thread");
                return;
            }
            m44865fZsNJMl();
            zzibVar.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44911zyhKqkFVOX("Getting trigger URIs (FE)");
            final AtomicReference atomicReference = new AtomicReference();
            zzibVar.mo45126EcrQTnpuWeUzy().m45105lCixm(atomicReference, 10000L, "get trigger URIs", new Runnable() { // from class: com.google.android.gms.measurement.internal.zzkz
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    zzli zzliVar = this.f48469hKqkFVOX;
                    zzliVar.f48345zyhKqkFVOX.m45137XoBRSAaYbLdHgw().m45353JMlC(atomicReference, zzliVar.f48345zyhKqkFVOX.m45154AaYbLdHgwGPDjtfZ().f48160RSAaYbLdHgwGP.m45034zyhKqkFVOX());
                }
            });
            final List list = (List) atomicReference.get();
            if (list == null) {
                zzibVar.mo45150zyhKqkFVOX().m44929zyhKqkFVOX().m44911zyhKqkFVOX("Timed out waiting for get trigger URIs");
            } else {
                zzibVar.mo45126EcrQTnpuWeUzy().m45109ixm(new Runnable() { // from class: com.google.android.gms.measurement.internal.zzla
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        zzli zzliVar = this.f48473hKqkFVOX;
                        zzliVar.mo44836puWeUzyhK();
                        if (Build.VERSION.SDK_INT < 30) {
                            return;
                        }
                        List<zzog> list2 = list;
                        SparseArray sparseArrayM45054OXoBRSAaYbL = zzliVar.f48345zyhKqkFVOX.m45154AaYbLdHgwGPDjtfZ().m45054OXoBRSAaYbL();
                        for (zzog zzogVar : list2) {
                            int i = zzogVar.f48729VOXoBRSAa;
                            if (!sparseArrayM45054OXoBRSAaYbL.contains(i) || ((Long) sparseArrayM45054OXoBRSAaYbL.get(i)).longValue() < zzogVar.f48730EcrQTnpuWeUz) {
                                zzliVar.m45273oBRSAaYbLdHgwGPD().add(zzogVar);
                            }
                        }
                        zzliVar.m45218yhKqkFVOXoB();
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final Map m45260LdHgwGPDjtfZsNJM(String str, String str2, boolean z) {
        zzib zzibVar = this.f48345zyhKqkFVOX;
        if (zzibVar.mo45126EcrQTnpuWeUzy().m45102EcrQTnpuWeU()) {
            zzibVar.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44911zyhKqkFVOX("Cannot get user properties from analytics worker thread");
            return Collections.EMPTY_MAP;
        }
        zzibVar.mo45146ixm();
        if (zzae.m44659zyhKqkFVOX()) {
            zzibVar.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44911zyhKqkFVOX("Cannot get user properties from main thread");
            return Collections.EMPTY_MAP;
        }
        AtomicReference atomicReference = new AtomicReference();
        this.f48345zyhKqkFVOX.mo45126EcrQTnpuWeUzy().m45105lCixm(atomicReference, 5000L, "get user properties", new zzkk(this, atomicReference, null, str, str2, z));
        List<zzpk> list = (List) atomicReference.get();
        if (list == null) {
            zzibVar.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Timed out waiting for handle get user properties, includeInternal", Boolean.valueOf(z));
            return Collections.EMPTY_MAP;
        }
        ArrayMap arrayMap = new ArrayMap(list.size());
        for (zzpk zzpkVar : list) {
            Object objM45587zyhKqkFVOX = zzpkVar.m45587zyhKqkFVOX();
            if (objM45587zyhKqkFVOX != null) {
                arrayMap.put(zzpkVar.f48839EcrQTnpuWeUz, objM45587zyhKqkFVOX);
            }
        }
        return arrayMap;
    }

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public final /* synthetic */ void m45262ixm(Boolean bool, boolean z) {
        m45240SAaYbLdH(bool, true);
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public final void m45263AaYbLdHgwGPDjtfZ(String str, String str2, long j, Bundle bundle, boolean z, boolean z2, boolean z3, String str3) {
        String[] strArr = zzpo.f48849lCixm;
        Bundle bundle2 = new Bundle(bundle);
        for (String str4 : bundle2.keySet()) {
            Object obj = bundle2.get(str4);
            if (obj instanceof Bundle) {
                bundle2.putBundle(str4, new Bundle((Bundle) obj));
            } else {
                int i = 0;
                if (obj instanceof Parcelable[]) {
                    Parcelable[] parcelableArr = (Parcelable[]) obj;
                    while (i < parcelableArr.length) {
                        Parcelable parcelable = parcelableArr[i];
                        if (parcelable instanceof Bundle) {
                            parcelableArr[i] = new Bundle((Bundle) parcelable);
                        }
                        i++;
                    }
                } else if (obj instanceof List) {
                    List list = (List) obj;
                    while (i < list.size()) {
                        Object obj2 = list.get(i);
                        if (obj2 instanceof Bundle) {
                            list.set(i, new Bundle((Bundle) obj2));
                        }
                        i++;
                    }
                }
            }
        }
        this.f48345zyhKqkFVOX.mo45126EcrQTnpuWeUzy().m45109ixm(new zzkb(this, str, str2, j, bundle2, z, z2, z3, str3));
    }

    /* JADX WARN: Code duplicated, block: B:128:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:131:0x03de  */
    /* JADX WARN: Code duplicated, block: B:133:0x03e6  */
    /* JADX WARN: Code duplicated, block: B:135:0x03f1  */
    /* JADX WARN: Code duplicated, block: B:136:0x03f9  */
    /* JADX WARN: Code duplicated, block: B:138:0x03fd  */
    /* JADX WARN: Code duplicated, block: B:139:0x040a  */
    /* JADX WARN: Code duplicated, block: B:141:0x040e  */
    /* JADX WARN: Code duplicated, block: B:142:0x041e  */
    /* JADX WARN: Code duplicated, block: B:144:0x0421  */
    /* JADX WARN: Code duplicated, block: B:149:0x042f  */
    /* JADX WARN: Code duplicated, block: B:151:0x0439  */
    /* JADX WARN: Code duplicated, block: B:152:0x043c  */
    /* JADX WARN: Code duplicated, block: B:155:0x0443  */
    /* JADX WARN: Code duplicated, block: B:156:0x044d  */
    /* JADX WARN: Code duplicated, block: B:159:0x0469  */
    /* JADX WARN: Code duplicated, block: B:162:0x0475 A[LOOP:2: B:160:0x046f->B:162:0x0475, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:178:0x0424 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:179:0x0424 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:181:0x048a A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public final void m45264xm(String str, String str2, long j, Bundle bundle, boolean z, boolean z2, boolean z3, String str3) {
        boolean z4;
        int i;
        long j2;
        long j3;
        long j4;
        String str4;
        ArrayList arrayList;
        int size;
        int i2;
        int i3;
        Bundle bundleM45631sNJMlCixm;
        String str5;
        Bundle bundle2;
        Iterator it;
        String str6;
        Object obj;
        Bundle[] bundleArr;
        String str7 = str;
        Preconditions.m28491qkFVOXoBRSAaY(str7);
        Preconditions.m28484qkFVOXoB(bundle);
        mo44836puWeUzyhK();
        m44865fZsNJMl();
        zzib zzibVar = this.f48345zyhKqkFVOX;
        if (!zzibVar.m45157qkFVOXoBRSAaY()) {
            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44927xm().m44911zyhKqkFVOX("Event not sent since app measurement is disabled");
            return;
        }
        List listM44877sNJMlCixm = this.f48345zyhKqkFVOX.m45142OXoBRSAa().m44877sNJMlCixm();
        if (listM44877sNJMlCixm != null && !listM44877sNJMlCixm.contains(str2)) {
            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44927xm().m44910ixm("Dropping non-safelisted event. event name, origin", str2, str7);
            return;
        }
        if (!this.f48499jtfZsNJMlC) {
            this.f48499jtfZsNJMlC = true;
            try {
                try {
                    (!zzibVar.m45140ZsNJMlCixm() ? Class.forName("com.google.android.gms.tagmanager.TagManagerService", true, this.f48345zyhKqkFVOX.mo45158oBRSAaY().getClassLoader()) : Class.forName("com.google.android.gms.tagmanager.TagManagerService")).getDeclaredMethod("initialize", Context.class).invoke(null, this.f48345zyhKqkFVOX.mo45158oBRSAaY());
                } catch (Exception e) {
                    this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44928OXoBRSAaYbL().m44908EcrQTnpuWeUzy("Failed to invoke Tag Manager's initialize() method", e);
                }
            } catch (ClassNotFoundException unused) {
                this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44920lCixm().m44911zyhKqkFVOX("Tag Manager is not found and thus will not be used");
            }
        }
        zzib zzibVar2 = this.f48345zyhKqkFVOX;
        if (!zzibVar2.m45141sNJMlCixm().m44673EcrQTnpuWeU(null, zzfx.f47960hKqkFVOXoB) && "_cmp".equals(str2) && bundle.containsKey("gclid")) {
            zzibVar2.mo45146ixm();
            m45234RSAaY("auto", "_lgclid", bundle.getString("gclid"), zzibVar2.mo45155jtfZsNJMlC().mo28736zyhKqkFVOX());
        }
        zzli zzliVar = this;
        zzibVar2.mo45146ixm();
        if (z && zzpo.m45595x6428a58a(str2)) {
            zzibVar2.m45152LdHgwGPDjtfZsNJM().m45624sNJMlCixm(bundle, zzibVar2.m45154AaYbLdHgwGPDjtfZ().f48164EcrQTnpuWeUz.m45034zyhKqkFVOX());
        }
        if (!z3) {
            zzibVar2.mo45146ixm();
            if (!"_iap".equals(str2)) {
                zzib zzibVar3 = zzliVar.f48345zyhKqkFVOX;
                zzpo zzpoVarM45152LdHgwGPDjtfZsNJM = zzibVar3.m45152LdHgwGPDjtfZsNJM();
                int i4 = 2;
                if (zzpoVarM45152LdHgwGPDjtfZsNJM.m45639sNJMlC("event", str2)) {
                    if (zzpoVarM45152LdHgwGPDjtfZsNJM.m45654oBRSAaYbLdHgwGPD("event", zzjl.f48369zyhKqkFVOX, zzjl.f48366EcrQTnpuWeUzy, str2)) {
                        zzpoVarM45152LdHgwGPDjtfZsNJM.f48345zyhKqkFVOX.m45141sNJMlCixm();
                        if (zzpoVarM45152LdHgwGPDjtfZsNJM.m45603yhKqkFVOXoB("event", 40, str2)) {
                            i4 = 0;
                        }
                    } else {
                        i4 = 13;
                    }
                }
                if (i4 != 0) {
                    zzibVar2.mo45150zyhKqkFVOX().m44929zyhKqkFVOX().m44908EcrQTnpuWeUzy("Invalid public event name. Event will not be logged (FE)", zzibVar2.m45160jtfZsNJMlC().m44902zyhKqkFVOX(str2));
                    zzpo zzpoVarM45152LdHgwGPDjtfZsNJM2 = zzibVar3.m45152LdHgwGPDjtfZsNJM();
                    zzibVar3.m45141sNJMlCixm();
                    zzibVar3.m45152LdHgwGPDjtfZsNJM().m45617RSAaY(zzliVar.f48490sNJMlCixm, null, i4, "_ev", zzpoVarM45152LdHgwGPDjtfZsNJM2.m45649zyhKqkFVOX(str2, 40, true), str2 != null ? str2.length() : 0);
                    return;
                }
            }
        }
        zzibVar2.mo45146ixm();
        zzib zzibVar4 = zzliVar.f48345zyhKqkFVOX;
        zzlt zzltVarM45304zyhKqkFVOX = zzibVar4.m45145Cixm().m45304zyhKqkFVOX(false);
        if (zzltVarM45304zyhKqkFVOX != null && !bundle.containsKey("_sc")) {
            zzltVarM45304zyhKqkFVOX.f48532RSAaYb = true;
        }
        zzpo.m45591EcrQTnpuW(zzltVarM45304zyhKqkFVOX, bundle, z && !z3);
        boolean zEquals = "am".equals(str7);
        boolean zM45593OXoBRS = zzpo.m45593OXoBRS(str2);
        if (!z || zzliVar.f48485RSAaYb == null || zM45593OXoBRS) {
            z4 = zEquals;
        } else {
            if (!zEquals) {
                zzibVar2.mo45150zyhKqkFVOX().m44927xm().m44910ixm("Passing event to registered event handler (FE)", zzibVar2.m45160jtfZsNJMlC().m44902zyhKqkFVOX(str2), zzibVar2.m45160jtfZsNJMlC().m44904oBRSAaY(bundle));
                Preconditions.m28484qkFVOXoB(zzliVar.f48485RSAaYb);
                zzliVar.f48485RSAaYb.mo45207zyhKqkFVOX(str7, str2, bundle, j);
                return;
            }
            z4 = true;
        }
        zzib zzibVar5 = zzliVar.f48345zyhKqkFVOX;
        if (zzibVar5.m45144qkFVOXoB()) {
            int iM45647Cixm = zzibVar2.m45152LdHgwGPDjtfZsNJM().m45647Cixm(str2);
            if (iM45647Cixm != 0) {
                zzibVar2.mo45150zyhKqkFVOX().m44929zyhKqkFVOX().m44908EcrQTnpuWeUzy("Invalid event name. Event will not be logged (FE)", zzibVar2.m45160jtfZsNJMlC().m44902zyhKqkFVOX(str2));
                zzpo zzpoVarM45152LdHgwGPDjtfZsNJM3 = zzibVar2.m45152LdHgwGPDjtfZsNJM();
                zzibVar2.m45141sNJMlCixm();
                zzibVar5.m45152LdHgwGPDjtfZsNJM().m45617RSAaY(zzliVar.f48490sNJMlCixm, str3, iM45647Cixm, "_ev", zzpoVarM45152LdHgwGPDjtfZsNJM3.m45649zyhKqkFVOX(str2, 40, true), str2 != null ? str2.length() : 0);
                return;
            }
            Bundle bundleM45634ixm = zzibVar2.m45152LdHgwGPDjtfZsNJM().m45634ixm(str3, str2, bundle, CollectionUtils.m28737EcrQTnpuWeUzy("_o", "_sn", "_sc", "_si"), z3);
            Preconditions.m28484qkFVOXoB(bundleM45634ixm);
            zzibVar2.mo45146ixm();
            if (zzibVar4.m45145Cixm().m45304zyhKqkFVOX(false) == null || !"_ae".equals(str2)) {
                i = 0;
                j2 = 0;
            } else {
                zznz zznzVar = zzibVar4.m45147EcrQTnpuWeUz().f48717jtfZsNJMlC;
                j2 = 0;
                long jMo28735EcrQTnpuWeUzy = zznzVar.f48709RSAaYb.f48345zyhKqkFVOX.mo45155jtfZsNJMlC().mo28735EcrQTnpuWeUzy();
                i = 0;
                long j5 = jMo28735EcrQTnpuWeUzy - zznzVar.f48708EcrQTnpuWeUzy;
                zznzVar.f48708EcrQTnpuWeUzy = jMo28735EcrQTnpuWeUzy;
                if (j5 > 0) {
                    zzibVar2.m45152LdHgwGPDjtfZsNJM().m45636YbLdHgwG(bundleM45634ixm, j5);
                }
            }
            if (!"auto".equals(str7) && "_ssr".equals(str2)) {
                zzpo zzpoVarM45152LdHgwGPDjtfZsNJM4 = zzibVar2.m45152LdHgwGPDjtfZsNJM();
                String string = bundleM45634ixm.getString("_ffr");
                if (Strings.m28780zyhKqkFVOX(string)) {
                    string = null;
                } else if (string != null) {
                    string = string.trim();
                }
                zzib zzibVar6 = zzpoVarM45152LdHgwGPDjtfZsNJM4.f48345zyhKqkFVOX;
                if (Objects.equals(string, zzibVar6.m45154AaYbLdHgwGPDjtfZ().f48158sNJMlCixm.m45042zyhKqkFVOX())) {
                    zzibVar6.mo45150zyhKqkFVOX().m44927xm().m44911zyhKqkFVOX("Not logging duplicate session_start_with_rollout event");
                    return;
                }
                zzibVar6.m45154AaYbLdHgwGPDjtfZ().f48158sNJMlCixm.m45041EcrQTnpuWeUzy(string);
            } else if ("_ae".equals(str2)) {
                String strM45042zyhKqkFVOX = zzibVar2.m45152LdHgwGPDjtfZsNJM().f48345zyhKqkFVOX.m45154AaYbLdHgwGPDjtfZ().f48158sNJMlCixm.m45042zyhKqkFVOX();
                if (!TextUtils.isEmpty(strM45042zyhKqkFVOX)) {
                    bundleM45634ixm.putString("_ffr", strM45042zyhKqkFVOX);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(bundleM45634ixm);
            boolean zM45385EcrQTnpuWeU = zzibVar2.m45141sNJMlCixm().m44673EcrQTnpuWeU(null, zzfx.f47978) ? zzibVar4.m45147EcrQTnpuWeUz().m45385EcrQTnpuWeU() : zzibVar2.m45154AaYbLdHgwGPDjtfZ().f48162ixm.m45032zyhKqkFVOX();
            if (zzibVar2.m45154AaYbLdHgwGPDjtfZ().f48173zyhKqkFVOX.m45036zyhKqkFVOX() > j2) {
                j4 = j;
                if (zzibVar2.m45154AaYbLdHgwGPDjtfZ().m45045VOXoBRSAa(j4) && zM45385EcrQTnpuWeU) {
                    zzibVar2.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44911zyhKqkFVOX("Current session is expired, remove the session number, ID, and engagement time");
                    long j6 = j2;
                    arrayList2 = arrayList2;
                    j3 = j6;
                    str4 = "_ae";
                    m45234RSAaY("auto", "_sid", null, zzibVar2.mo45155jtfZsNJMlC().mo28736zyhKqkFVOX());
                    m45234RSAaY("auto", "_sno", null, zzibVar2.mo45155jtfZsNJMlC().mo28736zyhKqkFVOX());
                    m45234RSAaY("auto", "_se", null, zzibVar2.mo45155jtfZsNJMlC().mo28736zyhKqkFVOX());
                    zzliVar = this;
                    zzibVar2.m45154AaYbLdHgwGPDjtfZ().f48172OXoBRSAaYbL.m45035EcrQTnpuWeUzy(j3);
                } else {
                    j3 = j2;
                }
                if (bundleM45634ixm.getLong("extend_session", j3) == 1) {
                    zzibVar2.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44911zyhKqkFVOX("EXTEND_SESSION param attached: initiate a new session or extend the current active session");
                    zzibVar5.m45147EcrQTnpuWeUz().f48719oBRSAaY.m45382EcrQTnpuWeUzy(j4, true);
                }
                arrayList = new ArrayList(bundleM45634ixm.keySet());
                Collections.sort(arrayList);
                size = arrayList.size();
                for (i2 = i; i2 < size; i2++) {
                    str6 = (String) arrayList.get(i2);
                    if (str6 != null) {
                        zzibVar2.m45152LdHgwGPDjtfZsNJM();
                        obj = bundleM45634ixm.get(str6);
                        if (obj instanceof Bundle) {
                            bundleArr = new Bundle[1];
                            bundleArr[i] = (Bundle) obj;
                        } else if (obj instanceof Parcelable[]) {
                            Parcelable[] parcelableArr = (Parcelable[]) obj;
                            bundleArr = (Bundle[]) Arrays.copyOf(parcelableArr, parcelableArr.length, Bundle[].class);
                        } else if (obj instanceof ArrayList) {
                            ArrayList arrayList3 = (ArrayList) obj;
                            bundleArr = (Bundle[]) arrayList3.toArray(new Bundle[arrayList3.size()]);
                        } else {
                            bundleArr = null;
                        }
                        if (bundleArr != null) {
                            bundleM45634ixm.putParcelableArray(str6, bundleArr);
                        }
                    }
                }
                i3 = i;
                while (i3 < arrayList2.size()) {
                    ArrayList arrayList4 = arrayList2;
                    bundleM45631sNJMlCixm = (Bundle) arrayList4.get(i3);
                    if (i3 != 0) {
                        str5 = "_ep";
                    } else {
                        str5 = str2;
                    }
                    bundleM45631sNJMlCixm.putString("_o", str7);
                    if (z2) {
                        bundleM45631sNJMlCixm = zzibVar2.m45152LdHgwGPDjtfZsNJM().m45631sNJMlCixm(bundleM45631sNJMlCixm, null);
                    }
                    String str8 = str7;
                    bundle2 = bundleM45631sNJMlCixm;
                    zzibVar4.m45137XoBRSAaYbLdHgw().m45339Cixm(new zzbg(str5, new zzbe(bundleM45631sNJMlCixm), str8, j4), str3);
                    if (!z4) {
                        it = zzliVar.f48504oBRSAaY.iterator();
                        while (it.hasNext()) {
                            ((zzjp) it.next()).mo45208zyhKqkFVOX(str, str2, new Bundle(bundle2), j);
                        }
                    }
                    i3++;
                    str7 = str;
                    j4 = j;
                    arrayList2 = arrayList4;
                }
                zzibVar2.mo45146ixm();
                if (zzibVar4.m45145Cixm().m45304zyhKqkFVOX(i) == null && str4.equals(str2)) {
                    zzibVar4.m45147EcrQTnpuWeUz().f48717jtfZsNJMlC.m45379RSAaYb(true, true, zzibVar2.mo45155jtfZsNJMlC().mo28735EcrQTnpuWeUzy());
                    return;
                }
            }
            j3 = j2;
            j4 = j;
            str4 = "_ae";
            if (bundleM45634ixm.getLong("extend_session", j3) == 1) {
                zzibVar2.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44911zyhKqkFVOX("EXTEND_SESSION param attached: initiate a new session or extend the current active session");
                zzibVar5.m45147EcrQTnpuWeUz().f48719oBRSAaY.m45382EcrQTnpuWeUzy(j4, true);
            }
            arrayList = new ArrayList(bundleM45634ixm.keySet());
            Collections.sort(arrayList);
            size = arrayList.size();
            while (i2 < size) {
                str6 = (String) arrayList.get(i2);
                if (str6 != null) {
                    zzibVar2.m45152LdHgwGPDjtfZsNJM();
                    obj = bundleM45634ixm.get(str6);
                    if (obj instanceof Bundle) {
                        bundleArr = new Bundle[1];
                        bundleArr[i] = (Bundle) obj;
                    } else if (obj instanceof Parcelable[]) {
                        Parcelable[] parcelableArr2 = (Parcelable[]) obj;
                        bundleArr = (Bundle[]) Arrays.copyOf(parcelableArr2, parcelableArr2.length, Bundle[].class);
                    } else if (obj instanceof ArrayList) {
                        ArrayList arrayList5 = (ArrayList) obj;
                        bundleArr = (Bundle[]) arrayList5.toArray(new Bundle[arrayList5.size()]);
                    } else {
                        bundleArr = null;
                    }
                    if (bundleArr != null) {
                        bundleM45634ixm.putParcelableArray(str6, bundleArr);
                    }
                }
            }
            i3 = i;
            while (i3 < arrayList2.size()) {
                ArrayList arrayList6 = arrayList2;
                bundleM45631sNJMlCixm = (Bundle) arrayList6.get(i3);
                if (i3 != 0) {
                    str5 = "_ep";
                } else {
                    str5 = str2;
                }
                bundleM45631sNJMlCixm.putString("_o", str7);
                if (z2) {
                    bundleM45631sNJMlCixm = zzibVar2.m45152LdHgwGPDjtfZsNJM().m45631sNJMlCixm(bundleM45631sNJMlCixm, null);
                }
                String str9 = str7;
                bundle2 = bundleM45631sNJMlCixm;
                zzibVar4.m45137XoBRSAaYbLdHgw().m45339Cixm(new zzbg(str5, new zzbe(bundleM45631sNJMlCixm), str9, j4), str3);
                if (!z4) {
                    it = zzliVar.f48504oBRSAaY.iterator();
                    while (it.hasNext()) {
                        ((zzjp) it.next()).mo45208zyhKqkFVOX(str, str2, new Bundle(bundle2), j);
                    }
                }
                i3++;
                str7 = str;
                j4 = j;
                arrayList2 = arrayList6;
            }
            zzibVar2.mo45146ixm();
            if (zzibVar4.m45145Cixm().m45304zyhKqkFVOX(i) == null) {
            }
        }
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final void m45265OXoBRSAaYbL() {
        zzoc zzocVar;
        zzoc zzocVar2;
        com.google.android.gms.internal.measurement.zzkp zzkpVar;
        mo44836puWeUzyhK();
        zzib zzibVar = this.f48345zyhKqkFVOX;
        zzibVar.mo45150zyhKqkFVOX().m44927xm().m44911zyhKqkFVOX("Handle tcf update.");
        SharedPreferences sharedPreferencesM45055zyhKqkFVOX = zzibVar.m45154AaYbLdHgwGPDjtfZ().m45055zyhKqkFVOX();
        HashMap map = new HashMap();
        zzfw zzfwVar = zzfx.f47989DjtfZsNJ;
        if (((Boolean) zzfwVar.m44837EcrQTnpuWeUzy(null)).booleanValue()) {
            TnpuWeUzyhK tnpuWeUzyhK = zzoe.f48726zyhKqkFVOX;
            com.google.android.gms.internal.measurement.zzko zzkoVar = com.google.android.gms.internal.measurement.zzko.IAB_TCF_PURPOSE_STORE_AND_ACCESS_INFORMATION_ON_A_DEVICE;
            zzod zzodVar = zzod.CONSENT;
            Map.Entry entryM18904zyhKqkFVOX = TG.m18904zyhKqkFVOX(zzkoVar, zzodVar);
            int i = 2;
            com.google.android.gms.internal.measurement.zzko zzkoVar2 = com.google.android.gms.internal.measurement.zzko.IAB_TCF_PURPOSE_SELECT_BASIC_ADS;
            int i2 = 1;
            zzod zzodVar2 = zzod.FLEXIBLE_LEGITIMATE_INTEREST;
            AbstractC1985TnpuWeUzyhK abstractC1985TnpuWeUzyhKM24372zyhKq = AbstractC1985TnpuWeUzyhK.m24372zyhKq(entryM18904zyhKqkFVOX, TG.m18904zyhKqkFVOX(zzkoVar2, zzodVar2), TG.m18904zyhKqkFVOX(com.google.android.gms.internal.measurement.zzko.IAB_TCF_PURPOSE_CREATE_A_PERSONALISED_ADS_PROFILE, zzodVar), TG.m18904zyhKqkFVOX(com.google.android.gms.internal.measurement.zzko.IAB_TCF_PURPOSE_SELECT_PERSONALISED_ADS, zzodVar), TG.m18904zyhKqkFVOX(com.google.android.gms.internal.measurement.zzko.IAB_TCF_PURPOSE_MEASURE_AD_PERFORMANCE, zzodVar2), TG.m18904zyhKqkFVOX(com.google.android.gms.internal.measurement.zzko.IAB_TCF_PURPOSE_APPLY_MARKET_RESEARCH_TO_GENERATE_AUDIENCE_INSIGHTS, zzodVar2), TG.m18904zyhKqkFVOX(com.google.android.gms.internal.measurement.zzko.IAB_TCF_PURPOSE_DEVELOP_AND_IMPROVE_PRODUCTS, zzodVar2));
            AbstractC1801Cixm abstractC1801CixmM23597AaYbLdHgwGPDjtfZ = AbstractC1801Cixm.m23597AaYbLdHgwGPDjtfZ("CH");
            char[] cArr = new char[5];
            boolean zContains = sharedPreferencesM45055zyhKqkFVOX.contains("IABTCF_TCString");
            int iM45399EcrQTnpuWeUzy = zzoe.m45399EcrQTnpuWeUzy(sharedPreferencesM45055zyhKqkFVOX, "IABTCF_CmpSdkID");
            int iM45399EcrQTnpuWeUzy2 = zzoe.m45399EcrQTnpuWeUzy(sharedPreferencesM45055zyhKqkFVOX, "IABTCF_PolicyVersion");
            int iM45399EcrQTnpuWeUzy3 = zzoe.m45399EcrQTnpuWeUzy(sharedPreferencesM45055zyhKqkFVOX, "IABTCF_gdprApplies");
            int iM45399EcrQTnpuWeUzy4 = zzoe.m45399EcrQTnpuWeUzy(sharedPreferencesM45055zyhKqkFVOX, "IABTCF_PurposeOneTreatment");
            int iM45399EcrQTnpuWeUzy5 = zzoe.m45399EcrQTnpuWeUzy(sharedPreferencesM45055zyhKqkFVOX, "IABTCF_EnableAdvertiserConsentMode");
            String strM45404zyhKqkFVOX = zzoe.m45404zyhKqkFVOX(sharedPreferencesM45055zyhKqkFVOX, "IABTCF_PublisherCC");
            AbstractC1985TnpuWeUzyhK.zyhKqkFVOX zyhkqkfvoxM24370zyhKqkFVOX = AbstractC1985TnpuWeUzyhK.m24370zyhKqkFVOX();
            Oo ooMo20168xm = abstractC1985TnpuWeUzyhKM24372zyhKq.keySet().iterator();
            while (ooMo20168xm.hasNext()) {
                com.google.android.gms.internal.measurement.zzko zzkoVar3 = (com.google.android.gms.internal.measurement.zzko) ooMo20168xm.next();
                int iMo43115zyhKqkFVOX = zzkoVar3.mo43115zyhKqkFVOX();
                StringBuilder sb = new StringBuilder(String.valueOf(iMo43115zyhKqkFVOX).length() + 28);
                sb.append("IABTCF_PublisherRestrictions");
                sb.append(iMo43115zyhKqkFVOX);
                String strM45404zyhKqkFVOX2 = zzoe.m45404zyhKqkFVOX(sharedPreferencesM45055zyhKqkFVOX, sb.toString());
                if (TextUtils.isEmpty(strM45404zyhKqkFVOX2) || strM45404zyhKqkFVOX2.length() < 755) {
                    zzkpVar = com.google.android.gms.internal.measurement.zzkp.PURPOSE_RESTRICTION_UNDEFINED;
                } else {
                    int iDigit = Character.digit(strM45404zyhKqkFVOX2.charAt(754), 10);
                    if (iDigit < 0 || iDigit > com.google.android.gms.internal.measurement.zzkp.values().length || iDigit == 0) {
                        zzkpVar = com.google.android.gms.internal.measurement.zzkp.PURPOSE_RESTRICTION_NOT_ALLOWED;
                    } else if (iDigit != i2) {
                        zzkpVar = iDigit != i ? com.google.android.gms.internal.measurement.zzkp.PURPOSE_RESTRICTION_UNDEFINED : com.google.android.gms.internal.measurement.zzkp.PURPOSE_RESTRICTION_REQUIRE_LEGITIMATE_INTEREST;
                    } else {
                        zzkpVar = com.google.android.gms.internal.measurement.zzkp.PURPOSE_RESTRICTION_REQUIRE_CONSENT;
                    }
                }
                zyhkqkfvoxM24370zyhKqkFVOX.m24383jtfZsNJMlC(zzkoVar3, zzkpVar);
                i = 2;
                i2 = 1;
            }
            AbstractC1985TnpuWeUzyhK abstractC1985TnpuWeUzyhKM24380ixm = zyhkqkfvoxM24370zyhKqkFVOX.m24380ixm();
            String strM45404zyhKqkFVOX3 = zzoe.m45404zyhKqkFVOX(sharedPreferencesM45055zyhKqkFVOX, "IABTCF_PurposeConsents");
            String strM45404zyhKqkFVOX4 = zzoe.m45404zyhKqkFVOX(sharedPreferencesM45055zyhKqkFVOX, "IABTCF_VendorConsents");
            boolean z = !TextUtils.isEmpty(strM45404zyhKqkFVOX4) && strM45404zyhKqkFVOX4.length() >= 755 && strM45404zyhKqkFVOX4.charAt(754) == '1';
            String strM45404zyhKqkFVOX5 = zzoe.m45404zyhKqkFVOX(sharedPreferencesM45055zyhKqkFVOX, "IABTCF_PurposeLegitimateInterests");
            String strM45404zyhKqkFVOX6 = zzoe.m45404zyhKqkFVOX(sharedPreferencesM45055zyhKqkFVOX, "IABTCF_VendorLegitimateInterests");
            boolean z2 = !TextUtils.isEmpty(strM45404zyhKqkFVOX6) && strM45404zyhKqkFVOX6.length() >= 755 && strM45404zyhKqkFVOX6.charAt(754) == '1';
            cArr[0] = '2';
            zzocVar = new zzoc(zzoe.m45400RSAaYb(abstractC1985TnpuWeUzyhKM24372zyhKq, abstractC1985TnpuWeUzyhKM24380ixm, abstractC1801CixmM23597AaYbLdHgwGPDjtfZ, cArr, iM45399EcrQTnpuWeUzy, iM45399EcrQTnpuWeUzy5, iM45399EcrQTnpuWeUzy3, iM45399EcrQTnpuWeUzy2, iM45399EcrQTnpuWeUzy4, strM45404zyhKqkFVOX, strM45404zyhKqkFVOX3, strM45404zyhKqkFVOX5, z, z2, zContains));
        } else {
            String strM45404zyhKqkFVOX7 = zzoe.m45404zyhKqkFVOX(sharedPreferencesM45055zyhKqkFVOX, "IABTCF_VendorConsents");
            if (!"".equals(strM45404zyhKqkFVOX7) && strM45404zyhKqkFVOX7.length() > 754) {
                map.put("GoogleConsent", String.valueOf(strM45404zyhKqkFVOX7.charAt(754)));
            }
            int iM45399EcrQTnpuWeUzy6 = zzoe.m45399EcrQTnpuWeUzy(sharedPreferencesM45055zyhKqkFVOX, "IABTCF_gdprApplies");
            if (iM45399EcrQTnpuWeUzy6 != -1) {
                map.put("gdprApplies", String.valueOf(iM45399EcrQTnpuWeUzy6));
            }
            int iM45399EcrQTnpuWeUzy7 = zzoe.m45399EcrQTnpuWeUzy(sharedPreferencesM45055zyhKqkFVOX, "IABTCF_EnableAdvertiserConsentMode");
            if (iM45399EcrQTnpuWeUzy7 != -1) {
                map.put("EnableAdvertiserConsentMode", String.valueOf(iM45399EcrQTnpuWeUzy7));
            }
            int iM45399EcrQTnpuWeUzy8 = zzoe.m45399EcrQTnpuWeUzy(sharedPreferencesM45055zyhKqkFVOX, "IABTCF_PolicyVersion");
            if (iM45399EcrQTnpuWeUzy8 != -1) {
                map.put("PolicyVersion", String.valueOf(iM45399EcrQTnpuWeUzy8));
            }
            String strM45404zyhKqkFVOX8 = zzoe.m45404zyhKqkFVOX(sharedPreferencesM45055zyhKqkFVOX, "IABTCF_PurposeConsents");
            if (!"".equals(strM45404zyhKqkFVOX8)) {
                map.put("PurposeConsents", strM45404zyhKqkFVOX8);
            }
            int iM45399EcrQTnpuWeUzy9 = zzoe.m45399EcrQTnpuWeUzy(sharedPreferencesM45055zyhKqkFVOX, "IABTCF_CmpSdkID");
            if (iM45399EcrQTnpuWeUzy9 != -1) {
                map.put("CmpSdkID", String.valueOf(iM45399EcrQTnpuWeUzy9));
            }
            zzocVar = new zzoc(map);
        }
        zzibVar.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44908EcrQTnpuWeUzy("Tcf preferences read", zzocVar);
        if (!zzibVar.m45141sNJMlCixm().m44673EcrQTnpuWeU(null, zzfwVar)) {
            if (zzibVar.m45154AaYbLdHgwGPDjtfZ().m45052AaYbLdHgwGPDjtfZ(zzocVar)) {
                Bundle bundleM45392EcrQTnpuWeUzy = zzocVar.m45392EcrQTnpuWeUzy();
                zzibVar.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44908EcrQTnpuWeUzy("Consent generated from Tcf", bundleM45392EcrQTnpuWeUzy);
                if (bundleM45392EcrQTnpuWeUzy != Bundle.EMPTY) {
                    m45224x30d4d93a(bundleM45392EcrQTnpuWeUzy, -30, zzibVar.mo45155jtfZsNJMlC().mo28736zyhKqkFVOX());
                }
                Bundle bundle = new Bundle();
                bundle.putString("_tcfd", zzocVar.m45398oBRSAaY());
                m45253ixm("auto", "_tcf", bundle);
                return;
            }
            return;
        }
        zzhg zzhgVarM45154AaYbLdHgwGPDjtfZ = zzibVar.m45154AaYbLdHgwGPDjtfZ();
        zzhgVarM45154AaYbLdHgwGPDjtfZ.mo44836puWeUzyhK();
        String string = zzhgVarM45154AaYbLdHgwGPDjtfZ.m45044EcrQTnpuWeU().getString("stored_tcf_param", "");
        HashMap map2 = new HashMap();
        if (TextUtils.isEmpty(string)) {
            zzocVar2 = new zzoc(map2);
        } else {
            for (String str : string.split(";")) {
                String[] strArrSplit = str.split("=");
                if (strArrSplit.length >= 2 && zzoe.f48726zyhKqkFVOX.contains(strArrSplit[0])) {
                    map2.put(strArrSplit[0], strArrSplit[1]);
                }
            }
            zzocVar2 = new zzoc(map2);
        }
        if (zzibVar.m45154AaYbLdHgwGPDjtfZ().m45052AaYbLdHgwGPDjtfZ(zzocVar)) {
            Bundle bundleM45392EcrQTnpuWeUzy2 = zzocVar.m45392EcrQTnpuWeUzy();
            zzibVar.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44908EcrQTnpuWeUzy("Consent generated from Tcf", bundleM45392EcrQTnpuWeUzy2);
            if (bundleM45392EcrQTnpuWeUzy2 != Bundle.EMPTY) {
                m45224x30d4d93a(bundleM45392EcrQTnpuWeUzy2, -30, zzibVar.mo45155jtfZsNJMlC().mo28736zyhKqkFVOX());
            }
            Bundle bundle2 = new Bundle();
            bundle2.putString("_tcfm", zzocVar.m45393RSAaYb(zzocVar2));
            bundle2.putString("_tcfd2", zzocVar.m45394ixm());
            bundle2.putString("_tcfd", zzocVar.m45398oBRSAaY());
            m45253ixm("auto", "_tcf", bundle2);
        }
    }

    /* JADX INFO: renamed from: 㬾JሷÀ㸂ð㳽Mፊé㧼úᳵlᅈþ㹓ùⴴò㤽ÿổC, reason: contains not printable characters */
    public final Long m45266JMlC() {
        AtomicReference atomicReference = new AtomicReference();
        return (Long) this.f48345zyhKqkFVOX.mo45126EcrQTnpuWeUzy().m45105lCixm(atomicReference, 15000L, "long test flag value", new zzko(this, atomicReference));
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final void m45267zyhKqkFVOX(String str, String str2, Bundle bundle, boolean z, boolean z2, long j) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        Bundle bundle2 = bundle;
        if (Objects.equals(str2, "screen_view")) {
            this.f48345zyhKqkFVOX.m45145Cixm().m45296DjtfZsNJMl(bundle2, j);
            return;
        }
        boolean z3 = true;
        if (z2 && this.f48485RSAaYb != null && !zzpo.m45593OXoBRS(str2)) {
            z3 = false;
        }
        boolean z4 = z3;
        if (str == null) {
            str = "app";
        }
        m45263AaYbLdHgwGPDjtfZ(str, str2, j, bundle2, z2, z4, z, null);
    }

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public final ArrayList m45268VOXoBRSAaYb(String str, String str2) {
        zzib zzibVar = this.f48345zyhKqkFVOX;
        if (zzibVar.mo45126EcrQTnpuWeUzy().m45102EcrQTnpuWeU()) {
            zzibVar.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44911zyhKqkFVOX("Cannot get conditional user properties from analytics worker thread");
            return new ArrayList(0);
        }
        zzibVar.mo45146ixm();
        if (zzae.m44659zyhKqkFVOX()) {
            zzibVar.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44911zyhKqkFVOX("Cannot get conditional user properties from main thread");
            return new ArrayList(0);
        }
        AtomicReference atomicReference = new AtomicReference();
        this.f48345zyhKqkFVOX.mo45126EcrQTnpuWeUzy().m45105lCixm(atomicReference, 5000L, "get conditional user properties", new zzkj(this, atomicReference, null, str, str2));
        List list = (List) atomicReference.get();
        if (list != null) {
            return zzpo.m45589RSAaYbLdHg(list);
        }
        zzibVar.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Timed out waiting for get conditional user properties", null);
        return new ArrayList();
    }

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public final /* synthetic */ void m45269Cixm(Bundle bundle) {
        Bundle bundle2;
        int i;
        if (bundle.isEmpty()) {
            bundle2 = bundle;
        } else {
            zzib zzibVar = this.f48345zyhKqkFVOX;
            bundle2 = new Bundle(zzibVar.m45154AaYbLdHgwGPDjtfZ().f48164EcrQTnpuWeUz.m45034zyhKqkFVOX());
            Iterator<String> it = bundle.keySet().iterator();
            while (true) {
                i = 0;
                if (!it.hasNext()) {
                    break;
                }
                String next = it.next();
                Object obj = bundle.get(next);
                if (obj != null && !(obj instanceof String) && !(obj instanceof Long) && !(obj instanceof Double)) {
                    if (zzibVar.m45152LdHgwGPDjtfZsNJM().m45644HgwGPDjtfZsNJMl(obj)) {
                        zzibVar.m45152LdHgwGPDjtfZsNJM().m45617RSAaY(this.f48490sNJMlCixm, null, 27, null, null, 0);
                    }
                    zzibVar.mo45150zyhKqkFVOX().m44925ixm().m44910ixm("Invalid default event parameter type. Name, value", next, obj);
                } else if (zzpo.m45593OXoBRS(next)) {
                    zzibVar.mo45150zyhKqkFVOX().m44925ixm().m44908EcrQTnpuWeUzy("Invalid default event parameter name. Name", next);
                } else if (obj == null) {
                    bundle2.remove(next);
                } else if (zzibVar.m45152LdHgwGPDjtfZsNJM().m45642Cixm("param", next, zzibVar.m45141sNJMlCixm().m44692AaYbLdHgwGPDjtfZ(null, false), obj)) {
                    zzibVar.m45152LdHgwGPDjtfZsNJM().m45614VOXoBRSAa(bundle2, next, obj);
                }
            }
            zzibVar.m45152LdHgwGPDjtfZsNJM();
            int iM44693xm = zzibVar.m45141sNJMlCixm().m44693xm();
            if (bundle2.size() > iM44693xm) {
                for (String str : new TreeSet(bundle2.keySet())) {
                    i++;
                    if (i > iM44693xm) {
                        bundle2.remove(str);
                    }
                }
                zzibVar.m45152LdHgwGPDjtfZsNJM().m45617RSAaY(this.f48490sNJMlCixm, null, 26, null, null, 0);
                zzibVar.mo45150zyhKqkFVOX().m44925ixm().m44911zyhKqkFVOX("Too many default event parameters set. Discarding beyond event parameter limit");
            }
        }
        zzib zzibVar2 = this.f48345zyhKqkFVOX;
        zzibVar2.m45154AaYbLdHgwGPDjtfZ().f48164EcrQTnpuWeUz.m45033EcrQTnpuWeUzy(bundle2);
        if (!bundle.isEmpty() || zzibVar2.m45141sNJMlCixm().m44673EcrQTnpuWeU(null, zzfx.f47898sNJMl)) {
            this.f48345zyhKqkFVOX.m45137XoBRSAaYbLdHgw().m45351xm(bundle2);
        }
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final String m45270jtfZsNJMlC() {
        return (String) this.f48501qkFVOXoBRSAaY.get();
    }

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public final /* synthetic */ void m45271Cixm(zzjk zzjkVar, long j, boolean z, boolean z2) {
        mo44836puWeUzyhK();
        m44865fZsNJMl();
        zzib zzibVar = this.f48345zyhKqkFVOX;
        zzjk zzjkVarM45047sNJMlCixm = zzibVar.m45154AaYbLdHgwGPDjtfZ().m45047sNJMlCixm();
        if (j <= this.f48503zyhKqkFVOX && zzjk.m45187lCixm(zzjkVarM45047sNJMlCixm.m45194EcrQTnpuWeUzy(), zzjkVar.m45194EcrQTnpuWeUzy())) {
            zzibVar.mo45150zyhKqkFVOX().m44920lCixm().m44908EcrQTnpuWeUzy("Dropped out-of-date consent setting, proposed settings", zzjkVar);
            return;
        }
        zzhg zzhgVarM45154AaYbLdHgwGPDjtfZ = zzibVar.m45154AaYbLdHgwGPDjtfZ();
        zzib zzibVar2 = zzhgVarM45154AaYbLdHgwGPDjtfZ.f48345zyhKqkFVOX;
        zzhgVarM45154AaYbLdHgwGPDjtfZ.mo44836puWeUzyhK();
        int iM45194EcrQTnpuWeUzy = zzjkVar.m45194EcrQTnpuWeUzy();
        if (!zzhgVarM45154AaYbLdHgwGPDjtfZ.m45053xm(iM45194EcrQTnpuWeUzy)) {
            zzibVar.mo45150zyhKqkFVOX().m44920lCixm().m44908EcrQTnpuWeUzy("Lower precedence consent source ignored, proposed source", Integer.valueOf(zzjkVar.m45194EcrQTnpuWeUzy()));
            return;
        }
        zzib zzibVar3 = this.f48345zyhKqkFVOX;
        SharedPreferences.Editor editorEdit = zzhgVarM45154AaYbLdHgwGPDjtfZ.m45044EcrQTnpuWeU().edit();
        editorEdit.putString("consent_settings", zzjkVar.m45195DjtfZs());
        editorEdit.putInt("consent_source", iM45194EcrQTnpuWeUzy);
        editorEdit.apply();
        zzibVar.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44908EcrQTnpuWeUzy("Setting storage consent(FE)", zzjkVar);
        this.f48503zyhKqkFVOX = j;
        if (zzibVar3.m45137XoBRSAaYbLdHgw().m45357jtfZsNJMlC()) {
            zzibVar3.m45137XoBRSAaYbLdHgw().m45344YbLdHgwG(z);
        } else {
            zzibVar3.m45137XoBRSAaYbLdHgw().m45359tfZsNJMlCixm(z);
        }
        if (z2) {
            zzibVar3.m45137XoBRSAaYbLdHgw().m45354zyhKqkFVOX(new AtomicReference());
        }
    }

    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public final /* synthetic */ void m45272tfZsNJMlCixm(boolean z) {
        this.f48488lCixm = false;
    }

    /* JADX INFO: renamed from: 㺨ä㮑oጊB㨭íᦈü㼙ÎḓÔ㸚ý㗗R㴩SᇋA㣑Ñᠵa㯅ê㿌ã㴊æ㠌YᓉÐᗚbᕛÓᴠL㟎d㬚H㔿ìᇒgᏑwឰáᨧGᨀP㑹D, reason: contains not printable characters */
    public final PriorityQueue m45273oBRSAaYbLdHgwGPD() {
        if (this.f48493qkFVOXoB == null) {
            SG.m18771zyhKqkFVOX();
            this.f48493qkFVOXoB = RG.m18704zyhKqkFVOX(Comparator.comparing(new Function() { // from class: com.google.android.gms.measurement.internal.zzlb
                @Override // java.util.function.Function
                public final /* synthetic */ Object apply(Object obj) {
                    return Long.valueOf(((zzog) obj).f48730EcrQTnpuWeUz);
                }
            }, new Comparator() { // from class: com.google.android.gms.measurement.internal.zzlc
                @Override // java.util.Comparator
                public final /* synthetic */ int compare(Object obj, Object obj2) {
                    return Long.compare(((Long) obj).longValue(), ((Long) obj2).longValue());
                }
            }));
        }
        return this.f48493qkFVOXoB;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:56:0x00d0
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1478)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    /* JADX INFO: renamed from: 㺴o㑼Bᙌíᇤü㿰Î㕗ÔὌýᖨRᨓSニAᾕÑ㓷aᙬêᙽã㣦æ㚋YỼÐᲬb, reason: contains not printable characters */
    public final void m45274oBRSAaYb(com.google.android.gms.measurement.internal.zzjk r10, boolean r11) {
        /*
            Method dump skipped, instruction units count: 210
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzli.m45274oBRSAaYb(com.google.android.gms.measurement.internal.zzjk, boolean):void");
    }

    /* JADX INFO: renamed from: 㼙jḓÇ㸚t㗗â㴩Ûᇋf㣑Áᠵà㯅Z㿌è㴊Ù㠌sᓉNᗚJᕛÀᴠð㟎M㬚é㔿úᇒl, reason: contains not printable characters */
    public final void m45275jtfZsNJMl(Boolean bool) {
        m44865fZsNJMl();
        this.f48345zyhKqkFVOX.mo45126EcrQTnpuWeUzy().m45109ixm(new zzkr(this, bool));
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final void m45276hKqkFVOX(String str, String str2, Object obj, boolean z) {
        m45254EcrQTnpuWeUz("auto", "_ldl", obj, true, this.f48345zyhKqkFVOX.mo45155jtfZsNJMlC().mo28736zyhKqkFVOX());
    }

    /* JADX INFO: renamed from: 㞸ðፉM㛹é㤮úᶛlሂþᡑùᏼò㣠ÿ㗪Cⲟµ㠭ñᑩå㝂i㓚xㄵm㮶Ëᢙëᜎ㥔Ⱳᜱ㒱㣩㛴ዉᅒ㞂㬐㶶ㄸ㼺㙚ᚴ㛋, reason: contains not printable characters */
    public final zzlq m45261MlCixm(final zzol zzolVar) {
        try {
            URL url = new URI(zzolVar.f48737VOXoBRSAa).toURL();
            final AtomicReference atomicReference = new AtomicReference();
            String strM44878DjtfZsNJMl = this.f48345zyhKqkFVOX.m45142OXoBRSAa().m44878DjtfZsNJMl();
            zzib zzibVar = this.f48345zyhKqkFVOX;
            zzgr zzgrVarM44922sNJMlCixm = zzibVar.mo45150zyhKqkFVOX().m44922sNJMlCixm();
            Long lValueOf = Long.valueOf(zzolVar.f48743hKqkFVOX);
            zzgrVarM44922sNJMlCixm.m44909RSAaYb("[sgtm] Uploading data from app. row_id, url, uncompressed size", lValueOf, zzolVar.f48737VOXoBRSAa, Integer.valueOf(zzolVar.f48740EcrQTnpuWeUz.length));
            if (!TextUtils.isEmpty(zzolVar.f48739zyhKqkFVO)) {
                zzibVar.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44910ixm("[sgtm] Uploading data from app. row_id", lValueOf, zzolVar.f48739zyhKqkFVO);
            }
            HashMap map = new HashMap();
            Bundle bundle = zzolVar.f48738RSAaY;
            for (String str : bundle.keySet()) {
                String string = bundle.getString(str);
                if (!TextUtils.isEmpty(string)) {
                    map.put(str, string);
                }
            }
            zzln zzlnVarM45128lCixm = zzibVar.m45128lCixm();
            byte[] bArr = zzolVar.f48740EcrQTnpuWeUz;
            zzlk zzlkVar = new zzlk() { // from class: com.google.android.gms.measurement.internal.zzky
                /* JADX WARN: Code duplicated, block: B:10:0x0016  */
                /* JADX WARN: Code duplicated, block: B:11:0x002e A[PHI: r8
  0x002e: PHI (r8v7 int) = (r8v1 int), (r8v0 int) binds: [B:9:0x0014, B:7:0x0011] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Code duplicated, block: B:13:0x0064  */
                /* JADX WARN: Code duplicated, block: B:14:0x0067  */
                @Override // com.google.android.gms.measurement.internal.zzlk
                /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
                public final /* synthetic */ void mo45119zyhKqkFVOX(String str2, int i, Throwable th, byte[] bArr2, Map map2) {
                    zzlq zzlqVar;
                    zzli zzliVar = this.f48467zyhKqkFVOX;
                    zzliVar.mo44836puWeUzyhK();
                    zzol zzolVar2 = zzolVar;
                    if (i == 200 || i == 204) {
                        if (th == null) {
                            zzliVar.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44908EcrQTnpuWeUzy("[sgtm] Upload succeeded for row_id", Long.valueOf(zzolVar2.f48743hKqkFVOX));
                            zzlqVar = zzlq.SUCCESS;
                        } else {
                            zzliVar.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44928OXoBRSAaYbL().m44909RSAaYb("[sgtm] Upload failed for row_id. response, exception", Long.valueOf(zzolVar2.f48743hKqkFVOX), Integer.valueOf(i), th);
                            if (Arrays.asList(((String) zzfx.f47932lCixm.m44837EcrQTnpuWeUzy(null)).split(",")).contains(String.valueOf(i))) {
                                zzlqVar = zzlq.BACKOFF;
                            } else {
                                zzlqVar = zzlq.FAILURE;
                            }
                        }
                    } else if (i == 304) {
                        i = 304;
                        if (th == null) {
                            zzliVar.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44908EcrQTnpuWeUzy("[sgtm] Upload succeeded for row_id", Long.valueOf(zzolVar2.f48743hKqkFVOX));
                            zzlqVar = zzlq.SUCCESS;
                        } else {
                            zzliVar.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44928OXoBRSAaYbL().m44909RSAaYb("[sgtm] Upload failed for row_id. response, exception", Long.valueOf(zzolVar2.f48743hKqkFVOX), Integer.valueOf(i), th);
                            if (Arrays.asList(((String) zzfx.f47932lCixm.m44837EcrQTnpuWeUzy(null)).split(",")).contains(String.valueOf(i))) {
                                zzlqVar = zzlq.BACKOFF;
                            } else {
                                zzlqVar = zzlq.FAILURE;
                            }
                        }
                    } else {
                        zzliVar.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44928OXoBRSAaYbL().m44909RSAaYb("[sgtm] Upload failed for row_id. response, exception", Long.valueOf(zzolVar2.f48743hKqkFVOX), Integer.valueOf(i), th);
                        if (Arrays.asList(((String) zzfx.f47932lCixm.m44837EcrQTnpuWeUzy(null)).split(",")).contains(String.valueOf(i))) {
                            zzlqVar = zzlq.BACKOFF;
                        } else {
                            zzlqVar = zzlq.FAILURE;
                        }
                    }
                    AtomicReference atomicReference2 = atomicReference;
                    zznk zznkVarM45137XoBRSAaYbLdHgw = zzliVar.f48345zyhKqkFVOX.m45137XoBRSAaYbLdHgw();
                    long j = zzolVar2.f48743hKqkFVOX;
                    zznkVarM45137XoBRSAaYbLdHgw.m45314hKqkFVOXoB(new zzaf(j, zzlqVar.m45283zyhKqkFVOX(), zzolVar2.f48742jtfZsNJMlC));
                    zzliVar.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44910ixm("[sgtm] Updated status for row_id", Long.valueOf(j), zzlqVar);
                    synchronized (atomicReference2) {
                        atomicReference2.set(zzlqVar);
                        atomicReference2.notifyAll();
                    }
                }
            };
            zzlnVarM45128lCixm.m45176DjtfZs();
            Preconditions.m28484qkFVOXoB(url);
            Preconditions.m28484qkFVOXoB(bArr);
            Preconditions.m28484qkFVOXoB(zzlkVar);
            zzlnVarM45128lCixm.f48345zyhKqkFVOX.mo45126EcrQTnpuWeUzy().m45106sNJMlCixm(new zzlm(zzlnVarM45128lCixm, strM44878DjtfZsNJMl, url, bArr, map, zzlkVar));
            try {
                zzib zzibVar2 = zzibVar.m45152LdHgwGPDjtfZsNJM().f48345zyhKqkFVOX;
                long jMo28736zyhKqkFVOX = zzibVar2.mo45155jtfZsNJMlC().mo28736zyhKqkFVOX() + 60000;
                synchronized (atomicReference) {
                    for (long jMo28736zyhKqkFVOX2 = 60000; atomicReference.get() == null && jMo28736zyhKqkFVOX2 > 0; jMo28736zyhKqkFVOX2 = jMo28736zyhKqkFVOX - zzibVar2.mo45155jtfZsNJMlC().mo28736zyhKqkFVOX()) {
                        try {
                            atomicReference.wait(jMo28736zyhKqkFVOX2);
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            } catch (InterruptedException unused) {
                this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44928OXoBRSAaYbL().m44911zyhKqkFVOX(bSkeQy.KEQEWih);
            }
            return atomicReference.get() == null ? zzlq.UNKNOWN : (zzlq) atomicReference.get();
        } catch (MalformedURLException | URISyntaxException e) {
            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44909RSAaYb("[sgtm] Bad upload url for row_id", zzolVar.f48737VOXoBRSAa, Long.valueOf(zzolVar.f48743hKqkFVOX), e);
            return zzlq.FAILURE;
        }
    }

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public final void m45228OXoBRS(Bundle bundle, long j) {
        Preconditions.m28484qkFVOXoB(bundle);
        Bundle bundle2 = new Bundle(bundle);
        if (!TextUtils.isEmpty(bundle2.getString("app_id"))) {
            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44928OXoBRSAaYbL().m44911zyhKqkFVOX("Package name should be null when calling setConditionalUserProperty");
        }
        bundle2.remove("app_id");
        Preconditions.m28484qkFVOXoB(bundle2);
        zzjg.m45180EcrQTnpuWeUzy(bundle2, "app_id", String.class, null);
        zzjg.m45180EcrQTnpuWeUzy(bundle2, "origin", String.class, null);
        zzjg.m45180EcrQTnpuWeUzy(bundle2, "name", String.class, null);
        zzjg.m45180EcrQTnpuWeUzy(bundle2, "value", Object.class, null);
        zzjg.m45180EcrQTnpuWeUzy(bundle2, "trigger_event_name", String.class, null);
        zzjg.m45180EcrQTnpuWeUzy(bundle2, "trigger_timeout", Long.class, 0L);
        zzjg.m45180EcrQTnpuWeUzy(bundle2, "timed_out_event_name", String.class, null);
        zzjg.m45180EcrQTnpuWeUzy(bundle2, "timed_out_event_params", Bundle.class, null);
        zzjg.m45180EcrQTnpuWeUzy(bundle2, xBrkh.epG, String.class, null);
        zzjg.m45180EcrQTnpuWeUzy(bundle2, "triggered_event_params", Bundle.class, null);
        zzjg.m45180EcrQTnpuWeUzy(bundle2, "time_to_live", Long.class, 0L);
        zzjg.m45180EcrQTnpuWeUzy(bundle2, "expired_event_name", String.class, null);
        zzjg.m45180EcrQTnpuWeUzy(bundle2, "expired_event_params", Bundle.class, null);
        Preconditions.m28491qkFVOXoBRSAaY(bundle2.getString("name"));
        Preconditions.m28491qkFVOXoBRSAaY(bundle2.getString("origin"));
        Preconditions.m28484qkFVOXoB(bundle2.get("value"));
        bundle2.putLong("creation_timestamp", j);
        String string = bundle2.getString("name");
        Object obj = bundle2.get("value");
        zzib zzibVar = this.f48345zyhKqkFVOX;
        if (zzibVar.m45152LdHgwGPDjtfZsNJM().m45602yhKqkFVOX(string) == 0) {
            if (zzibVar.m45152LdHgwGPDjtfZsNJM().m45656hKqkFVOX(string, obj) == 0) {
                Object objM45635EcrQTnpuWeUz = zzibVar.m45152LdHgwGPDjtfZsNJM().m45635EcrQTnpuWeUz(string, obj);
                if (objM45635EcrQTnpuWeUz == null) {
                    zzibVar.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44910ixm("Unable to normalize conditional user property value", zzibVar.m45160jtfZsNJMlC().m44901ixm(string), obj);
                    return;
                }
                zzjg.m45181zyhKqkFVOX(bundle2, objM45635EcrQTnpuWeUz);
                long j2 = bundle2.getLong("trigger_timeout");
                if (!TextUtils.isEmpty(bundle2.getString("trigger_event_name"))) {
                    zzibVar.m45141sNJMlCixm();
                    if (j2 > 15552000000L || j2 < 1) {
                        zzibVar.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44910ixm("Invalid conditional user property timeout", zzibVar.m45160jtfZsNJMlC().m44901ixm(string), Long.valueOf(j2));
                        return;
                    }
                }
                long j3 = bundle2.getLong("time_to_live");
                zzibVar.m45141sNJMlCixm();
                if (j3 <= 15552000000L && j3 >= 1) {
                    zzibVar.mo45126EcrQTnpuWeUzy().m45109ixm(new zzkh(this, bundle2));
                    return;
                }
                zzibVar.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44910ixm(GbCuehJmsKna.IFanbmYSqZs, zzibVar.m45160jtfZsNJMlC().m44901ixm(string), Long.valueOf(j3));
                return;
            }
            zzibVar.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44910ixm("Invalid conditional user property value", zzibVar.m45160jtfZsNJMlC().m44901ixm(string), obj);
            return;
        }
        zzibVar.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Invalid conditional user property name", zzibVar.m45160jtfZsNJMlC().m44901ixm(string));
    }
}
