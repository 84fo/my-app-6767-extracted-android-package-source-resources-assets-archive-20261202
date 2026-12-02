package p203iv;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.AbstractC1003l0;
import p157gv.C6041m;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: iv.c */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m29992d2 = {"Liv/c;", "Liv/f;", "<init>", "()V", BuildConfig.FLAVOR, "parallelism", BuildConfig.FLAVOR, "name", "Lav/l0;", "Q", "(ILjava/lang/String;)Lav/l0;", BuildConfig.FLAVOR, "close", "toString", "()Ljava/lang/String;", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C6679c extends C6682f {

    /* JADX INFO: renamed from: i */
    @NotNull
    public static final C6679c f25664i = new C6679c();

    public C6679c() {
        super(C6686j.f25676c, C6686j.f25677d, C6686j.f25678e, C6686j.f25674a);
    }

    @Override // p019av.AbstractC1003l0
    @NotNull
    /* JADX INFO: renamed from: Q */
    public AbstractC1003l0 mo5700Q(int parallelism, @Nullable String name) {
        C6041m.m26459a(parallelism);
        return parallelism >= C6686j.f25676c ? C6041m.m26460b(this, name) : super.mo5700Q(parallelism, name);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // p019av.AbstractC1003l0
    @NotNull
    /* JADX INFO: renamed from: toString */
    public String getName() {
        return "Dispatchers.Default";
    }
}
