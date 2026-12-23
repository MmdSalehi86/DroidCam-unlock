package com.google.android.gms.ads.internal.client;

import android.os.RemoteException;
import com.google.android.gms.ads.MuteThisAdReason;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdh implements MuteThisAdReason {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzdg f24033EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final String f24034zyhKqkFVOX;

    public zzdh(zzdg zzdgVar) {
        String strMo26700ixm;
        this.f24033EcrQTnpuWeUzy = zzdgVar;
        try {
            strMo26700ixm = zzdgVar.mo26700ixm();
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("", e);
            strMo26700ixm = null;
        }
        this.f24034zyhKqkFVOX = strMo26700ixm;
    }

    public final String toString() {
        return this.f24034zyhKqkFVOX;
    }
}
