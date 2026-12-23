package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
final class zzfsz extends com.google.android.gms.ads.internal.client.zzbj {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public String f39903VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public zzfsp f39904EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public com.google.android.gms.ads.internal.client.zzbu f39905hKqkFVOX;

    public zzfsz(com.google.android.gms.ads.internal.client.zzbu zzbuVar, zzfsp zzfspVar, String str) {
        this.f39905hKqkFVOX = zzbuVar;
        this.f39904EcrQTnpuWeUz = zzfspVar;
        this.f39903VOXoBRSAa = str;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbk
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final void mo26584EcrQTnpuWeUzy() {
        zzfsp zzfspVar = this.f39904EcrQTnpuWeUz;
        com.google.android.gms.ads.internal.client.zzbu zzbuVar = this.f39905hKqkFVOX;
        if (zzbuVar == null || zzfspVar == null) {
            return;
        }
        zzfspVar.m36159zyhKqkFVOX(zzbuVar);
        this.f39905hKqkFVOX = null;
        this.f39904EcrQTnpuWeUz = null;
        this.f39903VOXoBRSAa = null;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbk
    /* JADX INFO: renamed from: ḙØ㴮X㣙Þኦö㔢Ò㭲äᅕoᑬBᘼíድü㮽ÎዑÔⴟý㯴RᴛS㘬AㄽÑ㬆aⴧêᯎã㪃æ㑂YᄵÐㄟbፘÓ㪜L㜚dⰗH */
    public final void mo26585XoBRSAaYbLdH(com.google.android.gms.ads.internal.client.zze zzeVar) {
        zzfsp zzfspVar = this.f39904EcrQTnpuWeUz;
        if (this.f39905hKqkFVOX == null || zzfspVar == null) {
            return;
        }
        String string = zzeVar.m26724AaYbLdH().toString();
        String str = this.f39903VOXoBRSAa;
        StringBuilder sb = new StringBuilder(string.length() + 57 + String.valueOf(str).length());
        sb.append("Failed to load interstitial ad with error: ");
        sb.append(string);
        sb.append(" for ad unit: ");
        sb.append(str);
        com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC(sb.toString());
        ((zzfto) zzfspVar).f39941EcrQTnpuWeUzy.m36260lCixm(zzeVar);
        this.f39905hKqkFVOX = null;
        this.f39904EcrQTnpuWeUz = null;
        this.f39903VOXoBRSAa = null;
    }
}
