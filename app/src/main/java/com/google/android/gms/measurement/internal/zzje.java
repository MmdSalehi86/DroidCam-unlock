package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes2.dex */
abstract class zzje extends zzjd {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public boolean f48346EcrQTnpuWeUzy;

    public zzje(zzib zzibVar) {
        super(zzibVar);
        this.f48345zyhKqkFVOX.m45151YbLdHgwGPDjtfZsN();
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final void m45176DjtfZs() {
        if (!m45178YbLdHgwGPDjtfZsN()) {
            throw new IllegalStateException("Not initialized");
        }
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
    public void mo45043fZsNJMl() {
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public abstract boolean mo44808lCixm();

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final void m45177qkFVOXoB() {
        if (this.f48346EcrQTnpuWeUzy) {
            throw new IllegalStateException("Can't initialize twice");
        }
        if (mo44808lCixm()) {
            return;
        }
        this.f48345zyhKqkFVOX.m45127DjtfZs();
        this.f48346EcrQTnpuWeUzy = true;
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final boolean m45178YbLdHgwGPDjtfZsN() {
        return this.f48346EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final void m45179zyhKq() {
        if (this.f48346EcrQTnpuWeUzy) {
            throw new IllegalStateException("Can't initialize twice");
        }
        mo45043fZsNJMl();
        this.f48345zyhKqkFVOX.m45127DjtfZs();
        this.f48346EcrQTnpuWeUzy = true;
    }
}
