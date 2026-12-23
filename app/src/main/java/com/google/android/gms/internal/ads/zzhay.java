package com.google.android.gms.internal.ads;

import androidx.media3.extractor.flv.ME.GTuSOo;
import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes2.dex */
abstract class zzhay extends zzhbc {

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public static final zzhce f42053YbLdHgw = new zzhce(zzhay.class);

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public zzgwi f42054XoBRSAaYbLdHgw;

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public final boolean f42055eUzyhK;

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public final boolean f42056OXoBRSAa;

    public zzhay(zzgwi zzgwiVar, boolean z, boolean z2) {
        super(zzgwiVar.size());
        this.f42054XoBRSAaYbLdHgw = zzgwiVar;
        this.f42055eUzyhK = z;
        this.f42056OXoBRSAa = z2;
    }

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public static boolean m37765OXoBRSAa(Set set, Throwable th) {
        while (th != null) {
            if (!set.add(th)) {
                return false;
            }
            th = th.getCause();
        }
        return true;
    }

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public static void m37766Cixm(Throwable th) {
        f42053YbLdHgw.m37818zyhKqkFVOX().logp(Level.SEVERE, GTuSOo.eQwNRDqyyF, "log", true != (th instanceof Error) ? "Got more than one input Future failure. Logging failures after the first" : "Input Future failed with Error", th);
    }

    @Override // com.google.android.gms.internal.ads.zzhap
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public final void mo36786DjtfZs() {
        zzgwi zzgwiVar = this.f42054XoBRSAaYbLdHgw;
        mo37767lCixm(1);
        if ((zzgwiVar != null) && isCancelled()) {
            boolean zM37741lCixm = m37741lCixm();
            zzgza it = zzgwiVar.iterator();
            while (it.hasNext()) {
                ((Future) it.next()).cancel(zM37741lCixm);
            }
        }
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public void mo37767lCixm(int i) {
        this.f42054XoBRSAaYbLdHgw = null;
    }

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public abstract void mo37768xb13f1487();

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public abstract void mo37769OXoBRS(int i, Object obj);

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public final void m37770EcrQTnpuWeU(Throwable th) {
        th.getClass();
        if (this.f42055eUzyhK && !mo36788YbLdHgwGPDjtfZsN(th) && m37765OXoBRSAa(m37780LdHgwGPDjtfZsNJM(), th)) {
            m37766Cixm(th);
        } else if (th instanceof Error) {
            m37766Cixm(th);
        }
    }

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public final void m37771XoBRSAaYbLdHgw(int i, Future future) {
        try {
            mo37769OXoBRS(i, zzhcx.m37837zyhKqkFVOX(future));
        } catch (ExecutionException e) {
            m37770EcrQTnpuWeU(e.getCause());
        } catch (Throwable th) {
            m37770EcrQTnpuWeU(th);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhbc
    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final void mo37772zyhKqkFVO(Set set) {
        set.getClass();
        if (isCancelled()) {
            return;
        }
        Throwable thMo37744zyhKqkFVOX = mo37744zyhKqkFVOX();
        Objects.requireNonNull(thMo37744zyhKqkFVOX);
        m37765OXoBRSAa(set, thMo37744zyhKqkFVOX);
    }

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final void m37775sNJMlCixm(zzgwi zzgwiVar) {
        int iM37781jtfZsNJMlC = m37781jtfZsNJMlC();
        int i = 0;
        zzgtj.m37380fZsNJMl(iM37781jtfZsNJMlC >= 0, "Less than 0 remaining futures");
        if (iM37781jtfZsNJMlC == 0) {
            if (zzgwiVar != null) {
                zzgza it = zzgwiVar.iterator();
                while (it.hasNext()) {
                    Future future = (Future) it.next();
                    if (!future.isCancelled()) {
                        m37771XoBRSAaYbLdHgw(i, future);
                    }
                    i++;
                }
            }
            this.f42062lCixm = null;
            mo37768xb13f1487();
            mo37767lCixm(2);
        }
    }

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final void m37777VOXoBRSAaYb(int i, InterfaceFutureC0647g3 interfaceFutureC0647g3) {
        try {
            if (interfaceFutureC0647g3.isCancelled()) {
                this.f42054XoBRSAaYbLdHgw = null;
                cancel(false);
            } else {
                m37771XoBRSAaYbLdHgw(i, interfaceFutureC0647g3);
            }
        } finally {
            m37775sNJMlCixm(null);
        }
    }

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public final void m37776YbLdHgw() {
        Objects.requireNonNull(this.f42054XoBRSAaYbLdHgw);
        if (this.f42054XoBRSAaYbLdHgw.isEmpty()) {
            mo37768xb13f1487();
            return;
        }
        if (this.f42055eUzyhK) {
            zzgza it = this.f42054XoBRSAaYbLdHgw.iterator();
            final int i = 0;
            while (it.hasNext()) {
                final InterfaceFutureC0647g3 interfaceFutureC0647g3 = (InterfaceFutureC0647g3) it.next();
                int i2 = i + 1;
                if (interfaceFutureC0647g3.isDone()) {
                    m37777VOXoBRSAaYb(i, interfaceFutureC0647g3);
                } else {
                    interfaceFutureC0647g3.mo2251qkFVOXoB(new Runnable() { // from class: com.google.android.gms.internal.ads.zzhax
                        @Override // java.lang.Runnable
                        public final /* synthetic */ void run() {
                            this.f42052hKqkFVOX.m37777VOXoBRSAaYb(i, interfaceFutureC0647g3);
                        }
                    }, zzhbl.INSTANCE);
                }
                i = i2;
            }
            return;
        }
        zzgwi zzgwiVar = this.f42054XoBRSAaYbLdHgw;
        final zzgwi zzgwiVar2 = true != this.f42056OXoBRSAa ? null : zzgwiVar;
        Runnable runnable = new Runnable() { // from class: com.google.android.gms.internal.ads.zzhaw
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f42049hKqkFVOX.m37775sNJMlCixm(zzgwiVar2);
            }
        };
        zzgza it2 = zzgwiVar.iterator();
        while (it2.hasNext()) {
            InterfaceFutureC0647g3 interfaceFutureC0647g4 = (InterfaceFutureC0647g3) it2.next();
            if (interfaceFutureC0647g4.isDone()) {
                m37775sNJMlCixm(zzgwiVar2);
            } else {
                interfaceFutureC0647g4.mo2251qkFVOXoB(runnable, zzhbl.INSTANCE);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhap
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q */
    public final String mo36789zyhKq() {
        zzgwi zzgwiVar = this.f42054XoBRSAaYbLdHgw;
        return zzgwiVar != null ? "futures=".concat(zzgwiVar.toString()) : super.mo36789zyhKq();
    }
}
