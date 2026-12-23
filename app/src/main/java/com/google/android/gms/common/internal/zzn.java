package com.google.android.gms.common.internal;

import android.content.ComponentName;

/* JADX INFO: loaded from: classes2.dex */
public final class zzn {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final String f25864EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final int f25865RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final ComponentName f25866ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final String f25867zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final boolean f25868oBRSAaY;

    public zzn(String str, String str2, int i, boolean z) {
        Preconditions.m28491qkFVOXoBRSAaY(str);
        this.f25867zyhKqkFVOX = str;
        Preconditions.m28491qkFVOXoBRSAaY(str2);
        this.f25864EcrQTnpuWeUzy = str2;
        this.f25866ixm = null;
        this.f25865RSAaYb = 4225;
        this.f25868oBRSAaY = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzn)) {
            return false;
        }
        zzn zznVar = (zzn) obj;
        return Objects.m28473zyhKqkFVOX(this.f25867zyhKqkFVOX, zznVar.f25867zyhKqkFVOX) && Objects.m28473zyhKqkFVOX(this.f25864EcrQTnpuWeUzy, zznVar.f25864EcrQTnpuWeUzy) && Objects.m28473zyhKqkFVOX(this.f25866ixm, zznVar.f25866ixm) && this.f25868oBRSAaY == zznVar.f25868oBRSAaY;
    }

    public final int hashCode() {
        return Objects.m28471EcrQTnpuWeUzy(this.f25867zyhKqkFVOX, this.f25864EcrQTnpuWeUzy, this.f25866ixm, 4225, Boolean.valueOf(this.f25868oBRSAaY));
    }

    public final String toString() {
        String str = this.f25867zyhKqkFVOX;
        if (str != null) {
            return str;
        }
        ComponentName componentName = this.f25866ixm;
        Preconditions.m28484qkFVOXoB(componentName);
        return componentName.flattenToString();
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final String m28635EcrQTnpuWeUzy() {
        return this.f25864EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final boolean m28636RSAaYb() {
        return this.f25868oBRSAaY;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final ComponentName m28637ixm() {
        return this.f25866ixm;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final String m28638zyhKqkFVOX() {
        return this.f25867zyhKqkFVOX;
    }
}
