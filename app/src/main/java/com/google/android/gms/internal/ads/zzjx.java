package com.google.android.gms.internal.ads;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzjx {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public zziz f43881EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Map f43882zyhKqkFVOX;

    public /* synthetic */ zzjx(zzlh zzlhVar, int i, byte[] bArr) {
        Objects.requireNonNull(zzlhVar);
        this.f43882zyhKqkFVOX = new HashMap();
        this.f43881EcrQTnpuWeUzy = zziz.f43770EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final zziz m40190EcrQTnpuWeUzy(zziz zzizVar, List list) {
        zziy zziyVar = new zziy(zzizVar, null);
        HashSet hashSet = new HashSet(list);
        for (String str : zzizVar.m40146zyhKqkFVOX()) {
            if (!hashSet.contains(str)) {
                zziyVar.m40141jtfZsNJMlC(str);
            }
        }
        return zziyVar.m40142qkFVOXoBRSAaY();
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final /* synthetic */ void m40191zyhKqkFVOX(zziz zzizVar) {
        for (Map.Entry entry : new HashMap(this.f43882zyhKqkFVOX).entrySet()) {
            zzja zzjaVar = (zzja) entry.getKey();
            List list = (List) entry.getValue();
            if (!m40190EcrQTnpuWeUzy(zzizVar, list).equals(m40190EcrQTnpuWeUzy(this.f43881EcrQTnpuWeUzy, list))) {
                zzjaVar.m40147zyhKqkFVOX();
            }
        }
        this.f43881EcrQTnpuWeUzy = zzizVar;
    }
}
