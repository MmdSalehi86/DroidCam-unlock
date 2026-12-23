package com.google.android.gms.internal.ads;

import com.inmobi.ads.listeners.MDga.pMSxj;

/* JADX INFO: loaded from: classes2.dex */
final class zzain extends zzaim {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzet f26935EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public int f26936RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzet f26937ixm;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public boolean f26938jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public int f26939qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public boolean f26940oBRSAaY;

    public zzain(zzahk zzahkVar) {
        super(zzahkVar);
        this.f26935EcrQTnpuWeUzy = new zzet(zzgp.f41523zyhKqkFVOX);
        this.f26937ixm = new zzet(4);
    }

    @Override // com.google.android.gms.internal.ads.zzaim
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final boolean mo29493zyhKqkFVOX(zzet zzetVar) throws zzail {
        int iM35147zyhKq = zzetVar.m35147zyhKq();
        int i = iM35147zyhKq >> 4;
        int i2 = iM35147zyhKq & 15;
        if (i2 == 7) {
            this.f26939qkFVOXoBRSAaY = i;
            return i != 5;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 28);
        sb.append("Video format not supported: ");
        sb.append(i2);
        throw new zzail(sb.toString());
    }

    @Override // com.google.android.gms.internal.ads.zzaim
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final boolean mo29492EcrQTnpuWeUzy(zzet zzetVar, long j) throws zzat {
        int i;
        int i2;
        int iM35147zyhKq = zzetVar.m35147zyhKq();
        long jM35150LdHgwGPDjtfZ = zzetVar.m35150LdHgwGPDjtfZ();
        if (iM35147zyhKq == 0) {
            if (!this.f26940oBRSAaY) {
                zzet zzetVar2 = new zzet(new byte[zzetVar.m35173LdHgwGPDjtfZsNJM()]);
                zzetVar.m35160OXoBRSAa(zzetVar2.m35148EcrQTnpuWeU(), 0, zzetVar.m35173LdHgwGPDjtfZsNJM());
                zzafd zzafdVarM29318zyhKqkFVOX = zzafd.m29318zyhKqkFVOX(zzetVar2);
                this.f26936RSAaYb = zzafdVarM29318zyhKqkFVOX.f26633EcrQTnpuWeUzy;
                zzt zztVar = new zzt();
                zztVar.m40897oBRSAaYb(pMSxj.zFGBr);
                zztVar.m40864xm("video/avc");
                zztVar.m40898jtfZsNJMl(zzafdVarM29318zyhKqkFVOX.f26634DjtfZs);
                zztVar.m40887Cixm(zzafdVarM29318zyhKqkFVOX.f26638ixm);
                zztVar.m40822yhKqkFVOX(zzafdVarM29318zyhKqkFVOX.f26635RSAaYb);
                zztVar.m40820EcrQTnpuWeUzy(zzafdVarM29318zyhKqkFVOX.f26641YbLdHgwGPDjtfZsN);
                zztVar.m40875sNJMlC(zzafdVarM29318zyhKqkFVOX.f26640zyhKqkFVOX);
                this.f26934zyhKqkFVOX.mo29390puWeUzyhK(zztVar.m40858RSAaYbLdHgwGP());
                this.f26940oBRSAaY = true;
                return false;
            }
        } else if (iM35147zyhKq == 1 && this.f26940oBRSAaY) {
            if (this.f26939qkFVOXoBRSAaY == 1) {
                i = 1;
            } else {
                i = 0;
            }
            if (!this.f26938jtfZsNJMlC) {
                if (i != 0) {
                    i2 = 1;
                }
            } else {
                i2 = i;
            }
            zzet zzetVar3 = this.f26937ixm;
            byte[] bArrM35148EcrQTnpuWeU = zzetVar3.m35148EcrQTnpuWeU();
            bArrM35148EcrQTnpuWeU[0] = 0;
            bArrM35148EcrQTnpuWeU[1] = 0;
            bArrM35148EcrQTnpuWeU[2] = 0;
            int i3 = 4 - this.f26936RSAaYb;
            int i4 = 0;
            while (zzetVar.m35173LdHgwGPDjtfZsNJM() > 0) {
                zzetVar.m35160OXoBRSAa(zzetVar3.m35148EcrQTnpuWeU(), i3, this.f26936RSAaYb);
                zzetVar3.m35156ZsNJMlCixm(0);
                zzet zzetVar4 = this.f26935EcrQTnpuWeUzy;
                int iM35170puWeUzyhK = zzetVar3.m35170puWeUzyhK();
                zzetVar4.m35156ZsNJMlCixm(0);
                zzahk zzahkVar = this.f26934zyhKqkFVOX;
                zzahkVar.mo29389ixm(zzetVar4, 4);
                zzahkVar.mo29389ixm(zzetVar, iM35170puWeUzyhK);
                i4 = i4 + 4 + iM35170puWeUzyhK;
            }
            this.f26934zyhKqkFVOX.mo29393oBRSAaY(j + (jM35150LdHgwGPDjtfZ * 1000), i2, i4, 0, null);
            this.f26938jtfZsNJMlC = true;
            return true;
        }
        return false;
    }
}
