package com.google.android.gms.location;

import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.ApiExceptionUtil;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes2.dex */
final class zzal extends com.google.android.gms.internal.location.zzah {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ TaskCompletionSource f47573hKqkFVOX;

    public zzal(FusedLocationProviderClient fusedLocationProviderClient, TaskCompletionSource taskCompletionSource) {
        this.f47573hKqkFVOX = taskCompletionSource;
    }

    @Override // com.google.android.gms.internal.location.zzai
    public final void zzc() {
    }

    @Override // com.google.android.gms.internal.location.zzai
    /* JADX INFO: renamed from: ᵻãᦢæⴂYᘏÐ〣b㥾ÓᨤL㙰dṌH㒖ìㆇg㲁wㄼáὐG㖞PᎻDⶈj㔩Çዚtၸâ㵕Û㟫f㒣Á */
    public final void mo42157YbLdHgwGPDjtf(com.google.android.gms.internal.location.zzaa zzaaVar) {
        Status statusMo27927Cixm = zzaaVar.mo27927Cixm();
        if (statusMo27927Cixm == null) {
            this.f47573hKqkFVOX.trySetException(new ApiException(new Status(8, "Got null status from location service")));
        } else if (statusMo27927Cixm.m27985AaYbLdH() == 0) {
            this.f47573hKqkFVOX.setResult(Boolean.TRUE);
        } else {
            this.f47573hKqkFVOX.trySetException(ApiExceptionUtil.m28371zyhKqkFVOX(statusMo27927Cixm));
        }
    }
}
