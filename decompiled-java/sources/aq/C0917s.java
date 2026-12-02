package aq;

import android.net.Uri;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p143g.InterfaceC5475b;
import p158h.C6064c;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: aq.s */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a!\u0010\u0004\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0000¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m29992d2 = {"Laq/h0;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "Landroid/net/Uri;", "b", "()Laq/h0;", "launchers_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C0917s {
    @NotNull
    /* JADX INFO: renamed from: b */
    public static final C0905h0<String[], Uri> m5413b() {
        return new C0905h0<>(new C6064c(), new InterfaceC5475b() { // from class: aq.r
            @Override // p143g.InterfaceC5475b
            /* JADX INFO: renamed from: a */
            public final void mo5368a(Object obj) {
                C0917s.m5414c((Uri) obj);
            }
        });
    }

    /* JADX INFO: renamed from: c */
    public static final void m5414c(Uri uri) {
        new C0919u().m5418b(uri);
    }
}
