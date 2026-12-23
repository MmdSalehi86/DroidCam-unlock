package androidx.privacysandbox.ads.adservices.topics;

import com.dev47apps.obsdroidcam.AbstractC1710jtfZsNJM;
import com.dev47apps.obsdroidcam.AbstractC1783HgwGPDjt;
import com.dev47apps.obsdroidcam.N;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Landroidx/privacysandbox/ads/adservices/topics/GetTopicsResponseHelper;", "", "<init>", "()V", "Landroid/adservices/topics/GetTopicsResponse;", "response", "Landroidx/privacysandbox/ads/adservices/topics/GetTopicsResponse;", "㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò", "(Landroid/adservices/topics/GetTopicsResponse;)Landroidx/privacysandbox/ads/adservices/topics/GetTopicsResponse;", "ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý", "ads-adservices_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class GetTopicsResponseHelper {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final GetTopicsResponseHelper f13770zyhKqkFVOX = new GetTopicsResponseHelper();

    private GetTopicsResponseHelper() {
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final GetTopicsResponse m13589EcrQTnpuWeUzy(android.adservices.topics.GetTopicsResponse response) {
        N.m18278jtfZsNJMlC(response, "response");
        ArrayList arrayList = new ArrayList();
        Iterator it = response.getTopics().iterator();
        while (it.hasNext()) {
            android.adservices.topics.Topic topicM23174zyhKqkFVOX = AbstractC1710jtfZsNJM.m23174zyhKqkFVOX(it.next());
            arrayList.add(new Topic(topicM23174zyhKqkFVOX.getTaxonomyVersion(), topicM23174zyhKqkFVOX.getModelVersion(), topicM23174zyhKqkFVOX.getTopicId()));
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = response.getEncryptedTopics().iterator();
        while (it2.hasNext()) {
            android.adservices.topics.EncryptedTopic encryptedTopicM23458zyhKqkFVOX = AbstractC1783HgwGPDjt.m23458zyhKqkFVOX(it2.next());
            byte[] encryptedTopic = encryptedTopicM23458zyhKqkFVOX.getEncryptedTopic();
            N.m18281oBRSAaY(encryptedTopic, "encryptedTopic.encryptedTopic");
            String keyIdentifier = encryptedTopicM23458zyhKqkFVOX.getKeyIdentifier();
            N.m18281oBRSAaY(keyIdentifier, "encryptedTopic.keyIdentifier");
            byte[] encapsulatedKey = encryptedTopicM23458zyhKqkFVOX.getEncapsulatedKey();
            N.m18281oBRSAaY(encapsulatedKey, "encryptedTopic.encapsulatedKey");
            arrayList2.add(new EncryptedTopic(encryptedTopic, keyIdentifier, encapsulatedKey));
        }
        return new GetTopicsResponse(arrayList, arrayList2);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final GetTopicsResponse m13590zyhKqkFVOX(android.adservices.topics.GetTopicsResponse response) {
        N.m18278jtfZsNJMlC(response, "response");
        ArrayList arrayList = new ArrayList();
        Iterator it = response.getTopics().iterator();
        while (it.hasNext()) {
            android.adservices.topics.Topic topicM23174zyhKqkFVOX = AbstractC1710jtfZsNJM.m23174zyhKqkFVOX(it.next());
            arrayList.add(new Topic(topicM23174zyhKqkFVOX.getTaxonomyVersion(), topicM23174zyhKqkFVOX.getModelVersion(), topicM23174zyhKqkFVOX.getTopicId()));
        }
        return new GetTopicsResponse(arrayList);
    }
}
