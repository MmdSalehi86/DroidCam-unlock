package com.dev47apps.obsdroidcam;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.view.SurfaceView;
import com.dev47apps.obsdroidcam.core.lCixm;
import com.dev47apps.obsdroidcam.core.oBRSAaY;
import com.dev47apps.obsdroidcam.core.qkFVOXoBRSAaY;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.analytics.FirebaseAnalytics;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.di, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class ServiceConnectionC0536di implements ServiceConnection {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Handler f18843hKqkFVOX;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public boolean f18840EcrQTnpuWeUz = false;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public FirebaseAnalytics f18837VOXoBRSAa = null;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public DroidcamService f18838RSAaY = null;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public String f18841LdHgwGPDjtfZsNJM = null;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public String f18842jtfZsNJMlC = "";

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public String f18839zyhKqkFVO = "";

    public ServiceConnectionC0536di(Handler handler) {
        this.f18843hKqkFVOX = handler;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static /* synthetic */ void m20018ixm(ServiceConnectionC0536di serviceConnectionC0536di, Context context, Intent intent) {
        serviceConnectionC0536di.getClass();
        try {
            context.startService(intent);
            serviceConnectionC0536di.f18840EcrQTnpuWeUz = context.bindService(intent, serviceConnectionC0536di, 0);
        } catch (Exception e) {
            UB.m18950qkFVOXoBRSAaY("start/bind service failed:");
            UB.m18950qkFVOXoBRSAaY(e.toString());
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static /* synthetic */ void m20019zyhKqkFVOX(ServiceConnectionC0536di serviceConnectionC0536di, Task task) {
        serviceConnectionC0536di.getClass();
        if (task.isSuccessful()) {
            serviceConnectionC0536di.f18841LdHgwGPDjtfZsNJM = (String) task.getResult();
        } else {
            UB.m18950qkFVOXoBRSAaY("FID FAILED");
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        DroidcamService droidcamServiceM17290zyhKqkFVOX = ((DroidcamService.RSAaYb) iBinder).m17290zyhKqkFVOX();
        this.f18838RSAaY = droidcamServiceM17290zyhKqkFVOX;
        Handler handler = this.f18843hKqkFVOX;
        droidcamServiceM17290zyhKqkFVOX.f16718eUzyhK = handler;
        droidcamServiceM17290zyhKqkFVOX.f16725EcrQTnpuWeUz = this;
        handler.sendEmptyMessage(8);
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        this.f18838RSAaY = null;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public int m20020DjtfZs() {
        return this.f18838RSAaY.f16713VOXoBRSAa.m19906zyhKq();
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public oBRSAaY.zyhKqkFVOX m20021lCixm() {
        if (m20062VOXoBRSAaYb()) {
            return this.f18838RSAaY.f16713VOXoBRSAa.m19902zyhKqkFVOX();
        }
        return null;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public boolean m20022RSAaYb() {
        return m20062VOXoBRSAaYb() && this.f18838RSAaY.f16713VOXoBRSAa.m19913oBRSAaY();
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public boolean m20023fZsNJMl() {
        return m20062VOXoBRSAaYb() && this.f18838RSAaY.f16713VOXoBRSAa.m19903YbLdHgwGPDjtfZsN();
    }

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public boolean m20024xb13f1487() {
        return m20062VOXoBRSAaYb() && this.f18838RSAaY.f16713VOXoBRSAa.m19915Cixm();
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public boolean m20025EcrQTnpuWeU(int i) {
        return m20062VOXoBRSAaYb() && this.f18838RSAaY.f16713VOXoBRSAa.m19889DjtfZsNJMl(i);
    }

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public qkFVOXoBRSAaY.EcrQTnpuWeUzy m20026OXoBRS() {
        if (m20062VOXoBRSAaYb()) {
            return this.f18838RSAaY.f16713VOXoBRSAa.f18686jtfZsNJMlC;
        }
        return null;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public long m20027lCixm() {
        if (m20062VOXoBRSAaYb()) {
            return this.f18838RSAaY.f16720x6428a58a;
        }
        return 0L;
    }

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public void m20028zyhKq(String str, JSONObject jSONObject) {
        String str2 = this.f18841LdHgwGPDjtfZsNJM;
        if (str2 == null || str2.length() <= 0) {
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject.put("$os", "Android");
            jSONObject.put("$os_version", Build.VERSION.RELEASE);
            jSONObject.put("$device_type", Build.MODEL);
            jSONObject.put("$app_version", this.f18842jtfZsNJMlC);
            jSONObject.put("$process_person_profile", false);
            jSONObject2.put("event", str);
            jSONObject2.put("distinct_id", this.f18841LdHgwGPDjtfZsNJM);
            jSONObject2.put("api_key", "phc_CHX7Yrl6n2blhauHIimmQqs7Cc95s3AGx6Ra8kSq7vq");
            jSONObject2.put("properties", jSONObject);
            String string = jSONObject2.toString();
            lCixm.m19844qkFVOXoBRSAaY("https://eu.i.posthog.com/i/v0/e/", null, "application/json", string.getBytes(), string.length(), new lCixm.zyhKqkFVOX() { // from class: com.dev47apps.obsdroidcam.ci
                @Override // com.dev47apps.obsdroidcam.core.lCixm.zyhKqkFVOX
                /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
                public final void mo17162zyhKqkFVOX(int i, String str3, String str4) {
                    UB.m18949jtfZsNJMlC("MX Status:", Integer.valueOf(i), "Resp", str3, "Locale", str4);
                }
            });
        } catch (Exception e) {
            UB.m18950qkFVOXoBRSAaY("MX Error:", str);
            UB.m18950qkFVOXoBRSAaY(e.toString());
        }
    }

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public int m20029EcrQTnpuWeU() {
        if (m20062VOXoBRSAaYb()) {
            return this.f18838RSAaY.f16713VOXoBRSAa.f18687qkFVOXoBRSAaY;
        }
        return 0;
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public boolean m20030VOXoBRSAa() {
        return m20062VOXoBRSAaYb() && this.f18838RSAaY.f16713VOXoBRSAa.m19900YbLdHgw();
    }

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public boolean m20031LdHgwGPDjtfZ() {
        return m20062VOXoBRSAaYb() && this.f18838RSAaY.f16713VOXoBRSAa.f18680RSAaYb.f18739puWeUzyhK;
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public void m20032RSAaY() {
        if (m20062VOXoBRSAaYb()) {
            this.f18838RSAaY.f16713VOXoBRSAa.m19877OXoBRS();
        }
    }

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public oBRSAaY m20033XoBRSAaYbLdHgw() {
        if (m20062VOXoBRSAaYb()) {
            return this.f18838RSAaY.f16713VOXoBRSAa.f18680RSAaYb;
        }
        return null;
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public void m20034zyhKqkFVO(float f) {
        if (m20062VOXoBRSAaYb()) {
            this.f18838RSAaY.f16713VOXoBRSAa.m19916jtfZsNJMlC(f, false);
        }
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public boolean m20035lCixm() {
        return m20062VOXoBRSAaYb() && this.f18838RSAaY.f16713VOXoBRSAa.m19887ZsNJMlCixm();
    }

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public String[] m20036eUzyhK() {
        if (m20062VOXoBRSAaYb()) {
            return this.f18838RSAaY.f16713VOXoBRSAa.f18680RSAaYb.m19929zyhKqkFVO();
        }
        return null;
    }

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public void m20037ZsNJMlCixm(final Intent intent, final Context context) {
        try {
            aYbLdHgwGP.m25821DjtfZs().m25835YbLdHgwGPDjtfZsN().addOnCompleteListener(new OnCompleteListener() { // from class: com.dev47apps.obsdroidcam.ai
                @Override // com.google.android.gms.tasks.OnCompleteListener
                public final void onComplete(Task task) {
                    ServiceConnectionC0536di.m20019zyhKqkFVOX(this.f18431zyhKqkFVOX, task);
                }
            });
        } catch (Exception e) {
            UB.m18950qkFVOXoBRSAaY("FID FAILED :", e.toString());
        }
        if (this.f18837VOXoBRSAa == null) {
            this.f18837VOXoBRSAa = FirebaseAnalytics.getInstance(context);
        }
        if (intent == null) {
            return;
        }
        UB.m18949jtfZsNJMlC("bind: isBound:" + this.f18840EcrQTnpuWeUz);
        if (this.f18840EcrQTnpuWeUz) {
            this.f18843hKqkFVOX.sendEmptyMessage(8);
        } else {
            this.f18843hKqkFVOX.postDelayed(new Runnable() { // from class: com.dev47apps.obsdroidcam.bi
                @Override // java.lang.Runnable
                public final void run() {
                    ServiceConnectionC0536di.m20018ixm(this.f18475hKqkFVOX, context, intent);
                }
            }, 448L);
        }
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public boolean m20038sNJMlCixm() {
        return m20062VOXoBRSAaYb() && this.f18838RSAaY.f16713VOXoBRSAa.m19896Cixm();
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public boolean m20039DjtfZsNJMl(int i) {
        return m20062VOXoBRSAaYb() && this.f18838RSAaY.f16713VOXoBRSAa.m19917hKqkFVOX(i);
    }

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public void m20040x6428a58a(int i) {
        if (m20062VOXoBRSAaYb()) {
            this.f18838RSAaY.m17277DjtfZsNJMl(i);
        }
    }

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public String m20041OXoBRSAa() {
        return m20062VOXoBRSAaYb() ? this.f18838RSAaY.f16713VOXoBRSAa.m19879zyhKq() : "";
    }

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public void m20042YbLdHgwGPDjtfZsN(int i) {
        if (m20062VOXoBRSAaYb()) {
            this.f18838RSAaY.f16734tfZsNJMlCixm.sendEmptyMessage(i);
        }
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public void m20043RSAaYbLdHgwGP(int i) {
        if (m20062VOXoBRSAaYb()) {
            this.f18838RSAaY.f16713VOXoBRSAa.m19911OXoBRSAaYbL(i);
        }
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public boolean m20044qkFVOXoB(int i) {
        return m20062VOXoBRSAaYb() && this.f18838RSAaY.f16713VOXoBRSAa.m19876EcrQTnpuWeU(i);
    }

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public int m20045sNJMlCixm() {
        if (m20062VOXoBRSAaYb()) {
            return this.f18838RSAaY.f16715RSAaY.f18559RSAaY;
        }
        return 0;
    }

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public void m20046Cixm(String str, Bundle bundle) {
        FirebaseAnalytics firebaseAnalytics = this.f18837VOXoBRSAa;
        if (firebaseAnalytics != null) {
            firebaseAnalytics.m46609zyhKqkFVOX(str, bundle);
        }
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public boolean m20047ixm(float f) {
        return m20062VOXoBRSAaYb() && this.f18838RSAaY.f16713VOXoBRSAa.m19881VOXoBRSAa(f);
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public void m20048EcrQTnpuWeUz() {
        if (m20062VOXoBRSAaYb()) {
            this.f18838RSAaY.f16713VOXoBRSAa.m19891OXoBRSAa();
        }
    }

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public int m20049YbLdHgw() {
        if (m20062VOXoBRSAaYb()) {
            return this.f18838RSAaY.f16721OXoBRSAa;
        }
        return 4;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public String m20050puWeUzyhK() {
        if (m20062VOXoBRSAaYb()) {
            return this.f18838RSAaY.f16713VOXoBRSAa.m19901puWeUzyhK();
        }
        return null;
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public void m20051YbLdHgwGPDjtfZsN(boolean z) {
        if (m20062VOXoBRSAaYb()) {
            this.f18838RSAaY.f16713VOXoBRSAa.m19871DjtfZs(z);
        }
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public void m20052LdHgwGPDjtfZsNJM(int i) {
        if (m20062VOXoBRSAaYb()) {
            this.f18838RSAaY.f16713VOXoBRSAa.m19899EcrQTnpuWeUz(i);
        }
    }

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public void m20053ixm(Context context) {
        DroidcamService droidcamService = this.f18838RSAaY;
        if (droidcamService != null) {
            droidcamService.f16718eUzyhK = null;
            droidcamService.f16725EcrQTnpuWeUz = null;
        }
        if (this.f18840EcrQTnpuWeUz) {
            context.unbindService(this);
            this.f18840EcrQTnpuWeUz = false;
        }
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public boolean m20054zyhKq(float f) {
        return m20062VOXoBRSAaYb() && this.f18838RSAaY.f16713VOXoBRSAa.m19912zyhKqkFVOX(f);
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public boolean m20055AaYbLdHgwGPDjtfZ() {
        return m20062VOXoBRSAaYb() && this.f18838RSAaY.f16713VOXoBRSAa.m19883XoBRSAaYbLdHgw();
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public void m20056jtfZsNJMlC(boolean z) {
        if (m20062VOXoBRSAaYb()) {
            this.f18838RSAaY.f16713VOXoBRSAa.m19908jtfZsNJMlC(z);
        }
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public void m20057xm() {
        if (m20062VOXoBRSAaYb()) {
            this.f18838RSAaY.f16713VOXoBRSAa.m19880EcrQTnpuWeU();
        }
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public void m20058qkFVOXoBRSAaY() {
        if (m20062VOXoBRSAaYb()) {
            this.f18838RSAaY.f16713VOXoBRSAa.m19910qkFVOXoBRSAaY();
        }
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public boolean m20059OXoBRSAaYbL(int i) {
        return m20062VOXoBRSAaYb() && this.f18838RSAaY.f16713VOXoBRSAa.m19909xm(i);
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public void m20060zyhKqkFVOX(SurfaceView surfaceView) {
        if (m20062VOXoBRSAaYb()) {
            this.f18838RSAaY.f16713VOXoBRSAa.m19871DjtfZs(false);
            this.f18838RSAaY.f16713VOXoBRSAa.m19885lCixm(surfaceView);
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public boolean m20061oBRSAaY() {
        return m20062VOXoBRSAaYb() && this.f18838RSAaY.f16713VOXoBRSAa.m19873RSAaYb();
    }

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public boolean m20062VOXoBRSAaYb() {
        return this.f18840EcrQTnpuWeUz && this.f18838RSAaY != null;
    }

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public void m20063Cixm(int i, int i2, int i3, Object obj) {
        if (m20062VOXoBRSAaYb()) {
            this.f18838RSAaY.f16734tfZsNJMlCixm.obtainMessage(i, i2, i3, obj).sendToTarget();
        }
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public void m20064jtfZsNJMlC(float f) {
        if (m20062VOXoBRSAaYb()) {
            this.f18838RSAaY.f16713VOXoBRSAa.m19916jtfZsNJMlC(f, true);
        }
    }

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public int m20065Cixm() {
        if (m20062VOXoBRSAaYb()) {
            return this.f18838RSAaY.f16727YbLdHgw;
        }
        return 0;
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public void m20066hKqkFVOX() {
        if (m20062VOXoBRSAaYb()) {
            this.f18838RSAaY.f16713VOXoBRSAa.m19886eUzyhK();
        }
    }
}
