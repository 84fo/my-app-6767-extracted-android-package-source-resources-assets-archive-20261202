package p544wu;

import com.github.luben.zstd.BuildConfig;
import java.lang.Comparable;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: wu.a */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\bg\u0018\u0000*\u000e\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u00028\u00000\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00028\u00002\u0006\u0010\b\u001a\u00028\u0000H&¢\u0006\u0004\b\u0007\u0010\t¨\u0006\n"}, m29992d2 = {"Lwu/a;", BuildConfig.FLAVOR, "T", "Lwu/b;", BuildConfig.FLAVOR, "isEmpty", "()Z", "a", "b", "(Ljava/lang/Comparable;Ljava/lang/Comparable;)Z", "kotlin-stdlib"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public interface InterfaceC12704a<T extends Comparable<? super T>> extends InterfaceC12705b<T> {
    /* JADX INFO: renamed from: a */
    boolean m48421a(@NotNull T a10, @NotNull T b);

    @Override // p544wu.InterfaceC12705b
    boolean isEmpty();
}
