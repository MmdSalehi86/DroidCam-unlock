package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfkc extends zzcbr {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final zzfkr f39271VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public zzdvm f39272RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final zzfjj f39273EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public boolean f39274LdHgwGPDjtfZsNJM = false;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final zzfjs f39275hKqkFVOX;

    public zzfkc(zzfjs zzfjsVar, zzfjj zzfjjVar, zzfkr zzfkrVar) {
        this.f39275hKqkFVOX = zzfjsVar;
        this.f39273EcrQTnpuWeUz = zzfjjVar;
        this.f39271VOXoBRSAa = zzfkrVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcbs
    public final synchronized void zzc() {
        mo32097qkFVOXoBRSAaY(null);
    }

    @Override // com.google.android.gms.internal.ads.zzcbs
    /* JADX INFO: renamed from: ჷÄⷁïᙶÝ㡺hᖩôὄK㠵ÏᐜÂ㔸qᎧÍ㿇k㦒FᛛVᓒçᣜOᑴÕ㮜Ø㨁XᢓÞእöᲣÒᤑäញo㞋Bⰸíⵖü㻤ÎㅌÔዞýᕳR㸟S㯹A㑵Ñ */
    public final void mo32086x2c73e2ee(zzcbq zzcbqVar) {
        Preconditions.m28490jtfZsNJMlC("#008 Must be called on the main UI thread.: setRewardedAdSkuListener");
        this.f39273EcrQTnpuWeUz.m35571Cixm(zzcbqVar);
    }

    @Override // com.google.android.gms.internal.ads.zzcbs
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final void mo32087RSAaYb() {
        mo32095npuWeUzy(null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0042, code lost:
    
        if (((java.lang.Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(com.google.android.gms.internal.ads.zzbiq.f29971eUzyh)).booleanValue() == false) goto L18;
     */
    @Override // com.google.android.gms.internal.ads.zzcbs
    /* JADX INFO: renamed from: ᓡÎ㦻Ôᔮý㿋R㛔SㄞAᖙÑ㴎aゼêᏹã㟢æ㹫YᐫÐₘbᶫÓ㳣Lᶼd㭁H㞶ì */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void mo32088RSAaYbLdH(zzcbw zzcbwVar) {
        Preconditions.m28490jtfZsNJMlC("loadAd must be called on the main UI thread.");
        String str = zzcbwVar.f31320EcrQTnpuWeUz;
        String str2 = (String) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29725oBRSAaYbLdHg);
        if (str2 != null && str != null) {
            try {
                if (!Pattern.matches(str2, str)) {
                }
            } catch (RuntimeException e) {
                com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32265fZsNJMl(e, "NonagonUtil.isPatternMatched");
            }
            return;
        }
        if (m35592XoBRSAaYbLdHgw()) {
        }
        zzfjl zzfjlVar = new zzfjl(null);
        this.f39272RSAaY = null;
        zzfjs zzfjsVar = this.f39275hKqkFVOX;
        zzfjsVar.m35575fZsNJMl(1);
        zzfjsVar.mo35215zyhKqkFVOX(zzcbwVar.f31321hKqkFVOX, zzcbwVar.f31320EcrQTnpuWeUz, zzfjlVar, new zzfka(this));
    }

    @Override // com.google.android.gms.internal.ads.zzcbs
    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ */
    public final Bundle mo32089EcrQTnpuWeU() {
        Preconditions.m28490jtfZsNJMlC("getAdMetadata can only be called from the UI thread.");
        zzdvm zzdvmVar = this.f39272RSAaY;
        return zzdvmVar != null ? zzdvmVar.m34295zyhKqkFVOX() : new Bundle();
    }

    @Override // com.google.android.gms.internal.ads.zzcbs
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public final synchronized String mo32090lCixm() {
        zzdvm zzdvmVar = this.f39272RSAaY;
        if (zzdvmVar == null || zzdvmVar.m33410RSAaYb() == null) {
            return null;
        }
        return zzdvmVar.m33410RSAaYb().mo26711ixm();
    }

    @Override // com.google.android.gms.internal.ads.zzcbs
    /* JADX INFO: renamed from: ᣵtㄨâ㡄Û㼞f㡟Á㹈à㥤ZァèᅛÙ㵉sᒝNᵩJ㺫À */
    public final synchronized void mo32091tfZsNJ(String str) {
        Preconditions.m28490jtfZsNJMlC("setUserId must be called on the main UI thread.");
        this.f39271VOXoBRSAa.f39411zyhKqkFVOX = str;
    }

    @Override // com.google.android.gms.internal.ads.zzcbs
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP */
    public final boolean mo32092RSAaYbLdHgwGP() {
        zzdvm zzdvmVar = this.f39272RSAaY;
        return zzdvmVar != null && zzdvmVar.m34290EcrQTnpuWeU();
    }

    /* JADX INFO: renamed from: ⅹÔ㟕ýᛑRᾷSᛰA㵨Ñ㖃aᘯê㤩ãᇛæᜂY㵄Ð, reason: contains not printable characters */
    public final /* synthetic */ void m35590RSAaY(zzdvm zzdvmVar) {
        this.f39272RSAaY = zzdvmVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcbs
    /* JADX INFO: renamed from: ⰎHᯙìᐉg㼑w㲅áᾞGᬰPᇵDΩjᒾÇ㹵tⲗâᡚÛ㣷f */
    public final synchronized void mo32093HgwGPDjtf(String str) {
        Preconditions.m28490jtfZsNJMlC("#008 Must be called on the main UI thread.: setCustomData");
        this.f39271VOXoBRSAa.f39410EcrQTnpuWeUzy = str;
    }

    @Override // com.google.android.gms.internal.ads.zzcbs
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final boolean mo32094ixm() {
        Preconditions.m28490jtfZsNJMlC("isLoaded must be called on the main UI thread.");
        return m35592XoBRSAaYbLdHgw();
    }

    /* JADX INFO: renamed from: 々hờô㷂KṣÏ㭳Â㕯qⲨÍㅝk㯦F㷚V㟂ç㳟O㗵Õ㞱Ø㑋X㱈ÞⳠö㠰Òᥘäᾒo㢓BᕂíㅐüᘕÎ㼋Ôᣎý㓶RᛉS, reason: contains not printable characters */
    public final /* synthetic */ zzfkr m35591hKqkFVOXoBRS() {
        return this.f39271VOXoBRSAa;
    }

    /* JADX INFO: renamed from: 㒿Ø㻟X㱣Þ㼛ö㐗Òዏä㓥oᢲBᄔí㚳ü㧑Î㪯Ôᓁý㥮RᇚS㙾AⵔÑᖤa㙬êᕪã㤦æᑝYᯘÐቍbⰝÓᆭLスdᒘHῧìℏgㄠwⳂá, reason: contains not printable characters */
    public final synchronized boolean m35592XoBRSAaYbLdHgw() {
        zzdvm zzdvmVar = this.f39272RSAaY;
        return (zzdvmVar == null || zzdvmVar.m34291RSAaYbLdHgwGP()) ? false : true;
    }

    @Override // com.google.android.gms.internal.ads.zzcbs
    /* JADX INFO: renamed from: 㖏nㅋÌᆺpᮓu㦵WᗴõᚤeᐤU㜵ÈᥕÉᤕÚᖒz㰩ûᵅy㸤ÅᓱÃ */
    public final synchronized void mo32095npuWeUzy(IObjectWrapper iObjectWrapper) {
        Preconditions.m28490jtfZsNJMlC("pause must be called on the main UI thread.");
        if (this.f39272RSAaY != null) {
            this.f39272RSAaY.m33414ixm().m33616GPDjtfZsNJ(iObjectWrapper == null ? null : (Context) ObjectWrapper.m28859DjtfZsNJ(iObjectWrapper));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcbs
    /* JADX INFO: renamed from: 㗱eကUⴄÈ㾘É㙄Ú㩃z㨚ûᥣyሽÅᚯÃ㙓ÄᇡïᚦÝჹhፋô㐧K㹾Ï㓽Â㺏qᶶÍ㷫k㖭FጐVⲝçᖢO㖖ÕⰙØፀXቌÞ㛎ö㫸Ò㳠ä㬡oᥩB㳹í */
    public final synchronized void mo32096xf6a01a9e(boolean z) {
        Preconditions.m28490jtfZsNJMlC("setImmersiveMode must be called on the main UI thread.");
        this.f39274LdHgwGPDjtfZsNJM = z;
    }

    @Override // com.google.android.gms.internal.ads.zzcbs
    /* JADX INFO: renamed from: 㗿ÏᯚÂᇞq㻢ÍὶkᱨF㩍V㞎çⱼO㴀Õ㗾ØᦏXᅀÞⵓöㅸÒ㬟äₙoቘBḸíᅉüከÎⴽÔ㣕ý㠠R㵆SሁAᖣÑᲱaᥢêᚗã㡋æⷓY */
    public final synchronized void mo32097qkFVOXoBRSAaY(IObjectWrapper iObjectWrapper) {
        try {
            Preconditions.m28490jtfZsNJMlC("showAd must be called on the main UI thread.");
            if (this.f39272RSAaY != null) {
                Activity activity = null;
                if (iObjectWrapper != null) {
                    Object objM28859DjtfZsNJ = ObjectWrapper.m28859DjtfZsNJ(iObjectWrapper);
                    if (objM28859DjtfZsNJ instanceof Activity) {
                        activity = (Activity) objM28859DjtfZsNJ;
                    }
                }
                this.f39272RSAaY.m34292YbLdHgwGPDjtfZsN(this.f39274LdHgwGPDjtfZsNJM, activity);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcbs
    /* JADX INFO: renamed from: 㠠Î㵆ÔሁýᖣRᲱSᥢAᚗÑ㡋aⷓê㥫ã㕬æ㻻Y㺗ÐくbᇮÓとL㣤d㞄H */
    public final void mo32098RSAaYbLdH(zzcbv zzcbvVar) {
        Preconditions.m28490jtfZsNJMlC("setRewardedVideoAdListener can only be called from the UI thread.");
        this.f39273EcrQTnpuWeUz.m35572hKqkFVOX(zzcbvVar);
    }

    @Override // com.google.android.gms.internal.ads.zzcbs
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public final void mo32099jtfZsNJMlC() {
        mo32102fZsNJMl(null);
    }

    @Override // com.google.android.gms.internal.ads.zzcbs
    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ */
    public final synchronized com.google.android.gms.ads.internal.client.zzdx mo32100zyhKqkFVOX() {
        zzdvm zzdvmVar;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29930aYbLdHgw)).booleanValue() && (zzdvmVar = this.f39272RSAaY) != null) {
            return zzdvmVar.m33410RSAaYb();
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzcbs
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public final void mo32101oBRSAaY() {
        mo32103oBRSAaYb(null);
    }

    @Override // com.google.android.gms.internal.ads.zzcbs
    /* JADX INFO: renamed from: 㸣Û㨜f㽢Á㧂àụZ㴆èᓌÙ㗉s㡷NᲸJ㓟À㣰ð㾷Mㅛé㦄ú㑊l㼰þᴼù */
    public final synchronized void mo32102fZsNJMl(IObjectWrapper iObjectWrapper) {
        Preconditions.m28490jtfZsNJMlC("destroy must be called on the main UI thread.");
        Context context = null;
        this.f39273EcrQTnpuWeUz.m35566EcrQTnpuWeU(null);
        if (this.f39272RSAaY != null) {
            if (iObjectWrapper != null) {
                context = (Context) ObjectWrapper.m28859DjtfZsNJ(iObjectWrapper);
            }
            this.f39272RSAaY.m33414ixm().m33617fZsNJMlCixm(context);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcbs
    /* JADX INFO: renamed from: 㺴o㑼Bᙌíᇤü㿰Î㕗ÔὌýᖨRᨓSニAᾕÑ㓷aᙬêᙽã㣦æ㚋YỼÐᲬb */
    public final synchronized void mo32103oBRSAaYb(IObjectWrapper iObjectWrapper) {
        Preconditions.m28490jtfZsNJMlC("resume must be called on the main UI thread.");
        if (this.f39272RSAaY != null) {
            this.f39272RSAaY.m33414ixm().m33618hKqkFVOX(iObjectWrapper == null ? null : (Context) ObjectWrapper.m28859DjtfZsNJ(iObjectWrapper));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcbs
    /* JADX INFO: renamed from: 㾦ª㷜ºኾEᰘcᇔrởîቪQᆶøᬥT㪞nㆍÌያpჯu㔎Wᔤõᥤe㬑UᮋÈ㼍É㯱ÚᚿzḠû㲬yⅹÅ㟕ÃᛑÄᾷïᛰÝ㵨h㖃ôᘯK */
    public final void mo32104EcrQTnpuWeUzyhK(com.google.android.gms.ads.internal.client.zzby zzbyVar) {
        Preconditions.m28490jtfZsNJMlC("setAdMetadataListener can only be called from the UI thread.");
        if (zzbyVar == null) {
            this.f39273EcrQTnpuWeUz.m35566EcrQTnpuWeU(null);
        } else {
            this.f39273EcrQTnpuWeUz.m35566EcrQTnpuWeU(new zzfkb(this, zzbyVar));
        }
    }

    /* JADX INFO: renamed from: 㿭g㒺wᇨá㟛GჭP㧪DᣴjᤔÇウt㴳â㲶ÛᨩfᎥÁᰜà㐁Zᖝè㓓Ù㸱sይNẤJḾÀㆮð㦴Mṗéᩀúᔩlⵢþ, reason: contains not printable characters */
    public final /* synthetic */ zzdvm m35593gwGPDjtfZsNJMl() {
        return this.f39272RSAaY;
    }
}
