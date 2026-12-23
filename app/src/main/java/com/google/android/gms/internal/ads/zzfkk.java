package com.google.android.gms.internal.ads;

import android.util.JsonReader;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfkk {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final String f39395EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final JSONObject f39396RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final JSONObject f39397ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final String f39398zyhKqkFVOX;

    public zzfkk(JsonReader jsonReader) {
        JSONObject jSONObjectM27147RSAaYb = com.google.android.gms.ads.internal.util.zzbp.m27147RSAaYb(jsonReader);
        this.f39396RSAaYb = jSONObjectM27147RSAaYb;
        this.f39398zyhKqkFVOX = jSONObjectM27147RSAaYb.optString("ad_html", null);
        this.f39395EcrQTnpuWeUzy = jSONObjectM27147RSAaYb.optString("ad_base_url", null);
        this.f39397ixm = jSONObjectM27147RSAaYb.optJSONObject("ad_json");
    }
}
