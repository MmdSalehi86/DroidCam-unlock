package com.dev47apps.obsdroidcam;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.os.PowerManager;
import android.preference.CheckBoxPreference;
import android.preference.Preference;
import android.preference.PreferenceManager;
import android.view.MenuItem;
import android.widget.Toast;
import androidx.constraintlayout.core.WsgW.JmghxPSwNM;
import androidx.media3.exoplayer.source.usT.xcsxTCsNzokgj;
import com.applovin.shadow.okio.Segment;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public class Settings extends Activity {

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public static int[] f17728xb13f1487;

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public static final TreeMap f17729OXoBRS;

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public static int[] f17730zyhKq;

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public static int f17735YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public static int[] f17736sNJMlCixm;

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public static int[] f17739VOXoBRSAaYb;

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public static int f17740Cixm;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public SharedPreferencesOnSharedPreferenceChangeListenerC0893li f17742VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public String f17746EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public Settings f17749hKqkFVOX;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public static int[] f17731EcrQTnpuWeU = {1000, 1500, 2000, 2500, 3000, Sdk.SDKError.Reason.VUNGLE_OIT_CREATION_ERROR_VALUE, Sdk.SDKError.Reason.MEDIATION_ERROR_VALUE, 8000, 10000, 12000, 16000, 20000, 24000, 32000, 35000, 40000};

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public static int[] f17737Cixm = {24, 30, 48, 50, 60};

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public static int[] f17732XoBRSAaYbLdHgw = {1, 2, 3, 4, 5, 8, 10};

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public static int[] f17733eUzyhK = {90, 85, 80, 75, 70, 60, 50};

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public static int[] f17734OXoBRSAa = {2, 1, 0, 0};

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public static int[] f17738YbLdHgw = {5, 3, 1, 0};

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public PowerManager f17743RSAaY = null;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final C1515za f17747LdHgwGPDjtfZsNJM = new C1515za();

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final C1966sNJMlC f17748jtfZsNJMlC = new C1966sNJMlC(this);

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public boolean f17744zyhKqkFVO = false;

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public int f17741lCixm = 0;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public Preference.OnPreferenceClickListener f17745ZsNJMlCixm = new zyhKqkFVOX();

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.Settings$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public class zyhKqkFVOX implements Preference.OnPreferenceClickListener {
        public zyhKqkFVOX() {
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static /* synthetic */ void m18829zyhKqkFVOX(zyhKqkFVOX zyhkqkfvox, int i) {
            if (i != 1) {
                zyhkqkfvox.getClass();
                return;
            }
            ActivityManager activityManager = (ActivityManager) Settings.this.getSystemService("activity");
            if (activityManager == null || !activityManager.clearApplicationUserData()) {
                UB.m18950qkFVOXoBRSAaY("error clearing application data");
                Settings.this.f17748jtfZsNJMlC.m24275zyhKq(R.string.test_fail, 0, "Clearing app data failed :(", null);
            }
        }

        @Override // android.preference.Preference.OnPreferenceClickListener
        public boolean onPreferenceClick(Preference preference) {
            String key;
            if (preference == null || (key = preference.getKey()) == null) {
                return false;
            }
            if (key.equals("get_pro")) {
                Settings.this.f17749hKqkFVOX.setResult(8);
                Settings.this.f17749hKqkFVOX.finish();
            } else if (key.equals("camera_probe_link")) {
                InfoActivity.m17717DjtfZs(Settings.this.f17749hKqkFVOX, "https://play.google.com/store/apps/details?id=com.airbeat.device.inspector");
            } else if (key.equals("audio_test")) {
                Settings.this.m18828qkFVOXoBRSAaY();
            } else if (key.equals("bg_stream")) {
                if (Settings.this.f17742VOXoBRSAa.f19460lCixm.isChecked() && F4.m17423zyhKqkFVOX(Settings.this.f17749hKqkFVOX)) {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.fromParts("package", Settings.this.f17746EcrQTnpuWeUz, null));
                    try {
                        Settings.this.f17749hKqkFVOX.startActivityForResult(intent, 2);
                    } catch (Exception unused) {
                        Toast.makeText(Settings.this.f17749hKqkFVOX, R.string.e_phone_settings, 1).show();
                        Settings.this.f17742VOXoBRSAa.f19460lCixm.setChecked(false);
                    }
                }
            } else if (key.equals("bboo55")) {
                Settings settings = Settings.this;
                if (settings.f17743RSAaY == null) {
                    settings.f17743RSAaY = (PowerManager) settings.getSystemService("power");
                }
                if (Settings.this.f17743RSAaY != null) {
                    Intent intent2 = new Intent();
                    Settings settings2 = Settings.this;
                    if (settings2.f17744zyhKqkFVO || settings2.f17743RSAaY.isIgnoringBatteryOptimizations(settings2.f17746EcrQTnpuWeUz)) {
                        intent2.setAction("android.settings.IGNORE_BATTERY_OPTIMIZATION_SETTINGS");
                    } else {
                        intent2.setAction("android.settings.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS");
                        intent2.setData(Uri.parse("package:" + Settings.this.f17746EcrQTnpuWeUz));
                        Settings.this.f17744zyhKqkFVO = true;
                    }
                    try {
                        Settings.this.f17749hKqkFVOX.startActivityForResult(intent2, 1);
                    } catch (Exception unused2) {
                        Toast.makeText(Settings.this.f17749hKqkFVOX, R.string.e_phone_settings, 1).show();
                        Settings settings3 = Settings.this;
                        settings3.f17742VOXoBRSAa.f19464ZsNJMlCixm.setChecked(settings3.f17743RSAaY.isIgnoringBatteryOptimizations(settings3.f17746EcrQTnpuWeUz));
                    }
                }
            } else if (key.equals("set_ringer")) {
                if (Settings.this.f17742VOXoBRSAa.f19463zyhKqkFVO.isChecked()) {
                    Settings settings4 = Settings.this;
                    if (settings4.f17747LdHgwGPDjtfZsNJM.m22015ixm(settings4.f17749hKqkFVOX)) {
                        return true;
                    }
                    Settings settings5 = Settings.this;
                    if (settings5.f17747LdHgwGPDjtfZsNJM.f20409ixm == null) {
                        UB.m18950qkFVOXoBRSAaY("error getting NotificationManager service");
                        Toast.makeText(Settings.this.f17749hKqkFVOX, R.string.e_phone_settings, 0).show();
                        Settings.this.f17742VOXoBRSAa.f19463zyhKqkFVO.setChecked(false);
                        return true;
                    }
                    try {
                        settings5.f17749hKqkFVOX.startActivityForResult(new Intent("android.settings.NOTIFICATION_POLICY_ACCESS_SETTINGS"), 0);
                    } catch (Exception unused3) {
                        Toast.makeText(Settings.this.f17749hKqkFVOX, R.string.e_phone_settings, 1).show();
                        Settings.this.f17742VOXoBRSAa.f19463zyhKqkFVO.setChecked(false);
                    }
                }
            } else if (key.equals("reset_app")) {
                Settings.this.f17748jtfZsNJMlC.m24278zyhKqkFVOX(R.string.app_name, R.string.are_u_sure, new C1966sNJMlC.zyhKqkFVOX() { // from class: com.dev47apps.obsdroidcam.ji
                    @Override // com.dev47apps.obsdroidcam.C1966sNJMlC.zyhKqkFVOX
                    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
                    public final void mo19696zyhKqkFVOX(int i) {
                        Settings.zyhKqkFVOX.m18829zyhKqkFVOX(this.f19290zyhKqkFVOX, i);
                    }
                });
            } else if (key.equals("manage_consent")) {
                Settings.this.f17749hKqkFVOX.setResult(5);
                Settings.this.f17749hKqkFVOX.finish();
            } else if (key.equals("update_check")) {
                Settings settings6 = Settings.this;
                if (settings6.f17741lCixm <= 0 || !settings6.f17742VOXoBRSAa.f19462RSAaY) {
                    settings6.f17748jtfZsNJMlC.m24275zyhKq(R.string.app_name, 0, "No Updates Found", null);
                } else {
                    settings6.f17749hKqkFVOX.setResult(4);
                    Settings.this.f17749hKqkFVOX.finish();
                }
            }
            return true;
        }
    }

    static {
        TreeMap treeMap = new TreeMap();
        f17729OXoBRS = treeMap;
        treeMap.put(640, new Integer[]{1000, 1600, 1800, 2000});
        treeMap.put(960, new Integer[]{1600, 1800, 2000, 2400});
        treeMap.put(Integer.valueOf(Segment.SHARE_MINIMUM), new Integer[]{1800, 2000, 2400, 3200});
        Integer numValueOf = Integer.valueOf(Sdk.SDKError.Reason.VUNGLE_OIT_CREATION_ERROR_VALUE);
        treeMap.put(1280, new Integer[]{3000, numValueOf, 6000, 8000});
        treeMap.put(1920, new Integer[]{numValueOf, 6000, 8000, 12000});
        treeMap.put(2560, new Integer[]{8000, 12000, 14000, 16000});
        treeMap.put(3840, new Integer[]{12000, 16000, 20000, 25000});
        f17728xb13f1487 = new int[]{64, 96, 128, 160, 192};
        f17739VOXoBRSAaYb = new int[]{8000, 16000, 32000, 44100, 48000};
        f17736sNJMlCixm = new int[]{0, 45000, 60000, 90000, 120000, 180000, 300000};
        f17730zyhKq = new int[]{0, 5, 8, 10, 15, 20, 25, 30, 40, 50};
        f17735YbLdHgwGPDjtfZsN = 1;
        f17740Cixm = 2;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static boolean m18808EcrQTnpuWeUzy(Context context) {
        return m18814lCixm(context, "development_settings_enabled") == 1;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static int m18809DjtfZs(Context context, String str, int i) {
        try {
            return Integer.parseInt(PreferenceManager.getDefaultSharedPreferences(context).getString(str, ""));
        } catch (Exception unused) {
            return i;
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static boolean m18810RSAaYb(Context context) {
        return m18808EcrQTnpuWeUzy(context) && m18819ixm(context);
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static int m18811fZsNJMl(Context context, String str) {
        return PreferenceManager.getDefaultSharedPreferences(context).getInt(str, 0);
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public static boolean m18812EcrQTnpuWeU(int[] iArr, String str, String str2, boolean z, boolean z2) {
        int i = 0;
        while (i < iArr.length && ((m18823zyhKq(str2, iArr[i]) && z2) || (m18823zyhKq(str, iArr[i]) && z))) {
            i++;
        }
        return i == iArr.length;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static boolean m18813lCixm(Context context, String str, boolean z) {
        return PreferenceManager.getDefaultSharedPreferences(context).getBoolean(str, z);
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public static int m18814lCixm(Context context, String str) {
        return android.provider.Settings.Global.getInt(context.getContentResolver(), str, 0);
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public static void m18815DjtfZsNJMl(Context context, String str, long j) {
        PreferenceManager.getDefaultSharedPreferences(context).edit().putLong(str, j).apply();
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public static boolean m18816RSAaYbLdHgwGP(int[] iArr, String str, boolean z) {
        int i = 0;
        while (i < iArr.length && m18823zyhKq(str, iArr[i])) {
            i++;
        }
        return i == iArr.length && z;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static String m18817qkFVOXoB(Context context, String str, String str2) {
        String string = PreferenceManager.getDefaultSharedPreferences(context).getString(str, str2);
        return (string == null || string.isEmpty()) ? str2 : string;
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public static void m18818ixm(Context context, String str, String str2) {
        PreferenceManager.getDefaultSharedPreferences(context).edit().putString(str, str2).apply();
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static void m18820puWeUzyhK(Context context) {
        SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(context).edit();
        editorEdit.putBoolean("bg_restarts", false);
        editorEdit.putBoolean("set_ringer", false);
        editorEdit.putBoolean("fps_boost", false);
        editorEdit.putBoolean("mxcx0", false);
        editorEdit.putBoolean("save_cam_params", false);
        editorEdit.putLong("update_time", 0L);
        editorEdit.putLong("a_time", 0L);
        editorEdit.apply();
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static boolean m18821zyhKqkFVOX(Context context, boolean z) {
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
        if (defaultSharedPreferences.getInt("IABTCF_gdprApplies", 0) == 0) {
            return true;
        }
        String string = defaultSharedPreferences.getString("IABTCF_VendorLegitimateInterests", "");
        String string2 = defaultSharedPreferences.getString("IABTCF_PurposeLegitimateInterests", "");
        String string3 = defaultSharedPreferences.getString("IABTCF_VendorConsents", "");
        String string4 = defaultSharedPreferences.getString("IABTCF_PurposeConsents", "");
        boolean zM18823zyhKq = m18823zyhKq(string, 755);
        boolean zM18823zyhKq2 = m18823zyhKq(string3, 755);
        return m18816RSAaYbLdHgwGP(z ? new int[]{1, 3, 4} : new int[]{1}, string4, zM18823zyhKq2) && m18812EcrQTnpuWeU(new int[]{2, 7, 9, 10}, string4, string2, zM18823zyhKq2, zM18823zyhKq);
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static long m18822YbLdHgwGPDjtfZsN(Context context, String str) {
        return PreferenceManager.getDefaultSharedPreferences(context).getLong(str, 0L);
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public static boolean m18823zyhKq(String str, int i) {
        return str.length() >= i && str.charAt(i - 1) == '1';
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static Integer[] m18824jtfZsNJMlC(int i) {
        TreeMap treeMap = f17729OXoBRS;
        Map.Entry entryFloorEntry = treeMap.floorEntry(Integer.valueOf(i));
        Map.Entry entryCeilingEntry = treeMap.ceilingEntry(Integer.valueOf(i));
        if (entryFloorEntry == null || entryCeilingEntry == null) {
            if (entryCeilingEntry != null) {
                return (Integer[]) entryCeilingEntry.getValue();
            }
            return entryFloorEntry != null ? (Integer[]) entryFloorEntry.getValue() : (Integer[]) treeMap.get(1280);
        }
        int iM18941EcrQTnpuWeUzy = UB.m18941EcrQTnpuWeUzy(i, ((Integer) entryFloorEntry.getKey()).intValue());
        int iM18941EcrQTnpuWeUzy2 = UB.m18941EcrQTnpuWeUzy(i, ((Integer) entryCeilingEntry.getKey()).intValue());
        UB.m18949jtfZsNJMlC("width", Integer.valueOf(i), "lo=" + entryFloorEntry.getKey(), "hi=" + entryCeilingEntry.getKey(), "return", (Integer) (iM18941EcrQTnpuWeUzy < iM18941EcrQTnpuWeUzy2 ? entryFloorEntry.getKey() : entryCeilingEntry.getKey()));
        return iM18941EcrQTnpuWeUzy < iM18941EcrQTnpuWeUzy2 ? (Integer[]) entryFloorEntry.getValue() : (Integer[]) entryCeilingEntry.getValue();
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public static void m18825OXoBRSAaYbL(Context context, String str, int i) {
        PreferenceManager.getDefaultSharedPreferences(context).edit().putInt(str, i).apply();
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public static void m18826zyhKqkFVOX(Context context, String str, boolean z) {
        PreferenceManager.getDefaultSharedPreferences(context).edit().putBoolean(str, z).apply();
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static void m18827oBRSAaY(Context context, long j) {
        SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(context).edit();
        editorEdit.putLong("update_time", j);
        editorEdit.putBoolean("iiiL", true);
        editorEdit.putBoolean("mxcx0", true);
        editorEdit.putBoolean("save_cam_params", true);
        editorEdit.apply();
    }

    @Override // android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        SharedPreferencesOnSharedPreferenceChangeListenerC0893li sharedPreferencesOnSharedPreferenceChangeListenerC0893li;
        CheckBoxPreference checkBoxPreference;
        CheckBoxPreference checkBoxPreference2;
        super.onActivityResult(i, i2, intent);
        if (i == 0) {
            SharedPreferencesOnSharedPreferenceChangeListenerC0893li sharedPreferencesOnSharedPreferenceChangeListenerC0893li2 = this.f17742VOXoBRSAa;
            if (sharedPreferencesOnSharedPreferenceChangeListenerC0893li2 == null || (checkBoxPreference2 = sharedPreferencesOnSharedPreferenceChangeListenerC0893li2.f19463zyhKqkFVO) == null) {
                return;
            }
            checkBoxPreference2.setChecked(this.f17747LdHgwGPDjtfZsNJM.m22015ixm(this));
            return;
        }
        if (i != 1) {
            if (i != 2 || (sharedPreferencesOnSharedPreferenceChangeListenerC0893li = this.f17742VOXoBRSAa) == null || (checkBoxPreference = sharedPreferencesOnSharedPreferenceChangeListenerC0893li.f19460lCixm) == null) {
                return;
            }
            checkBoxPreference.setChecked(true ^ F4.m17423zyhKqkFVOX(this));
            return;
        }
        SharedPreferencesOnSharedPreferenceChangeListenerC0893li sharedPreferencesOnSharedPreferenceChangeListenerC0893li3 = this.f17742VOXoBRSAa;
        if (sharedPreferencesOnSharedPreferenceChangeListenerC0893li3 == null || sharedPreferencesOnSharedPreferenceChangeListenerC0893li3.f19464ZsNJMlCixm == null) {
            return;
        }
        if (this.f17743RSAaY == null) {
            this.f17743RSAaY = (PowerManager) getSystemService("power");
        }
        PowerManager powerManager = this.f17743RSAaY;
        if (powerManager != null) {
            this.f17742VOXoBRSAa.f19464ZsNJMlCixm.setChecked(powerManager.isIgnoringBatteryOptimizations(this.f17746EcrQTnpuWeUz));
        }
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        finish();
        return true;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public void m18828qkFVOXoBRSAaY() {
        int iM24484jtfZsNJMlC = C2033QTnpuWeUzyhK.m24484jtfZsNJMlC(C2033QTnpuWeUzyhK.f22336puWeUzyhK[m18809DjtfZs(this.f17749hKqkFVOX, "audio_source", 0)], f17739VOXoBRSAaYb[m18809DjtfZs(this.f17749hKqkFVOX, "audio_sample_rate", 3)], m18809DjtfZs(this.f17749hKqkFVOX, "chnnnnlz", 0) + 1, m18813lCixm(this.f17749hKqkFVOX, "audio_agc", false));
        StringBuilder sb = new StringBuilder();
        if (iM24484jtfZsNJMlC == 0) {
            sb.append(this.f17749hKqkFVOX.getString(R.string.test_pass));
        } else {
            sb.append(this.f17749hKqkFVOX.getString(R.string.test_fail));
            sb.append(" - ");
            if (iM24484jtfZsNJMlC == C2033QTnpuWeUzyhK.f22335lCixm) {
                sb.append(this.f17749hKqkFVOX.getString(R.string.audio_agc));
            } else {
                sb.append(this.f17749hKqkFVOX.getString(R.string.try_other_inputs));
            }
        }
        this.f17748jtfZsNJMlC.m24275zyhKq(R.string.app_name, 0, sb.toString(), null);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static boolean m18819ixm(Context context) {
        return m18814lCixm(context, JmghxPSwNM.jOOEoTcixKceU) == 1;
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        boolean z;
        super.onCreate(bundle);
        this.f17749hKqkFVOX = this;
        this.f17741lCixm = getIntent().getIntExtra(xcsxTCsNzokgj.ultA, 0);
        this.f17746EcrQTnpuWeUz = getPackageName();
        SharedPreferencesOnSharedPreferenceChangeListenerC0893li sharedPreferencesOnSharedPreferenceChangeListenerC0893li = new SharedPreferencesOnSharedPreferenceChangeListenerC0893li();
        this.f17742VOXoBRSAa = sharedPreferencesOnSharedPreferenceChangeListenerC0893li;
        sharedPreferencesOnSharedPreferenceChangeListenerC0893li.f19465EcrQTnpuWeUz = getIntent().hasExtra("dev47apps:obsdroidcam:ctl1");
        this.f17742VOXoBRSAa.f19461VOXoBRSAa = m18813lCixm(this, "manage_consent", false);
        SharedPreferencesOnSharedPreferenceChangeListenerC0893li sharedPreferencesOnSharedPreferenceChangeListenerC0893li2 = this.f17742VOXoBRSAa;
        int i = this.f17741lCixm;
        if (i > 0 && i < m18811fZsNJMl(this, "avp8242")) {
            z = true;
        } else {
            z = false;
        }
        sharedPreferencesOnSharedPreferenceChangeListenerC0893li2.f19462RSAaY = z;
        if (getActionBar() != null) {
            getActionBar().setDisplayHomeAsUpEnabled(true);
        }
        try {
            getFragmentManager().beginTransaction().replace(android.R.id.content, this.f17742VOXoBRSAa).commit();
        } catch (Exception e) {
            UB.m18950qkFVOXoBRSAaY("error! " + e.toString());
        }
    }
}
