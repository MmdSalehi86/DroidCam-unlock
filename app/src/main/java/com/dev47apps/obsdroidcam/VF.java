package com.dev47apps.obsdroidcam;

import android.content.Context;
import com.google.android.gms.internal.play_billing.zzc;
import com.google.android.gms.internal.play_billing.zzht;
import com.google.android.gms.internal.play_billing.zzhv;
import com.google.android.gms.internal.play_billing.zzhx;
import com.google.android.gms.internal.play_billing.zzhz;
import com.google.android.gms.internal.play_billing.zzih;
import com.google.android.gms.internal.play_billing.zzio;
import com.google.android.gms.internal.play_billing.zziq;
import com.google.android.gms.internal.play_billing.zziy;
import com.google.android.gms.internal.play_billing.zzje;
import com.google.android.gms.internal.play_billing.zzjg;
import com.google.android.gms.internal.play_billing.zzjm;
import com.google.android.gms.internal.play_billing.zzjq;

/* JADX INFO: loaded from: classes.dex */
public final class VF implements QF {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public zziq f18045EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final XF f18046ixm;

    public VF(Context context, zziq zziqVar) {
        this.f18046ixm = new XF(context);
        this.f18045EcrQTnpuWeUzy = zziqVar;
    }

    @Override // com.dev47apps.obsdroidcam.QF
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final void mo18627EcrQTnpuWeUzy(zzjm zzjmVar) {
        try {
            XF xf = this.f18046ixm;
            zzje zzjeVarM44545EcrQTnpuWeU = zzjg.m44545EcrQTnpuWeU();
            zzjeVarM44545EcrQTnpuWeU.m44538lCixm(this.f18045EcrQTnpuWeUzy);
            zzjeVarM44545EcrQTnpuWeU.m44541xm(zzjmVar);
            xf.m19339zyhKqkFVOX((zzjg) zzjeVarM44545EcrQTnpuWeU.m44219DjtfZs());
        } catch (Throwable th) {
            zzc.m44000zyhKq("BillingLogger", "Unable to log.", th);
        }
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final void m19191DjtfZs(zzhv zzhvVar, zziq zziqVar) {
        if (zzhvVar == null) {
            return;
        }
        try {
            zzje zzjeVarM44545EcrQTnpuWeU = zzjg.m44545EcrQTnpuWeU();
            zzjeVarM44545EcrQTnpuWeU.m44538lCixm(zziqVar);
            zzjeVarM44545EcrQTnpuWeU.m44543zyhKqkFVOX(zzhvVar);
            this.f18046ixm.m19339zyhKqkFVOX((zzjg) zzjeVarM44545EcrQTnpuWeU.m44219DjtfZs());
        } catch (Throwable th) {
            zzc.m44000zyhKq("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // com.dev47apps.obsdroidcam.QF
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final void mo18628RSAaYb(zzhv zzhvVar, int i, long j, boolean z) {
        zziq zziqVar;
        try {
            zzio zzioVar = (zzio) this.f18045EcrQTnpuWeUzy.m44242ixm();
            zzioVar.m44506ixm(i);
            this.f18045EcrQTnpuWeUzy = (zziq) zzioVar.m44219DjtfZs();
            zzht zzhtVar = (zzht) zzhvVar.m44242ixm();
            zziy zziyVar = (zziy) zzhvVar.m44470OXoBRSAa().m44242ixm();
            zziyVar.m44533zyhKqkFVOX(z);
            zzhtVar.m44458ixm(zziyVar);
            zzhv zzhvVar2 = (zzhv) zzhtVar.m44219DjtfZs();
            if (j == 0) {
                zziqVar = this.f18045EcrQTnpuWeUzy;
            } else {
                zzio zzioVar2 = (zzio) this.f18045EcrQTnpuWeUzy.m44242ixm();
                zzioVar2.m44509xm(j);
                zziqVar = (zziq) zzioVar2.m44219DjtfZs();
            }
            m19191DjtfZs(zzhvVar2, zziqVar);
        } catch (Throwable th) {
            zzc.m44000zyhKq("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // com.dev47apps.obsdroidcam.QF
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
    public final void mo18629fZsNJMl(zzhz zzhzVar) {
        try {
            m19192qkFVOXoB(zzhzVar, this.f18045EcrQTnpuWeUzy);
        } catch (Throwable th) {
            zzc.m44000zyhKq("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // com.dev47apps.obsdroidcam.QF
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public final void mo18630lCixm(zzih zzihVar) {
        try {
            zzje zzjeVarM44545EcrQTnpuWeU = zzjg.m44545EcrQTnpuWeU();
            zzjeVarM44545EcrQTnpuWeU.m44538lCixm(this.f18045EcrQTnpuWeUzy);
            zzjeVarM44545EcrQTnpuWeU.m44540ixm(zzihVar);
            this.f18046ixm.m19339zyhKqkFVOX((zzjg) zzjeVarM44545EcrQTnpuWeU.m44219DjtfZs());
        } catch (Throwable th) {
            zzc.m44000zyhKq("BillingLogger", "Unable to log.", th);
        }
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final void m19192qkFVOXoB(zzhz zzhzVar, zziq zziqVar) {
        if (zzhzVar == null) {
            return;
        }
        try {
            zzje zzjeVarM44545EcrQTnpuWeU = zzjg.m44545EcrQTnpuWeU();
            zzjeVarM44545EcrQTnpuWeU.m44538lCixm(zziqVar);
            zzjeVarM44545EcrQTnpuWeU.m44542OXoBRSAaYbL(zzhzVar);
            this.f18046ixm.m19339zyhKqkFVOX((zzjg) zzjeVarM44545EcrQTnpuWeU.m44219DjtfZs());
        } catch (Throwable th) {
            zzc.m44000zyhKq("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // com.dev47apps.obsdroidcam.QF
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final void mo18631ixm(zzhv zzhvVar, int i, long j) {
        try {
            zzio zzioVar = (zzio) this.f18045EcrQTnpuWeUzy.m44242ixm();
            zzioVar.m44506ixm(i);
            zziq zziqVar = (zziq) zzioVar.m44219DjtfZs();
            this.f18045EcrQTnpuWeUzy = zziqVar;
            if (j != 0) {
                zzio zzioVar2 = (zzio) zziqVar.m44242ixm();
                zzioVar2.m44509xm(j);
                zziqVar = (zziq) zzioVar2.m44219DjtfZs();
            }
            m19191DjtfZs(zzhvVar, zziqVar);
        } catch (Throwable th) {
            zzc.m44000zyhKq("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // com.dev47apps.obsdroidcam.QF
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public final void mo18632puWeUzyhK(zzhz zzhzVar, int i) {
        try {
            zzio zzioVar = (zzio) this.f18045EcrQTnpuWeUzy.m44242ixm();
            zzioVar.m44506ixm(i);
            this.f18045EcrQTnpuWeUzy = (zziq) zzioVar.m44219DjtfZs();
            mo18629fZsNJMl(zzhzVar);
        } catch (Throwable th) {
            zzc.m44000zyhKq("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // com.dev47apps.obsdroidcam.QF
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo18633zyhKqkFVOX(zzhv zzhvVar, long j, boolean z) {
        zziq zziqVar;
        try {
            zzht zzhtVar = (zzht) zzhvVar.m44242ixm();
            zziy zziyVar = (zziy) zzhvVar.m44470OXoBRSAa().m44242ixm();
            zziyVar.m44533zyhKqkFVOX(z);
            zzhtVar.m44458ixm(zziyVar);
            zzhv zzhvVar2 = (zzhv) zzhtVar.m44219DjtfZs();
            if (j == 0) {
                zziqVar = this.f18045EcrQTnpuWeUzy;
            } else {
                zzio zzioVar = (zzio) this.f18045EcrQTnpuWeUzy.m44242ixm();
                zzioVar.m44509xm(j);
                zziqVar = (zziq) zzioVar.m44219DjtfZs();
            }
            m19191DjtfZs(zzhvVar2, zziqVar);
        } catch (Throwable th) {
            zzc.m44000zyhKq("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // com.dev47apps.obsdroidcam.QF
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public final void mo18634YbLdHgwGPDjtfZsN(zzhv zzhvVar) {
        try {
            m19191DjtfZs(zzhvVar, this.f18045EcrQTnpuWeUzy);
        } catch (Throwable th) {
            zzc.m44000zyhKq("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // com.dev47apps.obsdroidcam.QF
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public final void mo18635jtfZsNJMlC(zzhz zzhzVar, long j, boolean z) {
        zziq zziqVar;
        try {
            zzhx zzhxVar = (zzhx) zzhzVar.m44242ixm();
            zziy zziyVar = (zziy) zzhzVar.m44481XoBRSAaYbLdHgw().m44242ixm();
            zziyVar.m44533zyhKqkFVOX(z);
            zzhxVar.m44473OXoBRSAaYbL(zziyVar);
            zzhz zzhzVar2 = (zzhz) zzhxVar.m44219DjtfZs();
            if (j == 0) {
                zziqVar = this.f18045EcrQTnpuWeUzy;
            } else {
                zzio zzioVar = (zzio) this.f18045EcrQTnpuWeUzy.m44242ixm();
                zzioVar.m44509xm(j);
                zziqVar = (zziq) zzioVar.m44219DjtfZs();
            }
            m19192qkFVOXoB(zzhzVar2, zziqVar);
        } catch (Throwable th) {
            zzc.m44000zyhKq("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // com.dev47apps.obsdroidcam.QF
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public final void mo18636qkFVOXoBRSAaY(zzhv zzhvVar, int i) {
        try {
            zzio zzioVar = (zzio) this.f18045EcrQTnpuWeUzy.m44242ixm();
            zzioVar.m44506ixm(i);
            this.f18045EcrQTnpuWeUzy = (zziq) zzioVar.m44219DjtfZs();
            mo18634YbLdHgwGPDjtfZsN(zzhvVar);
        } catch (Throwable th) {
            zzc.m44000zyhKq("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // com.dev47apps.obsdroidcam.QF
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public final void mo18637oBRSAaY(zzjq zzjqVar) {
        if (zzjqVar == null) {
            return;
        }
        try {
            zzje zzjeVarM44545EcrQTnpuWeU = zzjg.m44545EcrQTnpuWeU();
            zzjeVarM44545EcrQTnpuWeU.m44538lCixm(this.f18045EcrQTnpuWeUzy);
            zzjeVarM44545EcrQTnpuWeU.m44539sNJMlCixm(zzjqVar);
            this.f18046ixm.m19339zyhKqkFVOX((zzjg) zzjeVarM44545EcrQTnpuWeU.m44219DjtfZs());
        } catch (Throwable th) {
            zzc.m44000zyhKq("BillingLogger", "Unable to log.", th);
        }
    }
}
