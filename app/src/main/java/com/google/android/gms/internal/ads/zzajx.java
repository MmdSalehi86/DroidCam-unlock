package com.google.android.gms.internal.ads;

import com.dev47apps.obsdroidcam.DE;

/* JADX INFO: loaded from: classes2.dex */
public final class zzajx implements zzao {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final int f27050EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final float f27051zyhKqkFVOX;

    public zzajx(float f, int i) {
        this.f27051zyhKqkFVOX = f;
        this.f27050EcrQTnpuWeUzy = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzajx.class == obj.getClass()) {
            zzajx zzajxVar = (zzajx) obj;
            if (this.f27051zyhKqkFVOX == zzajxVar.f27051zyhKqkFVOX && this.f27050EcrQTnpuWeUzy == zzajxVar.f27050EcrQTnpuWeUzy) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((Float.floatToIntBits(this.f27051zyhKqkFVOX) + 527) * 31) + this.f27050EcrQTnpuWeUzy;
    }

    public final String toString() {
        float f = this.f27051zyhKqkFVOX;
        int length = String.valueOf(f).length();
        int i = this.f27050EcrQTnpuWeUzy;
        StringBuilder sb = new StringBuilder(length + 47 + String.valueOf(i).length());
        sb.append("smta: captureFrameRate=");
        sb.append(f);
        sb.append(", svcTemporalLayerCount=");
        sb.append(i);
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzao
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public /* synthetic */ void mo29511zyhKqkFVOX(zzam zzamVar) {
        DE.m17231zyhKqkFVOX(this, zzamVar);
    }
}
