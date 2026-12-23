package com.dev47apps.obsdroidcam;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.u2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1274u2 {

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.u2$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public /* synthetic */ class zyhKqkFVOX {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static final /* synthetic */ int[] f20098zyhKqkFVOX;

        static {
            int[] iArr = new int[A2.values().length];
            try {
                iArr[A2.SYNCHRONIZED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[A2.PUBLICATION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[A2.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f20098zyhKqkFVOX = iArr;
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static InterfaceC1049p2 m21560EcrQTnpuWeUzy(A2 a2, gwGPDjtfZ gwgpdjtfz) {
        N.m18278jtfZsNJMlC(a2, "mode");
        N.m18278jtfZsNJMlC(gwgpdjtfz, "initializer");
        int i = zyhKqkFVOX.f20098zyhKqkFVOX[a2.ordinal()];
        if (i == 1) {
            return new C0806jl(gwgpdjtfz, null, 2, null);
        }
        if (i == 2) {
            return new C0260Kg(gwgpdjtfz);
        }
        if (i == 3) {
            return new To(gwgpdjtfz);
        }
        throw new C0572ea();
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static InterfaceC1049p2 m21561zyhKqkFVOX(gwGPDjtfZ gwgpdjtfz) {
        N.m18278jtfZsNJMlC(gwgpdjtfz, "initializer");
        return new C0806jl(gwgpdjtfz, null, 2, null);
    }
}
