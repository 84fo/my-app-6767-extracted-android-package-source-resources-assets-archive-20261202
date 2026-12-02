package pn;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p313nn.ViewEnvironmentKey;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.C7252d0;
import p638kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v0 pn.a, still in use, count: 1, list:
  (r0v0 pn.a) from 0x002c: SPUT (r0v0 pn.a) pn.a.b pn.a
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: renamed from: pn.a */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0087\u0001\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m29992d2 = {"Lpn/a;", BuildConfig.FLAVOR, "<init>", "(Ljava/lang/String;I)V", "a", "c", "d", "e", "wf1-container-android"}, m29993k = 1, m29994mv = {1, 6, 0}, m29996xi = 48)
public final class EnumC10083a {
    None,
    First,
    Other;


    /* JADX INFO: renamed from: b */
    @NotNull
    public static final EnumC10083a f37871b = new EnumC10083a();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: pn.a$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004R\u001a\u0010\u0005\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m29992d2 = {"Lpn/a$a;", "Lnn/a0;", "Lpn/a;", "<init>", "()V", "default", "Lpn/a;", "b", "()Lpn/a;", "wf1-container-android"}, m29993k = 1, m29994mv = {1, 6, 0}, m29996xi = 48)
    public static final class Companion extends ViewEnvironmentKey<EnumC10083a> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Override // p313nn.ViewEnvironmentKey
        @NotNull
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public EnumC10083a mo29016a() {
            return EnumC10083a.f37871b;
        }

        public Companion() {
            super(C7252d0.m30323b(EnumC10083a.class));
        }
    }

    static {
    }

    public EnumC10083a() {
        super(str, i);
    }

    public static EnumC10083a valueOf(String str) {
        return (EnumC10083a) Enum.valueOf(EnumC10083a.class, str);
    }

    public static EnumC10083a[] values() {
        return (EnumC10083a[]) f37875f.clone();
    }
}
