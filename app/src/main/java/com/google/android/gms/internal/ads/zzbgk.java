package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbgk extends zzbee implements zzbgm {
    public zzbgk(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.appopen.client.IAppOpenAdLoadCallback");
    }

    @Override // com.google.android.gms.internal.ads.zzbgm
    /* JADX INFO: renamed from: ᥑÍ㿎k㴓FᑓVὡçⵒOᖠÕᮔØᤋX㦾Þⴅö㢯Ò㳬äₗoᎳB㓼í㷤üᙑÎ㿄Ô㸘ýᏪRᏒSᗝAỵÑ㒟aᘤêⴔãᛘæႁY */
    public final void mo31017kFVOXoBRSAaY(com.google.android.gms.ads.internal.client.zze zzeVar) {
        Parcel parcelM30905Cixm = m30905Cixm();
        zzbeg.m30908ixm(parcelM30905Cixm, zzeVar);
        m30904DjtfZsNJ(3, parcelM30905Cixm);
    }

    @Override // com.google.android.gms.internal.ads.zzbgm
    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V */
    public final void mo31018x6428a58a(int i) {
        Parcel parcelM30905Cixm = m30905Cixm();
        parcelM30905Cixm.writeInt(i);
        m30904DjtfZsNJ(2, parcelM30905Cixm);
    }

    @Override // com.google.android.gms.internal.ads.zzbgm
    /* JADX INFO: renamed from: 㞞Tᕶn㪟Ì㾛pᲇu㱱W㟏õᨑeᅋUዯÈ㦂ÉẏÚ */
    public final void mo31019TnpuWeU(zzbgj zzbgjVar) {
        Parcel parcelM30905Cixm = m30905Cixm();
        zzbeg.m30913oBRSAaY(parcelM30905Cixm, zzbgjVar);
        m30904DjtfZsNJ(1, parcelM30905Cixm);
    }
}
