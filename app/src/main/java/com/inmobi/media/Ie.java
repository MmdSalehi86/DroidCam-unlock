package com.inmobi.media;

import android.content.Context;
import com.applovin.sdk.AppLovinMediationProvider;
import com.dev47apps.obsdroidcam.AbstractC1274u2;
import com.dev47apps.obsdroidcam.AbstractC2104HgwGPDjtfZsNJMl;
import com.dev47apps.obsdroidcam.AbstractC2183aYbLdHgw;
import com.dev47apps.obsdroidcam.InterfaceC1049p2;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.dev47apps.obsdroidcam.gwGPDjtfZ;
import com.inmobi.media.ads.network.common.model.LandingPageParam;
import com.inmobi.media.ads.network.common.model.MetaInfo;
import com.inmobi.media.ads.network.inmobiJson.model.CTA;
import com.inmobi.media.ads.network.inmobiJson.model.Description;
import com.inmobi.media.ads.network.inmobiJson.model.Icon;
import com.inmobi.media.ads.network.inmobiJson.model.Image;
import com.inmobi.media.ads.network.inmobiJson.model.InMobiJsonResponse;
import com.inmobi.media.ads.network.inmobiJson.model.JsonAssetObject;
import com.inmobi.media.ads.network.inmobiJson.model.Link;
import com.inmobi.media.ads.network.inmobiJson.model.NativeImage;
import com.inmobi.media.ads.network.inmobiJson.model.NativeMedia;
import com.inmobi.media.ads.network.inmobiJson.model.NativeVideo;
import com.inmobi.media.ads.network.inmobiJson.model.Title;
import com.inmobi.media.core.config.models.AdConfig;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class Ie extends AbstractC3229y {
    public final Ni b;
    public final C2858jh c;
    public final L4 d;
    public final AbstractC2739f1 e;
    public final C2622ad f;
    public final Rc g;
    public final InterfaceC2206gwGPDjtfZsNJM h;
    public final InterfaceC1049p2 i;
    public final InterfaceC1049p2 j;
    public final InterfaceC1049p2 k;
    public final InterfaceC1049p2 l;
    public final InterfaceC1049p2 m;
    public final InterfaceC1049p2 n;
    public final InterfaceC1049p2 o;
    public final InterfaceC1049p2 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Ie(Ni ni, C2858jh c2858jh, L4 l4, AbstractC2739f1 abstractC2739f1, C2622ad c2622ad, Rc rc) {
        super(rc.a);
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(ni, "renderedStateCache");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2858jh, "publisherNativeViewData");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(l4, "contextualDataHandler");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(abstractC2739f1, "adSessionManager");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2622ad, "nativeBeaconProcessor");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(rc, "nativeAdUnitComponent");
        this.b = ni;
        this.c = c2858jh;
        this.d = l4;
        this.e = abstractC2739f1;
        this.f = c2622ad;
        this.g = rc;
        this.h = X4.a(k());
        this.i = AbstractC1274u2.m21561zyhKqkFVOX(new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.ⱑÅ㐳ÃᒶÄ㸣ï㨜Ý㽢h㧂ôụK㴆ÏᓌÂ㗉q㡷ÍᲸk㓟F㣰V㾷çㅛO㦄Õ㑊Ø㼰XᴼÞᓀöၷÒ㣨äᖛo㗹Bὣí㕼üẚÎḕÔᅬýḯR㐋S
            @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
            public final Object invoke() {
                return com.inmobi.media.Ie.g(this.f22041hKqkFVOX);
            }
        });
        this.j = AbstractC1274u2.m21561zyhKqkFVOX(new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.㴿Âᬮq㼏ÍᓖkᚾFỦV㻀çᴢO㱠Õ㔶Ø㓣XᵈÞ㛞öㄶÒにä㿹oᔺBぶíᜏüኰÎἽÔᎎýሰRᬋSᵧA㓂ÑᥛaᕾêጬãⱥæᦘY㻲Ð㨓b㼹ÓῺL
            @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
            public final Object invoke() {
                return com.inmobi.media.Ie.c(this.f23373hKqkFVOX);
            }
        });
        this.k = AbstractC1274u2.m21561zyhKqkFVOX(new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.ᕝé〺úᣵlㄨþ㡄ù㼞ò㡟ÿ㹈C㥤µァñᅛå㵉iᒝxᵩm㺫Ëᢸë㗏
            @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
            public final Object invoke() {
                return com.inmobi.media.Ie.e(this.f20908hKqkFVOX);
            }
        });
        this.l = AbstractC1274u2.m21561zyhKqkFVOX(new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.Ṿlቡþ㤋ù㹧òⱂÿᠹCᙂµℭñỎå㗇iᮏx㱔m㞝Ë㤛ëᄇẉⰓᙳᱯヾ㚱㸋ㅺ㻵ᛮᲵ㬼ᕵ㣬ጇስᇉ㢈だ
            @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
            public final Object invoke() {
                return com.inmobi.media.Ie.h(this.f21722hKqkFVOX);
            }
        });
        this.m = AbstractC1274u2.m21561zyhKqkFVOX(new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.㶞UᒌÈᇲÉ㻊ÚᖹzᏟû㯩yᥱÅẻÃ㸲Ä㣥ïᑵÝ㘹hᲧôᖁKᙋÏ㒪Â㣝q㾊Í㓒kばF㖢V㠽ç
            @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
            public final Object invoke() {
                return com.inmobi.media.Ie.b(this.f23447hKqkFVOX);
            }
        });
        this.n = AbstractC1274u2.m21561zyhKqkFVOX(new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.ルv㮕I㔋óᱏÊᑡÜ㗢Æ㤵ªパºᬕEℾcᚖr㖚îᐽQᔍøᦋTᶜn㒢Ì㘲p㢤u㗌W
            @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
            public final Object invoke() {
                return com.inmobi.media.Ie.a(this.f22351hKqkFVOX);
            }
        });
        this.o = AbstractC1274u2.m21561zyhKqkFVOX(new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.ᅋùዯò㦂ÿẏC㗝µᖭñ㢥åᠽi㚹xᾴmᔉËᲅëᜪᚷ㔡ᰡㆂᘭ
            @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
            public final Object invoke() {
                return com.inmobi.media.Ie.f(this.f20529hKqkFVOX);
            }
        });
        this.p = AbstractC1274u2.m21561zyhKqkFVOX(new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.ーÈᴃÉᥟÚ㫩z㳧û㦔y㮴ÅΐÃ㟩Ä㸆ï〡Ý㩛hずô㩺KᏱÏ㢛Â㩽qⲕÍ㯷k㭅F㥙VḮçᖀOᆬÕㅒØᎷX
            @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
            public final Object invoke() {
                return com.inmobi.media.Ie.d(this.f22369hKqkFVOX);
            }
        });
    }

    public static final Ii a(Ie ie) {
        return new Ii(ie.d, ie.e, ie.g);
    }

    public static final C2751fd b(Ie ie) {
        Rc rc = ie.g;
        AbstractC2739f1 abstractC2739f1 = ie.e;
        L4 l4 = ie.d;
        C2622ad c2622ad = ie.f;
        C3191wd c3191wd = (C3191wd) ie.p.getValue();
        InterfaceC3213x9 interfaceC3213x9L = ie.l();
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(rc, "<this>");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(abstractC2739f1, "clickSession");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(l4, "contextualDataHandler");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2622ad, "nativeBeaconProcessor");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c3191wd, "nativeLandingPageHandler");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(rc, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        JsonAssetObject assetsObject = rc.b.getAssetsObject();
        if (assetsObject != null) {
            Title title = assetsObject.getTitle();
            if (title != null) {
                Link link = title.getLink();
                linkedHashMap.put((short) 3, new Xc(link != null ? link.getUrl() : null, title.getTrackers()));
            }
            Description description = assetsObject.getDescription();
            if (description != null) {
                Link link2 = description.getLink();
                linkedHashMap.put((short) 4, new Xc(link2 != null ? link2.getUrl() : null, description.getTrackers()));
            }
            Icon icon = assetsObject.getIcon();
            if (icon != null) {
                Link link3 = icon.getLink();
                linkedHashMap.put((short) 5, new Xc(link3 != null ? link3.getUrl() : null, icon.getTrackers()));
            }
            CTA cta = assetsObject.getCta();
            if (cta != null) {
                Link link4 = cta.getLink();
                linkedHashMap.put((short) 6, new Xc(link4 != null ? link4.getUrl() : null, cta.getTrackers()));
            }
            Image adChoice = assetsObject.getAdChoice();
            if (adChoice != null) {
                Link link5 = adChoice.getLink();
                linkedHashMap.put((short) 7, new Xc(link5 != null ? link5.getUrl() : null, adChoice.getTrackers()));
            } else {
                linkedHashMap.put((short) 7, new Xc(rc.a.b.a.b.getNative().getAdChoiceConfig().getLink(), AbstractC2104HgwGPDjtfZsNJMl.m24801fZsNJMl()));
            }
        }
        return new C2751fd(c3191wd, abstractC2739f1, l4, c2622ad, new C2725ed(rc.e, new Si(linkedHashMap, rc.b.getMainLink(), rc.a.b.g)), interfaceC3213x9L);
    }

    public static final C3087sd c(Ie ie) {
        InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM = ie.h;
        Tn tn = (Tn) ie.i.getValue();
        Rc rc = ie.g;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(rc, "<this>");
        AdConfig.NativeViewabilityConfig viewabilityConfig = rc.a.b.a.b.getNative().getViewabilityConfig();
        F f = rc.a.b.m;
        Wn wn = new Wn(viewabilityConfig.getImpressionConfig().getPollInterval(), f.d, Gl.a(viewabilityConfig.getParentMinDimension().getDimensions()), f.c);
        com.dev47apps.obsdroidcam.T8 t8 = ((Xo) ie.l.getValue()).b;
        ie.l();
        return new C3087sd(interfaceC2206gwGPDjtfZsNJM, tn, wn, t8);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002b  */
    public static final C3191wd d(Ie ie) {
        boolean z;
        String creativeType;
        String openMode;
        List<LandingPageParam> landingPageParams;
        LandingPageParam landingPageParam;
        List<LandingPageParam> landingPageParams2;
        LandingPageParam landingPageParam2;
        Context context = ie.g.a.a.b;
        G g = ie.a.b;
        MetaInfo metaInfo = g.d;
        if (metaInfo != null && (landingPageParams2 = metaInfo.getLandingPageParams()) != null && (landingPageParam2 = (LandingPageParam) AbstractC2183aYbLdHgw.m25148xb13f1487(landingPageParams2, 0)) != null) {
            z = landingPageParam2.getSupportLockScreen();
        }
        G g2 = ie.a.b;
        C2626ah c2626ah = g2.a.a;
        long j = c2626ah.a;
        String str = g2.m.b;
        String str2 = c2626ah.h;
        String str3 = g2.c;
        MetaInfo metaInfo2 = g2.d;
        if (metaInfo2 == null || (creativeType = metaInfo2.getCreativeType()) == null) {
            creativeType = AppLovinMediationProvider.UNKNOWN;
        }
        String str4 = creativeType;
        String str5 = ie.g.a.b.i;
        if (str5 == null) {
            str5 = "";
        }
        String str6 = str5;
        G g3 = ie.a.b;
        boolean z2 = g3.b.a;
        MetaInfo metaInfo3 = g3.d;
        if (metaInfo3 == null || (landingPageParams = metaInfo3.getLandingPageParams()) == null || (landingPageParam = (LandingPageParam) AbstractC2183aYbLdHgw.m25148xb13f1487(landingPageParams, 0)) == null || (openMode = landingPageParam.getOpenMode()) == null) {
            openMode = "DEFAULT";
        }
        return new C3191wd(new C3217xd(context, g, z, new C2930mb(j, str, str2, "native", str3, str4, str6, z2, openMode), (Qc) ie.g.f.getValue(), ie.g.c, ie.l()));
    }

    public static final Sd e(Ie ie) {
        AbstractC2828ic s5;
        NativeMedia media;
        NativeVideo video;
        InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM = ie.h;
        Rc rc = ie.g;
        Tn tn = (Tn) ie.i.getValue();
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(rc, "<this>");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(tn, "viewHolderConfig");
        E e = rc.a.b.n;
        InMobiJsonResponse inMobiJsonResponse = rc.b;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(inMobiJsonResponse, "<this>");
        JsonAssetObject assetsObject = inMobiJsonResponse.getAssetsObject();
        if ((assetsObject == null || (media = assetsObject.getMedia()) == null || (video = media.getVideo()) == null) ? false : video.getRequired()) {
            s5 = new C2942mn(((C3242yc) rc.g.getValue()).e, e.a);
        } else {
            AdConfig.NativeViewabilityConfig viewabilityConfig = rc.a.b.a.b.getNative().getViewabilityConfig();
            s5 = new S5(tn, new Wn(viewabilityConfig.getImpressionConfig().getPollInterval(), e.b, Gl.a(viewabilityConfig.getParentMinDimension().getDimensions()), e.a));
        }
        return new Sd(interfaceC2206gwGPDjtfZsNJM, s5, ((Xo) ie.l.getValue()).b);
    }

    public static final C2910lh f(Ie ie) {
        ie.getClass();
        return new C2910lh();
    }

    public static final Tn g(Ie ie) {
        NativeMedia media;
        NativeImage image;
        Icon icon;
        NativeMedia media2;
        NativeVideo video;
        NativeMedia media3;
        NativeMedia media4;
        Rc rc = ie.g;
        C2858jh c2858jh = ie.c;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(rc, "<this>");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2858jh, "publisherNativeViewData");
        AdConfig.NativeConfig nativeConfig = rc.a.b.a.b.getNative();
        JsonAssetObject assetsObject = rc.b.getAssetsObject();
        Boolean boolValueOf = null;
        String type = (assetsObject == null || (media4 = assetsObject.getMedia()) == null) ? null : media4.getType();
        InMobiJsonResponse inMobiJsonResponse = rc.b;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(inMobiJsonResponse, "<this>");
        JsonAssetObject assetsObject2 = inMobiJsonResponse.getAssetsObject();
        if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy((assetsObject2 == null || (media3 = assetsObject2.getMedia()) == null) ? null : media3.getType(), "video")) {
            JsonAssetObject assetsObject3 = inMobiJsonResponse.getAssetsObject();
            if (assetsObject3 != null && (media2 = assetsObject3.getMedia()) != null && (video = media2.getVideo()) != null) {
                boolValueOf = Boolean.valueOf(video.getRequired());
            }
        } else {
            JsonAssetObject assetsObject4 = inMobiJsonResponse.getAssetsObject();
            if (assetsObject4 != null && (media = assetsObject4.getMedia()) != null && (image = media.getImage()) != null) {
                boolValueOf = Boolean.valueOf(image.getRequired());
            }
        }
        boolean required = false;
        boolean zBooleanValue = boolValueOf != null ? boolValueOf.booleanValue() : false;
        if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(type, "video")) {
            if (!zBooleanValue) {
                required = true;
            }
        } else if (assetsObject != null && (icon = assetsObject.getIcon()) != null) {
            required = icon.getRequired();
        }
        return new Tn(required, zBooleanValue, Gl.a(nativeConfig.getViewabilityConfig().getIconMinDimension().getDimensions()), Gl.a(nativeConfig.getViewabilityConfig().getMediaMinDimension().getDimensions()), c2858jh);
    }

    public static final Xo h(Ie ie) {
        return new Xo(ie.a.b.a.b.getViewability().getWindowPollingInterval(), ie.h, ie.c.a.getParentView(), ie.l());
    }
}
