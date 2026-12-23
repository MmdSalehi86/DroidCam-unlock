package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import com.dev47apps.obsdroidcam.AbstractC1288uG;
import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfcn {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Set f38839EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzfqg f38840RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Executor f38841ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Context f38842zyhKqkFVOX;

    public zzfcn(Context context, Executor executor, Set set, zzfqg zzfqgVar) {
        this.f38842zyhKqkFVOX = context;
        this.f38841ixm = executor;
        this.f38839EcrQTnpuWeUzy = set;
        this.f38840RSAaYb = zzfqgVar;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final InterfaceFutureC0647g3 m35398zyhKqkFVOX(final Object obj, final Bundle bundle) {
        zzfpw zzfpwVarM21584zyhKqkFVOX = AbstractC1288uG.m21584zyhKqkFVOX(this.f38842zyhKqkFVOX, 8);
        zzfpwVarM21584zyhKqkFVOX.mo35929zyhKqkFVOX();
        Set<zzfck> set = this.f38839EcrQTnpuWeUzy;
        final ArrayList arrayList = new ArrayList(set.size());
        List arrayList2 = new ArrayList();
        zzbih zzbihVar = zzbiq.f29592qkFVOX;
        if (!((String) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbihVar)).isEmpty()) {
            arrayList2 = Arrays.asList(((String) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbihVar)).split(","));
        }
        final Bundle bundle2 = new Bundle();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30350ixm)).booleanValue() && bundle != null) {
            long jMo28736zyhKqkFVOX = com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28736zyhKqkFVOX();
            if (obj instanceof Bundle) {
                bundle.putLong(zzdyu.CLIENT_SIGNALS_START.m34390RSAaYb(), jMo28736zyhKqkFVOX);
            } else {
                bundle.putLong(zzdyu.GMS_SIGNALS_START.m34390RSAaYb(), jMo28736zyhKqkFVOX);
            }
        }
        for (final zzfck zzfckVar : set) {
            if (!arrayList2.contains(String.valueOf(zzfckVar.mo35223EcrQTnpuWeUzy()))) {
                final long jMo28735EcrQTnpuWeUzy = com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28735EcrQTnpuWeUzy();
                InterfaceFutureC0647g3 interfaceFutureC0647g3Mo35224zyhKqkFVOX = zzfckVar.mo35224zyhKqkFVOX();
                interfaceFutureC0647g3Mo35224zyhKqkFVOX.mo2251qkFVOXoB(new Runnable() { // from class: com.google.android.gms.internal.ads.zzfcl
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        long jMo28735EcrQTnpuWeUzy2 = com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28735EcrQTnpuWeUzy() - jMo28735EcrQTnpuWeUzy;
                        boolean zBooleanValue = ((Boolean) zzbks.f30571zyhKqkFVOX.m31482oBRSAaY()).booleanValue();
                        Bundle bundle3 = bundle2;
                        zzfck zzfckVar2 = zzfckVar;
                        if (zBooleanValue) {
                            String strM37411zyhKqkFVOX = zzgua.m37411zyhKqkFVOX(zzfckVar2.getClass().getCanonicalName());
                            StringBuilder sb = new StringBuilder(strM37411zyhKqkFVOX.length() + 25 + String.valueOf(jMo28735EcrQTnpuWeUzy2).length());
                            sb.append("Signal runtime (ms) : ");
                            sb.append(strM37411zyhKqkFVOX);
                            sb.append(" = ");
                            sb.append(jMo28735EcrQTnpuWeUzy2);
                            com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN(sb.toString());
                        }
                        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30350ixm)).booleanValue()) {
                            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29496EcrQTnpuWeUzy)).booleanValue()) {
                                synchronized (this.f38834hKqkFVOX) {
                                    int iMo35223EcrQTnpuWeUzy = zzfckVar2.mo35223EcrQTnpuWeUzy();
                                    StringBuilder sb2 = new StringBuilder(String.valueOf(iMo35223EcrQTnpuWeUzy).length() + 3);
                                    sb2.append("sig");
                                    sb2.append(iMo35223EcrQTnpuWeUzy);
                                    bundle3.putLong(sb2.toString(), jMo28735EcrQTnpuWeUzy2);
                                }
                            }
                        }
                    }
                }, zzcfr.f31540puWeUzyhK);
                arrayList.add(interfaceFutureC0647g3Mo35224zyhKqkFVOX);
            }
        }
        InterfaceFutureC0647g3 interfaceFutureC0647g3M37794zyhKqkFVOX = zzhbw.m37799EcrQTnpuWeU(arrayList).m37794zyhKqkFVOX(new Callable() { // from class: com.google.android.gms.internal.ads.zzfcm
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                Object obj2;
                Bundle bundle3;
                Iterator it = arrayList.iterator();
                while (true) {
                    obj2 = obj;
                    if (!it.hasNext()) {
                        break;
                    }
                    zzfci zzfciVar = (zzfci) ((InterfaceFutureC0647g3) it.next()).get();
                    if (zzfciVar != null) {
                        zzfciVar.mo35225RSAaYb(obj2);
                    }
                }
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30350ixm)).booleanValue() && (bundle3 = bundle) != null) {
                    Bundle bundle4 = bundle2;
                    long jMo28736zyhKqkFVOX2 = com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28736zyhKqkFVOX();
                    if (obj2 instanceof Bundle) {
                        bundle3.putLong(zzdyu.CLIENT_SIGNALS_END.m34390RSAaYb(), jMo28736zyhKqkFVOX2);
                        bundle3.putBundle("client_sig_latency_key", bundle4);
                        return obj2;
                    }
                    bundle3.putLong(zzdyu.GMS_SIGNALS_END.m34390RSAaYb(), jMo28736zyhKqkFVOX2);
                    bundle3.putBundle("gms_sig_latency_key", bundle4);
                }
                return obj2;
            }
        }, this.f38841ixm);
        if (zzfqj.m35999zyhKqkFVOX()) {
            zzfqf.m35982RSAaYb(interfaceFutureC0647g3M37794zyhKqkFVOX, this.f38840RSAaYb, zzfpwVarM21584zyhKqkFVOX);
        }
        return interfaceFutureC0647g3M37794zyhKqkFVOX;
    }
}
