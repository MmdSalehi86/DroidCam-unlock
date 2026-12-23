package com.google.android.gms.common.data;

import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
public abstract class DataBufferRef {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public int f25613EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public int f25614ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final DataHolder f25615zyhKqkFVOX;

    public boolean equals(Object obj) {
        if (obj instanceof DataBufferRef) {
            DataBufferRef dataBufferRef = (DataBufferRef) obj;
            if (Objects.m28473zyhKqkFVOX(Integer.valueOf(dataBufferRef.f25613EcrQTnpuWeUzy), Integer.valueOf(this.f25613EcrQTnpuWeUzy)) && Objects.m28473zyhKqkFVOX(Integer.valueOf(dataBufferRef.f25614ixm), Integer.valueOf(this.f25614ixm)) && dataBufferRef.f25615zyhKqkFVOX == this.f25615zyhKqkFVOX) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Objects.m28471EcrQTnpuWeUzy(Integer.valueOf(this.f25613EcrQTnpuWeUzy), Integer.valueOf(this.f25614ixm), this.f25615zyhKqkFVOX);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m28335zyhKqkFVOX(int i) {
        boolean z = false;
        if (i >= 0 && i < this.f25615zyhKqkFVOX.getCount()) {
            z = true;
        }
        Preconditions.m28493zyhKqkFVOX(z);
        this.f25613EcrQTnpuWeUzy = i;
        this.f25614ixm = this.f25615zyhKqkFVOX.m28341qkFVOXoB(i);
    }
}
