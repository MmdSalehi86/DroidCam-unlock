package com.google.android.gms.internal.ads;

import android.content.Context;
import android.text.TextUtils;
import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdae implements zzdfx, zzdlk {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final Context f35274VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final zzfqj f35275RSAaY;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final VersionInfoParcel f35278LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final Executor f35279jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public zzcaw f35280hKqkFVOX;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public boolean f35276zyhKqkFVO = false;

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public boolean f35273lCixm = false;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final AtomicBoolean f35277EcrQTnpuWeUz = new AtomicBoolean();

    public zzdae(Context context, zzfqj zzfqjVar, VersionInfoParcel versionInfoParcel, Executor executor) {
        this.f35274VOXoBRSAa = context;
        this.f35275RSAaY = zzfqjVar;
        this.f35278LdHgwGPDjtfZsNJM = versionInfoParcel;
        this.f35279jtfZsNJMlC = executor;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003a  */
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m33503EcrQTnpuWeUzy() {
        zzcaw zzcawVar;
        int i;
        zzbui zzbuiVarM31752EcrQTnpuWeUzy;
        if (!this.f35277EcrQTnpuWeUz.getAndSet(true)) {
            if (((Boolean) zzbkq.f30558RSAaYbLdHgwGP.m31482oBRSAaY()).booleanValue()) {
                i = 2;
            } else {
                i = 3;
                if (!((Boolean) zzbkq.f30556EcrQTnpuWeU.m31482oBRSAaY()).booleanValue()) {
                    if (((Boolean) zzbkq.f30564zyhKq.m31482oBRSAaY()).booleanValue()) {
                        try {
                            String strOptString = new JSONObject(com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32287OXoBRSAaYbL().mo27244YbLdHgwGPDjtfZsN().m32250RSAaYb()).optString("local_flag_write");
                            if (TextUtils.equals(strOptString, "client")) {
                                i = 2;
                            } else if (!TextUtils.equals(strOptString, "service")) {
                                i = 1;
                            }
                        } catch (JSONException unused) {
                        }
                    } else {
                        i = 1;
                    }
                }
            }
            int i2 = i - 1;
            if (i2 == 1) {
                zzbuiVarM31752EcrQTnpuWeUzy = com.google.android.gms.ads.internal.zzt.m27415xm().m31752EcrQTnpuWeUzy(this.f35274VOXoBRSAa, VersionInfoParcel.m26990x30d4d93a(), this.f35275RSAaY);
            } else if (i2 == 2) {
                zzbuiVarM31752EcrQTnpuWeUzy = com.google.android.gms.ads.internal.zzt.m27415xm().m31754zyhKqkFVOX(this.f35274VOXoBRSAa, VersionInfoParcel.m26990x30d4d93a(), this.f35275RSAaY);
            }
            zzbuc zzbucVar = zzbuf.f30922zyhKqkFVOX;
            this.f35280hKqkFVOX = new zzcaz(this.f35274VOXoBRSAa, zzbuiVarM31752EcrQTnpuWeUzy.m31759zyhKqkFVOX("google.afma.sdkConstants.getSdkConstants", zzbucVar, zzbucVar), this.f35278LdHgwGPDjtfZsNJM, this.f35279jtfZsNJMlC);
            this.f35276zyhKqkFVO = true;
        }
        if (this.f35276zyhKqkFVO && (zzcawVar = this.f35280hKqkFVOX) != null) {
            InterfaceFutureC0647g3 interfaceFutureC0647g3Mo32055EcrQTnpuWeUzy = zzcawVar.mo32055EcrQTnpuWeUzy();
            if (!this.f35273lCixm && ((Boolean) zzbki.f30493lCixm.m31482oBRSAaY()).booleanValue()) {
                interfaceFutureC0647g3Mo32055EcrQTnpuWeUzy.mo2251qkFVOXoB(new Runnable() { // from class: com.google.android.gms.internal.ads.zzdad
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        this.f35272hKqkFVOX.m33504ixm();
                    }
                }, this.f35279jtfZsNJMlC);
            }
            zzcfu.m32320zyhKqkFVOX(interfaceFutureC0647g3Mo32055EcrQTnpuWeUzy, "persistFlagsClient", zzcfr.f31540puWeUzyhK);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdlk
    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ */
    public final void mo27723sNJMlCixm(String str) {
        m33503EcrQTnpuWeUzy();
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final /* synthetic */ void m33504ixm() {
        zzbib.m31350oBRSAaY(this.f35274VOXoBRSAa);
        this.f35273lCixm = true;
    }

    @Override // com.google.android.gms.internal.ads.zzdlk
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo27724zyhKqkFVOX(com.google.android.gms.ads.nonagon.signalgeneration.zzbc zzbcVar) {
        m33503EcrQTnpuWeUzy();
    }

    @Override // com.google.android.gms.internal.ads.zzdfx
    /* JADX INFO: renamed from: 㗿ÏᯚÂᇞq㻢ÍὶkᱨF㩍V㞎çⱼO㴀Õ㗾ØᦏXᅀÞⵓöㅸÒ㬟äₙoቘBḸíᅉüከÎⴽÔ㣕ý㠠R㵆SሁAᖣÑᲱaᥢêᚗã㡋æⷓY */
    public final void mo33387qkFVOXoBRSAaY(zzcbd zzcbdVar) {
        m33503EcrQTnpuWeUzy();
    }

    @Override // com.google.android.gms.internal.ads.zzdfx
    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ */
    public final void mo33388Cixm(zzfkq zzfkqVar) {
    }
}
