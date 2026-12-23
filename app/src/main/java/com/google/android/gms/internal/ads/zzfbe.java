package com.google.android.gms.internal.ads;

import android.content.Context;
import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.io.IOException;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfbe implements zzfck {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzhcg f38732EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final VersionInfoParcel f38733RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzfky f38734ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Context f38735zyhKqkFVOX;

    public zzfbe(Context context, zzhcg zzhcgVar, zzfky zzfkyVar, VersionInfoParcel versionInfoParcel) {
        this.f38735zyhKqkFVOX = context;
        this.f38732EcrQTnpuWeUzy = zzhcgVar;
        this.f38734ixm = zzfkyVar;
        this.f38733RSAaYb = versionInfoParcel;
    }

    @Override // com.google.android.gms.internal.ads.zzfck
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final int mo35223EcrQTnpuWeUzy() {
        return 53;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0044 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:14:0x0046 A[Catch: IOException -> 0x002d, TryCatch #0 {IOException -> 0x002d, blocks: (B:2:0x0000, B:4:0x0015, B:6:0x0027, B:11:0x0032, B:16:0x0058, B:17:0x007c, B:19:0x008e, B:21:0x00a4, B:23:0x00ad, B:28:0x00d3, B:30:0x00f1, B:31:0x0115, B:33:0x0120, B:26:0x00c1, B:14:0x0046), top: B:37:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:16:0x0058 A[Catch: IOException -> 0x002d, TryCatch #0 {IOException -> 0x002d, blocks: (B:2:0x0000, B:4:0x0015, B:6:0x0027, B:11:0x0032, B:16:0x0058, B:17:0x007c, B:19:0x008e, B:21:0x00a4, B:23:0x00ad, B:28:0x00d3, B:30:0x00f1, B:31:0x0115, B:33:0x0120, B:26:0x00c1, B:14:0x0046), top: B:37:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x00bf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x00c1 A[Catch: IOException -> 0x002d, TryCatch #0 {IOException -> 0x002d, blocks: (B:2:0x0000, B:4:0x0015, B:6:0x0027, B:11:0x0032, B:16:0x0058, B:17:0x007c, B:19:0x008e, B:21:0x00a4, B:23:0x00ad, B:28:0x00d3, B:30:0x00f1, B:31:0x0115, B:33:0x0120, B:26:0x00c1, B:14:0x0046), top: B:37:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x00d3 A[Catch: IOException -> 0x002d, TryCatch #0 {IOException -> 0x002d, blocks: (B:2:0x0000, B:4:0x0015, B:6:0x0027, B:11:0x0032, B:16:0x0058, B:17:0x007c, B:19:0x008e, B:21:0x00a4, B:23:0x00ad, B:28:0x00d3, B:30:0x00f1, B:31:0x0115, B:33:0x0120, B:26:0x00c1, B:14:0x0046), top: B:37:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x00f1 A[Catch: IOException -> 0x002d, TryCatch #0 {IOException -> 0x002d, blocks: (B:2:0x0000, B:4:0x0015, B:6:0x0027, B:11:0x0032, B:16:0x0058, B:17:0x007c, B:19:0x008e, B:21:0x00a4, B:23:0x00ad, B:28:0x00d3, B:30:0x00f1, B:31:0x0115, B:33:0x0120, B:26:0x00c1, B:14:0x0046), top: B:37:0x0000 }] */
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final /* synthetic */ zzfbf m35369ixm() {
        zzgcg zzgcgVar;
        boolean z;
        boolean zM36759oBRSAaY;
        zzgcl zzgclVarM36780lCixm;
        zzgch zzgchVarM36755zyhKqkFVOX;
        try {
            Context context = this.f38735zyhKqkFVOX;
            boolean zM35669zyhKqkFVOX = this.f38734ixm.m35669zyhKqkFVOX();
            zzgcg zzgcgVar2 = new zzgcg();
            zzgcg zzgcgVar3 = new zzgcg();
            boolean zM36758ixm = true;
            if (zM35669zyhKqkFVOX) {
                if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29826ixm)).booleanValue()) {
                    return new zzfbf(true);
                }
            }
            if (!zM35669zyhKqkFVOX) {
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30083Cixm)).booleanValue()) {
                    zzgcgVar2 = zzgck.m36775lCixm(context).m36777fZsNJMl(((Long) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30310TnpuWeUzyhK)).longValue(), com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32287OXoBRSAaYbL().mo27216lCixm());
                } else if (zM35669zyhKqkFVOX) {
                    if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29784YbLdHgwGPDjtf)).booleanValue()) {
                        zzgcgVar2 = zzgck.m36775lCixm(context).m36777fZsNJMl(((Long) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30310TnpuWeUzyhK)).longValue(), com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32287OXoBRSAaYbL().mo27216lCixm());
                    }
                }
            } else if (zM35669zyhKqkFVOX) {
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29784YbLdHgwGPDjtf)).booleanValue()) {
                    zzgcgVar2 = zzgck.m36775lCixm(context).m36777fZsNJMl(((Long) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30310TnpuWeUzyhK)).longValue(), com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32287OXoBRSAaYbL().mo27216lCixm());
                }
            }
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29622x4e5c2aa8)).booleanValue()) {
                if (this.f38733RSAaYb.f24336VOXoBRSAa < ((Integer) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29965fZsNJMlCix)).intValue()) {
                    zzgcl.m36780lCixm(context).m36782YbLdHgwGPDjtfZsN();
                }
            }
            if (zM35669zyhKqkFVOX) {
                if (zM35669zyhKqkFVOX) {
                    if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29866FVOXoBR)).booleanValue()) {
                        zzgclVarM36780lCixm = zzgcl.m36780lCixm(context);
                        zzgchVarM36755zyhKqkFVOX = zzgch.m36755zyhKqkFVOX(context);
                        if (this.f38733RSAaYb.f24336VOXoBRSAa >= ((Integer) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29965fZsNJMlCix)).intValue()) {
                            zzgcgVar3 = zzgclVarM36780lCixm.m36781fZsNJMl(((Long) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29631kFVOXoBRSAa)).longValue(), com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32287OXoBRSAaYbL().mo27216lCixm());
                            zM36758ixm = zzgchVarM36755zyhKqkFVOX.m36758ixm();
                        }
                        zM36759oBRSAaY = zzgchVarM36755zyhKqkFVOX.m36759oBRSAaY();
                        zzgcgVar = zzgcgVar3;
                        z = zM36758ixm;
                    }
                }
                zzgcgVar = zzgcgVar3;
                z = true;
                zM36759oBRSAaY = true;
            } else {
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30091zyhKqkFVOXoB)).booleanValue()) {
                    zzgclVarM36780lCixm = zzgcl.m36780lCixm(context);
                    zzgchVarM36755zyhKqkFVOX = zzgch.m36755zyhKqkFVOX(context);
                    if (this.f38733RSAaYb.f24336VOXoBRSAa >= ((Integer) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29965fZsNJMlCix)).intValue()) {
                        zzgcgVar3 = zzgclVarM36780lCixm.m36781fZsNJMl(((Long) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29631kFVOXoBRSAa)).longValue(), com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32287OXoBRSAaYbL().mo27216lCixm());
                        zM36758ixm = zzgchVarM36755zyhKqkFVOX.m36758ixm();
                    }
                    zM36759oBRSAaY = zzgchVarM36755zyhKqkFVOX.m36759oBRSAaY();
                    zzgcgVar = zzgcgVar3;
                    z = zM36758ixm;
                } else {
                    if (zM35669zyhKqkFVOX) {
                        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29866FVOXoBR)).booleanValue()) {
                            zzgclVarM36780lCixm = zzgcl.m36780lCixm(context);
                            zzgchVarM36755zyhKqkFVOX = zzgch.m36755zyhKqkFVOX(context);
                            if (this.f38733RSAaYb.f24336VOXoBRSAa >= ((Integer) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29965fZsNJMlCix)).intValue()) {
                                zzgcgVar3 = zzgclVarM36780lCixm.m36781fZsNJMl(((Long) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29631kFVOXoBRSAa)).longValue(), com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32287OXoBRSAaYbL().mo27216lCixm());
                                zM36758ixm = zzgchVarM36755zyhKqkFVOX.m36758ixm();
                            }
                            zM36759oBRSAaY = zzgchVarM36755zyhKqkFVOX.m36759oBRSAaY();
                            zzgcgVar = zzgcgVar3;
                            z = zM36758ixm;
                        }
                    }
                    zzgcgVar = zzgcgVar3;
                    z = true;
                    zM36759oBRSAaY = true;
                }
            }
            return new zzfbf(zzgcgVar2, zzgcgVar, z, zM36759oBRSAaY, zM35669zyhKqkFVOX);
        } catch (IOException e) {
            com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32265fZsNJMl(e, "PerAppIdSignal");
            return new zzfbf(this.f38734ixm.m35669zyhKqkFVOX());
        }
    }

    @Override // com.google.android.gms.internal.ads.zzfck
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final InterfaceFutureC0647g3 mo35224zyhKqkFVOX() {
        return this.f38732EcrQTnpuWeUzy.mo37761MlCixm(new Callable() { // from class: com.google.android.gms.internal.ads.zzfbd
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.f38731zyhKqkFVOX.m35369ixm();
            }
        });
    }
}
