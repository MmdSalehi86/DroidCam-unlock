package com.google.android.gms.internal.ads;

import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgwv extends zzgwg {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public Object[] f41886RSAaYb;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public int f41887oBRSAaY;

    public zzgwv() {
        super(4);
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final zzgww m37584lCixm() {
        zzgww zzgwwVarM37587lCixm;
        int i = this.f41857EcrQTnpuWeUzy;
        if (i == 0) {
            return zzgyn.f41935ZsNJMlCixm;
        }
        if (i == 1) {
            Object obj = this.f41859zyhKqkFVOX[0];
            Objects.requireNonNull(obj);
            return new zzgyx(obj);
        }
        if (this.f41886RSAaYb == null || zzgww.m37598xm(i) != this.f41886RSAaYb.length) {
            zzgwwVarM37587lCixm = zzgww.m37587lCixm(this.f41857EcrQTnpuWeUzy, this.f41859zyhKqkFVOX);
            this.f41857EcrQTnpuWeUzy = zzgwwVarM37587lCixm.size();
        } else {
            int i2 = this.f41857EcrQTnpuWeUzy;
            Object[] objArrCopyOf = this.f41859zyhKqkFVOX;
            if (zzgww.m37591ZsNJMlCixm(i2, objArrCopyOf.length)) {
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, i2);
            }
            int i3 = this.f41887oBRSAaY;
            Object[] objArr = this.f41886RSAaYb;
            zzgwwVarM37587lCixm = new zzgyn(objArrCopyOf, i3, objArr, objArr.length - 1, this.f41857EcrQTnpuWeUzy);
        }
        this.f41858ixm = true;
        this.f41886RSAaYb = null;
        return zzgwwVarM37587lCixm;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final zzgwv m37585puWeUzyhK(Iterable iterable) {
        iterable.getClass();
        if (this.f41886RSAaYb == null) {
            super.m37538oBRSAaY(iterable);
            return this;
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            m37586qkFVOXoBRSAaY(it.next());
        }
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzgwg, com.google.android.gms.internal.ads.zzgwh
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final /* bridge */ /* synthetic */ zzgwh mo37536zyhKqkFVOX(Object obj) {
        m37586qkFVOXoBRSAaY(obj);
        return this;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final zzgwv m37586qkFVOXoBRSAaY(Object obj) {
        obj.getClass();
        if (this.f41886RSAaYb != null) {
            int iM37598xm = zzgww.m37598xm(this.f41857EcrQTnpuWeUzy);
            Object[] objArr = this.f41886RSAaYb;
            if (iM37598xm <= objArr.length) {
                int length = objArr.length - 1;
                int iHashCode = obj.hashCode();
                int iM37533zyhKqkFVOX = zzgwf.m37533zyhKqkFVOX(iHashCode);
                while (true) {
                    int i = iM37533zyhKqkFVOX & length;
                    Object[] objArr2 = this.f41886RSAaYb;
                    Object obj2 = objArr2[i];
                    if (obj2 == null) {
                        objArr2[i] = obj;
                        this.f41887oBRSAaY += iHashCode;
                        super.m37535ixm(obj);
                        return this;
                    }
                    if (obj2.equals(obj)) {
                        return this;
                    }
                    iM37533zyhKqkFVOX = i + 1;
                }
            }
        }
        this.f41886RSAaYb = null;
        super.m37535ixm(obj);
        return this;
    }

    public zzgwv(int i, boolean z) {
        super(i);
        this.f41886RSAaYb = new Object[zzgww.m37598xm(i)];
    }
}
