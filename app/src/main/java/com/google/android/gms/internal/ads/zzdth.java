package com.google.android.gms.internal.ads;

import androidx.media3.extractor.mp4.HYC.SpZuYIVeht;
import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdth {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzdtc f36304EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzdzg f36305ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Executor f36306zyhKqkFVOX;

    public zzdth(Executor executor, zzdtc zzdtcVar, zzdzg zzdzgVar) {
        this.f36306zyhKqkFVOX = executor;
        this.f36304EcrQTnpuWeUzy = zzdtcVar;
        this.f36305ixm = zzdzgVar;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final InterfaceFutureC0647g3 m34220zyhKqkFVOX(JSONObject jSONObject, String str) {
        InterfaceFutureC0647g3 interfaceFutureC0647g3M37807zyhKqkFVOX;
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("custom_assets");
        if (jSONArrayOptJSONArray == null) {
            return zzhbw.m37807zyhKqkFVOX(Collections.EMPTY_LIST);
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29854YbLdHgwGPDjtfZsNJM)).booleanValue()) {
            this.f36305ixm.m34422jtfZsNJMlC(zzdyu.NATIVE_ASSETS_LOADING_CUSTOM_START.m34390RSAaYb(), com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28736zyhKqkFVOX());
        }
        ArrayList arrayList = new ArrayList();
        int length = jSONArrayOptJSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject == null) {
                interfaceFutureC0647g3M37807zyhKqkFVOX = zzhbw.m37807zyhKqkFVOX(null);
            } else {
                final String strOptString = jSONObjectOptJSONObject.optString("name");
                if (strOptString == null) {
                    interfaceFutureC0647g3M37807zyhKqkFVOX = zzhbw.m37807zyhKqkFVOX(null);
                } else {
                    String strOptString2 = jSONObjectOptJSONObject.optString(SpZuYIVeht.qFawivdtGBmx);
                    interfaceFutureC0647g3M37807zyhKqkFVOX = "string".equals(strOptString2) ? zzhbw.m37807zyhKqkFVOX(new zzdte(strOptString, jSONObjectOptJSONObject.optString("string_value"))) : "image".equals(strOptString2) ? zzhbw.m37808YbLdHgwGPDjtfZsN(this.f36304EcrQTnpuWeUzy.m34211zyhKqkFVOX(jSONObjectOptJSONObject, "image_value", null), new zzgta() { // from class: com.google.android.gms.internal.ads.zzdtf
                        @Override // com.google.android.gms.internal.ads.zzgta
                        public final /* synthetic */ Object apply(Object obj) {
                            return new zzdte(strOptString, (zzblp) obj);
                        }
                    }, this.f36306zyhKqkFVOX) : zzhbw.m37807zyhKqkFVOX(null);
                }
            }
            arrayList.add(interfaceFutureC0647g3M37807zyhKqkFVOX);
        }
        return zzhbw.m37808YbLdHgwGPDjtfZsN(zzhbw.m37803qkFVOXoB(arrayList), new zzgta() { // from class: com.google.android.gms.internal.ads.zzdtg
            @Override // com.google.android.gms.internal.ads.zzgta
            public final /* synthetic */ Object apply(Object obj) {
                ArrayList arrayList2 = new ArrayList();
                for (zzdte zzdteVar : (List) obj) {
                    if (zzdteVar != null) {
                        arrayList2.add(zzdteVar);
                    }
                }
                return arrayList2;
            }
        }, this.f36306zyhKqkFVOX);
    }
}
