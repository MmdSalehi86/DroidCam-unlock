package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
public final class zzhg extends zzhh {

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public boolean f42247lCixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public long f42248puWeUzyhK;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public Uri f42249jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public InputStream f42250qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final AssetManager f42251oBRSAaY;

    public zzhg(Context context) {
        super(false);
        this.f42251oBRSAaY = context.getAssets();
    }

    @Override // com.google.android.gms.internal.ads.zzhp
    public final Uri zzc() {
        return this.f42249jtfZsNJMlC;
    }

    @Override // com.google.android.gms.internal.ads.zzhp
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final long mo32548zyhKqkFVOX(zzht zzhtVar) throws zzhf {
        try {
            Uri uri = zzhtVar.f42773zyhKqkFVOX;
            this.f42249jtfZsNJMlC = uri;
            String path = uri.getPath();
            if (path == null) {
                throw null;
            }
            if (path.startsWith("/android_asset/")) {
                path = path.substring(15);
            } else if (path.startsWith("/")) {
                path = path.substring(1);
            }
            m38025ixm(zzhtVar);
            InputStream inputStreamOpen = this.f42251oBRSAaY.open(path, 1);
            this.f42250qkFVOXoBRSAaY = inputStreamOpen;
            long j = zzhtVar.f42776oBRSAaY;
            if (inputStreamOpen.skip(j) < j) {
                throw new zzhf(null, 2008);
            }
            long j2 = zzhtVar.f42774jtfZsNJMlC;
            if (j2 != -1) {
                this.f42248puWeUzyhK = j2;
            } else {
                long jAvailable = this.f42250qkFVOXoBRSAaY.available();
                this.f42248puWeUzyhK = jAvailable;
                if (jAvailable == 2147483647L) {
                    this.f42248puWeUzyhK = -1L;
                }
            }
            this.f42247lCixm = true;
            m38024RSAaYb(zzhtVar);
            return this.f42248puWeUzyhK;
        } catch (zzhf e) {
            throw e;
        } catch (IOException e2) {
            throw new zzhf(e2, true != (e2 instanceof FileNotFoundException) ? 2000 : 2005);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhp
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public final void mo32549qkFVOXoBRSAaY() {
        this.f42249jtfZsNJMlC = null;
        try {
            try {
                InputStream inputStream = this.f42250qkFVOXoBRSAaY;
                if (inputStream != null) {
                    inputStream.close();
                }
                this.f42250qkFVOXoBRSAaY = null;
                if (this.f42247lCixm) {
                    this.f42247lCixm = false;
                    m38026jtfZsNJMlC();
                }
            } catch (IOException e) {
                throw new zzhf(e, 2000);
            }
        } catch (Throwable th) {
            this.f42250qkFVOXoBRSAaY = null;
            if (this.f42247lCixm) {
                this.f42247lCixm = false;
                m38026jtfZsNJMlC();
            }
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzj
    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó */
    public final int mo29380VOXoBRSAaYb(byte[] bArr, int i, int i2) throws zzhf {
        if (i2 == 0) {
            return 0;
        }
        long j = this.f42248puWeUzyhK;
        if (j == 0) {
            return -1;
        }
        if (j != -1) {
            try {
                i2 = (int) Math.min(j, i2);
            } catch (IOException e) {
                throw new zzhf(e, 2000);
            }
        }
        InputStream inputStream = this.f42250qkFVOXoBRSAaY;
        String str = zzfl.f39469zyhKqkFVOX;
        int i3 = inputStream.read(bArr, i, i2);
        if (i3 == -1) {
            return -1;
        }
        long j2 = this.f42248puWeUzyhK;
        if (j2 != -1) {
            this.f42248puWeUzyhK = j2 - ((long) i3);
        }
        m38027oBRSAaY(i3);
        return i3;
    }
}
