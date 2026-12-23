package com.google.android.gms.internal.ads;

import com.applovin.shadow.okio.internal.Buffer;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Vector;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
final class zzazo {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static MessageDigest f28685EcrQTnpuWeUzy = null;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static boolean f28688zyhKqkFVOX = false;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final Object f28687ixm = new Object();

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final Object f28686RSAaYb = new Object();

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static final CountDownLatch f28689oBRSAaY = new CountDownLatch(1);

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static String m30642EcrQTnpuWeUzy(byte[] bArr, String str) {
        zzaze zzazeVarM30644ixm = m30644ixm(bArr, str);
        return zzazi.m30637zyhKqkFVOX(zzazeVarM30644ixm == null ? m30645puWeUzyhK(m30648qkFVOXoBRSAaY(Buffer.SEGMENTING_THRESHOLD).m39282fZsNJMl(), str, true) : ((zzazf) zzazeVarM30644ixm.m39587LdHgwGPDjtfZsNJM()).m39282fZsNJMl(), true);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static Vector m30643RSAaYb(byte[] bArr, int i) {
        int length = bArr.length;
        if (length <= 0) {
            return null;
        }
        int i2 = length + 254;
        Vector vector = new Vector();
        for (int i3 = 0; i3 < i2 / 255; i3++) {
            int i4 = i3 * 255;
            try {
                int length2 = bArr.length;
                if (length2 - i4 > 255) {
                    length2 = i4 + 255;
                }
                vector.add(Arrays.copyOfRange(bArr, i4, length2));
            } catch (IndexOutOfBoundsException unused) {
                return null;
            }
        }
        return vector;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static zzaze m30644ixm(byte[] bArr, String str) {
        Vector vectorM30643RSAaYb = m30643RSAaYb(bArr, 255);
        if (vectorM30643RSAaYb == null || vectorM30643RSAaYb.isEmpty()) {
            return null;
        }
        zzaze zzazeVarM30628SAaYbLdH = zzazf.m30628SAaYbLdH();
        int size = vectorM30643RSAaYb.size();
        for (int i = 0; i < size; i++) {
            zzazeVarM30628SAaYbLdH.m30625Cixm(zzida.m39347LdHgwGPDjtfZsNJM(m30645puWeUzyhK((byte[]) vectorM30643RSAaYb.get(i), str, false), 0, 256));
        }
        byte[] bArrM30649oBRSAaY = m30649oBRSAaY(bArr);
        zzida zzidaVar = zzida.f43338EcrQTnpuWeUz;
        zzazeVarM30628SAaYbLdH.m30623XoBRSAaYbLdHgw(zzida.m39347LdHgwGPDjtfZsNJM(bArrM30649oBRSAaY, 0, bArrM30649oBRSAaY.length));
        return zzazeVarM30628SAaYbLdH;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static byte[] m30645puWeUzyhK(byte[] bArr, String str, boolean z) {
        byte[] bArrArray;
        int length = bArr.length;
        int i = true != z ? 255 : 239;
        if (length > i) {
            bArr = m30648qkFVOXoBRSAaY(Buffer.SEGMENTING_THRESHOLD).m39282fZsNJMl();
        }
        int i2 = i + 1;
        int length2 = bArr.length;
        byte b = (byte) length2;
        if (length2 < i) {
            byte[] bArr2 = new byte[i - length2];
            new SecureRandom().nextBytes(bArr2);
            bArrArray = ByteBuffer.allocate(i2).put(b).put(bArr).put(bArr2).array();
        } else {
            bArrArray = ByteBuffer.allocate(i2).put(b).put(bArr).array();
        }
        if (z) {
            bArrArray = ByteBuffer.allocate(256).put(m30649oBRSAaY(bArrArray)).put(bArrArray).array();
        }
        byte[] bArr3 = new byte[256];
        zzazp[] zzazpVarArr = new zzbac().f28815ixm;
        int length3 = zzazpVarArr.length;
        for (int i3 = 0; i3 < 12; i3++) {
            zzazpVarArr[i3].mo30650zyhKqkFVOX(bArrArray, bArr3);
        }
        if (str != null && str.length() > 0) {
            if (str.length() > 32) {
                str = str.substring(0, 32);
            }
            new zzazg(str.getBytes("UTF-8")).m30633zyhKqkFVOX(bArr3);
        }
        return bArr3;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static void m30646zyhKqkFVOX() {
        synchronized (f28686RSAaYb) {
            try {
                if (!f28688zyhKqkFVOX) {
                    f28688zyhKqkFVOX = true;
                    new Thread(new zzazn(null)).start();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static zzaym m30648qkFVOXoBRSAaY(int i) {
        zzaxm zzaxmVarM30494hKqkFVOXoB = zzaym.m30494hKqkFVOXoB();
        zzaxmVarM30494hKqkFVOXoB.m30384fZsNJMlCix(4096L);
        return (zzaym) zzaxmVarM30494hKqkFVOXoB.m39587LdHgwGPDjtfZsNJM();
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static byte[] m30649oBRSAaY(byte[] bArr) {
        byte[] bArrDigest;
        MessageDigest messageDigest;
        synchronized (f28687ixm) {
            try {
                m30646zyhKqkFVOX();
                MessageDigest messageDigest2 = null;
                try {
                    if (f28689oBRSAaY.await(2L, TimeUnit.SECONDS) && (messageDigest = f28685EcrQTnpuWeUzy) != null) {
                        messageDigest2 = messageDigest;
                    }
                } catch (InterruptedException unused) {
                }
                if (messageDigest2 == null) {
                    throw new NoSuchAlgorithmException("Cannot compute hash");
                }
                messageDigest2.reset();
                messageDigest2.update(bArr);
                bArrDigest = f28685EcrQTnpuWeUzy.digest();
            } catch (Throwable th) {
                throw th;
            }
        }
        return bArrDigest;
    }
}
