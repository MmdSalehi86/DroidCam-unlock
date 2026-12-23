package com.dev47apps.obsdroidcam;

import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᙙèㇰÙ㬱sℐN㕋J㝒Àㄅð㝁Mᐗéぜúᣂlⅎþ㫂ù㽘ò㿚ÿᣰCᲨµᒬñᣳåⰤiᦵxᆝmᘌË㭡ë, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1686sNJMlCixm extends AbstractCollection implements Serializable {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public static final Object[] f21073hKqkFVOX = new Object[0];

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᙙèㇰÙ㬱sℐN㕋J㝒Àㄅð㝁Mᐗéぜúᣂlⅎþ㫂ù㽘ò㿚ÿᣰCᲨµᒬñᣳåⰤiᦵxᆝmᘌË㭡ë$ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: invalid class name */
    public static abstract class EcrQTnpuWeUzy {
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public static int m22910ixm(int i, int i2) {
            if (i2 < 0) {
                throw new AssertionError("cannot store more than MAX_VALUE elements");
            }
            int iHighestOneBit = i + (i >> 1) + 1;
            if (iHighestOneBit < i2) {
                iHighestOneBit = Integer.highestOneBit(i2 - 1) << 1;
            }
            if (iHighestOneBit < 0) {
                return Integer.MAX_VALUE;
            }
            return iHighestOneBit;
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public EcrQTnpuWeUzy mo22911EcrQTnpuWeUzy(Iterable iterable) {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                mo22182zyhKqkFVOX(it.next());
            }
            return this;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public abstract EcrQTnpuWeUzy mo22182zyhKqkFVOX(Object obj);
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᙙèㇰÙ㬱sℐN㕋J㝒Àㄅð㝁Mᐗéぜúᣂlⅎþ㫂ù㽘ò㿚ÿᣰCᲨµᒬñᣳåⰤiᦵxᆝmᘌË㭡ë$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public static abstract class zyhKqkFVOX extends EcrQTnpuWeUzy {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public int f21074EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public boolean f21075ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public Object[] f21076zyhKqkFVOX;

        public zyhKqkFVOX(int i) {
            AbstractC2271ixm.m25425EcrQTnpuWeUzy(i, "initialCapacity");
            this.f21076zyhKqkFVOX = new Object[i];
            this.f21074EcrQTnpuWeUzy = 0;
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC1686sNJMlCixm.EcrQTnpuWeUzy
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public EcrQTnpuWeUzy mo22911EcrQTnpuWeUzy(Iterable iterable) {
            if (iterable instanceof Collection) {
                Collection collection = (Collection) iterable;
                m22914qkFVOXoBRSAaY(this.f21074EcrQTnpuWeUzy + collection.size());
                if (collection instanceof AbstractC1686sNJMlCixm) {
                    this.f21074EcrQTnpuWeUzy = ((AbstractC1686sNJMlCixm) collection).mo20010RSAaYb(this.f21076zyhKqkFVOX, this.f21074EcrQTnpuWeUzy);
                    return this;
                }
            }
            super.mo22911EcrQTnpuWeUzy(iterable);
            return this;
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public zyhKqkFVOX m22912RSAaYb(Object obj) {
            AbstractC0342Vc.m19211fZsNJMl(obj);
            m22914qkFVOXoBRSAaY(this.f21074EcrQTnpuWeUzy + 1);
            Object[] objArr = this.f21076zyhKqkFVOX;
            int i = this.f21074EcrQTnpuWeUzy;
            this.f21074EcrQTnpuWeUzy = i + 1;
            objArr[i] = obj;
            return this;
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public final void m22913jtfZsNJMlC(Object[] objArr, int i) {
            AbstractC0222Ga.m17565ixm(objArr, i);
            m22914qkFVOXoBRSAaY(this.f21074EcrQTnpuWeUzy + i);
            System.arraycopy(objArr, 0, this.f21076zyhKqkFVOX, this.f21074EcrQTnpuWeUzy, i);
            this.f21074EcrQTnpuWeUzy += i;
        }

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public final void m22914qkFVOXoBRSAaY(int i) {
            Object[] objArr = this.f21076zyhKqkFVOX;
            if (objArr.length < i) {
                this.f21076zyhKqkFVOX = Arrays.copyOf(objArr, EcrQTnpuWeUzy.m22910ixm(objArr.length, i));
                this.f21075ixm = false;
            } else if (this.f21075ixm) {
                this.f21076zyhKqkFVOX = (Object[]) objArr.clone();
                this.f21075ixm = false;
            }
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public EcrQTnpuWeUzy m22915oBRSAaY(Object... objArr) {
            m22913jtfZsNJMlC(objArr, objArr.length);
            return this;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public abstract boolean contains(Object obj);

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final Object[] toArray() {
        return toArray(f21073hKqkFVOX);
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public int mo20009DjtfZs() {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public abstract int mo20010RSAaYb(Object[] objArr, int i);

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public abstract boolean mo20011qkFVOXoB();

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public abstract TnpuWeUzyhK mo20167ixm();

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public Object[] mo20012jtfZsNJMlC() {
        return null;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public int mo20013qkFVOXoBRSAaY() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        AbstractC0342Vc.m19211fZsNJMl(objArr);
        int size = size();
        if (objArr.length < size) {
            Object[] objArrMo20012jtfZsNJMlC = mo20012jtfZsNJMlC();
            if (objArrMo20012jtfZsNJMlC != null) {
                return AbstractC0842kc.m20624zyhKqkFVOX(objArrMo20012jtfZsNJMlC, mo20009DjtfZs(), mo20013qkFVOXoBRSAaY(), objArr);
            }
            objArr = AbstractC0222Ga.m17564RSAaYb(objArr, size);
        } else if (objArr.length > size) {
            objArr[size] = null;
        }
        mo20010RSAaYb(objArr, 0);
        return objArr;
    }
}
