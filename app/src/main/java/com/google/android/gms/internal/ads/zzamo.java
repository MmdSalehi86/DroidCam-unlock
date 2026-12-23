package com.google.android.gms.internal.ads;

import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
final class zzamo implements zzamv {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final long f27491EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public long f27492DjtfZs;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzamz f27493RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public long f27494fZsNJMl;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public long f27495lCixm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final long f27496ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public long f27497puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzamu f27498zyhKqkFVOX;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public long f27499YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public long f27500jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public long f27501qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public int f27502oBRSAaY;

    public zzamo(zzamz zzamzVar, long j, long j2, long j3, long j4, boolean z) {
        zzgtj.m37387zyhKqkFVOX(j >= 0 && j2 > j);
        this.f27493RSAaYb = zzamzVar;
        this.f27491EcrQTnpuWeUzy = j;
        this.f27496ixm = j2;
        if (j3 == j2 - j || z) {
            this.f27500jtfZsNJMlC = j4;
            this.f27502oBRSAaY = 4;
        } else {
            this.f27502oBRSAaY = 0;
        }
        this.f27498zyhKqkFVOX = new zzamu();
    }

    @Override // com.google.android.gms.internal.ads.zzamv
    public final /* bridge */ /* synthetic */ zzahb zzc() {
        byte[] bArr = null;
        if (this.f27500jtfZsNJMlC != 0) {
            return new zzamn(this, bArr);
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzamv
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void mo29734EcrQTnpuWeUzy(long j) {
        long j2 = this.f27500jtfZsNJMlC - 1;
        String str = zzfl.f39469zyhKqkFVOX;
        this.f27497puWeUzyhK = Math.max(0L, Math.min(j, j2));
        this.f27502oBRSAaY = 2;
        this.f27495lCixm = this.f27491EcrQTnpuWeUzy;
        this.f27494fZsNJMl = this.f27496ixm;
        this.f27499YbLdHgwGPDjtfZsN = 0L;
        this.f27492DjtfZs = this.f27500jtfZsNJMlC;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final /* synthetic */ zzamz m29735RSAaYb() {
        return this.f27493RSAaYb;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final /* synthetic */ long m29736ixm() {
        return this.f27496ixm;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final /* synthetic */ long m29737zyhKqkFVOX() {
        return this.f27491EcrQTnpuWeUzy;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00bb A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:40:0x00bc  */
    @Override // com.google.android.gms.internal.ads.zzamv
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final long mo29738qkFVOXoBRSAaY(zzafz zzafzVar) throws IOException {
        long j;
        long j2;
        long jMax;
        int i = this.f27502oBRSAaY;
        if (i == 0) {
            long jMo29377zyhKq = zzafzVar.mo29377zyhKq();
            this.f27501qkFVOXoBRSAaY = jMo29377zyhKq;
            this.f27502oBRSAaY = 1;
            long j3 = this.f27496ixm - 65307;
            if (j3 > jMo29377zyhKq) {
                return j3;
            }
        } else if (i != 1) {
            if (i == 2) {
                long j4 = this.f27495lCixm;
                long j5 = this.f27494fZsNJMl;
                if (j4 == j5) {
                    jMax = -1;
                    j2 = -1;
                } else {
                    long jMo29377zyhKq2 = zzafzVar.mo29377zyhKq();
                    zzamu zzamuVar = this.f27498zyhKqkFVOX;
                    if (zzamuVar.m29752EcrQTnpuWeUzy(zzafzVar, j5)) {
                        zzamuVar.m29753ixm(zzafzVar, false);
                        zzafzVar.mo29367lCixm();
                        long j6 = this.f27497puWeUzyhK;
                        j = 2;
                        long j7 = zzamuVar.f27517EcrQTnpuWeUzy;
                        long j8 = j6 - j7;
                        int i2 = zzamuVar.f27518RSAaYb + zzamuVar.f27523oBRSAaY;
                        if (j8 < 0 || j8 >= 72000) {
                            if (j8 < 0) {
                                this.f27494fZsNJMl = jMo29377zyhKq2;
                                this.f27492DjtfZs = j7;
                            } else {
                                this.f27495lCixm = zzafzVar.mo29377zyhKq() + ((long) i2);
                                this.f27499YbLdHgwGPDjtfZsN = j7;
                            }
                            long j9 = this.f27494fZsNJMl;
                            long j10 = this.f27495lCixm;
                            long j11 = j9 - j10;
                            if (j11 < 100000) {
                                this.f27494fZsNJMl = j10;
                                j2 = -1;
                                jMax = j10;
                            } else {
                                long jMo29377zyhKq3 = zzafzVar.mo29377zyhKq() - (((long) i2) * (j8 <= 0 ? 2L : 1L));
                                j2 = -1;
                                String str = zzfl.f39469zyhKqkFVOX;
                                jMax = Math.max(j10, Math.min(jMo29377zyhKq3 + ((j8 * j11) / (this.f27492DjtfZs - this.f27499YbLdHgwGPDjtfZsN)), j9 - 1));
                            }
                        } else {
                            jMax = -1;
                            j2 = -1;
                        }
                    } else {
                        jMax = this.f27495lCixm;
                        if (jMax == jMo29377zyhKq2) {
                            throw new IOException("No ogg page can be found.");
                        }
                        j2 = -1;
                    }
                    if (jMax != j2) {
                        return jMax;
                    }
                    this.f27502oBRSAaY = 3;
                }
                j = 2;
                if (jMax != j2) {
                    return jMax;
                }
                this.f27502oBRSAaY = 3;
            } else {
                if (i != 3) {
                    return -1L;
                }
                j2 = -1;
                j = 2;
            }
            while (true) {
                zzamu zzamuVar2 = this.f27498zyhKqkFVOX;
                zzamuVar2.m29752EcrQTnpuWeUzy(zzafzVar, j2);
                zzamuVar2.m29753ixm(zzafzVar, false);
                if (zzamuVar2.f27517EcrQTnpuWeUzy > this.f27497puWeUzyhK) {
                    zzafzVar.mo29367lCixm();
                    this.f27502oBRSAaY = 4;
                    return -(this.f27499YbLdHgwGPDjtfZsN + j);
                }
                zzafzVar.mo29374EcrQTnpuWeUz(zzamuVar2.f27518RSAaYb + zzamuVar2.f27523oBRSAaY);
                this.f27495lCixm = zzafzVar.mo29377zyhKq();
                this.f27499YbLdHgwGPDjtfZsN = zzamuVar2.f27517EcrQTnpuWeUzy;
                j2 = -1;
            }
        }
        zzamu zzamuVar3 = this.f27498zyhKqkFVOX;
        zzamuVar3.m29754zyhKqkFVOX();
        if (!zzamuVar3.m29752EcrQTnpuWeUzy(zzafzVar, -1L)) {
            throw new EOFException();
        }
        zzamuVar3.m29753ixm(zzafzVar, false);
        zzafzVar.mo29374EcrQTnpuWeUz(zzamuVar3.f27518RSAaYb + zzamuVar3.f27523oBRSAaY);
        long j12 = zzamuVar3.f27517EcrQTnpuWeUzy;
        while ((zzamuVar3.f27520zyhKqkFVOX & 4) != 4 && zzamuVar3.m29752EcrQTnpuWeUzy(zzafzVar, -1L) && zzafzVar.mo29377zyhKq() < this.f27496ixm && zzamuVar3.m29753ixm(zzafzVar, true) && zzagc.m29414RSAaYb(zzafzVar, zzamuVar3.f27518RSAaYb + zzamuVar3.f27523oBRSAaY)) {
            j12 = zzamuVar3.f27517EcrQTnpuWeUzy;
        }
        this.f27500jtfZsNJMlC = j12;
        this.f27502oBRSAaY = 4;
        return this.f27501qkFVOXoBRSAaY;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final /* synthetic */ long m29739oBRSAaY() {
        return this.f27500jtfZsNJMlC;
    }
}
