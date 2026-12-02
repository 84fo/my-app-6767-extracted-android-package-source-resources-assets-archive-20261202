package p605yu;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import java.util.Iterator;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p140fu.C5447c;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.sequences.Sequence;

/* JADX INFO: renamed from: yu.h */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010(\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\u00020\u0002B\t\b\u0000¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00028\u0000H¦@¢\u0006\u0004\b\u0007\u0010\bJ\u001e\u0010\u000b\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\tH¦@¢\u0006\u0004\b\u000b\u0010\fJ\u001e\u0010\u000f\u001a\u00020\u00062\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\rH\u0086@¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m29992d2 = {"Lyu/h;", "T", BuildConfig.FLAVOR, "<init>", "()V", "value", BuildConfig.FLAVOR, "a", "(Ljava/lang/Object;Leu/b;)Ljava/lang/Object;", BuildConfig.FLAVOR, "iterator", "e", "(Ljava/util/Iterator;Leu/b;)Ljava/lang/Object;", "Lkotlin/sequences/Sequence;", "sequence", "f", "(Lkotlin/sequences/Sequence;Leu/b;)Ljava/lang/Object;", "kotlin-stdlib"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public abstract class AbstractC13414h<T> {
    @Nullable
    /* JADX INFO: renamed from: a */
    public abstract Object mo51100a(T t8, @NotNull InterfaceC4681b<? super Unit> interfaceC4681b);

    @Nullable
    /* JADX INFO: renamed from: e */
    public abstract Object mo51101e(@NotNull Iterator<? extends T> it, @NotNull InterfaceC4681b<? super Unit> interfaceC4681b);

    @Nullable
    /* JADX INFO: renamed from: f */
    public final Object m51105f(@NotNull Sequence<? extends T> sequence, @NotNull InterfaceC4681b<? super Unit> interfaceC4681b) {
        Object objMo51101e = mo51101e(sequence.iterator(), interfaceC4681b);
        return objMo51101e == C5447c.m24843e() ? objMo51101e : Unit.f28062a;
    }
}
