package p468u3;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.InterfaceC1052x;
import p638kotlin.Metadata;
import p638kotlin.coroutines.CoroutineContext;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: u3.w */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b0\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\u0005B\t\b\u0004¢\u0006\u0004\b\u0003\u0010\u0004\u0082\u0001\u0001\u0006¨\u0006\u0007"}, m29992d2 = {"Lu3/w;", "T", BuildConfig.FLAVOR, "<init>", "()V", "a", "Lu3/w$a;", "datastore-core_release"}, m29993k = 1, m29994mv = {1, 8, 0}, m29996xi = 48)
public abstract class AbstractC11627w<T> {

    /* JADX INFO: renamed from: u3.w$a */
    @Metadata(m29991d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u00028\u00010\u0002BQ\u0012\"\u0010\u0006\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\u0007\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR3\u0010\u0006\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00038\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u000f\u0010\u0015R\"\u0010\n\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0019\u001a\u0004\b\u0013\u0010\u001a¨\u0006\u001b"}, m29992d2 = {"Lu3/w$a;", "T", "Lu3/w;", "Lkotlin/Function2;", "Leu/b;", BuildConfig.FLAVOR, "transform", "Lav/x;", "ack", "Lu3/d0;", "lastState", "Lkotlin/coroutines/CoroutineContext;", "callerContext", "<init>", "(Lkotlin/jvm/functions/Function2;Lav/x;Lu3/d0;Lkotlin/coroutines/CoroutineContext;)V", "a", "Lkotlin/jvm/functions/Function2;", "d", "()Lkotlin/jvm/functions/Function2;", "b", "Lav/x;", "()Lav/x;", "c", "Lu3/d0;", "()Lu3/d0;", "Lkotlin/coroutines/CoroutineContext;", "()Lkotlin/coroutines/CoroutineContext;", "datastore-core_release"}, m29993k = 1, m29994mv = {1, 8, 0}, m29996xi = 48)
    public static final class a<T> extends AbstractC11627w<T> {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final Function2<T, InterfaceC4681b<? super T>, Object> transform;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final InterfaceC1052x<T> ack;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @Nullable
        public final AbstractC11601d0<T> lastState;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final CoroutineContext callerContext;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(@NotNull Function2<? super T, ? super InterfaceC4681b<? super T>, ? extends Object> transform, @NotNull InterfaceC1052x<T> ack, @Nullable AbstractC11601d0<T> abstractC11601d0, @NotNull CoroutineContext callerContext) {
            super(null);
            Intrinsics.checkNotNullParameter(transform, "transform");
            Intrinsics.checkNotNullParameter(ack, "ack");
            Intrinsics.checkNotNullParameter(callerContext, "callerContext");
            this.transform = transform;
            this.ack = ack;
            this.lastState = abstractC11601d0;
            this.callerContext = callerContext;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final InterfaceC1052x<T> m45120a() {
            return this.ack;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final CoroutineContext getCallerContext() {
            return this.callerContext;
        }

        @Nullable
        /* JADX INFO: renamed from: c */
        public AbstractC11601d0<T> m45122c() {
            return this.lastState;
        }

        @NotNull
        /* JADX INFO: renamed from: d */
        public final Function2<T, InterfaceC4681b<? super T>, Object> m45123d() {
            return this.transform;
        }
    }

    public /* synthetic */ AbstractC11627w(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AbstractC11627w() {
    }
}
