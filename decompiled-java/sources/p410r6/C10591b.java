package p410r6;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p115ew.C4717b0;
import p124f7.C4958h0;
import p265l6.C7455h0;
import p265l6.C7457i0;
import p584y6.C13150i;
import p584y6.Options;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: r6.b */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J!\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m29992d2 = {"Lr6/b;", "Lr6/c;", "Ll6/h0;", "<init>", "()V", "data", "Ly6/p;", "options", BuildConfig.FLAVOR, "b", "(Ll6/h0;Ly6/p;)Ljava/lang/String;", "coil-core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C10591b implements InterfaceC10592c<C7455h0> {
    @Override // p410r6.InterfaceC10592c
    @Nullable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public String mo41915a(@NotNull C7455h0 data, @NotNull Options options) {
        String strM31082d;
        if (!C4958h0.m23749n(data) || !C13150i.m50318d(options) || (strM31082d = C7457i0.m31082d(data)) == null) {
            return null;
        }
        Long lastModifiedAtMillis = options.getFileSystem().m22514o(C4717b0.Companion.m22320e(C4717b0.INSTANCE, strM31082d, false, 1, null)).getLastModifiedAtMillis();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(data);
        sb2.append('-');
        sb2.append(lastModifiedAtMillis);
        return sb2.toString();
    }
}
