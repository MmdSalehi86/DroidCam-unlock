package com.google.android.gms.internal.ads;

import android.media.AudioTrack;
import android.media.AudioTrack$StreamEventCallback;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzsv extends AudioTrack$StreamEventCallback {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final /* synthetic */ zzsx f44543zyhKqkFVOX;

    public zzsv(zzsx zzsxVar) {
        Objects.requireNonNull(zzsxVar);
        this.f44543zyhKqkFVOX = zzsxVar;
    }

    public final void onDataRequest(AudioTrack audioTrack, int i) {
        zzef zzefVarM40818ixm = this.f44543zyhKqkFVOX.f44546ixm.m40818ixm();
        zzefVarM40818ixm.m34707oBRSAaY(-1, new zzea() { // from class: com.google.android.gms.internal.ads.zzsu
            @Override // com.google.android.gms.internal.ads.zzea
            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
            public final /* synthetic */ void mo34466RSAaYb(Object obj) {
                ((zzqt) obj).mo40668EcrQTnpuWeUzy();
            }
        });
        zzefVarM40818ixm.m34705jtfZsNJMlC();
    }

    public final void onPresentationEnded(AudioTrack audioTrack) {
        zzef zzefVarM40818ixm = this.f44543zyhKqkFVOX.f44546ixm.m40818ixm();
        zzefVarM40818ixm.m34707oBRSAaY(-1, new zzea() { // from class: com.google.android.gms.internal.ads.zzss
            @Override // com.google.android.gms.internal.ads.zzea
            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
            public final /* synthetic */ void mo34466RSAaYb(Object obj) {
                ((zzqt) obj).zzc();
            }
        });
        zzefVarM40818ixm.m34705jtfZsNJMlC();
    }

    public final void onTearDown(AudioTrack audioTrack) {
        zzef zzefVarM40818ixm = this.f44543zyhKqkFVOX.f44546ixm.m40818ixm();
        zzefVarM40818ixm.m34707oBRSAaY(-1, new zzea() { // from class: com.google.android.gms.internal.ads.zzst
            @Override // com.google.android.gms.internal.ads.zzea
            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
            public final /* synthetic */ void mo34466RSAaYb(Object obj) {
                ((zzqt) obj).mo40668EcrQTnpuWeUzy();
            }
        });
        zzefVarM40818ixm.m34705jtfZsNJMlC();
    }
}
