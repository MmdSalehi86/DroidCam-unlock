package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.RoundedCorner;
import android.view.WindowInsets;
import androidx.core.graphics.Insets;
import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;

/* JADX INFO: loaded from: classes2.dex */
public final class zzeuv implements zzfck {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzfky f38349EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzcfd f38350RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Context f38351ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzfck f38352zyhKqkFVOX;

    public zzeuv(zzewy zzewyVar, zzfky zzfkyVar, Context context, zzcfd zzcfdVar) {
        this.f38352zyhKqkFVOX = zzewyVar;
        this.f38349EcrQTnpuWeUzy = zzfkyVar;
        this.f38351ixm = context;
        this.f38350RSAaYb = zzcfdVar;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final int m35236RSAaYb(WindowInsets windowInsets, int i) {
        RoundedCorner roundedCorner = windowInsets.getRoundedCorner(i);
        if (roundedCorner != null) {
            return roundedCorner.getRadius();
        }
        return 0;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static final Insets m35237jtfZsNJMlC(Insets insets, float f) {
        return f == 0.0f ? Insets.f4906oBRSAaY : Insets.m4239EcrQTnpuWeUzy((int) Math.ceil(insets.f4910zyhKqkFVOX / f), (int) Math.ceil(insets.f4907EcrQTnpuWeUzy / f), (int) Math.ceil(insets.f4909ixm / f), (int) Math.ceil(insets.f4908RSAaYb / f));
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static final int m35238oBRSAaY(int i, float f) {
        if (f == 0.0f) {
            return 0;
        }
        return (int) Math.ceil(i / f);
    }

    @Override // com.google.android.gms.internal.ads.zzfck
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final int mo35223EcrQTnpuWeUzy() {
        return 7;
    }

    @Override // com.google.android.gms.internal.ads.zzfck
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final InterfaceFutureC0647g3 mo35224zyhKqkFVOX() {
        return zzhbw.m37808YbLdHgwGPDjtfZsN(this.f38352zyhKqkFVOX.mo35224zyhKqkFVOX(), new zzgta() { // from class: com.google.android.gms.internal.ads.zzeuu
            @Override // com.google.android.gms.internal.ads.zzgta
            public final /* synthetic */ Object apply(Object obj) {
                return this.f38348zyhKqkFVOX.m35239ixm((zzfct) obj);
            }
        }, zzcfr.f31540puWeUzyhK);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r3v1 com.google.android.gms.internal.ads.zzeuw, still in use, count: 4, list:
          (r3v1 com.google.android.gms.internal.ads.zzeuw) from 0x02da: MOVE (r19v0 com.google.android.gms.internal.ads.zzeuw) = (r3v1 com.google.android.gms.internal.ads.zzeuw) (LINE:731)
          (r3v1 com.google.android.gms.internal.ads.zzeuw) from 0x01a6: MOVE (r19v4 com.google.android.gms.internal.ads.zzeuw) = (r3v1 com.google.android.gms.internal.ads.zzeuw) (LINE:423)
          (r3v1 com.google.android.gms.internal.ads.zzeuw) from 0x01cf: MOVE (r19v5 com.google.android.gms.internal.ads.zzeuw) = (r3v1 com.google.android.gms.internal.ads.zzeuw) (LINE:464)
          (r3v1 com.google.android.gms.internal.ads.zzeuw) from 0x0181: MOVE (r19v7 com.google.android.gms.internal.ads.zzeuw) = (r3v1 com.google.android.gms.internal.ads.zzeuw) (LINE:386)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.utils.InsnRemover.addAndUnbind(InsnRemover.java:59)
        	at jadx.core.dex.visitors.ModVisitor.removeStep(ModVisitor.java:463)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:97)
        */
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final /* synthetic */ com.google.android.gms.internal.ads.zzeuw m35239ixm(com.google.android.gms.internal.ads.zzfct r22) {
        /*
            Method dump skipped, instruction units count: 967
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzeuv.m35239ixm(com.google.android.gms.internal.ads.zzfct):com.google.android.gms.internal.ads.zzeuw");
    }
}
