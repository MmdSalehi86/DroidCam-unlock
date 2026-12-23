package com.google.android.gms.ads.internal.adaptersettings;

import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.internal.ads.zzbhz;

/* JADX INFO: loaded from: classes2.dex */
class AdapterSettings {
    private static volatile AdapterSettings instance;
    private final zzbhz adapterSettingsInternal = zzba.m26567RSAaYb();

    private boolean getBoolean(String str, boolean z) {
        return this.adapterSettingsInternal.m31341jtfZsNJMlC(str, z);
    }

    private float getFloat(String str, float f) {
        return this.adapterSettingsInternal.m31343oBRSAaY(str, f);
    }

    public static AdapterSettings getInstance() {
        if (instance == null) {
            synchronized (AdapterSettings.class) {
                try {
                    if (instance == null) {
                        instance = new AdapterSettings();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return instance;
    }

    private int getInt(String str, int i) {
        return this.adapterSettingsInternal.m31338RSAaYb(str, i);
    }

    private long getLong(String str, long j) {
        return this.adapterSettingsInternal.m31339ixm(str, j);
    }

    private String getString(String str, String str2) {
        return this.adapterSettingsInternal.m31337EcrQTnpuWeUzy(str, str2);
    }
}
