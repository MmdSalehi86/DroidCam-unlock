package com.dev47apps.obsdroidcam;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ếbᦾÓỷLὼd㹐H㺻ì㐨gẢwဏá㯖GἨPᏫD㿧jㇲÇ㾄t㫴âᜟÛⷔf㤹Áၵà㩝Z㓘èጾÙ㤌sⲎNᕊJᇥÀᆛð, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C1874bLdHgwGPDjtfZsNJ extends C1482ym {

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static final long f21763DjtfZs;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static final ReentrantLock f21764fZsNJMl;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static final zyhKqkFVOX f21765lCixm = new zyhKqkFVOX(null);

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static final long f21766qkFVOXoB;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static final Condition f21767YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public static C1874bLdHgwGPDjtfZsNJ f21768zyhKq;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public long f21769puWeUzyhK;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public int f21770jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public C1874bLdHgwGPDjtfZsNJ f21771qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ếbᦾÓỷLὼd㹐H㺻ì㐨gẢwဏá㯖GἨPᏫD㿧jㇲÇ㾄t㫴âᜟÛⷔf㤹Áၵà㩝Z㓘èጾÙ㤌sⲎNᕊJᇥÀᆛð$ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: invalid class name */
    public static final class EcrQTnpuWeUzy extends Thread {
        public EcrQTnpuWeUzy() {
            super("Okio Watchdog");
            setDaemon(true);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (true) {
                try {
                    ReentrantLock reentrantLockM23938oBRSAaY = C1874bLdHgwGPDjtfZsNJ.f21765lCixm.m23938oBRSAaY();
                    reentrantLockM23938oBRSAaY.lock();
                    try {
                        C1874bLdHgwGPDjtfZsNJ c1874bLdHgwGPDjtfZsNJM23935ixm = C1874bLdHgwGPDjtfZsNJ.f21765lCixm.m23935ixm();
                        if (c1874bLdHgwGPDjtfZsNJM23935ixm == C1874bLdHgwGPDjtfZsNJ.f21768zyhKq) {
                            zyhKqkFVOX unused = C1874bLdHgwGPDjtfZsNJ.f21765lCixm;
                            C1874bLdHgwGPDjtfZsNJ.f21768zyhKq = null;
                            reentrantLockM23938oBRSAaY.unlock();
                            return;
                        } else {
                            Ho ho = Ho.f16996zyhKqkFVOX;
                            reentrantLockM23938oBRSAaY.unlock();
                            if (c1874bLdHgwGPDjtfZsNJM23935ixm != null) {
                                c1874bLdHgwGPDjtfZsNJM23935ixm.mo17944RSAaY();
                            }
                        }
                    } catch (Throwable th) {
                        reentrantLockM23938oBRSAaY.unlock();
                        throw th;
                    }
                } catch (InterruptedException unused2) {
                    continue;
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ếbᦾÓỷLὼd㹐H㺻ì㐨gẢwဏá㯖GἨPᏫD㿧jㇲÇ㾄t㫴âᜟÛⷔf㤹Áၵà㩝Z㓘èጾÙ㤌sⲎNᕊJᇥÀᆛð$Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: invalid class name */
    public static final class RSAaYb implements Rj {

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public final /* synthetic */ Rj f21772EcrQTnpuWeUz;

        public RSAaYb(Rj rj) {
            this.f21772EcrQTnpuWeUz = rj;
        }

        @Override // com.dev47apps.obsdroidcam.Rj, java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
        public void close() throws IOException {
            C1874bLdHgwGPDjtfZsNJ c1874bLdHgwGPDjtfZsNJ = C1874bLdHgwGPDjtfZsNJ.this;
            Rj rj = this.f21772EcrQTnpuWeUz;
            c1874bLdHgwGPDjtfZsNJ.m23928xm();
            try {
                try {
                    rj.close();
                    Ho ho = Ho.f16996zyhKqkFVOX;
                    if (c1874bLdHgwGPDjtfZsNJ.m23926sNJMlCixm()) {
                        throw c1874bLdHgwGPDjtfZsNJ.m23924EcrQTnpuWeU(null);
                    }
                } catch (IOException e) {
                    if (!c1874bLdHgwGPDjtfZsNJ.m23926sNJMlCixm()) {
                        throw e;
                    }
                    throw c1874bLdHgwGPDjtfZsNJ.m23924EcrQTnpuWeU(e);
                }
            } catch (Throwable th) {
                c1874bLdHgwGPDjtfZsNJ.m23926sNJMlCixm();
                throw th;
            }
        }

        @Override // com.dev47apps.obsdroidcam.Rj
        public long read(oBRSAaYbLdH obrsaaybldh, long j) throws IOException {
            N.m18278jtfZsNJMlC(obrsaaybldh, "sink");
            C1874bLdHgwGPDjtfZsNJ c1874bLdHgwGPDjtfZsNJ = C1874bLdHgwGPDjtfZsNJ.this;
            Rj rj = this.f21772EcrQTnpuWeUz;
            c1874bLdHgwGPDjtfZsNJ.m23928xm();
            try {
                try {
                    long j2 = rj.read(obrsaaybldh, j);
                    if (c1874bLdHgwGPDjtfZsNJ.m23926sNJMlCixm()) {
                        throw c1874bLdHgwGPDjtfZsNJ.m23924EcrQTnpuWeU(null);
                    }
                    return j2;
                } catch (IOException e) {
                    if (c1874bLdHgwGPDjtfZsNJ.m23926sNJMlCixm()) {
                        throw c1874bLdHgwGPDjtfZsNJ.m23924EcrQTnpuWeU(e);
                    }
                    throw e;
                }
            } catch (Throwable th) {
                c1874bLdHgwGPDjtfZsNJ.m23926sNJMlCixm();
                throw th;
            }
        }

        public String toString() {
            return "AsyncTimeout.source(" + this.f21772EcrQTnpuWeUz + ')';
        }

        @Override // com.dev47apps.obsdroidcam.Rj
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public C1874bLdHgwGPDjtfZsNJ timeout() {
            return C1874bLdHgwGPDjtfZsNJ.this;
        }
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ếbᦾÓỷLὼd㹐H㺻ì㐨gẢwဏá㯖GἨPᏫD㿧jㇲÇ㾄t㫴âᜟÛⷔf㤹Áၵà㩝Z㓘èጾÙ㤌sⲎNᕊJᇥÀᆛð$Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: invalid class name */
    public static final class ixm implements InterfaceC1524zj {

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public final /* synthetic */ InterfaceC1524zj f21774EcrQTnpuWeUz;

        public ixm(InterfaceC1524zj interfaceC1524zj) {
            this.f21774EcrQTnpuWeUz = interfaceC1524zj;
        }

        @Override // com.dev47apps.obsdroidcam.InterfaceC1524zj, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            C1874bLdHgwGPDjtfZsNJ c1874bLdHgwGPDjtfZsNJ = C1874bLdHgwGPDjtfZsNJ.this;
            InterfaceC1524zj interfaceC1524zj = this.f21774EcrQTnpuWeUz;
            c1874bLdHgwGPDjtfZsNJ.m23928xm();
            try {
                try {
                    interfaceC1524zj.close();
                    Ho ho = Ho.f16996zyhKqkFVOX;
                    if (c1874bLdHgwGPDjtfZsNJ.m23926sNJMlCixm()) {
                        throw c1874bLdHgwGPDjtfZsNJ.m23924EcrQTnpuWeU(null);
                    }
                } catch (IOException e) {
                    if (!c1874bLdHgwGPDjtfZsNJ.m23926sNJMlCixm()) {
                        throw e;
                    }
                    throw c1874bLdHgwGPDjtfZsNJ.m23924EcrQTnpuWeU(e);
                }
            } catch (Throwable th) {
                c1874bLdHgwGPDjtfZsNJ.m23926sNJMlCixm();
                throw th;
            }
        }

        @Override // com.dev47apps.obsdroidcam.InterfaceC1524zj, java.io.Flushable
        public void flush() throws IOException {
            C1874bLdHgwGPDjtfZsNJ c1874bLdHgwGPDjtfZsNJ = C1874bLdHgwGPDjtfZsNJ.this;
            InterfaceC1524zj interfaceC1524zj = this.f21774EcrQTnpuWeUz;
            c1874bLdHgwGPDjtfZsNJ.m23928xm();
            try {
                try {
                    interfaceC1524zj.flush();
                    Ho ho = Ho.f16996zyhKqkFVOX;
                    if (c1874bLdHgwGPDjtfZsNJ.m23926sNJMlCixm()) {
                        throw c1874bLdHgwGPDjtfZsNJ.m23924EcrQTnpuWeU(null);
                    }
                } catch (IOException e) {
                    if (!c1874bLdHgwGPDjtfZsNJ.m23926sNJMlCixm()) {
                        throw e;
                    }
                    throw c1874bLdHgwGPDjtfZsNJ.m23924EcrQTnpuWeU(e);
                }
            } catch (Throwable th) {
                c1874bLdHgwGPDjtfZsNJ.m23926sNJMlCixm();
                throw th;
            }
        }

        public String toString() {
            return "AsyncTimeout.sink(" + this.f21774EcrQTnpuWeUz + ')';
        }

        @Override // com.dev47apps.obsdroidcam.InterfaceC1524zj
        /* JADX INFO: renamed from: ፓÊ㔑Ü㞈ÆችªタºᡥE㨲cリr㻠îᓤQႥø㬜TᘸnኳÌ㻯pᇷu㽜Wᡵõ */
        public void mo17002EcrQTnpuW(oBRSAaYbLdH obrsaaybldh, long j) throws IOException {
            N.m18278jtfZsNJMlC(obrsaaybldh, "source");
            AbstractC2416oBRSAaY.m25733EcrQTnpuWeUzy(obrsaaybldh.size(), 0L, j);
            while (true) {
                long j2 = 0;
                if (j <= 0) {
                    return;
                }
                C0758ih c0758ih = obrsaaybldh.f22092hKqkFVOX;
                N.m18273ixm(c0758ih);
                while (j2 < 65536) {
                    j2 += (long) (c0758ih.f19217ixm - c0758ih.f19215EcrQTnpuWeUzy);
                    if (j2 >= j) {
                        j2 = j;
                        break;
                    } else {
                        c0758ih = c0758ih.f19219jtfZsNJMlC;
                        N.m18273ixm(c0758ih);
                    }
                }
                C1874bLdHgwGPDjtfZsNJ c1874bLdHgwGPDjtfZsNJ = C1874bLdHgwGPDjtfZsNJ.this;
                InterfaceC1524zj interfaceC1524zj = this.f21774EcrQTnpuWeUz;
                c1874bLdHgwGPDjtfZsNJ.m23928xm();
                try {
                    try {
                        interfaceC1524zj.mo17002EcrQTnpuW(obrsaaybldh, j2);
                        Ho ho = Ho.f16996zyhKqkFVOX;
                        if (c1874bLdHgwGPDjtfZsNJ.m23926sNJMlCixm()) {
                            throw c1874bLdHgwGPDjtfZsNJ.m23924EcrQTnpuWeU(null);
                        }
                        j -= j2;
                    } catch (IOException e) {
                        if (!c1874bLdHgwGPDjtfZsNJ.m23926sNJMlCixm()) {
                            throw e;
                        }
                        throw c1874bLdHgwGPDjtfZsNJ.m23924EcrQTnpuWeU(e);
                    }
                } catch (Throwable th) {
                    c1874bLdHgwGPDjtfZsNJ.m23926sNJMlCixm();
                    throw th;
                }
            }
        }

        @Override // com.dev47apps.obsdroidcam.InterfaceC1524zj
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public C1874bLdHgwGPDjtfZsNJ timeout() {
            return C1874bLdHgwGPDjtfZsNJ.this;
        }
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ếbᦾÓỷLὼd㹐H㺻ì㐨gẢwဏá㯖GἨPᏫD㿧jㇲÇ㾄t㫴âᜟÛⷔf㤹Áၵà㩝Z㓘èጾÙ㤌sⲎNᕊJᇥÀᆛð$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public static final class zyhKqkFVOX {
        public /* synthetic */ zyhKqkFVOX(AbstractC2384x95afd76d abstractC2384x95afd76d) {
            this();
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final Condition m23934RSAaYb() {
            return C1874bLdHgwGPDjtfZsNJ.f21767YbLdHgwGPDjtfZsN;
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final C1874bLdHgwGPDjtfZsNJ m23935ixm() throws InterruptedException {
            C1874bLdHgwGPDjtfZsNJ c1874bLdHgwGPDjtfZsNJ = C1874bLdHgwGPDjtfZsNJ.f21768zyhKq;
            N.m18273ixm(c1874bLdHgwGPDjtfZsNJ);
            C1874bLdHgwGPDjtfZsNJ c1874bLdHgwGPDjtfZsNJ2 = c1874bLdHgwGPDjtfZsNJ.f21771qkFVOXoBRSAaY;
            if (c1874bLdHgwGPDjtfZsNJ2 == null) {
                long jNanoTime = System.nanoTime();
                m23934RSAaYb().await(C1874bLdHgwGPDjtfZsNJ.f21763DjtfZs, TimeUnit.MILLISECONDS);
                C1874bLdHgwGPDjtfZsNJ c1874bLdHgwGPDjtfZsNJ3 = C1874bLdHgwGPDjtfZsNJ.f21768zyhKq;
                N.m18273ixm(c1874bLdHgwGPDjtfZsNJ3);
                if (c1874bLdHgwGPDjtfZsNJ3.f21771qkFVOXoBRSAaY != null || System.nanoTime() - jNanoTime < C1874bLdHgwGPDjtfZsNJ.f21766qkFVOXoB) {
                    return null;
                }
                return C1874bLdHgwGPDjtfZsNJ.f21768zyhKq;
            }
            long jM23929hKqkFVOX = c1874bLdHgwGPDjtfZsNJ2.m23929hKqkFVOX(System.nanoTime());
            if (jM23929hKqkFVOX > 0) {
                m23934RSAaYb().await(jM23929hKqkFVOX, TimeUnit.NANOSECONDS);
                return null;
            }
            C1874bLdHgwGPDjtfZsNJ c1874bLdHgwGPDjtfZsNJ4 = C1874bLdHgwGPDjtfZsNJ.f21768zyhKq;
            N.m18273ixm(c1874bLdHgwGPDjtfZsNJ4);
            c1874bLdHgwGPDjtfZsNJ4.f21771qkFVOXoBRSAaY = c1874bLdHgwGPDjtfZsNJ2.f21771qkFVOXoBRSAaY;
            c1874bLdHgwGPDjtfZsNJ2.f21771qkFVOXoBRSAaY = null;
            c1874bLdHgwGPDjtfZsNJ2.f21770jtfZsNJMlC = 2;
            return c1874bLdHgwGPDjtfZsNJ2;
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public final void m23936jtfZsNJMlC(C1874bLdHgwGPDjtfZsNJ c1874bLdHgwGPDjtfZsNJ, long j, boolean z) {
            if (C1874bLdHgwGPDjtfZsNJ.f21768zyhKq == null) {
                C1874bLdHgwGPDjtfZsNJ.f21768zyhKq = new C1874bLdHgwGPDjtfZsNJ();
                new EcrQTnpuWeUzy().start();
            }
            long jNanoTime = System.nanoTime();
            if (j != 0 && z) {
                c1874bLdHgwGPDjtfZsNJ.f21769puWeUzyhK = Math.min(j, c1874bLdHgwGPDjtfZsNJ.mo21970ixm() - jNanoTime) + jNanoTime;
            } else if (j != 0) {
                c1874bLdHgwGPDjtfZsNJ.f21769puWeUzyhK = j + jNanoTime;
            } else {
                if (!z) {
                    throw new AssertionError();
                }
                c1874bLdHgwGPDjtfZsNJ.f21769puWeUzyhK = c1874bLdHgwGPDjtfZsNJ.mo21970ixm();
            }
            long jM23929hKqkFVOX = c1874bLdHgwGPDjtfZsNJ.m23929hKqkFVOX(jNanoTime);
            C1874bLdHgwGPDjtfZsNJ c1874bLdHgwGPDjtfZsNJ2 = C1874bLdHgwGPDjtfZsNJ.f21768zyhKq;
            N.m18273ixm(c1874bLdHgwGPDjtfZsNJ2);
            while (c1874bLdHgwGPDjtfZsNJ2.f21771qkFVOXoBRSAaY != null) {
                C1874bLdHgwGPDjtfZsNJ c1874bLdHgwGPDjtfZsNJ3 = c1874bLdHgwGPDjtfZsNJ2.f21771qkFVOXoBRSAaY;
                N.m18273ixm(c1874bLdHgwGPDjtfZsNJ3);
                if (jM23929hKqkFVOX < c1874bLdHgwGPDjtfZsNJ3.m23929hKqkFVOX(jNanoTime)) {
                    break;
                }
                c1874bLdHgwGPDjtfZsNJ2 = c1874bLdHgwGPDjtfZsNJ2.f21771qkFVOXoBRSAaY;
                N.m18273ixm(c1874bLdHgwGPDjtfZsNJ2);
            }
            c1874bLdHgwGPDjtfZsNJ.f21771qkFVOXoBRSAaY = c1874bLdHgwGPDjtfZsNJ2.f21771qkFVOXoBRSAaY;
            c1874bLdHgwGPDjtfZsNJ2.f21771qkFVOXoBRSAaY = c1874bLdHgwGPDjtfZsNJ;
            if (c1874bLdHgwGPDjtfZsNJ2 == C1874bLdHgwGPDjtfZsNJ.f21768zyhKq) {
                m23934RSAaYb().signal();
            }
        }

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public final void m23937qkFVOXoBRSAaY(C1874bLdHgwGPDjtfZsNJ c1874bLdHgwGPDjtfZsNJ) {
            for (C1874bLdHgwGPDjtfZsNJ c1874bLdHgwGPDjtfZsNJ2 = C1874bLdHgwGPDjtfZsNJ.f21768zyhKq; c1874bLdHgwGPDjtfZsNJ2 != null; c1874bLdHgwGPDjtfZsNJ2 = c1874bLdHgwGPDjtfZsNJ2.f21771qkFVOXoBRSAaY) {
                if (c1874bLdHgwGPDjtfZsNJ2.f21771qkFVOXoBRSAaY == c1874bLdHgwGPDjtfZsNJ) {
                    c1874bLdHgwGPDjtfZsNJ2.f21771qkFVOXoBRSAaY = c1874bLdHgwGPDjtfZsNJ.f21771qkFVOXoBRSAaY;
                    c1874bLdHgwGPDjtfZsNJ.f21771qkFVOXoBRSAaY = null;
                    return;
                }
            }
            throw new IllegalStateException("node was not found in the queue");
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final ReentrantLock m23938oBRSAaY() {
            return C1874bLdHgwGPDjtfZsNJ.f21764fZsNJMl;
        }

        public zyhKqkFVOX() {
        }
    }

    static {
        ReentrantLock reentrantLock = new ReentrantLock();
        f21764fZsNJMl = reentrantLock;
        Condition conditionNewCondition = reentrantLock.newCondition();
        N.m18281oBRSAaY(conditionNewCondition, "newCondition(...)");
        f21767YbLdHgwGPDjtfZsN = conditionNewCondition;
        long millis = TimeUnit.SECONDS.toMillis(60L);
        f21763DjtfZs = millis;
        f21766qkFVOXoB = TimeUnit.MILLISECONDS.toNanos(millis);
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final IOException m23924EcrQTnpuWeU(IOException iOException) {
        return mo17945AaYbLdHgwGPDjtfZ(iOException);
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final Rj m23925VOXoBRSAa(Rj rj) {
        N.m18278jtfZsNJMlC(rj, "source");
        return new RSAaYb(rj);
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ */
    public void mo17944RSAaY() {
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public final boolean m23926sNJMlCixm() {
        ReentrantLock reentrantLock = f21764fZsNJMl;
        reentrantLock.lock();
        try {
            int i = this.f21770jtfZsNJMlC;
            this.f21770jtfZsNJMlC = 0;
            if (i != 1) {
                return i == 2;
            }
            f21765lCixm.m23937qkFVOXoBRSAaY(this);
            return false;
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final InterfaceC1524zj m23927EcrQTnpuWeUz(InterfaceC1524zj interfaceC1524zj) {
        N.m18278jtfZsNJMlC(interfaceC1524zj, "sink");
        return new ixm(interfaceC1524zj);
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è */
    public IOException mo17945AaYbLdHgwGPDjtfZ(IOException iOException) {
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public final void m23928xm() {
        long jM21971puWeUzyhK = m21971puWeUzyhK();
        boolean zMo21975oBRSAaY = mo21975oBRSAaY();
        if (jM21971puWeUzyhK != 0 || zMo21975oBRSAaY) {
            ReentrantLock reentrantLock = f21764fZsNJMl;
            reentrantLock.lock();
            try {
                if (this.f21770jtfZsNJMlC != 0) {
                    throw new IllegalStateException("Unbalanced enter/exit");
                }
                this.f21770jtfZsNJMlC = 1;
                f21765lCixm.m23936jtfZsNJMlC(this, jM21971puWeUzyhK, zMo21975oBRSAaY);
                Ho ho = Ho.f16996zyhKqkFVOX;
                reentrantLock.unlock();
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final long m23929hKqkFVOX(long j) {
        return this.f21769puWeUzyhK - j;
    }
}
