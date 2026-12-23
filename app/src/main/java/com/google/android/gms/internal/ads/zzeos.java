package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.text.TextUtils;
import com.applovin.sdk.AppLovinEventParameters;
import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;
import com.google.ads.mediation.AbstractAdViewAdapter;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzeos implements zzels {
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static Bundle m35009RSAaYb(Bundle bundle) {
        return bundle == null ? new Bundle() : new Bundle(bundle);
    }

    @Override // com.google.android.gms.internal.ads.zzels
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final boolean mo34930EcrQTnpuWeUzy(zzfkq zzfkqVar, zzfkf zzfkfVar) {
        return !TextUtils.isEmpty(zzfkfVar.f39353xm.optString(AbstractAdViewAdapter.AD_UNIT_ID_PARAMETER, ""));
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public abstract InterfaceFutureC0647g3 mo35007ixm(zzfky zzfkyVar, Bundle bundle, zzfkf zzfkfVar, zzfkq zzfkqVar);

    @Override // com.google.android.gms.internal.ads.zzels
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final InterfaceFutureC0647g3 mo34931zyhKqkFVOX(zzfkq zzfkqVar, zzfkf zzfkfVar) {
        JSONObject jSONObject = zzfkfVar.f39353xm;
        String strOptString = jSONObject.optString(AbstractAdViewAdapter.AD_UNIT_ID_PARAMETER, "");
        zzfky zzfkyVar = zzfkqVar.f39409zyhKqkFVOX.f39401zyhKqkFVOX;
        zzfkx zzfkxVar = new zzfkx();
        zzfkxVar.m35651zyhKqkFVOX(zzfkyVar);
        zzfkxVar.m35630XoBRSAaYbLdHgw(strOptString);
        zzfkxVar.m35619(true);
        com.google.android.gms.ads.internal.client.zzm zzmVar = zzfkyVar.f39441RSAaYb;
        Bundle bundleM35009RSAaYb = m35009RSAaYb(zzmVar.f24157eUzyhK);
        Bundle bundleM35009RSAaYb2 = m35009RSAaYb(bundleM35009RSAaYb.getBundle("com.google.ads.mediation.admob.AdMobAdapter"));
        bundleM35009RSAaYb2.putInt("gw", 1);
        String strOptString2 = jSONObject.optString("mad_hac", null);
        if (strOptString2 != null) {
            bundleM35009RSAaYb2.putString("mad_hac", strOptString2);
        }
        String strOptString3 = jSONObject.optString("adJson", null);
        if (strOptString3 != null) {
            bundleM35009RSAaYb2.putString("_ad", strOptString3);
        }
        bundleM35009RSAaYb2.putBoolean("_noRefresh", true);
        JSONObject jSONObject2 = zzfkfVar.f39363jtfZsNJMlC;
        Iterator<String> itKeys = jSONObject2.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            String strOptString4 = jSONObject2.optString(next, null);
            if (next != null) {
                bundleM35009RSAaYb2.putString(next, strOptString4);
            }
        }
        bundleM35009RSAaYb.putBundle("com.google.ads.mediation.admob.AdMobAdapter", bundleM35009RSAaYb2);
        zzfkxVar.m35627VOXoBRSAa(new com.google.android.gms.ads.internal.client.zzm(zzmVar.f24174hKqkFVOX, zzmVar.f24164EcrQTnpuWeUz, bundleM35009RSAaYb2, zzmVar.f24154RSAaY, zzmVar.f24167LdHgwGPDjtfZsNJM, zzmVar.f24171jtfZsNJMlC, zzmVar.f24156zyhKqkFVO, zzmVar.f24147lCixm, zzmVar.f24158ZsNJMlCixm, zzmVar.f24151EcrQTnpuWeU, zzmVar.f24163Cixm, zzmVar.f24155XoBRSAaYbLdHgw, bundleM35009RSAaYb, zzmVar.f24160OXoBRSAa, zzmVar.f24166YbLdHgw, zzmVar.f24149OXoBRS, zzmVar.f24148xb13f1487, zzmVar.f24169VOXoBRSAaYb, zzmVar.f24162sNJMlCixm, zzmVar.f24150zyhKq, zzmVar.f24161YbLdHgwGPDjtfZsN, zzmVar.f24170Cixm, zzmVar.f24159x6428a58a, zzmVar.f24168ixm, zzmVar.f24172Cixm, zzmVar.f24153LdHgwGPDjtfZ, zzmVar.f24173tfZsNJMlCixm));
        zzfkxVar.m35641Cixm(zzfkfVar.f39369x9b5a29ab);
        zzfky zzfkyVarM35614EcrQTnpuWeUzy = zzfkxVar.m35614EcrQTnpuWeUzy();
        Bundle bundle = new Bundle();
        zzfki zzfkiVar = zzfkqVar.f39408EcrQTnpuWeUzy.f39404EcrQTnpuWeUzy;
        Bundle bundle2 = new Bundle();
        bundle2.putStringArrayList("nofill_urls", new ArrayList<>(zzfkiVar.f39387zyhKqkFVOX));
        bundle2.putInt("refresh_interval", zzfkiVar.f39385ixm);
        bundle2.putString("gws_query_id", zzfkiVar.f39375EcrQTnpuWeUzy);
        bundle.putBundle("parent_common_config", bundle2);
        String str = zzfkyVar.f39459qkFVOXoBRSAaY;
        Bundle bundle3 = new Bundle();
        bundle3.putString("initial_ad_unit_id", str);
        bundle3.putString("allocation_id", zzfkfVar.f39320sNJMlCixm);
        bundle3.putString("ad_source_name", zzfkfVar.f39292lCixm);
        bundle3.putStringArrayList("click_urls", new ArrayList<>(zzfkfVar.f39334ixm));
        bundle3.putStringArrayList("imp_urls", new ArrayList<>(zzfkfVar.f39294RSAaYb));
        bundle3.putStringArrayList("manual_tracking_urls", new ArrayList<>(zzfkfVar.f39299EcrQTnpuWeU));
        bundle3.putStringArrayList("fill_urls", new ArrayList<>(zzfkfVar.f39328qkFVOXoB));
        bundle3.putStringArrayList("video_start_urls", new ArrayList<>(zzfkfVar.f39354qkFVOXoBRSAaY));
        bundle3.putStringArrayList("video_reward_urls", new ArrayList<>(zzfkfVar.f39340puWeUzyhK));
        bundle3.putStringArrayList("video_complete_urls", new ArrayList<>(zzfkfVar.f39303lCixm));
        bundle3.putString(AppLovinEventParameters.CHECKOUT_TRANSACTION_IDENTIFIER, zzfkfVar.f39297fZsNJMl);
        bundle3.putString("valid_from_timestamp", zzfkfVar.f39343YbLdHgwGPDjtfZsN);
        bundle3.putBoolean("is_closable_area_disabled", zzfkfVar.f39361VOXoBRSAaYb);
        bundle3.putString("recursive_server_response_data", zzfkfVar.f39304AaYbLdH);
        bundle3.putBoolean("is_analytics_logging_enabled", zzfkfVar.f39364Cixm);
        zzccb zzccbVar = zzfkfVar.f39289DjtfZs;
        if (zzccbVar != null) {
            Bundle bundle4 = new Bundle();
            bundle4.putInt("rb_amount", zzccbVar.f31322EcrQTnpuWeUz);
            bundle4.putString("rb_type", zzccbVar.f31323hKqkFVOX);
            bundle3.putParcelableArray("rewards", new Bundle[]{bundle4});
        }
        bundle.putBundle("parent_ad_config", bundle3);
        return mo35007ixm(zzfkyVarM35614EcrQTnpuWeUzy, bundle, zzfkfVar, zzfkqVar);
    }
}
