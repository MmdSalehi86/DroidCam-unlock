package com.google.android.gms.internal.ads_identifier;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes2.dex */
public final class zzd extends zza implements zzf {
    public zzd(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
    }

    @Override // com.google.android.gms.internal.ads_identifier.zzf
    public final String zzc() {
        Parcel parcelM41393AaYbLdH = m41393AaYbLdH(1, m41394Cixm());
        String string = parcelM41393AaYbLdH.readString();
        parcelM41393AaYbLdH.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.ads_identifier.zzf
    /* JADX INFO: renamed from: 㤲H㖉ì㜮gᳳwᥰáネGኔPፄDჂj㵸Çᖽt㟷âᔟÛⲠfᑲÁᅙà㹠Zみè㾎Ùᄃs㡪N㕄J㚖ÀけðⅤMᙵé㗯ú㫻l㡰þてùᖱòⳮÿ, reason: contains not printable characters */
    public final boolean mo41397HgwGPDjtfZsNJMl(boolean z) {
        Parcel parcelM41394Cixm = m41394Cixm();
        zzc.m41396zyhKqkFVOX(parcelM41394Cixm, true);
        Parcel parcelM41393AaYbLdH = m41393AaYbLdH(2, parcelM41394Cixm);
        boolean zM41395EcrQTnpuWeUzy = zzc.m41395EcrQTnpuWeUzy(parcelM41393AaYbLdH);
        parcelM41393AaYbLdH.recycle();
        return zM41395EcrQTnpuWeUzy;
    }

    @Override // com.google.android.gms.internal.ads_identifier.zzf
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final boolean mo41398qkFVOXoBRSAaY() {
        Parcel parcelM41393AaYbLdH = m41393AaYbLdH(6, m41394Cixm());
        boolean zM41395EcrQTnpuWeUzy = zzc.m41395EcrQTnpuWeUzy(parcelM41393AaYbLdH);
        parcelM41393AaYbLdH.recycle();
        return zM41395EcrQTnpuWeUzy;
    }
}
