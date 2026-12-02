package p277ln;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;
import p638kotlin.Pair;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.AbstractC7267m;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ln.b0 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u00002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001ae\u0010\n\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0007\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00032(\u0010\t\u001a$\u0012\u001a\u0012\u00180\u0006R\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0005¢\u0006\u0004\b\n\u0010\u000b\u001ai\u0010\r\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0007\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\f2(\u0010\t\u001a$\u0012\u001a\u0012\u00180\u0006R\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0005¢\u0006\u0004\b\r\u0010\u000e\u001aY\u0010\u0013\u001a\u0016\u0012\u0004\u0012\u00028\u0001\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0002\u0018\u00010\u00120\u0011\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u0002*\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00072\u0006\u0010\u000f\u001a\u00028\u00002\u0006\u0010\u0010\u001a\u00028\u0001¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m29992d2 = {"PropsT", "StateT", "OutputT", BuildConfig.FLAVOR, "name", "Lkotlin/Function1;", "Lln/r$c;", "Lln/r;", BuildConfig.FLAVOR, "apply", "a", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Lln/r;", "Lkotlin/Function0;", "b", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)Lln/r;", "props", "state", "Lkotlin/Pair;", "Lln/v;", "d", "(Lln/r;Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;", "wf1-workflow-core"}, m29993k = 5, m29994mv = {1, 6, 0}, m29996xi = 48, m29997xs = "com/squareup/workflow1/Workflows")
public final /* synthetic */ class C7619b0 {

    /* JADX INFO: renamed from: ln.b0$a */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m29992d2 = {"PropsT", "StateT", "OutputT", BuildConfig.FLAVOR, "b", "()Ljava/lang/String;"}, m29993k = 3, m29994mv = {1, 6, 0})
    public static final class a extends AbstractC7267m implements Function0<String> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f29054i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str) {
            super(0);
            this.f29054i = str;
        }

        @Override // p638kotlin.jvm.functions.Function0
        @NotNull
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return this.f29054i;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [StateT, OutputT, PropsT] */
    /* JADX INFO: renamed from: ln.b0$b */
    @Metadata(m29991d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0001J)\u0010\u0004\u001a\u00020\u0003*\u00180\u0002R\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0001H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m29992d2 = {"ln/b0$b", "Lln/r;", "Lln/r$c;", BuildConfig.FLAVOR, "a", "(Lln/r$c;)V", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", "wf1-workflow-core"}, m29993k = 1, m29994mv = {1, 6, 0}, m29996xi = 48)
    public static final class b<OutputT, PropsT, StateT> extends AbstractC7636r<PropsT, StateT, OutputT> {

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ Function1<AbstractC7636r<? super PropsT, StateT, ? extends OutputT>.c, Unit> f29055c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ Function0<String> f29056d;

        /* JADX WARN: Multi-variable type inference failed */
        public b(Function1<? super AbstractC7636r<? super PropsT, StateT, ? extends OutputT>.c, Unit> function1, Function0<String> function0) {
            this.f29055c = function1;
            this.f29056d = function0;
        }

        @Override // p277ln.AbstractC7636r
        /* JADX INFO: renamed from: a */
        public void mo31530a(@NotNull AbstractC7636r<? super PropsT, StateT, ? extends OutputT>.c cVar) {
            Intrinsics.checkNotNullParameter(cVar, "<this>");
            this.f29055c.invoke(cVar);
        }

        @NotNull
        public String toString() {
            return "WorkflowAction(" + this.f29056d.invoke() + ")@" + hashCode();
        }
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public static final <PropsT, StateT, OutputT> AbstractC7636r<PropsT, StateT, OutputT> m31531a(@NotNull String name, @NotNull Function1<? super AbstractC7636r<? super PropsT, StateT, ? extends OutputT>.c, Unit> apply) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(apply, "apply");
        return C7641w.m31614c(new a(name), apply);
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public static final <PropsT, StateT, OutputT> AbstractC7636r<PropsT, StateT, OutputT> m31532b(@NotNull Function0<String> name, @NotNull Function1<? super AbstractC7636r<? super PropsT, StateT, ? extends OutputT>.c, Unit> apply) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(apply, "apply");
        return new b(apply, name);
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ AbstractC7636r m31533c(String str, Function1 function1, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = BuildConfig.FLAVOR;
        }
        return C7641w.m31613b(str, function1);
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public static final <PropsT, StateT, OutputT> Pair<StateT, WorkflowOutput<OutputT>> m31534d(@NotNull AbstractC7636r<? super PropsT, StateT, ? extends OutputT> abstractC7636r, PropsT propst, StateT statet) {
        Intrinsics.checkNotNullParameter(abstractC7636r, "<this>");
        AbstractC7636r<? super Object, StateT, ? extends Object>.c cVar = new AbstractC7636r.c(abstractC7636r, propst, statet);
        abstractC7636r.mo31530a(cVar);
        return new Pair<>(cVar.m31587c(), cVar.m31585a());
    }
}
