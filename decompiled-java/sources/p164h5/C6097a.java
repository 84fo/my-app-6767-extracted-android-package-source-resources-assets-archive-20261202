package p164h5;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: h5.a */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m29992d2 = {"Lh5/a;", "Lh5/f;", "a", "sqlite"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C6097a implements InterfaceC6102f {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: h5.a$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0007\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ)\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m29992d2 = {"Lh5/a$a;", BuildConfig.FLAVOR, "<init>", "()V", "Lh5/e;", "statement", BuildConfig.FLAVOR, "bindArgs", BuildConfig.FLAVOR, "b", "(Lh5/e;[Ljava/lang/Object;)V", BuildConfig.FLAVOR, "index", "arg", "a", "(Lh5/e;ILjava/lang/Object;)V", "sqlite"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final void m26617a(InterfaceC6101e statement, int index, Object arg) {
            if (arg == null) {
                statement.mo8099F(index);
                return;
            }
            if (arg instanceof byte[]) {
                statement.mo8098C(index, (byte[]) arg);
                return;
            }
            if (arg instanceof Float) {
                statement.mo8105g0(index, ((Number) arg).floatValue());
                return;
            }
            if (arg instanceof Double) {
                statement.mo8105g0(index, ((Number) arg).doubleValue());
                return;
            }
            if (arg instanceof Long) {
                statement.mo8097B(index, ((Number) arg).longValue());
                return;
            }
            if (arg instanceof Integer) {
                statement.mo8097B(index, ((Number) arg).intValue());
                return;
            }
            if (arg instanceof Short) {
                statement.mo8097B(index, ((Number) arg).shortValue());
                return;
            }
            if (arg instanceof Byte) {
                statement.mo8097B(index, ((Number) arg).byteValue());
                return;
            }
            if (arg instanceof String) {
                statement.mo8101N1(index, (String) arg);
                return;
            }
            if (arg instanceof Boolean) {
                statement.mo8097B(index, ((Boolean) arg).booleanValue() ? 1L : 0L);
                return;
            }
            throw new IllegalArgumentException("Cannot bind " + arg + " at index " + index + " Supported types: Null, ByteArray, Float, Double, Long, Int, Short, Byte, String");
        }

        /* JADX INFO: renamed from: b */
        public final void m26618b(@NotNull InterfaceC6101e statement, @Nullable Object[] bindArgs) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            if (bindArgs == null) {
                return;
            }
            int length = bindArgs.length;
            int i10 = 0;
            while (i10 < length) {
                Object obj = bindArgs[i10];
                i10++;
                m26617a(statement, i10, obj);
            }
        }

        public Companion() {
        }
    }
}
