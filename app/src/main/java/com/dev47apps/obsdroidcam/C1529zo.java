package com.dev47apps.obsdroidcam;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.zo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C1529zo implements InterfaceC2025vIEcrQTnpuWeUzy {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final InterfaceC1999vIEcrQ f20427VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final Object f20428EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final InterfaceC2263LdHgwGPDjt f20429hKqkFVOX;

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.zo$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public static final class zyhKqkFVOX extends AbstractC0628fl implements InterfaceC1999vIEcrQ {

        /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
        public final /* synthetic */ InterfaceC2025vIEcrQTnpuWeUzy f20430VOXoBRSAa;

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public /* synthetic */ Object f20431EcrQTnpuWeUz;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public int f20432hKqkFVOX;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public zyhKqkFVOX(InterfaceC2025vIEcrQTnpuWeUzy interfaceC2025vIEcrQTnpuWeUzy, vIEcrQTn viecrqtn) {
            super(2, viecrqtn);
            this.f20430VOXoBRSAa = interfaceC2025vIEcrQTnpuWeUzy;
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
        public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
            zyhKqkFVOX zyhkqkfvox = new zyhKqkFVOX(this.f20430VOXoBRSAa, viecrqtn);
            zyhkqkfvox.f20431EcrQTnpuWeUz = obj;
            return zyhkqkfvox;
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM18390jtfZsNJMlC = P.m18390jtfZsNJMlC();
            int i = this.f20432hKqkFVOX;
            if (i == 0) {
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
                Object obj2 = this.f20431EcrQTnpuWeUz;
                InterfaceC2025vIEcrQTnpuWeUzy interfaceC2025vIEcrQTnpuWeUzy = this.f20430VOXoBRSAa;
                this.f20432hKqkFVOX = 1;
                if (interfaceC2025vIEcrQTnpuWeUzy.emit(obj2, this) == objM18390jtfZsNJMlC) {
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
        public final Object invoke(Object obj, vIEcrQTn viecrqtn) {
            return ((zyhKqkFVOX) create(obj, viecrqtn)).invokeSuspend(Ho.f16996zyhKqkFVOX);
        }
    }

    public C1529zo(InterfaceC2025vIEcrQTnpuWeUzy interfaceC2025vIEcrQTnpuWeUzy, InterfaceC2263LdHgwGPDjt interfaceC2263LdHgwGPDjt) {
        this.f20429hKqkFVOX = interfaceC2263LdHgwGPDjt;
        this.f20428EcrQTnpuWeUz = AbstractC0897lm.m20723qkFVOXoBRSAaY(interfaceC2263LdHgwGPDjt);
        this.f20427VOXoBRSAa = new zyhKqkFVOX(interfaceC2025vIEcrQTnpuWeUzy, null);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC2025vIEcrQTnpuWeUzy
    public Object emit(Object obj, vIEcrQTn viecrqtn) {
        Object objM22286EcrQTnpuWeUzy = aYbLdHgwGPDjtfZ.m22286EcrQTnpuWeUzy(this.f20429hKqkFVOX, obj, this.f20428EcrQTnpuWeUz, this.f20427VOXoBRSAa, viecrqtn);
        return objM22286EcrQTnpuWeUzy == P.m18390jtfZsNJMlC() ? objM22286EcrQTnpuWeUzy : Ho.f16996zyhKqkFVOX;
    }
}
