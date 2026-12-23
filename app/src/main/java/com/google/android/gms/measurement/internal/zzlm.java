package com.google.android.gms.measurement.internal;

import com.applovin.shadow.okio.Segment;
import com.google.android.gms.common.internal.Preconditions;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: loaded from: classes2.dex */
final class zzlm implements Runnable {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final zzlk f48510VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final String f48511RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final byte[] f48512EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final Map f48513LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final /* synthetic */ zzln f48514jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final URL f48515hKqkFVOX;

    public zzlm(zzln zzlnVar, String str, URL url, byte[] bArr, Map map, zzlk zzlkVar) {
        Objects.requireNonNull(zzlnVar);
        this.f48514jtfZsNJMlC = zzlnVar;
        Preconditions.m28491qkFVOXoBRSAaY(str);
        Preconditions.m28484qkFVOXoB(url);
        Preconditions.m28484qkFVOXoB(zzlkVar);
        this.f48515hKqkFVOX = url;
        this.f48512EcrQTnpuWeUz = bArr;
        this.f48510VOXoBRSAa = zzlkVar;
        this.f48511RSAaY = str;
        this.f48513LdHgwGPDjtfZsNJM = map;
    }

    /* JADX WARN: Code duplicated, block: B:77:0x0151  */
    /* JADX WARN: Code duplicated, block: B:87:0x0179  */
    /* JADX WARN: Code duplicated, block: B:90:0x0135 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:96:0x015d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [com.google.android.gms.measurement.internal.zzlm] */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r6v3 */
    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        HttpURLConnection httpURLConnection;
        OutputStream outputStream;
        OutputStream outputStream2;
        ?? r6;
        OutputStream outputStream3;
        ?? r7;
        OutputStream outputStream4;
        InputStream inputStream;
        zzln zzlnVar = this.f48514jtfZsNJMlC;
        zzlnVar.mo45114qkFVOXoBRSAaY();
        int i = 0;
        try {
            URL url = this.f48515hKqkFVOX;
            int i2 = com.google.android.gms.internal.measurement.zzcj.f46252zyhKqkFVOX;
            URLConnection uRLConnectionOpenConnection = url.openConnection();
            if (!(uRLConnectionOpenConnection instanceof HttpURLConnection)) {
                throw new IOException("Failed to obtain HTTP connection");
            }
            httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
            httpURLConnection.setDefaultUseCaches(false);
            zzib zzibVar = zzlnVar.f48345zyhKqkFVOX;
            zzibVar.m45141sNJMlCixm();
            httpURLConnection.setConnectTimeout(60000);
            zzibVar.m45141sNJMlCixm();
            httpURLConnection.setReadTimeout(61000);
            httpURLConnection.setInstanceFollowRedirects(false);
            ?? r5 = 1;
            httpURLConnection.setDoInput(true);
            try {
                try {
                    Map map = this.f48513LdHgwGPDjtfZsNJM;
                    if (map != null) {
                        for (Map.Entry entry : map.entrySet()) {
                            httpURLConnection.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
                        }
                    }
                    byte[] bArr = this.f48512EcrQTnpuWeUz;
                    if (bArr != null) {
                        try {
                            zzibVar.mo45146ixm();
                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                            gZIPOutputStream.write(bArr);
                            gZIPOutputStream.close();
                            byteArrayOutputStream.close();
                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                            zzgr zzgrVarM44922sNJMlCixm = this.f48514jtfZsNJMlC.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44922sNJMlCixm();
                            int length = byteArray.length;
                            zzgrVarM44922sNJMlCixm.m44908EcrQTnpuWeUzy("Uploading data. size", Integer.valueOf(length));
                            httpURLConnection.setDoOutput(true);
                            httpURLConnection.addRequestProperty("Content-Encoding", "gzip");
                            httpURLConnection.setFixedLengthStreamingMode(length);
                            httpURLConnection.connect();
                            OutputStream outputStream5 = httpURLConnection.getOutputStream();
                            try {
                                outputStream5.write(byteArray);
                                outputStream5.close();
                                r5 = outputStream5;
                            } catch (IOException e) {
                                e = e;
                                r7 = 0;
                                outputStream4 = outputStream5;
                                if (outputStream4 != null) {
                                    try {
                                        outputStream4.close();
                                    } catch (IOException e2) {
                                        this.f48514jtfZsNJMlC.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44910ixm("Error closing HTTP compressed POST connection output stream. appId", zzgt.m44916AaYbLdHgwGPDjtfZ(this.f48511RSAaY), e2);
                                    }
                                }
                                if (httpURLConnection != null) {
                                    httpURLConnection.disconnect();
                                }
                                m45277EcrQTnpuWeUzy(i, e, null, r7);
                            } catch (Throwable th) {
                                th = th;
                                r6 = 0;
                                outputStream3 = outputStream5;
                                if (outputStream3 != null) {
                                    try {
                                        outputStream3.close();
                                    } catch (IOException e3) {
                                        this.f48514jtfZsNJMlC.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44910ixm("Error closing HTTP compressed POST connection output stream. appId", zzgt.m44916AaYbLdHgwGPDjtfZ(this.f48511RSAaY), e3);
                                    }
                                }
                                if (httpURLConnection != null) {
                                    httpURLConnection.disconnect();
                                }
                                m45277EcrQTnpuWeUzy(i, null, null, r6);
                                throw th;
                            }
                        } catch (IOException e4) {
                            this.f48514jtfZsNJMlC.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Failed to gzip post request content", e4);
                            throw e4;
                        }
                    }
                    int responseCode = httpURLConnection.getResponseCode();
                    try {
                        try {
                            Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
                            try {
                                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                                inputStream = httpURLConnection.getInputStream();
                                try {
                                    byte[] bArr2 = new byte[Segment.SHARE_MINIMUM];
                                    while (true) {
                                        int i3 = inputStream.read(bArr2);
                                        if (i3 <= 0) {
                                            byte[] byteArray2 = byteArrayOutputStream2.toByteArray();
                                            inputStream.close();
                                            httpURLConnection.disconnect();
                                            m45277EcrQTnpuWeUzy(responseCode, null, byteArray2, headerFields);
                                            return;
                                        }
                                        byteArrayOutputStream2.write(bArr2, 0, i3);
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    if (inputStream != null) {
                                        inputStream.close();
                                    }
                                    throw th;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                inputStream = null;
                            }
                        } catch (IOException e5) {
                            i = responseCode;
                            e = e5;
                            outputStream2 = null;
                            r7 = outputStream2;
                            outputStream4 = outputStream2;
                            if (outputStream4 != null) {
                                outputStream4.close();
                            }
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                            m45277EcrQTnpuWeUzy(i, e, null, r7);
                        } catch (Throwable th4) {
                            i = responseCode;
                            th = th4;
                            outputStream = null;
                            r6 = outputStream;
                            outputStream3 = outputStream;
                            if (outputStream3 != null) {
                                outputStream3.close();
                            }
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                            m45277EcrQTnpuWeUzy(i, null, null, r6);
                            throw th;
                        }
                    } catch (IOException e6) {
                        i = responseCode;
                        e = e6;
                        r7 = r5;
                        outputStream4 = null;
                        if (outputStream4 != null) {
                            outputStream4.close();
                        }
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        m45277EcrQTnpuWeUzy(i, e, null, r7);
                    } catch (Throwable th5) {
                        i = responseCode;
                        th = th5;
                        r6 = r5;
                        outputStream3 = null;
                        if (outputStream3 != null) {
                            outputStream3.close();
                        }
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        m45277EcrQTnpuWeUzy(i, null, null, r6);
                        throw th;
                    }
                } catch (IOException e7) {
                    e = e7;
                }
            } catch (Throwable th6) {
                th = th6;
            }
        } catch (IOException e8) {
            e = e8;
            httpURLConnection = null;
            outputStream2 = null;
        } catch (Throwable th7) {
            th = th7;
            httpURLConnection = null;
            outputStream = null;
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m45277EcrQTnpuWeUzy(final int i, final Exception exc, final byte[] bArr, final Map map) {
        this.f48514jtfZsNJMlC.f48345zyhKqkFVOX.mo45126EcrQTnpuWeUzy().m45109ixm(new Runnable() { // from class: com.google.android.gms.measurement.internal.zzll
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f48509hKqkFVOX.m45278zyhKqkFVOX(i, exc, bArr, map);
            }
        });
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final /* synthetic */ void m45278zyhKqkFVOX(int i, Exception exc, byte[] bArr, Map map) {
        this.f48510VOXoBRSAa.mo45119zyhKqkFVOX(this.f48511RSAaY, i, exc, bArr, map);
    }
}
