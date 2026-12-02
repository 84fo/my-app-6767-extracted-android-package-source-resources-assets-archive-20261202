package p613z5;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p164h5.InterfaceC6099c;
import p582y4.AbstractC13084u;
import p583y5.InterfaceC13092b;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: z5.c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u000f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u00138BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m29992d2 = {"Lz5/c;", "Ly4/u$b;", "Ly5/b;", "clock", "<init>", "(Ly5/b;)V", "Lh5/c;", "db", BuildConfig.FLAVOR, "f", "(Lh5/c;)V", "a", "Ly5/b;", "getClock", "()Ly5/b;", BuildConfig.FLAVOR, "h", "()Ljava/lang/String;", "pruneSQL", BuildConfig.FLAVOR, "g", "()J", "pruneDate", "work-runtime_release"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C13666c extends AbstractC13084u.b {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC13092b clock;

    public C13666c(@NotNull InterfaceC13092b clock) {
        Intrinsics.checkNotNullParameter(clock, "clock");
        this.clock = clock;
    }

    @Override // p582y4.AbstractC13084u.b
    /* JADX INFO: renamed from: f */
    public void mo49981f(@NotNull InterfaceC6099c db2) {
        Intrinsics.checkNotNullParameter(db2, "db");
        super.mo49981f(db2);
        db2.mo8077J();
        try {
            db2.mo8080V(m52109h());
            db2.mo8085r0();
        } finally {
            db2.mo8076H0();
        }
    }

    /* JADX INFO: renamed from: g */
    public final long m52108g() {
        return this.clock.mo50065a() - C13682h0.f49997a;
    }

    /* JADX INFO: renamed from: h */
    public final String m52109h() {
        return "DELETE FROM workspec WHERE state IN (2, 3, 5) AND (last_enqueue_time + minimum_retention_duration) < " + m52108g() + " AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))";
    }
}
