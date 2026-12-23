package com.dev47apps.obsdroidcam;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ㄵü㮶ÎᢙÔᜎý㥔RⱲSᜱA㒱Ñ㣩a㛴êዉãᅒæ㞂Y㬐Ð㶶bㄸÓ㼺L㙚dᚴH㛋ìἷgစw㦁á㤂G㕟P㽛Dᕴj㘰Ç㼔tጏâ㼴Û㕐f㖯Á, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2044x8b7ac713 implements InterfaceC1524zj {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final InterfaceC1524zj f22373hKqkFVOX;

    public AbstractC2044x8b7ac713(InterfaceC1524zj interfaceC1524zj) {
        N.m18278jtfZsNJMlC(interfaceC1524zj, "delegate");
        this.f22373hKqkFVOX = interfaceC1524zj;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1524zj, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f22373hKqkFVOX.close();
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1524zj, java.io.Flushable
    public void flush() {
        this.f22373hKqkFVOX.flush();
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1524zj
    public C1482ym timeout() {
        return this.f22373hKqkFVOX.timeout();
    }

    public String toString() {
        return getClass().getSimpleName() + '(' + this.f22373hKqkFVOX + ')';
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1524zj
    /* JADX INFO: renamed from: ፓÊ㔑Ü㞈ÆችªタºᡥE㨲cリr㻠îᓤQႥø㬜TᘸnኳÌ㻯pᇷu㽜Wᡵõ */
    public void mo17002EcrQTnpuW(oBRSAaYbLdH obrsaaybldh, long j) {
        N.m18278jtfZsNJMlC(obrsaaybldh, "source");
        this.f22373hKqkFVOX.mo17002EcrQTnpuW(obrsaaybldh, j);
    }
}
