package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfjw extends zzcch {

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final zzdzl f39249lCixm;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public boolean f39250EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final String f39251VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final zzfkr f39252RSAaY;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final zzbap f39253zyhKqkFVO;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public zzdvm f39254ZsNJMlCixm;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final zzfjj f39255EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final Context f39256LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final VersionInfoParcel f39257jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final zzfjs f39258hKqkFVOX;

    public zzfjw(String str, zzfjs zzfjsVar, Context context, zzfjj zzfjjVar, zzfkr zzfkrVar, VersionInfoParcel versionInfoParcel, zzbap zzbapVar, zzdzl zzdzlVar) {
        this.f39251VOXoBRSAa = str;
        this.f39258hKqkFVOX = zzfjsVar;
        this.f39255EcrQTnpuWeUz = zzfjjVar;
        this.f39252RSAaY = zzfkrVar;
        this.f39256LdHgwGPDjtfZsNJM = context;
        this.f39257jtfZsNJMlC = versionInfoParcel;
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29670xa7fb02d5)).booleanValue() || Build.VERSION.SDK_INT < 35) {
            this.f39250EcrQTnpuWeU = ((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30212oBRSAaYbLdHgwGPDj)).booleanValue();
        } else {
            this.f39250EcrQTnpuWeU = true;
        }
        this.f39253zyhKqkFVO = zzbapVar;
        this.f39249lCixm = zzdzlVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcci
    /* JADX INFO: renamed from: တá㩭GᇹPᓶD㫵j㚝Ç㦭t㶵âỏÛ㛬fㆫÁ㸫àᰀZᨾè㶩ÙᒮsᕢN㧽JᗄÀ㺣ðᒑM㨧éᡧú㪡l㧿þ */
    public final synchronized void mo26851GPDjtfZsNJMl(boolean z) {
        Preconditions.m28490jtfZsNJMlC("setImmersiveMode must be called on the main UI thread.");
        this.f39250EcrQTnpuWeU = z;
    }

    @Override // com.google.android.gms.internal.ads.zzcci
    /* JADX INFO: renamed from: ჅJᱧÀ㾇ðᡛM㷶éᗊú㴛lⳆþᘛùኀò㹪ÿ㜎CᖓµᱺñⰑå㓃i */
    public final synchronized void mo26852JMlCi(long j) {
        zzdvm zzdvmVar = this.f39254ZsNJMlCixm;
        if (zzdvmVar == null || zzdvmVar.m33418oBRSAaY() == null) {
            return;
        }
        zzdvmVar.m33418oBRSAaY().m33538EcrQTnpuWeUzy(j);
    }

    @Override // com.google.android.gms.internal.ads.zzcci
    /* JADX INFO: renamed from: ჱy㨽Å㣞Ã㙐Ä㵡ï㚥Ýᶧhᨪô㭽KᐂÏ㒩ÂᇶqⴷÍ㬊k㲯F㖼VᙼçᡙOᑸÕᘒØㄤXⳚÞ㘙ö㽌Ò㲪ä㵶oⱻBᦷíᗁüᴴÎቨÔ */
    public final synchronized void mo26853yhKqkFVOXoB(zzccw zzccwVar) {
        Preconditions.m28490jtfZsNJMlC("#008 Must be called on the main UI thread.");
        zzfkr zzfkrVar = this.f39252RSAaY;
        zzfkrVar.f39411zyhKqkFVOX = zzccwVar.f31336hKqkFVOX;
        zzfkrVar.f39410EcrQTnpuWeUzy = zzccwVar.f31335EcrQTnpuWeUz;
    }

    @Override // com.google.android.gms.internal.ads.zzcci
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public final synchronized long mo26854DjtfZs() {
        zzdvm zzdvmVar = this.f39254ZsNJMlCixm;
        if (zzdvmVar == null || zzdvmVar.m33418oBRSAaY() == null) {
            return 0L;
        }
        return zzdvmVar.m33418oBRSAaY().m33539zyhKqkFVOX();
    }

    @Override // com.google.android.gms.internal.ads.zzcci
    /* JADX INFO: renamed from: ይãẤæḾYㆮÐ㦴bṗÓᩀLᔩdⵢHㄇìなg㺕wኆá㢱G㑫P㼳D㼕j㷺Ç㦞tဘâ㯙Û㟠fᦒÁ㽎àᩅZ */
    public final synchronized void mo26855YbLdHgwGPDjtfZ(com.google.android.gms.ads.internal.client.zzm zzmVar, zzccp zzccpVar) {
        m35584EcrQTnpuWeUzy(zzmVar, zzccpVar, 2);
    }

    @Override // com.google.android.gms.internal.ads.zzcci
    /* JADX INFO: renamed from: ᒕlጋþ㵾ùቦòᗅÿㆼCᗫµⵯñᾰåゾiᖋxㄥm㸛Ë㕮ëᮝ㫲ᲈ㨂ᏽ㒌 */
    public final synchronized void mo26856lCixm(IObjectWrapper iObjectWrapper) {
        mo26857xb6ca75cb(iObjectWrapper, this.f39250EcrQTnpuWeU);
    }

    @Override // com.google.android.gms.internal.ads.zzcci
    /* JADX INFO: renamed from: ᘟÞᙄö㼪Ò㢚ä㙘oᢕBᡏí㬙ü㡻ÎᏄÔ㮯ý㕭R㘘SⷃA㺿Ñ㠸a㡈êᒼãṍæ㳺YៜÐ㹊bᘂÓ㾜LᒳdၔHᐒì㒞g㜿wᘉá㽋GᔻP㱻Dヱj */
    public final synchronized void mo26857xb6ca75cb(IObjectWrapper iObjectWrapper, boolean z) {
        Preconditions.m28490jtfZsNJMlC("#008 Must be called on the main UI thread.");
        if (this.f39254ZsNJMlCixm == null) {
            int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Rewarded can not be shown before loaded");
            this.f39255EcrQTnpuWeUz.mo33234zyhKq(zzfma.m35795RSAaYb(9, null, null));
        } else {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30130hKqkFVOXoBRSA)).booleanValue()) {
                this.f39253zyhKqkFVO.m30683EcrQTnpuWeUzy().mo27369puWeUzyhK(new Throwable().getStackTrace());
            }
            this.f39254ZsNJMlCixm.m34292YbLdHgwGPDjtfZsN(z, (Activity) ObjectWrapper.m28859DjtfZsNJ(iObjectWrapper));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcci
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public final zzccf mo26858lCixm() {
        Preconditions.m28490jtfZsNJMlC("#008 Must be called on the main UI thread.");
        zzdvm zzdvmVar = this.f39254ZsNJMlCixm;
        if (zzdvmVar != null) {
            return zzdvmVar.m34293zyhKq();
        }
        return null;
    }

    /* JADX INFO: renamed from: ᣯEᅨc㧙r㶴î㨺Qẖø㵦TᑈnᥚÌ㳔pぅuᠪWさõᛝe㭴UῂÈ㗐ÉᕝÚ〺zᣵûㄨy, reason: contains not printable characters */
    public final synchronized void m35584EcrQTnpuWeUzy(com.google.android.gms.ads.internal.client.zzm zzmVar, zzccp zzccpVar, int i) {
        try {
            if (!zzmVar.m26875AaYbLdH()) {
                boolean z = false;
                if (((Boolean) zzbko.f30539YbLdHgwGPDjtfZsN.m31482oBRSAaY()).booleanValue()) {
                    if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29712XoBRSAaYbLdH)).booleanValue()) {
                        z = true;
                    }
                }
                if (this.f39257jtfZsNJMlC.f24336VOXoBRSAa < ((Integer) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29855fZsNJMlCixm)).intValue() || !z) {
                    Preconditions.m28490jtfZsNJMlC("#008 Must be called on the main UI thread.");
                }
            }
            zzfjj zzfjjVar = this.f39255EcrQTnpuWeUz;
            zzfjjVar.m35567lCixm(zzccpVar);
            com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
            if (com.google.android.gms.ads.internal.util.zzs.m27301YbLdHgwGPDjtfZsN(this.f39256LdHgwGPDjtfZsNJM) && zzmVar.f24162sNJMlCixm == null) {
                int i2 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                com.google.android.gms.ads.internal.util.client.zzo.m27055ixm("Failed to load the ad because app ID is missing.");
                zzfjjVar.mo33219EcrQTnpuWeU(zzfma.m35795RSAaYb(4, null, null));
            } else {
                if (this.f39254ZsNJMlCixm != null) {
                    return;
                }
                zzfjl zzfjlVar = new zzfjl(null);
                zzfjs zzfjsVar = this.f39258hKqkFVOX;
                zzfjsVar.m35575fZsNJMl(i);
                zzfjsVar.mo35215zyhKqkFVOX(zzmVar, this.f39251VOXoBRSAa, zzfjlVar, new zzfjv(this));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcci
    /* JADX INFO: renamed from: ỄC㔪µᡜñ㟅åኜiᗐxᰄmῪË㖆ë㜨ដ㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿ₑ㤲㖉㜮ᳳᥰ */
    public final void mo26859Cixm(com.google.android.gms.ads.internal.client.zzdq zzdqVar) {
        Preconditions.m28490jtfZsNJMlC("setOnPaidEventListener must be called on the main UI thread.");
        try {
            if (!zzdqVar.mo26706RSAaYb()) {
                this.f39249lCixm.m34436EcrQTnpuWeUzy();
            }
        } catch (RemoteException e) {
            int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27051EcrQTnpuWeUzy("Error in making CSI ping for reporting paid event callback", e);
        }
        this.f39255EcrQTnpuWeUz.m35570OXoBRSAaYbL(zzdqVar);
    }

    @Override // com.google.android.gms.internal.ads.zzcci
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public final com.google.android.gms.ads.internal.client.zzdx mo26860qkFVOXoB() {
        zzdvm zzdvmVar;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29930aYbLdHgw)).booleanValue() && (zzdvmVar = this.f39254ZsNJMlCixm) != null) {
            return zzdvmVar.m33410RSAaYb();
        }
        return null;
    }

    /* JADX INFO: renamed from: ⅹÔ㟕ýᛑRᾷSᛰA㵨Ñ㖃aᘯê㤩ãᇛæᜂY㵄Ð, reason: contains not printable characters */
    public final /* synthetic */ zzfkr m35585RSAaY() {
        return this.f39252RSAaY;
    }

    @Override // com.google.android.gms.internal.ads.zzcci
    /* JADX INFO: renamed from: テQ㞿ø㐵TㆧnᾨÌᥗp㗖u㤄W㵮õⲓeᅭUᲲÈᖜÉ㗣ÚⶉzἈû㣭yㆹÅ㑘ÃᕫÄ㭋ïኘÝ㛉hᐳô㫦KㄔÏ */
    public final void mo26861QTnpuWeUzyhK(com.google.android.gms.ads.internal.client.zzdn zzdnVar) {
        if (zzdnVar == null) {
            this.f39255EcrQTnpuWeUz.m35566EcrQTnpuWeU(null);
        } else {
            this.f39255EcrQTnpuWeUz.m35566EcrQTnpuWeU(new zzfju(this, zzdnVar));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcci
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public final synchronized String mo26862puWeUzyhK() {
        zzdvm zzdvmVar = this.f39254ZsNJMlCixm;
        if (zzdvmVar == null || zzdvmVar.m33410RSAaYb() == null) {
            return null;
        }
        return zzdvmVar.m33410RSAaYb().mo26711ixm();
    }

    @Override // com.google.android.gms.internal.ads.zzcci
    /* JADX INFO: renamed from: 㒄dㅑHኞìᬎg㩧w㛸á㵳GṂPẼDぱj㶹ÇᚫtṆâ㵅Û㟣f㛁ÁỰàᧉZ㵹èⰆÙⶕsᦝNᕀJᮞÀ */
    public final void mo26863dHgwGPDjtfZsNJ(zzccq zzccqVar) {
        Preconditions.m28490jtfZsNJMlC("#008 Must be called on the main UI thread.");
        this.f39255EcrQTnpuWeUz.m35568XoBRSAaYbLdHgw(zzccqVar);
    }

    /* JADX INFO: renamed from: 㒿Ø㻟X㱣Þ㼛ö㐗Òዏä㓥oᢲBᄔí㚳ü㧑Î㪯Ôᓁý㥮RᇚS㙾AⵔÑᖤa㙬êᕪã㤦æᑝYᯘÐቍbⰝÓᆭLスdᒘHῧìℏgㄠwⳂá, reason: contains not printable characters */
    public final /* synthetic */ zzdvm m35586XoBRSAaYbLdHgw() {
        return this.f39254ZsNJMlCixm;
    }

    @Override // com.google.android.gms.internal.ads.zzcci
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public final boolean mo26864YbLdHgwGPDjtfZsN() {
        Preconditions.m28490jtfZsNJMlC("#008 Must be called on the main UI thread.");
        zzdvm zzdvmVar = this.f39254ZsNJMlCixm;
        return (zzdvmVar == null || zzdvmVar.m34289DjtfZs()) ? false : true;
    }

    /* JADX INFO: renamed from: 㝳îᐴQỀøὰTᙠnᱱÌኡp㗄uጒWⶽõግeጝUጧÈ㚜ÉⴞÚᰞzᛱû㼨yምÅ㦤ÃᑉÄ㑅ï㦜Ý㓜h〆ô㝲K㫕ÏぬÂ, reason: contains not printable characters */
    public final /* synthetic */ void m35587QTnpuWeUzyhK(zzdvm zzdvmVar) {
        this.f39254ZsNJMlCixm = zzdvmVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcci
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q */
    public final String mo26865zyhKq() {
        return this.f39251VOXoBRSAa;
    }

    @Override // com.google.android.gms.internal.ads.zzcci
    /* JADX INFO: renamed from: 㢛ß㩽vⲕI㯷ó㭅Ê㥙ÜḮÆᖀªᆬºㅒEᎷc㾂rⰉî */
    public final void mo26866vIEcr(zzccl zzcclVar) {
        Preconditions.m28490jtfZsNJMlC("#008 Must be called on the main UI thread.");
        this.f39255EcrQTnpuWeUz.m35569YbLdHgwGPDjtfZsN(zzcclVar);
    }

    @Override // com.google.android.gms.internal.ads.zzcci
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public final Bundle mo26867oBRSAaY() {
        Preconditions.m28490jtfZsNJMlC("#008 Must be called on the main UI thread.");
        zzdvm zzdvmVar = this.f39254ZsNJMlCixm;
        return zzdvmVar != null ? zzdvmVar.m34295zyhKqkFVOX() : new Bundle();
    }

    @Override // com.google.android.gms.internal.ads.zzcci
    /* JADX INFO: renamed from: 㳎Ðፁb㶸ÓḒLሏd㩮Hᣖì㥖gⱺw㵎á㫑GჰP㳲DᣓjቊÇ㓁t㫓â */
    public final synchronized void mo26868bLdHgwGPDjt(com.google.android.gms.ads.internal.client.zzm zzmVar, zzccp zzccpVar) {
        m35584EcrQTnpuWeUzy(zzmVar, zzccpVar, 3);
    }

    /* JADX INFO: renamed from: 㿭g㒺wᇨá㟛GჭP㧪DᣴjᤔÇウt㴳â㲶ÛᨩfᎥÁᰜà㐁Zᖝè㓓Ù㸱sይNẤJḾÀㆮð㦴Mṗéᩀúᔩlⵢþ, reason: contains not printable characters */
    public final void m35588gwGPDjtfZsNJMl(zzfsy zzfsyVar) {
        this.f39255EcrQTnpuWeUz.m35565lCixm(zzfsyVar);
    }
}
