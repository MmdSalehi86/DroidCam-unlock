package com.dev47apps.obsdroidcam;

import com.iab.omid.library.inmobi.processor.kw.xBrkh;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0688h {

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.h$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public static final class zyhKqkFVOX implements FVOXoBRS {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final /* synthetic */ S1 f19100zyhKqkFVOX;

        public zyhKqkFVOX(S1 s1) {
            this.f19100zyhKqkFVOX = s1;
        }

        @Override // com.dev47apps.obsdroidcam.FVOXoBRS
        public S1[] childSerializers() {
            return new S1[]{this.f19100zyhKqkFVOX};
        }

        @Override // com.dev47apps.obsdroidcam.InterfaceC2287lCixm
        public Object deserialize(puWeUzyh puweuzyh) {
            N.m18278jtfZsNJMlC(puweuzyh, "decoder");
            throw new IllegalStateException("unsupported");
        }

        @Override // com.dev47apps.obsdroidcam.S1, com.dev47apps.obsdroidcam.InterfaceC0309Qh, com.dev47apps.obsdroidcam.InterfaceC2287lCixm
        public InterfaceC0213Eh getDescriptor() {
            throw new IllegalStateException("unsupported");
        }

        @Override // com.dev47apps.obsdroidcam.FVOXoBRS
        public S1[] typeParametersSerializers() {
            return FVOXoBRS.zyhKqkFVOX.m24289zyhKqkFVOX(this);
        }

        @Override // com.dev47apps.obsdroidcam.InterfaceC0309Qh
        public void serialize(InterfaceC2499zyhKqkFVOX interfaceC2499zyhKqkFVOX, Object obj) {
            N.m18278jtfZsNJMlC(interfaceC2499zyhKqkFVOX, xBrkh.daTHSsPJi);
            throw new IllegalStateException("unsupported");
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final InterfaceC0213Eh m20401zyhKqkFVOX(String str, S1 s1) {
        N.m18278jtfZsNJMlC(str, "name");
        N.m18278jtfZsNJMlC(s1, "primitiveSerializer");
        return new C0643g(str, new zyhKqkFVOX(s1));
    }
}
