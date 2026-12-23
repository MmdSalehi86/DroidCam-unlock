package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes2.dex */
public final class zzjd extends zzfg implements zzgk {
    private static final zzjd zzb;
    private int zzd;
    private zzfl zze = zzfg.m44236hKqkFVOX();
    private String zzf = "";
    private boolean zzg;

    static {
        zzjd zzjdVar = new zzjd();
        zzb = zzjdVar;
        zzfg.m44235jtfZsNJMlC(zzjd.class, zzjdVar);
    }

    private zzjd() {
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public static zzjd m44535lCixm() {
        return zzb;
    }

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public static /* synthetic */ void m44537ZsNJMlCixm(zzjd zzjdVar, boolean z) {
        zzjdVar.zzd |= 2;
        zzjdVar.zzg = z;
    }

    @Override // com.google.android.gms.internal.play_billing.zzfg
    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ */
    public final Object mo44056EcrQTnpuWeU(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzfg.m44227VOXoBRSAa(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000\u0003ဇ\u0001", new Object[]{"zzd", "zze", zzjb.class, "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new zzjd();
        }
        zzjc zzjcVar = null;
        if (i2 == 4) {
            return new zziy(zzjcVar);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
