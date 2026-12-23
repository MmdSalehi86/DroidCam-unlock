package com.google.android.gms.internal.ads;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.Bundle;
import com.applovin.sdk.AppLovinEventTypes;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class zzhm extends zzhh {

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public boolean f42565fZsNJMl;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public long f42566lCixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public FileInputStream f42567puWeUzyhK;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public Uri f42568jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public AssetFileDescriptor f42569qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final ContentResolver f42570oBRSAaY;

    public zzhm(Context context) {
        super(false);
        this.f42570oBRSAaY = context.getContentResolver();
    }

    @Override // com.google.android.gms.internal.ads.zzhp
    public final Uri zzc() {
        return this.f42568jtfZsNJMlC;
    }

    @Override // com.google.android.gms.internal.ads.zzhp
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final long mo32548zyhKqkFVOX(zzht zzhtVar) throws zzhl {
        int i;
        AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor;
        long jPosition;
        try {
            try {
                Uri uriNormalizeScheme = zzhtVar.f42773zyhKqkFVOX.normalizeScheme();
                this.f42568jtfZsNJMlC = uriNormalizeScheme;
                m38025ixm(zzhtVar);
                if (Objects.equals(uriNormalizeScheme.getScheme(), AppLovinEventTypes.USER_VIEWED_CONTENT)) {
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("android.provider.extra.ACCEPT_ORIGINAL_MEDIA_FORMAT", true);
                    assetFileDescriptorOpenAssetFileDescriptor = this.f42570oBRSAaY.openTypedAssetFileDescriptor(uriNormalizeScheme, "*/*", bundle);
                } else {
                    assetFileDescriptorOpenAssetFileDescriptor = this.f42570oBRSAaY.openAssetFileDescriptor(uriNormalizeScheme, "r");
                }
                this.f42569qkFVOXoBRSAaY = assetFileDescriptorOpenAssetFileDescriptor;
                if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                    String strValueOf = String.valueOf(uriNormalizeScheme);
                    StringBuilder sb = new StringBuilder(strValueOf.length() + 36);
                    sb.append("Could not open file descriptor for: ");
                    sb.append(strValueOf);
                    IOException iOException = new IOException(sb.toString());
                    i = 2000;
                    try {
                        throw new zzhl(iOException, 2000);
                    } catch (IOException e) {
                        e = e;
                        throw new zzhl(e, true != (e instanceof FileNotFoundException) ? i : 2005);
                    }
                }
                long length = assetFileDescriptorOpenAssetFileDescriptor.getLength();
                FileInputStream fileInputStream = new FileInputStream(assetFileDescriptorOpenAssetFileDescriptor.getFileDescriptor());
                this.f42567puWeUzyhK = fileInputStream;
                if (length != -1 && zzhtVar.f42776oBRSAaY > length) {
                    throw new zzhl(null, 2008);
                }
                long startOffset = assetFileDescriptorOpenAssetFileDescriptor.getStartOffset();
                long j = zzhtVar.f42776oBRSAaY;
                long jSkip = fileInputStream.skip(startOffset + j) - startOffset;
                if (jSkip != j) {
                    throw new zzhl(null, 2008);
                }
                if (length == -1) {
                    FileChannel channel = fileInputStream.getChannel();
                    long size = channel.size();
                    if (size == 0) {
                        this.f42566lCixm = -1L;
                        jPosition = -1;
                    } else {
                        jPosition = size - channel.position();
                        this.f42566lCixm = jPosition;
                        if (jPosition < 0) {
                            throw new zzhl(null, 2008);
                        }
                    }
                } else {
                    long j2 = length - jSkip;
                    this.f42566lCixm = j2;
                    if (j2 < 0) {
                        throw new zzhl(null, 2008);
                    }
                    jPosition = j2;
                }
                long j3 = zzhtVar.f42774jtfZsNJMlC;
                if (j3 != -1) {
                    this.f42566lCixm = jPosition == -1 ? j3 : Math.min(jPosition, j3);
                }
                this.f42565fZsNJMl = true;
                m38024RSAaYb(zzhtVar);
                return j3 != -1 ? j3 : this.f42566lCixm;
            } catch (zzhl e2) {
                throw e2;
            }
        } catch (IOException e3) {
            e = e3;
            i = 2000;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhp
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public final void mo32549qkFVOXoBRSAaY() {
        this.f42568jtfZsNJMlC = null;
        try {
            try {
                try {
                    FileInputStream fileInputStream = this.f42567puWeUzyhK;
                    if (fileInputStream != null) {
                        fileInputStream.close();
                    }
                    this.f42567puWeUzyhK = null;
                    try {
                        AssetFileDescriptor assetFileDescriptor = this.f42569qkFVOXoBRSAaY;
                        if (assetFileDescriptor != null) {
                            assetFileDescriptor.close();
                        }
                        this.f42569qkFVOXoBRSAaY = null;
                        if (this.f42565fZsNJMl) {
                            this.f42565fZsNJMl = false;
                            m38026jtfZsNJMlC();
                        }
                    } catch (IOException e) {
                        throw new zzhl(e, 2000);
                    }
                } catch (IOException e2) {
                    throw new zzhl(e2, 2000);
                }
            } catch (Throwable th) {
                this.f42567puWeUzyhK = null;
                try {
                    AssetFileDescriptor assetFileDescriptor2 = this.f42569qkFVOXoBRSAaY;
                    if (assetFileDescriptor2 != null) {
                        assetFileDescriptor2.close();
                    }
                    this.f42569qkFVOXoBRSAaY = null;
                    if (this.f42565fZsNJMl) {
                        this.f42565fZsNJMl = false;
                        m38026jtfZsNJMlC();
                    }
                    throw th;
                } catch (IOException e3) {
                    throw new zzhl(e3, 2000);
                }
            }
        } catch (Throwable th2) {
            this.f42569qkFVOXoBRSAaY = null;
            if (this.f42565fZsNJMl) {
                this.f42565fZsNJMl = false;
                m38026jtfZsNJMlC();
            }
            throw th2;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzj
    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó */
    public final int mo29380VOXoBRSAaYb(byte[] bArr, int i, int i2) throws zzhl {
        if (i2 == 0) {
            return 0;
        }
        long j = this.f42566lCixm;
        if (j == 0) {
            return -1;
        }
        if (j != -1) {
            try {
                i2 = (int) Math.min(j, i2);
            } catch (IOException e) {
                throw new zzhl(e, 2000);
            }
        }
        FileInputStream fileInputStream = this.f42567puWeUzyhK;
        String str = zzfl.f39469zyhKqkFVOX;
        int i3 = fileInputStream.read(bArr, i, i2);
        if (i3 == -1) {
            return -1;
        }
        long j2 = this.f42566lCixm;
        if (j2 != -1) {
            this.f42566lCixm = j2 - ((long) i3);
        }
        m38027oBRSAaY(i3);
        return i3;
    }
}
