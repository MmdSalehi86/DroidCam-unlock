package com.inmobi.media;

/* JADX INFO: loaded from: classes3.dex */
public abstract class Ob {
    public static final Nb a(String str) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "logLevel");
        if (com.dev47apps.obsdroidcam.Mk.m18205EcrQTnpuWeUz(str, "DEBUG", true)) {
            return Nb.DEBUG;
        }
        if (com.dev47apps.obsdroidcam.Mk.m18205EcrQTnpuWeUz(str, "ERROR", true)) {
            return Nb.ERROR;
        }
        if (com.dev47apps.obsdroidcam.Mk.m18205EcrQTnpuWeUz(str, "INFO", true)) {
            return Nb.INFO;
        }
        return com.dev47apps.obsdroidcam.Mk.m18205EcrQTnpuWeUz(str, "STATE", true) ? Nb.STATE : Nb.ERROR;
    }
}
