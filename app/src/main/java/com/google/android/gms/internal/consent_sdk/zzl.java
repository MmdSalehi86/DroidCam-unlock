package com.google.android.gms.internal.consent_sdk;

import android.app.Application;
import android.content.Context;
import android.util.Log;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zzl {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Context f45712EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzam f45713zyhKqkFVOX;

    public zzl(Application application, zzam zzamVar) {
        this.f45713zyhKqkFVOX = zzamVar;
        this.f45712EcrQTnpuWeUzy = application.getApplicationContext();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m41751zyhKqkFVOX(Map map) {
        String str;
        String str2;
        zzam zzamVar = this.f45713zyhKqkFVOX;
        if (zzamVar.m41506RSAaYb()) {
            zzamVar.m41505EcrQTnpuWeUzy(this.f45712EcrQTnpuWeUzy);
            Integer num = (Integer) map.get("IABTCF_gdprApplies");
            HashMap map2 = new HashMap();
            for (String str3 : map.keySet()) {
                if (!str3.equals("IABTCF_gdprApplies")) {
                    switch (str3.hashCode()) {
                        case -1926457382:
                            if (str3.equals("UMP_CoMoAdPersonalizationPurposeConsentStatus")) {
                                str = "google_analytics_default_allow_ad_personalization_signals";
                                str2 = "AD_PERSONALIZATION";
                            }
                            break;
                        case -142866440:
                            if (str3.equals("UMP_CoMoAnalyticsStoragePurposeConsentStatus")) {
                                str = "google_analytics_default_allow_analytics_storage";
                                str2 = "ANALYTICS_STORAGE";
                            }
                            break;
                        case 1068702385:
                            if (str3.equals("UMP_CoMoAdStoragePurposeConsentStatus")) {
                                str = "google_analytics_default_allow_ad_storage";
                                str2 = "AD_STORAGE";
                            }
                            break;
                        case 1479307131:
                            if (str3.equals("UMP_CoMoAdUserDataPurposeConsentStatus")) {
                                str = "google_analytics_default_allow_ad_user_data";
                                str2 = "AD_USER_DATA";
                            }
                            break;
                        default:
                            continue;
                    }
                    int iIntValue = ((Integer) map.get(str3)).intValue();
                    if (iIntValue != -1) {
                        if (iIntValue == 1) {
                            map2.put(str2, "GRANTED");
                        } else if (iIntValue == 2) {
                            map2.put(str2, "DENIED");
                        } else if (iIntValue != 4) {
                            if (iIntValue != 5) {
                                Log.w("UserMessagingPlatform", "Invalid CoMo consent status: " + iIntValue);
                            } else {
                                Object objM41508zyhKqkFVOX = zzamVar.m41508zyhKqkFVOX(str);
                                if (objM41508zyhKqkFVOX == null) {
                                    Log.w("UserMessagingPlatform", "No default metadata");
                                } else if (objM41508zyhKqkFVOX instanceof Boolean) {
                                    map2.put(str2, true != ((Boolean) objM41508zyhKqkFVOX).booleanValue() ? "DENIED" : "GRANTED");
                                } else if ((objM41508zyhKqkFVOX instanceof String) && objM41508zyhKqkFVOX.equals("eu_consent_policy") && ((str2.equals("AD_PERSONALIZATION") || str2.equals("AD_USER_DATA")) && num != null)) {
                                    map2.put(str2, num.intValue() == 1 ? "DENIED" : "GRANTED");
                                } else {
                                    Log.w("UserMessagingPlatform", "Failed to get the default eu_consent_policy value.");
                                }
                            }
                        }
                    }
                }
            }
            zzamVar.m41507ixm(map2);
        }
    }
}
