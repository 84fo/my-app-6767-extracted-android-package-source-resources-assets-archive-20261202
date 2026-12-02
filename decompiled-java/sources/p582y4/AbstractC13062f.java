package p582y4;

import com.github.luben.zstd.BuildConfig;
import java.util.Iterator;
import nu.C9042a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p067d5.C3565i;
import p149g5.InterfaceC5639b;
import p149g5.InterfaceC5641d;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.internal.C7249c;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: y4.f */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\u001c\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\b'\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H$¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00028\u0000H$¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\n\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0010\u0010\u0011J)\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0012\u0010\u0013\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00018\u0000\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0010\u0010\u0013\u001a\f\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0018\u00010\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\n\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m29992d2 = {"Ly4/f;", "T", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, "b", "()Ljava/lang/String;", "Lg5/d;", "statement", "entity", BuildConfig.FLAVOR, "a", "(Lg5/d;Ljava/lang/Object;)V", "Lg5/b;", "connection", "d", "(Lg5/b;Ljava/lang/Object;)V", BuildConfig.FLAVOR, "entities", "e", "(Lg5/b;[Ljava/lang/Object;)V", BuildConfig.FLAVOR, "c", "(Lg5/b;Ljava/lang/Iterable;)V", BuildConfig.FLAVOR, "f", "(Lg5/b;Ljava/lang/Object;)J", "room-runtime"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public abstract class AbstractC13062f<T> {
    /* JADX INFO: renamed from: a */
    public abstract void mo16477a(@NotNull InterfaceC5641d statement, T entity);

    @NotNull
    /* JADX INFO: renamed from: b */
    public abstract String mo16478b();

    /* JADX INFO: renamed from: c */
    public final void m49915c(@NotNull InterfaceC5639b connection, @Nullable Iterable<? extends T> entities) throws Exception {
        Intrinsics.checkNotNullParameter(connection, "connection");
        if (entities == null) {
            return;
        }
        InterfaceC5641d interfaceC5641dMo225w3 = connection.mo225w3(mo16478b());
        try {
            for (T t8 : entities) {
                if (t8 != null) {
                    mo16477a(interfaceC5641dMo225w3, t8);
                    interfaceC5641dMo225w3.mo233n3();
                    interfaceC5641dMo225w3.reset();
                }
            }
            Unit unit = Unit.f28062a;
            C9042a.m36932a(interfaceC5641dMo225w3, null);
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
    public final void m49916d(@NotNull InterfaceC5639b connection, @Nullable T entity) throws Exception {
        Intrinsics.checkNotNullParameter(connection, "connection");
        if (entity == null) {
            return;
        }
        InterfaceC5641d interfaceC5641dMo225w3 = connection.mo225w3(mo16478b());
        try {
            mo16477a(interfaceC5641dMo225w3, entity);
            interfaceC5641dMo225w3.mo233n3();
            C9042a.m36932a(interfaceC5641dMo225w3, null);
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C9042a.m36932a(interfaceC5641dMo225w3, th2);
                throw th3;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: e */
    public final void m49917e(@NotNull InterfaceC5639b connection, @Nullable T[] entities) throws Exception {
        Intrinsics.checkNotNullParameter(connection, "connection");
        if (entities == null) {
            return;
        }
        InterfaceC5641d interfaceC5641dMo225w3 = connection.mo225w3(mo16478b());
        try {
            Iterator itM30320a = C7249c.m30320a(entities);
            while (itM30320a.hasNext()) {
                Object next = itM30320a.next();
                if (next != null) {
                    mo16477a(interfaceC5641dMo225w3, next);
                    interfaceC5641dMo225w3.mo233n3();
                    interfaceC5641dMo225w3.reset();
                }
            }
            Unit unit = Unit.f28062a;
            C9042a.m36932a(interfaceC5641dMo225w3, null);
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C9042a.m36932a(interfaceC5641dMo225w3, th2);
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final long m49918f(@NotNull InterfaceC5639b connection, @Nullable T entity) throws Exception {
        Intrinsics.checkNotNullParameter(connection, "connection");
        if (entity == null) {
            return -1L;
        }
        InterfaceC5641d interfaceC5641dMo225w3 = connection.mo225w3(mo16478b());
        try {
            mo16477a(interfaceC5641dMo225w3, entity);
            interfaceC5641dMo225w3.mo233n3();
            C9042a.m36932a(interfaceC5641dMo225w3, null);
            return C3565i.m19020a(connection);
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
