package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import com.google.android.gms.common.internal.Preconditions;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzoz implements Runnable {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final /* synthetic */ Bundle f48762VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final /* synthetic */ zzpa f48763RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ String f48764EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ String f48765hKqkFVOX;

    public zzoz(zzpa zzpaVar, String str, String str2, Bundle bundle) {
        this.f48765hKqkFVOX = str;
        this.f48764EcrQTnpuWeUz = str2;
        this.f48762VOXoBRSAa = bundle;
        Objects.requireNonNull(zzpaVar);
        this.f48763RSAaY = zzpaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzpf zzpfVar = this.f48763RSAaY.f48768zyhKqkFVOX;
        zzpo zzpoVarM45523fZsNJMl = zzpfVar.m45523fZsNJMl();
        long jMo28736zyhKqkFVOX = zzpfVar.mo45155jtfZsNJMlC().mo28736zyhKqkFVOX();
        String str = this.f48765hKqkFVOX;
        zzpfVar.m45464lCixm((zzbg) Preconditions.m28484qkFVOXoB(zzpoVarM45523fZsNJMl.m45612zyhKq(str, this.f48764EcrQTnpuWeUz, this.f48762VOXoBRSAa, "auto", jMo28736zyhKqkFVOX, false, true)), str);
    }
}
