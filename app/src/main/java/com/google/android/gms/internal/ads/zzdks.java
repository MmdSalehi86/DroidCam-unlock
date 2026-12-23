package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdks extends zzdip implements zzbeq {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final Context f35676VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final zzfkf f35677RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final Map f35678EcrQTnpuWeUz;

    public zzdks(Context context, Set set, zzfkf zzfkfVar) {
        super(set);
        this.f35678EcrQTnpuWeUz = new WeakHashMap(1);
        this.f35676VOXoBRSAa = context;
        this.f35677RSAaY = zzfkfVar;
    }

    /* JADX INFO: renamed from: ብG㾾P㓸D㔊jᢟÇ㢏t㲤âᵶÛ㴉f㾗ÁᅠàᕄZᣤè㥶Ùᣒs㷓NᛗJᕖÀ㰦ð, reason: contains not printable characters */
    public final synchronized void m33779GPDjtfZsNJ(View view) {
        try {
            Map map = this.f35678EcrQTnpuWeUz;
            zzbes zzbesVar = (zzbes) map.get(view);
            if (zzbesVar == null) {
                zzbes zzbesVar2 = new zzbes(this.f35676VOXoBRSAa, view);
                zzbesVar2.m30938zyhKqkFVOX(this);
                map.put(view, zzbesVar2);
                zzbesVar = zzbesVar2;
            }
            if (this.f35677RSAaY.f39309LdHgwGPDjtfZ) {
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29858gwGPDjtfZsNJM)).booleanValue()) {
                    zzbesVar.m30932RSAaYb(((Long) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29941RSAaYbLdHgwGP)).longValue());
                    return;
                }
            }
            zzbesVar.m30942oBRSAaY();
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: 㷇h㤳ôㄪKⴆÏ㪣Âᄐq㒨ÍṎk㳊F㺍V㸐ç㫎O㷆Õ㵱ØឤX, reason: contains not printable characters */
    public final synchronized void m33780hKqkFVOX(View view) {
        Map map = this.f35678EcrQTnpuWeUz;
        if (map.containsKey(view)) {
            ((zzbes) map.get(view)).m30930EcrQTnpuWeUzy(this);
            map.remove(view);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbeq
    /* JADX INFO: renamed from: 㸣Û㨜f㽢Á㧂àụZ㴆èᓌÙ㗉s㡷NᲸJ㓟À㣰ð㾷Mㅛé㦄ú㑊l㼰þᴼù */
    public final synchronized void mo30929fZsNJMl(final zzbep zzbepVar) {
        m33686fZsNJMlCixm(new zzdio() { // from class: com.google.android.gms.internal.ads.zzdkr
            @Override // com.google.android.gms.internal.ads.zzdio
            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
            public final /* synthetic */ void mo33600RSAaYb(Object obj) {
                ((zzbeq) obj).mo30929fZsNJMl(zzbepVar);
            }
        });
    }
}
