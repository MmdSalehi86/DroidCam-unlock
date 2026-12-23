package com.google.android.gms.internal.ads;

import java.io.EOFException;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
final class zzyw {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzet f45219EcrQTnpuWeUzy = new zzet(32);

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public zzyv f45220RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public zzyv f45221ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzabl f45222zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public long f45223jtfZsNJMlC;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public zzyv f45224oBRSAaY;

    public zzyw(zzabl zzablVar) {
        this.f45222zyhKqkFVOX = zzablVar;
        zzyv zzyvVar = new zzyv(0L, 65536);
        this.f45221ixm = zzyvVar;
        this.f45220RSAaYb = zzyvVar;
        this.f45224oBRSAaY = zzyvVar;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static zzyv m41317DjtfZs(zzyv zzyvVar, long j, ByteBuffer byteBuffer, int i) {
        zzyv zzyvVarM41320zyhKq = m41320zyhKq(zzyvVar, j);
        while (i > 0) {
            int iMin = Math.min(i, (int) (zzyvVarM41320zyhKq.f45215EcrQTnpuWeUzy - j));
            byteBuffer.put(zzyvVarM41320zyhKq.f45217ixm.f26291zyhKqkFVOX, zzyvVarM41320zyhKq.m41314EcrQTnpuWeUzy(j), iMin);
            i -= iMin;
            j += (long) iMin;
            if (j == zzyvVarM41320zyhKq.f45215EcrQTnpuWeUzy) {
                zzyvVarM41320zyhKq = zzyvVarM41320zyhKq.f45216RSAaYb;
            }
        }
        return zzyvVarM41320zyhKq;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static zzyv m41318qkFVOXoB(zzyv zzyvVar, long j, byte[] bArr, int i) {
        zzyv zzyvVarM41320zyhKq = m41320zyhKq(zzyvVar, j);
        int i2 = i;
        while (i2 > 0) {
            int iMin = Math.min(i2, (int) (zzyvVarM41320zyhKq.f45215EcrQTnpuWeUzy - j));
            System.arraycopy(zzyvVarM41320zyhKq.f45217ixm.f26291zyhKqkFVOX, zzyvVarM41320zyhKq.m41314EcrQTnpuWeUzy(j), bArr, i - i2, iMin);
            i2 -= iMin;
            j += (long) iMin;
            if (j == zzyvVarM41320zyhKq.f45215EcrQTnpuWeUzy) {
                zzyvVarM41320zyhKq = zzyvVarM41320zyhKq.f45216RSAaYb;
            }
        }
        return zzyvVarM41320zyhKq;
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static zzyv m41319YbLdHgwGPDjtfZsN(zzyv zzyvVar, zziv zzivVar, zzyx zzyxVar, zzet zzetVar) {
        zzyv zzyvVarM41318qkFVOXoB;
        if (zzivVar.m40089YbLdHgwGPDjtfZsN()) {
            long j = zzyxVar.f45225EcrQTnpuWeUzy;
            int iM35161YbLdHgwGPDjtfZsN = 1;
            zzetVar.m35168EcrQTnpuWeUz(1);
            zzyv zzyvVarM41318qkFVOXoB2 = m41318qkFVOXoB(zzyvVar, j, zzetVar.m35148EcrQTnpuWeU(), 1);
            long j2 = j + 1;
            byte b = zzetVar.m35148EcrQTnpuWeU()[0];
            int i = b & 128;
            int i2 = b & 127;
            zzis zzisVar = zzivVar.f43744ixm;
            byte[] bArr = zzisVar.f43738zyhKqkFVOX;
            if (bArr == null) {
                zzisVar.f43738zyhKqkFVOX = new byte[16];
            } else {
                Arrays.fill(bArr, (byte) 0);
            }
            boolean z = i != 0;
            zzyvVarM41318qkFVOXoB = m41318qkFVOXoB(zzyvVarM41318qkFVOXoB2, j2, zzisVar.f43738zyhKqkFVOX, i2);
            long j3 = j2 + ((long) i2);
            if (z) {
                zzetVar.m35168EcrQTnpuWeUz(2);
                zzyvVarM41318qkFVOXoB = m41318qkFVOXoB(zzyvVarM41318qkFVOXoB, j3, zzetVar.m35148EcrQTnpuWeU(), 2);
                j3 += 2;
                iM35161YbLdHgwGPDjtfZsN = zzetVar.m35161YbLdHgwGPDjtfZsN();
            }
            int i3 = iM35161YbLdHgwGPDjtfZsN;
            int[] iArr = zzisVar.f43733RSAaYb;
            if (iArr == null || iArr.length < i3) {
                iArr = new int[i3];
            }
            int[] iArr2 = iArr;
            int[] iArr3 = zzisVar.f43741oBRSAaY;
            if (iArr3 == null || iArr3.length < i3) {
                iArr3 = new int[i3];
            }
            int[] iArr4 = iArr3;
            if (z) {
                int i4 = i3 * 6;
                zzetVar.m35168EcrQTnpuWeUz(i4);
                zzyvVarM41318qkFVOXoB = m41318qkFVOXoB(zzyvVarM41318qkFVOXoB, j3, zzetVar.m35148EcrQTnpuWeU(), i4);
                j3 += (long) i4;
                zzetVar.m35156ZsNJMlCixm(0);
                for (int i5 = 0; i5 < i3; i5++) {
                    iArr2[i5] = zzetVar.m35161YbLdHgwGPDjtfZsN();
                    iArr4[i5] = zzetVar.m35170puWeUzyhK();
                }
            } else {
                iArr2[0] = 0;
                iArr4[0] = zzyxVar.f45227zyhKqkFVOX - ((int) (j3 - zzyxVar.f45225EcrQTnpuWeUzy));
            }
            zzahj zzahjVar = zzyxVar.f45226ixm;
            String str = zzfl.f39469zyhKqkFVOX;
            zzisVar.m40085zyhKqkFVOX(i3, iArr2, iArr4, zzahjVar.f26801EcrQTnpuWeUzy, zzisVar.f43738zyhKqkFVOX, zzahjVar.f26804zyhKqkFVOX, zzahjVar.f26803ixm, zzahjVar.f26802RSAaYb);
            long j4 = zzyxVar.f45225EcrQTnpuWeUzy;
            int i6 = (int) (j3 - j4);
            zzyxVar.f45225EcrQTnpuWeUzy = j4 + ((long) i6);
            zzyxVar.f45227zyhKqkFVOX -= i6;
        } else {
            zzyvVarM41318qkFVOXoB = zzyvVar;
        }
        if (!zzivVar.m40081oBRSAaY()) {
            zzivVar.m40087fZsNJMl(zzyxVar.f45227zyhKqkFVOX);
            return m41317DjtfZs(zzyvVarM41318qkFVOXoB, zzyxVar.f45225EcrQTnpuWeUzy, zzivVar.f43743RSAaYb, zzyxVar.f45227zyhKqkFVOX);
        }
        zzetVar.m35168EcrQTnpuWeUz(4);
        zzyv zzyvVarM41318qkFVOXoB3 = m41318qkFVOXoB(zzyvVarM41318qkFVOXoB, zzyxVar.f45225EcrQTnpuWeUzy, zzetVar.m35148EcrQTnpuWeU(), 4);
        int iM35170puWeUzyhK = zzetVar.m35170puWeUzyhK();
        zzyxVar.f45225EcrQTnpuWeUzy += 4;
        zzyxVar.f45227zyhKqkFVOX -= 4;
        zzivVar.m40087fZsNJMl(iM35170puWeUzyhK);
        zzyv zzyvVarM41317DjtfZs = m41317DjtfZs(zzyvVarM41318qkFVOXoB3, zzyxVar.f45225EcrQTnpuWeUzy, zzivVar.f43743RSAaYb, iM35170puWeUzyhK);
        zzyxVar.f45225EcrQTnpuWeUzy += (long) iM35170puWeUzyhK;
        int i7 = zzyxVar.f45227zyhKqkFVOX - iM35170puWeUzyhK;
        zzyxVar.f45227zyhKqkFVOX = i7;
        ByteBuffer byteBuffer = zzivVar.f43747qkFVOXoBRSAaY;
        if (byteBuffer == null || byteBuffer.capacity() < i7) {
            zzivVar.f43747qkFVOXoBRSAaY = ByteBuffer.allocate(i7);
        } else {
            zzivVar.f43747qkFVOXoBRSAaY.clear();
        }
        return m41317DjtfZs(zzyvVarM41317DjtfZs, zzyxVar.f45225EcrQTnpuWeUzy, zzivVar.f43747qkFVOXoBRSAaY, zzyxVar.f45227zyhKqkFVOX);
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public static zzyv m41320zyhKq(zzyv zzyvVar, long j) {
        while (j >= zzyvVar.f45215EcrQTnpuWeUzy) {
            zzyvVar = zzyvVar.f45216RSAaYb;
        }
        return zzyvVar;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m41321EcrQTnpuWeUzy() {
        this.f45220RSAaYb = this.f45221ixm;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m41322RSAaYb(zziv zzivVar, zzyx zzyxVar) {
        m41319YbLdHgwGPDjtfZsN(this.f45220RSAaYb, zzivVar, zzyxVar, this.f45219EcrQTnpuWeUzy);
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final void m41323fZsNJMl(int i) {
        long j = this.f45223jtfZsNJMlC + ((long) i);
        this.f45223jtfZsNJMlC = j;
        zzyv zzyvVar = this.f45224oBRSAaY;
        if (j == zzyvVar.f45215EcrQTnpuWeUzy) {
            this.f45224oBRSAaY = zzyvVar.f45216RSAaYb;
        }
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final int m41324lCixm(int i) {
        zzyv zzyvVar = this.f45224oBRSAaY;
        if (zzyvVar.f45217ixm == null) {
            zzabj zzabjVarMo28968zyhKqkFVOX = this.f45222zyhKqkFVOX.mo28968zyhKqkFVOX();
            zzyv zzyvVar2 = new zzyv(this.f45224oBRSAaY.f45215EcrQTnpuWeUzy, 65536);
            zzyvVar.f45217ixm = zzabjVarMo28968zyhKqkFVOX;
            zzyvVar.f45216RSAaYb = zzyvVar2;
        }
        return Math.min(i, (int) (this.f45224oBRSAaY.f45215EcrQTnpuWeUzy - this.f45223jtfZsNJMlC));
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m41325ixm(zziv zzivVar, zzyx zzyxVar) {
        this.f45220RSAaYb = m41319YbLdHgwGPDjtfZsN(this.f45220RSAaYb, zzivVar, zzyxVar, this.f45219EcrQTnpuWeUzy);
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final void m41326puWeUzyhK(zzet zzetVar, int i) {
        while (i > 0) {
            int iM41324lCixm = m41324lCixm(i);
            zzyv zzyvVar = this.f45224oBRSAaY;
            zzetVar.m35160OXoBRSAa(zzyvVar.f45217ixm.f26291zyhKqkFVOX, zzyvVar.m41314EcrQTnpuWeUzy(this.f45223jtfZsNJMlC), iM41324lCixm);
            i -= iM41324lCixm;
            m41323fZsNJMl(iM41324lCixm);
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m41327zyhKqkFVOX() {
        zzyv zzyvVar = this.f45221ixm;
        if (zzyvVar.f45217ixm != null) {
            this.f45222zyhKqkFVOX.mo28966EcrQTnpuWeUzy(zzyvVar);
            zzyvVar.m41315RSAaYb();
        }
        this.f45221ixm.m41316zyhKqkFVOX(0L, 65536);
        zzyv zzyvVar2 = this.f45221ixm;
        this.f45220RSAaYb = zzyvVar2;
        this.f45224oBRSAaY = zzyvVar2;
        this.f45223jtfZsNJMlC = 0L;
        this.f45222zyhKqkFVOX.mo28969qkFVOXoBRSAaY();
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final long m41328jtfZsNJMlC() {
        return this.f45223jtfZsNJMlC;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final int m41329qkFVOXoBRSAaY(zzj zzjVar, int i, boolean z) throws EOFException {
        int iM41324lCixm = m41324lCixm(i);
        zzyv zzyvVar = this.f45224oBRSAaY;
        int iMo29380VOXoBRSAaYb = zzjVar.mo29380VOXoBRSAaYb(zzyvVar.f45217ixm.f26291zyhKqkFVOX, zzyvVar.m41314EcrQTnpuWeUzy(this.f45223jtfZsNJMlC), iM41324lCixm);
        if (iMo29380VOXoBRSAaYb != -1) {
            m41323fZsNJMl(iMo29380VOXoBRSAaYb);
            return iMo29380VOXoBRSAaYb;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void m41330oBRSAaY(long j) {
        zzyv zzyvVar;
        if (j != -1) {
            while (true) {
                zzyvVar = this.f45221ixm;
                if (j < zzyvVar.f45215EcrQTnpuWeUzy) {
                    break;
                }
                this.f45222zyhKqkFVOX.mo28967ixm(zzyvVar.f45217ixm);
                this.f45221ixm = this.f45221ixm.m41315RSAaYb();
            }
            if (this.f45220RSAaYb.f45218zyhKqkFVOX < zzyvVar.f45218zyhKqkFVOX) {
                this.f45220RSAaYb = zzyvVar;
            }
        }
    }
}
