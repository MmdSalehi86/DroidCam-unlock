package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdnt implements zzdcr, zzdkd {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final zzcdz f35791VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final View f35792RSAaY;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final zzfkf f35793zyhKqkFVO;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final Context f35794EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public String f35795LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final zzbhv.zza.EnumC0110zza f35796jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final zzcdw f35797hKqkFVOX;

    public zzdnt(zzcdw zzcdwVar, Context context, zzcdz zzcdzVar, View view, zzbhv.zza.EnumC0110zza enumC0110zza, zzfkf zzfkfVar) {
        this.f35797hKqkFVOX = zzcdwVar;
        this.f35794EcrQTnpuWeUz = context;
        this.f35791VOXoBRSAa = zzcdzVar;
        this.f35792RSAaY = view;
        this.f35796jtfZsNJMlC = enumC0110zza;
        this.f35793zyhKqkFVO = zzfkfVar;
    }

    @Override // com.google.android.gms.internal.ads.zzdcr
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final void mo33212RSAaYb() {
    }

    @Override // com.google.android.gms.internal.ads.zzdcr
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public final void mo33213qkFVOXoB(zzcbp zzcbpVar, String str, String str2) {
        zzcdz zzcdzVar = this.f35791VOXoBRSAa;
        Context context = this.f35794EcrQTnpuWeUz;
        if (zzcdzVar.m32206zyhKqkFVOX(context) && this.f35793zyhKqkFVO.f39339EcrQTnpuWeUzyhK) {
            try {
                zzcdzVar.m32201RSAaYbLdHgwGP(context, zzcdzVar.m32195fZsNJMl(context), this.f35797hKqkFVOX.m32188EcrQTnpuWeUzy(), zzcbpVar.mo32083EcrQTnpuWeUzy(), zzcbpVar.zzc());
            } catch (RemoteException e) {
                int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                com.google.android.gms.ads.internal.util.client.zzo.m27059qkFVOXoBRSAaY("Remote Exception to get reward item.", e);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdcr
    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾 */
    public final void mo33214ixm() {
    }

    @Override // com.google.android.gms.internal.ads.zzdcr
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final void mo33215ixm() {
    }

    @Override // com.google.android.gms.internal.ads.zzdcr
    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé */
    public final void mo33216LdHgwGPDjtfZsNJM() {
        if (this.f35793zyhKqkFVO.f39339EcrQTnpuWeUzyhK) {
            View view = this.f35792RSAaY;
            if (view != null && this.f35795LdHgwGPDjtfZsNJM != null) {
                this.f35791VOXoBRSAa.m32212qkFVOXoBRSAaY(view.getContext(), this.f35795LdHgwGPDjtfZsNJM);
            }
            this.f35797hKqkFVOX.m32189zyhKqkFVOX(true);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdkd
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public final void mo33534jtfZsNJMlC() {
        zzbhv.zza.EnumC0110zza enumC0110zza = this.f35796jtfZsNJMlC;
        if (enumC0110zza != zzbhv.zza.EnumC0110zza.APP_OPEN && this.f35793zyhKqkFVO.f39339EcrQTnpuWeUzyhK) {
            String strM32210jtfZsNJMlC = this.f35791VOXoBRSAa.m32210jtfZsNJMlC(this.f35794EcrQTnpuWeUz);
            this.f35795LdHgwGPDjtfZsNJM = strM32210jtfZsNJMlC;
            this.f35795LdHgwGPDjtfZsNJM = String.valueOf(strM32210jtfZsNJMlC).concat(enumC0110zza == zzbhv.zza.EnumC0110zza.REWARD_BASED_VIDEO_AD ? "/Rewarded" : "/Interstitial");
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdcr
    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖 */
    public final void mo33217xm() {
        if (this.f35793zyhKqkFVO.f39339EcrQTnpuWeUzyhK) {
            this.f35797hKqkFVOX.m32189zyhKqkFVOX(false);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdkd
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public final void mo33535oBRSAaY() {
    }
}
