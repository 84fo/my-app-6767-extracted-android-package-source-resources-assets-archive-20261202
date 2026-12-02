package hr;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p634zt.C13944l;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: hr.d */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m29992d2 = {"Lhr/c;", BuildConfig.FLAVOR, "a", "(Lhr/c;)Ljava/lang/String;", "shared_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C6295d {

    /* JADX INFO: renamed from: hr.d$a */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f23991a;

        static {
            int[] iArr = new int[EnumC6294c.values().length];
            try {
                iArr[EnumC6294c.ROUGH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC6294c.PRECISE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f23991a = iArr;
        }
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public static final String m27209a(@NotNull EnumC6294c enumC6294c) {
        Intrinsics.checkNotNullParameter(enumC6294c, "<this>");
        int i10 = a.f23991a[enumC6294c.ordinal()];
        if (i10 == 1) {
            return "rough";
        }
        if (i10 == 2) {
            return "precise";
        }
        throw new C13944l();
    }
}
