package androidx.webkit.internal;

import androidx.webkit.Profile;
import androidx.webkit.ProfileStore;
import com.dev47apps.obsdroidcam.AaYbLdHg;
import java.lang.reflect.InvocationHandler;
import java.util.List;
import org.chromium.support_lib_boundary.ProfileBoundaryInterface;
import org.chromium.support_lib_boundary.ProfileStoreBoundaryInterface;

/* JADX INFO: loaded from: classes.dex */
public class ProfileStoreImpl implements ProfileStore {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static ProfileStore f15469EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final ProfileStoreBoundaryInterface f15470zyhKqkFVOX;

    public ProfileStoreImpl(ProfileStoreBoundaryInterface profileStoreBoundaryInterface) {
        this.f15470zyhKqkFVOX = profileStoreBoundaryInterface;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static ProfileStore m15562zyhKqkFVOX() {
        if (f15469EcrQTnpuWeUzy == null) {
            f15469EcrQTnpuWeUzy = new ProfileStoreImpl(WebViewGlueCommunicator.m15579RSAaYb().getProfileStore());
        }
        return f15469EcrQTnpuWeUzy;
    }

    @Override // androidx.webkit.ProfileStore
    public boolean deleteProfile(String str) {
        if (WebViewFeatureInternal.f15528Cixm.mo15545ixm()) {
            return this.f15470zyhKqkFVOX.deleteProfile(str);
        }
        throw WebViewFeatureInternal.m15577zyhKqkFVOX();
    }

    @Override // androidx.webkit.ProfileStore
    public List getAllProfileNames() {
        if (WebViewFeatureInternal.f15528Cixm.mo15545ixm()) {
            return this.f15470zyhKqkFVOX.getAllProfileNames();
        }
        throw WebViewFeatureInternal.m15577zyhKqkFVOX();
    }

    @Override // androidx.webkit.ProfileStore
    public Profile getOrCreateProfile(String str) {
        if (WebViewFeatureInternal.f15528Cixm.mo15545ixm()) {
            return new ProfileImpl((ProfileBoundaryInterface) AaYbLdHg.m25125zyhKqkFVOX(ProfileBoundaryInterface.class, this.f15470zyhKqkFVOX.getOrCreateProfile(str)));
        }
        throw WebViewFeatureInternal.m15577zyhKqkFVOX();
    }

    @Override // androidx.webkit.ProfileStore
    public Profile getProfile(String str) {
        if (!WebViewFeatureInternal.f15528Cixm.mo15545ixm()) {
            throw WebViewFeatureInternal.m15577zyhKqkFVOX();
        }
        InvocationHandler profile = this.f15470zyhKqkFVOX.getProfile(str);
        if (profile != null) {
            return new ProfileImpl((ProfileBoundaryInterface) AaYbLdHg.m25125zyhKqkFVOX(ProfileBoundaryInterface.class, profile));
        }
        return null;
    }

    private ProfileStoreImpl() {
        this.f15470zyhKqkFVOX = null;
    }
}
