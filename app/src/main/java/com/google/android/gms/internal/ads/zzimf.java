package com.google.android.gms.internal.ads;

import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
public class zzimf implements Iterator, Closeable, zzauq {

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public static final zzaup f43677zyhKqkFVO = new zzime("eof ");

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public zzimg f43680EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public zzaum f43683hKqkFVOX;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public zzaup f43678VOXoBRSAa = null;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public long f43679RSAaY = 0;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public long f43681LdHgwGPDjtfZsNJM = 0;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final List f43682jtfZsNJMlC = new ArrayList();

    static {
        zzimm.m40041EcrQTnpuWeUzy(zzimf.class);
    }

    public void close() {
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        zzaup zzaupVar = this.f43678VOXoBRSAa;
        if (zzaupVar == f43677zyhKqkFVO) {
            return false;
        }
        if (zzaupVar != null) {
            return true;
        }
        try {
            this.f43678VOXoBRSAa = next();
            return true;
        } catch (NoSuchElementException unused) {
            this.f43678VOXoBRSAa = f43677zyhKqkFVO;
            return false;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append("[");
        int i = 0;
        while (true) {
            List list = this.f43682jtfZsNJMlC;
            if (i >= list.size()) {
                sb.append("]");
                return sb.toString();
            }
            if (i > 0) {
                sb.append(";");
            }
            sb.append(((zzaup) list.get(i)).toString());
            i++;
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final List m40036RSAaYb() {
        return (this.f43680EcrQTnpuWeUz == null || this.f43678VOXoBRSAa == f43677zyhKqkFVO) ? this.f43682jtfZsNJMlC : new zziml(this.f43682jtfZsNJMlC, this);
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final zzaup next() {
        zzaup zzaupVarMo30200zyhKqkFVOX;
        zzaup zzaupVar = this.f43678VOXoBRSAa;
        if (zzaupVar != null && zzaupVar != f43677zyhKqkFVO) {
            this.f43678VOXoBRSAa = null;
            return zzaupVar;
        }
        zzimg zzimgVar = this.f43680EcrQTnpuWeUz;
        if (zzimgVar == null || this.f43679RSAaY >= this.f43681LdHgwGPDjtfZsNJM) {
            this.f43678VOXoBRSAa = f43677zyhKqkFVO;
            throw new NoSuchElementException();
        }
        try {
            synchronized (zzimgVar) {
                this.f43680EcrQTnpuWeUz.mo32552puWeUzyhK(this.f43679RSAaY);
                zzaupVarMo30200zyhKqkFVOX = this.f43683hKqkFVOX.mo30200zyhKqkFVOX(this.f43680EcrQTnpuWeUz, this);
                this.f43679RSAaY = this.f43680EcrQTnpuWeUz.zzc();
            }
            return zzaupVarMo30200zyhKqkFVOX;
        } catch (EOFException unused) {
            throw new NoSuchElementException();
        } catch (IOException unused2) {
            throw new NoSuchElementException();
        }
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final void m40038lCixm(zzimg zzimgVar, long j, zzaum zzaumVar) {
        this.f43680EcrQTnpuWeUz = zzimgVar;
        this.f43679RSAaY = zzimgVar.zzc();
        zzimgVar.mo32552puWeUzyhK(zzimgVar.zzc() + j);
        this.f43681LdHgwGPDjtfZsNJM = zzimgVar.zzc();
        this.f43683hKqkFVOX = zzaumVar;
    }
}
