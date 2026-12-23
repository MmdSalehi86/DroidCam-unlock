package com.google.android.gms.ads.internal;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.ads.internal.client.zzft;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.ads.internal.util.zzac;
import com.google.android.gms.common.wrappers.Wrappers;
import com.google.android.gms.internal.ads.zzbkc;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes2.dex */
final class zzr {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final String f24628EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public String f24629RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Map f24630ixm = new TreeMap();

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Context f24631zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final String f24632jtfZsNJMlC;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public String f24633oBRSAaY;

    public zzr(Context context, String str) {
        String strConcat;
        this.f24631zyhKqkFVOX = context.getApplicationContext();
        this.f24628EcrQTnpuWeUzy = str;
        String packageName = context.getPackageName();
        try {
            String str2 = Wrappers.m28797zyhKqkFVOX(context).m28794jtfZsNJMlC(context.getPackageName(), 0).versionName;
            StringBuilder sb = new StringBuilder(String.valueOf(packageName).length() + 1 + String.valueOf(str2).length());
            sb.append(packageName);
            sb.append("-");
            sb.append(str2);
            strConcat = sb.toString();
        } catch (PackageManager.NameNotFoundException e) {
            int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("Unable to get package version name for reporting", e);
            strConcat = String.valueOf(packageName).concat("-missing");
        }
        this.f24632jtfZsNJMlC = strConcat;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final String m27379EcrQTnpuWeUzy() {
        return this.f24629RSAaYb;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final String m27380RSAaYb() {
        return this.f24632jtfZsNJMlC;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final String m27381ixm() {
        return this.f24628EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final String m27382zyhKqkFVOX() {
        return this.f24633oBRSAaY;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final void m27383jtfZsNJMlC(com.google.android.gms.ads.internal.client.zzm zzmVar, VersionInfoParcel versionInfoParcel) {
        zzft zzftVar = zzmVar.f24151EcrQTnpuWeU;
        if (zzftVar != null) {
            this.f24629RSAaYb = zzftVar.f24137hKqkFVOX;
        }
        Bundle bundle = zzmVar.f24157eUzyhK;
        Bundle bundle2 = bundle != null ? bundle.getBundle(AdMobAdapter.class.getName()) : null;
        if (bundle2 == null) {
            return;
        }
        String str = (String) zzbkc.f30470ixm.m31482oBRSAaY();
        for (String str2 : bundle2.keySet()) {
            if (str.equals(str2)) {
                this.f24633oBRSAaY = bundle2.getString(str2);
            } else if (str2.startsWith("csa_")) {
                this.f24630ixm.put(str2.substring(4), bundle2.getString(str2));
            }
        }
        Map map = this.f24630ixm;
        map.put("SDKVersion", versionInfoParcel.f24340hKqkFVOX);
        if (((Boolean) zzbkc.f30471zyhKqkFVOX.m31482oBRSAaY()).booleanValue()) {
            Bundle bundleM27081EcrQTnpuWeUzy = zzac.m27081EcrQTnpuWeUzy(this.f24631zyhKqkFVOX, (String) zzbkc.f30468EcrQTnpuWeUzy.m31482oBRSAaY());
            for (String str3 : bundleM27081EcrQTnpuWeUzy.keySet()) {
                map.put(str3, bundleM27081EcrQTnpuWeUzy.get(str3).toString());
            }
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final Map m27384oBRSAaY() {
        return this.f24630ixm;
    }
}
