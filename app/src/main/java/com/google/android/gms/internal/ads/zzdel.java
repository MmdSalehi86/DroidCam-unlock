package com.google.android.gms.internal.ads;

import android.os.Bundle;
import com.google.android.gms.ads.rewarded.OnAdMetadataChangedListener;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdel extends zzdip implements zzbog {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final Bundle f35489EcrQTnpuWeUz;

    public zzdel(Set set) {
        super(set);
        this.f35489EcrQTnpuWeUz = new Bundle();
    }

    /* JADX INFO: renamed from: ብG㾾P㓸D㔊jᢟÇ㢏t㲤âᵶÛ㴉f㾗ÁᅠàᕄZᣤè㥶Ùᣒs㷓NᛗJᕖÀ㰦ð, reason: contains not printable characters */
    public final synchronized Bundle m33637GPDjtfZsNJ() {
        return new Bundle(this.f35489EcrQTnpuWeUz);
    }

    @Override // com.google.android.gms.internal.ads.zzbog
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public final synchronized void mo31637qkFVOXoB(String str, Bundle bundle) {
        this.f35489EcrQTnpuWeUz.putAll(bundle);
        m33686fZsNJMlCixm(new zzdio() { // from class: com.google.android.gms.internal.ads.zzdek
            @Override // com.google.android.gms.internal.ads.zzdio
            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
            public final /* synthetic */ void mo33600RSAaYb(Object obj) {
                ((OnAdMetadataChangedListener) obj).mo27764qkFVOXoBRSAaY();
            }
        });
    }
}
