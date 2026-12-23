package com.dev47apps.obsdroidcam;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.on, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1033on {
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final Object m21105EcrQTnpuWeUzy(A0 a0, String str, C0645g1 c0645g1, InterfaceC2287lCixm interfaceC2287lCixm) {
        N.m18278jtfZsNJMlC(a0, "<this>");
        N.m18278jtfZsNJMlC(str, "discriminator");
        N.m18278jtfZsNJMlC(c0645g1, "element");
        N.m18278jtfZsNJMlC(interfaceC2287lCixm, "deserializer");
        return new C1183s1(a0, c0645g1, str, interfaceC2287lCixm.getDescriptor()).mo17356qkFVOXoB(interfaceC2287lCixm);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final Object m21106zyhKqkFVOX(A0 a0, N0 n0, InterfaceC2287lCixm interfaceC2287lCixm) {
        puWeUzyh c0868l1;
        N.m18278jtfZsNJMlC(a0, "<this>");
        N.m18278jtfZsNJMlC(n0, "element");
        N.m18278jtfZsNJMlC(interfaceC2287lCixm, "deserializer");
        if (n0 instanceof C0645g1) {
            c0868l1 = new C1183s1(a0, (C0645g1) n0, null, null, 12, null);
        } else if (n0 instanceof B0) {
            c0868l1 = new C1273u1(a0, (B0) n0);
        } else {
            if (!(n0 instanceof C0377a1 ? true : N.m18265EcrQTnpuWeUzy(n0, C0555e1.f18870VOXoBRSAa))) {
                throw new C0572ea();
            }
            c0868l1 = new C0868l1(a0, (AbstractC0823k1) n0);
        }
        return c0868l1.mo17356qkFVOXoB(interfaceC2287lCixm);
    }
}
