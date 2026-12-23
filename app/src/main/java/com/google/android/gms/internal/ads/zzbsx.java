package com.google.android.gms.internal.ads;

import android.content.Context;
import com.dev47apps.obsdroidcam.AbstractC1287uF;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.common.util.Predicate;
import com.inmobi.ads.listeners.MDga.pMSxj;
import java.util.Map;
import java.util.Objects;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbsx implements zzbsp, zzbsn {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public zzcku f30856hKqkFVOX;

    public zzbsx(Context context, VersionInfoParcel versionInfoParcel, zzbap zzbapVar, com.google.android.gms.ads.internal.zza zzaVar) throws zzclj {
        com.google.android.gms.ads.internal.zzt.m27408puWeUzyhK();
        zzcku zzckuVarM32791zyhKqkFVOX = zzclk.m32791zyhKqkFVOX(context, zzcne.m32848EcrQTnpuWeUzy(), "", false, false, null, null, versionInfoParcel, null, null, null, zzbhp.m31075zyhKqkFVOX(), null, null, null, null, null);
        this.f30856hKqkFVOX = zzckuVarM32791zyhKqkFVOX;
        zzckuVarM32791zyhKqkFVOX.mo32711ixm().setWillNotDraw(true);
    }

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public static final void m31720OXoBRSAa(Runnable runnable) {
        com.google.android.gms.ads.internal.client.zzay.m26560zyhKqkFVOX();
        if (com.google.android.gms.ads.internal.util.client.zzf.m26992EcrQTnpuWeUzy()) {
            com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("runOnUiThread > the UI thread is the main thread, the runnable will be run now");
            runnable.run();
        } else {
            com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("runOnUiThread > the UI thread is not the main thread, the runnable will be added to the message queue");
            if (com.google.android.gms.ads.internal.util.zzs.f24569DjtfZs.post(runnable)) {
                return;
            }
            com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("runOnUiThread > the runnable could not be placed to the message queue");
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final /* synthetic */ void m31721RSAaYb(String str) {
        zzcku zzckuVar = this.f30856hKqkFVOX;
        if (zzckuVar != null) {
            zzckuVar.mo31708EcrQTnpuWeUzy(str);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbsp
    /* JADX INFO: renamed from: ᑭÅᄑÃᗢÄᘽïₖÝⲇh㔗ô㧯K㯋Ï㩣Âᥞq㜠Í㣒kᇑF㖌V㼐çᔑOᣑÕᆚØᰉXỖÞ㓠ö㫤ÒỹäẋoᠬBጚíᐁüᗤÎ㠯Ôᝏý㐐RዷS */
    public final void mo31711x30d4d93a(final String str) {
        com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("loadHtmlWrapper on adWebView from path: ".concat(String.valueOf(str)));
        m31720OXoBRSAa(new Runnable() { // from class: com.google.android.gms.internal.ads.zzbsu
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f30852hKqkFVOX.m31723zyhKqkFVO(str);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzbsp
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
    public final boolean mo31712fZsNJMl() {
        zzcku zzckuVar = this.f30856hKqkFVOX;
        return zzckuVar == null || zzckuVar.mo32685OXoBRS();
    }

    @Override // com.google.android.gms.internal.ads.zzbtv
    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final void mo31722EcrQTnpuWeU(String str, zzbpq zzbpqVar) {
        zzcku zzckuVar = this.f30856hKqkFVOX;
        if (zzckuVar != null) {
            zzckuVar.mo32714HgwGPDjtfZsNJMl(str, new zzbsq(this, zzbpqVar));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbsp
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public final zzbtw mo31713lCixm() {
        return new zzbtw(this);
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final /* synthetic */ void m31723zyhKqkFVO(String str) {
        zzcku zzckuVar = this.f30856hKqkFVOX;
        if (zzckuVar != null) {
            zzckuVar.loadUrl(str);
        }
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public final /* synthetic */ void m31724lCixm(String str) {
        zzcku zzckuVar = this.f30856hKqkFVOX;
        if (zzckuVar != null) {
            zzckuVar.loadData(str, "text/html", "UTF-8");
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbsm
    /* JADX INFO: renamed from: ḙØ㴮X㣙Þኦö㔢Ò㭲äᅕoᑬBᘼíድü㮽ÎዑÔⴟý㯴RᴛS㘬AㄽÑ㬆aⴧêᯎã㪃æ㑂YᄵÐㄟbፘÓ㪜L㜚dⰗH */
    public /* synthetic */ void mo31706XoBRSAaYbLdH(String str, Map map) {
        AbstractC1287uF.m21580RSAaYb(this, str, map);
    }

    @Override // com.google.android.gms.internal.ads.zzbsp
    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾 */
    public final void mo31714ixm(String str) {
        com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("loadJavascript on adWebView from path: ".concat(String.valueOf(str)));
        final String str2 = String.format("<!DOCTYPE html><html><head><script src=\"%s\"></script></head><body></body></html>", str);
        m31720OXoBRSAa(new Runnable() { // from class: com.google.android.gms.internal.ads.zzbss
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f30848hKqkFVOX.m31726zyhKqkFVOX(str2);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzbsy
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public /* synthetic */ void mo31725ixm(String str, JSONObject jSONObject) {
        AbstractC1287uF.m21582zyhKqkFVOX(this, str, jSONObject);
    }

    @Override // com.google.android.gms.internal.ads.zzbsp
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public final void mo31715puWeUzyhK() {
        zzcku zzckuVar = this.f30856hKqkFVOX;
        if (zzckuVar != null) {
            zzckuVar.destroy();
            this.f30856hKqkFVOX = null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbsm
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public /* synthetic */ void mo31707zyhKqkFVOX(String str, JSONObject jSONObject) {
        AbstractC1287uF.m21581ixm(this, str, jSONObject);
    }

    @Override // com.google.android.gms.internal.ads.zzbsp
    /* JADX INFO: renamed from: 㢺ëᑧ㻪ጛểᴰⳤ㘺㿖ᮛᇯㆯ㣚ᑁⅲᩆ */
    public final void mo31716(final zzbso zzbsoVar) {
        zzcku zzckuVar = this.f30856hKqkFVOX;
        if (zzckuVar != null) {
            zzcms zzcmsVarMo32722tfZsNJMlCixm = zzckuVar.mo32722tfZsNJMlCixm();
            Objects.requireNonNull(zzbsoVar);
            zzcmsVarMo32722tfZsNJMlCixm.mo32771sNJMlC(new zzcmr() { // from class: com.google.android.gms.internal.ads.zzbsr
                @Override // com.google.android.gms.internal.ads.zzcmr
                /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
                public final /* synthetic */ void mo31719zyhKqkFVOX() {
                    zzbsoVar.mo31710zyhKqkFVOX();
                }
            });
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbsy
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public /* synthetic */ void mo31709qkFVOXoBRSAaY(String str, String str2) {
        AbstractC1287uF.m21579EcrQTnpuWeUzy(this, str, str2);
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final /* synthetic */ void m31726zyhKqkFVOX(String str) {
        zzcku zzckuVar = this.f30856hKqkFVOX;
        if (zzckuVar != null) {
            zzckuVar.loadData(str, "text/html", "UTF-8");
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbtv
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void mo31727oBRSAaY(String str, final zzbpq zzbpqVar) {
        zzcku zzckuVar = this.f30856hKqkFVOX;
        if (zzckuVar != null) {
            zzckuVar.mo32684xb6ca75cb(str, new Predicate() { // from class: com.google.android.gms.internal.ads.zzbsv
                @Override // com.google.android.gms.common.util.Predicate
                public final /* synthetic */ boolean apply(Object obj) {
                    zzbpq zzbpqVar2 = (zzbpq) obj;
                    if (zzbpqVar2 instanceof zzbsq) {
                        return ((zzbsq) zzbpqVar2).m31718EcrQTnpuWeUzy().equals(zzbpqVar);
                    }
                    return false;
                }
            });
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbsp
    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ */
    public final void mo31717Cixm(final String str) {
        com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("loadHtml on adWebView from html");
        m31720OXoBRSAa(new Runnable() { // from class: com.google.android.gms.internal.ads.zzbst
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f30850hKqkFVOX.m31724lCixm(str);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzbsy
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final void mo31708EcrQTnpuWeUzy(final String str) {
        com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN(pMSxj.ruOqMXsPEekY);
        m31720OXoBRSAa(new Runnable() { // from class: com.google.android.gms.internal.ads.zzbsw
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f30855hKqkFVOX.m31721RSAaYb(str);
            }
        });
    }
}
