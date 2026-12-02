package p471u6;

import com.appsflyer.sdk_base.referrer.Payload;
import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.C6005b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p115ew.AbstractC4734k;
import p115ew.C4717b0;
import p115ew.C4751v;
import p115ew.InterfaceC4724f;
import p115ew.InterfaceC4726g;
import p634zt.C13927a;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: u6.s */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0083@\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\t\u0010\nJ \u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0096@¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006 "}, m29992d2 = {"Lu6/s;", "Lu6/r;", "Lew/g;", Payload.SOURCE, "c", "(Lew/g;)Lew/g;", "Lew/f;", "sink", BuildConfig.FLAVOR, "h", "(Lew/g;Lew/f;Leu/b;)Ljava/lang/Object;", "Lew/k;", "fileSystem", "Lew/b0;", "path", "k", "(Lew/g;Lew/k;Lew/b0;Leu/b;)Ljava/lang/Object;", "b", "(Lew/g;)V", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "hashCode", "()I", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "a", "Lew/g;", "coil-network-core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C11669s implements InterfaceC11668r {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC4726g source;

    public /* synthetic */ C11669s(InterfaceC4726g interfaceC4726g) {
        this.source = interfaceC4726g;
    }

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ C11669s m45222a(InterfaceC4726g interfaceC4726g) {
        return new C11669s(interfaceC4726g);
    }

    /* JADX INFO: renamed from: b */
    public static void m45223b(InterfaceC4726g interfaceC4726g) {
        interfaceC4726g.close();
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public static InterfaceC4726g m45224c(@NotNull InterfaceC4726g interfaceC4726g) {
        return interfaceC4726g;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m45225d(InterfaceC4726g interfaceC4726g, Object obj) {
        return (obj instanceof C11669s) && Intrinsics.m30301c(interfaceC4726g, ((C11669s) obj).getSource());
    }

    /* JADX INFO: renamed from: e */
    public static int m45226e(InterfaceC4726g interfaceC4726g) {
        return interfaceC4726g.hashCode();
    }

    /* JADX INFO: renamed from: f */
    public static String m45227f(InterfaceC4726g interfaceC4726g) {
        return "SourceResponseBody(source=" + interfaceC4726g + ')';
    }

    @Nullable
    /* JADX INFO: renamed from: h */
    public static Object m45228h(InterfaceC4726g interfaceC4726g, @NotNull InterfaceC4724f interfaceC4724f, @NotNull InterfaceC4681b<? super Unit> interfaceC4681b) {
        interfaceC4726g.mo22385a0(interfaceC4724f);
        return Unit.f28062a;
    }

    @Nullable
    /* JADX INFO: renamed from: k */
    public static Object m45229k(InterfaceC4726g interfaceC4726g, @NotNull AbstractC4734k abstractC4734k, @NotNull C4717b0 c4717b0, @NotNull InterfaceC4681b<? super Unit> interfaceC4681b) throws Throwable {
        InterfaceC4724f interfaceC4724fM22555b = C4751v.m22555b(abstractC4734k.mo22518u(c4717b0, false));
        try {
            C6005b.m26364d(interfaceC4726g.mo22385a0(interfaceC4724fM22555b));
            if (interfaceC4724fM22555b != null) {
                try {
                    interfaceC4724fM22555b.close();
                } catch (Throwable th2) {
                    th = th2;
                }
            }
            th = null;
        } catch (Throwable th3) {
            th = th3;
            if (interfaceC4724fM22555b != null) {
                try {
                    interfaceC4724fM22555b.close();
                } catch (Throwable th4) {
                    C13927a.m52660a(th, th4);
                }
            }
        }
        if (th == null) {
            return Unit.f28062a;
        }
        throw th;
    }

    @Override // p471u6.InterfaceC11668r
    @Nullable
    /* JADX INFO: renamed from: D */
    public Object mo45220D(@NotNull InterfaceC4724f interfaceC4724f, @NotNull InterfaceC4681b<? super Unit> interfaceC4681b) {
        return m45228h(this.source, interfaceC4724f, interfaceC4681b);
    }

    @Override // p471u6.InterfaceC11668r
    @Nullable
    /* JADX INFO: renamed from: P */
    public Object mo45221P(@NotNull AbstractC4734k abstractC4734k, @NotNull C4717b0 c4717b0, @NotNull InterfaceC4681b<? super Unit> interfaceC4681b) {
        return m45229k(this.source, abstractC4734k, c4717b0, interfaceC4681b);
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        m45223b(this.source);
    }

    public boolean equals(Object other) {
        return m45225d(this.source, other);
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final /* synthetic */ InterfaceC4726g getSource() {
        return this.source;
    }

    public int hashCode() {
        return m45226e(this.source);
    }

    public String toString() {
        return m45227f(this.source);
    }
}
