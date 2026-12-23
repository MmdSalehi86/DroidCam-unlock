package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcsz implements zzddm {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final zzflw f34733hKqkFVOX;

    public zzcsz(zzflw zzflwVar) {
        this.f34733hKqkFVOX = zzflwVar;
    }

    @Override // com.google.android.gms.internal.ads.zzddm
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final void mo33181lCixm(Context context) {
        try {
            zzflw zzflwVar = this.f34733hKqkFVOX;
            zzflwVar.m35771RSAaYbLdHgwGP();
            if (context != null) {
                zzflwVar.m35768lCixm(context);
            }
        } catch (zzflf e) {
            int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27059qkFVOXoBRSAaY("Cannot invoke onResume for the mediation adapter.", e);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzddm
    /* JADX INFO: renamed from: ℸù㜷ò㢗ÿ㫱CἩµ㒏ñᲫåဨiẫx㪺mᡪË㡶ëዒ㭩㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾ, reason: contains not printable characters */
    public final void mo33182Cixm(Context context) {
        try {
            this.f34733hKqkFVOX.m35780zyhKq();
        } catch (zzflf e) {
            int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27059qkFVOXoBRSAaY("Cannot invoke onPause for the mediation adapter.", e);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzddm
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void mo33183qkFVOXoBRSAaY(Context context) {
        try {
            this.f34733hKqkFVOX.m35778YbLdHgwGPDjtfZsN();
        } catch (zzflf e) {
            int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27059qkFVOXoBRSAaY("Cannot invoke onDestroy for the mediation adapter.", e);
        }
    }
}
