package androidx.emoji2.text;

import android.content.Context;
import android.content.pm.PackageManager;
import android.database.ContentObserver;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import androidx.core.graphics.TypefaceCompatUtil;
import androidx.core.os.TraceCompat;
import androidx.core.provider.FontRequest;
import androidx.core.provider.FontsContractCompat;
import androidx.core.util.Preconditions;
import java.nio.ByteBuffer;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: loaded from: classes.dex */
public class FontRequestEmojiCompatConfig extends EmojiCompat.Config {

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static final FontProviderHelper f6087YbLdHgwGPDjtfZsN = new FontProviderHelper();

    public static class ExponentialBackoffRetryPolicy extends RetryPolicy {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public long f6088EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final long f6089zyhKqkFVOX;

        @Override // androidx.emoji2.text.FontRequestEmojiCompatConfig.RetryPolicy
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public long mo6139zyhKqkFVOX() {
            if (this.f6088EcrQTnpuWeUzy == 0) {
                this.f6088EcrQTnpuWeUzy = SystemClock.uptimeMillis();
                return 0L;
            }
            long jUptimeMillis = SystemClock.uptimeMillis() - this.f6088EcrQTnpuWeUzy;
            if (jUptimeMillis > this.f6089zyhKqkFVOX) {
                return -1L;
            }
            return Math.min(Math.max(jUptimeMillis, 1000L), this.f6089zyhKqkFVOX - jUptimeMillis);
        }
    }

    public static class FontProviderHelper {
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public FontsContractCompat.FontFamilyResult m6140EcrQTnpuWeUzy(Context context, FontRequest fontRequest) {
            return FontsContractCompat.m4635EcrQTnpuWeUzy(context, null, fontRequest);
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public void m6141RSAaYb(Context context, ContentObserver contentObserver) {
            context.getContentResolver().unregisterContentObserver(contentObserver);
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public void m6142ixm(Context context, Uri uri, ContentObserver contentObserver) {
            context.getContentResolver().registerContentObserver(uri, false, contentObserver);
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public Typeface m6143zyhKqkFVOX(Context context, FontsContractCompat.FontInfo fontInfo) {
            return FontsContractCompat.m4637zyhKqkFVOX(context, null, new FontsContractCompat.FontInfo[]{fontInfo});
        }
    }

    public static class FontRequestMetadataLoader implements EmojiCompat.MetadataRepoLoader {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final FontRequest f6090EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final Object f6091RSAaYb = new Object();

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public ContentObserver f6092fZsNJMl;

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public EmojiCompat.MetadataRepoLoaderCallback f6093lCixm;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final FontProviderHelper f6094ixm;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public RetryPolicy f6095puWeUzyhK;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final Context f6096zyhKqkFVOX;

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public Runnable f6097YbLdHgwGPDjtfZsN;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public Executor f6098jtfZsNJMlC;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public ThreadPoolExecutor f6099qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public Handler f6100oBRSAaY;

        public FontRequestMetadataLoader(Context context, FontRequest fontRequest, FontProviderHelper fontProviderHelper) {
            Preconditions.m4745lCixm(context, "Context cannot be null");
            Preconditions.m4745lCixm(fontRequest, "FontRequest cannot be null");
            this.f6096zyhKqkFVOX = context.getApplicationContext();
            this.f6090EcrQTnpuWeUzy = fontRequest;
            this.f6094ixm = fontProviderHelper;
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final void m6144EcrQTnpuWeUzy() {
            synchronized (this.f6091RSAaYb) {
                try {
                    this.f6093lCixm = null;
                    ContentObserver contentObserver = this.f6092fZsNJMl;
                    if (contentObserver != null) {
                        this.f6094ixm.m6141RSAaYb(this.f6096zyhKqkFVOX, contentObserver);
                        this.f6092fZsNJMl = null;
                    }
                    Handler handler = this.f6100oBRSAaY;
                    if (handler != null) {
                        handler.removeCallbacks(this.f6097YbLdHgwGPDjtfZsN);
                    }
                    this.f6100oBRSAaY = null;
                    ThreadPoolExecutor threadPoolExecutor = this.f6099qkFVOXoBRSAaY;
                    if (threadPoolExecutor != null) {
                        threadPoolExecutor.shutdown();
                    }
                    this.f6098jtfZsNJMlC = null;
                    this.f6099qkFVOXoBRSAaY = null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public void m6145RSAaYb() {
            synchronized (this.f6091RSAaYb) {
                try {
                    if (this.f6093lCixm == null) {
                        return;
                    }
                    if (this.f6098jtfZsNJMlC == null) {
                        ThreadPoolExecutor threadPoolExecutorM6047EcrQTnpuWeUzy = ConcurrencyHelpers.m6047EcrQTnpuWeUzy("emojiCompat");
                        this.f6099qkFVOXoBRSAaY = threadPoolExecutorM6047EcrQTnpuWeUzy;
                        this.f6098jtfZsNJMlC = threadPoolExecutorM6047EcrQTnpuWeUzy;
                    }
                    this.f6098jtfZsNJMlC.execute(new Runnable() { // from class: androidx.emoji2.text.Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f6190hKqkFVOX.m6146ixm();
                        }
                    });
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public void m6146ixm() {
            synchronized (this.f6091RSAaYb) {
                try {
                    if (this.f6093lCixm == null) {
                        return;
                    }
                    try {
                        FontsContractCompat.FontInfo fontInfoM6149oBRSAaY = m6149oBRSAaY();
                        int iM4642EcrQTnpuWeUzy = fontInfoM6149oBRSAaY.m4642EcrQTnpuWeUzy();
                        if (iM4642EcrQTnpuWeUzy == 2) {
                            synchronized (this.f6091RSAaYb) {
                                try {
                                    RetryPolicy retryPolicy = this.f6095puWeUzyhK;
                                    if (retryPolicy != null) {
                                        long jMo6139zyhKqkFVOX = retryPolicy.mo6139zyhKqkFVOX();
                                        if (jMo6139zyhKqkFVOX >= 0) {
                                            m6147jtfZsNJMlC(fontInfoM6149oBRSAaY.m4643RSAaYb(), jMo6139zyhKqkFVOX);
                                            return;
                                        }
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                        }
                        if (iM4642EcrQTnpuWeUzy != 0) {
                            throw new RuntimeException("fetchFonts result is not OK. (" + iM4642EcrQTnpuWeUzy + ")");
                        }
                        try {
                            TraceCompat.m4590zyhKqkFVOX("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                            Typeface typefaceM6143zyhKqkFVOX = this.f6094ixm.m6143zyhKqkFVOX(this.f6096zyhKqkFVOX, fontInfoM6149oBRSAaY);
                            ByteBuffer byteBufferM4327jtfZsNJMlC = TypefaceCompatUtil.m4327jtfZsNJMlC(this.f6096zyhKqkFVOX, null, fontInfoM6149oBRSAaY.m4643RSAaYb());
                            if (byteBufferM4327jtfZsNJMlC == null || typefaceM6143zyhKqkFVOX == null) {
                                throw new RuntimeException("Unable to open file.");
                            }
                            MetadataRepo metadataRepoM6159EcrQTnpuWeUzy = MetadataRepo.m6159EcrQTnpuWeUzy(typefaceM6143zyhKqkFVOX, byteBufferM4327jtfZsNJMlC);
                            TraceCompat.m4589EcrQTnpuWeUzy();
                            synchronized (this.f6091RSAaYb) {
                                try {
                                    EmojiCompat.MetadataRepoLoaderCallback metadataRepoLoaderCallback = this.f6093lCixm;
                                    if (metadataRepoLoaderCallback != null) {
                                        metadataRepoLoaderCallback.mo6091EcrQTnpuWeUzy(metadataRepoM6159EcrQTnpuWeUzy);
                                    }
                                } catch (Throwable th2) {
                                    throw th2;
                                }
                            }
                            m6144EcrQTnpuWeUzy();
                        } catch (Throwable th3) {
                            TraceCompat.m4589EcrQTnpuWeUzy();
                            throw th3;
                        }
                    } catch (Throwable th4) {
                        synchronized (this.f6091RSAaYb) {
                            try {
                                EmojiCompat.MetadataRepoLoaderCallback metadataRepoLoaderCallback2 = this.f6093lCixm;
                                if (metadataRepoLoaderCallback2 != null) {
                                    metadataRepoLoaderCallback2.mo6092zyhKqkFVOX(th4);
                                }
                                m6144EcrQTnpuWeUzy();
                            } catch (Throwable th5) {
                                throw th5;
                            }
                        }
                    }
                } catch (Throwable th6) {
                    throw th6;
                }
            }
        }

        @Override // androidx.emoji2.text.EmojiCompat.MetadataRepoLoader
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public void mo6096zyhKqkFVOX(EmojiCompat.MetadataRepoLoaderCallback metadataRepoLoaderCallback) {
            Preconditions.m4745lCixm(metadataRepoLoaderCallback, "LoaderCallback cannot be null");
            synchronized (this.f6091RSAaYb) {
                this.f6093lCixm = metadataRepoLoaderCallback;
            }
            m6145RSAaYb();
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public final void m6147jtfZsNJMlC(Uri uri, long j) {
            synchronized (this.f6091RSAaYb) {
                try {
                    Handler handlerM6048ixm = this.f6100oBRSAaY;
                    if (handlerM6048ixm == null) {
                        handlerM6048ixm = ConcurrencyHelpers.m6048ixm();
                        this.f6100oBRSAaY = handlerM6048ixm;
                    }
                    if (this.f6092fZsNJMl == null) {
                        ContentObserver contentObserver = new ContentObserver(handlerM6048ixm) { // from class: androidx.emoji2.text.FontRequestEmojiCompatConfig.FontRequestMetadataLoader.1
                            @Override // android.database.ContentObserver
                            public void onChange(boolean z, Uri uri2) {
                                FontRequestMetadataLoader.this.m6145RSAaYb();
                            }
                        };
                        this.f6092fZsNJMl = contentObserver;
                        this.f6094ixm.m6142ixm(this.f6096zyhKqkFVOX, uri, contentObserver);
                    }
                    if (this.f6097YbLdHgwGPDjtfZsN == null) {
                        this.f6097YbLdHgwGPDjtfZsN = new Runnable() { // from class: androidx.emoji2.text.Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f6189hKqkFVOX.m6145RSAaYb();
                            }
                        };
                    }
                    handlerM6048ixm.postDelayed(this.f6097YbLdHgwGPDjtfZsN, j);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public void m6148qkFVOXoBRSAaY(Executor executor) {
            synchronized (this.f6091RSAaYb) {
                this.f6098jtfZsNJMlC = executor;
            }
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final FontsContractCompat.FontInfo m6149oBRSAaY() {
            try {
                FontsContractCompat.FontFamilyResult fontFamilyResultM6140EcrQTnpuWeUzy = this.f6094ixm.m6140EcrQTnpuWeUzy(this.f6096zyhKqkFVOX, this.f6090EcrQTnpuWeUzy);
                if (fontFamilyResultM6140EcrQTnpuWeUzy.m4640ixm() == 0) {
                    FontsContractCompat.FontInfo[] fontInfoArrM4639EcrQTnpuWeUzy = fontFamilyResultM6140EcrQTnpuWeUzy.m4639EcrQTnpuWeUzy();
                    if (fontInfoArrM4639EcrQTnpuWeUzy == null || fontInfoArrM4639EcrQTnpuWeUzy.length == 0) {
                        throw new RuntimeException("fetchFonts failed (empty result)");
                    }
                    return fontInfoArrM4639EcrQTnpuWeUzy[0];
                }
                throw new RuntimeException("fetchFonts failed (" + fontFamilyResultM6140EcrQTnpuWeUzy.m4640ixm() + ")");
            } catch (PackageManager.NameNotFoundException e) {
                throw new RuntimeException("provider not found", e);
            }
        }
    }

    public static abstract class RetryPolicy {
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public abstract long mo6139zyhKqkFVOX();
    }

    public FontRequestEmojiCompatConfig(Context context, FontRequest fontRequest) {
        super(new FontRequestMetadataLoader(context, fontRequest, f6087YbLdHgwGPDjtfZsN));
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public FontRequestEmojiCompatConfig m6138ixm(Executor executor) {
        ((FontRequestMetadataLoader) m6094zyhKqkFVOX()).m6148qkFVOXoBRSAaY(executor);
        return this;
    }
}
