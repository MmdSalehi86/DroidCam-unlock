package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzejb implements zzdef, zzdcu {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public static final Object f37412VOXoBRSAa = new Object();

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public static int f37413RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final zzejl f37414EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final com.google.android.gms.ads.internal.util.zzg f37415hKqkFVOX;

    public zzejb(zzejl zzejlVar, com.google.android.gms.ads.internal.util.zzg zzgVar) {
        this.f37414EcrQTnpuWeUz = zzejlVar;
        this.f37415hKqkFVOX = zzgVar;
    }

    @Override // com.google.android.gms.internal.ads.zzdcu
    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ */
    public final void mo33219EcrQTnpuWeU(com.google.android.gms.ads.internal.client.zze zzeVar) {
        m34816zyhKqkFVOX(false);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m34816zyhKqkFVOX(boolean z) {
        int i;
        int iIntValue;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30114vIEcrQ)).booleanValue() && !this.f37415hKqkFVOX.mo27216lCixm()) {
            Object obj = f37412VOXoBRSAa;
            synchronized (obj) {
                i = f37413RSAaY;
                iIntValue = ((Integer) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30348hKqkFVOX)).intValue();
            }
            if (i < iIntValue) {
                this.f37414EcrQTnpuWeUz.m34833EcrQTnpuWeUzy(z);
                synchronized (obj) {
                    f37413RSAaY++;
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdef
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public final void mo33238oBRSAaY() {
        m34816zyhKqkFVOX(true);
    }
}
