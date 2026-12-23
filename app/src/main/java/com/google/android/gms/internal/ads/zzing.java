package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class zzing implements zzimu {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final List f43714EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final List f43715zyhKqkFVOX;

    static {
        zzimv.m40054zyhKqkFVOX(Collections.EMPTY_SET);
    }

    public /* synthetic */ zzing(List list, List list2, zzine zzineVar) {
        this.f43715zyhKqkFVOX = list;
        this.f43714EcrQTnpuWeUzy = list2;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static zzinf m40069zyhKqkFVOX(int i, int i2) {
        return new zzinf(i, i2, null);
    }

    @Override // com.google.android.gms.internal.ads.zzinj
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final Set mo27186EcrQTnpuWeUzy() {
        List list = this.f43715zyhKqkFVOX;
        int size = list.size();
        List list2 = this.f43714EcrQTnpuWeUzy;
        ArrayList arrayList = new ArrayList(list2.size());
        int size2 = list2.size();
        for (int i = 0; i < size2; i++) {
            Collection collection = (Collection) ((zzind) list2.get(i)).mo27186EcrQTnpuWeUzy();
            size += collection.size();
            arrayList.add(collection);
        }
        HashSet hashSetM40045EcrQTnpuWeUzy = zzimr.m40045EcrQTnpuWeUzy(size);
        int size3 = list.size();
        for (int i2 = 0; i2 < size3; i2++) {
            Object objMo27186EcrQTnpuWeUzy = ((zzind) list.get(i2)).mo27186EcrQTnpuWeUzy();
            objMo27186EcrQTnpuWeUzy.getClass();
            hashSetM40045EcrQTnpuWeUzy.add(objMo27186EcrQTnpuWeUzy);
        }
        int size4 = arrayList.size();
        for (int i3 = 0; i3 < size4; i3++) {
            for (Object obj : (Collection) arrayList.get(i3)) {
                obj.getClass();
                hashSetM40045EcrQTnpuWeUzy.add(obj);
            }
        }
        return Collections.unmodifiableSet(hashSetM40045EcrQTnpuWeUzy);
    }
}
