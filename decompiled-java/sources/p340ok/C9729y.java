package p340ok;

import com.github.luben.zstd.BuildConfig;
import java.io.IOException;
import mv.AbstractC8403i0;
import p445sw.C11157x;

/* JADX INFO: renamed from: ok.y */
/* JADX INFO: loaded from: classes2.dex */
public class C9729y {
    /* JADX INFO: renamed from: a */
    public static String m38989a(C11157x<AbstractC8403i0> c11157x) {
        try {
            if (c11157x.m43923a() != null) {
                return c11157x.m43923a().m34484h();
            }
            return c11157x.m43925e() != null ? c11157x.m43925e().m34484h() : BuildConfig.FLAVOR;
        } catch (IOException unused) {
            return BuildConfig.FLAVOR;
        }
    }
}
