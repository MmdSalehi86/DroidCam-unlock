package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.IBinder;
import android.os.RemoteException;
import com.dev47apps.obsdroidcam.AbstractC2302bLdHgwGPDjtf;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class zzflu {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static zzflu f39503RSAaYb;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final com.google.android.gms.ads.internal.client.zzcv f39504EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final AtomicReference f39505ixm = new AtomicReference();

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Context f39506zyhKqkFVOX;

    public zzflu(Context context, com.google.android.gms.ads.internal.client.zzcv zzcvVar) {
        this.f39506zyhKqkFVOX = context;
        this.f39504EcrQTnpuWeUzy = zzcvVar;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static zzflu m35750zyhKqkFVOX(Context context) {
        synchronized (zzflu.class) {
            try {
                zzflu zzfluVar = f39503RSAaYb;
                if (zzfluVar != null) {
                    return zzfluVar;
                }
                Context applicationContext = context.getApplicationContext();
                long jLongValue = ((Long) zzbkr.f30568EcrQTnpuWeUzy.m31482oBRSAaY()).longValue();
                com.google.android.gms.ads.internal.client.zzcv zzcvVarM35751jtfZsNJMlC = null;
                if (jLongValue > 0 && jLongValue <= 261210000) {
                    zzcvVarM35751jtfZsNJMlC = m35751jtfZsNJMlC(applicationContext);
                }
                zzflu zzfluVar2 = new zzflu(applicationContext, zzcvVarM35751jtfZsNJMlC);
                f39503RSAaYb = zzfluVar2;
                return zzfluVar2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static com.google.android.gms.ads.internal.client.zzcv m35751jtfZsNJMlC(Context context) {
        try {
            try {
                return com.google.android.gms.ads.internal.client.zzcu.asInterface((IBinder) context.getClassLoader().loadClass("com.google.android.gms.ads.internal.client.LiteSdkInfo").getConstructor(Context.class).newInstance(context));
            } catch (ClassNotFoundException e) {
                e = e;
                int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("Failed to retrieve lite SDK info.", e);
                return null;
            } catch (IllegalAccessException e2) {
                e = e2;
                int i2 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("Failed to retrieve lite SDK info.", e);
                return null;
            } catch (InstantiationException e3) {
                e = e3;
                int i3 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("Failed to retrieve lite SDK info.", e);
                return null;
            } catch (NoSuchMethodException e4) {
                e = e4;
                int i4 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("Failed to retrieve lite SDK info.", e);
                return null;
            } catch (InvocationTargetException e5) {
                e = e5;
                int i5 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("Failed to retrieve lite SDK info.", e);
                return null;
            }
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e6) {
            e = e6;
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final VersionInfoParcel m35752EcrQTnpuWeUzy(int i, boolean z, int i2) {
        com.google.android.gms.ads.internal.client.zzez zzezVarM35755qkFVOXoBRSAaY;
        com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
        boolean zM27298puWeUzyhK = com.google.android.gms.ads.internal.util.zzs.m27298puWeUzyhK(this.f39506zyhKqkFVOX);
        VersionInfoParcel versionInfoParcel = new VersionInfoParcel(ModuleDescriptor.MODULE_VERSION, i2, true, zM27298puWeUzyhK);
        return (((Boolean) zzbkr.f30569ixm.m31482oBRSAaY()).booleanValue() && (zzezVarM35755qkFVOXoBRSAaY = m35755qkFVOXoBRSAaY()) != null) ? new VersionInfoParcel(ModuleDescriptor.MODULE_VERSION, zzezVarM35755qkFVOXoBRSAaY.zza(), true, zM27298puWeUzyhK) : versionInfoParcel;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzbvc m35753RSAaYb() {
        return (zzbvc) this.f39505ixm.get();
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m35754ixm(zzbvc zzbvcVar) {
        zzbvc adapterCreator;
        if (!((Boolean) zzbkr.f30570zyhKqkFVOX.m31482oBRSAaY()).booleanValue()) {
            AbstractC2302bLdHgwGPDjtf.m25476zyhKqkFVOX(this.f39505ixm, null, zzbvcVar);
            return;
        }
        com.google.android.gms.ads.internal.client.zzcv zzcvVar = this.f39504EcrQTnpuWeUzy;
        if (zzcvVar == null) {
            adapterCreator = null;
        } else {
            try {
                adapterCreator = zzcvVar.getAdapterCreator();
            } catch (RemoteException unused) {
                adapterCreator = null;
            }
        }
        AtomicReference atomicReference = this.f39505ixm;
        if (adapterCreator != null) {
            zzbvcVar = adapterCreator;
        }
        AbstractC2302bLdHgwGPDjtf.m25476zyhKqkFVOX(atomicReference, null, zzbvcVar);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final com.google.android.gms.ads.internal.client.zzez m35755qkFVOXoBRSAaY() {
        com.google.android.gms.ads.internal.client.zzcv zzcvVar = this.f39504EcrQTnpuWeUzy;
        if (zzcvVar != null) {
            try {
                return zzcvVar.getLiteSdkVersion();
            } catch (RemoteException unused) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final String m35756oBRSAaY() {
        com.google.android.gms.ads.internal.client.zzez zzezVarM35755qkFVOXoBRSAaY = m35755qkFVOXoBRSAaY();
        if (zzezVarM35755qkFVOXoBRSAaY != null) {
            return zzezVarM35755qkFVOXoBRSAaY.zzb();
        }
        return null;
    }
}
