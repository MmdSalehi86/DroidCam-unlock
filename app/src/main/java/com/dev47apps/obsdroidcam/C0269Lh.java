package com.dev47apps.obsdroidcam;

import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.Lh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C0269Lh extends Vh {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Map f17215EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final Map f17216RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Map f17217ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Map f17218zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final Map f17219oBRSAaY;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0269Lh(Map map, Map map2, Map map3, Map map4, Map map5) {
        super(null);
        N.m18278jtfZsNJMlC(map, "class2ContextualFactory");
        N.m18278jtfZsNJMlC(map2, "polyBase2Serializers");
        N.m18278jtfZsNJMlC(map3, "polyBase2DefaultSerializerProvider");
        N.m18278jtfZsNJMlC(map4, "polyBase2NamedSerializers");
        N.m18278jtfZsNJMlC(map5, "polyBase2DefaultDeserializerProvider");
        this.f17218zyhKqkFVOX = map;
        this.f17215EcrQTnpuWeUzy = map2;
        this.f17217ixm = map3;
        this.f17216RSAaYb = map4;
        this.f17219oBRSAaY = map5;
    }

    @Override // com.dev47apps.obsdroidcam.Vh
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public S1 mo18037EcrQTnpuWeUzy(F1 f1, List list) {
        N.m18278jtfZsNJMlC(f1, "kClass");
        N.m18278jtfZsNJMlC(list, "typeArgumentsSerializers");
        AbstractC2092ixm.m24710zyhKqkFVOX(this.f17218zyhKqkFVOX.get(f1));
        if (AbstractC0361Ya.m19411zyhKqkFVOX(null)) {
            throw null;
        }
        return null;
    }

    @Override // com.dev47apps.obsdroidcam.Vh
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public InterfaceC2287lCixm mo18038RSAaYb(F1 f1, String str) {
        N.m18278jtfZsNJMlC(f1, "baseClass");
        Map map = (Map) this.f17216RSAaYb.get(f1);
        S1 s1 = map != null ? (S1) map.get(str) : null;
        if (!AbstractC0361Ya.m19411zyhKqkFVOX(s1)) {
            s1 = null;
        }
        if (s1 != null) {
            return s1;
        }
        Object obj = this.f17219oBRSAaY.get(f1);
        InterfaceC1907DjtfZs interfaceC1907DjtfZs = AbstractC1438xn.m21904lCixm(obj, 1) ? (InterfaceC1907DjtfZs) obj : null;
        if (interfaceC1907DjtfZs != null) {
            return (InterfaceC2287lCixm) interfaceC1907DjtfZs.invoke(str);
        }
        return null;
    }

    @Override // com.dev47apps.obsdroidcam.Vh
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public void mo18039zyhKqkFVOX(Xh xh) {
        N.m18278jtfZsNJMlC(xh, "collector");
        for (Map.Entry entry : this.f17218zyhKqkFVOX.entrySet()) {
            AbstractC2092ixm.m24710zyhKqkFVOX(entry.getValue());
        }
        for (Map.Entry entry2 : this.f17215EcrQTnpuWeUzy.entrySet()) {
            F1 f1 = (F1) entry2.getKey();
            for (Map.Entry entry3 : ((Map) entry2.getValue()).entrySet()) {
                F1 f2 = (F1) entry3.getKey();
                S1 s1 = (S1) entry3.getValue();
                N.m18267RSAaYb(f1, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
                N.m18267RSAaYb(f2, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
                N.m18267RSAaYb(s1, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
                xh.mo17239ixm(f1, f2, s1);
            }
        }
        for (Map.Entry entry4 : this.f17217ixm.entrySet()) {
            F1 f3 = (F1) entry4.getKey();
            InterfaceC1907DjtfZs interfaceC1907DjtfZs = (InterfaceC1907DjtfZs) entry4.getValue();
            N.m18267RSAaYb(f3, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
            N.m18267RSAaYb(interfaceC1907DjtfZs, "null cannot be cast to non-null type kotlin.Function1<@[ParameterName(name = 'value')] kotlin.Any, kotlinx.serialization.SerializationStrategy<kotlin.Any>?>{ kotlinx.serialization.modules.SerializersModuleKt.PolymorphicSerializerProvider<kotlin.Any> }");
            xh.mo17237EcrQTnpuWeUzy(f3, (InterfaceC1907DjtfZs) AbstractC1438xn.m21902RSAaYb(interfaceC1907DjtfZs, 1));
        }
        for (Map.Entry entry5 : this.f17219oBRSAaY.entrySet()) {
            F1 f4 = (F1) entry5.getKey();
            InterfaceC1907DjtfZs interfaceC1907DjtfZs2 = (InterfaceC1907DjtfZs) entry5.getValue();
            N.m18267RSAaYb(f4, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
            N.m18267RSAaYb(interfaceC1907DjtfZs2, "null cannot be cast to non-null type kotlin.Function1<@[ParameterName(name = 'className')] kotlin.String?, kotlinx.serialization.DeserializationStrategy<out kotlin.Any>?>{ kotlinx.serialization.modules.SerializersModuleKt.PolymorphicDeserializerProvider<out kotlin.Any> }");
            xh.mo17240zyhKqkFVOX(f4, (InterfaceC1907DjtfZs) AbstractC1438xn.m21902RSAaYb(interfaceC1907DjtfZs2, 1));
        }
    }

    @Override // com.dev47apps.obsdroidcam.Vh
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public InterfaceC0309Qh mo18040oBRSAaY(F1 f1, Object obj) {
        N.m18278jtfZsNJMlC(f1, "baseClass");
        N.m18278jtfZsNJMlC(obj, "value");
        if (!AbstractC1067pc.m21133lCixm(obj, f1)) {
            return null;
        }
        Map map = (Map) this.f17215EcrQTnpuWeUzy.get(f1);
        S1 s1 = map != null ? (S1) map.get(AbstractC0399af.m19654EcrQTnpuWeUzy(obj.getClass())) : null;
        if (!AbstractC0361Ya.m19411zyhKqkFVOX(s1)) {
            s1 = null;
        }
        if (s1 != null) {
            return s1;
        }
        Object obj2 = this.f17217ixm.get(f1);
        InterfaceC1907DjtfZs interfaceC1907DjtfZs = AbstractC1438xn.m21904lCixm(obj2, 1) ? (InterfaceC1907DjtfZs) obj2 : null;
        if (interfaceC1907DjtfZs != null) {
            return (InterfaceC0309Qh) interfaceC1907DjtfZs.invoke(obj);
        }
        return null;
    }
}
