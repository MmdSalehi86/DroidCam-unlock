package com.google.android.gms.internal.ads;

import android.os.ConditionVariable;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbaj {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public volatile Boolean f28929EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzbbs f28930zyhKqkFVOX;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final ConditionVariable f28927ixm = new ConditionVariable();

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static volatile zzfzc f28926RSAaYb = null;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static volatile Random f28928oBRSAaY = null;

    public zzbaj(zzbbs zzbbsVar) {
        this.f28930zyhKqkFVOX = zzbbsVar;
        zzbbsVar.m30740RSAaYb().execute(new zzbai(this));
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final int m30664RSAaYb() {
        try {
            return ThreadLocalRandom.current().nextInt();
        } catch (RuntimeException unused) {
            if (f28928oBRSAaY == null) {
                synchronized (zzbaj.class) {
                    try {
                        if (f28928oBRSAaY == null) {
                            f28928oBRSAaY = new Random();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return f28928oBRSAaY.nextInt();
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final /* synthetic */ zzbbs m30666EcrQTnpuWeUzy() {
        return this.f28930zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m30667zyhKqkFVOX(int i, int i2, long j, String str, Exception exc) {
        try {
            f28927ixm.block();
            if (!this.f28929EcrQTnpuWeUzy.booleanValue() || f28926RSAaYb == null) {
                return;
            }
            zzaws zzawsVarM30332SAaYbLdH = zzaww.m30332SAaYbLdH();
            zzawsVarM30332SAaYbLdH.m30327Cixm(this.f28930zyhKqkFVOX.f29026zyhKqkFVOX.getPackageName());
            zzawsVarM30332SAaYbLdH.m30325XoBRSAaYbLdHgw(j);
            if (str != null) {
                zzawsVarM30332SAaYbLdH.m30324OXoBRS(str);
            }
            if (exc != null) {
                StringWriter stringWriter = new StringWriter();
                exc.printStackTrace(new PrintWriter(stringWriter));
                zzawsVarM30332SAaYbLdH.m30326eUzyhK(stringWriter.toString());
                zzawsVarM30332SAaYbLdH.m30328YbLdHgw(exc.getClass().getName());
            }
            zzfzb zzfzbVarM36600zyhKqkFVOX = f28926RSAaYb.m36600zyhKqkFVOX(((zzaww) zzawsVarM30332SAaYbLdH.m39587LdHgwGPDjtfZsNJM()).m39282fZsNJMl());
            zzfzbVarM36600zyhKqkFVOX.m36596ixm(i);
            if (i2 != -1) {
                zzfzbVarM36600zyhKqkFVOX.m36595EcrQTnpuWeUzy(i2);
            }
            zzfzbVarM36600zyhKqkFVOX.m36597zyhKqkFVOX();
        } catch (Exception unused) {
        }
    }
}
