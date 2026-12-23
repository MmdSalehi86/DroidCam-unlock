package androidx.media3.extractor;

import android.net.Uri;
import androidx.media3.common.FileTypes;
import androidx.media3.common.util.TimestampAdjuster;
import androidx.media3.extractor.DefaultExtractorsFactory;
import androidx.media3.extractor.amr.AmrExtractor;
import androidx.media3.extractor.avi.AviExtractor;
import androidx.media3.extractor.avif.AvifExtractor;
import androidx.media3.extractor.bmp.BmpExtractor;
import androidx.media3.extractor.flac.FlacExtractor;
import androidx.media3.extractor.flv.FlvExtractor;
import androidx.media3.extractor.heif.HeifExtractor;
import androidx.media3.extractor.jpeg.JpegExtractor;
import androidx.media3.extractor.mkv.MatroskaExtractor;
import androidx.media3.extractor.mp3.Mp3Extractor;
import androidx.media3.extractor.mp4.FragmentedMp4Extractor;
import androidx.media3.extractor.mp4.Mp4Extractor;
import androidx.media3.extractor.ogg.OggExtractor;
import androidx.media3.extractor.png.PngExtractor;
import androidx.media3.extractor.text.DefaultSubtitleParserFactory;
import androidx.media3.extractor.text.SubtitleParser;
import androidx.media3.extractor.text.SubtitleTranscodingExtractor;
import androidx.media3.extractor.ts.Ac3Extractor;
import androidx.media3.extractor.ts.Ac4Extractor;
import androidx.media3.extractor.ts.AdtsExtractor;
import androidx.media3.extractor.ts.DefaultTsPayloadReaderFactory;
import androidx.media3.extractor.ts.PsExtractor;
import androidx.media3.extractor.ts.TsExtractor;
import androidx.media3.extractor.wav.WavExtractor;
import androidx.media3.extractor.webp.WebpExtractor;
import com.dev47apps.obsdroidcam.TnpuWeUzyhK;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class DefaultExtractorsFactory implements ExtractorsFactory {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public boolean f11776EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public int f11777DjtfZs;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public int f11778RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public int f11779fZsNJMl;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public int f11781lCixm;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public TnpuWeUzyhK f11783qkFVOXoB;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public boolean f11784ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public int f11785puWeUzyhK;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public int f11788jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public int f11789qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public int f11790zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public int f11791oBRSAaY;

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public static final int[] f11775OXoBRSAaYbL = {5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 16, 15, 14, 17, 18, 19, 20, 21};

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public static final ExtensionLoader f11773DjtfZsNJMl = new ExtensionLoader(new ExtensionLoader.ConstructorSupplier() { // from class: com.dev47apps.obsdroidcam.㹕Ëᾮëḷℍ㭰㨔㝅ℹ㰬㰕㰿ᱭ㐌㝚ᵤቯᛡₕ㹖
        @Override // androidx.media3.extractor.DefaultExtractorsFactory.ExtensionLoader.ConstructorSupplier
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public final Constructor mo12112zyhKqkFVOX() {
            return DefaultExtractorsFactory.m12099lCixm();
        }
    });

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public static final ExtensionLoader f11774ixm = new ExtensionLoader(new ExtensionLoader.ConstructorSupplier() { // from class: com.dev47apps.obsdroidcam.㳵Ûヂf㒶ÁᥦàᦂZᱼèㆾÙ〢sፔNᖊJ㝰À㓻ð㥻MᱞéᵢúᥥlᎽþᢵùⴹò
        @Override // androidx.media3.extractor.DefaultExtractorsFactory.ExtensionLoader.ConstructorSupplier
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public final Constructor mo12112zyhKqkFVOX() {
            return DefaultExtractorsFactory.m12098fZsNJMl();
        }
    });

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public int f11786YbLdHgwGPDjtfZsN = 1;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public int f11787zyhKq = 112800;

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public SubtitleParser.Factory f11780EcrQTnpuWeU = new DefaultSubtitleParserFactory();

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public boolean f11782RSAaYbLdHgwGP = true;

    public static final class ExtensionLoader {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final AtomicBoolean f11792EcrQTnpuWeUzy = new AtomicBoolean(false);

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public Constructor f11793ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final ConstructorSupplier f11794zyhKqkFVOX;

        public interface ConstructorSupplier {
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
            Constructor mo12112zyhKqkFVOX();
        }

        public ExtensionLoader(ConstructorSupplier constructorSupplier) {
            this.f11794zyhKqkFVOX = constructorSupplier;
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final Constructor m12110EcrQTnpuWeUzy() {
            synchronized (this.f11792EcrQTnpuWeUzy) {
                if (this.f11792EcrQTnpuWeUzy.get()) {
                    return this.f11793ixm;
                }
                try {
                    return this.f11794zyhKqkFVOX.mo12112zyhKqkFVOX();
                } catch (ClassNotFoundException unused) {
                    this.f11792EcrQTnpuWeUzy.set(true);
                    return this.f11793ixm;
                } catch (Exception e) {
                    throw new RuntimeException("Error instantiating extension", e);
                }
            }
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public Extractor m12111zyhKqkFVOX(Object... objArr) {
            Constructor constructorM12110EcrQTnpuWeUzy = m12110EcrQTnpuWeUzy();
            if (constructorM12110EcrQTnpuWeUzy == null) {
                return null;
            }
            try {
                return (Extractor) constructorM12110EcrQTnpuWeUzy.newInstance(objArr);
            } catch (Exception e) {
                throw new IllegalStateException("Unexpected error creating extractor", e);
            }
        }
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static Constructor m12098fZsNJMl() {
        return Class.forName("androidx.media3.decoder.midi.MidiExtractor").asSubclass(Extractor.class).getConstructor(null);
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static Constructor m12099lCixm() {
        if (Boolean.TRUE.equals(Class.forName("androidx.media3.decoder.flac.FlacLibrary").getMethod("isAvailable", null).invoke(null, null))) {
            return Class.forName("androidx.media3.decoder.flac.FlacExtractor").asSubclass(Extractor.class).getConstructor(Integer.TYPE);
        }
        return null;
    }

    @Override // androidx.media3.extractor.ExtractorsFactory
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public synchronized Extractor[] mo12102EcrQTnpuWeUzy() {
        return mo12104RSAaYb(Uri.EMPTY, new HashMap());
    }

    @Override // androidx.media3.extractor.ExtractorsFactory
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public synchronized DefaultExtractorsFactory mo12107zyhKqkFVOX(SubtitleParser.Factory factory) {
        this.f11780EcrQTnpuWeU = factory;
        return this;
    }

    @Override // androidx.media3.extractor.ExtractorsFactory
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public synchronized Extractor[] mo12104RSAaYb(Uri uri, Map map) {
        Extractor[] extractorArr;
        try {
            int[] iArr = f11775OXoBRSAaYbL;
            ArrayList arrayList = new ArrayList(iArr.length);
            int iM7385EcrQTnpuWeUzy = FileTypes.m7385EcrQTnpuWeUzy(map);
            if (iM7385EcrQTnpuWeUzy != -1) {
                m12109qkFVOXoBRSAaY(iM7385EcrQTnpuWeUzy, arrayList);
            }
            int iM7386ixm = FileTypes.m7386ixm(uri);
            if (iM7386ixm != -1 && iM7386ixm != iM7385EcrQTnpuWeUzy) {
                m12109qkFVOXoBRSAaY(iM7386ixm, arrayList);
            }
            for (int i : iArr) {
                if (i != iM7385EcrQTnpuWeUzy && i != iM7386ixm) {
                    m12109qkFVOXoBRSAaY(i, arrayList);
                }
            }
            extractorArr = new Extractor[arrayList.size()];
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                Extractor subtitleTranscodingExtractor = (Extractor) arrayList.get(i2);
                if (this.f11782RSAaYbLdHgwGP && !(subtitleTranscodingExtractor.mo10891EcrQTnpuWeUzy() instanceof FragmentedMp4Extractor) && !(subtitleTranscodingExtractor.mo10891EcrQTnpuWeUzy() instanceof Mp4Extractor) && !(subtitleTranscodingExtractor.mo10891EcrQTnpuWeUzy() instanceof TsExtractor) && !(subtitleTranscodingExtractor.mo10891EcrQTnpuWeUzy() instanceof AviExtractor) && !(subtitleTranscodingExtractor.mo10891EcrQTnpuWeUzy() instanceof MatroskaExtractor)) {
                    subtitleTranscodingExtractor = new SubtitleTranscodingExtractor(subtitleTranscodingExtractor, this.f11780EcrQTnpuWeU);
                }
                extractorArr[i2] = subtitleTranscodingExtractor;
            }
        } catch (Throwable th) {
            throw th;
        }
        return extractorArr;
    }

    @Override // androidx.media3.extractor.ExtractorsFactory
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public synchronized DefaultExtractorsFactory mo12105ixm(boolean z) {
        this.f11782RSAaYbLdHgwGP = z;
        return this;
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public synchronized DefaultExtractorsFactory m12108YbLdHgwGPDjtfZsN(int i) {
        this.f11790zyhKqkFVOX = i;
        return this;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void m12109qkFVOXoBRSAaY(int i, List list) {
        switch (i) {
            case 0:
                list.add(new Ac3Extractor());
                break;
            case 1:
                list.add(new Ac4Extractor());
                break;
            case 2:
                list.add(new AdtsExtractor(((this.f11778RSAaYb | (this.f11776EcrQTnpuWeUzy ? 1 : 0)) == true ? 1 : 0) | (this.f11784ixm ? 2 : 0)));
                break;
            case 3:
                list.add(new AmrExtractor(this.f11791oBRSAaY | (this.f11776EcrQTnpuWeUzy ? 1 : 0) | (this.f11784ixm ? 2 : 0)));
                break;
            case 4:
                Extractor extractorM12111zyhKqkFVOX = f11773DjtfZsNJMl.m12111zyhKqkFVOX(Integer.valueOf(this.f11788jtfZsNJMlC));
                if (extractorM12111zyhKqkFVOX == null) {
                    list.add(new FlacExtractor(this.f11788jtfZsNJMlC));
                } else {
                    list.add(extractorM12111zyhKqkFVOX);
                }
                break;
            case 5:
                list.add(new FlvExtractor());
                break;
            case 6:
                list.add(new MatroskaExtractor(this.f11780EcrQTnpuWeU, (this.f11782RSAaYbLdHgwGP ? 0 : 2) | this.f11789qkFVOXoBRSAaY));
                break;
            case 7:
                list.add(new Mp3Extractor(this.f11779fZsNJMl | (this.f11776EcrQTnpuWeUzy ? 1 : 0) | (this.f11784ixm ? 2 : 0)));
                break;
            case 8:
                list.add(new FragmentedMp4Extractor(this.f11780EcrQTnpuWeU, this.f11781lCixm | (this.f11782RSAaYbLdHgwGP ? 0 : 32)));
                list.add(new Mp4Extractor(this.f11780EcrQTnpuWeU, this.f11785puWeUzyhK | (this.f11782RSAaYbLdHgwGP ? 0 : 16)));
                break;
            case 9:
                list.add(new OggExtractor());
                break;
            case 10:
                list.add(new PsExtractor());
                break;
            case 11:
                if (this.f11783qkFVOXoB == null) {
                    this.f11783qkFVOXoB = TnpuWeUzyhK.m22168AaYbLdHgwGPDjtfZ();
                }
                list.add(new TsExtractor(this.f11786YbLdHgwGPDjtfZsN, !this.f11782RSAaYbLdHgwGP ? 1 : 0, this.f11780EcrQTnpuWeU, new TimestampAdjuster(0L), new DefaultTsPayloadReaderFactory(this.f11777DjtfZs, this.f11783qkFVOXoB), this.f11787zyhKq));
                break;
            case 12:
                list.add(new WavExtractor());
                break;
            case 14:
                list.add(new JpegExtractor(this.f11790zyhKqkFVOX));
                break;
            case 15:
                Extractor extractorM12111zyhKqkFVOX2 = f11774ixm.m12111zyhKqkFVOX(new Object[0]);
                if (extractorM12111zyhKqkFVOX2 != null) {
                    list.add(extractorM12111zyhKqkFVOX2);
                }
                break;
            case 16:
                list.add(new AviExtractor(1 ^ (this.f11782RSAaYbLdHgwGP ? 1 : 0), this.f11780EcrQTnpuWeU));
                break;
            case 17:
                list.add(new PngExtractor());
                break;
            case 18:
                list.add(new WebpExtractor());
                break;
            case 19:
                list.add(new BmpExtractor());
                break;
            case 20:
                int i2 = this.f11785puWeUzyhK;
                if ((i2 & 2) == 0 && (i2 & 4) == 0) {
                    list.add(new HeifExtractor());
                    break;
                }
                break;
            case 21:
                list.add(new AvifExtractor());
                break;
        }
    }
}
