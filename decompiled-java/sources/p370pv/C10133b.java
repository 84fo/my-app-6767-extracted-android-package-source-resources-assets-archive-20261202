package p370pv;

import mv.C8397f0;
import mv.C8423z;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;
import sv.C11125f;

/* JADX INFO: renamed from: pv.b */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u0002¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, m29992d2 = {"Lmv/f0;", "b", "(Lmv/f0;)Lmv/f0;", "okhttp"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C10133b {
    /* JADX INFO: renamed from: b */
    public static final C8397f0 m40357b(C8397f0 c8397f0) {
        C8423z cacheUrlOverride = c8397f0.getCacheUrlOverride();
        if (cacheUrlOverride != null) {
            return (C11125f.f41188a.m43790b(c8397f0.getMethod()) || Intrinsics.m30301c(c8397f0.getMethod(), "POST")) ? c8397f0.m34379j().m34387e().m34404v(cacheUrlOverride).m34385c(null).m34384b() : c8397f0;
        }
        return c8397f0;
    }
}
