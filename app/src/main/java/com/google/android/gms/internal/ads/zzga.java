package com.google.android.gms.internal.ads;

import com.dev47apps.obsdroidcam.DE;

/* JADX INFO: loaded from: classes2.dex */
public final class zzga implements zzao {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final float f40308EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final float f40309zyhKqkFVOX;

    public zzga(float f, float f2) {
        boolean z = false;
        if (f >= -90.0f && f <= 90.0f && f2 >= -180.0f && f2 <= 180.0f) {
            z = true;
        }
        zzgtj.m37377EcrQTnpuWeUzy(z, "Invalid latitude or longitude");
        this.f40309zyhKqkFVOX = f;
        this.f40308EcrQTnpuWeUzy = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzga.class == obj.getClass()) {
            zzga zzgaVar = (zzga) obj;
            if (this.f40309zyhKqkFVOX == zzgaVar.f40309zyhKqkFVOX && this.f40308EcrQTnpuWeUzy == zzgaVar.f40308EcrQTnpuWeUzy) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((Float.floatToIntBits(this.f40309zyhKqkFVOX) + 527) * 31) + Float.floatToIntBits(this.f40308EcrQTnpuWeUzy);
    }

    public final String toString() {
        float f = this.f40309zyhKqkFVOX;
        int length = String.valueOf(f).length();
        float f2 = this.f40308EcrQTnpuWeUzy;
        StringBuilder sb = new StringBuilder(length + 26 + String.valueOf(f2).length());
        sb.append("xyz: latitude=");
        sb.append(f);
        sb.append(", longitude=");
        sb.append(f2);
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzao
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public /* synthetic */ void mo29511zyhKqkFVOX(zzam zzamVar) {
        DE.m17231zyhKqkFVOX(this, zzamVar);
    }
}
