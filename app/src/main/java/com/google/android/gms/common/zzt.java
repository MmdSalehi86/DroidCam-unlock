package com.google.android.gms.common;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;

/* JADX INFO: loaded from: classes2.dex */
public final class zzt extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzt> CREATOR = new zzu();

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final boolean f26112VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final boolean f26113RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final zzj f26114EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final String f26115hKqkFVOX;

    public zzt(String str, zzj zzjVar, boolean z, boolean z2) {
        this.f26115hKqkFVOX = str;
        this.f26114EcrQTnpuWeUz = zzjVar;
        this.f26112VOXoBRSAa = z;
        this.f26113RSAaY = z2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        String str = this.f26115hKqkFVOX;
        int iM28571zyhKqkFVOX = SafeParcelWriter.m28571zyhKqkFVOX(parcel);
        SafeParcelWriter.m28562lCixm(parcel, 1, str, false);
        zzj zzjVar = this.f26114EcrQTnpuWeUz;
        if (zzjVar == null) {
            Log.w("GoogleCertificatesQuery", "certificate binder is null");
            zzjVar = null;
        }
        SafeParcelWriter.m28572YbLdHgwGPDjtfZsN(parcel, 2, zzjVar, false);
        SafeParcelWriter.m28568ixm(parcel, 3, this.f26112VOXoBRSAa);
        SafeParcelWriter.m28568ixm(parcel, 4, this.f26113RSAaY);
        SafeParcelWriter.m28554EcrQTnpuWeUzy(parcel, iM28571zyhKqkFVOX);
    }

    public zzt(String str, IBinder iBinder, boolean z, boolean z2) {
        this.f26115hKqkFVOX = str;
        zzk zzkVar = null;
        if (iBinder != null) {
            try {
                IObjectWrapper iObjectWrapperMo28658qkFVOXoBRSAaY = com.google.android.gms.common.internal.zzw.m28659AaYbLdH(iBinder).mo28658qkFVOXoBRSAaY();
                byte[] bArr = iObjectWrapperMo28658qkFVOXoBRSAaY == null ? null : (byte[]) ObjectWrapper.m28859DjtfZsNJ(iObjectWrapperMo28658qkFVOXoBRSAaY);
                if (bArr != null) {
                    zzkVar = new zzk(bArr);
                } else {
                    Log.e("GoogleCertificatesQuery", "Could not unwrap certificate");
                }
            } catch (RemoteException e) {
                Log.e("GoogleCertificatesQuery", "Could not unwrap certificate", e);
            }
        }
        this.f26114EcrQTnpuWeUz = zzkVar;
        this.f26112VOXoBRSAa = z;
        this.f26113RSAaY = z2;
    }
}
