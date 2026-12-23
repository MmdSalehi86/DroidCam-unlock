package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes2.dex */
public final class zztg extends zzcp {

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public zzhaf f44651fZsNJMl;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public zzhaf f44652lCixm;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final void m40927RSAaYbLdHgwGP(zzhaf zzhafVar) {
        this.f44652lCixm = zzhafVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcp
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public final void mo33004qkFVOXoB(zzcm zzcmVar) {
        this.f44651fZsNJMl = this.f44652lCixm;
    }

    @Override // com.google.android.gms.internal.ads.zzcp
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public final zzcl mo33005YbLdHgwGPDjtfZsN(zzcl zzclVar) throws zzcn {
        zzhaf zzhafVar = this.f44652lCixm;
        if (zzhafVar == null) {
            return zzcl.f31996oBRSAaY;
        }
        int i = zzclVar.f31999ixm;
        if (!zzfl.m35673RSAaYb(i)) {
            throw new zzcn("Unhandled input format:", zzclVar);
        }
        int iM37717puWeUzyhK = zzhafVar.m37717puWeUzyhK();
        int i2 = zzclVar.f31997EcrQTnpuWeUzy;
        boolean z = i2 != iM37717puWeUzyhK;
        int i3 = 0;
        while (i3 < iM37717puWeUzyhK) {
            int iM37716lCixm = zzhafVar.m37716lCixm(i3);
            if (iM37716lCixm >= i2) {
                String string = zzhafVar.toString();
                StringBuilder sb = new StringBuilder(string.length() + 59);
                sb.append("Channel map (");
                sb.append(string);
                sb.append(") trying to access non-existent input channel.");
                throw new zzcn(sb.toString(), zzclVar);
            }
            z |= iM37716lCixm != i3;
            i3++;
        }
        return z ? new zzcl(zzclVar.f32000zyhKqkFVOX, iM37717puWeUzyhK, i) : zzcl.f31996oBRSAaY;
    }

    @Override // com.google.android.gms.internal.ads.zzcp
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q */
    public final void mo33006zyhKq() {
        this.f44651fZsNJMl = null;
        this.f44652lCixm = null;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0083  */
    /* JADX WARN: Code duplicated, block: B:29:0x008c  */
    /* JADX WARN: Code duplicated, block: B:31:0x0094  */
    /* JADX WARN: Code duplicated, block: B:32:0x0096  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:40:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:45:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:50:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:53:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:55:0x0101  */
    /* JADX WARN: Code duplicated, block: B:59:0x0123  */
    @Override // com.google.android.gms.internal.ads.zzco
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public final void mo32945jtfZsNJMlC(ByteBuffer byteBuffer) {
        ByteOrder byteOrderOrder;
        ByteOrder byteOrder;
        int i;
        int i2;
        int i3;
        boolean z;
        int i4;
        int i5;
        zzhaf zzhafVar = this.f44651fZsNJMl;
        zzhafVar.getClass();
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        ByteBuffer byteBufferM33003lCixm = m33003lCixm(((iLimit - iPosition) / this.f32797EcrQTnpuWeUzy.f31998RSAaYb) * this.f32799ixm.f31998RSAaYb);
        while (iPosition < iLimit) {
            for (int i6 = 0; i6 < zzhafVar.m37717puWeUzyhK(); i6++) {
                int iM35711qkFVOXoBRSAaY = (zzfl.m35711qkFVOXoBRSAaY(this.f32797EcrQTnpuWeUzy.f31999ixm) * zzhafVar.m37716lCixm(i6)) + iPosition;
                int i7 = this.f32797EcrQTnpuWeUzy.f31999ixm;
                if (i7 == 2) {
                    byteBufferM33003lCixm.putShort(byteBuffer.getShort(iM35711qkFVOXoBRSAaY));
                } else if (i7 == 3) {
                    byteBufferM33003lCixm.put(byteBuffer.get(iM35711qkFVOXoBRSAaY));
                } else if (i7 == 4) {
                    byteBufferM33003lCixm.putFloat(byteBuffer.getFloat(iM35711qkFVOXoBRSAaY));
                } else if (i7 == 21) {
                    byteOrderOrder = byteBuffer.order();
                    byteOrder = ByteOrder.BIG_ENDIAN;
                    if (byteOrderOrder == byteOrder) {
                        i = iM35711qkFVOXoBRSAaY;
                    } else {
                        i = iM35711qkFVOXoBRSAaY + 2;
                    }
                    byte b = byteBuffer.get(i);
                    byte b2 = byteBuffer.get(iM35711qkFVOXoBRSAaY + 1);
                    if (byteBuffer.order() == byteOrder) {
                        iM35711qkFVOXoBRSAaY += 2;
                    }
                    i2 = ((b << 24) & (-16777216)) | ((b2 << 16) & 16711680) | ((byteBuffer.get(iM35711qkFVOXoBRSAaY) << 8) & 65280);
                    i3 = i2 >> 8;
                    if ((i3 & (-16777216)) != 0 || (i3 & (-8388608)) == -8388608) {
                        z = true;
                    } else {
                        z = false;
                    }
                    zzgtj.m37390jtfZsNJMlC(z, "Value out of range of 24-bit integer: %s", Integer.toHexString(i3));
                    zzgtj.m37387zyhKqkFVOX(byteBufferM33003lCixm.remaining() >= 3);
                    if (byteBufferM33003lCixm.order() == byteOrder) {
                        i4 = (i2 >> 24) & 255;
                    } else {
                        i4 = i3 & 255;
                    }
                    byte b3 = (byte) i4;
                    int i8 = (i2 >> 16) & 255;
                    if (byteBufferM33003lCixm.order() == byteOrder) {
                        i5 = i3 & 255;
                    } else {
                        i5 = (i2 >> 24) & 255;
                    }
                    byteBufferM33003lCixm.put(b3).put((byte) i8).put((byte) i5);
                } else if (i7 == 22) {
                    byteBufferM33003lCixm.putInt(byteBuffer.getInt(iM35711qkFVOXoBRSAaY));
                } else if (i7 == 268435456) {
                    byteBufferM33003lCixm.putShort(byteBuffer.getShort(iM35711qkFVOXoBRSAaY));
                } else if (i7 == 1342177280) {
                    byteOrderOrder = byteBuffer.order();
                    byteOrder = ByteOrder.BIG_ENDIAN;
                    if (byteOrderOrder == byteOrder) {
                        i = iM35711qkFVOXoBRSAaY;
                    } else {
                        i = iM35711qkFVOXoBRSAaY + 2;
                    }
                    byte b4 = byteBuffer.get(i);
                    byte b5 = byteBuffer.get(iM35711qkFVOXoBRSAaY + 1);
                    if (byteBuffer.order() == byteOrder) {
                        iM35711qkFVOXoBRSAaY += 2;
                    }
                    i2 = ((b4 << 24) & (-16777216)) | ((b5 << 16) & 16711680) | ((byteBuffer.get(iM35711qkFVOXoBRSAaY) << 8) & 65280);
                    i3 = i2 >> 8;
                    if ((i3 & (-16777216)) != 0) {
                        z = true;
                    } else {
                        z = true;
                    }
                    zzgtj.m37390jtfZsNJMlC(z, "Value out of range of 24-bit integer: %s", Integer.toHexString(i3));
                    zzgtj.m37387zyhKqkFVOX(byteBufferM33003lCixm.remaining() >= 3);
                    if (byteBufferM33003lCixm.order() == byteOrder) {
                        i4 = (i2 >> 24) & 255;
                    } else {
                        i4 = i3 & 255;
                    }
                    byte b6 = (byte) i4;
                    int i9 = (i2 >> 16) & 255;
                    if (byteBufferM33003lCixm.order() == byteOrder) {
                        i5 = i3 & 255;
                    } else {
                        i5 = (i2 >> 24) & 255;
                    }
                    byteBufferM33003lCixm.put(b6).put((byte) i9).put((byte) i5);
                } else if (i7 == 1610612736) {
                    byteBufferM33003lCixm.putInt(byteBuffer.getInt(iM35711qkFVOXoBRSAaY));
                } else {
                    if (i7 != 1879048192) {
                        StringBuilder sb = new StringBuilder(String.valueOf(i7).length() + 21);
                        sb.append("Unexpected encoding: ");
                        sb.append(i7);
                        throw new IllegalStateException(sb.toString());
                    }
                    byteBufferM33003lCixm.putDouble(byteBuffer.getDouble(iM35711qkFVOXoBRSAaY));
                }
            }
            iPosition += this.f32797EcrQTnpuWeUzy.f31998RSAaYb;
        }
        byteBuffer.position(iLimit);
        byteBufferM33003lCixm.flip();
    }
}
