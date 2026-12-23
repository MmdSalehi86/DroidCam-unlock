package androidx.media3.exoplayer.image;

import android.graphics.Bitmap;
import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.BitmapUtil;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.decoder.SimpleDecoder;
import androidx.media3.exoplayer.image.BitmapFactoryImageDecoder;
import com.dev47apps.obsdroidcam.AbstractC0845kf;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class BitmapFactoryImageDecoder extends SimpleDecoder<DecoderInputBuffer, ImageOutputBuffer, ImageDecoderException> implements ImageDecoder {

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final BitmapDecoder f9834RSAaYbLdHgwGP;

    public interface BitmapDecoder {
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        Bitmap mo10274zyhKqkFVOX(byte[] bArr, int i);
    }

    public static final class Factory implements ImageDecoder.Factory {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final BitmapDecoder f9836EcrQTnpuWeUzy = new BitmapDecoder() { // from class: com.dev47apps.obsdroidcam.べÉᎪÚⲬz㖤ûὝyᾍÅⴣÃ㶑Ä㺐ïᾠÝᆩh㤰ôᚌKᇣÏᗒÂᬞq
            @Override // androidx.media3.exoplayer.image.BitmapFactoryImageDecoder.BitmapDecoder
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
            public final Bitmap mo10274zyhKqkFVOX(byte[] bArr, int i) {
                return BitmapFactoryImageDecoder.m10269LdHgwGPDjtfZsNJM(bArr, i);
            }
        };

        @Override // androidx.media3.exoplayer.image.ImageDecoder.Factory
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public BitmapFactoryImageDecoder mo10276EcrQTnpuWeUzy() {
            return new BitmapFactoryImageDecoder(this.f9836EcrQTnpuWeUzy);
        }

        @Override // androidx.media3.exoplayer.image.ImageDecoder.Factory
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public int mo10278zyhKqkFVOX(Format format) {
            String str = format.f7273zyhKq;
            if (str == null || !MimeTypes.m7645DjtfZs(str)) {
                return AbstractC0845kf.m20635ixm(0);
            }
            return Util.m8411Cixm(format.f7273zyhKq) ? AbstractC0845kf.m20635ixm(4) : AbstractC0845kf.m20635ixm(1);
        }
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public static Bitmap m10269LdHgwGPDjtfZsNJM(byte[] bArr, int i) throws ImageDecoderException {
        try {
            return BitmapUtil.m8495zyhKqkFVOX(bArr, i, null);
        } catch (ParserException e) {
            throw new ImageDecoderException("Could not decode image data with BitmapFactory. (data.length = " + bArr.length + ", input length = " + i + ")", e);
        } catch (IOException e2) {
            throw new ImageDecoderException(e2);
        }
    }

    @Override // androidx.media3.decoder.Decoder
    public String getName() {
        return "BitmapFactoryImageDecoder";
    }

    @Override // androidx.media3.decoder.SimpleDecoder
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
    public DecoderInputBuffer mo8803fZsNJMl() {
        return new DecoderInputBuffer(1);
    }

    @Override // androidx.media3.decoder.SimpleDecoder
    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public ImageOutputBuffer mo8812YbLdHgwGPDjtfZsN() {
        return new ImageOutputBuffer() { // from class: androidx.media3.exoplayer.image.BitmapFactoryImageDecoder.1
            @Override // androidx.media3.decoder.DecoderOutputBuffer
            /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿 */
            public void mo8799lCixm() {
                BitmapFactoryImageDecoder.this.m8806lCixm(this);
            }
        };
    }

    @Override // androidx.media3.decoder.SimpleDecoder
    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public ImageDecoderException mo8802DjtfZs(Throwable th) {
        return new ImageDecoderException("Unexpected decode error", th);
    }

    @Override // androidx.media3.decoder.SimpleDecoder, androidx.media3.decoder.Decoder
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public /* bridge */ /* synthetic */ ImageOutputBuffer mo8790zyhKqkFVOX() {
        return (ImageOutputBuffer) super.mo8790zyhKqkFVOX();
    }

    @Override // androidx.media3.decoder.SimpleDecoder
    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public ImageDecoderException mo8810qkFVOXoB(DecoderInputBuffer decoderInputBuffer, ImageOutputBuffer imageOutputBuffer, boolean z) {
        try {
            ByteBuffer byteBuffer = (ByteBuffer) Assertions.m8066oBRSAaY(decoderInputBuffer.f8649RSAaY);
            Assertions.m8065qkFVOXoBRSAaY(byteBuffer.hasArray());
            Assertions.m8063zyhKqkFVOX(byteBuffer.arrayOffset() == 0);
            imageOutputBuffer.f9839LdHgwGPDjtfZsNJM = this.f9834RSAaYbLdHgwGP.mo10274zyhKqkFVOX(byteBuffer.array(), byteBuffer.remaining());
            imageOutputBuffer.f8659EcrQTnpuWeUz = decoderInputBuffer.f8654jtfZsNJMlC;
            return null;
        } catch (ImageDecoderException e) {
            return e;
        }
    }

    public BitmapFactoryImageDecoder(BitmapDecoder bitmapDecoder) {
        super(new DecoderInputBuffer[1], new ImageOutputBuffer[1]);
        this.f9834RSAaYbLdHgwGP = bitmapDecoder;
    }
}
