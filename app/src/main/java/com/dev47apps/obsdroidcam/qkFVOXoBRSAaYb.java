package com.dev47apps.obsdroidcam;

import com.applovin.shadow.okhttp3.internal.http2.Http2;
import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㓲ÏᒵÂჸqᓃÍᖎkᓗF㬉Vヸç㮏O㼒Õ㷬Ø㶛X㹰Þ㙸ö㮅ÒᝍäⵇoᑅBᰃíውüỊÎᏸÔ㴲ýⲏRㅙS㝉AᒄÑ㼊aᮕêᐇãᴯæ㻛YᨣÐᔨb㻍Ó, reason: invalid class name */
/* JADX INFO: loaded from: classes3.dex */
public final class qkFVOXoBRSAaYb implements Closeable {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final oBRSAaYbLdH f22529VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public int f22530RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final boolean f22531EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public boolean f22532LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final C1688ixm.EcrQTnpuWeUzy f22533jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final InterfaceC2087eUzyhKqkFVOX f22534hKqkFVOX;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public static final zyhKqkFVOX f22528zyhKqkFVO = new zyhKqkFVOX(null);

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public static final Logger f22527lCixm = Logger.getLogger(C2418Cixm.class.getName());

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㓲ÏᒵÂჸqᓃÍᖎkᓗF㬉Vヸç㮏O㼒Õ㷬Ø㶛X㹰Þ㙸ö㮅ÒᝍäⵇoᑅBᰃíውüỊÎᏸÔ㴲ýⲏRㅙS㝉AᒄÑ㼊aᮕêᐇãᴯæ㻛YᨣÐᔨb㻍Ó$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public static final class zyhKqkFVOX {
        public /* synthetic */ zyhKqkFVOX(AbstractC2384x95afd76d abstractC2384x95afd76d) {
            this();
        }

        public zyhKqkFVOX() {
        }
    }

    public qkFVOXoBRSAaYb(InterfaceC2087eUzyhKqkFVOX interfaceC2087eUzyhKqkFVOX, boolean z) {
        N.m18278jtfZsNJMlC(interfaceC2087eUzyhKqkFVOX, "sink");
        this.f22534hKqkFVOX = interfaceC2087eUzyhKqkFVOX;
        this.f22531EcrQTnpuWeUz = z;
        oBRSAaYbLdH obrsaaybldh = new oBRSAaYbLdH();
        this.f22529VOXoBRSAa = obrsaaybldh;
        this.f22530RSAaY = Http2.INITIAL_MAX_FRAME_SIZE;
        this.f22533jtfZsNJMlC = new C1688ixm.EcrQTnpuWeUzy(0, false, obrsaaybldh, 3, null);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        this.f22532LdHgwGPDjtfZsNJM = true;
        this.f22534hKqkFVOX.close();
    }

    public final synchronized void flush() {
        if (this.f22532LdHgwGPDjtfZsNJM) {
            throw new IOException("closed");
        }
        this.f22534hKqkFVOX.flush();
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final synchronized void m24819RSAaYb(boolean z, int i, oBRSAaYbLdH obrsaaybldh, int i2) {
        if (this.f22532LdHgwGPDjtfZsNJM) {
            throw new IOException("closed");
        }
        m24832oBRSAaY(i, z ? 1 : 0, obrsaaybldh, i2);
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final synchronized void m24820fZsNJMl(int i, EnumC2205ZsNJMl enumC2205ZsNJMl, byte[] bArr) {
        try {
            N.m18278jtfZsNJMlC(enumC2205ZsNJMl, "errorCode");
            N.m18278jtfZsNJMlC(bArr, "debugData");
            if (this.f22532LdHgwGPDjtfZsNJM) {
                throw new IOException("closed");
            }
            if (enumC2205ZsNJMl.m25298oBRSAaY() == -1) {
                throw new IllegalArgumentException("errorCode.httpCode == -1");
            }
            m24822lCixm(0, bArr.length + 8, 7, 0);
            this.f22534hKqkFVOX.writeInt(i);
            this.f22534hKqkFVOX.writeInt(enumC2205ZsNJMl.m25298oBRSAaY());
            if (!(bArr.length == 0)) {
                this.f22534hKqkFVOX.write(bArr);
            }
            this.f22534hKqkFVOX.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public final void m24821OXoBRS(int i, long j) {
        while (j > 0) {
            long jMin = Math.min(this.f22530RSAaY, j);
            j -= jMin;
            m24822lCixm(i, (int) jMin, 9, j == 0 ? 4 : 0);
            this.f22534hKqkFVOX.mo17002EcrQTnpuW(this.f22529VOXoBRSAa, jMin);
        }
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final void m24822lCixm(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        Logger logger = f22527lCixm;
        if (logger.isLoggable(Level.FINE)) {
            i5 = i;
            i6 = i2;
            i7 = i3;
            i8 = i4;
            logger.fine(C2418Cixm.f23325zyhKqkFVOX.m25743ixm(false, i5, i6, i7, i8));
        } else {
            i5 = i;
            i6 = i2;
            i7 = i3;
            i8 = i4;
        }
        if (i6 > this.f22530RSAaY) {
            throw new IllegalArgumentException(("FRAME_SIZE_ERROR length > " + this.f22530RSAaY + ": " + i6).toString());
        }
        if ((Integer.MIN_VALUE & i5) != 0) {
            throw new IllegalArgumentException(N.m18266DjtfZs("reserved bit set: ", Integer.valueOf(i5)).toString());
        }
        Jp.m17799vIEcrQTnpuWeU(this.f22534hKqkFVOX, i6);
        this.f22534hKqkFVOX.writeByte(i7 & 255);
        this.f22534hKqkFVOX.writeByte(i8 & 255);
        this.f22534hKqkFVOX.writeInt(Integer.MAX_VALUE & i5);
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final synchronized void m24823VOXoBRSAa(boolean z, int i, int i2) {
        if (this.f22532LdHgwGPDjtfZsNJM) {
            throw new IOException("closed");
        }
        m24822lCixm(0, 8, 6, z ? 1 : 0);
        this.f22534hKqkFVOX.writeInt(i);
        this.f22534hKqkFVOX.writeInt(i2);
        this.f22534hKqkFVOX.flush();
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final synchronized void m24824RSAaY(int i, int i2, List list) {
        N.m18278jtfZsNJMlC(list, "requestHeaders");
        if (this.f22532LdHgwGPDjtfZsNJM) {
            throw new IOException("closed");
        }
        this.f22533jtfZsNJMlC.m22926qkFVOXoBRSAaY(list);
        long size = this.f22529VOXoBRSAa.size();
        int iMin = (int) Math.min(((long) this.f22530RSAaY) - 4, size);
        long j = iMin;
        m24822lCixm(i, iMin + 4, 5, size == j ? 4 : 0);
        this.f22534hKqkFVOX.writeInt(i2 & Integer.MAX_VALUE);
        this.f22534hKqkFVOX.mo17002EcrQTnpuW(this.f22529VOXoBRSAa, j);
        if (size > j) {
            m24821OXoBRS(i, size - j);
        }
    }

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final synchronized void m24825ZsNJMlCixm(int i, EnumC2205ZsNJMl enumC2205ZsNJMl) {
        N.m18278jtfZsNJMlC(enumC2205ZsNJMl, "errorCode");
        if (this.f22532LdHgwGPDjtfZsNJM) {
            throw new IOException("closed");
        }
        if (enumC2205ZsNJMl.m25298oBRSAaY() == -1) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        m24822lCixm(i, 4, 3, 0);
        this.f22534hKqkFVOX.writeInt(enumC2205ZsNJMl.m25298oBRSAaY());
        this.f22534hKqkFVOX.flush();
    }

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public final synchronized void m24826OXoBRSAa(C0848ki c0848ki) {
        int i;
        try {
            N.m18278jtfZsNJMlC(c0848ki, "settings");
            if (this.f22532LdHgwGPDjtfZsNJM) {
                throw new IOException("closed");
            }
            int i2 = 0;
            m24822lCixm(0, c0848ki.m20648lCixm() * 6, 4, 0);
            while (i2 < 10) {
                int i3 = i2 + 1;
                if (c0848ki.m20652jtfZsNJMlC(i2)) {
                    if (i2 != 4) {
                        i = i2 != 7 ? i2 : 4;
                    } else {
                        i = 3;
                    }
                    this.f22534hKqkFVOX.writeShort(i);
                    this.f22534hKqkFVOX.writeInt(c0848ki.m20651zyhKqkFVOX(i2));
                }
                i2 = i3;
            }
            this.f22534hKqkFVOX.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final synchronized void m24827ixm() {
        try {
            if (this.f22532LdHgwGPDjtfZsNJM) {
                throw new IOException("closed");
            }
            if (this.f22531EcrQTnpuWeUz) {
                Logger logger = f22527lCixm;
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine(Jp.m17827ixm(N.m18266DjtfZs(">> CONNECTION ", C2418Cixm.f23322EcrQTnpuWeUzy.mo20800zyhKqkFVOX()), new Object[0]));
                }
                this.f22534hKqkFVOX.mo18306eUzyhK(C2418Cixm.f23322EcrQTnpuWeUzy);
                this.f22534hKqkFVOX.flush();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final int m24828EcrQTnpuWeUz() {
        return this.f22530RSAaY;
    }

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public final synchronized void m24829YbLdHgw(int i, long j) {
        if (this.f22532LdHgwGPDjtfZsNJM) {
            throw new IOException("closed");
        }
        if (j == 0 || j > 2147483647L) {
            throw new IllegalArgumentException(N.m18266DjtfZs("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: ", Long.valueOf(j)).toString());
        }
        m24822lCixm(i, 4, 8, 0);
        this.f22534hKqkFVOX.writeInt((int) j);
        this.f22534hKqkFVOX.flush();
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final synchronized void m24830zyhKqkFVOX(C0848ki c0848ki) {
        try {
            N.m18278jtfZsNJMlC(c0848ki, "peerSettings");
            if (this.f22532LdHgwGPDjtfZsNJM) {
                throw new IOException("closed");
            }
            this.f22530RSAaY = c0848ki.m20654oBRSAaY(this.f22530RSAaY);
            if (c0848ki.m20646EcrQTnpuWeUzy() != -1) {
                this.f22533jtfZsNJMlC.m22927oBRSAaY(c0848ki.m20646EcrQTnpuWeUzy());
            }
            m24822lCixm(0, 0, 4, 1);
            this.f22534hKqkFVOX.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final synchronized void m24831YbLdHgwGPDjtfZsN(boolean z, int i, List list) {
        N.m18278jtfZsNJMlC(list, "headerBlock");
        if (this.f22532LdHgwGPDjtfZsNJM) {
            throw new IOException("closed");
        }
        this.f22533jtfZsNJMlC.m22926qkFVOXoBRSAaY(list);
        long size = this.f22529VOXoBRSAa.size();
        long jMin = Math.min(this.f22530RSAaY, size);
        int i2 = size == jMin ? 4 : 0;
        if (z) {
            i2 |= 1;
        }
        m24822lCixm(i, (int) jMin, 1, i2);
        this.f22534hKqkFVOX.mo17002EcrQTnpuW(this.f22529VOXoBRSAa, jMin);
        if (size > jMin) {
            m24821OXoBRS(i, size - jMin);
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void m24832oBRSAaY(int i, int i2, oBRSAaYbLdH obrsaaybldh, int i3) {
        m24822lCixm(i, i3, 0, i2);
        if (i3 > 0) {
            InterfaceC2087eUzyhKqkFVOX interfaceC2087eUzyhKqkFVOX = this.f22534hKqkFVOX;
            N.m18273ixm(obrsaaybldh);
            interfaceC2087eUzyhKqkFVOX.mo17002EcrQTnpuW(obrsaaybldh, i3);
        }
    }
}
