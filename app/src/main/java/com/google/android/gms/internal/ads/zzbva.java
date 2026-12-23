package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbva extends zzbee implements zzbvc {
    public zzbva(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.mediation.client.IAdapterCreator");
    }

    @Override // com.google.android.gms.internal.ads.zzbvc
    /* JADX INFO: renamed from: ፓÊ㔑Ü㞈ÆችªタºᡥE㨲cリr㻠îᓤQႥø㬜TᘸnኳÌ㻯pᇷu㽜Wᡵõ */
    public final boolean mo31769EcrQTnpuW(String str) {
        Parcel parcelM30905Cixm = m30905Cixm();
        parcelM30905Cixm.writeString(str);
        Parcel parcelM30903AaYbLdH = m30903AaYbLdH(4, parcelM30905Cixm);
        boolean zM30910zyhKqkFVOX = zzbeg.m30910zyhKqkFVOX(parcelM30903AaYbLdH);
        parcelM30903AaYbLdH.recycle();
        return zM30910zyhKqkFVOX;
    }

    @Override // com.google.android.gms.internal.ads.zzbvc
    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q */
    public final boolean mo31770zyhKq(String str) {
        Parcel parcelM30905Cixm = m30905Cixm();
        parcelM30905Cixm.writeString(str);
        Parcel parcelM30903AaYbLdH = m30903AaYbLdH(2, parcelM30905Cixm);
        boolean zM30910zyhKqkFVOX = zzbeg.m30910zyhKqkFVOX(parcelM30903AaYbLdH);
        parcelM30903AaYbLdH.recycle();
        return zM30910zyhKqkFVOX;
    }

    @Override // com.google.android.gms.internal.ads.zzbvc
    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ */
    public final zzbxb mo31771sNJMlCixm(String str) {
        Parcel parcelM30905Cixm = m30905Cixm();
        parcelM30905Cixm.writeString(str);
        Parcel parcelM30903AaYbLdH = m30903AaYbLdH(3, parcelM30905Cixm);
        zzbxb zzbxbVarM31952hKqkFVOXoBRS = zzbxa.m31952hKqkFVOXoBRS(parcelM30903AaYbLdH.readStrongBinder());
        parcelM30903AaYbLdH.recycle();
        return zzbxbVarM31952hKqkFVOXoBRS;
    }

    @Override // com.google.android.gms.internal.ads.zzbvc
    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖 */
    public final zzbvf mo31772xm(String str) {
        zzbvf zzbvdVar;
        Parcel parcelM30905Cixm = m30905Cixm();
        parcelM30905Cixm.writeString(str);
        Parcel parcelM30903AaYbLdH = m30903AaYbLdH(1, parcelM30905Cixm);
        IBinder strongBinder = parcelM30903AaYbLdH.readStrongBinder();
        if (strongBinder == null) {
            zzbvdVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapter");
            zzbvdVar = iInterfaceQueryLocalInterface instanceof zzbvf ? (zzbvf) iInterfaceQueryLocalInterface : new zzbvd(strongBinder);
        }
        parcelM30903AaYbLdH.recycle();
        return zzbvdVar;
    }
}
