package com.google.android.gms.internal.ads;

import android.os.RemoteException;

/* JADX INFO: loaded from: classes2.dex */
public final class zzetg implements com.google.android.gms.ads.internal.client.zza, zzdky {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public com.google.android.gms.ads.internal.client.zzbe f38255hKqkFVOX;

    @Override // com.google.android.gms.internal.ads.zzdky
    /* JADX INFO: renamed from: ᒕlጋþ㵾ùቦòᗅÿㆼCᗫµⵯñᾰåゾiᖋxㄥm㸛Ë㕮ëᮝ㫲ᲈ㨂ᏽ㒌 */
    public final synchronized void mo32737lCixm() {
        com.google.android.gms.ads.internal.client.zzbe zzbeVar = this.f38255hKqkFVOX;
        if (zzbeVar != null) {
            try {
                zzbeVar.mo26565EcrQTnpuWeUzy();
            } catch (RemoteException e) {
                int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                com.google.android.gms.ads.internal.util.client.zzo.m27059qkFVOXoBRSAaY("Remote Exception at onPhysicalClick.", e);
            }
        }
    }

    @Override // com.google.android.gms.ads.internal.client.zza
    /* JADX INFO: renamed from: ṢÉឥÚᖈz㷄ûዔyᥝÅ㐅Ã㾹Äⴻï㰈Ýრhᐅô㬘KᥧÏẕÂ㶣qኒÍ */
    public final synchronized void mo26339zyhKq() {
        com.google.android.gms.ads.internal.client.zzbe zzbeVar = this.f38255hKqkFVOX;
        if (zzbeVar != null) {
            try {
                zzbeVar.mo26565EcrQTnpuWeUzy();
            } catch (RemoteException e) {
                int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                com.google.android.gms.ads.internal.util.client.zzo.m27059qkFVOXoBRSAaY("Remote Exception at onAdClicked.", e);
            }
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final synchronized void m35197zyhKqkFVOX(com.google.android.gms.ads.internal.client.zzbe zzbeVar) {
        this.f38255hKqkFVOX = zzbeVar;
    }

    @Override // com.google.android.gms.internal.ads.zzdky
    /* JADX INFO: renamed from: 㾫ñ㷧åⵘiᅏxṿmⴉË㙀ë㞸ፉ㛹㤮ᶛሂᡑᏼ㣠㗪ⲟ㠭ᑩ㝂㓚 */
    public final synchronized void mo32788ixm() {
    }
}
