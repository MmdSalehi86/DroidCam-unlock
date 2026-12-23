package androidx.room;

import androidx.arch.core.executor.ArchTaskExecutor;
import androidx.p002lifecycle.LiveData;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
class RoomTrackingLiveData<T> extends LiveData<T> {

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final RoomDatabase f14648DjtfZs;

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final InvalidationTracker.Observer f14649EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public final Runnable f14650lCixm;

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final AtomicBoolean f14651DjtfZsNJMl;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final InvalidationLiveDataContainer f14652RSAaYbLdHgwGP;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final boolean f14653qkFVOXoB;

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final Runnable f14654ixm;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final Callable f14655zyhKq;

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final AtomicBoolean f14656OXoBRSAaYbL;

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final AtomicBoolean f14657zyhKqkFVOX;

    /* JADX INFO: renamed from: androidx.room.RoomTrackingLiveData$1, reason: invalid class name */
    public class AnonymousClass1 implements Runnable {

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final /* synthetic */ RoomTrackingLiveData f14658hKqkFVOX;

        /* JADX WARN: Bottom block not found for handler: all -> 0x003b */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void run() {
            boolean z;
            if (this.f14658hKqkFVOX.f14651DjtfZsNJMl.compareAndSet(false, true)) {
                this.f14658hKqkFVOX.f14648DjtfZs.m14809lCixm().m14778EcrQTnpuWeUzy(this.f14658hKqkFVOX.f14649EcrQTnpuWeU);
            }
            do {
                if (this.f14658hKqkFVOX.f14656OXoBRSAaYbL.compareAndSet(false, true)) {
                    Object objCall = null;
                    z = false;
                    while (this.f14658hKqkFVOX.f14657zyhKqkFVOX.compareAndSet(true, false)) {
                        try {
                            objCall = this.f14658hKqkFVOX.f14655zyhKq.call();
                            z = true;
                        } catch (Exception e) {
                            throw new RuntimeException("Exception while computing database live data.", e);
                        }
                    }
                    if (z) {
                        this.f14658hKqkFVOX.mo7125qkFVOXoB(objCall);
                    }
                    this.f14658hKqkFVOX.f14656OXoBRSAaYbL.set(false);
                } else {
                    z = false;
                }
                if (!z) {
                    return;
                }
            } while (this.f14658hKqkFVOX.f14657zyhKqkFVOX.get());
        }
    }

    /* JADX INFO: renamed from: androidx.room.RoomTrackingLiveData$2, reason: invalid class name */
    public class AnonymousClass2 implements Runnable {

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final /* synthetic */ RoomTrackingLiveData f14659hKqkFVOX;

        @Override // java.lang.Runnable
        public void run() {
            boolean zM7127puWeUzyhK = this.f14659hKqkFVOX.m7127puWeUzyhK();
            if (this.f14659hKqkFVOX.f14657zyhKqkFVOX.compareAndSet(false, true) && zM7127puWeUzyhK) {
                this.f14659hKqkFVOX.m14871zyhKqkFVOX().execute(this.f14659hKqkFVOX.f14654ixm);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.room.RoomTrackingLiveData$3, reason: invalid class name */
    class AnonymousClass3 extends InvalidationTracker.Observer {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final /* synthetic */ RoomTrackingLiveData f14660EcrQTnpuWeUzy;

        @Override // androidx.room.InvalidationTracker.Observer
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public void mo14796EcrQTnpuWeUzy(Set set) {
            ArchTaskExecutor.m1635puWeUzyhK().m1644EcrQTnpuWeUzy(this.f14660EcrQTnpuWeUzy.f14650lCixm);
        }
    }

    @Override // androidx.p002lifecycle.LiveData
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public void mo7120DjtfZs() {
        super.mo7120DjtfZs();
        this.f14652RSAaYbLdHgwGP.m14775EcrQTnpuWeUzy(this);
    }

    @Override // androidx.p002lifecycle.LiveData
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public void mo7064YbLdHgwGPDjtfZsN() {
        super.mo7064YbLdHgwGPDjtfZsN();
        this.f14652RSAaYbLdHgwGP.m14776zyhKqkFVOX(this);
        m14871zyhKqkFVOX().execute(this.f14654ixm);
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public Executor m14871zyhKqkFVOX() {
        return this.f14653qkFVOXoB ? this.f14648DjtfZs.m14806DjtfZs() : this.f14648DjtfZs.m14817YbLdHgwGPDjtfZsN();
    }
}
