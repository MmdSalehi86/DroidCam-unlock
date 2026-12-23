package com.google.android.gms.ads.nativead;

import android.content.Context;
import android.os.RemoteException;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.google.android.gms.ads.MediaContent;
import com.google.android.gms.ads.internal.util.client.zzo;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.ads.zzblq;
import com.google.android.gms.internal.ads.zzbls;
import com.google.android.gms.internal.ads.zzbmv;

/* JADX INFO: loaded from: classes2.dex */
public class MediaView extends FrameLayout {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public zzblq f24739VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public ImageView.ScaleType f24740RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public boolean f24741EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public boolean f24742LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public zzbls f24743jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public MediaContent f24744hKqkFVOX;

    public MediaView(Context context) {
        super(context);
    }

    public MediaContent getMediaContent() {
        return this.f24744hKqkFVOX;
    }

    public void setImageScaleType(ImageView.ScaleType scaleType) {
        this.f24742LdHgwGPDjtfZsNJM = true;
        this.f24740RSAaY = scaleType;
        zzbls zzblsVar = this.f24743jtfZsNJMlC;
        if (zzblsVar != null) {
            zzblsVar.mo27597zyhKqkFVOX(scaleType);
        }
    }

    public void setMediaContent(MediaContent mediaContent) {
        boolean zMo31560sNJMlC;
        this.f24741EcrQTnpuWeUz = true;
        this.f24744hKqkFVOX = mediaContent;
        zzblq zzblqVar = this.f24739VOXoBRSAa;
        if (zzblqVar != null) {
            zzblqVar.mo27598zyhKqkFVOX(mediaContent);
        }
        if (mediaContent == null) {
            return;
        }
        try {
            zzbmv zzbmvVarMo26416EcrQTnpuWeUzy = mediaContent.mo26416EcrQTnpuWeUzy();
            if (zzbmvVarMo26416EcrQTnpuWeUzy != null) {
                if (!mediaContent.mo26417ixm()) {
                    if (mediaContent.mo26418zyhKqkFVOX()) {
                        zMo31560sNJMlC = zzbmvVarMo26416EcrQTnpuWeUzy.mo31560sNJMlC(ObjectWrapper.m28858xa7fb02d5(this));
                    }
                    removeAllViews();
                }
                zMo31560sNJMlC = zzbmvVarMo26416EcrQTnpuWeUzy.mo31558SAaYbLdH(ObjectWrapper.m28858xa7fb02d5(this));
                if (zMo31560sNJMlC) {
                    return;
                }
                removeAllViews();
            }
        } catch (RemoteException e) {
            removeAllViews();
            zzo.m27052RSAaYb("", e);
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final synchronized void m27548EcrQTnpuWeUzy(zzbls zzblsVar) {
        this.f24743jtfZsNJMlC = zzblsVar;
        if (this.f24742LdHgwGPDjtfZsNJM) {
            zzblsVar.mo27597zyhKqkFVOX(this.f24740RSAaY);
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final synchronized void m27549zyhKqkFVOX(zzblq zzblqVar) {
        this.f24739VOXoBRSAa = zzblqVar;
        if (this.f24741EcrQTnpuWeUz) {
            zzblqVar.mo27598zyhKqkFVOX(this.f24744hKqkFVOX);
        }
    }
}
