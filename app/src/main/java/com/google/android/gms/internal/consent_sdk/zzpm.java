package com.google.android.gms.internal.consent_sdk;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzpm implements Iterable, Serializable {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public static final zzpm f45755EcrQTnpuWeUz = new zzpk(zzqs.f45847EcrQTnpuWeUzy);

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public int f45756hKqkFVOX = 0;

    static {
        int i = zzpc.f45747zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public static int m41815RSAaYbLdHgwGP(int i, int i2, int i3) {
        if (((i3 - 47) | 47) >= 0) {
            return 47;
        }
        throw new IndexOutOfBoundsException("End index: 47 >= " + i3);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzpm)) {
            return false;
        }
        zzpm zzpmVar = (zzpm) obj;
        int iMo41810jtfZsNJMlC = mo41810jtfZsNJMlC();
        if (iMo41810jtfZsNJMlC != zzpmVar.mo41810jtfZsNJMlC()) {
            return false;
        }
        if (iMo41810jtfZsNJMlC == 0) {
            return true;
        }
        int i = this.f45756hKqkFVOX;
        int i2 = zzpmVar.f45756hKqkFVOX;
        if (i == 0 || i2 == 0 || i == i2) {
            return mo41813zyhKq(zzpmVar);
        }
        return false;
    }

    public final int hashCode() {
        int iMo41814qkFVOXoBRSAaY = this.f45756hKqkFVOX;
        if (iMo41814qkFVOXoBRSAaY == 0) {
            int iMo41810jtfZsNJMlC = mo41810jtfZsNJMlC();
            iMo41814qkFVOXoBRSAaY = mo41814qkFVOXoBRSAaY(iMo41810jtfZsNJMlC, 0, iMo41810jtfZsNJMlC);
            if (iMo41814qkFVOXoBRSAaY == 0) {
                iMo41814qkFVOXoBRSAaY = 1;
            }
            this.f45756hKqkFVOX = iMo41814qkFVOXoBRSAaY;
        }
        return iMo41814qkFVOXoBRSAaY;
    }

    @Override // java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new zzpf(this);
    }

    public final String toString() {
        return String.format(Locale.ROOT, "<ByteString@%s size=%d contents=\"%s\">", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(mo41810jtfZsNJMlC()), mo41810jtfZsNJMlC() <= 50 ? zzsk.m42082zyhKqkFVOX(this) : zzsk.m42082zyhKqkFVOX(mo41811DjtfZs(0, 47)).concat("..."));
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public abstract zzpm mo41811DjtfZs(int i, int i2);

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public abstract byte mo41807RSAaYb(int i);

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public abstract void mo41812qkFVOXoB(zzpe zzpeVar);

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public abstract byte mo41809ixm(int i);

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q */
    public abstract boolean mo41813zyhKq(zzpm zzpmVar);

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public abstract int mo41810jtfZsNJMlC();

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public abstract int mo41814qkFVOXoBRSAaY(int i, int i2, int i3);
}
