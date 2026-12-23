package com.dev47apps.obsdroidcam;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.he, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0711he {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Class f19130EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Class f19131zyhKqkFVOX;

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.he$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public @interface zyhKqkFVOX {
    }

    public C0711he(Class cls, Class cls2) {
        this.f19131zyhKqkFVOX = cls;
        this.f19130EcrQTnpuWeUzy = cls2;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static C0711he m20423EcrQTnpuWeUzy(Class cls) {
        return new C0711he(zyhKqkFVOX.class, cls);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static C0711he m20424zyhKqkFVOX(Class cls, Class cls2) {
        return new C0711he(cls, cls2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0711he.class != obj.getClass()) {
            return false;
        }
        C0711he c0711he = (C0711he) obj;
        if (this.f19130EcrQTnpuWeUzy.equals(c0711he.f19130EcrQTnpuWeUzy)) {
            return this.f19131zyhKqkFVOX.equals(c0711he.f19131zyhKqkFVOX);
        }
        return false;
    }

    public int hashCode() {
        return (this.f19130EcrQTnpuWeUzy.hashCode() * 31) + this.f19131zyhKqkFVOX.hashCode();
    }

    public String toString() {
        if (this.f19131zyhKqkFVOX == zyhKqkFVOX.class) {
            return this.f19130EcrQTnpuWeUzy.getName();
        }
        return "@" + this.f19131zyhKqkFVOX.getName() + " " + this.f19130EcrQTnpuWeUzy.getName();
    }
}
