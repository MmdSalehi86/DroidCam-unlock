package androidx.media3.exoplayer.trackselection;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class TrackSelectionArray {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public int f11109EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final TrackSelection[] f11110zyhKqkFVOX;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || TrackSelectionArray.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.f11110zyhKqkFVOX, ((TrackSelectionArray) obj).f11110zyhKqkFVOX);
    }

    public int hashCode() {
        if (this.f11109EcrQTnpuWeUzy == 0) {
            this.f11109EcrQTnpuWeUzy = 527 + Arrays.hashCode(this.f11110zyhKqkFVOX);
        }
        return this.f11109EcrQTnpuWeUzy;
    }
}
