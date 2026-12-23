package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes2.dex */
public final class zzie extends zzfg implements zzgk {
    private static final zzie zzb;
    private int zzd;
    private int zze;
    private int zzg;
    private int zzi;
    private String zzf = "";
    private String zzh = "";

    static {
        zzie zzieVar = new zzie();
        zzb = zzieVar;
        zzfg.m44235jtfZsNJMlC(zzie.class, zzieVar);
    }

    private zzie() {
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public static /* synthetic */ void m44489lCixm(zzie zzieVar, int i) {
        zzieVar.zzd |= 1;
        zzieVar.zze = i;
    }

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public static /* synthetic */ void m44491XoBRSAaYbLdHgw(zzie zzieVar, String str) {
        str.getClass();
        zzieVar.zzd |= 2;
        zzieVar.zzf = str;
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public static /* synthetic */ void m44492zyhKqkFVO(zzie zzieVar, zzic zzicVar) {
        zzieVar.zzg = zzicVar.mo44257zyhKqkFVOX();
        zzieVar.zzd |= 4;
    }

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public static /* synthetic */ void m44493eUzyhK(zzie zzieVar, int i) {
        zzieVar.zzd |= 16;
        zzieVar.zzi = i;
    }

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public static zzia m44494ZsNJMlCixm() {
        return (zzia) zzb.m44247OXoBRSAaYbL();
    }

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public static /* synthetic */ void m44495Cixm(zzie zzieVar, String str) {
        zzieVar.zzd |= 8;
        zzieVar.zzh = str;
    }

    @Override // com.google.android.gms.internal.play_billing.zzfg
    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ */
    public final Object mo44056EcrQTnpuWeU(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzfg.m44227VOXoBRSAa(zzb, "\u0004\u0005\u0000\u0001\u0001\u0007\u0005\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0004᠌\u0002\u0005ဈ\u0003\u0007င\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", zzib.f47276zyhKqkFVOX, "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new zzie();
        }
        zzid zzidVar = null;
        if (i2 == 4) {
            return new zzia(zzidVar);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
