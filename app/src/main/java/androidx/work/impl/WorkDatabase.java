package androidx.work.impl;

import android.content.Context;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import androidx.sqlite.db.framework.FrameworkSQLiteOpenHelperFactory;
import androidx.work.impl.model.DependencyDao;
import androidx.work.impl.model.PreferenceDao;
import androidx.work.impl.model.RawWorkInfoDao;
import androidx.work.impl.model.SystemIdInfoDao;
import androidx.work.impl.model.WorkNameDao;
import androidx.work.impl.model.WorkProgressDao;
import androidx.work.impl.model.WorkSpecDao;
import androidx.work.impl.model.WorkTagDao;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public abstract class WorkDatabase extends RoomDatabase {

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static final long f15736DjtfZs = TimeUnit.DAYS.toMillis(1);

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public static WorkDatabase m15760lCixm(final Context context, Executor executor, boolean z) {
        RoomDatabase.Builder builderM14803zyhKqkFVOX;
        if (z) {
            builderM14803zyhKqkFVOX = Room.m14802ixm(context, WorkDatabase.class).m14826ixm();
        } else {
            builderM14803zyhKqkFVOX = Room.m14803zyhKqkFVOX(context, WorkDatabase.class, WorkDatabasePathHelper.m15773RSAaYb());
            builderM14803zyhKqkFVOX.m14828jtfZsNJMlC(new SupportSQLiteOpenHelper.Factory() { // from class: androidx.work.impl.WorkDatabase.1
                @Override // androidx.sqlite.db.SupportSQLiteOpenHelper.Factory
                /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
                public SupportSQLiteOpenHelper mo14875zyhKqkFVOX(SupportSQLiteOpenHelper.Configuration configuration) {
                    SupportSQLiteOpenHelper.Configuration.Builder builderM14940zyhKqkFVOX = SupportSQLiteOpenHelper.Configuration.m14940zyhKqkFVOX(context);
                    builderM14940zyhKqkFVOX.m14943ixm(configuration.f14736EcrQTnpuWeUzy).m14941EcrQTnpuWeUzy(configuration.f14738ixm).m14942RSAaYb(true);
                    return new FrameworkSQLiteOpenHelperFactory().mo14875zyhKqkFVOX(builderM14940zyhKqkFVOX.m14944zyhKqkFVOX());
                }
            });
        }
        return (WorkDatabase) builderM14803zyhKqkFVOX.m14829qkFVOXoBRSAaY(executor).m14827zyhKqkFVOX(m15761sNJMlCixm()).m14824EcrQTnpuWeUzy(WorkDatabaseMigrations.f15741zyhKqkFVOX).m14824EcrQTnpuWeUzy(new WorkDatabaseMigrations.RescheduleMigration(context, 2, 3)).m14824EcrQTnpuWeUzy(WorkDatabaseMigrations.f15738EcrQTnpuWeUzy).m14824EcrQTnpuWeUzy(WorkDatabaseMigrations.f15740ixm).m14824EcrQTnpuWeUzy(new WorkDatabaseMigrations.RescheduleMigration(context, 5, 6)).m14824EcrQTnpuWeUzy(WorkDatabaseMigrations.f15739RSAaYb).m14824EcrQTnpuWeUzy(WorkDatabaseMigrations.f15744oBRSAaY).m14824EcrQTnpuWeUzy(WorkDatabaseMigrations.f15742jtfZsNJMlC).m14824EcrQTnpuWeUzy(new WorkDatabaseMigrations.WorkMigration9To10(context)).m14824EcrQTnpuWeUzy(new WorkDatabaseMigrations.RescheduleMigration(context, 10, 11)).m14824EcrQTnpuWeUzy(WorkDatabaseMigrations.f15743qkFVOXoBRSAaY).m14830oBRSAaY().m14825RSAaYb();
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public static RoomDatabase.Callback m15761sNJMlCixm() {
        return new RoomDatabase.Callback() { // from class: androidx.work.impl.WorkDatabase.2
            @Override // androidx.room.RoomDatabase.Callback
            /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
            public void mo14832ixm(SupportSQLiteDatabase supportSQLiteDatabase) {
                super.mo14832ixm(supportSQLiteDatabase);
                supportSQLiteDatabase.mo14935qkFVOXoBRSAaY();
                try {
                    supportSQLiteDatabase.mo14926EcrQTnpuWeU(WorkDatabase.m15763hKqkFVOX());
                    supportSQLiteDatabase.mo14936jtfZsNJMlC();
                } finally {
                    supportSQLiteDatabase.mo14927XoBRSAaYbLdHgw();
                }
            }
        };
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public static long m15762AaYbLdHgwGPDjtfZ() {
        return System.currentTimeMillis() - f15736DjtfZs;
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public static String m15763hKqkFVOX() {
        return "DELETE FROM workspec WHERE state IN (2, 3, 5) AND (period_start_time + minimum_retention_duration) < " + m15762AaYbLdHgwGPDjtfZ() + " AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))";
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public abstract WorkTagDao mo15764lCixm();

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public abstract RawWorkInfoDao mo15765VOXoBRSAa();

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public abstract SystemIdInfoDao mo15766RSAaY();

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public abstract WorkSpecDao mo15767zyhKqkFVO();

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public abstract PreferenceDao mo15768EcrQTnpuWeUz();

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public abstract WorkNameDao mo15769LdHgwGPDjtfZsNJM();

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public abstract DependencyDao mo15770xm();

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public abstract WorkProgressDao mo15771jtfZsNJMlC();
}
