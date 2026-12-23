package com.google.android.gms.internal.ads;

import com.applovin.mediation.ZD.FVRkcAUBdBL;
import java.io.UnsupportedEncodingException;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class zzauh extends zzate {

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public final Object f28416eUzyhK;

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public final zzatj f28417OXoBRSAa;

    public zzauh(int i, String str, zzatj zzatjVar, zzati zzatiVar) {
        super(i, str, zzatiVar);
        this.f28416eUzyhK = new Object();
        this.f28417OXoBRSAa = zzatjVar;
    }

    @Override // com.google.android.gms.internal.ads.zzate
    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: merged with bridge method [inline-methods] */
    public void mo27140hKqkFVOX(String str) {
        zzatj zzatjVar;
        synchronized (this.f28416eUzyhK) {
            zzatjVar = this.f28417OXoBRSAa;
        }
        zzatjVar.mo27141RSAaYb(str);
    }

    @Override // com.google.android.gms.internal.ads.zzate
    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è */
    public final zzatk mo27142AaYbLdHgwGPDjtfZ(zzata zzataVar) {
        String str;
        String str2;
        try {
            byte[] bArr = zzataVar.f28339EcrQTnpuWeUzy;
            Map map = zzataVar.f28341ixm;
            String str3 = "ISO-8859-1";
            if (map != null && (str2 = (String) map.get("Content-Type")) != null) {
                String[] strArrSplit = str2.split(";", 0);
                for (int i = 1; i < strArrSplit.length; i++) {
                    String[] strArrSplit2 = strArrSplit[i].trim().split("=", 0);
                    if (strArrSplit2.length == 2 && strArrSplit2[0].equals(FVRkcAUBdBL.JUfEKYK)) {
                        str3 = strArrSplit2[1];
                        break;
                    }
                }
            }
            str = new String(bArr, str3);
        } catch (UnsupportedEncodingException unused) {
            str = new String(zzataVar.f28339EcrQTnpuWeUzy);
        }
        return zzatk.m30158zyhKqkFVOX(str, zzaub.m30191zyhKqkFVOX(zzataVar));
    }
}
