package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
abstract class zzhbh extends zzhay {

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public List f42065OXoBRS;

    public zzhbh(zzgwi zzgwiVar, boolean z) {
        super(zzgwiVar, z, true);
        List listM37614EcrQTnpuWeUzy = zzgwiVar.isEmpty() ? Collections.EMPTY_LIST : zzgxm.m37614EcrQTnpuWeUzy(zzgwiVar.size());
        for (int i = 0; i < zzgwiVar.size(); i++) {
            listM37614EcrQTnpuWeUzy.add(null);
        }
        this.f42065OXoBRS = listM37614EcrQTnpuWeUzy;
    }

    @Override // com.google.android.gms.internal.ads.zzhay
    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ */
    public final void mo37767lCixm(int i) {
        super.mo37767lCixm(i);
        this.f42065OXoBRS = null;
    }

    @Override // com.google.android.gms.internal.ads.zzhay
    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ */
    public final void mo37768xb13f1487() {
        List list = this.f42065OXoBRS;
        if (list != null) {
            mo36787fZsNJMl(mo37782zyhKq(list));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhay
    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS */
    public final void mo37769OXoBRS(int i, Object obj) {
        List list = this.f42065OXoBRS;
        if (list != null) {
            list.set(i, new zzhbg(obj));
        }
    }

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q */
    public abstract Object mo37782zyhKq(List list);
}
