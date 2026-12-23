package androidx.profileinstaller;

import android.content.res.AssetManager;
import android.os.Build;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public class DeviceProfileWriter {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Executor f13782EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public DexProfileData[] f13784fZsNJMl;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final ProfileInstaller.DiagnosticsCallback f13786ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final String f13787puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final AssetManager f13788zyhKqkFVOX;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public byte[] f13789YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final String f13790jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final String f13791qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final File f13792oBRSAaY;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public boolean f13785lCixm = false;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final byte[] f13783RSAaYb = m13607RSAaYb();

    public DeviceProfileWriter(AssetManager assetManager, Executor executor, ProfileInstaller.DiagnosticsCallback diagnosticsCallback, String str, String str2, String str3, File file) {
        this.f13788zyhKqkFVOX = assetManager;
        this.f13782EcrQTnpuWeUzy = executor;
        this.f13786ixm = diagnosticsCallback;
        this.f13790jtfZsNJMlC = str;
        this.f13791qkFVOXoBRSAaY = str2;
        this.f13787puWeUzyhK = str3;
        this.f13792oBRSAaY = file;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static byte[] m13607RSAaYb() {
        int i = Build.VERSION.SDK_INT;
        if (i < 24 || i > 34) {
            return null;
        }
        switch (i) {
            case 24:
            case 25:
                return ProfileVersion.f13830oBRSAaY;
            case 26:
                return ProfileVersion.f13825RSAaYb;
            case 27:
                return ProfileVersion.f13826ixm;
            case 28:
            case 29:
            case 30:
                return ProfileVersion.f13824EcrQTnpuWeUzy;
            case 31:
            case 32:
            case 33:
            case 34:
                return ProfileVersion.f13827zyhKqkFVOX;
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static boolean m13608fZsNJMl() {
        int i = Build.VERSION.SDK_INT;
        if (i < 24 || i > 34) {
            return false;
        }
        if (i != 24 && i != 25) {
            switch (i) {
                case 31:
                case 32:
                case 33:
                case 34:
                    break;
                default:
                    return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final DeviceProfileWriter m13610EcrQTnpuWeUzy(DexProfileData[] dexProfileDataArr, byte[] bArr) {
        try {
            InputStream inputStreamM13618qkFVOXoBRSAaY = m13618qkFVOXoBRSAaY(this.f13788zyhKqkFVOX, this.f13787puWeUzyhK);
            if (inputStreamM13618qkFVOXoBRSAaY == null) {
                if (inputStreamM13618qkFVOXoBRSAaY != null) {
                    inputStreamM13618qkFVOXoBRSAaY.close();
                }
                return null;
            }
            try {
                this.f13784fZsNJMl = ProfileTranscoder.m13701zyhKqkFVOX(inputStreamM13618qkFVOXoBRSAaY, ProfileTranscoder.m13684RSAaYbLdHgwGP(inputStreamM13618qkFVOXoBRSAaY, ProfileTranscoder.f13812EcrQTnpuWeUzy), bArr, dexProfileDataArr);
                inputStreamM13618qkFVOXoBRSAaY.close();
                return this;
            } catch (Throwable th) {
                try {
                    inputStreamM13618qkFVOXoBRSAaY.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (FileNotFoundException e) {
            this.f13786ixm.mo13641EcrQTnpuWeUzy(9, e);
        } catch (IOException e2) {
            this.f13786ixm.mo13641EcrQTnpuWeUzy(7, e2);
        } catch (IllegalStateException e3) {
            this.f13784fZsNJMl = null;
            this.f13786ixm.mo13641EcrQTnpuWeUzy(8, e3);
        }
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public DeviceProfileWriter m13611DjtfZs() {
        DexProfileData[] dexProfileDataArr = this.f13784fZsNJMl;
        byte[] bArr = this.f13783RSAaYb;
        if (dexProfileDataArr != null && bArr != null) {
            m13614ixm();
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    ProfileTranscoder.m13677zyhKqkFVO(byteArrayOutputStream, bArr);
                    if (!ProfileTranscoder.m13675RSAaY(byteArrayOutputStream, bArr, dexProfileDataArr)) {
                        this.f13786ixm.mo13641EcrQTnpuWeUzy(5, null);
                        this.f13784fZsNJMl = null;
                        byteArrayOutputStream.close();
                        return this;
                    }
                    this.f13789YbLdHgwGPDjtfZsN = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.close();
                    this.f13784fZsNJMl = null;
                } catch (Throwable th) {
                    try {
                        byteArrayOutputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (IOException e) {
                this.f13786ixm.mo13641EcrQTnpuWeUzy(7, e);
            } catch (IllegalStateException e2) {
                this.f13786ixm.mo13641EcrQTnpuWeUzy(8, e2);
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final DexProfileData[] m13612lCixm(InputStream inputStream) {
        try {
            try {
                try {
                    DexProfileData[] dexProfileDataArrM13681sNJMlCixm = ProfileTranscoder.m13681sNJMlCixm(inputStream, ProfileTranscoder.m13684RSAaYbLdHgwGP(inputStream, ProfileTranscoder.f13813zyhKqkFVOX), this.f13790jtfZsNJMlC);
                    try {
                        inputStream.close();
                        return dexProfileDataArrM13681sNJMlCixm;
                    } catch (IOException e) {
                        this.f13786ixm.mo13641EcrQTnpuWeUzy(7, e);
                        return dexProfileDataArrM13681sNJMlCixm;
                    }
                } catch (IllegalStateException e2) {
                    this.f13786ixm.mo13641EcrQTnpuWeUzy(8, e2);
                    try {
                        inputStream.close();
                    } catch (IOException e3) {
                        this.f13786ixm.mo13641EcrQTnpuWeUzy(7, e3);
                    }
                    return null;
                }
            } catch (IOException e4) {
                this.f13786ixm.mo13641EcrQTnpuWeUzy(7, e4);
                inputStream.close();
                return null;
            }
        } catch (Throwable th) {
            try {
                inputStream.close();
            } catch (IOException e5) {
                this.f13786ixm.mo13641EcrQTnpuWeUzy(7, e5);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public boolean m13613qkFVOXoB() {
        byte[] bArr = this.f13789YbLdHgwGPDjtfZsN;
        if (bArr == null) {
            return false;
        }
        m13614ixm();
        try {
            try {
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(this.f13792oBRSAaY);
                    try {
                        Encoding.m13621DjtfZs(byteArrayInputStream, fileOutputStream);
                        m13616YbLdHgwGPDjtfZsN(1, null);
                        fileOutputStream.close();
                        byteArrayInputStream.close();
                        this.f13789YbLdHgwGPDjtfZsN = null;
                        this.f13784fZsNJMl = null;
                        return true;
                    } catch (Throwable th) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    try {
                        byteArrayInputStream.close();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                    throw th3;
                }
            } catch (Throwable th5) {
                this.f13789YbLdHgwGPDjtfZsN = null;
                this.f13784fZsNJMl = null;
                throw th5;
            }
        } catch (FileNotFoundException e) {
            m13616YbLdHgwGPDjtfZsN(6, e);
            this.f13789YbLdHgwGPDjtfZsN = null;
            this.f13784fZsNJMl = null;
            return false;
        } catch (IOException e2) {
            m13616YbLdHgwGPDjtfZsN(7, e2);
            this.f13789YbLdHgwGPDjtfZsN = null;
            this.f13784fZsNJMl = null;
            return false;
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m13614ixm() {
        if (!this.f13785lCixm) {
            throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
        }
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public DeviceProfileWriter m13615puWeUzyhK() {
        DeviceProfileWriter deviceProfileWriterM13610EcrQTnpuWeUzy;
        m13614ixm();
        if (this.f13783RSAaYb != null) {
            InputStream inputStreamM13617jtfZsNJMlC = m13617jtfZsNJMlC(this.f13788zyhKqkFVOX);
            if (inputStreamM13617jtfZsNJMlC != null) {
                this.f13784fZsNJMl = m13612lCixm(inputStreamM13617jtfZsNJMlC);
            }
            DexProfileData[] dexProfileDataArr = this.f13784fZsNJMl;
            if (dexProfileDataArr != null && m13608fZsNJMl() && (deviceProfileWriterM13610EcrQTnpuWeUzy = m13610EcrQTnpuWeUzy(dexProfileDataArr, this.f13783RSAaYb)) != null) {
                return deviceProfileWriterM13610EcrQTnpuWeUzy;
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final void m13616YbLdHgwGPDjtfZsN(final int i, final Object obj) {
        this.f13782EcrQTnpuWeUzy.execute(new Runnable() { // from class: com.dev47apps.obsdroidcam.ᦁj㜈Çᅔtᱮâ㧞Û㠪fὧÁᶞàᡃZᘋèᓨÙ㛿sᗆN㫼J㾟Àトð㡎MṖé㫆ú㲕l
            @Override // java.lang.Runnable
            public final void run() {
                this.f21422hKqkFVOX.f13786ixm.mo13641EcrQTnpuWeUzy(i, obj);
            }
        });
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final InputStream m13617jtfZsNJMlC(AssetManager assetManager) {
        try {
            return m13618qkFVOXoBRSAaY(assetManager, this.f13791qkFVOXoBRSAaY);
        } catch (FileNotFoundException e) {
            this.f13786ixm.mo13641EcrQTnpuWeUzy(6, e);
            return null;
        } catch (IOException e2) {
            this.f13786ixm.mo13641EcrQTnpuWeUzy(7, e2);
            return null;
        }
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final InputStream m13618qkFVOXoBRSAaY(AssetManager assetManager, String str) {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (FileNotFoundException e) {
            String message = e.getMessage();
            if (message != null && message.contains("compressed")) {
                this.f13786ixm.mo13642zyhKqkFVOX(5, null);
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public boolean m13619oBRSAaY() {
        if (this.f13783RSAaYb == null) {
            m13616YbLdHgwGPDjtfZsN(3, Integer.valueOf(Build.VERSION.SDK_INT));
            return false;
        }
        if (!this.f13792oBRSAaY.exists()) {
            try {
                this.f13792oBRSAaY.createNewFile();
            } catch (IOException unused) {
                m13616YbLdHgwGPDjtfZsN(4, null);
                return false;
            }
        } else if (!this.f13792oBRSAaY.canWrite()) {
            m13616YbLdHgwGPDjtfZsN(4, null);
            return false;
        }
        this.f13785lCixm = true;
        return true;
    }
}
