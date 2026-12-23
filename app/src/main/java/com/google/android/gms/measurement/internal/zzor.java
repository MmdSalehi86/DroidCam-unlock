package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes2.dex */
abstract class zzor extends zzok {

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public boolean f48746ixm;

    public zzor(zzpf zzpfVar) {
        super(zzpfVar);
        this.f48736EcrQTnpuWeUzy.m45510MlCixm();
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public abstract boolean mo44655DjtfZs();

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final void m45418fZsNJMl() {
        if (!m45419lCixm()) {
            throw new IllegalStateException("Not initialized");
        }
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final boolean m45419lCixm() {
        return this.f48746ixm;
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final void m45420YbLdHgwGPDjtfZsN() {
        if (this.f48746ixm) {
            throw new IllegalStateException("Can't initialize twice");
        }
        mo44655DjtfZs();
        this.f48736EcrQTnpuWeUzy.m45479SAaYbLdH();
        this.f48746ixm = true;
    }
}
