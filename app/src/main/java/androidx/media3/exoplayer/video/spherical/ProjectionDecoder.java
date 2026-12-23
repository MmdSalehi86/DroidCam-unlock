package androidx.media3.exoplayer.video.spherical;

import androidx.media3.common.util.ParsableBitArray;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import java.util.ArrayList;
import java.util.zip.Inflater;

/* JADX INFO: loaded from: classes.dex */
final class ProjectionDecoder {
    private ProjectionDecoder() {
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static int m11980EcrQTnpuWeUzy(int i) {
        return (-(i & 1)) ^ (i >> 1);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static Projection.Mesh m11981RSAaYb(ParsableByteArray parsableByteArray) {
        int iM8268zyhKqkFVOX = parsableByteArray.m8268zyhKqkFVOX();
        Projection.Mesh mesh = null;
        if (iM8268zyhKqkFVOX > 10000) {
            return null;
        }
        float[] fArr = new float[iM8268zyhKqkFVOX];
        for (int i = 0; i < iM8268zyhKqkFVOX; i++) {
            fArr[i] = parsableByteArray.m8232EcrQTnpuWeU();
        }
        int iM8268zyhKqkFVOX2 = parsableByteArray.m8268zyhKqkFVOX();
        if (iM8268zyhKqkFVOX2 > 32000) {
            return null;
        }
        double d = 2.0d;
        double dLog = Math.log(2.0d);
        int iCeil = (int) Math.ceil(Math.log(((double) iM8268zyhKqkFVOX) * 2.0d) / dLog);
        ParsableBitArray parsableBitArray = new ParsableBitArray(parsableByteArray.m8269oBRSAaY());
        int i2 = 8;
        parsableBitArray.m8211EcrQTnpuWeU(parsableByteArray.m8264jtfZsNJMlC() * 8);
        float[] fArr2 = new float[iM8268zyhKqkFVOX2 * 5];
        int[] iArr = new int[5];
        int i3 = 0;
        int i4 = 0;
        while (i3 < iM8268zyhKqkFVOX2) {
            Projection.Mesh mesh2 = mesh;
            int i5 = 0;
            while (i5 < 5) {
                int iM11980EcrQTnpuWeUzy = iArr[i5] + m11980EcrQTnpuWeUzy(parsableBitArray.m8217puWeUzyhK(iCeil));
                if (iM11980EcrQTnpuWeUzy >= iM8268zyhKqkFVOX || iM11980EcrQTnpuWeUzy < 0) {
                    return mesh2;
                }
                fArr2[i4] = fArr[iM11980EcrQTnpuWeUzy];
                iArr[i5] = iM11980EcrQTnpuWeUzy;
                i5++;
                i4++;
            }
            i3++;
            mesh = mesh2;
        }
        Projection.Mesh mesh3 = mesh;
        parsableBitArray.m8211EcrQTnpuWeU((parsableBitArray.m8225oBRSAaY() + 7) & (-8));
        int i6 = 32;
        int iM8217puWeUzyhK = parsableBitArray.m8217puWeUzyhK(32);
        Projection.SubMesh[] subMeshArr = new Projection.SubMesh[iM8217puWeUzyhK];
        int i7 = 0;
        while (i7 < iM8217puWeUzyhK) {
            int iM8217puWeUzyhK2 = parsableBitArray.m8217puWeUzyhK(i2);
            int iM8217puWeUzyhK3 = parsableBitArray.m8217puWeUzyhK(i2);
            int iM8217puWeUzyhK4 = parsableBitArray.m8217puWeUzyhK(i6);
            if (iM8217puWeUzyhK4 > 128000) {
                return mesh3;
            }
            int i8 = iM8217puWeUzyhK;
            int iCeil2 = (int) Math.ceil(Math.log(((double) iM8268zyhKqkFVOX2) * d) / dLog);
            float[] fArr3 = new float[iM8217puWeUzyhK4 * 3];
            float[] fArr4 = new float[iM8217puWeUzyhK4 * 2];
            int i9 = 0;
            int i10 = 0;
            while (i9 < iM8217puWeUzyhK4) {
                int iM11980EcrQTnpuWeUzy2 = i10 + m11980EcrQTnpuWeUzy(parsableBitArray.m8217puWeUzyhK(iCeil2));
                if (iM11980EcrQTnpuWeUzy2 < 0 || iM11980EcrQTnpuWeUzy2 >= iM8268zyhKqkFVOX2) {
                    return mesh3;
                }
                int i11 = i9 * 3;
                int i12 = iM11980EcrQTnpuWeUzy2 * 5;
                fArr3[i11] = fArr2[i12];
                fArr3[i11 + 1] = fArr2[i12 + 1];
                fArr3[i11 + 2] = fArr2[i12 + 2];
                int i13 = i9 * 2;
                fArr4[i13] = fArr2[i12 + 3];
                fArr4[i13 + 1] = fArr2[i12 + 4];
                i9++;
                i10 = iM11980EcrQTnpuWeUzy2;
            }
            subMeshArr[i7] = new Projection.SubMesh(iM8217puWeUzyhK2, fArr3, fArr4, iM8217puWeUzyhK3);
            i7++;
            iM8217puWeUzyhK = i8;
            i6 = 32;
            d = 2.0d;
            i2 = 8;
        }
        return new Projection.Mesh(subMeshArr);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static boolean m11982ixm(ParsableByteArray parsableByteArray) {
        parsableByteArray.m8261ixm(4);
        int iM8268zyhKqkFVOX = parsableByteArray.m8268zyhKqkFVOX();
        parsableByteArray.m8246x6428a58a(0);
        return iM8268zyhKqkFVOX == 1886547818;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static Projection m11983zyhKqkFVOX(byte[] bArr, int i) {
        ArrayList arrayListM11984jtfZsNJMlC;
        ParsableByteArray parsableByteArray = new ParsableByteArray(bArr);
        try {
            arrayListM11984jtfZsNJMlC = m11982ixm(parsableByteArray) ? m11984jtfZsNJMlC(parsableByteArray) : m11986oBRSAaY(parsableByteArray);
        } catch (ArrayIndexOutOfBoundsException unused) {
            arrayListM11984jtfZsNJMlC = null;
        }
        if (arrayListM11984jtfZsNJMlC == null) {
            return null;
        }
        int size = arrayListM11984jtfZsNJMlC.size();
        if (size == 1) {
            return new Projection((Projection.Mesh) arrayListM11984jtfZsNJMlC.get(0), i);
        }
        if (size != 2) {
            return null;
        }
        return new Projection((Projection.Mesh) arrayListM11984jtfZsNJMlC.get(0), (Projection.Mesh) arrayListM11984jtfZsNJMlC.get(1), i);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static ArrayList m11984jtfZsNJMlC(ParsableByteArray parsableByteArray) {
        int iM8268zyhKqkFVOX;
        parsableByteArray.m8261ixm(8);
        int iM8264jtfZsNJMlC = parsableByteArray.m8264jtfZsNJMlC();
        int iM8266qkFVOXoBRSAaY = parsableByteArray.m8266qkFVOXoBRSAaY();
        while (iM8264jtfZsNJMlC < iM8266qkFVOXoBRSAaY && (iM8268zyhKqkFVOX = parsableByteArray.m8268zyhKqkFVOX() + iM8264jtfZsNJMlC) > iM8264jtfZsNJMlC && iM8268zyhKqkFVOX <= iM8266qkFVOXoBRSAaY) {
            int iM8268zyhKqkFVOX2 = parsableByteArray.m8268zyhKqkFVOX();
            if (iM8268zyhKqkFVOX2 == 2037673328 || iM8268zyhKqkFVOX2 == 1836279920) {
                parsableByteArray.m8271Cixm(iM8268zyhKqkFVOX);
                return m11986oBRSAaY(parsableByteArray);
            }
            parsableByteArray.m8246x6428a58a(iM8268zyhKqkFVOX);
            iM8264jtfZsNJMlC = iM8268zyhKqkFVOX;
        }
        return null;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static ArrayList m11985qkFVOXoBRSAaY(ParsableByteArray parsableByteArray) {
        ArrayList arrayList = new ArrayList();
        int iM8264jtfZsNJMlC = parsableByteArray.m8264jtfZsNJMlC();
        int iM8266qkFVOXoBRSAaY = parsableByteArray.m8266qkFVOXoBRSAaY();
        while (iM8264jtfZsNJMlC < iM8266qkFVOXoBRSAaY) {
            int iM8268zyhKqkFVOX = parsableByteArray.m8268zyhKqkFVOX() + iM8264jtfZsNJMlC;
            if (iM8268zyhKqkFVOX <= iM8264jtfZsNJMlC || iM8268zyhKqkFVOX > iM8266qkFVOXoBRSAaY) {
                return null;
            }
            if (parsableByteArray.m8268zyhKqkFVOX() == 1835365224) {
                Projection.Mesh meshM11981RSAaYb = m11981RSAaYb(parsableByteArray);
                if (meshM11981RSAaYb == null) {
                    return null;
                }
                arrayList.add(meshM11981RSAaYb);
            }
            parsableByteArray.m8246x6428a58a(iM8268zyhKqkFVOX);
            iM8264jtfZsNJMlC = iM8268zyhKqkFVOX;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static ArrayList m11986oBRSAaY(ParsableByteArray parsableByteArray) {
        if (parsableByteArray.m8236EcrQTnpuWeU() != 0) {
            return null;
        }
        parsableByteArray.m8261ixm(7);
        int iM8268zyhKqkFVOX = parsableByteArray.m8268zyhKqkFVOX();
        if (iM8268zyhKqkFVOX == 1684433976) {
            ParsableByteArray parsableByteArray2 = new ParsableByteArray();
            Inflater inflater = new Inflater(true);
            try {
                if (!Util.m8374HgwGPDjtf(parsableByteArray, parsableByteArray2, inflater)) {
                    inflater.end();
                    return null;
                }
                inflater.end();
                parsableByteArray = parsableByteArray2;
            } catch (Throwable th) {
                inflater.end();
                throw th;
            }
        } else if (iM8268zyhKqkFVOX != 1918990112) {
            return null;
        }
        return m11985qkFVOXoBRSAaY(parsableByteArray);
    }
}
