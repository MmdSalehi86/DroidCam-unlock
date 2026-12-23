package com.dev47apps.obsdroidcam;

/* JADX INFO: loaded from: classes3.dex */
public final class Cm extends C0624fh implements Runnable {

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final long f16643LdHgwGPDjtfZsNJM;

    public Cm(long j, vIEcrQTn viecrqtn) {
        super(viecrqtn.getContext(), viecrqtn);
        this.f16643LdHgwGPDjtfZsNJM = j;
    }

    @Override // java.lang.Runnable
    public void run() {
        m21837LdHgwGPDjtfZsNJM(Dm.m17261zyhKqkFVOX(this.f16643LdHgwGPDjtfZsNJM, AbstractC2331LdHgwGPDjtfZsNJ.m25541EcrQTnpuWeUzy(getContext()), this));
    }

    @Override // com.dev47apps.obsdroidcam.DjtfZs, com.dev47apps.obsdroidcam.C1407x0
    /* JADX INFO: renamed from: ጊf㨭Áᦈà㼙Zḓè㸚Ù㗗s㴩NᇋJ㣑Àᠵð㯅M㿌é㴊ú㠌lᓉþᗚùᕛòᴠÿ㟎C㬚µ㔿ñᇒåᏑiឰxᨧmᨀË㑹ëᤙ, reason: contains not printable characters */
    public String mo17205fZsNJMlCixm() {
        return super.mo17205fZsNJMlCixm() + "(timeMillis=" + this.f16643LdHgwGPDjtfZsNJM + ')';
    }
}
