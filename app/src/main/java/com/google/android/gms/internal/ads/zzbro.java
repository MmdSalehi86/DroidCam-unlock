package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Binder;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbro implements zzasx {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Context f30820EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public volatile zzbrb f30821zyhKqkFVOX;

    public zzbro(Context context) {
        this.f30820EcrQTnpuWeUzy = context;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final /* synthetic */ void m31689EcrQTnpuWeUzy() {
        if (this.f30821zyhKqkFVOX == null) {
            return;
        }
        this.f30821zyhKqkFVOX.mo27895lCixm();
        Binder.flushPendingCommands();
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final /* synthetic */ zzbrb m31690ixm() {
        return this.f30821zyhKqkFVOX;
    }

    @Override // com.google.android.gms.internal.ads.zzasx
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final zzata mo27122zyhKqkFVOX(zzate zzateVar) throws zzatn {
        Parcelable.Creator<zzbrc> creator = zzbrc.CREATOR;
        Map mapMo27138DjtfZsNJMl = zzateVar.mo27138DjtfZsNJMl();
        int size = mapMo27138DjtfZsNJMl.size();
        String[] strArr = new String[size];
        String[] strArr2 = new String[size];
        int i = 0;
        for (Map.Entry entry : mapMo27138DjtfZsNJMl.entrySet()) {
            strArr[i] = (String) entry.getKey();
            strArr2[i] = (String) entry.getValue();
            i++;
        }
        zzbrc zzbrcVar = new zzbrc(zzateVar.m30130DjtfZs(), strArr, strArr2);
        long jMo28735EcrQTnpuWeUzy = com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28735EcrQTnpuWeUzy();
        try {
            zzcfw zzcfwVar = new zzcfw();
            this.f30821zyhKqkFVOX = new zzbrb(this.f30820EcrQTnpuWeUzy, com.google.android.gms.ads.internal.zzt.m27401sNJMlCixm().m27161zyhKqkFVOX(), new zzbrm(this, zzcfwVar), new zzbrn(this, zzcfwVar));
            this.f30821zyhKqkFVOX.m28421xm();
            zzbrk zzbrkVar = new zzbrk(this, zzbrcVar);
            zzhcg zzhcgVar = zzcfr.f31541zyhKqkFVOX;
            InterfaceFutureC0647g3 interfaceFutureC0647g3M37800lCixm = zzhbw.m37800lCixm(zzhbw.m37798fZsNJMl(zzcfwVar, zzbrkVar, zzhcgVar), ((Integer) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29867x1954e33a)).intValue(), TimeUnit.MILLISECONDS, zzcfr.f31538RSAaYb);
            interfaceFutureC0647g3M37800lCixm.mo2251qkFVOXoB(new zzbrl(this), zzhcgVar);
            ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) interfaceFutureC0647g3M37800lCixm.get();
            long jMo28735EcrQTnpuWeUzy2 = com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28735EcrQTnpuWeUzy() - jMo28735EcrQTnpuWeUzy;
            StringBuilder sb = new StringBuilder(String.valueOf(jMo28735EcrQTnpuWeUzy2).length() + 32);
            sb.append("Http assets remote cache took ");
            sb.append(jMo28735EcrQTnpuWeUzy2);
            sb.append("ms");
            com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN(sb.toString());
            zzbre zzbreVar = (zzbre) new zzcbb(parcelFileDescriptor).m32060x30d4d93a(zzbre.CREATOR);
            if (zzbreVar == null) {
                return null;
            }
            if (zzbreVar.f30813hKqkFVOX) {
                throw new zzatn(zzbreVar.f30810EcrQTnpuWeUz);
            }
            String[] strArr3 = zzbreVar.f30811LdHgwGPDjtfZsNJM;
            String[] strArr4 = zzbreVar.f30812jtfZsNJMlC;
            if (strArr3.length != strArr4.length) {
                return null;
            }
            HashMap map = new HashMap();
            for (int i2 = 0; i2 < strArr3.length; i2++) {
                map.put(strArr3[i2], strArr4[i2]);
            }
            return new zzata(zzbreVar.f30807VOXoBRSAa, zzbreVar.f30808RSAaY, map, zzbreVar.f30809zyhKqkFVO, zzbreVar.f30806lCixm);
        } catch (InterruptedException | ExecutionException unused) {
            long jMo28735EcrQTnpuWeUzy3 = com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28735EcrQTnpuWeUzy() - jMo28735EcrQTnpuWeUzy;
            StringBuilder sb2 = new StringBuilder(String.valueOf(jMo28735EcrQTnpuWeUzy3).length() + 32);
            sb2.append("Http assets remote cache took ");
            sb2.append(jMo28735EcrQTnpuWeUzy3);
            sb2.append("ms");
            com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN(sb2.toString());
            return null;
        } catch (Throwable th) {
            long jMo28735EcrQTnpuWeUzy4 = com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28735EcrQTnpuWeUzy() - jMo28735EcrQTnpuWeUzy;
            StringBuilder sb3 = new StringBuilder(String.valueOf(jMo28735EcrQTnpuWeUzy4).length() + 32);
            sb3.append("Http assets remote cache took ");
            sb3.append(jMo28735EcrQTnpuWeUzy4);
            sb3.append("ms");
            com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN(sb3.toString());
            throw th;
        }
    }
}
