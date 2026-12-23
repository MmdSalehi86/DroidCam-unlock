package com.dev47apps.obsdroidcam;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.util.DisplayMetrics;
import android.widget.FrameLayout;
import android.widget.Toast;
import com.applovin.sdk.AppLovinPrivacySettings;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.ads.mediation.inmobi.InMobiConsent;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.OnUserEarnedRewardListener;
import com.google.android.gms.ads.appopen.AppOpenAd;
import com.google.android.gms.ads.initialization.InitializationStatus;
import com.google.android.gms.ads.initialization.OnInitializationCompleteListener;
import com.google.android.gms.ads.interstitial.Yoo.NucPvexsjct;
import com.google.android.gms.ads.mediation.customevent.BrR.MQgzfL;
import com.google.android.gms.ads.rewarded.RewardItem;
import com.google.android.gms.ads.rewarded.RewardedAd;
import com.google.android.gms.ads.rewarded.RewardedAdLoadCallback;
import com.google.android.ump.ConsentForm;
import com.google.android.ump.ConsentInformation;
import com.google.android.ump.ConsentRequestParameters;
import com.google.android.ump.FormError;
import com.google.android.ump.UserMessagingPlatform;
import com.inmobi.sdk.InMobiSdk;
import com.vungle.ads.internal.protos.Sdk;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㵐b㡘ÓᑣL㪕dㆺHㄝìḧg㹟w㰎áሜG㒬P㰧DᓻjẹÇ, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2461bLdHgwGPDj {

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public static String f23376DjtfZsNJMl = "ca-app-pub-2438653084592763/5336589179";

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public static String f23377ixm = "ca-app-pub-2438653084592763/3507510609";

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public static String f23378OXoBRSAaYbL = "ca-app-pub-2438653084592763/2578373285";

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public Handler f23381RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public Activity f23387ixm;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public ConsentInformation f23390YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public FrameLayout f23395oBRSAaY;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public boolean f23389zyhKqkFVOX = false;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public boolean f23379EcrQTnpuWeUzy = false;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public AdView f23392jtfZsNJMlC = null;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public AppOpenAd f23393qkFVOXoBRSAaY = null;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public RewardedAd f23388puWeUzyhK = null;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public AdRequest f23384lCixm = null;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public Bundle f23382fZsNJMl = null;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public long f23380DjtfZs = 0;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final FullScreenContentCallback f23386qkFVOXoB = new zyhKqkFVOX();

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final AppOpenAd.AppOpenAdLoadCallback f23391zyhKq = new EcrQTnpuWeUzy();

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public int f23385RSAaYbLdHgwGP = 0;

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final RewardedAdLoadCallback f23383EcrQTnpuWeU = new ixm();

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final FullScreenContentCallback f23394zyhKqkFVOX = new RSAaYb();

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㵐b㡘ÓᑣL㪕dㆺHㄝìḧg㹟w㰎áሜG㒬P㰧DᓻjẹÇ$ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: invalid class name */
    public class EcrQTnpuWeUzy extends AppOpenAd.AppOpenAdLoadCallback {
        public EcrQTnpuWeUzy() {
        }

        @Override // com.google.android.gms.ads.AdLoadCallback
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void mo25814EcrQTnpuWeUzy(AppOpenAd appOpenAd) {
            C2461bLdHgwGPDj c2461bLdHgwGPDj = C2461bLdHgwGPDj.this;
            c2461bLdHgwGPDj.f23393qkFVOXoBRSAaY = appOpenAd;
            c2461bLdHgwGPDj.f23380DjtfZs = System.currentTimeMillis();
        }

        @Override // com.google.android.gms.ads.AdLoadCallback
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public void mo25816zyhKqkFVOX(LoadAdError loadAdError) {
            UB.m18950qkFVOXoBRSAaY(loadAdError.toString());
            C2461bLdHgwGPDj.this.m25807qkFVOXoB();
        }
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㵐b㡘ÓᑣL㪕dㆺHㄝìḧg㹟w㰎áሜG㒬P㰧DᓻjẹÇ$Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: invalid class name */
    public class RSAaYb extends FullScreenContentCallback {
        public RSAaYb() {
        }

        @Override // com.google.android.gms.ads.FullScreenContentCallback
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public void mo25817EcrQTnpuWeUzy() {
            C2461bLdHgwGPDj c2461bLdHgwGPDj = C2461bLdHgwGPDj.this;
            c2461bLdHgwGPDj.f23388puWeUzyhK = null;
            c2461bLdHgwGPDj.f23381RSAaYb.obtainMessage(201, 2, 0).sendToTarget();
        }

        @Override // com.google.android.gms.ads.FullScreenContentCallback
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public void mo25818ixm(AdError adError) {
            C2461bLdHgwGPDj.this.f23383EcrQTnpuWeU.mo25816zyhKqkFVOX(new LoadAdError(adError.mo26367zyhKqkFVOX(), adError.m26366ixm(), adError.m26364EcrQTnpuWeUzy(), null, null));
        }
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㵐b㡘ÓᑣL㪕dㆺHㄝìḧg㹟w㰎áሜG㒬P㰧DᓻjẹÇ$Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: invalid class name */
    public class ixm extends RewardedAdLoadCallback {
        public ixm() {
        }

        @Override // com.google.android.gms.ads.AdLoadCallback
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void mo25814EcrQTnpuWeUzy(RewardedAd rewardedAd) {
            C2461bLdHgwGPDj c2461bLdHgwGPDj = C2461bLdHgwGPDj.this;
            c2461bLdHgwGPDj.f23388puWeUzyhK = rewardedAd;
            c2461bLdHgwGPDj.f23381RSAaYb.obtainMessage(201, 0, 0).sendToTarget();
        }

        @Override // com.google.android.gms.ads.AdLoadCallback
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public void mo25816zyhKqkFVOX(LoadAdError loadAdError) {
            C2461bLdHgwGPDj.this.f23388puWeUzyhK = null;
            UB.m18950qkFVOXoBRSAaY(loadAdError.m26366ixm());
            C2461bLdHgwGPDj.this.f23381RSAaYb.obtainMessage(201, -1, 0).sendToTarget();
        }
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㵐b㡘ÓᑣL㪕dㆺHㄝìḧg㹟w㰎áሜG㒬P㰧DᓻjẹÇ$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public class zyhKqkFVOX extends FullScreenContentCallback {
        public zyhKqkFVOX() {
        }

        @Override // com.google.android.gms.ads.FullScreenContentCallback
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public void mo25817EcrQTnpuWeUzy() {
            C2461bLdHgwGPDj.this.f23381RSAaYb.obtainMessage(Sdk.SDKError.Reason.AD_CONSUMED_VALUE, 0, 0).sendToTarget();
            C2461bLdHgwGPDj.this.m25807qkFVOXoB();
        }

        @Override // com.google.android.gms.ads.FullScreenContentCallback
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        public void mo25818ixm(AdError adError) {
            UB.m18950qkFVOXoBRSAaY(adError.toString());
            C2461bLdHgwGPDj.this.f23381RSAaYb.obtainMessage(Sdk.SDKError.Reason.AD_CONSUMED_VALUE, -1, 0).sendToTarget();
            C2461bLdHgwGPDj.this.m25807qkFVOXoB();
        }
    }

    public C2461bLdHgwGPDj(Activity activity, Handler handler, FrameLayout frameLayout) {
        this.f23387ixm = activity;
        this.f23381RSAaYb = handler;
        this.f23395oBRSAaY = frameLayout;
        ConsentRequestParameters.Builder builder = new ConsentRequestParameters.Builder();
        ConsentInformation consentInformation = UserMessagingPlatform.getConsentInformation(activity);
        this.f23390YbLdHgwGPDjtfZsN = consentInformation;
        consentInformation.requestConsentInfoUpdate(activity, builder.build(), new ConsentInformation.OnConsentInfoUpdateSuccessListener() { // from class: com.dev47apps.obsdroidcam.㬕þ㤬ùᜐòⅣÿ㜹C㿕µ㝣ñᒠå㺚iჴxᴂmḅËታë㓺㖶㜬㞆Ί㥷
            @Override // com.google.android.ump.ConsentInformation.OnConsentInfoUpdateSuccessListener
            public final void onConsentInfoUpdateSuccess() {
                UB.m18949jtfZsNJMlC("consent info loaded:", Integer.valueOf(this.f23250zyhKqkFVOX.f23390YbLdHgwGPDjtfZsN.getConsentStatus()));
            }
        }, new ConsentInformation.OnConsentInfoUpdateFailureListener() { // from class: com.dev47apps.obsdroidcam.㹧ÂⱂqᠹÍᙂkℭFỎV㗇çᮏO㱔Õ㞝Ø㤛XᄇÞẉöⰓÒᙳäᱯoヾB㚱í㸋üㅺÎ㻵ÔᛮýᲵR㬼S
            @Override // com.google.android.ump.ConsentInformation.OnConsentInfoUpdateFailureListener
            public final void onConsentInfoUpdateFailure(FormError formError) {
                C2461bLdHgwGPDj.m25797zyhKqkFVOX(formError);
            }
        });
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static /* synthetic */ void m25792EcrQTnpuWeUzy(C2461bLdHgwGPDj c2461bLdHgwGPDj, int i, InitializationStatus initializationStatus) {
        c2461bLdHgwGPDj.getClass();
        UB.m18943fZsNJMl("ads initialize complete");
        UB.m18949jtfZsNJMlC(c2461bLdHgwGPDj.f23382fZsNJMl.toString());
        c2461bLdHgwGPDj.f23384lCixm = ((AdRequest.Builder) new AdRequest.Builder().m26356ixm(AdMobAdapter.class, c2461bLdHgwGPDj.f23382fZsNJMl)).m26383qkFVOXoB();
        if (i > 0) {
            c2461bLdHgwGPDj.f23381RSAaYb.obtainMessage(i, 0, 0).sendToTarget();
        }
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static long m25796puWeUzyhK(Context context) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime >= Settings.m18822YbLdHgwGPDjtfZsN(context, "rfHU")) {
            return Math.min(Settings.m18822YbLdHgwGPDjtfZsN(context, "fz55y") - jElapsedRealtime, 7200452L);
        }
        Settings.m18815DjtfZsNJMl(context, "fz55y", 0L);
        Settings.m18815DjtfZsNJMl(context, "rfHU", 0L);
        return 0L;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static /* synthetic */ void m25798jtfZsNJMlC(C2461bLdHgwGPDj c2461bLdHgwGPDj, int i, FormError formError) {
        int i2;
        if (formError != null) {
            c2461bLdHgwGPDj.getClass();
            UB.m18950qkFVOXoBRSAaY("consent form " + formError.getErrorCode());
            UB.m18950qkFVOXoBRSAaY(formError.getMessage());
            if (i == 200) {
                Toast.makeText(c2461bLdHgwGPDj.f23387ixm, R.string.e_not_available, 0).show();
            }
            i2 = -1;
        } else {
            i2 = 0;
        }
        c2461bLdHgwGPDj.f23379EcrQTnpuWeUzy = false;
        Settings.m18826zyhKqkFVOX(c2461bLdHgwGPDj.f23387ixm, "manage_consent", c2461bLdHgwGPDj.f23390YbLdHgwGPDjtfZsN.getPrivacyOptionsRequirementStatus() == ConsentInformation.PrivacyOptionsRequirementStatus.REQUIRED);
        if (i > 0) {
            c2461bLdHgwGPDj.f23381RSAaYb.obtainMessage(i, i2, 0).sendToTarget();
        }
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public void m25802EcrQTnpuWeU() {
        long jM18811fZsNJMl = Settings.m18811fZsNJMl(this.f23387ixm, "a0ao");
        if (this.f23379EcrQTnpuWeUzy || m25805DjtfZsNJMl() || jM18811fZsNJMl == 0 || this.f23393qkFVOXoBRSAaY != null) {
            return;
        }
        if ((jM18811fZsNJMl != 1 || this.f23380DjtfZs <= 0) && System.currentTimeMillis() > this.f23380DjtfZs + (jM18811fZsNJMl * 1000)) {
            AppOpenAd.m26466EcrQTnpuWeUzy(this.f23387ixm, f23378OXoBRSAaYbL, this.f23384lCixm, this.f23391zyhKq);
        }
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final void m25803lCixm() {
        if (this.f23393qkFVOXoBRSAaY == null) {
            this.f23386qkFVOXoB.mo25818ixm(new LoadAdError(0, "undefined", "undefined", null, null));
            return;
        }
        m25813zyhKqkFVOX(false);
        this.f23393qkFVOXoBRSAaY.mo26467RSAaYb(true);
        this.f23393qkFVOXoBRSAaY.mo26468ixm(this.f23386qkFVOXoB);
        this.f23393qkFVOXoBRSAaY.mo26470oBRSAaY(this.f23387ixm);
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public boolean m25804lCixm(long j) {
        if (!this.f23379EcrQTnpuWeUzy && !m25805DjtfZsNJMl()) {
            if (this.f23393qkFVOXoBRSAaY != null && j < this.f23380DjtfZs + 10800678) {
                this.f23381RSAaYb.postDelayed(new Runnable() { // from class: com.dev47apps.obsdroidcam.㼾gᙡw㥉á㧨GጺPዤD㚕j㴇Ç㿡tṪâᄳÛᛶf㦶ÁᖸàṩZ㙺è㧰Ù
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f23558hKqkFVOX.m25803lCixm();
                    }
                }, 150L);
                return true;
            }
            m25807qkFVOXoB();
            m25802EcrQTnpuWeU();
        }
        return false;
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public boolean m25805DjtfZsNJMl() {
        return (this.f23389zyhKqkFVOX && this.f23390YbLdHgwGPDjtfZsN.canRequestAds() && this.f23384lCixm != null) ? false : true;
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public void m25806RSAaYbLdHgwGP(final int i) {
        this.f23389zyhKqkFVOX = true;
        if (!this.f23390YbLdHgwGPDjtfZsN.canRequestAds()) {
            UB.m18950qkFVOXoBRSAaY("missing consent");
            return;
        }
        if (this.f23382fZsNJMl != null) {
            return;
        }
        this.f23382fZsNJMl = new Bundle();
        if (Settings.m18811fZsNJMl(this.f23387ixm, "a1ac") != 0) {
            this.f23382fZsNJMl.putString("collapsible", "bottom");
        }
        AppLovinPrivacySettings.setDoNotSell(true, this.f23387ixm);
        AppLovinPrivacySettings.setHasUserConsent(true, this.f23387ixm);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(InMobiSdk.IM_GDPR_CONSENT_GDPR_APPLIES, String.valueOf(Settings.m18811fZsNJMl(this.f23387ixm, "IABTCF_gdprApplies")));
            jSONObject.put(InMobiSdk.IM_GDPR_CONSENT_IAB, Settings.m18817qkFVOXoB(this.f23387ixm, "IABTCF_VendorConsents", ""));
            jSONObject.put(InMobiSdk.IM_GDPR_CONSENT_AVAILABLE, true);
            InMobiConsent.m26190EcrQTnpuWeUzy(jSONObject);
        } catch (Exception unused) {
        }
        new Thread(new Runnable() { // from class: com.dev47apps.obsdroidcam.ᵥþᲮù㬽òⰟÿᗧC㜗µẆñនåḤiὲxḶmḝË㟖ë
            @Override // java.lang.Runnable
            public final void run() {
                C2461bLdHgwGPDj c2461bLdHgwGPDj = this.f21648hKqkFVOX;
                MobileAds.m26421ixm(c2461bLdHgwGPDj.f23387ixm, new OnInitializationCompleteListener() { // from class: com.dev47apps.obsdroidcam.ᓎh㐹ô㡧KỉÏ㒿Â㻟q㱣Í㼛k㐗FዏV㓥çᢲOᄔÕ㚳Ø㧑X㪯Þᓁö㥮Òᇚä㙾oⵔBᖤí㙬üᕪÎ㤦ÔᑝýᯘRቍSⰝAᆭÑスaᒘêῧãℏæ
                    @Override // com.google.android.gms.ads.initialization.OnInitializationCompleteListener
                    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
                    public final void mo22713zyhKqkFVOX(InitializationStatus initializationStatus) {
                        C2461bLdHgwGPDj.m25792EcrQTnpuWeUzy(this.f20857zyhKqkFVOX, i, initializationStatus);
                    }
                });
            }
        }).start();
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public void m25807qkFVOXoB() {
        this.f23393qkFVOXoBRSAaY = null;
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public void m25808ixm() {
        AdView adView = this.f23392jtfZsNJMlC;
        if (adView == null || adView.getVisibility() != 0 || this.f23385RSAaYbLdHgwGP == this.f23395oBRSAaY.getWidth()) {
            return;
        }
        this.f23395oBRSAaY.removeView(this.f23392jtfZsNJMlC);
        this.f23392jtfZsNJMlC = null;
        m25813zyhKqkFVOX(true);
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public void m25809YbLdHgwGPDjtfZsN(final int i) {
        if (this.f23379EcrQTnpuWeUzy) {
            return;
        }
        ConsentForm.OnConsentFormDismissedListener onConsentFormDismissedListener = new ConsentForm.OnConsentFormDismissedListener() { // from class: com.dev47apps.obsdroidcam.ᜈgḜw㤟á㥜GᬲPᓲD㽮j㻗Çᨌtἳâ㥆Û㘷f㳓ÁᶇàᒧZ㮮èᲕÙᳺsធNᡉJ㶎À
            @Override // com.google.android.ump.ConsentForm.OnConsentFormDismissedListener
            public final void onConsentFormDismissed(FormError formError) {
                C2461bLdHgwGPDj.m25798jtfZsNJMlC(this.f21221zyhKqkFVOX, i, formError);
            }
        };
        ConsentInformation consentInformation = this.f23390YbLdHgwGPDjtfZsN;
        if (consentInformation != null && consentInformation.getConsentStatus() == 3) {
            this.f23379EcrQTnpuWeUzy = true;
            UserMessagingPlatform.showPrivacyOptionsForm(this.f23387ixm, onConsentFormDismissedListener);
            return;
        }
        ConsentInformation consentInformation2 = this.f23390YbLdHgwGPDjtfZsN;
        if (consentInformation2 == null || !consentInformation2.isConsentFormAvailable()) {
            onConsentFormDismissedListener.onConsentFormDismissed(new FormError(1, "consent form not available"));
        } else {
            this.f23379EcrQTnpuWeUzy = true;
            UserMessagingPlatform.loadAndShowConsentFormIfRequired(this.f23387ixm, onConsentFormDismissedListener);
        }
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final AdSize m25810zyhKq() {
        int width = this.f23395oBRSAaY.getWidth();
        this.f23385RSAaYbLdHgwGP = width;
        if (width == 0) {
            if (Build.VERSION.SDK_INT < 30) {
                DisplayMetrics displayMetrics = new DisplayMetrics();
                this.f23387ixm.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
                this.f23385RSAaYbLdHgwGP = displayMetrics.widthPixels;
            } else {
                this.f23385RSAaYbLdHgwGP = this.f23387ixm.getWindowManager().getCurrentWindowMetrics().getBounds().width();
            }
        }
        return AdSize.m26385ixm(this.f23387ixm, (int) (this.f23385RSAaYbLdHgwGP / this.f23387ixm.getResources().getDisplayMetrics().density));
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public boolean m25811xm() {
        RewardedAd rewardedAd = this.f23388puWeUzyhK;
        if (rewardedAd == null) {
            return false;
        }
        rewardedAd.mo27766RSAaYb(true);
        this.f23388puWeUzyhK.mo27767ixm(this.f23394zyhKqkFVOX);
        this.f23388puWeUzyhK.mo27769oBRSAaY(this.f23387ixm, new OnUserEarnedRewardListener() { // from class: com.dev47apps.obsdroidcam.ᘩó㶤ÊḛÜኴÆᬱªጰº㚗Eᮺcㄭr㷞îᜡQ㷋ø㹲TᆕnᛸÌ㹛p㾓u㗕Wᦸõቫe㖪U㗽ÈᅽÉⳇÚၜzᰙû㭥y
            @Override // com.google.android.gms.ads.OnUserEarnedRewardListener
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
            public final void mo22814zyhKqkFVOX(RewardItem rewardItem) {
                this.f20966zyhKqkFVOX.f23381RSAaYb.obtainMessage(201, 4, 0).sendToTarget();
            }
        });
        return true;
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public void m25812OXoBRSAaYbL() {
        if (m25805DjtfZsNJMl()) {
            return;
        }
        RewardedAd.m27765EcrQTnpuWeUzy(this.f23387ixm, f23377ixm, this.f23384lCixm, this.f23383EcrQTnpuWeU);
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public void m25813zyhKqkFVOX(boolean z) {
        if (!z) {
            AdView adView = this.f23392jtfZsNJMlC;
            if (adView != null) {
                adView.setVisibility(8);
                return;
            }
            return;
        }
        if (this.f23379EcrQTnpuWeUzy || m25805DjtfZsNJMl()) {
            return;
        }
        if (this.f23392jtfZsNJMlC == null) {
            AdView adView2 = new AdView(this.f23387ixm);
            this.f23392jtfZsNJMlC = adView2;
            adView2.setAdUnitId(f23376DjtfZsNJMl);
            this.f23392jtfZsNJMlC.setAdSize(m25810zyhKq());
            this.f23395oBRSAaY.addView(this.f23392jtfZsNJMlC);
            this.f23392jtfZsNJMlC.m26409EcrQTnpuWeUzy(this.f23384lCixm);
        }
        this.f23392jtfZsNJMlC.setVisibility(0);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static /* synthetic */ void m25797zyhKqkFVOX(FormError formError) {
        UB.m18950qkFVOXoBRSAaY(MQgzfL.pGBIe + formError.getErrorCode());
        UB.m18950qkFVOXoBRSAaY(formError.getMessage());
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public void m25801DjtfZs() {
        long jMax;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j = 7200452 + jElapsedRealtime;
        long jM18822YbLdHgwGPDjtfZsN = Settings.m18822YbLdHgwGPDjtfZsN(this.f23387ixm, "rfHU");
        String str = NucPvexsjct.QQMzbeVXFMtb;
        if (jElapsedRealtime < jM18822YbLdHgwGPDjtfZsN) {
            jMax = 1800113 + jElapsedRealtime;
        } else {
            jMax = 1800113 + Math.max(jElapsedRealtime, Settings.m18822YbLdHgwGPDjtfZsN(this.f23387ixm, str));
        }
        Settings.m18815DjtfZsNJMl(this.f23387ixm, str, Math.min(jMax, j));
        Settings.m18815DjtfZsNJMl(this.f23387ixm, "rfHU", jElapsedRealtime);
    }
}
