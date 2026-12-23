package com.google.android.gms.internal.ads;

import com.inmobi.media.core.config.models.AdConfig;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcv extends zzcp {
    @Override // com.google.android.gms.internal.ads.zzcp
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public final zzcl mo33005YbLdHgwGPDjtfZsN(zzcl zzclVar) throws zzcn {
        int i = zzclVar.f31999ixm;
        if (zzfl.m35673RSAaYb(i)) {
            return i != 2 ? new zzcl(zzclVar.f32000zyhKqkFVOX, zzclVar.f31997EcrQTnpuWeUzy, 2) : zzcl.f31996oBRSAaY;
        }
        throw new zzcn("Unhandled input format:", zzclVar);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0039  */
    @Override // com.google.android.gms.internal.ads.zzco
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public final void mo32945jtfZsNJMlC(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i = iLimit - iPosition;
        int i2 = this.f32797EcrQTnpuWeUzy.f31999ixm;
        if (i2 == 3) {
            i += i;
        } else if (i2 == 4) {
            i /= 2;
        } else {
            if (i2 != 21) {
                if (i2 == 22) {
                    i /= 2;
                } else if (i2 != 268435456) {
                    if (i2 != 1342177280) {
                        if (i2 == 1610612736) {
                            i /= 2;
                        } else {
                            if (i2 != 1879048192) {
                                throw new IllegalStateException();
                            }
                            i /= 4;
                        }
                    }
                }
            }
            i /= 3;
            i += i;
        }
        ByteBuffer byteBufferM33003lCixm = m33003lCixm(i);
        int i3 = this.f32797EcrQTnpuWeUzy.f31999ixm;
        if (i3 == 3) {
            while (iPosition < iLimit) {
                byteBufferM33003lCixm.put((byte) 0);
                byteBufferM33003lCixm.put((byte) ((byteBuffer.get(iPosition) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) - 128));
                iPosition++;
            }
        } else if (i3 == 4) {
            while (iPosition < iLimit) {
                float f = byteBuffer.getFloat(iPosition);
                String str = zzfl.f39469zyhKqkFVOX;
                short sMax = (short) (Math.max(-1.0f, Math.min(f, 1.0f)) * 32767.0f);
                byteBufferM33003lCixm.put((byte) (sMax & 255));
                byteBufferM33003lCixm.put((byte) ((sMax >> 8) & 255));
                iPosition += 4;
            }
        } else if (i3 == 21) {
            while (iPosition < iLimit) {
                byteBufferM33003lCixm.put(byteBuffer.get(iPosition + 1));
                byteBufferM33003lCixm.put(byteBuffer.get(iPosition + 2));
                iPosition += 3;
            }
        } else if (i3 == 22) {
            while (iPosition < iLimit) {
                byteBufferM33003lCixm.put(byteBuffer.get(iPosition + 2));
                byteBufferM33003lCixm.put(byteBuffer.get(iPosition + 3));
                iPosition += 4;
            }
        } else if (i3 == 268435456) {
            while (iPosition < iLimit) {
                byteBufferM33003lCixm.put(byteBuffer.get(iPosition + 1));
                byteBufferM33003lCixm.put(byteBuffer.get(iPosition));
                iPosition += 2;
            }
        } else if (i3 == 1342177280) {
            while (iPosition < iLimit) {
                byteBufferM33003lCixm.put(byteBuffer.get(iPosition + 1));
                byteBufferM33003lCixm.put(byteBuffer.get(iPosition));
                iPosition += 3;
            }
        } else if (i3 == 1610612736) {
            while (iPosition < iLimit) {
                byteBufferM33003lCixm.put(byteBuffer.get(iPosition + 1));
                byteBufferM33003lCixm.put(byteBuffer.get(iPosition));
                iPosition += 4;
            }
        } else {
            if (i3 != 1879048192) {
                throw new IllegalStateException();
            }
            while (iPosition < iLimit) {
                short sM35692OXoBRSAa = (short) (zzfl.m35692OXoBRSAa(byteBuffer.getDouble(iPosition), -1.0d, 1.0d) * 32767.0d);
                byteBufferM33003lCixm.put((byte) (sM35692OXoBRSAa & 255));
                byteBufferM33003lCixm.put((byte) ((sM35692OXoBRSAa >> 8) & 255));
                iPosition += 8;
            }
        }
        byteBuffer.position(byteBuffer.limit());
        byteBufferM33003lCixm.flip();
    }
}
