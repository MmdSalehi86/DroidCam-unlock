package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.BitmapFactory;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdqo extends zzbmh implements ViewTreeObserver.OnGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener, zzdrq {

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public static final zzgwm f36058YbLdHgw = zzgwm.m37557DjtfZsNJMl("2011", "1009", "3010");

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public zzdpo f36059lCixm;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public FrameLayout f36061VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public FrameLayout f36062RSAaY;

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public boolean f36063XoBRSAaYbLdHgw;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public zzbes f36066ZsNJMlCixm;

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public GestureDetector f36067OXoBRSAa;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public zzbmb f36068Cixm;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final zzhcg f36070LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public View f36071jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final String f36072hKqkFVOX;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public Map f36069EcrQTnpuWeUz = new HashMap();

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public IObjectWrapper f36060EcrQTnpuWeU = null;

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public boolean f36065eUzyhK = false;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final int f36064zyhKqkFVO = ModuleDescriptor.MODULE_VERSION;

    public zzdqo(FrameLayout frameLayout, FrameLayout frameLayout2, int i) {
        String str;
        this.f36061VOXoBRSAa = frameLayout;
        this.f36062RSAaY = frameLayout2;
        String canonicalName = frameLayout.getClass().getCanonicalName();
        if ("com.google.android.gms.ads.formats.NativeContentAdView".equals(canonicalName)) {
            str = "1007";
        } else if ("com.google.android.gms.ads.formats.NativeAppInstallAdView".equals(canonicalName)) {
            str = "2009";
        } else {
            "com.google.android.gms.ads.formats.UnifiedNativeAdView".equals(canonicalName);
            str = "3012";
        }
        this.f36072hKqkFVOX = str;
        com.google.android.gms.ads.internal.zzt.m27406ixm();
        zzcge.m32334zyhKqkFVOX(frameLayout, this);
        com.google.android.gms.ads.internal.zzt.m27406ixm();
        zzcge.m32333EcrQTnpuWeUzy(frameLayout, this);
        this.f36070LdHgwGPDjtfZsNJM = zzcfr.f31542jtfZsNJMlC;
        this.f36066ZsNJMlCixm = new zzbes(this.f36061VOXoBRSAa.getContext(), this.f36061VOXoBRSAa);
        frameLayout.setOnTouchListener(this);
        frameLayout.setOnClickListener(this);
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    private final synchronized void m34118RSAaYbLdHgwGP() {
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29579xc5994df8)).booleanValue() || this.f36059lCixm.m33984OXoBRSAaYbL() == 0) {
            return;
        }
        this.f36067OXoBRSAa = new GestureDetector(this.f36061VOXoBRSAa.getContext(), new zzdqw(this.f36059lCixm, this));
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    private final synchronized void m34119zyhKqkFVOX() {
        this.f36070LdHgwGPDjtfZsNJM.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzdqn
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f36057hKqkFVOX.m34120lCixm();
            }
        });
    }

    @Override // android.view.View.OnClickListener
    public final synchronized void onClick(View view) {
        zzdpo zzdpoVar = this.f36059lCixm;
        if (zzdpoVar == null || !zzdpoVar.m33965DjtfZsNJMl()) {
            return;
        }
        this.f36059lCixm.m33985JMlC();
        this.f36059lCixm.m33970Cixm(view, this.f36061VOXoBRSAa, mo34112YbLdHgwGPDjtfZsN(), mo34111puWeUzyhK(), false);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final synchronized void onGlobalLayout() {
        zzdpo zzdpoVar = this.f36059lCixm;
        if (zzdpoVar != null) {
            FrameLayout frameLayout = this.f36061VOXoBRSAa;
            zzdpoVar.m33962SAaYbLdH(frameLayout, mo34112YbLdHgwGPDjtfZsN(), mo34111puWeUzyhK(), zzdpo.m33942ixm(frameLayout));
        }
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final synchronized void onScrollChanged() {
        zzdpo zzdpoVar = this.f36059lCixm;
        if (zzdpoVar != null) {
            FrameLayout frameLayout = this.f36061VOXoBRSAa;
            zzdpoVar.m33962SAaYbLdH(frameLayout, mo34112YbLdHgwGPDjtfZsN(), mo34111puWeUzyhK(), zzdpo.m33942ixm(frameLayout));
        }
    }

    @Override // android.view.View.OnTouchListener
    public final synchronized boolean onTouch(View view, MotionEvent motionEvent) {
        zzdpo zzdpoVar = this.f36059lCixm;
        if (zzdpoVar != null) {
            zzdpoVar.m33979MlCixm(view, motionEvent, this.f36061VOXoBRSAa);
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29579xc5994df8)).booleanValue() && this.f36067OXoBRSAa != null && this.f36059lCixm.m33984OXoBRSAaYbL() != 0) {
                this.f36067OXoBRSAa.onTouchEvent(motionEvent);
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzdrq
    /* JADX INFO: renamed from: ᄩÍ㗮k㟭FᓛV㧻çὓO㫋ÕᣦØẾX㵢Þ㥪ö㖬ÒᦜäệoㅁBዮíᎲüẩÎ㳦Ô㞔ý㠲RẦS㶫AᮊÑṲaᯛêㆃã㧟æ */
    public final synchronized void mo34106kFVOXoBRSAa(String str, View view, boolean z) {
        if (!this.f36065eUzyhK) {
            if (view == null) {
                this.f36069EcrQTnpuWeUz.remove(str);
                return;
            }
            this.f36069EcrQTnpuWeUz.put(str, new WeakReference(view));
            if (!"1098".equals(str) && !"3011".equals(str)) {
                if (com.google.android.gms.ads.internal.util.zzbs.m27171zyhKqkFVOX(this.f36064zyhKqkFVO)) {
                    view.setOnTouchListener(this);
                }
                view.setClickable(true);
                view.setOnClickListener(this);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbmi
    /* JADX INFO: renamed from: ᇻu㩎W㕁õ㼬e㣜UႦÈទÉュÚ㵺z㿸ûㆀy㝢ÅⴱÃ㢹Ä㻙ïᐏÝ㶖h㳈ô㖐K㫜ÏῩÂᖿqᖔÍᬪkℵFᚎV */
    public final synchronized void mo26841uWeUzyhKqkFV(String str, IObjectWrapper iObjectWrapper) {
        mo34106kFVOXoBRSAa(str, (View) ObjectWrapper.m28859DjtfZsNJ(iObjectWrapper), true);
    }

    @Override // com.google.android.gms.internal.ads.zzdrq
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
    public final synchronized Map mo34107fZsNJMl() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzdrq
    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ */
    public final synchronized JSONObject mo34108EcrQTnpuWeU() {
        zzdpo zzdpoVar = this.f36059lCixm;
        if (zzdpoVar == null) {
            return null;
        }
        return zzdpoVar.m33976zyhK(this.f36061VOXoBRSAa, mo34112YbLdHgwGPDjtfZsN(), mo34111puWeUzyhK());
    }

    @Override // com.google.android.gms.internal.ads.zzdrq
    /* JADX INFO: renamed from: ᘣR㪪S㿽AᗗÑᶣa㿟êᆰãၕæᎉY㹺ÐὈbιÓ㕴L㾲dᕮH㳜ìᵓg㻆w㜴á㽵GᕯPⵎD㓦jႭÇ㴘t㲏â㵗ÛᘇfኌÁᚮàဓZᆎèሴÙ㩢s */
    public final /* synthetic */ View mo34109xa7fb02d5() {
        return this.f36061VOXoBRSAa;
    }

    @Override // com.google.android.gms.internal.ads.zzbmi
    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q */
    public final synchronized IObjectWrapper mo26842zyhKq(String str) {
        return ObjectWrapper.m28858xa7fb02d5(mo34116Cixm(str));
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public final /* synthetic */ void m34120lCixm() {
        if (this.f36071jtfZsNJMlC == null) {
            View view = new View(this.f36061VOXoBRSAa.getContext());
            this.f36071jtfZsNJMlC = view;
            view.setLayoutParams(new FrameLayout.LayoutParams(-1, 0));
        }
        if (this.f36061VOXoBRSAa != this.f36071jtfZsNJMlC.getParent()) {
            this.f36061VOXoBRSAa.addView(this.f36071jtfZsNJMlC);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbmi
    /* JADX INFO: renamed from: ℎb㽻ÓᣫLᦞdṧHᐿì㧹gᓥw㦼á㾿GⶥPᆼDᇅj㹃Çᢧt㻮âṶÛⱩfᆨÁᖮàἎZᶒèᄫÙ㧒s㹑NᠧJⴰÀᅷð㾉Mᝉéᘥúづl㽀þၯùᩎò */
    public final void mo26843x4ee7de3e(IObjectWrapper iObjectWrapper) {
        onTouch(this.f36061VOXoBRSAa, (MotionEvent) ObjectWrapper.m28859DjtfZsNJ(iObjectWrapper));
    }

    @Override // com.google.android.gms.internal.ads.zzdrq
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public final synchronized String mo34110qkFVOXoB() {
        return this.f36072hKqkFVOX;
    }

    /* JADX INFO: renamed from: ⅹÔ㟕ýᛑRᾷSᛰA㵨Ñ㖃aᘯê㤩ãᇛæᜂY㵄Ð, reason: contains not printable characters */
    public final synchronized void m34121RSAaY(String str) {
        DisplayMetrics displayMetrics;
        try {
            View frameLayout = new FrameLayout(this.f36062RSAaY.getContext());
            frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            Context context = this.f36062RSAaY.getContext();
            frameLayout.setClickable(false);
            frameLayout.setFocusable(false);
            if (!TextUtils.isEmpty(str)) {
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                Resources resources = context.getResources();
                if (resources != null && (displayMetrics = resources.getDisplayMetrics()) != null) {
                    try {
                        byte[] bArrDecode = Base64.decode(str, 0);
                        BitmapDrawable bitmapDrawable = new BitmapDrawable(BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length));
                        bitmapDrawable.setTargetDensity(displayMetrics.densityDpi);
                        Shader.TileMode tileMode = Shader.TileMode.REPEAT;
                        bitmapDrawable.setTileModeXY(tileMode, tileMode);
                        frameLayout.setBackground(bitmapDrawable);
                    } catch (IllegalArgumentException e) {
                        com.google.android.gms.ads.internal.util.client.zzo.m27059qkFVOXoBRSAaY("Encountered invalid base64 watermark.", e);
                    }
                }
            }
            this.f36062RSAaY.addView(frameLayout);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbmi
    /* JADX INFO: renamed from: ⱘx㯎m㮟Ë㠊ë㠢ㅻ㟡Ꮎᮃ㡙㚷㟉ᦍㆢ */
    public final synchronized void mo26844xm(IObjectWrapper iObjectWrapper) {
        if (this.f36065eUzyhK) {
            return;
        }
        Object objM28859DjtfZsNJ = ObjectWrapper.m28859DjtfZsNJ(iObjectWrapper);
        if (!(objM28859DjtfZsNJ instanceof zzdpo)) {
            int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Not an instance of native engine. This is most likely a transient error");
            return;
        }
        zzdpo zzdpoVar = this.f36059lCixm;
        if (zzdpoVar != null) {
            zzdpoVar.m33947(this);
        }
        m34119zyhKqkFVOX();
        zzdpo zzdpoVar2 = (zzdpo) objM28859DjtfZsNJ;
        this.f36059lCixm = zzdpoVar2;
        zzdpoVar2.m33943vIEcrQTnpuWeU(this);
        this.f36059lCixm.m33992hKqkFVOX(this.f36061VOXoBRSAa);
        this.f36059lCixm.m33973EcrQTnpuWeUz(this.f36062RSAaY);
        if (this.f36063XoBRSAaYbLdHgw) {
            this.f36059lCixm.m33954VOXoBRSAa().m33994EcrQTnpuWeUzy(this.f36068Cixm);
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29539bLdHgwGPDjtfZsNJM)).booleanValue() && !TextUtils.isEmpty(this.f36059lCixm.m33983xm())) {
            m34121RSAaY(this.f36059lCixm.m33983xm());
        }
        m34118RSAaYbLdHgwGP();
    }

    @Override // com.google.android.gms.internal.ads.zzbmi
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final synchronized void mo26845ixm() {
        try {
            if (this.f36065eUzyhK) {
                return;
            }
            zzdpo zzdpoVar = this.f36059lCixm;
            if (zzdpoVar != null) {
                zzdpoVar.m33947(this);
                this.f36059lCixm = null;
            }
            this.f36069EcrQTnpuWeUz.clear();
            this.f36061VOXoBRSAa.removeAllViews();
            this.f36062RSAaY.removeAllViews();
            this.f36069EcrQTnpuWeUz = null;
            this.f36061VOXoBRSAa = null;
            this.f36062RSAaY = null;
            this.f36071jtfZsNJMlC = null;
            this.f36066ZsNJMlCixm = null;
            this.f36065eUzyhK = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbmi
    /* JADX INFO: renamed from: ヹÆ㪦ªᾲºᄠEᤎcṹrⴲî㢟QㆈøⰰT㥧nᮗÌ〴p㮱uᔖWḙõ㴮e㣙UኦÈ㔢É㭲ÚᅕzᑬûᘼyድÅ㮽ÃዑÄⴟï㯴Ýᴛh㘬ôㄽK */
    public final synchronized void mo26846EcrQTnpuWeUzyhK(IObjectWrapper iObjectWrapper, int i) {
    }

    @Override // com.google.android.gms.internal.ads.zzdrq
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public final synchronized Map mo34111puWeUzyhK() {
        return this.f36069EcrQTnpuWeUz;
    }

    @Override // com.google.android.gms.internal.ads.zzdrq
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public final synchronized Map mo34112YbLdHgwGPDjtfZsN() {
        return this.f36069EcrQTnpuWeUz;
    }

    @Override // com.google.android.gms.internal.ads.zzdrq
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q */
    public final IObjectWrapper mo34113zyhKq() {
        return this.f36060EcrQTnpuWeU;
    }

    @Override // com.google.android.gms.internal.ads.zzdrq
    /* JADX INFO: renamed from: 㪞ÊㆍÜያÆჯª㔎ºᔤEᥤc㬑rᮋî㼍Q㯱øᚿTḠn㲬Ìⅹp㟕uᛑWᾷõᛰe㵨U㖃ÈᘯÉ㤩Úᇛzᜂû㵄y㴏Å */
    public final FrameLayout mo34114EcrQTnpuWeUzy() {
        return this.f36062RSAaY;
    }

    @Override // com.google.android.gms.internal.ads.zzdrq
    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L */
    public final synchronized JSONObject mo34115OXoBRSAaYbL() {
        zzdpo zzdpoVar = this.f36059lCixm;
        if (zzdpoVar == null) {
            return null;
        }
        return zzdpoVar.m33950Cixm(this.f36061VOXoBRSAa, mo34112YbLdHgwGPDjtfZsN(), mo34111puWeUzyhK());
    }

    @Override // com.google.android.gms.internal.ads.zzdrq
    /* JADX INFO: renamed from: 㬕þ㤬ùᜐòⅣÿ㜹C㿕µ㝣ñᒠå㺚iჴxᴂmḅËታë㓺㖶㜬㞆Ί㥷 */
    public final synchronized View mo34116Cixm(String str) {
        WeakReference weakReference;
        if (!this.f36065eUzyhK && (weakReference = (WeakReference) this.f36069EcrQTnpuWeUz.get(str)) != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzbmi
    /* JADX INFO: renamed from: 㱝Ô㯟ýᚋRㆆS㩙AᑃÑ㞴a㐂êⳋãᲑæ㴤Y㐻Ð㪂bㅠÓᄮLぼdⱅHᛏìጷgảwႎá㧺GⲧPᔞD㦈j㗘Ç㚦tᏊâ */
    public final synchronized void mo26847RSAaYbLdHgwGPDjt(zzbmb zzbmbVar) {
        if (!this.f36065eUzyhK) {
            this.f36063XoBRSAaYbLdHgw = true;
            this.f36068Cixm = zzbmbVar;
            zzdpo zzdpoVar = this.f36059lCixm;
            if (zzdpoVar != null) {
                zzdpoVar.m33954VOXoBRSAa().m33994EcrQTnpuWeUzy(zzbmbVar);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdrq
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public final zzbes mo34117oBRSAaY() {
        return this.f36066ZsNJMlCixm;
    }

    @Override // com.google.android.gms.internal.ads.zzbmi
    /* JADX INFO: renamed from: 㲡Ø㹱XᝫÞ㨒öᴏÒᝈä㣎oⰛB㬭íᕈüၮÎᡋÔ㗈ýሼR㺭S */
    public final synchronized void mo26848XoBRS(IObjectWrapper iObjectWrapper) {
        if (this.f36065eUzyhK) {
            return;
        }
        this.f36060EcrQTnpuWeU = iObjectWrapper;
    }

    @Override // com.google.android.gms.internal.ads.zzbmi
    /* JADX INFO: renamed from: 㲱Ú㿗z㹌ûᝧyᇳÅ㜪ÃᦧÄ㧁ï㤣Ý㹥h㑦ôᇟK㞵Ï㡒ÂἌq㝘ÍⲿkᑦFᴗV㡮çㅿOកÕ */
    public final synchronized void mo26849zyhKqkFVO(IObjectWrapper iObjectWrapper) {
        this.f36059lCixm.m33944RSAaYbLdHg((View) ObjectWrapper.m28859DjtfZsNJ(iObjectWrapper));
    }

    /* JADX INFO: renamed from: 㿭g㒺wᇨá㟛GჭP㧪DᣴjᤔÇウt㴳â㲶ÛᨩfᎥÁᰜà㐁Zᖝè㓓Ù㸱sይNẤJḾÀㆮð㦴Mṗéᩀúᔩlⵢþ, reason: contains not printable characters */
    public final FrameLayout m34122gwGPDjtfZsNJMl() {
        return this.f36061VOXoBRSAa;
    }
}
