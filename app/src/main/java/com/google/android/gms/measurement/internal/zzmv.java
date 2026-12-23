package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzmv implements Runnable {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final /* synthetic */ zzr f48627VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final /* synthetic */ com.google.android.gms.internal.measurement.zzcu f48628RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ String f48629EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final /* synthetic */ zznk f48630LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ String f48631hKqkFVOX;

    public zzmv(zznk zznkVar, String str, String str2, zzr zzrVar, com.google.android.gms.internal.measurement.zzcu zzcuVar) {
        this.f48631hKqkFVOX = str;
        this.f48629EcrQTnpuWeUz = str2;
        this.f48627VOXoBRSAa = zzrVar;
        this.f48628RSAaY = zzcuVar;
        Objects.requireNonNull(zznkVar);
        this.f48630LdHgwGPDjtfZsNJM = zznkVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.google.android.gms.internal.measurement.zzcu zzcuVar;
        zzpo zzpoVarM45152LdHgwGPDjtfZsNJM;
        ArrayList arrayList = new ArrayList();
        try {
            try {
                zznk zznkVar = this.f48630LdHgwGPDjtfZsNJM;
                zzga zzgaVarM45321OXoBRS = zznkVar.m45321OXoBRS();
                if (zzgaVarM45321OXoBRS == null) {
                    zzib zzibVar = zznkVar.f48345zyhKqkFVOX;
                    zzibVar.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44910ixm("Failed to get conditional properties; not connected to service", this.f48631hKqkFVOX, this.f48629EcrQTnpuWeUz);
                    zzpoVarM45152LdHgwGPDjtfZsNJM = zzibVar.m45152LdHgwGPDjtfZsNJM();
                    zzcuVar = this.f48628RSAaY;
                } else {
                    zzr zzrVar = this.f48627VOXoBRSAa;
                    Preconditions.m28484qkFVOXoB(zzrVar);
                    arrayList = zzpo.m45589RSAaYbLdHg(zzgaVarM45321OXoBRS.mo44861hKqkFVOX(this.f48631hKqkFVOX, this.f48629EcrQTnpuWeUz, zzrVar));
                    zznkVar.m45327XoBRSAaYbLdHgw();
                    zznk zznkVar2 = this.f48630LdHgwGPDjtfZsNJM;
                    zzcuVar = this.f48628RSAaY;
                    zzpoVarM45152LdHgwGPDjtfZsNJM = zznkVar2.f48345zyhKqkFVOX.m45152LdHgwGPDjtfZsNJM();
                }
            } catch (RemoteException e) {
                this.f48630LdHgwGPDjtfZsNJM.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44909RSAaYb("Failed to get conditional properties; remote exception", this.f48631hKqkFVOX, this.f48629EcrQTnpuWeUz, e);
            }
            zzpoVarM45152LdHgwGPDjtfZsNJM.m45610Cixm(zzcuVar, arrayList);
        } catch (Throwable th) {
            zznk zznkVar3 = this.f48630LdHgwGPDjtfZsNJM;
            zznkVar3.f48345zyhKqkFVOX.m45152LdHgwGPDjtfZsNJM().m45610Cixm(this.f48628RSAaY, arrayList);
            throw th;
        }
    }
}
