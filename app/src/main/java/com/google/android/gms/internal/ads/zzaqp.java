package com.google.android.gms.internal.ads;

import com.inmobi.media.core.config.models.AdConfig;

/* JADX INFO: loaded from: classes2.dex */
final class zzaqp {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public boolean f28150RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public boolean f28151ixm;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public boolean f28156oBRSAaY;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzfi f28153zyhKqkFVOX = new zzfi(0);

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public long f28154jtfZsNJMlC = -9223372036854775807L;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public long f28155qkFVOXoBRSAaY = -9223372036854775807L;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public long f28152puWeUzyhK = -9223372036854775807L;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzet f28149EcrQTnpuWeUzy = new zzet();

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static final int m30002qkFVOXoBRSAaY(byte[] bArr, int i) {
        return (bArr[i + 3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((bArr[i] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | ((bArr[i + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16) | ((bArr[i + 2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static long m30003oBRSAaY(zzet zzetVar) {
        int iM35140lCixm = zzetVar.m35140lCixm();
        if (zzetVar.m35173LdHgwGPDjtfZsNJM() < 9) {
            return -9223372036854775807L;
        }
        byte[] bArr = new byte[9];
        zzetVar.m35160OXoBRSAa(bArr, 0, 9);
        zzetVar.m35156ZsNJMlCixm(iM35140lCixm);
        byte b = bArr[0];
        if ((b & 196) != 68) {
            return -9223372036854775807L;
        }
        byte b2 = bArr[2];
        if ((b2 & 4) != 4) {
            return -9223372036854775807L;
        }
        byte b3 = bArr[4];
        if ((b3 & 4) != 4 || (bArr[5] & 1) != 1 || (bArr[8] & 3) != 3) {
            return -9223372036854775807L;
        }
        long j = b;
        long j2 = b2;
        long j3 = (248 & j2) >> 3;
        long j4 = (bArr[1] & 255) << 20;
        long j5 = (j2 & 3) << 13;
        return j5 | j4 | ((j & 3) << 28) | (((j & 56) >> 3) << 30) | (j3 << 15) | ((((long) bArr[3]) & 255) << 5) | ((((long) b3) & 248) >> 3);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzfi m30004EcrQTnpuWeUzy() {
        return this.f28153zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final long m30005RSAaYb() {
        return this.f28152puWeUzyhK;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final int m30006ixm(zzafz zzafzVar, zzagy zzagyVar) {
        long j = -9223372036854775807L;
        if (!this.f28156oBRSAaY) {
            long jMo29365EcrQTnpuWeU = zzafzVar.mo29365EcrQTnpuWeU();
            int iMin = (int) Math.min(20000L, jMo29365EcrQTnpuWeU);
            long j2 = jMo29365EcrQTnpuWeU - ((long) iMin);
            if (zzafzVar.mo29377zyhKq() != j2) {
                zzagyVar.f26781zyhKqkFVOX = j2;
                return 1;
            }
            zzet zzetVar = this.f28149EcrQTnpuWeUzy;
            zzetVar.m35168EcrQTnpuWeUz(iMin);
            zzafzVar.mo29367lCixm();
            zzafzVar.mo29370YbLdHgwGPDjtfZsN(zzetVar.m35148EcrQTnpuWeU(), 0, iMin);
            int iM35140lCixm = zzetVar.m35140lCixm();
            for (int iM35183jtfZsNJMlC = zzetVar.m35183jtfZsNJMlC() - 4; iM35183jtfZsNJMlC >= iM35140lCixm; iM35183jtfZsNJMlC--) {
                if (m30002qkFVOXoBRSAaY(zzetVar.m35148EcrQTnpuWeU(), iM35183jtfZsNJMlC) == 442) {
                    zzetVar.m35156ZsNJMlCixm(iM35183jtfZsNJMlC + 4);
                    long jM30003oBRSAaY = m30003oBRSAaY(zzetVar);
                    if (jM30003oBRSAaY != -9223372036854775807L) {
                        j = jM30003oBRSAaY;
                        break;
                    }
                }
            }
            this.f28155qkFVOXoBRSAaY = j;
            this.f28156oBRSAaY = true;
            return 0;
        }
        if (this.f28155qkFVOXoBRSAaY == -9223372036854775807L) {
            m30008jtfZsNJMlC(zzafzVar);
            return 0;
        }
        if (this.f28150RSAaYb) {
            long j3 = this.f28154jtfZsNJMlC;
            if (j3 == -9223372036854775807L) {
                m30008jtfZsNJMlC(zzafzVar);
                return 0;
            }
            zzfi zzfiVar = this.f28153zyhKqkFVOX;
            this.f28152puWeUzyhK = zzfiVar.m35554jtfZsNJMlC(this.f28155qkFVOXoBRSAaY) - zzfiVar.m35556oBRSAaY(j3);
            m30008jtfZsNJMlC(zzafzVar);
            return 0;
        }
        int iMin2 = (int) Math.min(20000L, zzafzVar.mo29365EcrQTnpuWeU());
        if (zzafzVar.mo29377zyhKq() != 0) {
            zzagyVar.f26781zyhKqkFVOX = 0L;
            return 1;
        }
        zzet zzetVar2 = this.f28149EcrQTnpuWeUzy;
        zzetVar2.m35168EcrQTnpuWeUz(iMin2);
        zzafzVar.mo29367lCixm();
        zzafzVar.mo29370YbLdHgwGPDjtfZsN(zzetVar2.m35148EcrQTnpuWeU(), 0, iMin2);
        int iM35183jtfZsNJMlC2 = zzetVar2.m35183jtfZsNJMlC();
        for (int iM35140lCixm2 = zzetVar2.m35140lCixm(); iM35140lCixm2 < iM35183jtfZsNJMlC2 - 3; iM35140lCixm2++) {
            if (m30002qkFVOXoBRSAaY(zzetVar2.m35148EcrQTnpuWeU(), iM35140lCixm2) == 442) {
                zzetVar2.m35156ZsNJMlCixm(iM35140lCixm2 + 4);
                long jM30003oBRSAaY2 = m30003oBRSAaY(zzetVar2);
                if (jM30003oBRSAaY2 != -9223372036854775807L) {
                    j = jM30003oBRSAaY2;
                    break;
                }
            }
        }
        this.f28154jtfZsNJMlC = j;
        this.f28150RSAaYb = true;
        return 0;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final boolean m30007zyhKqkFVOX() {
        return this.f28151ixm;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final int m30008jtfZsNJMlC(zzafz zzafzVar) {
        byte[] bArr = zzfl.f39464EcrQTnpuWeUzy;
        int length = bArr.length;
        this.f28149EcrQTnpuWeUzy.m35149VOXoBRSAa(bArr, 0);
        this.f28151ixm = true;
        zzafzVar.mo29367lCixm();
        return 0;
    }
}
