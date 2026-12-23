package com.google.android.gms.measurement.internal;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.google.android.gms.internal.measurement.zzql;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class zzw extends BroadcastReceiver {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzib f48892zyhKqkFVOX;

    public zzw(zzib zzibVar) {
        this.f48892zyhKqkFVOX = zzibVar;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (intent == null) {
            this.f48892zyhKqkFVOX.mo45150zyhKqkFVOX().m44928OXoBRSAaYbL().m44911zyhKqkFVOX("App receiver called with null intent");
            return;
        }
        String action = intent.getAction();
        if (action == null) {
            this.f48892zyhKqkFVOX.mo45150zyhKqkFVOX().m44928OXoBRSAaYbL().m44911zyhKqkFVOX("App receiver called with null action");
            return;
        }
        int iHashCode = action.hashCode();
        if (iHashCode != -1928239649) {
            if (iHashCode == 1279883384 && action.equals("com.google.android.gms.measurement.BATCHES_AVAILABLE")) {
                zzib zzibVar = this.f48892zyhKqkFVOX;
                zzibVar.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44911zyhKqkFVOX("[sgtm] App Receiver notified batches are available");
                zzibVar.mo45126EcrQTnpuWeUzy().m45109ixm(new Runnable() { // from class: com.google.android.gms.measurement.internal.zzt
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        this.f48889hKqkFVOX.m45657zyhKqkFVOX();
                    }
                });
                return;
            }
        } else if (action.equals("com.google.android.gms.measurement.TRIGGERS_AVAILABLE")) {
            final zzib zzibVar2 = this.f48892zyhKqkFVOX;
            zzql.m43856zyhKqkFVOX();
            if (zzibVar2.m45141sNJMlCixm().m44673EcrQTnpuWeU(null, zzfx.f47969npuWeUzy)) {
                zzibVar2.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44911zyhKqkFVOX("App receiver notified triggers are available");
                zzibVar2.mo45126EcrQTnpuWeUzy().m45109ixm(new Runnable() { // from class: com.google.android.gms.measurement.internal.zzu
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        zzib zzibVar3 = zzibVar2;
                        if (!zzibVar3.m45152LdHgwGPDjtfZsNJM().m45623ZsNJMlCixm()) {
                            zzibVar3.mo45150zyhKqkFVOX().m44928OXoBRSAaYbL().m44911zyhKqkFVOX("registerTrigger called but app not eligible");
                            return;
                        }
                        zzibVar3.m45136RSAaY().m45220fZsNJMlCixm();
                        final zzli zzliVarM45136RSAaY = zzibVar3.m45136RSAaY();
                        Objects.requireNonNull(zzliVarM45136RSAaY);
                        new Thread(new Runnable() { // from class: com.google.android.gms.measurement.internal.zzv
                            @Override // java.lang.Runnable
                            public final /* synthetic */ void run() {
                                zzliVarM45136RSAaY.m45259sNJMlC();
                            }
                        }).start();
                    }
                });
                return;
            }
            return;
        }
        this.f48892zyhKqkFVOX.mo45150zyhKqkFVOX().m44928OXoBRSAaYbL().m44911zyhKqkFVOX("App receiver called with unknown action");
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final /* synthetic */ void m45657zyhKqkFVOX() {
        this.f48892zyhKqkFVOX.m45132OXoBRS().m45281RSAaYbLdHgwGP(((Long) zzfx.f47996jtfZsNJMlC.m44837EcrQTnpuWeUzy(null)).longValue());
    }
}
