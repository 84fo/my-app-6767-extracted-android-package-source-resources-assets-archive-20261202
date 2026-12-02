package aq;

import android.net.Uri;
import com.github.luben.zstd.BuildConfig;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import p143g.C5483j;
import p143g.InterfaceC5475b;
import p158h.C6065d;
import p158h.C6066e;
import p158h.C6072k;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: aq.m */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0019\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a%\u0010\b\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00070\u0000¢\u0006\u0004\b\b\u0010\u0004\u001a\u001f\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00070\u0000¢\u0006\u0004\b\n\u0010\u0004¨\u0006\u000b"}, m29992d2 = {"Laq/h0;", "Landroid/net/Uri;", BuildConfig.FLAVOR, "h", "()Laq/h0;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, BuildConfig.FLAVOR, "d", "Lg/j;", "f", "launchers_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C0911m {
    @NotNull
    /* JADX INFO: renamed from: d */
    public static final C0905h0<String[], List<Uri>> m5396d() {
        return new C0905h0<>(new C6065d(), new InterfaceC5475b() { // from class: aq.k
            @Override // p143g.InterfaceC5475b
            /* JADX INFO: renamed from: a */
            public final void mo5368a(Object obj) {
                C0911m.m5397e((List) obj);
            }
        });
    }

    /* JADX INFO: renamed from: e */
    public static final void m5397e(List uriList) {
        Intrinsics.checkNotNullParameter(uriList, "uriList");
        new C0920v().m5419b(uriList);
    }

    @NotNull
    /* JADX INFO: renamed from: f */
    public static final C0905h0<C5483j, List<Uri>> m5398f() {
        return new C0905h0<>(new C6066e(0, 1, null), new InterfaceC5475b() { // from class: aq.j
            @Override // p143g.InterfaceC5475b
            /* JADX INFO: renamed from: a */
            public final void mo5368a(Object obj) {
                C0911m.m5399g((List) obj);
            }
        });
    }

    /* JADX INFO: renamed from: g */
    public static final void m5399g(List uriList) {
        Intrinsics.checkNotNullParameter(uriList, "uriList");
        new C0920v().m5419b(uriList);
    }

    @NotNull
    /* JADX INFO: renamed from: h */
    public static final C0905h0<Uri, Boolean> m5400h() {
        return new C0905h0<>(new C6072k(), new InterfaceC5475b() { // from class: aq.l
            @Override // p143g.InterfaceC5475b
            /* JADX INFO: renamed from: a */
            public final void mo5368a(Object obj) {
                C0911m.m5401i(((Boolean) obj).booleanValue());
            }
        });
    }

    /* JADX INFO: renamed from: i */
    public static final void m5401i(boolean z10) {
        new C0891a0().m5362b(z10);
    }
}
