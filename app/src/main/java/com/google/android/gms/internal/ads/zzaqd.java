package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzaqd implements zzapt {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public boolean f28056RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public zzahk f28057ixm;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public int f28059jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public int f28060qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final String f28058zyhKqkFVOX = "video/mp2t";

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzet f28055EcrQTnpuWeUzy = new zzet(10);

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public long f28061oBRSAaY = -9223372036854775807L;

    public zzaqd(String str) {
    }

    @Override // com.google.android.gms.internal.ads.zzapt
    /* JADX INFO: renamed from: ᛦâ㿾Û㼤fᶵÁ㯞àᘎZᗛèἢÙヤs㛌N㩴J㠫Àṫð㟓M㛡éᚡúίlᎁþ㷝ùဩòḂÿ㶟C㕵µゎñ㘻åᕗiῙx */
    public final void mo29932fZsNJMlCix(zzet zzetVar) {
        this.f28057ixm.getClass();
        if (this.f28056RSAaYb) {
            int iM35173LdHgwGPDjtfZsNJM = zzetVar.m35173LdHgwGPDjtfZsNJM();
            int i = this.f28060qkFVOXoBRSAaY;
            if (i < 10) {
                int iMin = Math.min(iM35173LdHgwGPDjtfZsNJM, 10 - i);
                byte[] bArrM35148EcrQTnpuWeU = zzetVar.m35148EcrQTnpuWeU();
                int iM35140lCixm = zzetVar.m35140lCixm();
                zzet zzetVar2 = this.f28055EcrQTnpuWeUzy;
                System.arraycopy(bArrM35148EcrQTnpuWeU, iM35140lCixm, zzetVar2.m35148EcrQTnpuWeU(), this.f28060qkFVOXoBRSAaY, iMin);
                if (this.f28060qkFVOXoBRSAaY + iMin == 10) {
                    zzetVar2.m35156ZsNJMlCixm(0);
                    if (zzetVar2.m35147zyhKq() != 73 || zzetVar2.m35147zyhKq() != 68 || zzetVar2.m35147zyhKq() != 51) {
                        zzeg.m34738ixm("Id3Reader", "Discarding invalid ID3 tag");
                        this.f28056RSAaYb = false;
                        return;
                    } else {
                        zzetVar2.m35152XoBRSAaYbLdHgw(3);
                        this.f28059jtfZsNJMlC = zzetVar2.m35177qkFVOXoBRSAaY() + 10;
                    }
                }
            }
            int iMin2 = Math.min(iM35173LdHgwGPDjtfZsNJM, this.f28059jtfZsNJMlC - this.f28060qkFVOXoBRSAaY);
            this.f28057ixm.mo29389ixm(zzetVar, iMin2);
            this.f28060qkFVOXoBRSAaY += iMin2;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzapt
    /* JADX INFO: renamed from: ᠵÌ㯅p㿌u㴊W㠌õᓉeᗚUᕛÈᴠÉ㟎Ú㬚z㔿ûᇒyᏑÅឰÃᨧÄᨀï㑹Ýᤙh */
    public final void mo29933puWeUzyh(long j, int i) {
        if ((i & 4) == 0) {
            return;
        }
        this.f28056RSAaYb = true;
        this.f28061oBRSAaY = j;
        this.f28059jtfZsNJMlC = 0;
        this.f28060qkFVOXoBRSAaY = 0;
    }

    @Override // com.google.android.gms.internal.ads.zzapt
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo29934zyhKqkFVOX() {
        this.f28056RSAaYb = false;
        this.f28061oBRSAaY = -9223372036854775807L;
    }

    @Override // com.google.android.gms.internal.ads.zzapt
    /* JADX INFO: renamed from: 㢕þḆù㸍òㅦÿ㵠CᎣµ㬵ñደå㘄i㰘xᴺmἬË㻚ë㑣ዦᎦ㪗ⰳ㮠ᄶᣍᾊ㡜ᬟჟ */
    public final void mo29935Cixm(zzagb zzagbVar, zzarh zzarhVar) {
        zzarhVar.m30037zyhKqkFVOX();
        zzahk zzahkVarMo29410EcrQTnpuWeUzy = zzagbVar.mo29410EcrQTnpuWeUzy(zzarhVar.m30034EcrQTnpuWeUzy(), 5);
        this.f28057ixm = zzahkVarMo29410EcrQTnpuWeUzy;
        zzt zztVar = new zzt();
        zztVar.m40843VOXoBRSAa(zzarhVar.m30036ixm());
        zztVar.m40897oBRSAaYb(this.f28058zyhKqkFVOX);
        zztVar.m40864xm("application/id3");
        zzahkVarMo29410EcrQTnpuWeUzy.mo29390puWeUzyhK(zztVar.m40858RSAaYbLdHgwGP());
    }

    @Override // com.google.android.gms.internal.ads.zzapt
    /* JADX INFO: renamed from: 㤲H㖉ì㜮gᳳwᥰáネGኔPፄDჂj㵸Çᖽt㟷âᔟÛⲠfᑲÁᅙà㹠Zみè㾎Ùᄃs㡪N㕄J㚖ÀけðⅤMᙵé㗯ú㫻l㡰þてùᖱòⳮÿ */
    public final void mo29936HgwGPDjtfZsNJMl(boolean z) {
        int i;
        this.f28057ixm.getClass();
        if (this.f28056RSAaYb && (i = this.f28059jtfZsNJMlC) != 0 && this.f28060qkFVOXoBRSAaY == i) {
            zzgtj.m37382lCixm(this.f28061oBRSAaY != -9223372036854775807L);
            this.f28057ixm.mo29393oBRSAaY(this.f28061oBRSAaY, 1, this.f28059jtfZsNJMlC, 0, null);
            this.f28056RSAaYb = false;
        }
    }
}
