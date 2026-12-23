package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
final class zzhky extends zzhkx {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final long[] f42505RSAaYb;

    public zzhky() {
        super(new long[10], new long[10], new long[10]);
        this.f42505RSAaYb = new long[10];
    }

    @Override // com.google.android.gms.internal.ads.zzhkx
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo38165zyhKqkFVOX(long[] jArr, long[] jArr2) {
        zzhlj.m38213oBRSAaY(jArr, jArr2, this.f42505RSAaYb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzhky(zzhlb zzhlbVar) {
        super(new long[10], new long[10], new long[10]);
        long[] jArr = new long[10];
        this.f42505RSAaYb = jArr;
        long[] jArr2 = this.f42504zyhKqkFVOX;
        zzhla zzhlaVar = zzhlbVar.f42512zyhKqkFVOX;
        zzhlj.m38210zyhKqkFVOX(jArr2, zzhlaVar.f42508EcrQTnpuWeUzy, zzhlaVar.f42510zyhKqkFVOX);
        long[] jArr3 = this.f42502EcrQTnpuWeUzy;
        zzhla zzhlaVar2 = zzhlbVar.f42512zyhKqkFVOX;
        zzhlj.m38206EcrQTnpuWeUzy(jArr3, zzhlaVar2.f42508EcrQTnpuWeUzy, zzhlaVar2.f42510zyhKqkFVOX);
        System.arraycopy(zzhlbVar.f42512zyhKqkFVOX.f42509ixm, 0, jArr, 0, 10);
        zzhlj.m38213oBRSAaY(this.f42503ixm, zzhlbVar.f42511EcrQTnpuWeUzy, zzhle.f42518EcrQTnpuWeUzy);
    }
}
