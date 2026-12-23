package com.dev47apps.obsdroidcam;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.util.Log;
import com.google.android.datatransport.runtime.backends.TransportBackendDiscovery;
import java.lang.reflect.InvocationTargetException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.s8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1190s8 implements InterfaceC2265EcrQTn {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final C2159tfZsNJMlCixm f19981EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Map f19982ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zyhKqkFVOX f19983zyhKqkFVOX;

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.s8$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public static class zyhKqkFVOX {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public Map f19984EcrQTnpuWeUzy = null;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final Context f19985zyhKqkFVOX;

        public zyhKqkFVOX(Context context) {
            this.f19985zyhKqkFVOX = context;
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public static Bundle m21349RSAaYb(Context context) {
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager == null) {
                    Log.w("BackendRegistry", "Context has no PackageManager.");
                    return null;
                }
                ServiceInfo serviceInfo = packageManager.getServiceInfo(new ComponentName(context, (Class<?>) TransportBackendDiscovery.class), 128);
                if (serviceInfo != null) {
                    return serviceInfo.metaData;
                }
                Log.w("BackendRegistry", "TransportBackendDiscovery has no service info.");
                return null;
            } catch (PackageManager.NameNotFoundException unused) {
                Log.w("BackendRegistry", "Application info not found.");
                return null;
            }
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public InterfaceC1690zyhKq m21350EcrQTnpuWeUzy(String str) {
            String str2 = (String) m21351ixm().get(str);
            if (str2 == null) {
                return null;
            }
            try {
                return (InterfaceC1690zyhKq) Class.forName(str2).asSubclass(InterfaceC1690zyhKq.class).getDeclaredConstructor(null).newInstance(null);
            } catch (ClassNotFoundException e) {
                Log.w("BackendRegistry", String.format("Class %s is not found.", str2), e);
                return null;
            } catch (IllegalAccessException e2) {
                Log.w("BackendRegistry", String.format("Could not instantiate %s.", str2), e2);
                return null;
            } catch (InstantiationException e3) {
                Log.w("BackendRegistry", String.format("Could not instantiate %s.", str2), e3);
                return null;
            } catch (NoSuchMethodException e4) {
                Log.w("BackendRegistry", String.format("Could not instantiate %s", str2), e4);
                return null;
            } catch (InvocationTargetException e5) {
                Log.w("BackendRegistry", String.format("Could not instantiate %s", str2), e5);
                return null;
            }
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final Map m21351ixm() {
            if (this.f19984EcrQTnpuWeUzy == null) {
                this.f19984EcrQTnpuWeUzy = m21352zyhKqkFVOX(this.f19985zyhKqkFVOX);
            }
            return this.f19984EcrQTnpuWeUzy;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final Map m21352zyhKqkFVOX(Context context) {
            Bundle bundleM21349RSAaYb = m21349RSAaYb(context);
            if (bundleM21349RSAaYb == null) {
                Log.w("BackendRegistry", "Could not retrieve metadata, returning empty list of transport backends.");
                return Collections.EMPTY_MAP;
            }
            HashMap map = new HashMap();
            for (String str : bundleM21349RSAaYb.keySet()) {
                Object obj = bundleM21349RSAaYb.get(str);
                if ((obj instanceof String) && str.startsWith("backend:")) {
                    for (String str2 : ((String) obj).split(",", -1)) {
                        String strTrim = str2.trim();
                        if (!strTrim.isEmpty()) {
                            map.put(strTrim, str.substring(8));
                        }
                    }
                }
            }
            return map;
        }
    }

    public C1190s8(Context context, C2159tfZsNJMlCixm c2159tfZsNJMlCixm) {
        this(new zyhKqkFVOX(context), c2159tfZsNJMlCixm);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC2265EcrQTn
    public synchronized InterfaceC0541dn get(String str) {
        if (this.f19982ixm.containsKey(str)) {
            return (InterfaceC0541dn) this.f19982ixm.get(str);
        }
        InterfaceC1690zyhKq interfaceC1690zyhKqM21350EcrQTnpuWeUzy = this.f19983zyhKqkFVOX.m21350EcrQTnpuWeUzy(str);
        if (interfaceC1690zyhKqM21350EcrQTnpuWeUzy == null) {
            return null;
        }
        InterfaceC0541dn interfaceC0541dnCreate = interfaceC1690zyhKqM21350EcrQTnpuWeUzy.create(this.f19981EcrQTnpuWeUzy.m25084zyhKqkFVOX(str));
        this.f19982ixm.put(str, interfaceC0541dnCreate);
        return interfaceC0541dnCreate;
    }

    public C1190s8(zyhKqkFVOX zyhkqkfvox, C2159tfZsNJMlCixm c2159tfZsNJMlCixm) {
        this.f19982ixm = new HashMap();
        this.f19983zyhKqkFVOX = zyhkqkfvox;
        this.f19981EcrQTnpuWeUzy = c2159tfZsNJMlCixm;
    }
}
