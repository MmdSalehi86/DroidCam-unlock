package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import com.google.android.gms.ads.VideoController;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdvh extends VideoController.VideoLifecycleCallbacks {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzdpt f36508zyhKqkFVOX;

    public zzdvh(zzdpt zzdptVar) {
        this.f36508zyhKqkFVOX = zzdptVar;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static com.google.android.gms.ads.internal.client.zzed m34285jtfZsNJMlC(zzdpt zzdptVar) {
        com.google.android.gms.ads.internal.client.zzea zzeaVarM34009hKqkFVOXoB = zzdptVar.m34009hKqkFVOXoB();
        if (zzeaVarM34009hKqkFVOXoB == null) {
            return null;
        }
        try {
            return zzeaVarM34009hKqkFVOXoB.mo26718EcrQTnpuWeU();
        } catch (RemoteException unused) {
            return null;
        }
    }

    @Override // com.google.android.gms.ads.VideoController.VideoLifecycleCallbacks
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final void mo26448ixm() {
        com.google.android.gms.ads.internal.client.zzed zzedVarM34285jtfZsNJMlC = m34285jtfZsNJMlC(this.f36508zyhKqkFVOX);
        if (zzedVarM34285jtfZsNJMlC == null) {
            return;
        }
        try {
            zzedVarM34285jtfZsNJMlC.mo26736oBRSAaY();
        } catch (RemoteException e) {
            int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27059qkFVOXoBRSAaY("Unable to call onVideoEnd()", e);
        }
    }

    @Override // com.google.android.gms.ads.VideoController.VideoLifecycleCallbacks
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo26449zyhKqkFVOX() {
        com.google.android.gms.ads.internal.client.zzed zzedVarM34285jtfZsNJMlC = m34285jtfZsNJMlC(this.f36508zyhKqkFVOX);
        if (zzedVarM34285jtfZsNJMlC == null) {
            return;
        }
        try {
            zzedVarM34285jtfZsNJMlC.mo26735jtfZsNJMlC();
        } catch (RemoteException e) {
            int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27059qkFVOXoBRSAaY("Unable to call onVideoEnd()", e);
        }
    }

    @Override // com.google.android.gms.ads.VideoController.VideoLifecycleCallbacks
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public final void mo26450oBRSAaY() {
        com.google.android.gms.ads.internal.client.zzed zzedVarM34285jtfZsNJMlC = m34285jtfZsNJMlC(this.f36508zyhKqkFVOX);
        if (zzedVarM34285jtfZsNJMlC == null) {
            return;
        }
        try {
            zzedVarM34285jtfZsNJMlC.mo26734ixm();
        } catch (RemoteException e) {
            int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27059qkFVOXoBRSAaY("Unable to call onVideoEnd()", e);
        }
    }
}
