package com.google.android.gms.internal.ads;

import com.dev47apps.obsdroidcam.DE;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class zzakr implements zzao {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzakq f27235EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzakq f27236ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final float f27237zyhKqkFVOX;

    public zzakr(float f, zzakq zzakqVar, zzakq zzakqVar2) {
        this.f27237zyhKqkFVOX = f;
        this.f27235EcrQTnpuWeUzy = zzakqVar;
        this.f27236ixm = zzakqVar2;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static zzakr m29592EcrQTnpuWeUzy(float f, int i, int i2) {
        zzakq zzakqVarM29591zyhKqkFVOX = zzakq.m29591zyhKqkFVOX(i);
        zzakq zzakqVarM29591zyhKqkFVOX2 = zzakq.m29591zyhKqkFVOX(i2);
        if (f <= 0.0f && zzakqVarM29591zyhKqkFVOX == null && zzakqVarM29591zyhKqkFVOX2 == null) {
            return null;
        }
        return new zzakr(f, zzakqVarM29591zyhKqkFVOX, zzakqVarM29591zyhKqkFVOX2);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzakr)) {
            return false;
        }
        zzakr zzakrVar = (zzakr) obj;
        return Float.compare(this.f27237zyhKqkFVOX, zzakrVar.f27237zyhKqkFVOX) == 0 && Objects.equals(this.f27235EcrQTnpuWeUzy, zzakrVar.f27235EcrQTnpuWeUzy) && Objects.equals(this.f27236ixm, zzakrVar.f27236ixm);
    }

    public final int hashCode() {
        int iFloatToIntBits = Float.floatToIntBits(this.f27237zyhKqkFVOX) * 31;
        zzakq zzakqVar = this.f27235EcrQTnpuWeUzy;
        int iHashCode = (iFloatToIntBits + (zzakqVar != null ? zzakqVar.hashCode() : 0)) * 31;
        zzakq zzakqVar2 = this.f27236ixm;
        return iHashCode + (zzakqVar2 != null ? zzakqVar2.hashCode() : 0);
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f27235EcrQTnpuWeUzy);
        String strValueOf2 = String.valueOf(this.f27236ixm);
        float f = this.f27237zyhKqkFVOX;
        int length = String.valueOf(f).length();
        StringBuilder sb = new StringBuilder(length + 37 + strValueOf.length() + 10 + strValueOf2.length());
        sb.append("ReplayGain Xing/Info: peak=");
        sb.append(f);
        sb.append(", field 1=");
        sb.append(strValueOf);
        sb.append(", field 2=");
        sb.append(strValueOf2);
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzao
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public /* synthetic */ void mo29511zyhKqkFVOX(zzam zzamVar) {
        DE.m17231zyhKqkFVOX(this, zzamVar);
    }
}
