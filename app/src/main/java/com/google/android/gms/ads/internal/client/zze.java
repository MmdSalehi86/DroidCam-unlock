package com.google.android.gms.ads.internal.client;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.ResponseInfo;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;

/* JADX INFO: loaded from: classes2.dex */
public final class zze extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zze> CREATOR = new zzf();

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final String f24035VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public zze f24036RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final String f24037EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public IBinder f24038LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final int f24039hKqkFVOX;

    public zze(int i, String str, String str2, zze zzeVar, IBinder iBinder) {
        this.f24039hKqkFVOX = i;
        this.f24037EcrQTnpuWeUz = str;
        this.f24035VOXoBRSAa = str2;
        this.f24036RSAaY = zzeVar;
        this.f24038LdHgwGPDjtfZsNJM = iBinder;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = this.f24039hKqkFVOX;
        int iM28571zyhKqkFVOX = SafeParcelWriter.m28571zyhKqkFVOX(parcel);
        SafeParcelWriter.m28555DjtfZs(parcel, 1, i2);
        SafeParcelWriter.m28562lCixm(parcel, 2, this.f24037EcrQTnpuWeUz, false);
        SafeParcelWriter.m28562lCixm(parcel, 3, this.f24035VOXoBRSAa, false);
        SafeParcelWriter.m28564DjtfZsNJMl(parcel, 4, this.f24036RSAaY, i, false);
        SafeParcelWriter.m28572YbLdHgwGPDjtfZsN(parcel, 5, this.f24038LdHgwGPDjtfZsNJM, false);
        SafeParcelWriter.m28554EcrQTnpuWeUzy(parcel, iM28571zyhKqkFVOX);
    }

    /* JADX INFO: renamed from: ᑭÅᄑÃᗢÄᘽïₖÝⲇh㔗ô㧯K㯋Ï㩣Âᥞq㜠Í㣒kᇑF㖌V㼐çᔑOᣑÕᆚØᰉXỖÞ㓠ö㫤ÒỹäẋoᠬBጚíᐁüᗤÎ㠯Ôᝏý㐐RዷS, reason: contains not printable characters */
    public final AdError m26723x30d4d93a() {
        AdError adError;
        zze zzeVar = this.f24036RSAaY;
        if (zzeVar == null) {
            adError = null;
        } else {
            String str = zzeVar.f24035VOXoBRSAa;
            adError = new AdError(zzeVar.f24039hKqkFVOX, zzeVar.f24037EcrQTnpuWeUz, str);
        }
        return new AdError(this.f24039hKqkFVOX, this.f24037EcrQTnpuWeUz, this.f24035VOXoBRSAa, adError);
    }

    /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H, reason: contains not printable characters */
    public final LoadAdError m26724AaYbLdH() {
        AdError adError;
        zze zzeVar = this.f24036RSAaY;
        zzdx zzdvVar = null;
        if (zzeVar == null) {
            adError = null;
        } else {
            adError = new AdError(zzeVar.f24039hKqkFVOX, zzeVar.f24037EcrQTnpuWeUz, zzeVar.f24035VOXoBRSAa);
        }
        int i = this.f24039hKqkFVOX;
        String str = this.f24037EcrQTnpuWeUz;
        String str2 = this.f24035VOXoBRSAa;
        IBinder iBinder = this.f24038LdHgwGPDjtfZsNJM;
        if (iBinder != null) {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IResponseInfo");
            zzdvVar = iInterfaceQueryLocalInterface instanceof zzdx ? (zzdx) iInterfaceQueryLocalInterface : new zzdv(iBinder);
        }
        return new LoadAdError(i, str, str2, adError, ResponseInfo.m26434oBRSAaY(zzdvVar));
    }
}
