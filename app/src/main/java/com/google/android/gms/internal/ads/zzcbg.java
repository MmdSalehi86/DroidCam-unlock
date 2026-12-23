package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.media.AudioManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.util.DisplayMetrics;
import androidx.media3.extractor.mkv.JBT.OinyKsWeRKQE;
import com.applovin.sdk.AppLovinEventTypes;
import com.applovin.shadow.okhttp3.internal.platform.UByu.heJnkK;
import com.google.android.gms.common.util.DeviceProperties;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.common.wrappers.Wrappers;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcbg {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public boolean f31270EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public int f31271DjtfZs;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public int f31272RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public int f31273fZsNJMl;

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public String f31274EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public int f31275lCixm;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public int f31276VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final String f31277RSAaY;

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public final boolean f31278lCixm;

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public final String f31279sNJMlCixm;

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final String f31280DjtfZsNJMl;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public String f31281RSAaYbLdHgwGP;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public double f31282qkFVOXoB;

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final boolean f31283ixm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public boolean f31284ixm;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public int f31285EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public int f31286puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public int f31287zyhKqkFVOX;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public boolean f31288YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public boolean f31289LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public boolean f31290zyhKq;

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public final String f31291AaYbLdHgwGPDjtfZ;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public int f31292jtfZsNJMlC;

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public final boolean f31293xm;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public String f31294qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final boolean f31295OXoBRSAaYbL;

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final boolean f31296zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public int f31297oBRSAaY;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public float f31298hKqkFVOX;

    /* JADX WARN: Code duplicated, block: B:12:0x0062  */
    public zzcbg(Context context) {
        ActivityInfo activityInfo;
        String string;
        DisplayMetrics displayMetrics;
        PackageManager packageManager = context.getPackageManager();
        zzbiq.m31383zyhKqkFVOX(context);
        m32077EcrQTnpuWeUzy(context);
        m32079ixm(context);
        m32078RSAaYb(context);
        Locale locale = Locale.getDefault();
        this.f31296zyhKqkFVOX = m32076oBRSAaY(packageManager, "geo:0,0?q=donuts") != null;
        this.f31295OXoBRSAaYbL = m32076oBRSAaY(packageManager, "http://www.google.com") != null;
        this.f31280DjtfZsNJMl = locale.getCountry();
        com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
        com.google.android.gms.ads.internal.client.zzay.m26560zyhKqkFVOX();
        this.f31283ixm = com.google.android.gms.ads.internal.util.client.zzf.m26993lCixm();
        this.f31278lCixm = DeviceProperties.m28751ixm(context);
        this.f31293xm = DeviceProperties.m28748RSAaYb(context);
        this.f31279sNJMlCixm = locale.getLanguage();
        ResolveInfo resolveInfoM32076oBRSAaY = m32076oBRSAaY(packageManager, "market://details?id=com.google.android.gms.ads");
        String string2 = null;
        if (resolveInfoM32076oBRSAaY == null || (activityInfo = resolveInfoM32076oBRSAaY.activityInfo) == null) {
            string = null;
        } else {
            try {
                PackageInfo packageInfoM28794jtfZsNJMlC = Wrappers.m28797zyhKqkFVOX(context).m28794jtfZsNJMlC(activityInfo.packageName, 0);
                if (packageInfoM28794jtfZsNJMlC != null) {
                    int i = packageInfoM28794jtfZsNJMlC.versionCode;
                    String str = activityInfo.packageName;
                    StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 1 + String.valueOf(str).length());
                    sb.append(i);
                    sb.append(".");
                    sb.append(str);
                    string = sb.toString();
                } else {
                    string = null;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        this.f31291AaYbLdHgwGPDjtfZ = string;
        try {
            PackageInfo packageInfoM28794jtfZsNJMlC2 = Wrappers.m28797zyhKqkFVOX(context).m28794jtfZsNJMlC("com.android.vending", 128);
            if (packageInfoM28794jtfZsNJMlC2 != null) {
                int i2 = packageInfoM28794jtfZsNJMlC2.versionCode;
                String str2 = packageInfoM28794jtfZsNJMlC2.packageName;
                StringBuilder sb2 = new StringBuilder(String.valueOf(i2).length() + 1 + String.valueOf(str2).length());
                sb2.append(i2);
                sb2.append(".");
                sb2.append(str2);
                string2 = sb2.toString();
            }
        } catch (Exception unused2) {
        }
        this.f31277RSAaY = string2;
        Resources resources = context.getResources();
        if (resources == null || (displayMetrics = resources.getDisplayMetrics()) == null) {
            return;
        }
        this.f31298hKqkFVOX = displayMetrics.density;
        this.f31285EcrQTnpuWeUz = displayMetrics.widthPixels;
        this.f31276VOXoBRSAa = displayMetrics.heightPixels;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m32077EcrQTnpuWeUzy(Context context) {
        AudioManager audioManager = (AudioManager) context.getSystemService("audio");
        if (audioManager != null) {
            try {
                this.f31287zyhKqkFVOX = audioManager.getMode();
                this.f31270EcrQTnpuWeUzy = audioManager.isMusicActive();
                this.f31284ixm = audioManager.isSpeakerphoneOn();
                this.f31272RSAaYb = audioManager.getStreamVolume(3);
                this.f31297oBRSAaY = audioManager.getRingerMode();
                this.f31292jtfZsNJMlC = audioManager.getStreamVolume(2);
                return;
            } catch (Throwable th) {
                com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32265fZsNJMl(th, "DeviceInfo.gatherAudioInfo");
            }
        }
        this.f31287zyhKqkFVOX = -2;
        this.f31270EcrQTnpuWeUzy = false;
        this.f31284ixm = false;
        this.f31272RSAaYb = 0;
        this.f31297oBRSAaY = 2;
        this.f31292jtfZsNJMlC = 0;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0031  */
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m32079ixm(Context context) {
        int networkType;
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        this.f31294qkFVOXoBRSAaY = telephonyManager.getNetworkOperator();
        if (PlatformVersion.m28775qkFVOXoBRSAaY()) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29790xm)).booleanValue()) {
                networkType = 0;
            } else {
                networkType = telephonyManager.getNetworkType();
            }
        } else {
            networkType = telephonyManager.getNetworkType();
        }
        this.f31275lCixm = networkType;
        this.f31273fZsNJMl = telephonyManager.getPhoneType();
        this.f31286puWeUzyhK = -2;
        this.f31288YbLdHgwGPDjtfZsN = false;
        this.f31271DjtfZs = -1;
        com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
        if (com.google.android.gms.ads.internal.util.zzs.m27270RSAaYb(context, "android.permission.ACCESS_NETWORK_STATE")) {
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            if (activeNetworkInfo != null) {
                this.f31286puWeUzyhK = activeNetworkInfo.getType();
                this.f31271DjtfZs = activeNetworkInfo.getDetailedState().ordinal();
            } else {
                this.f31286puWeUzyhK = -1;
            }
            this.f31288YbLdHgwGPDjtfZsN = connectivityManager.isActiveNetworkMetered();
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzcbh m32080zyhKqkFVOX() {
        return new zzcbh(this.f31287zyhKqkFVOX, this.f31296zyhKqkFVOX, this.f31295OXoBRSAaYbL, this.f31294qkFVOXoBRSAaY, this.f31280DjtfZsNJMl, this.f31283ixm, this.f31278lCixm, this.f31293xm, this.f31270EcrQTnpuWeUzy, this.f31284ixm, this.f31279sNJMlCixm, this.f31291AaYbLdHgwGPDjtfZ, this.f31277RSAaY, this.f31272RSAaYb, this.f31286puWeUzyhK, this.f31275lCixm, this.f31273fZsNJMl, this.f31297oBRSAaY, this.f31292jtfZsNJMlC, this.f31298hKqkFVOX, this.f31285EcrQTnpuWeUz, this.f31276VOXoBRSAa, this.f31282qkFVOXoB, this.f31290zyhKq, this.f31288YbLdHgwGPDjtfZsN, this.f31271DjtfZs, this.f31281RSAaYbLdHgwGP, this.f31289LdHgwGPDjtfZsNJM, this.f31274EcrQTnpuWeU);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static ResolveInfo m32076oBRSAaY(PackageManager packageManager, String str) {
        try {
            return packageManager.resolveActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)), 65536);
        } catch (Throwable th) {
            com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32265fZsNJMl(th, heJnkK.BOhREw);
            return null;
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m32078RSAaYb(Context context) {
        IntentFilter intentFilter = new IntentFilter("android.intent.action.BATTERY_CHANGED");
        Intent intentRegisterReceiver = (!((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29857qkFVOXoBRSAaY)).booleanValue() || Build.VERSION.SDK_INT < 33) ? context.registerReceiver(null, intentFilter) : context.registerReceiver(null, intentFilter, 4);
        if (intentRegisterReceiver == null) {
            this.f31282qkFVOXoB = -1.0d;
            this.f31290zyhKq = false;
        } else {
            int intExtra = intentRegisterReceiver.getIntExtra("status", -1);
            this.f31282qkFVOXoB = intentRegisterReceiver.getIntExtra(AppLovinEventTypes.USER_COMPLETED_LEVEL, -1) / intentRegisterReceiver.getIntExtra(OinyKsWeRKQE.dnMBrZdQD, -1);
            this.f31290zyhKq = intExtra == 2 || intExtra == 5;
        }
    }

    public zzcbg(Context context, zzcbh zzcbhVar) {
        zzbiq.m31383zyhKqkFVOX(context);
        m32077EcrQTnpuWeUzy(context);
        m32079ixm(context);
        m32078RSAaYb(context);
        this.f31281RSAaYbLdHgwGP = Build.FINGERPRINT;
        this.f31274EcrQTnpuWeU = Build.DEVICE;
        this.f31289LdHgwGPDjtfZsNJM = zzbjr.m31429zyhKqkFVOX(context);
        this.f31296zyhKqkFVOX = zzcbhVar.f31307zyhKqkFVOX;
        this.f31295OXoBRSAaYbL = zzcbhVar.f31299EcrQTnpuWeUzy;
        this.f31280DjtfZsNJMl = zzcbhVar.f31305ixm;
        this.f31283ixm = zzcbhVar.f31301RSAaYb;
        this.f31278lCixm = zzcbhVar.f31312oBRSAaY;
        this.f31293xm = zzcbhVar.f31310jtfZsNJMlC;
        this.f31279sNJMlCixm = zzcbhVar.f31311qkFVOXoBRSAaY;
        this.f31291AaYbLdHgwGPDjtfZ = zzcbhVar.f31306puWeUzyhK;
        this.f31277RSAaY = zzcbhVar.f31303lCixm;
        this.f31298hKqkFVOX = zzcbhVar.f31300DjtfZs;
        this.f31285EcrQTnpuWeUz = zzcbhVar.f31304qkFVOXoB;
        this.f31276VOXoBRSAa = zzcbhVar.f31309zyhKq;
    }
}
