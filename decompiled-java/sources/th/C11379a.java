package th;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p025b5.InterfaceC1114a;
import p149g5.InterfaceC5639b;
import p164h5.InterfaceC6099c;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: th.a */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m29992d2 = {"Lth/a;", "Lb5/a;", "<init>", "()V", "Lh5/c;", "db", BuildConfig.FLAVOR, "a", "(Lh5/c;)V", "database_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C11379a implements InterfaceC1114a {
    @Override // p025b5.InterfaceC1114a
    /* JADX INFO: renamed from: a */
    public void mo6305a(@NotNull InterfaceC6099c db2) {
        Intrinsics.checkNotNullParameter(db2, "db");
        db2.mo8080V("DELETE FROM analytic_event");
    }

    @Override // p025b5.InterfaceC1114a
    /* JADX INFO: renamed from: b */
    public /* bridge */ void mo6306b(@NotNull InterfaceC5639b interfaceC5639b) {
        super.mo6306b(interfaceC5639b);
    }
}
