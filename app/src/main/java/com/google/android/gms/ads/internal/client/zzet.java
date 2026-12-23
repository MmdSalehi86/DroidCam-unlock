package com.google.android.gms.ads.internal.client;

import com.google.android.gms.ads.initialization.InitializationStatus;
import com.google.android.gms.ads.initialization.OnInitializationCompleteListener;
import com.google.android.gms.internal.ads.zzbrv;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzet extends zzbrv {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ zzeu f24095hKqkFVOX;

    public /* synthetic */ zzet(zzeu zzeuVar, byte[] bArr) {
        Objects.requireNonNull(zzeuVar);
        this.f24095hKqkFVOX = zzeuVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbrw
    /* JADX INFO: renamed from: ᔱñ㡲å㦛iₒxᯅmዠËጟë㺖㧅ᡅạ㬲㼩ⱄⲊᓆ㒷ⶭᚔᒣጂ㣓㠗㿳, reason: contains not printable characters */
    public final void mo26814ixm(List list) {
        int i;
        ArrayList arrayList;
        zzeu zzeuVar = this.f24095hKqkFVOX;
        synchronized (zzeuVar.m26823RSAaYbLdHgwGP()) {
            zzeuVar.m26831zyhKqkFVOX(false);
            zzeuVar.m26830OXoBRSAaYbL(true);
            arrayList = new ArrayList(zzeuVar.m26821EcrQTnpuWeU());
            zzeuVar.m26821EcrQTnpuWeU().clear();
        }
        InitializationStatus initializationStatusM26815EcrQTnpuWeUzy = zzeu.m26815EcrQTnpuWeUzy(list);
        int size = arrayList.size();
        for (i = 0; i < size; i++) {
            ((OnInitializationCompleteListener) arrayList.get(i)).mo22713zyhKqkFVOX(initializationStatusM26815EcrQTnpuWeUzy);
        }
    }
}
