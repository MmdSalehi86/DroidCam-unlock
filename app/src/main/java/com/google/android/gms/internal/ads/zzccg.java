package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes2.dex */
public final class zzccg extends zzbee implements zzcci {
    public zzccg(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.rewarded.client.IRewardedAd");
    }

    @Override // com.google.android.gms.internal.ads.zzcci
    /* JADX INFO: renamed from: တá㩭GᇹPᓶD㫵j㚝Ç㦭t㶵âỏÛ㛬fㆫÁ㸫àᰀZᨾè㶩ÙᒮsᕢN㧽JᗄÀ㺣ðᒑM㨧éᡧú㪡l㧿þ */
    public final void mo26851GPDjtfZsNJMl(boolean z) {
        Parcel parcelM30905Cixm = m30905Cixm();
        ClassLoader classLoader = zzbeg.f29162zyhKqkFVOX;
        parcelM30905Cixm.writeInt(z ? 1 : 0);
        m30904DjtfZsNJ(15, parcelM30905Cixm);
    }

    @Override // com.google.android.gms.internal.ads.zzcci
    /* JADX INFO: renamed from: ይãẤæḾYㆮÐ㦴bṗÓᩀLᔩdⵢHㄇìなg㺕wኆá㢱G㑫P㼳D㼕j㷺Ç㦞tဘâ㯙Û㟠fᦒÁ㽎àᩅZ */
    public final void mo26855YbLdHgwGPDjtfZ(com.google.android.gms.ads.internal.client.zzm zzmVar, zzccp zzccpVar) {
        Parcel parcelM30905Cixm = m30905Cixm();
        zzbeg.m30908ixm(parcelM30905Cixm, zzmVar);
        zzbeg.m30913oBRSAaY(parcelM30905Cixm, zzccpVar);
        m30904DjtfZsNJ(1, parcelM30905Cixm);
    }

    @Override // com.google.android.gms.internal.ads.zzcci
    /* JADX INFO: renamed from: ᒕlጋþ㵾ùቦòᗅÿㆼCᗫµⵯñᾰåゾiᖋxㄥm㸛Ë㕮ëᮝ㫲ᲈ㨂ᏽ㒌 */
    public final void mo26856lCixm(IObjectWrapper iObjectWrapper) {
        Parcel parcelM30905Cixm = m30905Cixm();
        zzbeg.m30913oBRSAaY(parcelM30905Cixm, iObjectWrapper);
        m30904DjtfZsNJ(5, parcelM30905Cixm);
    }

    @Override // com.google.android.gms.internal.ads.zzcci
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public final com.google.android.gms.ads.internal.client.zzdx mo26860qkFVOXoB() {
        Parcel parcelM30903AaYbLdH = m30903AaYbLdH(12, m30905Cixm());
        com.google.android.gms.ads.internal.client.zzdx zzdxVarM26716hKqkFVOXoBRS = com.google.android.gms.ads.internal.client.zzdw.m26716hKqkFVOXoBRS(parcelM30903AaYbLdH.readStrongBinder());
        parcelM30903AaYbLdH.recycle();
        return zzdxVarM26716hKqkFVOXoBRS;
    }

    @Override // com.google.android.gms.internal.ads.zzcci
    /* JADX INFO: renamed from: 㢛ß㩽vⲕI㯷ó㭅Ê㥙ÜḮÆᖀªᆬºㅒEᎷc㾂rⰉî */
    public final void mo26866vIEcr(zzccl zzcclVar) {
        Parcel parcelM30905Cixm = m30905Cixm();
        zzbeg.m30913oBRSAaY(parcelM30905Cixm, zzcclVar);
        m30904DjtfZsNJ(2, parcelM30905Cixm);
    }

    @Override // com.google.android.gms.internal.ads.zzcci
    /* JADX INFO: renamed from: 㳎Ðፁb㶸ÓḒLሏd㩮Hᣖì㥖gⱺw㵎á㫑GჰP㳲DᣓjቊÇ㓁t㫓â */
    public final void mo26868bLdHgwGPDjt(com.google.android.gms.ads.internal.client.zzm zzmVar, zzccp zzccpVar) {
        Parcel parcelM30905Cixm = m30905Cixm();
        zzbeg.m30908ixm(parcelM30905Cixm, zzmVar);
        zzbeg.m30913oBRSAaY(parcelM30905Cixm, zzccpVar);
        m30904DjtfZsNJ(14, parcelM30905Cixm);
    }
}
