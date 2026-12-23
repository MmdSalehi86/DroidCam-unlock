package com.google.android.gms.common.api;

/* JADX INFO: loaded from: classes2.dex */
public class ApiException extends Exception {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Status f25169hKqkFVOX;

    public ApiException(Status status) {
        int iM27985AaYbLdH = status.m27985AaYbLdH();
        String strM27991oBRSAaYb = status.m27991oBRSAaYb() != null ? status.m27991oBRSAaYb() : "";
        StringBuilder sb = new StringBuilder(String.valueOf(iM27985AaYbLdH).length() + 2 + String.valueOf(strM27991oBRSAaYb).length());
        sb.append(iM27985AaYbLdH);
        sb.append(": ");
        sb.append(strM27991oBRSAaYb);
        super(sb.toString());
        this.f25169hKqkFVOX = status;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public int m27908EcrQTnpuWeUzy() {
        return this.f25169hKqkFVOX.m27985AaYbLdH();
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public Status m27909zyhKqkFVOX() {
        return this.f25169hKqkFVOX;
    }
}
