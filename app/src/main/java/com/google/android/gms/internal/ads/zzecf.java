package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.text.TextUtils;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class zzecf implements zzdcu, zzdfx, zzdej {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final String f36983VOXoBRSAa;

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public JSONObject f36985XoBRSAaYbLdHgw;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public com.google.android.gms.ads.internal.client.zze f36986zyhKqkFVO;

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public boolean f36987eUzyhK;

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public boolean f36989OXoBRSAa;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public JSONObject f36990Cixm;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final String f36991EcrQTnpuWeUz;

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public boolean f36992YbLdHgw;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public zzdck f36994jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final zzecr f36995hKqkFVOX;

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public String f36981lCixm = "";

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public String f36988ZsNJMlCixm = "";

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public String f36982EcrQTnpuWeU = "";

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public int f36984RSAaY = 0;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public zzece f36993LdHgwGPDjtfZsNJM = zzece.AD_REQUESTED;

    public zzecf(zzecr zzecrVar, zzfky zzfkyVar, String str) {
        this.f36995hKqkFVOX = zzecrVar;
        this.f36983VOXoBRSAa = str;
        this.f36991EcrQTnpuWeUz = zzfkyVar.f39459qkFVOXoBRSAaY;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static JSONObject m34569qkFVOXoBRSAaY(com.google.android.gms.ads.internal.client.zze zzeVar) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("errorDomain", zzeVar.f24035VOXoBRSAa);
        jSONObject.put("errorCode", zzeVar.f24039hKqkFVOX);
        jSONObject.put("errorDescription", zzeVar.f24037EcrQTnpuWeUz);
        com.google.android.gms.ads.internal.client.zze zzeVar2 = zzeVar.f24036RSAaY;
        jSONObject.put("underlyingError", zzeVar2 == null ? null : m34569qkFVOXoBRSAaY(zzeVar2));
        return jSONObject;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final String m34570EcrQTnpuWeUzy() {
        return this.f36983VOXoBRSAa;
    }

    @Override // com.google.android.gms.internal.ads.zzdej
    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ */
    public final void mo33633lCixm(zzcxt zzcxtVar) {
        zzecr zzecrVar = this.f36995hKqkFVOX;
        if (zzecrVar.m34598ixm()) {
            this.f36994jtfZsNJMlC = zzcxtVar.m33410RSAaYb();
            this.f36993LdHgwGPDjtfZsNJM = zzece.AD_LOADED;
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29756oBRSAaYbLdHgw)).booleanValue()) {
                zzecrVar.m34587DjtfZs(this.f36991EcrQTnpuWeUz, this);
            }
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m34571RSAaYb() {
        this.f36989OXoBRSAa = true;
    }

    @Override // com.google.android.gms.internal.ads.zzdcu
    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ */
    public final void mo33219EcrQTnpuWeU(com.google.android.gms.ads.internal.client.zze zzeVar) {
        zzecr zzecrVar = this.f36995hKqkFVOX;
        if (zzecrVar.m34598ixm()) {
            this.f36993LdHgwGPDjtfZsNJM = zzece.AD_LOAD_FAILED;
            this.f36986zyhKqkFVO = zzeVar;
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29756oBRSAaYbLdHgw)).booleanValue()) {
                zzecrVar.m34587DjtfZs(this.f36991EcrQTnpuWeUz, this);
            }
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m34572ixm() {
        this.f36987eUzyhK = true;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final boolean m34573zyhKqkFVOX() {
        return this.f36993LdHgwGPDjtfZsNJM != zzece.AD_REQUESTED;
    }

    @Override // com.google.android.gms.internal.ads.zzdfx
    /* JADX INFO: renamed from: 㗿ÏᯚÂᇞq㻢ÍὶkᱨF㩍V㞎çⱼO㴀Õ㗾ØᦏXᅀÞⵓöㅸÒ㬟äₙoቘBḸíᅉüከÎⴽÔ㣕ý㠠R㵆SሁAᖣÑᲱaᥢêᚗã㡋æⷓY */
    public final void mo33387qkFVOXoBRSAaY(zzcbd zzcbdVar) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29756oBRSAaYbLdHgw)).booleanValue()) {
            return;
        }
        zzecr zzecrVar = this.f36995hKqkFVOX;
        if (zzecrVar.m34598ixm()) {
            zzecrVar.m34587DjtfZs(this.f36991EcrQTnpuWeUz, this);
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final JSONObject m34574jtfZsNJMlC(zzdck zzdckVar) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("winningAdapterClassName", zzdckVar.mo26711ixm());
        jSONObject.put("responseSecsSinceEpoch", zzdckVar.m33595gwGPDjtfZsNJMl());
        jSONObject.put("responseId", zzdckVar.mo26710RSAaYb());
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30305EcrQTnpuWeUzy)).booleanValue()) {
            String strM33592RSAaY = zzdckVar.m33592RSAaY();
            if (!TextUtils.isEmpty(strM33592RSAaY)) {
                String strValueOf = String.valueOf(strM33592RSAaY);
                int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("Bidding data: ".concat(strValueOf));
                jSONObject.put("biddingData", new JSONObject(strM33592RSAaY));
            }
        }
        if (!TextUtils.isEmpty(this.f36981lCixm)) {
            jSONObject.put("adRequestUrl", this.f36981lCixm);
        }
        if (!TextUtils.isEmpty(this.f36988ZsNJMlCixm)) {
            jSONObject.put("postBody", this.f36988ZsNJMlCixm);
        }
        if (!TextUtils.isEmpty(this.f36982EcrQTnpuWeU)) {
            jSONObject.put("adResponseBody", this.f36982EcrQTnpuWeU);
        }
        Object obj = this.f36990Cixm;
        if (obj != null) {
            jSONObject.put("adResponseHeaders", obj);
        }
        Object obj2 = this.f36985XoBRSAaYbLdHgw;
        if (obj2 != null) {
            jSONObject.put("transactionExtras", obj2);
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29797EcrQTnpuW)).booleanValue()) {
            jSONObject.put("hasExceededMemoryLimit", this.f36992YbLdHgw);
        }
        JSONArray jSONArray = new JSONArray();
        for (com.google.android.gms.ads.internal.client.zzv zzvVar : zzdckVar.mo26715oBRSAaY()) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("adapterClassName", zzvVar.f24217hKqkFVOX);
            jSONObject2.put("latencyMillis", zzvVar.f24214EcrQTnpuWeUz);
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30226HgwGPDjtf)).booleanValue()) {
                jSONObject2.put("credentials", com.google.android.gms.ads.internal.client.zzay.m26560zyhKqkFVOX().m27024hKqkFVOX(zzvVar.f24212RSAaY));
            }
            com.google.android.gms.ads.internal.client.zze zzeVar = zzvVar.f24211VOXoBRSAa;
            jSONObject2.put("error", zzeVar == null ? null : m34569qkFVOXoBRSAaY(zzeVar));
            jSONArray.put(jSONObject2);
        }
        jSONObject.put("adNetworks", jSONArray);
        return jSONObject;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final JSONObject m34575oBRSAaY() throws JSONException {
        JSONObject jSONObjectM34574jtfZsNJMlC;
        IBinder iBinder;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("state", this.f36993LdHgwGPDjtfZsNJM);
        jSONObject.put("format", zzfkf.m35603zyhKqkFVOX(this.f36984RSAaY));
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29756oBRSAaYbLdHgw)).booleanValue()) {
            jSONObject.put("isOutOfContext", this.f36987eUzyhK);
            if (this.f36987eUzyhK) {
                jSONObject.put("shown", this.f36989OXoBRSAa);
            }
        }
        zzdck zzdckVar = this.f36994jtfZsNJMlC;
        if (zzdckVar != null) {
            jSONObjectM34574jtfZsNJMlC = m34574jtfZsNJMlC(zzdckVar);
        } else {
            com.google.android.gms.ads.internal.client.zze zzeVar = this.f36986zyhKqkFVO;
            JSONObject jSONObjectM34574jtfZsNJMlC2 = null;
            if (zzeVar != null && (iBinder = zzeVar.f24038LdHgwGPDjtfZsNJM) != null) {
                zzdck zzdckVar2 = (zzdck) iBinder;
                jSONObjectM34574jtfZsNJMlC2 = m34574jtfZsNJMlC(zzdckVar2);
                if (zzdckVar2.mo26715oBRSAaY().isEmpty()) {
                    JSONArray jSONArray = new JSONArray();
                    jSONArray.put(m34569qkFVOXoBRSAaY(this.f36986zyhKqkFVO));
                    jSONObjectM34574jtfZsNJMlC2.put("errors", jSONArray);
                }
            }
            jSONObjectM34574jtfZsNJMlC = jSONObjectM34574jtfZsNJMlC2;
        }
        jSONObject.put("responseInfo", jSONObjectM34574jtfZsNJMlC);
        return jSONObject;
    }

    @Override // com.google.android.gms.internal.ads.zzdfx
    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ */
    public final void mo33388Cixm(zzfkq zzfkqVar) {
        zzecr zzecrVar = this.f36995hKqkFVOX;
        if (zzecrVar.m34598ixm()) {
            zzfkp zzfkpVar = zzfkqVar.f39408EcrQTnpuWeUzy;
            List list = zzfkpVar.f39407zyhKqkFVOX;
            if (!list.isEmpty()) {
                this.f36984RSAaY = ((zzfkf) list.get(0)).f39284EcrQTnpuWeUzy;
            }
            zzfki zzfkiVar = zzfkpVar.f39404EcrQTnpuWeUzy;
            String str = zzfkiVar.f39376DjtfZs;
            if (!TextUtils.isEmpty(str)) {
                this.f36981lCixm = str;
            }
            String str2 = zzfkiVar.f39383qkFVOXoB;
            if (!TextUtils.isEmpty(str2)) {
                this.f36988ZsNJMlCixm = str2;
            }
            JSONObject jSONObject = zzfkiVar.f39379EcrQTnpuWeU;
            if (jSONObject.length() > 0) {
                this.f36985XoBRSAaYbLdHgw = jSONObject;
            }
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29797EcrQTnpuW)).booleanValue()) {
                if (!zzecrVar.m34604zyhKq()) {
                    this.f36992YbLdHgw = true;
                    return;
                }
                String str3 = zzfkiVar.f39389zyhKq;
                if (!TextUtils.isEmpty(str3)) {
                    this.f36982EcrQTnpuWeU = str3;
                }
                JSONObject jSONObject2 = zzfkiVar.f39382RSAaYbLdHgwGP;
                if (jSONObject2.length() > 0) {
                    this.f36990Cixm = jSONObject2;
                }
                JSONObject jSONObject3 = this.f36990Cixm;
                int length = jSONObject3 != null ? jSONObject3.toString().length() : 0;
                if (!TextUtils.isEmpty(this.f36982EcrQTnpuWeU)) {
                    length += this.f36982EcrQTnpuWeU.length();
                }
                zzecrVar.m34597qkFVOXoB(length);
            }
        }
    }
}
