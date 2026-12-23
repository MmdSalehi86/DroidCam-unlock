package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import android.text.TextUtils;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes2.dex */
public final class zzaua implements zzaso {

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzatz f28408ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Map f28409zyhKqkFVOX = new LinkedHashMap(16, 0.75f, true);

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public long f28406EcrQTnpuWeUzy = 0;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final int f28407RSAaYb = 5242880;

    public zzaua(zzatz zzatzVar, int i) {
        this.f28408ixm = zzatzVar;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static String m30175DjtfZs(zzaty zzatyVar) {
        return new String(m30182jtfZsNJMlC(zzatyVar, m30176fZsNJMl(zzatyVar)), "UTF-8");
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static long m30176fZsNJMl(InputStream inputStream) {
        return (((long) m30179RSAaYbLdHgwGP(inputStream)) & 255) | ((((long) m30179RSAaYbLdHgwGP(inputStream)) & 255) << 8) | ((((long) m30179RSAaYbLdHgwGP(inputStream)) & 255) << 16) | ((((long) m30179RSAaYbLdHgwGP(inputStream)) & 255) << 24) | ((((long) m30179RSAaYbLdHgwGP(inputStream)) & 255) << 32) | ((((long) m30179RSAaYbLdHgwGP(inputStream)) & 255) << 40) | ((((long) m30179RSAaYbLdHgwGP(inputStream)) & 255) << 48) | ((((long) m30179RSAaYbLdHgwGP(inputStream)) & 255) << 56);
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public static final String m30177EcrQTnpuWeU(String str) {
        int length = str.length() >> 1;
        return String.valueOf(String.valueOf(str.substring(0, length).hashCode())).concat(String.valueOf(String.valueOf(str.substring(length).hashCode())));
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static void m30178lCixm(OutputStream outputStream, long j) throws IOException {
        outputStream.write((byte) j);
        outputStream.write((byte) (j >>> 8));
        outputStream.write((byte) (j >>> 16));
        outputStream.write((byte) (j >>> 24));
        outputStream.write((byte) (j >>> 32));
        outputStream.write((byte) (j >>> 40));
        outputStream.write((byte) (j >>> 48));
        outputStream.write((byte) (j >>> 56));
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public static int m30179RSAaYbLdHgwGP(InputStream inputStream) throws IOException {
        int i = inputStream.read();
        if (i != -1) {
            return i;
        }
        throw new EOFException();
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static int m30180puWeUzyhK(InputStream inputStream) {
        return (m30179RSAaYbLdHgwGP(inputStream) << 24) | m30179RSAaYbLdHgwGP(inputStream) | (m30179RSAaYbLdHgwGP(inputStream) << 8) | (m30179RSAaYbLdHgwGP(inputStream) << 16);
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static void m30181YbLdHgwGPDjtfZsN(OutputStream outputStream, String str) throws IOException {
        byte[] bytes = str.getBytes("UTF-8");
        int length = bytes.length;
        m30178lCixm(outputStream, length);
        outputStream.write(bytes, 0, length);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static byte[] m30182jtfZsNJMlC(zzaty zzatyVar, long j) throws IOException {
        long jM30174zyhKqkFVOX = zzatyVar.m30174zyhKqkFVOX();
        if (j >= 0 && j <= jM30174zyhKqkFVOX) {
            int i = (int) j;
            if (i == j) {
                byte[] bArr = new byte[i];
                new DataInputStream(zzatyVar).readFully(bArr);
                return bArr;
            }
        }
        StringBuilder sb = new StringBuilder(String.valueOf(j).length() + 33 + String.valueOf(jM30174zyhKqkFVOX).length());
        sb.append("streamToBytes length=");
        sb.append(j);
        sb.append(", maxLength=");
        sb.append(jM30174zyhKqkFVOX);
        throw new IOException(sb.toString());
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static void m30183qkFVOXoBRSAaY(OutputStream outputStream, int i) throws IOException {
        outputStream.write(i & 255);
        outputStream.write((i >> 8) & 255);
        outputStream.write((i >> 16) & 255);
        outputStream.write((i >> 24) & 255);
    }

    @Override // com.google.android.gms.internal.ads.zzaso
    public final synchronized void zzc() {
        try {
            File fileMo30172zyhKqkFVOX = this.f28408ixm.mo30172zyhKqkFVOX();
            if (fileMo30172zyhKqkFVOX.exists()) {
                File[] fileArrListFiles = fileMo30172zyhKqkFVOX.listFiles();
                if (fileArrListFiles != null) {
                    for (File file : fileArrListFiles) {
                        try {
                            long length = file.length();
                            zzaty zzatyVar = new zzaty(new BufferedInputStream(new FileInputStream(file)), length);
                            try {
                                zzatx zzatxVarM30173zyhKqkFVOX = zzatx.m30173zyhKqkFVOX(zzatyVar);
                                zzatxVarM30173zyhKqkFVOX.f28398zyhKqkFVOX = length;
                                m30185qkFVOXoB(zzatxVarM30173zyhKqkFVOX.f28394EcrQTnpuWeUzy, zzatxVarM30173zyhKqkFVOX);
                                zzatyVar.close();
                            } catch (Throwable th) {
                                zzatyVar.close();
                                throw th;
                            }
                        } catch (IOException unused) {
                            file.delete();
                        }
                    }
                }
            } else if (!fileMo30172zyhKqkFVOX.mkdirs()) {
                zzatq.m30164ixm("Unable to create cache dir %s", fileMo30172zyhKqkFVOX.getAbsolutePath());
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaso
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final synchronized zzasn mo30109EcrQTnpuWeUzy(String str) {
        zzatx zzatxVar = (zzatx) this.f28409zyhKqkFVOX.get(str);
        if (zzatxVar == null) {
            return null;
        }
        File fileM30187oBRSAaY = m30187oBRSAaY(str);
        try {
            zzaty zzatyVar = new zzaty(new BufferedInputStream(new FileInputStream(fileM30187oBRSAaY)), fileM30187oBRSAaY.length());
            try {
                String str2 = zzatx.m30173zyhKqkFVOX(zzatyVar).f28394EcrQTnpuWeUzy;
                if (!TextUtils.equals(str, str2)) {
                    zzatq.m30162EcrQTnpuWeUzy("%s: key=%s, found=%s", fileM30187oBRSAaY.getAbsolutePath(), str, str2);
                    m30186zyhKq(str);
                    zzatyVar.close();
                    return null;
                }
                byte[] bArrM30182jtfZsNJMlC = m30182jtfZsNJMlC(zzatyVar, zzatyVar.m30174zyhKqkFVOX());
                zzasn zzasnVar = new zzasn();
                zzasnVar.f28310zyhKqkFVOX = bArrM30182jtfZsNJMlC;
                zzasnVar.f28306EcrQTnpuWeUzy = zzatxVar.f28396ixm;
                zzasnVar.f28308ixm = zzatxVar.f28395RSAaYb;
                zzasnVar.f28307RSAaYb = zzatxVar.f28401oBRSAaY;
                zzasnVar.f28313oBRSAaY = zzatxVar.f28399jtfZsNJMlC;
                zzasnVar.f28311jtfZsNJMlC = zzatxVar.f28400qkFVOXoBRSAaY;
                List<zzasw> list = zzatxVar.f28397puWeUzyhK;
                TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
                for (zzasw zzaswVar : list) {
                    treeMap.put(zzaswVar.m30121zyhKqkFVOX(), zzaswVar.m30120EcrQTnpuWeUzy());
                }
                zzasnVar.f28312qkFVOXoBRSAaY = treeMap;
                zzasnVar.f28309puWeUzyhK = Collections.unmodifiableList(list);
                zzatyVar.close();
                return zzasnVar;
            } catch (Throwable th) {
                zzatyVar.close();
                throw th;
            }
        } catch (IOException e) {
            zzatq.m30162EcrQTnpuWeUzy("%s: %s", fileM30187oBRSAaY.getAbsolutePath(), e.toString());
            m30184RSAaYb(str);
            return null;
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final synchronized void m30184RSAaYb(String str) {
        boolean zDelete = m30187oBRSAaY(str).delete();
        m30186zyhKq(str);
        if (zDelete) {
            return;
        }
        zzatq.m30162EcrQTnpuWeUzy("Could not delete cache entry for key=%s, filename=%s", str, m30177EcrQTnpuWeU(str));
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final void m30185qkFVOXoB(String str, zzatx zzatxVar) {
        Map map = this.f28409zyhKqkFVOX;
        if (map.containsKey(str)) {
            this.f28406EcrQTnpuWeUzy += zzatxVar.f28398zyhKqkFVOX - ((zzatx) map.get(str)).f28398zyhKqkFVOX;
        } else {
            this.f28406EcrQTnpuWeUzy += zzatxVar.f28398zyhKqkFVOX;
        }
        map.put(str, zzatxVar);
    }

    @Override // com.google.android.gms.internal.ads.zzaso
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final synchronized void mo30110ixm(String str, zzasn zzasnVar) {
        int i;
        int i2;
        char c;
        try {
            long j = this.f28406EcrQTnpuWeUzy;
            int length = zzasnVar.f28310zyhKqkFVOX.length;
            long j2 = j + ((long) length);
            int i3 = this.f28407RSAaYb;
            float f = 0.9f;
            if (j2 <= i3 || length <= i3 * 0.9f) {
                File fileM30187oBRSAaY = m30187oBRSAaY(str);
                int i4 = 0;
                try {
                    BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(fileM30187oBRSAaY));
                    zzatx zzatxVar = new zzatx(str, zzasnVar);
                    try {
                        try {
                            m30183qkFVOXoBRSAaY(bufferedOutputStream, 538247942);
                            m30181YbLdHgwGPDjtfZsN(bufferedOutputStream, zzatxVar.f28394EcrQTnpuWeUzy);
                            String str2 = zzatxVar.f28396ixm;
                            if (str2 == null) {
                                str2 = "";
                            }
                            m30181YbLdHgwGPDjtfZsN(bufferedOutputStream, str2);
                            m30178lCixm(bufferedOutputStream, zzatxVar.f28395RSAaYb);
                            m30178lCixm(bufferedOutputStream, zzatxVar.f28401oBRSAaY);
                            m30178lCixm(bufferedOutputStream, zzatxVar.f28399jtfZsNJMlC);
                            m30178lCixm(bufferedOutputStream, zzatxVar.f28400qkFVOXoBRSAaY);
                            List<zzasw> list = zzatxVar.f28397puWeUzyhK;
                            if (list != null) {
                                m30183qkFVOXoBRSAaY(bufferedOutputStream, list.size());
                                for (zzasw zzaswVar : list) {
                                    m30181YbLdHgwGPDjtfZsN(bufferedOutputStream, zzaswVar.m30121zyhKqkFVOX());
                                    m30181YbLdHgwGPDjtfZsN(bufferedOutputStream, zzaswVar.m30120EcrQTnpuWeUzy());
                                }
                            } else {
                                m30183qkFVOXoBRSAaY(bufferedOutputStream, 0);
                            }
                            bufferedOutputStream.flush();
                            bufferedOutputStream.write(zzasnVar.f28310zyhKqkFVOX);
                            bufferedOutputStream.close();
                            zzatxVar.f28398zyhKqkFVOX = fileM30187oBRSAaY.length();
                            m30185qkFVOXoB(str, zzatxVar);
                            long j3 = this.f28406EcrQTnpuWeUzy;
                            int i5 = this.f28407RSAaYb;
                            if (j3 >= i5) {
                                boolean z = zzatq.f28380EcrQTnpuWeUzy;
                                if (z) {
                                    zzatq.m30165zyhKqkFVOX("Pruning old cache entries.", new Object[0]);
                                }
                                long j4 = this.f28406EcrQTnpuWeUzy;
                                long jElapsedRealtime = SystemClock.elapsedRealtime();
                                Iterator it = this.f28409zyhKqkFVOX.entrySet().iterator();
                                int i6 = 0;
                                while (true) {
                                    if (!it.hasNext()) {
                                        i2 = i4;
                                        j4 = j4;
                                        c = 1;
                                        break;
                                    }
                                    zzatx zzatxVar2 = (zzatx) ((Map.Entry) it.next()).getValue();
                                    String str3 = zzatxVar2.f28394EcrQTnpuWeUzy;
                                    if (m30187oBRSAaY(str3).delete()) {
                                        i2 = i4;
                                        c = 1;
                                        this.f28406EcrQTnpuWeUzy -= zzatxVar2.f28398zyhKqkFVOX;
                                    } else {
                                        i2 = i4;
                                        c = 1;
                                        String strM30177EcrQTnpuWeU = m30177EcrQTnpuWeU(str3);
                                        Object[] objArr = new Object[2];
                                        objArr[i2] = str3;
                                        objArr[1] = strM30177EcrQTnpuWeU;
                                        zzatq.m30162EcrQTnpuWeUzy("Could not delete cache entry for key=%s, filename=%s", objArr);
                                    }
                                    it.remove();
                                    i6++;
                                    if (this.f28406EcrQTnpuWeUzy < i5 * f) {
                                        break;
                                    }
                                    j4 = j4;
                                    i4 = i2;
                                    f = f;
                                }
                                if (z) {
                                    Integer numValueOf = Integer.valueOf(i6);
                                    Long lValueOf = Long.valueOf(this.f28406EcrQTnpuWeUzy - j4);
                                    Long lValueOf2 = Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime);
                                    Object[] objArr2 = new Object[3];
                                    objArr2[i2] = numValueOf;
                                    objArr2[c] = lValueOf;
                                    objArr2[2] = lValueOf2;
                                    zzatq.m30165zyhKqkFVOX("pruned %d files, %d bytes, %d ms", objArr2);
                                }
                            }
                        } catch (IOException e) {
                            zzatq.m30162EcrQTnpuWeUzy("%s", e.toString());
                            bufferedOutputStream.close();
                            zzatq.m30162EcrQTnpuWeUzy("Failed to write header for %s", fileM30187oBRSAaY.getAbsolutePath());
                            throw new IOException();
                        }
                    } catch (IOException unused) {
                        if (!fileM30187oBRSAaY.delete()) {
                            Object[] objArr3 = new Object[1];
                            objArr3[i] = fileM30187oBRSAaY.getAbsolutePath();
                            zzatq.m30162EcrQTnpuWeUzy("Could not clean up file %s", objArr3);
                        }
                        if (!this.f28408ixm.mo30172zyhKqkFVOX().exists()) {
                            zzatq.m30162EcrQTnpuWeUzy("Re-initializing cache after external clearing.", new Object[i]);
                            this.f28409zyhKqkFVOX.clear();
                            this.f28406EcrQTnpuWeUzy = 0L;
                            zzc();
                        }
                    }
                } catch (IOException unused2) {
                    i = i4;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaso
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final synchronized void mo30111zyhKqkFVOX(String str, boolean z) {
        zzasn zzasnVarMo30109EcrQTnpuWeUzy = mo30109EcrQTnpuWeUzy(str);
        if (zzasnVarMo30109EcrQTnpuWeUzy != null) {
            zzasnVarMo30109EcrQTnpuWeUzy.f28311jtfZsNJMlC = 0L;
            zzasnVarMo30109EcrQTnpuWeUzy.f28313oBRSAaY = 0L;
            mo30110ixm(str, zzasnVarMo30109EcrQTnpuWeUzy);
        }
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final void m30186zyhKq(String str) {
        zzatx zzatxVar = (zzatx) this.f28409zyhKqkFVOX.remove(str);
        if (zzatxVar != null) {
            this.f28406EcrQTnpuWeUzy -= zzatxVar.f28398zyhKqkFVOX;
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final File m30187oBRSAaY(String str) {
        return new File(this.f28408ixm.mo30172zyhKqkFVOX(), m30177EcrQTnpuWeU(str));
    }

    public zzaua(File file, int i) {
        this.f28408ixm = new zzatw(this, file);
    }
}
