package com.google.android.gms.internal.ads;

import com.dev47apps.obsdroidcam.AbstractC0361Ya;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes2.dex */
final class zzpq {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public zzxk f44303RSAaYb;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzbd f44305zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public zzxk f44306jtfZsNJMlC;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public zzxk f44307oBRSAaY;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public zzgwm f44302EcrQTnpuWeUzy = zzgwm.m37552EcrQTnpuWeU();

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public zzgwp f44304ixm = zzgwp.m37575zyhKqkFVOX();

    public zzpq(zzbd zzbdVar) {
        this.f44305zyhKqkFVOX = zzbdVar;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static zzxk m40560DjtfZs(zzbb zzbbVar, zzgwm zzgwmVar, zzxk zzxkVar, zzbd zzbdVar) {
        zzbf zzbfVarMo30699DjtfZs = zzbbVar.mo30699DjtfZs();
        int iMo30709lCixm = zzbbVar.mo30709lCixm();
        Object objMo30792jtfZsNJMlC = zzbfVarMo30699DjtfZs.m30953qkFVOXoBRSAaY() ? null : zzbfVarMo30699DjtfZs.mo30792jtfZsNJMlC(iMo30709lCixm);
        int iM30814jtfZsNJMlC = -1;
        if (!zzbbVar.mo30700lCixm() && !zzbfVarMo30699DjtfZs.m30953qkFVOXoBRSAaY()) {
            iM30814jtfZsNJMlC = zzbfVarMo30699DjtfZs.mo30789RSAaYb(iMo30709lCixm, zzbdVar, false).m30814jtfZsNJMlC(zzfl.m35679zyhKq(zzbbVar.mo30711DjtfZsNJMl()));
        }
        int i = iM30814jtfZsNJMlC;
        for (int i2 = 0; i2 < zzgwmVar.size(); i2++) {
            zzxk zzxkVar2 = (zzxk) zzgwmVar.get(i2);
            if (m40561qkFVOXoB(zzxkVar2, objMo30792jtfZsNJMlC, zzbbVar.mo30700lCixm(), zzbbVar.mo30705EcrQTnpuWeU(), zzbbVar.mo30725hKqkFVOX(), i)) {
                return zzxkVar2;
            }
        }
        if (zzgwmVar.isEmpty() && zzxkVar != null && m40561qkFVOXoB(zzxkVar, objMo30792jtfZsNJMlC, zzbbVar.mo30700lCixm(), zzbbVar.mo30705EcrQTnpuWeU(), zzbbVar.mo30725hKqkFVOX(), i)) {
            return zzxkVar;
        }
        return null;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static boolean m40561qkFVOXoB(zzxk zzxkVar, Object obj, boolean z, int i, int i2, int i3) {
        if (!zzxkVar.f45073zyhKqkFVOX.equals(obj)) {
            return false;
        }
        if (z) {
            return zzxkVar.f45070EcrQTnpuWeUzy == i && zzxkVar.f45072ixm == i2;
        }
        return zzxkVar.f45070EcrQTnpuWeUzy == -1 && zzxkVar.f45074oBRSAaY == i3;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzxk m40562EcrQTnpuWeUzy() {
        return this.f44307oBRSAaY;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzxk m40563RSAaYb() {
        Object next;
        Object objLast;
        if (this.f44302EcrQTnpuWeUzy.isEmpty()) {
            return null;
        }
        List list = this.f44302EcrQTnpuWeUzy;
        if (AbstractC0361Ya.m19411zyhKqkFVOX(list)) {
            if (list.isEmpty()) {
                throw new NoSuchElementException();
            }
            objLast = list.get(list.size() - 1);
        } else if (list instanceof SortedSet) {
            objLast = ((SortedSet) list).last();
        } else {
            Iterator it = list.iterator();
            do {
                next = it.next();
            } while (it.hasNext());
            objLast = next;
        }
        return (zzxk) objLast;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final void m40564fZsNJMl(zzbf zzbfVar) {
        zzgwo zzgwoVar = new zzgwo();
        if (this.f44302EcrQTnpuWeUzy.isEmpty()) {
            m40569YbLdHgwGPDjtfZsN(zzgwoVar, this.f44307oBRSAaY, zzbfVar);
            if (!Objects.equals(this.f44306jtfZsNJMlC, this.f44307oBRSAaY)) {
                m40569YbLdHgwGPDjtfZsN(zzgwoVar, this.f44306jtfZsNJMlC, zzbfVar);
            }
            if (!Objects.equals(this.f44303RSAaYb, this.f44307oBRSAaY) && !Objects.equals(this.f44303RSAaYb, this.f44306jtfZsNJMlC)) {
                m40569YbLdHgwGPDjtfZsN(zzgwoVar, this.f44303RSAaYb, zzbfVar);
            }
        } else {
            for (int i = 0; i < this.f44302EcrQTnpuWeUzy.size(); i++) {
                m40569YbLdHgwGPDjtfZsN(zzgwoVar, (zzxk) this.f44302EcrQTnpuWeUzy.get(i), zzbfVar);
            }
            if (!this.f44302EcrQTnpuWeUzy.contains(this.f44303RSAaYb)) {
                m40569YbLdHgwGPDjtfZsN(zzgwoVar, this.f44303RSAaYb, zzbfVar);
            }
        }
        this.f44304ixm = zzgwoVar.m37569ixm();
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final /* synthetic */ zzgwm m40565lCixm() {
        return this.f44302EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzxk m40566ixm() {
        return this.f44306jtfZsNJMlC;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final void m40567puWeUzyhK(List list, zzxk zzxkVar, zzbb zzbbVar) {
        this.f44302EcrQTnpuWeUzy = zzgwm.m37560AaYbLdHgwGPDjtfZ(list);
        if (!list.isEmpty()) {
            this.f44307oBRSAaY = (zzxk) list.get(0);
            zzxkVar.getClass();
            this.f44306jtfZsNJMlC = zzxkVar;
        }
        if (this.f44303RSAaYb == null) {
            this.f44303RSAaYb = m40560DjtfZs(zzbbVar, this.f44302EcrQTnpuWeUzy, this.f44307oBRSAaY, this.f44305zyhKqkFVOX);
        }
        m40564fZsNJMl(zzbbVar.mo30699DjtfZs());
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzxk m40568zyhKqkFVOX() {
        return this.f44303RSAaYb;
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final void m40569YbLdHgwGPDjtfZsN(zzgwo zzgwoVar, zzxk zzxkVar, zzbf zzbfVar) {
        if (zzxkVar == null) {
            return;
        }
        if (zzbfVar.mo30793oBRSAaY(zzxkVar.f45073zyhKqkFVOX) != -1) {
            zzgwoVar.m37570zyhKqkFVOX(zzxkVar, zzbfVar);
            return;
        }
        zzbf zzbfVar2 = (zzbf) this.f44304ixm.get(zzxkVar);
        if (zzbfVar2 != null) {
            zzgwoVar.m37570zyhKqkFVOX(zzxkVar, zzbfVar2);
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final void m40570jtfZsNJMlC(zzbb zzbbVar) {
        this.f44303RSAaYb = m40560DjtfZs(zzbbVar, this.f44302EcrQTnpuWeUzy, this.f44307oBRSAaY, this.f44305zyhKqkFVOX);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void m40571qkFVOXoBRSAaY(zzbb zzbbVar) {
        this.f44303RSAaYb = m40560DjtfZs(zzbbVar, this.f44302EcrQTnpuWeUzy, this.f44307oBRSAaY, this.f44305zyhKqkFVOX);
        m40564fZsNJMl(zzbbVar.mo30699DjtfZs());
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final zzbf m40572oBRSAaY(zzxk zzxkVar) {
        return (zzbf) this.f44304ixm.get(zzxkVar);
    }
}
