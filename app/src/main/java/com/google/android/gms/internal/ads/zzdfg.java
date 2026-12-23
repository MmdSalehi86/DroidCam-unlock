package com.google.android.gms.internal.ads;

import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdfg extends zzdip implements zzddl, zzdeq {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final AtomicBoolean f35509VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final zzfkq f35510RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final zzfkf f35511EcrQTnpuWeUz;

    public zzdfg(Set set, zzfkf zzfkfVar, zzfkq zzfkqVar) {
        super(set);
        this.f35509VOXoBRSAa = new AtomicBoolean();
        this.f35511EcrQTnpuWeUz = zzfkfVar;
        this.f35510RSAaY = zzfkqVar;
    }

    /* JADX INFO: renamed from: 㷇h㤳ôㄪKⴆÏ㪣Âᄐq㒨ÍṎk㳊F㺍V㸐ç㫎O㷆Õ㵱ØឤX, reason: contains not printable characters */
    private final void m33644hKqkFVOX() {
        final com.google.android.gms.ads.internal.client.zzt zztVar;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29819fZsNJM)).booleanValue() && this.f35509VOXoBRSAa.compareAndSet(false, true) && (zztVar = this.f35511EcrQTnpuWeUz.f39317SAaYbLdH) != null && zztVar.f24209hKqkFVOX == 3) {
            m33686fZsNJMlCixm(new zzdio() { // from class: com.google.android.gms.internal.ads.zzdff
                @Override // com.google.android.gms.internal.ads.zzdio
                /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
                public final /* synthetic */ void mo33600RSAaYb(Object obj) {
                    ((zzdfi) obj).mo33647zyhKqkFVOX(zztVar);
                }
            });
        }
    }

    /* JADX INFO: renamed from: ብG㾾P㓸D㔊jᢟÇ㢏t㲤âᵶÛ㴉f㾗ÁᅠàᕄZᣤè㥶Ùᣒs㷓NᛗJᕖÀ㰦ð, reason: contains not printable characters */
    public final void m33645GPDjtfZsNJ(final com.google.android.gms.ads.internal.client.zzt zztVar) {
        if (com.google.android.gms.ads.nonagon.signalgeneration.zzv.m27731zyhKqkFVOX(this.f35510RSAaY) && this.f35511EcrQTnpuWeUz.f39351HgwGPDjtfZsNJMl) {
            m33686fZsNJMlCixm(new zzdio() { // from class: com.google.android.gms.internal.ads.zzdfe
                @Override // com.google.android.gms.internal.ads.zzdio
                /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
                public final /* synthetic */ void mo33600RSAaYb(Object obj) {
                    ((zzdfi) obj).mo33647zyhKqkFVOX(zztVar);
                }
            });
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdeq
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public final void mo33641lCixm() {
        if (this.f35511EcrQTnpuWeUz.f39284EcrQTnpuWeUzy == 1) {
            m33644hKqkFVOX();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzddl
    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L */
    public final void mo33236OXoBRSAaYbL() {
        int i = this.f35511EcrQTnpuWeUz.f39284EcrQTnpuWeUzy;
        if (i == 2 || i == 5 || i == 4 || i == 6 || i == 7) {
            m33644hKqkFVOX();
        }
    }
}
