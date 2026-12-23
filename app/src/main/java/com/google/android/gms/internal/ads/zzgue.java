package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
final class zzgue implements zzgub {

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public static final zzgub f41775RSAaY = new zzgub() { // from class: com.google.android.gms.internal.ads.zzgud
        @Override // com.google.android.gms.internal.ads.zzgub
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public final /* synthetic */ Object mo29184zyhKqkFVOX() {
            throw new IllegalStateException();
        }
    };

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public Object f41776VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public volatile zzgub f41777EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final zzgui f41778hKqkFVOX = new zzgui();

    public zzgue(zzgub zzgubVar) {
        this.f41777EcrQTnpuWeUz = zzgubVar;
    }

    public final String toString() {
        Object string = this.f41777EcrQTnpuWeUz;
        if (string == f41775RSAaY) {
            String strValueOf = String.valueOf(this.f41776VOXoBRSAa);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 25);
            sb.append("<supplier that returned ");
            sb.append(strValueOf);
            sb.append(">");
            string = sb.toString();
        }
        String strValueOf2 = String.valueOf(string);
        StringBuilder sb2 = new StringBuilder(strValueOf2.length() + 19);
        sb2.append("Suppliers.memoize(");
        sb2.append(strValueOf2);
        sb2.append(")");
        return sb2.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzgub
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final Object mo29184zyhKqkFVOX() {
        zzgub zzgubVar = this.f41777EcrQTnpuWeUz;
        zzgub zzgubVar2 = f41775RSAaY;
        if (zzgubVar != zzgubVar2) {
            synchronized (this.f41778hKqkFVOX) {
                try {
                    if (this.f41777EcrQTnpuWeUz != zzgubVar2) {
                        Object objMo29184zyhKqkFVOX = this.f41777EcrQTnpuWeUz.mo29184zyhKqkFVOX();
                        this.f41776VOXoBRSAa = objMo29184zyhKqkFVOX;
                        this.f41777EcrQTnpuWeUz = zzgubVar2;
                        return objMo29184zyhKqkFVOX;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f41776VOXoBRSAa;
    }
}
