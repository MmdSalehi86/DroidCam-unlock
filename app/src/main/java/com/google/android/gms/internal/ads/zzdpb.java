package com.google.android.gms.internal.ads;

import android.graphics.drawable.Drawable;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdpb extends zzbma {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public IObjectWrapper f35918EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final zzdpt f35919hKqkFVOX;

    public zzdpb(zzdpt zzdptVar) {
        this.f35919hKqkFVOX = zzdptVar;
    }

    /* JADX INFO: renamed from: 々hờô㷂KṣÏ㭳Â㕯qⲨÍㅝk㯦F㷚V㟂ç㳟O㗵Õ㞱Ø㑋X㱈ÞⳠö㠰Òᥘäᾒo㢓BᕂíㅐüᘕÎ㼋Ôᣎý㓶RᛉS, reason: contains not printable characters */
    public static float m33939hKqkFVOXoBRS(IObjectWrapper iObjectWrapper) {
        Drawable drawable;
        if (iObjectWrapper == null || (drawable = (Drawable) ObjectWrapper.m28859DjtfZsNJ(iObjectWrapper)) == null || drawable.getIntrinsicWidth() == -1 || drawable.getIntrinsicHeight() == -1) {
            return 0.0f;
        }
        return drawable.getIntrinsicWidth() / drawable.getIntrinsicHeight();
    }

    @Override // com.google.android.gms.internal.ads.zzbmb
    public final void zzf(IObjectWrapper iObjectWrapper) {
        this.f35918EcrQTnpuWeUz = iObjectWrapper;
    }

    @Override // com.google.android.gms.internal.ads.zzbmb
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
    public final boolean mo31508fZsNJMl() {
        return this.f35919hKqkFVOX.m34009hKqkFVOXoB() != null;
    }

    @Override // com.google.android.gms.internal.ads.zzbmb
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public final boolean mo31509lCixm() {
        return this.f35919hKqkFVOX.m34049xm();
    }

    @Override // com.google.android.gms.internal.ads.zzbmb
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final float mo31515ixm() {
        zzcne zzcneVarMo32708YbLdHgw;
        int i;
        int i2;
        zzdpt zzdptVar = this.f35919hKqkFVOX;
        if (zzdptVar.m34043LdHgwGPDjtfZsNJM() != 0.0f) {
            return zzdptVar.m34043LdHgwGPDjtfZsNJM();
        }
        if (zzdptVar.m34009hKqkFVOXoB() != null) {
            try {
                return zzdptVar.m34009hKqkFVOXoB().mo26719qkFVOXoB();
            } catch (RemoteException e) {
                int i3 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("Remote exception getting video controller aspect ratio.", e);
                return 0.0f;
            }
        }
        IObjectWrapper iObjectWrapper = this.f35918EcrQTnpuWeUz;
        if (iObjectWrapper != null) {
            return m33939hKqkFVOXoBRS(iObjectWrapper);
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30354RSAaYbLd)).booleanValue() && zzdptVar.m34025lCixm() != null && (zzcneVarMo32708YbLdHgw = zzdptVar.m34025lCixm().mo32708YbLdHgw()) != null && (i = zzcneVarMo32708YbLdHgw.f32194ixm) >= 0 && (i2 = zzcneVarMo32708YbLdHgw.f32193EcrQTnpuWeUzy) > 0) {
            return i / i2;
        }
        zzbme zzbmeVarM34012RSAaYb = zzdptVar.m34012RSAaYb();
        if (zzbmeVarM34012RSAaYb == null) {
            return 0.0f;
        }
        float fMo31500ixm = (zzbmeVarM34012RSAaYb.mo31500ixm() == -1 || zzbmeVarM34012RSAaYb.mo31499RSAaYb() == -1) ? 0.0f : zzbmeVarM34012RSAaYb.mo31500ixm() / zzbmeVarM34012RSAaYb.mo31499RSAaYb();
        return fMo31500ixm == 0.0f ? m33939hKqkFVOXoBRS(zzbmeVarM34012RSAaYb.mo31498EcrQTnpuWeUzy()) : fMo31500ixm;
    }

    @Override // com.google.android.gms.internal.ads.zzbmb
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public final com.google.android.gms.ads.internal.client.zzea mo31516puWeUzyhK() {
        return this.f35919hKqkFVOX.m34009hKqkFVOXoB();
    }

    @Override // com.google.android.gms.internal.ads.zzbmb
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public final float mo31517YbLdHgwGPDjtfZsN() {
        zzdpt zzdptVar = this.f35919hKqkFVOX;
        if (zzdptVar.m34009hKqkFVOXoB() != null) {
            return zzdptVar.m34009hKqkFVOXoB().mo26717fZsNJMl();
        }
        return 0.0f;
    }

    @Override // com.google.android.gms.internal.ads.zzbmb
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public final float mo31518jtfZsNJMlC() {
        zzdpt zzdptVar = this.f35919hKqkFVOX;
        if (zzdptVar.m34009hKqkFVOXoB() != null) {
            return zzdptVar.m34009hKqkFVOXoB().mo26720puWeUzyhK();
        }
        return 0.0f;
    }

    @Override // com.google.android.gms.internal.ads.zzbmb
    /* JADX INFO: renamed from: 㮁ä㖒o㲽B㒳íᇆü㨞Î㠅Ôၒý㤎R㜒SᐲAⶡÑⅾa㑉ê㒋ãᅺæဃYᝤÐ㒲b㓩ÓᥭL㐱dᔧHẜìᇊg㰟w㮡áჁGⷘPℬD㩒jᕩÇ */
    public final void mo31519oBRSAaYbLdHgwGPDj(zzbnj zzbnjVar) {
        zzdpt zzdptVar = this.f35919hKqkFVOX;
        if (zzdptVar.m34009hKqkFVOXoB() instanceof zzcma) {
            ((zzcma) zzdptVar.m34009hKqkFVOXoB()).m32828wGPDjtfZ(zzbnjVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbmb
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public final IObjectWrapper mo31510oBRSAaY() {
        IObjectWrapper iObjectWrapper = this.f35918EcrQTnpuWeUz;
        if (iObjectWrapper != null) {
            return iObjectWrapper;
        }
        zzbme zzbmeVarM34012RSAaYb = this.f35919hKqkFVOX.m34012RSAaYb();
        if (zzbmeVarM34012RSAaYb == null) {
            return null;
        }
        return zzbmeVarM34012RSAaYb.mo31498EcrQTnpuWeUzy();
    }
}
