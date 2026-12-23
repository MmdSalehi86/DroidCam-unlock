package com.google.android.gms.internal.ads;

import com.inmobi.media.core.config.models.AdConfig;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
public final class zzuc extends zzcp {
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public static void m41013RSAaYbLdHgwGP(int i, ByteBuffer byteBuffer) {
        float f = (float) (((double) i) * 4.656612875245797E-10d);
        byteBuffer.putInt(Float.isNaN(f) ? 0 : Float.floatToIntBits(f));
    }

    @Override // com.google.android.gms.internal.ads.zzcp
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public final zzcl mo33005YbLdHgwGPDjtfZsN(zzcl zzclVar) throws zzcn {
        int i = zzclVar.f31999ixm;
        if (zzfl.m35673RSAaYb(i)) {
            return i != 4 ? new zzcl(zzclVar.f32000zyhKqkFVOX, zzclVar.f31997EcrQTnpuWeUzy, 4) : zzcl.f31996oBRSAaY;
        }
        throw new zzcn("Unhandled input format:", zzclVar);
    }

    @Override // com.google.android.gms.internal.ads.zzco
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public final void mo32945jtfZsNJMlC(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferM33003lCixm;
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i = iLimit - iPosition;
        int i2 = this.f32797EcrQTnpuWeUzy.f31999ixm;
        if (i2 == 2) {
            byteBufferM33003lCixm = m33003lCixm(i + i);
            while (iPosition < iLimit) {
                m41013RSAaYbLdHgwGP(byteBuffer.getShort(iPosition) << 16, byteBufferM33003lCixm);
                iPosition += 2;
            }
        } else if (i2 == 3) {
            byteBufferM33003lCixm = m33003lCixm(i * 4);
            while (iPosition < iLimit) {
                m41013RSAaYbLdHgwGP(((byteBuffer.get(iPosition) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) - 128) << 24, byteBufferM33003lCixm);
                iPosition++;
            }
        } else if (i2 == 21) {
            byteBufferM33003lCixm = m33003lCixm((i / 3) * 4);
            while (iPosition < iLimit) {
                m41013RSAaYbLdHgwGP(zzhah.m37726oBRSAaY(byteBuffer.get(iPosition + 2), byteBuffer.get(iPosition + 1), byteBuffer.get(iPosition), (byte) 0), byteBufferM33003lCixm);
                iPosition += 3;
            }
        } else if (i2 == 22) {
            byteBufferM33003lCixm = m33003lCixm(i);
            while (iPosition < iLimit) {
                m41013RSAaYbLdHgwGP(byteBuffer.getInt(iPosition), byteBufferM33003lCixm);
                iPosition += 4;
            }
        } else if (i2 == 268435456) {
            byteBufferM33003lCixm = m33003lCixm(i + i);
            while (iPosition < iLimit) {
                m41013RSAaYbLdHgwGP(Short.reverseBytes(byteBuffer.getShort(iPosition)) << 16, byteBufferM33003lCixm);
                iPosition += 2;
            }
        } else if (i2 == 1342177280) {
            byteBufferM33003lCixm = m33003lCixm((i / 3) * 4);
            while (iPosition < iLimit) {
                m41013RSAaYbLdHgwGP(zzhah.m37726oBRSAaY(byteBuffer.get(iPosition), byteBuffer.get(iPosition + 1), byteBuffer.get(iPosition + 2), (byte) 0), byteBufferM33003lCixm);
                iPosition += 3;
            }
        } else if (i2 == 1610612736) {
            byteBufferM33003lCixm = m33003lCixm(i);
            while (iPosition < iLimit) {
                m41013RSAaYbLdHgwGP(Integer.reverseBytes(byteBuffer.getInt(iPosition)), byteBufferM33003lCixm);
                iPosition += 4;
            }
        } else {
            if (i2 != 1879048192) {
                throw new IllegalStateException();
            }
            byteBufferM33003lCixm = m33003lCixm(i / 2);
            while (iPosition < iLimit) {
                byteBufferM33003lCixm.putFloat((float) byteBuffer.getDouble(iPosition));
                iPosition += 8;
            }
        }
        byteBuffer.position(byteBuffer.limit());
        byteBufferM33003lCixm.flip();
    }
}
