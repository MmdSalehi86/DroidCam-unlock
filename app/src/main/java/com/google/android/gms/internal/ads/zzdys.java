package com.google.android.gms.internal.ads;

import android.os.Bundle;
import androidx.media3.database.KFkI.NSeizlmZ;
import androidx.webkit.WebViewFeature;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdys implements zzdfx, zzdef, zzdcu, zzdlk {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final zzdzq f36706EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final zzdzg f36707hKqkFVOX;

    public zzdys(zzdzg zzdzgVar, zzdzq zzdzqVar) {
        this.f36707hKqkFVOX = zzdzgVar;
        this.f36706EcrQTnpuWeUz = zzdzqVar;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m34387EcrQTnpuWeUzy(Bundle bundle, zzgwm zzgwmVar) {
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30350ixm)).booleanValue() || bundle == null) {
            return;
        }
        bundle.putLong(zzdyu.PUBLIC_API_CALLBACK.m34390RSAaYb(), com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28736zyhKqkFVOX());
        zzdzg zzdzgVar = this.f36707hKqkFVOX;
        zzdzgVar.m34420puWeUzyhK();
        if (bundle.containsKey("ls")) {
            zzdzgVar.m34417RSAaYb("ls", true != bundle.getBoolean("ls") ? "0" : "1");
        }
        int size = zzgwmVar.size();
        for (int i = 0; i < size; i++) {
            zzdyv zzdyvVar = (zzdyv) zzgwmVar.get(i);
            long j = bundle.getLong(zzdyvVar.m34391EcrQTnpuWeUzy().m34390RSAaYb(), -1L);
            long j2 = bundle.getLong(zzdyvVar.m34392ixm().m34390RSAaYb(), -1L);
            if (j > 0 && j2 > 0) {
                zzdzgVar.m34417RSAaYb(zzdyvVar.m34393zyhKqkFVOX(), String.valueOf(j2 - j));
            }
        }
        m34388ixm(bundle.getBundle("client_sig_latency_key"));
        m34388ixm(bundle.getBundle("gms_sig_latency_key"));
    }

    @Override // com.google.android.gms.internal.ads.zzdcu
    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ */
    public final void mo33219EcrQTnpuWeU(com.google.android.gms.ads.internal.client.zze zzeVar) {
        zzdzg zzdzgVar = this.f36707hKqkFVOX;
        zzdzgVar.m34419ixm().put("action", "ftl");
        zzdzgVar.m34417RSAaYb("ftl", String.valueOf(zzeVar.f24039hKqkFVOX));
        zzdzgVar.m34417RSAaYb("ed", zzeVar.f24035VOXoBRSAa);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29543NJMlCixm)).booleanValue()) {
            zzdzgVar.m34417RSAaYb("emsg", zzeVar.f24037EcrQTnpuWeUz);
        }
        zzdzgVar.m34418lCixm();
        this.f36706EcrQTnpuWeUz.m34448EcrQTnpuWeUzy(zzdzgVar.m34419ixm());
    }

    @Override // com.google.android.gms.internal.ads.zzdlk
    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ */
    public final void mo27723sNJMlCixm(String str) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30205wGPDjtfZ)).booleanValue()) {
            zzdzg zzdzgVar = this.f36707hKqkFVOX;
            zzdzgVar.m34419ixm().put("action", "sgf");
            zzdzgVar.m34417RSAaYb("sgf_reason", str);
            zzdzgVar.m34418lCixm();
            this.f36706EcrQTnpuWeUz.m34448EcrQTnpuWeUzy(zzdzgVar.m34419ixm());
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m34388ixm(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        for (String str : bundle.keySet()) {
            long j = bundle.getLong(str);
            if (j >= 0) {
                this.f36707hKqkFVOX.m34417RSAaYb(str, String.valueOf(j));
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdfx
    /* JADX INFO: renamed from: 㗿ÏᯚÂᇞq㻢ÍὶkᱨF㩍V㞎çⱼO㴀Õ㗾ØᦏXᅀÞⵓöㅸÒ㬟äₙoቘBḸíᅉüከÎⴽÔ㣕ý㠠R㵆SሁAᖣÑᲱaᥢêᚗã㡋æⷓY */
    public final void mo33387qkFVOXoBRSAaY(zzcbd zzcbdVar) {
        this.f36707hKqkFVOX.m34416EcrQTnpuWeUzy(zzcbdVar.f31256hKqkFVOX);
    }

    @Override // com.google.android.gms.internal.ads.zzdef
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public final void mo33238oBRSAaY() {
        zzdzg zzdzgVar = this.f36707hKqkFVOX;
        zzdzgVar.m34419ixm().put("action", "loaded");
        m34387EcrQTnpuWeUzy(zzdzgVar.m34424oBRSAaY(), zzdyv.f36778oBRSAaY);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30229jtfZsNJMlCix)).booleanValue()) {
            zzdzgVar.m34419ixm().put("mafe", true != WebViewFeature.m15540zyhKqkFVOX("MUTE_AUDIO") ? "0" : "1");
        }
        zzdzgVar.m34418lCixm();
        this.f36706EcrQTnpuWeUz.m34448EcrQTnpuWeUzy(zzdzgVar.m34419ixm());
    }

    @Override // com.google.android.gms.internal.ads.zzdfx
    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ */
    public final void mo33388Cixm(zzfkq zzfkqVar) {
        this.f36707hKqkFVOX.m34421zyhKqkFVOX(zzfkqVar);
    }

    @Override // com.google.android.gms.internal.ads.zzdlk
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo27724zyhKqkFVOX(com.google.android.gms.ads.nonagon.signalgeneration.zzbc zzbcVar) {
        String str;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30205wGPDjtfZ)).booleanValue()) {
            if (zzbcVar == null) {
                zzdzg zzdzgVar = this.f36707hKqkFVOX;
                zzdzgVar.m34419ixm().put("action", "sgs");
                zzdzgVar.m34419ixm().put("request_id", "-1");
                this.f36706EcrQTnpuWeUz.m34448EcrQTnpuWeUzy(zzdzgVar.m34419ixm());
                return;
            }
            zzcbd zzcbdVar = zzbcVar.f24920ixm;
            if (zzcbdVar != null) {
                m34387EcrQTnpuWeUzy(zzcbdVar.f31250eUzyhK, zzdyv.f36777RSAaYb);
            }
            try {
                JSONObject jSONObject = new JSONObject(zzbcVar.f24918EcrQTnpuWeUzy);
                zzdzg zzdzgVar2 = this.f36707hKqkFVOX;
                zzdzgVar2.m34419ixm().put("action", "sgs");
                Map mapM34419ixm = zzdzgVar2.m34419ixm();
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30334ZsNJMlCixm)).booleanValue()) {
                    try {
                        str = jSONObject.getJSONObject("extras").getBoolean("accept_3p_cookie") ? "1" : "0";
                    } catch (JSONException e) {
                        int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                        com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("Error retrieving JSONObject from the requestJson, ", e);
                        str = "na";
                    }
                } else {
                    str = "na";
                }
                mapM34419ixm.put(NSeizlmZ.Cyxeuqqkr, str);
                zzcbd zzcbdVar2 = zzbcVar.f24920ixm;
                if (zzcbdVar2 != null) {
                    this.f36707hKqkFVOX.m34416EcrQTnpuWeUzy(zzcbdVar2.f31256hKqkFVOX);
                }
                zzdzg zzdzgVar3 = this.f36707hKqkFVOX;
                zzdzgVar3.m34418lCixm();
                this.f36706EcrQTnpuWeUz.m34448EcrQTnpuWeUzy(zzdzgVar3.m34419ixm());
            } catch (JSONException unused) {
                zzdzg zzdzgVar4 = this.f36707hKqkFVOX;
                zzdzgVar4.m34419ixm().put("action", "sgf");
                zzdzgVar4.m34419ixm().put("sgf_reason", "request_invalid");
                this.f36706EcrQTnpuWeUz.m34448EcrQTnpuWeUzy(zzdzgVar4.m34419ixm());
            }
        }
    }
}
