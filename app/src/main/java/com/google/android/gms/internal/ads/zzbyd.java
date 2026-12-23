package com.google.android.gms.internal.ads;

import android.app.AlertDialog;
import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import android.webkit.URLUtil;
import com.google.android.gms.ads.impl.R;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbyd extends zzbyg {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final Context f31084RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Map f31085ixm;

    public zzbyd(zzcku zzckuVar, Map map) {
        super(zzckuVar, "storePicture");
        this.f31085ixm = map;
        this.f31084RSAaYb = zzckuVar.mo32494puWeUzyhK();
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final /* synthetic */ Context m31978lCixm() {
        return this.f31084RSAaYb;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final void m31979puWeUzyhK() {
        Context context = this.f31084RSAaYb;
        if (context == null) {
            m31991EcrQTnpuWeUzy("Activity context is not available");
            return;
        }
        com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
        if (!new zzbhx(context).m31336zyhKqkFVOX()) {
            m31991EcrQTnpuWeUzy("Feature is not supported by the device.");
            return;
        }
        String str = (String) this.f31085ixm.get("iurl");
        if (TextUtils.isEmpty(str)) {
            m31991EcrQTnpuWeUzy("Image url cannot be empty.");
            return;
        }
        if (!URLUtil.isValidUrl(str)) {
            m31991EcrQTnpuWeUzy("Invalid image url: ".concat(String.valueOf(str)));
            return;
        }
        String lastPathSegment = Uri.parse(str).getLastPathSegment();
        com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
        if (TextUtils.isEmpty(lastPathSegment) || !lastPathSegment.matches("([^\\s]+(\\.(?i)(jpg|png|gif|bmp|webp))$)")) {
            m31991EcrQTnpuWeUzy("Image type not recognized: ".concat(String.valueOf(lastPathSegment)));
            return;
        }
        Resources resourcesM32267lCixm = com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32267lCixm();
        com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
        AlertDialog.Builder builderM27305zyhKq = com.google.android.gms.ads.internal.util.zzs.m27305zyhKq(context);
        builderM27305zyhKq.setTitle(resourcesM32267lCixm != null ? resourcesM32267lCixm.getString(R.string.s1) : "Save image");
        builderM27305zyhKq.setMessage(resourcesM32267lCixm != null ? resourcesM32267lCixm.getString(R.string.s2) : "Allow Ad to store image in Picture gallery?");
        builderM27305zyhKq.setPositiveButton(resourcesM32267lCixm != null ? resourcesM32267lCixm.getString(R.string.s3) : "Accept", new zzbyb(this, str, lastPathSegment));
        builderM27305zyhKq.setNegativeButton(resourcesM32267lCixm != null ? resourcesM32267lCixm.getString(R.string.s4) : "Decline", new zzbyc(this));
        builderM27305zyhKq.create().show();
    }
}
