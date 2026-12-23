package com.google.android.gms.ads;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class LoadAdError extends AdError {

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final ResponseInfo f23887oBRSAaY;

    public LoadAdError(int i, String str, String str2, AdError adError, ResponseInfo responseInfo) {
        super(i, str, str2, adError);
        this.f23887oBRSAaY = responseInfo;
    }

    @Override // com.google.android.gms.ads.AdError
    public String toString() {
        try {
            return mo26368oBRSAaY().toString(2);
        } catch (JSONException unused) {
            return "Error forming toString output.";
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public ResponseInfo m26415jtfZsNJMlC() {
        return this.f23887oBRSAaY;
    }

    @Override // com.google.android.gms.ads.AdError
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public final JSONObject mo26368oBRSAaY() throws JSONException {
        JSONObject jSONObjectMo26368oBRSAaY = super.mo26368oBRSAaY();
        ResponseInfo responseInfoM26415jtfZsNJMlC = m26415jtfZsNJMlC();
        if (responseInfoM26415jtfZsNJMlC == null) {
            jSONObjectMo26368oBRSAaY.put("Response Info", "null");
            return jSONObjectMo26368oBRSAaY;
        }
        jSONObjectMo26368oBRSAaY.put("Response Info", responseInfoM26415jtfZsNJMlC.m26436RSAaYb());
        return jSONObjectMo26368oBRSAaY;
    }
}
