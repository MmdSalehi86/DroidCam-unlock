package com.dev47apps.obsdroidcam;

import android.content.Context;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᅂGᅪP㩦Dᑼj㝗Çᤌt㲠âᭉÛ㡛fℜÁ㪹àᣧZᓎè㐹Ù㡧s, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public final class GPDjtfZs extends WeUzyhKqkFV {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final InterfaceC2192KqkFVOXoB f20524EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final String f20525RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final InterfaceC2192KqkFVOXoB f20526ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Context f20527zyhKqkFVOX;

    public GPDjtfZs(Context context, InterfaceC2192KqkFVOXoB interfaceC2192KqkFVOXoB, InterfaceC2192KqkFVOXoB interfaceC2192KqkFVOXoB2, String str) {
        if (context == null) {
            throw new NullPointerException("Null applicationContext");
        }
        this.f20527zyhKqkFVOX = context;
        if (interfaceC2192KqkFVOXoB == null) {
            throw new NullPointerException("Null wallClock");
        }
        this.f20524EcrQTnpuWeUzy = interfaceC2192KqkFVOXoB;
        if (interfaceC2192KqkFVOXoB2 == null) {
            throw new NullPointerException("Null monotonicClock");
        }
        this.f20526ixm = interfaceC2192KqkFVOXoB2;
        if (str == null) {
            throw new NullPointerException("Null backendName");
        }
        this.f20525RSAaYb = str;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof WeUzyhKqkFV) {
            WeUzyhKqkFV weUzyhKqkFV = (WeUzyhKqkFV) obj;
            if (this.f20527zyhKqkFVOX.equals(weUzyhKqkFV.mo22153EcrQTnpuWeUzy()) && this.f20524EcrQTnpuWeUzy.equals(weUzyhKqkFV.mo22156oBRSAaY()) && this.f20526ixm.equals(weUzyhKqkFV.mo22154RSAaYb()) && this.f20525RSAaYb.equals(weUzyhKqkFV.mo22155ixm())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((this.f20527zyhKqkFVOX.hashCode() ^ 1000003) * 1000003) ^ this.f20524EcrQTnpuWeUzy.hashCode()) * 1000003) ^ this.f20526ixm.hashCode()) * 1000003) ^ this.f20525RSAaYb.hashCode();
    }

    public String toString() {
        return "CreationContext{applicationContext=" + this.f20527zyhKqkFVOX + ", wallClock=" + this.f20524EcrQTnpuWeUzy + ", monotonicClock=" + this.f20526ixm + ", backendName=" + this.f20525RSAaYb + "}";
    }

    @Override // com.dev47apps.obsdroidcam.WeUzyhKqkFV
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public Context mo22153EcrQTnpuWeUzy() {
        return this.f20527zyhKqkFVOX;
    }

    @Override // com.dev47apps.obsdroidcam.WeUzyhKqkFV
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public InterfaceC2192KqkFVOXoB mo22154RSAaYb() {
        return this.f20526ixm;
    }

    @Override // com.dev47apps.obsdroidcam.WeUzyhKqkFV
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public String mo22155ixm() {
        return this.f20525RSAaYb;
    }

    @Override // com.dev47apps.obsdroidcam.WeUzyhKqkFV
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public InterfaceC2192KqkFVOXoB mo22156oBRSAaY() {
        return this.f20524EcrQTnpuWeUzy;
    }
}
