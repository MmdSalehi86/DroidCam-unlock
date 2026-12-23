package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
final class zzfuf extends zzcco {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public String f40001VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public zzfsp f40002EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public zzcci f40003hKqkFVOX;

    public zzfuf(zzcci zzcciVar, zzfsp zzfspVar, String str) {
        this.f40003hKqkFVOX = zzcciVar;
        this.f40002EcrQTnpuWeUz = zzfspVar;
        this.f40001VOXoBRSAa = str;
    }

    @Override // com.google.android.gms.internal.ads.zzccp
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final void mo32142ixm() {
        zzfsp zzfspVar = this.f40002EcrQTnpuWeUz;
        zzcci zzcciVar = this.f40003hKqkFVOX;
        if (zzcciVar == null || zzfspVar == null) {
            return;
        }
        zzfspVar.m36159zyhKqkFVOX(zzcciVar);
        this.f40003hKqkFVOX = null;
        this.f40002EcrQTnpuWeUz = null;
        this.f40001VOXoBRSAa = null;
    }

    @Override // com.google.android.gms.internal.ads.zzccp
    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz */
    public final void mo32143EcrQTnpuWeUz(int i) {
        this.f40003hKqkFVOX = null;
        this.f40002EcrQTnpuWeUz = null;
        this.f40001VOXoBRSAa = null;
    }

    @Override // com.google.android.gms.internal.ads.zzccp
    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è */
    public final void mo32144AaYbLdHgwGPDjtfZ(com.google.android.gms.ads.internal.client.zze zzeVar) {
        zzfsp zzfspVar = this.f40002EcrQTnpuWeUz;
        if (this.f40003hKqkFVOX == null || zzfspVar == null) {
            return;
        }
        String string = zzeVar.m26724AaYbLdH().toString();
        String str = this.f40001VOXoBRSAa;
        StringBuilder sb = new StringBuilder(String.valueOf(string).length() + 51 + String.valueOf(str).length());
        sb.append("Failed to load rewarded ad with error: ");
        sb.append(string);
        sb.append(", adUnitId: ");
        sb.append(str);
        com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC(sb.toString());
        ((zzfto) zzfspVar).f39941EcrQTnpuWeUzy.m36260lCixm(zzeVar);
        this.f40003hKqkFVOX = null;
        this.f40002EcrQTnpuWeUz = null;
        this.f40001VOXoBRSAa = null;
    }
}
