package com.google.android.gms.internal.ads;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
final class zzguc implements Serializable, zzgub {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public volatile transient boolean f41770VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public transient Object f41771RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final zzgub f41772EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final transient zzgui f41773hKqkFVOX = new zzgui();

    public zzguc(zzgub zzgubVar) {
        this.f41772EcrQTnpuWeUz = zzgubVar;
    }

    public final String toString() {
        Object string;
        if (this.f41770VOXoBRSAa) {
            String strValueOf = String.valueOf(this.f41771RSAaY);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 25);
            sb.append("<supplier that returned ");
            sb.append(strValueOf);
            sb.append(">");
            string = sb.toString();
        } else {
            string = this.f41772EcrQTnpuWeUz;
        }
        String string2 = string.toString();
        StringBuilder sb2 = new StringBuilder(string2.length() + 19);
        sb2.append("Suppliers.memoize(");
        sb2.append(string2);
        sb2.append(")");
        return sb2.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzgub
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final Object mo29184zyhKqkFVOX() {
        if (!this.f41770VOXoBRSAa) {
            synchronized (this.f41773hKqkFVOX) {
                try {
                    if (!this.f41770VOXoBRSAa) {
                        Object objMo29184zyhKqkFVOX = this.f41772EcrQTnpuWeUz.mo29184zyhKqkFVOX();
                        this.f41771RSAaY = objMo29184zyhKqkFVOX;
                        this.f41770VOXoBRSAa = true;
                        return objMo29184zyhKqkFVOX;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f41771RSAaY;
    }
}
