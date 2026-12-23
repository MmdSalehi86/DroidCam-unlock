package com.dev47apps.obsdroidcam;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㛏ÏⴐÂᚢqᅊÍⰽkᦽFᤗV㓎ç㮞O㡊Õ㡽Ø㫌X㹭Þ, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C2189qkFVOX {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static volatile C2189qkFVOX f22853EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Set f22854zyhKqkFVOX = new HashSet();

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static C2189qkFVOX m25243zyhKqkFVOX() {
        C2189qkFVOX c2189qkFVOX;
        C2189qkFVOX c2189qkFVOX2 = f22853EcrQTnpuWeUzy;
        if (c2189qkFVOX2 != null) {
            return c2189qkFVOX2;
        }
        synchronized (C2189qkFVOX.class) {
            try {
                c2189qkFVOX = f22853EcrQTnpuWeUzy;
                if (c2189qkFVOX == null) {
                    c2189qkFVOX = new C2189qkFVOX();
                    f22853EcrQTnpuWeUzy = c2189qkFVOX;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c2189qkFVOX;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public Set m25244EcrQTnpuWeUzy() {
        Set setUnmodifiableSet;
        synchronized (this.f22854zyhKqkFVOX) {
            setUnmodifiableSet = Collections.unmodifiableSet(this.f22854zyhKqkFVOX);
        }
        return setUnmodifiableSet;
    }
}
