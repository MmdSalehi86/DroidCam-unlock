package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes2.dex */
public final class zzv extends com.google.android.gms.internal.common.zza implements zzx {
    public zzv(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.ICertData");
    }

    @Override // com.google.android.gms.common.internal.zzx
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final int mo28657ixm() {
        Parcel parcelM41437Cixm = m41437Cixm(2, m41436DjtfZsNJ());
        int i = parcelM41437Cixm.readInt();
        parcelM41437Cixm.recycle();
        return i;
    }

    @Override // com.google.android.gms.common.internal.zzx
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final IObjectWrapper mo28658qkFVOXoBRSAaY() {
        Parcel parcelM41437Cixm = m41437Cixm(1, m41436DjtfZsNJ());
        IObjectWrapper iObjectWrapperM28857AaYbLdH = IObjectWrapper.Stub.m28857AaYbLdH(parcelM41437Cixm.readStrongBinder());
        parcelM41437Cixm.recycle();
        return iObjectWrapperM28857AaYbLdH;
    }
}
