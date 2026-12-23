package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzaps implements zzapt {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public boolean f27946RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzahk[] f27947ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final List f27948zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public int f27949jtfZsNJMlC;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public int f27951oBRSAaY;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final String f27945EcrQTnpuWeUzy = "video/mp2t";

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public long f27950qkFVOXoBRSAaY = -9223372036854775807L;

    public zzaps(List list, String str) {
        this.f27948zyhKqkFVOX = list;
        this.f27947ixm = new zzahk[list.size()];
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final boolean m29952EcrQTnpuWeUzy(zzet zzetVar, int i) {
        if (zzetVar.m35173LdHgwGPDjtfZsNJM() == 0) {
            return false;
        }
        if (zzetVar.m35147zyhKq() != i) {
            this.f27946RSAaYb = false;
        }
        this.f27951oBRSAaY--;
        return this.f27946RSAaYb;
    }

    @Override // com.google.android.gms.internal.ads.zzapt
    /* JADX INFO: renamed from: ᛦâ㿾Û㼤fᶵÁ㯞àᘎZᗛèἢÙヤs㛌N㩴J㠫Àṫð㟓M㛡éᚡúίlᎁþ㷝ùဩòḂÿ㶟C㕵µゎñ㘻åᕗiῙx */
    public final void mo29932fZsNJMlCix(zzet zzetVar) {
        if (this.f27946RSAaYb) {
            if (this.f27951oBRSAaY != 2 || m29952EcrQTnpuWeUzy(zzetVar, 32)) {
                if (this.f27951oBRSAaY != 1 || m29952EcrQTnpuWeUzy(zzetVar, 0)) {
                    int iM35140lCixm = zzetVar.m35140lCixm();
                    int iM35173LdHgwGPDjtfZsNJM = zzetVar.m35173LdHgwGPDjtfZsNJM();
                    for (zzahk zzahkVar : this.f27947ixm) {
                        zzetVar.m35156ZsNJMlCixm(iM35140lCixm);
                        zzahkVar.mo29389ixm(zzetVar, iM35173LdHgwGPDjtfZsNJM);
                    }
                    this.f27949jtfZsNJMlC += iM35173LdHgwGPDjtfZsNJM;
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzapt
    /* JADX INFO: renamed from: ᠵÌ㯅p㿌u㴊W㠌õᓉeᗚUᕛÈᴠÉ㟎Ú㬚z㔿ûᇒyᏑÅឰÃᨧÄᨀï㑹Ýᤙh */
    public final void mo29933puWeUzyh(long j, int i) {
        if ((i & 4) == 0) {
            return;
        }
        this.f27946RSAaYb = true;
        this.f27950qkFVOXoBRSAaY = j;
        this.f27949jtfZsNJMlC = 0;
        this.f27951oBRSAaY = 2;
    }

    @Override // com.google.android.gms.internal.ads.zzapt
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo29934zyhKqkFVOX() {
        this.f27946RSAaYb = false;
        this.f27950qkFVOXoBRSAaY = -9223372036854775807L;
    }

    @Override // com.google.android.gms.internal.ads.zzapt
    /* JADX INFO: renamed from: 㢕þḆù㸍òㅦÿ㵠CᎣµ㬵ñደå㘄i㰘xᴺmἬË㻚ë㑣ዦᎦ㪗ⰳ㮠ᄶᣍᾊ㡜ᬟჟ */
    public final void mo29935Cixm(zzagb zzagbVar, zzarh zzarhVar) {
        int i = 0;
        while (true) {
            zzahk[] zzahkVarArr = this.f27947ixm;
            if (i >= zzahkVarArr.length) {
                return;
            }
            zzare zzareVar = (zzare) this.f27948zyhKqkFVOX.get(i);
            zzarhVar.m30037zyhKqkFVOX();
            zzahk zzahkVarMo29410EcrQTnpuWeUzy = zzagbVar.mo29410EcrQTnpuWeUzy(zzarhVar.m30034EcrQTnpuWeUzy(), 3);
            zzt zztVar = new zzt();
            zztVar.m40843VOXoBRSAa(zzarhVar.m30036ixm());
            zztVar.m40897oBRSAaYb(this.f27945EcrQTnpuWeUzy);
            zztVar.m40864xm("application/dvbsubs");
            zztVar.m40875sNJMlC(Collections.singletonList(zzareVar.f28222EcrQTnpuWeUzy));
            zztVar.m40837Cixm(zzareVar.f28223zyhKqkFVOX);
            zzahkVarMo29410EcrQTnpuWeUzy.mo29390puWeUzyhK(zztVar.m40858RSAaYbLdHgwGP());
            zzahkVarArr[i] = zzahkVarMo29410EcrQTnpuWeUzy;
            i++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzapt
    /* JADX INFO: renamed from: 㤲H㖉ì㜮gᳳwᥰáネGኔPፄDჂj㵸Çᖽt㟷âᔟÛⲠfᑲÁᅙà㹠Zみè㾎Ùᄃs㡪N㕄J㚖ÀけðⅤMᙵé㗯ú㫻l㡰þてùᖱòⳮÿ */
    public final void mo29936HgwGPDjtfZsNJMl(boolean z) {
        if (this.f27946RSAaYb) {
            zzgtj.m37382lCixm(this.f27950qkFVOXoBRSAaY != -9223372036854775807L);
            for (zzahk zzahkVar : this.f27947ixm) {
                zzahkVar.mo29393oBRSAaY(this.f27950qkFVOXoBRSAaY, 1, this.f27949jtfZsNJMlC, 0, null);
            }
            this.f27946RSAaYb = false;
        }
    }
}
