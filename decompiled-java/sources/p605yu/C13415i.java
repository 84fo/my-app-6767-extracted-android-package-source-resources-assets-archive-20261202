package p605yu;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import java.util.Iterator;
import org.jetbrains.annotations.NotNull;
import p140fu.C5446b;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.sequences.Sequence;

/* JADX INFO: renamed from: yu.i */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u00000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010(\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u001aG\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\"\u0004\b\u0000\u0010\u00002*\b\u0001\u0010\u0006\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0001H\u0007¢\u0006\u0004\b\b\u0010\t\u001aG\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n\"\u0004\b\u0000\u0010\u00002*\b\u0001\u0010\u0006\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0001H\u0007¢\u0006\u0004\b\u000b\u0010\f*\f\b\u0002\u0010\u000e\"\u00020\r2\u00020\r¨\u0006\u000f"}, m29992d2 = {"T", "Lkotlin/Function2;", "Lyu/h;", "Leu/b;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "block", "Lkotlin/sequences/Sequence;", "b", "(Lkotlin/jvm/functions/Function2;)Lkotlin/sequences/Sequence;", BuildConfig.FLAVOR, "a", "(Lkotlin/jvm/functions/Function2;)Ljava/util/Iterator;", BuildConfig.FLAVOR, "State", "kotlin-stdlib"}, m29993k = 5, m29994mv = {2, 2, 0}, m29996xi = 49, m29997xs = "kotlin/sequences/SequencesKt")
public class C13415i {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: yu.i$a */
    @Metadata(m29991d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m29992d2 = {"yu/i$a", "Lkotlin/sequences/Sequence;", BuildConfig.FLAVOR, "iterator", "()Ljava/util/Iterator;", "kotlin-stdlib"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class a<T> implements Sequence<T> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function2 f48966a;

        public a(Function2 function2) {
            this.f48966a = function2;
        }

        @Override // p638kotlin.sequences.Sequence
        public Iterator<T> iterator() {
            return C13415i.m51106a(this.f48966a);
        }
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public static <T> Iterator<T> m51106a(@NotNull Function2<? super AbstractC13414h<? super T>, ? super InterfaceC4681b<? super Unit>, ? extends Object> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        C13413g c13413g = new C13413g();
        c13413g.m51104k(C5446b.m24839a(block, c13413g, c13413g));
        return c13413g;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public static <T> Sequence<T> m51107b(@NotNull Function2<? super AbstractC13414h<? super T>, ? super InterfaceC4681b<? super Unit>, ? extends Object> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        return new a(block);
    }
}
