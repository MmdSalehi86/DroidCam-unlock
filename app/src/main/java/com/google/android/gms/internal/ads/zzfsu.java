package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
final class zzfsu extends zzbgl {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public String f39886EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public zzfsp f39887hKqkFVOX;

    public zzfsu(zzfsp zzfspVar, String str) {
        this.f39887hKqkFVOX = zzfspVar;
        this.f39886EcrQTnpuWeUz = str;
    }

    @Override // com.google.android.gms.internal.ads.zzbgm
    /* JADX INFO: renamed from: ᥑÍ㿎k㴓FᑓVὡçⵒOᖠÕᮔØᤋX㦾Þⴅö㢯Ò㳬äₗoᎳB㓼í㷤üᙑÎ㿄Ô㸘ýᏪRᏒSᗝAỵÑ㒟aᘤêⴔãᛘæႁY */
    public final void mo31017kFVOXoBRSAaY(com.google.android.gms.ads.internal.client.zze zzeVar) {
        zzfsp zzfspVar = this.f39887hKqkFVOX;
        if (zzfspVar == null) {
            return;
        }
        String string = zzeVar.m26724AaYbLdH().toString();
        String str = this.f39886EcrQTnpuWeUz;
        StringBuilder sb = new StringBuilder(string.length() + 60 + String.valueOf(str).length());
        sb.append("Failed to load app open ad with error parcel: ");
        sb.append(string);
        sb.append(" for ad unit: ");
        sb.append(str);
        com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC(sb.toString());
        ((zzfto) zzfspVar).f39941EcrQTnpuWeUzy.m36260lCixm(zzeVar);
        this.f39887hKqkFVOX = null;
        this.f39886EcrQTnpuWeUz = null;
    }

    @Override // com.google.android.gms.internal.ads.zzbgm
    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V */
    public final void mo31018x6428a58a(int i) {
        this.f39887hKqkFVOX = null;
        this.f39886EcrQTnpuWeUz = null;
    }

    @Override // com.google.android.gms.internal.ads.zzbgm
    /* JADX INFO: renamed from: 㞞Tᕶn㪟Ì㾛pᲇu㱱W㟏õᨑeᅋUዯÈ㦂ÉẏÚ */
    public final void mo31019TnpuWeU(zzbgj zzbgjVar) {
        zzfsp zzfspVar = this.f39887hKqkFVOX;
        if (zzfspVar == null) {
            return;
        }
        zzfspVar.m36159zyhKqkFVOX(zzbgjVar);
        this.f39887hKqkFVOX = null;
        this.f39886EcrQTnpuWeUz = null;
    }
}
