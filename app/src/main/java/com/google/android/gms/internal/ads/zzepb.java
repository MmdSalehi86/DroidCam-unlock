package com.google.android.gms.internal.ads;

import java.util.LinkedHashMap;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes2.dex */
final class zzepb implements zzhbt {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final /* synthetic */ zzfki f37920EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final /* synthetic */ String f37921RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final /* synthetic */ zzfkf f37922ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final /* synthetic */ long f37923zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final /* synthetic */ zzfkq f37924jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final /* synthetic */ zzepd f37925qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final /* synthetic */ zzfry f37926oBRSAaY;

    public zzepb(zzepd zzepdVar, long j, zzfki zzfkiVar, zzfkf zzfkfVar, String str, zzfry zzfryVar, zzfkq zzfkqVar) {
        this.f37923zyhKqkFVOX = j;
        this.f37920EcrQTnpuWeUzy = zzfkiVar;
        this.f37922ixm = zzfkfVar;
        this.f37921RSAaYb = str;
        this.f37926oBRSAaY = zzfryVar;
        this.f37924jtfZsNJMlC = zzfkqVar;
        Objects.requireNonNull(zzepdVar);
        this.f37925qkFVOXoBRSAaY = zzepdVar;
    }

    @Override // com.google.android.gms.internal.ads.zzhbt
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final void mo27618EcrQTnpuWeUzy(Object obj) {
        long j;
        zzepd zzepdVar = this.f37925qkFVOXoBRSAaY;
        long jMo28735EcrQTnpuWeUzy = zzepdVar.m35018fZsNJMl().mo28735EcrQTnpuWeUzy() - this.f37923zyhKqkFVOX;
        synchronized (zzepdVar) {
            try {
                if (zzepdVar.m35027zyhKq()) {
                    j = jMo28735EcrQTnpuWeUzy;
                    zzepdVar.m35026YbLdHgwGPDjtfZsN().m35032zyhKqkFVOX(this.f37920EcrQTnpuWeUzy, this.f37922ixm, 0, null, j);
                } else {
                    j = jMo28735EcrQTnpuWeUzy;
                }
                if (zzepdVar.m35019EcrQTnpuWeU()) {
                    return;
                }
                zzfkf zzfkfVar = this.f37922ixm;
                if (zzepdVar.m35020lCixm(zzfkfVar)) {
                    ((zzepc) zzepdVar.m35022qkFVOXoB().get(zzfkfVar)).f37928RSAaYb = j;
                } else {
                    long j2 = j;
                    j = j2;
                    zzepdVar.m35022qkFVOXoB().put(zzfkfVar, new zzepc(this.f37921RSAaYb, zzfkfVar.f39342zyhK, 0, j2, null));
                }
                zzepdVar.m35021RSAaYbLdHgwGP().m34936RSAaYb(zzfkfVar, j, null);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x006a A[Catch: all -> 0x007c, TryCatch #0 {all -> 0x007c, blocks: (B:31:0x0064, B:33:0x006a, B:35:0x0076, B:39:0x0080, B:40:0x0084, B:42:0x0096, B:43:0x00ab, B:45:0x00b1, B:47:0x00b3, B:55:0x00eb, B:56:0x00f2, B:50:0x00d0, B:52:0x00d4, B:54:0x00de), top: B:60:0x0064 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x0076 A[Catch: all -> 0x007c, TryCatch #0 {all -> 0x007c, blocks: (B:31:0x0064, B:33:0x006a, B:35:0x0076, B:39:0x0080, B:40:0x0084, B:42:0x0096, B:43:0x00ab, B:45:0x00b1, B:47:0x00b3, B:55:0x00eb, B:56:0x00f2, B:50:0x00d0, B:52:0x00d4, B:54:0x00de), top: B:60:0x0064 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x0096 A[Catch: all -> 0x007c, TryCatch #0 {all -> 0x007c, blocks: (B:31:0x0064, B:33:0x006a, B:35:0x0076, B:39:0x0080, B:40:0x0084, B:42:0x0096, B:43:0x00ab, B:45:0x00b1, B:47:0x00b3, B:55:0x00eb, B:56:0x00f2, B:50:0x00d0, B:52:0x00d4, B:54:0x00de), top: B:60:0x0064 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00b1 A[Catch: all -> 0x007c, DONT_GENERATE, TryCatch #0 {all -> 0x007c, blocks: (B:31:0x0064, B:33:0x006a, B:35:0x0076, B:39:0x0080, B:40:0x0084, B:42:0x0096, B:43:0x00ab, B:45:0x00b1, B:47:0x00b3, B:55:0x00eb, B:56:0x00f2, B:50:0x00d0, B:52:0x00d4, B:54:0x00de), top: B:60:0x0064 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00b3 A[Catch: all -> 0x007c, TryCatch #0 {all -> 0x007c, blocks: (B:31:0x0064, B:33:0x006a, B:35:0x0076, B:39:0x0080, B:40:0x0084, B:42:0x0096, B:43:0x00ab, B:45:0x00b1, B:47:0x00b3, B:55:0x00eb, B:56:0x00f2, B:50:0x00d0, B:52:0x00d4, B:54:0x00de), top: B:60:0x0064 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00ce A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:50:0x00d0 A[Catch: all -> 0x007c, TryCatch #0 {all -> 0x007c, blocks: (B:31:0x0064, B:33:0x006a, B:35:0x0076, B:39:0x0080, B:40:0x0084, B:42:0x0096, B:43:0x00ab, B:45:0x00b1, B:47:0x00b3, B:55:0x00eb, B:56:0x00f2, B:50:0x00d0, B:52:0x00d4, B:54:0x00de), top: B:60:0x0064 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x0064 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.google.android.gms.internal.ads.zzhbt
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo27619zyhKqkFVOX(Throwable th) {
        int i;
        int i2;
        com.google.android.gms.ads.internal.client.zze zzeVarM34933EcrQTnpuWeUzy;
        Integer numValueOf;
        com.google.android.gms.ads.internal.client.zze zzeVarM35797zyhKqkFVOX;
        int i3;
        com.google.android.gms.ads.internal.client.zze zzeVar;
        zzepd zzepdVar = this.f37925qkFVOXoBRSAaY;
        long jMo28735EcrQTnpuWeUzy = zzepdVar.m35018fZsNJMl().mo28735EcrQTnpuWeUzy() - this.f37923zyhKqkFVOX;
        if (!(th instanceof TimeoutException)) {
            if (th instanceof zzeol) {
                i = 3;
            } else if (th instanceof CancellationException) {
                i2 = 4;
            } else {
                if (!(th instanceof zzflf)) {
                    if (th instanceof zzeed) {
                        i2 = zzfma.m35797zyhKqkFVOX(th).f24039hKqkFVOX == 3 ? 1 : 6;
                        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29860HgwGPDjtfZsNJM)).booleanValue() && (th instanceof zzelw) && (zzeVarM34933EcrQTnpuWeUzy = ((zzelw) th).m34933EcrQTnpuWeUzy()) != null) {
                            numValueOf = Integer.valueOf(zzeVarM34933EcrQTnpuWeUzy.f24039hKqkFVOX);
                            i = i2;
                        }
                    } else {
                        i = 6;
                    }
                    synchronized (zzepdVar) {
                        try {
                            if (zzepdVar.m35027zyhKq()) {
                                zzepdVar.m35026YbLdHgwGPDjtfZsN().m35032zyhKqkFVOX(this.f37920EcrQTnpuWeUzy, this.f37922ixm, i, th instanceof zzelw ? (zzelw) th : null, jMo28735EcrQTnpuWeUzy);
                                jMo28735EcrQTnpuWeUzy = jMo28735EcrQTnpuWeUzy;
                            }
                            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30097DjtfZsNJMlCixm)).booleanValue()) {
                                zzfsc zzfscVarM35016DjtfZs = zzepdVar.m35016DjtfZs();
                                zzfry zzfryVar = this.f37926oBRSAaY;
                                zzfkq zzfkqVar = this.f37924jtfZsNJMlC;
                                zzfkf zzfkfVar = this.f37922ixm;
                                zzfscVarM35016DjtfZs.m36128zyhKqkFVOX(zzfryVar.m36122zyhKqkFVOX(zzfkqVar, zzfkfVar, zzfkfVar.f39348zyhKq), zzfkfVar.f39357Cixm);
                            }
                            if (zzepdVar.m35019EcrQTnpuWeU()) {
                                return;
                            }
                            LinkedHashMap linkedHashMapM35022qkFVOXoB = zzepdVar.m35022qkFVOXoB();
                            zzfkf zzfkfVar2 = this.f37922ixm;
                            linkedHashMapM35022qkFVOXoB.put(zzfkfVar2, new zzepc(this.f37921RSAaYb, zzfkfVar2.f39342zyhK, i, jMo28735EcrQTnpuWeUzy, numValueOf));
                            zzeVarM35797zyhKqkFVOX = zzfma.m35797zyhKqkFVOX(th);
                            i3 = zzeVarM35797zyhKqkFVOX.f24039hKqkFVOX;
                            if ((i3 != 3 || i3 == 0) && (zzeVar = zzeVarM35797zyhKqkFVOX.f24036RSAaY) != null && !zzeVar.f24035VOXoBRSAa.equals("com.google.android.gms.ads")) {
                            }
                            zzepdVar.m35021RSAaYbLdHgwGP().m34945oBRSAaY(zzfkfVar2, jMo28735EcrQTnpuWeUzy, zzeVarM35797zyhKqkFVOX);
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
                i2 = 5;
            }
            numValueOf = null;
            synchronized (zzepdVar) {
                if (zzepdVar.m35027zyhKq()) {
                    zzepdVar.m35026YbLdHgwGPDjtfZsN().m35032zyhKqkFVOX(this.f37920EcrQTnpuWeUzy, this.f37922ixm, i, th instanceof zzelw ? (zzelw) th : null, jMo28735EcrQTnpuWeUzy);
                    jMo28735EcrQTnpuWeUzy = jMo28735EcrQTnpuWeUzy;
                }
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30097DjtfZsNJMlCixm)).booleanValue()) {
                    zzfsc zzfscVarM35016DjtfZs2 = zzepdVar.m35016DjtfZs();
                    zzfry zzfryVar2 = this.f37926oBRSAaY;
                    zzfkq zzfkqVar2 = this.f37924jtfZsNJMlC;
                    zzfkf zzfkfVar3 = this.f37922ixm;
                    zzfscVarM35016DjtfZs2.m36128zyhKqkFVOX(zzfryVar2.m36122zyhKqkFVOX(zzfkqVar2, zzfkfVar3, zzfkfVar3.f39348zyhKq), zzfkfVar3.f39357Cixm);
                }
                if (zzepdVar.m35019EcrQTnpuWeU()) {
                    return;
                }
                LinkedHashMap linkedHashMapM35022qkFVOXoB2 = zzepdVar.m35022qkFVOXoB();
                zzfkf zzfkfVar4 = this.f37922ixm;
                linkedHashMapM35022qkFVOXoB2.put(zzfkfVar4, new zzepc(this.f37921RSAaYb, zzfkfVar4.f39342zyhK, i, jMo28735EcrQTnpuWeUzy, numValueOf));
                zzeVarM35797zyhKqkFVOX = zzfma.m35797zyhKqkFVOX(th);
                i3 = zzeVarM35797zyhKqkFVOX.f24039hKqkFVOX;
                zzeVarM35797zyhKqkFVOX = i3 != 3 ? zzfma.m35797zyhKqkFVOX(new zzelw(13, zzeVarM35797zyhKqkFVOX.f24036RSAaY)) : zzfma.m35797zyhKqkFVOX(new zzelw(13, zzeVarM35797zyhKqkFVOX.f24036RSAaY));
                zzepdVar.m35021RSAaYbLdHgwGP().m34945oBRSAaY(zzfkfVar4, jMo28735EcrQTnpuWeUzy, zzeVarM35797zyhKqkFVOX);
            }
        }
        i2 = 2;
        i = i2;
        numValueOf = null;
        synchronized (zzepdVar) {
            if (zzepdVar.m35027zyhKq()) {
                zzepdVar.m35026YbLdHgwGPDjtfZsN().m35032zyhKqkFVOX(this.f37920EcrQTnpuWeUzy, this.f37922ixm, i, th instanceof zzelw ? (zzelw) th : null, jMo28735EcrQTnpuWeUzy);
                jMo28735EcrQTnpuWeUzy = jMo28735EcrQTnpuWeUzy;
            }
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30097DjtfZsNJMlCixm)).booleanValue()) {
                zzfsc zzfscVarM35016DjtfZs3 = zzepdVar.m35016DjtfZs();
                zzfry zzfryVar3 = this.f37926oBRSAaY;
                zzfkq zzfkqVar3 = this.f37924jtfZsNJMlC;
                zzfkf zzfkfVar5 = this.f37922ixm;
                zzfscVarM35016DjtfZs3.m36128zyhKqkFVOX(zzfryVar3.m36122zyhKqkFVOX(zzfkqVar3, zzfkfVar5, zzfkfVar5.f39348zyhKq), zzfkfVar5.f39357Cixm);
            }
            if (zzepdVar.m35019EcrQTnpuWeU()) {
                return;
            }
            LinkedHashMap linkedHashMapM35022qkFVOXoB3 = zzepdVar.m35022qkFVOXoB();
            zzfkf zzfkfVar6 = this.f37922ixm;
            linkedHashMapM35022qkFVOXoB3.put(zzfkfVar6, new zzepc(this.f37921RSAaYb, zzfkfVar6.f39342zyhK, i, jMo28735EcrQTnpuWeUzy, numValueOf));
            zzeVarM35797zyhKqkFVOX = zzfma.m35797zyhKqkFVOX(th);
            i3 = zzeVarM35797zyhKqkFVOX.f24039hKqkFVOX;
            if (i3 != 3) {
            }
            zzepdVar.m35021RSAaYbLdHgwGP().m34945oBRSAaY(zzfkfVar6, jMo28735EcrQTnpuWeUzy, zzeVarM35797zyhKqkFVOX);
        }
    }
}
