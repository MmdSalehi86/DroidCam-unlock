package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class zzehn {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzhcg f37324EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzimo f37325RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzhcg f37326ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Context f37327zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final zzehj f37328jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final zzdzl f37329qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final VersionInfoParcel f37330oBRSAaY;

    public zzehn(Context context, zzhcg zzhcgVar, zzhcg zzhcgVar2, zzimo zzimoVar, VersionInfoParcel versionInfoParcel, zzehj zzehjVar, zzdzl zzdzlVar) {
        this.f37327zyhKqkFVOX = context;
        this.f37324EcrQTnpuWeUzy = zzhcgVar;
        this.f37326ixm = zzhcgVar2;
        this.f37325RSAaYb = zzimoVar;
        this.f37330oBRSAaY = versionInfoParcel;
        this.f37328jtfZsNJMlC = zzehjVar;
        this.f37329qkFVOXoBRSAaY = zzdzlVar;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final /* synthetic */ zzdzl m34777RSAaYb() {
        return this.f37329qkFVOXoBRSAaY;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m34779zyhKqkFVOX() {
        com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
        if (com.google.android.gms.ads.internal.util.zzs.m27307jtfZsNJMlC(this.f37327zyhKqkFVOX.getPackageName())) {
            this.f37326ixm.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzehl
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f37322hKqkFVOX.m34776EcrQTnpuWeUzy();
                }
            });
            return;
        }
        zzehk zzehkVar = new zzehk(this);
        zzehp zzehpVarMo33087EcrQTnpuWeUzy = this.f37328jtfZsNJMlC.mo33087EcrQTnpuWeUzy();
        zzehpVarMo33087EcrQTnpuWeUzy.mo33089EcrQTnpuWeUzy(zzehkVar);
        final zzefx zzefxVarMo33091zyhKqkFVOX = zzehpVarMo33087EcrQTnpuWeUzy.mo33090zyhKqkFVOX().mo33091zyhKqkFVOX();
        zzhcg zzhcgVar = this.f37324EcrQTnpuWeUzy;
        Objects.requireNonNull(zzefxVarMo33091zyhKqkFVOX);
        zzhcgVar.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzehm
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zzefxVarMo33091zyhKqkFVOX.m34734ixm();
            }
        });
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final void m34778ixm() {
        try {
            ((zzeii) this.f37325RSAaYb.m40042EcrQTnpuWeUzy()).mo32045YbLdHgwG(this.f37330oBRSAaY.f24340hKqkFVOX);
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30238UzyhKqkFVO)).booleanValue()) {
                zzdzk zzdzkVarM34439zyhKqkFVOX = this.f37329qkFVOXoBRSAaY.m34439zyhKqkFVOX();
                zzdzkVarM34439zyhKqkFVOX.m34430ixm("action", "ptard");
                zzdzkVarM34439zyhKqkFVOX.m34430ixm("ptard", "l");
                zzdzkVarM34439zyhKqkFVOX.m34427RSAaYb();
            }
        } catch (RemoteException | NullPointerException e) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30198YbLdHgwGP)).booleanValue()) {
                com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32265fZsNJMl(e, "Preconnect Local");
            }
        }
    }
}
