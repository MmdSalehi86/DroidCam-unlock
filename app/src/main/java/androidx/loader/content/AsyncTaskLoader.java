package androidx.loader.content;

import android.os.Handler;
import android.os.SystemClock;
import androidx.core.os.OperationCanceledException;
import androidx.core.util.TimeUtils;
import androidx.media3.extractor.mkv.JBT.OinyKsWeRKQE;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public abstract class AsyncTaskLoader<D> extends Loader<D> {

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public volatile LoadTask f7048DjtfZs;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final Executor f7049fZsNJMl;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public Handler f7050RSAaYbLdHgwGP;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public long f7051qkFVOXoB;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public volatile LoadTask f7052YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public long f7053zyhKq;

    public final class LoadTask extends ModernAsyncTask<Void, Void, D> implements Runnable {

        /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
        public boolean f7054XoBRSAaYbLdHgw;

        /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
        public final CountDownLatch f7056Cixm = new CountDownLatch(1);

        public LoadTask() {
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f7054XoBRSAaYbLdHgw = false;
            AsyncTaskLoader.this.m7266LdHgwGPDjtfZsNJM();
        }

        @Override // androidx.loader.content.ModernAsyncTask
        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public void mo7271lCixm(Object obj) {
            try {
                AsyncTaskLoader.this.m7262RSAaY(this, obj);
            } finally {
                this.f7056Cixm.countDown();
            }
        }

        @Override // androidx.loader.content.ModernAsyncTask
        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public void mo7272puWeUzyhK(Object obj) {
            try {
                AsyncTaskLoader.this.m7261VOXoBRSAa(this, obj);
            } finally {
                this.f7056Cixm.countDown();
            }
        }

        @Override // androidx.loader.content.ModernAsyncTask
        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Object mo7270EcrQTnpuWeUzy(Void... voidArr) {
            try {
                return AsyncTaskLoader.this.m7264ZsNJMlCixm();
            } catch (OperationCanceledException e) {
                if (m7308jtfZsNJMlC()) {
                    return null;
                }
                throw e;
            }
        }
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public void mo7259lCixm(Object obj) {
    }

    @Override // androidx.loader.content.Loader
    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public void mo7260EcrQTnpuWeU() {
        super.mo7260EcrQTnpuWeU();
        m7281EcrQTnpuWeUzy();
        this.f7052YbLdHgwGPDjtfZsN = new LoadTask();
        m7266LdHgwGPDjtfZsNJM();
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public void m7261VOXoBRSAa(LoadTask loadTask, Object obj) {
        mo7259lCixm(obj);
        if (this.f7048DjtfZs == loadTask) {
            m7286lCixm();
            this.f7053zyhKq = SystemClock.uptimeMillis();
            this.f7048DjtfZs = null;
            m7297oBRSAaY();
            m7266LdHgwGPDjtfZsNJM();
        }
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public void m7262RSAaY(LoadTask loadTask, Object obj) {
        if (this.f7052YbLdHgwGPDjtfZsN != loadTask) {
            m7261VOXoBRSAa(loadTask, obj);
            return;
        }
        if (m7284fZsNJMl()) {
            mo7259lCixm(obj);
            return;
        }
        m7291ixm();
        this.f7053zyhKq = SystemClock.uptimeMillis();
        this.f7052YbLdHgwGPDjtfZsN = null;
        mo7278jtfZsNJMlC(obj);
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public abstract Object mo7263zyhKqkFVO();

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public Object m7264ZsNJMlCixm() {
        return mo7263zyhKqkFVO();
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public void mo7265EcrQTnpuWeUz() {
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public void m7266LdHgwGPDjtfZsNJM() {
        if (this.f7048DjtfZs != null || this.f7052YbLdHgwGPDjtfZsN == null) {
            return;
        }
        if (this.f7052YbLdHgwGPDjtfZsN.f7054XoBRSAaYbLdHgw) {
            this.f7052YbLdHgwGPDjtfZsN.f7054XoBRSAaYbLdHgw = false;
            this.f7050RSAaYbLdHgwGP.removeCallbacks(this.f7052YbLdHgwGPDjtfZsN);
        }
        if (this.f7051qkFVOXoB <= 0 || SystemClock.uptimeMillis() >= this.f7053zyhKq + this.f7051qkFVOXoB) {
            this.f7052YbLdHgwGPDjtfZsN.m7305ixm(this.f7049fZsNJMl, null);
        } else {
            this.f7052YbLdHgwGPDjtfZsN.f7054XoBRSAaYbLdHgw = true;
            this.f7050RSAaYbLdHgwGP.postAtTime(this.f7052YbLdHgwGPDjtfZsN, this.f7053zyhKq + this.f7051qkFVOXoB);
        }
    }

    @Override // androidx.loader.content.Loader
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public boolean mo7267zyhKq() {
        if (this.f7052YbLdHgwGPDjtfZsN == null) {
            return false;
        }
        if (!this.f7073oBRSAaY) {
            this.f7069puWeUzyhK = true;
        }
        if (this.f7048DjtfZs != null) {
            if (this.f7052YbLdHgwGPDjtfZsN.f7054XoBRSAaYbLdHgw) {
                this.f7052YbLdHgwGPDjtfZsN.f7054XoBRSAaYbLdHgw = false;
                this.f7050RSAaYbLdHgwGP.removeCallbacks(this.f7052YbLdHgwGPDjtfZsN);
            }
            this.f7052YbLdHgwGPDjtfZsN = null;
            return false;
        }
        if (this.f7052YbLdHgwGPDjtfZsN.f7054XoBRSAaYbLdHgw) {
            this.f7052YbLdHgwGPDjtfZsN.f7054XoBRSAaYbLdHgw = false;
            this.f7050RSAaYbLdHgwGP.removeCallbacks(this.f7052YbLdHgwGPDjtfZsN);
            this.f7052YbLdHgwGPDjtfZsN = null;
            return false;
        }
        boolean zM7306zyhKqkFVOX = this.f7052YbLdHgwGPDjtfZsN.m7306zyhKqkFVOX(false);
        if (zM7306zyhKqkFVOX) {
            this.f7048DjtfZs = this.f7052YbLdHgwGPDjtfZsN;
            mo7265EcrQTnpuWeUz();
        }
        this.f7052YbLdHgwGPDjtfZsN = null;
        return zM7306zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public boolean m7269jtfZsNJMlC() {
        return this.f7048DjtfZs != null;
    }

    @Override // androidx.loader.content.Loader
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public void mo7268qkFVOXoBRSAaY(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.mo7268qkFVOXoBRSAaY(str, fileDescriptor, printWriter, strArr);
        if (this.f7052YbLdHgwGPDjtfZsN != null) {
            printWriter.print(str);
            printWriter.print(OinyKsWeRKQE.gcyGcnyPi);
            printWriter.print(this.f7052YbLdHgwGPDjtfZsN);
            printWriter.print(" waiting=");
            printWriter.println(this.f7052YbLdHgwGPDjtfZsN.f7054XoBRSAaYbLdHgw);
        }
        if (this.f7048DjtfZs != null) {
            printWriter.print(str);
            printWriter.print("mCancellingTask=");
            printWriter.print(this.f7048DjtfZs);
            printWriter.print(" waiting=");
            printWriter.println(this.f7048DjtfZs.f7054XoBRSAaYbLdHgw);
        }
        if (this.f7051qkFVOXoB != 0) {
            printWriter.print(str);
            printWriter.print("mUpdateThrottle=");
            TimeUtils.m4760ixm(this.f7051qkFVOXoB, printWriter);
            printWriter.print(" mLastLoadCompleteTime=");
            TimeUtils.m4758EcrQTnpuWeUzy(this.f7053zyhKq, SystemClock.uptimeMillis(), printWriter);
            printWriter.println();
        }
    }
}
