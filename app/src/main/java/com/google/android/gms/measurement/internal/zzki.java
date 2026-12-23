package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import com.google.android.gms.common.internal.Preconditions;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzki implements Runnable {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ zzli f48425EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ Bundle f48426hKqkFVOX;

    public zzki(zzli zzliVar, Bundle bundle) {
        this.f48426hKqkFVOX = bundle;
        Objects.requireNonNull(zzliVar);
        this.f48425EcrQTnpuWeUz = zzliVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzli zzliVar = this.f48425EcrQTnpuWeUz;
        zzliVar.mo44836puWeUzyhK();
        zzliVar.m44865fZsNJMl();
        Bundle bundle = this.f48426hKqkFVOX;
        Preconditions.m28484qkFVOXoB(bundle);
        String strM28491qkFVOXoBRSAaY = Preconditions.m28491qkFVOXoBRSAaY(bundle.getString("name"));
        if (!zzliVar.f48345zyhKqkFVOX.m45157qkFVOXoBRSAaY()) {
            zzliVar.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44911zyhKqkFVOX("Conditional property not cleared since app measurement is disabled");
            return;
        }
        try {
            zzliVar.f48345zyhKqkFVOX.m45137XoBRSAaYbLdHgw().m45348MlCixm(new zzah(bundle.getString("app_id"), "", new zzpk(strM28491qkFVOXoBRSAaY, 0L, null, ""), bundle.getLong("creation_timestamp"), bundle.getBoolean("active"), bundle.getString("trigger_event_name"), null, bundle.getLong("trigger_timeout"), null, bundle.getLong("time_to_live"), zzliVar.f48345zyhKqkFVOX.m45152LdHgwGPDjtfZsNJM().m45612zyhKq(bundle.getString("app_id"), bundle.getString("expired_event_name"), bundle.getBundle("expired_event_params"), "", bundle.getLong("creation_timestamp"), true, true)));
        } catch (IllegalArgumentException unused) {
        }
    }
}
