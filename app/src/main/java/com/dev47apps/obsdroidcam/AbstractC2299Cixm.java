package com.dev47apps.obsdroidcam;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㤽ùổò㰴ÿᐖC㺵µᚂñるåሺiቅxᙀmㅮËやë㰪㝪ჼ㓞㕹ᚼᚱΌᙢ㡃㚧㧷ᠺ㕲ᡓᙏᡈ㰉ℿἋⳒ, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2299Cixm {
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static /* synthetic */ InterfaceC2373wGPDjtfZ m25472EcrQTnpuWeUzy(int i, EnumC2337Cixm enumC2337Cixm, InterfaceC1907DjtfZs interfaceC1907DjtfZs, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        if ((i2 & 2) != 0) {
            enumC2337Cixm = EnumC2337Cixm.SUSPEND;
        }
        if ((i2 & 4) != 0) {
            interfaceC1907DjtfZs = null;
        }
        return m25473zyhKqkFVOX(i, enumC2337Cixm, interfaceC1907DjtfZs);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final InterfaceC2373wGPDjtfZ m25473zyhKqkFVOX(int i, EnumC2337Cixm enumC2337Cixm, InterfaceC1907DjtfZs interfaceC1907DjtfZs) {
        if (i == -2) {
            return enumC2337Cixm == EnumC2337Cixm.SUSPEND ? new eUzyh(InterfaceC2373wGPDjtfZ.f23260RSAaYb.m25670zyhKqkFVOX(), interfaceC1907DjtfZs) : new C1817EcrQTnpuW(1, enumC2337Cixm, interfaceC1907DjtfZs);
        }
        if (i == -1) {
            if (enumC2337Cixm == EnumC2337Cixm.SUSPEND) {
                return new C1817EcrQTnpuW(1, EnumC2337Cixm.DROP_OLDEST, interfaceC1907DjtfZs);
            }
            throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow");
        }
        if (i == 0) {
            return enumC2337Cixm == EnumC2337Cixm.SUSPEND ? new eUzyh(0, interfaceC1907DjtfZs) : new C1817EcrQTnpuW(1, enumC2337Cixm, interfaceC1907DjtfZs);
        }
        if (i != Integer.MAX_VALUE) {
            return enumC2337Cixm == EnumC2337Cixm.SUSPEND ? new eUzyh(i, interfaceC1907DjtfZs) : new C1817EcrQTnpuW(i, enumC2337Cixm, interfaceC1907DjtfZs);
        }
        return new eUzyh(Integer.MAX_VALUE, interfaceC1907DjtfZs);
    }
}
