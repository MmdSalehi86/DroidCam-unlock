package com.dev47apps.obsdroidcam;

import java.util.Arrays;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㘨X㲞ÞᅇöᶗÒᏢä㘦oႾBᾅíㅚü㦨Î㻷Ô㡝ýዖR㔖SᚠAၾÑ㺟a㔴ê㵣ã㘧æㄴY, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public final class XoBRSAaY {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final byte[] f22745EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final C1944fZsNJMlCixm f22746zyhKqkFVOX;

    public XoBRSAaY(C1944fZsNJMlCixm c1944fZsNJMlCixm, byte[] bArr) {
        if (c1944fZsNJMlCixm == null) {
            throw new NullPointerException("encoding is null");
        }
        if (bArr == null) {
            throw new NullPointerException("bytes is null");
        }
        this.f22746zyhKqkFVOX = c1944fZsNJMlCixm;
        this.f22745EcrQTnpuWeUzy = bArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XoBRSAaY)) {
            return false;
        }
        XoBRSAaY xoBRSAaY = (XoBRSAaY) obj;
        if (this.f22746zyhKqkFVOX.equals(xoBRSAaY.f22746zyhKqkFVOX)) {
            return Arrays.equals(this.f22745EcrQTnpuWeUzy, xoBRSAaY.f22745EcrQTnpuWeUzy);
        }
        return false;
    }

    public int hashCode() {
        return ((this.f22746zyhKqkFVOX.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f22745EcrQTnpuWeUzy);
    }

    public String toString() {
        return "EncodedPayload{encoding=" + this.f22746zyhKqkFVOX + ", bytes=[...]}";
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public C1944fZsNJMlCixm m25065EcrQTnpuWeUzy() {
        return this.f22746zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public byte[] m25066zyhKqkFVOX() {
        return this.f22745EcrQTnpuWeUzy;
    }
}
