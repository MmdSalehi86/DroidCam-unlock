package com.google.android.gms.ads.internal.client;

import com.google.android.gms.ads.AdLoadCallback;

/* JADX INFO: loaded from: classes2.dex */
public final class zzh extends zzbj {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final Object f24143EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final AdLoadCallback f24144hKqkFVOX;

    public zzh(AdLoadCallback adLoadCallback, Object obj) {
        this.f24144hKqkFVOX = adLoadCallback;
        this.f24143EcrQTnpuWeUz = obj;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbk
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final void mo26584EcrQTnpuWeUzy() {
        Object obj;
        AdLoadCallback adLoadCallback = this.f24144hKqkFVOX;
        if (adLoadCallback == null || (obj = this.f24143EcrQTnpuWeUz) == null) {
            return;
        }
        adLoadCallback.mo25814EcrQTnpuWeUzy(obj);
    }

    @Override // com.google.android.gms.ads.internal.client.zzbk
    /* JADX INFO: renamed from: ḙØ㴮X㣙Þኦö㔢Ò㭲äᅕoᑬBᘼíድü㮽ÎዑÔⴟý㯴RᴛS㘬AㄽÑ㬆aⴧêᯎã㪃æ㑂YᄵÐㄟbፘÓ㪜L㜚dⰗH */
    public final void mo26585XoBRSAaYbLdH(zze zzeVar) {
        AdLoadCallback adLoadCallback = this.f24144hKqkFVOX;
        if (adLoadCallback != null) {
            adLoadCallback.mo25816zyhKqkFVOX(zzeVar.m26724AaYbLdH());
        }
    }
}
