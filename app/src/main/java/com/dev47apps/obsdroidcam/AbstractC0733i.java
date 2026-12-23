package com.dev47apps.obsdroidcam;

import java.util.ArrayList;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0733i {
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static /* synthetic */ Object m20442EcrQTnpuWeUzy(Object obj, int i, AbstractC2384x95afd76d abstractC2384x95afd76d) {
        if ((i & 1) != 0) {
            obj = null;
        }
        return m20444zyhKqkFVOX(obj);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final Object m20443ixm(Object obj, Object obj2) {
        if (obj == null) {
            return m20444zyhKqkFVOX(obj2);
        }
        if (obj instanceof ArrayList) {
            N.m18267RSAaYb(obj, "null cannot be cast to non-null type java.util.ArrayList<E of kotlinx.coroutines.internal.InlineList>");
            ((ArrayList) obj).add(obj2);
            return m20444zyhKqkFVOX(obj);
        }
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(obj);
        arrayList.add(obj2);
        return m20444zyhKqkFVOX(arrayList);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static Object m20444zyhKqkFVOX(Object obj) {
        return obj;
    }
}
