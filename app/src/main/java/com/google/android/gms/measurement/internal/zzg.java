package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes2.dex */
abstract class zzg extends zzf {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public boolean f48006EcrQTnpuWeUzy;

    public zzg(zzib zzibVar) {
        super(zzibVar);
        this.f48345zyhKqkFVOX.m45151YbLdHgwGPDjtfZsN();
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final void m44864DjtfZs() {
        if (this.f48006EcrQTnpuWeUzy) {
            throw new IllegalStateException("Can't initialize twice");
        }
        mo44869zyhKq();
        this.f48345zyhKqkFVOX.m45127DjtfZs();
        this.f48006EcrQTnpuWeUzy = true;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final void m44865fZsNJMl() {
        if (!m44866lCixm()) {
            throw new IllegalStateException("Not initialized");
        }
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final boolean m44866lCixm() {
        return this.f48006EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public abstract boolean mo44867qkFVOXoB();

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final void m44868YbLdHgwGPDjtfZsN() {
        if (this.f48006EcrQTnpuWeUzy) {
            throw new IllegalStateException("Can't initialize twice");
        }
        if (mo44867qkFVOXoB()) {
            return;
        }
        this.f48345zyhKqkFVOX.m45127DjtfZs();
        this.f48006EcrQTnpuWeUzy = true;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public void mo44869zyhKq() {
    }
}
