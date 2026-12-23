package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzkq;
import com.google.android.gms.internal.measurement.zzkr;
import java.io.IOException;
import java.util.List;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzkr<MessageType extends zzkr<MessageType, BuilderType>, BuilderType extends zzkq<MessageType, BuilderType>> implements zznl {
    protected int zza = 0;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static void m43225lCixm(Iterable iterable, List list) {
        zzkq.m43219zyhKq(iterable, list);
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public int mo43226puWeUzyhK(zznw zznwVar) {
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.zznl
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final zzlg mo43227jtfZsNJMlC() {
        try {
            int iMo43415zyhKqkFVOX = mo43415zyhKqkFVOX();
            zzlg zzlgVar = zzlg.f46534EcrQTnpuWeUz;
            byte[] bArr = new byte[iMo43415zyhKqkFVOX];
            Logger logger = zzll.f46543EcrQTnpuWeUzy;
            zzlj zzljVar = new zzlj(bArr, 0, iMo43415zyhKqkFVOX);
            mo43230ixm(zzljVar);
            return zzld.m43264zyhKqkFVOX(zzljVar, bArr);
        } catch (IOException e) {
            String name = getClass().getName();
            StringBuilder sb = new StringBuilder(name.length() + 72);
            sb.append("Serializing ");
            sb.append(name);
            sb.append(" to a ByteString threw an IOException (should never happen).");
            throw new RuntimeException(sb.toString(), e);
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final byte[] m43228oBRSAaY() {
        try {
            int iMo43415zyhKqkFVOX = mo43415zyhKqkFVOX();
            byte[] bArr = new byte[iMo43415zyhKqkFVOX];
            Logger logger = zzll.f46543EcrQTnpuWeUzy;
            zzlj zzljVar = new zzlj(bArr, 0, iMo43415zyhKqkFVOX);
            mo43230ixm(zzljVar);
            zzljVar.m43307oBRSAaY();
            return bArr;
        } catch (IOException e) {
            String name = getClass().getName();
            StringBuilder sb = new StringBuilder(name.length() + 72);
            sb.append("Serializing ");
            sb.append(name);
            sb.append(" to a byte array threw an IOException (should never happen).");
            throw new RuntimeException(sb.toString(), e);
        }
    }
}
