package p582y4;

import com.github.luben.zstd.BuildConfig;
import nu.C9042a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p067d5.C3565i;
import p149g5.InterfaceC5639b;
import p149g5.InterfaceC5641d;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: y4.e */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u001c\n\u0002\b\u0004\b'\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H$¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00028\u0000H$¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\n\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e2\u0010\u0010\u0014\u001a\f\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m29992d2 = {"Ly4/e;", "T", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, "b", "()Ljava/lang/String;", "Lg5/d;", "statement", "entity", BuildConfig.FLAVOR, "a", "(Lg5/d;Ljava/lang/Object;)V", "Lg5/b;", "connection", BuildConfig.FLAVOR, "c", "(Lg5/b;Ljava/lang/Object;)I", BuildConfig.FLAVOR, "entities", "d", "(Lg5/b;Ljava/lang/Iterable;)I", "room-runtime"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public abstract class AbstractC13060e<T> {
    /* JADX INFO: renamed from: a */
    public abstract void mo25687a(@NotNull InterfaceC5641d statement, T entity);

    @NotNull
    /* JADX INFO: renamed from: b */
    public abstract String mo25688b();

    /* JADX INFO: renamed from: c */
    public final int m49910c(@NotNull InterfaceC5639b connection, @Nullable T entity) throws Exception {
        Intrinsics.checkNotNullParameter(connection, "connection");
        if (entity == null) {
            return 0;
        }
        InterfaceC5641d interfaceC5641dMo225w3 = connection.mo225w3(mo25688b());
        try {
            mo25687a(interfaceC5641dMo225w3, entity);
            interfaceC5641dMo225w3.mo233n3();
            C9042a.m36932a(interfaceC5641dMo225w3, null);
            return C3565i.m19021b(connection);
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C9042a.m36932a(interfaceC5641dMo225w3, th2);
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final int m49911d(@NotNull InterfaceC5639b connection, @Nullable Iterable<? extends T> entities) throws Exception {
        Intrinsics.checkNotNullParameter(connection, "connection");
        int iM19021b = 0;
        if (entities == null) {
            return 0;
        }
        InterfaceC5641d interfaceC5641dMo225w3 = connection.mo225w3(mo25688b());
        try {
            for (T t8 : entities) {
                if (t8 != null) {
                    mo25687a(interfaceC5641dMo225w3, t8);
                    interfaceC5641dMo225w3.mo233n3();
                    interfaceC5641dMo225w3.reset();
                    iM19021b += C3565i.m19021b(connection);
                }
            }
            Unit unit = Unit.f28062a;
            C9042a.m36932a(interfaceC5641dMo225w3, null);
            return iM19021b;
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
