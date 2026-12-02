package th;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p025b5.AbstractC1115b;
import p025b5.InterfaceC1114a;
import p149g5.C5638a;
import p149g5.InterfaceC5639b;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: th.f */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\r"}, m29992d2 = {"Lth/f;", "Lb5/b;", "<init>", "()V", "Lg5/b;", "connection", BuildConfig.FLAVOR, "a", "(Lg5/b;)V", "Lb5/a;", "c", "Lb5/a;", "callback", "database_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C11384f extends AbstractC1115b {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC1114a callback;

    public C11384f() {
        super(3, 4);
        this.callback = new C11379a();
    }

    @Override // p025b5.AbstractC1115b
    /* JADX INFO: renamed from: a */
    public void mo6307a(@NotNull InterfaceC5639b connection) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        C5638a.m25523a(connection, "ALTER TABLE `analytic_event` ADD COLUMN `event_name` TEXT DEFAULT NULL");
        C5638a.m25523a(connection, "ALTER TABLE `analytic_event` ADD COLUMN `event_context` TEXT DEFAULT NULL");
        C5638a.m25523a(connection, "ALTER TABLE `analytic_event` ADD COLUMN `serialized_params` TEXT DEFAULT NULL");
        this.callback.mo6306b(connection);
    }
}
