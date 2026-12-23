package com.google.android.gms.internal.ads;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdpx extends zzdpy {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final JSONObject f36016EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final boolean f36017RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final boolean f36018ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final JSONObject f36019puWeUzyhK;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final boolean f36020jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final String f36021qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final boolean f36022oBRSAaY;

    public zzdpx(zzfkf zzfkfVar, JSONObject jSONObject) {
        super(zzfkfVar);
        this.f36016EcrQTnpuWeUzy = com.google.android.gms.ads.internal.util.zzbp.m27149lCixm(jSONObject, "tracking_urls_and_actions", "active_view");
        this.f36018ixm = com.google.android.gms.ads.internal.util.zzbp.m27148fZsNJMl(false, jSONObject, "allow_pub_owned_ad_view");
        this.f36017RSAaYb = com.google.android.gms.ads.internal.util.zzbp.m27148fZsNJMl(false, jSONObject, "attribution", "allow_pub_rendering");
        this.f36022oBRSAaY = com.google.android.gms.ads.internal.util.zzbp.m27148fZsNJMl(false, jSONObject, "enable_omid");
        this.f36021qkFVOXoBRSAaY = com.google.android.gms.ads.internal.util.zzbp.m27155YbLdHgwGPDjtfZsN("", jSONObject, "watermark_overlay_png_base64");
        this.f36020jtfZsNJMlC = jSONObject.optJSONObject("overlay") != null;
        this.f36019puWeUzyhK = jSONObject.optJSONObject("omid_settings");
    }

    @Override // com.google.android.gms.internal.ads.zzdpy
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final boolean mo34062EcrQTnpuWeUzy() {
        return this.f36020jtfZsNJMlC;
    }

    @Override // com.google.android.gms.internal.ads.zzdpy
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final boolean mo34063RSAaYb() {
        return this.f36022oBRSAaY;
    }

    @Override // com.google.android.gms.internal.ads.zzdpy
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final boolean mo34064ixm() {
        return this.f36018ixm;
    }

    @Override // com.google.android.gms.internal.ads.zzdpy
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final JSONObject mo34065zyhKqkFVOX() {
        JSONObject jSONObject = this.f36016EcrQTnpuWeUzy;
        if (jSONObject != null) {
            return jSONObject;
        }
        try {
            return new JSONObject(this.f36023zyhKqkFVOX.f39335EcrQTnpuWeUz);
        } catch (JSONException unused) {
            return null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdpy
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final String mo34066jtfZsNJMlC() {
        return this.f36021qkFVOXoBRSAaY;
    }

    @Override // com.google.android.gms.internal.ads.zzdpy
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final zzflb mo34067qkFVOXoBRSAaY() {
        JSONObject jSONObject = this.f36019puWeUzyhK;
        return jSONObject != null ? new zzflb(jSONObject) : this.f36023zyhKqkFVOX.f39347ixm;
    }

    @Override // com.google.android.gms.internal.ads.zzdpy
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final boolean mo34068oBRSAaY() {
        return this.f36017RSAaYb;
    }
}
