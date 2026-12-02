package p581y3;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.InterfaceC6009f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p140fu.C5447c;
import p468u3.InterfaceC11610i;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: y3.j */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u001a>\u0010\b\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u00002\"\u0010\u0007\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0002H\u0086@¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m29992d2 = {"Lu3/i;", "Ly3/f;", "Lkotlin/Function2;", "Ly3/c;", "Leu/b;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "transform", "a", "(Lu3/i;Lkotlin/jvm/functions/Function2;Leu/b;)Ljava/lang/Object;", "datastore-preferences-core_release"}, m29993k = 2, m29994mv = {1, 8, 0}, m29996xi = 48)
public final class C13051j {

    /* JADX INFO: renamed from: y3.j$a */
    @Metadata(m29991d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Ly3/f;", "it", "<anonymous>", "(Ly3/f;)Ly3/f;"}, m29993k = 3, m29994mv = {1, 8, 0})
    @InterfaceC6009f(m26365c = "androidx.datastore.preferences.core.PreferencesKt$edit$2", m26366f = "Preferences.kt", m26367l = {358}, m26368m = "invokeSuspend")
    public static final class a extends AbstractC6016m implements Function2<AbstractC13047f, InterfaceC4681b<? super AbstractC13047f>, Object> {

        /* JADX INFO: renamed from: t */
        public int f47800t;

        /* JADX INFO: renamed from: u */
        public /* synthetic */ Object f47801u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ Function2<C13044c, InterfaceC4681b<? super Unit>, Object> f47802v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Function2<? super C13044c, ? super InterfaceC4681b<? super Unit>, ? extends Object> function2, InterfaceC4681b<? super a> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f47802v = function2;
        }

        @Override // gu.AbstractC6004a
        @NotNull
        public final InterfaceC4681b<Unit> create(@Nullable Object obj, @NotNull InterfaceC4681b<?> interfaceC4681b) {
            a aVar = new a(this.f47802v, interfaceC4681b);
            aVar.f47801u = obj;
            return aVar;
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f47800t;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13044c c13044c = (C13044c) this.f47801u;
                C13947o.m52701b(obj);
                return c13044c;
            }
            C13947o.m52701b(obj);
            C13044c c13044cM49846c = ((AbstractC13047f) this.f47801u).m49846c();
            Function2<C13044c, InterfaceC4681b<? super Unit>, Object> function2 = this.f47802v;
            this.f47801u = c13044cM49846c;
            this.f47800t = 1;
            return function2.invoke(c13044cM49846c, this) == objM24843e ? objM24843e : c13044cM49846c;
        }

        @Override // p638kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull AbstractC13047f abstractC13047f, @Nullable InterfaceC4681b<? super AbstractC13047f> interfaceC4681b) {
            return ((a) create(abstractC13047f, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public static final Object m49865a(@NotNull InterfaceC11610i<AbstractC13047f> interfaceC11610i, @NotNull Function2<? super C13044c, ? super InterfaceC4681b<? super Unit>, ? extends Object> function2, @NotNull InterfaceC4681b<? super AbstractC13047f> interfaceC4681b) {
        return interfaceC11610i.mo45044a(new a(function2, null), interfaceC4681b);
    }
}
