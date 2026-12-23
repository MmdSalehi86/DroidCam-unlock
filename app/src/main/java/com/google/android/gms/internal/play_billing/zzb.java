package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes2.dex */
enum zzb {
    RESPONSE_CODE_UNSPECIFIED(-999),
    SERVICE_TIMEOUT(-3),
    FEATURE_NOT_SUPPORTED(-2),
    SERVICE_DISCONNECTED(-1),
    OK(0),
    USER_CANCELED(1),
    SERVICE_UNAVAILABLE(2),
    BILLING_UNAVAILABLE(3),
    ITEM_UNAVAILABLE(4),
    DEVELOPER_ERROR(5),
    ERROR(6),
    ITEM_ALREADY_OWNED(7),
    ITEM_NOT_OWNED(8),
    EXPIRED_OFFER_TOKEN(11),
    NETWORK_ERROR(12);


    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public static final zzbv f46929xb13f1487;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final int f46945hKqkFVOX;

    static {
        zzbu zzbuVar = new zzbu();
        for (zzb zzbVar : values()) {
            zzbuVar.m43978zyhKqkFVOX(Integer.valueOf(zzbVar.f46945hKqkFVOX), zzbVar);
        }
        f46929xb13f1487 = zzbuVar.m43977EcrQTnpuWeUzy();
    }

    zzb(int i) {
        this.f46945hKqkFVOX = i;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static zzb m43936RSAaYb(int i) {
        zzbv zzbvVar = f46929xb13f1487;
        Integer numValueOf = Integer.valueOf(i);
        return !zzbvVar.containsKey(numValueOf) ? RESPONSE_CODE_UNSPECIFIED : (zzb) zzbvVar.get(numValueOf);
    }
}
