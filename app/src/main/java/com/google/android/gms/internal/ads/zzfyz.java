package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import androidx.media3.extractor.png.rRMJ.SqRlGGiSd;
import com.vungle.ads.internal.protos.Sdk;
import dalvik.system.DexClassLoader;
import java.io.File;
import java.security.GeneralSecurityException;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfyz {

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static final HashMap f40274puWeUzyhK = new HashMap();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzfza f40275EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzfxb f40276RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzfxg f40277ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Context f40278zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public zzfyo f40279jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final Object f40280qkFVOXoBRSAaY = new Object();

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final boolean f40281oBRSAaY;

    public zzfyz(Context context, zzfza zzfzaVar, zzfxg zzfxgVar, zzfxb zzfxbVar, boolean z) {
        this.f40278zyhKqkFVOX = context;
        this.f40275EcrQTnpuWeUzy = zzfzaVar;
        this.f40277ixm = zzfxgVar;
        this.f40276RSAaYb = zzfxbVar;
        this.f40281oBRSAaY = z;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzfxj m36590EcrQTnpuWeUzy() {
        zzfyo zzfyoVar;
        synchronized (this.f40280qkFVOXoBRSAaY) {
            zzfyoVar = this.f40279jtfZsNJMlC;
        }
        return zzfyoVar;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final synchronized Class m36591RSAaYb(zzfyp zzfypVar) {
        try {
            if (zzfypVar.m36565zyhKqkFVOX() == null) {
                throw new zzfyy(4010, "mc");
            }
            String strM30893SAaYbLdH = zzfypVar.m36565zyhKqkFVOX().m30893SAaYbLdH();
            HashMap map = f40274puWeUzyhK;
            Class cls = (Class) map.get(strM30893SAaYbLdH);
            if (cls != null) {
                return cls;
            }
            try {
                if (!this.f40276RSAaYb.m36485zyhKqkFVOX(zzfypVar.m36562EcrQTnpuWeUzy())) {
                    throw new zzfyy(2026, "VM did not pass signature verification");
                }
                try {
                    File fileM36564ixm = zzfypVar.m36564ixm();
                    if (!fileM36564ixm.exists()) {
                        fileM36564ixm.mkdirs();
                    }
                    Class<?> clsLoadClass = new DexClassLoader(zzfypVar.m36562EcrQTnpuWeUzy().getAbsolutePath(), fileM36564ixm.getAbsolutePath(), null, this.f40278zyhKqkFVOX.getClassLoader()).loadClass("com.google.ccc.abuse.droidguard.DroidGuard");
                    map.put(strM30893SAaYbLdH, clsLoadClass);
                    return clsLoadClass;
                } catch (ClassNotFoundException e) {
                    e = e;
                    throw new zzfyy(2008, e);
                } catch (IllegalArgumentException e2) {
                    e = e2;
                    throw new zzfyy(2008, e);
                } catch (SecurityException e3) {
                    e = e3;
                    throw new zzfyy(2008, e);
                }
            } catch (GeneralSecurityException e4) {
                throw new zzfyy(2026, e4);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzfyp m36592ixm() {
        synchronized (this.f40280qkFVOXoBRSAaY) {
            try {
                zzfyo zzfyoVar = this.f40279jtfZsNJMlC;
                if (zzfyoVar == null) {
                    return null;
                }
                return zzfyoVar.m36561oBRSAaY();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final boolean m36593zyhKqkFVOX(zzfyp zzfypVar) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            String str = SqRlGGiSd.qYqWDQlCreT;
            try {
                zzfyo zzfyoVar = new zzfyo(m36591RSAaYb(zzfypVar).getDeclaredConstructor(Context.class, String.class, byte[].class, Object.class, Bundle.class, Integer.TYPE).newInstance(this.f40278zyhKqkFVOX, "msa-r", zzfypVar.m36563RSAaYb(), null, new Bundle(), 2), zzfypVar, this.f40275EcrQTnpuWeUzy, this.f40277ixm, this.f40281oBRSAaY);
                if (!zzfyoVar.m36559jtfZsNJMlC()) {
                    throw new zzfyy(Sdk.SDKError.Reason.VUNGLE_OIT_CREATION_ERROR_VALUE, "init failed");
                }
                int iM36558puWeUzyhK = zzfyoVar.m36558puWeUzyhK();
                if (iM36558puWeUzyhK != 0) {
                    StringBuilder sb = new StringBuilder(String.valueOf(iM36558puWeUzyhK).length() + 4);
                    sb.append(str);
                    sb.append(iM36558puWeUzyhK);
                    throw new zzfyy(4001, sb.toString());
                }
                synchronized (this.f40280qkFVOXoBRSAaY) {
                    zzfyo zzfyoVar2 = this.f40279jtfZsNJMlC;
                    if (zzfyoVar2 != null) {
                        try {
                            zzfyoVar2.m36560qkFVOXoBRSAaY();
                        } catch (zzfyy e) {
                            this.f40277ixm.mo36490ixm(e.m36589zyhKqkFVOX(), -1L, e);
                        }
                        this.f40279jtfZsNJMlC = zzfyoVar;
                    } else {
                        this.f40279jtfZsNJMlC = zzfyoVar;
                    }
                    throw th;
                }
                this.f40277ixm.mo36488EcrQTnpuWeUzy(3000, System.currentTimeMillis() - jCurrentTimeMillis);
                return true;
            } catch (Exception e2) {
                throw new zzfyy(2004, e2);
            }
        } catch (zzfyy e3) {
            this.f40277ixm.mo36490ixm(e3.m36589zyhKqkFVOX(), System.currentTimeMillis() - jCurrentTimeMillis, e3);
            return false;
        } catch (Exception e4) {
            this.f40277ixm.mo36490ixm(4010, System.currentTimeMillis() - jCurrentTimeMillis, e4);
            return false;
        }
    }
}
