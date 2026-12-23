package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.Preconditions;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzmt implements Runnable {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final /* synthetic */ zzah f48618VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final /* synthetic */ zznk f48619RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ boolean f48620EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ zzr f48621hKqkFVOX;

    public zzmt(zznk zznkVar, boolean z, zzr zzrVar, boolean z2, zzah zzahVar, zzah zzahVar2) {
        this.f48621hKqkFVOX = zzrVar;
        this.f48620EcrQTnpuWeUz = z2;
        this.f48618VOXoBRSAa = zzahVar;
        Objects.requireNonNull(zznkVar);
        this.f48619RSAaY = zznkVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zznk zznkVar = this.f48619RSAaY;
        zzga zzgaVarM45321OXoBRS = zznkVar.m45321OXoBRS();
        if (zzgaVarM45321OXoBRS == null) {
            zznkVar.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44911zyhKqkFVOX("Discarding data. Failed to send conditional user property to service");
            return;
        }
        zzr zzrVar = this.f48621hKqkFVOX;
        Preconditions.m28484qkFVOXoB(zzrVar);
        zznkVar.m45317(zzgaVarM45321OXoBRS, this.f48620EcrQTnpuWeUz ? null : this.f48618VOXoBRSAa, zzrVar);
        zznkVar.m45327XoBRSAaYbLdHgw();
    }
}
