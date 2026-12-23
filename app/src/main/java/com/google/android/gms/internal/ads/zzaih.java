package com.google.android.gms.internal.ads;

import com.iab.omid.library.inmobi.processor.kw.xBrkh;
import java.util.Collections;

/* JADX INFO: loaded from: classes2.dex */
final class zzaih extends zzaim {

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static final int[] f26911oBRSAaY = {5512, 11025, 22050, 44100};

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public boolean f26912EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public int f26913RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public boolean f26914ixm;

    public zzaih(zzahk zzahkVar) {
        super(zzahkVar);
    }

    @Override // com.google.android.gms.internal.ads.zzaim
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final boolean mo29492EcrQTnpuWeUzy(zzet zzetVar, long j) {
        if (this.f26913RSAaYb == 2) {
            int iM35173LdHgwGPDjtfZsNJM = zzetVar.m35173LdHgwGPDjtfZsNJM();
            zzahk zzahkVar = this.f26934zyhKqkFVOX;
            zzahkVar.mo29389ixm(zzetVar, iM35173LdHgwGPDjtfZsNJM);
            zzahkVar.mo29393oBRSAaY(j, 1, iM35173LdHgwGPDjtfZsNJM, 0, null);
            return true;
        }
        int iM35147zyhKq = zzetVar.m35147zyhKq();
        if (iM35147zyhKq != 0 || this.f26914ixm) {
            if (this.f26913RSAaYb == 10 && iM35147zyhKq != 1) {
                return false;
            }
            int iM35173LdHgwGPDjtfZsNJM2 = zzetVar.m35173LdHgwGPDjtfZsNJM();
            zzahk zzahkVar2 = this.f26934zyhKqkFVOX;
            zzahkVar2.mo29389ixm(zzetVar, iM35173LdHgwGPDjtfZsNJM2);
            zzahkVar2.mo29393oBRSAaY(j, 1, iM35173LdHgwGPDjtfZsNJM2, 0, null);
            return true;
        }
        int iM35173LdHgwGPDjtfZsNJM3 = zzetVar.m35173LdHgwGPDjtfZsNJM();
        byte[] bArr = new byte[iM35173LdHgwGPDjtfZsNJM3];
        zzetVar.m35160OXoBRSAa(bArr, 0, iM35173LdHgwGPDjtfZsNJM3);
        zzaev zzaevVarM29302zyhKqkFVOX = zzaew.m29302zyhKqkFVOX(bArr);
        zzt zztVar = new zzt();
        zztVar.m40897oBRSAaYb("video/x-flv");
        zztVar.m40864xm("audio/mp4a-latm");
        zztVar.m40898jtfZsNJMl(zzaevVarM29302zyhKqkFVOX.f26596ixm);
        zztVar.m40884qkFVOXoBRSAaY(zzaevVarM29302zyhKqkFVOX.f26595EcrQTnpuWeUzy);
        zztVar.m40871puWeUzyhK(zzaevVarM29302zyhKqkFVOX.f26597zyhKqkFVOX);
        zztVar.m40875sNJMlC(Collections.singletonList(bArr));
        this.f26934zyhKqkFVOX.mo29390puWeUzyhK(zztVar.m40858RSAaYbLdHgwGP());
        this.f26914ixm = true;
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzaim
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final boolean mo29493zyhKqkFVOX(zzet zzetVar) throws zzail {
        if (this.f26912EcrQTnpuWeUzy) {
            zzetVar.m35152XoBRSAaYbLdHgw(1);
        } else {
            int iM35147zyhKq = zzetVar.m35147zyhKq();
            int i = iM35147zyhKq >> 4;
            this.f26913RSAaYb = i;
            if (i == 2) {
                int i2 = f26911oBRSAaY[(iM35147zyhKq >> 2) & 3];
                zzt zztVar = new zzt();
                zztVar.m40897oBRSAaYb("video/x-flv");
                zztVar.m40864xm("audio/mpeg");
                zztVar.m40884qkFVOXoBRSAaY(1);
                zztVar.m40871puWeUzyhK(i2);
                this.f26934zyhKqkFVOX.mo29390puWeUzyhK(zztVar.m40858RSAaYbLdHgwGP());
                this.f26914ixm = true;
            } else if (i == 7 || i == 8) {
                zzt zztVar2 = new zzt();
                zztVar2.m40897oBRSAaYb("video/x-flv");
                zztVar2.m40864xm(i == 7 ? "audio/g711-alaw" : "audio/g711-mlaw");
                zztVar2.m40884qkFVOXoBRSAaY(1);
                zztVar2.m40871puWeUzyhK(8000);
                this.f26934zyhKqkFVOX.mo29390puWeUzyhK(zztVar2.m40858RSAaYbLdHgwGP());
                this.f26914ixm = true;
            } else if (i != 10) {
                StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 28);
                sb.append(xBrkh.gyGzUtme);
                sb.append(i);
                throw new zzail(sb.toString());
            }
            this.f26912EcrQTnpuWeUzy = true;
        }
        return true;
    }
}
