package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.FileChannel;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzil extends zzhh {

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public boolean f43652fZsNJMl;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public long f43653lCixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public InputStream f43654puWeUzyhK;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public zzht f43655jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public AssetFileDescriptor f43656qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final Context f43657oBRSAaY;

    public zzil(Context context) {
        super(false);
        this.f43657oBRSAaY = context.getApplicationContext();
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static AssetFileDescriptor m40015fZsNJMl(Context context, zzht zzhtVar) throws zzik {
        Resources resourcesForApplication;
        int identifier;
        Uri uriNormalizeScheme = zzhtVar.f42773zyhKqkFVOX.normalizeScheme();
        if (TextUtils.equals("rawresource", uriNormalizeScheme.getScheme())) {
            resourcesForApplication = context.getResources();
            List<String> pathSegments = uriNormalizeScheme.getPathSegments();
            if (pathSegments.size() != 1) {
                int size = pathSegments.size();
                StringBuilder sb = new StringBuilder(String.valueOf(size).length() + 61);
                sb.append("rawresource:// URI must have exactly one path element, found ");
                sb.append(size);
                throw new zzik(sb.toString());
            }
            identifier = m40016YbLdHgwGPDjtfZsN(pathSegments.get(0));
        } else {
            if (!TextUtils.equals("android.resource", uriNormalizeScheme.getScheme())) {
                String scheme = uriNormalizeScheme.getScheme();
                StringBuilder sb2 = new StringBuilder(String.valueOf(scheme).length() + 62);
                sb2.append("Unsupported URI scheme (");
                sb2.append(scheme);
                sb2.append("). Only android.resource is supported.");
                throw new zzik(sb2.toString(), null, 1004);
            }
            String path = uriNormalizeScheme.getPath();
            path.getClass();
            if (path.startsWith("/")) {
                path = path.substring(1);
            }
            String packageName = TextUtils.isEmpty(uriNormalizeScheme.getHost()) ? context.getPackageName() : uriNormalizeScheme.getHost();
            if (packageName.equals(context.getPackageName())) {
                resourcesForApplication = context.getResources();
            } else {
                try {
                    resourcesForApplication = context.getPackageManager().getResourcesForApplication(packageName);
                } catch (PackageManager.NameNotFoundException e) {
                    throw new zzik("Package in android.resource:// URI not found. Check http://g.co/dev/packagevisibility.", e, 2005);
                }
            }
            if (path.matches("\\d+")) {
                identifier = m40016YbLdHgwGPDjtfZsN(path);
            } else {
                StringBuilder sb3 = new StringBuilder(packageName.length() + 1 + path.length());
                sb3.append(packageName);
                sb3.append(":");
                sb3.append(path);
                identifier = resourcesForApplication.getIdentifier(sb3.toString(), "raw", null);
                if (identifier == 0) {
                    throw new zzik("Resource not found.", null, 2005);
                }
            }
        }
        try {
            AssetFileDescriptor assetFileDescriptorOpenRawResourceFd = resourcesForApplication.openRawResourceFd(identifier);
            if (assetFileDescriptorOpenRawResourceFd != null) {
                return assetFileDescriptorOpenRawResourceFd;
            }
            throw new zzik("Resource is compressed: ".concat(String.valueOf(uriNormalizeScheme)), null, 2000);
        } catch (Resources.NotFoundException e2) {
            throw new zzik(null, e2, 2005);
        }
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static int m40016YbLdHgwGPDjtfZsN(String str) throws zzik {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            throw new zzik("Resource identifier must be an integer.", null, 1004);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhp
    public final Uri zzc() {
        zzht zzhtVar = this.f43655jtfZsNJMlC;
        if (zzhtVar != null) {
            return zzhtVar.f42773zyhKqkFVOX;
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzhp
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final long mo32548zyhKqkFVOX(zzht zzhtVar) throws zzik {
        long size;
        this.f43655jtfZsNJMlC = zzhtVar;
        m38025ixm(zzhtVar);
        AssetFileDescriptor assetFileDescriptorM40015fZsNJMl = m40015fZsNJMl(this.f43657oBRSAaY, zzhtVar);
        this.f43656qkFVOXoBRSAaY = assetFileDescriptorM40015fZsNJMl;
        long length = assetFileDescriptorM40015fZsNJMl.getLength();
        FileInputStream fileInputStream = new FileInputStream(this.f43656qkFVOXoBRSAaY.getFileDescriptor());
        this.f43654puWeUzyhK = fileInputStream;
        if (length != -1) {
            try {
                if (zzhtVar.f42776oBRSAaY > length) {
                    throw new zzik(null, null, 2008);
                }
            } catch (zzik e) {
                throw e;
            } catch (IOException e2) {
                throw new zzik(null, e2, 2000);
            }
        }
        long startOffset = this.f43656qkFVOXoBRSAaY.getStartOffset();
        long j = zzhtVar.f42776oBRSAaY;
        long jSkip = fileInputStream.skip(startOffset + j) - startOffset;
        if (jSkip != j) {
            throw new zzik(null, null, 2008);
        }
        if (length == -1) {
            FileChannel channel = fileInputStream.getChannel();
            if (channel.size() == 0) {
                this.f43653lCixm = -1L;
                size = -1;
            } else {
                size = channel.size() - channel.position();
                this.f43653lCixm = size;
                if (size < 0) {
                    throw new zzik(null, null, 2008);
                }
            }
        } else {
            long j2 = length - jSkip;
            this.f43653lCixm = j2;
            if (j2 < 0) {
                throw new zzhq(2008);
            }
            size = j2;
        }
        long j3 = zzhtVar.f42774jtfZsNJMlC;
        if (j3 != -1) {
            this.f43653lCixm = size == -1 ? j3 : Math.min(size, j3);
        }
        this.f43652fZsNJMl = true;
        m38024RSAaYb(zzhtVar);
        return j3 != -1 ? j3 : this.f43653lCixm;
    }

    @Override // com.google.android.gms.internal.ads.zzhp
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public final void mo32549qkFVOXoBRSAaY() {
        this.f43655jtfZsNJMlC = null;
        try {
            try {
                try {
                    InputStream inputStream = this.f43654puWeUzyhK;
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    this.f43654puWeUzyhK = null;
                    try {
                        AssetFileDescriptor assetFileDescriptor = this.f43656qkFVOXoBRSAaY;
                        if (assetFileDescriptor != null) {
                            assetFileDescriptor.close();
                        }
                        this.f43656qkFVOXoBRSAaY = null;
                        if (this.f43652fZsNJMl) {
                            this.f43652fZsNJMl = false;
                            m38026jtfZsNJMlC();
                        }
                    } catch (IOException e) {
                        throw new zzik(null, e, 2000);
                    }
                } catch (IOException e2) {
                    throw new zzik(null, e2, 2000);
                }
            } catch (Throwable th) {
                this.f43654puWeUzyhK = null;
                try {
                    AssetFileDescriptor assetFileDescriptor2 = this.f43656qkFVOXoBRSAaY;
                    if (assetFileDescriptor2 != null) {
                        assetFileDescriptor2.close();
                    }
                    this.f43656qkFVOXoBRSAaY = null;
                    if (this.f43652fZsNJMl) {
                        this.f43652fZsNJMl = false;
                        m38026jtfZsNJMlC();
                    }
                    throw th;
                } catch (IOException e3) {
                    throw new zzik(null, e3, 2000);
                }
            }
        } catch (Throwable th2) {
            this.f43656qkFVOXoBRSAaY = null;
            if (this.f43652fZsNJMl) {
                this.f43652fZsNJMl = false;
                m38026jtfZsNJMlC();
            }
            throw th2;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzj
    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó */
    public final int mo29380VOXoBRSAaYb(byte[] bArr, int i, int i2) throws zzik {
        if (i2 == 0) {
            return 0;
        }
        long j = this.f43653lCixm;
        if (j == 0) {
            return -1;
        }
        if (j != -1) {
            try {
                i2 = (int) Math.min(j, i2);
            } catch (IOException e) {
                throw new zzik(null, e, 2000);
            }
        }
        InputStream inputStream = this.f43654puWeUzyhK;
        String str = zzfl.f39469zyhKqkFVOX;
        int i3 = inputStream.read(bArr, i, i2);
        if (i3 == -1) {
            if (this.f43653lCixm == -1) {
                return -1;
            }
            throw new zzik("End of stream reached having not read sufficient data.", new EOFException(), 2000);
        }
        long j2 = this.f43653lCixm;
        if (j2 != -1) {
            this.f43653lCixm = j2 - ((long) i3);
        }
        m38027oBRSAaY(i3);
        return i3;
    }
}
