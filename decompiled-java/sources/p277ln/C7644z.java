package p277ln;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.AbstractC7267m;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ln.z */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000:\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a{\u0010\t\u001a\u001e0\bR\u001a\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0006\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u0002\"\u0004\b\u0003\u0010\u00032\u0018\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00042\u001e\u0010\u0007\u001a\u001a\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0006¢\u0006\u0004\b\t\u0010\n\u001a\u0087\u0001\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u000f\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u0002\"\u0004\b\u0003\u0010\u0003*\u001a\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u00062\b\b\u0002\u0010\f\u001a\u00020\u000b2(\u0010\u0011\u001a$\u0012\u001a\u0012\u00180\u000eR\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u000f\u0012\u0004\u0012\u00020\u00100\r¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u008b\u0001\u0010\u0015\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u000f\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u0002\"\u0004\b\u0003\u0010\u0003*\u001a\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u00062\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00142(\u0010\u0011\u001a$\u0012\u001a\u0012\u00180\u000eR\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u000f\u0012\u0004\u0012\u00020\u00100\r¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m29992d2 = {"PropsT", "StateT", "OutputT", "RenderingT", "Lln/a;", "baseContext", "Lln/k;", "workflow", "Lln/k$a;", "a", "(Lln/a;Lln/k;)Lln/k$a;", BuildConfig.FLAVOR, "name", "Lkotlin/Function1;", "Lln/r$c;", "Lln/r;", BuildConfig.FLAVOR, "update", "b", "(Lln/k;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Lln/r;", "Lkotlin/Function0;", "c", "(Lln/k;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)Lln/r;", "wf1-workflow-core"}, m29993k = 5, m29994mv = {1, 6, 0}, m29996xi = 48, m29997xs = "com/squareup/workflow1/Workflows")
public final /* synthetic */ class C7644z {

    /* JADX INFO: renamed from: ln.z$a */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u0002\"\u0004\b\u0003\u0010\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m29992d2 = {"PropsT", "StateT", "OutputT", "RenderingT", BuildConfig.FLAVOR, "b", "()Ljava/lang/String;"}, m29993k = 3, m29994mv = {1, 6, 0})
    public static final class a extends AbstractC7267m implements Function0<String> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f29131i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str) {
            super(0);
            this.f29131i = str;
        }

        @Override // p638kotlin.jvm.functions.Function0
        @NotNull
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return this.f29131i;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [StateT, OutputT, PropsT] */
    /* JADX INFO: renamed from: ln.z$b */
    @Metadata(m29991d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0001J)\u0010\u0004\u001a\u00020\u0003*\u00180\u0002R\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0001H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m29992d2 = {"ln/z$b", "Lln/r;", "Lln/r$c;", BuildConfig.FLAVOR, "a", "(Lln/r$c;)V", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", "wf1-workflow-core"}, m29993k = 1, m29994mv = {1, 6, 0}, m29996xi = 48)
    public static final class b<OutputT, PropsT, StateT> extends AbstractC7636r<PropsT, StateT, OutputT> {

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ Function1<AbstractC7636r<? super PropsT, StateT, ? extends OutputT>.c, Unit> f29132c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ Function0<String> f29133d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ AbstractC7629k<PropsT, StateT, OutputT, RenderingT> f29134e;

        /* JADX WARN: Multi-variable type inference failed */
        public b(Function1<? super AbstractC7636r<? super PropsT, StateT, ? extends OutputT>.c, Unit> function1, Function0<String> function0, AbstractC7629k<? super PropsT, StateT, ? extends OutputT, ? extends RenderingT> abstractC7629k) {
            this.f29132c = function1;
            this.f29133d = function0;
            this.f29134e = abstractC7629k;
        }

        @Override // p277ln.AbstractC7636r
        /* JADX INFO: renamed from: a */
        public void mo31530a(@NotNull AbstractC7636r<? super PropsT, StateT, ? extends OutputT>.c cVar) {
            Intrinsics.checkNotNullParameter(cVar, "<this>");
            this.f29132c.invoke(cVar);
        }

        @NotNull
        public String toString() {
            return "action(" + this.f29133d.invoke() + ")-" + this.f29134e;
        }
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public static final <PropsT, StateT, OutputT, RenderingT> AbstractC7629k<PropsT, StateT, OutputT, RenderingT>.a m31629a(@NotNull InterfaceC7616a<? extends PropsT, StateT, ? super OutputT> baseContext, @NotNull AbstractC7629k<? super PropsT, StateT, ? extends OutputT, ? extends RenderingT> workflow) {
        Intrinsics.checkNotNullParameter(baseContext, "baseContext");
        Intrinsics.checkNotNullParameter(workflow, "workflow");
        AbstractC7629k<PropsT, StateT, OutputT, RenderingT>.a aVar = baseContext instanceof AbstractC7629k.a ? (AbstractC7629k.a) baseContext : null;
        return aVar == null ? new AbstractC7629k.a(workflow, baseContext) : aVar;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public static final <PropsT, StateT, OutputT, RenderingT> AbstractC7636r<PropsT, StateT, OutputT> m31630b(@NotNull AbstractC7629k<? super PropsT, StateT, ? extends OutputT, ? extends RenderingT> abstractC7629k, @NotNull String name, @NotNull Function1<? super AbstractC7636r<? super PropsT, StateT, ? extends OutputT>.c, Unit> update) {
        Intrinsics.checkNotNullParameter(abstractC7629k, "<this>");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(update, "update");
        return C7641w.m31616e(abstractC7629k, new a(name), update);
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public static final <PropsT, StateT, OutputT, RenderingT> AbstractC7636r<PropsT, StateT, OutputT> m31631c(@NotNull AbstractC7629k<? super PropsT, StateT, ? extends OutputT, ? extends RenderingT> abstractC7629k, @NotNull Function0<String> name, @NotNull Function1<? super AbstractC7636r<? super PropsT, StateT, ? extends OutputT>.c, Unit> update) {
        Intrinsics.checkNotNullParameter(abstractC7629k, "<this>");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(update, "update");
        return new b(update, name, abstractC7629k);
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ AbstractC7636r m31632d(AbstractC7629k abstractC7629k, String str, Function1 function1, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = BuildConfig.FLAVOR;
        }
        return C7641w.m31615d(abstractC7629k, str, function1);
    }
}
