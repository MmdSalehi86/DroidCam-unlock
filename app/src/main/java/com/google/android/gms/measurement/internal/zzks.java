package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzks implements Runnable {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ zzli f48449EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ zzaz f48450hKqkFVOX;

    public zzks(zzli zzliVar, zzaz zzazVar) {
        this.f48450hKqkFVOX = zzazVar;
        Objects.requireNonNull(zzliVar);
        this.f48449EcrQTnpuWeUz = zzliVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzli zzliVar = this.f48449EcrQTnpuWeUz;
        zzib zzibVar = zzliVar.f48345zyhKqkFVOX;
        zzhg zzhgVarM45154AaYbLdHgwGPDjtfZ = zzibVar.m45154AaYbLdHgwGPDjtfZ();
        zzib zzibVar2 = zzhgVarM45154AaYbLdHgwGPDjtfZ.f48345zyhKqkFVOX;
        zzhgVarM45154AaYbLdHgwGPDjtfZ.mo44836puWeUzyhK();
        zzaz zzazVarM45046lCixm = zzhgVarM45154AaYbLdHgwGPDjtfZ.m45046lCixm();
        zzaz zzazVar = this.f48450hKqkFVOX;
        if (!zzjk.m45187lCixm(zzazVar.m44799EcrQTnpuWeUzy(), zzazVarM45046lCixm.m44799EcrQTnpuWeUzy())) {
            zzibVar.mo45150zyhKqkFVOX().m44920lCixm().m44908EcrQTnpuWeUzy("Lower precedence consent source ignored, proposed source", Integer.valueOf(zzazVar.m44799EcrQTnpuWeUzy()));
            return;
        }
        SharedPreferences.Editor editorEdit = zzhgVarM45154AaYbLdHgwGPDjtfZ.m45044EcrQTnpuWeU().edit();
        editorEdit.putString("dma_consent_settings", zzazVar.m44806oBRSAaY());
        editorEdit.apply();
        zzibVar.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44908EcrQTnpuWeUzy("Setting DMA consent(FE)", zzazVar);
        zzib zzibVar3 = zzliVar.f48345zyhKqkFVOX;
        if (zzibVar3.m45137XoBRSAaYbLdHgw().m45357jtfZsNJMlC()) {
            zzibVar3.m45137XoBRSAaYbLdHgw().m45312vIEcrQTnpuWeU();
        } else {
            zzibVar3.m45137XoBRSAaYbLdHgw().m45359tfZsNJMlCixm(false);
        }
    }
}
