package com.google.android.gms.internal.ads;

import android.util.Base64;
import com.vungle.ads.internal.protos.Sdk;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgha {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzgqh f40811EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public MessageDigest f40814zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public SecureRandom f40815oBRSAaY;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Object f40813ixm = new Object();

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public boolean f40812RSAaYb = false;

    public zzgha(zzgqh zzgqhVar) {
        this.f40811EcrQTnpuWeUzy = zzgqhVar;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final synchronized void m37010EcrQTnpuWeUzy(SecureRandom secureRandom) {
        zzgqf zzgqfVarM37255zyhKqkFVOX = this.f40811EcrQTnpuWeUzy.m37255zyhKqkFVOX(Sdk.SDKError.Reason.AD_CONSUMED_VALUE);
        try {
            try {
                try {
                    zzgqfVarM37255zyhKqkFVOX.m37251zyhKqkFVOX();
                    this.f40815oBRSAaY = secureRandom;
                    this.f40814zyhKqkFVOX = MessageDigest.getInstance("MD5");
                    this.f40812RSAaYb = true;
                } catch (Throwable th) {
                    zzgqfVarM37255zyhKqkFVOX.m37249EcrQTnpuWeUzy(th);
                    throw th;
                }
            } catch (NoSuchAlgorithmException e) {
                zzgqfVarM37255zyhKqkFVOX.m37249EcrQTnpuWeUzy(e);
            }
            zzgqfVarM37255zyhKqkFVOX.m37250ixm();
        } catch (Throwable th2) {
            zzgqfVarM37255zyhKqkFVOX.m37250ixm();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final byte[] m37011RSAaYb(byte[] bArr, String str, boolean z) {
        int length = bArr.length;
        int i = true != z ? 255 : 239;
        zzgtj.m37387zyhKqkFVOX(length <= i);
        ByteBuffer byteBufferPut = ByteBuffer.allocate(i + 1).put((byte) length);
        if (length < i) {
            int i2 = i - length;
            byte[] bArr2 = new byte[i2];
            this.f40815oBRSAaY.nextBytes(bArr2);
            bArr = Arrays.copyOf(bArr, length + i2);
            System.arraycopy(bArr2, 0, bArr, length, i2);
        }
        byte[] bArrArray = byteBufferPut.put(bArr).array();
        if (z) {
            bArrArray = ByteBuffer.allocate(256).put(m37016oBRSAaY(bArrArray)).put(bArrArray).array();
        }
        byte[] bArr3 = new byte[256];
        zzghd[] zzghdVarArr = new zzghq().f40936ixm;
        int length2 = zzghdVarArr.length;
        for (int i3 = 0; i3 < 12; i3++) {
            zzghdVarArr[i3].mo37019zyhKqkFVOX(bArrArray, bArr3);
        }
        if (!zzgua.m37410ixm(str)) {
            new zzghc(str.length() > 32 ? str.substring(0, 32).getBytes(StandardCharsets.UTF_8) : str.getBytes(StandardCharsets.UTF_8)).m37018zyhKqkFVOX(bArr3);
        }
        return bArr3;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final synchronized boolean m37012ixm() {
        return this.f40812RSAaYb;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m37013zyhKqkFVOX() {
        if (m37012ixm()) {
            return;
        }
        m37010EcrQTnpuWeUzy(new SecureRandom());
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final zzaze m37014jtfZsNJMlC(byte[] bArr, String str) {
        zzaze zzazeVarM30628SAaYbLdH = zzazf.m30628SAaYbLdH();
        byte[] bArrM37016oBRSAaY = m37016oBRSAaY(bArr);
        zzida zzidaVar = zzida.f43338EcrQTnpuWeUz;
        zzazeVarM30628SAaYbLdH.m30623XoBRSAaYbLdHgw(zzida.m39347LdHgwGPDjtfZsNJM(bArrM37016oBRSAaY, 0, bArrM37016oBRSAaY.length));
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (true) {
            int length = bArr.length;
            if (i >= ((length - 1) / 255) + 1) {
                break;
            }
            int i2 = i * 255;
            int i3 = i2 + 255;
            if (length > i3) {
                length = i3;
            }
            arrayList.add(Arrays.copyOfRange(bArr, i2, length));
            i++;
        }
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            zzazeVarM30628SAaYbLdH.m30625Cixm(zzida.m39347LdHgwGPDjtfZsNJM(m37011RSAaYb((byte[]) obj, str, false), 0, 256));
        }
        return zzazeVarM30628SAaYbLdH;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final String m37015qkFVOXoBRSAaY(int i, String str) {
        zzaxm zzaxmVarM30494hKqkFVOXoB = zzaym.m30494hKqkFVOXoB();
        zzaxmVarM30494hKqkFVOXoB.m30384fZsNJMlCix(i);
        return Base64.encodeToString(m37011RSAaYb(((zzaym) zzaxmVarM30494hKqkFVOXoB.m39587LdHgwGPDjtfZsNJM()).m39282fZsNJMl(), str, true), 11);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final byte[] m37016oBRSAaY(byte[] bArr) {
        byte[] bArrDigest;
        synchronized (this.f40813ixm) {
            this.f40814zyhKqkFVOX.reset();
            this.f40814zyhKqkFVOX.update(bArr);
            bArrDigest = this.f40814zyhKqkFVOX.digest();
        }
        return bArrDigest;
    }
}
