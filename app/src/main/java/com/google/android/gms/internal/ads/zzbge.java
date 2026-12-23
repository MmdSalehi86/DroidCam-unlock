package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.appopen.AppOpenAd;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbge extends zzbgl {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final String f29300EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final AppOpenAd.AppOpenAdLoadCallback f29301hKqkFVOX;

    public zzbge(AppOpenAd.AppOpenAdLoadCallback appOpenAdLoadCallback, String str) {
        this.f29301hKqkFVOX = appOpenAdLoadCallback;
        this.f29300EcrQTnpuWeUz = str;
    }

    @Override // com.google.android.gms.internal.ads.zzbgm
    /* JADX INFO: renamed from: ᥑÍ㿎k㴓FᑓVὡçⵒOᖠÕᮔØᤋX㦾Þⴅö㢯Ò㳬äₗoᎳB㓼í㷤üᙑÎ㿄Ô㸘ýᏪRᏒSᗝAỵÑ㒟aᘤêⴔãᛘæႁY, reason: contains not printable characters */
    public final void mo31017kFVOXoBRSAaY(com.google.android.gms.ads.internal.client.zze zzeVar) {
        AppOpenAd.AppOpenAdLoadCallback appOpenAdLoadCallback = this.f29301hKqkFVOX;
        if (appOpenAdLoadCallback != null) {
            appOpenAdLoadCallback.mo25816zyhKqkFVOX(zzeVar.m26724AaYbLdH());
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbgm
    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public final void mo31018x6428a58a(int i) {
    }

    @Override // com.google.android.gms.internal.ads.zzbgm
    /* JADX INFO: renamed from: 㞞Tᕶn㪟Ì㾛pᲇu㱱W㟏õᨑeᅋUዯÈ㦂ÉẏÚ, reason: contains not printable characters */
    public final void mo31019TnpuWeU(zzbgj zzbgjVar) {
        AppOpenAd.AppOpenAdLoadCallback appOpenAdLoadCallback = this.f29301hKqkFVOX;
        if (appOpenAdLoadCallback != null) {
            appOpenAdLoadCallback.mo25814EcrQTnpuWeUzy(new zzbgf(zzbgjVar, this.f29300EcrQTnpuWeUz));
        }
    }
}
