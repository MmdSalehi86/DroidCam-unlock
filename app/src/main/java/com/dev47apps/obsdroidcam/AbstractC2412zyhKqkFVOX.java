package com.dev47apps.obsdroidcam;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2412zyhKqkFVOX implements crQTnpuWeUzyh {

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name and collision with other inner class name */
    public static final class C0099zyhKqkFVOX extends AbstractC1771ixm {

        /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
        public int f23310RSAaY;

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public /* synthetic */ Object f23311EcrQTnpuWeUz;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public Object f23312hKqkFVOX;

        public C0099zyhKqkFVOX(vIEcrQTn viecrqtn) {
            super(viecrqtn);
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
        public final Object invokeSuspend(Object obj) {
            this.f23311EcrQTnpuWeUz = obj;
            this.f23310RSAaY |= BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            return AbstractC2412zyhKqkFVOX.this.collect(null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.dev47apps.obsdroidcam.crQTnpuWeUzyh
    public final Object collect(InterfaceC2025vIEcrQTnpuWeUzy interfaceC2025vIEcrQTnpuWeUzy, vIEcrQTn viecrqtn) throws Throwable {
        C0099zyhKqkFVOX c0099zyhKqkFVOX;
        Throwable th;
        C0212Eg c0212Eg;
        if (viecrqtn instanceof C0099zyhKqkFVOX) {
            c0099zyhKqkFVOX = (C0099zyhKqkFVOX) viecrqtn;
            int i = c0099zyhKqkFVOX.f23310RSAaY;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                c0099zyhKqkFVOX.f23310RSAaY = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                c0099zyhKqkFVOX = new C0099zyhKqkFVOX(viecrqtn);
            }
        } else {
            c0099zyhKqkFVOX = new C0099zyhKqkFVOX(viecrqtn);
        }
        Object obj = c0099zyhKqkFVOX.f23311EcrQTnpuWeUz;
        Object objM18390jtfZsNJMlC = P.m18390jtfZsNJMlC();
        int i2 = c0099zyhKqkFVOX.f23310RSAaY;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c0212Eg = (C0212Eg) c0099zyhKqkFVOX.f23312hKqkFVOX;
            try {
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
                c0212Eg.releaseIntercepted();
                return Ho.f16996zyhKqkFVOX;
            } catch (Throwable th2) {
                th = th2;
                c0212Eg.releaseIntercepted();
                throw th;
            }
        }
        AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        C0212Eg c0212Eg2 = new C0212Eg(interfaceC2025vIEcrQTnpuWeUzy, c0099zyhKqkFVOX.getContext());
        try {
            c0099zyhKqkFVOX.f23312hKqkFVOX = c0212Eg2;
            c0099zyhKqkFVOX.f23310RSAaY = 1;
            if (mo17692RSAaYb(c0212Eg2, c0099zyhKqkFVOX) == objM18390jtfZsNJMlC) {
                return objM18390jtfZsNJMlC;
            }
            c0212Eg = c0212Eg2;
            c0212Eg.releaseIntercepted();
            return Ho.f16996zyhKqkFVOX;
        } catch (Throwable th3) {
            th = th3;
            c0212Eg = c0212Eg2;
            c0212Eg.releaseIntercepted();
            throw th;
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public abstract Object mo17692RSAaYb(InterfaceC2025vIEcrQTnpuWeUzy interfaceC2025vIEcrQTnpuWeUzy, vIEcrQTn viecrqtn);
}
