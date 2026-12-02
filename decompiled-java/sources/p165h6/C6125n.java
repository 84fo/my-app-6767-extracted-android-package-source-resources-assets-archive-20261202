package p165h6;

import androidx.work.impl.WorkDatabase;
import com.github.luben.zstd.BuildConfig;
import java.util.concurrent.Callable;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: h6.n */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, m29992d2 = {"Lh6/n;", BuildConfig.FLAVOR, "Landroidx/work/impl/WorkDatabase;", "workDatabase", "<init>", "(Landroidx/work/impl/WorkDatabase;)V", BuildConfig.FLAVOR, "minInclusive", "maxInclusive", "b", "(II)I", "a", "Landroidx/work/impl/WorkDatabase;", "work-runtime_release"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C6125n {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final WorkDatabase workDatabase;

    public C6125n(@NotNull WorkDatabase workDatabase) {
        Intrinsics.checkNotNullParameter(workDatabase, "workDatabase");
        this.workDatabase = workDatabase;
    }

    /* JADX INFO: renamed from: c */
    public static final Integer m26677c(C6125n c6125n, int i10, int i11) {
        int iM26682d = C6126o.m26682d(c6125n.workDatabase, "next_job_scheduler_id");
        if (i10 > iM26682d || iM26682d > i11) {
            C6126o.m26683e(c6125n.workDatabase, "next_job_scheduler_id", i10 + 1);
        } else {
            i10 = iM26682d;
        }
        return Integer.valueOf(i10);
    }

    /* JADX INFO: renamed from: b */
    public final int m26678b(final int minInclusive, final int maxInclusive) {
        Object objM50006P = this.workDatabase.m50006P(new Callable() { // from class: h6.m
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C6125n.m26677c(this.f23464a, minInclusive, maxInclusive);
            }
        });
        Intrinsics.checkNotNullExpressionValue(objM50006P, "runInTransaction(...)");
        return ((Number) objM50006P).intValue();
    }
}
