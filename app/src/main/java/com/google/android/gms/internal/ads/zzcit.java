package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcit implements Iterable {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final List f31776hKqkFVOX = new ArrayList();

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.f31776hKqkFVOX.iterator();
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzcis m32560RSAaYb(zzchn zzchnVar) {
        Iterator it = iterator();
        while (it.hasNext()) {
            zzcis zzcisVar = (zzcis) it.next();
            if (zzcisVar.f31773ixm == zzchnVar) {
                return zzcisVar;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final boolean m32561ixm(zzchn zzchnVar) {
        ArrayList arrayList = new ArrayList();
        Iterator it = iterator();
        while (it.hasNext()) {
            zzcis zzcisVar = (zzcis) it.next();
            if (zzcisVar.f31773ixm == zzchnVar) {
                arrayList.add(zzcisVar);
            }
        }
        int i = 0;
        if (arrayList.isEmpty()) {
            return false;
        }
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((zzcis) obj).f31772RSAaYb.mo32579zyhKqkFVOX();
        }
        return true;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final void m32562jtfZsNJMlC(zzcis zzcisVar) {
        this.f31776hKqkFVOX.add(zzcisVar);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void m32563qkFVOXoBRSAaY(zzcis zzcisVar) {
        this.f31776hKqkFVOX.remove(zzcisVar);
    }
}
