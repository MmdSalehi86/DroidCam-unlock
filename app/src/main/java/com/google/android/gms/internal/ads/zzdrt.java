package com.google.android.gms.internal.ads;

import androidx.collection.ArrayMap;
import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdrt implements zzddl {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final Executor f36155VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final Executor f36156RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final zzdpy f36157EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final zzdpt f36158hKqkFVOX;

    public zzdrt(zzdpt zzdptVar, zzdpy zzdpyVar, Executor executor, Executor executor2) {
        this.f36158hKqkFVOX = zzdptVar;
        this.f36157EcrQTnpuWeUz = zzdpyVar;
        this.f36155VOXoBRSAa = executor;
        this.f36156RSAaY = executor2;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final void m34160zyhKqkFVOX(final zzcku zzckuVar) {
        this.f36155VOXoBRSAa.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzdrs
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zzckuVar.mo31706XoBRSAaYbLdH("onSdkImpression", new ArrayMap());
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzddl
    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L */
    public final void mo33236OXoBRSAaYbL() {
        if (this.f36157EcrQTnpuWeUz.mo34063RSAaYb()) {
            zzdpt zzdptVar = this.f36158hKqkFVOX;
            zzeln zzelnVarM34037EcrQTnpuWeUz = zzdptVar.m34037EcrQTnpuWeUz();
            if (zzelnVarM34037EcrQTnpuWeUz == null && zzdptVar.m34047AaYbLdHgwGPDjtfZ() != null && ((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30124ZsNJMlC)).booleanValue()) {
                InterfaceFutureC0647g3 interfaceFutureC0647g3M34047AaYbLdHgwGPDjtfZ = zzdptVar.m34047AaYbLdHgwGPDjtfZ();
                zzcfw zzcfwVarM34061hKqkFVOX = zzdptVar.m34061hKqkFVOX();
                if (interfaceFutureC0647g3M34047AaYbLdHgwGPDjtfZ == null || zzcfwVarM34061hKqkFVOX == null) {
                    return;
                }
                zzhbw.m37812OXoBRSAaYbL(zzhbw.m37813zyhKqkFVOX(interfaceFutureC0647g3M34047AaYbLdHgwGPDjtfZ, zzcfwVarM34061hKqkFVOX), new zzdrr(this), this.f36156RSAaY);
                return;
            }
            if (zzelnVarM34037EcrQTnpuWeUz != null) {
                zzcku zzckuVarM34027sNJMlCixm = zzdptVar.m34027sNJMlCixm();
                zzcku zzckuVarM34035ixm = zzdptVar.m34035ixm();
                if (zzckuVarM34027sNJMlCixm == null) {
                    zzckuVarM34027sNJMlCixm = zzckuVarM34035ixm == null ? null : zzckuVarM34035ixm;
                }
                if (zzckuVarM34027sNJMlCixm != null) {
                    m34160zyhKqkFVOX(zzckuVarM34027sNJMlCixm);
                }
            }
        }
    }
}
