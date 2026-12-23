package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.os.Build;
import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcvg extends zzbgi {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final zzfge f34949VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public boolean f34950RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final com.google.android.gms.ads.internal.client.zzbu f34951EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final zzdzl f34952LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final zzcvf f34953hKqkFVOX;

    public zzcvg(zzcvf zzcvfVar, com.google.android.gms.ads.internal.client.zzbu zzbuVar, zzfge zzfgeVar, zzdzl zzdzlVar) {
        this.f34953hKqkFVOX = zzcvfVar;
        this.f34951EcrQTnpuWeUz = zzbuVar;
        this.f34949VOXoBRSAa = zzfgeVar;
        this.f34952LdHgwGPDjtfZsNJM = zzdzlVar;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29670xa7fb02d5)).booleanValue() && Build.VERSION.SDK_INT >= 35) {
            this.f34950RSAaY = true;
        } else {
            this.f34950RSAaY = ((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30288hKqkFVOX)).booleanValue();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbgj
    /* JADX INFO: renamed from: ኗÃᏀÄ㛮ï㚪Ýᮅh㸳ô㗂K㱳ÏᢘÂናq㬅Í㡍kᣄFᡰV㦬çᘶO㮷ÕẞØᛷX㯼ÞᵿöㆄÒⶰä㳚oፒB㭙íᅮü㪢Î */
    public final void mo31025hKqkFVOXoB(boolean z) {
        this.f34950RSAaY = z;
    }

    @Override // com.google.android.gms.internal.ads.zzbgj
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
    public final long mo31028fZsNJMl() {
        zzcvf zzcvfVar = this.f34953hKqkFVOX;
        if (zzcvfVar == null || zzcvfVar.m33418oBRSAaY() == null) {
            return 0L;
        }
        return zzcvfVar.m33418oBRSAaY().m33539zyhKqkFVOX();
    }

    @Override // com.google.android.gms.internal.ads.zzbgj
    /* JADX INFO: renamed from: ᚁYㅞÐᨬb㬠Ó㳥Lᗰd㑍H㗿ìᯚgᇞw㻢áὶGᱨP㩍D */
    public final void mo31029YbLdHgwGPD(com.google.android.gms.ads.internal.client.zzdq zzdqVar) {
        Preconditions.m28490jtfZsNJMlC("setOnPaidEventListener must be called on the main UI thread.");
        if (this.f34949VOXoBRSAa != null) {
            try {
                if (!zzdqVar.mo26706RSAaYb()) {
                    this.f34952LdHgwGPDjtfZsNJM.m34436EcrQTnpuWeUzy();
                }
            } catch (RemoteException e) {
                int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                com.google.android.gms.ads.internal.util.client.zzo.m27051EcrQTnpuWeUzy("Error in making CSI ping for reporting paid event callback", e);
            }
            this.f34949VOXoBRSAa.m35479YbLdHgwGPDjtfZsN(zzdqVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbgj
    /* JADX INFO: renamed from: ᜡJ㷋À㹲ðᆕMᛸé㹛ú㾓l㗕þᦸùቫò㖪ÿ㗽Cᅽµ */
    public final void mo31030JMlC(long j) {
        zzcvf zzcvfVar = this.f34953hKqkFVOX;
        if (zzcvfVar == null || zzcvfVar.m33418oBRSAaY() == null) {
            return;
        }
        zzcvfVar.m33418oBRSAaY().m33538EcrQTnpuWeUzy(j);
    }

    @Override // com.google.android.gms.internal.ads.zzbgj
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final com.google.android.gms.ads.internal.client.zzbu mo31031ixm() {
        return this.f34951EcrQTnpuWeUz;
    }

    @Override // com.google.android.gms.internal.ads.zzbgj
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public final String mo31032puWeUzyhK() {
        try {
            return this.f34951EcrQTnpuWeUz.mo26618DjtfZsNJMl();
        } catch (RemoteException e) {
            int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27054lCixm("#007 Could not call remote method.", e);
            return null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbgj
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public final com.google.android.gms.ads.internal.client.zzdx mo31026oBRSAaY() {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29930aYbLdHgw)).booleanValue()) {
            return this.f34953hKqkFVOX.m33410RSAaYb();
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzbgj
    /* JADX INFO: renamed from: 㻵AᛮÑᲵa㬼êᕵã㣬æጇYስÐᇉb㢈ÓだL㤪d㿠HỜìṝgᛣw㣟á㱹GṺPⲈDᅧj㔠Çⴏt㯤â㻈Û㸞fⳛÁ㑯à㢕ZḆè㸍Ùㅦs㵠N */
    public final void mo31027xbcfa214d(IObjectWrapper iObjectWrapper, zzbgq zzbgqVar) {
        try {
            this.f34949VOXoBRSAa.m35482oBRSAaY(zzbgqVar);
            this.f34953hKqkFVOX.m33283DjtfZs((Activity) ObjectWrapper.m28859DjtfZsNJ(iObjectWrapper), zzbgqVar, this.f34950RSAaY);
        } catch (RemoteException e) {
            int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27054lCixm("#007 Could not call remote method.", e);
        }
    }
}
