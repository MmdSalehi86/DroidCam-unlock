package com.google.android.gms.internal.ads;

import android.util.Pair;
import com.dev47apps.obsdroidcam.AbstractC1421xE;
import java.nio.ByteOrder;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzarq implements zzafy {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public zzahk f28261EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public zzagb f28264zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public zzarn f28267oBRSAaY;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public int f28263ixm = 0;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public long f28262RSAaYb = -1;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public int f28265jtfZsNJMlC = -1;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public long f28266qkFVOXoBRSAaY = -1;

    @Override // com.google.android.gms.internal.ads.zzafy
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public /* synthetic */ List mo29403EcrQTnpuWeUzy() {
        return AbstractC1421xE.m21875zyhKqkFVOX(this);
    }

    @Override // com.google.android.gms.internal.ads.zzafy
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final void mo29404RSAaYb() {
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0106  */
    @Override // com.google.android.gms.internal.ads.zzafy
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public final int mo29405lCixm(zzafz zzafzVar, zzagy zzagyVar) throws zzat {
        int iM35670EcrQTnpuWeUzy;
        int i;
        this.f28261EcrQTnpuWeUzy.getClass();
        String str = zzfl.f39469zyhKqkFVOX;
        int i2 = this.f28263ixm;
        if (i2 == 0) {
            zzgtj.m37382lCixm(zzafzVar.mo29377zyhKq() == 0);
            int i3 = this.f28265jtfZsNJMlC;
            if (i3 != -1) {
                zzafzVar.mo29374EcrQTnpuWeUz(i3);
                this.f28263ixm = 4;
            } else {
                if (!zzart.m30053zyhKqkFVOX(zzafzVar)) {
                    throw zzat.m30124EcrQTnpuWeUzy("Unsupported or unrecognized wav file type.", null);
                }
                zzafzVar.mo29374EcrQTnpuWeUz((int) (zzafzVar.mo29371qkFVOXoB() - zzafzVar.mo29377zyhKq()));
                this.f28263ixm = 1;
            }
            return 0;
        }
        long jM35180oBRSAaY = -1;
        if (i2 == 1) {
            byte[] bArr = zzart.f28277zyhKqkFVOX;
            zzet zzetVar = new zzet(8);
            zzars zzarsVarM30049zyhKqkFVOX = zzars.m30049zyhKqkFVOX(zzafzVar, zzetVar);
            if (zzarsVarM30049zyhKqkFVOX.f28275zyhKqkFVOX != 1685272116) {
                zzafzVar.mo29367lCixm();
            } else {
                zzafzVar.mo29366OXoBRS(8);
                zzetVar.m35156ZsNJMlCixm(0);
                zzafzVar.mo29370YbLdHgwGPDjtfZsN(zzetVar.m35148EcrQTnpuWeU(), 0, 8);
                jM35180oBRSAaY = zzetVar.m35180oBRSAaY();
                zzafzVar.mo29374EcrQTnpuWeUz(((int) zzarsVarM30049zyhKqkFVOX.f28274EcrQTnpuWeUzy) + 8);
            }
            this.f28262RSAaYb = jM35180oBRSAaY;
            this.f28263ixm = 2;
            return 0;
        }
        if (i2 == 2) {
            zzarr zzarrVarM30050EcrQTnpuWeUzy = zzart.m30050EcrQTnpuWeUzy(zzafzVar);
            int i4 = zzarrVarM30050EcrQTnpuWeUzy.f28271zyhKqkFVOX;
            if (i4 == 17) {
                this.f28267oBRSAaY = new zzarm(this.f28264zyhKqkFVOX, this.f28261EcrQTnpuWeUzy, zzarrVarM30050EcrQTnpuWeUzy);
            } else if (i4 == 6) {
                this.f28267oBRSAaY = new zzaro(this.f28264zyhKqkFVOX, this.f28261EcrQTnpuWeUzy, zzarrVarM30050EcrQTnpuWeUzy, "audio/g711-alaw", -1);
            } else if (i4 == 7) {
                this.f28267oBRSAaY = new zzaro(this.f28264zyhKqkFVOX, this.f28261EcrQTnpuWeUzy, zzarrVarM30050EcrQTnpuWeUzy, "audio/g711-mlaw", -1);
            } else {
                int i5 = zzarrVarM30050EcrQTnpuWeUzy.f28273oBRSAaY;
                if (i4 == 1) {
                    iM35670EcrQTnpuWeUzy = zzfl.m35670EcrQTnpuWeUzy(i5, ByteOrder.LITTLE_ENDIAN);
                    i = iM35670EcrQTnpuWeUzy;
                } else if (i4 == 3) {
                    iM35670EcrQTnpuWeUzy = zzfl.m35699ixm(i5);
                    i = iM35670EcrQTnpuWeUzy;
                } else if (i4 != 65534) {
                    i = 0;
                } else {
                    iM35670EcrQTnpuWeUzy = zzfl.m35670EcrQTnpuWeUzy(i5, ByteOrder.LITTLE_ENDIAN);
                    i = iM35670EcrQTnpuWeUzy;
                }
                if (i == 0) {
                    StringBuilder sb = new StringBuilder(String.valueOf(i4).length() + 29);
                    sb.append("Unsupported WAV format type: ");
                    sb.append(i4);
                    throw zzat.m30125ixm(sb.toString());
                }
                this.f28267oBRSAaY = new zzaro(this.f28264zyhKqkFVOX, this.f28261EcrQTnpuWeUzy, zzarrVarM30050EcrQTnpuWeUzy, "audio/raw", i);
            }
            this.f28263ixm = 3;
            return 0;
        }
        if (i2 != 3) {
            zzgtj.m37382lCixm(this.f28266qkFVOXoBRSAaY != -1);
            long jMo29377zyhKq = this.f28266qkFVOXoBRSAaY - zzafzVar.mo29377zyhKq();
            zzarn zzarnVar = this.f28267oBRSAaY;
            zzarnVar.getClass();
            return zzarnVar.mo30045ixm(zzafzVar, jMo29377zyhKq) ? -1 : 0;
        }
        Pair pairM30052ixm = zzart.m30052ixm(zzafzVar);
        this.f28265jtfZsNJMlC = ((Long) pairM30052ixm.first).intValue();
        long jLongValue = ((Long) pairM30052ixm.second).longValue();
        long j = this.f28262RSAaYb;
        if (j != -1 && jLongValue == 4294967295L) {
            jLongValue = j;
        }
        long j2 = ((long) this.f28265jtfZsNJMlC) + jLongValue;
        this.f28266qkFVOXoBRSAaY = j2;
        long jMo29365EcrQTnpuWeU = zzafzVar.mo29365EcrQTnpuWeU();
        if (jMo29365EcrQTnpuWeU != -1 && j2 > jMo29365EcrQTnpuWeU) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(j2).length() + 29 + String.valueOf(jMo29365EcrQTnpuWeU).length());
            sb2.append("Data exceeds input length: ");
            sb2.append(j2);
            sb2.append(", ");
            sb2.append(jMo29365EcrQTnpuWeU);
            zzeg.m34738ixm("WavExtractor", sb2.toString());
            this.f28266qkFVOXoBRSAaY = jMo29365EcrQTnpuWeU;
            j2 = jMo29365EcrQTnpuWeU;
        }
        zzarn zzarnVar2 = this.f28267oBRSAaY;
        zzarnVar2.getClass();
        zzarnVar2.mo30043EcrQTnpuWeUzy(this.f28265jtfZsNJMlC, j2);
        this.f28263ixm = 4;
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzafy
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public final void mo29406puWeUzyhK(zzagb zzagbVar) {
        this.f28264zyhKqkFVOX = zzagbVar;
        this.f28261EcrQTnpuWeUzy = zzagbVar.mo29410EcrQTnpuWeUzy(0, 1);
        zzagbVar.mo29411VOXoBRSAa();
    }

    @Override // com.google.android.gms.internal.ads.zzafy
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public final void mo29407jtfZsNJMlC(long j, long j2) {
        this.f28263ixm = j == 0 ? 0 : 4;
        zzarn zzarnVar = this.f28267oBRSAaY;
        if (zzarnVar != null) {
            zzarnVar.mo30046zyhKqkFVOX(j2);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzafy
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public final boolean mo29408qkFVOXoBRSAaY(zzafz zzafzVar) {
        return zzart.m30053zyhKqkFVOX(zzafzVar);
    }

    @Override // com.google.android.gms.internal.ads.zzafy
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public /* synthetic */ zzafy mo29409oBRSAaY() {
        return AbstractC1421xE.m21874EcrQTnpuWeUzy(this);
    }
}
