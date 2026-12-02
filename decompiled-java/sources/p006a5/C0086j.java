package p006a5;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import java.util.Iterator;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p149g5.InterfaceC5639b;
import p149g5.InterfaceC5641d;
import p257kv.C7389g;
import p257kv.InterfaceC7383a;
import p519w1.C12404i;
import p634zt.C13927a;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.coroutines.CoroutineContext;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.StringsKt;

/* JADX INFO: renamed from: a5.j */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\f\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002:\u0002\u001a)B!\u0012\u0006\u0010\u0003\u001a\u00020\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u001a\u001a\u00020\u000e2\n\u0010\u0019\u001a\u00060\u0017j\u0002`\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\u001eH\u0096\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\u000e2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0096A¢\u0006\u0004\b#\u0010$J\u001a\u0010%\u001a\u00020\u001e2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0096\u0001¢\u0006\u0004\b%\u0010&J\u001a\u0010'\u001a\u00020\u000e2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0096\u0001¢\u0006\u0004\b'\u0010(R\u0014\u0010\u0003\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010+R\u0018\u0010-\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010,R\u0018\u00100\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010/R\u001a\u00103\u001a\b\u0018\u000101R\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u00102¨\u00064"}, m29992d2 = {"La5/j;", "Lg5/b;", "Lkv/a;", "delegate", "lock", BuildConfig.FLAVOR, "preparedStatementCacheSize", "<init>", "(Lg5/b;Lkv/a;I)V", BuildConfig.FLAVOR, "sql", "Lg5/d;", "w3", "(Ljava/lang/String;)Lg5/d;", BuildConfig.FLAVOR, "close", "()V", "Lkotlin/coroutines/CoroutineContext;", "context", "c", "(Lkotlin/coroutines/CoroutineContext;)La5/j;", "g", "()La5/j;", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "builder", "b", "(Ljava/lang/StringBuilder;)V", "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "G", "()Z", BuildConfig.FLAVOR, "owner", "d", "(Ljava/lang/Object;Leu/b;)Ljava/lang/Object;", "e", "(Ljava/lang/Object;)Z", "f", "(Ljava/lang/Object;)V", "a", "Lg5/b;", "Lkv/a;", "Lkotlin/coroutines/CoroutineContext;", "acquireCoroutineContext", BuildConfig.FLAVOR, "Ljava/lang/Throwable;", "acquireThrowable", "La5/j$b;", "La5/j$b;", "preparedStatementCache", "room-runtime"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C0086j implements InterfaceC5639b, InterfaceC7383a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5639b delegate;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC7383a lock;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    public CoroutineContext acquireCoroutineContext;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    public Throwable acquireThrowable;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @Nullable
    public final b preparedStatementCache;

    /* JADX INFO: renamed from: a5.j$a */
    @Metadata(m29991d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\"\u0010\f\u001a\u00020\u00052\b\b\u0001\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0096\u0001¢\u0006\u0004\b\f\u0010\rJ\"\u0010\u000f\u001a\u00020\u00052\b\b\u0001\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u000eH\u0096\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\"\u0010\u0012\u001a\u00020\u00052\b\b\u0001\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0011H\u0096\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0014\u001a\u00020\u00052\b\b\u0001\u0010\t\u001a\u00020\bH\u0096\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0016\u001a\u00020\n2\b\b\u0001\u0010\t\u001a\u00020\bH\u0096\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u0018\u001a\u00020\u000e2\b\b\u0001\u0010\t\u001a\u00020\bH\u0096\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001b\u001a\u00020\u001a2\b\b\u0001\u0010\t\u001a\u00020\bH\u0096\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001d\u001a\u00020\u00112\b\b\u0001\u0010\t\u001a\u00020\bH\u0096\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010\u001f\u001a\u00020\u001a2\b\b\u0001\u0010\t\u001a\u00020\bH\u0096\u0001¢\u0006\u0004\b\u001f\u0010\u001cJ\u0010\u0010 \u001a\u00020\bH\u0096\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010\"\u001a\u00020\u00112\b\b\u0001\u0010\t\u001a\u00020\bH\u0096\u0001¢\u0006\u0004\b\"\u0010\u001eJ\u0010\u0010#\u001a\u00020\u001aH\u0096\u0001¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\u0005H\u0096\u0001¢\u0006\u0004\b%\u0010\u0007J\u0010\u0010&\u001a\u00020\u0005H\u0096\u0001¢\u0006\u0004\b&\u0010\u0007R\u0017\u0010\u0002\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*¨\u0006+"}, m29992d2 = {"La5/j$a;", "Lg5/d;", "delegate", "<init>", "(Lg5/d;)V", BuildConfig.FLAVOR, "close", "()V", BuildConfig.FLAVOR, "index", BuildConfig.FLAVOR, "value", "C", "(I[B)V", BuildConfig.FLAVOR, "B", "(IJ)V", BuildConfig.FLAVOR, "m0", "(ILjava/lang/String;)V", "F", "(I)V", "getBlob", "(I)[B", "getLong", "(I)J", BuildConfig.FLAVOR, "d2", "(I)Z", "I2", "(I)Ljava/lang/String;", "isNull", "getColumnCount", "()I", "getColumnName", "n3", "()Z", "reset", "H", "a", "Lg5/d;", "getDelegate", "()Lg5/d;", "room-runtime"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class a implements InterfaceC5641d {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final InterfaceC5641d delegate;

        public a(@NotNull InterfaceC5641d delegate) {
            Intrinsics.checkNotNullParameter(delegate, "delegate");
            this.delegate = delegate;
        }

        @Override // p149g5.InterfaceC5641d
        /* JADX INFO: renamed from: B */
        public void mo226B(int index, long value) {
            this.delegate.mo226B(index, value);
        }

        @Override // p149g5.InterfaceC5641d
        /* JADX INFO: renamed from: C */
        public void mo227C(int index, @NotNull byte[] value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this.delegate.mo227C(index, value);
        }

        @Override // p149g5.InterfaceC5641d
        /* JADX INFO: renamed from: F */
        public void mo228F(int index) {
            this.delegate.mo228F(index);
        }

        @Override // p149g5.InterfaceC5641d
        /* JADX INFO: renamed from: H */
        public void mo229H() {
            this.delegate.mo229H();
        }

        @Override // p149g5.InterfaceC5641d
        @NotNull
        /* JADX INFO: renamed from: I2 */
        public String mo230I2(int index) {
            return this.delegate.mo230I2(index);
        }

        @Override // p149g5.InterfaceC5641d, java.lang.AutoCloseable
        public void close() {
            this.delegate.reset();
            this.delegate.mo229H();
        }

        @Override // p149g5.InterfaceC5641d
        /* JADX INFO: renamed from: d2 */
        public boolean mo231d2(int index) {
            return this.delegate.mo231d2(index);
        }

        @Override // p149g5.InterfaceC5641d
        @NotNull
        public byte[] getBlob(int index) {
            return this.delegate.getBlob(index);
        }

        @Override // p149g5.InterfaceC5641d
        public int getColumnCount() {
            return this.delegate.getColumnCount();
        }

        @Override // p149g5.InterfaceC5641d
        @NotNull
        public String getColumnName(int index) {
            return this.delegate.getColumnName(index);
        }

        @Override // p149g5.InterfaceC5641d
        public long getLong(int index) {
            return this.delegate.getLong(index);
        }

        @Override // p149g5.InterfaceC5641d
        public boolean isNull(int index) {
            return this.delegate.isNull(index);
        }

        @Override // p149g5.InterfaceC5641d
        /* JADX INFO: renamed from: m0 */
        public void mo232m0(int index, @NotNull String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this.delegate.mo232m0(index, value);
        }

        @Override // p149g5.InterfaceC5641d
        /* JADX INFO: renamed from: n3 */
        public boolean mo233n3() {
            return this.delegate.mo233n3();
        }

        @Override // p149g5.InterfaceC5641d
        public void reset() {
            this.delegate.reset();
        }
    }

    /* JADX INFO: renamed from: a5.j$b */
    @Metadata(m29991d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0011\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\t\u0010\nJ1\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003H\u0014¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m29992d2 = {"La5/j$b;", "Lw1/i;", BuildConfig.FLAVOR, "Lg5/d;", BuildConfig.FLAVOR, "maxSize", "<init>", "(La5/j;I)V", "key", "l", "(Ljava/lang/String;)Lg5/d;", BuildConfig.FLAVOR, "evicted", "oldValue", "newValue", BuildConfig.FLAVOR, "m", "(ZLjava/lang/String;Lg5/d;Lg5/d;)V", "room-runtime"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
    public final class b extends C12404i<String, InterfaceC5641d> {
        public b(int i10) {
            super(i10);
        }

        @Override // p519w1.C12404i
        @NotNull
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public InterfaceC5641d mo234a(@NotNull String key) {
            Intrinsics.checkNotNullParameter(key, "key");
            return C0086j.this.delegate.mo225w3(key);
        }

        @Override // p519w1.C12404i
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public void mo235b(boolean evicted, @NotNull String key, @NotNull InterfaceC5641d oldValue, @Nullable InterfaceC5641d newValue) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(oldValue, "oldValue");
            oldValue.close();
            super.mo235b(evicted, key, oldValue, newValue);
        }
    }

    public C0086j(@NotNull InterfaceC5639b delegate, @NotNull InterfaceC7383a lock, int i10) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(lock, "lock");
        this.delegate = delegate;
        this.lock = lock;
        this.preparedStatementCache = i10 > 0 ? new b(i10) : null;
    }

    @Override // p149g5.InterfaceC5639b
    /* JADX INFO: renamed from: G */
    public boolean mo218G() {
        return this.delegate.mo218G();
    }

    /* JADX INFO: renamed from: b */
    public final void m219b(@NotNull StringBuilder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        if (this.acquireCoroutineContext == null && this.acquireThrowable == null) {
            builder.append("\t\tStatus: Free connection");
            builder.append('\n');
        } else {
            builder.append("\t\tStatus: Acquired connection");
            builder.append('\n');
            CoroutineContext coroutineContext = this.acquireCoroutineContext;
            if (coroutineContext != null) {
                builder.append("\t\tCoroutine: " + coroutineContext);
                builder.append('\n');
            }
            Throwable th2 = this.acquireThrowable;
            if (th2 != null) {
                builder.append("\t\tAcquired:");
                builder.append('\n');
                Iterator it = CollectionsKt.m30028Y(StringsKt.m30521w0(C13927a.m52661b(th2)), 1).iterator();
                while (it.hasNext()) {
                    builder.append("\t\t" + ((String) it.next()));
                    builder.append('\n');
                }
            }
        }
        if (this.preparedStatementCache != null) {
            builder.append("\t\tPrepared Statement Cache Size: " + this.preparedStatementCache.m47895h());
            builder.append('\n');
        }
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final C0086j m220c(@NotNull CoroutineContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.acquireCoroutineContext = context;
        this.acquireThrowable = new Throwable();
        return this;
    }

    @Override // p149g5.InterfaceC5639b, java.lang.AutoCloseable
    public void close() {
        b bVar = this.preparedStatementCache;
        if (bVar != null) {
            bVar.m47890c();
        }
        this.delegate.close();
    }

    @Override // p257kv.InterfaceC7383a
    @Nullable
    /* JADX INFO: renamed from: d */
    public Object mo221d(@Nullable Object obj, @NotNull InterfaceC4681b<? super Unit> interfaceC4681b) {
        return this.lock.mo221d(obj, interfaceC4681b);
    }

    @Override // p257kv.InterfaceC7383a
    /* JADX INFO: renamed from: e */
    public boolean mo222e(@Nullable Object owner) {
        return this.lock.mo222e(owner);
    }

    @Override // p257kv.InterfaceC7383a
    /* JADX INFO: renamed from: f */
    public void mo223f(@Nullable Object owner) {
        this.lock.mo223f(owner);
    }

    @NotNull
    /* JADX INFO: renamed from: g */
    public final C0086j m224g() {
        this.acquireCoroutineContext = null;
        this.acquireThrowable = null;
        return this;
    }

    @NotNull
    public String toString() {
        return this.delegate.toString();
    }

    @Override // p149g5.InterfaceC5639b
    @NotNull
    /* JADX INFO: renamed from: w3 */
    public InterfaceC5641d mo225w3(@NotNull String sql) {
        Intrinsics.checkNotNullParameter(sql, "sql");
        b bVar = this.preparedStatementCache;
        if (bVar == null) {
            return this.delegate.mo225w3(sql);
        }
        InterfaceC5641d interfaceC5641dM47891d = bVar.m47891d(sql);
        Intrinsics.checkNotNull(interfaceC5641dM47891d);
        return new a(interfaceC5641dM47891d);
    }

    public /* synthetic */ C0086j(InterfaceC5639b interfaceC5639b, InterfaceC7383a interfaceC7383a, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC5639b, (i11 & 2) != 0 ? C7389g.m30891b(false, 1, null) : interfaceC7383a, i10);
    }
}
