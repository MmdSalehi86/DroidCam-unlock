package com.google.android.gms.internal.ads;

import android.os.Bundle;
import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdsn {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzdtc f36228EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzdzg f36229RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzdth f36230ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzhcg f36231zyhKqkFVOX;

    public zzdsn(zzhcg zzhcgVar, zzdtc zzdtcVar, zzdth zzdthVar, zzdzg zzdzgVar) {
        this.f36231zyhKqkFVOX = zzhcgVar;
        this.f36228EcrQTnpuWeUzy = zzdtcVar;
        this.f36230ixm = zzdthVar;
        this.f36229RSAaYb = zzdzgVar;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static final boolean m34191jtfZsNJMlC(JSONObject jSONObject) {
        return jSONObject.optInt("template_id") == 3;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final /* synthetic */ zzdpt m34192EcrQTnpuWeUzy(zzfkq zzfkqVar, zzfkf zzfkfVar, JSONObject jSONObject) throws zzeph {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29854YbLdHgwGPDjtfZsNJM)).booleanValue()) {
            this.f36229RSAaYb.m34422jtfZsNJMlC(zzdyu.NATIVE_ASSETS_LOADING_BASIC_START.m34390RSAaYb(), com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28736zyhKqkFVOX());
        }
        zzdpt zzdptVar = new zzdpt();
        zzdptVar.m34020VOXoBRSAa(jSONObject.optInt("template_id", -1));
        zzdptVar.m34059tfZsNJMlCixm(jSONObject.optString("custom_template_id"));
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("omid_settings");
        zzdptVar.m34024kFVOXoBRSAaY(jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("omid_partner_name") : null);
        zzfky zzfkyVar = zzfkqVar.f39409zyhKqkFVOX.f39401zyhKqkFVOX;
        if (!zzfkyVar.f39452puWeUzyhK.contains(Integer.toString(zzdptVar.m34011EcrQTnpuW()))) {
            int iM34011EcrQTnpuW = zzdptVar.m34011EcrQTnpuW();
            StringBuilder sb = new StringBuilder(String.valueOf(iM34011EcrQTnpuW).length() + 21);
            sb.append("Invalid template ID: ");
            sb.append(iM34011EcrQTnpuW);
            throw new zzeph(1, sb.toString());
        }
        if (zzdptVar.m34011EcrQTnpuW() == 3) {
            if (zzdptVar.m34028DjtfZsNJMl() == null) {
                throw new zzeph(1, "No custom template id for custom template ad response.");
            }
            if (!zzfkyVar.f39444lCixm.contains(zzdptVar.m34028DjtfZsNJMl())) {
                throw new zzeph(1, "Unexpected custom template id in the response.");
            }
        }
        zzdptVar.m34045ixm(jSONObject.optDouble("rating", -1.0d));
        String strOptString = jSONObject.optString("headline", null);
        if (zzfkfVar.f39338YbLdHgw) {
            com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
            String strM27264EcrQTnpuWeUzy = com.google.android.gms.ads.internal.util.zzs.m27264EcrQTnpuWeUzy();
            StringBuilder sb2 = new StringBuilder(String.valueOf(strM27264EcrQTnpuWeUzy).length() + 3 + String.valueOf(strOptString).length());
            sb2.append(strM27264EcrQTnpuWeUzy);
            sb2.append(" : ");
            sb2.append(strOptString);
            strOptString = sb2.toString();
        }
        zzdptVar.m34041zyhK("headline", strOptString);
        zzdptVar.m34041zyhK("body", jSONObject.optString("body", null));
        zzdptVar.m34041zyhK("call_to_action", jSONObject.optString("call_to_action", null));
        zzdptVar.m34041zyhK("store", jSONObject.optString("store", null));
        zzdptVar.m34041zyhK("price", jSONObject.optString("price", null));
        zzdptVar.m34041zyhK("advertiser", jSONObject.optString("advertiser", null));
        return zzdptVar;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final /* synthetic */ zzdzg m34193RSAaYb() {
        return this.f36229RSAaYb;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final /* synthetic */ zzdpt m34194ixm(InterfaceFutureC0647g3 interfaceFutureC0647g3, InterfaceFutureC0647g3 interfaceFutureC0647g4, InterfaceFutureC0647g3 interfaceFutureC0647g5, InterfaceFutureC0647g3 interfaceFutureC0647g6, InterfaceFutureC0647g3 interfaceFutureC0647g7, JSONObject jSONObject, InterfaceFutureC0647g3 interfaceFutureC0647g8, InterfaceFutureC0647g3 interfaceFutureC0647g9, InterfaceFutureC0647g3 interfaceFutureC0647g10, InterfaceFutureC0647g3 interfaceFutureC0647g11, InterfaceFutureC0647g3 interfaceFutureC0647g12) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29862x1804d471)).booleanValue()) {
            this.f36229RSAaYb.m34422jtfZsNJMlC(zzdyu.RENDERING_NATIVE_ASSETS_LOADING_END.m34390RSAaYb(), com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28736zyhKqkFVOX());
        }
        zzdpt zzdptVar = (zzdpt) interfaceFutureC0647g3.get();
        zzdptVar.m34034sNJMlCixm((List) interfaceFutureC0647g4.get());
        zzdptVar.m34058Cixm((zzbme) interfaceFutureC0647g5.get());
        zzdptVar.m34021LdHgwGPDjtfZ((zzbme) interfaceFutureC0647g6.get());
        zzdptVar.m34055VOXoBRSAaYb((zzblx) interfaceFutureC0647g7.get());
        zzdptVar.m34019zyhKq(zzdtc.m34199DjtfZs(jSONObject));
        zzdptVar.m34030YbLdHgwGPDjtfZsN(zzdtc.m34202YbLdHgwGPDjtfZsN(jSONObject));
        zzcku zzckuVar = (zzcku) interfaceFutureC0647g8.get();
        if (zzckuVar != null) {
            zzdptVar.m34038YbLdHgwG(zzckuVar);
            zzdptVar.m34056Cixm(zzckuVar.mo32711ixm());
            zzdptVar.m34015xb13f1487(zzckuVar.mo32498jtfZsNJMlC());
        }
        zzdptVar.m34039puWeUzyhK().putAll((Bundle) interfaceFutureC0647g9.get());
        zzcku zzckuVar2 = (zzcku) interfaceFutureC0647g10.get();
        if (zzckuVar2 != null) {
            zzdptVar.m34006vIEcrQTnpuWeU(zzckuVar2);
            zzdptVar.m34029x6428a58a(zzckuVar2.mo32711ixm());
        }
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30124ZsNJMlC)).booleanValue() || m34191jtfZsNJMlC(jSONObject)) {
            zzcku zzckuVar3 = (zzcku) interfaceFutureC0647g11.get();
            if (zzckuVar3 != null) {
                zzdptVar.m34013(zzckuVar3);
            }
        } else {
            zzdptVar.m34032Cixm(interfaceFutureC0647g11);
            zzdptVar.m34026SAaYbLdH(new zzcfw());
        }
        for (zzdte zzdteVar : (List) interfaceFutureC0647g12.get()) {
            if (zzdteVar.f36301zyhKqkFVOX != 1) {
                zzdptVar.m34017Cixm(zzdteVar.f36298EcrQTnpuWeUzy, zzdteVar.f36299RSAaYb);
            } else {
                zzdptVar.m34041zyhK(zzdteVar.f36298EcrQTnpuWeUzy, zzdteVar.f36300ixm);
            }
        }
        return zzdptVar;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00fa  */
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final InterfaceFutureC0647g3 m34195zyhKqkFVOX(final zzfkq zzfkqVar, final zzfkf zzfkfVar, final JSONObject jSONObject, com.google.android.gms.ads.internal.zzb zzbVar, zzcdn zzcdnVar) {
        InterfaceFutureC0647g3 interfaceFutureC0647g3M37807zyhKqkFVOX;
        JSONArray jSONArrayOptJSONArray;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29862x1804d471)).booleanValue()) {
            this.f36229RSAaYb.m34422jtfZsNJMlC(zzdyu.RENDERING_NATIVE_ASSETS_LOADING_START.m34390RSAaYb(), com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28736zyhKqkFVOX());
        }
        final InterfaceFutureC0647g3 interfaceFutureC0647g3Mo37761MlCixm = this.f36231zyhKqkFVOX.mo37761MlCixm(new Callable() { // from class: com.google.android.gms.internal.ads.zzdsm
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.f36227zyhKqkFVOX.m34192EcrQTnpuWeUzy(zzfkqVar, zzfkfVar, jSONObject);
            }
        });
        m34196oBRSAaY(interfaceFutureC0647g3Mo37761MlCixm, zzdyu.NATIVE_ASSETS_LOADING_BASIC_END);
        zzdtc zzdtcVar = this.f36228EcrQTnpuWeUzy;
        final InterfaceFutureC0647g3 interfaceFutureC0647g3M34203EcrQTnpuWeUzy = zzdtcVar.m34203EcrQTnpuWeUzy(jSONObject, "images", zzdyu.NATIVE_ASSETS_LOADING_IMAGE_START);
        m34196oBRSAaY(interfaceFutureC0647g3M34203EcrQTnpuWeUzy, zzdyu.NATIVE_ASSETS_LOADING_IMAGE_END);
        zzfki zzfkiVar = zzfkqVar.f39408EcrQTnpuWeUzy.f39404EcrQTnpuWeUzy;
        final InterfaceFutureC0647g3 interfaceFutureC0647g3M34209ixm = zzdtcVar.m34209ixm(jSONObject, "images", zzfkfVar, zzfkiVar, zzbVar, zzcdnVar);
        m34196oBRSAaY(interfaceFutureC0647g3M34209ixm, zzdyu.NATIVE_ASSETS_LOADING_IMAGE_COMPOSITION_END);
        final InterfaceFutureC0647g3 interfaceFutureC0647g3M34211zyhKqkFVOX = zzdtcVar.m34211zyhKqkFVOX(jSONObject, "secondary_image", zzdyu.NATIVE_ASSETS_LOADING_LOGO_START);
        m34196oBRSAaY(interfaceFutureC0647g3M34211zyhKqkFVOX, zzdyu.NATIVE_ASSETS_LOADING_LOGO_END);
        final InterfaceFutureC0647g3 interfaceFutureC0647g3M34211zyhKqkFVOX2 = zzdtcVar.m34211zyhKqkFVOX(jSONObject, "app_icon", zzdyu.NATIVE_ASSETS_LOADING_ICON_START);
        m34196oBRSAaY(interfaceFutureC0647g3M34211zyhKqkFVOX2, zzdyu.NATIVE_ASSETS_LOADING_ICON_END);
        final InterfaceFutureC0647g3 interfaceFutureC0647g3M34204RSAaYb = zzdtcVar.m34204RSAaYb(jSONObject, "attribution", zzdyu.NATIVE_ASSETS_LOADING_ATTRIBUTION_START);
        m34196oBRSAaY(interfaceFutureC0647g3M34204RSAaYb, zzdyu.NATIVE_ASSETS_LOADING_ATTRIBUTION_END);
        final InterfaceFutureC0647g3 interfaceFutureC0647g3M34214qkFVOXoBRSAaY = zzdtcVar.m34214qkFVOXoBRSAaY(jSONObject, zzfkfVar, zzfkiVar, zzbVar, zzcdnVar);
        m34196oBRSAaY(interfaceFutureC0647g3M34214qkFVOXoBRSAaY, zzdyu.NATIVE_ASSETS_LOADING_VIDEO_END);
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30139GPDjtfZsNJMlC)).booleanValue() || !jSONObject.has("video")) {
            interfaceFutureC0647g3M37807zyhKqkFVOX = zzhbw.m37807zyhKqkFVOX(new Bundle());
            break;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("video");
        if (jSONObjectOptJSONObject.has("flags") && (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("flags")) != null) {
            int i = 0;
            while (true) {
                if (i < jSONArrayOptJSONArray.length()) {
                    JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i);
                    if (jSONObjectOptJSONObject2 == null || !jSONObjectOptJSONObject2.optString("key").equals("afma_video_player_type")) {
                        i++;
                    } else {
                        try {
                            if (Integer.parseInt(jSONObjectOptJSONObject2.optString("value")) == 3) {
                                interfaceFutureC0647g3M37807zyhKqkFVOX = this.f36228EcrQTnpuWeUzy.m34213jtfZsNJMlC(interfaceFutureC0647g3M34214qkFVOXoBRSAaY);
                                m34196oBRSAaY(interfaceFutureC0647g3M37807zyhKqkFVOX, zzdyu.NATIVE_ASSETS_LOADING_MEDIA_END);
                                break;
                            }
                        } catch (NumberFormatException unused) {
                        }
                    }
                }
                interfaceFutureC0647g3M37807zyhKqkFVOX = zzhbw.m37807zyhKqkFVOX(new Bundle());
                break;
            }
        }
        interfaceFutureC0647g3M37807zyhKqkFVOX = zzhbw.m37807zyhKqkFVOX(new Bundle());
        break;
        final InterfaceFutureC0647g3 interfaceFutureC0647g3M34220zyhKqkFVOX = this.f36230ixm.m34220zyhKqkFVOX(jSONObject, "custom_assets");
        m34196oBRSAaY(interfaceFutureC0647g3M34220zyhKqkFVOX, zzdyu.NATIVE_ASSETS_LOADING_CUSTOM_END);
        final InterfaceFutureC0647g3 interfaceFutureC0647g3M34217oBRSAaY = this.f36228EcrQTnpuWeUzy.m34217oBRSAaY(jSONObject, zzbVar, zzcdnVar);
        m34196oBRSAaY(interfaceFutureC0647g3M34217oBRSAaY, zzdyu.NATIVE_ASSETS_LOADING_OMID_END);
        ArrayList arrayList = new ArrayList();
        arrayList.add(interfaceFutureC0647g3Mo37761MlCixm);
        arrayList.add(interfaceFutureC0647g3M34203EcrQTnpuWeUzy);
        arrayList.add(interfaceFutureC0647g3M34209ixm);
        arrayList.add(interfaceFutureC0647g3M34211zyhKqkFVOX);
        arrayList.add(interfaceFutureC0647g3M34211zyhKqkFVOX2);
        arrayList.add(interfaceFutureC0647g3M34204RSAaYb);
        arrayList.add(interfaceFutureC0647g3M34214qkFVOXoBRSAaY);
        arrayList.add(interfaceFutureC0647g3M37807zyhKqkFVOX);
        arrayList.add(interfaceFutureC0647g3M34220zyhKqkFVOX);
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30124ZsNJMlC)).booleanValue() || m34191jtfZsNJMlC(jSONObject)) {
            arrayList.add(interfaceFutureC0647g3M34217oBRSAaY);
        }
        final InterfaceFutureC0647g3 interfaceFutureC0647g3 = interfaceFutureC0647g3M37807zyhKqkFVOX;
        return zzhbw.m37809zyhKq(arrayList).m37794zyhKqkFVOX(new Callable() { // from class: com.google.android.gms.internal.ads.zzdsl
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.f36219zyhKqkFVOX.m34194ixm(interfaceFutureC0647g3Mo37761MlCixm, interfaceFutureC0647g3M34203EcrQTnpuWeUzy, interfaceFutureC0647g3M34211zyhKqkFVOX2, interfaceFutureC0647g3M34211zyhKqkFVOX, interfaceFutureC0647g3M34204RSAaYb, jSONObject, interfaceFutureC0647g3M34214qkFVOXoBRSAaY, interfaceFutureC0647g3, interfaceFutureC0647g3M34209ixm, interfaceFutureC0647g3M34217oBRSAaY, interfaceFutureC0647g3M34220zyhKqkFVOX);
            }
        }, this.f36231zyhKqkFVOX);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final InterfaceFutureC0647g3 m34196oBRSAaY(InterfaceFutureC0647g3 interfaceFutureC0647g3, zzdyu zzdyuVar) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29854YbLdHgwGPDjtfZsNJM)).booleanValue()) {
            zzhbw.m37812OXoBRSAaYbL(interfaceFutureC0647g3, new zzdsk(this, zzdyuVar), this.f36231zyhKqkFVOX);
        }
        return interfaceFutureC0647g3;
    }
}
