package com.google.android.gms.internal.consent_sdk;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcv {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final zzdw f45623RSAaYb = zzdw.m41628zyhKqkFVOX("UMP_CoMoAdStoragePurposeConsentStatus", "UMP_CoMoAdUserDataPurposeConsentStatus", "UMP_CoMoAdPersonalizationPurposeConsentStatus", "UMP_CoMoAnalyticsStoragePurposeConsentStatus", "IABTCF_gdprApplies");

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Context f45624EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Map f45626zyhKqkFVOX = new HashMap();

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Map f45625ixm = new HashMap();

    public zzcv(Context context) {
        this.f45624EcrQTnpuWeUzy = context;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Map m41589EcrQTnpuWeUzy() {
        return this.f45626zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m41590RSAaYb() {
        this.f45626zyhKqkFVOX.clear();
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m41591ixm() {
        Iterator it = this.f45625ixm.values().iterator();
        while (it.hasNext()) {
            ((SharedPreferences.Editor) it.next()).commit();
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final SharedPreferences.Editor m41592jtfZsNJMlC(String str) {
        Map map = this.f45625ixm;
        if (!map.containsKey(str)) {
            map.put(str, this.f45624EcrQTnpuWeUzy.getSharedPreferences(str, 0).edit());
        }
        return (SharedPreferences.Editor) map.get(str);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final boolean m41593oBRSAaY(String str, Object obj) {
        zzcu zzcuVarM41595zyhKqkFVOX = zzcw.m41595zyhKqkFVOX(this.f45624EcrQTnpuWeUzy, str);
        if (zzcuVarM41595zyhKqkFVOX == null) {
            return false;
        }
        SharedPreferences.Editor editorM41592jtfZsNJMlC = m41592jtfZsNJMlC(zzcuVarM41595zyhKqkFVOX.f45622zyhKqkFVOX);
        if (obj instanceof Integer) {
            Integer num = (Integer) obj;
            String str2 = zzcuVarM41595zyhKqkFVOX.f45621EcrQTnpuWeUzy;
            editorM41592jtfZsNJMlC.putInt(str2, num.intValue());
            if (!f45623RSAaYb.contains(str2)) {
                return true;
            }
            this.f45626zyhKqkFVOX.put(str2, num);
            return true;
        }
        if (obj instanceof Long) {
            editorM41592jtfZsNJMlC.putLong(zzcuVarM41595zyhKqkFVOX.f45621EcrQTnpuWeUzy, ((Long) obj).longValue());
            return true;
        }
        if (obj instanceof Double) {
            editorM41592jtfZsNJMlC.putFloat(zzcuVarM41595zyhKqkFVOX.f45621EcrQTnpuWeUzy, ((Double) obj).floatValue());
            return true;
        }
        if (obj instanceof Float) {
            editorM41592jtfZsNJMlC.putFloat(zzcuVarM41595zyhKqkFVOX.f45621EcrQTnpuWeUzy, ((Float) obj).floatValue());
            return true;
        }
        if (obj instanceof Boolean) {
            editorM41592jtfZsNJMlC.putBoolean(zzcuVarM41595zyhKqkFVOX.f45621EcrQTnpuWeUzy, ((Boolean) obj).booleanValue());
            return true;
        }
        if (!(obj instanceof String)) {
            return false;
        }
        editorM41592jtfZsNJMlC.putString(zzcuVarM41595zyhKqkFVOX.f45621EcrQTnpuWeUzy, (String) obj);
        return true;
    }
}
