package p359p6;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p115ew.C4717b0;
import p115ew.C4751v;
import p124f7.C4963l;
import p124f7.C4975x;
import p265l6.C7455h0;
import p265l6.InterfaceC7468s;
import p303n6.C8627t;
import p303n6.EnumC8613f;
import p584y6.Options;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.StringsKt;

/* JADX INFO: renamed from: p6.m */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001:\u0001\tB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, m29992d2 = {"Lp6/m;", "Lp6/j;", "Ll6/h0;", "uri", "Ly6/p;", "options", "<init>", "(Ll6/h0;Ly6/p;)V", "Lp6/i;", "a", "(Leu/b;)Ljava/lang/Object;", "Ll6/h0;", "b", "Ly6/p;", "coil-core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C9963m implements InterfaceC9960j {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C7455h0 uri;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Options options;

    /* JADX INFO: renamed from: p6.m$a */
    @Metadata(m29991d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m29992d2 = {"Lp6/m$a;", "Lp6/j$a;", "Ll6/h0;", "<init>", "()V", "data", BuildConfig.FLAVOR, "c", "(Ll6/h0;)Z", "Ly6/p;", "options", "Ll6/s;", "imageLoader", "Lp6/j;", "b", "(Ll6/h0;Ly6/p;Ll6/s;)Lp6/j;", "coil-core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class a implements InterfaceC9960j.a<C7455h0> {
        /* JADX INFO: renamed from: c */
        private final boolean m39783c(C7455h0 data) {
            return Intrinsics.m30301c(data.getScheme(), "jar:file");
        }

        @Override // p359p6.InterfaceC9960j.a
        @Nullable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public InterfaceC9960j mo39766a(@NotNull C7455h0 data, @NotNull Options options, @NotNull InterfaceC7468s imageLoader) {
            if (m39783c(data)) {
                return new C9963m(data, options);
            }
            return null;
        }
    }

    public C9963m(@NotNull C7455h0 c7455h0, @NotNull Options options) {
        this.uri = c7455h0;
        this.options = options;
    }

    @Override // p359p6.InterfaceC9960j
    @Nullable
    /* JADX INFO: renamed from: a */
    public Object mo39765a(@NotNull InterfaceC4681b<? super InterfaceC9959i> interfaceC4681b) {
        String path = this.uri.getPath();
        if (path == null) {
            path = BuildConfig.FLAVOR;
        }
        String str = path;
        int iM0 = StringsKt.m30506m0(str, '!', 0, false, 6, null);
        if (iM0 == -1) {
            throw new IllegalStateException(("Invalid jar:file URI: " + this.uri).toString());
        }
        C4717b0.Companion companion = C4717b0.INSTANCE;
        String strSubstring = str.substring(0, iM0);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        C4717b0 c4717b0M22320e = C4717b0.Companion.m22320e(companion, strSubstring, false, 1, null);
        String strSubstring2 = str.substring(iM0 + 1, str.length());
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        C4717b0 c4717b0M22320e2 = C4717b0.Companion.m22320e(companion, strSubstring2, false, 1, null);
        return new SourceFetchResult(C8627t.m35549d(c4717b0M22320e2, C4751v.m22557d(this.options.getFileSystem(), c4717b0M22320e), null, null, null, 28, null), C4975x.f20162a.m23802a(C4963l.m23774d(c4717b0M22320e2)), EnumC8613f.DISK);
    }
}
