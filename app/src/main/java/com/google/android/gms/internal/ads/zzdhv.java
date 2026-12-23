package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.admanager.AppEventListener;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdhv extends zzdip implements zzboi {
    public zzdhv(Set set) {
        super(set);
    }

    @Override // com.google.android.gms.internal.ads.zzboi
    /* JADX INFO: renamed from: 㢺ëᑧ㻪ጛểᴰⳤ㘺㿖ᮛᇯㆯ㣚ᑁⅲᩆ */
    public final synchronized void mo31638(final String str, final String str2) {
        m33686fZsNJMlCixm(new zzdio() { // from class: com.google.android.gms.internal.ads.zzdhu
            @Override // com.google.android.gms.internal.ads.zzdio
            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
            public final /* synthetic */ void mo33600RSAaYb(Object obj) {
                ((AppEventListener) obj).mo26338EcrQTnpuWeUzy(str, str2);
            }
        });
    }
}
