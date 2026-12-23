package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.ads.AdFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfqg implements Runnable {

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public Future f39744lCixm;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public String f39745VOXoBRSAa;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public com.google.android.gms.ads.internal.client.zze f39747zyhKqkFVO;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final zzfqj f39749EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public String f39750LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public zzfkp f39751jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final List f39752hKqkFVOX = new ArrayList();

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public int f39748ZsNJMlCixm = 2;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public zzfql f39746RSAaY = zzfql.SCAR_REQUEST_TYPE_UNSPECIFIED;

    public zzfqg(zzfqj zzfqjVar) {
        this.f39749EcrQTnpuWeUz = zzfqjVar;
    }

    @Override // java.lang.Runnable
    public final synchronized void run() {
        m35993puWeUzyhK();
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final synchronized zzfqg m35989EcrQTnpuWeUzy(ArrayList arrayList) {
        try {
            if (((Boolean) zzbkj.f30502ixm.m31482oBRSAaY()).booleanValue()) {
                if (arrayList.contains("banner") || arrayList.contains(AdFormat.BANNER.name())) {
                    this.f39748ZsNJMlCixm = 3;
                } else if (arrayList.contains("interstitial") || arrayList.contains(AdFormat.INTERSTITIAL.name())) {
                    this.f39748ZsNJMlCixm = 4;
                } else if (arrayList.contains("native") || arrayList.contains(AdFormat.NATIVE.name())) {
                    this.f39748ZsNJMlCixm = 8;
                } else if (arrayList.contains("rewarded") || arrayList.contains(AdFormat.REWARDED.name())) {
                    this.f39748ZsNJMlCixm = 5;
                } else if (arrayList.contains("app_open_ad")) {
                    this.f39748ZsNJMlCixm = 7;
                } else if (arrayList.contains("rewarded_interstitial") || arrayList.contains(AdFormat.REWARDED_INTERSTITIAL.name())) {
                    this.f39748ZsNJMlCixm = 6;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final synchronized zzfqg m35990RSAaYb(Bundle bundle) {
        if (((Boolean) zzbkj.f30502ixm.m31482oBRSAaY()).booleanValue()) {
            this.f39746RSAaY = com.google.android.gms.ads.nonagon.signalgeneration.zzv.m27728RSAaYb(bundle);
        }
        return this;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final synchronized zzfqg m35991lCixm(int i) {
        if (((Boolean) zzbkj.f30502ixm.m31482oBRSAaY()).booleanValue()) {
            this.f39748ZsNJMlCixm = i;
        }
        return this;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final synchronized zzfqg m35992ixm(String str) {
        if (((Boolean) zzbkj.f30502ixm.m31482oBRSAaY()).booleanValue() && zzfqf.m35985zyhKqkFVOX(str)) {
            this.f39745VOXoBRSAa = str;
        }
        return this;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final synchronized void m35993puWeUzyhK() {
        try {
            if (((Boolean) zzbkj.f30502ixm.m31482oBRSAaY()).booleanValue()) {
                Future future = this.f39744lCixm;
                if (future != null) {
                    future.cancel(false);
                }
                List<zzfpw> list = this.f39752hKqkFVOX;
                for (zzfpw zzfpwVar : list) {
                    int i = this.f39748ZsNJMlCixm;
                    if (i != 2) {
                        zzfpwVar.mo35932qkFVOXoBRSAaY(i);
                    }
                    if (!TextUtils.isEmpty(this.f39745VOXoBRSAa)) {
                        zzfpwVar.mo35925sNJMlCixm(this.f39745VOXoBRSAa);
                    }
                    if (!TextUtils.isEmpty(this.f39750LdHgwGPDjtfZsNJM) && !zzfpwVar.mo35924lCixm()) {
                        zzfpwVar.mo35928YbLdHgwG(this.f39750LdHgwGPDjtfZsNJM);
                    }
                    zzfkp zzfkpVar = this.f39751jtfZsNJMlC;
                    if (zzfkpVar != null) {
                        zzfpwVar.mo35923RSAaYb(zzfkpVar);
                    } else {
                        com.google.android.gms.ads.internal.client.zze zzeVar = this.f39747zyhKqkFVO;
                        if (zzeVar != null) {
                            zzfpwVar.mo35933oBRSAaY(zzeVar);
                        }
                    }
                    zzfpwVar.mo35931jtfZsNJMlC(this.f39746RSAaY);
                    this.f39749EcrQTnpuWeUz.m36000EcrQTnpuWeUzy(zzfpwVar.mo35926qkFVOXoB());
                }
                list.clear();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final synchronized zzfqg m35994zyhKqkFVOX(zzfpw zzfpwVar) {
        try {
            if (((Boolean) zzbkj.f30502ixm.m31482oBRSAaY()).booleanValue()) {
                List list = this.f39752hKqkFVOX;
                zzfpwVar.zzc();
                list.add(zzfpwVar);
                Future future = this.f39744lCixm;
                if (future != null) {
                    future.cancel(false);
                }
                this.f39744lCixm = zzcfr.f31538RSAaYb.schedule(this, ((Integer) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29934ZsNJMlC)).intValue(), TimeUnit.MILLISECONDS);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final synchronized zzfqg m35995jtfZsNJMlC(com.google.android.gms.ads.internal.client.zze zzeVar) {
        if (((Boolean) zzbkj.f30502ixm.m31482oBRSAaY()).booleanValue()) {
            this.f39747zyhKqkFVO = zzeVar;
        }
        return this;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final synchronized zzfqg m35996qkFVOXoBRSAaY(String str) {
        if (((Boolean) zzbkj.f30502ixm.m31482oBRSAaY()).booleanValue()) {
            this.f39750LdHgwGPDjtfZsNJM = str;
        }
        return this;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final synchronized zzfqg m35997oBRSAaY(zzfkp zzfkpVar) {
        if (((Boolean) zzbkj.f30502ixm.m31482oBRSAaY()).booleanValue()) {
            this.f39751jtfZsNJMlC = zzfkpVar;
        }
        return this;
    }
}
