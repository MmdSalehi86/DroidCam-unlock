package com.google.android.gms.ads.internal.overlay;

import android.content.Context;
import android.text.TextUtils;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.internal.ads.zzbiq;
import com.google.android.gms.internal.ads.zzcfr;
import com.google.android.gms.internal.ads.zzcku;
import com.google.android.gms.internal.ads.zzgqx;
import com.google.android.gms.internal.ads.zzgqy;
import com.google.android.gms.internal.ads.zzgqz;
import com.google.android.gms.internal.ads.zzgra;
import com.google.android.gms.internal.ads.zzgrt;
import com.google.android.gms.internal.ads.zzgrv;
import com.google.android.gms.internal.ads.zzgrw;
import com.google.android.gms.internal.ads.zzgrx;
import com.google.android.gms.internal.ads.zzgry;
import com.google.android.gms.internal.ads.zzgsl;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zzz {

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public zzgrw f24334jtfZsNJMlC;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public zzcku f24332ixm = null;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public boolean f24335oBRSAaY = false;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public String f24333zyhKqkFVOX = null;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public zzgqz f24331RSAaYb = null;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public String f24330EcrQTnpuWeUzy = null;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final synchronized boolean m26976EcrQTnpuWeUzy(Context context) {
        if (!zzgsl.m37346zyhKqkFVOX(context)) {
            return false;
        }
        try {
            this.f24331RSAaYb = zzgra.m37310zyhKqkFVOX(context);
        } catch (NullPointerException e) {
            com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("Error connecting LMD Overlay service");
            com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32265fZsNJMl(e, "LastMileDeliveryOverlay.bindLastMileDeliveryService");
        }
        if (this.f24331RSAaYb == null) {
            this.f24335oBRSAaY = false;
            return false;
        }
        m26977DjtfZs();
        this.f24335oBRSAaY = true;
        return true;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final void m26977DjtfZs() {
        if (this.f24334jtfZsNJMlC == null) {
            this.f24334jtfZsNJMlC = new zzx(this);
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m26978RSAaYb() {
        zzgqz zzgqzVar;
        if (!this.f24335oBRSAaY || (zzgqzVar = this.f24331RSAaYb) == null) {
            com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("LastMileDelivery not connected");
        } else {
            zzgqzVar.mo37309zyhKqkFVOX(m26981qkFVOXoB(), this.f24334jtfZsNJMlC);
            m26983puWeUzyhK("onLMDOverlayExpand");
        }
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final void m26979fZsNJMl(zzgrv zzgrvVar) {
        if (!TextUtils.isEmpty(zzgrvVar.mo37297EcrQTnpuWeUzy())) {
            if (!((Boolean) zzba.m26568ixm().m31377RSAaYb(zzbiq.f29638eUzyhKqkFVOX)).booleanValue()) {
                this.f24333zyhKqkFVOX = zzgrvVar.mo37297EcrQTnpuWeUzy();
            }
        }
        switch (zzgrvVar.mo37299zyhKqkFVOX()) {
            case 8152:
                m26983puWeUzyhK("onLMDOverlayOpened");
                break;
            case 8153:
                m26983puWeUzyhK("onLMDOverlayClicked");
                break;
            case 8155:
                m26983puWeUzyhK("onLMDOverlayClose");
                break;
            case 8157:
                this.f24333zyhKqkFVOX = null;
                this.f24330EcrQTnpuWeUzy = null;
                this.f24335oBRSAaY = false;
                break;
            case 8160:
            case 8161:
            case 8162:
                HashMap map = new HashMap();
                map.put("error", String.valueOf(zzgrvVar.mo37299zyhKqkFVOX()));
                m26980lCixm("onLMDOverlayFailedToOpen", map);
                break;
        }
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final void m26980lCixm(final String str, final Map map) {
        zzcfr.f31542jtfZsNJMlC.execute(new Runnable() { // from class: com.google.android.gms.ads.internal.overlay.zzy
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f24329hKqkFVOX.m26985YbLdHgwGPDjtfZsN(str, map);
            }
        });
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final zzgry m26981qkFVOXoB() {
        zzgrx zzgrxVarM37324ixm = zzgry.m37324ixm();
        if (!((Boolean) zzba.m26568ixm().m31377RSAaYb(zzbiq.f29638eUzyhKqkFVOX)).booleanValue() || TextUtils.isEmpty(this.f24330EcrQTnpuWeUzy)) {
            String str = this.f24333zyhKqkFVOX;
            if (str != null) {
                zzgrxVarM37324ixm.mo37302zyhKqkFVOX(str);
            } else {
                m26987qkFVOXoBRSAaY("Missing session token and/or appId", "onLMDupdate");
            }
        } else {
            zzgrxVarM37324ixm.mo37300EcrQTnpuWeUzy(this.f24330EcrQTnpuWeUzy);
        }
        return zzgrxVarM37324ixm.mo37301ixm();
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m26982ixm(zzcku zzckuVar, zzgrt zzgrtVar) {
        if (zzckuVar == null) {
            m26987qkFVOXoBRSAaY("adWebview missing", "onLMDShow");
            return;
        }
        this.f24332ixm = zzckuVar;
        if (!this.f24335oBRSAaY && !m26976EcrQTnpuWeUzy(zzckuVar.getContext())) {
            m26987qkFVOXoBRSAaY("LMDOverlay not bound", "on_play_store_bind");
            return;
        }
        if (((Boolean) zzba.m26568ixm().m31377RSAaYb(zzbiq.f29638eUzyhKqkFVOX)).booleanValue()) {
            this.f24330EcrQTnpuWeUzy = zzgrtVar.mo37282EcrQTnpuWeUzy();
        }
        m26977DjtfZs();
        zzgqz zzgqzVar = this.f24331RSAaYb;
        if (zzgqzVar != null) {
            zzgqzVar.mo37307RSAaYb(zzgrtVar, this.f24334jtfZsNJMlC);
        }
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final void m26983puWeUzyhK(String str) {
        m26980lCixm(str, new HashMap());
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final synchronized void m26984zyhKqkFVOX(zzcku zzckuVar, Context context) {
        this.f24332ixm = zzckuVar;
        if (!m26976EcrQTnpuWeUzy(context)) {
            m26987qkFVOXoBRSAaY("Unable to bind", "on_play_store_bind");
            return;
        }
        HashMap map = new HashMap();
        map.put("action", "fetch_completed");
        m26980lCixm("on_play_store_bind", map);
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final /* synthetic */ void m26985YbLdHgwGPDjtfZsN(String str, Map map) {
        zzcku zzckuVar = this.f24332ixm;
        if (zzckuVar != null) {
            zzckuVar.mo31706XoBRSAaYbLdH(str, map);
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final void m26986jtfZsNJMlC() {
        zzgqz zzgqzVar;
        if (!this.f24335oBRSAaY || (zzgqzVar = this.f24331RSAaYb) == null) {
            com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("LastMileDelivery not connected");
            return;
        }
        zzgqx zzgqxVarM37305ixm = zzgqy.m37305ixm();
        if (!((Boolean) zzba.m26568ixm().m31377RSAaYb(zzbiq.f29638eUzyhKqkFVOX)).booleanValue() || TextUtils.isEmpty(this.f24330EcrQTnpuWeUzy)) {
            String str = this.f24333zyhKqkFVOX;
            if (str != null) {
                zzgqxVarM37305ixm.mo37270zyhKqkFVOX(str);
            } else {
                m26987qkFVOXoBRSAaY("Missing session token and/or appId", "onLMDupdate");
            }
        } else {
            zzgqxVarM37305ixm.mo37268EcrQTnpuWeUzy(this.f24330EcrQTnpuWeUzy);
        }
        zzgqzVar.mo37306EcrQTnpuWeUzy(zzgqxVarM37305ixm.mo37269ixm(), this.f24334jtfZsNJMlC);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void m26987qkFVOXoBRSAaY(String str, String str2) {
        com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN(str);
        if (this.f24332ixm != null) {
            HashMap map = new HashMap();
            map.put("message", str);
            map.put("action", str2);
            m26980lCixm("onError", map);
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void m26988oBRSAaY() {
        zzgqz zzgqzVar;
        if (!this.f24335oBRSAaY || (zzgqzVar = this.f24331RSAaYb) == null) {
            com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("LastMileDelivery not connected");
        } else {
            zzgqzVar.mo37308ixm(m26981qkFVOXoB(), this.f24334jtfZsNJMlC);
            m26983puWeUzyhK("onLMDOverlayCollapse");
        }
    }
}
