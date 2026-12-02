package p359p6;

import eu.InterfaceC4681b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p115ew.C4722e;
import p265l6.C7455h0;
import p265l6.InterfaceC7468s;
import p303n6.C8627t;
import p303n6.EnumC8613f;
import p584y6.Options;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.p252io.encoding.Base64;
import p638kotlin.text.StringsKt;

/* JADX INFO: renamed from: p6.g */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 \u000e2\u00020\u0001:\u0002\f\tB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000f"}, m29992d2 = {"Lp6/g;", "Lp6/j;", "Ll6/h0;", "uri", "Ly6/p;", "options", "<init>", "(Ll6/h0;Ly6/p;)V", "Lp6/i;", "a", "(Leu/b;)Ljava/lang/Object;", "Ll6/h0;", "b", "Ly6/p;", "c", "coil-core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C9957g implements InterfaceC9960j {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C7455h0 uri;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Options options;

    /* JADX INFO: renamed from: p6.g$b */
    @Metadata(m29991d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J)\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m29992d2 = {"Lp6/g$b;", "Lp6/j$a;", "Ll6/h0;", "<init>", "()V", "data", "Ly6/p;", "options", "Ll6/s;", "imageLoader", "Lp6/j;", "b", "(Ll6/h0;Ly6/p;Ll6/s;)Lp6/j;", "coil-core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class b implements InterfaceC9960j.a<C7455h0> {
        @Override // p359p6.InterfaceC9960j.a
        @Nullable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public InterfaceC9960j mo39766a(@NotNull C7455h0 data, @NotNull Options options, @NotNull InterfaceC7468s imageLoader) {
            if (Intrinsics.m30301c(data.getScheme(), "data")) {
                return new C9957g(data, options);
            }
            return null;
        }
    }

    public C9957g(@NotNull C7455h0 c7455h0, @NotNull Options options) {
        this.uri = c7455h0;
        this.options = options;
    }

    @Override // p359p6.InterfaceC9960j
    @Nullable
    /* JADX INFO: renamed from: a */
    public Object mo39765a(@NotNull InterfaceC4681b<? super InterfaceC9959i> interfaceC4681b) {
        int iN0 = StringsKt.m30508n0(this.uri.getData(), ";base64,", 0, false, 6, null);
        if (iN0 == -1) {
            throw new IllegalStateException(("invalid data uri: " + this.uri).toString());
        }
        int iM0 = StringsKt.m30506m0(this.uri.getData(), ':', 0, false, 6, null);
        if (iM0 == -1) {
            throw new IllegalStateException(("invalid data uri: " + this.uri).toString());
        }
        String strSubstring = this.uri.getData().substring(iM0 + 1, iN0);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        byte[] bArrM30287f = Base64.m30287f(Base64.INSTANCE, this.uri.getData(), iN0 + 8, 0, 4, null);
        C4722e c4722e = new C4722e();
        c4722e.write(bArrM30287f);
        return new SourceFetchResult(C8627t.m35548c(c4722e, this.options.getFileSystem(), null, 4, null), strSubstring, EnumC8613f.MEMORY);
    }
}
