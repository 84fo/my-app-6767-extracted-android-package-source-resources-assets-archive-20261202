package p485up;

import com.github.luben.zstd.BuildConfig;
import np.EnumC8942h;
import org.jetbrains.annotations.NotNull;
import p634zt.C13944l;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: up.b */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m29992d2 = {"Lnp/h;", BuildConfig.FLAVOR, "a", "(Lnp/h;)Ljava/lang/String;", "inquiry-internal_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C11847b {

    /* JADX INFO: renamed from: up.b$a */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f43454a;

        static {
            int[] iArr = new int[EnumC8942h.values().length];
            try {
                iArr[EnumC8942h.PRODUCTION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC8942h.SANDBOX.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f43454a = iArr;
        }
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public static final String m45875a(@NotNull EnumC8942h enumC8942h) {
        Intrinsics.checkNotNullParameter(enumC8942h, "<this>");
        int i10 = a.f43454a[enumC8942h.ordinal()];
        if (i10 == 1) {
            return "production";
        }
        if (i10 == 2) {
            return "sandbox";
        }
        throw new C13944l();
    }
}
