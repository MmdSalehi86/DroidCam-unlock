package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class zyhKqkFVOX {
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static Iterator m43904EcrQTnpuWeUzy(Map map) {
        return new zzaj(map.keySet().iterator());
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static zzao m43905zyhKqkFVOX(zzak zzakVar, zzao zzaoVar, zzg zzgVar, List list) {
        if (zzakVar.mo42277qkFVOXoBRSAaY(zzaoVar.zzc())) {
            zzao zzaoVarMo42279MlCixm = zzakVar.mo42279MlCixm(zzaoVar.zzc());
            if (zzaoVarMo42279MlCixm instanceof zzai) {
                return ((zzai) zzaoVarMo42279MlCixm).mo42290zyhKqkFVOX(zzgVar, list);
            }
            throw new IllegalArgumentException(String.format("%s is not a function", zzaoVar.zzc()));
        }
        if (!"hasOwnProperty".equals(zzaoVar.zzc())) {
            throw new IllegalArgumentException(String.format("Object has no function %s", zzaoVar.zzc()));
        }
        zzh.m42596zyhKqkFVOX("hasOwnProperty", 1, list);
        return zzakVar.mo42277qkFVOXoBRSAaY(zzgVar.m42492zyhKqkFVOX((zzao) list.get(0)).zzc()) ? zzao.f46134xm : zzao.f46130sNJMlCixm;
    }
}
