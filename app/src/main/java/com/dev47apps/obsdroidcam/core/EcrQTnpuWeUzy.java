package com.dev47apps.obsdroidcam.core;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.ParcelFileDescriptor;
import android.view.Surface;
import com.dev47apps.obsdroidcam.C1818ZsNJM;
import com.dev47apps.obsdroidcam.C2033QTnpuWeUzyhK;
import com.dev47apps.obsdroidcam.UB;
import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.nio.ByteBuffer;
import java.util.Locale;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.core.ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public class EcrQTnpuWeUzy extends jtfZsNJMlC {

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public MediaCodec f18605zyhKq;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final C2033QTnpuWeUzyhK f18604qkFVOXoB = new C2033QTnpuWeUzyhK();

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public zyhKqkFVOX f18603RSAaYbLdHgwGP = null;

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final MediaCodec.BufferInfo f18602EcrQTnpuWeU = new MediaCodec.BufferInfo();

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public long f18606zyhKqkFVOX = 0;

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.core.ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public class zyhKqkFVOX extends Thread {
        public zyhKqkFVOX() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            FileOutputStream fileOutputStream;
            FileDescriptor fileDescriptor;
            ParcelFileDescriptor parcelFileDescriptor;
            long j;
            Object obj;
            try {
                Socket socket = EcrQTnpuWeUzy.this.f18671EcrQTnpuWeUzy;
                if (socket != null) {
                    ParcelFileDescriptor parcelFileDescriptorFromSocket = ParcelFileDescriptor.fromSocket(socket);
                    FileDescriptor fileDescriptor2 = parcelFileDescriptorFromSocket.getFileDescriptor();
                    EcrQTnpuWeUzy ecrQTnpuWeUzy = EcrQTnpuWeUzy.this;
                    ecrQTnpuWeUzy.f18673ixm = ecrQTnpuWeUzy.f18671EcrQTnpuWeUzy.getInputStream();
                    fileOutputStream = null;
                    fileDescriptor = fileDescriptor2;
                    parcelFileDescriptor = parcelFileDescriptorFromSocket;
                } else {
                    FileOutputStream fileOutputStream2 = new FileOutputStream("/dev/null");
                    FileDescriptor fd = fileOutputStream2.getFD();
                    EcrQTnpuWeUzy.this.f18673ixm = null;
                    fileOutputStream = fileOutputStream2;
                    fileDescriptor = fd;
                    parcelFileDescriptor = null;
                }
                try {
                    EcrQTnpuWeUzy.this.f18605zyhKq.start();
                    EcrQTnpuWeUzy.this.f18676jtfZsNJMlC = jtfZsNJMlC.f18670YbLdHgwGPDjtfZsN;
                    loop0: while (true) {
                        int iDequeueInputBuffer = -1;
                        while (true) {
                            if (EcrQTnpuWeUzy.this.f18676jtfZsNJMlC != jtfZsNJMlC.f18670YbLdHgwGPDjtfZsN) {
                                parcelFileDescriptor = parcelFileDescriptor;
                                break loop0;
                            }
                            try {
                                int iDequeueOutputBuffer = EcrQTnpuWeUzy.this.f18605zyhKq.dequeueOutputBuffer(EcrQTnpuWeUzy.this.f18602EcrQTnpuWeU, 0L);
                                if (iDequeueOutputBuffer >= 0) {
                                    try {
                                        EcrQTnpuWeUzy ecrQTnpuWeUzy2 = EcrQTnpuWeUzy.this;
                                        ecrQTnpuWeUzy2.f18678oBRSAaY = ecrQTnpuWeUzy2.f18605zyhKq.getOutputBuffer(iDequeueOutputBuffer);
                                        EcrQTnpuWeUzy ecrQTnpuWeUzy3 = EcrQTnpuWeUzy.this;
                                        MediaCodec.BufferInfo bufferInfo = ecrQTnpuWeUzy3.f18602EcrQTnpuWeU;
                                        if ((bufferInfo.flags & 2) != 0) {
                                            j = -1;
                                        } else {
                                            long j2 = bufferInfo.presentationTimeUs;
                                            long j3 = j2 - ecrQTnpuWeUzy3.f18606zyhKqkFVOX;
                                            if (j3 > 0) {
                                                ecrQTnpuWeUzy3.f18606zyhKqkFVOX = j3 + j2;
                                            }
                                            j = j2;
                                        }
                                        try {
                                            ecrQTnpuWeUzy3.f18672RSAaYb.mo23110zyhKqkFVOX(fileDescriptor, ecrQTnpuWeUzy3.f18678oBRSAaY, j, bufferInfo.size);
                                            EcrQTnpuWeUzy.this.f18671EcrQTnpuWeUzy.getOutputStream().flush();
                                        } catch (Exception e) {
                                            UB.m18950qkFVOXoBRSAaY("write error (audio):");
                                            UB.m18950qkFVOXoBRSAaY(e.toString());
                                            EcrQTnpuWeUzy.this.f18675zyhKqkFVOX.sendEmptyMessage(2);
                                        }
                                        try {
                                            EcrQTnpuWeUzy.this.f18605zyhKq.releaseOutputBuffer(iDequeueOutputBuffer, false);
                                        } catch (Exception unused) {
                                        }
                                        if ((EcrQTnpuWeUzy.this.f18602EcrQTnpuWeU.flags & 4) != 0) {
                                            UB.m18949jtfZsNJMlC("Audio EOS");
                                            EcrQTnpuWeUzy.this.f18675zyhKqkFVOX.sendEmptyMessage(2);
                                            EcrQTnpuWeUzy.this.f18675zyhKqkFVOX.sendEmptyMessageDelayed(4, 400L);
                                            break loop0;
                                        }
                                        parcelFileDescriptor = parcelFileDescriptor;
                                    } catch (Exception e2) {
                                        parcelFileDescriptor = parcelFileDescriptor;
                                        UB.m18950qkFVOXoBRSAaY("audio encoder: failed to get buffer");
                                        UB.m18950qkFVOXoBRSAaY(e2.toString());
                                    }
                                } else {
                                    parcelFileDescriptor = parcelFileDescriptor;
                                    if (iDequeueOutputBuffer != -2) {
                                        if (iDequeueInputBuffer < 0) {
                                            try {
                                                iDequeueInputBuffer = EcrQTnpuWeUzy.this.f18605zyhKq.dequeueInputBuffer(0L);
                                                if (iDequeueInputBuffer < 0) {
                                                }
                                            } catch (Exception e3) {
                                                UB.m18950qkFVOXoBRSAaY(e3.toString());
                                            }
                                        }
                                        try {
                                            byte[] bArrM24494zyhKq = EcrQTnpuWeUzy.this.f18604qkFVOXoB.m24494zyhKq();
                                            if (bArrM24494zyhKq != null) {
                                                try {
                                                    EcrQTnpuWeUzy ecrQTnpuWeUzy4 = EcrQTnpuWeUzy.this;
                                                    ecrQTnpuWeUzy4.f18678oBRSAaY = ecrQTnpuWeUzy4.f18605zyhKq.getInputBuffer(iDequeueInputBuffer);
                                                    obj = null;
                                                } catch (Exception e4) {
                                                    UB.m18950qkFVOXoBRSAaY("audio encoder: failed to get input buffer");
                                                    UB.m18950qkFVOXoBRSAaY(e4.toString());
                                                    obj = null;
                                                    EcrQTnpuWeUzy.this.f18678oBRSAaY = null;
                                                }
                                                ByteBuffer byteBuffer = EcrQTnpuWeUzy.this.f18678oBRSAaY;
                                                if (byteBuffer != null) {
                                                    byteBuffer.clear();
                                                    EcrQTnpuWeUzy ecrQTnpuWeUzy5 = EcrQTnpuWeUzy.this;
                                                    ecrQTnpuWeUzy5.f18678oBRSAaY.put(ecrQTnpuWeUzy5.f18677qkFVOXoBRSAaY ? ecrQTnpuWeUzy5.f18604qkFVOXoB.f22342qkFVOXoBRSAaY : bArrM24494zyhKq);
                                                    EcrQTnpuWeUzy.this.f18604qkFVOXoB.m24490RSAaYbLdHgwGP(bArrM24494zyhKq);
                                                    try {
                                                        EcrQTnpuWeUzy.this.f18605zyhKq.queueInputBuffer(iDequeueInputBuffer, 0, bArrM24494zyhKq.length, EcrQTnpuWeUzy.this.f18606zyhKqkFVOX, 0);
                                                        break;
                                                    } catch (Exception e5) {
                                                        UB.m18950qkFVOXoBRSAaY(e5.toString());
                                                        break;
                                                    }
                                                }
                                                UB.m18950qkFVOXoBRSAaY("got a null input buffer (audio encoder)");
                                                EcrQTnpuWeUzy.this.f18604qkFVOXoB.m24490RSAaYbLdHgwGP(bArrM24494zyhKq);
                                                break;
                                            }
                                            Thread.yield();
                                            parcelFileDescriptor = parcelFileDescriptor;
                                        } catch (IOException unused2) {
                                            int i = iDequeueInputBuffer;
                                            obj = null;
                                            UB.m18950qkFVOXoBRSAaY("audio recorder failed (read) -- ending stream");
                                            EcrQTnpuWeUzy.this.f18605zyhKq.queueInputBuffer(i, 0, 0, EcrQTnpuWeUzy.this.f18606zyhKqkFVOX, 4);
                                            try {
                                                Thread.sleep(4L);
                                            } catch (Exception unused3) {
                                            }
                                        } catch (InterruptedException | Exception unused4) {
                                        } catch (Exception e6) {
                                            UB.m18950qkFVOXoBRSAaY("null ar mHandler");
                                            UB.m18950qkFVOXoBRSAaY(e6.toString());
                                        }
                                    }
                                    parcelFileDescriptor = parcelFileDescriptor;
                                }
                            } catch (Exception e7) {
                                parcelFileDescriptor = parcelFileDescriptor;
                                UB.m18950qkFVOXoBRSAaY("audio encoder: failed to get buffer info");
                                UB.m18950qkFVOXoBRSAaY(e7.toString());
                            }
                        }
                        parcelFileDescriptor = parcelFileDescriptor;
                    }
                } catch (Exception e8) {
                    UB.m18950qkFVOXoBRSAaY("audio encoder failed to start:");
                    UB.m18950qkFVOXoBRSAaY(e8.toString());
                }
                UB.m18949jtfZsNJMlC("audio stream starting");
                UB.m18949jtfZsNJMlC("audio encoder stopping");
                try {
                    EcrQTnpuWeUzy.this.f18605zyhKq.stop();
                } catch (Exception e9) {
                    UB.m18950qkFVOXoBRSAaY(e9.toString());
                }
                try {
                    EcrQTnpuWeUzy.this.f18605zyhKq.release();
                } catch (Exception e10) {
                    UB.m18950qkFVOXoBRSAaY(e10.toString());
                }
                UB.m18949jtfZsNJMlC("audio encoder end");
                if (parcelFileDescriptor != null) {
                    try {
                        parcelFileDescriptor.close();
                    } catch (Exception unused5) {
                    }
                }
                if (fileOutputStream != null) {
                    try {
                        fileOutputStream.close();
                    } catch (Exception unused6) {
                    }
                }
                UB.m18949jtfZsNJMlC("audio stream end");
            } catch (Exception e11) {
                UB.m18950qkFVOXoBRSAaY("error getting write fd (audio)");
                UB.m18950qkFVOXoBRSAaY(e11.toString());
                EcrQTnpuWeUzy.this.f18675zyhKqkFVOX.sendEmptyMessage(4);
            }
        }
    }

    @Override // com.dev47apps.obsdroidcam.core.jtfZsNJMlC
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public void mo19799EcrQTnpuWeUzy() {
        this.f18604qkFVOXoB.m24488RSAaYb();
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public void m19800RSAaYb(qkFVOXoBRSAaY.zyhKqkFVOX zyhkqkfvox) {
        int i = zyhkqkfvox.f18728zyhKqkFVOX;
        UB.m18943fZsNJMl(String.format(Locale.US, "audio: %d kbps", Integer.valueOf(i)));
        try {
            this.f18605zyhKq = MediaCodec.createEncoderByType("audio/mp4a-latm");
            this.f18604qkFVOXoB.m24487DjtfZs(zyhkqkfvox.f18727ixm, zyhkqkfvox.f18725EcrQTnpuWeUzy, zyhkqkfvox.f18726RSAaYb, zyhkqkfvox.f18729oBRSAaY);
            MediaFormat mediaFormat = new MediaFormat();
            mediaFormat.setString("mime", "audio/mp4a-latm");
            mediaFormat.setInteger("aac-profile", 2);
            mediaFormat.setInteger("sample-rate", this.f18604qkFVOXoB.m24493YbLdHgwGPDjtfZsN());
            mediaFormat.setInteger("channel-count", this.f18604qkFVOXoB.m24489fZsNJMl());
            mediaFormat.setInteger("bitrate", i * 1000);
            mediaFormat.setInteger("max-input-size", 0);
            try {
                this.f18605zyhKq.configure(mediaFormat, (Surface) null, (MediaCrypto) null, 1);
                this.f18672RSAaYb = new C1818ZsNJM("AAC");
                this.f18603RSAaYbLdHgwGP = new zyhKqkFVOX();
                UB.m18949jtfZsNJMlC("audio encoder ready");
                this.f18676jtfZsNJMlC = jtfZsNJMlC.f18668fZsNJMl;
            } catch (Exception e) {
                this.f18605zyhKq.release();
                this.f18605zyhKq = null;
                throw new Exception("error configuring audio encoder", e);
            }
        } catch (Exception e2) {
            throw new Exception("audio encoder create failed", e2);
        }
    }

    @Override // com.dev47apps.obsdroidcam.core.jtfZsNJMlC
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public void mo19793zyhKqkFVOX() {
        this.f18676jtfZsNJMlC = jtfZsNJMlC.f18667DjtfZs;
        this.f18604qkFVOXoB.m24486EcrQTnpuWeUzy();
        zyhKqkFVOX zyhkqkfvox = this.f18603RSAaYbLdHgwGP;
        if (zyhkqkfvox != null) {
            boolean zIsAlive = zyhkqkfvox.isAlive();
            this.f18603RSAaYbLdHgwGP.interrupt();
            try {
                this.f18603RSAaYbLdHgwGP.join(64L);
            } catch (Exception unused) {
            }
            this.f18603RSAaYbLdHgwGP = null;
            if (zIsAlive) {
                UB.m18950qkFVOXoBRSAaY("warn [audio] did not stop clean");
                try {
                    this.f18605zyhKq.stop();
                } catch (Exception e) {
                    UB.m18950qkFVOXoBRSAaY(e.toString());
                }
                try {
                    this.f18605zyhKq.release();
                } catch (Exception e2) {
                    UB.m18950qkFVOXoBRSAaY(e2.toString());
                }
            }
        }
        super.mo19793zyhKqkFVOX();
        Socket socket = this.f18671EcrQTnpuWeUzy;
        if (socket != null) {
            Server.m19778oBRSAaY(socket);
            this.f18671EcrQTnpuWeUzy = null;
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public int m19801oBRSAaY(Socket socket, Handler handler, long j) {
        if (!this.f18604qkFVOXoB.m24492ixm() || this.f18604qkFVOXoB.m24491qkFVOXoB()) {
            return 0;
        }
        this.f18675zyhKqkFVOX = handler;
        this.f18671EcrQTnpuWeUzy = socket;
        if (j <= 0) {
            j = 0;
        }
        this.f18606zyhKqkFVOX = j;
        this.f18603RSAaYbLdHgwGP.start();
        return 1;
    }
}
