package com.inmobi.media;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.PowerManager;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.inmobi.media.kk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2887kk {
    public static final ConcurrentHashMap a = new ConcurrentHashMap();
    public static C2861jk b;
    public static boolean c;

    public static void a(String str) {
        Context context = AbstractC2757fj.a;
        if (context != null) {
            F5.a.getClass();
            if (!F5.r() || !com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy("SYSTEM_CONNECTIVITY_CHANGE", str)) {
                ConcurrentHashMap concurrentHashMap = a;
                if (concurrentHashMap.get(str) == null) {
                    C2835ik c2835ik = new C2835ik();
                    concurrentHashMap.put(str, c2835ik);
                    N3.a(context, c2835ik, new IntentFilter(str));
                    return;
                }
                return;
            }
            Object systemService = context.getSystemService("connectivity");
            ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
            if (connectivityManager != null) {
                C2861jk c2861jk = new C2861jk();
                b = c2861jk;
                connectivityManager.registerDefaultNetworkCallback(c2861jk);
            }
        }
    }

    public static void b() {
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY("kk", "TAG");
        a("android.intent.action.ACTION_SHUTDOWN");
        a("android.intent.action.REBOOT");
        F5.a.getClass();
        if (F5.y()) {
            a("android.os.action.DEVICE_IDLE_MODE_CHANGED");
        }
        a("android.intent.action.USER_PRESENT");
        if (F5.r()) {
            a("SYSTEM_CONNECTIVITY_CHANGE");
        } else {
            a("android.net.conn.CONNECTIVITY_CHANGE");
        }
    }

    public static void b(String str) {
        Context context = AbstractC2757fj.a;
        if (context != null) {
            F5.a.getClass();
            if (F5.r() && com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy("SYSTEM_CONNECTIVITY_CHANGE", str) && b != null) {
                Object systemService = context.getSystemService("connectivity");
                ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
                if (connectivityManager != null) {
                    C2861jk c2861jk = b;
                    com.dev47apps.obsdroidcam.N.m18273ixm(c2861jk);
                    connectivityManager.unregisterNetworkCallback(c2861jk);
                    b = null;
                    return;
                }
                return;
            }
            ConcurrentHashMap concurrentHashMap = a;
            if (concurrentHashMap.get(str) != null) {
                context.unregisterReceiver((BroadcastReceiver) concurrentHashMap.get(str));
                concurrentHashMap.remove(str);
            }
        }
    }

    public static void a() {
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY("kk", "TAG");
        b("android.intent.action.ACTION_SHUTDOWN");
        b("android.intent.action.REBOOT");
        F5.a.getClass();
        if (F5.y()) {
            b("android.os.action.DEVICE_IDLE_MODE_CHANGED");
        }
        b("android.intent.action.USER_PRESENT");
        if (F5.r()) {
            b("SYSTEM_CONNECTIVITY_CHANGE");
        } else {
            b("android.net.conn.CONNECTIVITY_CHANGE");
        }
        a.clear();
    }

    public static void a(Context context, Intent intent) {
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY("kk", "TAG");
        if (intent.getAction() == null) {
            return;
        }
        try {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("kk", "TAG");
            intent.getAction();
            boolean zIsDeviceIdleMode = false;
            if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy("android.net.conn.CONNECTIVITY_CHANGE", intent.getAction())) {
                Object systemService = context.getSystemService("connectivity");
                ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
                if (connectivityManager != null) {
                    NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                    if (activeNetworkInfo == null || activeNetworkInfo.isConnected() != c) {
                        if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                            zIsDeviceIdleMode = true;
                        }
                        c = zIsDeviceIdleMode;
                        com.dev47apps.obsdroidcam.N.m18281oBRSAaY("kk", "TAG");
                        ((Kc) AbstractC2757fj.e.getValue()).b(new N2(10, 4, c ? "available" : "lost"));
                        return;
                    }
                    return;
                }
                return;
            }
            if (com.dev47apps.obsdroidcam.Mk.m18205EcrQTnpuWeUz("android.os.action.DEVICE_IDLE_MODE_CHANGED", intent.getAction(), true)) {
                Object systemService2 = context.getSystemService("power");
                PowerManager powerManager = systemService2 instanceof PowerManager ? (PowerManager) systemService2 : null;
                if (powerManager != null) {
                    F5.a.getClass();
                    if (F5.y()) {
                        zIsDeviceIdleMode = powerManager.isDeviceIdleMode();
                    }
                }
                if (zIsDeviceIdleMode != c) {
                    F5.a.getClass();
                    if (F5.y()) {
                        com.dev47apps.obsdroidcam.N.m18281oBRSAaY("kk", "TAG");
                        ((Kc) AbstractC2757fj.e.getValue()).b(new N2(11, 4, String.valueOf(zIsDeviceIdleMode)));
                        return;
                    }
                    return;
                }
                return;
            }
            if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy("android.intent.action.USER_PRESENT", intent.getAction())) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("kk", "TAG");
                ((Kc) AbstractC2757fj.e.getValue()).b(new N2(100, 6, (String) null));
                return;
            }
            if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy("android.intent.action.ACTION_SHUTDOWN", intent.getAction())) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("kk", "TAG");
                ((Kc) AbstractC2757fj.e.getValue()).b(new N2(1, 6, (String) null));
                Iterator it = a.entrySet().iterator();
                while (it.hasNext()) {
                    b((String) ((Map.Entry) it.next()).getKey());
                }
                a.clear();
                b = null;
                return;
            }
            if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy("android.intent.action.REBOOT", intent.getAction())) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("kk", "TAG");
                ((Kc) AbstractC2757fj.e.getValue()).b(new N2(2, 6, (String) null));
                Iterator it2 = a.entrySet().iterator();
                while (it2.hasNext()) {
                    b((String) ((Map.Entry) it2.next()).getKey());
                }
                a.clear();
                b = null;
                return;
            }
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("kk", "TAG");
            ((Kc) AbstractC2757fj.e.getValue()).b(new N2(99, 4, intent.getAction()));
        } catch (Exception unused) {
        }
    }
}
