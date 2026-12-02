package p581y3;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.InterfaceC6009f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p087dv.InterfaceC3920h;
import p140fu.C5447c;
import p468u3.InterfaceC11610i;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: y3.d */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0015\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005J4\u0010\n\u001a\u00020\u00022\"\u0010\t\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0006H\u0096@¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\fR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00020\r8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m29992d2 = {"Ly3/d;", "Lu3/i;", "Ly3/f;", "delegate", "<init>", "(Lu3/i;)V", "Lkotlin/Function2;", "Leu/b;", BuildConfig.FLAVOR, "transform", "a", "(Lkotlin/jvm/functions/Function2;Leu/b;)Ljava/lang/Object;", "Lu3/i;", "Ldv/h;", "getData", "()Ldv/h;", "data", "datastore-preferences-core_release"}, m29993k = 1, m29994mv = {1, 8, 0}, m29996xi = 48)
public final class C13045d implements InterfaceC11610i<AbstractC13047f> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC11610i<AbstractC13047f> delegate;

    /* JADX INFO: renamed from: y3.d$a */
    @Metadata(m29991d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Ly3/f;", "it", "<anonymous>", "(Ly3/f;)Ly3/f;"}, m29993k = 3, m29994mv = {1, 8, 0})
    @InterfaceC6009f(m26365c = "androidx.datastore.preferences.core.PreferenceDataStore$updateData$2", m26366f = "PreferenceDataStoreFactory.kt", m26367l = {94}, m26368m = "invokeSuspend")
    public static final class a extends AbstractC6016m implements Function2<AbstractC13047f, InterfaceC4681b<? super AbstractC13047f>, Object> {

        /* JADX INFO: renamed from: t */
        public int f47790t;

        /* JADX INFO: renamed from: u */
        public /* synthetic */ Object f47791u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ Function2<AbstractC13047f, InterfaceC4681b<? super AbstractC13047f>, Object> f47792v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Function2<? super AbstractC13047f, ? super InterfaceC4681b<? super AbstractC13047f>, ? extends Object> function2, InterfaceC4681b<? super a> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f47792v = function2;
        }

        @Override // gu.AbstractC6004a
        @NotNull
        public final InterfaceC4681b<Unit> create(@Nullable Object obj, @NotNull InterfaceC4681b<?> interfaceC4681b) {
            a aVar = new a(this.f47792v, interfaceC4681b);
            aVar.f47791u = obj;
            return aVar;
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f47790t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                AbstractC13047f abstractC13047f = (AbstractC13047f) this.f47791u;
                Function2<AbstractC13047f, InterfaceC4681b<? super AbstractC13047f>, Object> function2 = this.f47792v;
                this.f47790t = 1;
                obj = function2.invoke(abstractC13047f, this);
                if (obj == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
            }
            AbstractC13047f abstractC13047f2 = (AbstractC13047f) obj;
            Intrinsics.m30302d(abstractC13047f2, "null cannot be cast to non-null type androidx.datastore.preferences.core.MutablePreferences");
            ((C13044c) abstractC13047f2).m49836f();
            return abstractC13047f2;
        }

        @Override // p638kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull AbstractC13047f abstractC13047f, @Nullable InterfaceC4681b<? super AbstractC13047f> interfaceC4681b) {
            return ((a) create(abstractC13047f, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    public C13045d(@NotNull InterfaceC11610i<AbstractC13047f> delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.delegate = delegate;
    }

    @Override // p468u3.InterfaceC11610i
    @Nullable
    /* JADX INFO: renamed from: a */
    public Object mo45044a(@NotNull Function2<? super AbstractC13047f, ? super InterfaceC4681b<? super AbstractC13047f>, ? extends Object> function2, @NotNull InterfaceC4681b<? super AbstractC13047f> interfaceC4681b) {
        return this.delegate.mo45044a(new a(function2, null), interfaceC4681b);
    }

    @Override // p468u3.InterfaceC11610i
    @NotNull
    public InterfaceC3920h<AbstractC13047f> getData() {
        return this.delegate.getData();
    }
}
