package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzmb implements Runnable {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final /* synthetic */ zzr f48568VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final /* synthetic */ boolean f48569RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ String f48570EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final /* synthetic */ com.google.android.gms.internal.measurement.zzcu f48571LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final /* synthetic */ zznk f48572jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ String f48573hKqkFVOX;

    public zzmb(zznk zznkVar, String str, String str2, zzr zzrVar, boolean z, com.google.android.gms.internal.measurement.zzcu zzcuVar) {
        this.f48573hKqkFVOX = str;
        this.f48570EcrQTnpuWeUz = str2;
        this.f48568VOXoBRSAa = zzrVar;
        this.f48569RSAaY = z;
        this.f48571LdHgwGPDjtfZsNJM = zzcuVar;
        Objects.requireNonNull(zznkVar);
        this.f48572jtfZsNJMlC = zznkVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        Bundle bundle;
        RemoteException e;
        Bundle bundle2 = new Bundle();
        try {
            zznk zznkVar = this.f48572jtfZsNJMlC;
            zzga zzgaVarM45321OXoBRS = zznkVar.m45321OXoBRS();
            if (zzgaVarM45321OXoBRS == null) {
                zzib zzibVar = zznkVar.f48345zyhKqkFVOX;
                zzibVar.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44910ixm("Failed to get user properties; not connected to service", this.f48573hKqkFVOX, this.f48570EcrQTnpuWeUz);
                zzibVar.m45152LdHgwGPDjtfZsNJM().m45638zyhK(this.f48571LdHgwGPDjtfZsNJM, bundle2);
                return;
            }
            zzr zzrVar = this.f48568VOXoBRSAa;
            Preconditions.m28484qkFVOXoB(zzrVar);
            List<zzpk> listMo44841vIEcrQTnpu = zzgaVarM45321OXoBRS.mo44841vIEcrQTnpu(this.f48573hKqkFVOX, this.f48570EcrQTnpuWeUz, this.f48569RSAaY, zzrVar);
            String[] strArr = zzpo.f48849lCixm;
            bundle = new Bundle();
            if (listMo44841vIEcrQTnpu != null) {
                for (zzpk zzpkVar : listMo44841vIEcrQTnpu) {
                    String str = zzpkVar.f48840LdHgwGPDjtfZsNJM;
                    if (str != null) {
                        bundle.putString(zzpkVar.f48839EcrQTnpuWeUz, str);
                    } else {
                        Long l = zzpkVar.f48837RSAaY;
                        if (l != null) {
                            bundle.putLong(zzpkVar.f48839EcrQTnpuWeUz, l.longValue());
                        } else {
                            Double d = zzpkVar.f48838zyhKqkFVO;
                            if (d != null) {
                                bundle.putDouble(zzpkVar.f48839EcrQTnpuWeUz, d.doubleValue());
                            }
                        }
                    }
                }
            }
            try {
                try {
                    zznkVar.m45327XoBRSAaYbLdHgw();
                    zzib zzibVar2 = zznkVar.f48345zyhKqkFVOX;
                    zzibVar2.m45152LdHgwGPDjtfZsNJM().m45638zyhK(this.f48571LdHgwGPDjtfZsNJM, bundle);
                } catch (RemoteException e2) {
                    e = e2;
                    this.f48572jtfZsNJMlC.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44910ixm("Failed to get user properties; remote exception", this.f48573hKqkFVOX, e);
                    zznk zznkVar2 = this.f48572jtfZsNJMlC;
                    zznkVar2.f48345zyhKqkFVOX.m45152LdHgwGPDjtfZsNJM().m45638zyhK(this.f48571LdHgwGPDjtfZsNJM, bundle);
                }
            } catch (Throwable th) {
                th = th;
                bundle2 = bundle;
                zznk zznkVar3 = this.f48572jtfZsNJMlC;
                zznkVar3.f48345zyhKqkFVOX.m45152LdHgwGPDjtfZsNJM().m45638zyhK(this.f48571LdHgwGPDjtfZsNJM, bundle2);
                throw th;
            }
        } catch (RemoteException e3) {
            bundle = bundle2;
            e = e3;
        } catch (Throwable th2) {
            th = th2;
            zznk zznkVar4 = this.f48572jtfZsNJMlC;
            zznkVar4.f48345zyhKqkFVOX.m45152LdHgwGPDjtfZsNJM().m45638zyhK(this.f48571LdHgwGPDjtfZsNJM, bundle2);
            throw th;
        }
    }
}
