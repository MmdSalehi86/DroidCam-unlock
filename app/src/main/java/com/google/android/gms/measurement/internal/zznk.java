package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.stats.ConnectionTracker;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class zznk extends zzg {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public zzga f48667RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final zzay f48668fZsNJMl;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final List f48669lCixm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzne f48670ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final zzof f48671puWeUzyhK;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final zzay f48672jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public ScheduledExecutorService f48673qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public volatile Boolean f48674oBRSAaY;

    public zznk(zzib zzibVar) {
        super(zzibVar);
        this.f48669lCixm = new ArrayList();
        this.f48671puWeUzyhK = new zzof(zzibVar.mo45155jtfZsNJMlC());
        this.f48670ixm = new zzne(this);
        this.f48672jtfZsNJMlC = new zzml(this, zzibVar);
        this.f48668fZsNJMl = new zzmp(this, zzibVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final void m45327XoBRSAaYbLdHgw() {
        mo44836puWeUzyhK();
        this.f48671puWeUzyhK.m45410zyhKqkFVOX();
        this.f48345zyhKqkFVOX.m45141sNJMlCixm();
        this.f48672jtfZsNJMlC.m44789EcrQTnpuWeUzy(((Long) zzfx.f47961YbLdHgwG.m44837EcrQTnpuWeUzy(null)).longValue());
    }

    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú, reason: contains not printable characters */
    public final void m45312vIEcrQTnpuWeU() {
        mo44836puWeUzyhK();
        m44865fZsNJMl();
        m45356Cixm(new Runnable() { // from class: com.google.android.gms.measurement.internal.zznf
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f48654hKqkFVOX.m45315lCixm();
            }
        });
    }

    /* JADX INFO: renamed from: ᄀíẓü㗩ÎᴵÔᎼýⲱRᇰS㖓AᦤÑᚶa㾳êᯀã㤷æ㞉YᨸÐᙣb㩀Ó㾠LᗇdᇕHბìὥg, reason: contains not printable characters */
    public final void m45313RSAaYbLdHg(com.google.android.gms.internal.measurement.zzcu zzcuVar, String str, String str2, boolean z) {
        mo44836puWeUzyhK();
        m44865fZsNJMl();
        m45356Cixm(new zzmb(this, str, str2, m45349ixm(false), z, zzcuVar));
    }

    /* JADX INFO: renamed from: ኗÃᏀÄ㛮ï㚪Ýᮅh㸳ô㗂K㱳ÏᢘÂናq㬅Í㡍kᣄFᡰV㦬çᘶO㮷ÕẞØᛷX㯼ÞᵿöㆄÒⶰä㳚oፒB㭙íᅮü㪢Î, reason: contains not printable characters */
    public final void m45314hKqkFVOXoB(final zzaf zzafVar) {
        mo44836puWeUzyhK();
        m44865fZsNJMl();
        final zzr zzrVarM45349ixm = m45349ixm(true);
        Preconditions.m28484qkFVOXoB(zzrVarM45349ixm);
        m45356Cixm(new Runnable() { // from class: com.google.android.gms.measurement.internal.zzni
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f48665hKqkFVOX.m45341Cixm(zzrVarM45349ixm, zzafVar);
            }
        });
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final /* synthetic */ void m45315lCixm() {
        zzga zzgaVar = this.f48667RSAaYb;
        if (zzgaVar == null) {
            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44911zyhKqkFVOX("Failed to send Dma consent settings to service");
            return;
        }
        try {
            zzr zzrVarM45349ixm = m45349ixm(false);
            Preconditions.m28484qkFVOXoB(zzrVarM45349ixm);
            zzgaVar.mo44850ixm(zzrVarM45349ixm);
            m45327XoBRSAaYbLdHgw();
        } catch (RemoteException e) {
            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Failed to send Dma consent settings to the service", e);
        }
    }

    /* JADX INFO: renamed from: ፓÊ㔑Ü㞈ÆችªタºᡥE㨲cリr㻠îᓤQႥø㬜TᘸnኳÌ㻯pᇷu㽜Wᡵõ, reason: contains not printable characters */
    public final void m45316EcrQTnpuW(final AtomicReference atomicReference, final zzon zzonVar) {
        mo44836puWeUzyhK();
        m44865fZsNJMl();
        final zzr zzrVarM45349ixm = m45349ixm(false);
        m45356Cixm(new Runnable() { // from class: com.google.android.gms.measurement.internal.zznh
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f48662hKqkFVOX.m45323EcrQTnpuWeU(atomicReference, zzrVarM45349ixm, zzonVar);
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:20:0x00fe  */
    /* JADX INFO: renamed from: ᐂë㒩ᇶⴷ㬊㲯㖼ᙼᡙᑸᘒㄤⳚ㘙㽌㲪, reason: contains not printable characters */
    public final void m45317(zzga zzgaVar, AbstractSafeParcelable abstractSafeParcelable, zzr zzrVar) {
        zzr zzrVar2;
        String str;
        long jMo28735EcrQTnpuWeUzy;
        long j;
        mo44836puWeUzyhK();
        m44865fZsNJMl();
        m45322zyhKq();
        zzib zzibVar = this.f48345zyhKqkFVOX;
        zzibVar.m45141sNJMlCixm();
        zzr zzrVar3 = zzrVar;
        int size = 100;
        int i = 0;
        for (int i2 = 100; i < 1001 && size == i2; i2 = 100) {
            zzib zzibVar2 = this.f48345zyhKqkFVOX;
            ArrayList arrayList = new ArrayList();
            List listM44891ixm = zzibVar2.m45138zyhKqkFVO().m44891ixm(i2);
            if (listM44891ixm != null) {
                arrayList.addAll(listM44891ixm);
                size = listM44891ixm.size();
            } else {
                size = 0;
            }
            if (abstractSafeParcelable != 0 && size < i2) {
                arrayList.add(new zzgj(abstractSafeParcelable, zzrVar3.f48865VOXoBRSAa, zzrVar3.f48864EcrQTnpuWeU));
            }
            String str2 = null;
            boolean zM44673EcrQTnpuWeU = zzibVar.m45141sNJMlCixm().m44673EcrQTnpuWeU(null, zzfx.f47915kFVOXoB);
            int size2 = arrayList.size();
            int i3 = 0;
            while (i3 < size2) {
                zzgj zzgjVar = (zzgj) arrayList.get(i3);
                AbstractSafeParcelable abstractSafeParcelable2 = zzgjVar.f48025zyhKqkFVOX;
                zzal zzalVarM45141sNJMlCixm = zzibVar.m45141sNJMlCixm();
                zzfw zzfwVar = zzfx.f47900lCixm;
                if (zzalVarM45141sNJMlCixm.m44673EcrQTnpuWeU(str2, zzfwVar)) {
                    String str3 = zzgjVar.f48023EcrQTnpuWeUzy;
                    if (TextUtils.isEmpty(str3)) {
                        zzrVar2 = zzrVar3;
                    } else {
                        zzrVar2 = new zzr(zzrVar3.f48888hKqkFVOX, zzrVar3.f48878EcrQTnpuWeUz, str3, zzgjVar.f48024ixm, zzrVar3.f48867RSAaY, zzrVar3.f48881LdHgwGPDjtfZsNJM, zzrVar3.f48885jtfZsNJMlC, zzrVar3.f48869zyhKqkFVO, zzrVar3.f48859lCixm, zzrVar3.f48871ZsNJMlCixm, zzrVar3.f48877Cixm, zzrVar3.f48868XoBRSAaYbLdHgw, zzrVar3.f48870eUzyhK, zzrVar3.f48873OXoBRSAa, zzrVar3.f48880YbLdHgw, zzrVar3.f48862OXoBRS, zzrVar3.f48861xb13f1487, zzrVar3.f48883VOXoBRSAaYb, zzrVar3.f48876sNJMlCixm, zzrVar3.f48863zyhKq, zzrVar3.f48874YbLdHgwGPDjtfZsN, zzrVar3.f48884Cixm, zzrVar3.f48872x6428a58a, zzrVar3.f48882ixm, zzrVar3.f48886Cixm, zzrVar3.f48866LdHgwGPDjtfZ, zzrVar3.f48887tfZsNJMlCixm, zzrVar3.f48879YbLdHgwG, zzrVar3.f48858vIEcrQTnpuWeU, zzrVar3.f48860, zzrVar3.f48875Cixm);
                    }
                } else {
                    zzrVar2 = zzrVar3;
                }
                if (abstractSafeParcelable2 instanceof zzbg) {
                    if (zM44673EcrQTnpuWeU) {
                        try {
                            zzib zzibVar3 = this.f48345zyhKqkFVOX;
                            long jMo28736zyhKqkFVOX = zzibVar3.mo45155jtfZsNJMlC().mo28736zyhKqkFVOX();
                            try {
                                j = jMo28736zyhKqkFVOX;
                                jMo28735EcrQTnpuWeUzy = zzibVar3.mo45155jtfZsNJMlC().mo28735EcrQTnpuWeUzy();
                            } catch (RemoteException e) {
                                e = e;
                                j = jMo28736zyhKqkFVOX;
                                jMo28735EcrQTnpuWeUzy = 0;
                                this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Failed to send event to the service", e);
                                if (zM44673EcrQTnpuWeU && j != 0) {
                                    zzib zzibVar4 = this.f48345zyhKqkFVOX;
                                    zzgp.m44905zyhKqkFVOX(zzibVar4).m44906EcrQTnpuWeUzy(36301, 13, j, zzibVar4.mo45155jtfZsNJMlC().mo28736zyhKqkFVOX(), (int) (zzibVar4.mo45155jtfZsNJMlC().mo28735EcrQTnpuWeUzy() - jMo28735EcrQTnpuWeUzy));
                                }
                                str = null;
                                i3++;
                                zzrVar3 = zzrVar2;
                                str2 = str;
                                zzibVar = zzibVar;
                            }
                        } catch (RemoteException e2) {
                            e = e2;
                            jMo28735EcrQTnpuWeUzy = 0;
                            j = 0;
                        }
                    } else {
                        jMo28735EcrQTnpuWeUzy = 0;
                        j = 0;
                    }
                    try {
                        zzgaVar.mo44851bLdHgwGPDjtfZsNJ((zzbg) abstractSafeParcelable2, zzrVar2);
                        if (zM44673EcrQTnpuWeU) {
                            zzibVar.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44911zyhKqkFVOX("Logging telemetry for logEvent from database");
                            zzib zzibVar5 = this.f48345zyhKqkFVOX;
                            zzgp.m44905zyhKqkFVOX(zzibVar5).m44906EcrQTnpuWeUzy(36301, 0, j, zzibVar5.mo45155jtfZsNJMlC().mo28736zyhKqkFVOX(), (int) (zzibVar5.mo45155jtfZsNJMlC().mo28735EcrQTnpuWeUzy() - jMo28735EcrQTnpuWeUzy));
                        }
                    } catch (RemoteException e3) {
                        e = e3;
                        this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Failed to send event to the service", e);
                        if (zM44673EcrQTnpuWeU) {
                            zzib zzibVar6 = this.f48345zyhKqkFVOX;
                            zzgp.m44905zyhKqkFVOX(zzibVar6).m44906EcrQTnpuWeUzy(36301, 13, j, zzibVar6.mo45155jtfZsNJMlC().mo28736zyhKqkFVOX(), (int) (zzibVar6.mo45155jtfZsNJMlC().mo28735EcrQTnpuWeUzy() - jMo28735EcrQTnpuWeUzy));
                        }
                    }
                } else if (abstractSafeParcelable2 instanceof zzpk) {
                    try {
                        zzgaVar.mo44858zyhKqkFVOXoB((zzpk) abstractSafeParcelable2, zzrVar2);
                    } catch (RemoteException e4) {
                        this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Failed to send user property to the service", e4);
                    }
                } else {
                    if (abstractSafeParcelable2 instanceof zzah) {
                        try {
                            zzgaVar.mo44847npuWeUzy((zzah) abstractSafeParcelable2, zzrVar2);
                        } catch (RemoteException e5) {
                            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Failed to send conditional user property to the service", e5);
                        }
                    } else {
                        zzib zzibVar7 = this.f48345zyhKqkFVOX;
                        str = null;
                        if (zzibVar7.m45141sNJMlCixm().m44673EcrQTnpuWeU(null, zzfwVar) && (abstractSafeParcelable2 instanceof zzbe)) {
                            try {
                                zzgaVar.mo44853sNJMlCixm(((zzbe) abstractSafeParcelable2).m44820sNJMlC(), zzrVar2);
                            } catch (RemoteException e6) {
                                this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Failed to send default event parameters to the service", e6);
                            }
                        } else {
                            zzibVar7.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44911zyhKqkFVOX("Discarding data. Unrecognized parcel type.");
                        }
                    }
                    i3++;
                    zzrVar3 = zzrVar2;
                    str2 = str;
                    zzibVar = zzibVar;
                }
                str = null;
                i3++;
                zzrVar3 = zzrVar2;
                str2 = str;
                zzibVar = zzibVar;
            }
            i++;
        }
    }

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public final /* synthetic */ void m45318xb13f1487(zzga zzgaVar) {
        this.f48667RSAaYb = null;
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final void m45319EcrQTnpuWeU() {
        mo44836puWeUzyhK();
        m44865fZsNJMl();
        zzr zzrVarM45349ixm = m45349ixm(false);
        m45322zyhKq();
        this.f48345zyhKqkFVOX.m45138zyhKqkFVO().m44890RSAaYbLdHgwGP();
        m45356Cixm(new zzmg(this, zzrVarM45349ixm));
    }

    /* JADX INFO: renamed from: ᗰC㑍µ㗿ñᯚåᇞi㻢xὶmᱨË㩍ë㞎ⱼ㴀㗾ᦏᅀⵓㅸ㬟ₙቘḸᅉከⴽ㣕㠠㵆ሁᖣ, reason: contains not printable characters */
    public final void m45320Cixm(AtomicReference atomicReference, String str, String str2, String str3, boolean z) {
        mo44836puWeUzyhK();
        m44865fZsNJMl();
        m45356Cixm(new zzmw(this, atomicReference, null, str2, str3, m45349ixm(false), z));
    }

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public final /* synthetic */ zzga m45321OXoBRS() {
        return this.f48667RSAaYb;
    }

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public final boolean m45322zyhKq() {
        this.f48345zyhKqkFVOX.mo45146ixm();
        return true;
    }

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public final /* synthetic */ void m45323EcrQTnpuWeU(AtomicReference atomicReference, zzr zzrVar, zzon zzonVar) {
        synchronized (atomicReference) {
            try {
                zzga zzgaVar = this.f48667RSAaYb;
                if (zzgaVar == null) {
                    this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44911zyhKqkFVOX("[sgtm] Failed to get upload batches; not connected to service");
                    return;
                }
                Preconditions.m28484qkFVOXoB(zzrVar);
                zzgaVar.mo44863zyhKqkFVOXo(zzrVar, zzonVar, new zzme(this, atomicReference));
                m45327XoBRSAaYbLdHgw();
            } catch (RemoteException e) {
                this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("[sgtm] Failed to get upload batches; remote exception", e);
                atomicReference.notifyAll();
            }
        }
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final void m45324VOXoBRSAa() {
        mo44836puWeUzyhK();
        m44865fZsNJMl();
        zzne zzneVar = this.f48670ixm;
        zzneVar.m45307EcrQTnpuWeUzy();
        try {
            ConnectionTracker.m28709EcrQTnpuWeUzy().m28714ixm(this.f48345zyhKqkFVOX.mo45158oBRSAaY(), zzneVar);
        } catch (IllegalArgumentException | IllegalStateException unused) {
        }
        this.f48667RSAaYb = null;
    }

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public final void m45325LdHgwGPDjtfZ() {
        mo44836puWeUzyhK();
        m44865fZsNJMl();
        m45356Cixm(new zzmq(this, m45349ixm(true)));
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final void m45326RSAaY(com.google.android.gms.internal.measurement.zzcu zzcuVar, zzbg zzbgVar, String str) {
        mo44836puWeUzyhK();
        m44865fZsNJMl();
        zzib zzibVar = this.f48345zyhKqkFVOX;
        if (zzibVar.m45152LdHgwGPDjtfZsNJM().m45615LdHgwGPDjtfZ(12451000) == 0) {
            m45356Cixm(new zzmo(this, zzbgVar, str, zzcuVar));
        } else {
            zzibVar.mo45150zyhKqkFVOX().m44928OXoBRSAaYbL().m44911zyhKqkFVOX("Not bundling data. Service unavailable or out of date");
            zzibVar.m45152LdHgwGPDjtfZsNJM().m45640MlCixm(zzcuVar, new byte[0]);
        }
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final /* synthetic */ void m45328zyhKqkFVO() {
        zzga zzgaVar = this.f48667RSAaYb;
        if (zzgaVar == null) {
            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44911zyhKqkFVOX("Failed to send storage consent settings to service");
            return;
        }
        try {
            zzr zzrVarM45349ixm = m45349ixm(false);
            Preconditions.m28484qkFVOXoB(zzrVarM45349ixm);
            zzgaVar.mo44846ZsNJMlCixm(zzrVarM45349ixm);
            m45327XoBRSAaYbLdHgw();
        } catch (RemoteException e) {
            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Failed to send storage consent settings to the service", e);
        }
    }

    /* JADX INFO: renamed from: ᥑÍ㿎k㴓FᑓVὡçⵒOᖠÕᮔØᤋX㦾Þⴅö㢯Ò㳬äₗoᎳB㓼í㷤üᙑÎ㿄Ô㸘ýᏪRᏒSᗝAỵÑ㒟aᘤêⴔãᛘæႁY, reason: contains not printable characters */
    public final void m45329kFVOXoBRSAaY(AtomicReference atomicReference, boolean z) {
        mo44836puWeUzyhK();
        m44865fZsNJMl();
        m45356Cixm(new zzmc(this, atomicReference, m45349ixm(false), z));
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public final void m45330lCixm(zzlt zzltVar) {
        mo44836puWeUzyhK();
        m44865fZsNJMl();
        m45356Cixm(new zzmm(this, zzltVar));
    }

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public final /* synthetic */ void m45331eUzyhK(ComponentName componentName) {
        mo44836puWeUzyhK();
        if (this.f48667RSAaYb != null) {
            this.f48667RSAaYb = null;
            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44908EcrQTnpuWeUzy("Disconnected from device MeasurementService", componentName);
            mo44836puWeUzyhK();
            m45334sNJMlCixm();
        }
    }

    /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì, reason: contains not printable characters */
    public final void m45332SAaYbLdH(AtomicReference atomicReference, String str, String str2, String str3) {
        mo44836puWeUzyhK();
        m44865fZsNJMl();
        m45356Cixm(new zzmu(this, atomicReference, null, str2, str3, m45349ixm(false)));
    }

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final /* synthetic */ void m45333ZsNJMlCixm(AtomicReference atomicReference, zzr zzrVar, Bundle bundle) {
        synchronized (atomicReference) {
            try {
                zzga zzgaVar = this.f48667RSAaYb;
                if (zzgaVar == null) {
                    this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44911zyhKqkFVOX("Failed to request trigger URIs; not connected to service");
                    return;
                }
                Preconditions.m28484qkFVOXoB(zzrVar);
                zzgaVar.mo44854qkFVOX(zzrVar, bundle, new zzmd(this, atomicReference));
                m45327XoBRSAaYbLdHgw();
            } catch (RemoteException e) {
                this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Failed to request trigger URIs; remote exception", e);
                atomicReference.notifyAll();
            }
        }
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public final void m45334sNJMlCixm() {
        mo44836puWeUzyhK();
        m44865fZsNJMl();
        if (m45358Cixm()) {
            return;
        }
        if (m45361hKqkFVOX()) {
            this.f48670ixm.m45309ixm();
            return;
        }
        zzib zzibVar = this.f48345zyhKqkFVOX;
        if (zzibVar.m45141sNJMlCixm().m44684qkFVOXoB()) {
            return;
        }
        zzibVar.mo45146ixm();
        List<ResolveInfo> listQueryIntentServices = zzibVar.mo45158oBRSAaY().getPackageManager().queryIntentServices(new Intent().setClassName(zzibVar.mo45158oBRSAaY(), "com.google.android.gms.measurement.AppMeasurementService"), 65536);
        if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
            zzibVar.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44911zyhKqkFVOX("Unable to use remote or local measurement implementation. Please register the AppMeasurementService service in the app manifest");
            return;
        }
        Intent intent = new Intent("com.google.android.gms.measurement.START");
        Context contextMo45158oBRSAaY = zzibVar.mo45158oBRSAaY();
        zzibVar.mo45146ixm();
        intent.setComponent(new ComponentName(contextMo45158oBRSAaY, "com.google.android.gms.measurement.AppMeasurementService"));
        this.f48670ixm.m45310zyhKqkFVOX(intent);
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final void m45335DjtfZsNJMl() {
        mo44836puWeUzyhK();
        m44865fZsNJMl();
        zzr zzrVarM45349ixm = m45349ixm(true);
        m45322zyhKq();
        this.f48345zyhKqkFVOX.m45141sNJMlCixm().m44673EcrQTnpuWeU(null, zzfx.f47900lCixm);
        this.f48345zyhKqkFVOX.m45138zyhKqkFVO().m44887lCixm();
        m45356Cixm(new zzmj(this, zzrVarM45349ixm, true));
    }

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final void m45337OXoBRSAa() {
        mo44836puWeUzyhK();
        zzgr zzgrVarM44922sNJMlCixm = this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44922sNJMlCixm();
        List list = this.f48669lCixm;
        zzgrVarM44922sNJMlCixm.m44908EcrQTnpuWeUzy("Processing queued up service tasks", Integer.valueOf(list.size()));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            try {
                ((Runnable) it.next()).run();
            } catch (RuntimeException e) {
                this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Task exception while flushing queue", e);
            }
        }
        this.f48669lCixm.clear();
        this.f48668fZsNJMl.m44790RSAaYb();
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final void m45338RSAaYbLdHgwGP(zzpk zzpkVar) {
        mo44836puWeUzyhK();
        m44865fZsNJMl();
        m45322zyhKq();
        m45356Cixm(new zzmf(this, m45349ixm(true), this.f48345zyhKqkFVOX.m45138zyhKqkFVO().m44896zyhKqkFVOX(zzpkVar), zzpkVar));
    }

    /* JADX INFO: renamed from: ℸù㜷ò㢗ÿ㫱CἩµ㒏ñᲫåဨiẫx㪺mᡪË㡶ëዒ㭩㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾ, reason: contains not printable characters */
    public final void m45339Cixm(zzbg zzbgVar, String str) {
        Preconditions.m28484qkFVOXoB(zzbgVar);
        mo44836puWeUzyhK();
        m44865fZsNJMl();
        m45322zyhKq();
        m45356Cixm(new zzms(this, true, m45349ixm(true), this.f48345zyhKqkFVOX.m45138zyhKqkFVO().m44886EcrQTnpuWeU(zzbgVar), zzbgVar, str));
    }

    @Override // com.google.android.gms.measurement.internal.zzg
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public final boolean mo44867qkFVOXoB() {
        return false;
    }

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public final /* synthetic */ void m45340sNJMlCixm(ScheduledExecutorService scheduledExecutorService) {
        this.f48673qkFVOXoBRSAaY = scheduledExecutorService;
    }

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public final /* synthetic */ void m45341Cixm(zzr zzrVar, zzaf zzafVar) {
        zzga zzgaVar = this.f48667RSAaYb;
        if (zzgaVar == null) {
            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44911zyhKqkFVOX("[sgtm] Discarding data. Failed to update batch upload status.");
            return;
        }
        try {
            zzgaVar.mo44844wGPDjtfZ(zzrVar, zzafVar);
            m45327XoBRSAaYbLdHgw();
        } catch (RemoteException e) {
            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44910ixm("[sgtm] Failed to update batch upload status, rowId, exception", Long.valueOf(zzafVar.f47658hKqkFVOX), e);
        }
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final void m45342ixm() {
        mo44836puWeUzyhK();
        m44865fZsNJMl();
        m45356Cixm(new zzmk(this, m45349ixm(true)));
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final void m45343EcrQTnpuWeUz(zzga zzgaVar) {
        mo44836puWeUzyhK();
        Preconditions.m28484qkFVOXoB(zzgaVar);
        this.f48667RSAaYb = zzgaVar;
        m45327XoBRSAaYbLdHgw();
        m45337OXoBRSAa();
    }

    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
    public final void m45344YbLdHgwG(boolean z) {
        mo44836puWeUzyhK();
        m44865fZsNJMl();
        m45356Cixm(new Runnable() { // from class: com.google.android.gms.measurement.internal.zznj
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f48666hKqkFVOX.m45328zyhKqkFVO();
            }
        });
    }

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public final /* synthetic */ zzne m45345YbLdHgw() {
        return this.f48670ixm;
    }

    /* JADX INFO: renamed from: 㓸Ú㔊zᢟû㢏y㲤ÅᵶÃ㴉Ä㾗ïᅠÝᕄhᣤô㥶KᣒÏ㷓Â, reason: contains not printable characters */
    public final void m45346zyhK(com.google.android.gms.internal.measurement.zzcu zzcuVar, String str, String str2) {
        mo44836puWeUzyhK();
        m44865fZsNJMl();
        m45356Cixm(new zzmv(this, str, str2, m45349ixm(false), zzcuVar));
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final boolean m45347LdHgwGPDjtfZsNJM() {
        mo44836puWeUzyhK();
        m44865fZsNJMl();
        return !m45361hKqkFVOX() || this.f48345zyhKqkFVOX.m45152LdHgwGPDjtfZsNJM().m45652Cixm() >= ((Integer) zzfx.f47971qkFVOXoBRSAaY.m44837EcrQTnpuWeUzy(null)).intValue();
    }

    /* JADX INFO: renamed from: 㞸ðፉM㛹é㤮úᶛlሂþᡑùᏼò㣠ÿ㗪Cⲟµ㠭ñᑩå㝂i㓚xㄵm㮶Ëᢙëᜎ㥔Ⱳᜱ㒱㣩㛴ዉᅒ㞂㬐㶶ㄸ㼺㙚ᚴ㛋, reason: contains not printable characters */
    public final void m45348MlCixm(zzah zzahVar) {
        Preconditions.m28484qkFVOXoB(zzahVar);
        mo44836puWeUzyhK();
        m44865fZsNJMl();
        this.f48345zyhKqkFVOX.mo45146ixm();
        m45356Cixm(new zzmt(this, true, m45349ixm(true), this.f48345zyhKqkFVOX.m45138zyhKqkFVO().m44895OXoBRSAaYbL(zzahVar), new zzah(zzahVar), zzahVar));
    }

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public final zzr m45349ixm(boolean z) {
        Pair pairM45037EcrQTnpuWeUzy;
        zzib zzibVar = this.f48345zyhKqkFVOX;
        zzibVar.mo45146ixm();
        zzgh zzghVarM45142OXoBRSAa = this.f48345zyhKqkFVOX.m45142OXoBRSAa();
        String string = null;
        if (z) {
            zzib zzibVar2 = zzibVar.mo45150zyhKqkFVOX().f48345zyhKqkFVOX;
            if (zzibVar2.m45154AaYbLdHgwGPDjtfZ().f48174oBRSAaY != null && (pairM45037EcrQTnpuWeUzy = zzibVar2.m45154AaYbLdHgwGPDjtfZ().f48174oBRSAaY.m45037EcrQTnpuWeUzy()) != null && pairM45037EcrQTnpuWeUzy != zzhg.f48151VOXoBRSAa) {
                String strValueOf = String.valueOf(pairM45037EcrQTnpuWeUzy.second);
                String str = (String) pairM45037EcrQTnpuWeUzy.first;
                StringBuilder sb = new StringBuilder(strValueOf.length() + 1 + String.valueOf(str).length());
                sb.append(strValueOf);
                sb.append(":");
                sb.append(str);
                string = sb.toString();
            }
        }
        return zzghVarM45142OXoBRSAa.m44879RSAaYbLdHgwGP(string);
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public final Boolean m45350AaYbLdHgwGPDjtfZ() {
        return this.f48674oBRSAaY;
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public final void m45351xm(Bundle bundle) {
        mo44836puWeUzyhK();
        m44865fZsNJMl();
        zzbe zzbeVar = new zzbe(bundle);
        m45322zyhKq();
        m45356Cixm(new zzmn(this, true, m45349ixm(false), this.f48345zyhKqkFVOX.m45141sNJMlCixm().m44673EcrQTnpuWeU(null, zzfx.f47900lCixm) && this.f48345zyhKqkFVOX.m45138zyhKqkFVO().m44889DjtfZsNJMl(zzbeVar), zzbeVar, bundle));
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final void m45352OXoBRSAaYbL(com.google.android.gms.internal.measurement.zzcu zzcuVar) {
        mo44836puWeUzyhK();
        m44865fZsNJMl();
        m45356Cixm(new zzmi(this, m45349ixm(false), zzcuVar));
    }

    /* JADX INFO: renamed from: 㬾JሷÀ㸂ð㳽Mፊé㧼úᳵlᅈþ㹓ùⴴò㤽ÿổC, reason: contains not printable characters */
    public final void m45353JMlC(final AtomicReference atomicReference, final Bundle bundle) {
        mo44836puWeUzyhK();
        m44865fZsNJMl();
        final zzr zzrVarM45349ixm = m45349ixm(false);
        m45356Cixm(new Runnable() { // from class: com.google.android.gms.measurement.internal.zzng
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f48658hKqkFVOX.m45333ZsNJMlCixm(atomicReference, zzrVarM45349ixm, bundle);
            }
        });
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final void m45354zyhKqkFVOX(AtomicReference atomicReference) {
        mo44836puWeUzyhK();
        m44865fZsNJMl();
        m45356Cixm(new zzmh(this, atomicReference, m45349ixm(false)));
    }

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public final /* synthetic */ ScheduledExecutorService m45355VOXoBRSAaYb() {
        return this.f48673qkFVOXoBRSAaY;
    }

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public final void m45356Cixm(Runnable runnable) {
        mo44836puWeUzyhK();
        if (m45358Cixm()) {
            runnable.run();
            return;
        }
        List list = this.f48669lCixm;
        long size = list.size();
        zzib zzibVar = this.f48345zyhKqkFVOX;
        zzibVar.m45141sNJMlCixm();
        if (size >= 1000) {
            zzibVar.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44911zyhKqkFVOX("Discarding data. Max runnable queue size reached");
            return;
        }
        list.add(runnable);
        this.f48668fZsNJMl.m44789EcrQTnpuWeUzy(60000L);
        m45334sNJMlCixm();
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final boolean m45357jtfZsNJMlC() {
        mo44836puWeUzyhK();
        m44865fZsNJMl();
        return !m45361hKqkFVOX() || this.f48345zyhKqkFVOX.m45152LdHgwGPDjtfZsNJM().m45652Cixm() >= 241200;
    }

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public final boolean m45358Cixm() {
        mo44836puWeUzyhK();
        m44865fZsNJMl();
        return this.f48667RSAaYb != null;
    }

    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public final void m45359tfZsNJMlCixm(boolean z) {
        mo44836puWeUzyhK();
        m44865fZsNJMl();
        if (m45347LdHgwGPDjtfZsNJM()) {
            m45356Cixm(new zzmr(this, m45349ixm(false)));
        }
    }

    /* JADX INFO: renamed from: 㼙jḓÇ㸚t㗗â㴩Ûᇋf㣑Áᠵà㯅Z㿌è㴊Ù㠌sᓉNᗚJᕛÀᴠð㟎M㬚é㔿úᇒl, reason: contains not printable characters */
    public final zzao m45360jtfZsNJMl() {
        mo44836puWeUzyhK();
        m44865fZsNJMl();
        zzga zzgaVar = this.f48667RSAaYb;
        if (zzgaVar == null) {
            m45334sNJMlCixm();
            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44927xm().m44911zyhKqkFVOX("Failed to get consents; not connected to service yet.");
            return null;
        }
        zzr zzrVarM45349ixm = m45349ixm(false);
        Preconditions.m28484qkFVOXoB(zzrVarM45349ixm);
        try {
            zzao zzaoVarMo44855sNJMlCixm = zzgaVar.mo44855sNJMlCixm(zzrVarM45349ixm);
            m45327XoBRSAaYbLdHgw();
            return zzaoVarMo44855sNJMlCixm;
        } catch (RemoteException e) {
            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Failed to get consents; remote exception", e);
            return null;
        }
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final boolean m45361hKqkFVOX() {
        mo44836puWeUzyhK();
        m44865fZsNJMl();
        if (this.f48674oBRSAaY == null) {
            mo44836puWeUzyhK();
            m44865fZsNJMl();
            zzib zzibVar = this.f48345zyhKqkFVOX;
            zzhg zzhgVarM45154AaYbLdHgwGPDjtfZ = zzibVar.m45154AaYbLdHgwGPDjtfZ();
            zzhgVarM45154AaYbLdHgwGPDjtfZ.mo44836puWeUzyhK();
            boolean z = false;
            Boolean boolValueOf = !zzhgVarM45154AaYbLdHgwGPDjtfZ.m45044EcrQTnpuWeU().contains("use_service") ? null : Boolean.valueOf(zzhgVarM45154AaYbLdHgwGPDjtfZ.m45044EcrQTnpuWeU().getBoolean("use_service", false));
            boolean z2 = true;
            if (boolValueOf == null || !boolValueOf.booleanValue()) {
                zzibVar.mo45146ixm();
                if (this.f48345zyhKqkFVOX.m45142OXoBRSAa().m44882xm() == 1) {
                    z = true;
                } else {
                    zzibVar.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44911zyhKqkFVOX("Checking service availability");
                    int iM45615LdHgwGPDjtfZ = zzibVar.m45152LdHgwGPDjtfZsNJM().m45615LdHgwGPDjtfZ(12451000);
                    if (iM45615LdHgwGPDjtfZ == 0) {
                        zzibVar.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44911zyhKqkFVOX("Service available");
                    } else if (iM45615LdHgwGPDjtfZ == 1) {
                        zzibVar.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44911zyhKqkFVOX("Service missing");
                    } else if (iM45615LdHgwGPDjtfZ != 2) {
                        if (iM45615LdHgwGPDjtfZ == 3) {
                            zzibVar.mo45150zyhKqkFVOX().m44928OXoBRSAaYbL().m44911zyhKqkFVOX("Service disabled");
                        } else if (iM45615LdHgwGPDjtfZ == 9) {
                            zzibVar.mo45150zyhKqkFVOX().m44928OXoBRSAaYbL().m44911zyhKqkFVOX("Service invalid");
                        } else if (iM45615LdHgwGPDjtfZ != 18) {
                            zzibVar.mo45150zyhKqkFVOX().m44928OXoBRSAaYbL().m44908EcrQTnpuWeUzy("Unexpected service status", Integer.valueOf(iM45615LdHgwGPDjtfZ));
                        } else {
                            zzibVar.mo45150zyhKqkFVOX().m44928OXoBRSAaYbL().m44911zyhKqkFVOX("Service updating");
                        }
                        z2 = false;
                    } else {
                        zzibVar.mo45150zyhKqkFVOX().m44927xm().m44911zyhKqkFVOX("Service container out of date");
                        if (zzibVar.m45152LdHgwGPDjtfZsNJM().m45652Cixm() >= 17443) {
                            z = boolValueOf == null;
                            z2 = false;
                        }
                    }
                    z = true;
                }
                if (!z && zzibVar.m45141sNJMlCixm().m44684qkFVOXoB()) {
                    zzibVar.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44911zyhKqkFVOX("No way to upload. Consider using the full version of Analytics");
                } else if (z2) {
                    zzhg zzhgVarM45154AaYbLdHgwGPDjtfZ2 = zzibVar.m45154AaYbLdHgwGPDjtfZ();
                    zzhgVarM45154AaYbLdHgwGPDjtfZ2.mo44836puWeUzyhK();
                    SharedPreferences.Editor editorEdit = zzhgVarM45154AaYbLdHgwGPDjtfZ2.m45044EcrQTnpuWeU().edit();
                    editorEdit.putBoolean("use_service", z);
                    editorEdit.apply();
                }
                z2 = z;
            }
            this.f48674oBRSAaY = Boolean.valueOf(z2);
        }
        return this.f48674oBRSAaY.booleanValue();
    }
}
