package com.dev47apps.obsdroidcam;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᗝnỵÌ㒟pᘤuⴔWᛘõႁe㱅UჀÈ㮘ÉᇧÚ㸽zᨮûᚥyẨÅᬨÃ㘶Ä, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public abstract class npuWeUzy {
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static long m22787zyhKqkFVOX(long j) {
        long jFloor;
        long j2;
        if (j < 3600) {
            jFloor = (long) Math.floor(j / 600.0d);
            j2 = 10;
        } else {
            jFloor = (long) Math.floor(j / 3600.0d);
            j2 = 60;
        }
        return jFloor * j2;
    }
}
