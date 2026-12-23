package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.system.ErrnoException;
import android.system.OsConstants;
import android.text.TextUtils;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: loaded from: classes2.dex */
public final class zzic extends zzhh {

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public boolean f43281puWeUzyhK;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public Uri f43282jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public long f43283qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public RandomAccessFile f43284oBRSAaY;

    public zzic() {
        super(false);
    }

    @Override // com.google.android.gms.internal.ads.zzhp
    public final Uri zzc() {
        return this.f43282jtfZsNJMlC;
    }

    @Override // com.google.android.gms.internal.ads.zzhp
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final long mo32548zyhKqkFVOX(zzht zzhtVar) throws zzib {
        Uri uri = zzhtVar.f42773zyhKqkFVOX;
        this.f43282jtfZsNJMlC = uri;
        m38025ixm(zzhtVar);
        try {
            String path = uri.getPath();
            if (path == null) {
                throw null;
            }
            RandomAccessFile randomAccessFile = new RandomAccessFile(path, "r");
            this.f43284oBRSAaY = randomAccessFile;
            try {
                long j = zzhtVar.f42776oBRSAaY;
                randomAccessFile.seek(j);
                long length = zzhtVar.f42774jtfZsNJMlC;
                if (length == -1) {
                    length = this.f43284oBRSAaY.length() - j;
                }
                this.f43283qkFVOXoBRSAaY = length;
                if (length < 0) {
                    throw new zzib(null, null, 2008);
                }
                this.f43281puWeUzyhK = true;
                m38024RSAaYb(zzhtVar);
                return this.f43283qkFVOXoBRSAaY;
            } catch (IOException e) {
                throw new zzib(e, 2000);
            }
        } catch (FileNotFoundException e2) {
            if (TextUtils.isEmpty(uri.getQuery()) && TextUtils.isEmpty(uri.getFragment())) {
                throw new zzib(e2, ((e2.getCause() instanceof ErrnoException) && ((ErrnoException) e2.getCause()).errno == OsConstants.EACCES) ? 2006 : 2005);
            }
            throw new zzib(String.format("uri has query and/or fragment, which are not supported. Did you call Uri.parse() on a string containing '?' or '#'? Use Uri.fromFile(new File(path)) to avoid this. path=%s,query=%s,fragment=%s", uri.getPath(), uri.getQuery(), uri.getFragment()), e2, 1004);
        } catch (SecurityException e3) {
            throw new zzib(e3, 2006);
        } catch (RuntimeException e4) {
            throw new zzib(e4, 2000);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhp
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public final void mo32549qkFVOXoBRSAaY() {
        this.f43282jtfZsNJMlC = null;
        try {
            try {
                RandomAccessFile randomAccessFile = this.f43284oBRSAaY;
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
                this.f43284oBRSAaY = null;
                if (this.f43281puWeUzyhK) {
                    this.f43281puWeUzyhK = false;
                    m38026jtfZsNJMlC();
                }
            } catch (IOException e) {
                throw new zzib(e, 2000);
            }
        } catch (Throwable th) {
            this.f43284oBRSAaY = null;
            if (this.f43281puWeUzyhK) {
                this.f43281puWeUzyhK = false;
                m38026jtfZsNJMlC();
            }
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzj
    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó */
    public final int mo29380VOXoBRSAaYb(byte[] bArr, int i, int i2) throws zzib {
        if (i2 == 0) {
            return 0;
        }
        long j = this.f43283qkFVOXoBRSAaY;
        if (j == 0) {
            return -1;
        }
        try {
            RandomAccessFile randomAccessFile = this.f43284oBRSAaY;
            String str = zzfl.f39469zyhKqkFVOX;
            int i3 = randomAccessFile.read(bArr, i, (int) Math.min(j, i2));
            if (i3 > 0) {
                this.f43283qkFVOXoBRSAaY -= (long) i3;
                m38027oBRSAaY(i3);
            }
            return i3;
        } catch (IOException e) {
            throw new zzib(e, 2000);
        }
    }
}
