package com.google.android.gms.measurement.internal;

import android.content.ContentValues;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import androidx.collection.ArrayMap;
import androidx.collection.LruCache;
import com.google.android.gms.common.internal.Preconditions;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeSet;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes2.dex */
public final class zzhs extends zzor implements zzak {

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final Map f48194DjtfZs;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final Map f48195RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final LruCache f48196fZsNJMl;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final Map f48197lCixm;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final Map f48198qkFVOXoB;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final Map f48199puWeUzyhK;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final com.google.android.gms.internal.measurement.zzr f48200YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final Map f48201zyhKq;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final Map f48202jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final Map f48203qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final Map f48204oBRSAaY;

    public zzhs(zzpf zzpfVar) {
        super(zzpfVar);
        this.f48195RSAaYb = new ArrayMap();
        this.f48204oBRSAaY = new ArrayMap();
        this.f48202jtfZsNJMlC = new ArrayMap();
        this.f48203qkFVOXoBRSAaY = new ArrayMap();
        this.f48199puWeUzyhK = new ArrayMap();
        this.f48194DjtfZs = new ArrayMap();
        this.f48198qkFVOXoB = new ArrayMap();
        this.f48201zyhKq = new ArrayMap();
        this.f48197lCixm = new ArrayMap();
        this.f48196fZsNJMl = new zzhl(this, 20);
        this.f48200YbLdHgwGPDjtfZsN = new zzhm(this);
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public static final Map m45060lCixm(com.google.android.gms.internal.measurement.zzgl zzglVar) {
        ArrayMap arrayMap = new ArrayMap();
        if (zzglVar != null) {
            for (com.google.android.gms.internal.measurement.zzgt zzgtVar : zzglVar.m42546eUzyhK()) {
                arrayMap.put(zzgtVar.m42561lCixm(), zzgtVar.m42562EcrQTnpuWeU());
            }
        }
        return arrayMap;
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public static final zzjj m45061xm(int i) {
        int i2 = i - 1;
        if (i2 == 1) {
            return zzjj.AD_STORAGE;
        }
        if (i2 == 2) {
            return zzjj.ANALYTICS_STORAGE;
        }
        if (i2 == 3) {
            return zzjj.AD_USER_DATA;
        }
        if (i2 != 4) {
            return null;
        }
        return zzjj.AD_PERSONALIZATION;
    }

    @Override // com.google.android.gms.measurement.internal.zzor
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public final boolean mo44655DjtfZs() {
        return false;
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final Set m45062lCixm(String str) {
        mo44836puWeUzyhK();
        m45089zyhKqkFVOX(str);
        return (Set) this.f48204oBRSAaY.get(str);
    }

    @Override // com.google.android.gms.measurement.internal.zzak
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final String mo44660RSAaYb(String str, String str2) throws Throwable {
        mo44836puWeUzyhK();
        m45089zyhKqkFVOX(str);
        Map map = (Map) this.f48195RSAaYb.get(str);
        if (map != null) {
            return (String) map.get(str2);
        }
        return null;
    }

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public final boolean m45063xb13f1487(String str) throws Throwable {
        mo44836puWeUzyhK();
        m45089zyhKqkFVOX(str);
        Map map = this.f48204oBRSAaY;
        return map.get(str) != null && ((Set) map.get(str)).contains("enhanced_user_id");
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final /* synthetic */ Map m45064EcrQTnpuWeU() {
        return this.f48195RSAaYb;
    }

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public final boolean m45065OXoBRS(String str) throws Throwable {
        mo44836puWeUzyhK();
        m45089zyhKqkFVOX(str);
        Map map = this.f48204oBRSAaY;
        return map.get(str) != null && ((Set) map.get(str)).contains("app_instance_id");
    }

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public final com.google.android.gms.internal.measurement.zzgf m45066zyhKq(String str) {
        mo44836puWeUzyhK();
        m45089zyhKqkFVOX(str);
        com.google.android.gms.internal.measurement.zzgl zzglVarM45074sNJMlCixm = m45074sNJMlCixm(str);
        if (zzglVarM45074sNJMlCixm == null || !zzglVarM45074sNJMlCixm.m42555Cixm()) {
            return null;
        }
        return zzglVarM45074sNJMlCixm.m42547x6428a58a();
    }

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public final boolean m45067EcrQTnpuWeU(String str) {
        return "1".equals(mo44660RSAaYb(str, "measurement.upload.blacklist_internal"));
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final void m45068VOXoBRSAa(String str) {
        mo44836puWeUzyhK();
        this.f48198qkFVOXoB.put(str, null);
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final void m45069RSAaY(String str) {
        mo44836puWeUzyhK();
        this.f48199puWeUzyhK.remove(str);
    }

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public final boolean m45070XoBRSAaYbLdHgw(String str) throws Throwable {
        mo44836puWeUzyhK();
        m45089zyhKqkFVOX(str);
        Map map = this.f48204oBRSAaY;
        if (map.get(str) != null) {
            return ((Set) map.get(str)).contains("device_model") || ((Set) map.get(str)).contains("device_info");
        }
        return false;
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final boolean m45071zyhKqkFVO(String str, String str2) throws Throwable {
        Boolean bool;
        mo44836puWeUzyhK();
        m45089zyhKqkFVOX(str);
        if ("ecommerce_purchase".equals(str2) || "purchase".equals(str2) || "refund".equals(str2)) {
            return true;
        }
        Map map = (Map) this.f48203qkFVOXoBRSAaY.get(str);
        if (map == null || (bool = (Boolean) map.get(str2)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public final boolean m45072eUzyhK(String str) throws Throwable {
        mo44836puWeUzyhK();
        m45089zyhKqkFVOX(str);
        Map map = this.f48204oBRSAaY;
        if (map.get(str) != null) {
            return ((Set) map.get(str)).contains("os_version") || ((Set) map.get(str)).contains("device_info");
        }
        return false;
    }

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final int m45073ZsNJMlCixm(String str, String str2) throws Throwable {
        Integer num;
        mo44836puWeUzyhK();
        m45089zyhKqkFVOX(str);
        Map map = (Map) this.f48197lCixm.get(str);
        if (map == null || (num = (Integer) map.get(str2)) == null) {
            return 1;
        }
        return num.intValue();
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public final com.google.android.gms.internal.measurement.zzgl m45074sNJMlCixm(String str) {
        m45418fZsNJMl();
        mo44836puWeUzyhK();
        Preconditions.m28491qkFVOXoBRSAaY(str);
        m45089zyhKqkFVOX(str);
        return (com.google.android.gms.internal.measurement.zzgl) this.f48199puWeUzyhK.get(str);
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final void m45075DjtfZsNJMl(final String str, com.google.android.gms.internal.measurement.zzgl zzglVar) {
        if (zzglVar.m42549sNJMlCixm() == 0) {
            this.f48196fZsNJMl.m2032oBRSAaY(str);
            return;
        }
        zzib zzibVar = this.f48345zyhKqkFVOX;
        zzibVar.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44908EcrQTnpuWeUzy("EES programs found", Integer.valueOf(zzglVar.m42549sNJMlCixm()));
        com.google.android.gms.internal.measurement.zzja zzjaVar = (com.google.android.gms.internal.measurement.zzja) zzglVar.m42554VOXoBRSAaYb().get(0);
        try {
            com.google.android.gms.internal.measurement.zzc zzcVar = new com.google.android.gms.internal.measurement.zzc();
            zzcVar.m42340zyhKqkFVOX("internal.remoteConfig", new Callable() { // from class: com.google.android.gms.measurement.internal.zzhr
                @Override // java.util.concurrent.Callable
                public final /* synthetic */ Object call() {
                    return new com.google.android.gms.internal.measurement.zzn("internal.remoteConfig", new zzhn(this.f48193zyhKqkFVOX, str));
                }
            });
            zzcVar.m42340zyhKqkFVOX("internal.appMetadata", new Callable() { // from class: com.google.android.gms.measurement.internal.zzho
                @Override // java.util.concurrent.Callable
                public final /* synthetic */ Object call() {
                    final zzhs zzhsVar = this.f48188zyhKqkFVOX;
                    final String str2 = str;
                    return new com.google.android.gms.internal.measurement.zzu("internal.appMetadata", new Callable() { // from class: com.google.android.gms.measurement.internal.zzhq
                        @Override // java.util.concurrent.Callable
                        public final /* synthetic */ Object call() {
                            zzhs zzhsVar2 = zzhsVar;
                            zzav zzavVarM45481hKqkFVO = zzhsVar2.f48736EcrQTnpuWeUzy.m45481hKqkFVO();
                            String str3 = str2;
                            zzh zzhVarM44737tfZsNJ = zzavVarM45481hKqkFVO.m44737tfZsNJ(str3);
                            HashMap map = new HashMap();
                            map.put("platform", "android");
                            map.put("package_name", str3);
                            zzhsVar2.f48345zyhKqkFVOX.m45141sNJMlCixm().m44674VOXoBRSAa();
                            map.put("gmp_version", 130000L);
                            if (zzhVarM44737tfZsNJ != null) {
                                String strM44965puWeUzyh = zzhVarM44737tfZsNJ.m44965puWeUzyh();
                                if (strM44965puWeUzyh != null) {
                                    map.put("app_version", strM44965puWeUzyh);
                                }
                                map.put("app_version_int", Long.valueOf(zzhVarM44737tfZsNJ.m44975hKqkFVO()));
                                map.put("dynamite_version", Long.valueOf(zzhVarM44737tfZsNJ.m44938EcrQTnpuWeUzy()));
                            }
                            return map;
                        }
                    });
                }
            });
            zzcVar.m42340zyhKqkFVOX("internal.logger", new Callable() { // from class: com.google.android.gms.measurement.internal.zzhp
                @Override // java.util.concurrent.Callable
                public final /* synthetic */ Object call() {
                    return new com.google.android.gms.internal.measurement.zzt(this.f48189zyhKqkFVOX.f48200YbLdHgwGPDjtfZsN);
                }
            });
            zzcVar.m42341jtfZsNJMlC(zzjaVar);
            this.f48196fZsNJMl.m2025RSAaYb(str, zzcVar);
            zzibVar.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44910ixm("EES program loaded for appId, activities", str, Integer.valueOf(zzjaVar.m43166EcrQTnpuWeU().m43159EcrQTnpuWeU()));
            Iterator it = zzjaVar.m43166EcrQTnpuWeU().m43158lCixm().iterator();
            while (it.hasNext()) {
                zzibVar.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44908EcrQTnpuWeUzy("EES program activity", ((com.google.android.gms.internal.measurement.zziy) it.next()).m43161lCixm());
            }
        } catch (com.google.android.gms.internal.measurement.zzd unused) {
            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Failed to load EES program. appId", str);
        }
    }

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public final boolean m45076OXoBRSAa(String str) throws Throwable {
        mo44836puWeUzyhK();
        m45089zyhKqkFVOX(str);
        Map map = this.f48204oBRSAaY;
        return map.get(str) != null && ((Set) map.get(str)).contains("user_id");
    }

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public final boolean m45077YbLdHgwGPDjtfZsN(String str) {
        mo44836puWeUzyhK();
        m45089zyhKqkFVOX(str);
        com.google.android.gms.internal.measurement.zzgf zzgfVarM45066zyhKq = m45066zyhKq(str);
        return zzgfVarM45066zyhKq == null || !zzgfVarM45066zyhKq.m42504XoBRSAaYbLdHgw() || zzgfVarM45066zyhKq.m42505eUzyhK();
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final /* synthetic */ com.google.android.gms.internal.measurement.zzc m45078RSAaYbLdHgwGP(String str) throws Throwable {
        m45418fZsNJMl();
        Preconditions.m28491qkFVOXoBRSAaY(str);
        zzaq zzaqVarM44726kFVOXoB = this.f48736EcrQTnpuWeUzy.m45481hKqkFVO().m44726kFVOXoB(str);
        if (zzaqVarM44726kFVOXoB == null) {
            return null;
        }
        this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44908EcrQTnpuWeUzy("Populate EES config from database on cache miss. appId", str);
        m45075DjtfZsNJMl(str, m45082ixm(str, zzaqVarM44726kFVOXoB.f47691zyhKqkFVOX));
        return (com.google.android.gms.internal.measurement.zzc) this.f48196fZsNJMl.m2028puWeUzyhK().get(str);
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final zzjh m45079qkFVOXoB(String str, zzjj zzjjVar) {
        mo44836puWeUzyhK();
        m45089zyhKqkFVOX(str);
        com.google.android.gms.internal.measurement.zzgf zzgfVarM45066zyhKq = m45066zyhKq(str);
        if (zzgfVarM45066zyhKq == null) {
            return zzjh.UNINITIALIZED;
        }
        for (com.google.android.gms.internal.measurement.zzfu zzfuVar : zzgfVarM45066zyhKq.m42507YbLdHgw()) {
            if (m45061xm(zzfuVar.m42481EcrQTnpuWeU()) == zzjjVar) {
                int iM42483Cixm = zzfuVar.m42483Cixm() - 1;
                if (iM42483Cixm != 1) {
                    return iM42483Cixm != 2 ? zzjh.UNINITIALIZED : zzjh.DENIED;
                }
                return zzjh.GRANTED;
            }
        }
        return zzjh.UNINITIALIZED;
    }

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public final zzjj m45080sNJMlCixm(String str, zzjj zzjjVar) {
        mo44836puWeUzyhK();
        m45089zyhKqkFVOX(str);
        com.google.android.gms.internal.measurement.zzgf zzgfVarM45066zyhKq = m45066zyhKq(str);
        if (zzgfVarM45066zyhKq == null) {
            return null;
        }
        for (com.google.android.gms.internal.measurement.zzfw zzfwVar : zzgfVarM45066zyhKq.m42503EcrQTnpuWeU()) {
            if (zzjjVar == m45061xm(zzfwVar.m42485EcrQTnpuWeU())) {
                return m45061xm(zzfwVar.m42486Cixm());
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public final boolean m45081Cixm(String str) {
        return "1".equals(mo44660RSAaYb(str, "measurement.upload.blacklist_public"));
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final com.google.android.gms.internal.measurement.zzgl m45082ixm(String str, byte[] bArr) {
        if (bArr == null) {
            return com.google.android.gms.internal.measurement.zzgl.m42537tfZsNJMlCixm();
        }
        try {
            com.google.android.gms.internal.measurement.zzgl zzglVar = (com.google.android.gms.internal.measurement.zzgl) ((com.google.android.gms.internal.measurement.zzgk) zzpj.m45566Cixm(com.google.android.gms.internal.measurement.zzgl.m42535LdHgwGPDjtfZ(), bArr)).m43395ixm();
            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44910ixm("Parsed config. version, gmp_app_id", zzglVar.m42539lCixm() ? Long.valueOf(zzglVar.m42544EcrQTnpuWeU()) : null, zzglVar.m42550Cixm() ? zzglVar.m42545XoBRSAaYbLdHgw() : null);
            return zzglVar;
        } catch (com.google.android.gms.internal.measurement.zzmq e) {
            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44928OXoBRSAaYbL().m44910ixm("Unable to merge remote config. appId", zzgt.m44916AaYbLdHgwGPDjtfZ(str), e);
            return com.google.android.gms.internal.measurement.zzgl.m42537tfZsNJMlCixm();
        } catch (RuntimeException e2) {
            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44928OXoBRSAaYbL().m44910ixm("Unable to merge remote config. appId", zzgt.m44916AaYbLdHgwGPDjtfZ(str), e2);
            return com.google.android.gms.internal.measurement.zzgl.m42537tfZsNJMlCixm();
        }
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final String m45083EcrQTnpuWeUz(String str) {
        mo44836puWeUzyhK();
        return (String) this.f48201zyhKq.get(str);
    }

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public final boolean m45084YbLdHgw(String str) throws Throwable {
        mo44836puWeUzyhK();
        m45089zyhKqkFVOX(str);
        Map map = this.f48204oBRSAaY;
        return map.get(str) != null && ((Set) map.get(str)).contains("google_signals");
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final boolean m45085LdHgwGPDjtfZsNJM(String str, byte[] bArr, String str2, String str3) throws Throwable {
        m45418fZsNJMl();
        mo44836puWeUzyhK();
        Preconditions.m28491qkFVOXoBRSAaY(str);
        com.google.android.gms.internal.measurement.zzgk zzgkVar = (com.google.android.gms.internal.measurement.zzgk) m45082ixm(str, bArr).m43420zyhKqkFVOX();
        m45088OXoBRSAaYbL(str, zzgkVar);
        m45075DjtfZsNJMl(str, (com.google.android.gms.internal.measurement.zzgl) zzgkVar.m43395ixm());
        this.f48199puWeUzyhK.put(str, (com.google.android.gms.internal.measurement.zzgl) zzgkVar.m43395ixm());
        this.f48194DjtfZs.put(str, zzgkVar.m42527lCixm());
        this.f48198qkFVOXoB.put(str, str2);
        this.f48201zyhKq.put(str, str3);
        this.f48195RSAaYb.put(str, m45060lCixm((com.google.android.gms.internal.measurement.zzgl) zzgkVar.m43395ixm()));
        this.f48736EcrQTnpuWeUzy.m45481hKqkFVO().m44751Cixm(str, new ArrayList(zzgkVar.m42528VOXoBRSAa()));
        try {
            zzgkVar.m42531LdHgwGPDjtfZsNJM();
            bArr = ((com.google.android.gms.internal.measurement.zzgl) zzgkVar.m43395ixm()).m43228oBRSAaY();
        } catch (RuntimeException e) {
            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44928OXoBRSAaYbL().m44910ixm("Unable to serialize reduced-size config. Storing full config instead. appId", zzgt.m44916AaYbLdHgwGPDjtfZ(str), e);
        }
        zzav zzavVarM45481hKqkFVO = this.f48736EcrQTnpuWeUzy.m45481hKqkFVO();
        Preconditions.m28491qkFVOXoBRSAaY(str);
        zzavVarM45481hKqkFVO.mo44836puWeUzyhK();
        zzavVarM45481hKqkFVO.m45418fZsNJMl();
        ContentValues contentValues = new ContentValues();
        contentValues.put("remote_config", bArr);
        contentValues.put("config_last_modified_time", str2);
        contentValues.put("e_tag", str3);
        try {
            if (zzavVarM45481hKqkFVO.m44718yhKqkFVOXoB().update("apps", contentValues, "app_id = ?", new String[]{str}) == 0) {
                zzavVarM45481hKqkFVO.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Failed to update remote config (got 0). appId", zzgt.m44916AaYbLdHgwGPDjtfZ(str));
            }
        } catch (SQLiteException e2) {
            zzavVarM45481hKqkFVO.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44910ixm("Error storing remote config. appId", zzgt.m44916AaYbLdHgwGPDjtfZ(str), e2);
        }
        zzgkVar.m42533jtfZsNJMlC();
        this.f48199puWeUzyhK.put(str, (com.google.android.gms.internal.measurement.zzgl) zzgkVar.m43395ixm());
        return true;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final boolean m45086zyhKq(String str) throws Throwable {
        mo44836puWeUzyhK();
        m45089zyhKqkFVOX(str);
        com.google.android.gms.internal.measurement.zzgf zzgfVarM45066zyhKq = m45066zyhKq(str);
        if (zzgfVarM45066zyhKq == null) {
            return false;
        }
        for (com.google.android.gms.internal.measurement.zzfu zzfuVar : zzgfVarM45066zyhKq.m42502lCixm()) {
            if (zzfuVar.m42481EcrQTnpuWeU() == 3 && zzfuVar.m42482XoBRSAaYbLdHgw() == 3) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public final String m45087AaYbLdHgwGPDjtfZ(String str) {
        mo44836puWeUzyhK();
        m45089zyhKqkFVOX(str);
        return (String) this.f48194DjtfZs.get(str);
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final void m45088OXoBRSAaYbL(String str, com.google.android.gms.internal.measurement.zzgk zzgkVar) {
        HashSet hashSet = new HashSet();
        ArrayMap arrayMap = new ArrayMap();
        ArrayMap arrayMap2 = new ArrayMap();
        ArrayMap arrayMap3 = new ArrayMap();
        Iterator it = zzgkVar.m42529zyhKqkFVO().iterator();
        while (it.hasNext()) {
            hashSet.add(((com.google.android.gms.internal.measurement.zzgh) it.next()).m42509lCixm());
        }
        for (int i = 0; i < zzgkVar.m42530sNJMlCixm(); i++) {
            com.google.android.gms.internal.measurement.zzgi zzgiVar = (com.google.android.gms.internal.measurement.zzgi) zzgkVar.m42532AaYbLdHgwGPDjtfZ(i).m43420zyhKqkFVOX();
            if (zzgiVar.m42513sNJMlCixm().isEmpty()) {
                this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44928OXoBRSAaYbL().m44911zyhKqkFVOX("EventConfig contained null event name");
            } else {
                String strM42513sNJMlCixm = zzgiVar.m42513sNJMlCixm();
                String strM45205EcrQTnpuWeUzy = zzjl.m45205EcrQTnpuWeUzy(zzgiVar.m42513sNJMlCixm());
                if (!TextUtils.isEmpty(strM45205EcrQTnpuWeUzy)) {
                    zzgiVar.m42515AaYbLdHgwGPDjtfZ(strM45205EcrQTnpuWeUzy);
                    zzgkVar.m42534hKqkFVOX(i, zzgiVar);
                }
                if (zzgiVar.m42517hKqkFVOX() && zzgiVar.m42511VOXoBRSAa()) {
                    arrayMap.put(strM42513sNJMlCixm, Boolean.TRUE);
                }
                if (zzgiVar.m42514LdHgwGPDjtfZsNJM() && zzgiVar.m42516jtfZsNJMlC()) {
                    arrayMap2.put(zzgiVar.m42513sNJMlCixm(), Boolean.TRUE);
                }
                if (zzgiVar.m42512zyhKqkFVO()) {
                    if (zzgiVar.m42510lCixm() < 2 || zzgiVar.m42510lCixm() > 65535) {
                        this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44928OXoBRSAaYbL().m44910ixm("Invalid sampling rate. Event name, sample rate", zzgiVar.m42513sNJMlCixm(), Integer.valueOf(zzgiVar.m42510lCixm()));
                    } else {
                        arrayMap3.put(zzgiVar.m42513sNJMlCixm(), Integer.valueOf(zzgiVar.m42510lCixm()));
                    }
                }
            }
        }
        this.f48204oBRSAaY.put(str, hashSet);
        this.f48202jtfZsNJMlC.put(str, arrayMap);
        this.f48203qkFVOXoBRSAaY.put(str, arrayMap2);
        this.f48197lCixm.put(str, arrayMap3);
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final void m45089zyhKqkFVOX(String str) throws Throwable {
        m45418fZsNJMl();
        mo44836puWeUzyhK();
        Preconditions.m28491qkFVOXoBRSAaY(str);
        Map map = this.f48199puWeUzyhK;
        if (map.get(str) == null) {
            zzaq zzaqVarM44726kFVOXoB = this.f48736EcrQTnpuWeUzy.m45481hKqkFVO().m44726kFVOXoB(str);
            if (zzaqVarM44726kFVOXoB != null) {
                com.google.android.gms.internal.measurement.zzgk zzgkVar = (com.google.android.gms.internal.measurement.zzgk) m45082ixm(str, zzaqVarM44726kFVOXoB.f47691zyhKqkFVOX).m43420zyhKqkFVOX();
                m45088OXoBRSAaYbL(str, zzgkVar);
                this.f48195RSAaYb.put(str, m45060lCixm((com.google.android.gms.internal.measurement.zzgl) zzgkVar.m43395ixm()));
                map.put(str, (com.google.android.gms.internal.measurement.zzgl) zzgkVar.m43395ixm());
                m45075DjtfZsNJMl(str, (com.google.android.gms.internal.measurement.zzgl) zzgkVar.m43395ixm());
                this.f48194DjtfZs.put(str, zzgkVar.m42527lCixm());
                this.f48198qkFVOXoB.put(str, zzaqVarM44726kFVOXoB.f47689EcrQTnpuWeUzy);
                this.f48201zyhKq.put(str, zzaqVarM44726kFVOXoB.f47690ixm);
                return;
            }
            this.f48195RSAaYb.put(str, null);
            this.f48202jtfZsNJMlC.put(str, null);
            this.f48204oBRSAaY.put(str, null);
            this.f48203qkFVOXoBRSAaY.put(str, null);
            map.put(str, null);
            this.f48194DjtfZs.put(str, null);
            this.f48198qkFVOXoB.put(str, null);
            this.f48201zyhKq.put(str, null);
            this.f48197lCixm.put(str, null);
        }
    }

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public final boolean m45090VOXoBRSAaYb(String str, zzjj zzjjVar) throws Throwable {
        mo44836puWeUzyhK();
        m45089zyhKqkFVOX(str);
        com.google.android.gms.internal.measurement.zzgf zzgfVarM45066zyhKq = m45066zyhKq(str);
        if (zzgfVarM45066zyhKq == null) {
            return false;
        }
        for (com.google.android.gms.internal.measurement.zzfu zzfuVar : zzgfVarM45066zyhKq.m42502lCixm()) {
            if (zzjjVar == m45061xm(zzfuVar.m42481EcrQTnpuWeU())) {
                if (zzfuVar.m42483Cixm() == 2) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public final SortedSet m45091Cixm(String str) {
        mo44836puWeUzyhK();
        m45089zyhKqkFVOX(str);
        TreeSet treeSet = new TreeSet();
        com.google.android.gms.internal.measurement.zzgf zzgfVarM45066zyhKq = m45066zyhKq(str);
        if (zzgfVarM45066zyhKq != null) {
            Iterator it = zzgfVarM45066zyhKq.m42506Cixm().iterator();
            while (it.hasNext()) {
                treeSet.add(((com.google.android.gms.internal.measurement.zzgc) it.next()).m42498lCixm());
            }
        }
        return treeSet;
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final boolean m45092jtfZsNJMlC(String str, String str2) throws Throwable {
        Boolean bool;
        mo44836puWeUzyhK();
        m45089zyhKqkFVOX(str);
        if (m45067EcrQTnpuWeU(str) && zzpo.m45593OXoBRS(str2)) {
            return true;
        }
        if (m45081Cixm(str) && zzpo.m45596qkFVOXoB(str2)) {
            return true;
        }
        Map map = (Map) this.f48202jtfZsNJMlC.get(str);
        if (map == null || (bool = (Boolean) map.get(str2)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final String m45093hKqkFVOX(String str) {
        mo44836puWeUzyhK();
        return (String) this.f48198qkFVOXoB.get(str);
    }
}
