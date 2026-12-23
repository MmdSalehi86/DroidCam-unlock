package com.google.ads.mediation;

import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.admanager.AppEventListener;
import com.google.android.gms.ads.mediation.MediationBannerListener;

/* JADX INFO: loaded from: classes.dex */
final class zzb extends AdListener implements AppEventListener, com.google.android.gms.ads.internal.client.zza {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final MediationBannerListener f23834EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final AbstractAdViewAdapter f23835hKqkFVOX;

    public zzb(AbstractAdViewAdapter abstractAdViewAdapter, MediationBannerListener mediationBannerListener) {
        this.f23835hKqkFVOX = abstractAdViewAdapter;
        this.f23834EcrQTnpuWeUz = mediationBannerListener;
    }

    @Override // com.google.android.gms.ads.admanager.AppEventListener
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void mo26338EcrQTnpuWeUzy(String str, String str2) {
        this.f23834EcrQTnpuWeUz.mo27448YbLdHgwGPDjtfZsN(this.f23835hKqkFVOX, str, str2);
    }

    @Override // com.google.android.gms.ads.AdListener, com.google.android.gms.ads.internal.client.zza
    /* JADX INFO: renamed from: ṢÉឥÚᖈz㷄ûዔyᥝÅ㐅Ã㾹Äⴻï㰈Ýრhᐅô㬘KᥧÏẕÂ㶣qኒÍ, reason: contains not printable characters */
    public final void mo26339zyhKq() {
        this.f23834EcrQTnpuWeUz.mo27450qkFVOXoBRSAaY(this.f23835hKqkFVOX);
    }

    @Override // com.google.android.gms.ads.AdListener
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final void mo26340qkFVOXoB() {
        this.f23834EcrQTnpuWeUz.mo27451OXoBRSAaYbL(this.f23835hKqkFVOX);
    }

    @Override // com.google.android.gms.ads.AdListener
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final void mo26341YbLdHgwGPDjtfZsN() {
        this.f23834EcrQTnpuWeUz.mo27445lCixm(this.f23835hKqkFVOX);
    }

    @Override // com.google.android.gms.ads.AdListener
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void mo26342qkFVOXoBRSAaY(LoadAdError loadAdError) {
        this.f23834EcrQTnpuWeUz.mo27449jtfZsNJMlC(this.f23835hKqkFVOX, loadAdError);
    }

    @Override // com.google.android.gms.ads.AdListener
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void mo26343oBRSAaY() {
        this.f23834EcrQTnpuWeUz.mo27447zyhKqkFVOX(this.f23835hKqkFVOX);
    }
}
