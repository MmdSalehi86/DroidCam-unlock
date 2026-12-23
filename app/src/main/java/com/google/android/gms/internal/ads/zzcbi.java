package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.Objects;
import java.util.WeakHashMap;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes2.dex */
final class zzcbi implements Callable {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final /* synthetic */ zzcbk f31313EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final /* synthetic */ Context f31314zyhKqkFVOX;

    public zzcbi(zzcbk zzcbkVar, Context context) {
        this.f31314zyhKqkFVOX = context;
        Objects.requireNonNull(zzcbkVar);
        this.f31313EcrQTnpuWeUzy = zzcbkVar;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0038  */
    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() {
        zzcbh zzcbhVarM32080zyhKqkFVOX;
        zzcbk zzcbkVar = this.f31313EcrQTnpuWeUzy;
        WeakHashMap weakHashMapM32081EcrQTnpuWeUzy = zzcbkVar.m32081EcrQTnpuWeUzy();
        Context context = this.f31314zyhKqkFVOX;
        zzcbj zzcbjVar = (zzcbj) weakHashMapM32081EcrQTnpuWeUzy.get(context);
        if (zzcbjVar != null) {
            if (zzcbjVar.f31316zyhKqkFVOX + ((Long) zzbkf.f30476RSAaYb.m31482oBRSAaY()).longValue() < com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28736zyhKqkFVOX()) {
                zzcbhVarM32080zyhKqkFVOX = new zzcbg(context).m32080zyhKqkFVOX();
            } else {
                zzcbhVarM32080zyhKqkFVOX = new zzcbg(context, zzcbjVar.f31315EcrQTnpuWeUzy).m32080zyhKqkFVOX();
            }
        } else {
            zzcbhVarM32080zyhKqkFVOX = new zzcbg(context).m32080zyhKqkFVOX();
        }
        zzcbkVar.m32081EcrQTnpuWeUzy().put(context, new zzcbj(zzcbkVar, zzcbhVarM32080zyhKqkFVOX));
        return zzcbhVarM32080zyhKqkFVOX;
    }
}
