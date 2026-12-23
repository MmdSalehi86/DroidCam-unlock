package com.google.android.gms.ads.internal.util;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.PointF;
import android.net.Uri;
import android.os.Handler;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.WindowManager;
import com.google.android.gms.internal.ads.zzbiq;
import com.google.android.gms.internal.ads.zzcfr;
import com.google.android.gms.internal.ads.zzecn;
import com.google.android.gms.internal.ads.zzecr;
import com.google.android.gms.internal.ads.zzhcg;
import com.google.firebase.concurrent.kpcL.wOsbJFEvz;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public final class zzat {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzecr f24421EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public Runnable f24422DjtfZs;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public String f24423RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public PointF f24424fZsNJMl;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public PointF f24425lCixm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public String f24426ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public int f24427puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Context f24428zyhKqkFVOX;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public Handler f24429YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public String f24430jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public int f24431qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public String f24432oBRSAaY;

    public zzat(Context context) {
        this.f24431qkFVOXoBRSAaY = 0;
        this.f24422DjtfZs = new Runnable() { // from class: com.google.android.gms.ads.internal.util.zzas
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f24420hKqkFVOX.m27101qkFVOXoBRSAaY();
            }
        };
        this.f24428zyhKqkFVOX = context;
        this.f24427puWeUzyhK = ViewConfiguration.get(context).getScaledTouchSlop();
        com.google.android.gms.ads.internal.zzt.m27401sNJMlCixm().m27161zyhKqkFVOX();
        this.f24429YbLdHgwGPDjtfZsN = com.google.android.gms.ads.internal.zzt.m27401sNJMlCixm().m27160EcrQTnpuWeUzy();
        this.f24421EcrQTnpuWeUzy = com.google.android.gms.ads.internal.zzt.m27402DjtfZsNJMl().m27106EcrQTnpuWeUzy();
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public static final int m27084lCixm(List list, String str, boolean z) {
        if (!z) {
            return -1;
        }
        list.add(str);
        return list.size() - 1;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(100);
        sb.append("{Dialog: ");
        sb.append(this.f24426ixm);
        sb.append(",DebugSignal: ");
        sb.append(this.f24430jtfZsNJMlC);
        sb.append(",AFMA Version: ");
        sb.append(this.f24432oBRSAaY);
        sb.append(",Ad Unit ID: ");
        sb.append(this.f24423RSAaYb);
        sb.append("}");
        return sb.toString();
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m27085EcrQTnpuWeUzy() {
        try {
            Context context = this.f24428zyhKqkFVOX;
            if (!(context instanceof Activity)) {
                int i = zze.f24516EcrQTnpuWeUzy;
                com.google.android.gms.ads.internal.util.client.zzo.m27060oBRSAaY("Can not create dialog without Activity Context");
                return;
            }
            String str = "Creative preview (enabled)";
            if (true == TextUtils.isEmpty(com.google.android.gms.ads.internal.zzt.m27402DjtfZsNJMl().m27111lCixm())) {
                str = "Creative preview";
            }
            String str2 = true != com.google.android.gms.ads.internal.zzt.m27402DjtfZsNJMl().m27112qkFVOXoB() ? "Troubleshooting" : "Troubleshooting (enabled)";
            ArrayList arrayList = new ArrayList();
            final int iM27084lCixm = m27084lCixm(arrayList, "Ad information", true);
            final int iM27084lCixm2 = m27084lCixm(arrayList, str, true);
            final int iM27084lCixm3 = m27084lCixm(arrayList, str2, true);
            boolean zBooleanValue = ((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30038hKqkFVOX)).booleanValue();
            final int iM27084lCixm4 = m27084lCixm(arrayList, "Open ad inspector", zBooleanValue);
            final int iM27084lCixm5 = m27084lCixm(arrayList, "Ad inspector settings", zBooleanValue);
            com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
            AlertDialog.Builder builderM27305zyhKq = zzs.m27305zyhKq(context);
            builderM27305zyhKq.setTitle("Select a debug mode").setItems((CharSequence[]) arrayList.toArray(new String[0]), new DialogInterface.OnClickListener() { // from class: com.google.android.gms.ads.internal.util.zzad
                @Override // android.content.DialogInterface.OnClickListener
                public final /* synthetic */ void onClick(DialogInterface dialogInterface, int i2) {
                    this.f24398hKqkFVOX.m27096puWeUzyhK(iM27084lCixm, iM27084lCixm2, iM27084lCixm3, iM27084lCixm4, iM27084lCixm5, dialogInterface, i2);
                }
            });
            builderM27305zyhKq.create().show();
        } catch (WindowManager.BadTokenException e) {
            zze.m27207DjtfZs("", e);
        }
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final /* synthetic */ void m27086DjtfZs() {
        com.google.android.gms.ads.internal.zzt.m27402DjtfZsNJMl().m27113ixm(this.f24428zyhKqkFVOX);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m27087RSAaYb(String str) {
        this.f24432oBRSAaY = str;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final /* synthetic */ void m27088fZsNJMl(String str, DialogInterface dialogInterface, int i) {
        com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
        zzs.m27315hKqkFVOX(this.f24428zyhKqkFVOX, Intent.createChooser(new Intent("android.intent.action.SEND").setType("text/plain").putExtra("android.intent.extra.TEXT", str), "Share via"));
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final /* synthetic */ void m27089EcrQTnpuWeU() {
        zzax zzaxVarM27402DjtfZsNJMl = com.google.android.gms.ads.internal.zzt.m27402DjtfZsNJMl();
        String str = this.f24423RSAaYb;
        String str2 = this.f24432oBRSAaY;
        String str3 = this.f24430jtfZsNJMlC;
        boolean zM27112qkFVOXoB = zzaxVarM27402DjtfZsNJMl.m27112qkFVOXoB();
        Context context = this.f24428zyhKqkFVOX;
        zzaxVarM27402DjtfZsNJMl.m27107DjtfZs(zzaxVarM27402DjtfZsNJMl.m27120oBRSAaY(context, str, str2));
        if (!zzaxVarM27402DjtfZsNJMl.m27112qkFVOXoB()) {
            zzaxVarM27402DjtfZsNJMl.m27118jtfZsNJMlC(context, str, str2);
            return;
        }
        if (!zM27112qkFVOXoB && !TextUtils.isEmpty(str3)) {
            zzaxVarM27402DjtfZsNJMl.m27114puWeUzyhK(context, str2, str3, str);
        }
        int i = zze.f24516EcrQTnpuWeUzy;
        com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("Device is linked for debug signals.");
        zzaxVarM27402DjtfZsNJMl.m27117zyhKq(context, "The device is successfully linked for troubleshooting.", false, true);
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final /* synthetic */ void m27090lCixm(AtomicInteger atomicInteger, int i, int i2, int i3, DialogInterface dialogInterface, int i4) {
        if (atomicInteger.get() != i) {
            if (atomicInteger.get() == i2) {
                this.f24421EcrQTnpuWeUzy.m34606jtfZsNJMlC(zzecn.SHAKE);
            } else if (atomicInteger.get() == i3) {
                this.f24421EcrQTnpuWeUzy.m34606jtfZsNJMlC(zzecn.FLICK);
            } else {
                this.f24421EcrQTnpuWeUzy.m34606jtfZsNJMlC(zzecn.NONE);
            }
        }
        m27085EcrQTnpuWeUzy();
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final boolean m27091DjtfZsNJMl(float f, float f2, float f3, float f4) {
        return Math.abs(this.f24425lCixm.x - f) < ((float) this.f24427puWeUzyhK) && Math.abs(this.f24425lCixm.y - f2) < ((float) this.f24427puWeUzyhK) && Math.abs(this.f24424fZsNJMl.x - f3) < ((float) this.f24427puWeUzyhK) && Math.abs(this.f24424fZsNJMl.y - f4) < ((float) this.f24427puWeUzyhK);
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final /* synthetic */ void m27093qkFVOXoB(zzhcg zzhcgVar) {
        zzax zzaxVarM27402DjtfZsNJMl = com.google.android.gms.ads.internal.zzt.m27402DjtfZsNJMl();
        Context context = this.f24428zyhKqkFVOX;
        if (zzaxVarM27402DjtfZsNJMl.m27120oBRSAaY(context, this.f24423RSAaYb, this.f24432oBRSAaY)) {
            zzhcgVar.execute(new Runnable() { // from class: com.google.android.gms.ads.internal.util.zzah
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f24402hKqkFVOX.m27103zyhKqkFVOX();
                }
            });
        } else {
            com.google.android.gms.ads.internal.zzt.m27402DjtfZsNJMl().m27118jtfZsNJMlC(context, this.f24423RSAaYb, this.f24432oBRSAaY);
        }
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final void m27094ixm(Context context) {
        final int i;
        ArrayList arrayList = new ArrayList();
        int iM27084lCixm = m27084lCixm(arrayList, "None", true);
        final int iM27084lCixm2 = m27084lCixm(arrayList, "Shake", true);
        final int iM27084lCixm3 = m27084lCixm(arrayList, "Flick", true);
        int iOrdinal = this.f24421EcrQTnpuWeUzy.m34608qkFVOXoBRSAaY().ordinal();
        if (iOrdinal != 1) {
            i = iOrdinal != 2 ? iM27084lCixm : iM27084lCixm3;
        } else {
            i = iM27084lCixm2;
        }
        com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
        AlertDialog.Builder builderM27305zyhKq = zzs.m27305zyhKq(context);
        final AtomicInteger atomicInteger = new AtomicInteger(i);
        builderM27305zyhKq.setTitle("Setup gesture");
        builderM27305zyhKq.setSingleChoiceItems((CharSequence[]) arrayList.toArray(new String[0]), i, new DialogInterface.OnClickListener() { // from class: com.google.android.gms.ads.internal.util.zzaj
            @Override // android.content.DialogInterface.OnClickListener
            public final /* synthetic */ void onClick(DialogInterface dialogInterface, int i2) {
                atomicInteger.set(i2);
            }
        });
        builderM27305zyhKq.setNegativeButton("Dismiss", new DialogInterface.OnClickListener() { // from class: com.google.android.gms.ads.internal.util.zzak
            @Override // android.content.DialogInterface.OnClickListener
            public final /* synthetic */ void onClick(DialogInterface dialogInterface, int i2) {
                this.f24405hKqkFVOX.m27085EcrQTnpuWeUzy();
            }
        });
        builderM27305zyhKq.setPositiveButton("Save", new DialogInterface.OnClickListener() { // from class: com.google.android.gms.ads.internal.util.zzal
            @Override // android.content.DialogInterface.OnClickListener
            public final /* synthetic */ void onClick(DialogInterface dialogInterface, int i2) {
                this.f24410hKqkFVOX.m27090lCixm(atomicInteger, i, iM27084lCixm2, iM27084lCixm3, dialogInterface, i2);
            }
        });
        builderM27305zyhKq.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.google.android.gms.ads.internal.util.zzam
            @Override // android.content.DialogInterface.OnCancelListener
            public final /* synthetic */ void onCancel(DialogInterface dialogInterface) {
                this.f24411hKqkFVOX.m27085EcrQTnpuWeUzy();
            }
        });
        builderM27305zyhKq.create().show();
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m27095ixm(String str) {
        this.f24423RSAaYb = str;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final /* synthetic */ void m27096puWeUzyhK(int i, int i2, int i3, int i4, int i5, DialogInterface dialogInterface, int i6) {
        if (i6 != i) {
            if (i6 == i2) {
                int i7 = zze.f24516EcrQTnpuWeUzy;
                com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("Debug mode [Creative Preview] selected.");
                zzcfr.f31541zyhKqkFVOX.execute(new Runnable() { // from class: com.google.android.gms.ads.internal.util.zzaf
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        this.f24400hKqkFVOX.m27092RSAaYbLdHgwGP();
                    }
                });
                return;
            }
            if (i6 == i3) {
                int i8 = zze.f24516EcrQTnpuWeUzy;
                com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("Debug mode [Troubleshooting] selected.");
                zzcfr.f31541zyhKqkFVOX.execute(new Runnable() { // from class: com.google.android.gms.ads.internal.util.zzag
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        this.f24401hKqkFVOX.m27089EcrQTnpuWeU();
                    }
                });
                return;
            }
            if (i6 == i4) {
                zzecr zzecrVar = this.f24421EcrQTnpuWeUzy;
                final zzhcg zzhcgVar = zzcfr.f31542jtfZsNJMlC;
                zzhcg zzhcgVar2 = zzcfr.f31541zyhKqkFVOX;
                if (zzecrVar.m34598ixm()) {
                    zzhcgVar.execute(new Runnable() { // from class: com.google.android.gms.ads.internal.util.zzaq
                        @Override // java.lang.Runnable
                        public final /* synthetic */ void run() {
                            this.f24417hKqkFVOX.m27086DjtfZs();
                        }
                    });
                    return;
                } else {
                    zzhcgVar2.execute(new Runnable() { // from class: com.google.android.gms.ads.internal.util.zzap
                        @Override // java.lang.Runnable
                        public final /* synthetic */ void run() {
                            this.f24416hKqkFVOX.m27098YbLdHgwGPDjtfZsN(zzhcgVar);
                        }
                    });
                    return;
                }
            }
            if (i6 == i5) {
                zzecr zzecrVar2 = this.f24421EcrQTnpuWeUzy;
                final zzhcg zzhcgVar3 = zzcfr.f31542jtfZsNJMlC;
                zzhcg zzhcgVar4 = zzcfr.f31541zyhKqkFVOX;
                if (zzecrVar2.m34598ixm()) {
                    zzhcgVar3.execute(new Runnable() { // from class: com.google.android.gms.ads.internal.util.zzae
                        @Override // java.lang.Runnable
                        public final /* synthetic */ void run() {
                            this.f24399hKqkFVOX.m27099zyhKq();
                        }
                    });
                    return;
                } else {
                    zzhcgVar4.execute(new Runnable() { // from class: com.google.android.gms.ads.internal.util.zzar
                        @Override // java.lang.Runnable
                        public final /* synthetic */ void run() {
                            this.f24419hKqkFVOX.m27093qkFVOXoB(zzhcgVar3);
                        }
                    });
                    return;
                }
            }
            return;
        }
        Context context = this.f24428zyhKqkFVOX;
        if (!(context instanceof Activity)) {
            int i9 = zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27060oBRSAaY("Can not create dialog without Activity Context");
            return;
        }
        String str = this.f24426ixm;
        final String str2 = "No debug information";
        if (!TextUtils.isEmpty(str)) {
            Uri uriBuild = new Uri.Builder().encodedQuery(str.replaceAll("\\+", "%20")).build();
            StringBuilder sb = new StringBuilder();
            com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
            Map mapM27294ixm = zzs.m27294ixm(uriBuild);
            for (String str3 : mapM27294ixm.keySet()) {
                sb.append(str3);
                sb.append(" = ");
                sb.append((String) mapM27294ixm.get(str3));
                sb.append("\n\n");
            }
            String strTrim = sb.toString().trim();
            if (!TextUtils.isEmpty(strTrim)) {
                str2 = strTrim;
            }
        }
        com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
        AlertDialog.Builder builderM27305zyhKq = zzs.m27305zyhKq(context);
        builderM27305zyhKq.setMessage(str2);
        builderM27305zyhKq.setTitle("Ad Information");
        builderM27305zyhKq.setPositiveButton("Share", new DialogInterface.OnClickListener() { // from class: com.google.android.gms.ads.internal.util.zzan
            @Override // android.content.DialogInterface.OnClickListener
            public final /* synthetic */ void onClick(DialogInterface dialogInterface2, int i10) {
                this.f24413hKqkFVOX.m27088fZsNJMl(str2, dialogInterface2, i10);
            }
        });
        builderM27305zyhKq.setNegativeButton("Close", new DialogInterface.OnClickListener() { // from class: com.google.android.gms.ads.internal.util.zzao
            @Override // android.content.DialogInterface.OnClickListener
            public final /* synthetic */ void onClick(DialogInterface dialogInterface2, int i10) {
            }
        });
        builderM27305zyhKq.create().show();
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m27097zyhKqkFVOX(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        int historySize = motionEvent.getHistorySize();
        int pointerCount = motionEvent.getPointerCount();
        if (actionMasked == 0) {
            this.f24431qkFVOXoBRSAaY = 0;
            this.f24425lCixm = new PointF(motionEvent.getX(0), motionEvent.getY(0));
            return;
        }
        int i = this.f24431qkFVOXoBRSAaY;
        if (i == -1) {
            return;
        }
        if (i == 0) {
            if (actionMasked == 5) {
                this.f24431qkFVOXoBRSAaY = 5;
                this.f24424fZsNJMl = new PointF(motionEvent.getX(1), motionEvent.getY(1));
                this.f24429YbLdHgwGPDjtfZsN.postDelayed(this.f24422DjtfZs, ((Long) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30169x9615f975)).longValue());
                return;
            }
            return;
        }
        if (i == 5) {
            if (pointerCount == 2) {
                if (actionMasked != 2) {
                    return;
                }
                boolean z = false;
                for (int i2 = 0; i2 < historySize; i2++) {
                    z |= !m27091DjtfZsNJMl(motionEvent.getHistoricalX(0, i2), motionEvent.getHistoricalY(0, i2), motionEvent.getHistoricalX(1, i2), motionEvent.getHistoricalY(1, i2));
                }
                if (m27091DjtfZsNJMl(motionEvent.getX(), motionEvent.getY(), motionEvent.getX(1), motionEvent.getY(1)) && !z) {
                    return;
                }
            }
            this.f24431qkFVOXoBRSAaY = -1;
            this.f24429YbLdHgwGPDjtfZsN.removeCallbacks(this.f24422DjtfZs);
        }
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final /* synthetic */ void m27098YbLdHgwGPDjtfZsN(zzhcg zzhcgVar) {
        zzax zzaxVarM27402DjtfZsNJMl = com.google.android.gms.ads.internal.zzt.m27402DjtfZsNJMl();
        Context context = this.f24428zyhKqkFVOX;
        if (zzaxVarM27402DjtfZsNJMl.m27120oBRSAaY(context, this.f24423RSAaYb, this.f24432oBRSAaY)) {
            zzhcgVar.execute(new Runnable() { // from class: com.google.android.gms.ads.internal.util.zzai
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f24403hKqkFVOX.m27102OXoBRSAaYbL();
                }
            });
        } else {
            com.google.android.gms.ads.internal.zzt.m27402DjtfZsNJMl().m27118jtfZsNJMlC(context, this.f24423RSAaYb, this.f24432oBRSAaY);
        }
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final /* synthetic */ void m27099zyhKq() {
        m27094ixm(this.f24428zyhKqkFVOX);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final void m27100jtfZsNJMlC(String str) {
        this.f24430jtfZsNJMlC = str;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final /* synthetic */ void m27101qkFVOXoBRSAaY() {
        this.f24431qkFVOXoBRSAaY = 4;
        m27085EcrQTnpuWeUzy();
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final /* synthetic */ void m27102OXoBRSAaYbL() {
        com.google.android.gms.ads.internal.zzt.m27402DjtfZsNJMl().m27113ixm(this.f24428zyhKqkFVOX);
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final /* synthetic */ void m27103zyhKqkFVOX() {
        m27094ixm(this.f24428zyhKqkFVOX);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void m27104oBRSAaY(String str) {
        this.f24426ixm = str;
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final /* synthetic */ void m27092RSAaYbLdHgwGP() {
        zzax zzaxVarM27402DjtfZsNJMl = com.google.android.gms.ads.internal.zzt.m27402DjtfZsNJMl();
        Context context = this.f24428zyhKqkFVOX;
        String str = this.f24423RSAaYb;
        String str2 = this.f24432oBRSAaY;
        if (!zzaxVarM27402DjtfZsNJMl.m27108RSAaYb(context, str, str2)) {
            zzaxVarM27402DjtfZsNJMl.m27117zyhKq(context, "In-app preview failed to load because of a system error. Please try again later.", true, true);
            return;
        }
        String str3 = zzaxVarM27402DjtfZsNJMl.f24444jtfZsNJMlC;
        if ("2".equals(str3)) {
            int i = zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("Creative is not pushed for this device.");
            zzaxVarM27402DjtfZsNJMl.m27117zyhKq(context, "There was no creative pushed from DFP to the device.", false, false);
        } else if (wOsbJFEvz.wBk.equals(str3)) {
            int i2 = zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("The app is not linked for creative preview.");
            zzaxVarM27402DjtfZsNJMl.m27118jtfZsNJMlC(context, str, str2);
        } else if ("0".equals(str3)) {
            int i3 = zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("Device is linked for in app preview.");
            zzaxVarM27402DjtfZsNJMl.m27117zyhKq(context, "The device is successfully linked for creative preview.", false, true);
        }
    }

    public zzat(Context context, String str) {
        this(context);
        this.f24426ixm = str;
    }
}
