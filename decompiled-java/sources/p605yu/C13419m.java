package p605yu;

import com.github.luben.zstd.BuildConfig;
import java.util.Iterator;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.sequences.Sequence;

/* JADX INFO: renamed from: yu.m */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\"\n\u0000\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a#\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0019\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a#\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\u0007\u0010\b\u001a-\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\b\b\u0000\u0010\u0000*\u00020\t2\u000e\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\n¢\u0006\u0004\b\f\u0010\r\u001a?\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\b\b\u0000\u0010\u0000*\u00020\t2\b\u0010\u000e\u001a\u0004\u0018\u00018\u00002\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u000fH\u0007¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m29992d2 = {"T", BuildConfig.FLAVOR, "Lkotlin/sequences/Sequence;", "e", "(Ljava/util/Iterator;)Lkotlin/sequences/Sequence;", "g", "()Lkotlin/sequences/Sequence;", "f", "(Lkotlin/sequences/Sequence;)Lkotlin/sequences/Sequence;", BuildConfig.FLAVOR, "Lkotlin/Function0;", "nextFunction", "i", "(Lkotlin/jvm/functions/Function0;)Lkotlin/sequences/Sequence;", "seed", "Lkotlin/Function1;", "h", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Lkotlin/sequences/Sequence;", "kotlin-stdlib"}, m29993k = 5, m29994mv = {2, 2, 0}, m29996xi = 49, m29997xs = "kotlin/sequences/SequencesKt")
public class C13419m extends C13416j {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: yu.m$a */
    @Metadata(m29991d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m29992d2 = {"yu/m$a", "Lkotlin/sequences/Sequence;", BuildConfig.FLAVOR, "iterator", "()Ljava/util/Iterator;", "kotlin-stdlib"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class a<T> implements Sequence<T> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Iterator f48969a;

        public a(Iterator it) {
            this.f48969a = it;
        }

        @Override // p638kotlin.sequences.Sequence
        public Iterator<T> iterator() {
            return this.f48969a;
        }
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public static <T> Sequence<T> m51110e(@NotNull Iterator<? extends T> it) {
        Intrinsics.checkNotNullParameter(it, "<this>");
        return m51111f(new a(it));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* JADX INFO: renamed from: f */
    public static <T> Sequence<T> m51111f(@NotNull Sequence<? extends T> sequence) {
        Intrinsics.checkNotNullParameter(sequence, "<this>");
        return sequence instanceof C13407a ? sequence : new C13407a(sequence);
    }

    @NotNull
    /* JADX INFO: renamed from: g */
    public static <T> Sequence<T> m51112g() {
        return C13410d.f48949a;
    }

    @NotNull
    /* JADX INFO: renamed from: h */
    public static <T> Sequence<T> m51113h(@Nullable final T t8, @NotNull Function1<? super T, ? extends T> nextFunction) {
        Intrinsics.checkNotNullParameter(nextFunction, "nextFunction");
        return t8 == null ? C13410d.f48949a : new C13412f(new Function0() { // from class: yu.k
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C13419m.m51116k(t8);
            }
        }, nextFunction);
    }

    @NotNull
    /* JADX INFO: renamed from: i */
    public static <T> Sequence<T> m51114i(@NotNull final Function0<? extends T> nextFunction) {
        Intrinsics.checkNotNullParameter(nextFunction, "nextFunction");
        return m51111f(new C13412f(nextFunction, new Function1() { // from class: yu.l
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C13419m.m51115j(nextFunction, obj);
            }
        }));
    }

    /* JADX INFO: renamed from: j */
    public static final Object m51115j(Function0 function0, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return function0.invoke();
    }

    /* JADX INFO: renamed from: k */
    public static final Object m51116k(Object obj) {
        return obj;
    }
}
