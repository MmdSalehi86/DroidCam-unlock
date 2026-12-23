package com.google.android.gms.internal.ads;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class zzful {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzfux f40007EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzfup f40008RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final boolean f40009ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzfux f40010zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final zzfus f40011oBRSAaY;

    public zzful(zzfup zzfupVar, zzfus zzfusVar, zzfux zzfuxVar, zzfux zzfuxVar2, boolean z) {
        this.f40008RSAaYb = zzfupVar;
        this.f40011oBRSAaY = zzfusVar;
        this.f40010zyhKqkFVOX = zzfuxVar;
        if (zzfuxVar2 == null) {
            this.f40007EcrQTnpuWeUzy = zzfux.NONE;
        } else {
            this.f40007EcrQTnpuWeUzy = zzfuxVar2;
        }
        this.f40009ixm = z;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static zzful m36311zyhKqkFVOX(zzfup zzfupVar, zzfus zzfusVar, zzfux zzfuxVar, zzfux zzfuxVar2, boolean z) {
        zzfwi.m36437EcrQTnpuWeUzy(zzfupVar, "CreativeType is null");
        zzfwi.m36437EcrQTnpuWeUzy(zzfusVar, "ImpressionType is null");
        zzfwi.m36437EcrQTnpuWeUzy(zzfuxVar, "Impression owner is null");
        if (zzfuxVar == zzfux.NONE) {
            throw new IllegalArgumentException("Impression owner is none");
        }
        if (zzfupVar == zzfup.DEFINED_BY_JAVASCRIPT && zzfuxVar == zzfux.NATIVE) {
            throw new IllegalArgumentException("ImpressionType/CreativeType can only be defined as DEFINED_BY_JAVASCRIPT if Impression Owner is JavaScript");
        }
        if (zzfusVar == zzfus.DEFINED_BY_JAVASCRIPT && zzfuxVar == zzfux.NATIVE) {
            throw new IllegalArgumentException("ImpressionType/CreativeType can only be defined as DEFINED_BY_JAVASCRIPT if Impression Owner is JavaScript");
        }
        return new zzful(zzfupVar, zzfusVar, zzfuxVar, zzfuxVar2, z);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final JSONObject m36312EcrQTnpuWeUzy() {
        JSONObject jSONObject = new JSONObject();
        zzfwe.m36427ixm(jSONObject, "impressionOwner", this.f40010zyhKqkFVOX);
        zzfwe.m36427ixm(jSONObject, "mediaEventsOwner", this.f40007EcrQTnpuWeUzy);
        zzfwe.m36427ixm(jSONObject, "creativeType", this.f40008RSAaYb);
        zzfwe.m36427ixm(jSONObject, "impressionType", this.f40011oBRSAaY);
        zzfwe.m36427ixm(jSONObject, "isolateVerificationScripts", Boolean.valueOf(this.f40009ixm));
        return jSONObject;
    }
}
