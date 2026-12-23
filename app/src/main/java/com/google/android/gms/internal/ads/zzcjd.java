package com.google.android.gms.internal.ads;

import com.dev47apps.obsdroidcam.AbstractC0361Ya;
import com.google.android.gms.common.util.Clock;
import com.google.firebase.concurrent.kpcL.wOsbJFEvz;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.nio.channels.FileChannel;
import java.nio.channels.ReadableByteChannel;
import java.text.DecimalFormat;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcjd extends zzcja {

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public File f31823RSAaY;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public boolean f31824LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public static final Set f31822jtfZsNJMlC = Collections.synchronizedSet(new HashSet());

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public static final DecimalFormat f31821zyhKqkFVO = new DecimalFormat("#,###");

    public zzcjd(zzchn zzchnVar) {
        super(zzchnVar);
        File cacheDir = this.f31819hKqkFVOX.getCacheDir();
        if (cacheDir == null) {
            int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Context.getCacheDir() returned null");
            return;
        }
        File file = new File(zzfzk.m36617zyhKqkFVOX().mo36618zyhKqkFVOX(cacheDir, "admobVideoStreams"));
        this.f31823RSAaY = file;
        if (!file.isDirectory() && !this.f31823RSAaY.mkdirs()) {
            String strValueOf = String.valueOf(this.f31823RSAaY.getAbsolutePath());
            int i2 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Could not create preload cache directory at ".concat(strValueOf));
            this.f31823RSAaY = null;
            return;
        }
        if (this.f31823RSAaY.setReadable(true, false) && this.f31823RSAaY.setExecutable(true, false)) {
            return;
        }
        String strValueOf2 = String.valueOf(this.f31823RSAaY.getAbsolutePath());
        int i3 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
        com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Could not set cache file permissions at ".concat(strValueOf2));
        this.f31823RSAaY = null;
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public final File m32582AaYbLdHgwGPDjtfZ(File file) {
        return new File(zzfzk.m36617zyhKqkFVOX().mo36618zyhKqkFVOX(this.f31823RSAaY, String.valueOf(file.getName()).concat(".done")));
    }

    @Override // com.google.android.gms.internal.ads.zzcja
    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ */
    public final void mo32579zyhKqkFVOX() {
        this.f31824LdHgwGPDjtfZsNJM = true;
    }

    /* JADX WARN: Code duplicated, block: B:161:0x044d  */
    /* JADX WARN: Code duplicated, block: B:165:0x045f  */
    /* JADX WARN: Code duplicated, block: B:166:0x0483  */
    /* JADX WARN: Code duplicated, block: B:169:0x04ac  */
    /* JADX WARN: Code duplicated, block: B:18:0x0069  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v19 */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r11v21 */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r11v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r33v0, types: [com.google.android.gms.internal.ads.zzcja, com.google.android.gms.internal.ads.zzcjd] */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v38 */
    @Override // com.google.android.gms.internal.ads.zzcja
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public final boolean mo32577qkFVOXoBRSAaY(final String str) {
        int i;
        Object obj;
        File file;
        Object obj2;
        String str2;
        FileOutputStream fileOutputStream;
        ?? r11;
        ?? r4;
        Object obj3;
        ?? r12;
        int i2;
        ByteBuffer byteBuffer;
        int responseCode;
        boolean zDelete;
        String str3 = "Preloaded ";
        if (this.f31823RSAaY == null) {
            m32576xm(str, null, "noCacheDir", null);
            return false;
        }
        while (true) {
            File file2 = this.f31823RSAaY;
            if (file2 == null) {
                i = 0;
            } else {
                File[] fileArrListFiles = file2.listFiles();
                int length = fileArrListFiles.length;
                int i3 = 0;
                int i4 = 0;
                while (i3 < length) {
                    int i5 = i3;
                    int i6 = length;
                    if (!fileArrListFiles[i3].getName().endsWith(".done")) {
                        i4++;
                    }
                    i3 = i5 + 1;
                    length = i6;
                }
                i = i4;
            }
            String str4 = str3;
            if (i > ((Integer) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29768lCixm)).intValue()) {
                File file3 = this.f31823RSAaY;
                if (file3 == null) {
                    zDelete = false;
                } else {
                    File[] fileArrListFiles2 = file3.listFiles();
                    int length2 = fileArrListFiles2.length;
                    int i7 = 0;
                    long j = Long.MAX_VALUE;
                    File file4 = null;
                    while (i7 < length2) {
                        File file5 = fileArrListFiles2[i7];
                        int i8 = length2;
                        int i9 = i7;
                        if (!file5.getName().endsWith(".done")) {
                            long jLastModified = file5.lastModified();
                            if (jLastModified < j) {
                                j = jLastModified;
                                file4 = file5;
                            }
                        }
                        i7 = i9 + 1;
                        length2 = i8;
                    }
                    if (file4 != null) {
                        zDelete = file4.delete();
                        File fileM32582AaYbLdHgwGPDjtfZ = m32582AaYbLdHgwGPDjtfZ(file4);
                        if (fileM32582AaYbLdHgwGPDjtfZ.isFile()) {
                            zDelete = fileM32582AaYbLdHgwGPDjtfZ.delete() & zDelete;
                        }
                    } else {
                        zDelete = false;
                    }
                }
                if (!zDelete) {
                    int i10 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                    com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Unable to expire stream cache");
                    m32576xm(str, null, "expireFailed", null);
                    return false;
                }
                str3 = str4;
            } else {
                File file6 = new File(zzfzk.m36617zyhKqkFVOX().mo36618zyhKqkFVOX(this.f31823RSAaY, com.google.android.gms.ads.internal.util.client.zzf.m27010OXoBRSAaYbL(str)));
                File fileM32582AaYbLdHgwGPDjtfZ2 = m32582AaYbLdHgwGPDjtfZ(file6);
                if (file6.isFile() && fileM32582AaYbLdHgwGPDjtfZ2.isFile()) {
                    int length3 = (int) file6.length();
                    String strValueOf = String.valueOf(str);
                    int i11 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                    com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("Stream cache hit at ".concat(strValueOf));
                    m32572ixm(str, file6.getAbsolutePath(), length3);
                    return true;
                }
                String strValueOf2 = String.valueOf(this.f31823RSAaY.getAbsolutePath());
                String strValueOf3 = String.valueOf(str);
                Set set = f31822jtfZsNJMlC;
                String strConcat = strValueOf2.concat(strValueOf3);
                synchronized (set) {
                    try {
                        if (set.contains(strConcat)) {
                            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 36);
                            sb.append("Stream cache already in progress at ");
                            sb.append(str);
                            String string = sb.toString();
                            int i12 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                            com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC(string);
                            m32576xm(str, file6.getAbsolutePath(), "inProgress", null);
                            return false;
                        }
                        set.add(strConcat);
                        try {
                            obj = "error";
                            try {
                                try {
                                    HttpURLConnection httpURLConnectionM36646EcrQTnpuWeUz = zzfzw.m36622zyhKqkFVOX().m36646EcrQTnpuWeUz(new zzfzy() { // from class: com.google.android.gms.internal.ads.zzcjc
                                        @Override // com.google.android.gms.internal.ads.zzfzy
                                        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
                                        public final /* synthetic */ URLConnection mo32581zyhKqkFVOX() throws IOException {
                                            Set set2 = zzcjd.f31822jtfZsNJMlC;
                                            com.google.android.gms.ads.internal.zzt.m27400lCixm();
                                            int iIntValue = ((Integer) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29602x30d4d93a)).intValue();
                                            URL url = new URL(str);
                                            int i13 = 0;
                                            while (true) {
                                                i13++;
                                                if (i13 > 20) {
                                                    throw new IOException("Too many redirects (20)");
                                                }
                                                int i14 = zzfzr.f40298zyhKqkFVOX;
                                                URLConnection uRLConnectionOpenConnection = url.openConnection();
                                                uRLConnectionOpenConnection.setConnectTimeout(iIntValue);
                                                uRLConnectionOpenConnection.setReadTimeout(iIntValue);
                                                if (!(uRLConnectionOpenConnection instanceof HttpURLConnection)) {
                                                    throw new IOException("Invalid protocol.");
                                                }
                                                HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
                                                com.google.android.gms.ads.internal.util.client.zzl zzlVar = new com.google.android.gms.ads.internal.util.client.zzl(null);
                                                zzlVar.m27039zyhKqkFVOX(httpURLConnection, null);
                                                httpURLConnection.setInstanceFollowRedirects(false);
                                                int responseCode2 = httpURLConnection.getResponseCode();
                                                zzlVar.m27038ixm(httpURLConnection, responseCode2);
                                                if (responseCode2 / 100 != 3) {
                                                    return httpURLConnection;
                                                }
                                                String headerField = httpURLConnection.getHeaderField("Location");
                                                if (headerField == null) {
                                                    throw new IOException("Missing Location header in redirect");
                                                }
                                                URL url2 = new URL(url, headerField);
                                                String protocol = url2.getProtocol();
                                                if (protocol == null) {
                                                    throw new IOException("Protocol is null");
                                                }
                                                if (!protocol.equals("http") && !protocol.equals("https")) {
                                                    throw new IOException("Unsupported scheme: ".concat(protocol));
                                                }
                                                String strConcat2 = "Redirecting to ".concat(headerField);
                                                int i15 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                                                com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX(strConcat2);
                                                httpURLConnection.disconnect();
                                                url = url2;
                                            }
                                        }
                                    }, 265, -1);
                                    if (AbstractC0361Ya.m19411zyhKqkFVOX(httpURLConnectionM36646EcrQTnpuWeUz) && (responseCode = httpURLConnectionM36646EcrQTnpuWeUz.getResponseCode()) >= 400) {
                                        try {
                                            String string2 = Integer.toString(responseCode);
                                            StringBuilder sb2 = new StringBuilder(String.valueOf(string2).length() + 27);
                                            sb2.append("HTTP request failed. Code: ");
                                            sb2.append(string2);
                                            String string3 = sb2.toString();
                                            try {
                                                StringBuilder sb3 = new StringBuilder(String.valueOf(responseCode).length() + 21 + String.valueOf(str).length());
                                                sb3.append("HTTP status code ");
                                                sb3.append(responseCode);
                                                sb3.append(" at ");
                                                sb3.append(str);
                                                throw new IOException(sb3.toString());
                                            } catch (IOException | RuntimeException e) {
                                                e = e;
                                                obj3 = "badUrl";
                                                file = file6;
                                                str2 = string3;
                                                fileOutputStream = null;
                                                r4 = str2;
                                                r11 = obj3;
                                                if (e instanceof RuntimeException) {
                                                    com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32265fZsNJMl(e, "VideoStreamFullFileCache.preload");
                                                }
                                                try {
                                                    fileOutputStream.close();
                                                } catch (IOException | NullPointerException unused) {
                                                }
                                                if (this.f31824LdHgwGPDjtfZsNJM) {
                                                    StringBuilder sb4 = new StringBuilder(String.valueOf(str).length() + 26);
                                                    sb4.append("Preload aborted for URL \"");
                                                    sb4.append(str);
                                                    sb4.append("\"");
                                                    String string4 = sb4.toString();
                                                    int i13 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                                                    com.google.android.gms.ads.internal.util.client.zzo.m27060oBRSAaY(string4);
                                                } else {
                                                    StringBuilder sb5 = new StringBuilder(String.valueOf(str).length() + 25);
                                                    sb5.append("Preload failed for URL \"");
                                                    sb5.append(str);
                                                    sb5.append("\"");
                                                    String string5 = sb5.toString();
                                                    int i14 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                                                    com.google.android.gms.ads.internal.util.client.zzo.m27059qkFVOXoBRSAaY(string5, e);
                                                }
                                                if (file.exists()) {
                                                    com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Could not delete partial cache file at ".concat(String.valueOf(file.getAbsolutePath())));
                                                }
                                                m32576xm(str, file.getAbsolutePath(), r11, r4);
                                                f31822jtfZsNJMlC.remove(strConcat);
                                                return false;
                                            }
                                        } catch (IOException | RuntimeException e2) {
                                            e = e2;
                                            obj2 = "badUrl";
                                            file = file6;
                                            str2 = null;
                                            obj3 = obj2;
                                            fileOutputStream = null;
                                            r4 = str2;
                                            r11 = obj3;
                                            if (e instanceof RuntimeException) {
                                                com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32265fZsNJMl(e, "VideoStreamFullFileCache.preload");
                                            }
                                            fileOutputStream.close();
                                            if (this.f31824LdHgwGPDjtfZsNJM) {
                                                StringBuilder sb6 = new StringBuilder(String.valueOf(str).length() + 26);
                                                sb6.append("Preload aborted for URL \"");
                                                sb6.append(str);
                                                sb6.append("\"");
                                                String string6 = sb6.toString();
                                                int i15 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                                                com.google.android.gms.ads.internal.util.client.zzo.m27060oBRSAaY(string6);
                                            } else {
                                                StringBuilder sb7 = new StringBuilder(String.valueOf(str).length() + 25);
                                                sb7.append("Preload failed for URL \"");
                                                sb7.append(str);
                                                sb7.append("\"");
                                                String string7 = sb7.toString();
                                                int i16 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                                                com.google.android.gms.ads.internal.util.client.zzo.m27059qkFVOXoBRSAaY(string7, e);
                                            }
                                            if (file.exists()) {
                                                com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Could not delete partial cache file at ".concat(String.valueOf(file.getAbsolutePath())));
                                            }
                                            m32576xm(str, file.getAbsolutePath(), r11, r4);
                                            f31822jtfZsNJMlC.remove(strConcat);
                                            return false;
                                        }
                                    }
                                    int contentLength = httpURLConnectionM36646EcrQTnpuWeUz.getContentLength();
                                    if (contentLength < 0) {
                                        StringBuilder sb8 = new StringBuilder(String.valueOf(str).length() + 55);
                                        sb8.append("Stream cache aborted, missing content-length header at ");
                                        sb8.append(str);
                                        String string8 = sb8.toString();
                                        int i17 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                                        com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC(string8);
                                        m32576xm(str, file6.getAbsolutePath(), "contentLengthMissing", null);
                                        set.remove(strConcat);
                                        return false;
                                    }
                                    DecimalFormat decimalFormat = f31821zyhKqkFVO;
                                    String str5 = decimalFormat.format(contentLength);
                                    int iIntValue = ((Integer) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30171xm)).intValue();
                                    String str6 = wOsbJFEvz.KLRHq;
                                    if (contentLength > iIntValue) {
                                        StringBuilder sb9 = new StringBuilder(String.valueOf(str5).length() + 33 + String.valueOf(str).length());
                                        sb9.append("Content length ");
                                        sb9.append(str5);
                                        sb9.append(" exceeds limit at ");
                                        sb9.append(str);
                                        String string9 = sb9.toString();
                                        int i18 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                                        com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC(string9);
                                        StringBuilder sb10 = new StringBuilder(String.valueOf(str5).length() + 40);
                                        sb10.append(str6);
                                        sb10.append(str5);
                                        m32576xm(str, file6.getAbsolutePath(), "sizeExceeded", sb10.toString());
                                        set.remove(strConcat);
                                        return false;
                                    }
                                    StringBuilder sb11 = new StringBuilder(String.valueOf(str5).length() + 20 + String.valueOf(str).length());
                                    sb11.append("Caching ");
                                    sb11.append(str5);
                                    sb11.append(" bytes from ");
                                    sb11.append(str);
                                    String string10 = sb11.toString();
                                    int i19 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                                    com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX(string10);
                                    ReadableByteChannel readableByteChannelNewChannel = Channels.newChannel(httpURLConnectionM36646EcrQTnpuWeUz.getInputStream());
                                    file = file6;
                                    try {
                                        fileOutputStream = new FileOutputStream(file);
                                        try {
                                            try {
                                                FileChannel channel = fileOutputStream.getChannel();
                                                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(1048576);
                                                Clock clockM27403RSAaYbLdHgwGP = com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP();
                                                long jMo28736zyhKqkFVOX = clockM27403RSAaYbLdHgwGP.mo28736zyhKqkFVOX();
                                                com.google.android.gms.ads.internal.util.zzbu zzbuVar = new com.google.android.gms.ads.internal.util.zzbu(((Long) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30337jtfZsNJMl)).longValue());
                                                long jLongValue = ((Long) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29561hKqkFVOXoB)).longValue();
                                                int i20 = 0;
                                                while (true) {
                                                    int i21 = readableByteChannelNewChannel.read(byteBufferAllocate);
                                                    if (i21 < 0) {
                                                        fileOutputStream.close();
                                                        if (com.google.android.gms.ads.internal.util.client.zzo.m27053fZsNJMl(3)) {
                                                            String str7 = decimalFormat.format(i20);
                                                            StringBuilder sb12 = new StringBuilder(String.valueOf(str7).length() + 22 + String.valueOf(str).length());
                                                            sb12.append(str4);
                                                            sb12.append(str7);
                                                            sb12.append(" bytes from ");
                                                            sb12.append(str);
                                                            com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX(sb12.toString());
                                                        }
                                                        file.setReadable(true, false);
                                                        if (fileM32582AaYbLdHgwGPDjtfZ2.isFile()) {
                                                            fileM32582AaYbLdHgwGPDjtfZ2.setLastModified(System.currentTimeMillis());
                                                        } else {
                                                            try {
                                                                fileM32582AaYbLdHgwGPDjtfZ2.createNewFile();
                                                            } catch (IOException unused2) {
                                                            }
                                                        }
                                                        m32572ixm(str, file.getAbsolutePath(), i20);
                                                        f31822jtfZsNJMlC.remove(strConcat);
                                                        return true;
                                                    }
                                                    i20 += i21;
                                                    try {
                                                        try {
                                                            if (i20 > iIntValue) {
                                                                String string11 = Integer.toString(i20);
                                                                StringBuilder sb13 = new StringBuilder(String.valueOf(string11).length() + 40);
                                                                sb13.append(str6);
                                                                sb13.append(string11);
                                                                sb13.toString();
                                                                throw new IOException("stream cache file size limit exceeded");
                                                            }
                                                            byteBufferAllocate.flip();
                                                            while (channel.write(byteBufferAllocate) > 0) {
                                                            }
                                                            byteBufferAllocate.clear();
                                                            if (clockM27403RSAaYbLdHgwGP.mo28736zyhKqkFVOX() - jMo28736zyhKqkFVOX > 1000 * jLongValue) {
                                                                String string12 = Long.toString(jLongValue);
                                                                StringBuilder sb14 = new StringBuilder(String.valueOf(string12).length() + 29);
                                                                sb14.append("Timeout exceeded. Limit: ");
                                                                sb14.append(string12);
                                                                sb14.append(" sec");
                                                                sb14.toString();
                                                                throw new IOException("stream cache time limit exceeded");
                                                            }
                                                            if (this.f31824LdHgwGPDjtfZsNJM) {
                                                                throw new IOException("abort requested");
                                                            }
                                                            if (zzbuVar.m27177zyhKqkFVOX()) {
                                                                byteBuffer = byteBufferAllocate;
                                                                i2 = contentLength;
                                                                com.google.android.gms.ads.internal.util.client.zzf.f24349EcrQTnpuWeUzy.post(new zzciu(this, str, file.getAbsolutePath(), i20, i2, false));
                                                            } else {
                                                                i2 = contentLength;
                                                                byteBuffer = byteBufferAllocate;
                                                            }
                                                            contentLength = i2;
                                                            zzbuVar = zzbuVar;
                                                            byteBufferAllocate = byteBuffer;
                                                            readableByteChannelNewChannel = readableByteChannelNewChannel;
                                                        } catch (IOException | RuntimeException e3) {
                                                            e = e3;
                                                            r12 = iIntValue;
                                                        }
                                                    } catch (IOException | RuntimeException e4) {
                                                        e = e4;
                                                        r4 = channel;
                                                        fileOutputStream = fileOutputStream;
                                                        r11 = iIntValue;
                                                    }
                                                    r4 = 0;
                                                    r11 = r12;
                                                    if (e instanceof RuntimeException) {
                                                        com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32265fZsNJMl(e, "VideoStreamFullFileCache.preload");
                                                    }
                                                    fileOutputStream.close();
                                                    if (this.f31824LdHgwGPDjtfZsNJM) {
                                                        StringBuilder sb15 = new StringBuilder(String.valueOf(str).length() + 26);
                                                        sb15.append("Preload aborted for URL \"");
                                                        sb15.append(str);
                                                        sb15.append("\"");
                                                        String string13 = sb15.toString();
                                                        int i110 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                                                        com.google.android.gms.ads.internal.util.client.zzo.m27060oBRSAaY(string13);
                                                    } else {
                                                        StringBuilder sb16 = new StringBuilder(String.valueOf(str).length() + 25);
                                                        sb16.append("Preload failed for URL \"");
                                                        sb16.append(str);
                                                        sb16.append("\"");
                                                        String string14 = sb16.toString();
                                                        int i111 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                                                        com.google.android.gms.ads.internal.util.client.zzo.m27059qkFVOXoBRSAaY(string14, e);
                                                    }
                                                    if (file.exists() && !file.delete()) {
                                                        com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Could not delete partial cache file at ".concat(String.valueOf(file.getAbsolutePath())));
                                                    }
                                                    m32576xm(str, file.getAbsolutePath(), r11, r4);
                                                    f31822jtfZsNJMlC.remove(strConcat);
                                                    return false;
                                                }
                                            } catch (RuntimeException e5) {
                                                e = e5;
                                                r12 = obj;
                                            }
                                        } catch (IOException e6) {
                                            e = e6;
                                            r12 = obj;
                                        }
                                    } catch (IOException e7) {
                                        e = e7;
                                        obj2 = obj;
                                        str2 = null;
                                        obj3 = obj2;
                                        fileOutputStream = null;
                                        r4 = str2;
                                        r11 = obj3;
                                    } catch (RuntimeException e8) {
                                        e = e8;
                                        obj2 = obj;
                                        str2 = null;
                                        obj3 = obj2;
                                        fileOutputStream = null;
                                        r4 = str2;
                                        r11 = obj3;
                                    }
                                } catch (IOException | RuntimeException e9) {
                                    e = e9;
                                    file = file6;
                                }
                            } catch (IOException e10) {
                                e = e10;
                                file = file6;
                                obj2 = obj;
                                str2 = null;
                                obj3 = obj2;
                                fileOutputStream = null;
                                r4 = str2;
                                r11 = obj3;
                                if (e instanceof RuntimeException) {
                                    com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32265fZsNJMl(e, "VideoStreamFullFileCache.preload");
                                }
                                fileOutputStream.close();
                                if (this.f31824LdHgwGPDjtfZsNJM) {
                                    StringBuilder sb17 = new StringBuilder(String.valueOf(str).length() + 26);
                                    sb17.append("Preload aborted for URL \"");
                                    sb17.append(str);
                                    sb17.append("\"");
                                    String string15 = sb17.toString();
                                    int i112 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                                    com.google.android.gms.ads.internal.util.client.zzo.m27060oBRSAaY(string15);
                                } else {
                                    StringBuilder sb18 = new StringBuilder(String.valueOf(str).length() + 25);
                                    sb18.append("Preload failed for URL \"");
                                    sb18.append(str);
                                    sb18.append("\"");
                                    String string16 = sb18.toString();
                                    int i113 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                                    com.google.android.gms.ads.internal.util.client.zzo.m27059qkFVOXoBRSAaY(string16, e);
                                }
                                if (file.exists()) {
                                    com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Could not delete partial cache file at ".concat(String.valueOf(file.getAbsolutePath())));
                                }
                                m32576xm(str, file.getAbsolutePath(), r11, r4);
                                f31822jtfZsNJMlC.remove(strConcat);
                                return false;
                            } catch (RuntimeException e11) {
                                e = e11;
                                file = file6;
                                obj2 = obj;
                                str2 = null;
                                obj3 = obj2;
                                fileOutputStream = null;
                                r4 = str2;
                                r11 = obj3;
                                if (e instanceof RuntimeException) {
                                    com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32265fZsNJMl(e, "VideoStreamFullFileCache.preload");
                                }
                                fileOutputStream.close();
                                if (this.f31824LdHgwGPDjtfZsNJM) {
                                    StringBuilder sb19 = new StringBuilder(String.valueOf(str).length() + 26);
                                    sb19.append("Preload aborted for URL \"");
                                    sb19.append(str);
                                    sb19.append("\"");
                                    String string17 = sb19.toString();
                                    int i114 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                                    com.google.android.gms.ads.internal.util.client.zzo.m27060oBRSAaY(string17);
                                } else {
                                    StringBuilder sb110 = new StringBuilder(String.valueOf(str).length() + 25);
                                    sb110.append("Preload failed for URL \"");
                                    sb110.append(str);
                                    sb110.append("\"");
                                    String string18 = sb110.toString();
                                    int i115 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                                    com.google.android.gms.ads.internal.util.client.zzo.m27059qkFVOXoBRSAaY(string18, e);
                                }
                                if (file.exists()) {
                                    com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Could not delete partial cache file at ".concat(String.valueOf(file.getAbsolutePath())));
                                }
                                m32576xm(str, file.getAbsolutePath(), r11, r4);
                                f31822jtfZsNJMlC.remove(strConcat);
                                return false;
                            }
                        } catch (IOException | RuntimeException e12) {
                            e = e12;
                            obj = "error";
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
    }
}
