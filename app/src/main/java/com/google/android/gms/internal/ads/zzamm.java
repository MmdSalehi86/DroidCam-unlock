package com.google.android.gms.internal.ads;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class zzamm implements zzahf {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzhaf f27488EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final int f27489zyhKqkFVOX;

    public zzamm(int i, int[] iArr) {
        this.f27489zyhKqkFVOX = i;
        this.f27488EcrQTnpuWeUzy = iArr != null ? zzhaf.m37713jtfZsNJMlC(iArr) : zzhaf.m37712zyhKqkFVOX();
    }

    public final String toString() {
        zzhaf zzhafVar = this.f27488EcrQTnpuWeUzy;
        ArrayList arrayList = new ArrayList(zzhafVar.m37717puWeUzyhK());
        for (int i = 0; i < zzhafVar.m37717puWeUzyhK(); i++) {
            arrayList.add(zzfl.m35719tfZsNJMlCixm(zzhafVar.m37716lCixm(i)));
        }
        String strM35719tfZsNJMlCixm = zzfl.m35719tfZsNJMlCixm(this.f27489zyhKqkFVOX);
        String string = arrayList.toString();
        StringBuilder sb = new StringBuilder(strM35719tfZsNJMlCixm.length() + 37 + string.length() + 1);
        sb.append("UnsupportedBrands{major=");
        sb.append(strM35719tfZsNJMlCixm);
        sb.append(", compatible=");
        sb.append(string);
        sb.append("}");
        return sb.toString();
    }
}
