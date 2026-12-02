package p067d5;

import com.github.luben.zstd.BuildConfig;
import nu.C9042a;
import org.jetbrains.annotations.NotNull;
import p149g5.InterfaceC5639b;
import p149g5.InterfaceC5641d;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: d5.i */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m29992d2 = {"Lg5/b;", "connection", BuildConfig.FLAVOR, "a", "(Lg5/b;)J", BuildConfig.FLAVOR, "b", "(Lg5/b;)I", "room-runtime"}, m29993k = 2, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C3565i {
    /* JADX INFO: renamed from: a */
    public static final long m19020a(@NotNull InterfaceC5639b connection) throws Exception {
        Intrinsics.checkNotNullParameter(connection, "connection");
        if (m19021b(connection) == 0) {
            return -1L;
        }
        InterfaceC5641d interfaceC5641dMo225w3 = connection.mo225w3("SELECT last_insert_rowid()");
        try {
            interfaceC5641dMo225w3.mo233n3();
            long j10 = interfaceC5641dMo225w3.getLong(0);
            C9042a.m36932a(interfaceC5641dMo225w3, null);
            return j10;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C9042a.m36932a(interfaceC5641dMo225w3, th2);
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static final int m19021b(@NotNull InterfaceC5639b connection) throws Exception {
        Intrinsics.checkNotNullParameter(connection, "connection");
        InterfaceC5641d interfaceC5641dMo225w3 = connection.mo225w3("SELECT changes()");
        try {
            interfaceC5641dMo225w3.mo233n3();
            int i10 = (int) interfaceC5641dMo225w3.getLong(0);
            C9042a.m36932a(interfaceC5641dMo225w3, null);
            return i10;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C9042a.m36932a(interfaceC5641dMo225w3, th2);
                throw th3;
            }
        }
    }
}
