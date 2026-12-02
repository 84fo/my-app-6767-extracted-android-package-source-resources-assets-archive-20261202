package p613z5;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p025b5.AbstractC1115b;
import p164h5.InterfaceC6099c;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: z5.h */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m29992d2 = {"Lz5/h;", "Lb5/b;", "<init>", "()V", "Lh5/c;", "db", BuildConfig.FLAVOR, "b", "(Lh5/c;)V", "work-runtime_release"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C13681h extends AbstractC1115b {

    /* JADX INFO: renamed from: c */
    @NotNull
    public static final C13681h f49996c = new C13681h();

    public C13681h() {
        super(15, 16);
    }

    @Override // p025b5.AbstractC1115b
    /* JADX INFO: renamed from: b */
    public void mo6308b(@NotNull InterfaceC6099c db2) {
        Intrinsics.checkNotNullParameter(db2, "db");
        db2.mo8080V("DELETE FROM SystemIdInfo WHERE work_spec_id IN (SELECT work_spec_id FROM SystemIdInfo LEFT JOIN WorkSpec ON work_spec_id = id WHERE WorkSpec.id IS NULL)");
        db2.mo8080V("ALTER TABLE `WorkSpec` ADD COLUMN `generation` INTEGER NOT NULL DEFAULT 0");
        db2.mo8080V("CREATE TABLE IF NOT EXISTS `_new_SystemIdInfo` (\n            `work_spec_id` TEXT NOT NULL, \n            `generation` INTEGER NOT NULL DEFAULT 0, \n            `system_id` INTEGER NOT NULL, \n            PRIMARY KEY(`work_spec_id`, `generation`), \n            FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) \n                ON UPDATE CASCADE ON DELETE CASCADE )");
        db2.mo8080V("INSERT INTO `_new_SystemIdInfo` (`work_spec_id`,`system_id`) SELECT `work_spec_id`,`system_id` FROM `SystemIdInfo`");
        db2.mo8080V("DROP TABLE `SystemIdInfo`");
        db2.mo8080V("ALTER TABLE `_new_SystemIdInfo` RENAME TO `SystemIdInfo`");
    }
}
