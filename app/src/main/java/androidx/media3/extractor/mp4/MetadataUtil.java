package androidx.media3.extractor.mp4;

import androidx.media3.common.Format;
import androidx.media3.common.Metadata;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.container.MdtaMetadataEntry;
import androidx.media3.extractor.GaplessInfoHolder;
import androidx.media3.extractor.metadata.id3.ApicFrame;
import androidx.media3.extractor.metadata.id3.CommentFrame;
import androidx.media3.extractor.metadata.id3.Id3Frame;
import androidx.media3.extractor.metadata.id3.Id3Util;
import androidx.media3.extractor.metadata.id3.InternalFrame;
import androidx.media3.extractor.metadata.id3.TextInformationFrame;
import androidx.media3.extractor.text.cea.UNsV.wpHIHuNE;
import com.dev47apps.obsdroidcam.TnpuWeUzyhK;

/* JADX INFO: loaded from: classes.dex */
final class MetadataUtil {
    private MetadataUtil() {
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static ApicFrame m12647EcrQTnpuWeUzy(ParsableByteArray parsableByteArray) {
        String str;
        int iM8268zyhKqkFVOX = parsableByteArray.m8268zyhKqkFVOX();
        if (parsableByteArray.m8268zyhKqkFVOX() != 1684108385) {
            Log.m8166puWeUzyhK("MetadataUtil", "Failed to parse cover art attribute");
            return null;
        }
        int iM12544EcrQTnpuWeUzy = Atom.m12544EcrQTnpuWeUzy(parsableByteArray.m8268zyhKqkFVOX());
        if (iM12544EcrQTnpuWeUzy == 13) {
            str = "image/jpeg";
        } else {
            str = iM12544EcrQTnpuWeUzy == 14 ? "image/png" : null;
        }
        if (str == null) {
            Log.m8166puWeUzyhK("MetadataUtil", "Unrecognized cover art flags: " + iM12544EcrQTnpuWeUzy);
            return null;
        }
        parsableByteArray.m8261ixm(4);
        int i = iM8268zyhKqkFVOX - 16;
        byte[] bArr = new byte[i];
        parsableByteArray.m8227DjtfZs(bArr, 0, i);
        return new ApicFrame(str, null, 3, bArr);
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static void m12648DjtfZs(int i, Metadata metadata, Format.Builder builder, Metadata... metadataArr) {
        Metadata metadata2 = new Metadata(new Metadata.Entry[0]);
        if (metadata != null) {
            for (int i2 = 0; i2 < metadata.m7637jtfZsNJMlC(); i2++) {
                Metadata.Entry entryM7638oBRSAaY = metadata.m7638oBRSAaY(i2);
                if (entryM7638oBRSAaY instanceof MdtaMetadataEntry) {
                    MdtaMetadataEntry mdtaMetadataEntry = (MdtaMetadataEntry) entryM7638oBRSAaY;
                    if (!mdtaMetadataEntry.f8249hKqkFVOX.equals("com.android.capture.fps")) {
                        metadata2 = metadata2.m7636zyhKqkFVOX(mdtaMetadataEntry);
                    } else if (i == 2) {
                        metadata2 = metadata2.m7636zyhKqkFVOX(mdtaMetadataEntry);
                    }
                }
            }
        }
        for (Metadata metadata3 : metadataArr) {
            metadata2 = metadata2.m7634EcrQTnpuWeUzy(metadata3);
        }
        if (metadata2.m7637jtfZsNJMlC() > 0) {
            builder.m7441RSAaYbLdHg(metadata2);
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static TextInformationFrame m12649RSAaYb(int i, String str, ParsableByteArray parsableByteArray) {
        int iM8268zyhKqkFVOX = parsableByteArray.m8268zyhKqkFVOX();
        if (parsableByteArray.m8268zyhKqkFVOX() == 1684108385 && iM8268zyhKqkFVOX >= 22) {
            parsableByteArray.m8261ixm(10);
            int iM8233OXoBRS = parsableByteArray.m8233OXoBRS();
            if (iM8233OXoBRS > 0) {
                String str2 = "" + iM8233OXoBRS;
                int iM8233OXoBRS2 = parsableByteArray.m8233OXoBRS();
                if (iM8233OXoBRS2 > 0) {
                    str2 = str2 + "/" + iM8233OXoBRS2;
                }
                return new TextInformationFrame(str, null, TnpuWeUzyhK.m22172hKqkFVOX(str2));
            }
        }
        Log.m8166puWeUzyhK("MetadataUtil", "Failed to parse index/count attribute: " + Atom.m12546zyhKqkFVOX(i));
        return null;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static TextInformationFrame m12651lCixm(ParsableByteArray parsableByteArray) {
        String strM12392zyhKqkFVOX = Id3Util.m12392zyhKqkFVOX(m12658oBRSAaY(parsableByteArray) - 1);
        if (strM12392zyhKqkFVOX != null) {
            return new TextInformationFrame("TCON", null, TnpuWeUzyhK.m22172hKqkFVOX(strM12392zyhKqkFVOX));
        }
        Log.m8166puWeUzyhK("MetadataUtil", "Failed to parse standard genre code");
        return null;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static Metadata.Entry m12652ixm(ParsableByteArray parsableByteArray) {
        int iM8264jtfZsNJMlC = parsableByteArray.m8264jtfZsNJMlC() + parsableByteArray.m8268zyhKqkFVOX();
        int iM8268zyhKqkFVOX = parsableByteArray.m8268zyhKqkFVOX();
        int i = (iM8268zyhKqkFVOX >> 24) & 255;
        try {
            if (i == 169 || i == 253) {
                int i2 = 16777215 & iM8268zyhKqkFVOX;
                if (i2 == 6516084) {
                    CommentFrame commentFrameM12654zyhKqkFVOX = m12654zyhKqkFVOX(iM8268zyhKqkFVOX, parsableByteArray);
                    parsableByteArray.m8246x6428a58a(iM8264jtfZsNJMlC);
                    return commentFrameM12654zyhKqkFVOX;
                }
                if (i2 == 7233901 || i2 == 7631467) {
                    TextInformationFrame textInformationFrameM12650fZsNJMl = m12650fZsNJMl(iM8268zyhKqkFVOX, "TIT2", parsableByteArray);
                    parsableByteArray.m8246x6428a58a(iM8264jtfZsNJMlC);
                    return textInformationFrameM12650fZsNJMl;
                }
                if (i2 == 6516589 || i2 == 7828084) {
                    TextInformationFrame textInformationFrameM12650fZsNJMl2 = m12650fZsNJMl(iM8268zyhKqkFVOX, "TCOM", parsableByteArray);
                    parsableByteArray.m8246x6428a58a(iM8264jtfZsNJMlC);
                    return textInformationFrameM12650fZsNJMl2;
                }
                if (i2 == 6578553) {
                    TextInformationFrame textInformationFrameM12650fZsNJMl3 = m12650fZsNJMl(iM8268zyhKqkFVOX, "TDRC", parsableByteArray);
                    parsableByteArray.m8246x6428a58a(iM8264jtfZsNJMlC);
                    return textInformationFrameM12650fZsNJMl3;
                }
                if (i2 == 4280916) {
                    TextInformationFrame textInformationFrameM12650fZsNJMl4 = m12650fZsNJMl(iM8268zyhKqkFVOX, "TPE1", parsableByteArray);
                    parsableByteArray.m8246x6428a58a(iM8264jtfZsNJMlC);
                    return textInformationFrameM12650fZsNJMl4;
                }
                if (i2 == 7630703) {
                    TextInformationFrame textInformationFrameM12650fZsNJMl5 = m12650fZsNJMl(iM8268zyhKqkFVOX, "TSSE", parsableByteArray);
                    parsableByteArray.m8246x6428a58a(iM8264jtfZsNJMlC);
                    return textInformationFrameM12650fZsNJMl5;
                }
                if (i2 == 6384738) {
                    TextInformationFrame textInformationFrameM12650fZsNJMl6 = m12650fZsNJMl(iM8268zyhKqkFVOX, "TALB", parsableByteArray);
                    parsableByteArray.m8246x6428a58a(iM8264jtfZsNJMlC);
                    return textInformationFrameM12650fZsNJMl6;
                }
                if (i2 == 7108978) {
                    TextInformationFrame textInformationFrameM12650fZsNJMl7 = m12650fZsNJMl(iM8268zyhKqkFVOX, "USLT", parsableByteArray);
                    parsableByteArray.m8246x6428a58a(iM8264jtfZsNJMlC);
                    return textInformationFrameM12650fZsNJMl7;
                }
                if (i2 == 6776174) {
                    TextInformationFrame textInformationFrameM12650fZsNJMl8 = m12650fZsNJMl(iM8268zyhKqkFVOX, "TCON", parsableByteArray);
                    parsableByteArray.m8246x6428a58a(iM8264jtfZsNJMlC);
                    return textInformationFrameM12650fZsNJMl8;
                }
                if (i2 == 6779504) {
                    TextInformationFrame textInformationFrameM12650fZsNJMl9 = m12650fZsNJMl(iM8268zyhKqkFVOX, "TIT1", parsableByteArray);
                    parsableByteArray.m8246x6428a58a(iM8264jtfZsNJMlC);
                    return textInformationFrameM12650fZsNJMl9;
                }
            } else {
                if (iM8268zyhKqkFVOX == 1735291493) {
                    TextInformationFrame textInformationFrameM12651lCixm = m12651lCixm(parsableByteArray);
                    parsableByteArray.m8246x6428a58a(iM8264jtfZsNJMlC);
                    return textInformationFrameM12651lCixm;
                }
                if (iM8268zyhKqkFVOX == 1684632427) {
                    TextInformationFrame textInformationFrameM12649RSAaYb = m12649RSAaYb(iM8268zyhKqkFVOX, "TPOS", parsableByteArray);
                    parsableByteArray.m8246x6428a58a(iM8264jtfZsNJMlC);
                    return textInformationFrameM12649RSAaYb;
                }
                if (iM8268zyhKqkFVOX == 1953655662) {
                    TextInformationFrame textInformationFrameM12649RSAaYb2 = m12649RSAaYb(iM8268zyhKqkFVOX, "TRCK", parsableByteArray);
                    parsableByteArray.m8246x6428a58a(iM8264jtfZsNJMlC);
                    return textInformationFrameM12649RSAaYb2;
                }
                if (iM8268zyhKqkFVOX == 1953329263) {
                    Id3Frame id3FrameM12656jtfZsNJMlC = m12656jtfZsNJMlC(iM8268zyhKqkFVOX, "TBPM", parsableByteArray, true, false);
                    parsableByteArray.m8246x6428a58a(iM8264jtfZsNJMlC);
                    return id3FrameM12656jtfZsNJMlC;
                }
                if (iM8268zyhKqkFVOX == 1668311404) {
                    Id3Frame id3FrameM12656jtfZsNJMlC2 = m12656jtfZsNJMlC(iM8268zyhKqkFVOX, "TCMP", parsableByteArray, true, true);
                    parsableByteArray.m8246x6428a58a(iM8264jtfZsNJMlC);
                    return id3FrameM12656jtfZsNJMlC2;
                }
                if (iM8268zyhKqkFVOX == 1668249202) {
                    ApicFrame apicFrameM12647EcrQTnpuWeUzy = m12647EcrQTnpuWeUzy(parsableByteArray);
                    parsableByteArray.m8246x6428a58a(iM8264jtfZsNJMlC);
                    return apicFrameM12647EcrQTnpuWeUzy;
                }
                if (iM8268zyhKqkFVOX == 1631670868) {
                    TextInformationFrame textInformationFrameM12650fZsNJMl10 = m12650fZsNJMl(iM8268zyhKqkFVOX, "TPE2", parsableByteArray);
                    parsableByteArray.m8246x6428a58a(iM8264jtfZsNJMlC);
                    return textInformationFrameM12650fZsNJMl10;
                }
                if (iM8268zyhKqkFVOX == 1936682605) {
                    TextInformationFrame textInformationFrameM12650fZsNJMl11 = m12650fZsNJMl(iM8268zyhKqkFVOX, "TSOT", parsableByteArray);
                    parsableByteArray.m8246x6428a58a(iM8264jtfZsNJMlC);
                    return textInformationFrameM12650fZsNJMl11;
                }
                if (iM8268zyhKqkFVOX == 1936679276) {
                    TextInformationFrame textInformationFrameM12650fZsNJMl12 = m12650fZsNJMl(iM8268zyhKqkFVOX, "TSOA", parsableByteArray);
                    parsableByteArray.m8246x6428a58a(iM8264jtfZsNJMlC);
                    return textInformationFrameM12650fZsNJMl12;
                }
                if (iM8268zyhKqkFVOX == 1936679282) {
                    TextInformationFrame textInformationFrameM12650fZsNJMl13 = m12650fZsNJMl(iM8268zyhKqkFVOX, "TSOP", parsableByteArray);
                    parsableByteArray.m8246x6428a58a(iM8264jtfZsNJMlC);
                    return textInformationFrameM12650fZsNJMl13;
                }
                if (iM8268zyhKqkFVOX == 1936679265) {
                    TextInformationFrame textInformationFrameM12650fZsNJMl14 = m12650fZsNJMl(iM8268zyhKqkFVOX, "TSO2", parsableByteArray);
                    parsableByteArray.m8246x6428a58a(iM8264jtfZsNJMlC);
                    return textInformationFrameM12650fZsNJMl14;
                }
                if (iM8268zyhKqkFVOX == 1936679791) {
                    TextInformationFrame textInformationFrameM12650fZsNJMl15 = m12650fZsNJMl(iM8268zyhKqkFVOX, "TSOC", parsableByteArray);
                    parsableByteArray.m8246x6428a58a(iM8264jtfZsNJMlC);
                    return textInformationFrameM12650fZsNJMl15;
                }
                if (iM8268zyhKqkFVOX == 1920233063) {
                    Id3Frame id3FrameM12656jtfZsNJMlC3 = m12656jtfZsNJMlC(iM8268zyhKqkFVOX, "ITUNESADVISORY", parsableByteArray, false, false);
                    parsableByteArray.m8246x6428a58a(iM8264jtfZsNJMlC);
                    return id3FrameM12656jtfZsNJMlC3;
                }
                if (iM8268zyhKqkFVOX == 1885823344) {
                    Id3Frame id3FrameM12656jtfZsNJMlC4 = m12656jtfZsNJMlC(iM8268zyhKqkFVOX, "ITUNESGAPLESS", parsableByteArray, false, true);
                    parsableByteArray.m8246x6428a58a(iM8264jtfZsNJMlC);
                    return id3FrameM12656jtfZsNJMlC4;
                }
                if (iM8268zyhKqkFVOX == 1936683886) {
                    TextInformationFrame textInformationFrameM12650fZsNJMl16 = m12650fZsNJMl(iM8268zyhKqkFVOX, "TVSHOWSORT", parsableByteArray);
                    parsableByteArray.m8246x6428a58a(iM8264jtfZsNJMlC);
                    return textInformationFrameM12650fZsNJMl16;
                }
                if (iM8268zyhKqkFVOX == 1953919848) {
                    TextInformationFrame textInformationFrameM12650fZsNJMl17 = m12650fZsNJMl(iM8268zyhKqkFVOX, "TVSHOW", parsableByteArray);
                    parsableByteArray.m8246x6428a58a(iM8264jtfZsNJMlC);
                    return textInformationFrameM12650fZsNJMl17;
                }
                if (iM8268zyhKqkFVOX == 757935405) {
                    Id3Frame id3FrameM12657qkFVOXoBRSAaY = m12657qkFVOXoBRSAaY(parsableByteArray, iM8264jtfZsNJMlC);
                    parsableByteArray.m8246x6428a58a(iM8264jtfZsNJMlC);
                    return id3FrameM12657qkFVOXoBRSAaY;
                }
            }
            Log.m8162EcrQTnpuWeUzy("MetadataUtil", "Skipped unknown metadata entry: " + Atom.m12546zyhKqkFVOX(iM8268zyhKqkFVOX));
            parsableByteArray.m8246x6428a58a(iM8264jtfZsNJMlC);
            return null;
        } catch (Throwable th) {
            parsableByteArray.m8246x6428a58a(iM8264jtfZsNJMlC);
            throw th;
        }
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static MdtaMetadataEntry m12653puWeUzyhK(ParsableByteArray parsableByteArray, int i, String str) {
        while (true) {
            int iM8264jtfZsNJMlC = parsableByteArray.m8264jtfZsNJMlC();
            if (iM8264jtfZsNJMlC >= i) {
                return null;
            }
            int iM8268zyhKqkFVOX = parsableByteArray.m8268zyhKqkFVOX();
            if (parsableByteArray.m8268zyhKqkFVOX() == 1684108385) {
                int iM8268zyhKqkFVOX2 = parsableByteArray.m8268zyhKqkFVOX();
                int iM8268zyhKqkFVOX3 = parsableByteArray.m8268zyhKqkFVOX();
                int i2 = iM8268zyhKqkFVOX - 16;
                byte[] bArr = new byte[i2];
                parsableByteArray.m8227DjtfZs(bArr, 0, i2);
                return new MdtaMetadataEntry(str, bArr, iM8268zyhKqkFVOX3, iM8268zyhKqkFVOX2);
            }
            parsableByteArray.m8246x6428a58a(iM8264jtfZsNJMlC + iM8268zyhKqkFVOX);
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static CommentFrame m12654zyhKqkFVOX(int i, ParsableByteArray parsableByteArray) {
        int iM8268zyhKqkFVOX = parsableByteArray.m8268zyhKqkFVOX();
        if (parsableByteArray.m8268zyhKqkFVOX() == 1684108385) {
            parsableByteArray.m8261ixm(8);
            String strM8260LdHgwGPDjtfZsNJM = parsableByteArray.m8260LdHgwGPDjtfZsNJM(iM8268zyhKqkFVOX - 16);
            return new CommentFrame("und", strM8260LdHgwGPDjtfZsNJM, strM8260LdHgwGPDjtfZsNJM);
        }
        Log.m8166puWeUzyhK("MetadataUtil", "Failed to parse comment attribute: " + Atom.m12546zyhKqkFVOX(i));
        return null;
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static void m12655YbLdHgwGPDjtfZsN(int i, GaplessInfoHolder gaplessInfoHolder, Format.Builder builder) {
        if (i == 1 && gaplessInfoHolder.m12165zyhKqkFVOX()) {
            builder.m7469ixm(gaplessInfoHolder.f11839zyhKqkFVOX).m7473Cixm(gaplessInfoHolder.f11838EcrQTnpuWeUzy);
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static Id3Frame m12656jtfZsNJMlC(int i, String str, ParsableByteArray parsableByteArray, boolean z, boolean z2) {
        int iM12658oBRSAaY = m12658oBRSAaY(parsableByteArray);
        if (z2) {
            iM12658oBRSAaY = Math.min(1, iM12658oBRSAaY);
        }
        if (iM12658oBRSAaY >= 0) {
            return z ? new TextInformationFrame(str, null, TnpuWeUzyhK.m22172hKqkFVOX(Integer.toString(iM12658oBRSAaY))) : new CommentFrame("und", str, Integer.toString(iM12658oBRSAaY));
        }
        Log.m8166puWeUzyhK("MetadataUtil", "Failed to parse uint8 attribute: " + Atom.m12546zyhKqkFVOX(i));
        return null;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static Id3Frame m12657qkFVOXoBRSAaY(ParsableByteArray parsableByteArray, int i) {
        String strM8260LdHgwGPDjtfZsNJM = null;
        String strM8260LdHgwGPDjtfZsNJM2 = null;
        int i2 = -1;
        int i3 = -1;
        while (parsableByteArray.m8264jtfZsNJMlC() < i) {
            int iM8264jtfZsNJMlC = parsableByteArray.m8264jtfZsNJMlC();
            int iM8268zyhKqkFVOX = parsableByteArray.m8268zyhKqkFVOX();
            int iM8268zyhKqkFVOX2 = parsableByteArray.m8268zyhKqkFVOX();
            parsableByteArray.m8261ixm(4);
            if (iM8268zyhKqkFVOX2 == 1835360622) {
                strM8260LdHgwGPDjtfZsNJM = parsableByteArray.m8260LdHgwGPDjtfZsNJM(iM8268zyhKqkFVOX - 12);
            } else if (iM8268zyhKqkFVOX2 == 1851878757) {
                strM8260LdHgwGPDjtfZsNJM2 = parsableByteArray.m8260LdHgwGPDjtfZsNJM(iM8268zyhKqkFVOX - 12);
            } else {
                if (iM8268zyhKqkFVOX2 == 1684108385) {
                    i2 = iM8264jtfZsNJMlC;
                    i3 = iM8268zyhKqkFVOX;
                }
                parsableByteArray.m8261ixm(iM8268zyhKqkFVOX - 12);
            }
        }
        if (strM8260LdHgwGPDjtfZsNJM == null || strM8260LdHgwGPDjtfZsNJM2 == null || i2 == -1) {
            return null;
        }
        parsableByteArray.m8246x6428a58a(i2);
        parsableByteArray.m8261ixm(16);
        return new InternalFrame(strM8260LdHgwGPDjtfZsNJM, strM8260LdHgwGPDjtfZsNJM2, parsableByteArray.m8260LdHgwGPDjtfZsNJM(i3 - 16));
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static int m12658oBRSAaY(ParsableByteArray parsableByteArray) {
        int iM8268zyhKqkFVOX = parsableByteArray.m8268zyhKqkFVOX();
        if (parsableByteArray.m8268zyhKqkFVOX() == 1684108385) {
            parsableByteArray.m8261ixm(8);
            int i = iM8268zyhKqkFVOX - 16;
            if (i == 1) {
                return parsableByteArray.m8236EcrQTnpuWeU();
            }
            if (i == 2) {
                return parsableByteArray.m8233OXoBRS();
            }
            if (i == 3) {
                return parsableByteArray.m8242eUzyhK();
            }
            if (i == 4 && (parsableByteArray.m8230fZsNJMl() & 128) == 0) {
                return parsableByteArray.m8247OXoBRSAa();
            }
        }
        Log.m8166puWeUzyhK("MetadataUtil", "Failed to parse data atom to int");
        return -1;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static TextInformationFrame m12650fZsNJMl(int i, String str, ParsableByteArray parsableByteArray) {
        int iM8268zyhKqkFVOX = parsableByteArray.m8268zyhKqkFVOX();
        if (parsableByteArray.m8268zyhKqkFVOX() == 1684108385) {
            parsableByteArray.m8261ixm(8);
            return new TextInformationFrame(str, null, TnpuWeUzyhK.m22172hKqkFVOX(parsableByteArray.m8260LdHgwGPDjtfZsNJM(iM8268zyhKqkFVOX - 16)));
        }
        Log.m8166puWeUzyhK("MetadataUtil", wpHIHuNE.GLsIezm + Atom.m12546zyhKqkFVOX(i));
        return null;
    }
}
