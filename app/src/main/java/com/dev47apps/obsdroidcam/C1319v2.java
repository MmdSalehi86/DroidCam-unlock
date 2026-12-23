package com.dev47apps.obsdroidcam;

import java.util.logging.Logger;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.v2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1319v2 {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public volatile Logger f20144EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final String f20145zyhKqkFVOX;

    public C1319v2(Class cls) {
        this.f20145zyhKqkFVOX = cls.getName();
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public Logger m21635zyhKqkFVOX() {
        Logger logger = this.f20144EcrQTnpuWeUzy;
        if (logger != null) {
            return logger;
        }
        synchronized (this) {
            try {
                Logger logger2 = this.f20144EcrQTnpuWeUzy;
                if (logger2 != null) {
                    return logger2;
                }
                Logger logger3 = Logger.getLogger(this.f20145zyhKqkFVOX);
                this.f20144EcrQTnpuWeUzy = logger3;
                return logger3;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
