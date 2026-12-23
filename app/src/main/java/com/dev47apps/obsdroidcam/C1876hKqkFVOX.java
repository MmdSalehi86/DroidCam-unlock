package com.dev47apps.obsdroidcam;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ỉÅ㒿Ã㻟Ä㱣ï㼛Ý㐗hዏô㓥KᢲÏᄔÂ㚳q㧑Í㪯kᓁF㥮Vᇚç㙾OⵔÕᖤØ㙬XᕪÞ㤦ö, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C1876hKqkFVOX extends AbstractC2109KqkFVOXoB implements InterfaceC2401wGPDjtfZ {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final String f21777VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final boolean f21778RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final Handler f21779EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final C1876hKqkFVOX f21780LdHgwGPDjtfZsNJM;

    public C1876hKqkFVOX(Handler handler, String str, boolean z) {
        super(null);
        this.f21779EcrQTnpuWeUz = handler;
        this.f21777VOXoBRSAa = str;
        this.f21778RSAaY = z;
        this.f21780LdHgwGPDjtfZsNJM = z ? this : new C1876hKqkFVOX(handler, str, true);
    }

    /* JADX INFO: renamed from: Ⴧy㼗ÅᘁÃㄫÄᯤïမÝᾭh㿦ôቬK㼂ÏṮÂ㫉q㹢Í㒹kቿFⅷV㞣çᛢOᛥÕℷØ㬯XᲟÞ, reason: contains not printable characters */
    public static final void m23939yhKqkFVOX(C1876hKqkFVOX c1876hKqkFVOX, Runnable runnable) {
        c1876hKqkFVOX.f21779EcrQTnpuWeUz.removeCallbacks(runnable);
    }

    /* JADX INFO: renamed from: ᖊÓ㝰L㓻d㥻HᱞìᵢgᥥwᎽáᢵGⴹPằDㄘjᢌÇ, reason: contains not printable characters */
    public static final Ho m23940LdHgwGPDj(C1876hKqkFVOX c1876hKqkFVOX, Runnable runnable, Throwable th) {
        c1876hKqkFVOX.f21779EcrQTnpuWeUz.removeCallbacks(runnable);
        return Ho.f16996zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: 㰦Ð㬤bᴓÓ㓤LᬬdჽHៗìᑶgᘵw㝹áᬌGᛌPぇD㞇j㮫Ç㾒tᶋâ㢲Û㔺f㳯ÁᓊàᙞZ㾋èⱋÙ㿷s, reason: contains not printable characters */
    public static final void m23943bLdHgwGPDjtfZs(crQTnpuWeUz crqtnpuweuz, C1876hKqkFVOX c1876hKqkFVOX) {
        crqtnpuweuz.mo19482qkFVOXoBRSAaY(c1876hKqkFVOX, Ho.f16996zyhKqkFVOX);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C1876hKqkFVOX)) {
            return false;
        }
        C1876hKqkFVOX c1876hKqkFVOX = (C1876hKqkFVOX) obj;
        return c1876hKqkFVOX.f21779EcrQTnpuWeUz == this.f21779EcrQTnpuWeUz && c1876hKqkFVOX.f21778RSAaY == this.f21778RSAaY;
    }

    public int hashCode() {
        return System.identityHashCode(this.f21779EcrQTnpuWeUz) ^ (this.f21778RSAaY ? 1231 : 1237);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2035oBRSAaYbLdH
    public String toString() {
        String strM21948fZsNJMlCixm = m21948fZsNJMlCixm();
        if (strM21948fZsNJMlCixm != null) {
            return strM21948fZsNJMlCixm;
        }
        String string = this.f21777VOXoBRSAa;
        if (string == null) {
            string = this.f21779EcrQTnpuWeUz.toString();
        }
        if (!this.f21778RSAaY) {
            return string;
        }
        return string + ".immediate";
    }

    /* JADX INFO: renamed from: ᄳûᛶy㦶ÅᖸÃṩÄ㙺ï㧰Ýᵁh㚐ô㬬K㨹Ï㨋Âᦻq㣁Í㩇kᙿFᐝVᶔç㿩OᶰÕ㧥Ø㦎XⱝÞⴋö㞩Òᒇäↆo㓝Bᢃíᕞü, reason: contains not printable characters */
    public final void m23945yhKqkFVOXoB(InterfaceC2263LdHgwGPDjt interfaceC2263LdHgwGPDjt, Runnable runnable) {
        AbstractC1272u0.m21553ixm(interfaceC2263LdHgwGPDjt, new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed"));
        C2350wGPDjtfZsNJMl.m25589EcrQTnpuWeUzy().mo7140x30d4d93a(interfaceC2263LdHgwGPDjt, runnable);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2035oBRSAaYbLdH
    /* JADX INFO: renamed from: ᑭÅᄑÃᗢÄᘽïₖÝⲇh㔗ô㧯K㯋Ï㩣Âᥞq㜠Í㣒kᇑF㖌V㼐çᔑOᣑÕᆚØᰉXỖÞ㓠ö㫤ÒỹäẋoᠬBጚíᐁüᗤÎ㠯Ôᝏý㐐RዷS */
    public void mo7140x30d4d93a(InterfaceC2263LdHgwGPDjt interfaceC2263LdHgwGPDjt, Runnable runnable) {
        if (this.f21779EcrQTnpuWeUz.post(runnable)) {
            return;
        }
        m23945yhKqkFVOXoB(interfaceC2263LdHgwGPDjt, runnable);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2035oBRSAaYbLdH
    /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H */
    public boolean mo7141AaYbLdH(InterfaceC2263LdHgwGPDjt interfaceC2263LdHgwGPDjt) {
        return (this.f21778RSAaY && N.m18265EcrQTnpuWeUzy(Looper.myLooper(), this.f21779EcrQTnpuWeUz.getLooper())) ? false : true;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC2401wGPDjtfZ
    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ */
    public InterfaceC0107 mo17991ZsNJMlCixm(long j, final Runnable runnable, InterfaceC2263LdHgwGPDjt interfaceC2263LdHgwGPDjt) {
        if (this.f21779EcrQTnpuWeUz.postDelayed(runnable, AbstractC0218Fe.m17460oBRSAaY(j, 4611686018427387903L))) {
            return new InterfaceC0107() { // from class: com.dev47apps.obsdroidcam.ᶅyᘿÅ㪓ÃႴÄᾚïᚍÝዼhᗾôᔈKぎÏნÂ㗔q㾅Í㗜kㄱFჿVႣç㾞OᄸÕⲥØ㓰XⶳÞმö㗍Ò㕛äᔀo㰂B㧩í㽠üᠡÎዋÔⳟý
                @Override // com.dev47apps.obsdroidcam.InterfaceC0107
                /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
                public final void mo20411lCixm() {
                    C1876hKqkFVOX.m23939yhKqkFVOX(this.f21669hKqkFVOX, runnable);
                }
            };
        }
        m23945yhKqkFVOXoB(interfaceC2263LdHgwGPDjt, runnable);
        return C0707ha.f19116hKqkFVOX;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC2401wGPDjtfZ
    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá */
    public void mo17993YbLdHgw(long j, final crQTnpuWeUz crqtnpuweuz) {
        final Runnable runnable = new Runnable() { // from class: com.dev47apps.obsdroidcam.ṝêᛣã㣟æ㱹YṺÐⲈbᅧÓ㔠Lⴏd㯤H㻈ì㸞gⳛw㑯á㢕GḆP㸍Dㅦj㵠ÇᎣt㬵âደÛ㘄f㰘ÁᴺàἬZ㻚è㑣ÙዦsᎦN㪗J
            @Override // java.lang.Runnable
            public final void run() {
                C1876hKqkFVOX.m23943bLdHgwGPDjtfZs(crqtnpuweuz, this);
            }
        };
        if (this.f21779EcrQTnpuWeUz.postDelayed(runnable, AbstractC0218Fe.m17460oBRSAaY(j, 4611686018427387903L))) {
            crqtnpuweuz.mo19477lCixm(new InterfaceC1907DjtfZs() { // from class: com.dev47apps.obsdroidcam.ᦊõ〩e㱵U㳑È㢴ÉᇂÚᔾzᕨû㾴y㲩Å㨐Ã㳴ÄẃïეÝ㧓hᵆô㷮K㬧Ï㞲Â㱦qⰍÍ㘤k㺸FᯂVỒçᤖOᲔÕᙱØㅜXណÞ㴒ö㨏Ò㕀ä㾙oᱬB
                @Override // com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs
                public final Object invoke(Object obj) {
                    return C1876hKqkFVOX.m23940LdHgwGPDj(this.f21424hKqkFVOX, runnable, (Throwable) obj);
                }
            });
        } else {
            m23945yhKqkFVOXoB(crqtnpuweuz.getContext(), runnable);
        }
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1456y4
    /* JADX INFO: renamed from: 㮼CⰢµ㛯ñጥåⲃi㸏xⱖmᵳËḰëጓᒯ㲂ᇍᖖᓪ㛥ᰎṰ㽾㐕㦋ላヘᾧ㯌ᙺᕣ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public C1876hKqkFVOX mo21949qkFVOXoB() {
        return this.f21780LdHgwGPDjtfZsNJM;
    }

    public /* synthetic */ C1876hKqkFVOX(Handler handler, String str, int i, AbstractC2384x95afd76d abstractC2384x95afd76d) {
        this(handler, (i & 2) != 0 ? null : str);
    }

    public C1876hKqkFVOX(Handler handler, String str) {
        this(handler, str, false);
    }
}
