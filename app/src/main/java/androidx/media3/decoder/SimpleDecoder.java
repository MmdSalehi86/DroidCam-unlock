package androidx.media3.decoder;

import androidx.media3.common.util.Assertions;
import androidx.media3.decoder.DecoderException;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.decoder.DecoderOutputBuffer;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes.dex */
public abstract class SimpleDecoder<I extends DecoderInputBuffer, O extends DecoderOutputBuffer, E extends DecoderException> implements Decoder<I, O, E> {

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public boolean f8661DjtfZs;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public DecoderException f8663fZsNJMl;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public DecoderInputBuffer f8664lCixm;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public int f8665qkFVOXoB;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public int f8667puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Thread f8668zyhKqkFVOX;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public boolean f8669YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final DecoderOutputBuffer[] f8671jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public int f8672qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final DecoderInputBuffer[] f8673oBRSAaY;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Object f8660EcrQTnpuWeUzy = new Object();

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public long f8670zyhKq = -9223372036854775807L;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final ArrayDeque f8666ixm = new ArrayDeque();

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final ArrayDeque f8662RSAaYb = new ArrayDeque();

    public SimpleDecoder(DecoderInputBuffer[] decoderInputBufferArr, DecoderOutputBuffer[] decoderOutputBufferArr) {
        this.f8673oBRSAaY = decoderInputBufferArr;
        this.f8672qkFVOXoBRSAaY = decoderInputBufferArr.length;
        for (int i = 0; i < this.f8672qkFVOXoBRSAaY; i++) {
            this.f8673oBRSAaY[i] = mo8803fZsNJMl();
        }
        this.f8671jtfZsNJMlC = decoderOutputBufferArr;
        this.f8667puWeUzyhK = decoderOutputBufferArr.length;
        for (int i2 = 0; i2 < this.f8667puWeUzyhK; i2++) {
            this.f8671jtfZsNJMlC[i2] = mo8812YbLdHgwGPDjtfZsN();
        }
        Thread thread = new Thread("ExoPlayer:SimpleDecoder") { // from class: androidx.media3.decoder.SimpleDecoder.1
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                SimpleDecoder.this.m8807sNJMlCixm();
            }
        };
        this.f8668zyhKqkFVOX = thread;
        thread.start();
    }

    @Override // androidx.media3.decoder.Decoder
    public final void flush() {
        synchronized (this.f8660EcrQTnpuWeUzy) {
            try {
                this.f8669YbLdHgwGPDjtfZsN = true;
                this.f8665qkFVOXoB = 0;
                DecoderInputBuffer decoderInputBuffer = this.f8664lCixm;
                if (decoderInputBuffer != null) {
                    m8811ixm(decoderInputBuffer);
                    this.f8664lCixm = null;
                }
                while (!this.f8666ixm.isEmpty()) {
                    m8811ixm((DecoderInputBuffer) this.f8666ixm.removeFirst());
                }
                while (!this.f8662RSAaYb.isEmpty()) {
                    ((DecoderOutputBuffer) this.f8662RSAaYb.removeFirst()).mo8799lCixm();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.media3.decoder.Decoder
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final void mo8788EcrQTnpuWeUzy(long j) {
        synchronized (this.f8660EcrQTnpuWeUzy) {
            try {
                Assertions.m8065qkFVOXoBRSAaY(this.f8672qkFVOXoBRSAaY == this.f8673oBRSAaY.length || this.f8669YbLdHgwGPDjtfZsN);
                this.f8670zyhKq = j;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public abstract DecoderException mo8802DjtfZs(Throwable th);

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public abstract DecoderInputBuffer mo8803fZsNJMl();

    @Override // androidx.media3.decoder.Decoder
    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final DecoderOutputBuffer mo8790zyhKqkFVOX() {
        synchronized (this.f8660EcrQTnpuWeUzy) {
            try {
                m8808DjtfZsNJMl();
                if (this.f8662RSAaYb.isEmpty()) {
                    return null;
                }
                return (DecoderOutputBuffer) this.f8662RSAaYb.removeFirst();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final boolean m8805lCixm() {
        return !this.f8666ixm.isEmpty() && this.f8667puWeUzyhK > 0;
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public void m8806lCixm(DecoderOutputBuffer decoderOutputBuffer) {
        synchronized (this.f8660EcrQTnpuWeUzy) {
            m8816xm(decoderOutputBuffer);
            m8817OXoBRSAaYbL();
        }
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public final void m8807sNJMlCixm() {
        do {
            try {
            } catch (InterruptedException e) {
                throw new IllegalStateException(e);
            }
        } while (m8813zyhKq());
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final void m8808DjtfZsNJMl() throws DecoderException {
        DecoderException decoderException = this.f8663fZsNJMl;
        if (decoderException != null) {
            throw decoderException;
        }
    }

    @Override // androidx.media3.decoder.Decoder
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final DecoderInputBuffer mo8792oBRSAaY() {
        DecoderInputBuffer decoderInputBuffer;
        synchronized (this.f8660EcrQTnpuWeUzy) {
            m8808DjtfZsNJMl();
            Assertions.m8065qkFVOXoBRSAaY(this.f8664lCixm == null);
            int i = this.f8672qkFVOXoBRSAaY;
            if (i == 0) {
                decoderInputBuffer = null;
            } else {
                DecoderInputBuffer[] decoderInputBufferArr = this.f8673oBRSAaY;
                int i2 = i - 1;
                this.f8672qkFVOXoBRSAaY = i2;
                decoderInputBuffer = decoderInputBufferArr[i2];
            }
            this.f8664lCixm = decoderInputBuffer;
        }
        return decoderInputBuffer;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public abstract DecoderException mo8810qkFVOXoB(DecoderInputBuffer decoderInputBuffer, DecoderOutputBuffer decoderOutputBuffer, boolean z);

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final void m8811ixm(DecoderInputBuffer decoderInputBuffer) {
        decoderInputBuffer.mo8780YbLdHgwGPDjtfZsN();
        DecoderInputBuffer[] decoderInputBufferArr = this.f8673oBRSAaY;
        int i = this.f8672qkFVOXoBRSAaY;
        this.f8672qkFVOXoBRSAaY = i + 1;
        decoderInputBufferArr[i] = decoderInputBuffer;
    }

    @Override // androidx.media3.decoder.Decoder
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public void mo8789ixm() {
        synchronized (this.f8660EcrQTnpuWeUzy) {
            this.f8661DjtfZs = true;
            this.f8660EcrQTnpuWeUzy.notify();
        }
        try {
            this.f8668zyhKqkFVOX.join();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public abstract DecoderOutputBuffer mo8812YbLdHgwGPDjtfZsN();

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final boolean m8813zyhKq() {
        DecoderException decoderExceptionMo8802DjtfZs;
        synchronized (this.f8660EcrQTnpuWeUzy) {
            while (!this.f8661DjtfZs && !m8805lCixm()) {
                try {
                    this.f8660EcrQTnpuWeUzy.wait();
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (this.f8661DjtfZs) {
                return false;
            }
            DecoderInputBuffer decoderInputBuffer = (DecoderInputBuffer) this.f8666ixm.removeFirst();
            DecoderOutputBuffer[] decoderOutputBufferArr = this.f8671jtfZsNJMlC;
            int i = this.f8667puWeUzyhK - 1;
            this.f8667puWeUzyhK = i;
            DecoderOutputBuffer decoderOutputBuffer = decoderOutputBufferArr[i];
            boolean z = this.f8669YbLdHgwGPDjtfZsN;
            this.f8669YbLdHgwGPDjtfZsN = false;
            if (decoderInputBuffer.m8776EcrQTnpuWeU()) {
                decoderOutputBuffer.m8775fZsNJMl(4);
            } else {
                decoderOutputBuffer.f8659EcrQTnpuWeUz = decoderInputBuffer.f8654jtfZsNJMlC;
                if (decoderInputBuffer.m8782zyhKqkFVOX()) {
                    decoderOutputBuffer.m8775fZsNJMl(134217728);
                }
                if (!m8818zyhKqkFVOX(decoderInputBuffer.f8654jtfZsNJMlC)) {
                    decoderOutputBuffer.f8658RSAaY = true;
                }
                try {
                    decoderExceptionMo8802DjtfZs = mo8810qkFVOXoB(decoderInputBuffer, decoderOutputBuffer, z);
                } catch (OutOfMemoryError e) {
                    decoderExceptionMo8802DjtfZs = mo8802DjtfZs(e);
                } catch (RuntimeException e2) {
                    decoderExceptionMo8802DjtfZs = mo8802DjtfZs(e2);
                }
                if (decoderExceptionMo8802DjtfZs != null) {
                    synchronized (this.f8660EcrQTnpuWeUzy) {
                        this.f8663fZsNJMl = decoderExceptionMo8802DjtfZs;
                    }
                    return false;
                }
            }
            synchronized (this.f8660EcrQTnpuWeUzy) {
                try {
                    if (this.f8669YbLdHgwGPDjtfZsN) {
                        decoderOutputBuffer.mo8799lCixm();
                    } else if (decoderOutputBuffer.f8658RSAaY) {
                        this.f8665qkFVOXoB++;
                        decoderOutputBuffer.mo8799lCixm();
                    } else {
                        decoderOutputBuffer.f8657VOXoBRSAa = this.f8665qkFVOXoB;
                        this.f8665qkFVOXoB = 0;
                        this.f8662RSAaYb.addLast(decoderOutputBuffer);
                    }
                    m8811ixm(decoderInputBuffer);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public final void m8814AaYbLdHgwGPDjtfZ(int i) {
        Assertions.m8065qkFVOXoBRSAaY(this.f8672qkFVOXoBRSAaY == this.f8673oBRSAaY.length);
        for (DecoderInputBuffer decoderInputBuffer : this.f8673oBRSAaY) {
            decoderInputBuffer.m8798xm(i);
        }
    }

    @Override // androidx.media3.decoder.Decoder
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final void mo8791qkFVOXoBRSAaY(DecoderInputBuffer decoderInputBuffer) {
        synchronized (this.f8660EcrQTnpuWeUzy) {
            m8808DjtfZsNJMl();
            Assertions.m8063zyhKqkFVOX(decoderInputBuffer == this.f8664lCixm);
            this.f8666ixm.addLast(decoderInputBuffer);
            m8817OXoBRSAaYbL();
            this.f8664lCixm = null;
        }
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public final void m8816xm(DecoderOutputBuffer decoderOutputBuffer) {
        decoderOutputBuffer.mo8780YbLdHgwGPDjtfZsN();
        DecoderOutputBuffer[] decoderOutputBufferArr = this.f8671jtfZsNJMlC;
        int i = this.f8667puWeUzyhK;
        this.f8667puWeUzyhK = i + 1;
        decoderOutputBufferArr[i] = decoderOutputBuffer;
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final void m8817OXoBRSAaYbL() {
        if (m8805lCixm()) {
            this.f8660EcrQTnpuWeUzy.notify();
        }
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final boolean m8818zyhKqkFVOX(long j) {
        boolean z;
        synchronized (this.f8660EcrQTnpuWeUzy) {
            long j2 = this.f8670zyhKq;
            z = j2 == -9223372036854775807L || j >= j2;
        }
        return z;
    }
}
