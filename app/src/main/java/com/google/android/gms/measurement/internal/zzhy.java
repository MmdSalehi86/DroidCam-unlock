package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.Preconditions;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class zzhy extends zzje {

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static final AtomicLong f48215YbLdHgwGPDjtfZsN = new AtomicLong(Long.MIN_VALUE);

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public zzhx f48216RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final Semaphore f48217fZsNJMl;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final Object f48218lCixm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public zzhx f48219ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final Thread.UncaughtExceptionHandler f48220puWeUzyhK;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final BlockingQueue f48221jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final Thread.UncaughtExceptionHandler f48222qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final PriorityBlockingQueue f48223oBRSAaY;

    public zzhy(zzib zzibVar) {
        super(zzibVar);
        this.f48218lCixm = new Object();
        this.f48217fZsNJMl = new Semaphore(2);
        this.f48223oBRSAaY = new PriorityBlockingQueue();
        this.f48221jtfZsNJMlC = new LinkedBlockingQueue();
        this.f48222qkFVOXoBRSAaY = new zzhv(this, "Thread death: Uncaught exception on worker thread");
        this.f48220puWeUzyhK = new zzhv(this, "Thread death: Uncaught exception on network thread");
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final void m45101lCixm(zzhw zzhwVar) {
        synchronized (this.f48218lCixm) {
            try {
                PriorityBlockingQueue priorityBlockingQueue = this.f48223oBRSAaY;
                priorityBlockingQueue.add(zzhwVar);
                zzhx zzhxVar = this.f48219ixm;
                if (zzhxVar == null) {
                    zzhx zzhxVar2 = new zzhx(this, "Measurement Worker", priorityBlockingQueue);
                    this.f48219ixm = zzhxVar2;
                    zzhxVar2.setUncaughtExceptionHandler(this.f48222qkFVOXoBRSAaY);
                    this.f48219ixm.start();
                } else {
                    zzhxVar.m45099zyhKqkFVOX();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final boolean m45102EcrQTnpuWeU() {
        return Thread.currentThread() == this.f48219ixm;
    }

    @Override // com.google.android.gms.measurement.internal.zzje
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public final boolean mo44808lCixm() {
        return false;
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final /* synthetic */ void m45103VOXoBRSAa(zzhx zzhxVar) {
        this.f48216RSAaYb = null;
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final /* synthetic */ Object m45104RSAaY() {
        return this.f48218lCixm;
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public final Object m45105lCixm(AtomicReference atomicReference, long j, String str, Runnable runnable) {
        synchronized (atomicReference) {
            this.f48345zyhKqkFVOX.mo45126EcrQTnpuWeUzy().m45109ixm(runnable);
            try {
                atomicReference.wait(j);
            } catch (InterruptedException unused) {
                zzgr zzgrVarM44928OXoBRSAaYbL = this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44928OXoBRSAaYbL();
                StringBuilder sb = new StringBuilder(str.length() + 24);
                sb.append("Interrupted waiting for ");
                sb.append(str);
                zzgrVarM44928OXoBRSAaYbL.m44911zyhKqkFVOX(sb.toString());
                return null;
            }
        }
        Object obj = atomicReference.get();
        if (obj == null) {
            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44928OXoBRSAaYbL().m44911zyhKqkFVOX("Timed out waiting for ".concat(str));
        }
        return obj;
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public final void m45106sNJMlCixm(Runnable runnable) {
        m45176DjtfZs();
        Preconditions.m28484qkFVOXoB(runnable);
        zzhw zzhwVar = new zzhw(this, runnable, false, "Task exception on network thread");
        synchronized (this.f48218lCixm) {
            try {
                BlockingQueue blockingQueue = this.f48221jtfZsNJMlC;
                blockingQueue.add(zzhwVar);
                zzhx zzhxVar = this.f48216RSAaYb;
                if (zzhxVar == null) {
                    zzhx zzhxVar2 = new zzhx(this, "Measurement Network", blockingQueue);
                    this.f48216RSAaYb = zzhxVar2;
                    zzhxVar2.setUncaughtExceptionHandler(this.f48220puWeUzyhK);
                    this.f48216RSAaYb.start();
                } else {
                    zzhxVar.m45099zyhKqkFVOX();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final Future m45107DjtfZsNJMl(Callable callable) {
        m45176DjtfZs();
        Preconditions.m28484qkFVOXoB(callable);
        zzhw zzhwVar = new zzhw(this, callable, true, "Task exception on worker thread");
        if (Thread.currentThread() == this.f48219ixm) {
            zzhwVar.run();
            return zzhwVar;
        }
        m45101lCixm(zzhwVar);
        return zzhwVar;
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final void m45108RSAaYbLdHgwGP() {
        if (Thread.currentThread() == this.f48219ixm) {
            throw new IllegalStateException("Call not expected from worker thread");
        }
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final void m45109ixm(Runnable runnable) {
        m45176DjtfZs();
        Preconditions.m28484qkFVOXoB(runnable);
        m45101lCixm(new zzhw(this, runnable, false, "Task exception on worker thread"));
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ zzhx m45110EcrQTnpuWeUz() {
        return this.f48216RSAaYb;
    }

    @Override // com.google.android.gms.measurement.internal.zzjd
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public final void mo44836puWeUzyhK() {
        if (Thread.currentThread() != this.f48219ixm) {
            throw new IllegalStateException("Call expected from worker thread");
        }
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final /* synthetic */ Semaphore m45111LdHgwGPDjtfZsNJM() {
        return this.f48217fZsNJMl;
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public final /* synthetic */ zzhx m45112AaYbLdHgwGPDjtfZ() {
        return this.f48219ixm;
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public final void m45113xm(Runnable runnable) {
        m45176DjtfZs();
        Preconditions.m28484qkFVOXoB(runnable);
        m45101lCixm(new zzhw(this, runnable, true, "Task exception on worker thread"));
    }

    @Override // com.google.android.gms.measurement.internal.zzjd
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void mo45114qkFVOXoBRSAaY() {
        if (Thread.currentThread() != this.f48216RSAaYb) {
            throw new IllegalStateException("Call expected from network thread");
        }
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final Future m45115OXoBRSAaYbL(Callable callable) {
        m45176DjtfZs();
        Preconditions.m28484qkFVOXoB(callable);
        zzhw zzhwVar = new zzhw(this, callable, false, "Task exception on worker thread");
        if (Thread.currentThread() != this.f48219ixm) {
            m45101lCixm(zzhwVar);
            return zzhwVar;
        }
        if (!this.f48223oBRSAaY.isEmpty()) {
            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44928OXoBRSAaYbL().m44911zyhKqkFVOX("Callable skipped the worker queue.");
        }
        zzhwVar.run();
        return zzhwVar;
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final boolean m45116zyhKqkFVOX() {
        return Thread.currentThread() == this.f48216RSAaYb;
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final /* synthetic */ boolean m45117jtfZsNJMlC() {
        return false;
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ void m45118hKqkFVOX(zzhx zzhxVar) {
        this.f48219ixm = null;
    }
}
