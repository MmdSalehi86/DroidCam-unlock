package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import androidx.collection.ArrayMap;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcxg implements zzdef, zzddl {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final zzfkf f35097VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final VersionInfoParcel f35098RSAaY;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final zzell f35099zyhKqkFVO;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final zzcku f35100EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public zzeln f35101LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public boolean f35102jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Context f35103hKqkFVOX;

    public zzcxg(Context context, zzcku zzckuVar, zzfkf zzfkfVar, VersionInfoParcel versionInfoParcel, zzell zzellVar) {
        this.f35103hKqkFVOX = context;
        this.f35100EcrQTnpuWeUz = zzckuVar;
        this.f35097VOXoBRSAa = zzfkfVar;
        this.f35098RSAaY = versionInfoParcel;
        this.f35099zyhKqkFVO = zzellVar;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    private final synchronized void m33380zyhKqkFVOX() {
        zzcku zzckuVar;
        zzelk zzelkVar;
        zzelj zzeljVar;
        try {
            zzfkf zzfkfVar = this.f35097VOXoBRSAa;
            if (zzfkfVar.f39362Cixm && (zzckuVar = this.f35100EcrQTnpuWeUz) != null) {
                if (com.google.android.gms.ads.internal.zzt.m27421hKqkFVOX().mo34908Cixm(this.f35103hKqkFVOX)) {
                    VersionInfoParcel versionInfoParcel = this.f35098RSAaY;
                    int i = versionInfoParcel.f24338EcrQTnpuWeUz;
                    int i2 = versionInfoParcel.f24336VOXoBRSAa;
                    StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 1 + String.valueOf(i2).length());
                    sb.append(i);
                    sb.append(".");
                    sb.append(i2);
                    String string = sb.toString();
                    zzflb zzflbVar = zzfkfVar.f39347ixm;
                    String strM35724zyhKqkFVOX = zzflbVar.m35724zyhKqkFVOX();
                    if (zzflbVar.m35723ixm() == 1) {
                        zzeljVar = zzelj.VIDEO;
                        zzelkVar = zzelk.DEFINED_BY_JAVASCRIPT;
                    } else {
                        int i3 = zzfkfVar.f39360oBRSAaY;
                        zzelj zzeljVar2 = zzelj.HTML_DISPLAY;
                        zzelkVar = i3 == 1 ? zzelk.ONE_PIXEL : zzelk.BEGIN_TO_RENDER;
                        zzeljVar = zzeljVar2;
                    }
                    zzeln zzelnVarMo34905RSAaYb = com.google.android.gms.ads.internal.zzt.m27421hKqkFVOX().mo34905RSAaYb(string, zzckuVar.mo32702Cixm(), "", "javascript", strM35724zyhKqkFVOX, zzelkVar, zzeljVar, zzfkfVar.f39290hKqkFVOXoB);
                    this.f35101LdHgwGPDjtfZsNJM = zzelnVarMo34905RSAaYb;
                    if (zzelnVarMo34905RSAaYb != null) {
                        zzfuk zzfukVarM34923zyhKqkFVOX = zzelnVarMo34905RSAaYb.m34923zyhKqkFVOX();
                        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30010EcrQTnpuWeUzyh)).booleanValue()) {
                            com.google.android.gms.ads.internal.zzt.m27421hKqkFVOX().mo34909ixm(zzfukVarM34923zyhKqkFVOX, zzckuVar.mo32702Cixm());
                            Iterator it = zzckuVar.mo32721jtfZsNJMlC().iterator();
                            while (it.hasNext()) {
                                com.google.android.gms.ads.internal.zzt.m27421hKqkFVOX().mo34904EcrQTnpuWeUzy(zzfukVarM34923zyhKqkFVOX, (View) it.next());
                            }
                        } else {
                            com.google.android.gms.ads.internal.zzt.m27421hKqkFVOX().mo34909ixm(zzfukVarM34923zyhKqkFVOX, zzckuVar.mo32711ixm());
                        }
                        zzckuVar.mo32726oBRSAaYb(this.f35101LdHgwGPDjtfZsNJM);
                        com.google.android.gms.ads.internal.zzt.m27421hKqkFVOX().mo34910puWeUzyhK(zzfukVarM34923zyhKqkFVOX);
                        this.f35102jtfZsNJMlC = true;
                        zzckuVar.mo31706XoBRSAaYbLdH("onSdkLoaded", new ArrayMap());
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final boolean m33381EcrQTnpuWeUzy() {
        return ((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30331xbcfa214d)).booleanValue() && this.f35099zyhKqkFVO.m34915EcrQTnpuWeUzy();
    }

    @Override // com.google.android.gms.internal.ads.zzddl
    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L */
    public final synchronized void mo33236OXoBRSAaYbL() {
        zzcku zzckuVar;
        if (m33381EcrQTnpuWeUzy()) {
            this.f35099zyhKqkFVO.m34916RSAaYb();
            return;
        }
        if (!this.f35102jtfZsNJMlC) {
            m33380zyhKqkFVOX();
        }
        if (!this.f35097VOXoBRSAa.f39362Cixm || this.f35101LdHgwGPDjtfZsNJM == null || (zzckuVar = this.f35100EcrQTnpuWeUz) == null) {
            return;
        }
        zzckuVar.mo31706XoBRSAaYbLdH("onSdkImpression", new ArrayMap());
    }

    @Override // com.google.android.gms.internal.ads.zzdef
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public final synchronized void mo33238oBRSAaY() {
        if (m33381EcrQTnpuWeUzy()) {
            this.f35099zyhKqkFVO.m34917ixm();
        } else {
            if (this.f35102jtfZsNJMlC) {
                return;
            }
            m33380zyhKqkFVOX();
        }
    }
}
