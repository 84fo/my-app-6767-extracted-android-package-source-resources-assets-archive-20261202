package p142fw;

import com.github.luben.zstd.BuildConfig;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Iterator;
import org.jetbrains.annotations.NotNull;
import p115ew.AbstractC4734k;
import p115ew.C4717b0;
import p115ew.C4732j;
import p638kotlin.Metadata;
import p638kotlin.collections.C7206i;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: fw.d */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a#\u0010\f\u001a\u00020\u000b*\u00020\u00002\u0006\u0010\t\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m29992d2 = {"Lew/k;", "Lew/b0;", "path", "Lew/j;", "c", "(Lew/k;Lew/b0;)Lew/j;", BuildConfig.FLAVOR, "b", "(Lew/k;Lew/b0;)Z", "dir", "mustCreate", BuildConfig.FLAVOR, "a", "(Lew/k;Lew/b0;Z)V", "okio"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C5454d {
    /* JADX INFO: renamed from: a */
    public static final void m24866a(@NotNull AbstractC4734k abstractC4734k, @NotNull C4717b0 dir, boolean z10) {
        Intrinsics.checkNotNullParameter(abstractC4734k, "<this>");
        Intrinsics.checkNotNullParameter(dir, "dir");
        C7206i c7206i = new C7206i();
        for (C4717b0 c4717b0M22313k = dir; c4717b0M22313k != null && !abstractC4734k.m22512m(c4717b0M22313k); c4717b0M22313k = c4717b0M22313k.m22313k()) {
            c7206i.addFirst(c4717b0M22313k);
        }
        if (z10 && c7206i.isEmpty()) {
            throw new IOException(dir + " already exists.");
        }
        Iterator<E> it = c7206i.iterator();
        while (it.hasNext()) {
            AbstractC4734k.m22503g(abstractC4734k, (C4717b0) it.next(), false, 2, null);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m24867b(@NotNull AbstractC4734k abstractC4734k, @NotNull C4717b0 path) {
        Intrinsics.checkNotNullParameter(abstractC4734k, "<this>");
        Intrinsics.checkNotNullParameter(path, "path");
        return abstractC4734k.mo22515p(path) != null;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public static final C4732j m24868c(@NotNull AbstractC4734k abstractC4734k, @NotNull C4717b0 path) throws FileNotFoundException {
        Intrinsics.checkNotNullParameter(abstractC4734k, "<this>");
        Intrinsics.checkNotNullParameter(path, "path");
        C4732j c4732jMo22515p = abstractC4734k.mo22515p(path);
        if (c4732jMo22515p != null) {
            return c4732jMo22515p;
        }
        throw new FileNotFoundException("no such file: " + path);
    }
}
