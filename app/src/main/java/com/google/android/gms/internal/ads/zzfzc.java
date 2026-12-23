package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfzc {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final boolean f40287EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzfzf f40288zyhKqkFVOX;

    public zzfzc(zzfzf zzfzfVar) {
        this.f40288zyhKqkFVOX = zzfzfVar;
        this.f40287EcrQTnpuWeUzy = zzfzfVar != null;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static zzfzc m36598EcrQTnpuWeUzy(Context context, String str, String str2) {
        zzfzf zzfzdVar;
        try {
            try {
                try {
                    IBinder iBinderM28873RSAaYb = DynamiteModule.m28871oBRSAaY(context, DynamiteModule.f26137EcrQTnpuWeUzy, ModuleDescriptor.MODULE_ID).m28873RSAaYb("com.google.android.gms.gass.internal.clearcut.GassDynamiteClearcutLogger");
                    if (iBinderM28873RSAaYb == null) {
                        zzfzdVar = null;
                    } else {
                        IInterface iInterfaceQueryLocalInterface = iBinderM28873RSAaYb.queryLocalInterface("com.google.android.gms.gass.internal.clearcut.IGassClearcut");
                        zzfzdVar = iInterfaceQueryLocalInterface instanceof zzfzf ? (zzfzf) iInterfaceQueryLocalInterface : new zzfzd(iBinderM28873RSAaYb);
                    }
                    zzfzdVar.mo36604x35754268(ObjectWrapper.m28858xa7fb02d5(context), str, null);
                    Log.i("GASS", "GassClearcutLogger Initialized.");
                    return new zzfzc(zzfzdVar);
                } catch (Exception e) {
                    throw new zzfyf(e);
                }
            } catch (RemoteException | zzfyf | NullPointerException | SecurityException unused) {
                Log.d("GASS", "Cannot dynamite load clearcut");
                return new zzfzc(new zzfzg());
            }
        } catch (Exception e2) {
            throw new zzfyf(e2);
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static zzfzc m36599ixm() {
        zzfzg zzfzgVar = new zzfzg();
        Log.d("GASS", "Clearcut logging disabled");
        return new zzfzc(zzfzgVar);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzfzb m36600zyhKqkFVOX(byte[] bArr) {
        return new zzfzb(this, bArr, null);
    }
}
