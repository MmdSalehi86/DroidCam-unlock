package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import com.google.android.gms.common.internal.Preconditions;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzkh implements Runnable {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ zzli f48423EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ Bundle f48424hKqkFVOX;

    public zzkh(zzli zzliVar, Bundle bundle) {
        this.f48424hKqkFVOX = bundle;
        Objects.requireNonNull(zzliVar);
        this.f48423EcrQTnpuWeUz = zzliVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzli zzliVar = this.f48423EcrQTnpuWeUz;
        zzliVar.mo44836puWeUzyhK();
        zzliVar.m44865fZsNJMl();
        Bundle bundle = this.f48424hKqkFVOX;
        Preconditions.m28484qkFVOXoB(bundle);
        String string = bundle.getString("name");
        String string2 = bundle.getString("origin");
        Preconditions.m28491qkFVOXoBRSAaY(string);
        Preconditions.m28491qkFVOXoBRSAaY(string2);
        Preconditions.m28484qkFVOXoB(bundle.get("value"));
        if (!zzliVar.f48345zyhKqkFVOX.m45157qkFVOXoBRSAaY()) {
            zzliVar.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44911zyhKqkFVOX("Conditional property not set since app measurement is disabled");
            return;
        }
        zzpk zzpkVar = new zzpk(string, bundle.getLong("triggered_timestamp"), bundle.get("value"), string2);
        try {
            zzib zzibVar = zzliVar.f48345zyhKqkFVOX;
            zzbg zzbgVarM45612zyhKq = zzibVar.m45152LdHgwGPDjtfZsNJM().m45612zyhKq(bundle.getString("app_id"), bundle.getString("triggered_event_name"), bundle.getBundle("triggered_event_params"), string2, 0L, true, true);
            zzliVar.f48345zyhKqkFVOX.m45137XoBRSAaYbLdHgw().m45348MlCixm(new zzah(bundle.getString("app_id"), string2, zzpkVar, bundle.getLong("creation_timestamp"), false, bundle.getString("trigger_event_name"), zzibVar.m45152LdHgwGPDjtfZsNJM().m45612zyhKq(bundle.getString("app_id"), bundle.getString("timed_out_event_name"), bundle.getBundle("timed_out_event_params"), string2, 0L, true, true), bundle.getLong("trigger_timeout"), zzbgVarM45612zyhKq, bundle.getLong("time_to_live"), zzibVar.m45152LdHgwGPDjtfZsNJM().m45612zyhKq(bundle.getString("app_id"), bundle.getString("expired_event_name"), bundle.getBundle("expired_event_params"), string2, 0L, true, true)));
        } catch (IllegalArgumentException unused) {
        }
    }
}
