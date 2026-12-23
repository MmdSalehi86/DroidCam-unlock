package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.RemoteException;
import com.google.android.gms.ads.nativead.NativeAd;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbyi extends NativeAd.AdChoicesInfo {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public String f31106EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final List f31107zyhKqkFVOX = new ArrayList();

    public zzbyi(zzblx zzblxVar) {
        try {
            this.f31106EcrQTnpuWeUzy = zzblxVar.mo31490EcrQTnpuWeUzy();
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("", e);
            this.f31106EcrQTnpuWeUzy = "";
        }
        try {
            for (Object obj : zzblxVar.zzc()) {
                zzbme zzbmeVarM31520hKqkFVOXoBRS = obj instanceof IBinder ? zzbmd.m31520hKqkFVOXoBRS((IBinder) obj) : null;
                if (zzbmeVarM31520hKqkFVOXoBRS != null) {
                    this.f31107zyhKqkFVOX.add(new zzbyk(zzbmeVarM31520hKqkFVOXoBRS));
                }
            }
        } catch (RemoteException e2) {
            com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("", e2);
        }
    }
}
