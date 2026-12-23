package com.google.android.gms.internal.location;

import android.location.Location;
import com.google.android.gms.common.api.internal.ListenerHolder;

/* JADX INFO: loaded from: classes2.dex */
final class zzau extends com.google.android.gms.location.zzbc {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final ListenerHolder f46022hKqkFVOX;

    public zzau(ListenerHolder listenerHolder) {
        this.f46022hKqkFVOX = listenerHolder;
    }

    public final synchronized void zzc() {
        this.f46022hKqkFVOX.m28069zyhKqkFVOX();
    }

    @Override // com.google.android.gms.location.zzbd
    /* JADX INFO: renamed from: ᵶf㴉Á㾗àᅠZᕄèᣤÙ㥶sᣒN㷓JᛗÀᕖð㰦M㬤éᴓú㓤lᬬþჽùៗòᑶÿᘵC㝹µᬌñᛌåぇi㞇x㮫m㾒Ë, reason: contains not printable characters */
    public final synchronized void mo42183fZsNJMlCixm(Location location) {
        this.f46022hKqkFVOX.m28068ixm(new zzat(this, location));
    }
}
