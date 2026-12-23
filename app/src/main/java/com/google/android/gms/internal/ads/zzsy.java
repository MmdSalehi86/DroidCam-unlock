package com.google.android.gms.internal.ads;

import android.media.AudioDeviceInfo;
import android.media.AudioTrack;
import android.media.metrics.LogSessionId;
import android.os.Build;
import android.os.Handler;
import java.nio.ByteBuffer;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public final class zzsy implements zzqv {

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public static int f44548DjtfZsNJMl;

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public static ScheduledExecutorService f44549OXoBRSAaYbL;

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public static final Object f44550zyhKqkFVOX = new Object();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzre f44551EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public long f44552DjtfZs;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public zzsp f44553RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public boolean f44554fZsNJMl;

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final zztc f44555EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final zzef f44556lCixm = new zzef(Thread.currentThread());

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public boolean f44557RSAaYbLdHgwGP;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public int f44558qkFVOXoB;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final float f44559ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final zzsx f44560puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final AudioTrack f44561zyhKqkFVOX;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public long f44562YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public int f44563zyhKq;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final boolean f44564jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final int f44565qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final zztf f44566oBRSAaY;

    /* JADX WARN: Multi-variable type inference failed */
    public zzsy(AudioTrack audioTrack, zzre zzreVar, zztc zztcVar, float f, zzdo zzdoVar) {
        this.f44561zyhKqkFVOX = audioTrack;
        this.f44551EcrQTnpuWeUzy = zzreVar;
        this.f44559ixm = f;
        this.f44555EcrQTnpuWeU = zztcVar;
        boolean zM35673RSAaYb = zzfl.m35673RSAaYb(zzreVar.f44457zyhKqkFVOX);
        this.f44564jtfZsNJMlC = zM35673RSAaYb;
        if (zM35673RSAaYb) {
            this.f44565qkFVOXoBRSAaY = zzfl.m35711qkFVOXoBRSAaY(zzreVar.f44457zyhKqkFVOX) * Integer.bitCount(zzreVar.f44455ixm);
        } else {
            this.f44565qkFVOXoBRSAaY = -1;
        }
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        this.f44566oBRSAaY = new zztf(new zzsr(this, null), zzdoVar, audioTrack, zzreVar.f44457zyhKqkFVOX, this.f44565qkFVOXoBRSAaY, zzreVar.f44460oBRSAaY);
        if (Build.VERSION.SDK_INT >= 24 && zztcVar != null) {
            this.f44553RSAaYb = new zzsp(audioTrack, zztcVar, objArr2 == true ? 1 : 0);
        }
        this.f44560puWeUzyhK = mo40686oBRSAaY() ? new zzsx(this, objArr == true ? 1 : 0) : null;
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public static /* synthetic */ void m40813RSAaYbLdHgwGP(AudioTrack audioTrack, Handler handler, final zzef zzefVar) {
        try {
            audioTrack.flush();
            audioTrack.release();
            if (handler.getLooper().getThread().isAlive()) {
                handler.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzsj
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        zzsy.m40814xm(zzefVar);
                    }
                });
            }
            synchronized (f44550zyhKqkFVOX) {
                try {
                    int i = f44548DjtfZsNJMl - 1;
                    f44548DjtfZsNJMl = i;
                    if (i == 0) {
                        ScheduledExecutorService scheduledExecutorService = f44549OXoBRSAaYbL;
                        if (scheduledExecutorService == null) {
                            throw null;
                        }
                        scheduledExecutorService.shutdown();
                        f44549OXoBRSAaYbL = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            if (handler.getLooper().getThread().isAlive()) {
                handler.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzsk
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        zzsy.m40814xm(zzefVar);
                    }
                });
            }
            synchronized (f44550zyhKqkFVOX) {
                try {
                    int i2 = f44548DjtfZsNJMl - 1;
                    f44548DjtfZsNJMl = i2;
                    if (i2 == 0) {
                        ScheduledExecutorService scheduledExecutorService2 = f44549OXoBRSAaYbL;
                        if (scheduledExecutorService2 == null) {
                            throw null;
                        }
                        scheduledExecutorService2.shutdown();
                        f44549OXoBRSAaYbL = null;
                    }
                    throw th2;
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public static /* synthetic */ void m40814xm(zzef zzefVar) {
        if (zzefVar.m34699EcrQTnpuWeUzy()) {
            zzefVar.m34707oBRSAaY(-1, new zzea() { // from class: com.google.android.gms.internal.ads.zzsh
                @Override // com.google.android.gms.internal.ads.zzea
                /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
                public final /* synthetic */ void mo34466RSAaYb(Object obj) {
                    ((zzqt) obj).mo40669ixm();
                }
            });
            zzefVar.m34705jtfZsNJMlC();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzqv
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final void mo40672EcrQTnpuWeUzy() {
        this.f44566oBRSAaY.m40924jtfZsNJMlC();
        if (!this.f44554fZsNJMl || mo40686oBRSAaY()) {
            this.f44561zyhKqkFVOX.pause();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzqv
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public final boolean mo40673DjtfZs(ByteBuffer byteBuffer, int i, long j) throws zzqu {
        boolean z;
        zztc zztcVar;
        int underrunCount;
        boolean z2 = this.f44564jtfZsNJMlC;
        if (!z2 && this.f44558qkFVOXoB == 0) {
            this.f44558qkFVOXoB = zztr.m40955hKqkFVOX(this.f44551EcrQTnpuWeUzy.f44457zyhKqkFVOX, byteBuffer);
        }
        zzef zzefVar = this.f44556lCixm;
        if (zzefVar.m34699EcrQTnpuWeUzy()) {
            long jM40819OXoBRSAaYbL = m40819OXoBRSAaYbL();
            if (Build.VERSION.SDK_INT >= 24) {
                underrunCount = this.f44561zyhKqkFVOX.getUnderrunCount();
            } else {
                boolean z3 = this.f44557RSAaYbLdHgwGP;
                zztf zztfVar = this.f44566oBRSAaY;
                AudioTrack audioTrack = this.f44561zyhKqkFVOX;
                boolean z4 = jM40819OXoBRSAaYbL > zzfl.m35716Cixm(zztfVar.m40922zyhKqkFVOX(), audioTrack.getSampleRate());
                this.f44557RSAaYbLdHgwGP = z4;
                underrunCount = (!z3 || z4 || audioTrack.getPlayState() == 1) ? this.f44563zyhKq : this.f44563zyhKq + 1;
            }
            int i2 = this.f44563zyhKq;
            this.f44563zyhKq = underrunCount;
            if (underrunCount > i2) {
                zzefVar.m34707oBRSAaY(-1, new zzea() { // from class: com.google.android.gms.internal.ads.zzsi
                    @Override // com.google.android.gms.internal.ads.zzea
                    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
                    public final /* synthetic */ void mo34466RSAaYb(Object obj) {
                        ((zzqt) obj).mo40671qkFVOXoBRSAaY();
                    }
                });
                zzefVar.m34705jtfZsNJMlC();
            }
        }
        int iRemaining = byteBuffer.remaining();
        int iWrite = this.f44561zyhKqkFVOX.write(byteBuffer, byteBuffer.remaining(), 1);
        if (iWrite >= 0) {
            z = iWrite == iRemaining;
            if (z2) {
                this.f44562YbLdHgwGPDjtfZsN += (long) iWrite;
                return z;
            }
            if (z) {
                this.f44552DjtfZs += ((long) this.f44558qkFVOXoB) * ((long) i);
            }
            return z;
        }
        z = (Build.VERSION.SDK_INT >= 24 && iWrite == -6) || iWrite == -32;
        if (z && (zztcVar = this.f44555EcrQTnpuWeU) != null) {
            zztd zztdVar = zztcVar.f44612zyhKqkFVOX;
            if (zztdVar.m40909fZsNJMl() != null) {
                zzqh zzqhVar = zzqh.f44389qkFVOXoBRSAaY;
                zztdVar.m40910lCixm(zzqhVar);
                zztdVar.m40909fZsNJMl().m40654zyhKqkFVOX(zzqhVar);
            }
        }
        throw new zzqu(iWrite, z);
    }

    @Override // com.google.android.gms.internal.ads.zzqv
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final void mo40674RSAaYb(zzqf zzqfVar) {
        if (Build.VERSION.SDK_INT < 31) {
            return;
        }
        LogSessionId logSessionIdM40631zyhKqkFVOX = zzqfVar.m40631zyhKqkFVOX();
        if (logSessionIdM40631zyhKqkFVOX.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
            return;
        }
        this.f44561zyhKqkFVOX.setLogSessionId(logSessionIdM40631zyhKqkFVOX);
    }

    @Override // com.google.android.gms.internal.ads.zzqv
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
    public final long mo40675fZsNJMl() {
        return this.f44566oBRSAaY.m40922zyhKqkFVOX();
    }

    @Override // com.google.android.gms.internal.ads.zzqv
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public final boolean mo40676lCixm() {
        return this.f44566oBRSAaY.m40917RSAaYb(m40819OXoBRSAaYbL());
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final long m40819OXoBRSAaYbL() {
        if (!this.f44564jtfZsNJMlC) {
            return this.f44552DjtfZs;
        }
        long j = this.f44562YbLdHgwGPDjtfZsN;
        int i = this.f44565qkFVOXoBRSAaY;
        String str = zzfl.f39469zyhKqkFVOX;
        long j2 = i;
        return ((j + j2) - 1) / j2;
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final /* synthetic */ AudioTrack m40817DjtfZsNJMl() {
        return this.f44561zyhKqkFVOX;
    }

    @Override // com.google.android.gms.internal.ads.zzqv
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public final void mo40677qkFVOXoB(zzqt zzqtVar) {
        this.f44556lCixm.m34702ixm(zzqtVar);
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final /* synthetic */ zzef m40818ixm() {
        return this.f44556lCixm;
    }

    @Override // com.google.android.gms.internal.ads.zzqv
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final void mo40678ixm() {
        zzsp zzspVar;
        if (this.f44566oBRSAaY.m40920ixm()) {
            this.f44561zyhKqkFVOX.pause();
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 29 && mo40686oBRSAaY()) {
            zzsx zzsxVar = this.f44560puWeUzyhK;
            zzsxVar.getClass();
            zzsxVar.m40811zyhKqkFVOX();
        }
        if (i >= 24 && (zzspVar = this.f44553RSAaYb) != null) {
            zzspVar.m40806RSAaYb();
            this.f44553RSAaYb = null;
        }
        final AudioTrack audioTrack = this.f44561zyhKqkFVOX;
        final zzef zzefVar = this.f44556lCixm;
        final Handler handlerM35705LdHgwGPDjtfZsNJM = zzfl.m35705LdHgwGPDjtfZsNJM(null);
        synchronized (f44550zyhKqkFVOX) {
            try {
                if (f44549OXoBRSAaYbL == null) {
                    f44549OXoBRSAaYbL = zzfl.m35688ZsNJMlCixm("ExoPlayer:AudioTrackReleaseThread");
                }
                f44548DjtfZsNJMl++;
                f44549OXoBRSAaYbL.schedule(new Runnable() { // from class: com.google.android.gms.internal.ads.zzsl
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        zzsy.m40813RSAaYbLdHgwGP(audioTrack, handlerM35705LdHgwGPDjtfZsNJM, zzefVar);
                    }
                }, 20L, TimeUnit.MILLISECONDS);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzqv
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public final long mo40679puWeUzyhK() {
        return this.f44561zyhKqkFVOX.getBufferSizeInFrames();
    }

    @Override // com.google.android.gms.internal.ads.zzqv
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo40680zyhKqkFVOX() {
        this.f44566oBRSAaY.m40915EcrQTnpuWeUzy();
        if (!this.f44554fZsNJMl || mo40686oBRSAaY()) {
            this.f44561zyhKqkFVOX.play();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzqv
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public final int mo40681YbLdHgwGPDjtfZsN() {
        return this.f44561zyhKqkFVOX.getSampleRate();
    }

    @Override // com.google.android.gms.internal.ads.zzqv
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q */
    public final void mo40682zyhKq(AudioDeviceInfo audioDeviceInfo) {
        this.f44561zyhKqkFVOX.setPreferredDevice(audioDeviceInfo);
    }

    @Override // com.google.android.gms.internal.ads.zzqv
    /* JADX INFO: renamed from: 㢕þḆù㸍òㅦÿ㵠CᎣµ㬵ñደå㘄i㰘xᴺmἬË㻚ë㑣ዦᎦ㪗ⰳ㮠ᄶᣍᾊ㡜ᬟჟ */
    public final void mo40683Cixm(float f) {
        this.f44561zyhKqkFVOX.setVolume(f);
    }

    @Override // com.google.android.gms.internal.ads.zzqv
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public final int mo40684jtfZsNJMlC() {
        return this.f44561zyhKqkFVOX.getAudioSessionId();
    }

    @Override // com.google.android.gms.internal.ads.zzqv
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public final void mo40685qkFVOXoBRSAaY() {
        if (this.f44554fZsNJMl) {
            return;
        }
        this.f44554fZsNJMl = true;
        this.f44566oBRSAaY.m40926oBRSAaY(m40819OXoBRSAaYbL());
        this.f44561zyhKqkFVOX.stop();
    }

    @Override // com.google.android.gms.internal.ads.zzqv
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public final boolean mo40686oBRSAaY() {
        return Build.VERSION.SDK_INT >= 29 && this.f44561zyhKqkFVOX.isOffloadedPlayback();
    }
}
