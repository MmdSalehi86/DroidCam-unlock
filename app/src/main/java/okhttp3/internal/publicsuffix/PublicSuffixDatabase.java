package okhttp3.internal.publicsuffix;

import com.dev47apps.obsdroidcam.AaYbLdHgwGP;
import com.dev47apps.obsdroidcam.AbstractC0205Dh;
import com.dev47apps.obsdroidcam.AbstractC0340Va;
import com.dev47apps.obsdroidcam.AbstractC1959MlCi;
import com.dev47apps.obsdroidcam.AbstractC2104HgwGPDjtfZsNJMl;
import com.dev47apps.obsdroidcam.AbstractC2183aYbLdHgw;
import com.dev47apps.obsdroidcam.AbstractC2384x95afd76d;
import com.dev47apps.obsdroidcam.C0932mc;
import com.dev47apps.obsdroidcam.C2552wGPDjtfZsNJ;
import com.dev47apps.obsdroidcam.HgwGPDjtfZsNJM;
import com.dev47apps.obsdroidcam.Ho;
import com.dev47apps.obsdroidcam.Jp;
import com.dev47apps.obsdroidcam.N;
import com.dev47apps.obsdroidcam.Pk;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.lang.reflect.InvocationTargetException;
import java.net.IDN;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0004\u0018\u0000 \u000f2\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\nJ#\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0003J\u000f\u0010\u0010\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0003R\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0016R\u0016\u0010\u001a\u001a\u00020\u00188\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0006\u0010\u0019R\u0016\u0010\u001b\u001a\u00020\u00188\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0010\u0010\u0019¨\u0006\u001c"}, d2 = {"Lokhttp3/internal/publicsuffix/PublicSuffixDatabase;", "", "<init>", "()V", "", "domain", "Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛", "(Ljava/lang/String;)Ljava/lang/String;", "", "㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ", "(Ljava/lang/String;)Ljava/util/List;", "domainLabels", "ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý", "(Ljava/util/List;)Ljava/util/List;", "Lcom/dev47apps/obsdroidcam/Ho;", "㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY", "Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó", "Ljava/util/concurrent/atomic/AtomicBoolean;", "㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò", "Ljava/util/concurrent/atomic/AtomicBoolean;", "listRead", "Ljava/util/concurrent/CountDownLatch;", "Ljava/util/concurrent/CountDownLatch;", "readCompleteLatch", "", "[B", "publicSuffixListBytes", "publicSuffixExceptionListBytes", "okhttp"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class PublicSuffixDatabase {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters and from kotlin metadata */
    public byte[] publicSuffixExceptionListBytes;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters and from kotlin metadata */
    public byte[] publicSuffixListBytes;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static final byte[] f49781jtfZsNJMlC = {42};

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static final List f49782qkFVOXoBRSAaY = AbstractC1959MlCi.m24248RSAaYb("*");

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static final PublicSuffixDatabase f49780puWeUzyhK = new PublicSuffixDatabase();

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and from kotlin metadata */
    public final AtomicBoolean listRead = new AtomicBoolean(false);

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters and from kotlin metadata */
    public final CountDownLatch readCompleteLatch = new CountDownLatch(1);

    /* JADX INFO: renamed from: okhttp3.internal.publicsuffix.PublicSuffixDatabase$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name and from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(AbstractC2384x95afd76d abstractC2384x95afd76d) {
            this();
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final String m46674EcrQTnpuWeUzy(byte[] bArr, byte[][] bArr2, int i) {
            int i2;
            int iM17802RSAaYb;
            boolean z;
            int iM17802RSAaYb2;
            int length = bArr.length;
            int i3 = 0;
            while (i3 < length) {
                int i4 = (i3 + length) / 2;
                while (i4 > -1 && bArr[i4] != 10) {
                    i4--;
                }
                int i5 = i4 + 1;
                int i6 = 1;
                while (true) {
                    i2 = i5 + i6;
                    if (bArr[i2] == 10) {
                        break;
                    }
                    i6++;
                }
                int i7 = i2 - i5;
                int i8 = i;
                boolean z2 = false;
                int i9 = 0;
                int i10 = 0;
                while (true) {
                    if (z2) {
                        iM17802RSAaYb = 46;
                        z = false;
                    } else {
                        boolean z3 = z2;
                        iM17802RSAaYb = Jp.m17802RSAaYb(bArr2[i8][i9], 255);
                        z = z3;
                    }
                    iM17802RSAaYb2 = iM17802RSAaYb - Jp.m17802RSAaYb(bArr[i5 + i10], 255);
                    if (iM17802RSAaYb2 != 0) {
                        break;
                    }
                    i10++;
                    i9++;
                    if (i10 == i7) {
                        break;
                    }
                    if (bArr2[i8].length != i9) {
                        z2 = z;
                    } else {
                        if (i8 == bArr2.length - 1) {
                            break;
                        }
                        i8++;
                        z2 = true;
                        i9 = -1;
                    }
                }
                if (iM17802RSAaYb2 >= 0) {
                    if (iM17802RSAaYb2 <= 0) {
                        int i11 = i7 - i10;
                        int length2 = bArr2[i8].length - i9;
                        int length3 = bArr2.length;
                        for (int i12 = i8 + 1; i12 < length3; i12++) {
                            length2 += bArr2[i12].length;
                        }
                        if (length2 >= i11) {
                            if (length2 <= i11) {
                                Charset charset = StandardCharsets.UTF_8;
                                N.m18281oBRSAaY(charset, "UTF_8");
                                return new String(bArr, i5, i7, charset);
                            }
                        }
                    }
                    i3 = i2 + 1;
                }
                length = i4;
            }
            return null;
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final PublicSuffixDatabase m46675ixm() {
            return PublicSuffixDatabase.f49780puWeUzyhK;
        }

        public Companion() {
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final List m46668EcrQTnpuWeUzy(List domainLabels) {
        String str;
        String str2;
        String strM46674EcrQTnpuWeUzy;
        if (this.listRead.get() || !this.listRead.compareAndSet(false, true)) {
            try {
                this.readCompleteLatch.await();
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        } else {
            m46672oBRSAaY();
        }
        if (this.publicSuffixListBytes == null) {
            throw new IllegalStateException("Unable to load publicsuffixes.gz resource from the classpath.");
        }
        int size = domainLabels.size();
        byte[][] bArr = new byte[size][];
        for (int i = 0; i < size; i++) {
            String str3 = (String) domainLabels.get(i);
            Charset charset = StandardCharsets.UTF_8;
            N.m18281oBRSAaY(charset, "UTF_8");
            byte[] bytes = str3.getBytes(charset);
            N.m18281oBRSAaY(bytes, "this as java.lang.String).getBytes(charset)");
            bArr[i] = bytes;
        }
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                str = null;
                break;
            }
            int i3 = i2 + 1;
            Companion companion = INSTANCE;
            byte[] bArr2 = this.publicSuffixListBytes;
            if (bArr2 == null) {
                N.m18280zyhKqkFVOX("publicSuffixListBytes");
                bArr2 = null;
            }
            String strM46674EcrQTnpuWeUzy2 = companion.m46674EcrQTnpuWeUzy(bArr2, bArr, i2);
            if (strM46674EcrQTnpuWeUzy2 != null) {
                str = strM46674EcrQTnpuWeUzy2;
                break;
            }
            i2 = i3;
        }
        if (size <= 1) {
            str2 = null;
            break;
        }
        byte[][] bArr3 = (byte[][]) bArr.clone();
        int length = bArr3.length - 1;
        int i4 = 0;
        while (true) {
            if (i4 >= length) {
                str2 = null;
                break;
            }
            int i5 = i4 + 1;
            bArr3[i4] = f49781jtfZsNJMlC;
            Companion companion2 = INSTANCE;
            byte[] bArr4 = this.publicSuffixListBytes;
            if (bArr4 == null) {
                N.m18280zyhKqkFVOX("publicSuffixListBytes");
                bArr4 = null;
            }
            String strM46674EcrQTnpuWeUzy3 = companion2.m46674EcrQTnpuWeUzy(bArr4, bArr3, i4);
            if (strM46674EcrQTnpuWeUzy3 != null) {
                str2 = strM46674EcrQTnpuWeUzy3;
                break;
            }
            i4 = i5;
        }
        if (str2 == null) {
            strM46674EcrQTnpuWeUzy = null;
            break;
        }
        int i6 = size - 1;
        int i7 = 0;
        while (true) {
            if (i7 >= i6) {
                strM46674EcrQTnpuWeUzy = null;
                break;
            }
            int i8 = i7 + 1;
            Companion companion3 = INSTANCE;
            byte[] bArr5 = this.publicSuffixExceptionListBytes;
            if (bArr5 == null) {
                N.m18280zyhKqkFVOX("publicSuffixExceptionListBytes");
                bArr5 = null;
            }
            strM46674EcrQTnpuWeUzy = companion3.m46674EcrQTnpuWeUzy(bArr5, bArr, i7);
            if (strM46674EcrQTnpuWeUzy != null) {
                break;
            }
            i7 = i8;
        }
        if (strM46674EcrQTnpuWeUzy != null) {
            return Pk.m18506fZsNJMlCix(N.m18266DjtfZs("!", strM46674EcrQTnpuWeUzy), new char[]{'.'}, false, 0, 6, null);
        }
        if (str == null && str2 == null) {
            return f49782qkFVOXoBRSAaY;
        }
        List listM18506fZsNJMlCix = str == null ? null : Pk.m18506fZsNJMlCix(str, new char[]{'.'}, false, 0, 6, null);
        if (listM18506fZsNJMlCix == null) {
            listM18506fZsNJMlCix = AbstractC2104HgwGPDjtfZsNJMl.m24801fZsNJMl();
        }
        List listM18506fZsNJMlCix2 = str2 != null ? Pk.m18506fZsNJMlCix(str2, new char[]{'.'}, false, 0, 6, null) : null;
        if (listM18506fZsNJMlCix2 == null) {
            listM18506fZsNJMlCix2 = AbstractC2104HgwGPDjtfZsNJMl.m24801fZsNJMl();
        }
        return listM18506fZsNJMlCix.size() > listM18506fZsNJMlCix2.size() ? listM18506fZsNJMlCix : listM18506fZsNJMlCix2;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m46669RSAaYb() throws IllegalAccessException, IOException, InvocationTargetException {
        InputStream resourceAsStream = PublicSuffixDatabase.class.getResourceAsStream(com.applovin.shadow.okhttp3.internal.publicsuffix.PublicSuffixDatabase.PUBLIC_SUFFIX_RESOURCE);
        if (resourceAsStream == null) {
            return;
        }
        AaYbLdHgwGP aaYbLdHgwGPM19196RSAaYb = AbstractC0340Va.m19196RSAaYb(new C2552wGPDjtfZsNJ(AbstractC0340Va.m19202YbLdHgwGPDjtfZsN(resourceAsStream)));
        try {
            AaYbLdHgwGP aaYbLdHgwGP = aaYbLdHgwGPM19196RSAaYb;
            byte[] byteArray = aaYbLdHgwGP.readByteArray(aaYbLdHgwGP.readInt());
            byte[] byteArray2 = aaYbLdHgwGP.readByteArray(aaYbLdHgwGP.readInt());
            Ho ho = Ho.f16996zyhKqkFVOX;
            HgwGPDjtfZsNJM.m23358zyhKqkFVOX(aaYbLdHgwGPM19196RSAaYb, null);
            synchronized (this) {
                N.m18273ixm(byteArray);
                this.publicSuffixListBytes = byteArray;
                N.m18273ixm(byteArray2);
                this.publicSuffixExceptionListBytes = byteArray2;
            }
            this.readCompleteLatch.countDown();
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                HgwGPDjtfZsNJM.m23358zyhKqkFVOX(aaYbLdHgwGPM19196RSAaYb, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final String m46670ixm(String domain) {
        int size;
        int size2;
        N.m18278jtfZsNJMlC(domain, "domain");
        String unicode = IDN.toUnicode(domain);
        N.m18281oBRSAaY(unicode, "unicodeDomain");
        List listM46671jtfZsNJMlC = m46671jtfZsNJMlC(unicode);
        List listM46668EcrQTnpuWeUzy = m46668EcrQTnpuWeUzy(listM46671jtfZsNJMlC);
        if (listM46671jtfZsNJMlC.size() == listM46668EcrQTnpuWeUzy.size() && ((String) listM46668EcrQTnpuWeUzy.get(0)).charAt(0) != '!') {
            return null;
        }
        if (((String) listM46668EcrQTnpuWeUzy.get(0)).charAt(0) == '!') {
            size = listM46671jtfZsNJMlC.size();
            size2 = listM46668EcrQTnpuWeUzy.size();
        } else {
            size = listM46671jtfZsNJMlC.size();
            size2 = listM46668EcrQTnpuWeUzy.size() + 1;
        }
        return AbstractC0205Dh.m17253qkFVOXoB(AbstractC0205Dh.m17251lCixm(AbstractC2183aYbLdHgw.m25156zyhKqkFVO(m46671jtfZsNJMlC(domain)), size - size2), ".", null, null, 0, null, null, 62, null);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final List m46671jtfZsNJMlC(String domain) {
        List listM18506fZsNJMlCix = Pk.m18506fZsNJMlCix(domain, new char[]{'.'}, false, 0, 6, null);
        return N.m18265EcrQTnpuWeUzy(AbstractC2183aYbLdHgw.m25171ixm(listM18506fZsNJMlCix), "") ? AbstractC2183aYbLdHgw.m25153EcrQTnpuWeU(listM18506fZsNJMlCix, 1) : listM18506fZsNJMlCix;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void m46672oBRSAaY() {
        boolean z = false;
        while (true) {
            try {
                try {
                    m46669RSAaYb();
                    break;
                } catch (InterruptedIOException unused) {
                    Thread.interrupted();
                    z = true;
                } catch (IOException e) {
                    C0932mc.f19537zyhKqkFVOX.m20782qkFVOXoBRSAaY().m20770YbLdHgwGPDjtfZsN("Failed to read public suffix list", 5, e);
                    if (!z) {
                        return;
                    }
                }
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (!z) {
            return;
        }
        Thread.currentThread().interrupt();
    }
}
