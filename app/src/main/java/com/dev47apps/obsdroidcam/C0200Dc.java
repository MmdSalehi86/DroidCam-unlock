package com.dev47apps.obsdroidcam;

import com.iab.omid.library.inmobi.internal.RmA.IYMZFCeqcg;
import com.iab.omid.library.inmobi.processor.kw.dlDaqGe;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.Dc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C0200Dc implements Xh {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final String f16676EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final boolean f16677zyhKqkFVOX;

    public C0200Dc(boolean z, String str) {
        N.m18278jtfZsNJMlC(str, "discriminator");
        this.f16677zyhKqkFVOX = z;
        this.f16676EcrQTnpuWeUzy = str;
    }

    @Override // com.dev47apps.obsdroidcam.Xh
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public void mo17237EcrQTnpuWeUzy(F1 f1, InterfaceC1907DjtfZs interfaceC1907DjtfZs) {
        N.m18278jtfZsNJMlC(f1, "baseClass");
        N.m18278jtfZsNJMlC(interfaceC1907DjtfZs, dlDaqGe.qWmC);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m17238RSAaYb(InterfaceC0213Eh interfaceC0213Eh, F1 f1) {
        int iMo17157jtfZsNJMlC = interfaceC0213Eh.mo17157jtfZsNJMlC();
        for (int i = 0; i < iMo17157jtfZsNJMlC; i++) {
            String strMo17158qkFVOXoBRSAaY = interfaceC0213Eh.mo17158qkFVOXoBRSAaY(i);
            if (N.m18265EcrQTnpuWeUzy(strMo17158qkFVOXoBRSAaY, this.f16676EcrQTnpuWeUzy)) {
                throw new IllegalArgumentException("Polymorphic serializer for " + f1 + " has property '" + strMo17158qkFVOXoBRSAaY + "' that conflicts with JSON class discriminator. You can either change class discriminator in JsonConfiguration, rename property with @SerialName annotation or fall back to array polymorphism");
            }
        }
    }

    @Override // com.dev47apps.obsdroidcam.Xh
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public void mo17239ixm(F1 f1, F1 f2, S1 s1) {
        N.m18278jtfZsNJMlC(f1, "baseClass");
        N.m18278jtfZsNJMlC(f2, "actualClass");
        N.m18278jtfZsNJMlC(s1, "actualSerializer");
        InterfaceC0213Eh descriptor = s1.getDescriptor();
        m17241oBRSAaY(descriptor, f2);
        if (this.f16677zyhKqkFVOX) {
            return;
        }
        m17238RSAaYb(descriptor, f2);
    }

    @Override // com.dev47apps.obsdroidcam.Xh
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public void mo17240zyhKqkFVOX(F1 f1, InterfaceC1907DjtfZs interfaceC1907DjtfZs) {
        N.m18278jtfZsNJMlC(f1, "baseClass");
        N.m18278jtfZsNJMlC(interfaceC1907DjtfZs, "defaultDeserializerProvider");
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void m17241oBRSAaY(InterfaceC0213Eh interfaceC0213Eh, F1 f1) {
        AbstractC0261Kh abstractC0261KhMo17159oBRSAaY = interfaceC0213Eh.mo17159oBRSAaY();
        if (!(abstractC0261KhMo17159oBRSAaY instanceof AbstractC1517zc) && !N.m18265EcrQTnpuWeUzy(abstractC0261KhMo17159oBRSAaY, AbstractC0261Kh.zyhKqkFVOX.f17171zyhKqkFVOX)) {
            if (!this.f16677zyhKqkFVOX) {
                if (!N.m18265EcrQTnpuWeUzy(abstractC0261KhMo17159oBRSAaY, Tk.EcrQTnpuWeUzy.f17819zyhKqkFVOX) && !N.m18265EcrQTnpuWeUzy(abstractC0261KhMo17159oBRSAaY, Tk.ixm.f17821zyhKqkFVOX) && !(abstractC0261KhMo17159oBRSAaY instanceof AbstractC0710hd) && !(abstractC0261KhMo17159oBRSAaY instanceof AbstractC0261Kh.EcrQTnpuWeUzy)) {
                    return;
                }
                throw new IllegalArgumentException("Serializer for " + f1.mo17399RSAaYb() + " of kind " + abstractC0261KhMo17159oBRSAaY + " cannot be serialized polymorphically with class discriminator.");
            }
            return;
        }
        throw new IllegalArgumentException("Serializer for " + f1.mo17399RSAaYb() + IYMZFCeqcg.XfZLKb + abstractC0261KhMo17159oBRSAaY + " is not concrete. To work with multiple hierarchies, register it as a base class.");
    }
}
