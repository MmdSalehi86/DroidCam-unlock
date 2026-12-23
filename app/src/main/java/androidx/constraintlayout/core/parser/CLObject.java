package androidx.constraintlayout.core.parser;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class CLObject extends CLContainer implements Iterable<CLKey> {

    public class CLObjectIterator implements Iterator {

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public int f2942EcrQTnpuWeUz = 0;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public CLObject f2943hKqkFVOX;

        public CLObjectIterator(CLObject cLObject) {
            this.f2943hKqkFVOX = cLObject;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f2942EcrQTnpuWeUz < this.f2943hKqkFVOX.size();
        }

        @Override // java.util.Iterator
        public Object next() {
            CLKey cLKey = (CLKey) this.f2943hKqkFVOX.f2936RSAaY.get(this.f2942EcrQTnpuWeUz);
            this.f2942EcrQTnpuWeUz++;
            return cLKey;
        }
    }

    @Override // java.lang.Iterable
    public Iterator<CLKey> iterator() {
        return new CLObjectIterator(this);
    }
}
