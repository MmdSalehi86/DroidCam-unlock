package com.dev47apps.obsdroidcam;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᄦß㰗vᅝI㡴óᄙÊ㘝ÜⳝÆ㼷ª㿂º㱖Eヺcᙧr㫞î㽤Qⁱø㠮TⴝnᩔÌ㔃p㝟u㭉WឨõᩈeフU㽧ÈべÉᎪÚⲬz㖤ûὝy, reason: invalid class name */
/* JADX INFO: loaded from: classes3.dex */
public final class vIEcrQTnpuWeUzy extends hKqkFVOXoBRS {

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f20514ixm = AtomicIntegerFieldUpdater.newUpdater(vIEcrQTnpuWeUzy.class, "_resumed$volatile");
    public volatile /* synthetic */ int _resumed$volatile;

    public vIEcrQTnpuWeUzy(vIEcrQTn viecrqtn, Throwable th, boolean z) {
        if (th == null) {
            th = new CancellationException("Continuation " + viecrqtn + " was cancelled normally");
        }
        super(th, z);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final boolean m22146oBRSAaY() {
        return f20514ixm.compareAndSet(this, 0, 1);
    }
}
