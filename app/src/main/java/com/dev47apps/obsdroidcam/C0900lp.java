package com.dev47apps.obsdroidcam;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.lp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0900lp {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final InterfaceC2265EcrQTn f19491EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final InterfaceC0635fs f19492RSAaYb;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final InterfaceC1571hKqkFVOXoB f19493lCixm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final InterfaceC1580xm f19494ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final InterfaceC2192KqkFVOXoB f19495puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Context f19496zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final InterfaceC0762il f19497jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final InterfaceC2192KqkFVOXoB f19498qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final Executor f19499oBRSAaY;

    public C0900lp(Context context, InterfaceC2265EcrQTn interfaceC2265EcrQTn, InterfaceC1580xm interfaceC1580xm, InterfaceC0635fs interfaceC0635fs, Executor executor, InterfaceC0762il interfaceC0762il, InterfaceC2192KqkFVOXoB interfaceC2192KqkFVOXoB, InterfaceC2192KqkFVOXoB interfaceC2192KqkFVOXoB2, InterfaceC1571hKqkFVOXoB interfaceC1571hKqkFVOXoB) {
        this.f19496zyhKqkFVOX = context;
        this.f19491EcrQTnpuWeUzy = interfaceC2265EcrQTn;
        this.f19494ixm = interfaceC1580xm;
        this.f19492RSAaYb = interfaceC0635fs;
        this.f19499oBRSAaY = executor;
        this.f19497jtfZsNJMlC = interfaceC0762il;
        this.f19498qkFVOXoBRSAaY = interfaceC2192KqkFVOXoB;
        this.f19495puWeUzyhK = interfaceC2192KqkFVOXoB2;
        this.f19493lCixm = interfaceC1571hKqkFVOXoB;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static /* synthetic */ Object m20728EcrQTnpuWeUzy(C0900lp c0900lp, Iterable iterable, AbstractC0585en abstractC0585en, long j) {
        c0900lp.f19494ixm.mo17092RSAaYbLdHg(iterable);
        c0900lp.f19494ixm.mo17114xm(abstractC0585en, c0900lp.f19498qkFVOXoBRSAaY.mo18332zyhKqkFVOX() + j);
        return null;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static /* synthetic */ void m20730lCixm(final C0900lp c0900lp, final AbstractC0585en abstractC0585en, final int i, Runnable runnable) {
        c0900lp.getClass();
        try {
            InterfaceC0762il interfaceC0762il = c0900lp.f19497jtfZsNJMlC;
            final InterfaceC1580xm interfaceC1580xm = c0900lp.f19494ixm;
            Objects.requireNonNull(interfaceC1580xm);
            interfaceC0762il.mo17118oBRSAaY(new InterfaceC0762il.zyhKqkFVOX() { // from class: com.dev47apps.obsdroidcam.cp
                @Override // com.dev47apps.obsdroidcam.InterfaceC0762il.zyhKqkFVOX
                public final Object execute() {
                    return Integer.valueOf(interfaceC1580xm.mo17094DjtfZs());
                }
            });
            if (c0900lp.m20740YbLdHgwGPDjtfZsN()) {
                c0900lp.m20737DjtfZs(abstractC0585en, i);
            } else {
                c0900lp.f19497jtfZsNJMlC.mo17118oBRSAaY(new InterfaceC0762il.zyhKqkFVOX() { // from class: com.dev47apps.obsdroidcam.dp
                    @Override // com.dev47apps.obsdroidcam.InterfaceC0762il.zyhKqkFVOX
                    public final Object execute() {
                        return C0900lp.m20734jtfZsNJMlC(this.f18855zyhKqkFVOX, abstractC0585en, i);
                    }
                });
            }
        } catch (C0718hl unused) {
            c0900lp.f19492RSAaYb.mo20312zyhKqkFVOX(abstractC0585en, i + 1);
        } finally {
            runnable.run();
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static /* synthetic */ Object m20731ixm(C0900lp c0900lp) {
        c0900lp.f19493lCixm.mo17109zyhKqkFVOX();
        return null;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static /* synthetic */ Object m20732puWeUzyhK(C0900lp c0900lp, Map map) {
        c0900lp.getClass();
        for (Map.Entry entry : map.entrySet()) {
            c0900lp.f19493lCixm.mo17107ixm(((Integer) entry.getValue()).intValue(), J3.EcrQTnpuWeUzy.INVALID_PAYLOD, (String) entry.getKey());
        }
        return null;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static /* synthetic */ Object m20734jtfZsNJMlC(C0900lp c0900lp, AbstractC0585en abstractC0585en, int i) {
        c0900lp.f19492RSAaYb.mo20312zyhKqkFVOX(abstractC0585en, i + 1);
        return null;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static /* synthetic */ Object m20735qkFVOXoBRSAaY(C0900lp c0900lp, AbstractC0585en abstractC0585en, long j) {
        c0900lp.f19494ixm.mo17114xm(abstractC0585en, c0900lp.f19498qkFVOXoBRSAaY.mo18332zyhKqkFVOX() + j);
        return null;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static /* synthetic */ Object m20736oBRSAaY(C0900lp c0900lp, Iterable iterable) {
        c0900lp.f19494ixm.mo17105qkFVOXoB(iterable);
        return null;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public AbstractC1549xa5e45888 m20737DjtfZs(final AbstractC0585en abstractC0585en, int i) {
        AbstractC1549xa5e45888 abstractC1549xa5e45888Mo20071EcrQTnpuWeUzy;
        InterfaceC0541dn interfaceC0541dn = this.f19491EcrQTnpuWeUzy.get(abstractC0585en.mo20252EcrQTnpuWeUzy());
        AbstractC1549xa5e45888 abstractC1549xa5e45888M22135oBRSAaY = AbstractC1549xa5e45888.m22135oBRSAaY(0L);
        final long j = 0;
        while (((Boolean) this.f19497jtfZsNJMlC.mo17118oBRSAaY(new InterfaceC0762il.zyhKqkFVOX() { // from class: com.dev47apps.obsdroidcam.ep
            @Override // com.dev47apps.obsdroidcam.InterfaceC0762il.zyhKqkFVOX
            public final Object execute() {
                return Boolean.valueOf(this.f18954zyhKqkFVOX.f19494ixm.mo17101kFVOXoBRSAaY(abstractC0585en));
            }
        })).booleanValue()) {
            final Iterable iterable = (Iterable) this.f19497jtfZsNJMlC.mo17118oBRSAaY(new InterfaceC0762il.zyhKqkFVOX() { // from class: com.dev47apps.obsdroidcam.fp
                @Override // com.dev47apps.obsdroidcam.InterfaceC0762il.zyhKqkFVOX
                public final Object execute() {
                    return this.f19017zyhKqkFVOX.f19494ixm.mo17115OXoBRSAaYbL(abstractC0585en);
                }
            });
            if (!iterable.iterator().hasNext()) {
                return abstractC1549xa5e45888M22135oBRSAaY;
            }
            if (interfaceC0541dn == null) {
                N3.m18283EcrQTnpuWeUzy("Uploader", "Unknown backend for %s, deleting event batch for it...", abstractC0585en);
                abstractC1549xa5e45888Mo20071EcrQTnpuWeUzy = AbstractC1549xa5e45888.m22133zyhKqkFVOX();
            } else {
                ArrayList arrayList = new ArrayList();
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add(((AbstractC0485cc) it.next()).mo19750EcrQTnpuWeUzy());
                }
                if (abstractC0585en.m20256oBRSAaY()) {
                    arrayList.add(m20738fZsNJMl(interfaceC0541dn));
                }
                abstractC1549xa5e45888Mo20071EcrQTnpuWeUzy = interfaceC0541dn.mo20071EcrQTnpuWeUzy(AbstractC2570dHgwGPDjtfZsNJM.m26039zyhKqkFVOX().mo23907EcrQTnpuWeUzy(arrayList).mo23908ixm(abstractC0585en.mo20254ixm()).mo23909zyhKqkFVOX());
            }
            abstractC1549xa5e45888M22135oBRSAaY = abstractC1549xa5e45888Mo20071EcrQTnpuWeUzy;
            if (abstractC1549xa5e45888M22135oBRSAaY.mo22137ixm() == AbstractC1549xa5e45888.zyhKqkFVOX.TRANSIENT_ERROR) {
                final AbstractC0585en abstractC0585en2 = abstractC0585en;
                this.f19497jtfZsNJMlC.mo17118oBRSAaY(new InterfaceC0762il.zyhKqkFVOX() { // from class: com.dev47apps.obsdroidcam.gp
                    @Override // com.dev47apps.obsdroidcam.InterfaceC0762il.zyhKqkFVOX
                    public final Object execute() {
                        return C0900lp.m20728EcrQTnpuWeUzy(this.f19079zyhKqkFVOX, iterable, abstractC0585en2, j);
                    }
                });
                this.f19492RSAaYb.mo20311EcrQTnpuWeUzy(abstractC0585en2, i + 1, true);
                return abstractC1549xa5e45888M22135oBRSAaY;
            }
            AbstractC0585en abstractC0585en3 = abstractC0585en;
            this.f19497jtfZsNJMlC.mo17118oBRSAaY(new InterfaceC0762il.zyhKqkFVOX() { // from class: com.dev47apps.obsdroidcam.hp
                @Override // com.dev47apps.obsdroidcam.InterfaceC0762il.zyhKqkFVOX
                public final Object execute() {
                    return C0900lp.m20736oBRSAaY(this.f19146zyhKqkFVOX, iterable);
                }
            });
            if (abstractC1549xa5e45888M22135oBRSAaY.mo22137ixm() == AbstractC1549xa5e45888.zyhKqkFVOX.OK) {
                long jMax = Math.max(j, abstractC1549xa5e45888M22135oBRSAaY.mo22136EcrQTnpuWeUzy());
                if (abstractC0585en3.m20256oBRSAaY()) {
                    this.f19497jtfZsNJMlC.mo17118oBRSAaY(new InterfaceC0762il.zyhKqkFVOX() { // from class: com.dev47apps.obsdroidcam.ip
                        @Override // com.dev47apps.obsdroidcam.InterfaceC0762il.zyhKqkFVOX
                        public final Object execute() {
                            return C0900lp.m20731ixm(this.f19247zyhKqkFVOX);
                        }
                    });
                }
                j = jMax;
            } else if (abstractC1549xa5e45888M22135oBRSAaY.mo22137ixm() == AbstractC1549xa5e45888.zyhKqkFVOX.INVALID_PAYLOAD) {
                final HashMap map = new HashMap();
                Iterator it2 = iterable.iterator();
                while (it2.hasNext()) {
                    String strMo22273fZsNJMl = ((AbstractC0485cc) it2.next()).mo19750EcrQTnpuWeUzy().mo22273fZsNJMl();
                    if (map.containsKey(strMo22273fZsNJMl)) {
                        map.put(strMo22273fZsNJMl, Integer.valueOf(((Integer) map.get(strMo22273fZsNJMl)).intValue() + 1));
                    } else {
                        map.put(strMo22273fZsNJMl, 1);
                    }
                }
                this.f19497jtfZsNJMlC.mo17118oBRSAaY(new InterfaceC0762il.zyhKqkFVOX() { // from class: com.dev47apps.obsdroidcam.jp
                    @Override // com.dev47apps.obsdroidcam.InterfaceC0762il.zyhKqkFVOX
                    public final Object execute() {
                        return C0900lp.m20732puWeUzyhK(this.f19307zyhKqkFVOX, map);
                    }
                });
            }
            abstractC0585en = abstractC0585en3;
        }
        final AbstractC0585en abstractC0585en4 = abstractC0585en;
        this.f19497jtfZsNJMlC.mo17118oBRSAaY(new InterfaceC0762il.zyhKqkFVOX() { // from class: com.dev47apps.obsdroidcam.kp
            @Override // com.dev47apps.obsdroidcam.InterfaceC0762il.zyhKqkFVOX
            public final Object execute() {
                return C0900lp.m20735qkFVOXoBRSAaY(this.f19362zyhKqkFVOX, abstractC0585en4, j);
            }
        });
        return abstractC1549xa5e45888M22135oBRSAaY;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public AbstractC2131XoBRSA m20738fZsNJMl(InterfaceC0541dn interfaceC0541dn) {
        InterfaceC0762il interfaceC0762il = this.f19497jtfZsNJMlC;
        final InterfaceC1571hKqkFVOXoB interfaceC1571hKqkFVOXoB = this.f19493lCixm;
        Objects.requireNonNull(interfaceC1571hKqkFVOXoB);
        return interfaceC0541dn.mo20072zyhKqkFVOX(AbstractC2131XoBRSA.m24891zyhKqkFVOX().mo22280lCixm(this.f19498qkFVOXoBRSAaY.mo18332zyhKqkFVOX()).mo22282YbLdHgwGPDjtfZsN(this.f19495puWeUzyhK.mo18332zyhKqkFVOX()).mo22279fZsNJMl("GDT_CLIENT_METRICS").mo22281puWeUzyhK(new XoBRSAaY(C1944fZsNJMlCixm.m24205EcrQTnpuWeUzy("proto"), ((C2464x6f32ff2) interfaceC0762il.mo17118oBRSAaY(new InterfaceC0762il.zyhKqkFVOX() { // from class: com.dev47apps.obsdroidcam.bp
            @Override // com.dev47apps.obsdroidcam.InterfaceC0762il.zyhKqkFVOX
            public final Object execute() {
                return interfaceC1571hKqkFVOXoB.mo17095RSAaYb();
            }
        })).m25850jtfZsNJMlC())).mo22278RSAaYb());
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public void m20739qkFVOXoB(final AbstractC0585en abstractC0585en, final int i, final Runnable runnable) {
        this.f19499oBRSAaY.execute(new Runnable() { // from class: com.dev47apps.obsdroidcam.ap
            @Override // java.lang.Runnable
            public final void run() {
                C0900lp.m20730lCixm(this.f18437hKqkFVOX, abstractC0585en, i, runnable);
            }
        });
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public boolean m20740YbLdHgwGPDjtfZsN() {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.f19496zyhKqkFVOX.getSystemService("connectivity")).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }
}
