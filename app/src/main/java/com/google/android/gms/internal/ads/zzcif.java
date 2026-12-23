package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.net.Uri;
import android.view.Surface;
import android.view.TextureView;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcif extends zzcgt implements TextureView.SurfaceTextureListener, zzchd {

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public Surface f31735lCixm;

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public boolean f31736xb13f1487;

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public boolean f31737OXoBRS;

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public float f31738zyhKq;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public String f31739EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final zzchn f31740VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final zzcho f31741RSAaY;

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public boolean f31742XoBRSAaYbLdHgw;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public zzcgs f31743zyhKqkFVO;

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public int f31744eUzyhK;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public zzche f31745ZsNJMlCixm;

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public zzchl f31746OXoBRSAa;

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public int f31747sNJMlCixm;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public String[] f31748Cixm;

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public final boolean f31749YbLdHgw;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final zzchm f31750LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public int f31751VOXoBRSAaYb;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final zzdzl f31752jtfZsNJMlC;

    public zzcif(Context context, zzcho zzchoVar, zzchn zzchnVar, boolean z, boolean z2, zzchm zzchmVar, zzdzl zzdzlVar) {
        super(context);
        this.f31744eUzyhK = 1;
        this.f31740VOXoBRSAa = zzchnVar;
        this.f31741RSAaY = zzchoVar;
        this.f31749YbLdHgw = z;
        this.f31750LdHgwGPDjtfZsNJM = zzchmVar;
        zzchoVar.m32507zyhKqkFVOX(this);
        this.f31752jtfZsNJMlC = zzdzlVar;
    }

    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public static String m32519tfZsNJMlCixm(String str, Exception exc) {
        String canonicalName = exc.getClass().getCanonicalName();
        String message = exc.getMessage();
        int length = String.valueOf(canonicalName).length();
        StringBuilder sb = new StringBuilder(str.length() + 1 + length + 1 + String.valueOf(message).length());
        sb.append(str);
        sb.append("/");
        sb.append(canonicalName);
        sb.append(":");
        sb.append(message);
        return sb.toString();
    }

    @Override // android.view.TextureView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setSurfaceTextureListener(this);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        float f = this.f31738zyhKq;
        if (f != 0.0f && this.f31746OXoBRSAa == null) {
            float f2 = measuredWidth;
            float f3 = f2 / measuredHeight;
            if (f > f3) {
                measuredHeight = (int) (f2 / f);
            }
            if (f < f3) {
                measuredWidth = (int) (measuredHeight * f);
            }
        }
        setMeasuredDimension(measuredWidth, measuredHeight);
        zzchl zzchlVar = this.f31746OXoBRSAa;
        if (zzchlVar != null) {
            zzchlVar.m32474ixm(measuredWidth, measuredHeight);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        zzdzl zzdzlVar;
        if (this.f31749YbLdHgw) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29979EcrQTnpuWe)).booleanValue() && (zzdzlVar = this.f31752jtfZsNJMlC) != null) {
                zzdzk zzdzkVarM34439zyhKqkFVOX = zzdzlVar.m34439zyhKqkFVOX();
                zzdzkVarM34439zyhKqkFVOX.m34430ixm("action", "svp_aepv");
                zzdzkVarM34439zyhKqkFVOX.m34427RSAaYb();
            }
            zzchl zzchlVar = new zzchl(getContext());
            this.f31746OXoBRSAa = zzchlVar;
            zzchlVar.m32472EcrQTnpuWeUzy(surfaceTexture, i, i2);
            zzchl zzchlVar2 = this.f31746OXoBRSAa;
            zzchlVar2.start();
            SurfaceTexture surfaceTextureM32477oBRSAaY = zzchlVar2.m32477oBRSAaY();
            if (surfaceTextureM32477oBRSAaY != null) {
                surfaceTexture = surfaceTextureM32477oBRSAaY;
            } else {
                this.f31746OXoBRSAa.m32473RSAaYb();
                this.f31746OXoBRSAa = null;
            }
        }
        Surface surface = new Surface(surfaceTexture);
        this.f31735lCixm = surface;
        if (this.f31745ZsNJMlCixm == null) {
            m32532x6428a58a(false, null);
        } else {
            m32544Cixm(surface, true);
            if (!this.f31750LdHgwGPDjtfZsNJM.f31681zyhKqkFVOX) {
                m32522();
            }
        }
        if (this.f31751VOXoBRSAaYb == 0 || this.f31747sNJMlCixm == 0) {
            m32520vIEcrQTnpuWeU(i, i2);
        } else {
            m32537YbLdHgwG();
        }
        com.google.android.gms.ads.internal.util.zzs.f24569DjtfZs.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzchz
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f31722hKqkFVOX.m32533OXoBRSAa();
            }
        });
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        mo32361zyhKq();
        zzchl zzchlVar = this.f31746OXoBRSAa;
        if (zzchlVar != null) {
            zzchlVar.m32473RSAaYb();
            this.f31746OXoBRSAa = null;
        }
        if (this.f31745ZsNJMlCixm != null) {
            m32535Cixm();
            Surface surface = this.f31735lCixm;
            if (surface != null) {
                surface.release();
            }
            this.f31735lCixm = null;
            m32544Cixm(null, true);
        }
        com.google.android.gms.ads.internal.util.zzs.f24569DjtfZs.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcib
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f31728hKqkFVOX.m32524OXoBRS();
            }
        });
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, final int i, final int i2) {
        zzchl zzchlVar = this.f31746OXoBRSAa;
        if (zzchlVar != null) {
            zzchlVar.m32474ixm(i, i2);
        }
        com.google.android.gms.ads.internal.util.zzs.f24569DjtfZs.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcia
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f31727hKqkFVOX.m32538YbLdHgw(i, i2);
            }
        });
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        this.f31741RSAaY.m32505RSAaYb(this);
        this.f31593hKqkFVOX.m32459EcrQTnpuWeUzy(surfaceTexture, this.f31743zyhKqkFVO);
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(final int i) {
        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 46);
        sb.append("AdExoPlayerView3 window visibility changed to ");
        sb.append(i);
        com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN(sb.toString());
        com.google.android.gms.ads.internal.util.zzs.f24569DjtfZs.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcic
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f31730hKqkFVOX.m32523xb13f1487(i);
            }
        });
        super.onWindowVisibilityChanged(i);
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final void mo32422EcrQTnpuWeUzy(int i, int i2) {
        this.f31751VOXoBRSAaYb = i;
        this.f31747sNJMlCixm = i2;
        m32537YbLdHgwG();
    }

    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú, reason: contains not printable characters */
    public final void m32520vIEcrQTnpuWeU(int i, int i2) {
        float f = i2 > 0 ? i / i2 : 1.0f;
        if (this.f31738zyhKq != f) {
            this.f31738zyhKq = f;
            requestLayout();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcgt, com.google.android.gms.internal.ads.zzchq
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public final void mo32342DjtfZs() {
        com.google.android.gms.ads.internal.util.zzs.f24569DjtfZs.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcie
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f31734hKqkFVOX.m32529zyhKqkFVO();
            }
        });
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final /* synthetic */ void m32521lCixm() {
        zzcgs zzcgsVar = this.f31743zyhKqkFVO;
        if (zzcgsVar != null) {
            zzcgsVar.mo32367EcrQTnpuWeUzy();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcgt
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final void mo32377RSAaYb(int i) {
        zzche zzcheVar = this.f31745ZsNJMlCixm;
        if (zzcheVar != null) {
            zzcheVar.mo32451ixm(i);
        }
    }

    /* JADX INFO: renamed from: ᐂë㒩ᇶⴷ㬊㲯㖼ᙼᡙᑸᘒㄤⳚ㘙㽌㲪, reason: contains not printable characters */
    public final void m32522() {
        zzche zzcheVar = this.f31745ZsNJMlCixm;
        if (zzcheVar != null) {
            zzcheVar.mo32457jtfZsNJMlC(true);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcgt
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
    public final void mo32344fZsNJMl(String str) {
        if (str != null) {
            mo32381EcrQTnpuWeUz(str, null, null);
        }
    }

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public final /* synthetic */ void m32523xb13f1487(int i) {
        zzcgs zzcgsVar = this.f31743zyhKqkFVO;
        if (zzcgsVar != null) {
            zzcgsVar.onWindowVisibilityChanged(i);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcgt
    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ */
    public final int mo32345EcrQTnpuWeU() {
        if (m32542Cixm()) {
            return (int) this.f31745ZsNJMlCixm.mo32439lCixm();
        }
        return 0;
    }

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public final /* synthetic */ void m32524OXoBRS() {
        zzcgs zzcgsVar = this.f31743zyhKqkFVO;
        if (zzcgsVar != null) {
            zzcgsVar.mo32375jtfZsNJMlC();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcgt
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public final void mo32346lCixm(zzcgs zzcgsVar) {
        this.f31743zyhKqkFVO = zzcgsVar;
    }

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public final /* synthetic */ void m32525zyhKq() {
        zzcgs zzcgsVar = this.f31743zyhKqkFVO;
        if (zzcgsVar != null) {
            zzcgsVar.mo32369fZsNJMl();
        }
    }

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public final /* synthetic */ void m32526EcrQTnpuWeU(String str) {
        zzcgs zzcgsVar = this.f31743zyhKqkFVO;
        if (zzcgsVar != null) {
            zzcgsVar.mo32368DjtfZs("ExoPlayerAdapter error", str);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcgt
    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã */
    public final void mo32378VOXoBRSAa(int i) {
        zzche zzcheVar = this.f31745ZsNJMlCixm;
        if (zzcheVar != null) {
            zzcheVar.mo32441sNJMlCixm(i);
        }
    }

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public final void m32527LdHgwGPDjtfZ() {
        if (this.f31737OXoBRS) {
            return;
        }
        this.f31737OXoBRS = true;
        com.google.android.gms.ads.internal.util.zzs.f24569DjtfZs.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzchs
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f31713hKqkFVOX.m32521lCixm();
            }
        });
        mo32342DjtfZs();
        this.f31741RSAaY.m32504EcrQTnpuWeUzy();
        if (this.f31736xb13f1487) {
            mo32357qkFVOXoB();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcgt
    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ */
    public final void mo32379RSAaY(int i) {
        zzche zzcheVar = this.f31745ZsNJMlCixm;
        if (zzcheVar != null) {
            zzcheVar.mo32452AaYbLdHgwGPDjtfZ(i);
        }
    }

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public final /* synthetic */ void m32528XoBRSAaYbLdHgw() {
        zzcgs zzcgsVar = this.f31743zyhKqkFVO;
        if (zzcgsVar != null) {
            zzcgsVar.zzc();
        }
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final /* synthetic */ void m32529zyhKqkFVO() {
        float fM32515ixm = this.f31592EcrQTnpuWeUz.m32515ixm();
        zzche zzcheVar = this.f31745ZsNJMlCixm;
        if (zzcheVar == null) {
            int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Trying to set volume before player is initialized.");
            return;
        }
        try {
            zzcheVar.mo32435zyhKq(fM32515ixm, false);
        } catch (IOException e) {
            int i2 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27059qkFVOXoBRSAaY("", e);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcgt
    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿 */
    public final long mo32350lCixm() {
        zzche zzcheVar = this.f31745ZsNJMlCixm;
        if (zzcheVar != null) {
            return zzcheVar.mo32448EcrQTnpuWeUz();
        }
        return -1L;
    }

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public final /* synthetic */ void m32530eUzyhK() {
        zzcgs zzcgsVar = this.f31743zyhKqkFVO;
        if (zzcgsVar != null) {
            zzcgsVar.mo32376qkFVOXoBRSAaY();
        }
    }

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final /* synthetic */ void m32531ZsNJMlCixm() {
        zzcgs zzcgsVar = this.f31743zyhKqkFVO;
        if (zzcgsVar != null) {
            zzcgsVar.mo32371ixm();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcgt
    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ */
    public final long mo32353sNJMlCixm() {
        zzche zzcheVar = this.f31745ZsNJMlCixm;
        if (zzcheVar != null) {
            return zzcheVar.mo32437RSAaY();
        }
        return -1L;
    }

    @Override // com.google.android.gms.internal.ads.zzcgt
    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ */
    public final int mo32354DjtfZsNJMl() {
        return this.f31751VOXoBRSAaYb;
    }

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public final void m32532x6428a58a(boolean z, Integer num) {
        zzche zzcheVar = this.f31745ZsNJMlCixm;
        if (zzcheVar != null && !z) {
            zzcheVar.mo32444OXoBRSAa(num);
            return;
        }
        if (this.f31739EcrQTnpuWeU == null || this.f31735lCixm == null) {
            return;
        }
        if (z) {
            if (!m32534YbLdHgwGPDjtfZsN()) {
                int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("No valid ExoPlayerAdapter exists when switch source.");
                return;
            } else {
                zzcheVar.mo32445YbLdHgwGPDjtfZsN();
                m32540ixm();
            }
        }
        if (this.f31739EcrQTnpuWeU.startsWith("cache:")) {
            zzcja zzcjaVarMo32499xm = this.f31740VOXoBRSAa.mo32499xm(this.f31739EcrQTnpuWeU);
            if (zzcjaVarMo32499xm instanceof zzcjj) {
                zzche zzcheVarM32594AaYbLdHgwGPDjtfZ = ((zzcjj) zzcjaVarMo32499xm).m32594AaYbLdHgwGPDjtfZ();
                this.f31745ZsNJMlCixm = zzcheVarM32594AaYbLdHgwGPDjtfZ;
                zzcheVarM32594AaYbLdHgwGPDjtfZ.mo32444OXoBRSAa(num);
                if (!this.f31745ZsNJMlCixm.mo32442DjtfZsNJMl()) {
                    int i2 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                    com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Precached video player has been released.");
                    return;
                }
            } else {
                if (!(zzcjaVarMo32499xm instanceof zzcjg)) {
                    String strValueOf = String.valueOf(this.f31739EcrQTnpuWeU);
                    int i3 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                    com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Stream cache miss: ".concat(strValueOf));
                    return;
                }
                zzcjg zzcjgVar = (zzcjg) zzcjaVarMo32499xm;
                String strM32543jtfZsNJMlC = m32543jtfZsNJMlC();
                ByteBuffer byteBufferM32587VOXoBRSAa = zzcjgVar.m32587VOXoBRSAa();
                boolean zM32588EcrQTnpuWeUz = zzcjgVar.m32588EcrQTnpuWeUz();
                String strM32590hKqkFVOX = zzcjgVar.m32590hKqkFVOX();
                if (strM32590hKqkFVOX == null) {
                    int i4 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                    com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Stream cache URL is null.");
                    return;
                } else {
                    zzche zzcheVarM32539LdHgwGPDjtfZsNJM = m32539LdHgwGPDjtfZsNJM(num);
                    this.f31745ZsNJMlCixm = zzcheVarM32539LdHgwGPDjtfZsNJM;
                    zzcheVarM32539LdHgwGPDjtfZsNJM.mo32434OXoBRS(new Uri[]{Uri.parse(strM32590hKqkFVOX)}, strM32543jtfZsNJMlC, byteBufferM32587VOXoBRSAa, zM32588EcrQTnpuWeUz);
                }
            }
        } else {
            this.f31745ZsNJMlCixm = m32539LdHgwGPDjtfZsNJM(num);
            String strM32543jtfZsNJMlC2 = m32543jtfZsNJMlC();
            Uri[] uriArr = new Uri[this.f31748Cixm.length];
            int i5 = 0;
            while (true) {
                String[] strArr = this.f31748Cixm;
                if (i5 >= strArr.length) {
                    break;
                }
                uriArr[i5] = Uri.parse(strArr[i5]);
                i5++;
            }
            this.f31745ZsNJMlCixm.mo32449YbLdHgw(uriArr, strM32543jtfZsNJMlC2);
        }
        this.f31745ZsNJMlCixm.mo32433xb13f1487(this);
        m32544Cixm(this.f31735lCixm, false);
        if (this.f31745ZsNJMlCixm.mo32442DjtfZsNJMl()) {
            int iMo32447ixm = this.f31745ZsNJMlCixm.mo32447ixm();
            this.f31744eUzyhK = iMo32447ixm;
            if (iMo32447ixm == 3) {
                m32527LdHgwGPDjtfZ();
            }
        }
    }

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public final /* synthetic */ void m32533OXoBRSAa() {
        zzcgs zzcgsVar = this.f31743zyhKqkFVO;
        if (zzcgsVar != null) {
            zzcgsVar.mo32373zyhKqkFVOX();
        }
    }

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public final boolean m32534YbLdHgwGPDjtfZsN() {
        zzche zzcheVar = this.f31745ZsNJMlCixm;
        return (zzcheVar == null || !zzcheVar.mo32442DjtfZsNJMl() || this.f31742XoBRSAaYbLdHgw) ? false : true;
    }

    @Override // com.google.android.gms.internal.ads.zzcgt
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP */
    public final int mo32356RSAaYbLdHgwGP() {
        if (m32542Cixm()) {
            return (int) this.f31745ZsNJMlCixm.mo32458hKqkFVOX();
        }
        return 0;
    }

    /* JADX INFO: renamed from: ℸù㜷ò㢗ÿ㫱CἩµ㒏ñᲫåဨiẫx㪺mᡪË㡶ëዒ㭩㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾ, reason: contains not printable characters */
    public final void m32535Cixm() {
        zzche zzcheVar = this.f31745ZsNJMlCixm;
        if (zzcheVar != null) {
            zzcheVar.mo32457jtfZsNJMlC(false);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcgt
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public final void mo32357qkFVOXoB() {
        if (!m32542Cixm()) {
            this.f31736xb13f1487 = true;
            return;
        }
        if (this.f31750LdHgwGPDjtfZsNJM.f31681zyhKqkFVOX) {
            m32522();
        }
        this.f31745ZsNJMlCixm.mo32453xm(true);
        this.f31741RSAaY.m32509oBRSAaY();
        this.f31592EcrQTnpuWeUz.m32514RSAaYb();
        this.f31593hKqkFVOX.m32460zyhKqkFVOX();
        com.google.android.gms.ads.internal.util.zzs.f24569DjtfZs.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzchx
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f31720hKqkFVOX.m32528XoBRSAaYbLdHgw();
            }
        });
    }

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public final /* synthetic */ void m32536sNJMlCixm(String str) {
        zzcgs zzcgsVar = this.f31743zyhKqkFVO;
        if (zzcgsVar != null) {
            zzcgsVar.mo32370lCixm("ExoPlayerAdapter exception", str);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽 */
    public final void mo32423Cixm() {
        com.google.android.gms.ads.internal.util.zzs.f24569DjtfZs.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzchu
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f31716hKqkFVOX.m32525zyhKq();
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzcgt
    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾 */
    public final int mo32358ixm() {
        return this.f31747sNJMlCixm;
    }

    @Override // com.google.android.gms.internal.ads.zzcgt
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final void mo32380ixm(int i) {
        zzche zzcheVar = this.f31745ZsNJMlCixm;
        if (zzcheVar != null) {
            zzcheVar.mo32443x6428a58a(i);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcgt
    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz */
    public final void mo32381EcrQTnpuWeUz(String str, String[] strArr, Integer num) {
        if (str == null) {
            return;
        }
        if (strArr == null) {
            this.f31748Cixm = new String[]{str};
        } else {
            this.f31748Cixm = (String[]) Arrays.copyOf(strArr, strArr.length);
        }
        String str2 = this.f31739EcrQTnpuWeU;
        boolean z = false;
        if (this.f31750LdHgwGPDjtfZsNJM.f31682YbLdHgwGPDjtfZsN && str2 != null && !str.equals(str2) && this.f31744eUzyhK == 4) {
            z = true;
        }
        this.f31739EcrQTnpuWeU = str;
        m32532x6428a58a(z, num);
    }

    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
    public final void m32537YbLdHgwG() {
        m32520vIEcrQTnpuWeU(this.f31751VOXoBRSAaYb, this.f31747sNJMlCixm);
    }

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public final /* synthetic */ void m32538YbLdHgw(int i, int i2) {
        zzcgs zzcgsVar = this.f31743zyhKqkFVO;
        if (zzcgsVar != null) {
            zzcgsVar.mo32372puWeUzyhK(i, i2);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcgt
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public final String mo32359puWeUzyhK() {
        return "ExoPlayer/2".concat(true != this.f31749YbLdHgw ? "" : " spherical");
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo32424zyhKqkFVOX(String str, Exception exc) {
        final String strM32519tfZsNJMlCixm = m32519tfZsNJMlCixm("onLoadException", exc);
        String strConcat = "ExoPlayerAdapter exception: ".concat(strM32519tfZsNJMlCixm);
        int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
        com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC(strConcat);
        com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32280YbLdHgwGPDjtfZsN(exc, "AdExoPlayerView.onException");
        com.google.android.gms.ads.internal.util.zzs.f24569DjtfZs.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcht
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f31715hKqkFVOX.m32536sNJMlCixm(strM32519tfZsNJMlCixm);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    /* JADX INFO: renamed from: 㓸Ú㔊zᢟû㢏y㲤ÅᵶÃ㴉Ä㾗ïᅠÝᕄhᣤô㥶KᣒÏ㷓Â */
    public final void mo32425zyhK(int i) {
        if (this.f31744eUzyhK != i) {
            this.f31744eUzyhK = i;
            if (i == 3) {
                m32527LdHgwGPDjtfZ();
                return;
            }
            if (i != 4) {
                return;
            }
            if (this.f31750LdHgwGPDjtfZsNJM.f31681zyhKqkFVOX) {
                m32535Cixm();
            }
            this.f31741RSAaY.m32508jtfZsNJMlC();
            this.f31592EcrQTnpuWeUz.m32518oBRSAaY();
            com.google.android.gms.ads.internal.util.zzs.f24569DjtfZs.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzchv
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f31717hKqkFVOX.m32531ZsNJMlCixm();
                }
            });
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcgt
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public final void mo32360YbLdHgwGPDjtfZsN() {
        if (m32534YbLdHgwGPDjtfZsN()) {
            this.f31745ZsNJMlCixm.mo32445YbLdHgwGPDjtfZsN();
            m32540ixm();
        }
        zzcho zzchoVar = this.f31741RSAaY;
        zzchoVar.m32508jtfZsNJMlC();
        this.f31592EcrQTnpuWeUz.m32518oBRSAaY();
        zzchoVar.m32506ixm();
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final zzche m32539LdHgwGPDjtfZsNJM(Integer num) {
        zzchm zzchmVar = this.f31750LdHgwGPDjtfZsNJM;
        zzchn zzchnVar = this.f31740VOXoBRSAa;
        zzckc zzckcVar = new zzckc(zzchnVar.getContext(), zzchmVar, zzchnVar, num);
        int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
        com.google.android.gms.ads.internal.util.client.zzo.m27060oBRSAaY("ExoPlayerAdapter initialized.");
        return zzckcVar;
    }

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public final void m32540ixm() {
        if (this.f31745ZsNJMlCixm != null) {
            m32544Cixm(null, true);
            zzche zzcheVar = this.f31745ZsNJMlCixm;
            if (zzcheVar != null) {
                zzcheVar.mo32433xb13f1487(null);
                this.f31745ZsNJMlCixm.mo32455VOXoBRSAaYb();
                this.f31745ZsNJMlCixm = null;
            }
            this.f31744eUzyhK = 1;
            this.f31742XoBRSAaYbLdHgw = false;
            this.f31737OXoBRS = false;
            this.f31736xb13f1487 = false;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcgt
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q */
    public final void mo32361zyhKq() {
        if (m32542Cixm()) {
            if (this.f31750LdHgwGPDjtfZsNJM.f31681zyhKqkFVOX) {
                m32535Cixm();
            }
            this.f31745ZsNJMlCixm.mo32453xm(false);
            this.f31741RSAaY.m32508jtfZsNJMlC();
            this.f31592EcrQTnpuWeUz.m32518oBRSAaY();
            com.google.android.gms.ads.internal.util.zzs.f24569DjtfZs.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzchy
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f31721hKqkFVOX.m32530eUzyhK();
                }
            });
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcgt
    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è */
    public final int mo32362AaYbLdHgwGPDjtfZ() {
        zzche zzcheVar = this.f31745ZsNJMlCixm;
        if (zzcheVar != null) {
            return zzcheVar.mo32450LdHgwGPDjtfZsNJM();
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public final void mo32426jtfZsNJMlC(final boolean z, final long j) {
        if (this.f31740VOXoBRSAa != null) {
            zzcfr.f31542jtfZsNJMlC.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcid
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f31733hKqkFVOX.m32541VOXoBRSAaYb(z, j);
                }
            });
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcgt
    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖 */
    public final long mo32363xm() {
        zzche zzcheVar = this.f31745ZsNJMlCixm;
        if (zzcheVar != null) {
            return zzcheVar.mo32436VOXoBRSAa();
        }
        return -1L;
    }

    @Override // com.google.android.gms.internal.ads.zzcgt
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public final void mo32382qkFVOXoBRSAaY(int i) {
        zzche zzcheVar = this.f31745ZsNJMlCixm;
        if (zzcheVar != null) {
            zzcheVar.mo32454OXoBRSAaYbL(i);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcgt
    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L */
    public final void mo32364OXoBRSAaYbL(float f, float f2) {
        zzchl zzchlVar = this.f31746OXoBRSAa;
        if (zzchlVar != null) {
            zzchlVar.m32475jtfZsNJMlC(f, f2);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcgt
    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ */
    public final void mo32365zyhKqkFVOX(int i) {
        if (m32542Cixm()) {
            this.f31745ZsNJMlCixm.mo32456Cixm(i);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public final void mo32427oBRSAaY(String str, Exception exc) {
        final String strM32519tfZsNJMlCixm = m32519tfZsNJMlCixm(str, exc);
        String strConcat = "ExoPlayerAdapter error: ".concat(strM32519tfZsNJMlCixm);
        int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
        com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC(strConcat);
        this.f31742XoBRSAaYbLdHgw = true;
        if (this.f31750LdHgwGPDjtfZsNJM.f31681zyhKqkFVOX) {
            m32535Cixm();
        }
        com.google.android.gms.ads.internal.util.zzs.f24569DjtfZs.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzchw
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f31719hKqkFVOX.m32526EcrQTnpuWeU(strM32519tfZsNJMlCixm);
            }
        });
        com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32280YbLdHgwGPDjtfZsN(exc, "AdExoPlayerView.onError");
    }

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public final /* synthetic */ void m32541VOXoBRSAaYb(boolean z, long j) {
        this.f31740VOXoBRSAa.mo32489xad4fce11(z, j);
    }

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public final boolean m32542Cixm() {
        return m32534YbLdHgwGPDjtfZsN() && this.f31744eUzyhK != 1;
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final String m32543jtfZsNJMlC() {
        zzchn zzchnVar = this.f31740VOXoBRSAa;
        return com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY().m27323VOXoBRSAaYb(zzchnVar.getContext(), zzchnVar.mo32491RSAaYbLdHgwGP().f24340hKqkFVOX);
    }

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public final void m32544Cixm(Surface surface, boolean z) {
        zzche zzcheVar = this.f31745ZsNJMlCixm;
        if (zzcheVar == null) {
            int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Trying to set surface before player is initialized.");
            return;
        }
        try {
            zzcheVar.mo32446sNJMlCixm(surface, z);
        } catch (IOException e) {
            int i2 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27059qkFVOXoBRSAaY("", e);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcgt
    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ */
    public final Integer mo32383hKqkFVOX() {
        zzche zzcheVar = this.f31745ZsNJMlCixm;
        if (zzcheVar != null) {
            return zzcheVar.mo32440eUzyhK();
        }
        return null;
    }
}
