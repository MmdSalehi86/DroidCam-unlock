package com.dev47apps.obsdroidcam;

import android.util.SparseArray;
import java.util.HashMap;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.md, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0933md {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static HashMap f19538EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static SparseArray f19539zyhKqkFVOX = new SparseArray();

    static {
        HashMap map = new HashMap();
        f19538EcrQTnpuWeUzy = map;
        map.put(EnumC0888ld.DEFAULT, 0);
        f19538EcrQTnpuWeUzy.put(EnumC0888ld.VERY_LOW, 1);
        f19538EcrQTnpuWeUzy.put(EnumC0888ld.HIGHEST, 2);
        for (EnumC0888ld enumC0888ld : f19538EcrQTnpuWeUzy.keySet()) {
            f19539zyhKqkFVOX.append(((Integer) f19538EcrQTnpuWeUzy.get(enumC0888ld)).intValue(), enumC0888ld);
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static EnumC0888ld m20784EcrQTnpuWeUzy(int i) {
        EnumC0888ld enumC0888ld = (EnumC0888ld) f19539zyhKqkFVOX.get(i);
        if (enumC0888ld != null) {
            return enumC0888ld;
        }
        throw new IllegalArgumentException("Unknown Priority for value " + i);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static int m20785zyhKqkFVOX(EnumC0888ld enumC0888ld) {
        Integer num = (Integer) f19538EcrQTnpuWeUzy.get(enumC0888ld);
        if (num != null) {
            return num.intValue();
        }
        throw new IllegalStateException("PriorityMapping is missing known Priority value " + enumC0888ld);
    }
}
