package com.dev47apps.obsdroidcam;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.util.Log;
import com.google.firebase.components.ComponentRegistrar;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᥖO㤖Õ㤸ØῈX㰛ÞⲚöナÒቜäᜦo㖰Bㅵíῑü㞤ÎήÔ㔐ýᶷR㗓S㥣AሸÑ㾏aᤛêᛚãヲæḄYᝅÐᖗb㲾ÓㅪLᱡd㪙H, reason: invalid class name */
/* JADX INFO: loaded from: classes2.dex */
public final class OXoBRSAaYbLdH {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final ixm f21410EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Object f21411zyhKqkFVOX;

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᥖO㤖Õ㤸ØῈX㰛ÞⲚöナÒቜäᜦo㖰Bㅵíῑü㞤ÎήÔ㔐ýᶷR㗓S㥣AሸÑ㾏aᤛêᛚãヲæḄYᝅÐᖗb㲾ÓㅪLᱡd㪙H$ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: invalid class name */
    public static class EcrQTnpuWeUzy implements ixm {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final Class f21412zyhKqkFVOX;

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final Bundle m23343EcrQTnpuWeUzy(Context context) {
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager == null) {
                    Log.w("ComponentDiscovery", "Context has no PackageManager.");
                    return null;
                }
                ServiceInfo serviceInfo = packageManager.getServiceInfo(new ComponentName(context, (Class<?>) this.f21412zyhKqkFVOX), 128);
                if (serviceInfo != null) {
                    return serviceInfo.metaData;
                }
                Log.w("ComponentDiscovery", this.f21412zyhKqkFVOX + " has no service info.");
                return null;
            } catch (PackageManager.NameNotFoundException unused) {
                Log.w("ComponentDiscovery", "Application info not found.");
                return null;
            }
        }

        @Override // com.dev47apps.obsdroidcam.OXoBRSAaYbLdH.ixm
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public List mo23345zyhKqkFVOX(Context context) {
            Bundle bundleM23343EcrQTnpuWeUzy = m23343EcrQTnpuWeUzy(context);
            if (bundleM23343EcrQTnpuWeUzy == null) {
                Log.w("ComponentDiscovery", "Could not retrieve metadata, returning empty list of registrars.");
                return Collections.EMPTY_LIST;
            }
            ArrayList arrayList = new ArrayList();
            for (String str : bundleM23343EcrQTnpuWeUzy.keySet()) {
                if ("com.google.firebase.components.ComponentRegistrar".equals(bundleM23343EcrQTnpuWeUzy.get(str)) && str.startsWith("com.google.firebase.components:")) {
                    arrayList.add(str.substring(31));
                }
            }
            return arrayList;
        }

        public EcrQTnpuWeUzy(Class cls) {
            this.f21412zyhKqkFVOX = cls;
        }
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᥖO㤖Õ㤸ØῈX㰛ÞⲚöナÒቜäᜦo㖰Bㅵíῑü㞤ÎήÔ㔐ýᶷR㗓S㥣AሸÑ㾏aᤛêᛚãヲæḄYᝅÐᖗb㲾ÓㅪLᱡd㪙H$Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: invalid class name */
    public interface ixm {
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        List mo23345zyhKqkFVOX(Object obj);
    }

    public OXoBRSAaYbLdH(Object obj, ixm ixmVar) {
        this.f21411zyhKqkFVOX = obj;
        this.f21410EcrQTnpuWeUzy = ixmVar;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static ComponentRegistrar m23339RSAaYb(String str) {
        try {
            Class<?> cls = Class.forName(str);
            if (ComponentRegistrar.class.isAssignableFrom(cls)) {
                return (ComponentRegistrar) cls.getDeclaredConstructor(null).newInstance(null);
            }
            throw new U(String.format("Class %s is not an instance of %s", str, "com.google.firebase.components.ComponentRegistrar"));
        } catch (ClassNotFoundException unused) {
            Log.w("ComponentDiscovery", String.format("Class %s is not an found.", str));
            return null;
        } catch (IllegalAccessException e) {
            throw new U(String.format("Could not instantiate %s.", str), e);
        } catch (InstantiationException e2) {
            throw new U(String.format("Could not instantiate %s.", str), e2);
        } catch (NoSuchMethodException e3) {
            throw new U(String.format("Could not instantiate %s", str), e3);
        } catch (InvocationTargetException e4) {
            throw new U(String.format("Could not instantiate %s", str), e4);
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static OXoBRSAaYbLdH m23340ixm(Context context, Class cls) {
        return new OXoBRSAaYbLdH(context, new EcrQTnpuWeUzy(cls));
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public List m23342EcrQTnpuWeUzy() {
        ArrayList arrayList = new ArrayList();
        for (final String str : this.f21410EcrQTnpuWeUzy.mo23345zyhKqkFVOX(this.f21411zyhKqkFVOX)) {
            arrayList.add(new InterfaceC0364Yd() { // from class: com.dev47apps.obsdroidcam.ᶁM㣼é㧀úⰘl㧐þⱜù㷟ò㕢ÿṳCᜭµₚñ㟸åỤi
                @Override // com.dev47apps.obsdroidcam.InterfaceC0364Yd
                public final Object get() {
                    return OXoBRSAaYbLdH.m23339RSAaYb(str);
                }
            });
        }
        return arrayList;
    }
}
