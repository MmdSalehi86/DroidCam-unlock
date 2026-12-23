package com.google.android.gms.common.internal;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.Log;
import androidx.collection.SimpleArrayMap;
import androidx.core.os.ConfigurationCompat;
import androidx.media3.extractor.mp4.HYC.SpZuYIVeht;
import com.google.android.gms.base.R;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.android.gms.common.util.DeviceProperties;
import com.google.android.gms.common.wrappers.Wrappers;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class zac {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static Locale f25796EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final SimpleArrayMap f25797zyhKqkFVOX = new SimpleArrayMap();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static String m28590EcrQTnpuWeUzy(Context context, int i) {
        Resources resources = context.getResources();
        if (i == 1) {
            return resources.getString(R.string.common_google_play_services_install_button);
        }
        if (i != 2) {
            return i != 3 ? resources.getString(android.R.string.ok) : resources.getString(R.string.common_google_play_services_enable_button);
        }
        return resources.getString(R.string.common_google_play_services_update_button);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static String m28591RSAaYb(Context context, int i) {
        return (i == 6 || i == 19) ? m28596qkFVOXoBRSAaY(context, "common_google_play_services_resolution_required_text", m28594zyhKqkFVOX(context)) : m28592ixm(context, i);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static String m28592ixm(Context context, int i) {
        Resources resources = context.getResources();
        String strM28594zyhKqkFVOX = m28594zyhKqkFVOX(context);
        if (i == 1) {
            return resources.getString(R.string.common_google_play_services_install_text, strM28594zyhKqkFVOX);
        }
        if (i == 2) {
            return DeviceProperties.m28756qkFVOXoBRSAaY(context) ? resources.getString(R.string.common_google_play_services_wear_update_text) : resources.getString(R.string.common_google_play_services_update_text, strM28594zyhKqkFVOX);
        }
        if (i == 3) {
            return resources.getString(R.string.common_google_play_services_enable_text, strM28594zyhKqkFVOX);
        }
        if (i == 5) {
            return m28596qkFVOXoBRSAaY(context, "common_google_play_services_invalid_account_text", strM28594zyhKqkFVOX);
        }
        if (i == 7) {
            return m28596qkFVOXoBRSAaY(context, "common_google_play_services_network_error_text", strM28594zyhKqkFVOX);
        }
        if (i == 9) {
            return resources.getString(R.string.common_google_play_services_unsupported_text, strM28594zyhKqkFVOX);
        }
        if (i == 20) {
            return m28596qkFVOXoBRSAaY(context, "common_google_play_services_restricted_profile_text", strM28594zyhKqkFVOX);
        }
        switch (i) {
            case 16:
                return m28596qkFVOXoBRSAaY(context, "common_google_play_services_api_unavailable_text", strM28594zyhKqkFVOX);
            case 17:
                return m28596qkFVOXoBRSAaY(context, "common_google_play_services_sign_in_failed_text", strM28594zyhKqkFVOX);
            case 18:
                return resources.getString(R.string.common_google_play_services_updating_text, strM28594zyhKqkFVOX);
            default:
                return resources.getString(com.google.android.gms.common.R.string.common_google_play_services_unknown_issue, strM28594zyhKqkFVOX);
        }
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static String m28593puWeUzyhK(Context context, String str) {
        SimpleArrayMap simpleArrayMap = f25797zyhKqkFVOX;
        synchronized (simpleArrayMap) {
            try {
                Locale localeM4554RSAaYb = ConfigurationCompat.m4543zyhKqkFVOX(context.getResources().getConfiguration()).m4554RSAaYb(0);
                if (!localeM4554RSAaYb.equals(f25796EcrQTnpuWeUzy)) {
                    simpleArrayMap.clear();
                    f25796EcrQTnpuWeUzy = localeM4554RSAaYb;
                }
                String str2 = (String) simpleArrayMap.get(str);
                if (str2 != null) {
                    return str2;
                }
                Resources resourcesM27858jtfZsNJMlC = GooglePlayServicesUtil.m27858jtfZsNJMlC(context);
                if (resourcesM27858jtfZsNJMlC == null) {
                    return null;
                }
                int identifier = resourcesM27858jtfZsNJMlC.getIdentifier(str, "string", "com.google.android.gms");
                if (identifier == 0) {
                    Log.w("GoogleApiAvailability", "Missing resource: " + str);
                    return null;
                }
                String string = resourcesM27858jtfZsNJMlC.getString(identifier);
                if (!TextUtils.isEmpty(string)) {
                    simpleArrayMap.put(str, string);
                    return string;
                }
                Log.w("GoogleApiAvailability", "Got empty resource: " + str);
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static String m28594zyhKqkFVOX(Context context) {
        String packageName = context.getPackageName();
        try {
            return Wrappers.m28797zyhKqkFVOX(context).m28790RSAaYb(packageName).toString();
        } catch (PackageManager.NameNotFoundException | NullPointerException unused) {
            String str = context.getApplicationInfo().name;
            return TextUtils.isEmpty(str) ? packageName : str;
        }
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static String m28596qkFVOXoBRSAaY(Context context, String str, String str2) {
        Resources resources = context.getResources();
        String strM28593puWeUzyhK = m28593puWeUzyhK(context, str);
        if (strM28593puWeUzyhK == null) {
            strM28593puWeUzyhK = resources.getString(com.google.android.gms.common.R.string.common_google_play_services_unknown_issue);
        }
        return String.format(resources.getConfiguration().locale, strM28593puWeUzyhK, str2);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static String m28597oBRSAaY(Context context, int i) {
        String strM28593puWeUzyhK = i == 6 ? m28593puWeUzyhK(context, "common_google_play_services_resolution_required_title") : m28595jtfZsNJMlC(context, i);
        return strM28593puWeUzyhK == null ? context.getResources().getString(R.string.common_google_play_services_notification_ticker) : strM28593puWeUzyhK;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static String m28595jtfZsNJMlC(Context context, int i) {
        Resources resources = context.getResources();
        switch (i) {
            case 1:
                return resources.getString(R.string.common_google_play_services_install_title);
            case 2:
                return resources.getString(R.string.common_google_play_services_update_title);
            case 3:
                return resources.getString(R.string.common_google_play_services_enable_title);
            case 4:
            case 6:
            case 18:
                return null;
            case 5:
                Log.e("GoogleApiAvailability", "An invalid account was specified when connecting. Please provide a valid account.");
                return m28593puWeUzyhK(context, "common_google_play_services_invalid_account_title");
            case 7:
                Log.e("GoogleApiAvailability", "Network error occurred. Please retry request later.");
                return m28593puWeUzyhK(context, SpZuYIVeht.RUJthFDsmO);
            case 8:
                Log.e("GoogleApiAvailability", "Internal error occurred. Please see logs for detailed information");
                return null;
            case 9:
                Log.e("GoogleApiAvailability", "Google Play services is invalid. Cannot recover.");
                return null;
            case 10:
                Log.e("GoogleApiAvailability", "Developer error occurred. Please see logs for detailed information");
                return null;
            case 11:
                Log.e("GoogleApiAvailability", "The application is not licensed to the user.");
                return null;
            case 12:
            case 13:
            case 14:
            case 15:
            case 19:
            default:
                Log.e("GoogleApiAvailability", "Unexpected error code " + i);
                return null;
            case 16:
                Log.e("GoogleApiAvailability", "One of the API components you attempted to connect to is not available.");
                return null;
            case 17:
                Log.e("GoogleApiAvailability", "The specified account could not be signed in.");
                return m28593puWeUzyhK(context, "common_google_play_services_sign_in_failed_title");
            case 20:
                Log.e("GoogleApiAvailability", "The current user profile is restricted and could not use authenticated features.");
                return m28593puWeUzyhK(context, "common_google_play_services_restricted_profile_title");
        }
    }
}
