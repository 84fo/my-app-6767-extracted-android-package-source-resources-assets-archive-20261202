package p265l6;

import android.content.Context;
import com.github.luben.zstd.BuildConfig;
import java.util.concurrent.atomic.AtomicReference;
import org.jetbrains.annotations.NotNull;
import p354p1.C9880t;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: l6.d0 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\u00020\u00072\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005H\u0007¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\n\u001a\u00020\u00072\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005H\u0002¢\u0006\u0004\b\n\u0010\tR\u0013\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000b8\u0002X\u0082\u0004¨\u0006\r"}, m29992d2 = {"Ll6/d0;", BuildConfig.FLAVOR, "<init>", "()V", "Landroid/content/Context;", "Lcoil3/PlatformContext;", "context", "Ll6/s;", "a", "(Landroid/content/Context;)Ll6/s;", "c", "Lkotlinx/atomicfu/AtomicRef;", "reference", "coil_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C7447d0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C7447d0 f28571a = new C7447d0();

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ AtomicReference f28572b = new AtomicReference(null);

    /* JADX INFO: renamed from: l6.d0$a */
    @Metadata(m29991d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u001b\u0010\u0006\u001a\u00020\u00052\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003H&¢\u0006\u0004\b\u0006\u0010\u0007ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, m29992d2 = {"Ll6/d0$a;", BuildConfig.FLAVOR, "Landroid/content/Context;", "Lcoil3/PlatformContext;", "context", "Ll6/s;", "a", "(Landroid/content/Context;)Ll6/s;", "coil_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public interface a {
        @NotNull
        /* JADX INFO: renamed from: a */
        InterfaceC7468s mo15180a(@NotNull Context context);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public static final InterfaceC7468s m31035a(@NotNull Context context) {
        C7447d0 c7447d0 = f28571a;
        Object obj = c7447d0.m31036b().get();
        InterfaceC7468s interfaceC7468s = obj instanceof InterfaceC7468s ? (InterfaceC7468s) obj : null;
        return interfaceC7468s == null ? c7447d0.m31037c(context) : interfaceC7468s;
    }

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AtomicReference m31036b() {
        return f28572b;
    }

    /* JADX INFO: renamed from: c */
    public final InterfaceC7468s m31037c(Context context) {
        InterfaceC7468s interfaceC7468s;
        AtomicReference atomicReferenceM31036b = m31036b();
        InterfaceC7468s interfaceC7468sMo15180a = null;
        while (true) {
            Object obj = atomicReferenceM31036b.get();
            if (obj instanceof InterfaceC7468s) {
                interfaceC7468s = interfaceC7468sMo15180a;
                interfaceC7468sMo15180a = (InterfaceC7468s) obj;
            } else {
                if (interfaceC7468sMo15180a == null) {
                    a aVar = obj instanceof a ? (a) obj : null;
                    if (aVar == null || (interfaceC7468sMo15180a = aVar.mo15180a(context)) == null) {
                        a aVarM31041a = C7453g0.m31041a(context);
                        interfaceC7468sMo15180a = aVarM31041a != null ? aVarM31041a.mo15180a(context) : C7451f0.f28576a.mo15180a(context);
                    }
                }
                interfaceC7468s = interfaceC7468sMo15180a;
            }
            if (C9880t.m39450a(atomicReferenceM31036b, obj, interfaceC7468sMo15180a)) {
                Intrinsics.m30302d(interfaceC7468sMo15180a, "null cannot be cast to non-null type coil3.ImageLoader");
                return interfaceC7468sMo15180a;
            }
            interfaceC7468sMo15180a = interfaceC7468s;
        }
    }
}
