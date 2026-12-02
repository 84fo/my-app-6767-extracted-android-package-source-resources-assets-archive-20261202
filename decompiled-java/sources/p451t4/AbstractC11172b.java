package p451t4;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.Uri;
import android.util.Log;
import android.view.InputEvent;
import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p376q4.C10226a;
import p376q4.C10227b;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.AbstractC7267m;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: t4.b */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b&\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H¦@¢\u0006\u0004\b\u0007\u0010\bJ\"\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH§@¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\tH§@¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0012H§@¢\u0006\u0004\b\u0014\u0010\u0015J\u0018\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0016H§@¢\u0006\u0004\b\u0017\u0010\u0018J\u0018\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0019H§@¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cH§@¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m29992d2 = {"Lt4/b;", BuildConfig.FLAVOR, "<init>", "()V", "Lt4/a;", "deletionRequest", BuildConfig.FLAVOR, "a", "(Lt4/a;Leu/b;)Ljava/lang/Object;", "Landroid/net/Uri;", "attributionSource", "Landroid/view/InputEvent;", "inputEvent", "c", "(Landroid/net/Uri;Landroid/view/InputEvent;Leu/b;)Ljava/lang/Object;", "trigger", "e", "(Landroid/net/Uri;Leu/b;)Ljava/lang/Object;", "Lt4/i;", "request", "f", "(Lt4/i;Leu/b;)Ljava/lang/Object;", "Lt4/j;", "g", "(Lt4/j;Leu/b;)Ljava/lang/Object;", "Lt4/h;", "d", "(Lt4/h;Leu/b;)Ljava/lang/Object;", BuildConfig.FLAVOR, "b", "(Leu/b;)Ljava/lang/Object;", "ads-adservices_release"}, m29993k = 1, m29994mv = {1, 8, 0}, m29996xi = 48)
public abstract class AbstractC11172b {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: t4.b$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u000b¨\u0006\r"}, m29992d2 = {"Lt4/b$a;", BuildConfig.FLAVOR, "<init>", "()V", "Landroid/content/Context;", "context", "Lt4/b;", "a", "(Landroid/content/Context;)Lt4/b;", BuildConfig.FLAVOR, "MEASUREMENT_API_STATE_DISABLED", "I", "MEASUREMENT_API_STATE_ENABLED", "ads-adservices_release"}, m29993k = 1, m29994mv = {1, 8, 0}, m29996xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: t4.b$a$a, reason: collision with other inner class name */
        @Metadata(m29991d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Landroid/content/Context;", "it", "Lt4/c;", "a", "(Landroid/content/Context;)Lt4/c;"}, m29993k = 3, m29994mv = {1, 8, 0})
        public static final class C14223a extends AbstractC7267m implements Function1<Context, C11173c> {

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Context f41422i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C14223a(Context context) {
                super(1);
                this.f41422i = context;
            }

            @Override // p638kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final C11173c invoke(Context it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return new C11173c(this.f41422i);
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @SuppressLint({"NewApi", "ClassVerificationFailure"})
        @Nullable
        /* JADX INFO: renamed from: a */
        public final AbstractC11172b m43972a(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            StringBuilder sb2 = new StringBuilder();
            sb2.append("AdServicesInfo.version=");
            C10226a c10226a = C10226a.f38551a;
            sb2.append(c10226a.m40975a());
            Log.d("MeasurementManager", sb2.toString());
            if (c10226a.m40975a() >= 5) {
                return new C11176f(context);
            }
            if (c10226a.m40976b() >= 9) {
                return (AbstractC11172b) C10227b.f38554a.m40979a(context, "MeasurementManager", new C14223a(context));
            }
            return null;
        }

        public Companion() {
        }
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public abstract Object mo43965a(@NotNull C11171a c11171a, @NotNull InterfaceC4681b<? super Unit> interfaceC4681b);

    @Nullable
    /* JADX INFO: renamed from: b */
    public abstract Object mo43966b(@NotNull InterfaceC4681b<? super Integer> interfaceC4681b);

    @Nullable
    /* JADX INFO: renamed from: c */
    public abstract Object mo43967c(@NotNull Uri uri, @Nullable InputEvent inputEvent, @NotNull InterfaceC4681b<? super Unit> interfaceC4681b);

    @Nullable
    /* JADX INFO: renamed from: d */
    public abstract Object mo43968d(@NotNull C11178h c11178h, @NotNull InterfaceC4681b<? super Unit> interfaceC4681b);

    @Nullable
    /* JADX INFO: renamed from: e */
    public abstract Object mo43969e(@NotNull Uri uri, @NotNull InterfaceC4681b<? super Unit> interfaceC4681b);

    @Nullable
    /* JADX INFO: renamed from: f */
    public abstract Object mo43970f(@NotNull C11179i c11179i, @NotNull InterfaceC4681b<? super Unit> interfaceC4681b);

    @Nullable
    /* JADX INFO: renamed from: g */
    public abstract Object mo43971g(@NotNull C11180j c11180j, @NotNull InterfaceC4681b<? super Unit> interfaceC4681b);
}
