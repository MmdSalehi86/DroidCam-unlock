package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.util.Log;

/* JADX INFO: loaded from: classes2.dex */
public final class zzd extends zzz {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final int f25852EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public BaseGmsClient f25853hKqkFVOX;

    public zzd(BaseGmsClient baseGmsClient, int i) {
        this.f25853hKqkFVOX = baseGmsClient;
        this.f25852EcrQTnpuWeUz = i;
    }

    @Override // com.google.android.gms.common.internal.IGmsCallbacks
    /* JADX INFO: renamed from: ᆓGᚇPឞD㝈jኄÇᶝtᘷâ㿝ÛᨇfⵦÁᡆàဌZㅨè㺴Ù㑼sᙌNᇤJ㿰À㕗ðὌMᖨéᨓúニlᾕþ㓷ùᙬòᙽÿ */
    public final void mo28467GPDjtfZsNJMl(int i, IBinder iBinder, Bundle bundle) {
        Preconditions.m28489zyhKq(this.f25853hKqkFVOX, "onPostInitComplete can be called only once per call to getRemoteService");
        this.f25853hKqkFVOX.m28404YbLdHgwGPDjtfZsN(i, iBinder, bundle, this.f25852EcrQTnpuWeUz);
        this.f25853hKqkFVOX = null;
    }

    @Override // com.google.android.gms.common.internal.IGmsCallbacks
    /* JADX INFO: renamed from: ẾÓ㵢L㥪d㖬HᦜìệgㅁwዮáᎲGẩP㳦D㞔j㠲ÇẦt㶫âᮊÛṲfᯛÁㆃà㧟ZᑭèᄑÙᗢsᘽNₖJⲇÀ㔗ð */
    public final void mo28468LdHgwGPDjtfZsNJ(int i, IBinder iBinder, zzj zzjVar) {
        BaseGmsClient baseGmsClient = this.f25853hKqkFVOX;
        Preconditions.m28489zyhKq(baseGmsClient, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
        Preconditions.m28484qkFVOXoB(zzjVar);
        baseGmsClient.m28376vIEcrQTnpuWeU(zzjVar);
        mo28467GPDjtfZsNJMl(i, iBinder, zzjVar.f25863hKqkFVOX);
    }

    @Override // com.google.android.gms.common.internal.IGmsCallbacks
    /* JADX INFO: renamed from: ỔYᣭÐ㘍b㝾ÓḞLẸdអHጿì㥂gᅲw㴵á㳫G㝕PᱷD㩏jሖÇᕓtሹâᢇÛ㣈fឍÁᔝà㜄Zᎄè㻦ÙⶻsỶN㵈J㬋À㫪ð㛓M */
    public final void mo28469YbLdHgwGPDjtfZsNJM(int i, Bundle bundle) {
        Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
    }
}
