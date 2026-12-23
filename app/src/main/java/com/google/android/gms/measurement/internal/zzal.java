package com.google.android.gms.measurement.internal;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.ProcessUtils;
import com.google.android.gms.common.wrappers.Wrappers;
import com.vungle.ads.internal.protos.Sdk;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzal extends zzjd {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public Boolean f47671EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public zzak f47672RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public String f47673ixm;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public Boolean f47674oBRSAaY;

    public zzal(zzib zzibVar) {
        super(zzibVar);
        this.f47672RSAaYb = new zzak() { // from class: com.google.android.gms.measurement.internal.zzaj
            @Override // com.google.android.gms.measurement.internal.zzak
            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
            public final /* synthetic */ String mo44660RSAaYb(String str, String str2) {
                return null;
            }
        };
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public static final long m44661EcrQTnpuWeU() {
        return ((Integer) zzfx.f47897DjtfZs.m44837EcrQTnpuWeUzy(null)).intValue();
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public static final int m44662RSAaYbLdHgwGP() {
        return Math.max(0, ((Integer) zzfx.f47908fZsNJMl.m44837EcrQTnpuWeUzy(null)).intValue());
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public static final long m44663zyhKq() {
        return ((Long) zzfx.f47992oBRSAaY.m44837EcrQTnpuWeUzy(null)).longValue();
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public static final long m44664OXoBRSAaYbL() {
        return ((Long) zzfx.f47914OXoBRS.m44837EcrQTnpuWeUzy(null)).longValue();
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public static final long m44665zyhKqkFVOX() {
        return ((Long) zzfx.f47947YbLdHgwGPDjtfZsN.m44837EcrQTnpuWeUzy(null)).longValue();
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final boolean m44666DjtfZs(String str) {
        return "1".equals(this.f47672RSAaYb.mo44660RSAaYb(str, "measurement.event_sampling_enabled"));
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final int m44667lCixm(String str, zzfw zzfwVar, int i, int i2) {
        return Math.max(Math.min(m44677zyhKqkFVO(str, zzfwVar), i2), i);
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final String m44668fZsNJMl() {
        return m44682DjtfZsNJMl("debug.deferred.deeplink", "");
    }

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public final zzjh m44669xb13f1487(String str, boolean z) {
        Object obj;
        Preconditions.m28491qkFVOXoBRSAaY(str);
        zzib zzibVar = this.f48345zyhKqkFVOX;
        Bundle bundleM44686Cixm = m44686Cixm();
        if (bundleM44686Cixm == null) {
            zzibVar.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44911zyhKqkFVOX("Failed to load metadata: Metadata bundle is null");
            obj = null;
        } else {
            obj = bundleM44686Cixm.get(str);
        }
        if (obj == null) {
            return zzjh.UNINITIALIZED;
        }
        if (Boolean.TRUE.equals(obj)) {
            return zzjh.GRANTED;
        }
        if (Boolean.FALSE.equals(obj)) {
            return zzjh.DENIED;
        }
        if (z && "eu_consent_policy".equals(obj)) {
            return zzjh.POLICY;
        }
        zzibVar.mo45150zyhKqkFVOX().m44928OXoBRSAaYbL().m44908EcrQTnpuWeUzy("Invalid manifest metadata for", str);
        return zzjh.UNINITIALIZED;
    }

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public final boolean m44670OXoBRS() {
        Boolean boolM44676XoBRSAaYbLdHgw = m44676XoBRSAaYbLdHgw("google_analytics_automatic_screen_reporting_enabled");
        return boolM44676XoBRSAaYbLdHgw == null || boolM44676XoBRSAaYbLdHgw.booleanValue();
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final String m44671lCixm() {
        return m44682DjtfZsNJMl("debug.firebase.analytics.app", "");
    }

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public final String m44672zyhKq() {
        return this.f47673ixm;
    }

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public final boolean m44673EcrQTnpuWeU(String str, zzfw zzfwVar) {
        if (TextUtils.isEmpty(str)) {
            return ((Boolean) zzfwVar.m44837EcrQTnpuWeUzy(null)).booleanValue();
        }
        String strMo44660RSAaYb = this.f47672RSAaYb.mo44660RSAaYb(str, zzfwVar.m44838zyhKqkFVOX());
        return TextUtils.isEmpty(strMo44660RSAaYb) ? ((Boolean) zzfwVar.m44837EcrQTnpuWeUzy(null)).booleanValue() : ((Boolean) zzfwVar.m44837EcrQTnpuWeUzy(Boolean.valueOf("1".equals(strMo44660RSAaYb)))).booleanValue();
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final long m44674VOXoBRSAa() {
        this.f48345zyhKqkFVOX.mo45146ixm();
        return 130000L;
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final boolean m44675RSAaY() {
        if (this.f47674oBRSAaY == null) {
            synchronized (this) {
                try {
                    if (this.f47674oBRSAaY == null) {
                        zzib zzibVar = this.f48345zyhKqkFVOX;
                        ApplicationInfo applicationInfo = zzibVar.mo45158oBRSAaY().getApplicationInfo();
                        String strM28778zyhKqkFVOX = ProcessUtils.m28778zyhKqkFVOX();
                        if (applicationInfo != null) {
                            String str = applicationInfo.processName;
                            boolean z = false;
                            if (str != null && str.equals(strM28778zyhKqkFVOX)) {
                                z = true;
                            }
                            this.f47674oBRSAaY = Boolean.valueOf(z);
                        }
                        if (this.f47674oBRSAaY == null) {
                            this.f47674oBRSAaY = Boolean.TRUE;
                            zzibVar.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44911zyhKqkFVOX("My process not in the list of running processes");
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f47674oBRSAaY.booleanValue();
    }

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public final Boolean m44676XoBRSAaYbLdHgw(String str) {
        Preconditions.m28491qkFVOXoBRSAaY(str);
        Bundle bundleM44686Cixm = m44686Cixm();
        if (bundleM44686Cixm == null) {
            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44911zyhKqkFVOX("Failed to load metadata: Metadata bundle is null");
            return null;
        }
        if (bundleM44686Cixm.containsKey(str)) {
            return Boolean.valueOf(bundleM44686Cixm.getBoolean(str));
        }
        return null;
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final int m44677zyhKqkFVO(String str, zzfw zzfwVar) {
        if (TextUtils.isEmpty(str)) {
            return ((Integer) zzfwVar.m44837EcrQTnpuWeUzy(null)).intValue();
        }
        String strMo44660RSAaYb = this.f47672RSAaYb.mo44660RSAaYb(str, zzfwVar.m44838zyhKqkFVOX());
        if (TextUtils.isEmpty(strMo44660RSAaYb)) {
            return ((Integer) zzfwVar.m44837EcrQTnpuWeUzy(null)).intValue();
        }
        try {
            return ((Integer) zzfwVar.m44837EcrQTnpuWeUzy(Integer.valueOf(Integer.parseInt(strMo44660RSAaYb)))).intValue();
        } catch (NumberFormatException unused) {
            return ((Integer) zzfwVar.m44837EcrQTnpuWeUzy(null)).intValue();
        }
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public final String m44678lCixm() {
        this.f48345zyhKqkFVOX.mo45146ixm();
        return "FA";
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0042 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:14:0x0043 A[Catch: NotFoundException -> 0x0048, TRY_LEAVE, TryCatch #0 {NotFoundException -> 0x0048, blocks: (B:11:0x002e, B:14:0x0043), top: B:19:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:19:0x002e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public final List m44679eUzyhK(String str) {
        Integer numValueOf;
        String[] stringArray;
        Preconditions.m28491qkFVOXoBRSAaY("analytics.safelisted_events");
        Bundle bundleM44686Cixm = m44686Cixm();
        if (bundleM44686Cixm != null) {
            if (bundleM44686Cixm.containsKey("analytics.safelisted_events")) {
                numValueOf = Integer.valueOf(bundleM44686Cixm.getInt("analytics.safelisted_events"));
            }
            if (numValueOf != null) {
                try {
                    stringArray = this.f48345zyhKqkFVOX.mo45158oBRSAaY().getResources().getStringArray(numValueOf.intValue());
                    if (stringArray == null) {
                        return null;
                    }
                    return Arrays.asList(stringArray);
                } catch (Resources.NotFoundException e) {
                    this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Failed to load string array from metadata: resource not found", e);
                }
            }
            return null;
        }
        this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44911zyhKqkFVOX("Failed to load metadata: Metadata bundle is null");
        numValueOf = null;
        if (numValueOf != null) {
            stringArray = this.f48345zyhKqkFVOX.mo45158oBRSAaY().getResources().getStringArray(numValueOf.intValue());
            if (stringArray == null) {
                return null;
            }
            return Arrays.asList(stringArray);
        }
        return null;
    }

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final double m44680ZsNJMlCixm(String str, zzfw zzfwVar) {
        if (TextUtils.isEmpty(str)) {
            return ((Double) zzfwVar.m44837EcrQTnpuWeUzy(null)).doubleValue();
        }
        String strMo44660RSAaYb = this.f47672RSAaYb.mo44660RSAaYb(str, zzfwVar.m44838zyhKqkFVOX());
        if (TextUtils.isEmpty(strMo44660RSAaYb)) {
            return ((Double) zzfwVar.m44837EcrQTnpuWeUzy(null)).doubleValue();
        }
        try {
            return ((Double) zzfwVar.m44837EcrQTnpuWeUzy(Double.valueOf(Double.parseDouble(strMo44660RSAaYb)))).doubleValue();
        } catch (NumberFormatException unused) {
            return ((Double) zzfwVar.m44837EcrQTnpuWeUzy(null)).doubleValue();
        }
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public final int m44681sNJMlCixm(String str) {
        return m44667lCixm(str, zzfx.f47998tfZsNJMlCixm, 25, 100);
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final String m44682DjtfZsNJMl(String str, String str2) {
        try {
            String str3 = (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, str, "");
            Preconditions.m28484qkFVOXoB(str3);
            return str3;
        } catch (ClassNotFoundException e) {
            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Could not find SystemProperties class", e);
            return "";
        } catch (IllegalAccessException e2) {
            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Could not access SystemProperties.get()", e2);
            return "";
        } catch (NoSuchMethodException e3) {
            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Could not find SystemProperties.get() method", e3);
            return "";
        } catch (InvocationTargetException e4) {
            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("SystemProperties.get() threw an exception", e4);
            return "";
        }
    }

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public final boolean m44683OXoBRSAa() {
        this.f48345zyhKqkFVOX.mo45146ixm();
        Boolean boolM44676XoBRSAaYbLdHgw = m44676XoBRSAaYbLdHgw("firebase_analytics_collection_deactivated");
        return boolM44676XoBRSAaYbLdHgw != null && boolM44676XoBRSAaYbLdHgw.booleanValue();
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final boolean m44684qkFVOXoB() {
        if (this.f47671EcrQTnpuWeUzy == null) {
            Boolean boolM44676XoBRSAaYbLdHgw = m44676XoBRSAaYbLdHgw("app_measurement_lite");
            this.f47671EcrQTnpuWeUzy = boolM44676XoBRSAaYbLdHgw;
            if (boolM44676XoBRSAaYbLdHgw == null) {
                this.f47671EcrQTnpuWeUzy = Boolean.FALSE;
            }
        }
        return this.f47671EcrQTnpuWeUzy.booleanValue() || !this.f48345zyhKqkFVOX.m45140ZsNJMlCixm();
    }

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public final void m44685sNJMlCixm(String str) {
        this.f47673ixm = str;
    }

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public final Bundle m44686Cixm() {
        try {
            zzib zzibVar = this.f48345zyhKqkFVOX;
            if (zzibVar.mo45158oBRSAaY().getPackageManager() == null) {
                zzibVar.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44911zyhKqkFVOX("Failed to load metadata: PackageManager is null");
                return null;
            }
            ApplicationInfo applicationInfoM28791ixm = Wrappers.m28797zyhKqkFVOX(zzibVar.mo45158oBRSAaY()).m28791ixm(zzibVar.mo45158oBRSAaY().getPackageName(), 128);
            if (applicationInfoM28791ixm != null) {
                return applicationInfoM28791ixm.metaData;
            }
            zzibVar.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44911zyhKqkFVOX("Failed to load metadata: ApplicationInfo is null");
            return null;
        } catch (PackageManager.NameNotFoundException e) {
            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Failed to load metadata: Package name not found", e);
            return null;
        }
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final void m44687ixm(zzak zzakVar) {
        this.f47672RSAaYb = zzakVar;
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final int m44688EcrQTnpuWeUz(String str) {
        return m44667lCixm(str, zzfx.f47923LdHgwGPDjtfZ, Sdk.SDKError.Reason.BANNER_VIEW_INVALID_SIZE_VALUE, 2000);
    }

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public final boolean m44689YbLdHgw() {
        Boolean boolM44676XoBRSAaYbLdHgw = m44676XoBRSAaYbLdHgw("google_analytics_adid_collection_enabled");
        return boolM44676XoBRSAaYbLdHgw == null || boolM44676XoBRSAaYbLdHgw.booleanValue();
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final boolean m44690YbLdHgwGPDjtfZsN(String str) {
        return "1".equals(this.f47672RSAaYb.mo44660RSAaYb(str, "gaia_collection_enabled"));
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final String m44691LdHgwGPDjtfZsNJM(String str, zzfw zzfwVar) {
        return TextUtils.isEmpty(str) ? (String) zzfwVar.m44837EcrQTnpuWeUzy(null) : (String) zzfwVar.m44837EcrQTnpuWeUzy(this.f47672RSAaYb.mo44660RSAaYb(str, zzfwVar.m44838zyhKqkFVOX()));
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public final int m44692AaYbLdHgwGPDjtfZ(String str, boolean z) {
        return z ? m44667lCixm(str, zzfx.f47930kFVOXoBRSAaY, 100, Sdk.SDKError.Reason.BANNER_VIEW_INVALID_SIZE_VALUE) : Sdk.SDKError.Reason.BANNER_VIEW_INVALID_SIZE_VALUE;
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public final int m44693xm() {
        return this.f48345zyhKqkFVOX.m45152LdHgwGPDjtfZsNJM().m45641ixm(201500000, true) ? 100 : 25;
    }

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public final boolean m44694VOXoBRSAaYb() {
        Boolean boolM44676XoBRSAaYbLdHgw = m44676XoBRSAaYbLdHgw("google_analytics_sgtm_upload_enabled");
        if (boolM44676XoBRSAaYbLdHgw == null) {
            return false;
        }
        return boolM44676XoBRSAaYbLdHgw.booleanValue();
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final long m44695jtfZsNJMlC(String str, zzfw zzfwVar) {
        if (TextUtils.isEmpty(str)) {
            return ((Long) zzfwVar.m44837EcrQTnpuWeUzy(null)).longValue();
        }
        String strMo44660RSAaYb = this.f47672RSAaYb.mo44660RSAaYb(str, zzfwVar.m44838zyhKqkFVOX());
        if (TextUtils.isEmpty(strMo44660RSAaYb)) {
            return ((Long) zzfwVar.m44837EcrQTnpuWeUzy(null)).longValue();
        }
        try {
            return ((Long) zzfwVar.m44837EcrQTnpuWeUzy(Long.valueOf(Long.parseLong(strMo44660RSAaYb)))).longValue();
        } catch (NumberFormatException unused) {
            return ((Long) zzfwVar.m44837EcrQTnpuWeUzy(null)).longValue();
        }
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final int m44696hKqkFVOX(String str, boolean z) {
        return Math.max(m44692AaYbLdHgwGPDjtfZ(str, z), 256);
    }
}
