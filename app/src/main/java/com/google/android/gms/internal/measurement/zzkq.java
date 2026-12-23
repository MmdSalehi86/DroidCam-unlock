package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzkq;
import com.google.android.gms.internal.measurement.zzkr;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzkq<MessageType extends zzkr<MessageType, BuilderType>, BuilderType extends zzkq<MessageType, BuilderType>> implements zznk {
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static void m43218puWeUzyhK(List list, int i) {
        int size = list.size() - i;
        StringBuilder sb = new StringBuilder(String.valueOf(size).length() + 26);
        sb.append("Element at index ");
        sb.append(size);
        sb.append(" is null.");
        String string = sb.toString();
        int size2 = list.size();
        while (true) {
            size2--;
            if (size2 < i) {
                throw new NullPointerException(string);
            }
            list.remove(size2);
        }
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public static void m43219zyhKq(Iterable iterable, List list) {
        Charset charset = zzmo.f46626zyhKqkFVOX;
        iterable.getClass();
        if (iterable instanceof zzmw) {
            List listM43442zyhKqkFVOX = ((zzmw) iterable).m43442zyhKqkFVOX();
            zzmw zzmwVar = (zzmw) list;
            int size = list.size();
            for (Object obj : listM43442zyhKqkFVOX) {
                if (obj == null) {
                    int size2 = zzmwVar.size() - size;
                    StringBuilder sb = new StringBuilder(String.valueOf(size2).length() + 26);
                    sb.append("Element at index ");
                    sb.append(size2);
                    sb.append(" is null.");
                    String string = sb.toString();
                    int size3 = zzmwVar.size();
                    while (true) {
                        size3--;
                        if (size3 < size) {
                            throw new NullPointerException(string);
                        }
                        zzmwVar.remove(size3);
                    }
                } else if (obj instanceof zzlg) {
                    zzmwVar.m43441EcrQTnpuWeUzy();
                } else if (obj instanceof byte[]) {
                    byte[] bArr = (byte[]) obj;
                    zzlg.m43269zyhKq(bArr, 0, bArr.length);
                    zzmwVar.m43441EcrQTnpuWeUzy();
                } else {
                    zzmwVar.add((String) obj);
                }
            }
            return;
        }
        if (iterable instanceof zzns) {
            list.addAll((Collection) iterable);
            return;
        }
        if (iterable instanceof Collection) {
            int size4 = ((Collection) iterable).size();
            if (list instanceof ArrayList) {
                ((ArrayList) list).ensureCapacity(list.size() + size4);
            } else if (list instanceof zznu) {
                ((zznu) list).m43521jtfZsNJMlC(list.size() + size4);
            }
        }
        int size5 = list.size();
        if (!(iterable instanceof List) || !(iterable instanceof RandomAccess)) {
            for (Object obj2 : iterable) {
                if (obj2 == null) {
                    m43218puWeUzyhK(list, size5);
                }
                list.add(obj2);
            }
            return;
        }
        List list2 = (List) iterable;
        int size6 = list2.size();
        for (int i = 0; i < size6; i++) {
            Object obj3 = list2.get(i);
            if (obj3 == null) {
                m43218puWeUzyhK(list, size5);
            }
            list.add(obj3);
        }
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public zzkq mo43220DjtfZs(byte[] bArr, int i, int i2) {
        throw null;
    }

    @Override // 
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public abstract zzkq mo43221lCixm();

    @Override // com.google.android.gms.internal.measurement.zznk
    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final /* synthetic */ zznk mo43222ZsNJMlCixm(byte[] bArr) {
        return mo43220DjtfZs(bArr, 0, bArr.length);
    }

    @Override // com.google.android.gms.internal.measurement.zznk
    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public final /* synthetic */ zznk mo43223OXoBRSAa(byte[] bArr, zzlq zzlqVar) {
        return mo43224qkFVOXoB(bArr, 0, bArr.length, zzlqVar);
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public zzkq mo43224qkFVOXoB(byte[] bArr, int i, int i2, zzlq zzlqVar) {
        throw null;
    }
}
