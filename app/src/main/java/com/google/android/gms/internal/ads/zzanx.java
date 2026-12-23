package com.google.android.gms.internal.ads;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.SparseArray;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzanx implements zzanl {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Paint f27644EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzanq f27645RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Canvas f27646ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Paint f27647zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final zzanw f27648jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public Bitmap f27649qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final zzanp f27650oBRSAaY;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static final byte[] f27643puWeUzyhK = {0, 7, 8, 15};

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static final byte[] f27642lCixm = {0, 119, -120, -1};

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static final byte[] f27641fZsNJMl = {0, 17, 34, 51, 68, 85, 102, 119, -120, -103, -86, -69, -52, -35, -18, -1};

    public zzanx(List list) {
        zzet zzetVar = new zzet((byte[]) list.get(0));
        int iM35161YbLdHgwGPDjtfZsN = zzetVar.m35161YbLdHgwGPDjtfZsN();
        int iM35161YbLdHgwGPDjtfZsN2 = zzetVar.m35161YbLdHgwGPDjtfZsN();
        Paint paint = new Paint();
        this.f27647zyhKqkFVOX = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        paint.setPathEffect(null);
        Paint paint2 = new Paint();
        this.f27644EcrQTnpuWeUzy = paint2;
        paint2.setStyle(Paint.Style.FILL);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
        paint2.setPathEffect(null);
        this.f27646ixm = new Canvas();
        this.f27645RSAaYb = new zzanq(719, 575, 0, 719, 0, 575);
        this.f27650oBRSAaY = new zzanp(0, m29777RSAaYb(), m29783oBRSAaY(), m29781jtfZsNJMlC());
        this.f27648jtfZsNJMlC = new zzanw(iM35161YbLdHgwGPDjtfZsN, iM35161YbLdHgwGPDjtfZsN2);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static zzanp m29776EcrQTnpuWeUzy(zzes zzesVar, int i) {
        int[] iArr;
        int iM35112fZsNJMl;
        int iM35112fZsNJMl2;
        int iM35112fZsNJMl3;
        int iM35112fZsNJMl4;
        int i2 = 8;
        int iM35112fZsNJMl5 = zzesVar.m35112fZsNJMl(8);
        zzesVar.m35118puWeUzyhK(8);
        int[] iArrM29777RSAaYb = m29777RSAaYb();
        int[] iArrM29783oBRSAaY = m29783oBRSAaY();
        int[] iArrM29781jtfZsNJMlC = m29781jtfZsNJMlC();
        int i3 = i - 2;
        while (i3 > 0) {
            int iM35112fZsNJMl6 = zzesVar.m35112fZsNJMl(i2);
            int iM35112fZsNJMl7 = zzesVar.m35112fZsNJMl(i2);
            if ((iM35112fZsNJMl7 & 128) != 0) {
                iArr = iArrM29777RSAaYb;
            } else {
                iArr = (iM35112fZsNJMl7 & 64) != 0 ? iArrM29783oBRSAaY : iArrM29781jtfZsNJMlC;
            }
            if ((iM35112fZsNJMl7 & 1) != 0) {
                iM35112fZsNJMl3 = zzesVar.m35112fZsNJMl(i2);
                iM35112fZsNJMl4 = zzesVar.m35112fZsNJMl(i2);
                iM35112fZsNJMl = zzesVar.m35112fZsNJMl(i2);
                iM35112fZsNJMl2 = zzesVar.m35112fZsNJMl(i2);
                i3 -= 6;
            } else {
                int iM35112fZsNJMl8 = zzesVar.m35112fZsNJMl(6) << 2;
                int iM35112fZsNJMl9 = zzesVar.m35112fZsNJMl(4) << 4;
                i3 -= 4;
                iM35112fZsNJMl = zzesVar.m35112fZsNJMl(4) << 4;
                iM35112fZsNJMl2 = zzesVar.m35112fZsNJMl(2) << 6;
                iM35112fZsNJMl3 = iM35112fZsNJMl8;
                iM35112fZsNJMl4 = iM35112fZsNJMl9;
            }
            if (iM35112fZsNJMl3 == 0) {
                iM35112fZsNJMl2 = 255;
            }
            if (iM35112fZsNJMl3 == 0) {
                iM35112fZsNJMl = 0;
            }
            if (iM35112fZsNJMl3 == 0) {
                iM35112fZsNJMl4 = 0;
            }
            double d = iM35112fZsNJMl3;
            String str = zzfl.f39469zyhKqkFVOX;
            double d2 = iM35112fZsNJMl4 - 128;
            double d3 = iM35112fZsNJMl - 128;
            iArr[iM35112fZsNJMl6] = m29782qkFVOXoBRSAaY((byte) (255 - (iM35112fZsNJMl2 & 255)), Math.max(0, Math.min((int) (d + (1.402d * d2)), 255)), Math.max(0, Math.min((int) ((d - (0.34414d * d3)) - (d2 * 0.71414d)), 255)), Math.max(0, Math.min((int) (d + (d3 * 1.772d)), 255)));
            iM35112fZsNJMl5 = iM35112fZsNJMl5;
            i2 = 8;
        }
        return new zzanp(iM35112fZsNJMl5, iArrM29777RSAaYb, iArrM29783oBRSAaY, iArrM29781jtfZsNJMlC);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static int[] m29777RSAaYb() {
        return new int[]{0, -1, -16777216, -8421505};
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static byte[] m29778lCixm(int i, int i2, zzes zzesVar) {
        byte[] bArr = new byte[i];
        for (int i3 = 0; i3 < i; i3++) {
            bArr[i3] = (byte) zzesVar.m35112fZsNJMl(i2);
        }
        return bArr;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static zzanr m29779ixm(zzes zzesVar) {
        byte[] bArr;
        int iM35112fZsNJMl = zzesVar.m35112fZsNJMl(16);
        zzesVar.m35118puWeUzyhK(4);
        int iM35112fZsNJMl2 = zzesVar.m35112fZsNJMl(2);
        boolean zM35114lCixm = zzesVar.m35114lCixm();
        zzesVar.m35118puWeUzyhK(1);
        byte[] bArr2 = zzfl.f39464EcrQTnpuWeUzy;
        if (iM35112fZsNJMl2 != 1) {
            if (iM35112fZsNJMl2 == 0) {
                int iM35112fZsNJMl3 = zzesVar.m35112fZsNJMl(16);
                int iM35112fZsNJMl4 = zzesVar.m35112fZsNJMl(16);
                if (iM35112fZsNJMl3 > 0) {
                    bArr2 = new byte[iM35112fZsNJMl3];
                    zzesVar.m35121zyhKq(bArr2, 0, iM35112fZsNJMl3);
                }
                if (iM35112fZsNJMl4 > 0) {
                    bArr = new byte[iM35112fZsNJMl4];
                    zzesVar.m35121zyhKq(bArr, 0, iM35112fZsNJMl4);
                }
            }
            return new zzanr(iM35112fZsNJMl, zM35114lCixm, bArr2, bArr);
        }
        zzesVar.m35118puWeUzyhK(zzesVar.m35112fZsNJMl(8) * 16);
        bArr = bArr2;
        return new zzanr(iM35112fZsNJMl, zM35114lCixm, bArr2, bArr);
    }

    /* JADX WARN: Code duplicated, block: B:112:0x01d0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:117:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:122:0x0201 A[LOOP:3: B:89:0x0163->B:122:0x0201, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:144:0x01fa A[SYNTHETIC] */
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static void m29780puWeUzyhK(byte[] bArr, int[] iArr, int i, int i2, int i3, Paint paint, Canvas canvas) {
        byte[] bArr2;
        byte[] bArr3;
        char c;
        int iM35112fZsNJMl;
        int iM35112fZsNJMl2;
        int iM35112fZsNJMl3;
        int i4;
        int iM35112fZsNJMl4;
        int iM35112fZsNJMl5;
        int i5;
        int i6;
        int iM35112fZsNJMl6;
        int i7;
        Paint paint2 = paint;
        zzes zzesVar = new zzes(bArr, bArr.length);
        int i8 = i2;
        int i9 = i3;
        byte[] bArrM29778lCixm = null;
        byte[] bArrM29778lCixm2 = null;
        byte[] bArrM29778lCixm3 = null;
        while (zzesVar.m35117ixm() != 0) {
            int iM35112fZsNJMl7 = zzesVar.m35112fZsNJMl(8);
            if (iM35112fZsNJMl7 != 240) {
                int i10 = 4;
                int i11 = 1;
                int i12 = 2;
                switch (iM35112fZsNJMl7) {
                    case 16:
                        int i13 = 1;
                        if (i == 3) {
                            if (bArrM29778lCixm == null) {
                                bArr3 = f27642lCixm;
                                bArr2 = bArr3;
                            } else {
                                bArr2 = bArrM29778lCixm;
                            }
                        } else if (i != 2) {
                            bArr2 = null;
                        } else if (bArrM29778lCixm3 == null) {
                            bArr3 = f27643puWeUzyhK;
                            bArr2 = bArr3;
                        } else {
                            bArr2 = bArrM29778lCixm3;
                        }
                        int i14 = 0;
                        while (true) {
                            int iM35112fZsNJMl8 = zzesVar.m35112fZsNJMl(2);
                            if (iM35112fZsNJMl8 != 0) {
                                iM35112fZsNJMl2 = i13;
                                iM35112fZsNJMl = iM35112fZsNJMl8;
                            } else {
                                if (zzesVar.m35114lCixm()) {
                                    iM35112fZsNJMl3 = zzesVar.m35112fZsNJMl(3) + 3;
                                    iM35112fZsNJMl = zzesVar.m35112fZsNJMl(2);
                                } else {
                                    if (zzesVar.m35114lCixm()) {
                                        iM35112fZsNJMl2 = i13;
                                        iM35112fZsNJMl = 0;
                                    } else {
                                        int iM35112fZsNJMl9 = zzesVar.m35112fZsNJMl(2);
                                        if (iM35112fZsNJMl9 == 0) {
                                            c = 4;
                                            i14 = i13;
                                            iM35112fZsNJMl = 0;
                                            iM35112fZsNJMl2 = 0;
                                        } else if (iM35112fZsNJMl9 == i13) {
                                            c = 4;
                                            i14 = i14;
                                            iM35112fZsNJMl2 = 2;
                                            iM35112fZsNJMl = 0;
                                        } else if (iM35112fZsNJMl9 == 2) {
                                            c = 4;
                                            i14 = i14;
                                            iM35112fZsNJMl2 = zzesVar.m35112fZsNJMl(4) + 12;
                                            iM35112fZsNJMl = zzesVar.m35112fZsNJMl(2);
                                        } else if (iM35112fZsNJMl9 != 3) {
                                            iM35112fZsNJMl = 0;
                                            iM35112fZsNJMl2 = 0;
                                        } else {
                                            iM35112fZsNJMl3 = zzesVar.m35112fZsNJMl(8) + 29;
                                            iM35112fZsNJMl = zzesVar.m35112fZsNJMl(2);
                                        }
                                        if (iM35112fZsNJMl2 == 0 && paint2 != null) {
                                            int i15 = i9 + 1;
                                            float f = i9;
                                            if (bArr2 != 0) {
                                                iM35112fZsNJMl = bArr2[iM35112fZsNJMl];
                                            }
                                            paint2.setColor(iArr[iM35112fZsNJMl]);
                                            canvas.drawRect(i8, f, i8 + iM35112fZsNJMl2, i15, paint2);
                                        }
                                        i8 += iM35112fZsNJMl2;
                                        if (i14 != 0) {
                                            zzesVar.m35116qkFVOXoB();
                                        } else {
                                            paint2 = paint;
                                            i14 = i14;
                                            i13 = 1;
                                        }
                                    }
                                    c = 4;
                                    if (iM35112fZsNJMl2 == 0) {
                                    }
                                    i8 += iM35112fZsNJMl2;
                                    if (i14 != 0) {
                                        zzesVar.m35116qkFVOXoB();
                                    } else {
                                        paint2 = paint;
                                        i14 = i14;
                                        i13 = 1;
                                    }
                                }
                                iM35112fZsNJMl2 = iM35112fZsNJMl3;
                            }
                            c = 4;
                            if (iM35112fZsNJMl2 == 0) {
                            }
                            i8 += iM35112fZsNJMl2;
                            if (i14 != 0) {
                                zzesVar.m35116qkFVOXoB();
                            } else {
                                paint2 = paint;
                                i14 = i14;
                                i13 = 1;
                            }
                            break;
                        }
                        break;
                    case 17:
                        byte[] bArr4 = i == 3 ? bArrM29778lCixm2 == null ? f27641fZsNJMl : bArrM29778lCixm2 : null;
                        boolean z = false;
                        while (true) {
                            int iM35112fZsNJMl10 = zzesVar.m35112fZsNJMl(i10);
                            if (iM35112fZsNJMl10 != 0) {
                                i4 = 1;
                                z = z;
                            } else if (zzesVar.m35114lCixm()) {
                                if (zzesVar.m35114lCixm()) {
                                    int iM35112fZsNJMl11 = zzesVar.m35112fZsNJMl(i12);
                                    if (iM35112fZsNJMl11 == 0) {
                                        i4 = 1;
                                    } else if (iM35112fZsNJMl11 == 1) {
                                        i4 = i12;
                                    } else if (iM35112fZsNJMl11 == i12) {
                                        iM35112fZsNJMl4 = zzesVar.m35112fZsNJMl(i10) + 9;
                                        iM35112fZsNJMl5 = zzesVar.m35112fZsNJMl(i10);
                                    } else if (iM35112fZsNJMl11 != 3) {
                                        z = z;
                                        iM35112fZsNJMl10 = 0;
                                        i4 = 0;
                                    } else {
                                        iM35112fZsNJMl4 = zzesVar.m35112fZsNJMl(8) + 25;
                                        iM35112fZsNJMl5 = zzesVar.m35112fZsNJMl(i10);
                                    }
                                    iM35112fZsNJMl10 = 0;
                                } else {
                                    iM35112fZsNJMl4 = zzesVar.m35112fZsNJMl(i12) + i10;
                                    iM35112fZsNJMl5 = zzesVar.m35112fZsNJMl(i10);
                                }
                                i4 = iM35112fZsNJMl4;
                                z = z;
                                iM35112fZsNJMl10 = iM35112fZsNJMl5;
                            } else {
                                int iM35112fZsNJMl12 = zzesVar.m35112fZsNJMl(3);
                                if (iM35112fZsNJMl12 != 0) {
                                    i4 = iM35112fZsNJMl12 + 2;
                                    iM35112fZsNJMl10 = 0;
                                } else {
                                    z = true;
                                    iM35112fZsNJMl10 = 0;
                                    i4 = 0;
                                }
                            }
                            if (i4 == 0 || paint2 == null) {
                                i5 = i12;
                            } else {
                                int i16 = i9 + 1;
                                float f2 = i9;
                                if (bArr4 != 0) {
                                    iM35112fZsNJMl10 = bArr4[iM35112fZsNJMl10];
                                }
                                paint2.setColor(iArr[iM35112fZsNJMl10]);
                                i5 = 2;
                                canvas.drawRect(i8, f2, i8 + i4, i16, paint2);
                            }
                            i8 += i4;
                            if (z) {
                                zzesVar.m35116qkFVOXoB();
                                continue;
                            } else {
                                i12 = i5;
                                z = z;
                                i10 = 4;
                            }
                            break;
                        }
                        break;
                    case 18:
                        int i17 = i8;
                        int i18 = 0;
                        while (true) {
                            int iM35112fZsNJMl13 = zzesVar.m35112fZsNJMl(8);
                            if (iM35112fZsNJMl13 != 0) {
                                i6 = i18;
                                iM35112fZsNJMl6 = i11;
                            } else if (zzesVar.m35114lCixm()) {
                                i6 = i18;
                                iM35112fZsNJMl6 = zzesVar.m35112fZsNJMl(7);
                                iM35112fZsNJMl13 = zzesVar.m35112fZsNJMl(8);
                            } else {
                                int iM35112fZsNJMl14 = zzesVar.m35112fZsNJMl(7);
                                if (iM35112fZsNJMl14 != 0) {
                                    i6 = i18;
                                    iM35112fZsNJMl6 = iM35112fZsNJMl14;
                                    iM35112fZsNJMl13 = 0;
                                } else {
                                    i6 = i11;
                                    iM35112fZsNJMl13 = 0;
                                    iM35112fZsNJMl6 = 0;
                                }
                            }
                            if (iM35112fZsNJMl6 == 0 || paint2 == null) {
                                i7 = i11;
                            } else {
                                paint2.setColor(iArr[iM35112fZsNJMl13]);
                                i7 = i11;
                                canvas.drawRect(i17, i9, i17 + iM35112fZsNJMl6, i9 + 1, paint2);
                            }
                            i17 += iM35112fZsNJMl6;
                            if (i6 != 0) {
                                i8 = i17;
                                continue;
                            } else {
                                i11 = i7;
                                i18 = i6;
                            }
                            break;
                        }
                        break;
                    default:
                        switch (iM35112fZsNJMl7) {
                            case 32:
                                bArrM29778lCixm3 = m29778lCixm(4, 4, zzesVar);
                                break;
                            case 33:
                                bArrM29778lCixm = m29778lCixm(4, 8, zzesVar);
                                break;
                            case 34:
                                bArrM29778lCixm2 = m29778lCixm(16, 8, zzesVar);
                                break;
                            default:
                                continue;
                        }
                        break;
                }
            } else {
                i9 += 2;
                i8 = i2;
            }
            paint2 = paint;
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static int[] m29781jtfZsNJMlC() {
        int[] iArr = new int[256];
        iArr[0] = 0;
        for (int i = 0; i < 256; i++) {
            if (i < 8) {
                iArr[i] = m29782qkFVOXoBRSAaY(63, 1 != (i & 1) ? 0 : 255, (i & 2) != 0 ? 255 : 0, (i & 4) == 0 ? 0 : 255);
            } else {
                int i2 = i & Sdk.SDKError.Reason.PRIVACY_URL_ERROR_VALUE;
                if (i2 == 0) {
                    iArr[i] = m29782qkFVOXoBRSAaY(255, (1 != (i & 1) ? 0 : 85) + ((i & 16) != 0 ? 170 : 0), ((i & 2) != 0 ? 85 : 0) + ((i & 32) != 0 ? 170 : 0), ((i & 4) == 0 ? 0 : 85) + ((i & 64) == 0 ? 0 : 170));
                } else if (i2 == 8) {
                    iArr[i] = m29782qkFVOXoBRSAaY(127, (1 != (i & 1) ? 0 : 85) + ((i & 16) != 0 ? 170 : 0), ((i & 2) != 0 ? 85 : 0) + ((i & 32) != 0 ? 170 : 0), ((i & 4) == 0 ? 0 : 85) + ((i & 64) == 0 ? 0 : 170));
                } else if (i2 == 128) {
                    iArr[i] = m29782qkFVOXoBRSAaY(255, (1 != (i & 1) ? 0 : 43) + 127 + ((i & 16) != 0 ? 85 : 0), ((i & 2) != 0 ? 43 : 0) + 127 + ((i & 32) != 0 ? 85 : 0), ((i & 4) == 0 ? 0 : 43) + 127 + ((i & 64) == 0 ? 0 : 85));
                } else if (i2 == 136) {
                    iArr[i] = m29782qkFVOXoBRSAaY(255, (1 != (i & 1) ? 0 : 43) + ((i & 16) != 0 ? 85 : 0), ((i & 2) != 0 ? 43 : 0) + ((i & 32) != 0 ? 85 : 0), ((i & 4) == 0 ? 0 : 43) + ((i & 64) == 0 ? 0 : 85));
                }
            }
        }
        return iArr;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static int m29782qkFVOXoBRSAaY(int i, int i2, int i3, int i4) {
        return (i << 24) | (i2 << 16) | (i3 << 8) | i4;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static int[] m29783oBRSAaY() {
        int[] iArr = new int[16];
        iArr[0] = 0;
        for (int i = 1; i < 16; i++) {
            int i2 = i & 4;
            int i3 = i & 2;
            int i4 = i & 1;
            if (i < 8) {
                iArr[i] = m29782qkFVOXoBRSAaY(255, 1 != i4 ? 0 : 255, i3 != 0 ? 255 : 0, i2 != 0 ? 255 : 0);
            } else {
                iArr[i] = m29782qkFVOXoBRSAaY(255, 1 != i4 ? 0 : 127, i3 != 0 ? 127 : 0, i2 == 0 ? 0 : 127);
            }
        }
        return iArr;
    }

    @Override // com.google.android.gms.internal.ads.zzanl
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo29772zyhKqkFVOX(byte[] bArr, int i, int i2, zzank zzankVar, zzdt zzdtVar) {
        boolean z;
        zzand zzandVar;
        Canvas canvas;
        char c;
        char c2;
        char c3;
        int i3;
        Canvas canvas2;
        int i4;
        zzanu zzanuVar;
        int iM35112fZsNJMl;
        int iM35112fZsNJMl2;
        int iM35112fZsNJMl3;
        int iM35112fZsNJMl4;
        int i5;
        int iM35112fZsNJMl5;
        zzes zzesVar = new zzes(bArr, i + i2);
        zzesVar.m35122jtfZsNJMlC(i);
        while (true) {
            z = true;
            if (zzesVar.m35117ixm() >= 48 && zzesVar.m35112fZsNJMl(8) == 15) {
                zzanw zzanwVar = this.f27648jtfZsNJMlC;
                int iM35112fZsNJMl6 = zzesVar.m35112fZsNJMl(8);
                int iM35112fZsNJMl7 = zzesVar.m35112fZsNJMl(16);
                int iM35112fZsNJMl8 = zzesVar.m35112fZsNJMl(16);
                int iM35125oBRSAaY = zzesVar.m35125oBRSAaY() + iM35112fZsNJMl8;
                if (iM35112fZsNJMl8 * 8 > zzesVar.m35117ixm()) {
                    zzeg.m34738ixm("DvbParser", "Data field length exceeds limit");
                    zzesVar.m35118puWeUzyhK(zzesVar.m35117ixm());
                } else {
                    switch (iM35112fZsNJMl6) {
                        case 16:
                            if (iM35112fZsNJMl7 == zzanwVar.f27637zyhKqkFVOX) {
                                zzans zzansVar = zzanwVar.f27634lCixm;
                                int iM35112fZsNJMl9 = zzesVar.m35112fZsNJMl(8);
                                int iM35112fZsNJMl10 = zzesVar.m35112fZsNJMl(4);
                                int iM35112fZsNJMl11 = zzesVar.m35112fZsNJMl(2);
                                zzesVar.m35118puWeUzyhK(2);
                                SparseArray sparseArray = new SparseArray();
                                for (int i6 = iM35112fZsNJMl8 - 2; i6 > 0; i6 -= 6) {
                                    int iM35112fZsNJMl12 = zzesVar.m35112fZsNJMl(8);
                                    zzesVar.m35118puWeUzyhK(8);
                                    sparseArray.put(iM35112fZsNJMl12, new zzant(zzesVar.m35112fZsNJMl(16), zzesVar.m35112fZsNJMl(16)));
                                }
                                zzans zzansVar2 = new zzans(iM35112fZsNJMl9, iM35112fZsNJMl10, iM35112fZsNJMl11, sparseArray);
                                if (zzansVar2.f27615EcrQTnpuWeUzy != 0) {
                                    zzanwVar.f27634lCixm = zzansVar2;
                                    zzanwVar.f27635ixm.clear();
                                    zzanwVar.f27633RSAaYb.clear();
                                    zzanwVar.f27640oBRSAaY.clear();
                                } else if (zzansVar != null) {
                                    if (zzansVar.f27617zyhKqkFVOX != zzansVar2.f27617zyhKqkFVOX) {
                                        zzanwVar.f27634lCixm = zzansVar2;
                                    }
                                }
                            }
                            break;
                        case 17:
                            zzans zzansVar3 = zzanwVar.f27634lCixm;
                            if (iM35112fZsNJMl7 == zzanwVar.f27637zyhKqkFVOX && zzansVar3 != null) {
                                int iM35112fZsNJMl13 = zzesVar.m35112fZsNJMl(8);
                                zzesVar.m35118puWeUzyhK(4);
                                boolean zM35114lCixm = zzesVar.m35114lCixm();
                                zzesVar.m35118puWeUzyhK(3);
                                int iM35112fZsNJMl14 = zzesVar.m35112fZsNJMl(16);
                                int iM35112fZsNJMl15 = zzesVar.m35112fZsNJMl(16);
                                int iM35112fZsNJMl16 = zzesVar.m35112fZsNJMl(3);
                                int iM35112fZsNJMl17 = zzesVar.m35112fZsNJMl(3);
                                zzesVar.m35118puWeUzyhK(2);
                                int iM35112fZsNJMl18 = zzesVar.m35112fZsNJMl(8);
                                int iM35112fZsNJMl19 = zzesVar.m35112fZsNJMl(8);
                                int iM35112fZsNJMl20 = zzesVar.m35112fZsNJMl(4);
                                int iM35112fZsNJMl21 = zzesVar.m35112fZsNJMl(2);
                                zzesVar.m35118puWeUzyhK(2);
                                int i7 = iM35112fZsNJMl8 - 10;
                                SparseArray sparseArray2 = new SparseArray();
                                while (i7 > 0) {
                                    int iM35112fZsNJMl22 = zzesVar.m35112fZsNJMl(16);
                                    int iM35112fZsNJMl23 = zzesVar.m35112fZsNJMl(2);
                                    int iM35112fZsNJMl24 = zzesVar.m35112fZsNJMl(2);
                                    int iM35112fZsNJMl25 = zzesVar.m35112fZsNJMl(12);
                                    zzesVar.m35118puWeUzyhK(4);
                                    int iM35112fZsNJMl26 = zzesVar.m35112fZsNJMl(12);
                                    int i8 = i7 - 6;
                                    if (iM35112fZsNJMl23 == 1) {
                                        i7 -= 8;
                                        iM35112fZsNJMl = zzesVar.m35112fZsNJMl(8);
                                        iM35112fZsNJMl2 = zzesVar.m35112fZsNJMl(8);
                                    } else if (iM35112fZsNJMl23 == 2) {
                                        iM35112fZsNJMl23 = 2;
                                        i7 -= 8;
                                        iM35112fZsNJMl = zzesVar.m35112fZsNJMl(8);
                                        iM35112fZsNJMl2 = zzesVar.m35112fZsNJMl(8);
                                    } else {
                                        i7 = i8;
                                        iM35112fZsNJMl = 0;
                                        iM35112fZsNJMl2 = 0;
                                    }
                                    sparseArray2.put(iM35112fZsNJMl22, new zzanv(iM35112fZsNJMl23, iM35112fZsNJMl24, iM35112fZsNJMl25, iM35112fZsNJMl26, iM35112fZsNJMl, iM35112fZsNJMl2));
                                }
                                zzanu zzanuVar2 = new zzanu(iM35112fZsNJMl13, zM35114lCixm, iM35112fZsNJMl14, iM35112fZsNJMl15, iM35112fZsNJMl16, iM35112fZsNJMl17, iM35112fZsNJMl18, iM35112fZsNJMl19, iM35112fZsNJMl20, iM35112fZsNJMl21, sparseArray2);
                                if (zzansVar3.f27615EcrQTnpuWeUzy == 0 && (zzanuVar = (zzanu) zzanwVar.f27635ixm.get(zzanuVar2.f27626zyhKqkFVOX)) != null) {
                                    int i9 = 0;
                                    while (true) {
                                        SparseArray sparseArray3 = zzanuVar.f27622fZsNJMl;
                                        if (i9 < sparseArray3.size()) {
                                            zzanuVar2.f27622fZsNJMl.put(sparseArray3.keyAt(i9), (zzanv) sparseArray3.valueAt(i9));
                                            i9++;
                                        }
                                    }
                                }
                                zzanwVar.f27635ixm.put(zzanuVar2.f27626zyhKqkFVOX, zzanuVar2);
                            }
                            break;
                        case 18:
                            if (iM35112fZsNJMl7 == zzanwVar.f27637zyhKqkFVOX) {
                                zzanp zzanpVarM29776EcrQTnpuWeUzy = m29776EcrQTnpuWeUzy(zzesVar, iM35112fZsNJMl8);
                                zzanwVar.f27633RSAaYb.put(zzanpVarM29776EcrQTnpuWeUzy.f27604zyhKqkFVOX, zzanpVarM29776EcrQTnpuWeUzy);
                            } else if (iM35112fZsNJMl7 == zzanwVar.f27632EcrQTnpuWeUzy) {
                                zzanp zzanpVarM29776EcrQTnpuWeUzy2 = m29776EcrQTnpuWeUzy(zzesVar, iM35112fZsNJMl8);
                                zzanwVar.f27638jtfZsNJMlC.put(zzanpVarM29776EcrQTnpuWeUzy2.f27604zyhKqkFVOX, zzanpVarM29776EcrQTnpuWeUzy2);
                            }
                            break;
                        case 19:
                            if (iM35112fZsNJMl7 == zzanwVar.f27637zyhKqkFVOX) {
                                zzanr zzanrVarM29779ixm = m29779ixm(zzesVar);
                                zzanwVar.f27640oBRSAaY.put(zzanrVarM29779ixm.f27614zyhKqkFVOX, zzanrVarM29779ixm);
                            } else if (iM35112fZsNJMl7 == zzanwVar.f27632EcrQTnpuWeUzy) {
                                zzanr zzanrVarM29779ixm2 = m29779ixm(zzesVar);
                                zzanwVar.f27639qkFVOXoBRSAaY.put(zzanrVarM29779ixm2.f27614zyhKqkFVOX, zzanrVarM29779ixm2);
                            }
                            break;
                        case 20:
                            if (iM35112fZsNJMl7 == zzanwVar.f27637zyhKqkFVOX) {
                                zzesVar.m35118puWeUzyhK(4);
                                boolean zM35114lCixm2 = zzesVar.m35114lCixm();
                                zzesVar.m35118puWeUzyhK(3);
                                int iM35112fZsNJMl27 = zzesVar.m35112fZsNJMl(16);
                                int iM35112fZsNJMl28 = zzesVar.m35112fZsNJMl(16);
                                if (zM35114lCixm2) {
                                    int iM35112fZsNJMl29 = zzesVar.m35112fZsNJMl(16);
                                    iM35112fZsNJMl3 = zzesVar.m35112fZsNJMl(16);
                                    iM35112fZsNJMl5 = zzesVar.m35112fZsNJMl(16);
                                    iM35112fZsNJMl4 = zzesVar.m35112fZsNJMl(16);
                                    i5 = iM35112fZsNJMl29;
                                } else {
                                    iM35112fZsNJMl3 = iM35112fZsNJMl27;
                                    iM35112fZsNJMl4 = iM35112fZsNJMl28;
                                    i5 = 0;
                                    iM35112fZsNJMl5 = 0;
                                }
                                zzanwVar.f27636puWeUzyhK = new zzanq(iM35112fZsNJMl27, iM35112fZsNJMl28, i5, iM35112fZsNJMl3, iM35112fZsNJMl5, iM35112fZsNJMl4);
                            }
                            break;
                    }
                    zzesVar.m35115RSAaYbLdHgwGP(iM35125oBRSAaY - zzesVar.m35125oBRSAaY());
                }
            }
        }
        zzanw zzanwVar2 = this.f27648jtfZsNJMlC;
        zzans zzansVar4 = zzanwVar2.f27634lCixm;
        if (zzansVar4 == null) {
            zzandVar = new zzand(zzgwm.m37552EcrQTnpuWeU(), -9223372036854775807L, -9223372036854775807L);
        } else {
            zzanq zzanqVar = zzanwVar2.f27636puWeUzyhK;
            if (zzanqVar == null) {
                zzanqVar = this.f27645RSAaYb;
            }
            Bitmap bitmap = this.f27649qkFVOXoBRSAaY;
            if (bitmap == null || zzanqVar.f27608zyhKqkFVOX + 1 != bitmap.getWidth() || zzanqVar.f27605EcrQTnpuWeUzy + 1 != this.f27649qkFVOXoBRSAaY.getHeight()) {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(zzanqVar.f27608zyhKqkFVOX + 1, zzanqVar.f27605EcrQTnpuWeUzy + 1, Bitmap.Config.ARGB_8888);
                this.f27649qkFVOXoBRSAaY = bitmapCreateBitmap;
                this.f27646ixm.setBitmap(bitmapCreateBitmap);
            }
            ArrayList arrayList = new ArrayList();
            SparseArray sparseArray4 = zzansVar4.f27616ixm;
            int i10 = 0;
            while (i10 < sparseArray4.size()) {
                Canvas canvas3 = this.f27646ixm;
                canvas3.save();
                zzant zzantVar = (zzant) sparseArray4.valueAt(i10);
                zzanu zzanuVar3 = (zzanu) zzanwVar2.f27635ixm.get(sparseArray4.keyAt(i10));
                int i11 = zzantVar.f27619zyhKqkFVOX + zzanqVar.f27607ixm;
                int i12 = zzantVar.f27618EcrQTnpuWeUzy + zzanqVar.f27610oBRSAaY;
                int i13 = zzanuVar3.f27624ixm;
                int i14 = i11 + i13;
                boolean z2 = z;
                int iMin = Math.min(i14, zzanqVar.f27606RSAaYb);
                int i15 = zzanuVar3.f27621RSAaYb;
                int i16 = i12 + i15;
                canvas3.clipRect(i11, i12, iMin, Math.min(i16, zzanqVar.f27609jtfZsNJMlC));
                int i17 = zzanuVar3.f27627jtfZsNJMlC;
                zzanp zzanpVar = (zzanp) zzanwVar2.f27633RSAaYb.get(i17);
                if (zzanpVar == null && (zzanpVar = (zzanp) zzanwVar2.f27638jtfZsNJMlC.get(i17)) == null) {
                    zzanpVar = this.f27650oBRSAaY;
                }
                SparseArray sparseArray5 = zzanuVar3.f27622fZsNJMl;
                SparseArray sparseArray6 = sparseArray4;
                int i18 = i10;
                int i19 = 0;
                while (i19 < sparseArray5.size()) {
                    int iKeyAt = sparseArray5.keyAt(i19);
                    int i20 = i19;
                    zzanv zzanvVar = (zzanv) sparseArray5.valueAt(i19);
                    SparseArray sparseArray7 = sparseArray5;
                    zzanr zzanrVar = (zzanr) zzanwVar2.f27640oBRSAaY.get(iKeyAt);
                    if (zzanrVar == null) {
                        zzanrVar = (zzanr) zzanwVar2.f27639qkFVOXoBRSAaY.get(iKeyAt);
                    }
                    if (zzanrVar != null) {
                        Paint paint = zzanrVar.f27611EcrQTnpuWeUzy ? null : this.f27647zyhKqkFVOX;
                        int i21 = zzanuVar3.f27629oBRSAaY;
                        int i22 = zzanvVar.f27631zyhKqkFVOX + i11;
                        int i23 = i12 + zzanvVar.f27630EcrQTnpuWeUzy;
                        canvas2 = canvas3;
                        int[] iArr = i21 == 3 ? zzanpVar.f27602RSAaYb : i21 == 2 ? zzanpVar.f27603ixm : zzanpVar.f27601EcrQTnpuWeUzy;
                        i4 = i14;
                        m29780puWeUzyhK(zzanrVar.f27613ixm, iArr, i21, i22, i23, paint, canvas2);
                        m29780puWeUzyhK(zzanrVar.f27612RSAaYb, iArr, i21, i22, i23 + 1, paint, canvas2);
                    } else {
                        canvas2 = canvas3;
                        i4 = i14;
                    }
                    i11 = i11;
                    i14 = i4;
                    i19 = i20 + 1;
                    i13 = i13;
                    canvas3 = canvas2;
                    sparseArray5 = sparseArray7;
                    zzanwVar2 = zzanwVar2;
                }
                zzanw zzanwVar3 = zzanwVar2;
                Canvas canvas4 = canvas3;
                int i24 = i11;
                int i25 = i13;
                int i26 = i14;
                float f = i12;
                float f2 = i24;
                if (zzanuVar3.f27620EcrQTnpuWeUzy) {
                    int i27 = zzanuVar3.f27629oBRSAaY;
                    if (i27 == 3) {
                        i3 = zzanpVar.f27602RSAaYb[zzanuVar3.f27628qkFVOXoBRSAaY];
                        c3 = 2;
                    } else {
                        c3 = 2;
                        i3 = i27 == 2 ? zzanpVar.f27603ixm[zzanuVar3.f27625puWeUzyhK] : zzanpVar.f27601EcrQTnpuWeUzy[zzanuVar3.f27623lCixm];
                    }
                    Paint paint2 = this.f27644EcrQTnpuWeUzy;
                    paint2.setColor(i3);
                    float f3 = i26;
                    c2 = c3;
                    c = 3;
                    canvas = canvas4;
                    canvas.drawRect(f2, f, f3, i16, paint2);
                } else {
                    canvas = canvas4;
                    c = 3;
                    c2 = 2;
                }
                zzcw zzcwVar = new zzcw();
                zzcwVar.m33336ixm(Bitmap.createBitmap(this.f27649qkFVOXoBRSAaY, i24, i12, i25, i15));
                float f4 = zzanqVar.f27608zyhKqkFVOX;
                zzcwVar.m33333lCixm(f2 / f4);
                zzcwVar.m33331fZsNJMl(0);
                float f5 = zzanqVar.f27605EcrQTnpuWeUzy;
                zzcwVar.m33341jtfZsNJMlC(f / f5, 0);
                zzcwVar.m33342qkFVOXoBRSAaY(0);
                zzcwVar.m33335qkFVOXoB(i25 / f4);
                zzcwVar.m33340zyhKq(i15 / f5);
                arrayList.add(zzcwVar.m33343OXoBRSAaYbL());
                canvas.drawColor(0, PorterDuff.Mode.CLEAR);
                canvas.restore();
                i10 = i18 + 1;
                z = z2;
                zzanwVar2 = zzanwVar3;
                sparseArray4 = sparseArray6;
            }
            zzandVar = new zzand(arrayList, -9223372036854775807L, -9223372036854775807L);
        }
        zzdtVar.mo29002RSAaYb(zzandVar);
    }
}
