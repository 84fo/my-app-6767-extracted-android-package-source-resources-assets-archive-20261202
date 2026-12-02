package p205j0;

import android.util.Size;
import android.view.Surface;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p144g0.C5526k0;
import p297n0.AbstractC8551u1;
import p297n0.C8523o3;
import p297n0.InterfaceC8492i4;
import p404r0.C10577n;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;
import pe.InterfaceFutureC10017x;

/* JADX INFO: renamed from: j0.a */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\bf\u0018\u0000 \u00072\u00020\u0001:\u0001\u0005J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, m29992d2 = {"Lj0/a;", BuildConfig.FLAVOR, "Ln0/o3;", "sessionConfig", BuildConfig.FLAVOR, "b", "(Ln0/o3;)Z", "a", "camera-core_release"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
public interface InterfaceC6709a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.f25874a;

    /* JADX INFO: renamed from: b */
    @NotNull
    public static final InterfaceC6709a f25873b = new a();

    /* JADX INFO: renamed from: j0.a$a */
    @Metadata(m29991d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m29992d2 = {"j0/a$a", "Lj0/a;", "Ln0/o3;", "sessionConfig", BuildConfig.FLAVOR, "b", "(Ln0/o3;)Z", "camera-core_release"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
    public static final class a implements InterfaceC6709a {
        @Override // p205j0.InterfaceC6709a
        /* JADX INFO: renamed from: b */
        public boolean mo28527b(C8523o3 sessionConfig) {
            Intrinsics.checkNotNullParameter(sessionConfig, "sessionConfig");
            return false;
        }
    }

    /* JADX INFO: renamed from: j0.a$b, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u00020\t*\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\r\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0001¨\u0006\u000f"}, m29992d2 = {"Lj0/a$b;", BuildConfig.FLAVOR, "<init>", "()V", "Ln0/i4;", "Landroid/util/Size;", "resolution", "Lg0/k0;", "dynamicRange", "Ln0/o3$b;", "a", "(Ln0/i4;Landroid/util/Size;Lg0/k0;)Ln0/o3$b;", "Lj0/a;", "NO_OP_FEATURE_COMBINATION_QUERY", "Lj0/a;", "camera-core_release"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ Companion f25874a = new Companion();

        /* JADX INFO: renamed from: j0.a$b$a */
        @Metadata(m29991d1 = {"\u0000\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\u0014¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m29992d2 = {"j0/a$b$a", "Ln0/u1;", "Lpe/x;", "Landroid/view/Surface;", "o", "()Lpe/x;", "camera-core_release"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
        public static final class a extends AbstractC8551u1 {
            public a(Size size, int i10) {
                super(size, i10);
            }

            @Override // p297n0.AbstractC8551u1
            /* JADX INFO: renamed from: o */
            public InterfaceFutureC10017x<Surface> mo25394o() {
                InterfaceFutureC10017x<Surface> interfaceFutureC10017xM41845p = C10577n.m41845p(null);
                Intrinsics.checkNotNullExpressionValue(interfaceFutureC10017xM41845p, "immediateFuture(...)");
                return interfaceFutureC10017xM41845p;
            }
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final C8523o3.b m28528a(@NotNull InterfaceC8492i4<?> interfaceC8492i4, @NotNull Size resolution, @NotNull C5526k0 dynamicRange) {
            Intrinsics.checkNotNullParameter(interfaceC8492i4, "<this>");
            Intrinsics.checkNotNullParameter(resolution, "resolution");
            Intrinsics.checkNotNullParameter(dynamicRange, "dynamicRange");
            a aVar = new a(resolution, interfaceC8492i4.mo25495p());
            Class<?> clsM28535b = EnumC6711c.INSTANCE.m28538c(interfaceC8492i4).m28535b();
            if (clsM28535b != null) {
                aVar.m35155p(clsM28535b);
            }
            C8523o3.b bVarM35042m = C8523o3.b.m35026r(interfaceC8492i4, resolution).m35042m(aVar, dynamicRange);
            Intrinsics.checkNotNullExpressionValue(bVarM35042m, "addSurface(...)");
            return bVarM35042m;
        }
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    static C8523o3.b m28526a(@NotNull InterfaceC8492i4<?> interfaceC8492i4, @NotNull Size size, @NotNull C5526k0 c5526k0) {
        return INSTANCE.m28528a(interfaceC8492i4, size, c5526k0);
    }

    /* JADX INFO: renamed from: b */
    boolean mo28527b(@NotNull C8523o3 sessionConfig);
}
