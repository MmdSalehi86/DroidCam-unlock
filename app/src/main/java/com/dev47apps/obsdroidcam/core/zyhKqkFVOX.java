package com.dev47apps.obsdroidcam.core;

import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.ParcelFileDescriptor;
import android.view.Surface;
import android.view.SurfaceView;
import com.applovin.sdk.AppLovinErrorCodes;
import com.applovin.sdk.AppLovinEventTypes;
import com.dev47apps.obsdroidcam.C1957MlCixm;
import com.dev47apps.obsdroidcam.C2588hKqkFVOX;
import com.dev47apps.obsdroidcam.R;
import com.dev47apps.obsdroidcam.UB;
import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.Socket;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.core.㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public class zyhKqkFVOX extends VideoEncoder {

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public MediaCodec f18658lCixm;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public EcrQTnpuWeUzy f18659zyhKqkFVO;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public Surface f18660ZsNJMlCixm;

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.core.㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò$ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: invalid class name */
    public class EcrQTnpuWeUzy extends Thread {

        /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
        public FileOutputStream f18661VOXoBRSAa;

        /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
        public final MediaCodec.BufferInfo f18662RSAaY;

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public ParcelFileDescriptor f18663EcrQTnpuWeUz;

        /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
        public final Bundle f18664LdHgwGPDjtfZsNJM;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public FileDescriptor f18666hKqkFVOX;

        public EcrQTnpuWeUzy() {
            this.f18662RSAaY = new MediaCodec.BufferInfo();
            this.f18664LdHgwGPDjtfZsNJM = new Bundle(1);
        }

        /* JADX WARN: Code duplicated, block: B:56:0x015a  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r16v5 */
        /* JADX WARN: Type inference failed for: r16v6 */
        /* JADX WARN: Type inference failed for: r16v7 */
        /* JADX WARN: Type inference failed for: r16v8 */
        /* JADX WARN: Type inference failed for: r8v15, types: [android.media.MediaCodec] */
        /* JADX WARN: Type inference failed for: r9v10 */
        /* JADX WARN: Type inference failed for: r9v12, types: [boolean] */
        /* JADX WARN: Type inference failed for: r9v9 */
        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            boolean z;
            int i;
            ?? r16;
            ?? r9;
            boolean z2;
            qkFVOXoBRSAaY.EcrQTnpuWeUzy ecrQTnpuWeUzy = zyhKqkFVOX.this.f18598OXoBRSAaYbL;
            int i2 = ecrQTnpuWeUzy.f18722oBRSAaY;
            int i3 = (i2 * 7) / 10;
            int i4 = ecrQTnpuWeUzy.f18717jtfZsNJMlC;
            long jNanoTime = System.nanoTime();
            int i5 = 1;
            boolean z3 = false;
            try {
                zyhKqkFVOX.this.f18672RSAaYb.mo23109EcrQTnpuWeUzy(this.f18666hKqkFVOX);
                z = false;
            } catch (Exception e) {
                zyhKqkFVOX.this.f18675zyhKqkFVOX.obtainMessage(5, R.string.e_connection, 0).sendToTarget();
                UB.m18950qkFVOXoBRSAaY("write error");
                UB.m18950qkFVOXoBRSAaY(e.toString());
                z = true;
            }
            UB.m18949jtfZsNJMlC("video stream start");
            int i6 = 0;
            while (zyhKqkFVOX.this.f18676jtfZsNJMlC == jtfZsNJMlC.f18670YbLdHgwGPDjtfZsN) {
                if (z) {
                    zyhKqkFVOX.this.f18675zyhKqkFVOX.sendEmptyMessage(2);
                    zyhKqkFVOX.this.f18675zyhKqkFVOX.sendEmptyMessageDelayed(4, 250L);
                    break;
                }
                try {
                    int iDequeueOutputBuffer = zyhKqkFVOX.this.f18658lCixm.dequeueOutputBuffer(this.f18662RSAaY, 100000L);
                    if (iDequeueOutputBuffer < 0) {
                        continue;
                    } else {
                        if ((this.f18662RSAaY.flags & 4) != 0) {
                            Object[] objArr = new Object[i5];
                            objArr[z3 ? 1 : 0] = "video eos";
                            UB.m18949jtfZsNJMlC(objArr);
                            try {
                                zyhKqkFVOX.this.f18658lCixm.releaseOutputBuffer(iDequeueOutputBuffer, z3);
                            } catch (Exception unused) {
                            }
                            zyhKqkFVOX.this.f18675zyhKqkFVOX.sendEmptyMessageDelayed(4, 250L);
                            break;
                        }
                        try {
                            zyhKqkFVOX zyhkqkfvox = zyhKqkFVOX.this;
                            zyhkqkfvox.f18678oBRSAaY = zyhkqkfvox.f18658lCixm.getOutputBuffer(iDequeueOutputBuffer);
                            MediaCodec.BufferInfo bufferInfo = this.f18662RSAaY;
                            if ((bufferInfo.flags & 2) != 0) {
                                zyhKqkFVOX.this.f18587lCixm = -1L;
                                r16 = z3 ? 1 : 0;
                                i = i6;
                            } else {
                                zyhKqkFVOX zyhkqkfvox2 = zyhKqkFVOX.this;
                                long j = zyhkqkfvox2.f18592ixm;
                                boolean z4 = z3 ? 1 : 0;
                                i = i6;
                                if (j == 0) {
                                    zyhkqkfvox2.f18592ixm = bufferInfo.presentationTimeUs;
                                    zyhkqkfvox2.f18587lCixm = 0L;
                                    r16 = z4;
                                } else {
                                    zyhkqkfvox2.f18587lCixm = bufferInfo.presentationTimeUs - j;
                                    r16 = z4;
                                }
                            }
                            try {
                                zyhKqkFVOX zyhkqkfvox3 = zyhKqkFVOX.this;
                                zyhkqkfvox3.f18672RSAaYb.mo23110zyhKqkFVOX(this.f18666hKqkFVOX, zyhkqkfvox3.f18678oBRSAaY, zyhkqkfvox3.f18587lCixm, bufferInfo.size);
                            } catch (Exception e2) {
                                Object[] objArr2 = new Object[1];
                                objArr2[r16] = "write error";
                                UB.m18950qkFVOXoBRSAaY(objArr2);
                                Object[] objArr3 = new Object[1];
                                objArr3[r16] = e2.toString();
                                UB.m18950qkFVOXoBRSAaY(objArr3);
                                z = true;
                            }
                            try {
                                r9 = r16;
                                try {
                                    zyhKqkFVOX.this.f18658lCixm.releaseOutputBuffer(iDequeueOutputBuffer, r9);
                                } catch (Exception e3) {
                                    e = e3;
                                    Object[] objArr4 = new Object[1];
                                    objArr4[r9] = "video encoder: failed to release buffer";
                                    UB.m18950qkFVOXoBRSAaY(objArr4);
                                    Object[] objArr5 = new Object[1];
                                    objArr5[r9] = e.toString();
                                    UB.m18950qkFVOXoBRSAaY(objArr5);
                                    z = true;
                                }
                            } catch (Exception e4) {
                                e = e4;
                                r9 = r16;
                            }
                            long jNanoTime2 = System.nanoTime();
                            if (jNanoTime2 - jNanoTime >= 2000000000) {
                                int i7 = i >> 1;
                                zyhKqkFVOX zyhkqkfvox4 = zyhKqkFVOX.this;
                                if (zyhkqkfvox4.f18597xm < 8) {
                                    if (i2 > i4) {
                                        i2 = i4;
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                } else if (i7 < 24) {
                                    if (i2 > i3) {
                                        i2 += AppLovinErrorCodes.INCENTIVIZED_UNKNOWN_SERVER_ERROR;
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                } else if (i2 < zyhkqkfvox4.f18598OXoBRSAaYbL.f18722oBRSAaY) {
                                    i2 += 200;
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                if (z2) {
                                    this.f18664LdHgwGPDjtfZsNJM.clear();
                                    this.f18664LdHgwGPDjtfZsNJM.putInt("video-bitrate", i2 * 1000);
                                    try {
                                        zyhKqkFVOX.this.f18658lCixm.setParameters(this.f18664LdHgwGPDjtfZsNJM);
                                    } catch (Exception unused2) {
                                    }
                                }
                                jNanoTime = jNanoTime2;
                                i5 = 1;
                                z3 = false;
                                i6 = 0;
                            } else {
                                i6 = i + 1;
                                i5 = 1;
                                z3 = false;
                            }
                        } catch (Exception e5) {
                            UB.m18950qkFVOXoBRSAaY("video encoder: failed to get buffer");
                            UB.m18950qkFVOXoBRSAaY(e5.toString());
                            i6 = i6;
                            z = true;
                        }
                    }
                } catch (Exception e6) {
                    UB.m18950qkFVOXoBRSAaY("video encoder: failed to get buffer info");
                    UB.m18950qkFVOXoBRSAaY(e6.toString());
                }
            }
            ParcelFileDescriptor parcelFileDescriptor = this.f18663EcrQTnpuWeUz;
            if (parcelFileDescriptor != null) {
                try {
                    parcelFileDescriptor.close();
                } catch (Exception unused3) {
                }
            }
            FileOutputStream fileOutputStream = this.f18661VOXoBRSAa;
            if (fileOutputStream != null) {
                try {
                    fileOutputStream.close();
                } catch (Exception unused4) {
                }
            }
            UB.m18949jtfZsNJMlC("video stream end");
        }
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public static MediaFormat m19869zyhKq(qkFVOXoBRSAaY.EcrQTnpuWeUzy ecrQTnpuWeUzy, String str) {
        MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat(str, ecrQTnpuWeUzy.f18709ixm, ecrQTnpuWeUzy.f18692RSAaYb);
        mediaFormatCreateVideoFormat.setInteger("max-input-size", 0);
        mediaFormatCreateVideoFormat.setInteger("bitrate", ecrQTnpuWeUzy.f18722oBRSAaY * 1000);
        mediaFormatCreateVideoFormat.setInteger("frame-rate", ecrQTnpuWeUzy.f18719qkFVOXoBRSAaY);
        mediaFormatCreateVideoFormat.setInteger("i-frame-interval", ecrQTnpuWeUzy.f18695lCixm);
        mediaFormatCreateVideoFormat.setInteger("repeat-previous-frame-after", 100000);
        mediaFormatCreateVideoFormat.setInteger("color-format", 2130708361);
        int i = Build.VERSION.SDK_INT;
        mediaFormatCreateVideoFormat.setInteger("priority", 0);
        if (i >= 26) {
            mediaFormatCreateVideoFormat.setInteger("latency", 0);
        }
        if (i >= 29) {
            mediaFormatCreateVideoFormat.setInteger("max-bframes", 0);
        }
        return mediaFormatCreateVideoFormat;
    }

    @Override // com.dev47apps.obsdroidcam.core.jtfZsNJMlC
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public void mo19799EcrQTnpuWeUzy() {
        try {
            this.f18658lCixm.signalEndOfInputStream();
        } catch (Exception unused) {
        }
    }

    @Override // com.dev47apps.obsdroidcam.core.VideoEncoder
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public void mo19791qkFVOXoB() {
        UB.m18949jtfZsNJMlC("video starting");
        try {
            Socket socket = this.f18671EcrQTnpuWeUzy;
            if (socket == null || this.f18598OXoBRSAaYbL.f18716AaYbLdHgwGPDjtfZ) {
                this.f18659zyhKqkFVO.f18661VOXoBRSAa = new FileOutputStream("/dev/null");
                EcrQTnpuWeUzy ecrQTnpuWeUzy = this.f18659zyhKqkFVO;
                ecrQTnpuWeUzy.f18666hKqkFVOX = ecrQTnpuWeUzy.f18661VOXoBRSAa.getFD();
                this.f18673ixm = null;
            } else {
                this.f18659zyhKqkFVO.f18663EcrQTnpuWeUz = ParcelFileDescriptor.fromSocket(socket);
                EcrQTnpuWeUzy ecrQTnpuWeUzy2 = this.f18659zyhKqkFVO;
                ecrQTnpuWeUzy2.f18666hKqkFVOX = ecrQTnpuWeUzy2.f18663EcrQTnpuWeUz.getFileDescriptor();
                this.f18673ixm = this.f18671EcrQTnpuWeUzy.getInputStream();
            }
            if (!this.f18584EcrQTnpuWeU.m24238zyhKqkFVOX(this.f18660ZsNJMlCixm, m19792puWeUzyhK())) {
                this.f18675zyhKqkFVOX.sendEmptyMessage(4);
                return;
            }
            this.f18584EcrQTnpuWeU.m24234lCixm();
            try {
                C2588hKqkFVOX c2588hKqkFVOX = this.f18599zyhKqkFVOX;
                VideoEncoder.zyhKqkFVOX zyhkqkfvox = this.f18590RSAaYbLdHgwGP;
                qkFVOXoBRSAaY.EcrQTnpuWeUzy ecrQTnpuWeUzy3 = this.f18598OXoBRSAaYbL;
                c2588hKqkFVOX.m26080zyhKqkFVOX(zyhkqkfvox, ecrQTnpuWeUzy3.f18696EcrQTnpuWeU, ecrQTnpuWeUzy3.f18707Cixm, this.f18586RSAaY, ecrQTnpuWeUzy3.f18724hKqkFVOX, ecrQTnpuWeUzy3.f18710EcrQTnpuWeUz, ecrQTnpuWeUzy3.f18709ixm, ecrQTnpuWeUzy3.f18692RSAaYb);
                this.f18599zyhKqkFVOX.m26083oBRSAaY();
                C1957MlCixm c1957MlCixm = this.f18584EcrQTnpuWeU;
                qkFVOXoBRSAaY.EcrQTnpuWeUzy ecrQTnpuWeUzy4 = this.f18598OXoBRSAaYbL;
                int i = ecrQTnpuWeUzy4.f18709ixm;
                int i2 = ecrQTnpuWeUzy4.f18692RSAaYb;
                oBRSAaY obrsaay = this.f18595zyhKq;
                c1957MlCixm.m24233EcrQTnpuWeU(i, i2, obrsaay.f18732RSAaYb, obrsaay.f18747oBRSAaY);
                this.f18584EcrQTnpuWeU.m24243OXoBRSAaYbL();
                UB.m18949jtfZsNJMlC("video encoder start");
                try {
                    this.f18658lCixm.start();
                    this.f18676jtfZsNJMlC = jtfZsNJMlC.f18670YbLdHgwGPDjtfZsN;
                    this.f18595zyhKq.mo19817qkFVOXoB(this.f18599zyhKqkFVOX.m26078ixm(), this.f18589DjtfZsNJMl);
                    this.f18659zyhKqkFVO.start();
                    this.f18675zyhKqkFVOX.sendEmptyMessage(3);
                    while (this.f18676jtfZsNJMlC == jtfZsNJMlC.f18670YbLdHgwGPDjtfZsN) {
                        if (this.f18596AaYbLdHgwGPDjtfZ > 0) {
                            this.f18599zyhKqkFVOX.m26082qkFVOXoBRSAaY(this.f18677qkFVOXoBRSAaY, this.f18593EcrQTnpuWeUz, this.f18585VOXoBRSAa, this.f18600hKqkFVOX, this.f18594LdHgwGPDjtfZsNJM, this.f18586RSAaY);
                            m19789DjtfZs(false);
                        } else {
                            try {
                                Thread.sleep(10L);
                            } catch (Exception unused) {
                            }
                        }
                        if (this.f18588sNJMlCixm != 0) {
                            if (this.f18588sNJMlCixm == 3) {
                                SurfaceView surfaceView = this.f18591qkFVOXoB;
                                if (surfaceView != null) {
                                    C1957MlCixm c1957MlCixm2 = this.f18584EcrQTnpuWeU;
                                    oBRSAaY obrsaay2 = this.f18595zyhKq;
                                    c1957MlCixm2.m24235RSAaYbLdHgwGP(obrsaay2.f18732RSAaYb, obrsaay2.f18747oBRSAaY, surfaceView.getWidth(), this.f18591qkFVOXoB.getHeight());
                                }
                            } else if (this.f18588sNJMlCixm == 4) {
                                this.f18584EcrQTnpuWeU.m24242qkFVOXoBRSAaY();
                            } else if (this.f18588sNJMlCixm == 1) {
                                try {
                                    this.f18595zyhKq.mo19817qkFVOXoB(this.f18599zyhKqkFVOX.m26078ixm(), this.f18589DjtfZsNJMl);
                                    this.f18675zyhKqkFVOX.sendEmptyMessage(48);
                                    SurfaceView surfaceView2 = this.f18591qkFVOXoB;
                                    if (surfaceView2 != null) {
                                        C1957MlCixm c1957MlCixm3 = this.f18584EcrQTnpuWeU;
                                        oBRSAaY obrsaay3 = this.f18595zyhKq;
                                        c1957MlCixm3.m24235RSAaYbLdHgwGP(obrsaay3.f18732RSAaYb, obrsaay3.f18747oBRSAaY, surfaceView2.getWidth(), this.f18591qkFVOXoB.getHeight());
                                    }
                                } catch (Exception unused2) {
                                    this.f18675zyhKqkFVOX.sendEmptyMessageDelayed(4, 250L);
                                }
                            }
                            this.f18588sNJMlCixm = 0;
                        }
                    }
                    UB.m18949jtfZsNJMlC("video encoder stopping [mc]");
                    try {
                        this.f18658lCixm.stop();
                    } catch (Exception e) {
                        UB.m18950qkFVOXoBRSAaY(e.toString());
                    }
                    try {
                        this.f18658lCixm.release();
                    } catch (Exception e2) {
                        UB.m18950qkFVOXoBRSAaY(e2.toString());
                    }
                    VideoEncoder.m19787fZsNJMl(this.f18599zyhKqkFVOX, this.f18584EcrQTnpuWeU);
                    this.f18676jtfZsNJMlC = jtfZsNJMlC.f18669lCixm;
                    UB.m18949jtfZsNJMlC("video encoder end [mc]");
                } catch (Exception e3) {
                    UB.m18950qkFVOXoBRSAaY("video encoder failed to start:");
                    UB.m18950qkFVOXoBRSAaY(e3.toString());
                    VideoEncoder.m19787fZsNJMl(this.f18599zyhKqkFVOX, this.f18584EcrQTnpuWeU);
                    this.f18675zyhKqkFVOX.sendEmptyMessage(4);
                }
            } catch (Exception unused3) {
                VideoEncoder.m19787fZsNJMl(this.f18599zyhKqkFVOX, this.f18584EcrQTnpuWeU);
                this.f18675zyhKqkFVOX.sendEmptyMessage(4);
            }
        } catch (Exception e4) {
            UB.m18950qkFVOXoBRSAaY("error getting write fd");
            UB.m18950qkFVOXoBRSAaY(e4.toString());
            this.f18675zyhKqkFVOX.sendEmptyMessage(4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0038  */
    @Override // com.dev47apps.obsdroidcam.core.VideoEncoder, com.dev47apps.obsdroidcam.core.jtfZsNJMlC
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public void mo19793zyhKqkFVOX() {
        String str;
        this.f18676jtfZsNJMlC = jtfZsNJMlC.f18667DjtfZs;
        EcrQTnpuWeUzy ecrQTnpuWeUzy = this.f18659zyhKqkFVO;
        if (ecrQTnpuWeUzy != null) {
            try {
                ecrQTnpuWeUzy.interrupt();
                this.f18659zyhKqkFVO.join(200L);
            } catch (Exception unused) {
            }
            this.f18659zyhKqkFVO = null;
        }
        VideoEncoder.zyhKqkFVOX zyhkqkfvox = this.f18590RSAaYbLdHgwGP;
        if (zyhkqkfvox != null) {
            try {
                zyhkqkfvox.interrupt();
                this.f18590RSAaYbLdHgwGP.join(200L);
            } catch (Exception unused2) {
            }
            this.f18590RSAaYbLdHgwGP = null;
            if (this.f18676jtfZsNJMlC != jtfZsNJMlC.f18669lCixm) {
                qkFVOXoBRSAaY.EcrQTnpuWeUzy ecrQTnpuWeUzy2 = this.f18598OXoBRSAaYbL;
                if (ecrQTnpuWeUzy2 != null) {
                    int i = ecrQTnpuWeUzy2.f18693fZsNJMl;
                    String[] strArr = VideoEncoder.f18583jtfZsNJMlC;
                    if (i < strArr.length) {
                        str = strArr[i];
                    } else {
                        str = VideoEncoder.f18583jtfZsNJMlC[0];
                    }
                } else {
                    str = VideoEncoder.f18583jtfZsNJMlC[0];
                }
                UB.m18950qkFVOXoBRSAaY("warn video [", str, "] did not stop clean");
                try {
                    this.f18658lCixm.stop();
                } catch (Exception e) {
                    UB.m18950qkFVOXoBRSAaY(e.toString());
                }
                try {
                    this.f18658lCixm.release();
                } catch (Exception e2) {
                    UB.m18950qkFVOXoBRSAaY(e2.toString());
                }
            }
        }
        Surface surface = this.f18660ZsNJMlCixm;
        if (surface != null) {
            surface.release();
            this.f18660ZsNJMlCixm = null;
        }
        super.mo19793zyhKqkFVOX();
        Socket socket = this.f18671EcrQTnpuWeUzy;
        if (socket != null) {
            Server.m19778oBRSAaY(socket);
            this.f18671EcrQTnpuWeUzy = null;
        }
    }

    @Override // com.dev47apps.obsdroidcam.core.VideoEncoder
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public void mo19794YbLdHgwGPDjtfZsN(oBRSAaY obrsaay, Handler handler, Handler handler2, Socket socket) {
        super.mo19794YbLdHgwGPDjtfZsN(obrsaay, handler, handler2, socket);
        this.f18590RSAaYbLdHgwGP.start();
    }

    @Override // com.dev47apps.obsdroidcam.core.VideoEncoder
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public void mo19796qkFVOXoBRSAaY(qkFVOXoBRSAaY.EcrQTnpuWeUzy ecrQTnpuWeUzy) throws IOException {
        super.mo19796qkFVOXoBRSAaY(ecrQTnpuWeUzy);
        String str = ecrQTnpuWeUzy.f18693fZsNJMl == 3 ? "video/hevc" : "video/avc";
        try {
            MediaCodec mediaCodecCreateEncoderByType = MediaCodec.createEncoderByType(str);
            this.f18658lCixm = mediaCodecCreateEncoderByType;
            MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecCreateEncoderByType.getCodecInfo().getCapabilitiesForType(str);
            MediaCodecInfo.VideoCapabilities videoCapabilities = capabilitiesForType.getVideoCapabilities();
            if (videoCapabilities == null || !videoCapabilities.areSizeAndRateSupported(ecrQTnpuWeUzy.f18709ixm, ecrQTnpuWeUzy.f18692RSAaYb, ecrQTnpuWeUzy.f18719qkFVOXoBRSAaY)) {
                UB.m18950qkFVOXoBRSAaY("warn: video size and fps supported check failed");
            }
            MediaFormat mediaFormatM19869zyhKq = m19869zyhKq(ecrQTnpuWeUzy, str);
            int i = ecrQTnpuWeUzy.f18693fZsNJMl;
            if (i == 1) {
                mediaFormatM19869zyhKq.setInteger("profile", 1);
                mediaFormatM19869zyhKq.setInteger(AppLovinEventTypes.USER_COMPLETED_LEVEL, 2048);
            } else if (i == 3 && Build.VERSION.SDK_INT >= 33 && ecrQTnpuWeUzy.f18690DjtfZs == 1) {
                this.f18589DjtfZsNJMl = 2L;
                UB.m18949jtfZsNJMlC("HDR: HEVCProfileMain10 COLOR_TRANSFER_HLG");
                mediaFormatM19869zyhKq.setInteger("profile", 2);
                mediaFormatM19869zyhKq.setInteger("color-standard", 6);
                mediaFormatM19869zyhKq.setInteger("color-transfer", 7);
                mediaFormatM19869zyhKq.setInteger(AppLovinEventTypes.USER_COMPLETED_LEVEL, 65536);
                mediaFormatM19869zyhKq.setInteger("color-range", 2);
                if (capabilitiesForType.isFeatureSupported("hdr-editing")) {
                    mediaFormatM19869zyhKq.setFeatureEnabled("hdr-editing", true);
                }
            }
            try {
                this.f18658lCixm.configure(mediaFormatM19869zyhKq, (Surface) null, (MediaCrypto) null, 1);
            } catch (Exception e) {
                UB.m18950qkFVOXoBRSAaY(e.toString());
                UB.m18949jtfZsNJMlC("configuration failed, try auto config");
                this.f18589DjtfZsNJMl = 1L;
                try {
                    this.f18658lCixm.configure(m19869zyhKq(ecrQTnpuWeUzy, str), (Surface) null, (MediaCrypto) null, 1);
                } catch (Exception e2) {
                    this.f18658lCixm.release();
                    this.f18658lCixm = null;
                    throw new IOException("error configuring video encoder", e2);
                }
            }
            this.f18660ZsNJMlCixm = this.f18658lCixm.createInputSurface();
            EcrQTnpuWeUzy ecrQTnpuWeUzy2 = new EcrQTnpuWeUzy();
            this.f18659zyhKqkFVO = ecrQTnpuWeUzy2;
            ecrQTnpuWeUzy2.f18666hKqkFVOX = null;
            ecrQTnpuWeUzy2.f18663EcrQTnpuWeUz = null;
            ecrQTnpuWeUzy2.f18661VOXoBRSAa = null;
            this.f18676jtfZsNJMlC = jtfZsNJMlC.f18668fZsNJMl;
            UB.m18949jtfZsNJMlC("encoder ready. hdr-profile: ", Long.valueOf(this.f18589DjtfZsNJMl));
        } catch (Exception e3) {
            throw new IOException("video encoder create failed", e3);
        }
    }
}
