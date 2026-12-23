package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.text.TextUtils;
import java.util.List;
import org.json.JSONException;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdck extends com.google.android.gms.ads.internal.client.zzdw {

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final zzelx f35426lCixm;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public final double f35427EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final String f35428VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final String f35429RSAaY;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final String f35430zyhKqkFVO;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final Bundle f35431ZsNJMlCixm;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public final int f35432Cixm;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final String f35433EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final List f35434LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final long f35435jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final String f35436hKqkFVOX;

    public zzdck(zzfkf zzfkfVar, String str, zzelx zzelxVar, zzfki zzfkiVar, String str2) {
        String string = null;
        this.f35433EcrQTnpuWeUz = zzfkfVar == null ? null : zzfkfVar.f39295;
        this.f35428VOXoBRSAa = str2;
        this.f35429RSAaY = zzfkiVar == null ? null : zzfkiVar.f39375EcrQTnpuWeUzy;
        if (("com.google.android.gms.ads.mediation.customevent.CustomEventAdapter".equals(str) || "com.google.ads.mediation.customevent.CustomEventAdapter".equals(str)) && zzfkfVar != null) {
            try {
                string = zzfkfVar.f39353xm.getString("class_name");
            } catch (JSONException unused) {
            }
        }
        this.f35436hKqkFVOX = string != null ? string : str;
        this.f35434LdHgwGPDjtfZsNJM = zzelxVar.m34940puWeUzyhK();
        this.f35426lCixm = zzelxVar;
        this.f35427EcrQTnpuWeU = zzfkfVar == null ? 0.0d : zzfkfVar.f39358bLdHgwGPDjtfZs;
        this.f35432Cixm = zzfkfVar == null ? 2 : zzfkfVar.f39321zyhKq;
        this.f35435jtfZsNJMlC = com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28736zyhKqkFVOX() / 1000;
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30246Cixm)).booleanValue() || zzfkiVar == null) {
            this.f35431ZsNJMlCixm = new Bundle();
        } else {
            this.f35431ZsNJMlCixm = zzfkiVar.f39388YbLdHgwGPDjtfZsN;
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29693TnpuWeUzy)).booleanValue() && zzfkfVar != null) {
            Bundle bundle = zzfkfVar.f39319hKqkFVO;
            Bundle bundle2 = this.f35431ZsNJMlCixm;
            if (bundle2 != null) {
                bundle2.putAll(bundle);
            }
        }
        this.f35430zyhKqkFVO = (!((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30305EcrQTnpuWeUzy)).booleanValue() || zzfkiVar == null || TextUtils.isEmpty(zzfkiVar.f39380lCixm)) ? "" : zzfkiVar.f39380lCixm;
    }

    @Override // com.google.android.gms.ads.internal.client.zzdx
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final String mo26710RSAaYb() {
        return this.f35433EcrQTnpuWeUz;
    }

    /* JADX INFO: renamed from: ᣯEᅨc㧙r㶴î㨺Qẖø㵦TᑈnᥚÌ㳔pぅuᠪWさõᛝe㭴UῂÈ㗐ÉᕝÚ〺zᣵûㄨy, reason: contains not printable characters */
    public final int m33591EcrQTnpuWeUzy() {
        return this.f35432Cixm;
    }

    /* JADX INFO: renamed from: ⅹÔ㟕ýᛑRᾷSᛰA㵨Ñ㖃aᘯê㤩ãᇛæᜂY㵄Ð, reason: contains not printable characters */
    public final String m33592RSAaY() {
        return this.f35430zyhKqkFVO;
    }

    @Override // com.google.android.gms.ads.internal.client.zzdx
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final String mo26711ixm() {
        return this.f35436hKqkFVOX;
    }

    @Override // com.google.android.gms.ads.internal.client.zzdx
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public final String mo26712puWeUzyhK() {
        return this.f35428VOXoBRSAa;
    }

    /* JADX INFO: renamed from: 㒿Ø㻟X㱣Þ㼛ö㐗Òዏä㓥oᢲBᄔí㚳ü㧑Î㪯Ôᓁý㥮RᇚS㙾AⵔÑᖤa㙬êᕪã㤦æᑝYᯘÐቍbⰝÓᆭLスdᒘHῧìℏgㄠwⳂá, reason: contains not printable characters */
    public final String m33593XoBRSAaYbLdHgw() {
        return this.f35429RSAaY;
    }

    @Override // com.google.android.gms.ads.internal.client.zzdx
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public final Bundle mo26713YbLdHgwGPDjtfZsN() {
        return this.f35431ZsNJMlCixm;
    }

    /* JADX INFO: renamed from: 㝳îᐴQỀøὰTᙠnᱱÌኡp㗄uጒWⶽõግeጝUጧÈ㚜ÉⴞÚᰞzᛱû㼨yምÅ㦤ÃᑉÄ㑅ï㦜Ý㓜h〆ô㝲K㫕ÏぬÂ, reason: contains not printable characters */
    public final double m33594QTnpuWeUzyhK() {
        return this.f35427EcrQTnpuWeU;
    }

    @Override // com.google.android.gms.ads.internal.client.zzdx
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public final com.google.android.gms.ads.internal.client.zzv mo26714jtfZsNJMlC() {
        zzelx zzelxVar = this.f35426lCixm;
        if (zzelxVar != null) {
            return zzelxVar.m34944qkFVOXoBRSAaY();
        }
        return null;
    }

    @Override // com.google.android.gms.ads.internal.client.zzdx
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public final List mo26715oBRSAaY() {
        return this.f35434LdHgwGPDjtfZsNJM;
    }

    /* JADX INFO: renamed from: 㿭g㒺wᇨá㟛GჭP㧪DᣴjᤔÇウt㴳â㲶ÛᨩfᎥÁᰜà㐁Zᖝè㓓Ù㸱sይNẤJḾÀㆮð㦴Mṗéᩀúᔩlⵢþ, reason: contains not printable characters */
    public final long m33595gwGPDjtfZsNJMl() {
        return this.f35435jtfZsNJMlC;
    }
}
