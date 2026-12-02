package p469u4;

import android.annotation.SuppressLint;
import android.content.Context;
import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p376q4.C10226a;
import p376q4.C10227b;
import p638kotlin.Metadata;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.AbstractC7267m;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: u4.j */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007B\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H§@¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m29992d2 = {"Lu4/j;", BuildConfig.FLAVOR, "<init>", "()V", "Lu4/b;", "request", "Lu4/e;", "a", "(Lu4/b;Leu/b;)Ljava/lang/Object;", "ads-adservices_release"}, m29993k = 1, m29994mv = {1, 8, 0}, m29996xi = 48)
public abstract class AbstractC11640j {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: u4.j$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m29992d2 = {"Lu4/j$a;", BuildConfig.FLAVOR, "<init>", "()V", "Landroid/content/Context;", "context", "Lu4/j;", "a", "(Landroid/content/Context;)Lu4/j;", "ads-adservices_release"}, m29993k = 1, m29994mv = {1, 8, 0}, m29996xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: u4.j$a$a, reason: collision with other inner class name */
        @Metadata(m29991d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Landroid/content/Context;", "it", "Lu4/k;", "a", "(Landroid/content/Context;)Lu4/k;"}, m29993k = 3, m29994mv = {1, 8, 0})
        public static final class C14234a extends AbstractC7267m implements Function1<Context, C11641k> {

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Context f42688i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C14234a(Context context) {
                super(1);
                this.f42688i = context;
            }

            @Override // p638kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final C11641k invoke(Context it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return new C11641k(this.f42688i);
            }
        }

        /* JADX INFO: renamed from: u4.j$a$b */
        @Metadata(m29991d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Landroid/content/Context;", "it", "Lu4/l;", "a", "(Landroid/content/Context;)Lu4/l;"}, m29993k = 3, m29994mv = {1, 8, 0})
        public static final class b extends AbstractC7267m implements Function1<Context, C11642l> {

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Context f42689i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(Context context) {
                super(1);
                this.f42689i = context;
            }

            @Override // p638kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final C11642l invoke(Context it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return new C11642l(this.f42689i);
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @SuppressLint({"NewApi", "ClassVerificationFailure"})
        @Nullable
        /* JADX INFO: renamed from: a */
        public final AbstractC11640j m45144a(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            C10226a c10226a = C10226a.f38551a;
            if (c10226a.m40975a() >= 11) {
                return new C11645o(context);
            }
            if (c10226a.m40975a() >= 5) {
                return new C11647q(context);
            }
            if (c10226a.m40975a() == 4) {
                return new C11646p(context);
            }
            if (c10226a.m40976b() >= 11) {
                return (AbstractC11640j) C10227b.f38554a.m40979a(context, "TopicsManager", new C14234a(context));
            }
            if (c10226a.m40976b() >= 9) {
                return (AbstractC11640j) C10227b.f38554a.m40979a(context, "TopicsManager", new b(context));
            }
            return null;
        }

        public Companion() {
        }
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public abstract Object mo45143a(@NotNull C11632b c11632b, @NotNull InterfaceC4681b<? super C11635e> interfaceC4681b);
}
