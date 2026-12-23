package androidx.emoji2.text;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.view.KeyEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import androidx.collection.ArraySet;
import androidx.core.util.Preconditions;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: classes.dex */
public class EmojiCompat {

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public static volatile EmojiCompat f6025zyhKqkFVOX;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Set f6026EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final int f6027DjtfZs;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final int[] f6029fZsNJMl;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final boolean f6030lCixm;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final int f6031qkFVOXoB;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final boolean f6033puWeUzyhK;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final boolean f6035YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final GlyphChecker f6036zyhKq;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final MetadataRepoLoader f6037jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final SpanFactory f6038qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final CompatInternal f6039oBRSAaY;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public static final Object f6024RSAaYbLdHgwGP = new Object();

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public static final Object f6023EcrQTnpuWeU = new Object();

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final ReadWriteLock f6034zyhKqkFVOX = new ReentrantReadWriteLock();

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public volatile int f6032ixm = 3;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final Handler f6028RSAaYb = new Handler(Looper.getMainLooper());

    @Retention(RetentionPolicy.SOURCE)
    public @interface CodepointSequenceMatchResult {
    }

    public static class CompatInternal {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final EmojiCompat f6040zyhKqkFVOX;

        public CompatInternal(EmojiCompat emojiCompat) {
            this.f6040zyhKqkFVOX = emojiCompat;
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public CharSequence mo6087EcrQTnpuWeUzy(CharSequence charSequence, int i, int i2, int i3, boolean z) {
            return charSequence;
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public void mo6088ixm(EditorInfo editorInfo) {
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public void mo6089zyhKqkFVOX() {
            this.f6040zyhKqkFVOX.m6078RSAaYbLdHgwGP();
        }
    }

    public static final class CompatInternal19 extends CompatInternal {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public volatile EmojiProcessor f6041EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public volatile MetadataRepo f6042ixm;

        public CompatInternal19(EmojiCompat emojiCompat) {
            super(emojiCompat);
        }

        @Override // androidx.emoji2.text.EmojiCompat.CompatInternal
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public CharSequence mo6087EcrQTnpuWeUzy(CharSequence charSequence, int i, int i2, int i3, boolean z) {
            return this.f6041EcrQTnpuWeUzy.m6120puWeUzyhK(charSequence, i, i2, i3, z);
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public void m6090RSAaYb(MetadataRepo metadataRepo) {
            if (metadataRepo == null) {
                this.f6040zyhKqkFVOX.m6082zyhKq(new IllegalArgumentException("metadataRepo cannot be null"));
                return;
            }
            this.f6042ixm = metadataRepo;
            MetadataRepo metadataRepo2 = this.f6042ixm;
            SpanFactory spanFactory = this.f6040zyhKqkFVOX.f6038qkFVOXoBRSAaY;
            GlyphChecker glyphChecker = this.f6040zyhKqkFVOX.f6036zyhKq;
            EmojiCompat emojiCompat = this.f6040zyhKqkFVOX;
            this.f6041EcrQTnpuWeUzy = new EmojiProcessor(metadataRepo2, spanFactory, glyphChecker, emojiCompat.f6030lCixm, emojiCompat.f6029fZsNJMl, EmojiExclusions.m6110zyhKqkFVOX());
            this.f6040zyhKqkFVOX.m6078RSAaYbLdHgwGP();
        }

        @Override // androidx.emoji2.text.EmojiCompat.CompatInternal
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        public void mo6088ixm(EditorInfo editorInfo) {
            editorInfo.extras.putInt("android.support.text.emoji.emojiCompat_metadataVersion", this.f6042ixm.m6166oBRSAaY());
            editorInfo.extras.putBoolean("android.support.text.emoji.emojiCompat_replaceAll", this.f6040zyhKqkFVOX.f6033puWeUzyhK);
        }

        @Override // androidx.emoji2.text.EmojiCompat.CompatInternal
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public void mo6089zyhKqkFVOX() {
            try {
                this.f6040zyhKqkFVOX.f6037jtfZsNJMlC.mo6096zyhKqkFVOX(new MetadataRepoLoaderCallback() { // from class: androidx.emoji2.text.EmojiCompat.CompatInternal19.1
                    @Override // androidx.emoji2.text.EmojiCompat.MetadataRepoLoaderCallback
                    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
                    public void mo6091EcrQTnpuWeUzy(MetadataRepo metadataRepo) {
                        CompatInternal19.this.m6090RSAaYb(metadataRepo);
                    }

                    @Override // androidx.emoji2.text.EmojiCompat.MetadataRepoLoaderCallback
                    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
                    public void mo6092zyhKqkFVOX(Throwable th) {
                        CompatInternal19.this.f6040zyhKqkFVOX.m6082zyhKq(th);
                    }
                });
            } catch (Throwable th) {
                this.f6040zyhKqkFVOX.m6082zyhKq(th);
            }
        }
    }

    public static abstract class Config {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public SpanFactory f6044EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public boolean f6045RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public boolean f6048ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final MetadataRepoLoader f6050zyhKqkFVOX;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public Set f6051jtfZsNJMlC;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public boolean f6052qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public int[] f6053oBRSAaY;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public int f6049puWeUzyhK = -16711936;

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public int f6047lCixm = 0;

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public GlyphChecker f6046fZsNJMl = new DefaultGlyphChecker();

        public Config(MetadataRepoLoader metadataRepoLoader) {
            Preconditions.m4745lCixm(metadataRepoLoader, "metadataLoader cannot be null.");
            this.f6050zyhKqkFVOX = metadataRepoLoader;
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public Config m6093EcrQTnpuWeUzy(int i) {
            this.f6047lCixm = i;
            return this;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final MetadataRepoLoader m6094zyhKqkFVOX() {
            return this.f6050zyhKqkFVOX;
        }
    }

    public static class DefaultSpanFactory implements SpanFactory {
        @Override // androidx.emoji2.text.EmojiCompat.SpanFactory
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public EmojiSpan mo6095zyhKqkFVOX(TypefaceEmojiRasterizer typefaceEmojiRasterizer) {
            return new TypefaceEmojiSpan(typefaceEmojiRasterizer);
        }
    }

    public interface GlyphChecker {
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        boolean mo6064zyhKqkFVOX(CharSequence charSequence, int i, int i2, int i3);
    }

    public static abstract class InitCallback {
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public void mo1507EcrQTnpuWeUzy() {
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public void mo1508zyhKqkFVOX(Throwable th) {
        }
    }

    public static class ListenerDispatcher implements Runnable {

        /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
        public final int f6054VOXoBRSAa;

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public final Throwable f6055EcrQTnpuWeUz;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final List f6056hKqkFVOX;

        public ListenerDispatcher(InitCallback initCallback, int i) {
            this(Arrays.asList((InitCallback) Preconditions.m4745lCixm(initCallback, "initCallback cannot be null")), i, null);
        }

        @Override // java.lang.Runnable
        public void run() {
            int size = this.f6056hKqkFVOX.size();
            int i = 0;
            if (this.f6054VOXoBRSAa != 1) {
                while (i < size) {
                    ((InitCallback) this.f6056hKqkFVOX.get(i)).mo1508zyhKqkFVOX(this.f6055EcrQTnpuWeUz);
                    i++;
                }
            } else {
                while (i < size) {
                    ((InitCallback) this.f6056hKqkFVOX.get(i)).mo1507EcrQTnpuWeUzy();
                    i++;
                }
            }
        }

        public ListenerDispatcher(Collection collection, int i) {
            this(collection, i, null);
        }

        public ListenerDispatcher(Collection collection, int i, Throwable th) {
            Preconditions.m4745lCixm(collection, "initCallbacks cannot be null");
            this.f6056hKqkFVOX = new ArrayList(collection);
            this.f6054VOXoBRSAa = i;
            this.f6055EcrQTnpuWeUz = th;
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface LoadStrategy {
    }

    public interface MetadataRepoLoader {
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        void mo6096zyhKqkFVOX(MetadataRepoLoaderCallback metadataRepoLoaderCallback);
    }

    public static abstract class MetadataRepoLoaderCallback {
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public abstract void mo6091EcrQTnpuWeUzy(MetadataRepo metadataRepo);

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public abstract void mo6092zyhKqkFVOX(Throwable th);
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface ReplaceStrategy {
    }

    public interface SpanFactory {
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        EmojiSpan mo6095zyhKqkFVOX(TypefaceEmojiRasterizer typefaceEmojiRasterizer);
    }

    public EmojiCompat(Config config) {
        this.f6033puWeUzyhK = config.f6048ixm;
        this.f6030lCixm = config.f6045RSAaYb;
        this.f6029fZsNJMl = config.f6053oBRSAaY;
        this.f6035YbLdHgwGPDjtfZsN = config.f6052qkFVOXoBRSAaY;
        this.f6027DjtfZs = config.f6049puWeUzyhK;
        this.f6037jtfZsNJMlC = config.f6050zyhKqkFVOX;
        this.f6031qkFVOXoB = config.f6047lCixm;
        this.f6036zyhKq = config.f6046fZsNJMl;
        ArraySet arraySet = new ArraySet();
        this.f6026EcrQTnpuWeUzy = arraySet;
        SpanFactory spanFactory = config.f6044EcrQTnpuWeUzy;
        this.f6038qkFVOXoBRSAaY = spanFactory == null ? new DefaultSpanFactory() : spanFactory;
        Set set = config.f6051jtfZsNJMlC;
        if (set != null && !set.isEmpty()) {
            arraySet.addAll(config.f6051jtfZsNJMlC);
        }
        this.f6039oBRSAaY = new CompatInternal19(this);
        m6079qkFVOXoB();
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static boolean m6066lCixm() {
        return f6025zyhKqkFVOX != null;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static EmojiCompat m6067ixm() {
        EmojiCompat emojiCompat;
        synchronized (f6024RSAaYbLdHgwGP) {
            emojiCompat = f6025zyhKqkFVOX;
            Preconditions.m4749YbLdHgwGPDjtfZsN(emojiCompat != null, "EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.");
        }
        return emojiCompat;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static EmojiCompat m6068puWeUzyhK(Config config) {
        EmojiCompat emojiCompat;
        EmojiCompat emojiCompat2 = f6025zyhKqkFVOX;
        if (emojiCompat2 != null) {
            return emojiCompat2;
        }
        synchronized (f6024RSAaYbLdHgwGP) {
            try {
                emojiCompat = f6025zyhKqkFVOX;
                if (emojiCompat == null) {
                    emojiCompat = new EmojiCompat(config);
                    f6025zyhKqkFVOX = emojiCompat;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return emojiCompat;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static boolean m6070jtfZsNJMlC(InputConnection inputConnection, Editable editable, int i, int i2, boolean z) {
        return EmojiProcessor.m6113EcrQTnpuWeUzy(inputConnection, editable, i, i2, z);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static boolean m6071qkFVOXoBRSAaY(Editable editable, int i, KeyEvent keyEvent) {
        return EmojiProcessor.m6114ixm(editable, i, keyEvent);
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public void m6072DjtfZs() {
        Preconditions.m4749YbLdHgwGPDjtfZsN(this.f6031qkFVOXoB == 1, "Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading");
        if (m6081YbLdHgwGPDjtfZsN()) {
            return;
        }
        this.f6034zyhKqkFVOX.writeLock().lock();
        try {
            if (this.f6032ixm == 0) {
                this.f6034zyhKqkFVOX.writeLock().unlock();
                return;
            }
            this.f6032ixm = 0;
            this.f6034zyhKqkFVOX.writeLock().unlock();
            this.f6039oBRSAaY.mo6089zyhKqkFVOX();
        } catch (Throwable th) {
            this.f6034zyhKqkFVOX.writeLock().unlock();
            throw th;
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public int m6073RSAaYb() {
        return this.f6027DjtfZs;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public boolean m6074fZsNJMl() {
        return this.f6035YbLdHgwGPDjtfZsN;
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public CharSequence m6075EcrQTnpuWeU(CharSequence charSequence) {
        return m6085zyhKqkFVOX(charSequence, 0, charSequence == null ? 0 : charSequence.length());
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public void m6076lCixm(InitCallback initCallback) {
        Preconditions.m4745lCixm(initCallback, "initCallback cannot be null");
        this.f6034zyhKqkFVOX.writeLock().lock();
        try {
            this.f6026EcrQTnpuWeUzy.remove(initCallback);
        } finally {
            this.f6034zyhKqkFVOX.writeLock().unlock();
        }
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public CharSequence m6077DjtfZsNJMl(CharSequence charSequence, int i, int i2, int i3, int i4) {
        boolean z;
        Preconditions.m4749YbLdHgwGPDjtfZsN(m6081YbLdHgwGPDjtfZsN(), "Not initialized yet");
        Preconditions.m4750jtfZsNJMlC(i, "start cannot be negative");
        Preconditions.m4750jtfZsNJMlC(i2, "end cannot be negative");
        Preconditions.m4750jtfZsNJMlC(i3, "maxEmojiCount cannot be negative");
        Preconditions.m4742EcrQTnpuWeUzy(i <= i2, "start should be <= than end");
        if (charSequence == null) {
            return null;
        }
        Preconditions.m4742EcrQTnpuWeUzy(i <= charSequence.length(), "start should be < than charSequence length");
        Preconditions.m4742EcrQTnpuWeUzy(i2 <= charSequence.length(), "end should be < than charSequence length");
        if (charSequence.length() == 0 || i == i2) {
            return charSequence;
        }
        if (i4 != 1) {
            z = i4 != 2 ? this.f6033puWeUzyhK : false;
        } else {
            z = true;
        }
        return this.f6039oBRSAaY.mo6087EcrQTnpuWeUzy(charSequence, i, i2, i3, z);
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public void m6078RSAaYbLdHgwGP() {
        ArrayList arrayList = new ArrayList();
        this.f6034zyhKqkFVOX.writeLock().lock();
        try {
            this.f6032ixm = 1;
            arrayList.addAll(this.f6026EcrQTnpuWeUzy);
            this.f6026EcrQTnpuWeUzy.clear();
            this.f6034zyhKqkFVOX.writeLock().unlock();
            this.f6028RSAaYb.post(new ListenerDispatcher(arrayList, this.f6032ixm));
        } catch (Throwable th) {
            this.f6034zyhKqkFVOX.writeLock().unlock();
            throw th;
        }
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final void m6079qkFVOXoB() {
        this.f6034zyhKqkFVOX.writeLock().lock();
        try {
            if (this.f6031qkFVOXoB == 0) {
                this.f6032ixm = 0;
            }
            this.f6034zyhKqkFVOX.writeLock().unlock();
            if (m6086oBRSAaY() == 0) {
                this.f6039oBRSAaY.mo6089zyhKqkFVOX();
            }
        } catch (Throwable th) {
            this.f6034zyhKqkFVOX.writeLock().unlock();
            throw th;
        }
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public void m6080ixm(InitCallback initCallback) {
        Preconditions.m4745lCixm(initCallback, "initCallback cannot be null");
        this.f6034zyhKqkFVOX.writeLock().lock();
        try {
            if (this.f6032ixm == 1 || this.f6032ixm == 2) {
                this.f6028RSAaYb.post(new ListenerDispatcher(initCallback, this.f6032ixm));
            } else {
                this.f6026EcrQTnpuWeUzy.add(initCallback);
            }
        } finally {
            this.f6034zyhKqkFVOX.writeLock().unlock();
        }
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final boolean m6081YbLdHgwGPDjtfZsN() {
        return m6086oBRSAaY() == 1;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public void m6082zyhKq(Throwable th) {
        ArrayList arrayList = new ArrayList();
        this.f6034zyhKqkFVOX.writeLock().lock();
        try {
            this.f6032ixm = 2;
            arrayList.addAll(this.f6026EcrQTnpuWeUzy);
            this.f6026EcrQTnpuWeUzy.clear();
            this.f6034zyhKqkFVOX.writeLock().unlock();
            this.f6028RSAaYb.post(new ListenerDispatcher(arrayList, this.f6032ixm, th));
        } catch (Throwable th2) {
            this.f6034zyhKqkFVOX.writeLock().unlock();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public void m6083xm(EditorInfo editorInfo) {
        if (!m6081YbLdHgwGPDjtfZsN() || editorInfo == null) {
            return;
        }
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        this.f6039oBRSAaY.mo6088ixm(editorInfo);
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public CharSequence m6084OXoBRSAaYbL(CharSequence charSequence, int i, int i2, int i3) {
        return m6077DjtfZsNJMl(charSequence, i, i2, i3, 0);
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public CharSequence m6085zyhKqkFVOX(CharSequence charSequence, int i, int i2) {
        return m6084OXoBRSAaYbL(charSequence, i, i2, Integer.MAX_VALUE);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public int m6086oBRSAaY() {
        this.f6034zyhKqkFVOX.readLock().lock();
        try {
            return this.f6032ixm;
        } finally {
            this.f6034zyhKqkFVOX.readLock().unlock();
        }
    }
}
