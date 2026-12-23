package androidx.media3.exoplayer.drm;

import android.media.DeniedByServerException;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaDrm;
import android.media.NotProvisionedException;
import android.media.UnsupportedSchemeException;
import android.media.metrics.LogSessionId;
import android.text.TextUtils;
import androidx.media3.common.C;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.analytics.PlayerId;
import androidx.media3.exoplayer.drm.ExoMediaDrm;
import androidx.media3.exoplayer.drm.FrameworkMediaDrm;
import androidx.media3.extractor.mp4.PsshAtomUtil;
import com.dev47apps.obsdroidcam.AbstractC1905gwGPDjtfZsNJMlC;
import com.dev47apps.obsdroidcam.AbstractC2498yhKqkFVOX;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public final class FrameworkMediaDrm implements ExoMediaDrm {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final ExoMediaDrm.Provider f9811RSAaYb = new ExoMediaDrm.Provider() { // from class: com.dev47apps.obsdroidcam.ᦪÐዘbቋÓ㰮LₜdᐋHốì㤈g㧝wẺá㐩GᯥPᏯD㚊j㓉ÇᶆtᲰâ㹨ÛᴜfᯝÁ㸑à㹚Z㦿èṙÙⷑsᑠN
        @Override // androidx.media3.exoplayer.drm.ExoMediaDrm.Provider
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public final ExoMediaDrm mo10237zyhKqkFVOX(UUID uuid) {
            return FrameworkMediaDrm.m10242EcrQTnpuWeU(uuid);
        }
    };

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final MediaDrm f9812EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public int f9813ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final UUID f9814zyhKqkFVOX;

    public static class Api31 {
        private Api31() {
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public static void m10258EcrQTnpuWeUzy(MediaDrm mediaDrm, byte[] bArr, PlayerId playerId) {
            LogSessionId logSessionIdM9762zyhKqkFVOX = playerId.m9762zyhKqkFVOX();
            if (logSessionIdM9762zyhKqkFVOX.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
                return;
            }
            AbstractC1905gwGPDjtfZsNJMlC.m24048zyhKqkFVOX(Assertions.m8066oBRSAaY(mediaDrm.getPlaybackComponent(bArr))).setLogSessionId(logSessionIdM9762zyhKqkFVOX);
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static boolean m10259zyhKqkFVOX(MediaDrm mediaDrm, String str) {
            return mediaDrm.requiresSecureDecoder(str);
        }
    }

    public FrameworkMediaDrm(UUID uuid) {
        Assertions.m8066oBRSAaY(uuid);
        Assertions.m8057EcrQTnpuWeUzy(!C.f7159EcrQTnpuWeUzy.equals(uuid), "Use C.CLEARKEY_UUID instead");
        this.f9814zyhKqkFVOX = uuid;
        MediaDrm mediaDrm = new MediaDrm(m10245sNJMlCixm(uuid));
        this.f9812EcrQTnpuWeUzy = mediaDrm;
        this.f9813ixm = 1;
        if (C.f7160RSAaYb.equals(uuid) && m10247LdHgwGPDjtfZsNJM()) {
            m10252hKqkFVOX(mediaDrm);
        }
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public static /* synthetic */ ExoMediaDrm m10242EcrQTnpuWeU(UUID uuid) {
        try {
            return m10251jtfZsNJMlC(uuid);
        } catch (UnsupportedDrmException unused) {
            Log.m8165ixm("FrameworkMediaDrm", "Failed to instantiate a FrameworkMediaDrm for uuid: " + uuid + ".");
            return new DummyExoMediaDrm();
        }
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public static DrmInitData.SchemeData m10243VOXoBRSAa(UUID uuid, List list) {
        if (!C.f7160RSAaYb.equals(uuid)) {
            return (DrmInitData.SchemeData) list.get(0);
        }
        if (Util.f8239zyhKqkFVOX >= 28 && list.size() > 1) {
            DrmInitData.SchemeData schemeData = (DrmInitData.SchemeData) list.get(0);
            int i = 0;
            int length = 0;
            while (true) {
                if (i >= list.size()) {
                    byte[] bArr = new byte[length];
                    int i2 = 0;
                    for (int i3 = 0; i3 < list.size(); i3++) {
                        byte[] bArr2 = (byte[]) Assertions.m8066oBRSAaY(((DrmInitData.SchemeData) list.get(i3)).f7206LdHgwGPDjtfZsNJM);
                        int length2 = bArr2.length;
                        System.arraycopy(bArr2, 0, bArr, i2, length2);
                        i2 += length2;
                    }
                    return schemeData.m7382zyhKqkFVOX(bArr);
                }
                DrmInitData.SchemeData schemeData2 = (DrmInitData.SchemeData) list.get(i);
                byte[] bArr3 = (byte[]) Assertions.m8066oBRSAaY(schemeData2.f7206LdHgwGPDjtfZsNJM);
                if (!Util.m8380ixm(schemeData2.f7204RSAaY, schemeData.f7204RSAaY) || !Util.m8380ixm(schemeData2.f7203VOXoBRSAa, schemeData.f7203VOXoBRSAa) || !PsshAtomUtil.m12684ixm(bArr3)) {
                    break;
                }
                length += bArr3.length;
                i++;
            }
        }
        for (int i4 = 0; i4 < list.size(); i4++) {
            DrmInitData.SchemeData schemeData3 = (DrmInitData.SchemeData) list.get(i4);
            int iM12687qkFVOXoBRSAaY = PsshAtomUtil.m12687qkFVOXoBRSAaY((byte[]) Assertions.m8066oBRSAaY(schemeData3.f7206LdHgwGPDjtfZsNJM));
            int i5 = Util.f8239zyhKqkFVOX;
            if ((i5 < 23 && iM12687qkFVOXoBRSAaY == 0) || (i5 >= 23 && iM12687qkFVOXoBRSAaY == 1)) {
                return schemeData3;
            }
        }
        return (DrmInitData.SchemeData) list.get(0);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0058  */
    /* JADX WARN: Code duplicated, block: B:27:0x005e A[RETURN] */
    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public static byte[] m10244lCixm(UUID uuid, byte[] bArr) {
        byte[] bArrM12688oBRSAaY;
        UUID uuid2 = C.f7163oBRSAaY;
        if (uuid2.equals(uuid)) {
            byte[] bArrM12688oBRSAaY2 = PsshAtomUtil.m12688oBRSAaY(bArr, uuid);
            if (bArrM12688oBRSAaY2 != null) {
                bArr = bArrM12688oBRSAaY2;
            }
            bArr = PsshAtomUtil.m12685zyhKqkFVOX(uuid2, m10249OXoBRSAaYbL(bArr));
        }
        if (Util.f8239zyhKqkFVOX < 23 && C.f7160RSAaYb.equals(uuid)) {
            bArrM12688oBRSAaY = PsshAtomUtil.m12688oBRSAaY(bArr, uuid);
            if (bArrM12688oBRSAaY != null) {
                return bArrM12688oBRSAaY;
            }
        } else if (uuid2.equals(uuid) && "Amazon".equals(Util.f8237ixm)) {
            String str = Util.f8231RSAaYb;
            if ("AFTB".equals(str) || "AFTS".equals(str) || "AFTM".equals(str) || "AFTT".equals(str)) {
                bArrM12688oBRSAaY = PsshAtomUtil.m12688oBRSAaY(bArr, uuid);
                if (bArrM12688oBRSAaY != null) {
                    return bArrM12688oBRSAaY;
                }
            }
        }
        return bArr;
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public static UUID m10245sNJMlCixm(UUID uuid) {
        return (Util.f8239zyhKqkFVOX >= 27 || !C.f7161ixm.equals(uuid)) ? uuid : C.f7159EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public static byte[] m10246ixm(UUID uuid, byte[] bArr) {
        return C.f7161ixm.equals(uuid) ? ClearKeyUtil.m10109zyhKqkFVOX(bArr) : bArr;
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public static boolean m10247LdHgwGPDjtfZsNJM() {
        return "ASUS_Z00AD".equals(Util.f8231RSAaYb);
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public static String m10248xm(UUID uuid, String str) {
        return (Util.f8239zyhKqkFVOX < 26 && C.f7161ixm.equals(uuid) && ("video/mp4".equals(str) || "audio/mp4".equals(str))) ? "cenc" : str;
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public static byte[] m10249OXoBRSAaYbL(byte[] bArr) {
        ParsableByteArray parsableByteArray = new ParsableByteArray(bArr);
        int iM8241lCixm = parsableByteArray.m8241lCixm();
        short sM8244sNJMlCixm = parsableByteArray.m8244sNJMlCixm();
        short sM8244sNJMlCixm2 = parsableByteArray.m8244sNJMlCixm();
        if (sM8244sNJMlCixm != 1 || sM8244sNJMlCixm2 != 1) {
            Log.m8168jtfZsNJMlC("FrameworkMediaDrm", "Unexpected record count or type. Skipping LA_URL workaround.");
            return bArr;
        }
        short sM8244sNJMlCixm3 = parsableByteArray.m8244sNJMlCixm();
        Charset charset = AbstractC2498yhKqkFVOX.f23472oBRSAaY;
        String strM8228lCixm = parsableByteArray.m8228lCixm(sM8244sNJMlCixm3, charset);
        if (strM8228lCixm.contains("<LA_URL>")) {
            return bArr;
        }
        int iIndexOf = strM8228lCixm.indexOf("</DATA>");
        if (iIndexOf == -1) {
            Log.m8166puWeUzyhK("FrameworkMediaDrm", "Could not find the </DATA> tag. Skipping LA_URL workaround.");
        }
        String str = strM8228lCixm.substring(0, iIndexOf) + "<LA_URL>https://x</LA_URL>" + strM8228lCixm.substring(iIndexOf);
        int i = iM8241lCixm + 52;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        byteBufferAllocate.putInt(i);
        byteBufferAllocate.putShort(sM8244sNJMlCixm);
        byteBufferAllocate.putShort(sM8244sNJMlCixm2);
        byteBufferAllocate.putShort((short) (str.length() * 2));
        byteBufferAllocate.put(str.getBytes(charset));
        return byteBufferAllocate.array();
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public static /* synthetic */ void m10250zyhKqkFVOX(FrameworkMediaDrm frameworkMediaDrm, ExoMediaDrm.OnEventListener onEventListener, MediaDrm mediaDrm, byte[] bArr, int i, int i2, byte[] bArr2) {
        frameworkMediaDrm.getClass();
        onEventListener.mo10192zyhKqkFVOX(frameworkMediaDrm, bArr, i, i2, bArr2);
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public static FrameworkMediaDrm m10251jtfZsNJMlC(UUID uuid) throws UnsupportedDrmException {
        try {
            return new FrameworkMediaDrm(uuid);
        } catch (UnsupportedSchemeException e) {
            throw new UnsupportedDrmException(1, e);
        } catch (Exception e2) {
            throw new UnsupportedDrmException(2, e2);
        }
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public static void m10252hKqkFVOX(MediaDrm mediaDrm) {
        mediaDrm.setPropertyString("securityLevel", "L3");
    }

    @Override // androidx.media3.exoplayer.drm.ExoMediaDrm
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public Map mo10222EcrQTnpuWeUzy(byte[] bArr) {
        return this.f9812EcrQTnpuWeUzy.queryKeyStatus(bArr);
    }

    @Override // androidx.media3.exoplayer.drm.ExoMediaDrm
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public void mo10223DjtfZs(byte[] bArr) throws DeniedByServerException {
        this.f9812EcrQTnpuWeUzy.provideProvisionResponse(bArr);
    }

    @Override // androidx.media3.exoplayer.drm.ExoMediaDrm
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public ExoMediaDrm.ProvisionRequest mo10224RSAaYb() {
        MediaDrm.ProvisionRequest provisionRequest = this.f9812EcrQTnpuWeUzy.getProvisionRequest();
        return new ExoMediaDrm.ProvisionRequest(provisionRequest.getData(), provisionRequest.getDefaultUrl());
    }

    @Override // androidx.media3.exoplayer.drm.ExoMediaDrm
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
    public byte[] mo10225fZsNJMl(byte[] bArr, byte[] bArr2) {
        if (C.f7161ixm.equals(this.f9814zyhKqkFVOX)) {
            bArr2 = ClearKeyUtil.m10106EcrQTnpuWeUzy(bArr2);
        }
        return this.f9812EcrQTnpuWeUzy.provideKeyResponse(bArr, bArr2);
    }

    @Override // androidx.media3.exoplayer.drm.ExoMediaDrm
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public void mo10226lCixm(byte[] bArr) {
        this.f9812EcrQTnpuWeUzy.closeSession(bArr);
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final boolean m10253RSAaY() {
        if (!this.f9814zyhKqkFVOX.equals(C.f7160RSAaYb)) {
            return this.f9814zyhKqkFVOX.equals(C.f7161ixm);
        }
        String strM10256EcrQTnpuWeUz = m10256EcrQTnpuWeUz("version");
        return (strM10256EcrQTnpuWeUz.startsWith("v5.") || strM10256EcrQTnpuWeUz.startsWith("14.") || strM10256EcrQTnpuWeUz.startsWith("15.") || strM10256EcrQTnpuWeUz.startsWith("16.0")) ? false : true;
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final boolean m10254zyhKqkFVO() {
        return Util.f8239zyhKqkFVOX < 21 && C.f7160RSAaYb.equals(this.f9814zyhKqkFVOX) && "L3".equals(m10256EcrQTnpuWeUz("securityLevel"));
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final String m10255DjtfZsNJMl(String str) {
        if ("<LA_URL>https://x</LA_URL>".equals(str)) {
            return "";
        }
        if (Util.f8239zyhKqkFVOX >= 33 && "https://default.url".equals(str)) {
            String strM10256EcrQTnpuWeUz = m10256EcrQTnpuWeUz("version");
            if (Objects.equals(strM10256EcrQTnpuWeUz, "1.2") || Objects.equals(strM10256EcrQTnpuWeUz, "aidl-1")) {
                return "";
            }
        }
        return str;
    }

    @Override // androidx.media3.exoplayer.drm.ExoMediaDrm
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP */
    public int mo10227RSAaYbLdHgwGP() {
        return 2;
    }

    @Override // androidx.media3.exoplayer.drm.ExoMediaDrm
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public ExoMediaDrm.KeyRequest mo10228qkFVOXoB(byte[] bArr, List list, int i, HashMap map) throws NotProvisionedException {
        DrmInitData.SchemeData schemeDataM10243VOXoBRSAa;
        byte[] bArrM10244lCixm;
        String strM10248xm;
        if (list != null) {
            schemeDataM10243VOXoBRSAa = m10243VOXoBRSAa(this.f9814zyhKqkFVOX, list);
            bArrM10244lCixm = m10244lCixm(this.f9814zyhKqkFVOX, (byte[]) Assertions.m8066oBRSAaY(schemeDataM10243VOXoBRSAa.f7206LdHgwGPDjtfZsNJM));
            strM10248xm = m10248xm(this.f9814zyhKqkFVOX, schemeDataM10243VOXoBRSAa.f7204RSAaY);
        } else {
            schemeDataM10243VOXoBRSAa = null;
            bArrM10244lCixm = null;
            strM10248xm = null;
        }
        MediaDrm.KeyRequest keyRequest = this.f9812EcrQTnpuWeUzy.getKeyRequest(bArr, bArrM10244lCixm, strM10248xm, i, map);
        byte[] bArrM10246ixm = m10246ixm(this.f9814zyhKqkFVOX, keyRequest.getData());
        String strM10255DjtfZsNJMl = m10255DjtfZsNJMl(keyRequest.getDefaultUrl());
        if (TextUtils.isEmpty(strM10255DjtfZsNJMl) && schemeDataM10243VOXoBRSAa != null && !TextUtils.isEmpty(schemeDataM10243VOXoBRSAa.f7203VOXoBRSAa)) {
            strM10255DjtfZsNJMl = schemeDataM10243VOXoBRSAa.f7203VOXoBRSAa;
        }
        return new ExoMediaDrm.KeyRequest(bArrM10246ixm, strM10255DjtfZsNJMl, Util.f8239zyhKqkFVOX >= 23 ? keyRequest.getRequestType() : BRSAaYbLdHgw.MUTABLE_FLAG_MASK);
    }

    @Override // androidx.media3.exoplayer.drm.ExoMediaDrm
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public synchronized void mo10229ixm() {
        int i = this.f9813ixm - 1;
        this.f9813ixm = i;
        if (i == 0) {
            this.f9812EcrQTnpuWeUzy.release();
        }
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public String m10256EcrQTnpuWeUz(String str) {
        return this.f9812EcrQTnpuWeUzy.getPropertyString(str);
    }

    @Override // androidx.media3.exoplayer.drm.ExoMediaDrm
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public void mo10230puWeUzyhK(byte[] bArr, byte[] bArr2) {
        this.f9812EcrQTnpuWeUzy.restoreKeys(bArr, bArr2);
    }

    @Override // androidx.media3.exoplayer.drm.ExoMediaDrm
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public synchronized void mo10231zyhKqkFVOX() {
        Assertions.m8065qkFVOXoBRSAaY(this.f9813ixm > 0);
        this.f9813ixm++;
    }

    @Override // androidx.media3.exoplayer.drm.ExoMediaDrm
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public void mo10232YbLdHgwGPDjtfZsN(final ExoMediaDrm.OnEventListener onEventListener) {
        this.f9812EcrQTnpuWeUzy.setOnEventListener(onEventListener == null ? null : new MediaDrm.OnEventListener() { // from class: com.dev47apps.obsdroidcam.㥜ºᬲEᓲc㽮r㻗îᨌQἳø㥆T㘷n㳓Ìᶇpᒧu㮮WᲕõᳺeធUᡉÈ㶎ÉᶐÚᡩz㟳ûᦡyᠣÅチÃ㸄Ä㡵ï㕨ÝㆥhᏡô㱢K㹴Ï
            @Override // android.media.MediaDrm.OnEventListener
            public final void onEvent(MediaDrm mediaDrm, byte[] bArr, int i, int i2, byte[] bArr2) {
                FrameworkMediaDrm.m10250zyhKqkFVOX(this.f23055zyhKqkFVOX, onEventListener, mediaDrm, bArr, i, i2, bArr2);
            }
        });
    }

    @Override // androidx.media3.exoplayer.drm.ExoMediaDrm
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q */
    public void mo10233zyhKq(byte[] bArr, PlayerId playerId) {
        if (Util.f8239zyhKqkFVOX >= 31) {
            try {
                Api31.m10258EcrQTnpuWeUzy(this.f9812EcrQTnpuWeUzy, bArr, playerId);
            } catch (UnsupportedOperationException unused) {
                Log.m8166puWeUzyhK("FrameworkMediaDrm", "setLogSessionId failed.");
            }
        }
    }

    @Override // androidx.media3.exoplayer.drm.ExoMediaDrm
    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public FrameworkCryptoConfig mo10236oBRSAaY(byte[] bArr) {
        return new FrameworkCryptoConfig(m10245sNJMlCixm(this.f9814zyhKqkFVOX), bArr, m10254zyhKqkFVO());
    }

    @Override // androidx.media3.exoplayer.drm.ExoMediaDrm
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public byte[] mo10234jtfZsNJMlC() {
        return this.f9812EcrQTnpuWeUzy.openSession();
    }

    @Override // androidx.media3.exoplayer.drm.ExoMediaDrm
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public boolean mo10235qkFVOXoBRSAaY(byte[] bArr, String str) throws Throwable {
        boolean zRequiresSecureDecoderComponent;
        if (Util.f8239zyhKqkFVOX < 31 || !m10253RSAaY()) {
            MediaCrypto mediaCrypto = null;
            try {
                MediaCrypto mediaCrypto2 = new MediaCrypto(this.f9814zyhKqkFVOX, bArr);
                try {
                    zRequiresSecureDecoderComponent = mediaCrypto2.requiresSecureDecoderComponent(str);
                    mediaCrypto2.release();
                } catch (MediaCryptoException unused) {
                    mediaCrypto = mediaCrypto2;
                    if (mediaCrypto != null) {
                        mediaCrypto.release();
                    }
                    zRequiresSecureDecoderComponent = true;
                } catch (Throwable th) {
                    th = th;
                    mediaCrypto = mediaCrypto2;
                    if (mediaCrypto != null) {
                        mediaCrypto.release();
                    }
                    throw th;
                }
            } catch (MediaCryptoException unused2) {
            } catch (Throwable th2) {
                th = th2;
            }
        } else {
            zRequiresSecureDecoderComponent = Api31.m10259zyhKqkFVOX(this.f9812EcrQTnpuWeUzy, str);
        }
        return zRequiresSecureDecoderComponent && !m10254zyhKqkFVO();
    }
}
