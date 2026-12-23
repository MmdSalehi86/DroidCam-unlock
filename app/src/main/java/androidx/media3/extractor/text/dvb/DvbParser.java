package androidx.media3.extractor.text.dvb;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.SparseArray;
import androidx.media3.common.text.Cue;
import androidx.media3.common.util.Consumer;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableBitArray;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.text.CuesWithTiming;
import androidx.media3.extractor.text.Subtitle;
import androidx.media3.extractor.text.SubtitleParser;
import com.dev47apps.obsdroidcam.TnpuWeUzyhK;
import com.dev47apps.obsdroidcam.Yk;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class DvbParser implements SubtitleParser {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Paint f12786EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final DisplayDefinition f12787RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Canvas f12788ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Paint f12789zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final SubtitleService f12790jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public Bitmap f12791qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final ClutDefinition f12792oBRSAaY;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static final byte[] f12785puWeUzyhK = {0, 7, 8, 15};

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static final byte[] f12784lCixm = {0, 119, -120, -1};

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static final byte[] f12783fZsNJMl = {0, 17, 34, 51, 68, 85, 102, 119, -120, -103, -86, -69, -52, -35, -18, -1};

    public static final class ClutDefinition {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final int[] f12793EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final int[] f12794RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final int[] f12795ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final int f12796zyhKqkFVOX;

        public ClutDefinition(int i, int[] iArr, int[] iArr2, int[] iArr3) {
            this.f12796zyhKqkFVOX = i;
            this.f12793EcrQTnpuWeUzy = iArr;
            this.f12795ixm = iArr2;
            this.f12794RSAaYb = iArr3;
        }
    }

    public static final class DisplayDefinition {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final int f12797EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final int f12798RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final int f12799ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final int f12800zyhKqkFVOX;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public final int f12801jtfZsNJMlC;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final int f12802oBRSAaY;

        public DisplayDefinition(int i, int i2, int i3, int i4, int i5, int i6) {
            this.f12800zyhKqkFVOX = i;
            this.f12797EcrQTnpuWeUzy = i2;
            this.f12799ixm = i3;
            this.f12798RSAaYb = i4;
            this.f12802oBRSAaY = i5;
            this.f12801jtfZsNJMlC = i6;
        }
    }

    public static final class ObjectData {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final boolean f12803EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final byte[] f12804RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final byte[] f12805ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final int f12806zyhKqkFVOX;

        public ObjectData(int i, boolean z, byte[] bArr, byte[] bArr2) {
            this.f12806zyhKqkFVOX = i;
            this.f12803EcrQTnpuWeUzy = z;
            this.f12805ixm = bArr;
            this.f12804RSAaYb = bArr2;
        }
    }

    public static final class PageComposition {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final int f12807EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final SparseArray f12808RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final int f12809ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final int f12810zyhKqkFVOX;

        public PageComposition(int i, int i2, int i3, SparseArray sparseArray) {
            this.f12810zyhKqkFVOX = i;
            this.f12807EcrQTnpuWeUzy = i2;
            this.f12809ixm = i3;
            this.f12808RSAaYb = sparseArray;
        }
    }

    public static final class PageRegion {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final int f12811EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final int f12812zyhKqkFVOX;

        public PageRegion(int i, int i2) {
            this.f12812zyhKqkFVOX = i;
            this.f12811EcrQTnpuWeUzy = i2;
        }
    }

    public static final class RegionComposition {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final boolean f12813EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final int f12814RSAaYb;

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public final int f12815fZsNJMl;

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public final int f12816lCixm;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final int f12817ixm;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public final int f12818puWeUzyhK;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final int f12819zyhKqkFVOX;

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public final SparseArray f12820YbLdHgwGPDjtfZsN;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public final int f12821jtfZsNJMlC;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public final int f12822qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final int f12823oBRSAaY;

        public RegionComposition(int i, boolean z, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, SparseArray sparseArray) {
            this.f12819zyhKqkFVOX = i;
            this.f12813EcrQTnpuWeUzy = z;
            this.f12817ixm = i2;
            this.f12814RSAaYb = i3;
            this.f12823oBRSAaY = i4;
            this.f12821jtfZsNJMlC = i5;
            this.f12822qkFVOXoBRSAaY = i6;
            this.f12818puWeUzyhK = i7;
            this.f12816lCixm = i8;
            this.f12815fZsNJMl = i9;
            this.f12820YbLdHgwGPDjtfZsN = sparseArray;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public void m12913zyhKqkFVOX(RegionComposition regionComposition) {
            SparseArray sparseArray = regionComposition.f12820YbLdHgwGPDjtfZsN;
            for (int i = 0; i < sparseArray.size(); i++) {
                this.f12820YbLdHgwGPDjtfZsN.put(sparseArray.keyAt(i), (RegionObject) sparseArray.valueAt(i));
            }
        }
    }

    public static final class RegionObject {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final int f12824EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final int f12825RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final int f12826ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final int f12827zyhKqkFVOX;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public final int f12828jtfZsNJMlC;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final int f12829oBRSAaY;

        public RegionObject(int i, int i2, int i3, int i4, int i5, int i6) {
            this.f12827zyhKqkFVOX = i;
            this.f12824EcrQTnpuWeUzy = i2;
            this.f12826ixm = i3;
            this.f12825RSAaYb = i4;
            this.f12829oBRSAaY = i5;
            this.f12828jtfZsNJMlC = i6;
        }
    }

    public static final class SubtitleService {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final int f12830EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public PageComposition f12832lCixm;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public DisplayDefinition f12834puWeUzyhK;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final int f12835zyhKqkFVOX;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final SparseArray f12833ixm = new SparseArray();

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final SparseArray f12831RSAaYb = new SparseArray();

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final SparseArray f12838oBRSAaY = new SparseArray();

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public final SparseArray f12836jtfZsNJMlC = new SparseArray();

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public final SparseArray f12837qkFVOXoBRSAaY = new SparseArray();

        public SubtitleService(int i, int i2) {
            this.f12835zyhKqkFVOX = i;
            this.f12830EcrQTnpuWeUzy = i2;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public void m12914zyhKqkFVOX() {
            this.f12833ixm.clear();
            this.f12831RSAaYb.clear();
            this.f12838oBRSAaY.clear();
            this.f12836jtfZsNJMlC.clear();
            this.f12837qkFVOXoBRSAaY.clear();
            this.f12834puWeUzyhK = null;
            this.f12832lCixm = null;
        }
    }

    public DvbParser(List list) {
        ParsableByteArray parsableByteArray = new ParsableByteArray((byte[]) list.get(0));
        int iM8233OXoBRS = parsableByteArray.m8233OXoBRS();
        int iM8233OXoBRS2 = parsableByteArray.m8233OXoBRS();
        Paint paint = new Paint();
        this.f12789zyhKqkFVOX = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        paint.setPathEffect(null);
        Paint paint2 = new Paint();
        this.f12786EcrQTnpuWeUzy = paint2;
        paint2.setStyle(Paint.Style.FILL);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
        paint2.setPathEffect(null);
        this.f12788ixm = new Canvas();
        this.f12787RSAaYb = new DisplayDefinition(719, 575, 0, 719, 0, 575);
        this.f12792oBRSAaY = new ClutDefinition(0, m12911oBRSAaY(), m12907jtfZsNJMlC(), m12908qkFVOXoBRSAaY());
        this.f12790jtfZsNJMlC = new SubtitleService(iM8233OXoBRS, iM8233OXoBRS2);
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static void m12896DjtfZs(byte[] bArr, int[] iArr, int i, int i2, int i3, Paint paint, Canvas canvas) {
        int[] iArr2;
        Paint paint2;
        Canvas canvas2;
        byte[] bArr2;
        byte[] bArr3;
        ParsableBitArray parsableBitArray = new ParsableBitArray(bArr);
        byte[] bArrM12897RSAaYb = null;
        byte[] bArrM12897RSAaYb2 = null;
        int iM12900lCixm = i2;
        int i4 = i3;
        byte[] bArrM12897RSAaYb3 = null;
        while (parsableBitArray.m8207EcrQTnpuWeUzy() != 0) {
            int iM8217puWeUzyhK = parsableBitArray.m8217puWeUzyhK(8);
            if (iM8217puWeUzyhK != 240) {
                switch (iM8217puWeUzyhK) {
                    case 16:
                        iArr2 = iArr;
                        paint2 = paint;
                        canvas2 = canvas;
                        if (i != 3) {
                            if (i == 2) {
                                bArr3 = bArrM12897RSAaYb2 == null ? f12785puWeUzyhK : bArrM12897RSAaYb2;
                            } else {
                                bArr2 = null;
                            }
                            iM12900lCixm = m12900lCixm(parsableBitArray, iArr2, bArr2, iM12900lCixm, i4, paint2, canvas2);
                            parsableBitArray.m8216ixm();
                        } else {
                            bArr3 = bArrM12897RSAaYb3 == null ? f12784lCixm : bArrM12897RSAaYb3;
                        }
                        bArr2 = bArr3;
                        iM12900lCixm = m12900lCixm(parsableBitArray, iArr2, bArr2, iM12900lCixm, i4, paint2, canvas2);
                        parsableBitArray.m8216ixm();
                        break;
                    case 17:
                        iArr2 = iArr;
                        Paint paint3 = paint;
                        canvas2 = canvas;
                        paint2 = paint3;
                        iM12900lCixm = m12898fZsNJMl(parsableBitArray, iArr2, i == 3 ? bArrM12897RSAaYb == null ? f12783fZsNJMl : bArrM12897RSAaYb : null, iM12900lCixm, i4, paint2, canvas2);
                        parsableBitArray.m8216ixm();
                        break;
                    case 18:
                        iArr2 = iArr;
                        paint2 = paint;
                        canvas2 = canvas;
                        iM12900lCixm = m12906YbLdHgwGPDjtfZsN(parsableBitArray, iArr2, null, iM12900lCixm, i4, paint2, canvas2);
                        break;
                    default:
                        switch (iM8217puWeUzyhK) {
                            case 32:
                                bArrM12897RSAaYb2 = m12897RSAaYb(4, 4, parsableBitArray);
                                break;
                            case 33:
                                bArrM12897RSAaYb3 = m12897RSAaYb(4, 8, parsableBitArray);
                                break;
                            case 34:
                                bArrM12897RSAaYb = m12897RSAaYb(16, 8, parsableBitArray);
                                break;
                        }
                        iArr2 = iArr;
                        paint2 = paint;
                        canvas2 = canvas;
                        break;
                }
            } else {
                iArr2 = iArr;
                paint2 = paint;
                canvas2 = canvas;
                i4 += 2;
                iM12900lCixm = i2;
            }
            iArr = iArr2;
            paint = paint2;
            canvas = canvas2;
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static byte[] m12897RSAaYb(int i, int i2, ParsableBitArray parsableBitArray) {
        byte[] bArr = new byte[i];
        for (int i3 = 0; i3 < i; i3++) {
            bArr[i3] = (byte) parsableBitArray.m8217puWeUzyhK(i2);
        }
        return bArr;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static int m12898fZsNJMl(ParsableBitArray parsableBitArray, int[] iArr, byte[] bArr, int i, int i2, Paint paint, Canvas canvas) {
        int i3;
        int iM8217puWeUzyhK;
        int iM8217puWeUzyhK2;
        boolean z = false;
        while (true) {
            int iM8217puWeUzyhK3 = parsableBitArray.m8217puWeUzyhK(4);
            if (iM8217puWeUzyhK3 != 0) {
                z = z;
                i3 = 1;
            } else if (parsableBitArray.m8222qkFVOXoBRSAaY()) {
                if (parsableBitArray.m8222qkFVOXoBRSAaY()) {
                    int iM8217puWeUzyhK4 = parsableBitArray.m8217puWeUzyhK(2);
                    if (iM8217puWeUzyhK4 == 0) {
                        i3 = 1;
                        iM8217puWeUzyhK3 = 0;
                    } else if (iM8217puWeUzyhK4 == 1) {
                        iM8217puWeUzyhK3 = 0;
                        i3 = 2;
                        z = z;
                    } else if (iM8217puWeUzyhK4 == 2) {
                        iM8217puWeUzyhK = parsableBitArray.m8217puWeUzyhK(4) + 9;
                        iM8217puWeUzyhK2 = parsableBitArray.m8217puWeUzyhK(4);
                    } else if (iM8217puWeUzyhK4 != 3) {
                        z = z;
                        iM8217puWeUzyhK3 = 0;
                        i3 = 0;
                    } else {
                        iM8217puWeUzyhK = parsableBitArray.m8217puWeUzyhK(8) + 25;
                        iM8217puWeUzyhK2 = parsableBitArray.m8217puWeUzyhK(4);
                    }
                } else {
                    iM8217puWeUzyhK = parsableBitArray.m8217puWeUzyhK(2) + 4;
                    iM8217puWeUzyhK2 = parsableBitArray.m8217puWeUzyhK(4);
                }
                z = z;
                i3 = iM8217puWeUzyhK;
                iM8217puWeUzyhK3 = iM8217puWeUzyhK2;
            } else {
                int iM8217puWeUzyhK5 = parsableBitArray.m8217puWeUzyhK(3);
                if (iM8217puWeUzyhK5 != 0) {
                    i3 = iM8217puWeUzyhK5 + 2;
                    iM8217puWeUzyhK3 = 0;
                } else {
                    z = true;
                    iM8217puWeUzyhK3 = 0;
                    i3 = 0;
                }
            }
            if (i3 != 0 && paint != null) {
                if (bArr != null) {
                    iM8217puWeUzyhK3 = bArr[iM8217puWeUzyhK3];
                }
                paint.setColor(iArr[iM8217puWeUzyhK3]);
                canvas.drawRect(i, i2, i + i3, 1 + i2, paint);
            }
            i += i3;
            if (z) {
                return i;
            }
            z = z;
        }
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public static DisplayDefinition m12899EcrQTnpuWeU(ParsableBitArray parsableBitArray) {
        int i;
        int i2;
        int i3;
        int iM8217puWeUzyhK;
        parsableBitArray.m8223OXoBRSAaYbL(4);
        boolean zM8222qkFVOXoBRSAaY = parsableBitArray.m8222qkFVOXoBRSAaY();
        parsableBitArray.m8223OXoBRSAaYbL(3);
        int iM8217puWeUzyhK2 = parsableBitArray.m8217puWeUzyhK(16);
        int iM8217puWeUzyhK3 = parsableBitArray.m8217puWeUzyhK(16);
        if (zM8222qkFVOXoBRSAaY) {
            int iM8217puWeUzyhK4 = parsableBitArray.m8217puWeUzyhK(16);
            int iM8217puWeUzyhK5 = parsableBitArray.m8217puWeUzyhK(16);
            int iM8217puWeUzyhK6 = parsableBitArray.m8217puWeUzyhK(16);
            iM8217puWeUzyhK = parsableBitArray.m8217puWeUzyhK(16);
            i3 = iM8217puWeUzyhK5;
            i2 = iM8217puWeUzyhK6;
            i = iM8217puWeUzyhK4;
        } else {
            i = 0;
            i2 = 0;
            i3 = iM8217puWeUzyhK2;
            iM8217puWeUzyhK = iM8217puWeUzyhK3;
        }
        return new DisplayDefinition(iM8217puWeUzyhK2, iM8217puWeUzyhK3, i, i3, i2, iM8217puWeUzyhK);
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static int m12900lCixm(ParsableBitArray parsableBitArray, int[] iArr, byte[] bArr, int i, int i2, Paint paint, Canvas canvas) {
        int i3;
        int iM8217puWeUzyhK;
        int iM8217puWeUzyhK2;
        boolean z = false;
        while (true) {
            int iM8217puWeUzyhK3 = parsableBitArray.m8217puWeUzyhK(2);
            if (iM8217puWeUzyhK3 != 0) {
                z = z;
                i3 = 1;
            } else {
                if (parsableBitArray.m8222qkFVOXoBRSAaY()) {
                    iM8217puWeUzyhK = parsableBitArray.m8217puWeUzyhK(3) + 3;
                    iM8217puWeUzyhK2 = parsableBitArray.m8217puWeUzyhK(2);
                } else {
                    if (parsableBitArray.m8222qkFVOXoBRSAaY()) {
                        i3 = 1;
                    } else {
                        int iM8217puWeUzyhK4 = parsableBitArray.m8217puWeUzyhK(2);
                        if (iM8217puWeUzyhK4 == 0) {
                            z = true;
                        } else if (iM8217puWeUzyhK4 == 1) {
                            i3 = 2;
                        } else if (iM8217puWeUzyhK4 == 2) {
                            iM8217puWeUzyhK = parsableBitArray.m8217puWeUzyhK(4) + 12;
                            iM8217puWeUzyhK2 = parsableBitArray.m8217puWeUzyhK(2);
                        } else if (iM8217puWeUzyhK4 != 3) {
                            z = z;
                        } else {
                            iM8217puWeUzyhK = parsableBitArray.m8217puWeUzyhK(8) + 29;
                            iM8217puWeUzyhK2 = parsableBitArray.m8217puWeUzyhK(2);
                        }
                        iM8217puWeUzyhK3 = 0;
                        i3 = 0;
                    }
                    iM8217puWeUzyhK3 = 0;
                }
                z = z;
                i3 = iM8217puWeUzyhK;
                iM8217puWeUzyhK3 = iM8217puWeUzyhK2;
            }
            if (i3 != 0 && paint != null) {
                if (bArr != null) {
                    iM8217puWeUzyhK3 = bArr[iM8217puWeUzyhK3];
                }
                paint.setColor(iArr[iM8217puWeUzyhK3]);
                canvas.drawRect(i, i2, i + i3, 1 + i2, paint);
            }
            i += i3;
            if (z) {
                return i;
            }
            z = z;
        }
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public static RegionComposition m12901DjtfZsNJMl(ParsableBitArray parsableBitArray, int i) {
        int i2;
        int iM8217puWeUzyhK;
        int iM8217puWeUzyhK2;
        char c;
        int iM8217puWeUzyhK3 = parsableBitArray.m8217puWeUzyhK(8);
        int i3 = 4;
        parsableBitArray.m8223OXoBRSAaYbL(4);
        boolean zM8222qkFVOXoBRSAaY = parsableBitArray.m8222qkFVOXoBRSAaY();
        parsableBitArray.m8223OXoBRSAaYbL(3);
        int i4 = 16;
        int iM8217puWeUzyhK4 = parsableBitArray.m8217puWeUzyhK(16);
        int iM8217puWeUzyhK5 = parsableBitArray.m8217puWeUzyhK(16);
        int iM8217puWeUzyhK6 = parsableBitArray.m8217puWeUzyhK(3);
        int iM8217puWeUzyhK7 = parsableBitArray.m8217puWeUzyhK(3);
        int i5 = 2;
        parsableBitArray.m8223OXoBRSAaYbL(2);
        int iM8217puWeUzyhK8 = parsableBitArray.m8217puWeUzyhK(8);
        int iM8217puWeUzyhK9 = parsableBitArray.m8217puWeUzyhK(8);
        int iM8217puWeUzyhK10 = parsableBitArray.m8217puWeUzyhK(4);
        int iM8217puWeUzyhK11 = parsableBitArray.m8217puWeUzyhK(2);
        parsableBitArray.m8223OXoBRSAaYbL(2);
        int i6 = i - 10;
        SparseArray sparseArray = new SparseArray();
        while (i6 > 0) {
            int iM8217puWeUzyhK12 = parsableBitArray.m8217puWeUzyhK(i4);
            int iM8217puWeUzyhK13 = parsableBitArray.m8217puWeUzyhK(i5);
            int iM8217puWeUzyhK14 = parsableBitArray.m8217puWeUzyhK(i5);
            int iM8217puWeUzyhK15 = parsableBitArray.m8217puWeUzyhK(12);
            parsableBitArray.m8223OXoBRSAaYbL(i3);
            int iM8217puWeUzyhK16 = parsableBitArray.m8217puWeUzyhK(12);
            int i7 = i6 - 6;
            if (iM8217puWeUzyhK13 != 1) {
                i2 = 2;
                if (iM8217puWeUzyhK13 != 2) {
                    iM8217puWeUzyhK2 = 0;
                    iM8217puWeUzyhK = 0;
                    i6 = i7;
                    c = '\b';
                }
                sparseArray.put(iM8217puWeUzyhK12, new RegionObject(iM8217puWeUzyhK13, iM8217puWeUzyhK14, iM8217puWeUzyhK15, iM8217puWeUzyhK16, iM8217puWeUzyhK2, iM8217puWeUzyhK));
                i4 = 16;
                i5 = i2;
                i3 = 4;
            } else {
                i2 = 2;
            }
            c = '\b';
            i6 -= 8;
            iM8217puWeUzyhK2 = parsableBitArray.m8217puWeUzyhK(8);
            iM8217puWeUzyhK = parsableBitArray.m8217puWeUzyhK(8);
            sparseArray.put(iM8217puWeUzyhK12, new RegionObject(iM8217puWeUzyhK13, iM8217puWeUzyhK14, iM8217puWeUzyhK15, iM8217puWeUzyhK16, iM8217puWeUzyhK2, iM8217puWeUzyhK));
            i4 = 16;
            i5 = i2;
            i3 = 4;
        }
        return new RegionComposition(iM8217puWeUzyhK3, zM8222qkFVOXoBRSAaY, iM8217puWeUzyhK4, iM8217puWeUzyhK5, iM8217puWeUzyhK6, iM8217puWeUzyhK7, iM8217puWeUzyhK8, iM8217puWeUzyhK9, iM8217puWeUzyhK10, iM8217puWeUzyhK11, sparseArray);
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public static ClutDefinition m12902RSAaYbLdHgwGP(ParsableBitArray parsableBitArray, int i) {
        int[] iArr;
        int iM8217puWeUzyhK;
        int i2;
        int iM8217puWeUzyhK2;
        int iM8217puWeUzyhK3;
        int iM8217puWeUzyhK4;
        int i3 = 8;
        int iM8217puWeUzyhK5 = parsableBitArray.m8217puWeUzyhK(8);
        parsableBitArray.m8223OXoBRSAaYbL(8);
        int i4 = 2;
        int i5 = i - 2;
        int[] iArrM12911oBRSAaY = m12911oBRSAaY();
        int[] iArrM12907jtfZsNJMlC = m12907jtfZsNJMlC();
        int[] iArrM12908qkFVOXoBRSAaY = m12908qkFVOXoBRSAaY();
        while (i5 > 0) {
            int iM8217puWeUzyhK6 = parsableBitArray.m8217puWeUzyhK(i3);
            int iM8217puWeUzyhK7 = parsableBitArray.m8217puWeUzyhK(i3);
            if ((iM8217puWeUzyhK7 & 128) != 0) {
                iArr = iArrM12911oBRSAaY;
            } else {
                iArr = (iM8217puWeUzyhK7 & 64) != 0 ? iArrM12907jtfZsNJMlC : iArrM12908qkFVOXoBRSAaY;
            }
            if ((iM8217puWeUzyhK7 & 1) != 0) {
                iM8217puWeUzyhK3 = parsableBitArray.m8217puWeUzyhK(i3);
                iM8217puWeUzyhK4 = parsableBitArray.m8217puWeUzyhK(i3);
                iM8217puWeUzyhK = parsableBitArray.m8217puWeUzyhK(i3);
                iM8217puWeUzyhK2 = parsableBitArray.m8217puWeUzyhK(i3);
                i2 = i5 - 6;
            } else {
                int iM8217puWeUzyhK8 = parsableBitArray.m8217puWeUzyhK(6) << i4;
                int iM8217puWeUzyhK9 = parsableBitArray.m8217puWeUzyhK(4) << 4;
                iM8217puWeUzyhK = parsableBitArray.m8217puWeUzyhK(4) << 4;
                i2 = i5 - 4;
                iM8217puWeUzyhK2 = parsableBitArray.m8217puWeUzyhK(i4) << 6;
                iM8217puWeUzyhK3 = iM8217puWeUzyhK8;
                iM8217puWeUzyhK4 = iM8217puWeUzyhK9;
            }
            if (iM8217puWeUzyhK3 == 0) {
                iM8217puWeUzyhK2 = 255;
                iM8217puWeUzyhK4 = 0;
                iM8217puWeUzyhK = 0;
            }
            double d = iM8217puWeUzyhK3;
            double d2 = iM8217puWeUzyhK4 - 128;
            double d3 = iM8217puWeUzyhK - 128;
            iArr[iM8217puWeUzyhK6] = m12905puWeUzyhK((byte) (255 - (iM8217puWeUzyhK2 & 255)), Util.m8332EcrQTnpuWeU((int) (d + (1.402d * d2)), 0, 255), Util.m8332EcrQTnpuWeU((int) ((d - (0.34414d * d3)) - (d2 * 0.71414d)), 0, 255), Util.m8332EcrQTnpuWeU((int) (d + (d3 * 1.772d)), 0, 255));
            i5 = i2;
            iM8217puWeUzyhK5 = iM8217puWeUzyhK5;
            i3 = 8;
            i4 = 2;
        }
        return new ClutDefinition(iM8217puWeUzyhK5, iArrM12911oBRSAaY, iArrM12907jtfZsNJMlC, iArrM12908qkFVOXoBRSAaY);
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static void m12903qkFVOXoB(ObjectData objectData, ClutDefinition clutDefinition, int i, int i2, int i3, Paint paint, Canvas canvas) {
        int[] iArr;
        if (i == 3) {
            iArr = clutDefinition.f12794RSAaYb;
        } else {
            iArr = i == 2 ? clutDefinition.f12795ixm : clutDefinition.f12793EcrQTnpuWeUzy;
        }
        int[] iArr2 = iArr;
        m12896DjtfZs(objectData.f12805ixm, iArr2, i, i2, i3, paint, canvas);
        m12896DjtfZs(objectData.f12804RSAaYb, iArr2, i, i2, i3 + 1, paint, canvas);
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public static void m12904ixm(ParsableBitArray parsableBitArray, SubtitleService subtitleService) {
        RegionComposition regionComposition;
        int iM8217puWeUzyhK = parsableBitArray.m8217puWeUzyhK(8);
        int iM8217puWeUzyhK2 = parsableBitArray.m8217puWeUzyhK(16);
        int iM8217puWeUzyhK3 = parsableBitArray.m8217puWeUzyhK(16);
        int iM8209RSAaYb = parsableBitArray.m8209RSAaYb() + iM8217puWeUzyhK3;
        if (iM8217puWeUzyhK3 * 8 > parsableBitArray.m8207EcrQTnpuWeUzy()) {
            Log.m8166puWeUzyhK("DvbParser", "Data field length exceeds limit");
            parsableBitArray.m8223OXoBRSAaYbL(parsableBitArray.m8207EcrQTnpuWeUzy());
            return;
        }
        switch (iM8217puWeUzyhK) {
            case 16:
                if (iM8217puWeUzyhK2 == subtitleService.f12835zyhKqkFVOX) {
                    PageComposition pageComposition = subtitleService.f12832lCixm;
                    PageComposition pageCompositionM12909OXoBRSAaYbL = m12909OXoBRSAaYbL(parsableBitArray, iM8217puWeUzyhK3);
                    if (pageCompositionM12909OXoBRSAaYbL.f12809ixm != 0) {
                        subtitleService.f12832lCixm = pageCompositionM12909OXoBRSAaYbL;
                        subtitleService.f12833ixm.clear();
                        subtitleService.f12831RSAaYb.clear();
                        subtitleService.f12838oBRSAaY.clear();
                    } else if (pageComposition != null && pageComposition.f12807EcrQTnpuWeUzy != pageCompositionM12909OXoBRSAaYbL.f12807EcrQTnpuWeUzy) {
                        subtitleService.f12832lCixm = pageCompositionM12909OXoBRSAaYbL;
                    }
                }
                break;
            case 17:
                PageComposition pageComposition2 = subtitleService.f12832lCixm;
                if (iM8217puWeUzyhK2 == subtitleService.f12835zyhKqkFVOX && pageComposition2 != null) {
                    RegionComposition regionCompositionM12901DjtfZsNJMl = m12901DjtfZsNJMl(parsableBitArray, iM8217puWeUzyhK3);
                    if (pageComposition2.f12809ixm == 0 && (regionComposition = (RegionComposition) subtitleService.f12833ixm.get(regionCompositionM12901DjtfZsNJMl.f12819zyhKqkFVOX)) != null) {
                        regionCompositionM12901DjtfZsNJMl.m12913zyhKqkFVOX(regionComposition);
                    }
                    subtitleService.f12833ixm.put(regionCompositionM12901DjtfZsNJMl.f12819zyhKqkFVOX, regionCompositionM12901DjtfZsNJMl);
                }
                break;
            case 18:
                if (iM8217puWeUzyhK2 == subtitleService.f12835zyhKqkFVOX) {
                    ClutDefinition clutDefinitionM12902RSAaYbLdHgwGP = m12902RSAaYbLdHgwGP(parsableBitArray, iM8217puWeUzyhK3);
                    subtitleService.f12831RSAaYb.put(clutDefinitionM12902RSAaYbLdHgwGP.f12796zyhKqkFVOX, clutDefinitionM12902RSAaYbLdHgwGP);
                } else if (iM8217puWeUzyhK2 == subtitleService.f12830EcrQTnpuWeUzy) {
                    ClutDefinition clutDefinitionM12902RSAaYbLdHgwGP2 = m12902RSAaYbLdHgwGP(parsableBitArray, iM8217puWeUzyhK3);
                    subtitleService.f12836jtfZsNJMlC.put(clutDefinitionM12902RSAaYbLdHgwGP2.f12796zyhKqkFVOX, clutDefinitionM12902RSAaYbLdHgwGP2);
                }
                break;
            case 19:
                if (iM8217puWeUzyhK2 == subtitleService.f12835zyhKqkFVOX) {
                    ObjectData objectDataM12910zyhKqkFVOX = m12910zyhKqkFVOX(parsableBitArray);
                    subtitleService.f12838oBRSAaY.put(objectDataM12910zyhKqkFVOX.f12806zyhKqkFVOX, objectDataM12910zyhKqkFVOX);
                } else if (iM8217puWeUzyhK2 == subtitleService.f12830EcrQTnpuWeUzy) {
                    ObjectData objectDataM12910zyhKqkFVOX2 = m12910zyhKqkFVOX(parsableBitArray);
                    subtitleService.f12837qkFVOXoBRSAaY.put(objectDataM12910zyhKqkFVOX2.f12806zyhKqkFVOX, objectDataM12910zyhKqkFVOX2);
                }
                break;
            case 20:
                if (iM8217puWeUzyhK2 == subtitleService.f12835zyhKqkFVOX) {
                    subtitleService.f12834puWeUzyhK = m12899EcrQTnpuWeU(parsableBitArray);
                }
                break;
        }
        parsableBitArray.m8213DjtfZsNJMl(iM8209RSAaYb - parsableBitArray.m8209RSAaYb());
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static int m12905puWeUzyhK(int i, int i2, int i3, int i4) {
        return (i << 24) | (i2 << 16) | (i3 << 8) | i4;
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static int m12906YbLdHgwGPDjtfZsN(ParsableBitArray parsableBitArray, int[] iArr, byte[] bArr, int i, int i2, Paint paint, Canvas canvas) {
        boolean z;
        int iM8217puWeUzyhK;
        boolean z2 = false;
        while (true) {
            int iM8217puWeUzyhK2 = parsableBitArray.m8217puWeUzyhK(8);
            if (iM8217puWeUzyhK2 != 0) {
                z = z2;
                iM8217puWeUzyhK = 1;
            } else if (parsableBitArray.m8222qkFVOXoBRSAaY()) {
                z = z2;
                iM8217puWeUzyhK = parsableBitArray.m8217puWeUzyhK(7);
                iM8217puWeUzyhK2 = parsableBitArray.m8217puWeUzyhK(8);
            } else {
                int iM8217puWeUzyhK3 = parsableBitArray.m8217puWeUzyhK(7);
                if (iM8217puWeUzyhK3 != 0) {
                    z = z2;
                    iM8217puWeUzyhK = iM8217puWeUzyhK3;
                    iM8217puWeUzyhK2 = 0;
                } else {
                    z = true;
                    iM8217puWeUzyhK2 = 0;
                    iM8217puWeUzyhK = 0;
                }
            }
            if (iM8217puWeUzyhK != 0 && paint != null) {
                if (bArr != null) {
                    iM8217puWeUzyhK2 = bArr[iM8217puWeUzyhK2];
                }
                paint.setColor(iArr[iM8217puWeUzyhK2]);
                canvas.drawRect(i, i2, i + iM8217puWeUzyhK, 1 + i2, paint);
            }
            i += iM8217puWeUzyhK;
            if (z) {
                return i;
            }
            z2 = z;
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static int[] m12907jtfZsNJMlC() {
        int[] iArr = new int[16];
        iArr[0] = 0;
        for (int i = 1; i < 16; i++) {
            if (i < 8) {
                iArr[i] = m12905puWeUzyhK(255, (i & 1) != 0 ? 255 : 0, (i & 2) != 0 ? 255 : 0, (i & 4) != 0 ? 255 : 0);
            } else {
                iArr[i] = m12905puWeUzyhK(255, (i & 1) != 0 ? 127 : 0, (i & 2) != 0 ? 127 : 0, (i & 4) == 0 ? 0 : 127);
            }
        }
        return iArr;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static int[] m12908qkFVOXoBRSAaY() {
        int[] iArr = new int[256];
        iArr[0] = 0;
        for (int i = 0; i < 256; i++) {
            if (i < 8) {
                iArr[i] = m12905puWeUzyhK(63, (i & 1) != 0 ? 255 : 0, (i & 2) != 0 ? 255 : 0, (i & 4) == 0 ? 0 : 255);
            } else {
                int i2 = i & Sdk.SDKError.Reason.PRIVACY_URL_ERROR_VALUE;
                if (i2 == 0) {
                    iArr[i] = m12905puWeUzyhK(255, ((i & 1) != 0 ? 85 : 0) + ((i & 16) != 0 ? 170 : 0), ((i & 2) != 0 ? 85 : 0) + ((i & 32) != 0 ? 170 : 0), ((i & 4) == 0 ? 0 : 85) + ((i & 64) == 0 ? 0 : 170));
                } else if (i2 == 8) {
                    iArr[i] = m12905puWeUzyhK(127, ((i & 1) != 0 ? 85 : 0) + ((i & 16) != 0 ? 170 : 0), ((i & 2) != 0 ? 85 : 0) + ((i & 32) != 0 ? 170 : 0), ((i & 4) == 0 ? 0 : 85) + ((i & 64) == 0 ? 0 : 170));
                } else if (i2 == 128) {
                    iArr[i] = m12905puWeUzyhK(255, ((i & 1) != 0 ? 43 : 0) + 127 + ((i & 16) != 0 ? 85 : 0), ((i & 2) != 0 ? 43 : 0) + 127 + ((i & 32) != 0 ? 85 : 0), ((i & 4) == 0 ? 0 : 43) + 127 + ((i & 64) == 0 ? 0 : 85));
                } else if (i2 == 136) {
                    iArr[i] = m12905puWeUzyhK(255, ((i & 1) != 0 ? 43 : 0) + ((i & 16) != 0 ? 85 : 0), ((i & 2) != 0 ? 43 : 0) + ((i & 32) != 0 ? 85 : 0), ((i & 4) == 0 ? 0 : 43) + ((i & 64) == 0 ? 0 : 85));
                }
            }
        }
        return iArr;
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public static PageComposition m12909OXoBRSAaYbL(ParsableBitArray parsableBitArray, int i) {
        int iM8217puWeUzyhK = parsableBitArray.m8217puWeUzyhK(8);
        int iM8217puWeUzyhK2 = parsableBitArray.m8217puWeUzyhK(4);
        int iM8217puWeUzyhK3 = parsableBitArray.m8217puWeUzyhK(2);
        parsableBitArray.m8223OXoBRSAaYbL(2);
        int i2 = i - 2;
        SparseArray sparseArray = new SparseArray();
        while (i2 > 0) {
            int iM8217puWeUzyhK4 = parsableBitArray.m8217puWeUzyhK(8);
            parsableBitArray.m8223OXoBRSAaYbL(8);
            i2 -= 6;
            sparseArray.put(iM8217puWeUzyhK4, new PageRegion(parsableBitArray.m8217puWeUzyhK(16), parsableBitArray.m8217puWeUzyhK(16)));
        }
        return new PageComposition(iM8217puWeUzyhK, iM8217puWeUzyhK2, iM8217puWeUzyhK3, sparseArray);
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public static ObjectData m12910zyhKqkFVOX(ParsableBitArray parsableBitArray) {
        byte[] bArr;
        int iM8217puWeUzyhK = parsableBitArray.m8217puWeUzyhK(16);
        parsableBitArray.m8223OXoBRSAaYbL(4);
        int iM8217puWeUzyhK2 = parsableBitArray.m8217puWeUzyhK(2);
        boolean zM8222qkFVOXoBRSAaY = parsableBitArray.m8222qkFVOXoBRSAaY();
        parsableBitArray.m8223OXoBRSAaYbL(1);
        byte[] bArr2 = Util.f8242jtfZsNJMlC;
        if (iM8217puWeUzyhK2 != 1) {
            if (iM8217puWeUzyhK2 == 0) {
                int iM8217puWeUzyhK3 = parsableBitArray.m8217puWeUzyhK(16);
                int iM8217puWeUzyhK4 = parsableBitArray.m8217puWeUzyhK(16);
                if (iM8217puWeUzyhK3 > 0) {
                    bArr2 = new byte[iM8217puWeUzyhK3];
                    parsableBitArray.m8219YbLdHgwGPDjtfZsN(bArr2, 0, iM8217puWeUzyhK3);
                }
                if (iM8217puWeUzyhK4 > 0) {
                    bArr = new byte[iM8217puWeUzyhK4];
                    parsableBitArray.m8219YbLdHgwGPDjtfZsN(bArr, 0, iM8217puWeUzyhK4);
                }
            }
            return new ObjectData(iM8217puWeUzyhK, zM8222qkFVOXoBRSAaY, bArr2, bArr);
        }
        parsableBitArray.m8223OXoBRSAaYbL(parsableBitArray.m8217puWeUzyhK(8) * 16);
        bArr = bArr2;
        return new ObjectData(iM8217puWeUzyhK, zM8222qkFVOXoBRSAaY, bArr2, bArr);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static int[] m12911oBRSAaY() {
        return new int[]{0, -1, -16777216, -8421505};
    }

    @Override // androidx.media3.extractor.text.SubtitleParser
    public void reset() {
        this.f12790jtfZsNJMlC.m12914zyhKqkFVOX();
    }

    @Override // androidx.media3.extractor.text.SubtitleParser
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public /* synthetic */ Subtitle mo12792EcrQTnpuWeUzy(byte[] bArr, int i, int i2) {
        return Yk.m19417zyhKqkFVOX(this, bArr, i, i2);
    }

    @Override // androidx.media3.extractor.text.SubtitleParser
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public int mo12793ixm() {
        return 2;
    }

    @Override // androidx.media3.extractor.text.SubtitleParser
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public void mo12794zyhKqkFVOX(byte[] bArr, int i, int i2, SubtitleParser.OutputOptions outputOptions, Consumer consumer) {
        ParsableBitArray parsableBitArray = new ParsableBitArray(bArr, i2 + i);
        parsableBitArray.m8211EcrQTnpuWeU(i);
        consumer.accept(m12912zyhKq(parsableBitArray));
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final CuesWithTiming m12912zyhKq(ParsableBitArray parsableBitArray) {
        int i;
        while (parsableBitArray.m8207EcrQTnpuWeUzy() >= 48 && parsableBitArray.m8217puWeUzyhK(8) == 15) {
            m12904ixm(parsableBitArray, this.f12790jtfZsNJMlC);
        }
        SubtitleService subtitleService = this.f12790jtfZsNJMlC;
        PageComposition pageComposition = subtitleService.f12832lCixm;
        if (pageComposition == null) {
            return new CuesWithTiming(TnpuWeUzyhK.m22168AaYbLdHgwGPDjtfZ(), -9223372036854775807L, -9223372036854775807L);
        }
        DisplayDefinition displayDefinition = subtitleService.f12834puWeUzyhK;
        if (displayDefinition == null) {
            displayDefinition = this.f12787RSAaYb;
        }
        Bitmap bitmap = this.f12791qkFVOXoBRSAaY;
        if (bitmap == null || displayDefinition.f12800zyhKqkFVOX + 1 != bitmap.getWidth() || displayDefinition.f12797EcrQTnpuWeUzy + 1 != this.f12791qkFVOXoBRSAaY.getHeight()) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(displayDefinition.f12800zyhKqkFVOX + 1, displayDefinition.f12797EcrQTnpuWeUzy + 1, Bitmap.Config.ARGB_8888);
            this.f12791qkFVOXoBRSAaY = bitmapCreateBitmap;
            this.f12788ixm.setBitmap(bitmapCreateBitmap);
        }
        ArrayList arrayList = new ArrayList();
        SparseArray sparseArray = pageComposition.f12808RSAaYb;
        int i2 = 0;
        while (i2 < sparseArray.size()) {
            this.f12788ixm.save();
            PageRegion pageRegion = (PageRegion) sparseArray.valueAt(i2);
            RegionComposition regionComposition = (RegionComposition) this.f12790jtfZsNJMlC.f12833ixm.get(sparseArray.keyAt(i2));
            int i3 = pageRegion.f12812zyhKqkFVOX + displayDefinition.f12799ixm;
            int i4 = pageRegion.f12811EcrQTnpuWeUzy + displayDefinition.f12802oBRSAaY;
            this.f12788ixm.clipRect(i3, i4, Math.min(regionComposition.f12817ixm + i3, displayDefinition.f12798RSAaYb), Math.min(regionComposition.f12814RSAaYb + i4, displayDefinition.f12801jtfZsNJMlC));
            ClutDefinition clutDefinition = (ClutDefinition) this.f12790jtfZsNJMlC.f12831RSAaYb.get(regionComposition.f12822qkFVOXoBRSAaY);
            if (clutDefinition == null && (clutDefinition = (ClutDefinition) this.f12790jtfZsNJMlC.f12836jtfZsNJMlC.get(regionComposition.f12822qkFVOXoBRSAaY)) == null) {
                clutDefinition = this.f12792oBRSAaY;
            }
            ClutDefinition clutDefinition2 = clutDefinition;
            SparseArray sparseArray2 = regionComposition.f12820YbLdHgwGPDjtfZsN;
            int i5 = 0;
            while (i5 < sparseArray2.size()) {
                int iKeyAt = sparseArray2.keyAt(i5);
                RegionObject regionObject = (RegionObject) sparseArray2.valueAt(i5);
                ObjectData objectData = (ObjectData) this.f12790jtfZsNJMlC.f12838oBRSAaY.get(iKeyAt);
                if (objectData == null) {
                    objectData = (ObjectData) this.f12790jtfZsNJMlC.f12837qkFVOXoBRSAaY.get(iKeyAt);
                }
                if (objectData != null) {
                    m12903qkFVOXoB(objectData, clutDefinition2, regionComposition.f12821jtfZsNJMlC, regionObject.f12826ixm + i3, regionObject.f12825RSAaYb + i4, objectData.f12803EcrQTnpuWeUzy ? null : this.f12789zyhKqkFVOX, this.f12788ixm);
                }
                i5++;
                sparseArray = sparseArray;
            }
            SparseArray sparseArray3 = sparseArray;
            if (regionComposition.f12813EcrQTnpuWeUzy) {
                int i6 = regionComposition.f12821jtfZsNJMlC;
                if (i6 == 3) {
                    i = clutDefinition2.f12794RSAaYb[regionComposition.f12818puWeUzyhK];
                } else {
                    i = i6 == 2 ? clutDefinition2.f12795ixm[regionComposition.f12816lCixm] : clutDefinition2.f12793EcrQTnpuWeUzy[regionComposition.f12815fZsNJMl];
                }
                this.f12786EcrQTnpuWeUzy.setColor(i);
                this.f12788ixm.drawRect(i3, i4, regionComposition.f12817ixm + i3, regionComposition.f12814RSAaYb + i4, this.f12786EcrQTnpuWeUzy);
            }
            arrayList.add(new Cue.Builder().m8042jtfZsNJMlC(Bitmap.createBitmap(this.f12791qkFVOXoBRSAaY, i3, i4, regionComposition.f12817ixm, regionComposition.f12814RSAaYb)).m8040YbLdHgwGPDjtfZsN(i3 / displayDefinition.f12800zyhKqkFVOX).m8029DjtfZs(0).m8038puWeUzyhK(i4 / displayDefinition.f12797EcrQTnpuWeUzy, 0).m8033lCixm(0).m8041zyhKq(regionComposition.f12817ixm / displayDefinition.f12800zyhKqkFVOX).m8043qkFVOXoBRSAaY(regionComposition.f12814RSAaYb / displayDefinition.f12797EcrQTnpuWeUzy).m8039zyhKqkFVOX());
            this.f12788ixm.drawColor(0, PorterDuff.Mode.CLEAR);
            this.f12788ixm.restore();
            i2++;
            sparseArray = sparseArray3;
        }
        return new CuesWithTiming(arrayList, -9223372036854775807L, -9223372036854775807L);
    }
}
