package com.google.android.gms.internal.play_billing;

import com.google.android.gms.internal.play_billing.zzdq;
import com.google.android.gms.internal.play_billing.zzdr;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzdr<MessageType extends zzdr<MessageType, BuilderType>, BuilderType extends zzdq<MessageType, BuilderType>> implements zzgj {
    protected transient int zza = 0;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static void m44065RSAaYb(Iterable iterable, List list) {
        Charset charset = zzfm.f47150zyhKqkFVOX;
        int size = ((Collection) iterable).size();
        if (list instanceof ArrayList) {
            ((ArrayList) list).ensureCapacity(list.size() + size);
        } else if (list instanceof zzgr) {
            ((zzgr) list).m44339jtfZsNJMlC(list.size() + size);
        }
        int size2 = list.size();
        List list2 = (List) iterable;
        int size3 = list2.size();
        for (int i = 0; i < size3; i++) {
            Object obj = list2.get(i);
            if (obj == null) {
                String str = "Element at index " + (list.size() - size2) + " is null.";
                int size4 = list.size();
                while (true) {
                    size4--;
                    if (size4 < size2) {
                        throw new NullPointerException(str);
                    }
                    list.remove(size4);
                }
            } else {
                list.add(obj);
            }
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final byte[] m44066EcrQTnpuWeUzy() {
        try {
            int iMo44239lCixm = mo44239lCixm();
            byte[] bArr = new byte[iMo44239lCixm];
            Logger logger = zzen.f47068EcrQTnpuWeUzy;
            zzek zzekVar = new zzek(bArr, 0, iMo44239lCixm);
            mo44244zyhKqkFVOX(zzekVar);
            zzekVar.m44139EcrQTnpuWeUzy();
            return bArr;
        } catch (IOException e) {
            throw new RuntimeException("Serializing " + getClass().getName() + " to a byte array threw an IOException (should never happen).", e);
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public int mo44067ixm(zzgt zzgtVar) {
        throw null;
    }

    @Override // com.google.android.gms.internal.play_billing.zzgj
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final zzeg mo44068jtfZsNJMlC() {
        try {
            int iMo44239lCixm = mo44239lCixm();
            zzeg zzegVar = zzeg.f47059EcrQTnpuWeUz;
            byte[] bArr = new byte[iMo44239lCixm];
            Logger logger = zzen.f47068EcrQTnpuWeUzy;
            zzek zzekVar = new zzek(bArr, 0, iMo44239lCixm);
            mo44244zyhKqkFVOX(zzekVar);
            return zzec.m44103zyhKqkFVOX(zzekVar, bArr);
        } catch (IOException e) {
            throw new RuntimeException("Serializing " + getClass().getName() + " to a ByteString threw an IOException (should never happen).", e);
        }
    }
}
