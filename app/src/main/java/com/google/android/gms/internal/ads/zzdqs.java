package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.RemoteException;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdqs {

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static final ImageView.ScaleType f36079YbLdHgwGPDjtfZsN = ImageView.ScaleType.CENTER_INSIDE;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzfky f36080EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzdpt f36081RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final zzdpq f36082fZsNJMl;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final zzblt f36083lCixm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzdpy f36084ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final Executor f36085puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final com.google.android.gms.ads.internal.util.zzg f36086zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final zzdro f36087jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final Executor f36088qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final zzdrg f36089oBRSAaY;

    public zzdqs(com.google.android.gms.ads.internal.util.zzg zzgVar, zzfky zzfkyVar, zzdpy zzdpyVar, zzdpt zzdptVar, zzdrg zzdrgVar, zzdro zzdroVar, Executor executor, Executor executor2, zzdpq zzdpqVar) {
        this.f36086zyhKqkFVOX = zzgVar;
        this.f36080EcrQTnpuWeUzy = zzfkyVar;
        this.f36083lCixm = zzfkyVar.f39442fZsNJMl;
        this.f36084ixm = zzdpyVar;
        this.f36081RSAaYb = zzdptVar;
        this.f36089oBRSAaY = zzdrgVar;
        this.f36087jtfZsNJMlC = zzdroVar;
        this.f36088qkFVOXoBRSAaY = executor;
        this.f36085puWeUzyhK = executor2;
        this.f36082fZsNJMl = zzdpqVar;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static void m34123puWeUzyhK(RelativeLayout.LayoutParams layoutParams, int i) {
        if (i == 0) {
            layoutParams.addRule(10);
            layoutParams.addRule(9);
        } else if (i == 2) {
            layoutParams.addRule(12);
            layoutParams.addRule(11);
        } else if (i != 3) {
            layoutParams.addRule(10);
            layoutParams.addRule(11);
        } else {
            layoutParams.addRule(12);
            layoutParams.addRule(9);
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m34124EcrQTnpuWeUzy(zzdrq zzdrqVar) {
        zzdrg zzdrgVar;
        if (zzdrqVar == null || (zzdrgVar = this.f36089oBRSAaY) == null || zzdrqVar.mo34114EcrQTnpuWeUzy() == null || !this.f36084ixm.mo34062EcrQTnpuWeUzy()) {
            return;
        }
        try {
            zzdrqVar.mo34114EcrQTnpuWeUzy().addView(zzdrgVar.m34147zyhKqkFVOX());
        } catch (zzclj e) {
            com.google.android.gms.ads.internal.util.zze.m27207DjtfZs("web view can not be obtained", e);
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final boolean m34125RSAaYb(ViewGroup viewGroup) {
        return m34126lCixm(viewGroup, true);
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final boolean m34126lCixm(ViewGroup viewGroup, boolean z) {
        View viewM34014fZsNJMl = z ? this.f36081RSAaYb.m34014fZsNJMl() : this.f36081RSAaYb.m34042YbLdHgwGPDjtfZsN();
        if (viewM34014fZsNJMl == null) {
            return false;
        }
        viewGroup.removeAllViews();
        if (viewM34014fZsNJMl.getParent() instanceof ViewGroup) {
            ((ViewGroup) viewM34014fZsNJMl.getParent()).removeView(viewM34014fZsNJMl);
        }
        viewGroup.addView(viewM34014fZsNJMl, ((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29636fZsNJMlCixm)).booleanValue() ? new FrameLayout.LayoutParams(-1, -1, 17) : new FrameLayout.LayoutParams(-2, -2, 17));
        return true;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m34127ixm(zzdrq zzdrqVar) {
        if (zzdrqVar == null) {
            return;
        }
        Context context = zzdrqVar.mo34109xa7fb02d5().getContext();
        if (com.google.android.gms.ads.internal.util.zzbs.m27167lCixm(context, this.f36084ixm.f36023zyhKqkFVOX)) {
            if (!(context instanceof Activity)) {
                int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("Activity context is needed for policy validator.");
                return;
            }
            zzdro zzdroVar = this.f36087jtfZsNJMlC;
            if (zzdroVar == null || zzdrqVar.mo34114EcrQTnpuWeUzy() == null) {
                return;
            }
            try {
                WindowManager windowManager = (WindowManager) context.getSystemService("window");
                windowManager.addView(zzdroVar.m34155zyhKqkFVOX(zzdrqVar.mo34114EcrQTnpuWeUzy(), windowManager), com.google.android.gms.ads.internal.util.zzbs.m27172YbLdHgwGPDjtfZsN());
            } catch (zzclj e) {
                com.google.android.gms.ads.internal.util.zze.m27207DjtfZs("web view can not be obtained", e);
            }
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m34128zyhKqkFVOX(final zzdrq zzdrqVar) {
        this.f36088qkFVOXoBRSAaY.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzdqr
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f36078hKqkFVOX.m34129jtfZsNJMlC(zzdrqVar);
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:80:0x018f  */
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final /* synthetic */ void m34129jtfZsNJMlC(zzdrq zzdrqVar) {
        ViewGroup viewGroup;
        View viewM34040zyhKqkFVOX;
        final ViewGroup viewGroup2;
        zzbmb zzbmbVarM33995zyhKqkFVOX;
        Drawable drawable;
        zzdpy zzdpyVar = this.f36084ixm;
        if (!zzdpyVar.mo34068oBRSAaY() && !zzdpyVar.mo34064ixm()) {
            viewGroup = null;
            break;
        }
        String[] strArr = {"1098", "3011"};
        int i = 0;
        while (true) {
            if (i >= 2) {
                viewGroup = null;
                break;
            }
            View viewMo34116Cixm = zzdrqVar.mo34116Cixm(strArr[i]);
            if (viewMo34116Cixm instanceof ViewGroup) {
                viewGroup = (ViewGroup) viewMo34116Cixm;
                break;
            }
            i++;
        }
        Context context = zzdrqVar.mo34109xa7fb02d5().getContext();
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        zzdpt zzdptVar = this.f36081RSAaYb;
        if (zzdptVar.m34040zyhKqkFVOX() != null) {
            viewM34040zyhKqkFVOX = zzdptVar.m34040zyhKqkFVOX();
            zzblt zzbltVar = this.f36083lCixm;
            if (zzbltVar != null && viewGroup == null) {
                m34123puWeUzyhK(layoutParams, zzbltVar.f30672LdHgwGPDjtfZsNJM);
                viewM34040zyhKqkFVOX.setLayoutParams(layoutParams);
                viewGroup = null;
            }
        } else if (zzdptVar.m34060jtfZsNJMl() instanceof zzblm) {
            zzblm zzblmVar = (zzblm) zzdptVar.m34060jtfZsNJMl();
            if (viewGroup == null) {
                m34123puWeUzyhK(layoutParams, zzblmVar.m31494YbLdHgwGPDjtfZsN());
                viewGroup = null;
            }
            View zzblnVar = new zzbln(context, zzblmVar, layoutParams);
            zzblnVar.setContentDescription((CharSequence) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30276xa869d141));
            viewM34040zyhKqkFVOX = zzblnVar;
        } else {
            viewM34040zyhKqkFVOX = null;
        }
        if (viewM34040zyhKqkFVOX != null) {
            if (viewM34040zyhKqkFVOX.getParent() instanceof ViewGroup) {
                ((ViewGroup) viewM34040zyhKqkFVOX.getParent()).removeView(viewM34040zyhKqkFVOX);
            }
            if (viewGroup != null) {
                viewGroup.removeAllViews();
                viewGroup.addView(viewM34040zyhKqkFVOX);
            } else {
                com.google.android.gms.ads.formats.zza zzaVar = new com.google.android.gms.ads.formats.zza(zzdrqVar.mo34109xa7fb02d5().getContext());
                zzaVar.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                zzaVar.addView(viewM34040zyhKqkFVOX);
                FrameLayout frameLayoutMo34114EcrQTnpuWeUzy = zzdrqVar.mo34114EcrQTnpuWeUzy();
                if (frameLayoutMo34114EcrQTnpuWeUzy != null) {
                    frameLayoutMo34114EcrQTnpuWeUzy.addView(zzaVar);
                }
            }
            zzdrqVar.mo34106kFVOXoBRSAa(zzdrqVar.mo34110qkFVOXoB(), viewM34040zyhKqkFVOX, true);
        }
        zzgwm zzgwmVar = zzdqo.f36058YbLdHgw;
        int size = zzgwmVar.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                viewGroup2 = null;
                break;
            }
            View viewMo34116Cixm2 = zzdrqVar.mo34116Cixm((String) zzgwmVar.get(i2));
            i2++;
            if (viewMo34116Cixm2 instanceof ViewGroup) {
                viewGroup2 = (ViewGroup) viewMo34116Cixm2;
                break;
            }
        }
        this.f36085puWeUzyhK.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzdqq
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f36076hKqkFVOX.m34130qkFVOXoBRSAaY(viewGroup2);
            }
        });
        if (viewGroup2 == null) {
            return;
        }
        if (m34126lCixm(viewGroup2, true)) {
            if (zzdptVar.m34035ixm() != null) {
                zzdptVar.m34035ixm().mo32687AaYbLdH(new zzdqp(zzdrqVar, viewGroup2));
                return;
            }
            return;
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29610Cixm)).booleanValue() && m34126lCixm(viewGroup2, false)) {
            if (zzdptVar.m34025lCixm() != null) {
                zzdptVar.m34025lCixm().mo32687AaYbLdH(new zzdqp(zzdrqVar, viewGroup2));
                return;
            }
            return;
        }
        viewGroup2.removeAllViews();
        View viewMo34109xa7fb02d5 = zzdrqVar.mo34109xa7fb02d5();
        Context context2 = viewMo34109xa7fb02d5 != null ? viewMo34109xa7fb02d5.getContext() : null;
        if (context2 == null || (zzbmbVarM33995zyhKqkFVOX = this.f36082fZsNJMl.m33995zyhKqkFVOX()) == null) {
            return;
        }
        try {
            IObjectWrapper iObjectWrapperMo31510oBRSAaY = zzbmbVarM33995zyhKqkFVOX.mo31510oBRSAaY();
            if (iObjectWrapperMo31510oBRSAaY == null || (drawable = (Drawable) ObjectWrapper.m28859DjtfZsNJ(iObjectWrapperMo31510oBRSAaY)) == null) {
                return;
            }
            ImageView imageView = new ImageView(context2);
            imageView.setImageDrawable(drawable);
            IObjectWrapper iObjectWrapperMo34113zyhKq = zzdrqVar.mo34113zyhKq();
            if (iObjectWrapperMo34113zyhKq == null) {
                imageView.setScaleType(f36079YbLdHgwGPDjtfZsN);
            } else if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30208fZsNJMl)).booleanValue()) {
                imageView.setScaleType((ImageView.ScaleType) ObjectWrapper.m28859DjtfZsNJ(iObjectWrapperMo34113zyhKq));
            } else {
                imageView.setScaleType(f36079YbLdHgwGPDjtfZsN);
            }
            imageView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            viewGroup2.addView(imageView);
        } catch (RemoteException unused) {
            int i3 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Could not get main image drawable");
        }
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final /* synthetic */ void m34130qkFVOXoBRSAaY(ViewGroup viewGroup) {
        zzdpt zzdptVar = this.f36081RSAaYb;
        if (zzdptVar.m34014fZsNJMl() != null) {
            boolean z = viewGroup != null;
            if (zzdptVar.m34011EcrQTnpuW() == 2 || zzdptVar.m34011EcrQTnpuW() == 1) {
                this.f36086zyhKqkFVOX.mo27242EcrQTnpuWeUzy(this.f36080EcrQTnpuWeUzy.f39459qkFVOXoBRSAaY, String.valueOf(zzdptVar.m34011EcrQTnpuW()), z);
            } else if (zzdptVar.m34011EcrQTnpuW() == 6) {
                com.google.android.gms.ads.internal.util.zzg zzgVar = this.f36086zyhKqkFVOX;
                String str = this.f36080EcrQTnpuWeUzy.f39459qkFVOXoBRSAaY;
                zzgVar.mo27242EcrQTnpuWeUzy(str, "2", z);
                zzgVar.mo27242EcrQTnpuWeUzy(str, "1", z);
            }
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final boolean m34131oBRSAaY(ViewGroup viewGroup) {
        return m34126lCixm(viewGroup, false);
    }
}
