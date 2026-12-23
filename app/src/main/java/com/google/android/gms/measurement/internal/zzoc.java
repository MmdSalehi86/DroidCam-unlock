package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.media3.extractor.mp4.HYC.SpZuYIVeht;
import com.dev47apps.obsdroidcam.TnpuWeUzyhK;
import com.google.android.gms.common.internal.Preconditions;
import com.iab.omid.library.inmobi.processor.kw.xBrkh;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class zzoc {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Map f48720zyhKqkFVOX;

    public zzoc(Map map) {
        HashMap map2 = new HashMap();
        this.f48720zyhKqkFVOX = map2;
        map2.putAll(map);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzoc) {
            return m45395zyhKqkFVOX().equalsIgnoreCase(((zzoc) obj).m45395zyhKqkFVOX());
        }
        return false;
    }

    public final int hashCode() {
        return m45395zyhKqkFVOX().hashCode();
    }

    public final String toString() {
        return m45395zyhKqkFVOX();
    }

    /* JADX WARN: Code duplicated, block: B:15:0x004e  */
    /* JADX WARN: Code duplicated, block: B:17:0x005a  */
    /* JADX WARN: Code duplicated, block: B:19:0x0064  */
    /* JADX WARN: Code duplicated, block: B:21:0x0069  */
    /* JADX WARN: Code duplicated, block: B:24:0x0071  */
    /* JADX WARN: Code duplicated, block: B:26:0x008b  */
    /* JADX WARN: Code duplicated, block: B:27:0x008d  */
    /* JADX WARN: Code duplicated, block: B:33:0x00af  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:41:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:44:0x00da  */
    /* JADX WARN: Instruction removed from duplicated block: B:24:0x0071, please report this as an issue */
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Bundle m45392EcrQTnpuWeUzy() {
        Map map;
        Bundle bundle;
        String str;
        String str2;
        zzfw zzfwVar = zzfx.f47989DjtfZsNJ;
        if (((Boolean) zzfwVar.m44837EcrQTnpuWeUzy(null)).booleanValue()) {
            Map map2 = this.f48720zyhKqkFVOX;
            if ("1".equals(map2.get("gdprApplies")) && "1".equals(map2.get("EnableAdvertiserConsentMode"))) {
                if (((Boolean) zzfwVar.m44837EcrQTnpuWeUzy(null)).booleanValue()) {
                    return m45396jtfZsNJMlC();
                }
                map = this.f48720zyhKqkFVOX;
                if (map.get("Version") == null) {
                    return m45396jtfZsNJMlC();
                }
                if (m45397qkFVOXoBRSAaY() >= 0) {
                    bundle = new Bundle();
                    String str3 = zzjj.AD_STORAGE.f48362hKqkFVOX;
                    if (true != Objects.equals(map.get("AuthorizePurpose1"), "1")) {
                        str = "denied";
                    } else {
                        str = "granted";
                    }
                    bundle.putString(str3, str);
                    String str4 = zzjj.AD_PERSONALIZATION.f48362hKqkFVOX;
                    if (Objects.equals(map.get("AuthorizePurpose3"), "1") || !Objects.equals(map.get("AuthorizePurpose4"), "1")) {
                        str2 = "denied";
                    } else {
                        str2 = "granted";
                    }
                    bundle.putString(str4, str2);
                    if (m45397qkFVOXoBRSAaY() >= 4) {
                        bundle.putString(zzjj.AD_USER_DATA.f48362hKqkFVOX, (Objects.equals(map.get("AuthorizePurpose1"), "1") || !Objects.equals(map.get("AuthorizePurpose7"), "1")) ? "denied" : "granted");
                    }
                    return bundle;
                }
            }
        } else {
            Map map3 = this.f48720zyhKqkFVOX;
            if ("1".equals(map3.get("GoogleConsent")) && "1".equals(map3.get("gdprApplies")) && "1".equals(map3.get("EnableAdvertiserConsentMode"))) {
                if (((Boolean) zzfwVar.m44837EcrQTnpuWeUzy(null)).booleanValue()) {
                    return m45396jtfZsNJMlC();
                }
                map = this.f48720zyhKqkFVOX;
                if (map.get("Version") == null) {
                    return m45396jtfZsNJMlC();
                }
                if (m45397qkFVOXoBRSAaY() >= 0) {
                    bundle = new Bundle();
                    String str5 = zzjj.AD_STORAGE.f48362hKqkFVOX;
                    if (true != Objects.equals(map.get("AuthorizePurpose1"), "1")) {
                        str = "denied";
                    } else {
                        str = "granted";
                    }
                    bundle.putString(str5, str);
                    String str6 = zzjj.AD_PERSONALIZATION.f48362hKqkFVOX;
                    if (Objects.equals(map.get("AuthorizePurpose3"), "1")) {
                        str2 = "denied";
                    } else {
                        str2 = "denied";
                    }
                    bundle.putString(str6, str2);
                    if (m45397qkFVOXoBRSAaY() >= 4) {
                        bundle.putString(zzjj.AD_USER_DATA.f48362hKqkFVOX, (Objects.equals(map.get("AuthorizePurpose1"), "1") || !Objects.equals(map.get("AuthorizePurpose7"), "1")) ? "denied" : "granted");
                    }
                    return bundle;
                }
            }
        }
        return Bundle.EMPTY;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final String m45393RSAaYb(zzoc zzocVar) {
        Map map = zzocVar.f48720zyhKqkFVOX;
        String str = (map.isEmpty() || ((String) map.get("Version")) != null) ? "0" : "1";
        Bundle bundleM45392EcrQTnpuWeUzy = m45392EcrQTnpuWeUzy();
        Bundle bundleM45392EcrQTnpuWeUzy2 = zzocVar.m45392EcrQTnpuWeUzy();
        return str.concat((bundleM45392EcrQTnpuWeUzy.size() == bundleM45392EcrQTnpuWeUzy2.size() && Objects.equals(bundleM45392EcrQTnpuWeUzy.getString("ad_storage"), bundleM45392EcrQTnpuWeUzy2.getString("ad_storage")) && Objects.equals(bundleM45392EcrQTnpuWeUzy.getString("ad_personalization"), bundleM45392EcrQTnpuWeUzy2.getString("ad_personalization")) && Objects.equals(bundleM45392EcrQTnpuWeUzy.getString("ad_user_data"), bundleM45392EcrQTnpuWeUzy2.getString("ad_user_data"))) ? "0" : "1");
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final String m45394ixm() {
        String str = (String) this.f48720zyhKqkFVOX.get("PurposeDiagnostics");
        return TextUtils.isEmpty(str) ? "200000" : str;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final String m45395zyhKqkFVOX() {
        StringBuilder sb = new StringBuilder();
        TnpuWeUzyhK tnpuWeUzyhK = zzoe.f48726zyhKqkFVOX;
        int size = tnpuWeUzyhK.size();
        for (int i = 0; i < size; i++) {
            String str = (String) tnpuWeUzyhK.get(i);
            Map map = this.f48720zyhKqkFVOX;
            if (map.containsKey(str)) {
                if (sb.length() > 0) {
                    sb.append(";");
                }
                sb.append(str);
                sb.append("=");
                sb.append((String) map.get(str));
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final Bundle m45396jtfZsNJMlC() {
        int iM45397qkFVOXoBRSAaY;
        Map map = this.f48720zyhKqkFVOX;
        if ("1".equals(map.get("GoogleConsent")) && (iM45397qkFVOXoBRSAaY = m45397qkFVOXoBRSAaY()) >= 0) {
            String str = (String) map.get("PurposeConsents");
            if (!TextUtils.isEmpty(str)) {
                Bundle bundle = new Bundle();
                String str2 = "denied";
                if (str.length() > 0) {
                    bundle.putString(zzjj.AD_STORAGE.f48362hKqkFVOX, str.charAt(0) == '1' ? "granted" : "denied");
                }
                if (str.length() > 3) {
                    bundle.putString(zzjj.AD_PERSONALIZATION.f48362hKqkFVOX, (str.charAt(2) == '1' && str.charAt(3) == '1') ? "granted" : "denied");
                }
                if (str.length() > 6 && iM45397qkFVOXoBRSAaY >= 4) {
                    String str3 = zzjj.AD_USER_DATA.f48362hKqkFVOX;
                    if (str.charAt(0) == '1' && str.charAt(6) == '1') {
                        str2 = "granted";
                    }
                    bundle.putString(str3, str2);
                }
                return bundle;
            }
        }
        return Bundle.EMPTY;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final int m45397qkFVOXoBRSAaY() {
        try {
            String str = (String) this.f48720zyhKqkFVOX.get(SpZuYIVeht.lonYxww);
            if (TextUtils.isEmpty(str)) {
                return -1;
            }
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            return -1;
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final String m45398oBRSAaY() {
        StringBuilder sb = new StringBuilder();
        sb.append("1");
        int i = -1;
        try {
            String str = (String) this.f48720zyhKqkFVOX.get("CmpSdkID");
            if (!TextUtils.isEmpty(str)) {
                i = Integer.parseInt(str);
            }
        } catch (NumberFormatException unused) {
        }
        if (i < 0 || i > 4095) {
            sb.append(xBrkh.XGYaQShxJWJSSuK);
        } else {
            sb.append("0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt(i >> 6));
            sb.append("0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt(i & 63));
        }
        int iM45397qkFVOXoBRSAaY = m45397qkFVOXoBRSAaY();
        if (iM45397qkFVOXoBRSAaY < 0 || iM45397qkFVOXoBRSAaY > 63) {
            sb.append(SpZuYIVeht.xgRFmwBD);
        } else {
            sb.append("0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt(iM45397qkFVOXoBRSAaY));
        }
        Preconditions.m28487zyhKqkFVOX(true);
        Map map = this.f48720zyhKqkFVOX;
        int i2 = true != "1".equals(map.get("gdprApplies")) ? 0 : 2;
        boolean zEquals = "1".equals(map.get("EnableAdvertiserConsentMode"));
        int i3 = i2 | 4;
        if (zEquals) {
            i3 = i2 | 12;
        }
        sb.append("0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt(i3));
        return sb.toString();
    }
}
