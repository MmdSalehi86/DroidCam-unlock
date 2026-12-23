package com.dev47apps.obsdroidcam.core;

import android.hardware.Camera;
import android.media.Image;
import android.media.ImageReader;
import android.os.Handler;
import android.os.ParcelFileDescriptor;
import android.view.SurfaceView;
import com.dev47apps.obsdroidcam.C1957MlCixm;
import com.dev47apps.obsdroidcam.C2588hKqkFVOX;
import com.dev47apps.obsdroidcam.R;
import com.dev47apps.obsdroidcam.UB;
import com.google.firebase.analytics.connector.internal.fGs.bSkeQy;
import java.io.FileDescriptor;
import java.net.Socket;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.core.㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public class puWeUzyhK extends VideoEncoder {

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public RSAaYb f18643lCixm;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public ArrayBlockingQueue f18644EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public ImageReader f18646zyhKqkFVO;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public ArrayBlockingQueue f18648ZsNJMlCixm;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public int f18649Cixm;

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public final Camera.PreviewCallback f18645XoBRSAaYbLdHgw = new zyhKqkFVOX();

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public final ImageReader.OnImageAvailableListener f18647eUzyhK = new EcrQTnpuWeUzy();

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.core.㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K$ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: invalid class name */
    public class EcrQTnpuWeUzy implements ImageReader.OnImageAvailableListener {
        public EcrQTnpuWeUzy() {
        }

        @Override // android.media.ImageReader.OnImageAvailableListener
        public void onImageAvailable(ImageReader imageReader) {
            Image imageAcquireLatestImage;
            puWeUzyhK puweuzyhk = puWeUzyhK.this;
            if (puweuzyhk.f18649Cixm > 256 && !puweuzyhk.f18598OXoBRSAaYbL.f18716AaYbLdHgwGPDjtfZ) {
                puweuzyhk.f18649Cixm = 0;
                UB.m18950qkFVOXoBRSAaY("too many skipped frames, connection lost?");
                puWeUzyhK.this.f18675zyhKqkFVOX.sendEmptyMessage(2);
                puWeUzyhK.this.f18675zyhKqkFVOX.obtainMessage(5, R.string.e_skip_frames, 0).sendToTarget();
            }
            try {
                imageAcquireLatestImage = imageReader.acquireLatestImage();
            } catch (Exception unused) {
                imageAcquireLatestImage = null;
            }
            if (imageAcquireLatestImage == null) {
                puWeUzyhK.this.f18649Cixm++;
                return;
            }
            ixm ixmVar = (ixm) puWeUzyhK.this.f18648ZsNJMlCixm.poll();
            if (ixmVar == null || puWeUzyhK.this.f18598OXoBRSAaYbL.f18716AaYbLdHgwGPDjtfZ) {
                imageAcquireLatestImage.close();
                puWeUzyhK.this.f18649Cixm++;
            } else {
                ixmVar.f18656zyhKqkFVOX = imageAcquireLatestImage;
                ixmVar.f18655ixm = imageAcquireLatestImage.getTimestamp();
                puWeUzyhK.this.f18644EcrQTnpuWeU.offer(ixmVar);
                puWeUzyhK.this.f18649Cixm = 0;
            }
        }
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.core.㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K$Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: invalid class name */
    public class RSAaYb extends Thread {

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public ParcelFileDescriptor f18652EcrQTnpuWeUz;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public FileDescriptor f18653hKqkFVOX;

        public RSAaYb() {
        }

        public /* synthetic */ RSAaYb(puWeUzyhK puweuzyhk, zyhKqkFVOX zyhkqkfvox) {
            this();
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            boolean z;
            boolean z2;
            int iEncoderRun;
            String str = "write error";
            int i = puWeUzyhK.this.f18598OXoBRSAaYbL.f18713YbLdHgwGPDjtfZsN;
            int i2 = (i * 70) / 100;
            long jNanoTime = System.nanoTime();
            puWeUzyhK puweuzyhk = puWeUzyhK.this;
            int i3 = 1;
            int i4 = 0;
            if (puweuzyhk.f18586RSAaY) {
                byte[] bytes = puweuzyhk.f18598OXoBRSAaYbL.f18696EcrQTnpuWeU.getBytes();
                qkFVOXoBRSAaY.EcrQTnpuWeUzy ecrQTnpuWeUzy = puWeUzyhK.this.f18598OXoBRSAaYbL;
                puweuzyhk.SetOverlayText(bytes, ecrQTnpuWeUzy.f18724hKqkFVOX, ecrQTnpuWeUzy.f18710EcrQTnpuWeUz);
                z = true;
            } else {
                z = false;
            }
            try {
                puWeUzyhK.this.f18672RSAaYb.mo23109EcrQTnpuWeUzy(this.f18653hKqkFVOX);
                z2 = false;
            } catch (Exception e) {
                puWeUzyhK.this.f18675zyhKqkFVOX.obtainMessage(5, R.string.e_connection, 0).sendToTarget();
                UB.m18950qkFVOXoBRSAaY("write error");
                UB.m18950qkFVOXoBRSAaY(e.toString());
                z2 = true;
            }
            UB.m18949jtfZsNJMlC(bSkeQy.HUTkdC);
            int i5 = i;
            boolean z3 = z;
            int i6 = 0;
            while (puWeUzyhK.this.f18676jtfZsNJMlC == jtfZsNJMlC.f18670YbLdHgwGPDjtfZsN) {
                if (z2) {
                    puWeUzyhK.this.f18675zyhKqkFVOX.sendEmptyMessage(2);
                    puWeUzyhK.this.f18675zyhKqkFVOX.sendEmptyMessageDelayed(4, 250L);
                    break;
                }
                try {
                    int i7 = i4;
                    ixm ixmVar = (ixm) puWeUzyhK.this.f18644EcrQTnpuWeU.poll(100L, TimeUnit.MILLISECONDS);
                    if (ixmVar == null) {
                        i4 = i7;
                    } else {
                        long j = ixmVar.f18655ixm;
                        if (j == -1) {
                            Object[] objArr = new Object[i3];
                            objArr[i7] = "video eos";
                            UB.m18949jtfZsNJMlC(objArr);
                            puWeUzyhK.this.f18675zyhKqkFVOX.sendEmptyMessageDelayed(4, 250L);
                            break;
                        }
                        puWeUzyhK puweuzyhk2 = puWeUzyhK.this;
                        long j2 = puweuzyhk2.f18592ixm;
                        if (j2 == 0) {
                            puweuzyhk2.f18592ixm = j;
                            puweuzyhk2.f18587lCixm = 0L;
                        } else {
                            puweuzyhk2.f18587lCixm = j - j2;
                        }
                        Image image = ixmVar.f18656zyhKqkFVOX;
                        if (image != null) {
                            Image.Plane[] planes = image.getPlanes();
                            iEncoderRun = puWeUzyhK.this.EncoderRunBB(planes[i7].getBuffer(), planes[2].getBuffer(), puWeUzyhK.this.f18678oBRSAaY, i5, z3 ? 1 : 0);
                            ixmVar.f18656zyhKqkFVOX.close();
                        } else {
                            iEncoderRun = puweuzyhk2.EncoderRun(ixmVar.f18654EcrQTnpuWeUzy, puweuzyhk2.f18678oBRSAaY, i5, z3 ? 1 : 0);
                            ((com.dev47apps.obsdroidcam.core.RSAaYb) puWeUzyhK.this.f18595zyhKq).m19819YbLdHgwG(ixmVar.f18654EcrQTnpuWeUzy);
                        }
                        puWeUzyhK.this.f18648ZsNJMlCixm.offer(ixmVar);
                        puWeUzyhK.this.f18678oBRSAaY.position(i7);
                        puWeUzyhK.this.f18678oBRSAaY.limit(iEncoderRun);
                        try {
                            puWeUzyhK puweuzyhk3 = puWeUzyhK.this;
                            puweuzyhk3.f18672RSAaYb.mo23110zyhKqkFVOX(this.f18653hKqkFVOX, puweuzyhk3.f18678oBRSAaY, puweuzyhk3.f18587lCixm, iEncoderRun);
                        } catch (Exception e2) {
                            UB.m18950qkFVOXoBRSAaY(str);
                            UB.m18950qkFVOXoBRSAaY(e2.toString());
                            z2 = true;
                        }
                        long jNanoTime2 = System.nanoTime();
                        if (jNanoTime2 - jNanoTime >= 2000000000) {
                            int i8 = i6 >> 1;
                            puWeUzyhK puweuzyhk4 = puWeUzyhK.this;
                            if (puweuzyhk4.f18597xm < 8) {
                                if (i5 > 50) {
                                    i5--;
                                }
                            } else if (i8 < 24) {
                                if (i5 > i2) {
                                    i5 -= 8;
                                }
                            } else if (i5 < puweuzyhk4.f18598OXoBRSAaYbL.f18713YbLdHgwGPDjtfZsN) {
                                i5 += 4;
                            }
                            z3 = puweuzyhk4.f18586RSAaY;
                            jNanoTime = jNanoTime2;
                            i6 = 0;
                        } else {
                            i6++;
                        }
                        i3 = 1;
                        i4 = 0;
                    }
                } catch (InterruptedException unused) {
                }
            }
            try {
                this.f18652EcrQTnpuWeUz.close();
            } catch (Exception unused2) {
            }
            UB.m18949jtfZsNJMlC("video stream end");
        }
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.core.㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K$Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: invalid class name */
    public static class ixm {

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public long f18655ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public Image f18656zyhKqkFVOX = null;

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public byte[] f18654EcrQTnpuWeUzy = null;
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.core.㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public class zyhKqkFVOX implements Camera.PreviewCallback {
        public zyhKqkFVOX() {
        }

        @Override // android.hardware.Camera.PreviewCallback
        public void onPreviewFrame(byte[] bArr, Camera camera) {
            puWeUzyhK puweuzyhk = puWeUzyhK.this;
            if (puweuzyhk.f18598OXoBRSAaYbL.f18716AaYbLdHgwGPDjtfZ || puweuzyhk.f18643lCixm == null || puweuzyhk.m19790lCixm()) {
                camera.addCallbackBuffer(bArr);
                return;
            }
            ixm ixmVar = (ixm) puWeUzyhK.this.f18648ZsNJMlCixm.poll();
            if (ixmVar != null) {
                ixmVar.f18654EcrQTnpuWeUzy = bArr;
                ixmVar.f18655ixm = System.nanoTime() / 1000;
                puWeUzyhK.this.f18644EcrQTnpuWeU.offer(ixmVar);
                puWeUzyhK.this.f18649Cixm = 0;
                return;
            }
            camera.addCallbackBuffer(bArr);
            puWeUzyhK puweuzyhk2 = puWeUzyhK.this;
            int i = puweuzyhk2.f18649Cixm + 1;
            puweuzyhk2.f18649Cixm = i;
            if (i > 256) {
                puweuzyhk2.f18649Cixm = 0;
                UB.m18950qkFVOXoBRSAaY("too many skipped frames, connection lost?");
                puWeUzyhK.this.f18675zyhKqkFVOX.sendEmptyMessage(2);
                puWeUzyhK.this.f18675zyhKqkFVOX.obtainMessage(5, R.string.e_skip_frames, 0).sendToTarget();
            }
        }
    }

    @Override // com.dev47apps.obsdroidcam.core.jtfZsNJMlC
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public void mo19799EcrQTnpuWeUzy() {
        ixm ixmVar = new ixm();
        ixmVar.f18655ixm = -1L;
        this.f18644EcrQTnpuWeU.offer(ixmVar);
    }

    /* JADX WARN: Code duplicated, block: B:70:0x0154 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x0144 A[SYNTHETIC] */
    @Override // com.dev47apps.obsdroidcam.core.VideoEncoder
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public void mo19791qkFVOXoB() {
        UB.m18949jtfZsNJMlC("video starting");
        try {
            this.f18643lCixm.f18652EcrQTnpuWeUz = ParcelFileDescriptor.fromSocket(this.f18671EcrQTnpuWeUzy);
            RSAaYb rSAaYb = this.f18643lCixm;
            rSAaYb.f18653hKqkFVOX = rSAaYb.f18652EcrQTnpuWeUz.getFileDescriptor();
            this.f18673ixm = this.f18671EcrQTnpuWeUzy.getInputStream();
            if (!this.f18584EcrQTnpuWeU.m24238zyhKqkFVOX(null, false)) {
                this.f18675zyhKqkFVOX.sendEmptyMessage(4);
                return;
            }
            this.f18584EcrQTnpuWeU.m24234lCixm();
            try {
                C2588hKqkFVOX c2588hKqkFVOX = this.f18599zyhKqkFVOX;
                VideoEncoder.zyhKqkFVOX zyhkqkfvox = this.f18590RSAaYbLdHgwGP;
                qkFVOXoBRSAaY.EcrQTnpuWeUzy ecrQTnpuWeUzy = this.f18598OXoBRSAaYbL;
                c2588hKqkFVOX.m26080zyhKqkFVOX(zyhkqkfvox, ecrQTnpuWeUzy.f18696EcrQTnpuWeU, ecrQTnpuWeUzy.f18707Cixm, this.f18586RSAaY, ecrQTnpuWeUzy.f18724hKqkFVOX, ecrQTnpuWeUzy.f18710EcrQTnpuWeUz, ecrQTnpuWeUzy.f18709ixm, ecrQTnpuWeUzy.f18692RSAaYb);
                this.f18599zyhKqkFVOX.m26083oBRSAaY();
                C1957MlCixm c1957MlCixm = this.f18584EcrQTnpuWeU;
                qkFVOXoBRSAaY.EcrQTnpuWeUzy ecrQTnpuWeUzy2 = this.f18598OXoBRSAaYbL;
                int i = ecrQTnpuWeUzy2.f18709ixm;
                int i2 = ecrQTnpuWeUzy2.f18692RSAaYb;
                oBRSAaY obrsaay = this.f18595zyhKq;
                c1957MlCixm.m24233EcrQTnpuWeU(i, i2, obrsaay.f18732RSAaYb, obrsaay.f18747oBRSAaY);
                this.f18584EcrQTnpuWeU.m24243OXoBRSAaYbL();
                UB.m18949jtfZsNJMlC("video encoder start");
                try {
                    ImageReader imageReader = this.f18646zyhKqkFVO;
                    if (imageReader != null) {
                        ((com.dev47apps.obsdroidcam.core.ixm) this.f18595zyhKq).m19864YbLdHgwG(imageReader.getSurface());
                    } else {
                        ((com.dev47apps.obsdroidcam.core.RSAaYb) this.f18595zyhKq).m19806vIEcrQTnpuWeU(this.f18645XoBRSAaYbLdHgw);
                    }
                    this.f18595zyhKq.mo19817qkFVOXoB(this.f18599zyhKqkFVOX.m26078ixm(), this.f18589DjtfZsNJMl);
                    this.f18643lCixm.start();
                    this.f18676jtfZsNJMlC = jtfZsNJMlC.f18670YbLdHgwGPDjtfZsN;
                    this.f18675zyhKqkFVOX.sendEmptyMessage(3);
                    while (this.f18676jtfZsNJMlC == jtfZsNJMlC.f18670YbLdHgwGPDjtfZsN) {
                        if (this.f18588sNJMlCixm != 0) {
                            if (this.f18588sNJMlCixm == 3) {
                                SurfaceView surfaceView = this.f18591qkFVOXoB;
                                if (surfaceView != null) {
                                    C1957MlCixm c1957MlCixm2 = this.f18584EcrQTnpuWeU;
                                    oBRSAaY obrsaay2 = this.f18595zyhKq;
                                    c1957MlCixm2.m24235RSAaYbLdHgwGP(obrsaay2.f18732RSAaYb, obrsaay2.f18747oBRSAaY, surfaceView.getWidth(), this.f18591qkFVOXoB.getHeight());
                                    this.f18584EcrQTnpuWeU.m24244zyhKqkFVOX();
                                }
                            } else if (this.f18588sNJMlCixm == 4) {
                                this.f18584EcrQTnpuWeU.m24242qkFVOXoBRSAaY();
                            } else if (this.f18588sNJMlCixm == 1) {
                                try {
                                    ImageReader imageReader2 = this.f18646zyhKqkFVO;
                                    if (imageReader2 != null) {
                                        ((com.dev47apps.obsdroidcam.core.ixm) this.f18595zyhKq).m19864YbLdHgwG(imageReader2.getSurface());
                                    } else {
                                        ((com.dev47apps.obsdroidcam.core.RSAaYb) this.f18595zyhKq).m19806vIEcrQTnpuWeU(this.f18645XoBRSAaYbLdHgw);
                                    }
                                    this.f18595zyhKq.mo19817qkFVOXoB(this.f18599zyhKqkFVOX.m26078ixm(), this.f18589DjtfZsNJMl);
                                    this.f18675zyhKqkFVOX.sendEmptyMessage(48);
                                    SurfaceView surfaceView2 = this.f18591qkFVOXoB;
                                    if (surfaceView2 != null) {
                                        C1957MlCixm c1957MlCixm3 = this.f18584EcrQTnpuWeU;
                                        oBRSAaY obrsaay3 = this.f18595zyhKq;
                                        c1957MlCixm3.m24235RSAaYbLdHgwGP(obrsaay3.f18732RSAaYb, obrsaay3.f18747oBRSAaY, surfaceView2.getWidth(), this.f18591qkFVOXoB.getHeight());
                                        this.f18584EcrQTnpuWeU.m24244zyhKqkFVOX();
                                    }
                                } catch (Exception unused) {
                                    this.f18675zyhKqkFVOX.sendEmptyMessageDelayed(4, 250L);
                                }
                            }
                            this.f18588sNJMlCixm = 0;
                            if (this.f18596AaYbLdHgwGPDjtfZ > 0) {
                                this.f18599zyhKqkFVOX.m26079puWeUzyhK(this.f18677qkFVOXoBRSAaY, this.f18600hKqkFVOX, this.f18594LdHgwGPDjtfZsNJM);
                                m19789DjtfZs(false);
                            } else {
                                Thread.sleep(25L);
                            }
                        } else if (this.f18596AaYbLdHgwGPDjtfZ > 0) {
                            this.f18599zyhKqkFVOX.m26079puWeUzyhK(this.f18677qkFVOXoBRSAaY, this.f18600hKqkFVOX, this.f18594LdHgwGPDjtfZsNJM);
                            m19789DjtfZs(false);
                        } else {
                            try {
                                Thread.sleep(25L);
                            } catch (Exception unused2) {
                            }
                        }
                        UB.m18949jtfZsNJMlC("video encoder stopping [mjpg]");
                        VideoEncoder.m19787fZsNJMl(this.f18599zyhKqkFVOX, this.f18584EcrQTnpuWeU);
                        this.f18676jtfZsNJMlC = jtfZsNJMlC.f18669lCixm;
                        UB.m18949jtfZsNJMlC("video encoder end [mjpg]");
                    }
                    UB.m18949jtfZsNJMlC("video encoder stopping [mjpg]");
                    VideoEncoder.m19787fZsNJMl(this.f18599zyhKqkFVOX, this.f18584EcrQTnpuWeU);
                    this.f18676jtfZsNJMlC = jtfZsNJMlC.f18669lCixm;
                    UB.m18949jtfZsNJMlC("video encoder end [mjpg]");
                } catch (Exception e) {
                    UB.m18950qkFVOXoBRSAaY(e.toString());
                    VideoEncoder.m19787fZsNJMl(this.f18599zyhKqkFVOX, this.f18584EcrQTnpuWeU);
                    this.f18675zyhKqkFVOX.sendEmptyMessage(4);
                }
            } catch (Exception unused3) {
                VideoEncoder.m19787fZsNJMl(this.f18599zyhKqkFVOX, this.f18584EcrQTnpuWeU);
                this.f18675zyhKqkFVOX.sendEmptyMessage(4);
            }
        } catch (Exception e2) {
            UB.m18950qkFVOXoBRSAaY("error getting write fd");
            UB.m18950qkFVOXoBRSAaY(e2.toString());
            this.f18675zyhKqkFVOX.sendEmptyMessage(4);
        }
    }

    @Override // com.dev47apps.obsdroidcam.core.VideoEncoder, com.dev47apps.obsdroidcam.core.jtfZsNJMlC
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public void mo19793zyhKqkFVOX() {
        this.f18676jtfZsNJMlC = jtfZsNJMlC.f18667DjtfZs;
        RSAaYb rSAaYb = this.f18643lCixm;
        if (rSAaYb != null) {
            try {
                rSAaYb.interrupt();
                this.f18643lCixm.join(80L);
            } catch (Exception unused) {
            }
            this.f18643lCixm = null;
        }
        VideoEncoder.zyhKqkFVOX zyhkqkfvox = this.f18590RSAaYbLdHgwGP;
        if (zyhkqkfvox != null) {
            zyhkqkfvox.interrupt();
            try {
                this.f18590RSAaYbLdHgwGP.join(80L);
            } catch (Exception unused2) {
            }
            this.f18590RSAaYbLdHgwGP = null;
            if (this.f18676jtfZsNJMlC != jtfZsNJMlC.f18669lCixm) {
                UB.m18950qkFVOXoBRSAaY("warn video [", VideoEncoder.f18583jtfZsNJMlC[2], "] did not stop clean");
            }
        }
        ArrayBlockingQueue arrayBlockingQueue = this.f18644EcrQTnpuWeU;
        if (arrayBlockingQueue != null) {
            Iterator it = arrayBlockingQueue.iterator();
            while (it.hasNext()) {
                Image image = ((ixm) it.next()).f18656zyhKqkFVOX;
                if (image != null) {
                    image.close();
                }
            }
            this.f18644EcrQTnpuWeU.clear();
            this.f18648ZsNJMlCixm.clear();
        }
        ImageReader imageReader = this.f18646zyhKqkFVO;
        if (imageReader != null) {
            imageReader.close();
            this.f18646zyhKqkFVO = null;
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
        this.f18649Cixm = 0;
        if (obrsaay instanceof com.dev47apps.obsdroidcam.core.RSAaYb) {
            this.f18646zyhKqkFVO = null;
        } else {
            qkFVOXoBRSAaY.EcrQTnpuWeUzy ecrQTnpuWeUzy = this.f18598OXoBRSAaYbL;
            ImageReader imageReaderNewInstance = ImageReader.newInstance(ecrQTnpuWeUzy.f18709ixm, ecrQTnpuWeUzy.f18692RSAaYb, 35, com.dev47apps.obsdroidcam.core.RSAaYb.f18608lCixm + 2);
            this.f18646zyhKqkFVO = imageReaderNewInstance;
            imageReaderNewInstance.setOnImageAvailableListener(this.f18647eUzyhK, handler2);
        }
        qkFVOXoBRSAaY.EcrQTnpuWeUzy ecrQTnpuWeUzy2 = this.f18598OXoBRSAaYbL;
        this.f18678oBRSAaY = ByteBuffer.allocateDirect(JPGBufLen(ecrQTnpuWeUzy2.f18709ixm, ecrQTnpuWeUzy2.f18692RSAaYb));
        this.f18590RSAaYbLdHgwGP.start();
    }

    @Override // com.dev47apps.obsdroidcam.core.VideoEncoder
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public void mo19796qkFVOXoBRSAaY(qkFVOXoBRSAaY.EcrQTnpuWeUzy ecrQTnpuWeUzy) {
        super.mo19796qkFVOXoBRSAaY(ecrQTnpuWeUzy);
        RSAaYb rSAaYb = new RSAaYb(this, null);
        this.f18643lCixm = rSAaYb;
        rSAaYb.f18653hKqkFVOX = null;
        rSAaYb.f18652EcrQTnpuWeUz = null;
        this.f18648ZsNJMlCixm = new ArrayBlockingQueue(com.dev47apps.obsdroidcam.core.RSAaYb.f18608lCixm);
        this.f18644EcrQTnpuWeU = new ArrayBlockingQueue(com.dev47apps.obsdroidcam.core.RSAaYb.f18608lCixm);
        for (int i = 0; i < com.dev47apps.obsdroidcam.core.RSAaYb.f18608lCixm; i++) {
            this.f18648ZsNJMlCixm.offer(new ixm());
        }
        this.f18676jtfZsNJMlC = jtfZsNJMlC.f18668fZsNJMl;
        UB.m18949jtfZsNJMlC("encoder ready");
    }
}
