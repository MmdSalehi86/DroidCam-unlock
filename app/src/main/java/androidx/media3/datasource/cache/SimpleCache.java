package androidx.media3.datasource.cache;

import android.os.ConditionVariable;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.database.DatabaseProvider;
import com.dev47apps.obsdroidcam.AbstractC1819ZsNJM;
import com.inmobi.ads.listeners.MDga.pMSxj;
import com.vungle.ads.internal.util.fsu.Rmgpdv;
import java.io.File;
import java.io.IOException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.NavigableSet;
import java.util.Random;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes.dex */
public final class SimpleCache implements Cache {

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static final HashSet f8617DjtfZs = new HashSet();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final CacheEvictor f8618EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final CacheFileMetadataIndex f8619RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public boolean f8620fZsNJMl;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public long f8621lCixm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final CachedContentIndex f8622ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public long f8623puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final File f8624zyhKqkFVOX;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public Cache.CacheException f8625YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final Random f8626jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final boolean f8627qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final HashMap f8628oBRSAaY;

    public SimpleCache(File file, CacheEvictor cacheEvictor, DatabaseProvider databaseProvider) {
        this(file, cacheEvictor, databaseProvider, null, false, false);
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public static long m8748RSAaY(String str) {
        return Long.parseLong(str.substring(0, str.indexOf(46)), 16);
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public static long m8749sNJMlCixm(File[] fileArr) {
        int length = fileArr.length;
        for (int i = 0; i < length; i++) {
            File file = fileArr[i];
            String name = file.getName();
            if (name.endsWith(".uid")) {
                try {
                    return m8748RSAaY(name);
                } catch (NumberFormatException unused) {
                    Log.m8165ixm("SimpleCache", "Malformed UID file: " + file);
                    file.delete();
                }
            }
        }
        return -1L;
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public static synchronized boolean m8752AaYbLdHgwGPDjtfZ(File file) {
        return f8617DjtfZs.add(file.getAbsoluteFile());
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public static long m8753OXoBRSAaYbL(File file) throws IOException {
        long jNextLong = new SecureRandom().nextLong();
        long jAbs = jNextLong == Long.MIN_VALUE ? 0L : Math.abs(jNextLong);
        File file2 = new File(file, Long.toString(jAbs, 16) + ".uid");
        if (file2.createNewFile()) {
            return jAbs;
        }
        throw new IOException("Failed to create UID file: " + file2);
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public static void m8754zyhKqkFVOX(File file) throws Cache.CacheException {
        if (file.mkdirs() || file.isDirectory()) {
            return;
        }
        String str = "Failed to create cache directory: " + file;
        Log.m8165ixm("SimpleCache", str);
        throw new Cache.CacheException(str);
    }

    @Override // androidx.media3.datasource.cache.Cache
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public synchronized void mo8607EcrQTnpuWeUzy(CacheSpan cacheSpan) {
        Assertions.m8065qkFVOXoBRSAaY(!this.f8620fZsNJMl);
        CachedContent cachedContent = (CachedContent) Assertions.m8066oBRSAaY(this.f8622ixm.m8703jtfZsNJMlC(cacheSpan.f8572hKqkFVOX));
        cachedContent.m8679qkFVOXoB(cacheSpan.f8569EcrQTnpuWeUz);
        this.f8622ixm.m8702zyhKq(cachedContent.f8583EcrQTnpuWeUzy);
        notifyAll();
    }

    @Override // androidx.media3.datasource.cache.Cache
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public synchronized long mo8608DjtfZs() {
        Assertions.m8065qkFVOXoBRSAaY(!this.f8620fZsNJMl);
        return this.f8621lCixm;
    }

    @Override // androidx.media3.datasource.cache.Cache
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public synchronized long mo8609RSAaYb(String str, long j, long j2) {
        long j3;
        long j4 = j2 == -1 ? Long.MAX_VALUE : j + j2;
        long j5 = j4 >= 0 ? j4 : Long.MAX_VALUE;
        long j6 = j;
        j3 = 0;
        while (j6 < j5) {
            long jMo8617qkFVOXoBRSAaY = mo8617qkFVOXoBRSAaY(str, j6, j5 - j6);
            if (jMo8617qkFVOXoBRSAaY > 0) {
                j3 += jMo8617qkFVOXoBRSAaY;
            } else {
                jMo8617qkFVOXoBRSAaY = -jMo8617qkFVOXoBRSAaY;
            }
            j6 += jMo8617qkFVOXoBRSAaY;
        }
        return j3;
    }

    @Override // androidx.media3.datasource.cache.Cache
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
    public synchronized void mo8610fZsNJMl(String str) {
        Assertions.m8065qkFVOXoBRSAaY(!this.f8620fZsNJMl);
        Iterator it = m8759DjtfZsNJMl(str).iterator();
        while (it.hasNext()) {
            m8763LdHgwGPDjtfZsNJM((CacheSpan) it.next());
        }
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public synchronized void m8755EcrQTnpuWeU() {
        Cache.CacheException cacheException = this.f8625YbLdHgwGPDjtfZsN;
        if (cacheException != null) {
            throw cacheException;
        }
    }

    @Override // androidx.media3.datasource.cache.Cache
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public synchronized void mo8611lCixm(File file, long j) {
        boolean z = true;
        Assertions.m8065qkFVOXoBRSAaY(!this.f8620fZsNJMl);
        if (file.exists()) {
            if (j == 0) {
                file.delete();
                return;
            }
            SimpleCacheSpan simpleCacheSpan = (SimpleCacheSpan) Assertions.m8066oBRSAaY(SimpleCacheSpan.m8771YbLdHgwGPDjtfZsN(file, j, this.f8622ixm));
            CachedContent cachedContent = (CachedContent) Assertions.m8066oBRSAaY(this.f8622ixm.m8703jtfZsNJMlC(simpleCacheSpan.f8572hKqkFVOX));
            Assertions.m8065qkFVOXoBRSAaY(cachedContent.m8681puWeUzyhK(simpleCacheSpan.f8569EcrQTnpuWeUz, simpleCacheSpan.f8567VOXoBRSAa));
            long jM23666zyhKqkFVOX = AbstractC1819ZsNJM.m23666zyhKqkFVOX(cachedContent.m8676RSAaYb());
            if (jM23666zyhKqkFVOX != -1) {
                if (simpleCacheSpan.f8569EcrQTnpuWeUz + simpleCacheSpan.f8567VOXoBRSAa > jM23666zyhKqkFVOX) {
                    z = false;
                }
                Assertions.m8065qkFVOXoBRSAaY(z);
            }
            if (this.f8619RSAaYb == null) {
                m8760RSAaYbLdHgwGP(simpleCacheSpan);
                this.f8622ixm.m8705zyhKqkFVOX();
                notifyAll();
                return;
            }
            try {
                this.f8619RSAaYb.m8658puWeUzyhK(file.getName(), simpleCacheSpan.f8567VOXoBRSAa, simpleCacheSpan.f8571jtfZsNJMlC);
                m8760RSAaYbLdHgwGP(simpleCacheSpan);
                try {
                    this.f8622ixm.m8705zyhKqkFVOX();
                    notifyAll();
                    return;
                } catch (IOException e) {
                    throw new Cache.CacheException(e);
                }
            } catch (IOException e2) {
                throw new Cache.CacheException(e2);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final void m8756VOXoBRSAa(SimpleCacheSpan simpleCacheSpan, CacheSpan cacheSpan) {
        ArrayList arrayList = (ArrayList) this.f8628oBRSAaY.get(simpleCacheSpan.f8572hKqkFVOX);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((Cache.Listener) arrayList.get(size)).mo8621zyhKqkFVOX(this, simpleCacheSpan, cacheSpan);
            }
        }
        this.f8618EcrQTnpuWeUzy.mo8621zyhKqkFVOX(this, simpleCacheSpan, cacheSpan);
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public final void m8758lCixm() {
        if (!this.f8624zyhKqkFVOX.exists()) {
            try {
                m8754zyhKqkFVOX(this.f8624zyhKqkFVOX);
            } catch (Cache.CacheException e) {
                this.f8625YbLdHgwGPDjtfZsN = e;
                return;
            }
        }
        File[] fileArrListFiles = this.f8624zyhKqkFVOX.listFiles();
        if (fileArrListFiles == null) {
            String str = "Failed to list cache directory files: " + this.f8624zyhKqkFVOX;
            Log.m8165ixm("SimpleCache", str);
            this.f8625YbLdHgwGPDjtfZsN = new Cache.CacheException(str);
            return;
        }
        long jM8749sNJMlCixm = m8749sNJMlCixm(fileArrListFiles);
        this.f8623puWeUzyhK = jM8749sNJMlCixm;
        if (jM8749sNJMlCixm == -1) {
            try {
                this.f8623puWeUzyhK = m8753OXoBRSAaYbL(this.f8624zyhKqkFVOX);
            } catch (IOException e2) {
                String str2 = "Failed to create cache UID: " + this.f8624zyhKqkFVOX;
                Log.m8163RSAaYb("SimpleCache", str2, e2);
                this.f8625YbLdHgwGPDjtfZsN = new Cache.CacheException(str2, e2);
                return;
            }
        }
        try {
            this.f8622ixm.m8695DjtfZs(this.f8623puWeUzyhK);
            CacheFileMetadataIndex cacheFileMetadataIndex = this.f8619RSAaYb;
            if (cacheFileMetadataIndex != null) {
                cacheFileMetadataIndex.m8661oBRSAaY(this.f8623puWeUzyhK);
                Map mapM8656EcrQTnpuWeUzy = this.f8619RSAaYb.m8656EcrQTnpuWeUzy();
                m8764xm(this.f8624zyhKqkFVOX, true, fileArrListFiles, mapM8656EcrQTnpuWeUzy);
                this.f8619RSAaYb.m8660qkFVOXoBRSAaY(mapM8656EcrQTnpuWeUzy.keySet());
            } else {
                m8764xm(this.f8624zyhKqkFVOX, true, fileArrListFiles, null);
            }
            this.f8622ixm.m8697EcrQTnpuWeU();
            try {
                this.f8622ixm.m8705zyhKqkFVOX();
            } catch (IOException e3) {
                Log.m8163RSAaYb("SimpleCache", "Storing index file failed", e3);
            }
        } catch (IOException e4) {
            String str3 = "Failed to initialize cache indices: " + this.f8624zyhKqkFVOX;
            Log.m8163RSAaYb("SimpleCache", str3, e4);
            this.f8625YbLdHgwGPDjtfZsN = new Cache.CacheException(str3, e4);
        }
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public synchronized NavigableSet m8759DjtfZsNJMl(String str) {
        CachedContent cachedContentM8703jtfZsNJMlC;
        try {
            Assertions.m8065qkFVOXoBRSAaY(!this.f8620fZsNJMl);
            cachedContentM8703jtfZsNJMlC = this.f8622ixm.m8703jtfZsNJMlC(str);
        } catch (Throwable th) {
            throw th;
        }
        return (cachedContentM8703jtfZsNJMlC == null || cachedContentM8703jtfZsNJMlC.m8685qkFVOXoBRSAaY()) ? new TreeSet() : new TreeSet((Collection) cachedContentM8703jtfZsNJMlC.m8684jtfZsNJMlC());
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final void m8760RSAaYbLdHgwGP(SimpleCacheSpan simpleCacheSpan) {
        this.f8622ixm.m8701YbLdHgwGPDjtfZsN(simpleCacheSpan.f8572hKqkFVOX).m8682zyhKqkFVOX(simpleCacheSpan);
        this.f8621lCixm += simpleCacheSpan.f8567VOXoBRSAa;
        m8766hKqkFVOX(simpleCacheSpan);
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final SimpleCacheSpan m8761ixm(String str, long j, long j2) {
        SimpleCacheSpan simpleCacheSpanM8686oBRSAaY;
        CachedContent cachedContentM8703jtfZsNJMlC = this.f8622ixm.m8703jtfZsNJMlC(str);
        if (cachedContentM8703jtfZsNJMlC == null) {
            return SimpleCacheSpan.m8767DjtfZs(str, j, j2);
        }
        while (true) {
            simpleCacheSpanM8686oBRSAaY = cachedContentM8703jtfZsNJMlC.m8686oBRSAaY(j, j2);
            if (!simpleCacheSpanM8686oBRSAaY.f8568RSAaY || ((File) Assertions.m8066oBRSAaY(simpleCacheSpanM8686oBRSAaY.f8570LdHgwGPDjtfZsNJM)).length() == simpleCacheSpanM8686oBRSAaY.f8567VOXoBRSAa) {
                break;
            }
            m8765jtfZsNJMlC();
        }
        return simpleCacheSpanM8686oBRSAaY;
    }

    @Override // androidx.media3.datasource.cache.Cache
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public synchronized ContentMetadata mo8612ixm(String str) {
        Assertions.m8065qkFVOXoBRSAaY(!this.f8620fZsNJMl);
        return this.f8622ixm.m8700puWeUzyhK(str);
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final void m8762EcrQTnpuWeUz(CacheSpan cacheSpan) {
        ArrayList arrayList = (ArrayList) this.f8628oBRSAaY.get(cacheSpan.f8572hKqkFVOX);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((Cache.Listener) arrayList.get(size)).mo8619RSAaYb(this, cacheSpan);
            }
        }
        this.f8618EcrQTnpuWeUzy.mo8619RSAaYb(this, cacheSpan);
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:? -> B:10:0x001e). Please report as a decompilation issue!!! */
    @Override // androidx.media3.datasource.cache.Cache
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public synchronized CacheSpan mo8613puWeUzyhK(String str, long j, long j2) throws Throwable {
        try {
            Assertions.m8065qkFVOXoBRSAaY(!this.f8620fZsNJMl);
            m8755EcrQTnpuWeU();
            while (true) {
                CacheSpan cacheSpanMo8616jtfZsNJMlC = mo8616jtfZsNJMlC(str, j, j2);
                long j3 = j2;
                long j4 = j;
                String str2 = str;
                if (cacheSpanMo8616jtfZsNJMlC != null) {
                    return cacheSpanMo8616jtfZsNJMlC;
                }
                try {
                    wait();
                    str = str2;
                    j = j4;
                    j2 = j3;
                } catch (Throwable th) {
                    th = th;
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    @Override // androidx.media3.datasource.cache.Cache
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public synchronized File mo8614zyhKqkFVOX(String str, long j, long j2) throws Throwable {
        Throwable th;
        try {
            try {
                Assertions.m8065qkFVOXoBRSAaY(!this.f8620fZsNJMl);
                m8755EcrQTnpuWeU();
                CachedContent cachedContentM8703jtfZsNJMlC = this.f8622ixm.m8703jtfZsNJMlC(str);
                Assertions.m8066oBRSAaY(cachedContentM8703jtfZsNJMlC);
                Assertions.m8065qkFVOXoBRSAaY(cachedContentM8703jtfZsNJMlC.m8681puWeUzyhK(j, j2));
                if (!this.f8624zyhKqkFVOX.exists()) {
                    try {
                        m8754zyhKqkFVOX(this.f8624zyhKqkFVOX);
                        m8765jtfZsNJMlC();
                    } catch (Throwable th2) {
                        th = th2;
                        throw th;
                    }
                }
                this.f8618EcrQTnpuWeUzy.mo8651EcrQTnpuWeUzy(this, str, j, j2);
                File file = new File(this.f8624zyhKqkFVOX, Integer.toString(this.f8626jtfZsNJMlC.nextInt(10)));
                if (!file.exists()) {
                    m8754zyhKqkFVOX(file);
                }
                return SimpleCacheSpan.m8769EcrQTnpuWeU(file, cachedContentM8703jtfZsNJMlC.f8586zyhKqkFVOX, j, System.currentTimeMillis());
            } catch (Throwable th3) {
                th = th3;
                th = th;
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            th = th;
            throw th;
        }
    }

    @Override // androidx.media3.datasource.cache.Cache
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public synchronized void mo8615YbLdHgwGPDjtfZsN(String str, ContentMetadataMutations contentMetadataMutations) {
        Assertions.m8065qkFVOXoBRSAaY(!this.f8620fZsNJMl);
        m8755EcrQTnpuWeU();
        this.f8622ixm.m8696RSAaYb(str, contentMetadataMutations);
        try {
            this.f8622ixm.m8705zyhKqkFVOX();
        } catch (IOException e) {
            throw new Cache.CacheException(e);
        }
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final void m8763LdHgwGPDjtfZsNJM(CacheSpan cacheSpan) {
        CachedContent cachedContentM8703jtfZsNJMlC = this.f8622ixm.m8703jtfZsNJMlC(cacheSpan.f8572hKqkFVOX);
        if (cachedContentM8703jtfZsNJMlC == null || !cachedContentM8703jtfZsNJMlC.m8683YbLdHgwGPDjtfZsN(cacheSpan)) {
            return;
        }
        this.f8621lCixm -= cacheSpan.f8567VOXoBRSAa;
        if (this.f8619RSAaYb != null) {
            String name = ((File) Assertions.m8066oBRSAaY(cacheSpan.f8570LdHgwGPDjtfZsNJM)).getName();
            try {
                this.f8619RSAaYb.m8659jtfZsNJMlC(name);
            } catch (IOException unused) {
                Log.m8166puWeUzyhK("SimpleCache", "Failed to remove file index entry for: " + name);
            }
        }
        this.f8622ixm.m8702zyhKq(cachedContentM8703jtfZsNJMlC.f8583EcrQTnpuWeUzy);
        m8762EcrQTnpuWeUz(cacheSpan);
    }

    @Override // androidx.media3.datasource.cache.Cache
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public synchronized CacheSpan mo8616jtfZsNJMlC(String str, long j, long j2) throws Throwable {
        try {
            try {
                Assertions.m8065qkFVOXoBRSAaY(!this.f8620fZsNJMl);
                m8755EcrQTnpuWeU();
                SimpleCacheSpan simpleCacheSpanM8761ixm = m8761ixm(str, j, j2);
                if (simpleCacheSpanM8761ixm.f8568RSAaY) {
                    return m8757zyhKqkFVO(str, simpleCacheSpanM8761ixm);
                }
                if (this.f8622ixm.m8701YbLdHgwGPDjtfZsN(str).m8677fZsNJMl(j, simpleCacheSpanM8761ixm.f8567VOXoBRSAa)) {
                    return simpleCacheSpanM8761ixm;
                }
                return null;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // androidx.media3.datasource.cache.Cache
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public synchronized long mo8617qkFVOXoBRSAaY(String str, long j, long j2) {
        CachedContent cachedContentM8703jtfZsNJMlC;
        Assertions.m8065qkFVOXoBRSAaY(!this.f8620fZsNJMl);
        if (j2 == -1) {
            j2 = Long.MAX_VALUE;
        }
        cachedContentM8703jtfZsNJMlC = this.f8622ixm.m8703jtfZsNJMlC(str);
        return cachedContentM8703jtfZsNJMlC != null ? cachedContentM8703jtfZsNJMlC.m8680ixm(j, j2) : -j2;
    }

    @Override // androidx.media3.datasource.cache.Cache
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public synchronized void mo8618oBRSAaY(CacheSpan cacheSpan) {
        Assertions.m8065qkFVOXoBRSAaY(!this.f8620fZsNJMl);
        m8763LdHgwGPDjtfZsNJM(cacheSpan);
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final void m8765jtfZsNJMlC() {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f8622ixm.m8704qkFVOXoBRSAaY().iterator();
        while (it.hasNext()) {
            for (CacheSpan cacheSpan : ((CachedContent) it.next()).m8684jtfZsNJMlC()) {
                if (((File) Assertions.m8066oBRSAaY(cacheSpan.f8570LdHgwGPDjtfZsNJM)).length() != cacheSpan.f8567VOXoBRSAa) {
                    arrayList.add(cacheSpan);
                }
            }
        }
        for (int i = 0; i < arrayList.size(); i++) {
            m8763LdHgwGPDjtfZsNJM((CacheSpan) arrayList.get(i));
        }
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final void m8766hKqkFVOX(SimpleCacheSpan simpleCacheSpan) {
        ArrayList arrayList = (ArrayList) this.f8628oBRSAaY.get(simpleCacheSpan.f8572hKqkFVOX);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((Cache.Listener) arrayList.get(size)).mo8620ixm(this, simpleCacheSpan);
            }
        }
        this.f8618EcrQTnpuWeUzy.mo8620ixm(this, simpleCacheSpan);
    }

    public SimpleCache(File file, CacheEvictor cacheEvictor, DatabaseProvider databaseProvider, byte[] bArr, boolean z, boolean z2) {
        this(file, cacheEvictor, new CachedContentIndex(databaseProvider, file, bArr, z, z2), (databaseProvider == null || z2) ? null : new CacheFileMetadataIndex(databaseProvider));
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final SimpleCacheSpan m8757zyhKqkFVO(String str, SimpleCacheSpan simpleCacheSpan) {
        boolean z;
        if (!this.f8627qkFVOXoBRSAaY) {
            return simpleCacheSpan;
        }
        String name = ((File) Assertions.m8066oBRSAaY(simpleCacheSpan.f8570LdHgwGPDjtfZsNJM)).getName();
        long j = simpleCacheSpan.f8567VOXoBRSAa;
        long jCurrentTimeMillis = System.currentTimeMillis();
        CacheFileMetadataIndex cacheFileMetadataIndex = this.f8619RSAaYb;
        if (cacheFileMetadataIndex != null) {
            try {
                cacheFileMetadataIndex.m8658puWeUzyhK(name, j, jCurrentTimeMillis);
            } catch (IOException unused) {
                Log.m8166puWeUzyhK("SimpleCache", Rmgpdv.kvVeHLUssDesxjo);
            }
            z = false;
        } else {
            z = true;
        }
        SimpleCacheSpan simpleCacheSpanM8675DjtfZs = ((CachedContent) Assertions.m8066oBRSAaY(this.f8622ixm.m8703jtfZsNJMlC(str))).m8675DjtfZs(simpleCacheSpan, jCurrentTimeMillis, z);
        m8756VOXoBRSAa(simpleCacheSpan, simpleCacheSpanM8675DjtfZs);
        return simpleCacheSpanM8675DjtfZs;
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public final void m8764xm(File file, boolean z, File[] fileArr, Map map) {
        long j;
        long j2;
        if (fileArr == null || fileArr.length == 0) {
            if (z) {
                return;
            }
            file.delete();
            return;
        }
        for (File file2 : fileArr) {
            String name = file2.getName();
            if (z && name.indexOf(46) == -1) {
                m8764xm(file2, false, file2.listFiles(), map);
            } else if (!z || (!CachedContentIndex.m8692qkFVOXoB(name) && !name.endsWith(pMSxj.xmkWxXUqJCorhg))) {
                CacheFileMetadata cacheFileMetadata = map != null ? (CacheFileMetadata) map.remove(name) : null;
                if (cacheFileMetadata != null) {
                    j = cacheFileMetadata.f8562zyhKqkFVOX;
                    j2 = cacheFileMetadata.f8561EcrQTnpuWeUzy;
                } else {
                    j = -1;
                    j2 = -9223372036854775807L;
                }
                SimpleCacheSpan simpleCacheSpanM8768fZsNJMl = SimpleCacheSpan.m8768fZsNJMl(file2, j, j2, this.f8622ixm);
                if (simpleCacheSpanM8768fZsNJMl != null) {
                    m8760RSAaYbLdHgwGP(simpleCacheSpanM8768fZsNJMl);
                } else {
                    file2.delete();
                }
            }
        }
    }

    public SimpleCache(File file, CacheEvictor cacheEvictor, CachedContentIndex cachedContentIndex, CacheFileMetadataIndex cacheFileMetadataIndex) {
        if (m8752AaYbLdHgwGPDjtfZ(file)) {
            this.f8624zyhKqkFVOX = file;
            this.f8618EcrQTnpuWeUzy = cacheEvictor;
            this.f8622ixm = cachedContentIndex;
            this.f8619RSAaYb = cacheFileMetadataIndex;
            this.f8628oBRSAaY = new HashMap();
            this.f8626jtfZsNJMlC = new Random();
            this.f8627qkFVOXoBRSAaY = cacheEvictor.mo8652jtfZsNJMlC();
            this.f8623puWeUzyhK = -1L;
            final ConditionVariable conditionVariable = new ConditionVariable();
            new Thread("ExoPlayer:SimpleCacheInit") { // from class: androidx.media3.datasource.cache.SimpleCache.1
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    synchronized (SimpleCache.this) {
                        conditionVariable.open();
                        SimpleCache.this.m8758lCixm();
                        SimpleCache.this.f8618EcrQTnpuWeUzy.mo8653oBRSAaY();
                    }
                }
            }.start();
            conditionVariable.block();
            return;
        }
        throw new IllegalStateException("Another SimpleCache instance uses the folder: " + file);
    }
}
