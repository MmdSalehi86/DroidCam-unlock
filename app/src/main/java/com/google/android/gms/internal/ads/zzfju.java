package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import com.google.android.gms.ads.rewarded.OnAdMetadataChangedListener;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzfju implements OnAdMetadataChangedListener {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ zzfjw f39246EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ com.google.android.gms.ads.internal.client.zzdn f39247hKqkFVOX;

    public zzfju(zzfjw zzfjwVar, com.google.android.gms.ads.internal.client.zzdn zzdnVar) {
        this.f39247hKqkFVOX = zzdnVar;
        Objects.requireNonNull(zzfjwVar);
        this.f39246EcrQTnpuWeUz = zzfjwVar;
    }

    @Override // com.google.android.gms.ads.rewarded.OnAdMetadataChangedListener
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public final void mo27764qkFVOXoBRSAaY() {
        if (this.f39246EcrQTnpuWeUz.m35586XoBRSAaYbLdHgw() != null) {
            try {
                this.f39247hKqkFVOX.mo26703ixm();
            } catch (RemoteException e) {
                int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                com.google.android.gms.ads.internal.util.client.zzo.m27054lCixm("#007 Could not call remote method.", e);
            }
        }
    }
}
