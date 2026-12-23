package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzmn implements Runnable {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final /* synthetic */ zzbe f48600VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final /* synthetic */ Bundle f48601RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ boolean f48602EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final /* synthetic */ zznk f48603LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ zzr f48604hKqkFVOX;

    public zzmn(zznk zznkVar, boolean z, zzr zzrVar, boolean z2, zzbe zzbeVar, Bundle bundle) {
        this.f48604hKqkFVOX = zzrVar;
        this.f48602EcrQTnpuWeUz = z2;
        this.f48600VOXoBRSAa = zzbeVar;
        this.f48601RSAaY = bundle;
        Objects.requireNonNull(zznkVar);
        this.f48603LdHgwGPDjtfZsNJM = zznkVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zznk zznkVar = this.f48603LdHgwGPDjtfZsNJM;
        zzga zzgaVarM45321OXoBRS = zznkVar.m45321OXoBRS();
        if (zzgaVarM45321OXoBRS == null) {
            zznkVar.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44911zyhKqkFVOX("Failed to send default event parameters to service");
            return;
        }
        if (zznkVar.f48345zyhKqkFVOX.m45141sNJMlCixm().m44673EcrQTnpuWeU(null, zzfx.f47900lCixm)) {
            zzr zzrVar = this.f48604hKqkFVOX;
            Preconditions.m28484qkFVOXoB(zzrVar);
            this.f48603LdHgwGPDjtfZsNJM.m45317(zzgaVarM45321OXoBRS, this.f48602EcrQTnpuWeUz ? null : this.f48600VOXoBRSAa, zzrVar);
            return;
        }
        try {
            zzr zzrVar2 = this.f48604hKqkFVOX;
            Preconditions.m28484qkFVOXoB(zzrVar2);
            zzgaVarM45321OXoBRS.mo44853sNJMlCixm(this.f48601RSAaY, zzrVar2);
            zznkVar.m45327XoBRSAaYbLdHgw();
        } catch (RemoteException e) {
            this.f48603LdHgwGPDjtfZsNJM.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Failed to send default event parameters to service", e);
        }
    }
}
