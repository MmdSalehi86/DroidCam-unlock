package com.google.android.gms.ads.internal.client;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import com.google.android.gms.internal.ads.zzbiq;
import com.google.android.gms.internal.ads.zzbkl;
import com.google.android.gms.internal.ads.zzbkz;

/* JADX INFO: loaded from: classes2.dex */
abstract class zzax {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final zzco f24013zyhKqkFVOX;

    static {
        zzco zzcmVar = null;
        try {
            Object objNewInstance = zzaw.class.getClassLoader().loadClass("com.google.android.gms.ads.internal.ClientApi").getDeclaredConstructor(null).newInstance(null);
            if (objNewInstance instanceof IBinder) {
                IBinder iBinder = (IBinder) objNewInstance;
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IClientApi");
                zzcmVar = iInterfaceQueryLocalInterface instanceof zzco ? (zzco) iInterfaceQueryLocalInterface : new zzcm(iBinder);
            } else {
                com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("ClientApi class is not an instance of IBinder.");
            }
        } catch (Exception unused) {
            com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Failed to instantiate ClientApi class.");
        }
        f24013zyhKqkFVOX = zzcmVar;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public abstract Object mo26529EcrQTnpuWeUzy();

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final Object m26553RSAaYb(Context context, boolean z) {
        boolean z2;
        Object objM26555oBRSAaY;
        if (!z) {
            zzay.m26560zyhKqkFVOX();
            if (!com.google.android.gms.ads.internal.util.client.zzf.m27000ZsNJMlCixm(context, 12451000)) {
                com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("Google Play Services is not available.");
                z = true;
            }
        }
        boolean z3 = false;
        boolean z4 = !(DynamiteModule.m28867zyhKqkFVOX(context, ModuleDescriptor.MODULE_ID) <= DynamiteModule.m28865ixm(context, ModuleDescriptor.MODULE_ID));
        zzbiq.m31383zyhKqkFVOX(context);
        if (((Boolean) zzbkl.f30508zyhKqkFVOX.m31482oBRSAaY()).booleanValue()) {
            z2 = false;
        } else {
            boolean z5 = z | z4;
            if (((Boolean) zzbkl.f30506EcrQTnpuWeUzy.m31482oBRSAaY()).booleanValue()) {
                z2 = true;
                z3 = true;
            } else {
                z3 = z5;
                z2 = false;
            }
        }
        if (z3) {
            objM26555oBRSAaY = m26555oBRSAaY();
            if (objM26555oBRSAaY == null && !z2) {
                objM26555oBRSAaY = m26554jtfZsNJMlC();
            }
        } else {
            Object objM26554jtfZsNJMlC = m26554jtfZsNJMlC();
            if (objM26554jtfZsNJMlC == null) {
                if (zzay.m26559puWeUzyhK().nextInt(((Long) zzbkz.f30596zyhKqkFVOX.m31482oBRSAaY()).intValue()) == 0) {
                    Bundle bundle = new Bundle();
                    bundle.putString("action", "dynamite_load");
                    bundle.putInt("is_missing", 1);
                    zzay.m26560zyhKqkFVOX().m27019ixm(context, zzay.m26562qkFVOXoBRSAaY().f24340hKqkFVOX, "gmob-apps", bundle, true);
                }
            }
            objM26555oBRSAaY = objM26554jtfZsNJMlC == null ? m26555oBRSAaY() : objM26554jtfZsNJMlC;
        }
        return objM26555oBRSAaY == null ? mo26531zyhKqkFVOX() : objM26555oBRSAaY;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public abstract Object mo26530ixm(zzco zzcoVar);

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public abstract Object mo26531zyhKqkFVOX();

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final Object m26554jtfZsNJMlC() {
        try {
            return mo26529EcrQTnpuWeUzy();
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.client.zzo.m27059qkFVOXoBRSAaY("Cannot invoke remote loader.", e);
            return null;
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final Object m26555oBRSAaY() {
        zzco zzcoVar = f24013zyhKqkFVOX;
        if (zzcoVar == null) {
            com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("ClientApi class cannot be loaded.");
            return null;
        }
        try {
            return mo26530ixm(zzcoVar);
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.client.zzo.m27059qkFVOXoBRSAaY("Cannot invoke local loader using ClientApi class.", e);
            return null;
        }
    }
}
