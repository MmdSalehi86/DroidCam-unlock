package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.LoadAdError;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzedi extends AdListener {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ zzedo f37092hKqkFVOX;

    public zzedi(zzedo zzedoVar) {
        Objects.requireNonNull(zzedoVar);
        this.f37092hKqkFVOX = zzedoVar;
    }

    @Override // com.google.android.gms.ads.AdListener
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public final void mo26342qkFVOXoBRSAaY(LoadAdError loadAdError) {
        this.f37092hKqkFVOX.m34630x30d4d93a(zzedo.m34628xd324ba0f(loadAdError));
    }
}
