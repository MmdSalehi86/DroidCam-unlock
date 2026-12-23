package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.gms.ads.impl.R;
import com.google.android.gms.common.internal.Preconditions;
import com.google.firebase.concurrent.kpcL.wOsbJFEvz;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class zzchb extends FrameLayout implements zzcgs {

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public boolean f31608lCixm;

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public final ImageView f31609xb13f1487;

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public Bitmap f31610OXoBRS;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public boolean f31611EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final View f31612VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final zzbjf f31613RSAaY;

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public long f31614XoBRSAaYbLdHgw;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final zzcgt f31615zyhKqkFVO;

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public long f31616eUzyhK;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public boolean f31617ZsNJMlCixm;

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public String f31618OXoBRSAa;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public boolean f31619Cixm;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final FrameLayout f31620EcrQTnpuWeUz;

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public String[] f31621YbLdHgw;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final zzchp f31622LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public boolean f31623VOXoBRSAaYb;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final long f31624jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final zzchn f31625hKqkFVOX;

    public zzchb(Context context, zzchn zzchnVar, int i, boolean z, zzbjf zzbjfVar, zzchm zzchmVar, zzdzl zzdzlVar) {
        zzcgt zzcgrVar;
        zzbjf zzbjfVar2;
        zzcgt zzckjVar;
        super(context);
        this.f31625hKqkFVOX = zzchnVar;
        this.f31613RSAaY = zzbjfVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.f31620EcrQTnpuWeUz = frameLayout;
        addView(frameLayout, new FrameLayout.LayoutParams(-1, -1));
        Preconditions.m28484qkFVOXoB(zzchnVar.mo32484fZsNJMl());
        zzcgu zzcguVar = zzchnVar.mo32484fZsNJMl().f24583zyhKqkFVOX;
        zzcho zzchoVar = new zzcho(context, zzchnVar.mo32491RSAaYbLdHgwGP(), zzchnVar.mo32493qkFVOXoB(), zzbjfVar, zzchnVar.mo32495YbLdHgwGPDjtfZsN());
        if (i == 3) {
            zzckjVar = new zzckj(context, zzchoVar);
            zzbjfVar2 = zzbjfVar;
        } else {
            if (i == 2) {
                zzcgrVar = new zzcif(context, zzchoVar, zzchnVar, z, zzcgu.m32384zyhKqkFVOX(zzchnVar), zzchmVar, zzdzlVar);
                zzbjfVar2 = zzbjfVar;
            } else {
                zzbjfVar2 = zzbjfVar;
                zzcgrVar = new zzcgr(context, zzchnVar, z, zzcgu.m32384zyhKqkFVOX(zzchnVar), zzchmVar, new zzcho(context, zzchnVar.mo32491RSAaYbLdHgwGP(), zzchnVar.mo32493qkFVOXoB(), zzbjfVar, zzchnVar.mo32495YbLdHgwGPDjtfZsN()), zzdzlVar);
            }
            zzckjVar = zzcgrVar;
        }
        this.f31615zyhKqkFVO = zzckjVar;
        View view = new View(context);
        this.f31612VOXoBRSAa = view;
        view.setBackgroundColor(0);
        frameLayout.addView(zzckjVar, new FrameLayout.LayoutParams(-1, -1, 17));
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30048sNJMlC)).booleanValue()) {
            frameLayout.addView(view, new FrameLayout.LayoutParams(-1, -1));
            frameLayout.bringChildToFront(view);
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29905xm)).booleanValue()) {
            m32407zyhKq();
        }
        this.f31609xb13f1487 = new ImageView(context);
        this.f31624jtfZsNJMlC = ((Long) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30319oBRSAaYbLdHgwGPD)).longValue();
        boolean zBooleanValue = ((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29568fZsNJMlCixm)).booleanValue();
        this.f31619Cixm = zBooleanValue;
        if (zzbjfVar2 != null) {
            zzbjfVar2.m31413RSAaYb("spinner_used", true != zBooleanValue ? "0" : "1");
        }
        this.f31622LdHgwGPDjtfZsNJM = new zzchp(this);
        zzckjVar.mo32346lCixm(this);
    }

    public final void finalize() throws Throwable {
        try {
            this.f31622LdHgwGPDjtfZsNJM.m32512zyhKqkFVOX();
            final zzcgt zzcgtVar = this.f31615zyhKqkFVO;
            if (zzcgtVar != null) {
                zzcfr.f31542jtfZsNJMlC.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcgy
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        zzcgtVar.mo32360YbLdHgwGPDjtfZsN();
                    }
                });
            }
        } finally {
            super.finalize();
        }
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(final boolean z) {
        super.onWindowFocusChanged(z);
        if (z) {
            this.f31622LdHgwGPDjtfZsNJM.m32510EcrQTnpuWeUzy();
        } else {
            this.f31622LdHgwGPDjtfZsNJM.m32512zyhKqkFVOX();
            this.f31616eUzyhK = this.f31614XoBRSAaYbLdHgw;
        }
        com.google.android.gms.ads.internal.util.zzs.f24569DjtfZs.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcha
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f31607hKqkFVOX.m32411zyhKqkFVOX(z);
            }
        });
    }

    @Override // android.view.View, com.google.android.gms.internal.ads.zzcgs
    public final void onWindowVisibilityChanged(int i) {
        boolean z;
        super.onWindowVisibilityChanged(i);
        if (i == 0) {
            this.f31622LdHgwGPDjtfZsNJM.m32510EcrQTnpuWeUzy();
            z = true;
        } else {
            this.f31622LdHgwGPDjtfZsNJM.m32512zyhKqkFVOX();
            this.f31616eUzyhK = this.f31614XoBRSAaYbLdHgw;
            z = false;
        }
        com.google.android.gms.ads.internal.util.zzs.f24569DjtfZs.post(new zzcgx(this, z));
    }

    @Override // com.google.android.gms.internal.ads.zzcgs
    public final void zzc() {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29505Cixm)).booleanValue()) {
            this.f31622LdHgwGPDjtfZsNJM.m32510EcrQTnpuWeUzy();
        }
        zzchn zzchnVar = this.f31625hKqkFVOX;
        if (zzchnVar.mo32494puWeUzyhK() != null && !this.f31617ZsNJMlCixm) {
            boolean z = (zzchnVar.mo32494puWeUzyhK().getWindow().getAttributes().flags & 128) != 0;
            this.f31611EcrQTnpuWeU = z;
            if (!z) {
                zzchnVar.mo32494puWeUzyhK().getWindow().addFlags(128);
                this.f31617ZsNJMlCixm = true;
            }
        }
        this.f31608lCixm = true;
    }

    @Override // com.google.android.gms.internal.ads.zzcgs
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public final void mo32368DjtfZs(String str, String str2) {
        m32400DjtfZsNJMl("error", "what", str, "extra", str2);
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final void m32388lCixm() {
        zzcgt zzcgtVar = this.f31615zyhKqkFVO;
        if (zzcgtVar == null) {
            return;
        }
        zzcgtVar.f31592EcrQTnpuWeUz.m32516zyhKqkFVOX(true);
        zzcgtVar.mo32342DjtfZs();
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m32389RSAaYb(int i) {
        zzcgt zzcgtVar = this.f31615zyhKqkFVO;
        if (zzcgtVar == null) {
            return;
        }
        zzcgtVar.mo32377RSAaYb(i);
    }

    @Override // com.google.android.gms.internal.ads.zzcgs
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
    public final void mo32369fZsNJMl() {
        this.f31612VOXoBRSAa.setVisibility(4);
        com.google.android.gms.ads.internal.util.zzs.f24569DjtfZs.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcgz
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f31599hKqkFVOX.m32410OXoBRSAaYbL();
            }
        });
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final void m32390EcrQTnpuWeU() {
        zzcgt zzcgtVar = this.f31615zyhKqkFVO;
        if (zzcgtVar == null) {
            return;
        }
        long jMo32345EcrQTnpuWeU = zzcgtVar.mo32345EcrQTnpuWeU();
        if (this.f31614XoBRSAaYbLdHgw == jMo32345EcrQTnpuWeU || jMo32345EcrQTnpuWeU <= 0) {
            return;
        }
        float f = jMo32345EcrQTnpuWeU / 1000.0f;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29513x2c73e2ee)).booleanValue()) {
            m32400DjtfZsNJMl("timeupdate", "time", String.valueOf(f), "totalBytes", String.valueOf(zzcgtVar.mo32353sNJMlCixm()), "qoeCachedBytes", String.valueOf(zzcgtVar.mo32363xm()), "qoeLoadedBytes", String.valueOf(zzcgtVar.mo32350lCixm()), "droppedFrames", String.valueOf(zzcgtVar.mo32362AaYbLdHgwGPDjtfZ()), "reportTime", String.valueOf(com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28736zyhKqkFVOX()));
        } else {
            m32400DjtfZsNJMl("timeupdate", "time", String.valueOf(f));
        }
        this.f31614XoBRSAaYbLdHgw = jMo32345EcrQTnpuWeU;
    }

    @Override // com.google.android.gms.internal.ads.zzcgs
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public final void mo32370lCixm(String str, String str2) {
        m32400DjtfZsNJMl("exception", "what", "ExoPlayerAdapter exception", "extra", str2);
    }

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public final void m32391EcrQTnpuWeU(float f) {
        zzcgt zzcgtVar = this.f31615zyhKqkFVO;
        if (zzcgtVar == null) {
            return;
        }
        zzcgtVar.f31592EcrQTnpuWeUz.m32513EcrQTnpuWeUzy(f);
        zzcgtVar.mo32342DjtfZs();
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final void m32392VOXoBRSAa(float f, float f2) {
        zzcgt zzcgtVar = this.f31615zyhKqkFVO;
        if (zzcgtVar != null) {
            zzcgtVar.mo32364OXoBRSAaYbL(f, f2);
        }
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final void m32393RSAaY(Integer num) {
        zzcgt zzcgtVar = this.f31615zyhKqkFVO;
        if (zzcgtVar == null) {
            return;
        }
        if (TextUtils.isEmpty(this.f31618OXoBRSAa)) {
            m32400DjtfZsNJMl("no_src", new String[0]);
        } else {
            zzcgtVar.mo32381EcrQTnpuWeUz(this.f31618OXoBRSAa, this.f31621YbLdHgw, num);
        }
    }

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public final void m32394XoBRSAaYbLdHgw(int i) {
        zzcgt zzcgtVar = this.f31615zyhKqkFVO;
        if (zzcgtVar == null) {
            return;
        }
        zzcgtVar.mo32379RSAaY(i);
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final void m32395zyhKqkFVO(int i) {
        zzcgt zzcgtVar = this.f31615zyhKqkFVO;
        if (zzcgtVar == null) {
            return;
        }
        zzcgtVar.mo32365zyhKqkFVOX(i);
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final void m32400DjtfZsNJMl(String str, String... strArr) {
        HashMap map = new HashMap();
        Integer numM32399sNJMlCixm = m32399sNJMlCixm();
        if (numM32399sNJMlCixm != null) {
            map.put("playerId", numM32399sNJMlCixm.toString());
        }
        map.put("event", str);
        String str2 = null;
        for (String str3 : strArr) {
            if (str2 == null) {
                str2 = str3;
            } else {
                map.put(str2, str3);
                str2 = null;
            }
        }
        this.f31625hKqkFVOX.mo31706XoBRSAaYbLdH("onVideoEvent", map);
    }

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public final void m32397eUzyhK(int i) {
        zzcgt zzcgtVar = this.f31615zyhKqkFVO;
        if (zzcgtVar == null) {
            return;
        }
        zzcgtVar.mo32380ixm(i);
    }

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final void m32398ZsNJMlCixm() {
        zzcgt zzcgtVar = this.f31615zyhKqkFVO;
        if (zzcgtVar == null) {
            return;
        }
        zzcgtVar.f31592EcrQTnpuWeUz.m32516zyhKqkFVOX(false);
        zzcgtVar.mo32342DjtfZs();
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public final Integer m32399sNJMlCixm() {
        zzcgt zzcgtVar = this.f31615zyhKqkFVO;
        if (zzcgtVar != null) {
            return zzcgtVar.mo32383hKqkFVOX();
        }
        return null;
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final void m32401RSAaYbLdHgwGP() {
        this.f31622LdHgwGPDjtfZsNJM.m32512zyhKqkFVOX();
        zzcgt zzcgtVar = this.f31615zyhKqkFVO;
        if (zzcgtVar != null) {
            zzcgtVar.mo32360YbLdHgwGPDjtfZsN();
        }
        m32409xm();
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final void m32402qkFVOXoB(MotionEvent motionEvent) {
        zzcgt zzcgtVar = this.f31615zyhKqkFVO;
        if (zzcgtVar == null) {
            return;
        }
        zzcgtVar.dispatchTouchEvent(motionEvent);
    }

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public final void m32403Cixm(int i) {
        zzcgt zzcgtVar = this.f31615zyhKqkFVO;
        if (zzcgtVar == null) {
            return;
        }
        zzcgtVar.mo32378VOXoBRSAa(i);
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final boolean m32404ixm() {
        return this.f31609xb13f1487.getParent() != null;
    }

    @Override // com.google.android.gms.internal.ads.zzcgs
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final void mo32371ixm() {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29505Cixm)).booleanValue()) {
            this.f31622LdHgwGPDjtfZsNJM.m32512zyhKqkFVOX();
        }
        m32400DjtfZsNJMl("ended", new String[0]);
        m32409xm();
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final void m32405EcrQTnpuWeUz(String str, String[] strArr) {
        this.f31618OXoBRSAa = str;
        this.f31621YbLdHgw = strArr;
    }

    @Override // com.google.android.gms.internal.ads.zzcgs
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public final void mo32372puWeUzyhK(int i, int i2) {
        if (this.f31619Cixm) {
            zzbih zzbihVar = zzbiq.f29896HgwGPDjtf;
            int iMax = Math.max(i / ((Integer) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbihVar)).intValue(), 1);
            int iMax2 = Math.max(i2 / ((Integer) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbihVar)).intValue(), 1);
            Bitmap bitmap = this.f31610OXoBRS;
            if (bitmap != null && bitmap.getWidth() == iMax && this.f31610OXoBRS.getHeight() == iMax2) {
                return;
            }
            this.f31610OXoBRS = Bitmap.createBitmap(iMax, iMax2, Bitmap.Config.ARGB_8888);
            this.f31623VOXoBRSAaYb = false;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcgs
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo32373zyhKqkFVOX() {
        this.f31622LdHgwGPDjtfZsNJM.m32510EcrQTnpuWeUzy();
        com.google.android.gms.ads.internal.util.zzs.f24569DjtfZs.post(new zzcgv(this));
    }

    @Override // com.google.android.gms.internal.ads.zzcgs
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public final void mo32374YbLdHgwGPDjtfZsN() {
        if (this.f31608lCixm && m32404ixm()) {
            this.f31620EcrQTnpuWeUz.removeView(this.f31609xb13f1487);
        }
        zzcgt zzcgtVar = this.f31615zyhKqkFVO;
        if (zzcgtVar == null || this.f31610OXoBRS == null) {
            return;
        }
        long jMo28735EcrQTnpuWeUzy = com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28735EcrQTnpuWeUzy();
        if (zzcgtVar.getBitmap(this.f31610OXoBRS) != null) {
            this.f31623VOXoBRSAaYb = true;
        }
        long jMo28735EcrQTnpuWeUzy2 = com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28735EcrQTnpuWeUzy() - jMo28735EcrQTnpuWeUzy;
        if (com.google.android.gms.ads.internal.util.zze.m27208qkFVOXoB()) {
            StringBuilder sb = new StringBuilder(String.valueOf(jMo28735EcrQTnpuWeUzy2).length() + 26);
            sb.append("Spinner frame grab took ");
            sb.append(jMo28735EcrQTnpuWeUzy2);
            sb.append("ms");
            com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN(sb.toString());
        }
        if (jMo28735EcrQTnpuWeUzy2 > this.f31624jtfZsNJMlC) {
            com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Spinner frame grab crossed jank threshold! Suspending spinner.");
            this.f31619Cixm = false;
            this.f31610OXoBRS = null;
            zzbjf zzbjfVar = this.f31613RSAaY;
            if (zzbjfVar != null) {
                zzbjfVar.m31413RSAaYb("spinner_jank", Long.toString(jMo28735EcrQTnpuWeUzy2));
            }
        }
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final void m32406LdHgwGPDjtfZsNJM() {
        zzcgt zzcgtVar = this.f31615zyhKqkFVO;
        if (zzcgtVar == null) {
            return;
        }
        zzcgtVar.mo32361zyhKq();
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final void m32407zyhKq() {
        zzcgt zzcgtVar = this.f31615zyhKqkFVO;
        if (zzcgtVar == null) {
            return;
        }
        TextView textView = new TextView(zzcgtVar.getContext());
        Resources resourcesM32267lCixm = com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32267lCixm();
        textView.setText(String.valueOf(resourcesM32267lCixm == null ? "AdMob - " : resourcesM32267lCixm.getString(R.string.watermark_label_prefix)).concat(zzcgtVar.mo32359puWeUzyhK()));
        textView.setTextColor(-65536);
        textView.setBackgroundColor(-256);
        FrameLayout frameLayout = this.f31620EcrQTnpuWeUz;
        frameLayout.addView(textView, new FrameLayout.LayoutParams(-2, -2, 17));
        frameLayout.bringChildToFront(textView);
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public final void m32408AaYbLdHgwGPDjtfZ(int i) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30048sNJMlC)).booleanValue()) {
            this.f31620EcrQTnpuWeUz.setBackgroundColor(i);
            this.f31612VOXoBRSAa.setBackgroundColor(i);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcgs
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public final void mo32375jtfZsNJMlC() {
        if (this.f31623VOXoBRSAaYb && this.f31610OXoBRS != null && !m32404ixm()) {
            ImageView imageView = this.f31609xb13f1487;
            imageView.setImageBitmap(this.f31610OXoBRS);
            imageView.invalidate();
            FrameLayout frameLayout = this.f31620EcrQTnpuWeUz;
            frameLayout.addView(imageView, new FrameLayout.LayoutParams(-1, -1));
            frameLayout.bringChildToFront(imageView);
        }
        this.f31622LdHgwGPDjtfZsNJM.m32512zyhKqkFVOX();
        this.f31616eUzyhK = this.f31614XoBRSAaYbLdHgw;
        com.google.android.gms.ads.internal.util.zzs.f24569DjtfZs.post(new zzcgw(this));
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public final void m32409xm() {
        zzchn zzchnVar = this.f31625hKqkFVOX;
        if (zzchnVar.mo32494puWeUzyhK() == null || !this.f31617ZsNJMlCixm || this.f31611EcrQTnpuWeU) {
            return;
        }
        zzchnVar.mo32494puWeUzyhK().getWindow().clearFlags(128);
        this.f31617ZsNJMlCixm = false;
    }

    @Override // com.google.android.gms.internal.ads.zzcgs
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public final void mo32376qkFVOXoBRSAaY() {
        m32400DjtfZsNJMl("pause", new String[0]);
        m32409xm();
        this.f31608lCixm = false;
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final /* synthetic */ void m32410OXoBRSAaYbL() {
        m32400DjtfZsNJMl("firstFrameRendered", new String[0]);
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final /* synthetic */ void m32411zyhKqkFVOX(boolean z) {
        m32400DjtfZsNJMl("windowFocusChanged", "hasWindowFocus", String.valueOf(z));
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void m32412oBRSAaY(int i) {
        zzcgt zzcgtVar = this.f31615zyhKqkFVO;
        if (zzcgtVar == null) {
            return;
        }
        zzcgtVar.mo32382qkFVOXoBRSAaY(i);
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final void m32413jtfZsNJMlC() {
        zzcgt zzcgtVar = this.f31615zyhKqkFVO;
        if (zzcgtVar == null) {
            return;
        }
        zzcgtVar.mo32357qkFVOXoB();
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final void m32414hKqkFVOX(int i, int i2, int i3, int i4) {
        if (com.google.android.gms.ads.internal.util.zze.m27208qkFVOXoB()) {
            int length = String.valueOf(i).length();
            StringBuilder sb = new StringBuilder(length + 25 + String.valueOf(i2).length() + 3 + String.valueOf(i3).length() + 3 + String.valueOf(i4).length());
            sb.append("Set video bounds to x:");
            sb.append(i);
            sb.append(";y:");
            sb.append(i2);
            sb.append(";w:");
            sb.append(i3);
            sb.append(";h:");
            sb.append(i4);
            com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN(sb.toString());
        }
        if (i3 == 0 || i4 == 0) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i3, i4);
        layoutParams.setMargins(i, i2, 0, 0);
        this.f31620EcrQTnpuWeUz.setLayoutParams(layoutParams);
        requestLayout();
    }

    @Override // com.google.android.gms.internal.ads.zzcgs
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final void mo32367EcrQTnpuWeUzy() {
        zzcgt zzcgtVar = this.f31615zyhKqkFVO;
        if (zzcgtVar != null && this.f31616eUzyhK == 0) {
            m32400DjtfZsNJMl("canplaythrough", wOsbJFEvz.SXKkfixbzhsOb, String.valueOf(zzcgtVar.mo32356RSAaYbLdHgwGP() / 1000.0f), "videoWidth", String.valueOf(zzcgtVar.mo32354DjtfZsNJMl()), "videoHeight", String.valueOf(zzcgtVar.mo32358ixm()));
        }
    }
}
