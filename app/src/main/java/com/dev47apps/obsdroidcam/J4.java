package com.dev47apps.obsdroidcam;

import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class J4 extends AbstractC0378a2 {

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final InterfaceC0213Eh f17093ixm;

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.J4$ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: invalid class name */
    public static final class EcrQTnpuWeUzy extends AbstractC1004o2 implements InterfaceC1907DjtfZs {

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public final /* synthetic */ S1 f17094EcrQTnpuWeUz;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final /* synthetic */ S1 f17095hKqkFVOX;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EcrQTnpuWeUzy(S1 s1, S1 s2) {
            super(1);
            this.f17095hKqkFVOX = s1;
            this.f17094EcrQTnpuWeUz = s2;
        }

        @Override // com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m17775zyhKqkFVOX((C1901xaec28abe) obj);
            return Ho.f16996zyhKqkFVOX;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final void m17775zyhKqkFVOX(C1901xaec28abe c1901xaec28abe) {
            N.m18278jtfZsNJMlC(c1901xaec28abe, "$this$buildSerialDescriptor");
            C1901xaec28abe.m24039EcrQTnpuWeUzy(c1901xaec28abe, "key", this.f17095hKqkFVOX.getDescriptor(), null, false, 12, null);
            C1901xaec28abe.m24039EcrQTnpuWeUzy(c1901xaec28abe, "value", this.f17094EcrQTnpuWeUz.getDescriptor(), null, false, 12, null);
        }
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.J4$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public static final class zyhKqkFVOX implements Map.Entry, K1 {

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public final Object f17096EcrQTnpuWeUz;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final Object f17097hKqkFVOX;

        public zyhKqkFVOX(Object obj, Object obj2) {
            this.f17097hKqkFVOX = obj;
            this.f17096EcrQTnpuWeUz = obj2;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof zyhKqkFVOX)) {
                return false;
            }
            zyhKqkFVOX zyhkqkfvox = (zyhKqkFVOX) obj;
            return N.m18265EcrQTnpuWeUzy(getKey(), zyhkqkfvox.getKey()) && N.m18265EcrQTnpuWeUzy(getValue(), zyhkqkfvox.getValue());
        }

        @Override // java.util.Map.Entry
        public Object getKey() {
            return this.f17097hKqkFVOX;
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            return this.f17096EcrQTnpuWeUz;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            return ((getKey() == null ? 0 : getKey().hashCode()) * 31) + (getValue() != null ? getValue().hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public String toString() {
            return "MapEntry(key=" + getKey() + ", value=" + getValue() + ')';
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J4(S1 s1, S1 s2) {
        super(s1, s2, null);
        N.m18278jtfZsNJMlC(s1, "keySerializer");
        N.m18278jtfZsNJMlC(s2, "valueSerializer");
        this.f17093ixm = AbstractC0245Ih.m17695ixm("kotlin.collections.Map.Entry", Tk.ixm.f17821zyhKqkFVOX, new InterfaceC0213Eh[0], new EcrQTnpuWeUzy(s1, s2));
    }

    @Override // com.dev47apps.obsdroidcam.S1, com.dev47apps.obsdroidcam.InterfaceC0309Qh, com.dev47apps.obsdroidcam.InterfaceC2287lCixm
    public InterfaceC0213Eh getDescriptor() {
        return this.f17093ixm;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC0378a2
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public Object mo17772zyhKqkFVOX(Map.Entry entry) {
        N.m18278jtfZsNJMlC(entry, "<this>");
        return entry.getKey();
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC0378a2
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public Map.Entry mo17771ixm(Object obj, Object obj2) {
        return new zyhKqkFVOX(obj, obj2);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC0378a2
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public Object mo17769EcrQTnpuWeUzy(Map.Entry entry) {
        N.m18278jtfZsNJMlC(entry, "<this>");
        return entry.getValue();
    }
}
