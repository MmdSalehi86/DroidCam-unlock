package androidx.privacysandbox.ads.adservices.adselection;

import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.dev47apps.obsdroidcam.InterfaceC2153hKqkFVOXoB;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC2153hKqkFVOXoB(c = "androidx.privacysandbox.ads.adservices.adselection.AdSelectionManagerImplCommon", f = "AdSelectionManagerImplCommon.kt", l = {44}, m = "selectAds$suspendImpl")
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
public final class AdSelectionManagerImplCommon$selectAds$1 extends AbstractC1771ixm {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public int f13556VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ AdSelectionManagerImplCommon f13557EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public /* synthetic */ Object f13558hKqkFVOX;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdSelectionManagerImplCommon$selectAds$1(AdSelectionManagerImplCommon adSelectionManagerImplCommon, vIEcrQTn viecrqtn) {
        super(viecrqtn);
        this.f13557EcrQTnpuWeUz = adSelectionManagerImplCommon;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) {
        this.f13558hKqkFVOX = obj;
        this.f13556VOXoBRSAa |= BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
        return AdSelectionManagerImplCommon.m13399qkFVOXoB(this.f13557EcrQTnpuWeUz, null, this);
    }
}
