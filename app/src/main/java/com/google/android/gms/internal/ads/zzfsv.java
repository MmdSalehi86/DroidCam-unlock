package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;
import com.google.android.gms.ads.internal.ClientApi;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfsv extends zzfub {
    public zzfsv(ClientApi clientApi, Context context, int i, zzflu zzfluVar, com.google.android.gms.ads.internal.client.zzfp zzfpVar, com.google.android.gms.ads.internal.client.zzcb zzcbVar, ScheduledExecutorService scheduledExecutorService, zzfoo zzfooVar, zzfsw zzfswVar, Clock clock) {
        super(clientApi, context, i, zzfluVar, zzfpVar, zzcbVar, scheduledExecutorService, zzfooVar, zzfswVar, clock);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0086  */
    @Override // com.google.android.gms.internal.ads.zzfub
    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public final InterfaceFutureC0647g3 mo36176sNJMlCixm(Context context) {
        zzfsv zzfsvVar;
        zzbvc zzbvcVarM35753RSAaYb = this.f39967RSAaYb.m35753RSAaYb();
        if (zzbvcVarM35753RSAaYb == null) {
            return zzhbw.m37805ixm(new zzfso(1, "Failed to create an app open ad manager."));
        }
        zzfgm zzfgmVar = (zzfgm) this.f39977zyhKqkFVOX.mo26523hKqkFVOXoB(ObjectWrapper.m28858xa7fb02d5(context), com.google.android.gms.ads.internal.client.zzr.m26889xm(), ((com.google.android.gms.ads.internal.client.zzfp) this.f39984oBRSAaY.get()).f24134hKqkFVOX, zzbvcVarM35753RSAaYb, this.f39975ixm);
        if (zzfgmVar == null) {
            return zzhbw.m37805ixm(new zzfso(1, "Failed to create an app open ad manager."));
        }
        zzhcp zzhcpVarM37831LdHgwGPDjtfZsNJM = zzhcp.m37831LdHgwGPDjtfZsNJM();
        try {
            m36252EcrQTnpuWeUzy(((com.google.android.gms.ads.internal.client.zzfp) this.f39984oBRSAaY.get()).f24130VOXoBRSAa);
            zzfsn zzfsnVar = this.f39980jtfZsNJMlC;
            if (zzfsnVar != null) {
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30251Cixm)).booleanValue()) {
                    zzfsvVar = this;
                    try {
                        zzfgmVar.m35490gwGPDjtfZsNJMl(new zzfsy(zzfsnVar, this.f39979zyhKq, ((Long) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30266Cixm)).longValue(), zzfsvVar));
                    } catch (RemoteException e) {
                        e = e;
                        com.google.android.gms.ads.internal.util.client.zzo.m27059qkFVOXoBRSAaY("Failed to load app open ad.", e);
                        return zzhbw.m37805ixm(new zzfso(1, "remote exception"));
                    }
                } else {
                    zzfsvVar = this;
                }
            } else {
                zzfsvVar = this;
            }
            zzfgmVar.mo26628xm(new zzfsu(new zzfto(this, zzhcpVarM37831LdHgwGPDjtfZsNJM), ((com.google.android.gms.ads.internal.client.zzfp) zzfsvVar.f39984oBRSAaY.get()).f24134hKqkFVOX));
            zzfgmVar.mo26615puWeUzyh(((com.google.android.gms.ads.internal.client.zzfp) zzfsvVar.f39984oBRSAaY.get()).f24130VOXoBRSAa);
            return zzhcpVarM37831LdHgwGPDjtfZsNJM;
        } catch (RemoteException e2) {
            e = e2;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzfub
    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public final long mo36177AaYbLdHgwGPDjtfZ() {
        return ((Long) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29863YbLdHgwGPDjtfZsN)).longValue();
    }

    @Override // com.google.android.gms.internal.ads.zzfub
    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* bridge */ /* synthetic */ com.google.android.gms.ads.internal.client.zzdx mo36178hKqkFVOX(Object obj) {
        try {
            return ((zzbgj) obj).mo31026oBRSAaY();
        } catch (RemoteException e) {
            int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27051EcrQTnpuWeUzy("Failed to get response info for the app open ad.", e);
            return null;
        }
    }

    public zzfsv(String str, ClientApi clientApi, Context context, int i, zzflu zzfluVar, com.google.android.gms.ads.internal.client.zzfp zzfpVar, com.google.android.gms.ads.internal.client.zzce zzceVar, ScheduledExecutorService scheduledExecutorService, zzfoo zzfooVar, zzfsw zzfswVar, Clock clock, zzfsn zzfsnVar) {
        super(str, clientApi, context, i, zzfluVar, zzfpVar, zzceVar, scheduledExecutorService, zzfooVar, zzfswVar, clock, zzfsnVar);
    }
}
