package com.google.android.gms.common.internal;

/* JADX INFO: loaded from: classes2.dex */
public final class GmsLogger {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final String f25752EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final String f25753zyhKqkFVOX;

    public GmsLogger(String str, String str2) {
        Preconditions.m28489zyhKq(str, "log tag cannot be null");
        Preconditions.m28485ixm(str.length() <= 23, "tag \"%s\" is longer than the %d character maximum", str, 23);
        this.f25753zyhKqkFVOX = str;
        this.f25752EcrQTnpuWeUzy = (str2 == null || str2.length() <= 0) ? null : str2;
    }
}
