package com.google.android.gms.internal.ads;

import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdda extends zzdip implements zzdcv {
    public zzdda(Set set) {
        super(set);
    }

    @Override // com.google.android.gms.internal.ads.zzdcv
    /* JADX INFO: renamed from: ḙØ㴮X㣙Þኦö㔢Ò㭲äᅕoᑬBᘼíድü㮽ÎዑÔⴟý㯴RᴛS㘬AㄽÑ㬆aⴧêᯎã㪃æ㑂YᄵÐㄟbፘÓ㪜L㜚dⰗH */
    public final void mo33602XoBRSAaYbLdH(final com.google.android.gms.ads.internal.client.zze zzeVar) {
        m33686fZsNJMlCixm(new zzdio() { // from class: com.google.android.gms.internal.ads.zzdcz
            @Override // com.google.android.gms.internal.ads.zzdio
            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
            public final /* synthetic */ void mo33600RSAaYb(Object obj) {
                ((zzddh) obj).mo33234zyhKq(zzeVar);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzdcv
    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾 */
    public final void mo33603ixm(final zzdnn zzdnnVar) {
        m33686fZsNJMlCixm(new zzdio() { // from class: com.google.android.gms.internal.ads.zzdcx
            @Override // com.google.android.gms.internal.ads.zzdio
            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
            public final /* synthetic */ void mo33600RSAaYb(Object obj) {
                zzddh zzddhVar = (zzddh) obj;
                String message = zzdnnVar.getMessage();
                if (message == null) {
                    message = "Internal show error.";
                }
                zzddhVar.mo33234zyhKq(zzfma.m35795RSAaYb(12, message, null));
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzdcv
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final void mo33604ixm() {
        m33686fZsNJMlCixm(new zzdio() { // from class: com.google.android.gms.internal.ads.zzdcy
            @Override // com.google.android.gms.internal.ads.zzdio
            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
            public final /* synthetic */ void mo33600RSAaYb(Object obj) {
                ((zzddh) obj).mo33234zyhKq(zzfma.m35795RSAaYb(11, null, null));
            }
        });
    }
}
