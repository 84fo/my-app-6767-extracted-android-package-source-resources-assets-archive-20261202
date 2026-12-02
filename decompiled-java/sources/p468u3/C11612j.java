package p468u3;

import com.github.luben.zstd.BuildConfig;
import java.io.File;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.C0979g1;
import p019av.C1025q0;
import p019av.C1063z2;
import p019av.InterfaceC1021p0;
import p496v3.C11973a;
import p496v3.C11974b;
import p638kotlin.Metadata;
import p638kotlin.collections.C7218o;
import p638kotlin.collections.C7220p;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: u3.j */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Ji\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011\"\u0004\b\u0000\u0010\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00052\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00072\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\n0\t2\b\b\u0002\u0010\r\u001a\u00020\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0007¢\u0006\u0004\b\u0012\u0010\u0013J[\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011\"\u0004\b\u0000\u0010\u00042\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u00142\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00072\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\n0\t2\b\b\u0002\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m29992d2 = {"Lu3/j;", BuildConfig.FLAVOR, "<init>", "()V", "T", "Lu3/a0;", "serializer", "Lv3/b;", "corruptionHandler", BuildConfig.FLAVOR, "Lu3/g;", "migrations", "Lav/p0;", "scope", "Lkotlin/Function0;", "Ljava/io/File;", "produceFile", "Lu3/i;", "a", "(Lu3/a0;Lv3/b;Ljava/util/List;Lav/p0;Lkotlin/jvm/functions/Function0;)Lu3/i;", "Lu3/e0;", "storage", "b", "(Lu3/e0;Lv3/b;Ljava/util/List;Lav/p0;)Lu3/i;", "datastore-core_release"}, m29993k = 1, m29994mv = {1, 8, 0}, m29996xi = 48)
public final class C11612j {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C11612j f42463a = new C11612j();

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ InterfaceC11610i m45045c(C11612j c11612j, InterfaceC11595a0 interfaceC11595a0, C11974b c11974b, List list, InterfaceC1021p0 interfaceC1021p0, Function0 function0, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            c11974b = null;
        }
        if ((i10 & 4) != 0) {
            list = C7220p.m30215k();
        }
        if ((i10 & 8) != 0) {
            interfaceC1021p0 = C1025q0.m5911a(C0979g1.m5662b().plus(C1063z2.m5969b(null, 1, null)));
        }
        return c11612j.m45046a(interfaceC11595a0, c11974b, list, interfaceC1021p0, function0);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final <T> InterfaceC11610i<T> m45046a(@NotNull InterfaceC11595a0<T> serializer, @Nullable C11974b<T> corruptionHandler, @NotNull List<? extends InterfaceC11606g<T>> migrations, @NotNull InterfaceC1021p0 scope, @NotNull Function0<? extends File> produceFile) {
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        Intrinsics.checkNotNullParameter(migrations, "migrations");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(produceFile, "produceFile");
        return m45047b(new C11619o(serializer, null, produceFile, 2, null), corruptionHandler, migrations, scope);
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final <T> InterfaceC11610i<T> m45047b(@NotNull InterfaceC11603e0<T> storage, @Nullable C11974b<T> corruptionHandler, @NotNull List<? extends InterfaceC11606g<T>> migrations, @NotNull InterfaceC1021p0 scope) {
        Intrinsics.checkNotNullParameter(storage, "storage");
        Intrinsics.checkNotNullParameter(migrations, "migrations");
        Intrinsics.checkNotNullParameter(scope, "scope");
        if (corruptionHandler == null) {
            corruptionHandler = (C11974b<T>) new C11973a();
        }
        return new C11614k(storage, C7218o.m30201d(C11608h.INSTANCE.m45039b(migrations)), corruptionHandler, scope);
    }
}
