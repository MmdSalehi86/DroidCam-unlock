package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbgh extends zzbee implements zzbgj {
    public zzbgh(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.appopen.client.IAppOpenAd");
    }

    @Override // com.google.android.gms.internal.ads.zzbgj
    /* JADX INFO: renamed from: ኗÃᏀÄ㛮ï㚪Ýᮅh㸳ô㗂K㱳ÏᢘÂናq㬅Í㡍kᣄFᡰV㦬çᘶO㮷ÕẞØᛷX㯼ÞᵿöㆄÒⶰä㳚oፒB㭙íᅮü㪢Î, reason: contains not printable characters */
    public final void mo31025hKqkFVOXoB(boolean z) {
        Parcel parcelM30905Cixm = m30905Cixm();
        ClassLoader classLoader = zzbeg.f29162zyhKqkFVOX;
        parcelM30905Cixm.writeInt(z ? 1 : 0);
        m30904DjtfZsNJ(6, parcelM30905Cixm);
    }

    @Override // com.google.android.gms.internal.ads.zzbgj
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final com.google.android.gms.ads.internal.client.zzdx mo31026oBRSAaY() {
        Parcel parcelM30903AaYbLdH = m30903AaYbLdH(5, m30905Cixm());
        com.google.android.gms.ads.internal.client.zzdx zzdxVarM26716hKqkFVOXoBRS = com.google.android.gms.ads.internal.client.zzdw.m26716hKqkFVOXoBRS(parcelM30903AaYbLdH.readStrongBinder());
        parcelM30903AaYbLdH.recycle();
        return zzdxVarM26716hKqkFVOXoBRS;
    }

    @Override // com.google.android.gms.internal.ads.zzbgj
    /* JADX INFO: renamed from: 㻵AᛮÑᲵa㬼êᕵã㣬æጇYስÐᇉb㢈ÓだL㤪d㿠HỜìṝgᛣw㣟á㱹GṺPⲈDᅧj㔠Çⴏt㯤â㻈Û㸞fⳛÁ㑯à㢕ZḆè㸍Ùㅦs㵠N, reason: contains not printable characters */
    public final void mo31027xbcfa214d(IObjectWrapper iObjectWrapper, zzbgq zzbgqVar) {
        Parcel parcelM30905Cixm = m30905Cixm();
        zzbeg.m30913oBRSAaY(parcelM30905Cixm, iObjectWrapper);
        zzbeg.m30913oBRSAaY(parcelM30905Cixm, zzbgqVar);
        m30904DjtfZsNJ(4, parcelM30905Cixm);
    }
}
