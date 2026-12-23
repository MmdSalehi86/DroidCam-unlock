package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zznw implements Runnable {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final /* synthetic */ zznx f48702VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final long f48703EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final long f48704hKqkFVOX;

    public zznw(zznx zznxVar, long j, long j2) {
        Objects.requireNonNull(zznxVar);
        this.f48702VOXoBRSAa = zznxVar;
        this.f48704hKqkFVOX = j;
        this.f48703EcrQTnpuWeUz = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f48702VOXoBRSAa.f48705EcrQTnpuWeUzy.f48345zyhKqkFVOX.mo45126EcrQTnpuWeUzy().m45109ixm(new Runnable() { // from class: com.google.android.gms.measurement.internal.zznv
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zznw zznwVar = this.f48701hKqkFVOX;
                zzob zzobVar = zznwVar.f48702VOXoBRSAa.f48705EcrQTnpuWeUzy;
                zzobVar.mo44836puWeUzyhK();
                zzib zzibVar = zzobVar.f48345zyhKqkFVOX;
                zzibVar.mo45150zyhKqkFVOX().m44927xm().m44911zyhKqkFVOX("Application going to the background");
                zzibVar.m45154AaYbLdHgwGPDjtfZ().f48162ixm.m45031EcrQTnpuWeUzy(true);
                zzobVar.m45388RSAaYbLdHgwGP(true);
                if (!zzibVar.m45141sNJMlCixm().m44670OXoBRS()) {
                    long j = zznwVar.f48703EcrQTnpuWeUz;
                    zznz zznzVar = zzobVar.f48717jtfZsNJMlC;
                    zznzVar.m45379RSAaYb(false, false, j);
                    zznzVar.m45378EcrQTnpuWeUzy(j);
                }
                zzibVar.mo45150zyhKqkFVOX().m44920lCixm().m44908EcrQTnpuWeUzy("Application backgrounded at: timestamp_millis", Long.valueOf(zznwVar.f48704hKqkFVOX));
                zzib zzibVar2 = zzobVar.f48345zyhKqkFVOX;
                zzli zzliVarM45136RSAaY = zzibVar2.m45136RSAaY();
                zzliVarM45136RSAaY.mo44836puWeUzyhK();
                zzib zzibVar3 = zzliVarM45136RSAaY.f48345zyhKqkFVOX;
                zzliVarM45136RSAaY.m44865fZsNJMl();
                zznk zznkVarM45137XoBRSAaYbLdHgw = zzibVar3.m45137XoBRSAaYbLdHgw();
                zznkVarM45137XoBRSAaYbLdHgw.mo44836puWeUzyhK();
                zznkVarM45137XoBRSAaYbLdHgw.m44865fZsNJMl();
                if (!zznkVarM45137XoBRSAaYbLdHgw.m45361hKqkFVOX() || zznkVarM45137XoBRSAaYbLdHgw.f48345zyhKqkFVOX.m45152LdHgwGPDjtfZsNJM().m45652Cixm() >= 242600) {
                    zzibVar3.m45137XoBRSAaYbLdHgw().m45342ixm();
                }
                if (zzibVar.m45141sNJMlCixm().m44673EcrQTnpuWeU(null, zzfx.f47968EcrQTnpuWeUzy)) {
                    long jM44695jtfZsNJMlC = zzibVar.m45152LdHgwGPDjtfZsNJM().m45650VOXoBRSAaYb(zzibVar.mo45158oBRSAaY().getPackageName(), zzibVar.m45141sNJMlCixm().m44672zyhKq()) ? 1000L : zzibVar.m45141sNJMlCixm().m44695jtfZsNJMlC(zzibVar.mo45158oBRSAaY().getPackageName(), zzfx.f47927zyhKqkFVO);
                    zzibVar.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44908EcrQTnpuWeUzy("[sgtm] Scheduling batch upload with minimum latency in millis", Long.valueOf(jM44695jtfZsNJMlC));
                    zzibVar2.m45132OXoBRS().m45281RSAaYbLdHgwGP(jM44695jtfZsNJMlC);
                }
            }
        });
    }
}
