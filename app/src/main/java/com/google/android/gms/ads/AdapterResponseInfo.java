package com.google.android.gms.ads;

import android.os.Bundle;
import com.google.android.gms.ads.internal.client.zzv;
import com.iab.omid.library.inmobi.processor.kw.xBrkh;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class AdapterResponseInfo {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final AdError f23884EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzv f23885zyhKqkFVOX;

    public AdapterResponseInfo(zzv zzvVar) {
        this.f23885zyhKqkFVOX = zzvVar;
        com.google.android.gms.ads.internal.client.zze zzeVar = zzvVar.f24211VOXoBRSAa;
        this.f23884EcrQTnpuWeUzy = zzeVar == null ? null : zzeVar.m26723x30d4d93a();
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static AdapterResponseInfo m26403oBRSAaY(zzv zzvVar) {
        if (zzvVar != null) {
            return new AdapterResponseInfo(zzvVar);
        }
        return null;
    }

    public String toString() {
        try {
            return m26408jtfZsNJMlC().toString(2);
        } catch (JSONException unused) {
            return "Error forming toString output.";
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public String m26404EcrQTnpuWeUzy() {
        return this.f23885zyhKqkFVOX.f24210lCixm;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public String m26405RSAaYb() {
        return this.f23885zyhKqkFVOX.f24215LdHgwGPDjtfZsNJM;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public String m26406ixm() {
        return this.f23885zyhKqkFVOX.f24213zyhKqkFVO;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public String m26407zyhKqkFVOX() {
        return this.f23885zyhKqkFVOX.f24216jtfZsNJMlC;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final JSONObject m26408jtfZsNJMlC() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        zzv zzvVar = this.f23885zyhKqkFVOX;
        jSONObject.put("Adapter", zzvVar.f24217hKqkFVOX);
        jSONObject.put("Latency", zzvVar.f24214EcrQTnpuWeUz);
        String strM26405RSAaYb = m26405RSAaYb();
        if (strM26405RSAaYb == null) {
            jSONObject.put("Ad Source Name", "null");
        } else {
            jSONObject.put("Ad Source Name", strM26405RSAaYb);
        }
        String strM26407zyhKqkFVOX = m26407zyhKqkFVOX();
        if (strM26407zyhKqkFVOX == null) {
            jSONObject.put("Ad Source ID", "null");
        } else {
            jSONObject.put("Ad Source ID", strM26407zyhKqkFVOX);
        }
        String strM26406ixm = m26406ixm();
        if (strM26406ixm == null) {
            jSONObject.put("Ad Source Instance Name", "null");
        } else {
            jSONObject.put("Ad Source Instance Name", strM26406ixm);
        }
        String strM26404EcrQTnpuWeUzy = m26404EcrQTnpuWeUzy();
        if (strM26404EcrQTnpuWeUzy == null) {
            jSONObject.put("Ad Source Instance ID", "null");
        } else {
            jSONObject.put("Ad Source Instance ID", strM26404EcrQTnpuWeUzy);
        }
        JSONObject jSONObject2 = new JSONObject();
        Bundle bundle = zzvVar.f24212RSAaY;
        for (String str : bundle.keySet()) {
            jSONObject2.put(str, bundle.get(str));
        }
        jSONObject.put("Credentials", jSONObject2);
        AdError adError = this.f23884EcrQTnpuWeUzy;
        String str2 = xBrkh.VYte;
        if (adError == null) {
            jSONObject.put(str2, "null");
            return jSONObject;
        }
        jSONObject.put(str2, adError.mo26368oBRSAaY());
        return jSONObject;
    }
}
