package com.google.android.gms.internal.appset;

import com.google.android.gms.appset.AppSetIdInfo;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.TaskUtil;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes2.dex */
final class zzo extends zze {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ TaskCompletionSource f45340hKqkFVOX;

    public zzo(zzp zzpVar, TaskCompletionSource taskCompletionSource) {
        this.f45340hKqkFVOX = taskCompletionSource;
    }

    @Override // com.google.android.gms.internal.appset.zzf
    /* JADX INFO: renamed from: 㵻O㮂ÕᚵØᎅXᳯÞ㭈öⱆÒ㽙ä㣻o㵑Bᗺí㖔üⴎÎᒙÔ㾽ý㦟RᮄSსAὭÑቆa㼫ê㚻ã㷢æᒡYᨵÐ㰚bᅁÓ㭍L㝸dⳣHẳì㥍gㇾw */
    public final void mo41408xa869d141(Status status, com.google.android.gms.appset.zzc zzcVar) {
        TaskUtil.m28103EcrQTnpuWeUzy(status, zzcVar != null ? new AppSetIdInfo(zzcVar.zzb(), zzcVar.zza()) : null, this.f45340hKqkFVOX);
    }
}
