package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.content.Intent;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
public final class zzhk {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zza f48182zyhKqkFVOX;

    public interface zza {
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        void mo44639zyhKqkFVOX(Context context, Intent intent);
    }

    public zzhk(zza zzaVar) {
        Preconditions.m28484qkFVOXoB(zzaVar);
        this.f48182zyhKqkFVOX = zzaVar;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m45059zyhKqkFVOX(Context context, Intent intent) {
        zzib zzibVarM45120xb13f1487 = zzib.m45120xb13f1487(context, null, null);
        zzgt zzgtVarMo45150zyhKqkFVOX = zzibVarM45120xb13f1487.mo45150zyhKqkFVOX();
        if (intent == null) {
            zzgtVarMo45150zyhKqkFVOX.m44928OXoBRSAaYbL().m44911zyhKqkFVOX("Receiver called with null intent");
            return;
        }
        zzibVarM45120xb13f1487.mo45146ixm();
        String action = intent.getAction();
        zzgtVarMo45150zyhKqkFVOX.m44922sNJMlCixm().m44908EcrQTnpuWeUzy("Local receiver got", action);
        if (!"com.google.android.gms.measurement.UPLOAD".equals(action)) {
            if ("com.android.vending.INSTALL_REFERRER".equals(action)) {
                zzgtVarMo45150zyhKqkFVOX.m44928OXoBRSAaYbL().m44911zyhKqkFVOX("Install Referrer Broadcasts are deprecated");
            }
        } else {
            Intent className = new Intent().setClassName(context, "com.google.android.gms.measurement.AppMeasurementService");
            className.setAction("com.google.android.gms.measurement.UPLOAD");
            zzgtVarMo45150zyhKqkFVOX.m44922sNJMlCixm().m44911zyhKqkFVOX("Starting wakeful intent.");
            this.f48182zyhKqkFVOX.mo44639zyhKqkFVOX(context, className);
        }
    }
}
