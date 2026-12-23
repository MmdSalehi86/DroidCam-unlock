package com.dev47apps.obsdroidcam;

import android.media.AudioRecord;
import android.media.audiofx.AutomaticGainControl;
import java.io.IOException;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.テQ㞿ø㐵TㆧnᾨÌᥗp㗖u㤄W㵮õⲓeᅭUᲲÈᖜÉ㗣ÚⶉzἈû㣭yㆹÅ㑘ÃᕫÄ㭋ïኘÝ㛉hᐳô㫦KㄔÏ, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2033QTnpuWeUzyhK {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public EcrQTnpuWeUzy f22337EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public AutomaticGainControl f22338RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public AudioRecord f22339ixm;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public byte[] f22342qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static int[] f22336puWeUzyhK = {0, 1, 5, 7};

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static int f22335lCixm = 1;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static int f22334fZsNJMl = 2;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public boolean f22340zyhKqkFVOX = false;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final ArrayBlockingQueue f22343oBRSAaY = new ArrayBlockingQueue(4);

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final ArrayBlockingQueue f22341jtfZsNJMlC = new ArrayBlockingQueue(4);

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.テQ㞿ø㐵TㆧnᾨÌᥗp㗖u㤄W㵮õⲓeᅭUᲲÈᖜÉ㗣ÚⶉzἈû㣭yㆹÅ㑘ÃᕫÄ㭋ïኘÝ㛉hᐳô㫦KㄔÏ$ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: invalid class name */
    public class EcrQTnpuWeUzy extends Thread {
        public EcrQTnpuWeUzy() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            UB.m18949jtfZsNJMlC("audio record started: " + C2033QTnpuWeUzyhK.this.f22339ixm.getRecordingState());
            loop0: while (true) {
                byte[] bArr = null;
                int i = 0;
                while (true) {
                    if (C2033QTnpuWeUzyhK.this.f22339ixm.getRecordingState() != 3) {
                        break loop0;
                    }
                    if (bArr == null) {
                        try {
                            bArr = (byte[]) C2033QTnpuWeUzyhK.this.f22343oBRSAaY.poll(64L, TimeUnit.MILLISECONDS);
                        } catch (Exception unused) {
                        }
                    } else {
                        int i2 = C2033QTnpuWeUzyhK.this.f22339ixm.read(bArr, i, bArr.length - i);
                        if (i2 < 0) {
                            UB.m18950qkFVOXoBRSAaY("ar read error: " + i2);
                            break loop0;
                        }
                        i += i2;
                        if (i == bArr.length) {
                            break;
                        }
                    }
                }
                C2033QTnpuWeUzyhK.this.f22341jtfZsNJMlC.offer(bArr);
            }
            UB.m18949jtfZsNJMlC("audio record end");
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static boolean m24483zyhKqkFVOX(int i) {
        return i == 0 || i == 7;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static int m24484jtfZsNJMlC(int i, int i2, int i3, boolean z) {
        C2033QTnpuWeUzyhK c2033QTnpuWeUzyhK = new C2033QTnpuWeUzyhK();
        UB.m18943fZsNJMl(String.format("audio test: source %d %dHz %dch", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)));
        if (z && !AutomaticGainControl.isAvailable()) {
            return f22335lCixm;
        }
        try {
            c2033QTnpuWeUzyhK.m24487DjtfZs(i, i2, i3, z);
            return 0;
        } catch (Exception e) {
            UB.m18950qkFVOXoBRSAaY(e.toString());
            return f22334fZsNJMl;
        } finally {
            c2033QTnpuWeUzyhK.m24486EcrQTnpuWeUzy();
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public void m24486EcrQTnpuWeUzy() {
        m24488RSAaYb();
        AudioRecord audioRecord = this.f22339ixm;
        if (audioRecord != null) {
            audioRecord.release();
            this.f22339ixm = null;
        }
        AutomaticGainControl automaticGainControl = this.f22338RSAaYb;
        if (automaticGainControl != null) {
            automaticGainControl.release();
            this.f22338RSAaYb = null;
        }
        this.f22341jtfZsNJMlC.clear();
        this.f22343oBRSAaY.clear();
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public void m24487DjtfZs(int i, int i2, int i3, boolean z) throws Exception {
        if (this.f22339ixm != null) {
            UB.m18950qkFVOXoBRSAaY("warning: audio recorder exists on init");
            m24486EcrQTnpuWeUzy();
        }
        UB.m18943fZsNJMl(String.format("audio: %dch %dHz source %d", Integer.valueOf(i3), Integer.valueOf(i2), Integer.valueOf(i)));
        int[] iArr = {12, 16};
        for (int i4 = 0; i4 < 2; i4++) {
            int i5 = iArr[i4];
            if (i3 != 1 || i5 != 12) {
                AudioRecord audioRecord = new AudioRecord(i, i2, i5, 2, AudioRecord.getMinBufferSize(i2, i5, 2) * 2);
                this.f22339ixm = audioRecord;
                if (audioRecord.getState() == 1) {
                    break;
                } else {
                    this.f22339ixm.release();
                }
            }
        }
        if (this.f22339ixm.getState() != 1) {
            m24486EcrQTnpuWeUzy();
            throw new Exception("Audio recorder did not init");
        }
        int iM24489fZsNJMl = m24489fZsNJMl() * 2048;
        this.f22341jtfZsNJMlC.clear();
        this.f22343oBRSAaY.clear();
        this.f22343oBRSAaY.add(new byte[iM24489fZsNJMl]);
        this.f22343oBRSAaY.add(new byte[iM24489fZsNJMl]);
        this.f22343oBRSAaY.add(new byte[iM24489fZsNJMl]);
        this.f22343oBRSAaY.add(new byte[iM24489fZsNJMl]);
        this.f22342qkFVOXoBRSAaY = new byte[iM24489fZsNJMl];
        for (int i6 = 0; i6 < iM24489fZsNJMl; i6++) {
            this.f22342qkFVOXoBRSAaY[i6] = 0;
        }
        if (AutomaticGainControl.isAvailable()) {
            try {
                AutomaticGainControl automaticGainControlCreate = AutomaticGainControl.create(this.f22339ixm.getAudioSessionId());
                this.f22338RSAaYb = automaticGainControlCreate;
                automaticGainControlCreate.setEnabled(z);
            } catch (Exception e) {
                UB.m18950qkFVOXoBRSAaY("AGC Failed");
                UB.m18950qkFVOXoBRSAaY(e.toString());
            }
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public void m24488RSAaYb() {
        this.f22340zyhKqkFVOX = false;
        m24495oBRSAaY();
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public int m24489fZsNJMl() {
        return this.f22339ixm.getChannelCount();
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public void m24490RSAaYbLdHgwGP(byte[] bArr) {
        this.f22343oBRSAaY.offer(bArr);
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public boolean m24491qkFVOXoB() {
        EcrQTnpuWeUzy ecrQTnpuWeUzy;
        AudioRecord audioRecord = this.f22339ixm;
        return audioRecord == null || audioRecord.getRecordingState() != 3 || (ecrQTnpuWeUzy = this.f22337EcrQTnpuWeUzy) == null || !ecrQTnpuWeUzy.isAlive();
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public boolean m24492ixm() {
        AudioRecord audioRecord;
        if (this.f22337EcrQTnpuWeUzy != null || (audioRecord = this.f22339ixm) == null || audioRecord.getRecordingState() != 1) {
            UB.m18950qkFVOXoBRSAaY("trying to double-start audio !");
            return false;
        }
        this.f22337EcrQTnpuWeUzy = new EcrQTnpuWeUzy();
        try {
            this.f22339ixm.startRecording();
            this.f22337EcrQTnpuWeUzy.start();
            if (this.f22338RSAaYb != null) {
                UB.m18943fZsNJMl("AGC: " + this.f22338RSAaYb.getEnabled());
            }
            this.f22340zyhKqkFVOX = false;
            return true;
        } catch (Exception e) {
            UB.m18950qkFVOXoBRSAaY(e.toString());
            return false;
        }
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public int m24493YbLdHgwGPDjtfZsN() {
        return this.f22339ixm.getSampleRate();
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public byte[] m24494zyhKq() throws InterruptedException, IOException {
        if (this.f22340zyhKqkFVOX) {
            Thread.sleep(100L);
            return null;
        }
        if (m24491qkFVOXoB()) {
            throw new IOException();
        }
        return (byte[]) this.f22341jtfZsNJMlC.poll(16L, TimeUnit.MILLISECONDS);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void m24495oBRSAaY() {
        EcrQTnpuWeUzy ecrQTnpuWeUzy = this.f22337EcrQTnpuWeUzy;
        if (ecrQTnpuWeUzy != null) {
            try {
                ecrQTnpuWeUzy.interrupt();
                this.f22337EcrQTnpuWeUzy.join(50L);
            } catch (InterruptedException unused) {
            }
            this.f22337EcrQTnpuWeUzy = null;
        }
        AudioRecord audioRecord = this.f22339ixm;
        if (audioRecord != null) {
            try {
                audioRecord.stop();
            } catch (Exception e) {
                UB.m18950qkFVOXoBRSAaY(e.toString());
            }
        }
    }
}
