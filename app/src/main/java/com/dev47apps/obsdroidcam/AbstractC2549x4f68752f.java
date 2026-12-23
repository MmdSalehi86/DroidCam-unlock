package com.dev47apps.obsdroidcam;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㻌q㚽Í㖟kᡖFᾙV㫙çㆦO㹘Õ〨ØᡟX㴡Þ㾣öᒁÒ㠀äᚽo㭖B㐷í㥼üᢖÎ㟽Ôⶪý㿶R㑆SዂA㹉Ñᘖaⵈê㰖ã㚒æⶴYᇙÐᮌbἁÓⰅL, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class AbstractC2549x4f68752f {

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㻌q㚽Í㖟kᡖFᾙV㫙çㆦO㹘Õ〨ØᡟX㴡Þ㾣öᒁÒ㠀äᚽo㭖B㐷í㥼üᢖÎ㟽Ôⶪý㿶R㑆SዂA㹉Ñᘖaⵈê㰖ã㚒æⶴYᇙÐᮌbἁÓⰅL$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public static final class zyhKqkFVOX extends AbstractC0628fl implements InterfaceC1999vIEcrQ {

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public final /* synthetic */ crQTnpuWeUzyh f23541EcrQTnpuWeUz;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public int f23542hKqkFVOX;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public zyhKqkFVOX(crQTnpuWeUzyh crqtnpuweuzyh, vIEcrQTn viecrqtn) {
            super(2, viecrqtn);
            this.f23541EcrQTnpuWeUz = crqtnpuweuzyh;
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
        public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
            return new zyhKqkFVOX(this.f23541EcrQTnpuWeUz, viecrqtn);
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM18390jtfZsNJMlC = P.m18390jtfZsNJMlC();
            int i = this.f23542hKqkFVOX;
            if (i == 0) {
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
                crQTnpuWeUzyh crqtnpuweuzyh = this.f23541EcrQTnpuWeUz;
                this.f23542hKqkFVOX = 1;
                if (jtfZsNJMl.m22700oBRSAaY(crqtnpuweuzyh, this) == objM18390jtfZsNJMlC) {
                    return objM18390jtfZsNJMlC;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            }
            return Ho.f16996zyhKqkFVOX;
        }

        @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM, vIEcrQTn viecrqtn) {
            return ((zyhKqkFVOX) create(interfaceC2206gwGPDjtfZsNJM, viecrqtn)).invokeSuspend(Ho.f16996zyhKqkFVOX);
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final Object m25995EcrQTnpuWeUzy(crQTnpuWeUzyh crqtnpuweuzyh, InterfaceC1999vIEcrQ interfaceC1999vIEcrQ, vIEcrQTn viecrqtn) {
        Object objM22700oBRSAaY = jtfZsNJMl.m22700oBRSAaY(oBRSAaY.m23779EcrQTnpuWeUzy(jtfZsNJMl.m22698OXoBRSAaYbL(crqtnpuweuzyh, interfaceC1999vIEcrQ), 0, null, 2, null), viecrqtn);
        return objM22700oBRSAaY == P.m18390jtfZsNJMlC() ? objM22700oBRSAaY : Ho.f16996zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final InterfaceC0912m0 m25996RSAaYb(crQTnpuWeUzyh crqtnpuweuzyh, InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM) {
        return AbstractC1972bLdHgwGPDjt.m24308RSAaYb(interfaceC2206gwGPDjtfZsNJM, null, null, new zyhKqkFVOX(crqtnpuweuzyh, null), 3, null);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final Object m25997ixm(InterfaceC2025vIEcrQTnpuWeUzy interfaceC2025vIEcrQTnpuWeUzy, crQTnpuWeUzyh crqtnpuweuzyh, vIEcrQTn viecrqtn) {
        jtfZsNJMl.m22693YbLdHgwGPDjtfZsN(interfaceC2025vIEcrQTnpuWeUzy);
        Object objCollect = crqtnpuweuzyh.collect(interfaceC2025vIEcrQTnpuWeUzy, viecrqtn);
        return objCollect == P.m18390jtfZsNJMlC() ? objCollect : Ho.f16996zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final Object m25998zyhKqkFVOX(crQTnpuWeUzyh crqtnpuweuzyh, vIEcrQTn viecrqtn) {
        Object objCollect = crqtnpuweuzyh.collect(C0752ia.f19211hKqkFVOX, viecrqtn);
        return objCollect == P.m18390jtfZsNJMlC() ? objCollect : Ho.f16996zyhKqkFVOX;
    }
}
