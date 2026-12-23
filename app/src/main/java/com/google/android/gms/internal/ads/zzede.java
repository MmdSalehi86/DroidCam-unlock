package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.BaseAdView;
import com.google.android.gms.ads.LoadAdError;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzede extends AdListener {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final /* synthetic */ zzedo f37083VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ BaseAdView f37084EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ String f37085hKqkFVOX;

    public zzede(zzedo zzedoVar, String str, BaseAdView baseAdView) {
        this.f37085hKqkFVOX = str;
        this.f37084EcrQTnpuWeUz = baseAdView;
        Objects.requireNonNull(zzedoVar);
        this.f37083VOXoBRSAa = zzedoVar;
    }

    @Override // com.google.android.gms.ads.AdListener
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public final void mo26341YbLdHgwGPDjtfZsN() {
        this.f37083VOXoBRSAa.m34635XoBRSAaYbLdHgw(this.f37085hKqkFVOX, this.f37084EcrQTnpuWeUz);
    }

    @Override // com.google.android.gms.ads.AdListener
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public final void mo26342qkFVOXoBRSAaY(LoadAdError loadAdError) {
        this.f37083VOXoBRSAa.m34630x30d4d93a(zzedo.m34628xd324ba0f(loadAdError));
    }
}
