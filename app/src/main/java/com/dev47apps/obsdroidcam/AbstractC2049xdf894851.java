package com.dev47apps.obsdroidcam;

import java.util.ArrayList;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ㅐÑᘕa㼋êᣎã㓶æᛉY㚈Ð㜍b㶷ÓሞLᢽdḬHየì㠼g㖈wἾáᘊGጮPⲖD㞙jᾄÇ㧶t㫅âⱠÛ㗑f㹩Áㄚà㹳ZユèᲝÙ㶀s㪨N㑭J, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2049xdf894851 implements InterfaceC2334bLdHgwGPDjtfZsNJM {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final EnumC2337Cixm f22394VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final int f22395EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final InterfaceC2263LdHgwGPDjt f22396hKqkFVOX;

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ㅐÑᘕa㼋êᣎã㓶æᛉY㚈Ð㜍b㶷ÓሞLᢽdḬHየì㠼g㖈wἾáᘊGጮPⲖD㞙jᾄÇ㧶t㫅âⱠÛ㗑f㹩Áㄚà㹳ZユèᲝÙ㶀s㪨N㑭J$ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: invalid class name */
    public static final class EcrQTnpuWeUzy extends AbstractC0628fl implements InterfaceC1999vIEcrQ {

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public /* synthetic */ Object f22398EcrQTnpuWeUz;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public int f22399hKqkFVOX;

        public EcrQTnpuWeUzy(vIEcrQTn viecrqtn) {
            super(2, viecrqtn);
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
        public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
            EcrQTnpuWeUzy ecrQTnpuWeUzy = AbstractC2049xdf894851.this.new EcrQTnpuWeUzy(viecrqtn);
            ecrQTnpuWeUzy.f22398EcrQTnpuWeUz = obj;
            return ecrQTnpuWeUzy;
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM18390jtfZsNJMlC = P.m18390jtfZsNJMlC();
            int i = this.f22399hKqkFVOX;
            if (i == 0) {
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
                InterfaceC1203sd interfaceC1203sd = (InterfaceC1203sd) this.f22398EcrQTnpuWeUz;
                AbstractC2049xdf894851 abstractC2049xdf894851 = AbstractC2049xdf894851.this;
                this.f22399hKqkFVOX = 1;
                if (abstractC2049xdf894851.mo22115qkFVOXoBRSAaY(interfaceC1203sd, this) == objM18390jtfZsNJMlC) {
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
        public final Object invoke(InterfaceC1203sd interfaceC1203sd, vIEcrQTn viecrqtn) {
            return ((EcrQTnpuWeUzy) create(interfaceC1203sd, viecrqtn)).invokeSuspend(Ho.f16996zyhKqkFVOX);
        }
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ㅐÑᘕa㼋êᣎã㓶æᛉY㚈Ð㜍b㶷ÓሞLᢽdḬHየì㠼g㖈wἾáᘊGጮPⲖD㞙jᾄÇ㧶t㫅âⱠÛ㗑f㹩Áㄚà㹳ZユèᲝÙ㶀s㪨N㑭J$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public static final class zyhKqkFVOX extends AbstractC0628fl implements InterfaceC1999vIEcrQ {

        /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
        public final /* synthetic */ InterfaceC2025vIEcrQTnpuWeUzy f22400VOXoBRSAa;

        /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
        public final /* synthetic */ AbstractC2049xdf894851 f22401RSAaY;

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public /* synthetic */ Object f22402EcrQTnpuWeUz;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public int f22403hKqkFVOX;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public zyhKqkFVOX(InterfaceC2025vIEcrQTnpuWeUzy interfaceC2025vIEcrQTnpuWeUzy, AbstractC2049xdf894851 abstractC2049xdf894851, vIEcrQTn viecrqtn) {
            super(2, viecrqtn);
            this.f22400VOXoBRSAa = interfaceC2025vIEcrQTnpuWeUzy;
            this.f22401RSAaY = abstractC2049xdf894851;
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
        public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
            zyhKqkFVOX zyhkqkfvox = new zyhKqkFVOX(this.f22400VOXoBRSAa, this.f22401RSAaY, viecrqtn);
            zyhkqkfvox.f22402EcrQTnpuWeUz = obj;
            return zyhkqkfvox;
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM18390jtfZsNJMlC = P.m18390jtfZsNJMlC();
            int i = this.f22403hKqkFVOX;
            if (i == 0) {
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
                InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM = (InterfaceC2206gwGPDjtfZsNJM) this.f22402EcrQTnpuWeUz;
                InterfaceC2025vIEcrQTnpuWeUzy interfaceC2025vIEcrQTnpuWeUzy = this.f22400VOXoBRSAa;
                InterfaceC0337Ue interfaceC0337UeM24629DjtfZs = this.f22401RSAaY.m24629DjtfZs(interfaceC2206gwGPDjtfZsNJM);
                this.f22403hKqkFVOX = 1;
                if (jtfZsNJMl.m22681fZsNJMl(interfaceC2025vIEcrQTnpuWeUzy, interfaceC0337UeM24629DjtfZs, this) == objM18390jtfZsNJMlC) {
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

    public AbstractC2049xdf894851(InterfaceC2263LdHgwGPDjt interfaceC2263LdHgwGPDjt, int i, EnumC2337Cixm enumC2337Cixm) {
        this.f22396hKqkFVOX = interfaceC2263LdHgwGPDjt;
        this.f22395EcrQTnpuWeUz = i;
        this.f22394VOXoBRSAa = enumC2337Cixm;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static /* synthetic */ Object m24628oBRSAaY(AbstractC2049xdf894851 abstractC2049xdf894851, InterfaceC2025vIEcrQTnpuWeUzy interfaceC2025vIEcrQTnpuWeUzy, vIEcrQTn viecrqtn) {
        Object objM25057RSAaYb = AbstractC2145VOXoBRSAa.m25057RSAaYb(new zyhKqkFVOX(interfaceC2025vIEcrQTnpuWeUzy, abstractC2049xdf894851, null), viecrqtn);
        return objM25057RSAaYb == P.m18390jtfZsNJMlC() ? objM25057RSAaYb : Ho.f16996zyhKqkFVOX;
    }

    @Override // com.dev47apps.obsdroidcam.crQTnpuWeUzyh
    public Object collect(InterfaceC2025vIEcrQTnpuWeUzy interfaceC2025vIEcrQTnpuWeUzy, vIEcrQTn viecrqtn) {
        return m24628oBRSAaY(this, interfaceC2025vIEcrQTnpuWeUzy, viecrqtn);
    }

    public String toString() {
        ArrayList arrayList = new ArrayList(4);
        String strM24630RSAaYb = m24630RSAaYb();
        if (strM24630RSAaYb != null) {
            arrayList.add(strM24630RSAaYb);
        }
        if (this.f22396hKqkFVOX != C2230YbLdHgw.f22967hKqkFVOX) {
            arrayList.add("context=" + this.f22396hKqkFVOX);
        }
        if (this.f22395EcrQTnpuWeUz != -3) {
            arrayList.add("capacity=" + this.f22395EcrQTnpuWeUz);
        }
        if (this.f22394VOXoBRSAa != EnumC2337Cixm.SUSPEND) {
            arrayList.add("onBufferOverflow=" + this.f22394VOXoBRSAa);
        }
        return hKqkFVO.m23260zyhKqkFVOX(this) + '[' + AbstractC2183aYbLdHgw.m25161x6428a58a(arrayList, ", ", null, null, 0, null, null, 62, null) + ']';
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public InterfaceC0337Ue m24629DjtfZs(InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM) {
        return AbstractC1113qd.m21208ixm(interfaceC2206gwGPDjtfZsNJM, this.f22396hKqkFVOX, m24633YbLdHgwGPDjtfZsN(), this.f22394VOXoBRSAa, EnumC2450qkFVOXoB.ATOMIC, null, m24631fZsNJMl(), 16, null);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public String m24630RSAaYb() {
        return null;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final InterfaceC1999vIEcrQ m24631fZsNJMl() {
        return new EcrQTnpuWeUzy(null);
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public crQTnpuWeUzyh mo24632lCixm() {
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0013  */
    @Override // com.dev47apps.obsdroidcam.InterfaceC2334bLdHgwGPDjtfZsNJM
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public crQTnpuWeUzyh mo18184ixm(InterfaceC2263LdHgwGPDjt interfaceC2263LdHgwGPDjt, int i, EnumC2337Cixm enumC2337Cixm) {
        InterfaceC2263LdHgwGPDjt interfaceC2263LdHgwGPDjtPlus = interfaceC2263LdHgwGPDjt.plus(this.f22396hKqkFVOX);
        if (enumC2337Cixm == EnumC2337Cixm.SUSPEND) {
            int i2 = this.f22395EcrQTnpuWeUz;
            if (i2 != -3) {
                if (i == -3) {
                    i = i2;
                } else if (i2 != -2) {
                    if (i == -2) {
                        i = i2;
                    } else {
                        i += i2;
                        if (i < 0) {
                            i = Integer.MAX_VALUE;
                        }
                    }
                }
            }
            enumC2337Cixm = this.f22394VOXoBRSAa;
        }
        return (N.m18265EcrQTnpuWeUzy(interfaceC2263LdHgwGPDjtPlus, this.f22396hKqkFVOX) && i == this.f22395EcrQTnpuWeUz && enumC2337Cixm == this.f22394VOXoBRSAa) ? this : mo23075puWeUzyhK(interfaceC2263LdHgwGPDjtPlus, i, enumC2337Cixm);
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public abstract AbstractC2049xdf894851 mo23075puWeUzyhK(InterfaceC2263LdHgwGPDjt interfaceC2263LdHgwGPDjt, int i, EnumC2337Cixm enumC2337Cixm);

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final int m24633YbLdHgwGPDjtfZsN() {
        int i = this.f22395EcrQTnpuWeUz;
        if (i == -3) {
            return -2;
        }
        return i;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public abstract Object mo22115qkFVOXoBRSAaY(InterfaceC1203sd interfaceC1203sd, vIEcrQTn viecrqtn);
}
