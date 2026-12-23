package com.dev47apps.obsdroidcam;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ႫBᙷíⴙü〧Î㱪Ô㷡ýᧃRᏦSᨖA㿘Ñ㖺a㪝êゃãᐙæℋY㚣Ðⶹb㷉ÓḹL, reason: invalid class name */
/* JADX INFO: loaded from: classes3.dex */
public abstract class BRSAaYbL extends AbstractC2049xdf894851 {

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final crQTnpuWeUzyh f20479RSAaY;

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ႫBᙷíⴙü〧Î㱪Ô㷡ýᧃRᏦSᨖA㿘Ñ㖺a㪝êゃãᐙæℋY㚣Ðⶹb㷉ÓḹL$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public static final class zyhKqkFVOX extends AbstractC0628fl implements InterfaceC1999vIEcrQ {

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public /* synthetic */ Object f20481EcrQTnpuWeUz;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public int f20482hKqkFVOX;

        public zyhKqkFVOX(vIEcrQTn viecrqtn) {
            super(2, viecrqtn);
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
        public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
            zyhKqkFVOX zyhkqkfvox = BRSAaYbL.this.new zyhKqkFVOX(viecrqtn);
            zyhkqkfvox.f20481EcrQTnpuWeUz = obj;
            return zyhkqkfvox;
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM18390jtfZsNJMlC = P.m18390jtfZsNJMlC();
            int i = this.f20482hKqkFVOX;
            if (i == 0) {
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
                InterfaceC2025vIEcrQTnpuWeUzy interfaceC2025vIEcrQTnpuWeUzy = (InterfaceC2025vIEcrQTnpuWeUzy) this.f20481EcrQTnpuWeUz;
                BRSAaYbL bRSAaYbL = BRSAaYbL.this;
                this.f20482hKqkFVOX = 1;
                if (bRSAaYbL.mo22113EcrQTnpuWeU(interfaceC2025vIEcrQTnpuWeUzy, this) == objM18390jtfZsNJMlC) {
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
        public final Object invoke(InterfaceC2025vIEcrQTnpuWeUzy interfaceC2025vIEcrQTnpuWeUzy, vIEcrQTn viecrqtn) {
            return ((zyhKqkFVOX) create(interfaceC2025vIEcrQTnpuWeUzy, viecrqtn)).invokeSuspend(Ho.f16996zyhKqkFVOX);
        }
    }

    public BRSAaYbL(crQTnpuWeUzyh crqtnpuweuzyh, InterfaceC2263LdHgwGPDjt interfaceC2263LdHgwGPDjt, int i, EnumC2337Cixm enumC2337Cixm) {
        super(interfaceC2263LdHgwGPDjt, i, enumC2337Cixm);
        this.f20479RSAaY = crqtnpuweuzyh;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static /* synthetic */ Object m22111qkFVOXoB(BRSAaYbL bRSAaYbL, InterfaceC2025vIEcrQTnpuWeUzy interfaceC2025vIEcrQTnpuWeUzy, vIEcrQTn viecrqtn) {
        if (bRSAaYbL.f22395EcrQTnpuWeUz == -3) {
            InterfaceC2263LdHgwGPDjt context = viecrqtn.getContext();
            InterfaceC2263LdHgwGPDjt interfaceC2263LdHgwGPDjtM25712fZsNJMl = npuWeUzyhKqk.m25712fZsNJMl(context, bRSAaYbL.f22396hKqkFVOX);
            if (N.m18265EcrQTnpuWeUzy(interfaceC2263LdHgwGPDjtM25712fZsNJMl, context)) {
                Object objMo22113EcrQTnpuWeU = bRSAaYbL.mo22113EcrQTnpuWeU(interfaceC2025vIEcrQTnpuWeUzy, viecrqtn);
                return objMo22113EcrQTnpuWeU == P.m18390jtfZsNJMlC() ? objMo22113EcrQTnpuWeU : Ho.f16996zyhKqkFVOX;
            }
            InterfaceC2155QTnpuWeUzy.EcrQTnpuWeUzy ecrQTnpuWeUzy = InterfaceC2155QTnpuWeUzy.f22767oBRSAaY;
            if (N.m18265EcrQTnpuWeUzy(interfaceC2263LdHgwGPDjtM25712fZsNJMl.get(ecrQTnpuWeUzy), context.get(ecrQTnpuWeUzy))) {
                Object objM22114RSAaYbLdHgwGP = bRSAaYbL.m22114RSAaYbLdHgwGP(interfaceC2025vIEcrQTnpuWeUzy, interfaceC2263LdHgwGPDjtM25712fZsNJMl, viecrqtn);
                return objM22114RSAaYbLdHgwGP == P.m18390jtfZsNJMlC() ? objM22114RSAaYbLdHgwGP : Ho.f16996zyhKqkFVOX;
            }
        }
        Object objCollect = super.collect(interfaceC2025vIEcrQTnpuWeUzy, viecrqtn);
        return objCollect == P.m18390jtfZsNJMlC() ? objCollect : Ho.f16996zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public static /* synthetic */ Object m22112zyhKq(BRSAaYbL bRSAaYbL, InterfaceC1203sd interfaceC1203sd, vIEcrQTn viecrqtn) {
        Object objMo22113EcrQTnpuWeU = bRSAaYbL.mo22113EcrQTnpuWeU(new C1297uh(interfaceC1203sd), viecrqtn);
        return objMo22113EcrQTnpuWeU == P.m18390jtfZsNJMlC() ? objMo22113EcrQTnpuWeU : Ho.f16996zyhKqkFVOX;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2049xdf894851, com.dev47apps.obsdroidcam.crQTnpuWeUzyh
    public Object collect(InterfaceC2025vIEcrQTnpuWeUzy interfaceC2025vIEcrQTnpuWeUzy, vIEcrQTn viecrqtn) {
        return m22111qkFVOXoB(this, interfaceC2025vIEcrQTnpuWeUzy, viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2049xdf894851
    public String toString() {
        return this.f20479RSAaY + " -> " + super.toString();
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public abstract Object mo22113EcrQTnpuWeU(InterfaceC2025vIEcrQTnpuWeUzy interfaceC2025vIEcrQTnpuWeUzy, vIEcrQTn viecrqtn);

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final Object m22114RSAaYbLdHgwGP(InterfaceC2025vIEcrQTnpuWeUzy interfaceC2025vIEcrQTnpuWeUzy, InterfaceC2263LdHgwGPDjt interfaceC2263LdHgwGPDjt, vIEcrQTn viecrqtn) {
        return aYbLdHgwGPDjtfZ.m22288ixm(interfaceC2263LdHgwGPDjt, aYbLdHgwGPDjtfZ.m22287RSAaYb(interfaceC2025vIEcrQTnpuWeUzy, viecrqtn.getContext()), null, new zyhKqkFVOX(null), viecrqtn, 4, null);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2049xdf894851
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public Object mo22115qkFVOXoBRSAaY(InterfaceC1203sd interfaceC1203sd, vIEcrQTn viecrqtn) {
        return m22112zyhKq(this, interfaceC1203sd, viecrqtn);
    }
}
