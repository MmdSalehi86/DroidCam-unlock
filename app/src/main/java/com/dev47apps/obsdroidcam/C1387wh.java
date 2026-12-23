package com.dev47apps.obsdroidcam;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.wh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C1387wh extends AbstractC1432xh implements Iterator, vIEcrQTn, K1 {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public Iterator f20230VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public vIEcrQTn f20231RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public Object f20232EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public int f20233hKqkFVOX;

    @Override // com.dev47apps.obsdroidcam.vIEcrQTn
    public InterfaceC2263LdHgwGPDjt getContext() {
        return C2230YbLdHgw.f22967hKqkFVOX;
    }

    @Override // java.util.Iterator
    public boolean hasNext() throws Throwable {
        while (true) {
            int i = this.f20233hKqkFVOX;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2 || i == 3) {
                        return true;
                    }
                    if (i == 4) {
                        return false;
                    }
                    throw m21725fZsNJMl();
                }
                Iterator it = this.f20230VOXoBRSAa;
                N.m18273ixm(it);
                if (it.hasNext()) {
                    this.f20233hKqkFVOX = 2;
                    return true;
                }
                this.f20230VOXoBRSAa = null;
            }
            this.f20233hKqkFVOX = 5;
            vIEcrQTn viecrqtn = this.f20231RSAaY;
            N.m18273ixm(viecrqtn);
            this.f20231RSAaY = null;
            C0227Gf.zyhKqkFVOX zyhkqkfvox = C0227Gf.f16917EcrQTnpuWeUz;
            viecrqtn.resumeWith(C0227Gf.m17575EcrQTnpuWeUzy(Ho.f16996zyhKqkFVOX));
        }
    }

    @Override // java.util.Iterator
    public Object next() throws Throwable {
        int i = this.f20233hKqkFVOX;
        if (i == 0 || i == 1) {
            return m21726YbLdHgwGPDjtfZsN();
        }
        if (i == 2) {
            this.f20233hKqkFVOX = 1;
            Iterator it = this.f20230VOXoBRSAa;
            N.m18273ixm(it);
            return it.next();
        }
        if (i != 3) {
            throw m21725fZsNJMl();
        }
        this.f20233hKqkFVOX = 0;
        Object obj = this.f20232EcrQTnpuWeUz;
        this.f20232EcrQTnpuWeUz = null;
        return obj;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // com.dev47apps.obsdroidcam.vIEcrQTn
    public void resumeWith(Object obj) throws Throwable {
        AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        this.f20233hKqkFVOX = 4;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1432xh
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public Object mo21724EcrQTnpuWeUzy(Object obj, vIEcrQTn viecrqtn) {
        this.f20232EcrQTnpuWeUz = obj;
        this.f20233hKqkFVOX = 3;
        this.f20231RSAaY = viecrqtn;
        Object objM18390jtfZsNJMlC = P.m18390jtfZsNJMlC();
        if (objM18390jtfZsNJMlC == P.m18390jtfZsNJMlC()) {
            AbstractC1987vIEcrQTnp.m24393ixm(viecrqtn);
        }
        return objM18390jtfZsNJMlC == P.m18390jtfZsNJMlC() ? objM18390jtfZsNJMlC : Ho.f16996zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final Throwable m21725fZsNJMl() {
        int i = this.f20233hKqkFVOX;
        if (i == 4) {
            return new NoSuchElementException();
        }
        if (i == 5) {
            return new IllegalStateException("Iterator has failed.");
        }
        return new IllegalStateException("Unexpected state of the iterator: " + this.f20233hKqkFVOX);
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final Object m21726YbLdHgwGPDjtfZsN() {
        if (hasNext()) {
            return next();
        }
        throw new NoSuchElementException();
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final void m21727zyhKq(vIEcrQTn viecrqtn) {
        this.f20231RSAaY = viecrqtn;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1432xh
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public Object mo21728jtfZsNJMlC(Iterator it, vIEcrQTn viecrqtn) {
        if (!it.hasNext()) {
            return Ho.f16996zyhKqkFVOX;
        }
        this.f20230VOXoBRSAa = it;
        this.f20233hKqkFVOX = 2;
        this.f20231RSAaY = viecrqtn;
        Object objM18390jtfZsNJMlC = P.m18390jtfZsNJMlC();
        if (objM18390jtfZsNJMlC == P.m18390jtfZsNJMlC()) {
            AbstractC1987vIEcrQTnp.m24393ixm(viecrqtn);
        }
        return objM18390jtfZsNJMlC == P.m18390jtfZsNJMlC() ? objM18390jtfZsNJMlC : Ho.f16996zyhKqkFVOX;
    }
}
